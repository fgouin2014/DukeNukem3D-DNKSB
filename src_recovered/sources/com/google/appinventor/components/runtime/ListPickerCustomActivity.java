package com.google.appinventor.components.runtime;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextClock;
import android.widget.TextView;
import android.widget.Toast;
import com.appybuilder.iab.v3.Constants;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.runtime.util.AnimationUtil;
import com.nhaarman.listviewanimations.ArrayAdapter;
import com.nhaarman.listviewanimations.itemmanipulation.OnDismissCallback;
import com.nhaarman.listviewanimations.itemmanipulation.swipedismiss.SwipeDismissAdapter;
import com.nhaarman.listviewanimations.swinginadapters.AnimationAdapter;
import com.nhaarman.listviewanimations.swinginadapters.prepared.AlphaInAnimationAdapter;
import com.nhaarman.listviewanimations.swinginadapters.prepared.ScaleInAnimationAdapter;
import com.nhaarman.listviewanimations.swinginadapters.prepared.SwingBottomInAnimationAdapter;
import com.nhaarman.listviewanimations.swinginadapters.prepared.SwingLeftInAnimationAdapter;
import com.nhaarman.listviewanimations.swinginadapters.prepared.SwingRightInAnimationAdapter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ListPickerCustomActivity extends Activity implements AdapterView.OnItemClickListener, OnDismissCallback {
    static int backgroundColor;
    static int itemColor;
    MyAdapter adapter;
    private AssetManager assetManager;
    String[] items;
    android.widget.LinearLayout layoutRows;
    private android.widget.ListView listView;
    private int myLayout;
    private Resources resources;
    EditText txtSearchBox;
    private String TAG = "ListPickerCustomActivity";
    private String closeAnim = "";
    private boolean isSwipeToArchive = false;
    ArrayList<String> itemsArrayList = new ArrayList<>();
    List<RowItem> listviewItems = new ArrayList();
    ArrayList<String> deletedList = new ArrayList<>();
    private boolean hasRemovedItems = false;
    private Boolean isRepl = false;

    @Override // android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.d(this.TAG, "starting activity");
        android.widget.LinearLayout viewLayout = new android.widget.LinearLayout(this);
        viewLayout.setOrientation(1);
        this.layoutRows = new android.widget.LinearLayout(this);
        Intent myIntent = getIntent();
        if (myIntent.hasExtra(ListPickerCustom.LIST_ACTIVITY_ANIM_TYPE)) {
            this.closeAnim = myIntent.getStringExtra(ListPickerCustom.LIST_ACTIVITY_ANIM_TYPE);
        }
        this.isRepl = Boolean.valueOf(myIntent.getStringExtra(ListPickerCustom.LIST_ACTIVITY_IS_REPL));
        if (myIntent.hasExtra(ListPickerCustom.LIST_ACTIVITY_ORIENTATION_TYPE)) {
            String orientation = myIntent.getStringExtra(ListPickerCustom.LIST_ACTIVITY_ORIENTATION_TYPE).toLowerCase();
            if (orientation.equals("portrait")) {
                setRequestedOrientation(1);
            } else if (orientation.equals("landscape")) {
                setRequestedOrientation(0);
            }
        }
        if (myIntent.hasExtra(ListPickerCustom.LIST_ACTIVITY_TITLE)) {
            String title = myIntent.getStringExtra(ListPickerCustom.LIST_ACTIVITY_TITLE);
            setTitle(title);
        }
        if (myIntent.hasExtra(ListPickerCustom.LIST_ACTIVITY_ARG_NAME)) {
            this.items = getIntent().getStringArrayExtra(ListPickerCustom.LIST_ACTIVITY_ARG_NAME);
            for (String anItem : this.items) {
                String[] temp = anItem.split("\\|");
                if (temp.length > 1) {
                    this.listviewItems.add(new RowItem(temp[0], temp[1]));
                } else {
                    this.listviewItems.add(new RowItem(temp[0], "NO_IMAGE_SPECIFIED"));
                }
            }
            this.listView = new android.widget.ListView(this);
            this.listView.setOnItemClickListener(this);
            itemColor = myIntent.getIntExtra(ListPickerCustom.LIST_ACTIVITY_ITEM_TEXT_COLOR, -1);
            backgroundColor = myIntent.getIntExtra(ListPickerCustom.LIST_ACTIVITY_BACKGROUND_COLOR, -16777216);
            viewLayout.setBackgroundColor(backgroundColor);
            this.resources = getResources();
            this.myLayout = this.resources.getIdentifier("lvimageview", "layout", getApplicationContext().getPackageName());
            this.adapter = new MyAdapter(getApplicationContext(), this.listviewItems);
            this.listView.setAdapter((ListAdapter) this.adapter);
            setupStyle(this.adapter);
            Log.d(this.TAG, "got adapter ");
            String showFilterBar = myIntent.getStringExtra(ListPickerCustom.LIST_ACTIVITY_SHOW_SEARCH_BAR);
            this.txtSearchBox = new EditText(this);
            this.txtSearchBox.setSingleLine(true);
            this.txtSearchBox.setWidth(-2);
            this.txtSearchBox.setPadding(10, 10, 10, 10);
            this.txtSearchBox.setHint("Search list...");
            if (showFilterBar == null || !showFilterBar.equalsIgnoreCase("true")) {
                this.txtSearchBox.setVisibility(8);
            }
            if (this.txtSearchBox.getVisibility() == 0 && this.isSwipeToArchive) {
                this.txtSearchBox.setVisibility(8);
                Toast.makeText(this, "With Swipe, you can't use ShowFilterBar", 1).show();
            }
            this.txtSearchBox.addTextChangedListener(new TextWatcher() { // from class: com.google.appinventor.components.runtime.ListPickerCustomActivity.1
                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence cs, int arg1, int arg2, int arg3) {
                    ListPickerCustomActivity.this.adapter.getFilter().filter(cs);
                }

                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence arg0, int arg1, int arg2, int arg3) {
                }

                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable arg0) {
                }
            });
        } else {
            setResult(0);
            finish();
            AnimationUtil.ApplyCloseScreenAnimation(this, this.closeAnim);
        }
        viewLayout.addView(this.txtSearchBox);
        viewLayout.addView(this.listView);
        setContentView(viewLayout);
        viewLayout.requestLayout();
        InputMethodManager imm = (InputMethodManager) getSystemService("input_method");
        imm.hideSoftInputFromWindow(getWindow().getDecorView().getWindowToken(), 0);
        getWindow().setSoftInputMode(3);
    }

    private void setupStyle(BaseAdapter adapter) {
        String animationType = getIntent().getStringExtra(ListPickerCustom.LIST_ACTIVITY_ANIMATION);
        if (animationType == null || animationType.equalsIgnoreCase("default")) {
            this.listView.setAdapter((ListAdapter) adapter);
            return;
        }
        if (animationType.equalsIgnoreCase("bottom")) {
            setBottomAdapter(adapter);
            return;
        }
        if (animationType.equalsIgnoreCase("bottomright")) {
            setBottomRightAdapter(adapter);
            return;
        }
        if (animationType.equalsIgnoreCase("left")) {
            setLeftAdapter(adapter);
            return;
        }
        if (animationType.equalsIgnoreCase("scale")) {
            setScaleAdapter(adapter);
            return;
        }
        if (animationType.equalsIgnoreCase("alpha")) {
            setAlphaAdapter(adapter);
            return;
        }
        if (animationType.equalsIgnoreCase("swipe")) {
            setSwipeDismissAdapter(adapter);
            this.isSwipeToArchive = true;
        } else if (animationType.equalsIgnoreCase("right")) {
            setRightAdapter(adapter);
        } else {
            setRightAdapter(adapter);
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
        adapterWithImageClicked(parent, view, position, id);
    }

    private void adapterWithImageClicked(AdapterView<?> parent, View view, int position, long id) {
        RowItem rowItem = (RowItem) parent.getAdapter().getItem(position);
        String selected = "";
        if (rowItem != null) {
            selected = rowItem.getDesc();
        }
        Intent resultIntent = new Intent();
        resultIntent.putExtra(ListPickerCustom.LIST_ACTIVITY_RESULT_NAME, selected);
        resultIntent.putExtra(ListPickerCustom.LIST_ACTIVITY_RESULT_INDEX, position + 1);
        joinItemsBack();
        resultIntent.putExtra(ListPickerCustom.LIST_ACTIVITY_ITEMS, this.itemsArrayList);
        resultIntent.putExtra(ListPickerCustom.LIST_ACTIVITY_ITEMS_DELETED, this.deletedList);
        this.closeAnim = selected;
        setResult(-1, resultIntent);
        finish();
        AnimationUtil.ApplyCloseScreenAnimation(this, this.closeAnim);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (keyCode == 4) {
            boolean handled = super.onKeyDown(keyCode, event);
            AnimationUtil.ApplyCloseScreenAnimation(this, this.closeAnim);
            return handled;
        }
        boolean handled2 = super.onKeyDown(keyCode, event);
        return handled2;
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        Intent resultIntent = new Intent();
        joinItemsBack();
        resultIntent.putExtra(ListPickerCustom.LIST_ACTIVITY_ITEMS, this.itemsArrayList);
        resultIntent.putExtra(ListPickerCustom.LIST_ACTIVITY_ITEMS_DELETED, this.deletedList);
        setResult(0, resultIntent);
        finish();
    }

    private void joinItemsBack() {
        this.itemsArrayList = new ArrayList<>();
        for (int i = 0; i < this.adapter.getCount(); i++) {
            RowItem rowItem = this.adapter.getItem(i);
            this.itemsArrayList.add(rowItem.getDesc() + "|" + rowItem.getImageName());
        }
    }

    private void setAlphaAdapter(BaseAdapter adapter) {
        AnimationAdapter anAdapter = new AlphaInAnimationAdapter(adapter);
        anAdapter.setAbsListView(this.listView);
        this.listView.setAdapter((ListAdapter) anAdapter);
    }

    private void setLeftAdapter(BaseAdapter adapter) {
        AnimationAdapter anAdapter = new SwingLeftInAnimationAdapter(adapter);
        anAdapter.setAbsListView(this.listView);
        this.listView.setAdapter((ListAdapter) anAdapter);
    }

    private void setRightAdapter(BaseAdapter adapter) {
        AnimationAdapter anAdapter = new SwingRightInAnimationAdapter(adapter);
        anAdapter.setAbsListView(this.listView);
        this.listView.setAdapter((ListAdapter) anAdapter);
    }

    private void setBottomAdapter(BaseAdapter adapter) {
        AnimationAdapter anAdapter = new SwingBottomInAnimationAdapter(adapter);
        anAdapter.setAbsListView(this.listView);
        this.listView.setAdapter((ListAdapter) anAdapter);
    }

    private void setBottomRightAdapter(BaseAdapter adapter) {
        AnimationAdapter anAdapter = new SwingBottomInAnimationAdapter(new SwingRightInAnimationAdapter(adapter));
        anAdapter.setAbsListView(this.listView);
        this.listView.setAdapter((ListAdapter) anAdapter);
    }

    private void _setBottomRightAdapter(BaseAdapter adapter) {
        AnimationAdapter anAdapter = new SwingBottomInAnimationAdapter(new SwingRightInAnimationAdapter(adapter));
        anAdapter.setAbsListView(this.listView);
        this.listView.setAdapter((ListAdapter) anAdapter);
    }

    private void setSwipeDismissAdapter(BaseAdapter adapter) {
        SwipeDismissAdapter anAdapter = new SwipeDismissAdapter(adapter, this);
        anAdapter.setAbsListView(this.listView);
        this.listView.setAdapter((ListAdapter) anAdapter);
    }

    @Override // com.nhaarman.listviewanimations.itemmanipulation.OnDismissCallback
    public void onDismiss(AbsListView listView, int[] reverseSortedPositions) {
        for (int position : reverseSortedPositions) {
            if (this.adapter != null) {
                this.deletedList.add(this.adapter.get(position).getDesc());
                this.adapter.remove(position);
            }
        }
        this.listviewItems.remove(reverseSortedPositions);
        this.hasRemovedItems = true;
    }

    private void setScaleAdapter(BaseAdapter adapter) {
        AnimationAdapter anAdapter = new ScaleInAnimationAdapter(adapter);
        anAdapter.setAbsListView(this.listView);
        this.listView.setAdapter((ListAdapter) anAdapter);
    }

    private class MyAdapter extends ArrayAdapter<RowItem> {
        private int height;
        private final Context mContext;
        public boolean showText;
        private int width;

        public MyAdapter(Context context, List<RowItem> items) {
            super(items);
            this.showText = true;
            this.width = 80;
            this.height = 80;
            this.mContext = context;
        }

        public void setWidth(int width) {
            this.width = width;
        }

        public int getWidth() {
            return this.width;
        }

        public void setHeight(int height) {
            this.height = height;
        }

        public int getHeight() {
            return this.height;
        }

        private class ViewHolder {
            ImageView imageView;
            TextView txtDesc;

            private ViewHolder() {
            }
        }

        @Override // com.nhaarman.listviewanimations.ArrayAdapter, android.widget.Adapter
        public long getItemId(int position) {
            return getItem(position).hashCode();
        }

        @Override // android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            ViewHolder viewHolder;
            RowItem rowItem = getItem(position);
            Log.d(ListPickerCustomActivity.this.TAG, "starting to get item at position " + position);
            if (convertView == null) {
                LayoutInflater mInflater = (LayoutInflater) this.mContext.getSystemService("layout_inflater");
                convertView = mInflater.inflate(ListPickerCustomActivity.this.myLayout, (ViewGroup) null);
                viewHolder = new ViewHolder();
                viewHolder.txtDesc = (TextView) convertView.findViewById(ListPickerCustomActivity.this.resources.getIdentifier("desc", "id", this.mContext.getPackageName()));
                viewHolder.txtDesc.setTextColor(ListPickerCustomActivity.itemColor);
                viewHolder.imageView = (ImageView) convertView.findViewById(ListPickerCustomActivity.this.resources.getIdentifier("icon", "id", this.mContext.getPackageName()));
                viewHolder.imageView.getLayoutParams().height = ListPickerCustomActivity.this.convertDpToDensity(this.height);
                viewHolder.imageView.getLayoutParams().width = ListPickerCustomActivity.this.convertDpToDensity(this.width);
                if (!this.showText) {
                    viewHolder.txtDesc.setVisibility(4);
                }
                ListPickerCustomActivity.this.layoutRows.setOrientation(0);
                ImageView imageView = new ImageView(ListPickerCustomActivity.this.getApplicationContext());
                imageView.setContentDescription("Thumbnail");
                imageView.setPadding(10, 0, 10, 0);
                imageView.setId(100);
                imageView.setMaxWidth(this.width);
                imageView.setMaxHeight(this.height);
                ListPickerCustomActivity.this.layoutRows.addView(imageView);
                TextView textView = new TextClock(ListPickerCustomActivity.this.getApplicationContext());
                textView.setId(Constants.BILLING_ERROR_OTHER_ERROR);
                textView.setTextColor(-16777216);
                textView.setTextSize(ListPickerCustomActivity.this.convertDpToDensity(14));
                ListPickerCustomActivity.this.layoutRows.addView(textView);
                viewHolder.txtDesc.setGravity(3);
                convertView.setTag(viewHolder);
            } else {
                viewHolder = (ViewHolder) convertView.getTag();
            }
            viewHolder.txtDesc.setText(rowItem.getDesc());
            String imageName = rowItem.getImageName();
            Log.d(ListPickerCustomActivity.this.TAG, "trying to find from asset: " + imageName);
            try {
                viewHolder.imageView.setImageBitmap(getAsset(this.mContext, imageName));
                viewHolder.imageView.setMaxWidth(this.width);
                viewHolder.imageView.setMaxHeight(this.height);
            } catch (Exception e) {
                Log.d(ListPickerCustomActivity.this.TAG, "Unable to get media file: " + imageName + ". Error:" + e.getMessage());
            }
            return convertView;
        }

        private void setWidthHeight(View view, int w, int h) {
            ViewGroup.LayoutParams params = view.getLayoutParams();
            params.width = w;
            params.height = h;
            view.setLayoutParams(params);
        }

        private Bitmap getAsset(Context contex, String assetName) {
            Log.d(ListPickerCustomActivity.this.TAG, "Starting to get asset: " + assetName);
            Log.d(ListPickerCustomActivity.this.TAG, "Got asset manager");
            try {
                if (!ListPickerCustomActivity.this.isRepl.booleanValue()) {
                    if (ListPickerCustomActivity.this.assetManager == null) {
                        ListPickerCustomActivity.this.assetManager = contex.getAssets();
                    }
                    Bitmap bitmap = BitmapFactory.decodeStream(ListPickerCustomActivity.this.assetManager.open(assetName));
                    Log.d(ListPickerCustomActivity.this.TAG, "Was able to get apk asset");
                    return bitmap;
                }
                Bitmap bitmap2 = BitmapFactory.decodeFile(new java.io.File("/mnt/sdcard/AppInventor/assets/" + assetName).getAbsolutePath());
                Log.d(ListPickerCustomActivity.this.TAG, "Was able to get repl asset");
                return bitmap2;
            } catch (IOException e) {
                Log.d(ListPickerCustomActivity.this.TAG, "Unable to get asset: " + assetName + ", " + e.getMessage());
                return null;
            }
        }
    }

    @SimpleProperty
    public void ThumbnailWidth(int width) {
        this.adapter.setWidth(width);
        this.listView.setAdapter((ListAdapter) this.adapter);
        this.listView.requestLayout();
    }

    @SimpleProperty
    public int ThumbnailWidth() {
        return this.adapter.getWidth();
    }

    @SimpleProperty
    public void ThumbnailHeight(int height) {
        this.adapter.setHeight(height);
        this.listView.setAdapter((ListAdapter) this.adapter);
        this.listView.requestLayout();
    }

    @SimpleProperty
    public int ThumbnailHeight() {
        return this.adapter.getHeight();
    }

    private ArrayList<String> itemsToArrayList() {
        if (this.items == null || this.items.length == 0) {
            Log.d(this.TAG, "items size is:" + this.items.length);
            return new ArrayList<>(0);
        }
        ArrayList<String> alistItems = new ArrayList<>(this.items.length);
        Collections.addAll(alistItems, this.items);
        Log.d(this.TAG, "added items to aListItems");
        return alistItems;
    }

    public class RowItem {
        private String desc;
        private String imageName;

        public RowItem(String desc, String imageName) {
            this.imageName = imageName;
            this.desc = desc;
        }

        public String getImageName() {
            return this.imageName;
        }

        public void setImageName(String imageName) {
            this.imageName = imageName;
        }

        public String getDesc() {
            return this.desc;
        }

        public void setDesc(String desc) {
            this.desc = desc;
        }

        public String toString() {
            return this.imageName + "," + this.desc;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int convertDpToDensity(int value) {
        double density = getResources().getDisplayMetrics().density;
        double pixels = ((double) value) * density;
        return (int) pixels;
    }
}
