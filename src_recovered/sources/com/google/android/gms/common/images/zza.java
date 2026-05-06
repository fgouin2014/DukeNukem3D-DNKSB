package com.google.android.gms.common.images;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import com.google.android.gms.common.images.ImageManager;
import com.google.android.gms.common.internal.zzaa;
import com.google.android.gms.internal.zzabt;
import com.google.android.gms.internal.zzabu;
import com.google.android.gms.internal.zzabv;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zza {
    final C0001zza zzaCV;
    protected int zzaCX;
    protected int zzaCW = 0;
    protected boolean zzaCY = false;
    private boolean zzaCZ = true;
    private boolean zzaDa = false;
    private boolean zzaDb = true;

    /* JADX INFO: renamed from: com.google.android.gms.common.images.zza$zza, reason: collision with other inner class name */
    static final class C0001zza {
        public final Uri uri;

        public C0001zza(Uri uri) {
            this.uri = uri;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof C0001zza)) {
                return false;
            }
            if (this == obj) {
                return true;
            }
            return zzaa.equal(((C0001zza) obj).uri, this.uri);
        }

        public int hashCode() {
            return zzaa.hashCode(this.uri);
        }
    }

    public static final class zzb extends zza {
        private WeakReference<ImageView> zzaDc;

        public zzb(ImageView imageView, int i) {
            super(null, i);
            com.google.android.gms.common.internal.zzc.zzt(imageView);
            this.zzaDc = new WeakReference<>(imageView);
        }

        public zzb(ImageView imageView, Uri uri) {
            super(uri, 0);
            com.google.android.gms.common.internal.zzc.zzt(imageView);
            this.zzaDc = new WeakReference<>(imageView);
        }

        private void zza(ImageView imageView, Drawable drawable, boolean z, boolean z2, boolean z3) {
            boolean z4 = (z2 || z3) ? false : true;
            if (z4 && (imageView instanceof zzabu)) {
                int iZzwO = ((zzabu) imageView).zzwO();
                if (this.zzaCX != 0 && iZzwO == this.zzaCX) {
                    return;
                }
            }
            boolean zZzc = zzc(z, z2);
            Drawable drawableZza = zZzc ? zza(imageView.getDrawable(), drawable) : drawable;
            imageView.setImageDrawable(drawableZza);
            if (imageView instanceof zzabu) {
                zzabu zzabuVar = (zzabu) imageView;
                zzabuVar.zzr(z3 ? this.zzaCV.uri : null);
                zzabuVar.zzcK(z4 ? this.zzaCX : 0);
            }
            if (zZzc) {
                ((zzabt) drawableZza).startTransition(250);
            }
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof zzb)) {
                return false;
            }
            if (this == obj) {
                return true;
            }
            ImageView imageView = this.zzaDc.get();
            ImageView imageView2 = ((zzb) obj).zzaDc.get();
            return (imageView2 == null || imageView == null || !zzaa.equal(imageView2, imageView)) ? false : true;
        }

        public int hashCode() {
            return 0;
        }

        @Override // com.google.android.gms.common.images.zza
        protected void zza(Drawable drawable, boolean z, boolean z2, boolean z3) {
            ImageView imageView = this.zzaDc.get();
            if (imageView != null) {
                zza(imageView, drawable, z, z2, z3);
            }
        }
    }

    public static final class zzc extends zza {
        private WeakReference<ImageManager.OnImageLoadedListener> zzaDd;

        public zzc(ImageManager.OnImageLoadedListener onImageLoadedListener, Uri uri) {
            super(uri, 0);
            com.google.android.gms.common.internal.zzc.zzt(onImageLoadedListener);
            this.zzaDd = new WeakReference<>(onImageLoadedListener);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof zzc)) {
                return false;
            }
            if (this == obj) {
                return true;
            }
            zzc zzcVar = (zzc) obj;
            ImageManager.OnImageLoadedListener onImageLoadedListener = this.zzaDd.get();
            ImageManager.OnImageLoadedListener onImageLoadedListener2 = zzcVar.zzaDd.get();
            return onImageLoadedListener2 != null && onImageLoadedListener != null && zzaa.equal(onImageLoadedListener2, onImageLoadedListener) && zzaa.equal(zzcVar.zzaCV, this.zzaCV);
        }

        public int hashCode() {
            return zzaa.hashCode(this.zzaCV);
        }

        @Override // com.google.android.gms.common.images.zza
        protected void zza(Drawable drawable, boolean z, boolean z2, boolean z3) {
            ImageManager.OnImageLoadedListener onImageLoadedListener;
            if (z2 || (onImageLoadedListener = this.zzaDd.get()) == null) {
                return;
            }
            onImageLoadedListener.onImageLoaded(this.zzaCV.uri, drawable, z3);
        }
    }

    public zza(Uri uri, int i) {
        this.zzaCX = 0;
        this.zzaCV = new C0001zza(uri);
        this.zzaCX = i;
    }

    private Drawable zza(Context context, zzabv zzabvVar, int i) {
        return context.getResources().getDrawable(i);
    }

    protected zzabt zza(Drawable drawable, Drawable drawable2) {
        if (drawable == null) {
            drawable = null;
        } else if (drawable instanceof zzabt) {
            drawable = ((zzabt) drawable).zzwM();
        }
        return new zzabt(drawable, drawable2);
    }

    void zza(Context context, Bitmap bitmap, boolean z) {
        com.google.android.gms.common.internal.zzc.zzt(bitmap);
        zza(new BitmapDrawable(context.getResources(), bitmap), z, false, true);
    }

    void zza(Context context, zzabv zzabvVar) {
        if (this.zzaDb) {
            zza(null, false, true, false);
        }
    }

    void zza(Context context, zzabv zzabvVar, boolean z) {
        zza(this.zzaCX != 0 ? zza(context, zzabvVar, this.zzaCX) : null, z, false, false);
    }

    protected abstract void zza(Drawable drawable, boolean z, boolean z2, boolean z3);

    protected boolean zzc(boolean z, boolean z2) {
        return (!this.zzaCZ || z2 || z) ? false : true;
    }

    public void zzcI(int i) {
        this.zzaCX = i;
    }
}
