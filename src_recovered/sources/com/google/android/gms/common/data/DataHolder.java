package com.google.android.gms.common.data;

import android.content.ContentValues;
import android.database.CharArrayBuffer;
import android.database.CursorIndexOutOfBoundsException;
import android.database.CursorWindow;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.internal.zzac;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@KeepName
public final class DataHolder extends com.google.android.gms.common.internal.safeparcel.zza implements Closeable {
    public static final Parcelable.Creator<DataHolder> CREATOR = new zze();
    private static final zza zzaCx = new zza(new String[0], null) { // from class: com.google.android.gms.common.data.DataHolder.1
        @Override // com.google.android.gms.common.data.DataHolder.zza
        public zza zza(ContentValues contentValues) {
            throw new UnsupportedOperationException("Cannot add data to empty builder");
        }

        @Override // com.google.android.gms.common.data.DataHolder.zza
        public zza zzb(HashMap<String, Object> map) {
            throw new UnsupportedOperationException("Cannot add data to empty builder");
        }
    };
    boolean mClosed;
    final int mVersionCode;
    private final String[] zzaCq;
    Bundle zzaCr;
    private final CursorWindow[] zzaCs;
    private final Bundle zzaCt;
    int[] zzaCu;
    int zzaCv;
    private boolean zzaCw;
    private final int zzauz;

    public static class zza {
        private final HashMap<Object, Integer> zzaCA;
        private boolean zzaCB;
        private String zzaCC;
        private final String[] zzaCq;
        private final ArrayList<HashMap<String, Object>> zzaCy;
        private final String zzaCz;

        private zza(String[] strArr, String str) {
            this.zzaCq = (String[]) zzac.zzw(strArr);
            this.zzaCy = new ArrayList<>();
            this.zzaCz = str;
            this.zzaCA = new HashMap<>();
            this.zzaCB = false;
            this.zzaCC = null;
        }

        private int zzc(HashMap<String, Object> map) {
            Object obj;
            if (this.zzaCz != null && (obj = map.get(this.zzaCz)) != null) {
                Integer num = this.zzaCA.get(obj);
                if (num != null) {
                    return num.intValue();
                }
                this.zzaCA.put(obj, Integer.valueOf(this.zzaCy.size()));
                return -1;
            }
            return -1;
        }

        public zza zza(ContentValues contentValues) {
            com.google.android.gms.common.internal.zzc.zzt(contentValues);
            HashMap<String, Object> map = new HashMap<>(contentValues.size());
            for (Map.Entry<String, Object> entry : contentValues.valueSet()) {
                map.put(entry.getKey(), entry.getValue());
            }
            return zzb(map);
        }

        public zza zzb(HashMap<String, Object> map) {
            com.google.android.gms.common.internal.zzc.zzt(map);
            int iZzc = zzc(map);
            if (iZzc == -1) {
                this.zzaCy.add(map);
            } else {
                this.zzaCy.remove(iZzc);
                this.zzaCy.add(iZzc, map);
            }
            this.zzaCB = false;
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public DataHolder zzcE(int i) {
            return new DataHolder(this, i, (Bundle) null);
        }
    }

    public static class zzb extends RuntimeException {
        public zzb(String str) {
            super(str);
        }
    }

    DataHolder(int i, String[] strArr, CursorWindow[] cursorWindowArr, int i2, Bundle bundle) {
        this.mClosed = false;
        this.zzaCw = true;
        this.mVersionCode = i;
        this.zzaCq = strArr;
        this.zzaCs = cursorWindowArr;
        this.zzauz = i2;
        this.zzaCt = bundle;
    }

    private DataHolder(zza zzaVar, int i, Bundle bundle) {
        this(zzaVar.zzaCq, zza(zzaVar, -1), i, bundle);
    }

    public DataHolder(String[] strArr, CursorWindow[] cursorWindowArr, int i, Bundle bundle) {
        this.mClosed = false;
        this.zzaCw = true;
        this.mVersionCode = 1;
        this.zzaCq = (String[]) zzac.zzw(strArr);
        this.zzaCs = (CursorWindow[]) zzac.zzw(cursorWindowArr);
        this.zzauz = i;
        this.zzaCt = bundle;
        zzwD();
    }

    public static DataHolder zza(int i, Bundle bundle) {
        return new DataHolder(zzaCx, i, bundle);
    }

    private static CursorWindow[] zza(zza zzaVar, int i) {
        CursorWindow cursorWindow;
        int i2;
        boolean z;
        if (zzaVar.zzaCq.length == 0) {
            return new CursorWindow[0];
        }
        List listSubList = (i < 0 || i >= zzaVar.zzaCy.size()) ? zzaVar.zzaCy : zzaVar.zzaCy.subList(0, i);
        int size = listSubList.size();
        CursorWindow cursorWindow2 = new CursorWindow(false);
        ArrayList arrayList = new ArrayList();
        arrayList.add(cursorWindow2);
        cursorWindow2.setNumColumns(zzaVar.zzaCq.length);
        boolean z2 = false;
        int i3 = 0;
        while (i3 < size) {
            try {
                if (!cursorWindow2.allocRow()) {
                    Log.d("DataHolder", new StringBuilder(72).append("Allocating additional cursor window for large data set (row ").append(i3).append(")").toString());
                    cursorWindow2 = new CursorWindow(false);
                    cursorWindow2.setStartPosition(i3);
                    cursorWindow2.setNumColumns(zzaVar.zzaCq.length);
                    arrayList.add(cursorWindow2);
                    if (!cursorWindow2.allocRow()) {
                        Log.e("DataHolder", "Unable to allocate row to hold data.");
                        arrayList.remove(cursorWindow2);
                        return (CursorWindow[]) arrayList.toArray(new CursorWindow[arrayList.size()]);
                    }
                }
                Map map = (Map) listSubList.get(i3);
                boolean zPutDouble = true;
                for (int i4 = 0; i4 < zzaVar.zzaCq.length && zPutDouble; i4++) {
                    String str = zzaVar.zzaCq[i4];
                    Object obj = map.get(str);
                    if (obj == null) {
                        zPutDouble = cursorWindow2.putNull(i3, i4);
                    } else if (obj instanceof String) {
                        zPutDouble = cursorWindow2.putString((String) obj, i3, i4);
                    } else if (obj instanceof Long) {
                        zPutDouble = cursorWindow2.putLong(((Long) obj).longValue(), i3, i4);
                    } else if (obj instanceof Integer) {
                        zPutDouble = cursorWindow2.putLong(((Integer) obj).intValue(), i3, i4);
                    } else if (obj instanceof Boolean) {
                        zPutDouble = cursorWindow2.putLong(((Boolean) obj).booleanValue() ? 1L : 0L, i3, i4);
                    } else if (obj instanceof byte[]) {
                        zPutDouble = cursorWindow2.putBlob((byte[]) obj, i3, i4);
                    } else if (obj instanceof Double) {
                        zPutDouble = cursorWindow2.putDouble(((Double) obj).doubleValue(), i3, i4);
                    } else {
                        if (!(obj instanceof Float)) {
                            String strValueOf = String.valueOf(obj);
                            throw new IllegalArgumentException(new StringBuilder(String.valueOf(str).length() + 32 + String.valueOf(strValueOf).length()).append("Unsupported object for column ").append(str).append(": ").append(strValueOf).toString());
                        }
                        zPutDouble = cursorWindow2.putDouble(((Float) obj).floatValue(), i3, i4);
                    }
                }
                if (zPutDouble) {
                    cursorWindow = cursorWindow2;
                    i2 = i3;
                    z = false;
                } else {
                    if (z2) {
                        throw new zzb("Could not add the value to a new CursorWindow. The size of value may be larger than what a CursorWindow can handle.");
                    }
                    Log.d("DataHolder", new StringBuilder(74).append("Couldn't populate window data for row ").append(i3).append(" - allocating new window.").toString());
                    cursorWindow2.freeLastRow();
                    cursorWindow = new CursorWindow(false);
                    cursorWindow.setStartPosition(i3);
                    cursorWindow.setNumColumns(zzaVar.zzaCq.length);
                    arrayList.add(cursorWindow);
                    i2 = i3 - 1;
                    z = true;
                }
                i3 = i2 + 1;
                z2 = z;
                cursorWindow2 = cursorWindow;
            } catch (RuntimeException e) {
                int size2 = arrayList.size();
                for (int i5 = 0; i5 < size2; i5++) {
                    ((CursorWindow) arrayList.get(i5)).close();
                }
                throw e;
            }
        }
        return (CursorWindow[]) arrayList.toArray(new CursorWindow[arrayList.size()]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static zza zzc(String[] strArr) {
        return new zza(strArr, null);
    }

    public static DataHolder zzcD(int i) {
        return zza(i, (Bundle) null);
    }

    private void zzi(String str, int i) {
        if (this.zzaCr == null || !this.zzaCr.containsKey(str)) {
            String strValueOf = String.valueOf(str);
            throw new IllegalArgumentException(strValueOf.length() != 0 ? "No such column: ".concat(strValueOf) : new String("No such column: "));
        }
        if (isClosed()) {
            throw new IllegalArgumentException("Buffer is closed.");
        }
        if (i < 0 || i >= this.zzaCv) {
            throw new CursorIndexOutOfBoundsException(i, this.zzaCv);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this) {
            if (!this.mClosed) {
                this.mClosed = true;
                for (int i = 0; i < this.zzaCs.length; i++) {
                    this.zzaCs[i].close();
                }
            }
        }
    }

    protected void finalize() throws Throwable {
        try {
            if (this.zzaCw && this.zzaCs.length > 0 && !isClosed()) {
                close();
                String strValueOf = String.valueOf(toString());
                Log.e("DataBuffer", new StringBuilder(String.valueOf(strValueOf).length() + 178).append("Internal data leak within a DataBuffer object detected!  Be sure to explicitly call release() on all DataBuffer extending objects when you are done with them. (internal object: ").append(strValueOf).append(")").toString());
            }
        } finally {
            super.finalize();
        }
    }

    public int getCount() {
        return this.zzaCv;
    }

    public int getStatusCode() {
        return this.zzauz;
    }

    public boolean isClosed() {
        boolean z;
        synchronized (this) {
            z = this.mClosed;
        }
        return z;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zze.zza(this, parcel, i);
    }

    public void zza(String str, int i, int i2, CharArrayBuffer charArrayBuffer) {
        zzi(str, i);
        this.zzaCs[i2].copyStringToBuffer(i, this.zzaCr.getInt(str), charArrayBuffer);
    }

    public long zzb(String str, int i, int i2) {
        zzi(str, i);
        return this.zzaCs[i2].getLong(i, this.zzaCr.getInt(str));
    }

    public int zzc(String str, int i, int i2) {
        zzi(str, i);
        return this.zzaCs[i2].getInt(i, this.zzaCr.getInt(str));
    }

    public int zzcC(int i) {
        int i2 = 0;
        zzac.zzar(i >= 0 && i < this.zzaCv);
        while (true) {
            if (i2 >= this.zzaCu.length) {
                break;
            }
            if (i < this.zzaCu[i2]) {
                i2--;
                break;
            }
            i2++;
        }
        return i2 == this.zzaCu.length ? i2 - 1 : i2;
    }

    public String zzd(String str, int i, int i2) {
        zzi(str, i);
        return this.zzaCs[i2].getString(i, this.zzaCr.getInt(str));
    }

    public boolean zzdj(String str) {
        return this.zzaCr.containsKey(str);
    }

    public boolean zze(String str, int i, int i2) {
        zzi(str, i);
        return Long.valueOf(this.zzaCs[i2].getLong(i, this.zzaCr.getInt(str))).longValue() == 1;
    }

    public float zzf(String str, int i, int i2) {
        zzi(str, i);
        return this.zzaCs[i2].getFloat(i, this.zzaCr.getInt(str));
    }

    public byte[] zzg(String str, int i, int i2) {
        zzi(str, i);
        return this.zzaCs[i2].getBlob(i, this.zzaCr.getInt(str));
    }

    public Uri zzh(String str, int i, int i2) {
        String strZzd = zzd(str, i, i2);
        if (strZzd == null) {
            return null;
        }
        return Uri.parse(strZzd);
    }

    public boolean zzi(String str, int i, int i2) {
        zzi(str, i);
        return this.zzaCs[i2].isNull(i, this.zzaCr.getInt(str));
    }

    public void zzwD() {
        int numRows = 0;
        this.zzaCr = new Bundle();
        for (int i = 0; i < this.zzaCq.length; i++) {
            this.zzaCr.putInt(this.zzaCq[i], i);
        }
        this.zzaCu = new int[this.zzaCs.length];
        for (int i2 = 0; i2 < this.zzaCs.length; i2++) {
            this.zzaCu[i2] = numRows;
            numRows += this.zzaCs[i2].getNumRows() - (numRows - this.zzaCs[i2].getStartPosition());
        }
        this.zzaCv = numRows;
    }

    String[] zzwE() {
        return this.zzaCq;
    }

    CursorWindow[] zzwF() {
        return this.zzaCs;
    }

    public Bundle zzwy() {
        return this.zzaCt;
    }
}
