package com.google.android.gms.location.places;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.os.EnvironmentCompat;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.zza;
import com.google.android.gms.common.internal.zzaa;
import com.google.android.gms.common.internal.zzac;

/* JADX INFO: loaded from: classes2.dex */
public class PlaceReport extends zza implements ReflectedParcelable {
    public static final Parcelable.Creator<PlaceReport> CREATOR = new zzl();
    private final String mTag;
    final int mVersionCode;
    private final String zzabN;
    private final String zzblg;

    PlaceReport(int i, String str, String str2, String str3) {
        this.mVersionCode = i;
        this.zzblg = str;
        this.mTag = str2;
        this.zzabN = str3;
    }

    public static PlaceReport create(String str, String str2) {
        return zzj(str, str2, EnvironmentCompat.MEDIA_UNKNOWN);
    }

    private static boolean zzeY(String str) {
        switch (str) {
            case "unknown":
            case "userReported":
            case "inferredGeofencing":
            case "inferredRadioSignals":
            case "inferredReverseGeocoding":
            case "inferredSnappedToRoad":
                return true;
            default:
                return false;
        }
    }

    public static PlaceReport zzj(String str, String str2, String str3) {
        zzac.zzw(str);
        zzac.zzdv(str2);
        zzac.zzdv(str3);
        zzac.zzb(zzeY(str3), "Invalid source");
        return new PlaceReport(1, str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (obj instanceof PlaceReport) {
            PlaceReport placeReport = (PlaceReport) obj;
            if (zzaa.equal(this.zzblg, placeReport.zzblg) && zzaa.equal(this.mTag, placeReport.mTag) && zzaa.equal(this.zzabN, placeReport.zzabN)) {
                return true;
            }
        }
        return false;
    }

    public String getPlaceId() {
        return this.zzblg;
    }

    public String getSource() {
        return this.zzabN;
    }

    public String getTag() {
        return this.mTag;
    }

    public int hashCode() {
        return zzaa.hashCode(this.zzblg, this.mTag, this.zzabN);
    }

    public String toString() {
        zzaa.zza zzaVarZzv = zzaa.zzv(this);
        zzaVarZzv.zzg("placeId", this.zzblg);
        zzaVarZzv.zzg("tag", this.mTag);
        if (!EnvironmentCompat.MEDIA_UNKNOWN.equals(this.zzabN)) {
            zzaVarZzv.zzg("source", this.zzabN);
        }
        return zzaVarZzv.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzl.zza(this, parcel, i);
    }
}
