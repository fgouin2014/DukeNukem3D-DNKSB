package com.nhaarman.listviewanimations.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.support.v4.view.MotionEventCompat;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.nhaarman.listviewanimations.itemmanipulation.swipedismiss.SwipeOnTouchListener;
import com.nineoldandroids.animation.Animator;
import com.nineoldandroids.animation.AnimatorListenerAdapter;
import com.nineoldandroids.animation.ObjectAnimator;
import com.nineoldandroids.animation.TypeEvaluator;
import com.nineoldandroids.animation.ValueAnimator;
import com.nineoldandroids.view.ViewHelper;

/* JADX INFO: loaded from: classes.dex */
public class DynamicListView extends ListView {
    private static final TypeEvaluator<Rect> sBoundEvaluator = new TypeEvaluator<Rect>() { // from class: com.nhaarman.listviewanimations.widget.DynamicListView.5
        @Override // com.nineoldandroids.animation.TypeEvaluator
        public Rect evaluate(float fraction, Rect startValue, Rect endValue) {
            return new Rect(interpolate(startValue.left, endValue.left, fraction), interpolate(startValue.top, endValue.top, fraction), interpolate(startValue.right, endValue.right, fraction), interpolate(startValue.bottom, endValue.bottom, fraction));
        }

        public int interpolate(int start, int end, float fraction) {
            return (int) (start + ((end - start) * fraction));
        }
    };
    private final int INVALID_ID;
    private final int INVALID_POINTER_ID;
    private final int MOVE_DURATION;
    private final int SMOOTH_SCROLL_AMOUNT_AT_EDGE;
    private long mAboveItemId;
    private int mActivePointerId;
    private long mBelowItemId;
    private boolean mCellIsMobile;
    private int mDownX;
    private int mDownY;
    private boolean mDynamicTouchChildTouched;
    private Drawable mHoverCell;
    private Rect mHoverCellCurrentBounds;
    private Rect mHoverCellOriginalBounds;
    private boolean mIsMobileScrolling;
    private boolean mIsParentHorizontalScrollContainer;
    private boolean mIsWaitingForScrollFinish;
    private int mLastEventX;
    private int mLastEventY;
    private int mLastMovedToIndex;
    private long mMobileItemId;
    private OnHoverCellListener mOnHoverCellListener;
    private AdapterView.OnItemLongClickListener mOnItemLongClickListener;
    private OnItemMovedListener mOnItemMovedListener;
    private View.OnTouchListener mOnTouchListener;
    private int mOriginalTranscriptMode;
    private int mResIdOfDynamicTouchChild;
    private AbsListView.OnScrollListener mScrollListener;
    private int mScrollState;
    private boolean mSkipCallingOnTouchListener;
    private int mSlop;
    private int mSmoothScrollAmountAtEdge;
    private int mTotalOffset;

    public interface OnHoverCellListener {
        Drawable onHoverCellCreated(Drawable drawable);
    }

    public interface OnItemMovedListener {
        void onItemMoved(int i);
    }

    public interface Swappable {
        void swapItems(int i, int i2);
    }

    static /* synthetic */ int access$412(DynamicListView x0, int x1) {
        int i = x0.mTotalOffset + x1;
        x0.mTotalOffset = i;
        return i;
    }

    public DynamicListView(Context context) {
        super(context);
        this.SMOOTH_SCROLL_AMOUNT_AT_EDGE = 15;
        this.MOVE_DURATION = 150;
        this.mLastEventY = -1;
        this.mLastEventX = -1;
        this.mDownY = -1;
        this.mDownX = -1;
        this.mTotalOffset = 0;
        this.mCellIsMobile = false;
        this.mIsMobileScrolling = false;
        this.mSmoothScrollAmountAtEdge = 0;
        this.INVALID_ID = -1;
        this.mAboveItemId = -1L;
        this.mMobileItemId = -1L;
        this.mBelowItemId = -1L;
        this.INVALID_POINTER_ID = -1;
        this.mActivePointerId = -1;
        this.mIsWaitingForScrollFinish = false;
        this.mScrollState = 0;
        this.mOnItemLongClickListener = new AdapterView.OnItemLongClickListener() { // from class: com.nhaarman.listviewanimations.widget.DynamicListView.1
            @Override // android.widget.AdapterView.OnItemLongClickListener
            public boolean onItemLongClick(AdapterView<?> arg0, View arg1, int pos, long id) {
                if (DynamicListView.this.mResIdOfDynamicTouchChild != 0) {
                    return false;
                }
                DynamicListView.this.mDynamicTouchChildTouched = true;
                DynamicListView.this.makeCellMobile();
                return true;
            }
        };
        this.mScrollListener = new AbsListView.OnScrollListener() { // from class: com.nhaarman.listviewanimations.widget.DynamicListView.6
            private int mCurrentFirstVisibleItem;
            private int mCurrentScrollState;
            private int mCurrentVisibleItemCount;
            private int mPreviousFirstVisibleItem = -1;
            private int mPreviousVisibleItemCount = -1;

            @Override // android.widget.AbsListView.OnScrollListener
            public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
                this.mCurrentFirstVisibleItem = firstVisibleItem;
                this.mCurrentVisibleItemCount = visibleItemCount;
                this.mPreviousFirstVisibleItem = this.mPreviousFirstVisibleItem == -1 ? this.mCurrentFirstVisibleItem : this.mPreviousFirstVisibleItem;
                this.mPreviousVisibleItemCount = this.mPreviousVisibleItemCount == -1 ? this.mCurrentVisibleItemCount : this.mPreviousVisibleItemCount;
                checkAndHandleFirstVisibleCellChange();
                checkAndHandleLastVisibleCellChange();
                this.mPreviousFirstVisibleItem = this.mCurrentFirstVisibleItem;
                this.mPreviousVisibleItemCount = this.mCurrentVisibleItemCount;
            }

            @Override // android.widget.AbsListView.OnScrollListener
            public void onScrollStateChanged(AbsListView view, int scrollState) {
                this.mCurrentScrollState = scrollState;
                DynamicListView.this.mScrollState = scrollState;
                isScrollCompleted();
            }

            private void isScrollCompleted() {
                if (this.mCurrentVisibleItemCount > 0 && this.mCurrentScrollState == 0) {
                    if (!DynamicListView.this.mCellIsMobile || !DynamicListView.this.mIsMobileScrolling) {
                        if (DynamicListView.this.mIsWaitingForScrollFinish) {
                            DynamicListView.this.touchEventsEnded();
                            return;
                        }
                        return;
                    }
                    DynamicListView.this.handleMobileCellScroll();
                }
            }

            public void checkAndHandleFirstVisibleCellChange() {
                if (this.mCurrentFirstVisibleItem != this.mPreviousFirstVisibleItem && DynamicListView.this.mCellIsMobile && DynamicListView.this.mMobileItemId != -1) {
                    DynamicListView.this.updateNeighborViewsForId(DynamicListView.this.mMobileItemId);
                    DynamicListView.this.handleCellSwitch();
                }
            }

            public void checkAndHandleLastVisibleCellChange() {
                int currentLastVisibleItem = this.mCurrentFirstVisibleItem + this.mCurrentVisibleItemCount;
                int previousLastVisibleItem = this.mPreviousFirstVisibleItem + this.mPreviousVisibleItemCount;
                if (currentLastVisibleItem != previousLastVisibleItem && DynamicListView.this.mCellIsMobile && DynamicListView.this.mMobileItemId != -1) {
                    DynamicListView.this.updateNeighborViewsForId(DynamicListView.this.mMobileItemId);
                    DynamicListView.this.handleCellSwitch();
                }
            }
        };
        init(context);
    }

    public DynamicListView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.SMOOTH_SCROLL_AMOUNT_AT_EDGE = 15;
        this.MOVE_DURATION = 150;
        this.mLastEventY = -1;
        this.mLastEventX = -1;
        this.mDownY = -1;
        this.mDownX = -1;
        this.mTotalOffset = 0;
        this.mCellIsMobile = false;
        this.mIsMobileScrolling = false;
        this.mSmoothScrollAmountAtEdge = 0;
        this.INVALID_ID = -1;
        this.mAboveItemId = -1L;
        this.mMobileItemId = -1L;
        this.mBelowItemId = -1L;
        this.INVALID_POINTER_ID = -1;
        this.mActivePointerId = -1;
        this.mIsWaitingForScrollFinish = false;
        this.mScrollState = 0;
        this.mOnItemLongClickListener = new AdapterView.OnItemLongClickListener() { // from class: com.nhaarman.listviewanimations.widget.DynamicListView.1
            @Override // android.widget.AdapterView.OnItemLongClickListener
            public boolean onItemLongClick(AdapterView<?> arg0, View arg1, int pos, long id) {
                if (DynamicListView.this.mResIdOfDynamicTouchChild != 0) {
                    return false;
                }
                DynamicListView.this.mDynamicTouchChildTouched = true;
                DynamicListView.this.makeCellMobile();
                return true;
            }
        };
        this.mScrollListener = new AbsListView.OnScrollListener() { // from class: com.nhaarman.listviewanimations.widget.DynamicListView.6
            private int mCurrentFirstVisibleItem;
            private int mCurrentScrollState;
            private int mCurrentVisibleItemCount;
            private int mPreviousFirstVisibleItem = -1;
            private int mPreviousVisibleItemCount = -1;

            @Override // android.widget.AbsListView.OnScrollListener
            public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
                this.mCurrentFirstVisibleItem = firstVisibleItem;
                this.mCurrentVisibleItemCount = visibleItemCount;
                this.mPreviousFirstVisibleItem = this.mPreviousFirstVisibleItem == -1 ? this.mCurrentFirstVisibleItem : this.mPreviousFirstVisibleItem;
                this.mPreviousVisibleItemCount = this.mPreviousVisibleItemCount == -1 ? this.mCurrentVisibleItemCount : this.mPreviousVisibleItemCount;
                checkAndHandleFirstVisibleCellChange();
                checkAndHandleLastVisibleCellChange();
                this.mPreviousFirstVisibleItem = this.mCurrentFirstVisibleItem;
                this.mPreviousVisibleItemCount = this.mCurrentVisibleItemCount;
            }

            @Override // android.widget.AbsListView.OnScrollListener
            public void onScrollStateChanged(AbsListView view, int scrollState) {
                this.mCurrentScrollState = scrollState;
                DynamicListView.this.mScrollState = scrollState;
                isScrollCompleted();
            }

            private void isScrollCompleted() {
                if (this.mCurrentVisibleItemCount > 0 && this.mCurrentScrollState == 0) {
                    if (!DynamicListView.this.mCellIsMobile || !DynamicListView.this.mIsMobileScrolling) {
                        if (DynamicListView.this.mIsWaitingForScrollFinish) {
                            DynamicListView.this.touchEventsEnded();
                            return;
                        }
                        return;
                    }
                    DynamicListView.this.handleMobileCellScroll();
                }
            }

            public void checkAndHandleFirstVisibleCellChange() {
                if (this.mCurrentFirstVisibleItem != this.mPreviousFirstVisibleItem && DynamicListView.this.mCellIsMobile && DynamicListView.this.mMobileItemId != -1) {
                    DynamicListView.this.updateNeighborViewsForId(DynamicListView.this.mMobileItemId);
                    DynamicListView.this.handleCellSwitch();
                }
            }

            public void checkAndHandleLastVisibleCellChange() {
                int currentLastVisibleItem = this.mCurrentFirstVisibleItem + this.mCurrentVisibleItemCount;
                int previousLastVisibleItem = this.mPreviousFirstVisibleItem + this.mPreviousVisibleItemCount;
                if (currentLastVisibleItem != previousLastVisibleItem && DynamicListView.this.mCellIsMobile && DynamicListView.this.mMobileItemId != -1) {
                    DynamicListView.this.updateNeighborViewsForId(DynamicListView.this.mMobileItemId);
                    DynamicListView.this.handleCellSwitch();
                }
            }
        };
        init(context);
    }

    public DynamicListView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.SMOOTH_SCROLL_AMOUNT_AT_EDGE = 15;
        this.MOVE_DURATION = 150;
        this.mLastEventY = -1;
        this.mLastEventX = -1;
        this.mDownY = -1;
        this.mDownX = -1;
        this.mTotalOffset = 0;
        this.mCellIsMobile = false;
        this.mIsMobileScrolling = false;
        this.mSmoothScrollAmountAtEdge = 0;
        this.INVALID_ID = -1;
        this.mAboveItemId = -1L;
        this.mMobileItemId = -1L;
        this.mBelowItemId = -1L;
        this.INVALID_POINTER_ID = -1;
        this.mActivePointerId = -1;
        this.mIsWaitingForScrollFinish = false;
        this.mScrollState = 0;
        this.mOnItemLongClickListener = new AdapterView.OnItemLongClickListener() { // from class: com.nhaarman.listviewanimations.widget.DynamicListView.1
            @Override // android.widget.AdapterView.OnItemLongClickListener
            public boolean onItemLongClick(AdapterView<?> arg0, View arg1, int pos, long id) {
                if (DynamicListView.this.mResIdOfDynamicTouchChild != 0) {
                    return false;
                }
                DynamicListView.this.mDynamicTouchChildTouched = true;
                DynamicListView.this.makeCellMobile();
                return true;
            }
        };
        this.mScrollListener = new AbsListView.OnScrollListener() { // from class: com.nhaarman.listviewanimations.widget.DynamicListView.6
            private int mCurrentFirstVisibleItem;
            private int mCurrentScrollState;
            private int mCurrentVisibleItemCount;
            private int mPreviousFirstVisibleItem = -1;
            private int mPreviousVisibleItemCount = -1;

            @Override // android.widget.AbsListView.OnScrollListener
            public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
                this.mCurrentFirstVisibleItem = firstVisibleItem;
                this.mCurrentVisibleItemCount = visibleItemCount;
                this.mPreviousFirstVisibleItem = this.mPreviousFirstVisibleItem == -1 ? this.mCurrentFirstVisibleItem : this.mPreviousFirstVisibleItem;
                this.mPreviousVisibleItemCount = this.mPreviousVisibleItemCount == -1 ? this.mCurrentVisibleItemCount : this.mPreviousVisibleItemCount;
                checkAndHandleFirstVisibleCellChange();
                checkAndHandleLastVisibleCellChange();
                this.mPreviousFirstVisibleItem = this.mCurrentFirstVisibleItem;
                this.mPreviousVisibleItemCount = this.mCurrentVisibleItemCount;
            }

            @Override // android.widget.AbsListView.OnScrollListener
            public void onScrollStateChanged(AbsListView view, int scrollState) {
                this.mCurrentScrollState = scrollState;
                DynamicListView.this.mScrollState = scrollState;
                isScrollCompleted();
            }

            private void isScrollCompleted() {
                if (this.mCurrentVisibleItemCount > 0 && this.mCurrentScrollState == 0) {
                    if (!DynamicListView.this.mCellIsMobile || !DynamicListView.this.mIsMobileScrolling) {
                        if (DynamicListView.this.mIsWaitingForScrollFinish) {
                            DynamicListView.this.touchEventsEnded();
                            return;
                        }
                        return;
                    }
                    DynamicListView.this.handleMobileCellScroll();
                }
            }

            public void checkAndHandleFirstVisibleCellChange() {
                if (this.mCurrentFirstVisibleItem != this.mPreviousFirstVisibleItem && DynamicListView.this.mCellIsMobile && DynamicListView.this.mMobileItemId != -1) {
                    DynamicListView.this.updateNeighborViewsForId(DynamicListView.this.mMobileItemId);
                    DynamicListView.this.handleCellSwitch();
                }
            }

            public void checkAndHandleLastVisibleCellChange() {
                int currentLastVisibleItem = this.mCurrentFirstVisibleItem + this.mCurrentVisibleItemCount;
                int previousLastVisibleItem = this.mPreviousFirstVisibleItem + this.mPreviousVisibleItemCount;
                if (currentLastVisibleItem != previousLastVisibleItem && DynamicListView.this.mCellIsMobile && DynamicListView.this.mMobileItemId != -1) {
                    DynamicListView.this.updateNeighborViewsForId(DynamicListView.this.mMobileItemId);
                    DynamicListView.this.handleCellSwitch();
                }
            }
        };
        init(context);
    }

    public void init(Context context) {
        setOnItemLongClickListener(this.mOnItemLongClickListener);
        setOnScrollListener(this.mScrollListener);
        DisplayMetrics metrics = context.getResources().getDisplayMetrics();
        this.mSmoothScrollAmountAtEdge = (int) (15.0f / metrics.density);
        ViewConfiguration vc = ViewConfiguration.get(getContext());
        this.mSlop = vc.getScaledTouchSlop();
    }

    public void setAdapter(BaseAdapter adapter) {
        super.setAdapter((ListAdapter) adapter);
    }

    @Override // android.widget.AdapterView
    @Deprecated
    public void setAdapter(ListAdapter adapter) {
        if (!(adapter instanceof BaseAdapter)) {
            throw new IllegalArgumentException("DynamicListView needs a BaseAdapter!");
        }
        super.setAdapter(adapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void makeCellMobile() {
        int position = pointToPosition(this.mDownX, this.mDownY);
        int itemNum = position - getFirstVisiblePosition();
        View selectedView = getChildAt(itemNum);
        if (selectedView != null && position >= getHeaderViewsCount() && position < getAdapter().getCount() - getHeaderViewsCount()) {
            this.mOriginalTranscriptMode = getTranscriptMode();
            setTranscriptMode(1);
            this.mTotalOffset = 0;
            this.mMobileItemId = getAdapter().getItemId(position);
            this.mHoverCell = getAndAddHoverView(selectedView);
            if (this.mOnHoverCellListener != null) {
                this.mHoverCell = this.mOnHoverCellListener.onHoverCellCreated(this.mHoverCell);
            }
            selectedView.setVisibility(4);
            this.mCellIsMobile = true;
            getParent().requestDisallowInterceptTouchEvent(true);
            updateNeighborViewsForId(this.mMobileItemId);
        }
    }

    private BitmapDrawable getAndAddHoverView(View v) {
        int w = v.getWidth();
        int h = v.getHeight();
        int top = v.getTop();
        int left = v.getLeft();
        Bitmap b = getBitmapFromView(v);
        BitmapDrawable drawable = new BitmapDrawable(getResources(), b);
        this.mHoverCellOriginalBounds = new Rect(left, top, left + w, top + h);
        this.mHoverCellCurrentBounds = new Rect(this.mHoverCellOriginalBounds);
        drawable.setBounds(this.mHoverCellCurrentBounds);
        return drawable;
    }

    private Bitmap getBitmapFromView(View v) {
        Bitmap bitmap = Bitmap.createBitmap(v.getWidth(), v.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);
        v.draw(canvas);
        return bitmap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateNeighborViewsForId(long itemId) {
        int position = getPositionForId(itemId);
        ListAdapter adapter = getAdapter();
        if (!adapter.hasStableIds()) {
            throw new IllegalStateException("Adapter doesn't have stable ids! Make sure your adapter has stable ids, and override hasStableIds() to return true.");
        }
        this.mAboveItemId = position + (-1) >= 0 ? adapter.getItemId(position - 1) : Long.MIN_VALUE;
        this.mBelowItemId = position + 1 < adapter.getCount() ? adapter.getItemId(position + 1) : Long.MIN_VALUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public View getViewForId(long itemId) {
        int firstVisiblePosition = getFirstVisiblePosition();
        ListAdapter adapter = getAdapter();
        if (!adapter.hasStableIds()) {
            throw new IllegalStateException("Adapter doesn't have stable ids! Make sure your adapter has stable ids, and override hasStableIds() to return true.");
        }
        for (int i = 0; i < getChildCount(); i++) {
            View v = getChildAt(i);
            int position = firstVisiblePosition + i;
            long id = adapter.getItemId(position);
            if (id == itemId) {
                return v;
            }
        }
        return null;
    }

    private int getPositionForId(long itemId) {
        View v = getViewForId(itemId);
        if (v == null) {
            return -1;
        }
        return getPositionForView(v);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.mHoverCell != null) {
            this.mHoverCell.draw(canvas);
        }
    }

    @Override // android.view.View
    public void setOnTouchListener(View.OnTouchListener l) {
        this.mOnTouchListener = l;
    }

    public void setOnHoverCellListener(OnHoverCellListener onHoverCellListener) {
        this.mOnHoverCellListener = onHoverCellListener;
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

    @Override // android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        if (this.mSkipCallingOnTouchListener) {
            return super.onTouchEvent(event);
        }
        if ((this.mOnTouchListener instanceof SwipeOnTouchListener) && ((SwipeOnTouchListener) this.mOnTouchListener).isSwiping()) {
            this.mSkipCallingOnTouchListener = true;
            boolean retVal = this.mOnTouchListener.onTouch(this, event);
            this.mSkipCallingOnTouchListener = false;
            return retVal || super.onTouchEvent(event);
        }
        switch (event.getAction() & 255) {
            case 0:
                this.mDownX = (int) event.getX();
                this.mDownY = (int) event.getY();
                this.mActivePointerId = event.getPointerId(0);
                this.mDynamicTouchChildTouched = false;
                if (this.mResIdOfDynamicTouchChild != 0) {
                    this.mIsParentHorizontalScrollContainer = false;
                    int position = pointToPosition(this.mDownX, this.mDownY);
                    int childNum = position != -1 ? position - getFirstVisiblePosition() : -1;
                    View itemView = childNum >= 0 ? getChildAt(childNum) : null;
                    View childView = itemView != null ? itemView.findViewById(this.mResIdOfDynamicTouchChild) : null;
                    if (childView != null) {
                        Rect childRect = getChildViewRect(this, childView);
                        if (childRect.contains(this.mDownX, this.mDownY)) {
                            this.mDynamicTouchChildTouched = true;
                            getParent().requestDisallowInterceptTouchEvent(true);
                        }
                    }
                }
                if (this.mIsParentHorizontalScrollContainer) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                break;
            case 1:
                this.mDynamicTouchChildTouched = false;
                touchEventsEnded();
                break;
            case 2:
                if (this.mActivePointerId != -1) {
                    int pointerIndex = event.findPointerIndex(this.mActivePointerId);
                    this.mLastEventY = (int) event.getY(pointerIndex);
                    this.mLastEventX = (int) event.getX(pointerIndex);
                    int deltaY = this.mLastEventY - this.mDownY;
                    int deltaX = this.mLastEventX - this.mDownX;
                    if (!this.mCellIsMobile && this.mDynamicTouchChildTouched && Math.abs(deltaY) > this.mSlop && Math.abs(deltaY) > Math.abs(deltaX)) {
                        makeCellMobile();
                        MotionEvent cancelEvent = MotionEvent.obtain(event);
                        cancelEvent.setAction((event.getActionIndex() << 8) | 3);
                        super.onTouchEvent(cancelEvent);
                        cancelEvent.recycle();
                    }
                    if (this.mCellIsMobile) {
                        this.mHoverCellCurrentBounds.offsetTo(this.mHoverCellOriginalBounds.left, this.mHoverCellOriginalBounds.top + deltaY + this.mTotalOffset);
                        this.mHoverCell.setBounds(this.mHoverCellCurrentBounds);
                        invalidate();
                        handleCellSwitch();
                        this.mIsMobileScrolling = false;
                        handleMobileCellScroll();
                    }
                }
                break;
            case 3:
                this.mDynamicTouchChildTouched = false;
                touchEventsCancelled();
                break;
            case 6:
                int pointerId = event.getPointerId((event.getAction() & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8);
                if (pointerId == this.mActivePointerId) {
                    this.mDynamicTouchChildTouched = false;
                    touchEventsEnded();
                }
                break;
        }
        if (this.mCellIsMobile) {
            return false;
        }
        if (this.mOnTouchListener != null) {
            this.mSkipCallingOnTouchListener = true;
            boolean retVal2 = this.mOnTouchListener.onTouch(this, event);
            this.mSkipCallingOnTouchListener = false;
            if (retVal2) {
                return true;
            }
        }
        return super.onTouchEvent(event);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleCellSwitch() {
        BaseAdapter adapter;
        final int deltaY = this.mLastEventY - this.mDownY;
        int deltaYTotal = this.mHoverCellOriginalBounds.top + this.mTotalOffset + deltaY;
        View belowView = getViewForId(this.mBelowItemId);
        View mobileView = getViewForId(this.mMobileItemId);
        View aboveView = getViewForId(this.mAboveItemId);
        boolean isBelow = belowView != null && deltaYTotal > belowView.getTop();
        boolean isAbove = aboveView != null && deltaYTotal < aboveView.getTop();
        if (isBelow || isAbove) {
            final long switchItemId = isBelow ? this.mBelowItemId : this.mAboveItemId;
            View switchView = isBelow ? belowView : aboveView;
            int originalItem = getPositionForView(mobileView);
            if (switchView == null) {
                updateNeighborViewsForId(this.mMobileItemId);
                return;
            }
            if (getPositionForView(switchView) >= getHeaderViewsCount()) {
                swapElements(originalItem, getPositionForView(switchView));
                if (getAdapter() instanceof HeaderViewListAdapter) {
                    adapter = (BaseAdapter) ((HeaderViewListAdapter) getAdapter()).getWrappedAdapter();
                } else {
                    adapter = (BaseAdapter) getAdapter();
                }
                adapter.notifyDataSetChanged();
                this.mDownY = this.mLastEventY;
                this.mDownX = this.mLastEventX;
                final int switchViewStartTop = switchView.getTop();
                mobileView.setVisibility(0);
                switchView.setVisibility(4);
                updateNeighborViewsForId(this.mMobileItemId);
                final ViewTreeObserver observer = getViewTreeObserver();
                observer.addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: com.nhaarman.listviewanimations.widget.DynamicListView.2
                    @Override // android.view.ViewTreeObserver.OnPreDrawListener
                    public boolean onPreDraw() {
                        observer.removeOnPreDrawListener(this);
                        View switchView2 = DynamicListView.this.getViewForId(switchItemId);
                        DynamicListView.access$412(DynamicListView.this, deltaY);
                        int switchViewNewTop = switchView2.getTop();
                        int delta = switchViewStartTop - switchViewNewTop;
                        ViewHelper.setTranslationY(switchView2, delta);
                        ObjectAnimator animator = ObjectAnimator.ofFloat(switchView2, "translationY", 0.0f);
                        animator.setDuration(150L);
                        animator.start();
                        return true;
                    }
                });
            }
        }
    }

    private void swapElements(int indexOne, int indexTwo) {
        this.mLastMovedToIndex = indexTwo;
        ListAdapter adapter = getAdapter();
        if (adapter instanceof HeaderViewListAdapter) {
            adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
        }
        if (adapter instanceof Swappable) {
            ((Swappable) adapter).swapItems(indexOne - getHeaderViewsCount(), indexTwo - getHeaderViewsCount());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void touchEventsEnded() {
        final View mobileView = getViewForId(this.mMobileItemId);
        if (this.mCellIsMobile || this.mIsWaitingForScrollFinish) {
            this.mCellIsMobile = false;
            this.mIsWaitingForScrollFinish = false;
            this.mIsMobileScrolling = false;
            this.mActivePointerId = -1;
            setTranscriptMode(this.mOriginalTranscriptMode);
            if (this.mScrollState != 0) {
                this.mIsWaitingForScrollFinish = true;
                return;
            }
            this.mHoverCellCurrentBounds.offsetTo(this.mHoverCellOriginalBounds.left, mobileView.getTop());
            ObjectAnimator hoverViewAnimator = ObjectAnimator.ofObject(this.mHoverCell, "bounds", sBoundEvaluator, this.mHoverCellCurrentBounds);
            hoverViewAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.nhaarman.listviewanimations.widget.DynamicListView.3
                @Override // com.nineoldandroids.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    DynamicListView.this.invalidate();
                }
            });
            hoverViewAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.nhaarman.listviewanimations.widget.DynamicListView.4
                @Override // com.nineoldandroids.animation.AnimatorListenerAdapter, com.nineoldandroids.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animation) {
                    DynamicListView.this.setEnabled(false);
                }

                @Override // com.nineoldandroids.animation.AnimatorListenerAdapter, com.nineoldandroids.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animation) {
                    DynamicListView.this.mAboveItemId = -1L;
                    DynamicListView.this.mMobileItemId = -1L;
                    DynamicListView.this.mBelowItemId = -1L;
                    mobileView.setVisibility(0);
                    DynamicListView.this.mHoverCell = null;
                    DynamicListView.this.setEnabled(true);
                    DynamicListView.this.invalidate();
                    if (DynamicListView.this.mOnItemMovedListener != null) {
                        DynamicListView.this.mOnItemMovedListener.onItemMoved(DynamicListView.this.mLastMovedToIndex - DynamicListView.this.getHeaderViewsCount());
                    }
                }
            });
            hoverViewAnimator.start();
            return;
        }
        touchEventsCancelled();
    }

    private void touchEventsCancelled() {
        View mobileView = getViewForId(this.mMobileItemId);
        if (this.mCellIsMobile) {
            this.mAboveItemId = -1L;
            this.mMobileItemId = -1L;
            this.mBelowItemId = -1L;
            mobileView.setVisibility(0);
            this.mHoverCell = null;
            invalidate();
        }
        this.mCellIsMobile = false;
        this.mIsMobileScrolling = false;
        this.mActivePointerId = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleMobileCellScroll() {
        this.mIsMobileScrolling = handleMobileCellScroll(this.mHoverCellCurrentBounds);
    }

    private boolean handleMobileCellScroll(Rect r) {
        int offset = computeVerticalScrollOffset();
        int height = getHeight();
        int extent = computeVerticalScrollExtent();
        int range = computeVerticalScrollRange();
        int hoverViewTop = r.top;
        int hoverHeight = r.height();
        if (hoverViewTop <= 0 && offset > 0) {
            smoothScrollBy(-this.mSmoothScrollAmountAtEdge, 0);
            return true;
        }
        if (hoverViewTop + hoverHeight < height || offset + extent >= range) {
            return false;
        }
        smoothScrollBy(this.mSmoothScrollAmountAtEdge, 0);
        return true;
    }

    public void setIsParentHorizontalScrollContainer(boolean isParentHorizontalScrollContainer) {
        this.mIsParentHorizontalScrollContainer = this.mResIdOfDynamicTouchChild == 0 && isParentHorizontalScrollContainer;
    }

    public boolean isParentHorizontalScrollContainer() {
        return this.mIsParentHorizontalScrollContainer;
    }

    public void setDynamicTouchChild(int childResId) {
        this.mResIdOfDynamicTouchChild = childResId;
        if (childResId != 0) {
            setIsParentHorizontalScrollContainer(false);
        }
    }

    public void setOnItemMovedListener(OnItemMovedListener onItemMovedListener) {
        this.mOnItemMovedListener = onItemMovedListener;
    }
}
