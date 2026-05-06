package com.google.android.gms.maps.model;

import android.content.Context;
import android.content.res.Resources;
import android.os.Parcel;
import android.os.Parcelable;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class MapStyleOptions extends com.google.android.gms.common.internal.safeparcel.zza {
    private final int mVersionCode;
    private String zzbpa;
    private static final String TAG = MapStyleOptions.class.getSimpleName();
    public static final Parcelable.Creator<MapStyleOptions> CREATOR = new zzf();

    MapStyleOptions(int i, String str) {
        this.mVersionCode = i;
        this.zzbpa = str;
    }

    public MapStyleOptions(String str) {
        this.mVersionCode = 1;
        this.zzbpa = str;
    }

    public static MapStyleOptions loadRawResourceStyle(Context context, int i) throws Resources.NotFoundException {
        try {
            return new MapStyleOptions(new String(com.google.android.gms.common.util.zzo.zzk(context.getResources().openRawResource(i)), "UTF-8"));
        } catch (IOException e) {
            String strValueOf = String.valueOf(e);
            throw new Resources.NotFoundException(new StringBuilder(String.valueOf(strValueOf).length() + 37).append("Failed to read resource ").append(i).append(": ").append(strValueOf).toString());
        }
    }

    int getVersionCode() {
        return this.mVersionCode;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzf.zza(this, parcel, i);
    }

    public String zzIU() {
        return this.zzbpa;
    }
}
