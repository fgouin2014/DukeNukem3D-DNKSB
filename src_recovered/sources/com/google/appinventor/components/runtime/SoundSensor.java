package com.google.appinventor.components.runtime;

import android.media.MediaRecorder;
import android.util.Log;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.PropertyCategory;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.annotations.UsesPermissions;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.common.PropertyTypeConstants;
import com.google.appinventor.components.runtime.util.TimerInternal;

/* JADX INFO: loaded from: classes.dex */
@UsesPermissions(permissionNames = "android.permission.RECORD_AUDIO")
@DesignerComponent(category = ComponentCategory.SENSORS, description = "<p>Physical world component that can detect such data as: sound amplitude (measurement of the degree of change [positive or negative] ).</p>", iconName = "images/soundsensor.png", nonVisible = true, version = 1)
@SimpleObject
public class SoundSensor extends AndroidNonvisibleComponent implements AlarmHandler, OnStopListener, OnResumeListener, Deleteable {
    private static final int MAX_AMPLITUTE = 32768;
    private String TAG;
    private boolean enabled;
    private MediaRecorder mRecorder;
    private double maxSoundLevel;
    private double soundLevel;
    private TimerInternal timerInternal;

    public SoundSensor(ComponentContainer container) {
        super(container.$form());
        this.mRecorder = null;
        this.maxSoundLevel = 100.0d;
        this.timerInternal = new TimerInternal(this, false, 100);
        this.TAG = "SoundSensor";
        this.enabled = false;
        this.soundLevel = 0.0d;
    }

    @SimpleProperty
    public double MaxSoundlevel() {
        return this.maxSoundLevel;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "100", editorType = PropertyTypeConstants.PROPERTY_TYPE_INTEGER)
    public void MaxSoundlevel(int value) {
        this.maxSoundLevel = value;
    }

    @SimpleEvent(description = "Triggered when the sound level has changed")
    public void SoundChanged(double value) {
        EventDispatcher.dispatchEvent(this, "SoundChanged", Double.valueOf(value));
    }

    @SimpleProperty(description = "Starts or Stops listening to sound changes")
    @DesignerProperty(defaultValue = "False", editorType = PropertyTypeConstants.PROPERTY_TYPE_BOOLEAN)
    public void Listen(boolean enabled) {
        this.enabled = enabled;
        if (!enabled) {
            stopListening();
            return;
        }
        if (this.mRecorder == null) {
            this.mRecorder = new MediaRecorder();
            this.mRecorder.setAudioSource(1);
            this.mRecorder.setOutputFormat(1);
            this.mRecorder.setAudioEncoder(1);
            this.mRecorder.setOutputFile("/dev/null");
        }
        try {
            this.mRecorder.prepare();
            this.mRecorder.start();
            this.timerInternal.Enabled(true);
        } catch (Exception e) {
            Log.e(this.TAG, "Error with sound. Error is:" + e.getMessage());
        }
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Returns true if listening to sound changes, else false")
    public boolean Listen() {
        return this.enabled;
    }

    public void stopListening() {
        if (this.mRecorder != null) {
            this.timerInternal.Enabled(false);
            this.mRecorder.stop();
            this.mRecorder.release();
            this.mRecorder = null;
        }
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    public double SoundLevel() {
        return this.soundLevel;
    }

    @Override // com.google.appinventor.components.runtime.AlarmHandler
    public void alarm() {
        if (this.mRecorder != null) {
            this.soundLevel = Amplitude() * (this.maxSoundLevel / 32768.0d);
            SoundChanged(this.soundLevel);
        }
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Returns the real sound amplitude which can be between 0 to 32768")
    public double Amplitude() {
        if (this.mRecorder != null) {
            return this.mRecorder.getMaxAmplitude();
        }
        return 0.0d;
    }

    public double Decibel() {
        return 20.0d * Math.log10(Amplitude());
    }

    @Override // com.google.appinventor.components.runtime.OnResumeListener
    public void onResume() {
        Listen(this.enabled);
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
}
