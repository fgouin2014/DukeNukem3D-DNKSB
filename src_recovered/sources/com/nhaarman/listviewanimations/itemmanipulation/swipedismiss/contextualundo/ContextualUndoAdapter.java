package com.nhaarman.listviewanimations.itemmanipulation.swipedismiss.contextualundo;

import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.BaseAdapter;
import com.nhaarman.listviewanimations.BaseAdapterDecorator;
import com.nhaarman.listviewanimations.itemmanipulation.swipedismiss.contextualundo.ContextualUndoListViewTouchListener;
import com.nhaarman.listviewanimations.util.AdapterViewUtil;
import com.nineoldandroids.animation.Animator;
import com.nineoldandroids.animation.AnimatorListenerAdapter;
import com.nineoldandroids.animation.ObjectAnimator;
import com.nineoldandroids.animation.ValueAnimator;
import com.nineoldandroids.view.ViewHelper;
import com.nineoldandroids.view.ViewPropertyAnimator;

/* JADX INFO: loaded from: classes.dex */
public class ContextualUndoAdapter extends BaseAdapterDecorator implements ContextualUndoListViewTouchListener.Callback {
    private static final int ANIMATION_DURATION = 150;
    private static final String EXTRA_ACTIVE_REMOVED_ID = "removedId";
    private static final String X = "x";
    private final int mAutoDeleteDelayMillis;
    private ContextualUndoListViewTouchListener mContextualUndoListViewTouchListener;
    private final CountDownFormatter mCountDownFormatter;
    private final CountDownRunnable mCountDownRunnable;
    private final int mCountDownTextViewResId;
    private long mCurrentRemovedId;
    private ContextualUndoView mCurrentRemovedView;
    private final DeleteItemCallback mDeleteItemCallback;
    private long mDismissStartMillis;
    private final Handler mHandler;
    private final int mUndoActionId;
    private final int mUndoLayoutId;

    public interface CountDownFormatter {
        String getCountDownString(long j);
    }

    public interface DeleteItemCallback {
        void deleteItem(int i);
    }

    public ContextualUndoAdapter(BaseAdapter baseAdapter, int undoLayoutId, int undoActionId, DeleteItemCallback deleteItemCallback) {
        this(baseAdapter, undoLayoutId, undoActionId, -1, -1, deleteItemCallback, null);
    }

    public ContextualUndoAdapter(BaseAdapter baseAdapter, int undoLayoutResId, int undoActionResId, int autoDeleteTimeMillis, DeleteItemCallback deleteItemCallback) {
        this(baseAdapter, undoLayoutResId, undoActionResId, autoDeleteTimeMillis, -1, deleteItemCallback, null);
    }

    public ContextualUndoAdapter(BaseAdapter baseAdapter, int undoLayoutResId, int undoActionResId, int autoDeleteTime, int countDownTextViewResId, DeleteItemCallback deleteItemCallback, CountDownFormatter countDownFormatter) {
        super(baseAdapter);
        this.mHandler = new Handler();
        this.mCountDownRunnable = new CountDownRunnable();
        this.mUndoLayoutId = undoLayoutResId;
        this.mUndoActionId = undoActionResId;
        this.mCurrentRemovedId = -1L;
        this.mAutoDeleteDelayMillis = autoDeleteTime;
        this.mCountDownTextViewResId = countDownTextViewResId;
        this.mDeleteItemCallback = deleteItemCallback;
        this.mCountDownFormatter = countDownFormatter;
    }

    @Override // com.nhaarman.listviewanimations.BaseAdapterDecorator, android.widget.Adapter
    public final View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder vh;
        ContextualUndoView contextualUndoView = (ContextualUndoView) convertView;
        if (contextualUndoView == null) {
            contextualUndoView = new ContextualUndoView(parent.getContext(), this.mUndoLayoutId, this.mCountDownTextViewResId);
            contextualUndoView.findViewById(this.mUndoActionId).setOnClickListener(new UndoListener(contextualUndoView));
            vh = new ViewHolder(contextualUndoView);
        } else {
            vh = ViewHolder.getViewHolder(contextualUndoView);
        }
        View contentView = super.getView(position, contextualUndoView.getContentView(), contextualUndoView);
        contextualUndoView.updateContentView(contentView);
        long itemId = getItemId(position);
        vh.mItemId = itemId;
        if (itemId == this.mCurrentRemovedId) {
            contextualUndoView.displayUndo();
            long millisLeft = ((long) this.mAutoDeleteDelayMillis) - (System.currentTimeMillis() - this.mDismissStartMillis);
            if (this.mCountDownFormatter != null) {
                contextualUndoView.updateCountDownTimer(this.mCountDownFormatter.getCountDownString(millisLeft));
            }
        } else {
            contextualUndoView.displayContentView();
        }
        contextualUndoView.setItemId(itemId);
        return contextualUndoView;
    }

    @Override // com.nhaarman.listviewanimations.BaseAdapterDecorator, com.nhaarman.listviewanimations.ListViewSetter
    public void setAbsListView(AbsListView listView) {
        super.setAbsListView(listView);
        this.mContextualUndoListViewTouchListener = new ContextualUndoListViewTouchListener(listView, this);
        this.mContextualUndoListViewTouchListener.setIsParentHorizontalScrollContainer(isParentHorizontalScrollContainer());
        this.mContextualUndoListViewTouchListener.setTouchChild(getTouchChild());
        listView.setOnTouchListener(this.mContextualUndoListViewTouchListener);
        listView.setOnScrollListener(this.mContextualUndoListViewTouchListener.makeScrollListener());
        listView.setOnHierarchyChangeListener(new HierarchyChangeListener());
    }

    @Override // com.nhaarman.listviewanimations.itemmanipulation.swipedismiss.contextualundo.ContextualUndoListViewTouchListener.Callback
    public void onViewSwiped(long dismissViewItemId, int dismissPosition) {
        ContextualUndoView contextualUndoView = getContextualUndoView(dismissViewItemId);
        if (contextualUndoView == null) {
            removePreviousContextualUndoIfPresent();
            this.mCurrentRemovedView = null;
            this.mCurrentRemovedId = dismissViewItemId;
        } else {
            if (contextualUndoView.isContentDisplayed()) {
                restoreViewPosition(contextualUndoView);
                contextualUndoView.displayUndo();
                removePreviousContextualUndoIfPresent();
                setCurrentRemovedView(contextualUndoView);
                if (this.mAutoDeleteDelayMillis > 0) {
                    startAutoDeleteTimer();
                    return;
                }
                return;
            }
            performRemovalIfNecessary();
        }
    }

    private ContextualUndoView getContextualUndoView(long dismissViewItemId) {
        ContextualUndoView contextualUndoView = null;
        AbsListView listView = getAbsListView();
        int childCount = listView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View child = listView.getChildAt(i);
            if (child instanceof ContextualUndoView) {
                ContextualUndoView listItem = (ContextualUndoView) child;
                if (listItem.getItemId() == dismissViewItemId) {
                    contextualUndoView = listItem;
                }
            }
        }
        return contextualUndoView;
    }

    private void startAutoDeleteTimer() {
        this.mHandler.removeCallbacks(this.mCountDownRunnable);
        if (this.mCountDownFormatter != null) {
            this.mCurrentRemovedView.updateCountDownTimer(this.mCountDownFormatter.getCountDownString(this.mAutoDeleteDelayMillis));
        }
        this.mDismissStartMillis = System.currentTimeMillis();
        this.mHandler.postDelayed(this.mCountDownRunnable, Math.min(1000, this.mAutoDeleteDelayMillis));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void restoreViewPosition(View view) {
        ViewHelper.setAlpha(view, 1.0f);
        ViewHelper.setTranslationX(view, 0.0f);
    }

    private void removePreviousContextualUndoIfPresent() {
        if (this.mCurrentRemovedView != null) {
            performRemovalIfNecessary();
        }
    }

    private void setCurrentRemovedView(ContextualUndoView currentRemovedView) {
        this.mCurrentRemovedView = currentRemovedView;
        this.mCurrentRemovedId = currentRemovedView.getItemId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCurrentRemovedView() {
        this.mCurrentRemovedView = null;
        this.mCurrentRemovedId = -1L;
        this.mHandler.removeCallbacks(this.mCountDownRunnable);
    }

    @Override // com.nhaarman.listviewanimations.itemmanipulation.swipedismiss.contextualundo.ContextualUndoListViewTouchListener.Callback
    public void onListScrolled() {
        performRemovalIfNecessary();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void performRemovalIfNecessary() {
        if (this.mCurrentRemovedId != -1) {
            ContextualUndoView currentRemovedView = getCurrentRemovedView(this.mCurrentRemovedView, this.mCurrentRemovedId);
            if (currentRemovedView != null) {
                ValueAnimator animator = ValueAnimator.ofInt(currentRemovedView.getHeight(), 1).setDuration(150L);
                RemoveViewAnimatorListenerAdapter listener = new RemoveViewAnimatorListenerAdapter(currentRemovedView, this.mCurrentRemovedId);
                RemoveViewAnimatorUpdateListener updateListener = new RemoveViewAnimatorUpdateListener(listener);
                animator.addListener(listener);
                animator.addUpdateListener(updateListener);
                animator.start();
            } else {
                deleteItemGivenId(this.mCurrentRemovedId);
            }
            clearCurrentRemovedView();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void deleteItemGivenId(long deleteItemId) {
        int position = -1;
        int numItems = getCount();
        int i = 0;
        while (true) {
            if (i >= numItems) {
                break;
            }
            long itemId = getItemId(i);
            if (itemId != deleteItemId) {
                i++;
            } else {
                position = i;
                break;
            }
        }
        if (position >= 0) {
            this.mDeleteItemCallback.deleteItem(position);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ContextualUndoView getCurrentRemovedView(ContextualUndoView currentRemovedView, long itemId) {
        if (currentRemovedView != null && currentRemovedView.getParent() != null && currentRemovedView.getItemId() == itemId && AdapterViewUtil.getPositionForView(getAbsListView(), currentRemovedView) >= 0) {
            return currentRemovedView;
        }
        ContextualUndoView result = getContextualUndoView(itemId);
        return result;
    }

    public void onSaveInstanceState(Bundle outState) {
        outState.putLong(EXTRA_ACTIVE_REMOVED_ID, this.mCurrentRemovedId);
    }

    public void onRestoreInstanceState(Bundle savedInstanceState) {
        if (savedInstanceState != null) {
            this.mCurrentRemovedId = savedInstanceState.getLong(EXTRA_ACTIVE_REMOVED_ID, -1L);
        }
    }

    public void swipeViewAtPosition(int position) {
        this.mCurrentRemovedId = getItemId(position);
        for (int i = 0; i < getAbsListView().getChildCount(); i++) {
            AbsListView absListView = getAbsListView();
            View childView = absListView.getChildAt(i);
            int positionForView = AdapterViewUtil.getPositionForView(absListView, childView);
            if (positionForView == position) {
                swipeView(childView, positionForView);
            }
        }
    }

    private void swipeView(final View view, final int dismissPosition) {
        ObjectAnimator animator = ObjectAnimator.ofFloat(view, X, view.getMeasuredWidth());
        animator.addListener(new AnimatorListenerAdapter() { // from class: com.nhaarman.listviewanimations.itemmanipulation.swipedismiss.contextualundo.ContextualUndoAdapter.1
            @Override // com.nineoldandroids.animation.AnimatorListenerAdapter, com.nineoldandroids.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator2) {
                ContextualUndoAdapter.this.onViewSwiped(((ContextualUndoView) view).getItemId(), dismissPosition);
            }
        });
        animator.start();
    }

    @Override // com.nhaarman.listviewanimations.BaseAdapterDecorator
    public void setIsParentHorizontalScrollContainer(boolean isParentHorizontalScrollContainer) {
        super.setIsParentHorizontalScrollContainer(isParentHorizontalScrollContainer);
        if (this.mContextualUndoListViewTouchListener != null) {
            this.mContextualUndoListViewTouchListener.setIsParentHorizontalScrollContainer(isParentHorizontalScrollContainer);
        }
    }

    @Override // com.nhaarman.listviewanimations.BaseAdapterDecorator
    public void setTouchChild(int childResId) {
        super.setTouchChild(childResId);
        if (this.mContextualUndoListViewTouchListener != null) {
            this.mContextualUndoListViewTouchListener.setTouchChild(childResId);
        }
    }

    @Deprecated
    public void removePendingItem(boolean animate) {
        if (animate) {
            animateRemovePendingItem();
        } else {
            removePendingItem();
        }
    }

    public void removePendingItem() {
        if (this.mCurrentRemovedView != null || this.mCurrentRemovedId >= 0) {
            new RemoveViewAnimatorListenerAdapter(this.mCurrentRemovedView, this.mCurrentRemovedId).onAnimationEnd(null);
            clearCurrentRemovedView();
        }
    }

    public void animateRemovePendingItem() {
        removePreviousContextualUndoIfPresent();
    }

    public void cancelCountDown() {
        this.mHandler.removeCallbacks(this.mCountDownRunnable);
    }

    private class CountDownRunnable implements Runnable {
        private CountDownRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
            long millisRemaining = ((long) ContextualUndoAdapter.this.mAutoDeleteDelayMillis) - (System.currentTimeMillis() - ContextualUndoAdapter.this.mDismissStartMillis);
            if (ContextualUndoAdapter.this.mCountDownFormatter != null) {
                ContextualUndoAdapter.this.mCurrentRemovedView.updateCountDownTimer(ContextualUndoAdapter.this.mCountDownFormatter.getCountDownString(millisRemaining));
            }
            if (millisRemaining <= 0) {
                ContextualUndoAdapter.this.performRemovalIfNecessary();
            } else {
                ContextualUndoAdapter.this.mHandler.postDelayed(this, Math.min(millisRemaining, 1000L));
            }
        }
    }

    private class RemoveViewAnimatorListenerAdapter extends AnimatorListenerAdapter {
        private ContextualUndoView mDismissView;
        private final long mDismissViewId;
        private final int mOriginalHeight;

        public RemoveViewAnimatorListenerAdapter(ContextualUndoView dismissView, long dismissViewId) {
            this.mDismissView = dismissView;
            this.mDismissViewId = dismissViewId;
            this.mOriginalHeight = dismissView.getHeight();
        }

        @Override // com.nineoldandroids.animation.AnimatorListenerAdapter, com.nineoldandroids.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            this.mDismissView = getViewBeingAnimated();
            if (this.mDismissView == null) {
                ContextualUndoAdapter.this.deleteItemGivenId(this.mDismissViewId);
                return;
            }
            ContextualUndoAdapter.this.restoreViewPosition(this.mDismissView);
            restoreViewDimension(this.mDismissView);
            deleteCurrentItem(this.mDismissView);
        }

        private void restoreViewDimension(View view) {
            ViewGroup.LayoutParams lp = view.getLayoutParams();
            lp.height = this.mOriginalHeight;
            view.setLayoutParams(lp);
        }

        private void deleteCurrentItem(View view) {
            int position = AdapterViewUtil.getPositionForView(ContextualUndoAdapter.this.getAbsListView(), view);
            ContextualUndoAdapter.this.mDeleteItemCallback.deleteItem(position);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public ContextualUndoView getViewBeingAnimated() {
            ContextualUndoView newDismissView = ContextualUndoAdapter.this.getCurrentRemovedView(this.mDismissView, this.mDismissViewId);
            if (newDismissView != this.mDismissView) {
                ContextualUndoAdapter.this.restoreViewPosition(this.mDismissView);
                restoreViewDimension(this.mDismissView);
                this.mDismissView = newDismissView;
            }
            return this.mDismissView;
        }
    }

    private class RemoveViewAnimatorUpdateListener implements ValueAnimator.AnimatorUpdateListener {
        private final ViewGroup.LayoutParams mLayoutParams;
        final RemoveViewAnimatorListenerAdapter mParentAdapter;

        public RemoveViewAnimatorUpdateListener(RemoveViewAnimatorListenerAdapter parentAdapter) {
            this.mParentAdapter = parentAdapter;
            this.mLayoutParams = parentAdapter.mDismissView.getLayoutParams();
        }

        @Override // com.nineoldandroids.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ContextualUndoView dismissView = this.mParentAdapter.getViewBeingAnimated();
            if (dismissView != null) {
                this.mLayoutParams.height = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                dismissView.setLayoutParams(this.mLayoutParams);
            }
        }
    }

    private class UndoListener implements View.OnClickListener {
        private final ContextualUndoView mContextualUndoView;

        public UndoListener(ContextualUndoView contextualUndoView) {
            this.mContextualUndoView = contextualUndoView;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            ContextualUndoAdapter.this.clearCurrentRemovedView();
            this.mContextualUndoView.displayContentView();
            moveViewOffScreen();
            animateViewComingBack();
        }

        private void moveViewOffScreen() {
            ViewHelper.setTranslationX(this.mContextualUndoView, this.mContextualUndoView.getWidth());
        }

        private void animateViewComingBack() {
            ViewPropertyAnimator.animate(this.mContextualUndoView).translationX(0.0f).setDuration(150L).setListener(null);
        }
    }

    private class HierarchyChangeListener implements ViewGroup.OnHierarchyChangeListener {
        private HierarchyChangeListener() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View parent, View child) {
            ViewHolder vh = ViewHolder.getViewHolder(child);
            if (vh != null && ContextualUndoAdapter.this.mCurrentRemovedId > 0 && vh.mItemId == ContextualUndoAdapter.this.mCurrentRemovedId) {
                ContextualUndoAdapter.this.mCurrentRemovedView = (ContextualUndoView) child;
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View parent, View child) {
            ViewHolder vh = ViewHolder.getViewHolder(child);
            if (vh != null && ContextualUndoAdapter.this.mCurrentRemovedId > 0 && vh.mItemId == ContextualUndoAdapter.this.mCurrentRemovedId) {
                ContextualUndoAdapter.this.mCurrentRemovedView = null;
            }
        }
    }

    private static class ViewHolder {
        final ContextualUndoView mContextualUndoView;
        long mItemId;

        static ViewHolder getViewHolder(View view) {
            return (ViewHolder) view.getTag();
        }

        ViewHolder(ContextualUndoView contextualUndoView) {
            this.mContextualUndoView = contextualUndoView;
            this.mContextualUndoView.setTag(this);
        }
    }
}
