package com.google.appinventor.components.runtime;

import android.view.View;
import android.widget.CompoundButton;
import android.widget.ToggleButton;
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
@DesignerComponent(category = ComponentCategory.USERINTERFACE, description = "A Toggler Displays checked/unchecked states as a button with a 'light' indicator and by default accompanied with the text 'ON' or 'OFF'. ", version = 1)
@SimpleObject
public class Toggler extends AndroidViewComponent implements CompoundButton.OnCheckedChangeListener {
    private static final String LOG_TAG = "Toggler";
    private String DEFAULT_TEXT_OFF;
    private String DEFAULT_TEXT_ON;
    private int textColor;
    private ToggleButton view;

    public Toggler(ComponentContainer container) {
        super(container);
        this.DEFAULT_TEXT_ON = "On";
        this.DEFAULT_TEXT_OFF = "Off";
        this.view = new ToggleButton(container.$context());
        container.$add(this);
        this.view.setOnCheckedChangeListener(this);
        TextOn(this.DEFAULT_TEXT_ON);
        TextOff(this.DEFAULT_TEXT_OFF);
        TextColor(-1);
        FontSize(14.0f);
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent
    public View getView() {
        return this.view;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    public String TextOn() {
        return String.valueOf(this.view.getTextOn());
    }

    @SimpleProperty(description = "Specify the text to be displayed when Toggler is selected")
    @DesignerProperty(defaultValue = "On", editorType = PropertyTypeConstants.PROPERTY_TYPE_STRING)
    public void TextOn(String text) {
        this.view.setTextOn(text);
        this.view.invalidate();
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    public String TextOff() {
        return String.valueOf(this.view.getTextOff());
    }

    @SimpleProperty(description = "Specify the text to be displayed when Toggler is selected")
    @DesignerProperty(defaultValue = "Off", editorType = PropertyTypeConstants.PROPERTY_TYPE_STRING)
    public void TextOff(String text) {
        this.view.setTextOff(text);
        this.view.invalidate();
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    public boolean Enabled() {
        return this.view.isEnabled();
    }

    @SimpleProperty(description = "Enables or disables the component")
    @DesignerProperty(defaultValue = "True", editorType = PropertyTypeConstants.PROPERTY_TYPE_BOOLEAN)
    public void Enabled(boolean enabled) {
        this.view.setEnabled(enabled);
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

    @SimpleEvent
    public void Click() {
        EventDispatcher.dispatchEvent(this, "Click", new Object[0]);
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean enabled) {
        this.view.setChecked(enabled);
        Click();
    }

    @SimpleProperty(description = "Sets the component's text color")
    @DesignerProperty(defaultValue = Component.DEFAULT_VALUE_COLOR_WHITE, editorType = PropertyTypeConstants.PROPERTY_TYPE_COLOR)
    public void TextColor(int argb) {
        this.textColor = argb;
        this.view.setTextColor(argb);
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "Color for component text")
    public int TextColor() {
        return this.textColor;
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "Point size for button text.")
    public float FontSize() {
        return TextViewUtil.getFontSize(this.view, this.container.$context());
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "Sets the font size of the component")
    @DesignerProperty(defaultValue = "14.0", editorType = PropertyTypeConstants.PROPERTY_TYPE_NON_NEGATIVE_FLOAT)
    public void FontSize(float size) {
        TextViewUtil.setFontSize(this.view, size);
    }
}
