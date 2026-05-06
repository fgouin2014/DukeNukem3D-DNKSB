package com.google.android.gms.common.util;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public class zzv {
    private static final Pattern zzaHb = Pattern.compile("\\$\\{(.*?)\\}");

    public static boolean zzdD(String str) {
        return str == null || str.trim().isEmpty();
    }
}
