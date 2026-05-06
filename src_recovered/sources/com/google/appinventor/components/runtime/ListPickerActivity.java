package com.google.appinventor.components.runtime;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ListAdapter;
import android.widget.TextView;
import android.widget.Toast;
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
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public class ListPickerActivity extends Activity implements AdapterView.OnItemClickListener, OnDismissCallback {
    static int backgroundColor;
    static int itemColor;
    MyAdapter adapter;
    String[] items;
    private android.widget.ListView listView;
    EditText txtSearchBox;
    private String closeAnim = "";
    private boolean isSwipeToArchive = false;
    ArrayList<String> itemsArrayList = new ArrayList<>();
    ArrayList<String> deletedList = new ArrayList<>();
    private boolean hasRemovedItems = false;

    @Override // android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        android.widget.LinearLayout viewLayout = new android.widget.LinearLayout(this);
        viewLayout.setOrientation(1);
        Intent myIntent = getIntent();
        if (myIntent.hasExtra(ListPicker.LIST_ACTIVITY_ANIM_TYPE)) {
            this.closeAnim = myIntent.getStringExtra(ListPicker.LIST_ACTIVITY_ANIM_TYPE);
        }
        if (myIntent.hasExtra(ListPicker.LIST_ACTIVITY_ORIENTATION_TYPE)) {
            String orientation = myIntent.getStringExtra(ListPicker.LIST_ACTIVITY_ORIENTATION_TYPE).toLowerCase();
            if (orientation.equals("portrait")) {
                setRequestedOrientation(1);
            } else if (orientation.equals("landscape")) {
                setRequestedOrientation(0);
            }
        }
        if (myIntent.hasExtra(ListPicker.LIST_ACTIVITY_TITLE)) {
            String title = myIntent.getStringExtra(ListPicker.LIST_ACTIVITY_TITLE);
            setTitle(title);
        }
        if (myIntent.hasExtra(ListPicker.LIST_ACTIVITY_ARG_NAME)) {
            this.items = getIntent().getStringArrayExtra(ListPicker.LIST_ACTIVITY_ARG_NAME);
            this.listView = new android.widget.ListView(this);
            this.listView.setOnItemClickListener(this);
            this.itemsArrayList = itemsToArrayList();
            itemColor = myIntent.getIntExtra(ListPicker.LIST_ACTIVITY_ITEM_TEXT_COLOR, -1);
            backgroundColor = myIntent.getIntExtra(ListPicker.LIST_ACTIVITY_BACKGROUND_COLOR, -16777216);
            viewLayout.setBackgroundColor(backgroundColor);
            this.adapter = new MyAdapter(this, this.itemsArrayList);
            setupStyle();
            String showFilterBar = myIntent.getStringExtra(ListPicker.LIST_ACTIVITY_SHOW_SEARCH_BAR);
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
            this.txtSearchBox.addTextChangedListener(new TextWatcher() { // from class: com.google.appinventor.components.runtime.ListPickerActivity.1
                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence cs, int arg1, int arg2, int arg3) {
                    ListPickerActivity.this.adapter.getFilter().filter(cs);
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

    private void setupStyle() {
        String animationType = getIntent().getStringExtra(ListPicker.LIST_ACTIVITY_ANIMATION);
        if (animationType == null || animationType.equalsIgnoreCase("default")) {
            this.listView.setAdapter((ListAdapter) this.adapter);
            return;
        }
        if (animationType.equalsIgnoreCase("bottom")) {
            setBottomAdapter();
            return;
        }
        if (animationType.equalsIgnoreCase("bottomright")) {
            setBottomRightAdapter();
            return;
        }
        if (animationType.equalsIgnoreCase("left")) {
            setLeftAdapter();
            return;
        }
        if (animationType.equalsIgnoreCase("scale")) {
            setScaleAdapter();
            return;
        }
        if (animationType.equalsIgnoreCase("alpha")) {
            setAlphaAdapter();
            return;
        }
        if (animationType.equalsIgnoreCase("swipe")) {
            setSwipeDismissAdapter();
            this.isSwipeToArchive = true;
        } else if (animationType.equalsIgnoreCase("right")) {
            setRightAdapter();
        } else {
            setRightAdapter();
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
        String selected = (String) parent.getAdapter().getItem(position);
        Intent resultIntent = new Intent();
        resultIntent.putExtra(ListPicker.LIST_ACTIVITY_RESULT_NAME, selected);
        resultIntent.putExtra(ListPicker.LIST_ACTIVITY_RESULT_INDEX, position + 1);
        resultIntent.putExtra(ListPicker.LIST_ACTIVITY_ITEMS, this.itemsArrayList);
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
        resultIntent.putExtra(ListPicker.LIST_ACTIVITY_ITEMS, this.itemsArrayList);
        setResult(0, resultIntent);
        finish();
    }

    private void setAlphaAdapter() {
        AnimationAdapter animAdapter = new AlphaInAnimationAdapter(this.adapter);
        animAdapter.setAbsListView(this.listView);
        this.listView.setAdapter((ListAdapter) animAdapter);
    }

    private void setLeftAdapter() {
        AnimationAdapter animAdapter = new SwingLeftInAnimationAdapter(this.adapter);
        animAdapter.setAbsListView(this.listView);
        this.listView.setAdapter((ListAdapter) animAdapter);
    }

    private void setRightAdapter() {
        AnimationAdapter animAdapter = new SwingRightInAnimationAdapter(this.adapter);
        animAdapter.setAbsListView(this.listView);
        this.listView.setAdapter((ListAdapter) animAdapter);
    }

    private void setBottomAdapter() {
        AnimationAdapter animAdapter = new SwingBottomInAnimationAdapter(this.adapter);
        animAdapter.setAbsListView(this.listView);
        this.listView.setAdapter((ListAdapter) animAdapter);
    }

    private void setBottomRightAdapter() {
        AnimationAdapter animAdapter = new SwingBottomInAnimationAdapter(new SwingRightInAnimationAdapter(this.adapter));
        animAdapter.setAbsListView(this.listView);
        this.listView.setAdapter((ListAdapter) animAdapter);
    }

    private void _setBottomRightAdapter() {
        AnimationAdapter animAdapter = new SwingBottomInAnimationAdapter(new SwingRightInAnimationAdapter(this.adapter));
        animAdapter.setAbsListView(this.listView);
        this.listView.setAdapter((ListAdapter) animAdapter);
    }

    private void setSwipeDismissAdapter() {
        SwipeDismissAdapter adapter = new SwipeDismissAdapter(this.adapter, this);
        adapter.setAbsListView(this.listView);
        this.listView.setAdapter((ListAdapter) adapter);
    }

    @Override // com.nhaarman.listviewanimations.itemmanipulation.OnDismissCallback
    public void onDismiss(AbsListView listView, int[] reverseSortedPositions) {
        for (int position : reverseSortedPositions) {
            this.adapter.remove(position);
        }
        this.itemsArrayList.remove(reverseSortedPositions);
        this.hasRemovedItems = true;
    }

    private void setScaleAdapter() {
        AnimationAdapter animAdapter = new ScaleInAnimationAdapter(this.adapter);
        animAdapter.setAbsListView(this.listView);
        this.listView.setAdapter((ListAdapter) animAdapter);
    }

    private static class MyAdapter extends ArrayAdapter<String> {
        private final Context mContext;

        public MyAdapter(Context context, ArrayList<String> items) {
            super(items);
            this.mContext = context;
        }

        @Override // com.nhaarman.listviewanimations.ArrayAdapter, android.widget.Adapter
        public long getItemId(int position) {
            return getItem(position).hashCode();
        }

        @Override // android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            TextView tv = (TextView) convertView;
            if (tv == null) {
                tv = (TextView) LayoutInflater.from(this.mContext).inflate(R.layout.simple_list_item_1, parent, false);
            }
            tv.setText(getItem(position));
            tv.setTextColor(ListPickerActivity.itemColor);
            return tv;
        }
    }

    private ArrayList<String> itemsToArrayList() {
        if (this.items == null || this.items.length == 0) {
            return new ArrayList<>(0);
        }
        ArrayList<String> alistItems = new ArrayList<>(this.items.length);
        Collections.addAll(alistItems, this.items);
        return alistItems;
    }
}
