package com.google.android.gms.internal;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.support.annotation.NonNull;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.support.v4.util.ArrayMap;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class zzabm extends Fragment implements zzaax {
    private static WeakHashMap<FragmentActivity, WeakReference<zzabm>> zzaBt = new WeakHashMap<>();
    private Bundle zzaBv;
    private Map<String, zzaaw> zzaBu = new ArrayMap();
    private int zzJh = 0;

    public static zzabm zza(FragmentActivity fragmentActivity) {
        zzabm zzabmVar;
        WeakReference<zzabm> weakReference = zzaBt.get(fragmentActivity);
        if (weakReference == null || (zzabmVar = weakReference.get()) == null) {
            try {
                zzabmVar = (zzabm) fragmentActivity.getSupportFragmentManager().findFragmentByTag("SupportLifecycleFragmentImpl");
                if (zzabmVar == null || zzabmVar.isRemoving()) {
                    zzabmVar = new zzabm();
                    fragmentActivity.getSupportFragmentManager().beginTransaction().add(zzabmVar, "SupportLifecycleFragmentImpl").commitAllowingStateLoss();
                }
                zzaBt.put(fragmentActivity, new WeakReference<>(zzabmVar));
            } catch (ClassCastException e) {
                throw new IllegalStateException("Fragment with tag SupportLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e);
            }
        }
        return zzabmVar;
    }

    private void zzb(final String str, @NonNull final zzaaw zzaawVar) {
        if (this.zzJh > 0) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.google.android.gms.internal.zzabm.1
                @Override // java.lang.Runnable
                public void run() {
                    if (zzabm.this.zzJh >= 1) {
                        zzaawVar.onCreate(zzabm.this.zzaBv != null ? zzabm.this.zzaBv.getBundle(str) : null);
                    }
                    if (zzabm.this.zzJh >= 2) {
                        zzaawVar.onStart();
                    }
                    if (zzabm.this.zzJh >= 3) {
                        zzaawVar.onStop();
                    }
                    if (zzabm.this.zzJh >= 4) {
                        zzaawVar.onDestroy();
                    }
                }
            });
        }
    }

    @Override // android.support.v4.app.Fragment
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        Iterator<zzaaw> it = this.zzaBu.values().iterator();
        while (it.hasNext()) {
            it.next().dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        Iterator<zzaaw> it = this.zzaBu.values().iterator();
        while (it.hasNext()) {
            it.next().onActivityResult(i, i2, intent);
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.zzJh = 1;
        this.zzaBv = bundle;
        for (Map.Entry<String, zzaaw> entry : this.zzaBu.entrySet()) {
            entry.getValue().onCreate(bundle != null ? bundle.getBundle(entry.getKey()) : null);
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.zzJh = 4;
        Iterator<zzaaw> it = this.zzaBu.values().iterator();
        while (it.hasNext()) {
            it.next().onDestroy();
        }
    }

    @Override // android.support.v4.app.Fragment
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

    @Override // android.support.v4.app.Fragment
    public void onStart() {
        super.onStart();
        this.zzJh = 2;
        Iterator<zzaaw> it = this.zzaBu.values().iterator();
        while (it.hasNext()) {
            it.next().onStart();
        }
    }

    @Override // android.support.v4.app.Fragment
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
    /* JADX INFO: renamed from: zzws, reason: merged with bridge method [inline-methods] */
    public FragmentActivity zzwo() {
        return getActivity();
    }
}
