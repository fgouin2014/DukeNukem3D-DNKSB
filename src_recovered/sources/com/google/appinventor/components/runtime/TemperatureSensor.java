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
@DesignerComponent(category = ComponentCategory.SENSORS, description = "<p>Non-visible component that measures the temperature of the device in degrees Celsius. This sensor implementation varies across devices. </p> ", iconName = "images/temperaturesensor.png", nonVisible = true, version = 1)
@SimpleObject
public class TemperatureSensor extends AndroidNonvisibleComponent implements OnStopListener, OnResumeListener, SensorComponent, SensorEventListener, Deleteable {
    private static final int SENSOR_CACHE_SIZE = 10;
    private final Queue<Float> TEMPERATURE_CACHE;
    private int accuracy;
    private boolean enabled;
    private final SensorManager sensorManager;
    private float temperature;
    private Sensor temperatureSensor;

    public TemperatureSensor(ComponentContainer container) {
        super(container.$form());
        this.TEMPERATURE_CACHE = new LinkedList();
        this.form.registerForOnResume(this);
        this.form.registerForOnStop(this);
        this.enabled = true;
        this.sensorManager = (SensorManager) container.$context().getSystemService("sensor");
        this.temperatureSensor = getTemperatureSensor();
        startListening();
    }

    private Sensor getTemperatureSensor() {
        Sensor sensor = this.sensorManager.getDefaultSensor(13);
        return sensor != null ? sensor : this.sensorManager.getDefaultSensor(7);
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    public boolean Available() {
        List<Sensor> sensors = this.sensorManager.getSensorList(13);
        if (sensors.size() > 0) {
            return true;
        }
        List<Sensor> sensors2 = this.sensorManager.getSensorList(7);
        return sensors2.size() > 0;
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

    private void startListening() {
        this.sensorManager.registerListener(this, this.temperatureSensor, 3);
    }

    private void stopListening() {
        this.sensorManager.unregisterListener(this);
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        if (this.enabled) {
            float[] values = (float[]) sensorEvent.values.clone();
            this.temperature = values[0];
            this.accuracy = sensorEvent.accuracy;
            TemperatureChanged(this.temperature);
        }
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    public float MaximumRange() {
        return this.temperatureSensor.getMaximumRange();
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

    @SimpleEvent
    public void TemperatureChanged(float temperature) {
        this.temperature = temperature;
        addToSensorCache(this.TEMPERATURE_CACHE, this.temperature);
        System.currentTimeMillis();
        EventDispatcher.dispatchEvent(this, "TemperatureChanged", Float.valueOf(this.temperature));
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    public float Temperature() {
        return this.temperature;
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
