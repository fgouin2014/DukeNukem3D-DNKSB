package com.google.android.gms.ads;

import com.google.android.gms.internal.zzmb;

/* JADX INFO: loaded from: classes2.dex */
@zzmb
public final class VideoOptions {
    private final boolean zzrQ;

    public static final class Builder {
        private boolean zzrQ = false;

        public VideoOptions build() {
            return new VideoOptions(this);
        }

        public Builder setStartMuted(boolean z) {
            this.zzrQ = z;
            return this;
        }
    }

    private VideoOptions(Builder builder) {
        this.zzrQ = builder.zzrQ;
    }

    public boolean getStartMuted() {
        return this.zzrQ;
    }
}
