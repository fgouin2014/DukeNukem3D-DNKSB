package com.nhaarman.listviewanimations.swinginadapters.prepared;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.nhaarman.listviewanimations.swinginadapters.AnimationAdapter;
import com.nineoldandroids.animation.Animator;
import com.nineoldandroids.animation.ObjectAnimator;

/* JADX INFO: loaded from: classes.dex */
public class ScaleInAnimationAdapter extends AnimationAdapter {
    private static final float DEFAULTSCALEFROM = 0.8f;
    private static final String SCALE_X = "scaleX";
    private static final String SCALE_Y = "scaleY";
    private final long mAnimationDelayMillis;
    private final long mAnimationDurationMillis;
    private final float mScaleFrom;

    public ScaleInAnimationAdapter(BaseAdapter baseAdapter) {
        this(baseAdapter, DEFAULTSCALEFROM);
    }

    public ScaleInAnimationAdapter(BaseAdapter baseAdapter, float scaleFrom) {
        this(baseAdapter, scaleFrom, 100L, 300L);
    }

    public ScaleInAnimationAdapter(BaseAdapter baseAdapter, float scaleFrom, long animationDelayMillis, long animationDurationMillis) {
        super(baseAdapter);
        this.mScaleFrom = scaleFrom;
        this.mAnimationDelayMillis = animationDelayMillis;
        this.mAnimationDurationMillis = animationDurationMillis;
    }

    @Override // com.nhaarman.listviewanimations.swinginadapters.AnimationAdapter
    protected long getAnimationDelayMillis() {
        return this.mAnimationDelayMillis;
    }

    @Override // com.nhaarman.listviewanimations.swinginadapters.AnimationAdapter
    protected long getAnimationDurationMillis() {
        return this.mAnimationDurationMillis;
    }

    @Override // com.nhaarman.listviewanimations.swinginadapters.AnimationAdapter
    public Animator[] getAnimators(ViewGroup parent, View view) {
        ObjectAnimator scaleX = ObjectAnimator.ofFloat(view, SCALE_X, this.mScaleFrom, 1.0f);
        ObjectAnimator scaleY = ObjectAnimator.ofFloat(view, SCALE_Y, this.mScaleFrom, 1.0f);
        return new ObjectAnimator[]{scaleX, scaleY};
    }
}
