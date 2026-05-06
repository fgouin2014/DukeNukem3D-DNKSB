package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.zzack;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class zzaco extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<zzaco> CREATOR = new zzacp();
    final int mVersionCode;
    private final HashMap<String, Map<String, zzack.zza<?, ?>>> zzaFK;
    private final ArrayList<zza> zzaFL = null;
    private final String zzaFM;

    public static class zza extends com.google.android.gms.common.internal.safeparcel.zza {
        public static final Parcelable.Creator<zza> CREATOR = new zzacq();
        final String className;
        final int versionCode;
        final ArrayList<zzb> zzaFN;

        zza(int i, String str, ArrayList<zzb> arrayList) {
            this.versionCode = i;
            this.className = str;
            this.zzaFN = arrayList;
        }

        zza(String str, Map<String, zzack.zza<?, ?>> map) {
            this.versionCode = 1;
            this.className = str;
            this.zzaFN = zzW(map);
        }

        private static ArrayList<zzb> zzW(Map<String, zzack.zza<?, ?>> map) {
            if (map == null) {
                return null;
            }
            ArrayList<zzb> arrayList = new ArrayList<>();
            for (String str : map.keySet()) {
                arrayList.add(new zzb(str, map.get(str)));
            }
            return arrayList;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            zzacq.zza(this, parcel, i);
        }

        HashMap<String, zzack.zza<?, ?>> zzxZ() {
            HashMap<String, zzack.zza<?, ?>> map = new HashMap<>();
            int size = this.zzaFN.size();
            for (int i = 0; i < size; i++) {
                zzb zzbVar = this.zzaFN.get(i);
                map.put(zzbVar.zzaA, zzbVar.zzaFO);
            }
            return map;
        }
    }

    public static class zzb extends com.google.android.gms.common.internal.safeparcel.zza {
        public static final Parcelable.Creator<zzb> CREATOR = new zzacn();
        final int versionCode;
        final String zzaA;
        final zzack.zza<?, ?> zzaFO;

        zzb(int i, String str, zzack.zza<?, ?> zzaVar) {
            this.versionCode = i;
            this.zzaA = str;
            this.zzaFO = zzaVar;
        }

        zzb(String str, zzack.zza<?, ?> zzaVar) {
            this.versionCode = 1;
            this.zzaA = str;
            this.zzaFO = zzaVar;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            zzacn.zza(this, parcel, i);
        }
    }

    zzaco(int i, ArrayList<zza> arrayList, String str) {
        this.mVersionCode = i;
        this.zzaFK = zzi(arrayList);
        this.zzaFM = (String) com.google.android.gms.common.internal.zzac.zzw(str);
        zzxW();
    }

    private static HashMap<String, Map<String, zzack.zza<?, ?>>> zzi(ArrayList<zza> arrayList) {
        HashMap<String, Map<String, zzack.zza<?, ?>>> map = new HashMap<>();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            zza zzaVar = arrayList.get(i);
            map.put(zzaVar.className, zzaVar.zzxZ());
        }
        return map;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (String str : this.zzaFK.keySet()) {
            sb.append(str).append(":\n");
            Map<String, zzack.zza<?, ?>> map = this.zzaFK.get(str);
            for (String str2 : map.keySet()) {
                sb.append("  ").append(str2).append(": ");
                sb.append(map.get(str2));
            }
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzacp.zza(this, parcel, i);
    }

    public Map<String, zzack.zza<?, ?>> zzdA(String str) {
        return this.zzaFK.get(str);
    }

    public void zzxW() {
        Iterator<String> it = this.zzaFK.keySet().iterator();
        while (it.hasNext()) {
            Map<String, zzack.zza<?, ?>> map = this.zzaFK.get(it.next());
            Iterator<String> it2 = map.keySet().iterator();
            while (it2.hasNext()) {
                map.get(it2.next()).zza(this);
            }
        }
    }

    ArrayList<zza> zzxX() {
        ArrayList<zza> arrayList = new ArrayList<>();
        for (String str : this.zzaFK.keySet()) {
            arrayList.add(new zza(str, this.zzaFK.get(str)));
        }
        return arrayList;
    }

    public String zzxY() {
        return this.zzaFM;
    }
}
