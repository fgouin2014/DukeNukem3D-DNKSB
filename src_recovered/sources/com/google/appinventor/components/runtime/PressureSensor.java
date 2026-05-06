package com.google.appinventor.components.runtime;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.PropertyCategory;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.common.PropertyTypeConstants;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/* JADX INFO: loaded from: classes.dex */
@DesignerComponent(category = ComponentCategory.SENSORS, description = "<p>Non-visible component that measures the ambient air pressure in hPa or mbar.</p> ", iconName = "images/pressuresensor.png", nonVisible = true, version = 1)
@SimpleObject
public class PressureSensor extends AndroidNonvisibleComponent implements OnStopListener, OnResumeListener, SensorComponent, SensorEventListener, Deleteable, OnPauseListener {
    private static final int SENSOR_CACHE_SIZE = 10;
    private final Queue<Float> PRESSURE_CACHE;
    private int accuracy;
    private float altitude;
    private boolean enabled;
    private boolean keepRunningWhenOnPause;
    private float pressure;
    private Sensor pressureSensor;
    private final SensorManager sensorManager;

    public PressureSensor(ComponentContainer container) {
        super(container.$form());
        this.pressure = 0.0f;
        this.altitude = 0.0f;
        this.PRESSURE_CACHE = new LinkedList();
        this.form.registerForOnResume(this);
        this.form.registerForOnStop(this);
        this.form.registerForOnPause(this);
        this.enabled = true;
        this.sensorManager = (SensorManager) container.$context().getSystemService("sensor");
        this.pressureSensor = this.sensorManager.getDefaultSensor(6);
        startListening();
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    public boolean Available() {
        List<Sensor> sensors = this.sensorManager.getSensorList(6);
        return sensors.size() > 0;
    }

    @Override // com.google.appinventor.components.runtime.OnResumeListener
    public void onResume() {
        if (this.enabled) {
            startListening();
        }
    }

    @Override // com.google.appinventor.components.runtime.OnStopListener
    public void onStop() {
        if (this.enabled) {
            stopListening();
        }
    }

    @Override // com.google.appinventor.components.runtime.Deleteable
    public void onDelete() {
        if (this.enabled) {
            stopListening();
        }
    }

    @Override // com.google.appinventor.components.runtime.OnPauseListener
    public void onPause() {
        if (this.enabled && !this.keepRunningWhenOnPause) {
            stopListening();
        }
    }

    private void startListening() {
        this.sensorManager.registerListener(this, this.pressureSensor, 3);
    }

    private void stopListening() {
        this.sensorManager.unregisterListener(this);
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        if (this.enabled) {
            float[] values = (float[]) sensorEvent.values.clone();
            this.pressure = values[0];
            this.altitude = SensorManager.getAltitude(1013.25f, this.pressure);
            this.accuracy = sensorEvent.accuracy;
            PressureChanged(this.pressure, this.altitude);
        }
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    public float MaximumRange() {
        return this.pressureSensor.getMaximumRange();
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    public boolean Enabled() {
        return this.enabled;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "True", editorType = PropertyTypeConstants.PROPERTY_TYPE_BOOLEAN)
    public void Enabled(boolean enabled) {
        if (this.enabled != enabled) {
            this.enabled = enabled;
            if (enabled) {
                startListening();
            } else {
                stopListening();
            }
        }
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    public boolean KeepRunningWhenOnPause() {
        return this.keepRunningWhenOnPause;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "False", editorType = PropertyTypeConstants.PROPERTY_TYPE_BOOLEAN)
    public void KeepRunningWhenOnPause(boolean enabled) {
        this.keepRunningWhenOnPause = enabled;
    }

    @SimpleProperty
    public float Pressure() {
        return this.pressure;
    }

    @SimpleProperty
    public float Altitude() {
        return this.altitude;
    }

    @SimpleEvent
    public void PressureChanged(float pressure, float altitude) {
        this.pressure = pressure;
        addToSensorCache(this.PRESSURE_CACHE, this.pressure);
        System.currentTimeMillis();
        EventDispatcher.dispatchEvent(this, "PressureChanged", Float.valueOf(pressure), Float.valueOf(altitude));
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    public float Distance() {
        return this.pressure;
    }

    private void addToSensorCache(Queue<Float> cache, float value) {
        if (cache.size() >= 10) {
            cache.remove();
        }
        cache.add(Float.valueOf(value));
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }
}
