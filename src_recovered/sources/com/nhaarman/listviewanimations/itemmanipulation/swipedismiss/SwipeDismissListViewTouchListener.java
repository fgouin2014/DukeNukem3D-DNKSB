package com.nhaarman.listviewanimations.itemmanipulation.swipedismiss;

import android.R;
import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.ListAdapter;
import com.nhaarman.listviewanimations.itemmanipulation.OnDismissCallback;
import com.nhaarman.listviewanimations.util.AdapterViewUtil;
import com.nineoldandroids.animation.Animator;
import com.nineoldandroids.animation.AnimatorListenerAdapter;
import com.nineoldandroids.animation.ValueAnimator;
import com.nineoldandroids.view.ViewHelper;
import com.nineoldandroids.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"Recycle"})
public class SwipeDismissListViewTouchListener implements SwipeOnTouchListener {
    private static final int MIN_FLING_VELOCITY_FACTOR = 16;
    protected long mAnimationTime;
    private final OnDismissCallback mCallback;
    private PendingDismissData mCurrentDismissData;
    private boolean mDisallowSwipe;
    private DismissableManager mDismissableManager;
    private float mDownX;
    private float mDownY;
    private boolean mIsParentHorizontalScrollContainer;
    private final AbsListView mListView;
    private final int mMaxFlingVelocity;
    private final int mMinFlingVelocity;
    private int mResIdOfTouchChild;
    private final int mSlop;
    private boolean mSwiping;
    private boolean mTouchChildTouched;
    private VelocityTracker mVelocityTracker;
    private int mViewWidth = 1;
    protected List<PendingDismissData> mPendingDismisses = new ArrayList();
    private int mDismissAnimationRefCount = 0;
    private int mVirtualListCount = -1;

    public SwipeDismissListViewTouchListener(AbsListView listView, OnDismissCallback callback, SwipeOnScrollListener onScroll) {
        ViewConfiguration vc = ViewConfiguration.get(listView.getContext());
        this.mSlop = vc.getScaledTouchSlop();
        this.mMinFlingVelocity = vc.getScaledMinimumFlingVelocity() * 16;
        this.mMaxFlingVelocity = vc.getScaledMaximumFlingVelocity();
        this.mAnimationTime = listView.getContext().getResources().getInteger(R.integer.config_shortAnimTime);
        this.mListView = listView;
        this.mCallback = callback;
        onScroll.setTouchListener(this);
        this.mListView.setOnScrollListener(onScroll);
    }

    public void disallowSwipe() {
        this.mDisallowSwipe = true;
    }

    public void allowSwipe() {
        this.mDisallowSwipe = false;
    }

    public void setDismissableManager(DismissableManager dismissableManager) {
        this.mDismissableManager = dismissableManager;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (this.mVirtualListCount == -1) {
            this.mVirtualListCount = ((ListAdapter) this.mListView.getAdapter()).getCount();
        }
        if (this.mViewWidth < 2) {
            this.mViewWidth = this.mListView.getWidth();
        }
        switch (motionEvent.getActionMasked()) {
            case 0:
                this.mDisallowSwipe = false;
                view.onTouchEvent(motionEvent);
                return handleDownEvent(motionEvent);
            case 1:
                this.mDisallowSwipe = false;
                this.mTouchChildTouched = false;
                return handleUpEvent(motionEvent);
            case 2:
                return handleMoveEvent(motionEvent);
            case 3:
                return handleCancelEvent(motionEvent);
            default:
                return false;
        }
    }

    @Override // com.nhaarman.listviewanimations.itemmanipulation.swipedismiss.SwipeOnTouchListener
    public boolean isSwiping() {
        return this.mSwiping;
    }

    protected PendingDismissData createPendingDismissData(int position, View view) {
        return new PendingDismissData(position, view);
    }

    private boolean handleDownEvent(MotionEvent motionEvent) {
        Rect rect = new Rect();
        int childCount = this.mListView.getChildCount();
        int[] listViewCoords = new int[2];
        this.mListView.getLocationOnScreen(listViewCoords);
        int x = ((int) motionEvent.getRawX()) - listViewCoords[0];
        int y = ((int) motionEvent.getRawY()) - listViewCoords[1];
        View downView = null;
        for (int i = 0; i < childCount && downView == null; i++) {
            View child = this.mListView.getChildAt(i);
            child.getHitRect(rect);
            if (rect.contains(x, y)) {
                downView = child;
            }
        }
        if (downView != null) {
            this.mDownX = motionEvent.getRawX();
            this.mDownY = motionEvent.getRawY();
            int downPosition = AdapterViewUtil.getPositionForView(this.mListView, downView);
            if (this.mDismissableManager != null) {
                long downId = ((ListAdapter) this.mListView.getAdapter()).getItemId(downPosition);
                if (!this.mDismissableManager.isDismissable(downId, downPosition)) {
                    return false;
                }
            }
            this.mCurrentDismissData = createPendingDismissData(downPosition, downView);
            if (this.mPendingDismisses.contains(this.mCurrentDismissData) || downPosition >= this.mVirtualListCount) {
                this.mCurrentDismissData = null;
                return false;
            }
            this.mTouchChildTouched = !this.mIsParentHorizontalScrollContainer && this.mResIdOfTouchChild == 0;
            if (this.mResIdOfTouchChild != 0) {
                this.mIsParentHorizontalScrollContainer = false;
                View childView = downView.findViewById(this.mResIdOfTouchChild);
                if (childView != null) {
                    Rect childRect = getChildViewRect(this.mListView, childView);
                    if (childRect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        this.mTouchChildTouched = true;
                        this.mListView.requestDisallowInterceptTouchEvent(true);
                    }
                }
            }
            if (this.mIsParentHorizontalScrollContainer) {
                this.mTouchChildTouched = true;
                this.mListView.requestDisallowInterceptTouchEvent(true);
            }
            this.mVelocityTracker = VelocityTracker.obtain();
            this.mVelocityTracker.addMovement(motionEvent);
        }
        return true;
    }

    private Rect getChildViewRect(View parentView, View childView) {
        Rect childRect = new Rect(childView.getLeft(), childView.getTop(), childView.getRight(), childView.getBottom());
        if (parentView != childView) {
            while (true) {
                ViewGroup parent = (ViewGroup) childView.getParent();
                if (parent == parentView) {
                    break;
                }
                childRect.offset(parent.getLeft(), parent.getTop());
                childView = parent;
            }
        }
        return childRect;
    }

    private boolean handleMoveEvent(MotionEvent motionEvent) {
        if (this.mVelocityTracker == null) {
            return false;
        }
        this.mVelocityTracker.addMovement(motionEvent);
        float deltaX = motionEvent.getRawX() - this.mDownX;
        float deltaY = motionEvent.getRawY() - this.mDownY;
        if (this.mTouchChildTouched && !this.mDisallowSwipe && Math.abs(deltaX) > this.mSlop && Math.abs(deltaX) > Math.abs(deltaY)) {
            this.mSwiping = true;
            this.mListView.requestDisallowInterceptTouchEvent(true);
            MotionEvent cancelEvent = MotionEvent.obtain(motionEvent);
            cancelEvent.setAction((motionEvent.getActionIndex() << 8) | 3);
            this.mListView.onTouchEvent(cancelEvent);
        }
        if (!this.mSwiping) {
            return false;
        }
        ViewHelper.setTranslationX(this.mCurrentDismissData.view, deltaX);
        ViewHelper.setAlpha(this.mCurrentDismissData.view, Math.max(0.0f, Math.min(1.0f, 1.0f - ((2.0f * Math.abs(deltaX)) / this.mViewWidth))));
        return true;
    }

    private boolean handleCancelEvent(MotionEvent motionEvent) {
        if (this.mVelocityTracker != null) {
            if (this.mCurrentDismissData != null && this.mSwiping) {
                ViewPropertyAnimator.animate(this.mCurrentDismissData.view).translationX(0.0f).alpha(1.0f).setDuration(this.mAnimationTime).setListener(null);
            }
            this.mVelocityTracker.recycle();
            this.mVelocityTracker = null;
            this.mDownX = 0.0f;
            this.mDownY = 0.0f;
            this.mCurrentDismissData = null;
            this.mSwiping = false;
        }
        return false;
    }

    private boolean handleUpEvent(MotionEvent motionEvent) {
        if (this.mVelocityTracker != null) {
            float deltaX = motionEvent.getRawX() - this.mDownX;
            this.mVelocityTracker.addMovement(motionEvent);
            this.mVelocityTracker.computeCurrentVelocity(1000);
            float velocityX = Math.abs(this.mVelocityTracker.getXVelocity());
            float velocityY = Math.abs(this.mVelocityTracker.getYVelocity());
            boolean dismiss = false;
            boolean dismissRight = false;
            if (Math.abs(deltaX) > this.mViewWidth / 2) {
                dismiss = true;
                dismissRight = deltaX > 0.0f;
            } else if (this.mMinFlingVelocity <= velocityX && velocityX <= this.mMaxFlingVelocity && velocityY < velocityX) {
                dismiss = true;
                dismissRight = this.mVelocityTracker.getXVelocity() > 0.0f;
            }
            if (this.mSwiping) {
                if (dismiss) {
                    final PendingDismissData pendingDismissData = this.mCurrentDismissData;
                    this.mDismissAnimationRefCount++;
                    ViewPropertyAnimator.animate(this.mCurrentDismissData.view).translationX(dismissRight ? this.mViewWidth : -this.mViewWidth).alpha(0.0f).setDuration(this.mAnimationTime).setListener(new AnimatorListenerAdapter() { // from class: com.nhaarman.listviewanimations.itemmanipulation.swipedismiss.SwipeDismissListViewTouchListener.1
                        @Override // com.nineoldandroids.animation.AnimatorListenerAdapter, com.nineoldandroids.animation.Animator.AnimatorListener
                        public void onAnimationEnd(Animator animation) {
                            SwipeDismissListViewTouchListener.this.onDismiss(pendingDismissData);
                        }
                    });
                    this.mVirtualListCount--;
                    this.mPendingDismisses.add(this.mCurrentDismissData);
                } else {
                    ViewPropertyAnimator.animate(this.mCurrentDismissData.view).translationX(0.0f).alpha(1.0f).setDuration(this.mAnimationTime).setListener(null);
                }
            }
            this.mVelocityTracker.recycle();
            this.mVelocityTracker = null;
            this.mDownX = 0.0f;
            this.mDownY = 0.0f;
            this.mCurrentDismissData = null;
            this.mSwiping = false;
        }
        return false;
    }

    protected class PendingDismissData implements Comparable<PendingDismissData> {
        public final int position;
        public final View view;

        public PendingDismissData(int position, View view) {
            this.position = position;
            this.view = view;
        }

        @Override // java.lang.Comparable
        public int compareTo(PendingDismissData other) {
            return other.position - this.position;
        }

        public int hashCode() {
            int result = this.position + 31;
            return result;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && getClass() == obj.getClass()) {
                PendingDismissData other = (PendingDismissData) obj;
                return this.position == other.position;
            }
            return false;
        }
    }

    protected void onDismiss(PendingDismissData data) {
        performDismiss(data);
    }

    protected void performDismiss(final PendingDismissData data) {
        final ViewGroup.LayoutParams lp = data.view.getLayoutParams();
        int originalHeight = data.view.getHeight();
        ValueAnimator animator = ValueAnimator.ofInt(originalHeight, 1).setDuration(this.mAnimationTime);
        animator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.nhaarman.listviewanimations.itemmanipulation.swipedismiss.SwipeDismissListViewTouchListener.2
            @Override // com.nineoldandroids.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                lp.height = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                data.view.setLayoutParams(lp);
            }
        });
        animator.addListener(new AnimatorListenerAdapter() { // from class: com.nhaarman.listviewanimations.itemmanipulation.swipedismiss.SwipeDismissListViewTouchListener.3
            @Override // com.nineoldandroids.animation.AnimatorListenerAdapter, com.nineoldandroids.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                SwipeDismissListViewTouchListener.this.finalizeDismiss();
            }
        });
        animator.start();
    }

    protected void recycleDismissedViewsItems(List<PendingDismissData> pendingDismisses) {
        for (PendingDismissData pendingDismiss : pendingDismisses) {
            ViewHelper.setAlpha(pendingDismiss.view, 1.0f);
            ViewHelper.setTranslationX(pendingDismiss.view, 0.0f);
            ViewGroup.LayoutParams lp = pendingDismiss.view.getLayoutParams();
            lp.height = 0;
            pendingDismiss.view.setLayoutParams(lp);
        }
    }

    protected void finalizeDismiss() {
        this.mDismissAnimationRefCount--;
        if (this.mDismissAnimationRefCount == 0) {
            Collections.sort(this.mPendingDismisses);
            int[] dismissPositions = new int[this.mPendingDismisses.size()];
            for (int i = this.mPendingDismisses.size() - 1; i >= 0; i--) {
                dismissPositions[i] = this.mPendingDismisses.get(i).position;
            }
            this.mCallback.onDismiss(this.mListView, dismissPositions);
            recycleDismissedViewsItems(this.mPendingDismisses);
            this.mPendingDismisses.clear();
        }
    }

    void setIsParentHorizontalScrollContainer(boolean isParentHorizontalScrollContainer) {
        this.mIsParentHorizontalScrollContainer = this.mResIdOfTouchChild == 0 && isParentHorizontalScrollContainer;
    }

    void setTouchChild(int childResId) {
        this.mResIdOfTouchChild = childResId;
        if (childResId != 0) {
            setIsParentHorizontalScrollContainer(false);
        }
    }

    public void notifyDataSetChanged() {
        this.mVirtualListCount = ((ListAdapter) this.mListView.getAdapter()).getCount();
    }
}
