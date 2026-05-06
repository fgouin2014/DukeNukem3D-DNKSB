package com.google.appinventor.components.runtime;

import android.R;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.PropertyCategory;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.common.PropertyTypeConstants;
import com.google.appinventor.components.runtime.util.MediaUtil;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
@DesignerComponent(category = ComponentCategory.USERINTERFACE, description = "A FloatingButton component is a non-visual component that can be shown as floating button on the screen. By default, the button will be at bottom-right of screen. NOTE: For this to work, the Screen Scrollable should be set to true.", iconName = "images/floatingButton.png", nonVisible = true, version = 1)
@SimpleObject
public class FloatingButton extends AndroidNonvisibleComponent implements Component {
    private static final String LOG_TAG = "FloatingButton";
    private Drawable backgroundImageDrawable;
    private ComponentContainer container;
    private Context context;
    private boolean enabled;
    private Builder fabButton;
    private String imagePath;
    private int marginBottom;
    private int marginLeft;
    private int marginRight;
    private int marginTop;
    private FrameLayout.LayoutParams params;
    private int position;
    private ViewGroup rootViewGroup;
    private int size;
    private FloatingActionButton view;
    private Boolean visible;
    static final OvershootInterpolator overshootInterpolator = new OvershootInterpolator();
    static final AccelerateInterpolator accelerateInterpolator = new AccelerateInterpolator();

    public FloatingButton(ComponentContainer container) {
        super(container.$form());
        this.imagePath = "";
        this.enabled = true;
        this.visible = true;
        this.marginLeft = 0;
        this.marginTop = 0;
        this.marginRight = 16;
        this.marginBottom = 16;
        this.size = 32;
        this.position = 0;
        this.container = container;
        this.context = container.$context();
        Log.e(LOG_TAG, "FloatingButton constructor");
        this.fabButton = new Builder(this.context).withDrawable(container.$context().getResources().getDrawable(R.drawable.ic_input_add)).withButtonColor(-1).withGravity(85).withButtonSize(container.$form().convertDpToDensity(this.size)).withMargins(this.marginLeft, this.marginTop, this.marginRight, this.marginBottom);
        this.fabButton.create();
        Enabled(true);
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "If set, user can tap check box to cause action.")
    @DesignerProperty(defaultValue = "True", editorType = PropertyTypeConstants.PROPERTY_TYPE_BOOLEAN)
    public boolean Enabled() {
        return this.enabled;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "True", editorType = PropertyTypeConstants.PROPERTY_TYPE_BOOLEAN)
    public void Enabled(boolean enabled) {
        this.enabled = enabled;
        this.view.setEnabled(enabled);
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "Image to display on button.")
    public String Image() {
        return this.imagePath;
    }

    @SimpleProperty(description = "Specifies the path of the button's image.  If there is both an Image and a BackgroundColor, only the Image will be visible.")
    @DesignerProperty(defaultValue = "", editorType = PropertyTypeConstants.PROPERTY_TYPE_ASSET)
    public void Image(String path) {
        if (!path.equals(this.imagePath)) {
            if (path == null) {
                path = "";
            }
            this.imagePath = path;
            if (this.imagePath.length() > 0) {
                try {
                    this.backgroundImageDrawable = MediaUtil.getBitmapDrawable(this.container.$form(), this.imagePath);
                    this.view.setFloatingActionButtonDrawable(this.backgroundImageDrawable);
                } catch (IOException e) {
                    Log.e(LOG_TAG, "Unable to load " + this.imagePath);
                }
            }
        }
    }

    @SimpleProperty(description = "Specifies the button size. Default is 56 x 56. This would be ideal if your image size is 48 x 48. Always add 8 for button size.")
    @DesignerProperty(defaultValue = "48", editorType = PropertyTypeConstants.PROPERTY_TYPE_NON_NEGATIVE_INTEGER)
    public void ButtonSize(int size) {
        this.size = size;
        this.fabButton.setImageSize(size);
    }

    public void ButtonPosition(int position) {
        this.position = position;
        if (position != 0) {
            if (position != 1) {
                if (position != 2) {
                    if (position != 3) {
                        if (position != 4) {
                            if (position == 5) {
                                this.fabButton.setGravity(81);
                                return;
                            }
                            return;
                        }
                        this.fabButton.setGravity(49);
                        return;
                    }
                    this.fabButton.setGravity(51);
                    return;
                }
                this.fabButton.setGravity(83);
                return;
            }
            this.fabButton.setGravity(53);
            return;
        }
        this.fabButton = this.fabButton.withGravity(85);
    }

    @SimpleEvent(description = "Indicates that the button was pressed down.")
    public void TouchDown() {
        EventDispatcher.dispatchEvent(this, "TouchDown", new Object[0]);
    }

    @SimpleEvent(description = "Indicates that the button has been released.")
    public void TouchUp() {
        EventDispatcher.dispatchEvent(this, "TouchUp", new Object[0]);
    }

    public void MarginLeft(int marginLeft) {
        this.marginLeft = marginLeft;
        this.fabButton = this.fabButton.withMargins(marginLeft, this.marginTop, this.marginRight, this.marginBottom);
    }

    public void MarginTop(int marginTop) {
        this.marginTop = marginTop;
        this.fabButton = this.fabButton.withMargins(this.marginLeft, marginTop, this.marginRight, this.marginBottom);
    }

    @SimpleProperty(description = "Sets up right margin")
    @DesignerProperty(defaultValue = "16", editorType = PropertyTypeConstants.PROPERTY_TYPE_NON_NEGATIVE_INTEGER)
    public void MarginRight(int marginRight) {
        this.marginRight = marginRight;
        this.fabButton = this.fabButton.withMargins(this.marginLeft, this.marginTop, marginRight, this.marginBottom);
    }

    @SimpleProperty(description = "Sets up bottom margins")
    @DesignerProperty(defaultValue = "16", editorType = PropertyTypeConstants.PROPERTY_TYPE_NON_NEGATIVE_INTEGER)
    public void MarginBottom(int marginBottom) {
        this.marginBottom = marginBottom;
        this.fabButton = this.fabButton.withMargins(this.marginLeft, this.marginTop, this.marginRight, marginBottom);
    }

    public void MarginsFromCsvRB(String csvLTRB) {
        Log.e(LOG_TAG, "MarginsFromCsvLTRB");
        String csvLTRB2 = csvLTRB.trim();
        if (csvLTRB2.isEmpty()) {
            csvLTRB2 = "16,16";
        }
        String[] margins = csvLTRB2.replaceAll(" ", "").split(",");
        if (margins.length != 2) {
            this.form.dispatchErrorOccurredEvent(this, "MarginsFromCsvRB", 3000, new Object[0]);
        }
        try {
            this.fabButton.withMargins(0, 0, Integer.valueOf(margins[0]).intValue(), Integer.valueOf(margins[1]).intValue());
        } catch (NumberFormatException e) {
            this.form.dispatchErrorOccurredEvent(this, "MarginsFromCsvLTRB", 3000, new Object[0]);
        }
        this.view.invalidate();
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE)
    public boolean Visible() {
        return this.visible.booleanValue();
    }

    @SimpleProperty(description = "Specifies whether the component should be visible on the screen. Value is true if the component is showing and false if hidden.")
    @DesignerProperty(defaultValue = "True", editorType = PropertyTypeConstants.PROPERTY_TYPE_VISIBILITY)
    public void Visible(Boolean visibility) {
        this.visible = visibility;
        if (!this.visible.booleanValue()) {
            this.view.hideFloatingActionButton();
        } else {
            this.view.showFloatingActionButton();
        }
    }

    @SimpleEvent(description = "User tapped and released the button.")
    public void Click() {
        EventDispatcher.dispatchEvent(this, "Click", new Object[0]);
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = Component.DEFAULT_VALUE_COLOR_NONE, editorType = PropertyTypeConstants.PROPERTY_TYPE_COLOR)
    public void BackgroundColor(int argb) {
        if (this.view != null) {
            this.view.setFloatingActionButtonColor(argb);
        }
    }

    class FloatingActionButton extends View {
        Context context;
        Bitmap mBitmap;
        Paint mButtonPaint;
        Paint mDrawablePaint;
        boolean mHidden;

        public FloatingActionButton(Context context) {
            super(context);
            this.mHidden = false;
            this.context = context;
            init(-1);
            setOnClickListener(new View.OnClickListener() { // from class: com.google.appinventor.components.runtime.FloatingButton.FloatingActionButton.1
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    FloatingButton.this.Click();
                }
            });
            setOnTouchListener(new View.OnTouchListener() { // from class: com.google.appinventor.components.runtime.FloatingButton.FloatingActionButton.2
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent event) {
                    if (event.getAction() == 1) {
                        view.setAlpha(1.0f);
                        FloatingButton.this.TouchUp();
                        return false;
                    }
                    if (event.getAction() == 0) {
                        view.setAlpha(0.6f);
                        FloatingButton.this.TouchDown();
                        return false;
                    }
                    return false;
                }
            });
        }

        public void setFloatingActionButtonColor(int buttonColor) {
            init(buttonColor);
        }

        public void setFloatingActionButtonDrawable(Drawable FloatingActionButtonDrawable) {
            this.mBitmap = ((BitmapDrawable) FloatingActionButtonDrawable).getBitmap();
            invalidate();
        }

        public void init(int buttonColor) {
            setWillNotDraw(false);
            setLayerType(1, null);
            this.mButtonPaint = new Paint(1);
            this.mButtonPaint.setColor(buttonColor);
            this.mButtonPaint.setStyle(Paint.Style.FILL);
            this.mDrawablePaint = new Paint(1);
            invalidate();
        }

        @Override // android.view.View
        protected void onDraw(android.graphics.Canvas canvas) {
            setClickable(true);
            canvas.drawCircle(getWidth() / 2, getHeight() / 2, (float) (((double) getWidth()) / 2.6d), this.mButtonPaint);
            canvas.drawBitmap(this.mBitmap, (getWidth() - this.mBitmap.getWidth()) / 2, (getHeight() - this.mBitmap.getHeight()) / 2, this.mDrawablePaint);
        }

        public void hideFloatingActionButton() {
            if (!this.mHidden) {
                ObjectAnimator scaleX = ObjectAnimator.ofFloat(this, "scaleX", 1.0f, 0.0f);
                ObjectAnimator scaleY = ObjectAnimator.ofFloat(this, "scaleY", 1.0f, 0.0f);
                AnimatorSet animSetXY = new AnimatorSet();
                animSetXY.playTogether(scaleX, scaleY);
                animSetXY.setInterpolator(FloatingButton.accelerateInterpolator);
                animSetXY.setDuration(100L);
                animSetXY.start();
                this.mHidden = true;
                FloatingButton.this.view.setVisibility(8);
                invalidate();
            }
        }

        public void showFloatingActionButton() {
            if (this.mHidden) {
                ObjectAnimator scaleX = ObjectAnimator.ofFloat(this, "scaleX", 0.0f, 1.0f);
                ObjectAnimator scaleY = ObjectAnimator.ofFloat(this, "scaleY", 0.0f, 1.0f);
                AnimatorSet animSetXY = new AnimatorSet();
                animSetXY.playTogether(scaleX, scaleY);
                animSetXY.setInterpolator(FloatingButton.overshootInterpolator);
                animSetXY.setDuration(200L);
                animSetXY.start();
                this.mHidden = false;
                invalidate();
                FloatingButton.this.view.setVisibility(0);
            }
        }

        public boolean isHidden() {
            return this.mHidden;
        }
    }

    public class Builder {
        Drawable drawable;
        int gravity = 85;
        int color = -1;

        public Builder(Context context) {
            FloatingButton.this.params = new FrameLayout.LayoutParams(FloatingButton.this.size, FloatingButton.this.size);
            FloatingButton.this.params.gravity = this.gravity;
        }

        public Builder withGravity(int gravity) {
            this.gravity = gravity;
            return this;
        }

        public Builder withMargins(int left, int top, int right, int bottom) {
            FloatingButton.this.params.setMargins(FloatingButton.this.container.$form().convertDpToDensity(left), FloatingButton.this.container.$form().convertDpToDensity(top), FloatingButton.this.container.$form().convertDpToDensity(right), FloatingButton.this.container.$form().convertDpToDensity(bottom));
            return this;
        }

        public Builder withDrawable(Drawable drawable) {
            this.drawable = drawable;
            return this;
        }

        public Builder withButtonColor(int color) {
            this.color = color;
            return this;
        }

        public Builder withButtonSize(int size) {
            FloatingButton.this.params = new FrameLayout.LayoutParams(size, size);
            return this;
        }

        public void setImageSize(int size) {
            if (FloatingButton.this.params != null) {
                FloatingButton.this.params.height = FloatingButton.this.container.$form().convertDpToDensity(size);
                FloatingButton.this.params.width = FloatingButton.this.container.$form().convertDpToDensity(size);
            }
        }

        public void setGravity(int gravity) {
            if (FloatingButton.this.params != null) {
                FloatingButton.this.params.gravity = gravity;
                FloatingButton.this.view.invalidate();
            }
        }

        public FloatingActionButton create() {
            Log.e(FloatingButton.LOG_TAG, "in create view is: " + (FloatingButton.this.view == null ? "null" : "not null"));
            if (FloatingButton.this.view == null) {
                Log.e(FloatingButton.LOG_TAG, "in create. creating view");
                FloatingButton.this.view = FloatingButton.this.new FloatingActionButton(FloatingButton.this.context);
                FloatingButton.this.view.setFloatingActionButtonColor(this.color);
                FloatingButton.this.view.setFloatingActionButtonDrawable(this.drawable);
                FloatingButton.this.params.gravity = this.gravity;
                FloatingButton.this.rootViewGroup = (ViewGroup) FloatingButton.this.container.$form().findViewById(R.id.content);
                FloatingButton.this.rootViewGroup.addView(FloatingButton.this.view, FloatingButton.this.params);
            }
            return FloatingButton.this.view;
        }

        private int convertToPixels(int dp, float scale) {
            return (int) ((dp * scale) + 0.5f);
        }
    }
}
