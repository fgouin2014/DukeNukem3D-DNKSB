package android.support.v4.app;

import android.support.annotation.Nullable;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
interface FragmentContainer {
    @Nullable
    View findViewById(int i);

    boolean hasView();
}
