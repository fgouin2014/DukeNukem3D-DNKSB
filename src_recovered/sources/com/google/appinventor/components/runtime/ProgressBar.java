package com.google.appinventor.components.runtime;

import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import com.github.ybq.android.spinkit.style.ChasingDots;
import com.github.ybq.android.spinkit.style.CubeGrid;
import com.github.ybq.android.spinkit.style.DoubleBounce;
import com.github.ybq.android.spinkit.style.FadingCircle;
import com.github.ybq.android.spinkit.style.FoldingCube;
import com.github.ybq.android.spinkit.style.RotatingCircle;
import com.github.ybq.android.spinkit.style.RotatingPlane;
import com.github.ybq.android.spinkit.style.ThreeBounce;
import com.github.ybq.android.spinkit.style.WanderingCubes;
import com.github.ybq.android.spinkit.style.Wave;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.PropertyCategory;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.annotations.UsesLibraries;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.common.PropertyTypeConstants;
import com.google.appinventor.components.runtime.util.MapFactory;

/* JADX INFO: loaded from: classes.dex */
@DesignerComponent(category = ComponentCategory.USERINTERFACE, description = "<p>A ProgressBar is an animated visual indicator of progress in some operation. It will allow you to setup indicator using different animation styles.</p>", version = 4)
@UsesLibraries(libraries = "spinkit.jar")
@SimpleObject
public final class ProgressBar extends AndroidViewComponent {
    private static final String LOG_TAG = "ProgressBar";
    private int backgroundColor;
    private int color;
    private String style;
    private final android.widget.ProgressBar view;

    public ProgressBar(ComponentContainer container) {
        super(container);
        this.style = "Wave";
        this.view = new android.widget.ProgressBar(container.$context());
        Color(-16726330);
        container.$add(this);
        BackgroundColor(16777215);
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent
    public View getView() {
        return this.view;
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE)
    public int BackgroundColor() {
        return this.backgroundColor;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = Component.DEFAULT_VALUE_COLOR_NONE, editorType = PropertyTypeConstants.PROPERTY_TYPE_COLOR)
    public void BackgroundColor(int argb) {
        this.backgroundColor = argb;
        this.view.setBackgroundColor(argb);
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE)
    public int Color() {
        return this.color;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "-16726330", editorType = PropertyTypeConstants.PROPERTY_TYPE_COLOR)
    public void Color(int argb) {
        this.color = argb;
        AnimationStyle(this.style);
    }

    @SimpleProperty(description = "Allows you to specify animation style of ProgressBar", userVisible = false)
    @DesignerProperty(defaultValue = "Wave", editorType = PropertyTypeConstants.PROPERTY_TYPE_PROGRESSBAR_OPTIONS)
    public void AnimationStyle(String style) {
        String style2 = style.toLowerCase();
        this.style = style2;
        if (style2.equalsIgnoreCase("ChasingDots")) {
            Drawable chasingDots = new ChasingDots();
            chasingDots.setColor(this.color);
            this.view.setIndeterminateDrawable(chasingDots);
        } else if (style2.equalsIgnoreCase(MapFactory.MapFeatureType.TYPE_CIRCLE)) {
            Drawable circle = new com.github.ybq.android.spinkit.style.Circle();
            circle.setColor(this.color);
            this.view.setIndeterminateDrawable(circle);
        } else if (style2.equalsIgnoreCase("CubeGrid")) {
            Drawable cubeGrid = new CubeGrid();
            cubeGrid.setColor(this.color);
            this.view.setIndeterminateDrawable(cubeGrid);
        } else if (style2.equalsIgnoreCase("DoubleBounce")) {
            Drawable doubleBounce = new DoubleBounce();
            doubleBounce.setColor(this.color);
            this.view.setIndeterminateDrawable(doubleBounce);
        } else if (style2.equalsIgnoreCase("FadingCircle")) {
            Drawable fadingCircle = new FadingCircle();
            fadingCircle.setColor(this.color);
            this.view.setIndeterminateDrawable(fadingCircle);
        } else if (style2.equalsIgnoreCase("FoldingCube")) {
            Drawable foldingCube = new FoldingCube();
            foldingCube.setColor(this.color);
            this.view.setIndeterminateDrawable(foldingCube);
        } else if (style2.equalsIgnoreCase("Pulse")) {
            Drawable doubleBounce2 = new DoubleBounce();
            doubleBounce2.setColor(this.color);
            this.view.setIndeterminateDrawable(doubleBounce2);
        } else if (style2.equalsIgnoreCase("RotatingCircle")) {
            Drawable rotatingCircle = new RotatingCircle();
            rotatingCircle.setColor(this.color);
            this.view.setIndeterminateDrawable(rotatingCircle);
        } else if (style2.equalsIgnoreCase("RotatingPlane")) {
            Drawable rotatingPlane = new RotatingPlane();
            rotatingPlane.setColor(this.color);
            this.view.setIndeterminateDrawable(rotatingPlane);
        } else if (style2.equalsIgnoreCase("ThreeBounce")) {
            Drawable threeBounce = new ThreeBounce();
            threeBounce.setColor(this.color);
            this.view.setIndeterminateDrawable(threeBounce);
        } else if (style2.equalsIgnoreCase("WanderingCubes")) {
            Drawable wanderingCubes = new WanderingCubes();
            wanderingCubes.setColor(this.color);
            this.view.setIndeterminateDrawable(wanderingCubes);
        } else if (style2.equalsIgnoreCase("Wave")) {
            Drawable wave = new Wave();
            wave.setColor(this.color);
            this.view.setIndeterminateDrawable(wave);
        } else {
            Log.d(LOG_TAG, "Invalid AnimationStyle used:" + style2);
        }
        Log.d(LOG_TAG, "Using color of:" + this.color);
        this.view.invalidate();
    }
}
