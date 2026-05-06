package com.nhaarman.listviewanimations.swinginadapters;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.nineoldandroids.animation.Animator;

/* JADX INFO: loaded from: classes.dex */
public abstract class SingleAnimationAdapter extends AnimationAdapter {
    protected abstract Animator getAnimator(ViewGroup viewGroup, View view);

    public SingleAnimationAdapter(BaseAdapter baseAdapter) {
        super(baseAdapter);
    }

    @Override // com.nhaarman.listviewanimations.swinginadapters.AnimationAdapter
    public Animator[] getAnimators(ViewGroup parent, View view) {
        Animator animator = getAnimator(parent, view);
        return new Animator[]{animator};
    }
}
