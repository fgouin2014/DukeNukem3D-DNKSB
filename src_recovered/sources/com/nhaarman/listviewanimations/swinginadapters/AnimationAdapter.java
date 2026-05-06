package com.nhaarman.listviewanimations.swinginadapters;

import android.annotation.SuppressLint;
import android.os.Build;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.GridView;
import com.nhaarman.listviewanimations.BaseAdapterDecorator;
import com.nineoldandroids.animation.Animator;
import com.nineoldandroids.animation.AnimatorSet;
import com.nineoldandroids.animation.ObjectAnimator;
import com.nineoldandroids.view.ViewHelper;

/* JADX INFO: loaded from: classes.dex */
public abstract class AnimationAdapter extends BaseAdapterDecorator {
    private static final String ALPHA = "alpha";
    protected static final long DEFAULTANIMATIONDELAYMILLIS = 100;
    protected static final long DEFAULTANIMATIONDURATIONMILLIS = 300;
    private static final long INITIALDELAYMILLIS = 150;
    private long mAnimationDelayMillis;
    private long mAnimationDurationMillis;
    private long mAnimationStartMillis;
    private final SparseArray<Animator> mAnimators;
    private int mFirstAnimatedPosition;
    private boolean mHasParentAnimationAdapter;
    private long mInitialDelayMillis;
    private int mLastAnimatedPosition;
    private boolean mShouldAnimate;

    public abstract Animator[] getAnimators(ViewGroup viewGroup, View view);

    public AnimationAdapter(BaseAdapter baseAdapter) {
        super(baseAdapter);
        this.mShouldAnimate = true;
        this.mInitialDelayMillis = INITIALDELAYMILLIS;
        this.mAnimationDelayMillis = DEFAULTANIMATIONDELAYMILLIS;
        this.mAnimationDurationMillis = DEFAULTANIMATIONDURATIONMILLIS;
        this.mAnimators = new SparseArray<>();
        this.mAnimationStartMillis = -1L;
        this.mFirstAnimatedPosition = -1;
        this.mLastAnimatedPosition = -1;
        if (baseAdapter instanceof AnimationAdapter) {
            ((AnimationAdapter) baseAdapter).setHasParentAnimationAdapter(true);
        }
    }

    public void reset() {
        this.mAnimators.clear();
        this.mFirstAnimatedPosition = -1;
        this.mLastAnimatedPosition = -1;
        this.mAnimationStartMillis = -1L;
        this.mShouldAnimate = true;
        if (getDecoratedBaseAdapter() instanceof AnimationAdapter) {
            ((AnimationAdapter) getDecoratedBaseAdapter()).reset();
        }
    }

    public void setShouldAnimate(boolean shouldAnimate) {
        this.mShouldAnimate = shouldAnimate;
    }

    public void setShouldAnimateFromPosition(int position) {
        this.mShouldAnimate = true;
        this.mFirstAnimatedPosition = position - 1;
        this.mLastAnimatedPosition = position - 1;
    }

    public void setShouldAnimateNotVisible() {
        if (getAbsListView() == null) {
            throw new IllegalStateException("Call setListView() on this AnimationAdapter before setShouldAnimateNotVisible()!");
        }
        this.mShouldAnimate = true;
        this.mFirstAnimatedPosition = getAbsListView().getLastVisiblePosition();
        this.mLastAnimatedPosition = getAbsListView().getLastVisiblePosition();
    }

    @Override // com.nhaarman.listviewanimations.BaseAdapterDecorator, android.widget.Adapter
    public final View getView(int position, View convertView, ViewGroup parent) {
        if (!this.mHasParentAnimationAdapter) {
            if (getAbsListView() == null) {
                throw new IllegalStateException("Call setListView() on this AnimationAdapter before setAdapter()!");
            }
            if (convertView != null) {
                cancelExistingAnimation(convertView);
            }
        }
        View itemView = super.getView(position, convertView, parent);
        if (!this.mHasParentAnimationAdapter) {
            animateViewIfNecessary(position, itemView, parent);
        }
        return itemView;
    }

    private void cancelExistingAnimation(View convertView) {
        int hashCode = convertView.hashCode();
        Animator animator = this.mAnimators.get(hashCode);
        if (animator != null) {
            animator.end();
            this.mAnimators.remove(hashCode);
        }
    }

    private void animateViewIfNecessary(int position, View view, ViewGroup parent) {
        boolean isMeasuringGridViewItem = (getAbsListView() instanceof GridView) && parent.getHeight() == 0;
        if (position > this.mLastAnimatedPosition && this.mShouldAnimate && !isMeasuringGridViewItem) {
            if (this.mFirstAnimatedPosition == -1) {
                this.mFirstAnimatedPosition = position;
            }
            animateView(parent, view);
            this.mLastAnimatedPosition = position;
        }
    }

    private void animateView(ViewGroup parent, View view) {
        Animator[] childAnimators;
        if (this.mAnimationStartMillis == -1) {
            this.mAnimationStartMillis = System.currentTimeMillis();
        }
        ViewHelper.setAlpha(view, 0.0f);
        if (this.mDecoratedBaseAdapter instanceof AnimationAdapter) {
            childAnimators = ((AnimationAdapter) this.mDecoratedBaseAdapter).getAnimators(parent, view);
        } else {
            childAnimators = new Animator[0];
        }
        Animator[] animators = getAnimators(parent, view);
        Animator alphaAnimator = ObjectAnimator.ofFloat(view, ALPHA, 0.0f, 1.0f);
        AnimatorSet set = new AnimatorSet();
        set.playTogether(concatAnimators(childAnimators, animators, alphaAnimator));
        set.setStartDelay(calculateAnimationDelay());
        set.setDuration(getAnimationDurationMillis());
        set.start();
        this.mAnimators.put(view.hashCode(), set);
    }

    private Animator[] concatAnimators(Animator[] childAnimators, Animator[] animators, Animator alphaAnimator) {
        Animator[] allAnimators = new Animator[childAnimators.length + animators.length + 1];
        int i = 0;
        while (i < animators.length) {
            allAnimators[i] = animators[i];
            i++;
        }
        for (Animator childAnimator : childAnimators) {
            allAnimators[i] = childAnimator;
            i++;
        }
        allAnimators[allAnimators.length - 1] = alphaAnimator;
        return allAnimators;
    }

    @SuppressLint({"NewApi"})
    private long calculateAnimationDelay() {
        long delay;
        int lastVisiblePosition = getAbsListView().getLastVisiblePosition();
        int firstVisiblePosition = getAbsListView().getFirstVisiblePosition();
        int numberOfItemsOnScreen = lastVisiblePosition - firstVisiblePosition;
        int numberOfAnimatedItems = this.mLastAnimatedPosition - this.mFirstAnimatedPosition;
        if (numberOfItemsOnScreen + 1 < numberOfAnimatedItems) {
            delay = getAnimationDelayMillis();
            if ((getAbsListView() instanceof GridView) && Build.VERSION.SDK_INT >= 11) {
                delay += ((long) ((this.mLastAnimatedPosition + 1) % ((GridView) getAbsListView()).getNumColumns())) * getAnimationDelayMillis();
            }
        } else {
            long delaySinceStart = ((long) ((this.mLastAnimatedPosition - this.mFirstAnimatedPosition) + 1)) * getAnimationDelayMillis();
            delay = ((this.mAnimationStartMillis + getInitialDelayMillis()) + delaySinceStart) - System.currentTimeMillis();
        }
        return Math.max(0L, delay);
    }

    public void setHasParentAnimationAdapter(boolean hasParentAnimationAdapter) {
        this.mHasParentAnimationAdapter = hasParentAnimationAdapter;
    }

    protected long getInitialDelayMillis() {
        return this.mInitialDelayMillis;
    }

    public void setInitialDelayMillis(long delayMillis) {
        this.mInitialDelayMillis = delayMillis;
    }

    protected long getAnimationDelayMillis() {
        return this.mAnimationDelayMillis;
    }

    public void setAnimationDelayMillis(long delayMillis) {
        this.mAnimationDelayMillis = delayMillis;
    }

    protected long getAnimationDurationMillis() {
        return this.mAnimationDurationMillis;
    }

    public void setAnimationDurationMillis(long durationMillis) {
        this.mAnimationDurationMillis = durationMillis;
    }
}
