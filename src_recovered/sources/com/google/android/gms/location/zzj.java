package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzj extends com.google.android.gms.common.internal.safeparcel.zza {
    private final int mVersionCode;
    private final List<Integer> zzbjr;
    private static final List<Integer> zzbjn = Collections.unmodifiableList(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19));
    private static final List<Integer> zzbjo = Collections.unmodifiableList(Arrays.asList(1));
    private static final List<Integer> zzbjp = Collections.unmodifiableList(Arrays.asList(2, 4, 6, 8, 10, 12, 14, 16, 18, 19));
    private static final List<Integer> zzbjq = Collections.unmodifiableList(Arrays.asList(3, 5, 7, 9, 11, 13, 15, 17));
    public static final Parcelable.Creator<zzj> CREATOR = new zzk();

    zzj(int i, List<Integer> list) {
        this.mVersionCode = i;
        this.zzbjr = list;
    }

    public int getVersionCode() {
        return this.mVersionCode;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzk.zza(this, parcel, i);
    }

    public List<Integer> zzHr() {
        return this.zzbjr;
    }
}
