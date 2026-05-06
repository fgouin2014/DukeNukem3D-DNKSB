package com.google.appinventor.components.runtime;

import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.PropertyCategory;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.annotations.UsesAssets;
import com.google.appinventor.components.annotations.UsesPermissions;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.common.PropertyTypeConstants;
import com.google.appinventor.components.runtime.errors.IllegalArgumentError;
import com.google.appinventor.components.runtime.util.AnimationUtil;
import com.google.appinventor.components.runtime.util.ErrorMessages;
import com.google.appinventor.components.runtime.util.HoneycombUtil;
import com.google.appinventor.components.runtime.util.MediaUtil;
import com.google.appinventor.components.runtime.util.SdkLevel;
import com.google.appinventor.components.runtime.util.ShapeStyle;
import com.google.appinventor.components.runtime.util.ShapeUtil;
import com.google.appinventor.components.runtime.util.ViewUtil;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
@SimpleObject
@UsesAssets(fileNames = "star.png,octagon.png,triangle.png")
@UsesPermissions(permissionNames = "android.permission.INTERNET")
@DesignerComponent(category = ComponentCategory.USERINTERFACE, description = "Component for displaying images.  The picture to display, and other aspects of the Image's appearance, can be specified in the Designer or in the Blocks Editor.", version = 3)
public final class Image extends AndroidViewComponent implements View.OnClickListener, View.OnLongClickListener {
    private String imageEffect;
    private String picturePath;
    private double rotationAngle;
    private int scalingMode;
    private String shape;
    private final ImageView view;

    public Image(ComponentContainer container) {
        super(container);
        this.picturePath = "";
        this.rotationAngle = 0.0d;
        this.scalingMode = 0;
        this.imageEffect = "";
        this.shape = "";
        this.view = new ImageView(container.$context()) { // from class: com.google.appinventor.components.runtime.Image.1
            @Override // android.widget.ImageView, android.view.View
            public boolean verifyDrawable(Drawable dr) {
                super.verifyDrawable(dr);
                return true;
            }
        };
        this.view.setFocusable(true);
        Enabled(true);
        this.view.setOnClickListener(this);
        this.view.setOnLongClickListener(this);
        container.$add(this);
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent
    public View getView() {
        return this.view;
    }

    public ImageView getImageView() {
        return this.view;
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE)
    public String Picture() {
        return this.picturePath;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "", editorType = PropertyTypeConstants.PROPERTY_TYPE_ASSET)
    public void Picture(String path) {
        Drawable drawable;
        if (path == null) {
            path = "";
        }
        this.picturePath = path;
        try {
            drawable = MediaUtil.getBitmapDrawable(this.container.$form(), this.picturePath);
        } catch (IOException e) {
            Log.e("Image", "Unable to load " + this.picturePath);
            drawable = null;
        }
        ViewUtil.setImage(this.view, drawable);
        if (!this.picturePath.isEmpty()) {
            setEffect();
            setShape();
        }
    }

    @SimpleFunction(description = "Applies different effects to Image. Valid effects are: invert, binary, blue, brown, bw, green, pink, red, sepia")
    public void ImageEffect(String effect) {
        this.imageEffect = effect;
        Picture(this.picturePath);
    }

    @SimpleFunction(description = "Transforms the image to specified shape. Valid shapes are: circle, star, triangle, octagon")
    public void ApplyShape(String shape) {
        this.shape = shape.toLowerCase().trim();
        Picture(this.picturePath);
    }

    private Bitmap transformImage(Bitmap original, Bitmap mask) {
        Bitmap bitmap = Bitmap.createBitmap(original.getWidth(), original.getHeight(), Bitmap.Config.ARGB_8888);
        Math.max(original.getWidth(), original.getHeight());
        Bitmap maskNew = Bitmap.createScaledBitmap(mask, original.getWidth(), original.getHeight(), true);
        android.graphics.Canvas canvas = new android.graphics.Canvas(bitmap);
        canvas.drawBitmap(original, 0.0f, 0.0f, (Paint) null);
        Paint maskPaint = new Paint();
        maskPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        canvas.drawBitmap(maskNew, 0.0f, 0.0f, maskPaint);
        return bitmap;
    }

    public Bitmap getRoundedCornerBitmap() {
        Bitmap original = ((BitmapDrawable) this.view.getDrawable()).getBitmap();
        Bitmap output = Bitmap.createBitmap(original.getWidth(), original.getHeight(), Bitmap.Config.ARGB_8888);
        android.graphics.Canvas canvas = new android.graphics.Canvas(output);
        Paint paint = new Paint();
        Rect rect = new Rect(0, 0, original.getWidth(), original.getHeight());
        RectF rectF = new RectF(rect);
        float roundPx = Math.min(original.getWidth(), original.getHeight()) * 0.8f;
        paint.setAntiAlias(true);
        canvas.drawARGB(0, 0, 0, 0);
        paint.setColor(-12434878);
        canvas.drawRoundRect(rectF, roundPx, roundPx, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(original, rect, rect, paint);
        return output;
    }

    private void setEffect() {
        Bitmap bitmap;
        try {
            bitmap = new ShapeUtil().convertToBitmap(this.view.getDrawable());
            switch (this.imageEffect.toLowerCase().trim()) {
                case "invert":
                    this.view.setImageBitmap(new ShapeUtil().setImageEffect(bitmap, ShapeStyle.INVERT));
                    break;
                case "binary":
                    this.view.setImageBitmap(new ShapeUtil().setImageEffect(bitmap, ShapeStyle.BINARY));
                    break;
                case "blue":
                    this.view.setImageBitmap(new ShapeUtil().setImageEffect(bitmap, ShapeStyle.BLUE));
                    break;
                case "brown":
                    this.view.setImageBitmap(new ShapeUtil().setImageEffect(bitmap, ShapeStyle.BROWN));
                    break;
                case "bw":
                    this.view.setImageBitmap(new ShapeUtil().setImageEffect(bitmap, ShapeStyle.BW));
                    break;
                case "green":
                    this.view.setImageBitmap(new ShapeUtil().setImageEffect(bitmap, ShapeStyle.GREEN));
                    break;
                case "pink":
                    this.view.setImageBitmap(new ShapeUtil().setImageEffect(bitmap, ShapeStyle.PINK));
                    break;
                case "sepia":
                    this.view.setImageBitmap(new ShapeUtil().setImageEffect(bitmap, ShapeStyle.SEPIA));
                    break;
                case "red":
                    this.view.setImageBitmap(new ShapeUtil().setImageEffect(bitmap, ShapeStyle.RED));
                    break;
            }
        } catch (Exception e) {
        }
    }

    private void setShape() {
        Bitmap mask;
        if (!this.shape.isEmpty()) {
            try {
                switch (this.shape) {
                    case "octagon":
                        mask = getBitmapFromAsset("component/octagon.png");
                        break;
                    case "star":
                        mask = getBitmapFromAsset("component/star.png");
                        break;
                    case "triangle":
                        mask = getBitmapFromAsset("component/triangle.png");
                        break;
                    case "circle":
                        this.view.setImageBitmap(getRoundedCornerBitmap());
                        return;
                    default:
                        return;
                }
                Bitmap original = ((BitmapDrawable) this.view.getDrawable()).getBitmap();
                Bitmap transformed = transformImage(original, mask);
                this.view.setImageBitmap(transformed);
            } catch (Exception e) {
            }
        }
    }

    public Bitmap getBitmapFromAsset(String filePath) {
        AssetManager assetManager = this.container.$context().getAssets();
        try {
            InputStream istr = assetManager.open(filePath);
            Bitmap bitmap = BitmapFactory.decodeStream(istr);
            return bitmap;
        } catch (IOException e) {
            return null;
        }
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "0.0", editorType = PropertyTypeConstants.PROPERTY_TYPE_FLOAT)
    public void RotationAngle(double rotationAngle) {
        if (this.rotationAngle != rotationAngle) {
            if (SdkLevel.getLevel() < 11) {
                this.container.$form().dispatchErrorOccurredEvent(this, "RotationAngle", ErrorMessages.ERROR_IMAGE_CANNOT_ROTATE, new Object[0]);
            } else {
                HoneycombUtil.viewSetRotate(this.view, rotationAngle);
                this.rotationAngle = rotationAngle;
            }
        }
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "The angle at which the image picture appears rotated. This rotation does not appear on the designer screen, only on the device.")
    public double RotationAngle() {
        return this.rotationAngle;
    }

    @SimpleProperty(description = "Specifies whether the image should be resized to match the size of the ImageView.")
    @DesignerProperty(defaultValue = "False", editorType = PropertyTypeConstants.PROPERTY_TYPE_BOOLEAN)
    public void ScalePictureToFit(boolean scale) {
        if (scale) {
            this.view.setScaleType(ImageView.ScaleType.FIT_XY);
        } else {
            this.view.setScaleType(ImageView.ScaleType.FIT_CENTER);
        }
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "This is a limited form of animation that can attach a small number of motion types to images.  The allowable motions are ScrollRightSlow, ScrollRight, ScrollRightFast, ScrollLeftSlow, ScrollLeft, ScrollLeftFast, Stop and HyperJump")
    public void Animation(String animation) {
        AnimationUtil.ApplyAnimation(this.view, animation, this.container.$context());
    }

    @SimpleProperty(description = "This property determines how the picture scales according to the Height or Width of the Image. Scale proportionally (0) preserves the picture aspect ratio. Scale to fit (1) matches the Image area, even if the aspect ratio changes.")
    @Deprecated
    public void Scaling(int mode) {
        switch (mode) {
            case 0:
                this.view.setScaleType(ImageView.ScaleType.FIT_CENTER);
                break;
            case 1:
                this.view.setScaleType(ImageView.ScaleType.FIT_XY);
                break;
            default:
                throw new IllegalArgumentError("Illegal scaling mode: " + mode);
        }
        this.scalingMode = mode;
    }

    @SimpleProperty
    public int Scaling() {
        return this.scalingMode;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Click();
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        return LongClick();
    }

    @SimpleEvent(description = "User tapped and released the component.")
    public void Click() {
        EventDispatcher.dispatchEvent(this, "Click", new Object[0]);
    }

    @SimpleEvent(description = "User held the component down.")
    public boolean LongClick() {
        return EventDispatcher.dispatchEvent(this, "LongClick", new Object[0]);
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    public boolean Enabled() {
        return this.view.isEnabled();
    }

    @SimpleProperty(description = "Can be used make component Clickable")
    @DesignerProperty(defaultValue = "True", editorType = PropertyTypeConstants.PROPERTY_TYPE_BOOLEAN)
    public void Enabled(boolean enabled) {
        getView().setEnabled(enabled);
    }
}
