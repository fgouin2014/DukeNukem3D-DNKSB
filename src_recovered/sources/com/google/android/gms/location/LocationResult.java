package com.google.android.gms.location;

import android.content.Intent;
import android.location.Location;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class LocationResult extends com.google.android.gms.common.internal.safeparcel.zza implements ReflectedParcelable {
    private final int mVersionCode;
    private final List<Location> zzbjC;
    static final List<Location> zzbjB = Collections.emptyList();
    public static final Parcelable.Creator<LocationResult> CREATOR = new zzp();

    LocationResult(int i, List<Location> list) {
        this.mVersionCode = i;
        this.zzbjC = list;
    }

    public static LocationResult create(List<Location> list) {
        if (list == null) {
            list = zzbjB;
        }
        return new LocationResult(2, list);
    }

    public static LocationResult extractResult(Intent intent) {
        if (hasResult(intent)) {
            return (LocationResult) intent.getExtras().getParcelable("com.google.android.gms.location.EXTRA_LOCATION_RESULT");
        }
        return null;
    }

    public static boolean hasResult(Intent intent) {
        if (intent == null) {
            return false;
        }
        return intent.hasExtra("com.google.android.gms.location.EXTRA_LOCATION_RESULT");
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof LocationResult)) {
            return false;
        }
        LocationResult locationResult = (LocationResult) obj;
        if (locationResult.zzbjC.size() != this.zzbjC.size()) {
            return false;
        }
        Iterator<Location> it = locationResult.zzbjC.iterator();
        Iterator<Location> it2 = this.zzbjC.iterator();
        while (it.hasNext()) {
            if (it2.next().getTime() != it.next().getTime()) {
                return false;
            }
        }
        return true;
    }

    public Location getLastLocation() {
        int size = this.zzbjC.size();
        if (size == 0) {
            return null;
        }
        return this.zzbjC.get(size - 1);
    }

    @NonNull
    public List<Location> getLocations() {
        return this.zzbjC;
    }

    int getVersionCode() {
        return this.mVersionCode;
    }

    public int hashCode() {
        Iterator<Location> it = this.zzbjC.iterator();
        int i = 17;
        while (true) {
            int i2 = i;
            if (!it.hasNext()) {
                return i2;
            }
            long time = it.next().getTime();
            i = ((int) (time ^ (time >>> 32))) + (i2 * 31);
        }
    }

    public String toString() {
        String strValueOf = String.valueOf(this.zzbjC);
        return new StringBuilder(String.valueOf(strValueOf).length() + 27).append("LocationResult[locations: ").append(strValueOf).append("]").toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzp.zza(this, parcel, i);
    }
}
