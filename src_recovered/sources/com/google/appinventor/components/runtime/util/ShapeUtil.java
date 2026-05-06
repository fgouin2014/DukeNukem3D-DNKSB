package com.google.appinventor.components.runtime.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.LightingColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.Drawable;
import com.google.appinventor.components.runtime.Component;

/* JADX INFO: loaded from: classes.dex */
public class ShapeUtil {
    public Bitmap transformImage(Context context, Bitmap original, Bitmap mask) {
        Bitmap bitmap = Bitmap.createBitmap(original.getWidth(), original.getHeight(), Bitmap.Config.ARGB_8888);
        int size = Math.max(original.getWidth(), original.getHeight());
        Bitmap maskNew = Bitmap.createScaledBitmap(mask, size, size, true);
        Canvas canvas = new Canvas(bitmap);
        canvas.drawBitmap(original, 0.0f, 0.0f, (Paint) null);
        Paint maskPaint = new Paint();
        maskPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        maskPaint.setStrokeWidth(convertDpToDensity(context, 55));
        maskPaint.setColor(-65536);
        canvas.drawBitmap(maskNew, 0.0f, 0.0f, maskPaint);
        return bitmap;
    }

    public Bitmap setImageEffect(Bitmap original, ShapeStyle shapeStyle) {
        Bitmap bitmap = Bitmap.createBitmap(original.getWidth(), original.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);
        Paint paint = new Paint();
        if (shapeStyle.equals(ShapeStyle.RED)) {
            paint.setColorFilter(new LightingColorFilter(-65536, 0));
        } else if (shapeStyle.equals(ShapeStyle.BROWN)) {
            paint.setColorFilter(new LightingColorFilter(-256, 0));
        } else if (shapeStyle.equals(ShapeStyle.GREEN)) {
            paint.setColorFilter(new LightingColorFilter(Component.COLOR_GREEN, 0));
        } else if (shapeStyle.equals(ShapeStyle.BLUE)) {
            paint.setColorFilter(new LightingColorFilter(Component.COLOR_BLUE, 0));
        } else if (shapeStyle.equals(ShapeStyle.SEPIA) || shapeStyle.equals(ShapeStyle.BINARY) || shapeStyle.equals(ShapeStyle.INVERT) || shapeStyle.equals(ShapeStyle.BLUE) || shapeStyle.equals(ShapeStyle.PINK) || shapeStyle.equals(ShapeStyle.BW)) {
            paint.setColorFilter(new ColorMatrixColorFilter(getColorMatrixGray(shapeStyle)));
        }
        canvas.drawBitmap(original, 0.0f, 0.0f, paint);
        return bitmap;
    }

    private ColorMatrix getColorMatrixGray(ShapeStyle shapeStyle) {
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(0.0f);
        if (shapeStyle.equals(ShapeStyle.SEPIA)) {
            ColorMatrix colorScale = new ColorMatrix();
            colorScale.setScale(1.0f, 1.0f, 0.8f, 1.0f);
            colorMatrix.postConcat(colorScale);
            return colorMatrix;
        }
        if (shapeStyle.equals(ShapeStyle.BINARY)) {
            ColorMatrix threshold = new ColorMatrix(new float[]{255.0f, 0.0f, 0.0f, 1.0f, -32640.0f, 0.0f, 255.0f, 0.0f, 1.0f, -32640.0f, 0.0f, 0.0f, 255.0f, 1.0f, -32640.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
            colorMatrix.postConcat(threshold);
            return colorMatrix;
        }
        if (shapeStyle.equals(ShapeStyle.INVERT)) {
            return new ColorMatrix(new float[]{-1.0f, 0.0f, 0.0f, 0.0f, 255.0f, 0.0f, -1.0f, 0.0f, 0.0f, 255.0f, 0.0f, 0.0f, -1.0f, 0.0f, 255.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
        }
        if (shapeStyle.equals(ShapeStyle.PINK)) {
            return new ColorMatrix(new float[]{0.0f, 0.0f, 0.0f, 0.0f, 255.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.2f, 0.0f, 0.0f, 0.0f, 50.0f, 0.2f, 0.2f, 0.2f, 0.0f, -20.0f});
        }
        if (shapeStyle.equals(ShapeStyle.BLUE)) {
            return new ColorMatrix(new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.3f, 0.0f, 0.0f, 0.0f, 50.0f, 0.0f, 0.0f, 0.0f, 0.0f, 255.0f, 0.2f, 0.4f, 0.4f, 0.0f, -30.0f});
        }
        return colorMatrix;
    }

    protected int convertDpToDensity(Context context, int value) {
        double density = context.getResources().getDisplayMetrics().density;
        double pixels = ((double) value) * density;
        return (int) pixels;
    }

    public Bitmap convertToBitmap(Drawable drawable) {
        Bitmap mutableBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(mutableBitmap);
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        drawable.draw(canvas);
        return mutableBitmap;
    }
}
