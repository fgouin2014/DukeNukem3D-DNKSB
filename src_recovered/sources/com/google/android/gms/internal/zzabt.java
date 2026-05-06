package com.google.android.gms.internal;

import android.annotation.TargetApi;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;

/* JADX INFO: loaded from: classes2.dex */
public final class zzabt extends Drawable implements Drawable.Callback {
    private int mFrom;
    private boolean zzaCZ;
    private int zzaDe;
    private int zzaDf;
    private int zzaDg;
    private int zzaDh;
    private int zzaDi;
    private boolean zzaDj;
    private zzb zzaDk;
    private Drawable zzaDl;
    private Drawable zzaDm;
    private boolean zzaDn;
    private boolean zzaDo;
    private boolean zzaDp;
    private int zzaDq;
    private long zzaed;

    private static final class zza extends Drawable {
        private static final zza zzaDr = new zza();
        private static final C0023zza zzaDs = new C0023zza();

        /* JADX INFO: renamed from: com.google.android.gms.internal.zzabt$zza$zza, reason: collision with other inner class name */
        private static final class C0023zza extends Drawable.ConstantState {
            private C0023zza() {
            }

            @Override // android.graphics.drawable.Drawable.ConstantState
            public int getChangingConfigurations() {
                return 0;
            }

            @Override // android.graphics.drawable.Drawable.ConstantState
            public Drawable newDrawable() {
                return zza.zzaDr;
            }
        }

        private zza() {
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
        }

        @Override // android.graphics.drawable.Drawable
        public Drawable.ConstantState getConstantState() {
            return zzaDs;
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return -2;
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i) {
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
        }
    }

    static final class zzb extends Drawable.ConstantState {
        int mChangingConfigurations;
        int zzaDt;

        zzb(zzb zzbVar) {
            if (zzbVar != null) {
                this.mChangingConfigurations = zzbVar.mChangingConfigurations;
                this.zzaDt = zzbVar.zzaDt;
            }
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.mChangingConfigurations;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new zzabt(this);
        }
    }

    public zzabt(Drawable drawable, Drawable drawable2) {
        this(null);
        drawable = drawable == null ? zza.zzaDr : drawable;
        this.zzaDl = drawable;
        drawable.setCallback(this);
        this.zzaDk.zzaDt |= drawable.getChangingConfigurations();
        drawable2 = drawable2 == null ? zza.zzaDr : drawable2;
        this.zzaDm = drawable2;
        drawable2.setCallback(this);
        this.zzaDk.zzaDt |= drawable2.getChangingConfigurations();
    }

    zzabt(zzb zzbVar) {
        this.zzaDe = 0;
        this.zzaDg = 255;
        this.zzaDi = 0;
        this.zzaCZ = true;
        this.zzaDk = new zzb(zzbVar);
    }

    public boolean canConstantState() {
        if (!this.zzaDn) {
            this.zzaDo = (this.zzaDl.getConstantState() == null || this.zzaDm.getConstantState() == null) ? false : true;
            this.zzaDn = true;
        }
        return this.zzaDo;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        boolean z = false;
        switch (this.zzaDe) {
            case 1:
                this.zzaed = SystemClock.uptimeMillis();
                this.zzaDe = 2;
                break;
            case 2:
                if (this.zzaed >= 0) {
                    float fUptimeMillis = (SystemClock.uptimeMillis() - this.zzaed) / this.zzaDh;
                    boolean z2 = fUptimeMillis >= 1.0f;
                    if (z2) {
                        this.zzaDe = 0;
                    }
                    this.zzaDi = (int) ((Math.min(fUptimeMillis, 1.0f) * (this.zzaDf + 0)) + 0.0f);
                    z = z2;
                    break;
                }
            default:
                z = true;
                break;
        }
        int i = this.zzaDi;
        boolean z3 = this.zzaCZ;
        Drawable drawable = this.zzaDl;
        Drawable drawable2 = this.zzaDm;
        if (z) {
            if (!z3 || i == 0) {
                drawable.draw(canvas);
            }
            if (i == this.zzaDg) {
                drawable2.setAlpha(this.zzaDg);
                drawable2.draw(canvas);
                return;
            }
            return;
        }
        if (z3) {
            drawable.setAlpha(this.zzaDg - i);
        }
        drawable.draw(canvas);
        if (z3) {
            drawable.setAlpha(this.zzaDg);
        }
        if (i > 0) {
            drawable2.setAlpha(i);
            drawable2.draw(canvas);
            drawable2.setAlpha(this.zzaDg);
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        return super.getChangingConfigurations() | this.zzaDk.mChangingConfigurations | this.zzaDk.zzaDt;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (!canConstantState()) {
            return null;
        }
        this.zzaDk.mChangingConfigurations = getChangingConfigurations();
        return this.zzaDk;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return Math.max(this.zzaDl.getIntrinsicHeight(), this.zzaDm.getIntrinsicHeight());
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return Math.max(this.zzaDl.getIntrinsicWidth(), this.zzaDm.getIntrinsicWidth());
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        if (!this.zzaDp) {
            this.zzaDq = Drawable.resolveOpacity(this.zzaDl.getOpacity(), this.zzaDm.getOpacity());
            this.zzaDp = true;
        }
        return this.zzaDq;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    @TargetApi(11)
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback;
        if (!com.google.android.gms.common.util.zzs.zzyx() || (callback = getCallback()) == null) {
            return;
        }
        callback.invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.zzaDj && super.mutate() == this) {
            if (!canConstantState()) {
                throw new IllegalStateException("One or more children of this LayerDrawable does not have constant state; this drawable cannot be mutated.");
            }
            this.zzaDl.mutate();
            this.zzaDm.mutate();
            this.zzaDj = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        this.zzaDl.setBounds(rect);
        this.zzaDm.setBounds(rect);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    @TargetApi(11)
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback;
        if (!com.google.android.gms.common.util.zzs.zzyx() || (callback = getCallback()) == null) {
            return;
        }
        callback.scheduleDrawable(this, runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.zzaDi == this.zzaDg) {
            this.zzaDi = i;
        }
        this.zzaDg = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.zzaDl.setColorFilter(colorFilter);
        this.zzaDm.setColorFilter(colorFilter);
    }

    public void startTransition(int i) {
        this.mFrom = 0;
        this.zzaDf = this.zzaDg;
        this.zzaDi = 0;
        this.zzaDh = i;
        this.zzaDe = 1;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    @TargetApi(11)
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback;
        if (!com.google.android.gms.common.util.zzs.zzyx() || (callback = getCallback()) == null) {
            return;
        }
        callback.unscheduleDrawable(this, runnable);
    }

    public Drawable zzwM() {
        return this.zzaDm;
    }
}
