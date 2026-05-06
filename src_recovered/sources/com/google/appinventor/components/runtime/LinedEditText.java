package com.google.appinventor.components.runtime;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.EditText;

/* JADX INFO: loaded from: classes.dex */
public class LinedEditText extends EditText {
    private Paint mPaint;
    private Rect mRect;

    public LinedEditText(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mRect = new Rect();
        this.mPaint = new Paint();
        this.mPaint.setStyle(Paint.Style.STROKE);
        this.mPaint.setColor(-2147483393);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(android.graphics.Canvas canvas) {
        int count = getLineCount();
        Rect r = this.mRect;
        Paint paint = this.mPaint;
        for (int i = 0; i < count; i++) {
            int baseline = getLineBounds(i, r);
            canvas.drawLine(r.left, baseline + 1, r.right, baseline + 1, paint);
        }
        super.onDraw(canvas);
    }
}
