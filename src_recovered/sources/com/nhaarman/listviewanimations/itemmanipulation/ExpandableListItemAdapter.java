package com.nhaarman.listviewanimations.itemmanipulation;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.nhaarman.listviewanimations.ArrayAdapter;
import com.nhaarman.listviewanimations.ListViewSetter;
import com.nhaarman.listviewanimations.util.AdapterViewUtil;
import com.nineoldandroids.animation.Animator;
import com.nineoldandroids.animation.AnimatorListenerAdapter;
import com.nineoldandroids.animation.ValueAnimator;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class ExpandableListItemAdapter<T> extends ArrayAdapter<T> implements ListViewSetter {
    private static final int DEFAULTCONTENTPARENTRESID = 10001;
    private static final int DEFAULTTITLEPARENTRESID = 10000;
    private AbsListView mAbsListView;
    private int mActionViewResId;
    private final int mContentParentResId;
    private final Context mContext;
    private ExpandCollapseListener mExpandCollapseListener;
    private final List<Long> mExpandedIds;
    private int mLimit;
    private final int mTitleParentResId;
    private int mViewLayoutResId;

    public abstract View getContentView(int i, View view, ViewGroup viewGroup);

    public abstract View getTitleView(int i, View view, ViewGroup viewGroup);

    public ExpandableListItemAdapter(Context context) {
        this(context, null);
    }

    public ExpandableListItemAdapter(Context context, List<T> items) {
        super(items);
        this.mContext = context;
        this.mTitleParentResId = DEFAULTTITLEPARENTRESID;
        this.mContentParentResId = DEFAULTCONTENTPARENTRESID;
        this.mExpandedIds = new ArrayList();
    }

    public ExpandableListItemAdapter(Context context, int layoutResId, int titleParentResId, int contentParentResId) {
        this(context, layoutResId, titleParentResId, contentParentResId, null);
    }

    public ExpandableListItemAdapter(Context context, int layoutResId, int titleParentResId, int contentParentResId, List<T> items) {
        super(items);
        this.mContext = context;
        this.mViewLayoutResId = layoutResId;
        this.mTitleParentResId = titleParentResId;
        this.mContentParentResId = contentParentResId;
        this.mExpandedIds = new ArrayList();
    }

    @Override // com.nhaarman.listviewanimations.ListViewSetter
    public void setAbsListView(AbsListView listView) {
        this.mAbsListView = listView;
    }

    public void setActionViewResId(int resId) {
        this.mActionViewResId = resId;
    }

    public void setLimit(int limit) {
        this.mLimit = limit;
        this.mExpandedIds.clear();
        notifyDataSetChanged();
    }

    public void setExpandCollapseListener(ExpandCollapseListener expandCollapseListener) {
        this.mExpandCollapseListener = expandCollapseListener;
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder viewHolder;
        ViewGroup view = (ViewGroup) convertView;
        if (view == null) {
            view = createView(parent);
            viewHolder = new ViewHolder();
            viewHolder.titleParent = (ViewGroup) view.findViewById(this.mTitleParentResId);
            viewHolder.contentParent = (ViewGroup) view.findViewById(this.mContentParentResId);
            view.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) view.getTag();
        }
        View titleView = getTitleView(position, viewHolder.titleView, viewHolder.titleParent);
        if (titleView != viewHolder.titleView) {
            viewHolder.titleParent.removeAllViews();
            viewHolder.titleParent.addView(titleView);
            if (this.mActionViewResId == 0) {
                view.setOnClickListener(new TitleViewOnClickListener(viewHolder.contentParent));
            } else {
                view.findViewById(this.mActionViewResId).setOnClickListener(new TitleViewOnClickListener(viewHolder.contentParent));
            }
        }
        viewHolder.titleView = titleView;
        View contentView = getContentView(position, viewHolder.contentView, viewHolder.contentParent);
        if (contentView != viewHolder.contentView) {
            viewHolder.contentParent.removeAllViews();
            viewHolder.contentParent.addView(contentView);
        }
        viewHolder.contentView = contentView;
        viewHolder.contentParent.setVisibility(this.mExpandedIds.contains(Long.valueOf(getItemId(position))) ? 0 : 8);
        viewHolder.contentParent.setTag(Long.valueOf(getItemId(position)));
        ViewGroup.LayoutParams layoutParams = viewHolder.contentParent.getLayoutParams();
        layoutParams.height = -2;
        viewHolder.contentParent.setLayoutParams(layoutParams);
        return view;
    }

    private ViewGroup createView(ViewGroup parent) {
        if (this.mViewLayoutResId == 0) {
            ViewGroup view = new RootView(this.mContext);
            return view;
        }
        ViewGroup view2 = (ViewGroup) LayoutInflater.from(this.mContext).inflate(this.mViewLayoutResId, parent, false);
        return view2;
    }

    public boolean isExpanded(int position) {
        long itemId = getItemId(position);
        return this.mExpandedIds.contains(Long.valueOf(itemId));
    }

    public View getTitleView(int position) {
        View parentView = findViewForPosition(position);
        Object tag = parentView.getTag();
        if (!(tag instanceof ViewHolder)) {
            return null;
        }
        View titleView = ((ViewHolder) tag).titleView;
        return titleView;
    }

    public View getContentView(int position) {
        View parentView = findViewForPosition(position);
        if (parentView == null) {
            return null;
        }
        Object tag = parentView.getTag();
        if (!(tag instanceof ViewHolder)) {
            return null;
        }
        View contentView = ((ViewHolder) tag).contentView;
        return contentView;
    }

    @Override // com.nhaarman.listviewanimations.ArrayAdapter, android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
        Set<Long> removedIds = new HashSet<>(this.mExpandedIds);
        for (int i = 0; i < getCount(); i++) {
            long id = getItemId(i);
            removedIds.remove(Long.valueOf(id));
        }
        this.mExpandedIds.removeAll(removedIds);
    }

    private View getContentParent(int position) {
        View parentView = findViewForPosition(position);
        if (parentView == null) {
            return null;
        }
        Object tag = parentView.getTag();
        if (!(tag instanceof ViewHolder)) {
            return null;
        }
        View contentParent = ((ViewHolder) tag).contentParent;
        return contentParent;
    }

    public void expand(int position) {
        long itemId = getItemId(position);
        if (!this.mExpandedIds.contains(Long.valueOf(itemId))) {
            toggle(position);
        }
    }

    public void collapse(int position) {
        long itemId = getItemId(position);
        if (this.mExpandedIds.contains(Long.valueOf(itemId))) {
            toggle(position);
        }
    }

    private View findViewForPosition(int position) {
        View result = null;
        for (int i = 0; i < this.mAbsListView.getChildCount() && result == null; i++) {
            View childView = this.mAbsListView.getChildAt(i);
            if (AdapterViewUtil.getPositionForView(this.mAbsListView, childView) == position) {
                result = childView;
            }
        }
        return result;
    }

    private int findPositionForId(long id) {
        for (int i = 0; i < getCount(); i++) {
            if (getItemId(i) == id) {
                return i;
            }
        }
        return -1;
    }

    public void toggle(int position) {
        long itemId = getItemId(position);
        boolean isExpanded = this.mExpandedIds.contains(Long.valueOf(itemId));
        View contentParent = getContentParent(position);
        if (contentParent != null) {
            toggle(contentParent);
        }
        if (contentParent == null && isExpanded) {
            this.mExpandedIds.remove(Long.valueOf(itemId));
        } else if (contentParent == null && !isExpanded) {
            this.mExpandedIds.add(Long.valueOf(itemId));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void toggle(View contentParent) {
        boolean isVisible = contentParent.getVisibility() == 0;
        boolean shouldCollapseOther = !isVisible && this.mLimit > 0 && this.mExpandedIds.size() >= this.mLimit;
        if (shouldCollapseOther) {
            Long firstId = this.mExpandedIds.get(0);
            int firstPosition = findPositionForId(firstId.longValue());
            View firstEV = getContentParent(firstPosition);
            if (firstEV != null) {
                ExpandCollapseHelper.animateCollapsing(firstEV);
            }
            this.mExpandedIds.remove(firstId);
            if (this.mExpandCollapseListener != null) {
                this.mExpandCollapseListener.onItemCollapsed(firstPosition);
            }
        }
        Long id = (Long) contentParent.getTag();
        int position = findPositionForId(id.longValue());
        if (isVisible) {
            ExpandCollapseHelper.animateCollapsing(contentParent);
            this.mExpandedIds.remove(id);
            if (this.mExpandCollapseListener != null) {
                this.mExpandCollapseListener.onItemCollapsed(position);
                return;
            }
            return;
        }
        ExpandCollapseHelper.animateExpanding(contentParent, this.mAbsListView);
        this.mExpandedIds.add(id);
        if (this.mExpandCollapseListener != null) {
            this.mExpandCollapseListener.onItemExpanded(position);
        }
    }

    private class TitleViewOnClickListener implements View.OnClickListener {
        private final View mContentParent;

        private TitleViewOnClickListener(View contentParent) {
            this.mContentParent = contentParent;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ExpandableListItemAdapter.this.toggle(this.mContentParent);
        }
    }

    private static class RootView extends LinearLayout {
        private ViewGroup mContentViewGroup;
        private ViewGroup mTitleViewGroup;

        public RootView(Context context) {
            super(context);
            init();
        }

        private void init() {
            setOrientation(1);
            this.mTitleViewGroup = new FrameLayout(getContext());
            this.mTitleViewGroup.setId(ExpandableListItemAdapter.DEFAULTTITLEPARENTRESID);
            addView(this.mTitleViewGroup);
            this.mContentViewGroup = new FrameLayout(getContext());
            this.mContentViewGroup.setId(ExpandableListItemAdapter.DEFAULTCONTENTPARENTRESID);
            addView(this.mContentViewGroup);
        }
    }

    private static class ViewHolder {
        ViewGroup contentParent;
        View contentView;
        ViewGroup titleParent;
        View titleView;

        private ViewHolder() {
        }
    }

    private static class ExpandCollapseHelper {
        private ExpandCollapseHelper() {
        }

        public static void animateCollapsing(final View view) {
            int origHeight = view.getHeight();
            ValueAnimator animator = createHeightAnimator(view, origHeight, 0);
            animator.addListener(new AnimatorListenerAdapter() { // from class: com.nhaarman.listviewanimations.itemmanipulation.ExpandableListItemAdapter.ExpandCollapseHelper.1
                @Override // com.nineoldandroids.animation.AnimatorListenerAdapter, com.nineoldandroids.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator2) {
                    view.setVisibility(8);
                }
            });
            animator.start();
        }

        public static void animateExpanding(final View view, final AbsListView listView) {
            view.setVisibility(0);
            View parent = (View) view.getParent();
            int widthSpec = View.MeasureSpec.makeMeasureSpec((parent.getMeasuredWidth() - parent.getPaddingLeft()) - parent.getPaddingRight(), Integer.MIN_VALUE);
            int heightSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            view.measure(widthSpec, heightSpec);
            ValueAnimator animator = createHeightAnimator(view, 0, view.getMeasuredHeight());
            animator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.nhaarman.listviewanimations.itemmanipulation.ExpandableListItemAdapter.ExpandCollapseHelper.2
                final int listViewBottomPadding;
                final int listViewHeight;
                final View v;

                {
                    this.listViewHeight = listView.getHeight();
                    this.listViewBottomPadding = listView.getPaddingBottom();
                    this.v = ExpandCollapseHelper.findDirectChild(view, listView);
                }

                @Override // com.nineoldandroids.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    int top;
                    int bottom = this.v.getBottom();
                    if (bottom > this.listViewHeight && (top = this.v.getTop()) > 0) {
                        listView.smoothScrollBy(Math.min((bottom - this.listViewHeight) + this.listViewBottomPadding, top), 0);
                    }
                }
            });
            animator.start();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static View findDirectChild(View view, AbsListView listView) {
            View result = view;
            View parent = (View) result.getParent();
            while (parent != listView) {
                result = parent;
                parent = (View) result.getParent();
            }
            return result;
        }

        public static ValueAnimator createHeightAnimator(final View view, int start, int end) {
            ValueAnimator animator = ValueAnimator.ofInt(start, end);
            animator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.nhaarman.listviewanimations.itemmanipulation.ExpandableListItemAdapter.ExpandCollapseHelper.3
                @Override // com.nineoldandroids.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    int value = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    layoutParams.height = value;
                    view.setLayoutParams(layoutParams);
                }
            });
            return animator;
        }
    }
}
