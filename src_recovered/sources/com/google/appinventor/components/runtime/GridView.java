package com.google.appinventor.components.runtime;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.PropertyCategory;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.common.PropertyTypeConstants;
import com.google.appinventor.components.runtime.util.ElementsUtil;
import com.google.appinventor.components.runtime.util.MediaUtil;
import com.google.appinventor.components.runtime.util.ViewUtil;
import com.google.appinventor.components.runtime.util.YailList;
import java.io.IOException;
import org.apache.http.util.TextUtils;

/* JADX INFO: loaded from: classes.dex */
@DesignerComponent(category = ComponentCategory.USERINTERFACE, description = "<p>A GridView is a component that displays items in a two-dimensional, scrollable grid. The GridView can contain list of TEXT items or Asset image items OR combination</p>", iconName = "images/gridview.png", nonVisible = false, version = 1)
@SimpleObject
public class GridView extends AndroidViewComponent implements AdapterView.OnItemClickListener {
    private String TAG;
    private MyAdapter adapter;
    private int backgroundColor;
    private Drawable backgroundImageDrawable;
    private int columnWidth;
    private final Context context;
    private final Drawable defaultBackgroundDrawable;
    private int defaultNumCols;
    private YailList elements;
    private int elementsPad;
    private String imagePath;
    private boolean isStretched;
    private long selectedImageIndex;
    private int textColor;
    private android.widget.GridView view;

    public GridView(ComponentContainer container) {
        super(container);
        this.TAG = "GridView";
        this.elementsPad = 5;
        this.defaultNumCols = 4;
        this.selectedImageIndex = 0L;
        this.columnWidth = 150;
        this.imagePath = "";
        this.isStretched = true;
        this.textColor = -16777216;
        this.context = container.$context();
        this.view = new android.widget.GridView(container.$context());
        this.defaultBackgroundDrawable = getView().getBackground();
        this.view.setLayoutParams(new AbsListView.LayoutParams(-1, -1));
        StretchEnabled(this.isStretched);
        this.view.setGravity(1);
        Columns(this.defaultNumCols);
        BackgroundColor(0);
        this.adapter = new MyAdapter(container.$context());
        FontSize(14.0f);
        TextColor(-16777216);
        ElementsFromString("");
        this.view.setOnItemClickListener(this);
        container.$add(this);
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "The elements specified as a string with the items separated by commas such as: Cheese,Fruit,Bacon,Radish. Each word before the comma will be an element in the list.")
    @DesignerProperty(defaultValue = "", editorType = PropertyTypeConstants.PROPERTY_TYPE_STRING)
    public void ElementsFromString(String itemstring) {
        this.elements = ElementsUtil.elementsFromString(itemstring);
        Elements(this.elements);
    }

    @SimpleFunction(description = "CLears the items from the component")
    public void ClearGridView() {
        this.adapter.clear();
        this.adapter = new MyAdapter(this.context);
        this.adapter.setElements(this.elements.toStringArray());
        this.view.setAdapter((ListAdapter) this.adapter);
        Elements(this.elements);
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "True", editorType = PropertyTypeConstants.PROPERTY_TYPE_BOOLEAN)
    public void StretchEnabled(boolean enabled) {
        this.isStretched = enabled;
        if (enabled) {
            this.view.setStretchMode(2);
        } else {
            this.view.setStretchMode(0);
        }
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE)
    public int TextColor() {
        return this.textColor;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = Component.DEFAULT_VALUE_COLOR_BLACK, editorType = PropertyTypeConstants.PROPERTY_TYPE_COLOR)
    public void TextColor(int argb) {
        this.adapter.setTextColor(argb);
    }

    @SimpleProperty(description = "Sets the font size of the elements")
    @DesignerProperty(defaultValue = "14.0", editorType = PropertyTypeConstants.PROPERTY_TYPE_NON_NEGATIVE_FLOAT)
    public void FontSize(float size) {
        this.adapter.setFontSize(size);
    }

    @SimpleProperty(description = "Returns the font size of the elements")
    public float FontSize() {
        return this.adapter.getFontSize();
    }

    @SimpleProperty
    public void Elements(YailList elements) {
        if (elements != null) {
            this.elements = elements;
            this.adapter = new MyAdapter(this.container.$context());
            this.adapter.setElements(elements.toStringArray());
            this.adapter.notifyDataSetChanged();
            this.view.setAdapter((ListAdapter) this.adapter);
            this.view.invalidate();
        }
    }

    @SimpleProperty(description = "The amount of padding on left, top, right, bottom")
    @DesignerProperty(defaultValue = "2", editorType = PropertyTypeConstants.PROPERTY_TYPE_INTEGER)
    public void Padding(int padding) {
        this.elementsPad = padding;
        this.adapter.setPadding(padding);
    }

    @SimpleProperty
    public int Padding() {
        return this.elementsPad;
    }

    public void BackgroundImage(String path) {
        if (!TextUtils.isEmpty(path)) {
            try {
                this.backgroundImageDrawable = MediaUtil.getBitmapDrawable(this.container.$form(), this.imagePath);
                updateAppearance();
            } catch (IOException e) {
                Log.e(this.TAG, "Unable to load " + this.imagePath);
            }
        }
    }

    @SimpleProperty(description = "Specifies the background color. ")
    @DesignerProperty(defaultValue = Component.DEFAULT_VALUE_COLOR_DEFAULT, editorType = PropertyTypeConstants.PROPERTY_TYPE_COLOR)
    public void BackgroundColor(int argb) {
        this.backgroundColor = argb;
        this.view.setBackgroundColor(this.backgroundColor);
    }

    @SimpleProperty(description = "Returns the background color. ")
    public int BackgroundColor() {
        return this.backgroundColor;
    }

    private void updateAppearance() {
        if (this.backgroundImageDrawable == null) {
            if (this.backgroundColor == 0) {
                ViewUtil.setBackgroundDrawable(this.view, this.defaultBackgroundDrawable);
                return;
            } else {
                ViewUtil.setBackgroundDrawable(this.view, null);
                this.view.setBackgroundColor(this.backgroundColor);
                return;
            }
        }
        ViewUtil.setBackgroundImage(this.view, this.backgroundImageDrawable);
    }

    @SimpleProperty(description = "Sets the thumbnail width")
    @DesignerProperty(defaultValue = "155", editorType = PropertyTypeConstants.PROPERTY_TYPE_INTEGER)
    public void ThumbnailWidth(int width) {
        this.adapter.setWidth(width);
        this.view.setAdapter((ListAdapter) this.adapter);
        this.view.requestLayout();
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Returns number of columns for this component")
    public int Columns() {
        return this.view.getNumColumns();
    }

    @SimpleProperty(description = "Sets number of columns used for this component")
    @DesignerProperty(defaultValue = "4", editorType = PropertyTypeConstants.PROPERTY_TYPE_INTEGER)
    public void Columns(int columns) {
        this.view.setNumColumns(columns);
        this.view.invalidate();
    }

    @SimpleProperty
    public int ThumbnailWidth() {
        return this.adapter.getWidth();
    }

    @SimpleProperty(description = "Sets the thumbnail height")
    @DesignerProperty(defaultValue = "155", editorType = PropertyTypeConstants.PROPERTY_TYPE_INTEGER)
    public void ThumbnailHeight(int height) {
        this.adapter.setHeight(height);
        this.view.setAdapter((ListAdapter) this.adapter);
        this.view.requestLayout();
    }

    @SimpleProperty
    public int ThumbnailHeight() {
        return this.adapter.getHeight();
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    public void Selection(String value) {
        String value2 = value.toLowerCase();
        YailList elements = Elements();
        for (int i = 0; i < elements.length(); i++) {
            if (value2.equals(elements.getString(i).toLowerCase())) {
                this.view.setSelection(i);
                this.selectedImageIndex = i;
                return;
            }
        }
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    public String Selection() {
        return this.elements.getString((int) this.selectedImageIndex);
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    public YailList Elements() {
        return this.elements;
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent
    public View getView() {
        return this.view;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int index, long l) {
        this.selectedImageIndex = index;
        AfterPicking(this.elements.getString(index));
    }

    @SimpleEvent
    public void AfterPicking(String item) {
        EventDispatcher.dispatchEvent(this, "AfterPicking", item);
    }

    private class MyAdapter extends ArrayAdapter<String> {
        private String[] elements;
        private float fontSize;
        private int height;
        private int imageBackground;
        private Context mContext;
        private int padding;
        private int textColor;
        private int width;

        public MyAdapter(Context context) {
            super(context, R.layout.simple_list_item_1);
            this.elements = new String[0];
            this.width = 150;
            this.height = 150;
            this.padding = 2;
            this.fontSize = 14.0f;
            this.textColor = -16777216;
            this.mContext = context;
            this.imageBackground = GridView.this.container.$context().getResources().getIdentifier("ImageGallery_android_galleryItemBackground", "styleable", GridView.this.container.$context().getPackageName());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWidth(int width) {
            this.width = width;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int getWidth() {
            return this.width;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHeight(int height) {
            this.height = height;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int getHeight() {
            return this.height;
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public int getCount() {
            return this.elements.length;
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public long getItemId(int position) {
            return position;
        }

        public void setElements(String[] elements) {
            this.elements = elements;
        }

        public String[] getElements() {
            return this.elements;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v0, types: [android.widget.TextView] */
        /* JADX WARN: Type inference failed for: r4v1 */
        /* JADX WARN: Type inference failed for: r4v2, types: [android.view.View] */
        /* JADX WARN: Type inference failed for: r4v3 */
        /* JADX WARN: Type inference failed for: r4v4 */
        /* JADX WARN: Type inference failed for: r4v5 */
        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            ImageView imageView = new ImageView(this.mContext);
            ?? textView = new TextView(this.mContext);
            String lowerCase = this.elements[i].toLowerCase();
            boolean z = false;
            if (lowerCase.endsWith(".png") || lowerCase.endsWith(".jpg") || lowerCase.endsWith(".jpeg") || lowerCase.endsWith(".gif")) {
                z = true;
            }
            try {
                if (z) {
                    imageView.setImageDrawable(MediaUtil.getBitmapDrawable(GridView.this.container.$form(), this.elements[i]));
                    imageView.setLayoutParams(new AbsListView.LayoutParams(this.width, this.height));
                    imageView.setScaleType(ImageView.ScaleType.FIT_XY);
                    imageView.setBackgroundResource(this.imageBackground);
                    imageView.setPadding(this.padding, this.padding, this.padding, this.padding);
                    textView = imageView;
                } else {
                    textView.setText(this.elements[i]);
                    textView.setTextSize(this.fontSize);
                    textView.setTextColor(this.textColor);
                    textView.setLayoutParams(new AbsListView.LayoutParams(this.width, this.height));
                    textView.setBackgroundResource(this.imageBackground);
                    textView.setPadding(this.padding, this.padding, this.padding, this.padding);
                    textView = textView;
                }
            } catch (IOException e) {
                Log.e(GridView.this.TAG, e.getMessage());
            }
            return textView;
        }

        public void setFontSize(float fontSize) {
            this.fontSize = fontSize;
        }

        public float getFontSize() {
            return this.fontSize;
        }

        public void setTextColor(int textColor) {
            this.textColor = textColor;
        }

        public float getTextColor() {
            return this.textColor;
        }

        public int getPadding() {
            return this.padding;
        }

        public void setPadding(int padding) {
            this.padding = padding;
        }
    }
}
