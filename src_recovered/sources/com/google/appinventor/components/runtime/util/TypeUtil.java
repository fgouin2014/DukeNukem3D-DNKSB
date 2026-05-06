package com.google.appinventor.components.runtime.util;

import com.google.appinventor.components.runtime.errors.DispatchableError;

/* JADX INFO: loaded from: classes.dex */
public final class TypeUtil {
    private TypeUtil() {
    }

    public static <T> T cast(Object o, Class<T> tClass, String expected) {
        if (o == null) {
            return null;
        }
        if (tClass.isInstance(o)) {
            return tClass.cast(o);
        }
        throw new DispatchableError(ErrorMessages.ERROR_INVALID_TYPE, o.getClass().getSimpleName(), expected);
    }

    public static <T> T castNotNull(Object obj, Class<T> cls, String str) {
        if (obj == null) {
            throw new DispatchableError(ErrorMessages.ERROR_INVALID_TYPE, "null", str);
        }
        return (T) cast(obj, cls, str);
    }
}
