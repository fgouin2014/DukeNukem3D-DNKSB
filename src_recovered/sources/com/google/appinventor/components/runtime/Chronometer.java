package com.google.appinventor.components.runtime;

import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.PropertyCategory;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.common.PropertyTypeConstants;
import com.google.appinventor.components.runtime.util.MediaUtil;
import com.google.appinventor.components.runtime.util.TextViewUtil;
import com.google.appinventor.components.runtime.util.ViewUtil;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
@DesignerComponent(category = ComponentCategory.USERINTERFACE, description = "<p>A Chronometer is a simple timer that can be started or stopped</p>", version = 1)
@SimpleObject
public class Chronometer extends AndroidViewComponent implements View.OnClickListener, View.OnFocusChangeListener, View.OnLongClickListener {
    private static final String LOG_TAG = "Chronometer";
    private int backgroundColor;
    private Drawable backgroundImageDrawable;
    private boolean bold;
    private Drawable defaultButtonDrawable;
    private int fontTypeface;
    private boolean hasStarted;
    private String imagePath;
    private boolean italic;
    private long lastPause;
    private boolean shouldResume;
    private boolean shouldStart;
    private int textColor;
    private long time;
    protected android.widget.Chronometer view;

    public Chronometer(ComponentContainer container) {
        super(container);
        this.hasStarted = false;
        this.lastPause = 0L;
        this.imagePath = "";
        this.time = 0L;
        this.shouldResume = false;
        this.shouldStart = false;
        this.view = new android.widget.Chronometer(container.$context());
        this.defaultButtonDrawable = this.view.getBackground();
        container.$add(this);
        this.view.setOnClickListener(this);
        this.view.setOnFocusChangeListener(this);
        this.view.setOnLongClickListener(this);
        BackgroundColor(16777215);
        TextColor(-16777216);
        FontSize(14.0f);
        Started(false);
        Image("");
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent
    public View getView() {
        return this.view;
    }

    @SimpleEvent
    public void GotFocus() {
        EventDispatcher.dispatchEvent(this, "GotFocus", new Object[0]);
    }

    @SimpleEvent
    public void LostFocus() {
        EventDispatcher.dispatchEvent(this, "LostFocus", new Object[0]);
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE)
    public String Image() {
        return this.imagePath;
    }

    @SimpleProperty(description = "Specifies the path of the button's image.  If there is both an Image and a BackgroundColor, only the Image will be visible.")
    @DesignerProperty(defaultValue = "", editorType = PropertyTypeConstants.PROPERTY_TYPE_ASSET)
    public void Image(String path) {
        if (!path.equals(this.imagePath) || this.backgroundImageDrawable == null) {
            if (path == null) {
                path = "";
            }
            this.imagePath = path;
            this.backgroundImageDrawable = null;
            if (this.imagePath.length() > 0) {
                try {
                    this.backgroundImageDrawable = MediaUtil.getBitmapDrawable(this.container.$form(), this.imagePath);
                } catch (IOException e) {
                    Log.e(LOG_TAG, "Unable to load " + this.imagePath);
                }
            }
            updateAppearance();
        }
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "Returns the button's background color")
    public int BackgroundColor() {
        return this.backgroundColor;
    }

    @SimpleProperty(description = "Specifies the button's background color. The background color will not be visible if an Image is being displayed.")
    @DesignerProperty(defaultValue = Component.DEFAULT_VALUE_COLOR_DEFAULT, editorType = PropertyTypeConstants.PROPERTY_TYPE_COLOR)
    public void BackgroundColor(int argb) {
        this.backgroundColor = argb;
        this.view.setBackgroundColor(this.backgroundColor);
    }

    private void updateAppearance() {
        if (this.backgroundImageDrawable == null) {
            if (this.backgroundColor == 0) {
                ViewUtil.setBackgroundDrawable(this.view, this.defaultButtonDrawable);
                return;
            } else {
                ViewUtil.setBackgroundDrawable(this.view, null);
                return;
            }
        }
        ViewUtil.setBackgroundImage(this.view, this.backgroundImageDrawable);
    }

    public void click() {
        Click();
    }

    public boolean longClick() {
        return LongClick();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        click();
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View previouslyFocused, boolean gainFocus) {
        if (gainFocus) {
            GotFocus();
        } else {
            LostFocus();
        }
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        return longClick();
    }

    @SimpleEvent
    public void Click() {
        if (this.hasStarted) {
            Stop();
        } else {
            Started();
        }
        this.hasStarted = !this.hasStarted;
        EventDispatcher.dispatchEvent(this, "Click", new Object[0]);
    }

    @SimpleEvent
    public boolean LongClick() {
        Stop();
        this.view.setBase(SystemClock.elapsedRealtime());
        this.lastPause = 0L;
        this.hasStarted = false;
        return EventDispatcher.dispatchEvent(this, "ClockReset", new Object[0]);
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "14.0", editorType = PropertyTypeConstants.PROPERTY_TYPE_NON_NEGATIVE_FLOAT)
    public void FontSize(float size) {
        TextViewUtil.setFontSize(this.view, size);
    }

    @SimpleProperty
    public float FontSize() {
        return TextViewUtil.getFontSize(this.view);
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Whether the user can enter text into this input box.  By default, this is true.")
    public boolean Enabled() {
        return TextViewUtil.isEnabled(this.view);
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "True", editorType = PropertyTypeConstants.PROPERTY_TYPE_BOOLEAN)
    public void Enabled(boolean enabled) {
        TextViewUtil.setEnabled(this.view, enabled);
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, userVisible = false)
    public boolean FontBold() {
        return this.bold;
    }

    @SimpleProperty(userVisible = false)
    @DesignerProperty(defaultValue = "False", editorType = PropertyTypeConstants.PROPERTY_TYPE_BOOLEAN)
    public void FontBold(boolean bold) {
        this.bold = bold;
        TextViewUtil.setFontTypeface(this.view, this.fontTypeface, bold, this.italic);
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, userVisible = false)
    public boolean FontItalic() {
        return this.italic;
    }

    @SimpleProperty(userVisible = false)
    @DesignerProperty(defaultValue = "False", editorType = PropertyTypeConstants.PROPERTY_TYPE_BOOLEAN)
    public void FontItalic(boolean italic) {
        this.italic = italic;
        TextViewUtil.setFontTypeface(this.view, this.fontTypeface, this.bold, italic);
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE)
    public int TextColor() {
        return this.textColor;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = Component.DEFAULT_VALUE_COLOR_BLACK, editorType = PropertyTypeConstants.PROPERTY_TYPE_COLOR)
    public void TextColor(int argb) {
        this.textColor = argb;
        if (argb != 0) {
            TextViewUtil.setTextColor(this.view, argb);
        } else {
            TextViewUtil.setTextColor(this.view, -16777216);
        }
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    public boolean ShouldResume() {
        return this.shouldResume;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "False", editorType = PropertyTypeConstants.PROPERTY_TYPE_BOOLEAN)
    public void ShouldResume(boolean value) {
        this.shouldResume = value;
        if (value) {
            this.time = this.view.getBase() - SystemClock.elapsedRealtime();
        }
    }

    @SimpleProperty
    public long ElapsedTimeInSec() {
        int elapsedTime = Math.round((SystemClock.elapsedRealtime() - this.view.getBase()) / 1000);
        return elapsedTime;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "false", editorType = PropertyTypeConstants.PROPERTY_TYPE_BOOLEAN)
    public void Started(boolean shouldStart) {
        this.shouldStart = shouldStart;
        if (shouldStart) {
            this.view.setBase(SystemClock.elapsedRealtime() + this.time);
            this.view.start();
        } else {
            Stop();
        }
    }

    @SimpleProperty
    public boolean Started() {
        return this.shouldStart;
    }

    public void Stop() {
        if (this.shouldResume) {
            this.time = this.view.getBase() - SystemClock.elapsedRealtime();
        } else {
            this.time = 0L;
        }
        this.view.stop();
    }
}
