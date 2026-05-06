package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.Nullable;
import com.google.android.gms.common.internal.zzaa;
import com.google.android.gms.common.internal.zzac;
import com.google.android.gms.internal.zzarj;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes2.dex */
public class zzf extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<zzf> CREATOR = new zzg();
    public static final Comparator<zzd> zzbiS = new Comparator<zzd>() { // from class: com.google.android.gms.location.zzf.1
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
        public int compare(zzd zzdVar, zzd zzdVar2) {
            int iZzBg = zzdVar.zzBg();
            int iZzBg2 = zzdVar2.zzBg();
            if (iZzBg == iZzBg2) {
                int iZzHn = zzdVar.zzHn();
                int iZzHn2 = zzdVar2.zzHn();
                if (iZzHn == iZzHn2) {
                    return 0;
                }
                if (iZzHn >= iZzHn2) {
                    return 1;
                }
            } else if (iZzBg >= iZzBg2) {
                return 1;
            }
            return -1;
        }
    };

    @Nullable
    private final String mTag;
    private final int mVersionCode;
    private final List<zzd> zzbiT;
    private final List<zzarj> zzbiU;

    zzf(int i, List<zzd> list, @Nullable String str, @Nullable List<zzarj> list2) {
        zzac.zzb(list, "transitions can't be null");
        zzac.zzb(list.size() > 0, "transitions can't be empty.");
        zzB(list);
        this.mVersionCode = i;
        this.zzbiT = Collections.unmodifiableList(list);
        this.mTag = str;
        this.zzbiU = list2 == null ? Collections.emptyList() : Collections.unmodifiableList(list2);
    }

    private static void zzB(List<zzd> list) {
        TreeSet treeSet = new TreeSet(zzbiS);
        for (zzd zzdVar : list) {
            zzac.zzb(treeSet.add(zzdVar), String.format("Found duplicated transition: %s.", zzdVar));
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            zzf zzfVar = (zzf) obj;
            if (!zzaa.equal(this.zzbiT, zzfVar.zzbiT) || !zzaa.equal(this.mTag, zzfVar.mTag) || !zzaa.equal(this.zzbiU, zzfVar.zzbiU)) {
                return false;
            }
        }
        return true;
    }

    @Nullable
    public String getTag() {
        return this.mTag;
    }

    public int getVersionCode() {
        return this.mVersionCode;
    }

    public int hashCode() {
        int iHashCode = this.zzbiT.hashCode();
        return (((this.mTag != null ? this.mTag.hashCode() : 0) + (iHashCode * 31)) * 31) + (this.zzbiU != null ? this.zzbiU.hashCode() : 0);
    }

    public String toString() {
        String strValueOf = String.valueOf(this.zzbiT);
        String str = this.mTag;
        String strValueOf2 = String.valueOf(this.zzbiU);
        return new StringBuilder(String.valueOf(strValueOf).length() + 61 + String.valueOf(str).length() + String.valueOf(strValueOf2).length()).append("ActivityTransitionRequest [mTransitions=").append(strValueOf).append(", mTag='").append(str).append("'").append(", mClients=").append(strValueOf2).append("]").toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzg.zza(this, parcel, i);
    }

    public List<zzd> zzHo() {
        return this.zzbiT;
    }

    public List<zzarj> zzHp() {
        return this.zzbiU;
    }
}
