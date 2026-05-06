package com.google.appinventor.components.runtime;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Environment;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import android.util.LruCache;

/* JADX INFO: loaded from: classes.dex */
public class TypefaceSpan extends MetricAffectingSpan {
    private static LruCache<String, Typeface> sTypefaceCache = new LruCache<>(12);
    private Typeface mTypeface;

    public TypefaceSpan(Context context, Boolean isRepl, String typefaceName) {
        if (isRepl.booleanValue()) {
            String path = Environment.getExternalStorageDirectory().getAbsolutePath() + "/AppInventor/assets/" + typefaceName;
            this.mTypeface = Typeface.createFromFile(path);
        } else {
            this.mTypeface = Typeface.createFromAsset(context.getApplicationContext().getAssets(), typefaceName);
        }
    }

    @Override // android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint p) {
        p.setTypeface(this.mTypeface);
        p.setFlags(p.getFlags() | 128);
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint tp) {
        tp.setTypeface(this.mTypeface);
        tp.setFlags(tp.getFlags() | 128);
    }
}
