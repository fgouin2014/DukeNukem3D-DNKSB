package com.google.android.gms.internal;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.support.annotation.NonNull;
import android.support.v4.util.ArrayMap;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
@TargetApi(11)
public final class zzaay extends Fragment implements zzaax {
    private static WeakHashMap<Activity, WeakReference<zzaay>> zzaBt = new WeakHashMap<>();
    private Bundle zzaBv;
    private Map<String, zzaaw> zzaBu = new ArrayMap();
    private int zzJh = 0;

    private void zzb(final String str, @NonNull final zzaaw zzaawVar) {
        if (this.zzJh > 0) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.google.android.gms.internal.zzaay.1
                @Override // java.lang.Runnable
                public void run() {
                    if (zzaay.this.zzJh >= 1) {
                        zzaawVar.onCreate(zzaay.this.zzaBv != null ? zzaay.this.zzaBv.getBundle(str) : null);
                    }
                    if (zzaay.this.zzJh >= 2) {
                        zzaawVar.onStart();
                    }
                    if (zzaay.this.zzJh >= 3) {
                        zzaawVar.onStop();
                    }
                    if (zzaay.this.zzJh >= 4) {
                        zzaawVar.onDestroy();
                    }
                }
            });
        }
    }

    public static zzaay zzt(Activity activity) {
        zzaay zzaayVar;
        WeakReference<zzaay> weakReference = zzaBt.get(activity);
        if (weakReference == null || (zzaayVar = weakReference.get()) == null) {
            try {
                zzaayVar = (zzaay) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
                if (zzaayVar == null || zzaayVar.isRemoving()) {
                    zzaayVar = new zzaay();
                    activity.getFragmentManager().beginTransaction().add(zzaayVar, "LifecycleFragmentImpl").commitAllowingStateLoss();
                }
                zzaBt.put(activity, new WeakReference<>(zzaayVar));
            } catch (ClassCastException e) {
                throw new IllegalStateException("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e);
            }
        }
        return zzaayVar;
    }

    @Override // android.app.Fragment
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        Iterator<zzaaw> it = this.zzaBu.values().iterator();
        while (it.hasNext()) {
            it.next().dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // android.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        Iterator<zzaaw> it = this.zzaBu.values().iterator();
        while (it.hasNext()) {
            it.next().onActivityResult(i, i2, intent);
        }
    }

    @Override // android.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.zzJh = 1;
        this.zzaBv = bundle;
        for (Map.Entry<String, zzaaw> entry : this.zzaBu.entrySet()) {
            entry.getValue().onCreate(bundle != null ? bundle.getBundle(entry.getKey()) : null);
        }
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.zzJh = 4;
        Iterator<zzaaw> it = this.zzaBu.values().iterator();
        while (it.hasNext()) {
            it.next().onDestroy();
        }
    }

    @Override // android.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        if (bundle == null) {
            return;
        }
        for (Map.Entry<String, zzaaw> entry : this.zzaBu.entrySet()) {
            Bundle bundle2 = new Bundle();
            entry.getValue().onSaveInstanceState(bundle2);
            bundle.putBundle(entry.getKey(), bundle2);
        }
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
        this.zzJh = 2;
        Iterator<zzaaw> it = this.zzaBu.values().iterator();
        while (it.hasNext()) {
            it.next().onStart();
        }
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
        this.zzJh = 3;
        Iterator<zzaaw> it = this.zzaBu.values().iterator();
        while (it.hasNext()) {
            it.next().onStop();
        }
    }

    @Override // com.google.android.gms.internal.zzaax
    public <T extends zzaaw> T zza(String str, Class<T> cls) {
        return cls.cast(this.zzaBu.get(str));
    }

    @Override // com.google.android.gms.internal.zzaax
    public void zza(String str, @NonNull zzaaw zzaawVar) {
        if (this.zzaBu.containsKey(str)) {
            throw new IllegalArgumentException(new StringBuilder(String.valueOf(str).length() + 59).append("LifecycleCallback with tag ").append(str).append(" already added to this fragment.").toString());
        }
        this.zzaBu.put(str, zzaawVar);
        zzb(str, zzaawVar);
    }

    @Override // com.google.android.gms.internal.zzaax
    public Activity zzwo() {
        return getActivity();
    }
}
