package com.google.android.gms.location;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.Nullable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.zzaa;
import com.google.android.gms.common.internal.zzac;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ActivityRecognitionResult extends com.google.android.gms.common.internal.safeparcel.zza implements ReflectedParcelable {
    public static final Parcelable.Creator<ActivityRecognitionResult> CREATOR = new zzc();
    Bundle extras;
    private final int mVersionCode;
    List<DetectedActivity> zzbiN;
    long zzbiO;
    long zzbiP;
    int zzbiQ;

    public ActivityRecognitionResult(int i, List<DetectedActivity> list, long j, long j2, int i2, Bundle bundle) {
        this.mVersionCode = i;
        this.zzbiN = list;
        this.zzbiO = j;
        this.zzbiP = j2;
        this.zzbiQ = i2;
        this.extras = bundle;
    }

    public ActivityRecognitionResult(DetectedActivity detectedActivity, long j, long j2) {
        this(detectedActivity, j, j2, 0, (Bundle) null);
    }

    public ActivityRecognitionResult(DetectedActivity detectedActivity, long j, long j2, int i, Bundle bundle) {
        this((List<DetectedActivity>) Collections.singletonList(detectedActivity), j, j2, i, bundle);
    }

    public ActivityRecognitionResult(List<DetectedActivity> list, long j, long j2) {
        this(list, j, j2, 0, (Bundle) null);
    }

    public ActivityRecognitionResult(List<DetectedActivity> list, long j, long j2, int i, Bundle bundle) {
        zzac.zzb(list != null && list.size() > 0, "Must have at least 1 detected activity");
        zzac.zzb(j > 0 && j2 > 0, "Must set times");
        this.mVersionCode = 2;
        this.zzbiN = list;
        this.zzbiO = j;
        this.zzbiP = j2;
        this.zzbiQ = i;
        this.extras = bundle;
    }

    public static ActivityRecognitionResult extractResult(Intent intent) {
        ActivityRecognitionResult activityRecognitionResultZzx = zzx(intent);
        if (activityRecognitionResultZzx != null) {
            return activityRecognitionResultZzx;
        }
        List<ActivityRecognitionResult> listZzz = zzz(intent);
        if (listZzz == null || listZzz.isEmpty()) {
            return null;
        }
        return listZzz.get(listZzz.size() - 1);
    }

    public static boolean hasResult(Intent intent) {
        List<ActivityRecognitionResult> listZzz;
        if (intent == null) {
            return false;
        }
        return zzw(intent) || !((listZzz = zzz(intent)) == null || listZzz.isEmpty());
    }

    private static boolean zzc(Bundle bundle, Bundle bundle2) {
        if (bundle == null && bundle2 == null) {
            return true;
        }
        if ((bundle == null && bundle2 != null) || (bundle != null && bundle2 == null)) {
            return false;
        }
        if (bundle.size() != bundle2.size()) {
            return false;
        }
        for (String str : bundle.keySet()) {
            if (!bundle2.containsKey(str)) {
                return false;
            }
            if (bundle.get(str) == null) {
                if (bundle2.get(str) != null) {
                    return false;
                }
            } else if (bundle.get(str) instanceof Bundle) {
                if (!zzc(bundle.getBundle(str), bundle2.getBundle(str))) {
                    return false;
                }
            } else if (!bundle.get(str).equals(bundle2.get(str))) {
                return false;
            }
        }
        return true;
    }

    private static boolean zzw(Intent intent) {
        if (intent == null) {
            return false;
        }
        return intent.hasExtra("com.google.android.location.internal.EXTRA_ACTIVITY_RESULT");
    }

    private static ActivityRecognitionResult zzx(Intent intent) {
        if (!hasResult(intent)) {
            return null;
        }
        Object obj = intent.getExtras().get("com.google.android.location.internal.EXTRA_ACTIVITY_RESULT");
        if (obj instanceof byte[]) {
            return (ActivityRecognitionResult) com.google.android.gms.common.internal.safeparcel.zzd.zza((byte[]) obj, CREATOR);
        }
        if (obj instanceof ActivityRecognitionResult) {
            return (ActivityRecognitionResult) obj;
        }
        return null;
    }

    public static boolean zzy(@Nullable Intent intent) {
        if (intent == null) {
            return false;
        }
        return intent.hasExtra("com.google.android.location.internal.EXTRA_ACTIVITY_RESULT_LIST");
    }

    @Nullable
    public static List<ActivityRecognitionResult> zzz(Intent intent) {
        if (zzy(intent)) {
            return com.google.android.gms.common.internal.safeparcel.zzd.zzb(intent, "com.google.android.location.internal.EXTRA_ACTIVITY_RESULT_LIST", CREATOR);
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            ActivityRecognitionResult activityRecognitionResult = (ActivityRecognitionResult) obj;
            if (this.zzbiO != activityRecognitionResult.zzbiO || this.zzbiP != activityRecognitionResult.zzbiP || this.zzbiQ != activityRecognitionResult.zzbiQ || !zzaa.equal(this.zzbiN, activityRecognitionResult.zzbiN) || !zzc(this.extras, activityRecognitionResult.extras)) {
                return false;
            }
        }
        return true;
    }

    public int getActivityConfidence(int i) {
        for (DetectedActivity detectedActivity : this.zzbiN) {
            if (detectedActivity.getType() == i) {
                return detectedActivity.getConfidence();
            }
        }
        return 0;
    }

    public long getElapsedRealtimeMillis() {
        return this.zzbiP;
    }

    public DetectedActivity getMostProbableActivity() {
        return this.zzbiN.get(0);
    }

    public List<DetectedActivity> getProbableActivities() {
        return this.zzbiN;
    }

    public long getTime() {
        return this.zzbiO;
    }

    public int getVersionCode() {
        return this.mVersionCode;
    }

    public int hashCode() {
        return zzaa.hashCode(Long.valueOf(this.zzbiO), Long.valueOf(this.zzbiP), Integer.valueOf(this.zzbiQ), this.zzbiN, this.extras);
    }

    public String toString() {
        String strValueOf = String.valueOf(this.zzbiN);
        long j = this.zzbiO;
        return new StringBuilder(String.valueOf(strValueOf).length() + 124).append("ActivityRecognitionResult [probableActivities=").append(strValueOf).append(", timeMillis=").append(j).append(", elapsedRealtimeMillis=").append(this.zzbiP).append("]").toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzc.zza(this, parcel, i);
    }
}
