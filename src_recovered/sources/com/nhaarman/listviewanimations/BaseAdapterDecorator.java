package com.nhaarman.listviewanimations;

import android.database.DataSetObserver;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.BaseAdapter;
import android.widget.SectionIndexer;
import com.nhaarman.listviewanimations.widget.DynamicListView;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseAdapterDecorator extends BaseAdapter implements SectionIndexer, DynamicListView.Swappable, ListViewSetter {
    protected final BaseAdapter mDecoratedBaseAdapter;
    private boolean mIsParentHorizontalScrollContainer;
    private AbsListView mListView;
    private int mResIdTouchChild;

    public BaseAdapterDecorator(BaseAdapter baseAdapter) {
        this.mDecoratedBaseAdapter = baseAdapter;
    }

    @Override // com.nhaarman.listviewanimations.ListViewSetter
    public void setAbsListView(AbsListView listView) {
        this.mListView = listView;
        if (this.mDecoratedBaseAdapter instanceof ListViewSetter) {
            ((ListViewSetter) this.mDecoratedBaseAdapter).setAbsListView(listView);
        }
        if (this.mListView instanceof DynamicListView) {
            DynamicListView dynListView = (DynamicListView) this.mListView;
            dynListView.setIsParentHorizontalScrollContainer(this.mIsParentHorizontalScrollContainer);
            dynListView.setDynamicTouchChild(this.mResIdTouchChild);
        }
    }

    public AbsListView getAbsListView() {
        return this.mListView;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.mDecoratedBaseAdapter.getCount();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.mDecoratedBaseAdapter.getItem(position);
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return this.mDecoratedBaseAdapter.getItemId(position);
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        return this.mDecoratedBaseAdapter.getView(position, convertView, parent);
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean areAllItemsEnabled() {
        return this.mDecoratedBaseAdapter.areAllItemsEnabled();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int position, View convertView, ViewGroup parent) {
        return this.mDecoratedBaseAdapter.getDropDownView(position, convertView, parent);
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int position) {
        return this.mDecoratedBaseAdapter.getItemViewType(position);
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return this.mDecoratedBaseAdapter.getViewTypeCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return this.mDecoratedBaseAdapter.hasStableIds();
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean isEmpty() {
        return this.mDecoratedBaseAdapter.isEmpty();
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean isEnabled(int position) {
        return this.mDecoratedBaseAdapter.isEnabled(position);
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        if (!(this.mDecoratedBaseAdapter instanceof ArrayAdapter)) {
            this.mDecoratedBaseAdapter.notifyDataSetChanged();
        }
    }

    public void notifyDataSetChanged(boolean force) {
        if (force || !(this.mDecoratedBaseAdapter instanceof ArrayAdapter)) {
            this.mDecoratedBaseAdapter.notifyDataSetChanged();
        }
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetInvalidated() {
        this.mDecoratedBaseAdapter.notifyDataSetInvalidated();
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public void registerDataSetObserver(DataSetObserver observer) {
        this.mDecoratedBaseAdapter.registerDataSetObserver(observer);
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public void unregisterDataSetObserver(DataSetObserver observer) {
        this.mDecoratedBaseAdapter.unregisterDataSetObserver(observer);
    }

    @Override // android.widget.SectionIndexer
    public int getPositionForSection(int section) {
        if (this.mDecoratedBaseAdapter instanceof SectionIndexer) {
            return ((SectionIndexer) this.mDecoratedBaseAdapter).getPositionForSection(section);
        }
        return 0;
    }

    @Override // android.widget.SectionIndexer
    public int getSectionForPosition(int position) {
        if (this.mDecoratedBaseAdapter instanceof SectionIndexer) {
            return ((SectionIndexer) this.mDecoratedBaseAdapter).getSectionForPosition(position);
        }
        return 0;
    }

    @Override // android.widget.SectionIndexer
    public Object[] getSections() {
        if (this.mDecoratedBaseAdapter instanceof SectionIndexer) {
            return ((SectionIndexer) this.mDecoratedBaseAdapter).getSections();
        }
        return null;
    }

    public BaseAdapter getDecoratedBaseAdapter() {
        return this.mDecoratedBaseAdapter;
    }

    @Override // com.nhaarman.listviewanimations.widget.DynamicListView.Swappable
    public void swapItems(int positionOne, int positionTwo) {
        if (this.mDecoratedBaseAdapter instanceof DynamicListView.Swappable) {
            ((DynamicListView.Swappable) this.mDecoratedBaseAdapter).swapItems(positionOne, positionTwo);
        }
    }

    public void setIsParentHorizontalScrollContainer(boolean isParentHorizontalScrollContainer) {
        this.mIsParentHorizontalScrollContainer = isParentHorizontalScrollContainer;
        if (this.mListView instanceof DynamicListView) {
            DynamicListView dynListView = (DynamicListView) this.mListView;
            dynListView.setIsParentHorizontalScrollContainer(this.mIsParentHorizontalScrollContainer);
        }
    }

    public boolean isParentHorizontalScrollContainer() {
        return this.mIsParentHorizontalScrollContainer;
    }

    public void setTouchChild(int childResId) {
        this.mResIdTouchChild = childResId;
        if (this.mListView instanceof DynamicListView) {
            DynamicListView dynListView = (DynamicListView) this.mListView;
            dynListView.setDynamicTouchChild(this.mResIdTouchChild);
        }
    }

    public int getTouchChild() {
        return this.mResIdTouchChild;
    }
}
