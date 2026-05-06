package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.zzaa;
import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
public class DetectedActivity extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final int IN_VEHICLE = 0;
    public static final int ON_BICYCLE = 1;
    public static final int ON_FOOT = 2;
    public static final int RUNNING = 8;
    public static final int STILL = 3;
    public static final int TILTING = 5;
    public static final int UNKNOWN = 4;
    public static final int WALKING = 7;
    private final int mVersionCode;
    int zzbiY;
    int zzbiZ;
    public static final Comparator<DetectedActivity> zzbiV = new Comparator<DetectedActivity>() { // from class: com.google.android.gms.location.DetectedActivity.1
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
        public int compare(DetectedActivity detectedActivity, DetectedActivity detectedActivity2) {
            int iCompareTo = Integer.valueOf(detectedActivity2.getConfidence()).compareTo(Integer.valueOf(detectedActivity.getConfidence()));
            return iCompareTo == 0 ? Integer.valueOf(detectedActivity.getType()).compareTo(Integer.valueOf(detectedActivity2.getType())) : iCompareTo;
        }
    };
    public static final int[] zzbiW = {9, 10};
    public static final int[] zzbiX = {0, 1, 2, 4, 5, 6, 7, 8, 10, 11, 12, 13, 14};
    public static final Parcelable.Creator<DetectedActivity> CREATOR = new zzh();

    public DetectedActivity(int i, int i2) {
        this.mVersionCode = 1;
        this.zzbiY = i;
        this.zzbiZ = i2;
    }

    public DetectedActivity(int i, int i2, int i3) {
        this.mVersionCode = i;
        this.zzbiY = i2;
        this.zzbiZ = i3;
    }

    private int zzjV(int i) {
        if (i > 15) {
            return 4;
        }
        return i;
    }

    public static String zzjW(int i) {
        switch (i) {
            case 0:
                return "IN_VEHICLE";
            case 1:
                return "ON_BICYCLE";
            case 2:
                return "ON_FOOT";
            case 3:
                return "STILL";
            case 4:
                return "UNKNOWN";
            case 5:
                return "TILTING";
            case 6:
            default:
                return Integer.toString(i);
            case 7:
                return "WALKING";
            case 8:
                return "RUNNING";
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            DetectedActivity detectedActivity = (DetectedActivity) obj;
            if (this.zzbiY != detectedActivity.zzbiY || this.zzbiZ != detectedActivity.zzbiZ) {
                return false;
            }
        }
        return true;
    }

    public int getConfidence() {
        return this.zzbiZ;
    }

    public int getType() {
        return zzjV(this.zzbiY);
    }

    public int getVersionCode() {
        return this.mVersionCode;
    }

    public int hashCode() {
        return zzaa.hashCode(Integer.valueOf(this.zzbiY), Integer.valueOf(this.zzbiZ));
    }

    public String toString() {
        String strValueOf = String.valueOf(zzjW(getType()));
        return new StringBuilder(String.valueOf(strValueOf).length() + 48).append("DetectedActivity [type=").append(strValueOf).append(", confidence=").append(this.zzbiZ).append("]").toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzh.zza(this, parcel, i);
    }
}
