package com.google.android.gms.internal;

import com.google.android.gms.internal.zzbun;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class zzbuo<M extends zzbun<M>, T> {
    public final int tag;
    protected final int type;
    protected final Class<T> zzciF;
    protected final boolean zzcrY;

    private zzbuo(int i, Class<T> cls, int i2, boolean z) {
        this.type = i;
        this.zzciF = cls;
        this.tag = i2;
        this.zzcrY = z;
    }

    public static <M extends zzbun<M>, T extends zzbut> zzbuo<M, T> zza(int i, Class<T> cls, long j) {
        return new zzbuo<>(i, cls, (int) j, false);
    }

    private T zzaa(List<zzbuv> list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            zzbuv zzbuvVar = list.get(i);
            if (zzbuvVar.zzcsh.length != 0) {
                zza(zzbuvVar, arrayList);
            }
        }
        int size = arrayList.size();
        if (size == 0) {
            return null;
        }
        T tCast = this.zzciF.cast(Array.newInstance(this.zzciF.getComponentType(), size));
        for (int i2 = 0; i2 < size; i2++) {
            Array.set(tCast, i2, arrayList.get(i2));
        }
        return tCast;
    }

    private T zzab(List<zzbuv> list) {
        if (list.isEmpty()) {
            return null;
        }
        return this.zzciF.cast(zzaM(zzbul.zzad(list.get(list.size() - 1).zzcsh)));
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (!(obj instanceof zzbuo)) {
                return false;
            }
            zzbuo zzbuoVar = (zzbuo) obj;
            if (this.type != zzbuoVar.type || this.zzciF != zzbuoVar.zzciF || this.tag != zzbuoVar.tag || this.zzcrY != zzbuoVar.zzcrY) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        int i = this.type;
        int iHashCode = this.zzciF.hashCode();
        return (this.zzcrY ? 1 : 0) + ((((((i + 1147) * 31) + iHashCode) * 31) + this.tag) * 31);
    }

    final T zzZ(List<zzbuv> list) {
        if (list == null) {
            return null;
        }
        return this.zzcrY ? zzaa(list) : zzab(list);
    }

    protected void zza(zzbuv zzbuvVar, List<Object> list) {
        list.add(zzaM(zzbul.zzad(zzbuvVar.zzcsh)));
    }

    void zza(Object obj, zzbum zzbumVar) throws IOException {
        if (this.zzcrY) {
            zzc(obj, zzbumVar);
        } else {
            zzb(obj, zzbumVar);
        }
    }

    protected Object zzaM(zzbul zzbulVar) {
        Class componentType = this.zzcrY ? this.zzciF.getComponentType() : this.zzciF;
        try {
            switch (this.type) {
                case 10:
                    zzbut zzbutVar = (zzbut) componentType.newInstance();
                    zzbulVar.zza(zzbutVar, zzbuw.zzqB(this.tag));
                    return zzbutVar;
                case 11:
                    zzbut zzbutVar2 = (zzbut) componentType.newInstance();
                    zzbulVar.zza(zzbutVar2);
                    return zzbutVar2;
                default:
                    throw new IllegalArgumentException(new StringBuilder(24).append("Unknown type ").append(this.type).toString());
            }
        } catch (IOException e) {
            throw new IllegalArgumentException("Error reading extension field", e);
        } catch (IllegalAccessException e2) {
            String strValueOf = String.valueOf(componentType);
            throw new IllegalArgumentException(new StringBuilder(String.valueOf(strValueOf).length() + 33).append("Error creating instance of class ").append(strValueOf).toString(), e2);
        } catch (InstantiationException e3) {
            String strValueOf2 = String.valueOf(componentType);
            throw new IllegalArgumentException(new StringBuilder(String.valueOf(strValueOf2).length() + 33).append("Error creating instance of class ").append(strValueOf2).toString(), e3);
        }
    }

    int zzaR(Object obj) {
        return this.zzcrY ? zzaS(obj) : zzaT(obj);
    }

    protected int zzaS(Object obj) {
        int iZzaT = 0;
        int length = Array.getLength(obj);
        for (int i = 0; i < length; i++) {
            if (Array.get(obj, i) != null) {
                iZzaT += zzaT(Array.get(obj, i));
            }
        }
        return iZzaT;
    }

    protected int zzaT(Object obj) {
        int iZzqB = zzbuw.zzqB(this.tag);
        switch (this.type) {
            case 10:
                return zzbum.zzb(iZzqB, (zzbut) obj);
            case 11:
                return zzbum.zzc(iZzqB, (zzbut) obj);
            default:
                throw new IllegalArgumentException(new StringBuilder(24).append("Unknown type ").append(this.type).toString());
        }
    }

    protected void zzb(Object obj, zzbum zzbumVar) {
        try {
            zzbumVar.zzqt(this.tag);
            switch (this.type) {
                case 10:
                    int iZzqB = zzbuw.zzqB(this.tag);
                    zzbumVar.zzb((zzbut) obj);
                    zzbumVar.zzJ(iZzqB, 4);
                    return;
                case 11:
                    zzbumVar.zzc((zzbut) obj);
                    return;
                default:
                    throw new IllegalArgumentException(new StringBuilder(24).append("Unknown type ").append(this.type).toString());
            }
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
    }

    protected void zzc(Object obj, zzbum zzbumVar) {
        int length = Array.getLength(obj);
        for (int i = 0; i < length; i++) {
            Object obj2 = Array.get(obj, i);
            if (obj2 != null) {
                zzb(obj2, zzbumVar);
            }
        }
    }
}
