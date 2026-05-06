package android.support.v7.internal.app;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.v7.internal.widget.ViewUtils;
import android.support.v7.widget.AppCompatAutoCompleteTextView;
import android.support.v7.widget.AppCompatButton;
import android.support.v7.widget.AppCompatCheckBox;
import android.support.v7.widget.AppCompatCheckedTextView;
import android.support.v7.widget.AppCompatEditText;
import android.support.v7.widget.AppCompatMultiAutoCompleteTextView;
import android.support.v7.widget.AppCompatRadioButton;
import android.support.v7.widget.AppCompatRatingBar;
import android.support.v7.widget.AppCompatSpinner;
import android.support.v7.widget.AppCompatTextView;
import android.util.AttributeSet;
import android.view.InflateException;
import android.view.View;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatViewInflater {
    private final Object[] mConstructorArgs = new Object[2];
    private final Context mContext;
    static final Class<?>[] sConstructorSignature = {Context.class, AttributeSet.class};
    private static final Map<String, Constructor<? extends View>> sConstructorMap = new HashMap();

    public AppCompatViewInflater(Context context) {
        this.mContext = context;
    }

    private View createView(String str, String str2) throws InflateException, ClassNotFoundException {
        Constructor<? extends View> constructor = sConstructorMap.get(str);
        if (constructor == null) {
            try {
                constructor = this.mContext.getClassLoader().loadClass(str2 != null ? str2 + str : str).asSubclass(View.class).getConstructor(sConstructorSignature);
                sConstructorMap.put(str, constructor);
            } catch (Exception e) {
                return null;
            }
        }
        constructor.setAccessible(true);
        return constructor.newInstance(this.mConstructorArgs);
    }

    private View createViewFromTag(Context context, String str, AttributeSet attributeSet) {
        if (str.equals("view")) {
            str = attributeSet.getAttributeValue(null, "class");
        }
        try {
            this.mConstructorArgs[0] = context;
            this.mConstructorArgs[1] = attributeSet;
            return -1 == str.indexOf(46) ? createView(str, "android.widget.") : createView(str, null);
        } catch (Exception e) {
            return null;
        } finally {
            this.mConstructorArgs[0] = null;
            this.mConstructorArgs[1] = null;
        }
    }

    public final View createView(View view, String str, @NonNull Context context, @NonNull AttributeSet attributeSet, boolean z, boolean z2) {
        Context context2;
        context2 = (!z || view == null) ? context : view.getContext();
        if (z2) {
            context2 = ViewUtils.themifyContext(context2, attributeSet, true, true);
        }
        switch (str) {
            case "EditText":
                return new AppCompatEditText(context2, attributeSet);
            case "Spinner":
                return new AppCompatSpinner(context2, attributeSet);
            case "CheckBox":
                return new AppCompatCheckBox(context2, attributeSet);
            case "RadioButton":
                return new AppCompatRadioButton(context2, attributeSet);
            case "CheckedTextView":
                return new AppCompatCheckedTextView(context2, attributeSet);
            case "AutoCompleteTextView":
                return new AppCompatAutoCompleteTextView(context2, attributeSet);
            case "MultiAutoCompleteTextView":
                return new AppCompatMultiAutoCompleteTextView(context2, attributeSet);
            case "RatingBar":
                return new AppCompatRatingBar(context2, attributeSet);
            case "Button":
                return new AppCompatButton(context2, attributeSet);
            case "TextView":
                return new AppCompatTextView(context2, attributeSet);
            default:
                if (context != context2) {
                    return createViewFromTag(context2, str, attributeSet);
                }
                return null;
        }
    }
}
