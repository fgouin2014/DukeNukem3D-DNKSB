package android.support.v7.app;

import android.R;
import android.annotation.TargetApi;
import android.content.Context;
import android.support.v7.internal.view.SupportActionModeWrapper;
import android.support.v7.internal.widget.NativeActionModeAwareLayout;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;

/* JADX INFO: loaded from: classes.dex */
@TargetApi(11)
class AppCompatDelegateImplV11 extends AppCompatDelegateImplV7 implements NativeActionModeAwareLayout.OnActionModeForChildListener {
    private NativeActionModeAwareLayout mNativeActionModeAwareLayout;

    AppCompatDelegateImplV11(Context context, Window window, AppCompatCallback appCompatCallback) {
        super(context, window, appCompatCallback);
    }

    @Override // android.support.v7.app.AppCompatDelegateImplV7
    View callActivityOnCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View viewCallActivityOnCreateView = super.callActivityOnCreateView(view, str, context, attributeSet);
        if (viewCallActivityOnCreateView != null) {
            return viewCallActivityOnCreateView;
        }
        if (this.mOriginalWindowCallback instanceof LayoutInflater.Factory2) {
            return ((LayoutInflater.Factory2) this.mOriginalWindowCallback).onCreateView(view, str, context, attributeSet);
        }
        return null;
    }

    @Override // android.support.v7.app.AppCompatDelegateImplV7
    void onSubDecorInstalled(ViewGroup viewGroup) {
        this.mNativeActionModeAwareLayout = (NativeActionModeAwareLayout) viewGroup.findViewById(R.id.content);
        if (this.mNativeActionModeAwareLayout != null) {
            this.mNativeActionModeAwareLayout.setActionModeForChildListener(this);
        }
    }

    @Override // android.support.v7.internal.widget.NativeActionModeAwareLayout.OnActionModeForChildListener
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        android.support.v7.view.ActionMode actionModeStartSupportActionMode = startSupportActionMode(new SupportActionModeWrapper.CallbackWrapper(view.getContext(), callback));
        if (actionModeStartSupportActionMode != null) {
            return new SupportActionModeWrapper(this.mContext, actionModeStartSupportActionMode);
        }
        return null;
    }
}
