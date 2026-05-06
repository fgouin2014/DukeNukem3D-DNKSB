package com.nhaarman.listviewanimations.itemmanipulation;

import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.BaseAdapter;
import android.widget.ListView;
import android.widget.SpinnerAdapter;
import com.nhaarman.listviewanimations.BaseAdapterDecorator;
import com.nineoldandroids.animation.Animator;
import com.nineoldandroids.animation.AnimatorListenerAdapter;
import com.nineoldandroids.animation.AnimatorSet;
import com.nineoldandroids.animation.ObjectAnimator;
import com.nineoldandroids.animation.ValueAnimator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class AnimateAdditionAdapter<T> extends BaseAdapterDecorator {
    private static final String ALPHA = "alpha";
    private static final long DEFAULT_INSERTION_ANIMATION_MS = 300;
    private static final long DEFAULT_SCROLLDOWN_ANIMATION_MS = 300;
    private final InsertQueue<T> mInsertQueue;
    private final Insertable<T> mInsertable;
    private long mInsertionAnimationDurationMs;
    private long mScrolldownAnimationDurationMs;
    private boolean mShouldAnimateDown;

    public interface Insertable<T> {
        void add(int i, T t);
    }

    public AnimateAdditionAdapter(BaseAdapter baseAdapter) {
        super(baseAdapter);
        this.mShouldAnimateDown = true;
        this.mInsertionAnimationDurationMs = 300L;
        this.mScrolldownAnimationDurationMs = 300L;
        SpinnerAdapter rootAdapter = getRootAdapter();
        if (!(rootAdapter instanceof Insertable)) {
            throw new IllegalArgumentException("BaseAdapter should implement Insertable!");
        }
        this.mInsertable = (Insertable) rootAdapter;
        this.mInsertQueue = new InsertQueue<>(this.mInsertable);
    }

    private BaseAdapter getRootAdapter() {
        BaseAdapter adapter = getDecoratedBaseAdapter();
        while (adapter instanceof BaseAdapterDecorator) {
            adapter = ((BaseAdapterDecorator) adapter).getDecoratedBaseAdapter();
        }
        return adapter;
    }

    @Override // com.nhaarman.listviewanimations.BaseAdapterDecorator, com.nhaarman.listviewanimations.ListViewSetter
    @Deprecated
    public void setAbsListView(AbsListView listView) {
        if (!(listView instanceof ListView)) {
            throw new IllegalArgumentException("AnimateAdditionAdapter requires a ListView instance!");
        }
        super.setAbsListView(listView);
    }

    public void setListView(ListView listView) {
        super.setAbsListView(listView);
    }

    public void setShouldAnimateDown(boolean shouldAnimateDown) {
        this.mShouldAnimateDown = shouldAnimateDown;
    }

    public void setScrolldownAnimationDuration(long scrolldownAnimationDurationMs) {
        this.mScrolldownAnimationDurationMs = scrolldownAnimationDurationMs;
    }

    public void setInsertionAnimationDuration(long insertionAnimationDurationMs) {
        this.mInsertionAnimationDurationMs = insertionAnimationDurationMs;
    }

    public void insert(int index, T item) {
        insert(new Pair<>(Integer.valueOf(index), item));
    }

    public void insert(Pair<Integer, T>... indexItemPairs) {
        insert(Arrays.asList(indexItemPairs));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void insert(List<Pair<Integer, T>> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int measuredHeight = 0;
        int i = 0;
        for (Pair<Integer, T> pair : list) {
            if (getAbsListView().getFirstVisiblePosition() > ((Integer) pair.first).intValue()) {
                int iIntValue = ((Integer) pair.first).intValue();
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    if (iIntValue >= ((Integer) it.next()).intValue()) {
                        iIntValue++;
                    }
                }
                this.mInsertable.add(iIntValue, pair.second);
                arrayList2.add(Integer.valueOf(iIntValue));
                i++;
                if (this.mShouldAnimateDown) {
                    View view = getView(((Integer) pair.first).intValue(), null, getAbsListView());
                    view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                    measuredHeight -= view.getMeasuredHeight();
                }
            } else if (getAbsListView().getLastVisiblePosition() >= ((Integer) pair.first).intValue()) {
                int iIntValue2 = ((Integer) pair.first).intValue();
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    if (iIntValue2 >= ((Integer) it2.next()).intValue()) {
                        iIntValue2++;
                    }
                }
                arrayList.add(new Pair(Integer.valueOf(iIntValue2), pair.second));
            } else {
                int iIntValue3 = ((Integer) pair.first).intValue();
                Iterator it3 = arrayList2.iterator();
                while (it3.hasNext()) {
                    if (iIntValue3 >= ((Integer) it3.next()).intValue()) {
                        iIntValue3++;
                    }
                }
                Iterator it4 = arrayList3.iterator();
                while (it4.hasNext()) {
                    if (iIntValue3 >= ((Integer) it4.next()).intValue()) {
                        iIntValue3++;
                    }
                }
                arrayList3.add(Integer.valueOf(iIntValue3));
                this.mInsertable.add(iIntValue3, pair.second);
            }
        }
        if (this.mShouldAnimateDown) {
            getAbsListView().smoothScrollBy(measuredHeight, (int) (this.mScrolldownAnimationDurationMs * ((long) i)));
        }
        this.mInsertQueue.insert(arrayList);
        ((ListView) getAbsListView()).setSelectionFromTop(getAbsListView().getFirstVisiblePosition() + i, getAbsListView().getChildAt(0).getTop());
    }

    @Override // com.nhaarman.listviewanimations.BaseAdapterDecorator, android.widget.Adapter
    public View getView(final int position, View convertView, ViewGroup parent) {
        final View view = super.getView(position, convertView, parent);
        if (this.mInsertQueue.getActiveIndexes().contains(Integer.valueOf(position))) {
            int widthMeasureSpec = View.MeasureSpec.makeMeasureSpec(-1, Integer.MIN_VALUE);
            int heightMeasureSpec = View.MeasureSpec.makeMeasureSpec(-2, Integer.MIN_VALUE);
            view.measure(widthMeasureSpec, heightMeasureSpec);
            int originalHeight = view.getMeasuredHeight();
            ValueAnimator heightAnimator = ValueAnimator.ofInt(1, originalHeight);
            heightAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.nhaarman.listviewanimations.itemmanipulation.AnimateAdditionAdapter.1
                @Override // com.nineoldandroids.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator animation) {
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    layoutParams.height = ((Integer) animation.getAnimatedValue()).intValue();
                    view.setLayoutParams(layoutParams);
                }
            });
            ObjectAnimator alphaAnimator = ObjectAnimator.ofFloat(view, ALPHA, 0.0f, 1.0f);
            AnimatorSet animatorSet = new AnimatorSet();
            Animator[] customAnimators = getAdditionalAnimators(view, parent);
            Animator[] animators = new Animator[customAnimators.length + 2];
            animators[0] = heightAnimator;
            animators[1] = alphaAnimator;
            System.arraycopy(customAnimators, 0, animators, 2, customAnimators.length);
            animatorSet.playTogether(animators);
            animatorSet.setDuration(this.mInsertionAnimationDurationMs);
            animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.nhaarman.listviewanimations.itemmanipulation.AnimateAdditionAdapter.2
                @Override // com.nineoldandroids.animation.AnimatorListenerAdapter, com.nineoldandroids.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animation) {
                    AnimateAdditionAdapter.this.mInsertQueue.removeActiveIndex(position);
                }
            });
            animatorSet.start();
        }
        return view;
    }

    protected Animator[] getAdditionalAnimators(View view, ViewGroup parent) {
        return new Animator[0];
    }
}
