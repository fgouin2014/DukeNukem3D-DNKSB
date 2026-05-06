package com.google.appinventor.components.runtime;

import android.view.View;
import android.widget.Space;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.common.PropertyTypeConstants;

/* JADX INFO: loaded from: classes.dex */
@DesignerComponent(category = ComponentCategory.USERINTERFACE, description = "xxxxxxxxxx add into OdeMessages", version = 1)
@SimpleObject
public class Spacer extends AndroidViewComponent implements Component {
    private static final String LOG_TAG = "Spacer";
    private final Space spacer;

    public Spacer(ComponentContainer container) {
        super(container);
        this.spacer = new Space(container.$context());
        container.$add(this);
        BackgroundColor(Component.COLOR_LTGRAY);
        Height(10);
    }

    @DesignerProperty(defaultValue = Component.DEFAULT_VALUE_COLOR_LTGRAY, editorType = PropertyTypeConstants.PROPERTY_TYPE_COLOR)
    public void BackgroundColor(int argb) {
        getView().setBackgroundColor(argb);
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent
    public View getView() {
        return this.spacer;
    }
}
