package com.nhaarman.listviewanimations.itemmanipulation.swipedismiss.contextualundo;

import android.R;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.ListAdapter;
import com.nhaarman.listviewanimations.itemmanipulation.swipedismiss.DismissableManager;
import com.nhaarman.listviewanimations.itemmanipulation.swipedismiss.SwipeOnTouchListener;
import com.nhaarman.listviewanimations.util.AdapterViewUtil;
import com.nineoldandroids.animation.Animator;
import com.nineoldandroids.animation.AnimatorListenerAdapter;
import com.nineoldandroids.view.ViewHelper;
import com.nineoldandroids.view.ViewPropertyAnimator;

/* JADX INFO: loaded from: classes.dex */
public class ContextualUndoListViewTouchListener implements SwipeOnTouchListener {
    private final long mAnimationTime;
    private final Callback mCallback;
    private boolean mDisallowSwipe;
    private DismissableManager mDismissableManager;
    private int mDownPosition;
    private View mDownView;
    private float mDownX;
    private float mDownY;
    private boolean mIsParentHorizontalScrollContainer;
    private final AbsListView mListView;
    private final int mMaxFlingVelocity;
    private final int mMinFlingVelocity;
    private boolean mPaused;
    private int mResIdOfTouchChild;
    private final int mSlop;
    private boolean mSwiping;
    private boolean mTouchChildTouched;
    private VelocityTracker mVelocityTracker;
    private int mViewWidth = 1;

    public interface Callback {
        void onListScrolled();

        void onViewSwiped(long j, int i);
    }

    public ContextualUndoListViewTouchListener(AbsListView listView, Callback callback) {
        ViewConfiguration vc = ViewConfiguration.get(listView.getContext());
        this.mSlop = vc.getScaledTouchSlop();
        this.mMinFlingVelocity = vc.getScaledMinimumFlingVelocity();
        this.mMaxFlingVelocity = vc.getScaledMaximumFlingVelocity();
        this.mAnimationTime = listView.getContext().getResources().getInteger(R.integer.config_shortAnimTime);
        this.mListView = listView;
        this.mCallback = callback;
    }

    public void setEnabled(boolean enabled) {
        this.mPaused = !enabled;
    }

    public void setDismissableManager(DismissableManager dismissableManager) {
        this.mDismissableManager = dismissableManager;
    }

    public AbsListView.OnScrollListener makeScrollListener() {
        return new AbsListView.OnScrollListener() { // from class: com.nhaarman.listviewanimations.itemmanipulation.swipedismiss.contextualundo.ContextualUndoListViewTouchListener.1
            @Override // android.widget.AbsListView.OnScrollListener
            public void onScrollStateChanged(AbsListView absListView, int scrollState) {
                ContextualUndoListViewTouchListener.this.setEnabled(scrollState != 1);
                if (ContextualUndoListViewTouchListener.this.mPaused) {
                    ContextualUndoListViewTouchListener.this.mCallback.onListScrolled();
                }
                if (scrollState != 0) {
                    ContextualUndoListViewTouchListener.this.mDisallowSwipe = true;
                }
            }

            @Override // android.widget.AbsListView.OnScrollListener
            public void onScroll(AbsListView absListView, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
            }
        };
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (this.mViewWidth < 2) {
            this.mViewWidth = this.mListView.getWidth();
        }
        switch (motionEvent.getActionMasked()) {
            case 0:
                boolean result = handleDownEvent(view, motionEvent);
                return result;
            case 1:
            case 3:
                boolean result2 = handleUpCancelEvent(view, motionEvent);
                return result2;
            case 2:
                boolean result3 = handleMoveEvent(view, motionEvent);
                return result3;
            default:
                return false;
        }
    }

    private boolean handleDownEvent(View view, MotionEvent motionEvent) {
        this.mDisallowSwipe = false;
        if (this.mPaused) {
            return false;
        }
        Rect rect = new Rect();
        int childCount = this.mListView.getChildCount();
        int[] listViewCoords = new int[2];
        this.mListView.getLocationOnScreen(listViewCoords);
        int x = ((int) motionEvent.getRawX()) - listViewCoords[0];
        int y = ((int) motionEvent.getRawY()) - listViewCoords[1];
        int i = 0;
        while (true) {
            if (i >= childCount) {
                break;
            }
            View child = this.mListView.getChildAt(i);
            child.getHitRect(rect);
            if (!rect.contains(x, y)) {
                i++;
            } else {
                this.mDownView = child;
                break;
            }
        }
        if (this.mDownView != null && (this.mDownView instanceof ContextualUndoView)) {
            this.mDownX = motionEvent.getRawX();
            this.mDownY = motionEvent.getRawY();
            int downPosition = AdapterViewUtil.getPositionForView(this.mListView, this.mDownView);
            if (this.mDismissableManager != null) {
                long downId = ((ListAdapter) this.mListView.getAdapter()).getItemId(downPosition);
                if (!this.mDismissableManager.isDismissable(downId, downPosition)) {
                    return false;
                }
            }
            this.mTouchChildTouched = !this.mIsParentHorizontalScrollContainer && this.mResIdOfTouchChild == 0;
            if (this.mResIdOfTouchChild != 0) {
                this.mIsParentHorizontalScrollContainer = false;
                View childView = this.mDownView.findViewById(this.mResIdOfTouchChild);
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
            this.mDownY = motionEvent.getRawY();
            this.mDownPosition = AdapterViewUtil.getPositionForView(this.mListView, this.mDownView);
            if (this.mTouchChildTouched) {
                this.mVelocityTracker = VelocityTracker.obtain();
                this.mVelocityTracker.addMovement(motionEvent);
            } else {
                this.mVelocityTracker = null;
            }
        }
        view.onTouchEvent(motionEvent);
        return true;
    }

    private boolean handleMoveEvent(View view, MotionEvent motionEvent) {
        if (this.mVelocityTracker == null || this.mPaused) {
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
            cancelEvent.recycle();
        }
        if (!this.mSwiping) {
            return false;
        }
        ViewHelper.setTranslationX(this.mDownView, deltaX);
        ViewHelper.setAlpha(this.mDownView, Math.max(0.0f, Math.min(1.0f, 1.0f - ((2.0f * Math.abs(deltaX)) / this.mViewWidth))));
        return true;
    }

    private boolean handleUpCancelEvent(View view, MotionEvent motionEvent) {
        this.mDisallowSwipe = false;
        if (this.mVelocityTracker == null) {
            return false;
        }
        float deltaX = motionEvent.getRawX() - this.mDownX;
        this.mVelocityTracker.addMovement(motionEvent);
        this.mVelocityTracker.computeCurrentVelocity(1000);
        float velocityX = Math.abs(this.mVelocityTracker.getXVelocity());
        float velocityY = Math.abs(this.mVelocityTracker.getYVelocity());
        boolean dismiss = false;
        boolean dismissRight = false;
        float absDeltaX = Math.abs(deltaX);
        if (absDeltaX > this.mViewWidth / 2) {
            dismiss = true;
            dismissRight = deltaX > 0.0f;
        } else if (this.mMinFlingVelocity <= velocityX && velocityX <= this.mMaxFlingVelocity && velocityY < velocityX && absDeltaX > this.mSlop) {
            dismiss = true;
            dismissRight = this.mVelocityTracker.getXVelocity() > 0.0f;
        }
        if (dismiss) {
            final long itemId = ((ContextualUndoView) this.mDownView).getItemId();
            final int downPosition = this.mDownPosition;
            ViewPropertyAnimator.animate(this.mDownView).translationX(dismissRight ? this.mViewWidth : -this.mViewWidth).alpha(0.0f).setDuration(this.mAnimationTime).setListener(new AnimatorListenerAdapter() { // from class: com.nhaarman.listviewanimations.itemmanipulation.swipedismiss.contextualundo.ContextualUndoListViewTouchListener.2
                @Override // com.nineoldandroids.animation.AnimatorListenerAdapter, com.nineoldandroids.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animation) {
                    ContextualUndoListViewTouchListener.this.mCallback.onViewSwiped(itemId, downPosition);
                }
            });
        } else {
            ViewPropertyAnimator.animate(this.mDownView).translationX(0.0f).alpha(1.0f).setDuration(this.mAnimationTime).setListener(null);
        }
        this.mVelocityTracker.recycle();
        this.mVelocityTracker = null;
        this.mDownX = 0.0f;
        this.mDownView = null;
        this.mDownPosition = -1;
        this.mSwiping = false;
        return false;
    }

    @Override // com.nhaarman.listviewanimations.itemmanipulation.swipedismiss.SwipeOnTouchListener
    public boolean isSwiping() {
        return this.mSwiping;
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

    void setIsParentHorizontalScrollContainer(boolean isParentHorizontalScrollContainer) {
        this.mIsParentHorizontalScrollContainer = this.mResIdOfTouchChild == 0 && isParentHorizontalScrollContainer;
    }

    void setTouchChild(int childResId) {
        this.mResIdOfTouchChild = childResId;
        if (childResId != 0) {
            setIsParentHorizontalScrollContainer(false);
        }
    }
}
