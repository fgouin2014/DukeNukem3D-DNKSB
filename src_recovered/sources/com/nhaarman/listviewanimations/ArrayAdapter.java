package com.nhaarman.listviewanimations;

import android.widget.BaseAdapter;
import android.widget.Filter;
import com.nhaarman.listviewanimations.itemmanipulation.AnimateAdditionAdapter;
import com.nhaarman.listviewanimations.widget.DynamicListView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class ArrayAdapter<T> extends BaseAdapter implements List<T>, DynamicListView.Swappable, AnimateAdditionAdapter.Insertable<T> {
    private BaseAdapter mDataSetChangedSlavedAdapter;
    private ArrayAdapter<T>.ArrayFilter mFilter;
    protected List<T> mItems;
    private final Object mLock;
    private ArrayList<T> mOriginalValues;

    public ArrayAdapter() {
        this(null);
    }

    public ArrayAdapter(List<T> objects) {
        this(objects, false);
    }

    public ArrayAdapter(List<T> objects, boolean copyList) {
        this.mLock = new Object();
        if (objects != null) {
            if (copyList) {
                this.mItems = new ArrayList(objects);
                return;
            } else {
                this.mItems = objects;
                return;
            }
        }
        this.mItems = new ArrayList();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.mItems.size();
    }

    @Override // android.widget.Adapter
    public T getItem(int location) {
        return this.mItems.get(location);
    }

    @Override // android.widget.Adapter
    public long getItemId(int location) {
        return location;
    }

    @Override // java.util.List, java.util.Collection
    public boolean add(T object) {
        boolean result = this.mItems.add(object);
        notifyDataSetChanged();
        return result;
    }

    @Override // java.util.List, com.nhaarman.listviewanimations.itemmanipulation.AnimateAdditionAdapter.Insertable
    public void add(int location, T object) {
        this.mItems.add(location, object);
        notifyDataSetChanged();
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(Collection<? extends T> collection) {
        boolean result = this.mItems.addAll(collection);
        notifyDataSetChanged();
        return result;
    }

    public boolean addAll(T... objects) {
        boolean result = Collections.addAll(this.mItems, objects);
        notifyDataSetChanged();
        return result;
    }

    @Override // java.util.List
    public boolean addAll(int location, Collection<? extends T> objects) {
        boolean result = this.mItems.addAll(location, objects);
        notifyDataSetChanged();
        return result;
    }

    public void addAll(int location, T... objects) {
        for (int i = location; i < objects.length + location; i++) {
            this.mItems.add(i, objects[i]);
        }
        notifyDataSetChanged();
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
        this.mItems.clear();
        notifyDataSetChanged();
    }

    @Override // java.util.List, java.util.Collection
    public boolean contains(Object object) {
        return this.mItems.contains(object);
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(Collection<?> collection) {
        return this.mItems.containsAll(collection);
    }

    @Override // java.util.List
    public T get(int location) {
        return this.mItems.get(location);
    }

    @Override // java.util.List
    public T set(int location, T object) {
        T result = this.mItems.set(location, object);
        notifyDataSetChanged();
        return result;
    }

    @Override // java.util.List, java.util.Collection
    public int size() {
        return this.mItems.size();
    }

    @Override // java.util.List
    public List<T> subList(int start, int end) {
        return this.mItems.subList(start, end);
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return this.mItems.toArray();
    }

    @Override // java.util.List, java.util.Collection
    public <T1> T1[] toArray(T1[] t1Arr) {
        return (T1[]) this.mItems.toArray(t1Arr);
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Object object) {
        boolean result = this.mItems.remove(object);
        notifyDataSetChanged();
        return result;
    }

    @Override // java.util.List
    public T remove(int location) {
        T result = this.mItems.remove(location);
        notifyDataSetChanged();
        return result;
    }

    public Collection<T> removePositions(Collection<Integer> locations) {
        ArrayList<T> removedItems = new ArrayList<>();
        ArrayList<Integer> locationsList = new ArrayList<>(locations);
        Collections.sort(locationsList);
        Collections.reverse(locationsList);
        Iterator<Integer> it = locationsList.iterator();
        while (it.hasNext()) {
            int location = it.next().intValue();
            removedItems.add(this.mItems.remove(location));
        }
        notifyDataSetChanged();
        return removedItems;
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(Collection<?> objects) {
        boolean result = this.mItems.removeAll(objects);
        notifyDataSetChanged();
        return result;
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(Collection<?> objects) {
        boolean result = this.mItems.retainAll(objects);
        notifyDataSetChanged();
        return result;
    }

    @Override // java.util.List
    public int indexOf(Object object) {
        return this.mItems.indexOf(object);
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public Iterator<T> iterator() {
        return this.mItems.iterator();
    }

    @Override // java.util.List
    public int lastIndexOf(Object object) {
        return this.mItems.lastIndexOf(object);
    }

    @Override // java.util.List
    public ListIterator<T> listIterator() {
        return this.mItems.listIterator();
    }

    @Override // java.util.List
    public ListIterator<T> listIterator(int location) {
        return this.mItems.listIterator(location);
    }

    @Override // com.nhaarman.listviewanimations.widget.DynamicListView.Swappable
    public void swapItems(int locationOne, int locationTwo) {
        T temp = getItem(locationOne);
        set(locationOne, getItem(locationTwo));
        set(locationTwo, temp);
    }

    public void propagateNotifyDataSetChanged(BaseAdapter slavedAdapter) {
        this.mDataSetChangedSlavedAdapter = slavedAdapter;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
        if (this.mDataSetChangedSlavedAdapter != null) {
            this.mDataSetChangedSlavedAdapter.notifyDataSetChanged();
        }
    }

    public Filter getFilter() {
        if (this.mFilter == null) {
            this.mFilter = new ArrayFilter();
        }
        return this.mFilter;
    }

    private class ArrayFilter extends Filter {
        private ArrayFilter() {
        }

        @Override // android.widget.Filter
        protected Filter.FilterResults performFiltering(CharSequence prefix) {
            ArrayList<T> list;
            ArrayList<T> values;
            Filter.FilterResults results = new Filter.FilterResults();
            if (ArrayAdapter.this.mOriginalValues == null) {
                synchronized (ArrayAdapter.this.mLock) {
                    ArrayAdapter.this.mOriginalValues = new ArrayList(ArrayAdapter.this.mItems);
                }
            }
            if (prefix == null || prefix.length() == 0) {
                synchronized (ArrayAdapter.this.mLock) {
                    list = new ArrayList<>(ArrayAdapter.this.mOriginalValues);
                }
                results.values = list;
                results.count = list.size();
            } else {
                String prefixString = prefix.toString().toLowerCase();
                synchronized (ArrayAdapter.this.mLock) {
                    values = new ArrayList<>(ArrayAdapter.this.mOriginalValues);
                }
                int count = values.size();
                ArrayList<T> newValues = new ArrayList<>();
                for (int i = 0; i < count; i++) {
                    T value = values.get(i);
                    String valueText = value.toString().toLowerCase();
                    if (valueText.startsWith(prefixString)) {
                        newValues.add(value);
                    } else {
                        String[] words = valueText.split(" ");
                        int wordCount = words.length;
                        int k = 0;
                        while (true) {
                            if (k >= wordCount) {
                                break;
                            }
                            if (!words[k].startsWith(prefixString)) {
                                k++;
                            } else {
                                newValues.add(value);
                                break;
                            }
                        }
                    }
                }
                results.values = newValues;
                results.count = newValues.size();
            }
            return results;
        }

        @Override // android.widget.Filter
        protected void publishResults(CharSequence constraint, Filter.FilterResults results) {
            ArrayAdapter.this.mItems = (List) results.values;
            if (results.count > 0) {
                ArrayAdapter.this.notifyDataSetChanged();
            } else {
                ArrayAdapter.this.notifyDataSetInvalidated();
            }
        }
    }
}
