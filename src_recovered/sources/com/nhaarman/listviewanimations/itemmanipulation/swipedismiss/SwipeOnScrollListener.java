package com.nhaarman.listviewanimations.itemmanipulation.swipedismiss;

import android.widget.AbsListView;

/* JADX INFO: loaded from: classes.dex */
public class SwipeOnScrollListener implements AbsListView.OnScrollListener {
    private SwipeDismissListViewTouchListener mTouchListener;

    public void setTouchListener(SwipeDismissListViewTouchListener touchListener) {
        this.mTouchListener = touchListener;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView view, int scrollState) {
        if (scrollState != 0) {
            this.mTouchListener.disallowSwipe();
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
    }
}
