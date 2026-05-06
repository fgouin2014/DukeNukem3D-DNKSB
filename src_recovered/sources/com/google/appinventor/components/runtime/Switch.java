package com.google.appinventor.components.runtime;

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.CompoundButton;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.PropertyCategory;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.common.PropertyTypeConstants;
import com.google.appinventor.components.runtime.util.TextViewUtil;

/* JADX INFO: loaded from: classes.dex */
@DesignerComponent(category = ComponentCategory.USERINTERFACE, description = "Update ODE ", version = 1)
@SimpleObject
public class Switch extends AndroidViewComponent implements CompoundButton.OnCheckedChangeListener {
    private static final String LOG_TAG = "Switch";
    private String switchText;
    private int textColor;
    private android.widget.Switch view;

    public Switch(ComponentContainer container) {
        super(container);
        this.switchText = "Switch: ";
        this.view = new android.widget.Switch(container.$context());
        container.$add(this);
        this.view.setOnCheckedChangeListener(this);
        Text(this.switchText);
        FontSize(14.0f);
        TextColor(-16777216);
        ThumbColor(-65536);
        TrackColor(Component.COLOR_LTGRAY);
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent
    public View getView() {
        return this.view;
    }

    @SimpleProperty(description = "Text for switch")
    @DesignerProperty(defaultValue = "Switch: ", editorType = PropertyTypeConstants.PROPERTY_TYPE_STRING)
    public void Text(String text) {
        this.switchText = text;
        this.view.setText(text);
    }

    @SimpleProperty(description = "Gets the value of Switch text")
    public String Text() {
        return this.switchText;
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

    @SimpleProperty(category = PropertyCategory.APPEARANCE)
    public int TextColor() {
        return this.textColor;
    }

    @DesignerProperty(defaultValue = "14.0", editorType = PropertyTypeConstants.PROPERTY_TYPE_NON_NEGATIVE_FLOAT)
    public void FontSize(float size) {
        TextViewUtil.setFontSize(this.view, size);
    }

    @SimpleProperty(description = "Enables or disables the component")
    @DesignerProperty(defaultValue = "True", editorType = PropertyTypeConstants.PROPERTY_TYPE_BOOLEAN)
    public void Enabled(boolean enabled) {
        this.view.setEnabled(enabled);
    }

    @SimpleProperty(description = "The thumb color")
    @DesignerProperty(defaultValue = Component.DEFAULT_VALUE_COLOR_RED, editorType = PropertyTypeConstants.PROPERTY_TYPE_COLOR)
    public void ThumbColor(int argb) {
        try {
            Drawable drawable = this.view.getThumbDrawable();
            drawable.setColorFilter(argb, PorterDuff.Mode.MULTIPLY);
        } catch (Exception e) {
        }
    }

    @SimpleProperty(description = "The track color")
    @DesignerProperty(defaultValue = Component.DEFAULT_VALUE_COLOR_LTGRAY, editorType = PropertyTypeConstants.PROPERTY_TYPE_COLOR)
    public void TrackColor(int argb) {
        try {
            Drawable drawable = this.view.getTrackDrawable();
            drawable.setColorFilter(argb, PorterDuff.Mode.LIGHTEN);
        } catch (Exception e) {
        }
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    public boolean Checked() {
        return this.view.isChecked();
    }

    @SimpleProperty(description = "Sets state to checked or unchecked")
    @DesignerProperty(defaultValue = "True", editorType = PropertyTypeConstants.PROPERTY_TYPE_BOOLEAN)
    public void Checked(boolean enabled) {
        this.view.setChecked(enabled);
    }

    @SimpleEvent(description = "Triggered when state of Switch changes. Use isChecked to determine if checked or not-checked")
    public void Click(boolean isChecked) {
        EventDispatcher.dispatchEvent(this, "Click", Boolean.valueOf(isChecked));
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean enabled) {
        this.view.setChecked(enabled);
        Click(enabled);
    }
}
