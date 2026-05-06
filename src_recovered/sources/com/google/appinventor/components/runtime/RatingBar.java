package com.google.appinventor.components.runtime;

import android.graphics.PorterDuff;
import android.graphics.drawable.LayerDrawable;
import android.support.v4.graphics.drawable.DrawableCompat;
import android.view.View;
import android.widget.RatingBar;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.PropertyCategory;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.common.PropertyTypeConstants;

/* JADX INFO: loaded from: classes.dex */
@DesignerComponent(category = ComponentCategory.USERINTERFACE, description = "Update ode message", version = 4)
@SimpleObject
public class RatingBar extends AndroidViewComponent implements RatingBar.OnRatingBarChangeListener {
    public static final int VERSION = 1;
    private boolean allowSelection;
    private int backgroundColor;
    private int color;
    private ComponentContainer container;
    private float rating;
    private android.widget.RatingBar ratingBar;
    private int starBackgroundColor;
    private int stars;
    private float stepSize;

    public RatingBar(ComponentContainer container) {
        super(container.$form());
        this.stars = 5;
        this.stepSize = 0.5f;
        this.rating = 4.5f;
        this.color = 0;
        this.allowSelection = true;
        this.container = container;
        this.ratingBar = new android.widget.RatingBar(container.$context());
        this.ratingBar.setOnRatingBarChangeListener(this);
        BackgroundColor(16777215);
        StarsBackgroundColor(Component.COLOR_LTGRAY);
        StarColor(-65536);
        Rating(this.rating);
        NumStars(this.stars);
        StepSize(this.stepSize);
        Rating(this.rating);
        AllowSelection(this.allowSelection);
        container.$add(this);
    }

    @SimpleProperty(description = "Sets the color of the stars. ")
    @DesignerProperty(defaultValue = Component.DEFAULT_VALUE_COLOR_RED, editorType = PropertyTypeConstants.PROPERTY_TYPE_COLOR)
    public void StarColor(int argb) {
        this.color = argb;
        LayerDrawable stars = (LayerDrawable) this.ratingBar.getProgressDrawable();
        stars.getDrawable(2).setColorFilter(this.color, PorterDuff.Mode.SRC_ATOP);
    }

    @SimpleProperty(description = "Gets the current Stars color")
    public int StarColor() {
        return this.color;
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent
    public View getView() {
        return this.ratingBar;
    }

    @SimpleEvent(description = "Event that occurs as user selects a rating")
    public void AfterSelecting(float rating) {
        EventDispatcher.dispatchEvent(this, "AfterSelecting", Float.valueOf(rating));
    }

    @SimpleProperty(description = "Set the the number of stars to be displayed")
    @DesignerProperty(defaultValue = "5", editorType = PropertyTypeConstants.PROPERTY_TYPE_INTEGER)
    public void NumStars(int stars) {
        this.stars = stars;
        this.ratingBar.setNumStars(stars);
    }

    @SimpleProperty(description = "Gets the the number of stars")
    public int NumStars() {
        return this.stars;
    }

    @SimpleProperty(description = "Sets the step size (granularity) of this rating bar")
    @DesignerProperty(defaultValue = ".5", editorType = PropertyTypeConstants.PROPERTY_TYPE_FLOAT)
    public void StepSize(float stepSize) {
        this.stepSize = stepSize;
        this.ratingBar.setStepSize(stepSize);
    }

    @SimpleProperty(description = "Gets the the step size")
    public float StepSize() {
        return this.stepSize;
    }

    @SimpleProperty(description = "Sets the initial rating (the number of stars filled).")
    @DesignerProperty(defaultValue = "4.5", editorType = PropertyTypeConstants.PROPERTY_TYPE_FLOAT)
    public void Rating(float rating) {
        this.rating = rating;
        this.ratingBar.setRating(rating);
    }

    @SimpleProperty(description = "Gets the the number of rating")
    public float Rating() {
        return this.rating;
    }

    @SimpleProperty(description = "Should user be allowed to change selection?")
    @DesignerProperty(defaultValue = "True", editorType = PropertyTypeConstants.PROPERTY_TYPE_BOOLEAN)
    public void AllowSelection(boolean enabled) {
        this.allowSelection = enabled;
        this.ratingBar.setIsIndicator(!enabled);
    }

    @SimpleProperty(description = "Is user allowed to make selection?")
    public boolean AllowSelection() {
        return !this.allowSelection;
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "Gets the current color of this component")
    public int BackgroundColor() {
        return this.backgroundColor;
    }

    @SimpleProperty(description = "Sets the background of this component")
    @DesignerProperty(defaultValue = Component.DEFAULT_VALUE_COLOR_NONE, editorType = PropertyTypeConstants.PROPERTY_TYPE_COLOR)
    public void BackgroundColor(int argb) {
        this.backgroundColor = argb;
        this.ratingBar.setBackgroundColor(argb);
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "Gets the stars background color")
    public int StarsBackgroundColor() {
        return this.starBackgroundColor;
    }

    @SimpleProperty(description = "Sets the stars background color")
    @DesignerProperty(defaultValue = Component.DEFAULT_VALUE_COLOR_LTGRAY, editorType = PropertyTypeConstants.PROPERTY_TYPE_COLOR)
    public void StarsBackgroundColor(int argb) {
        this.starBackgroundColor = argb;
        LayerDrawable progressDrawable = (LayerDrawable) this.ratingBar.getProgressDrawable();
        DrawableCompat.setTint(progressDrawable.getDrawable(0), argb);
    }

    @Override // android.widget.RatingBar.OnRatingBarChangeListener
    public void onRatingChanged(android.widget.RatingBar ratingBar, float rating, boolean fromUser) {
        AfterSelecting(rating);
    }
}
