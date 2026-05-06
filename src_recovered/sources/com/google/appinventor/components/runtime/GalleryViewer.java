package com.google.appinventor.components.runtime;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Gallery;
import android.widget.ImageView;
import android.widget.SpinnerAdapter;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.PropertyCategory;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.common.PropertyTypeConstants;
import com.google.appinventor.components.runtime.util.MediaUtil;
import com.google.appinventor.components.runtime.util.YailList;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
@DesignerComponent(category = ComponentCategory.USERINTERFACE, description = "A component that shows items in a center-locked, horizontally scrolling list", version = 1)
@SimpleObject
public class GalleryViewer extends AndroidViewComponent implements AdapterView.OnItemClickListener {
    private String TAG;
    private GalleryImageAdapter adapter;
    private int imagePad;
    private YailList images;
    private long selectedImageIndex;
    private Gallery view;
    private int width;

    public GalleryViewer(ComponentContainer container) {
        super(container);
        this.TAG = "GalleryViewer";
        this.imagePad = 5;
        this.selectedImageIndex = 0L;
        this.width = -2;
        this.view = new Gallery(container.$context());
        this.view.setSpacing(this.imagePad);
        this.adapter = new GalleryImageAdapter(container.$context());
        this.view.setOnItemClickListener(this);
        container.$add(this);
        Width(this.width);
    }

    @SimpleProperty
    public void Images(YailList images) {
        this.images = images;
        this.adapter.setImages(images.toStringArray());
        this.view.setAdapter((SpinnerAdapter) this.adapter);
        this.view.requestLayout();
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "5", editorType = PropertyTypeConstants.PROPERTY_TYPE_INTEGER)
    public void Padding(int spaces) {
        this.imagePad = spaces;
        this.view.setSpacing(spaces);
    }

    @SimpleProperty
    public int Padding() {
        return this.imagePad;
    }

    @SimpleProperty(description = "Sets the width of thumbnail")
    @DesignerProperty(defaultValue = "100", editorType = PropertyTypeConstants.PROPERTY_TYPE_INTEGER)
    public void ThumbnailWidth(int width) {
        this.adapter.setWidth(width);
        this.view.setAdapter((SpinnerAdapter) this.adapter);
        this.view.requestLayout();
    }

    @SimpleProperty
    public int ThumbnailWidth() {
        return this.adapter.getWidth();
    }

    @SimpleProperty(description = "Sets the height of thumbnail")
    @DesignerProperty(defaultValue = "100", editorType = PropertyTypeConstants.PROPERTY_TYPE_INTEGER)
    public void ThumbnailHeight(int height) {
        this.adapter.setHeight(height);
        this.view.setAdapter((SpinnerAdapter) this.adapter);
        this.view.requestLayout();
    }

    @SimpleProperty
    public int ThumbnailHeight() {
        return this.adapter.getHeight();
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    public void Selection(String value) {
        String value2 = value.toLowerCase();
        YailList images = Images();
        for (int i = 0; i < images.length(); i++) {
            if (value2.equals(images.getString(i).toLowerCase())) {
                this.view.setSelection(i);
                this.selectedImageIndex = i;
                return;
            }
        }
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    public String Selection() {
        return this.images.getString((int) this.selectedImageIndex);
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    public YailList Images() {
        return this.images;
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent
    public View getView() {
        return this.view;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int index, long l) {
        this.selectedImageIndex = index;
        AfterPicking(this.images.getString(index));
    }

    @SimpleEvent(description = "Triggered after an image is selected. It will also report selected image name")
    public void AfterPicking(String imageName) {
        EventDispatcher.dispatchEvent(this, "AfterPicking", imageName);
    }

    private class GalleryImageAdapter extends BaseAdapter {
        private int imageBackground;
        private Context mContext;
        private String[] images = null;
        private int width = 150;
        private int height = 120;

        public GalleryImageAdapter(Context context) {
            this.mContext = context;
            this.imageBackground = GalleryViewer.this.container.$context().getResources().getIdentifier("ImageGallery_android_galleryItemBackground", "styleable", GalleryViewer.this.container.$context().getPackageName());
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

        @Override // android.widget.Adapter
        public int getCount() {
            return this.images.length;
        }

        @Override // android.widget.Adapter
        public Object getItem(int position) {
            return Integer.valueOf(position);
        }

        @Override // android.widget.Adapter
        public long getItemId(int position) {
            return position;
        }

        public void setImages(String[] images) {
            this.images = images;
        }

        public String[] getImages() {
            return this.images;
        }

        @Override // android.widget.Adapter
        public View getView(int index, View view, ViewGroup viewGroup) {
            ImageView iv = new ImageView(this.mContext);
            try {
                iv.setImageDrawable(MediaUtil.getBitmapDrawable(GalleryViewer.this.container.$form(), this.images[index]));
                iv.setLayoutParams(new Gallery.LayoutParams(this.width, this.height));
                iv.setScaleType(ImageView.ScaleType.FIT_XY);
                iv.setBackgroundResource(this.imageBackground);
            } catch (IOException e) {
                Log.e(GalleryViewer.this.TAG, e.getMessage());
            }
            return iv;
        }
    }
}
