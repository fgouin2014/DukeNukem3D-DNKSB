package com.nhaarman.listviewanimations.util;

import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;

/* JADX INFO: loaded from: classes.dex */
public class AdapterViewUtil {
    public static int getPositionForView(AdapterView<?> adapterView, View view) {
        int position = adapterView.getPositionForView(view);
        if (adapterView instanceof ListView) {
            return position - ((ListView) adapterView).getHeaderViewsCount();
        }
        return position;
    }
}
