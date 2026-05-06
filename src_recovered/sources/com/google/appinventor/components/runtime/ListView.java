package com.google.appinventor.components.runtime;

import android.R;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.Editable;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextWatcher;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.PropertyCategory;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.annotations.UsesLibraries;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.common.PropertyTypeConstants;
import com.google.appinventor.components.runtime.util.ElementsUtil;
import com.google.appinventor.components.runtime.util.YailList;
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
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@DesignerComponent(category = ComponentCategory.USERINTERFACE, description = "<p>This is a visible component that displays a list of text elements. <br> The list can be set using the ElementsFromString property or using the Elements block in the blocks editor. </p>", iconName = "images/listView.png", nonVisible = false, version = 5)
@UsesLibraries(libraries = "listviewanimations.jar")
@SimpleObject
public final class ListView extends AndroidViewComponent implements AdapterView.OnItemClickListener, OnDismissCallback {
    private static final int DEFAULT_BACKGROUND_COLOR = -16777216;
    private static final boolean DEFAULT_ENABLED = false;
    private static final int DEFAULT_SELECTION_COLOR = -3355444;
    private static final int DEFAULT_TEXT_COLOR = -1;
    private static final int DEFAULT_TEXT_SIZE = 22;
    private static final String LOG_TAG = "ListView";
    private String animationStyle;
    private int backgroundColor;
    protected final ComponentContainer container;
    private String filterBarText;
    private YailList items;
    private ArrayList<String> itemsArrayList;
    private final android.widget.LinearLayout listViewLayout;
    MyAdapter mAdapter;
    private String selection;
    private int selectionColor;
    private int selectionIndex;
    private boolean showFilter;
    private int sortOrder;
    private int textColor;
    private float textSize;
    private EditText txtSearchBox;
    private final android.widget.ListView view;

    public ListView(ComponentContainer container) {
        super(container);
        this.itemsArrayList = new ArrayList<>();
        this.showFilter = false;
        this.sortOrder = 0;
        this.filterBarText = "Search list...";
        this.container = container;
        this.items = YailList.makeEmptyList();
        SelectionIndex(0);
        this.view = new android.widget.ListView(container.$context());
        this.view.setOnItemClickListener(this);
        this.listViewLayout = new android.widget.LinearLayout(container.$context());
        this.listViewLayout.setOrientation(1);
        this.txtSearchBox = new EditText(container.$context());
        this.txtSearchBox.setSingleLine(true);
        this.txtSearchBox.setWidth(-2);
        this.txtSearchBox.setPadding(10, 10, 10, 10);
        this.txtSearchBox.setHint(this.filterBarText);
        SortOrder(0);
        this.txtSearchBox.addTextChangedListener(new TextWatcher() { // from class: com.google.appinventor.components.runtime.ListView.1
            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence cs, int arg1, int arg2, int arg3) {
                ListView.this.mAdapter.getFilter().filter(cs);
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence arg0, int arg1, int arg2, int arg3) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable arg0) {
            }
        });
        setAdapterData();
        if (this.showFilter) {
            this.txtSearchBox.setVisibility(0);
        } else {
            this.txtSearchBox.setVisibility(8);
        }
        Width(-2);
        BackgroundColor(-16777216);
        SelectionColor(-3355444);
        this.textColor = -1;
        TextColor(this.textColor);
        this.textSize = 22.0f;
        TextSize(this.textSize);
        ElementsFromString("");
        this.listViewLayout.addView(this.txtSearchBox);
        this.listViewLayout.addView(this.view);
        this.listViewLayout.requestLayout();
        container.$add(this);
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent
    public View getView() {
        return this.listViewLayout;
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent, com.google.appinventor.components.runtime.VisibleComponent
    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "Determines the height of the list on the view.")
    public void Height(int height) {
        if (height == -1) {
            height = -2;
        }
        super.Height(height);
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent, com.google.appinventor.components.runtime.VisibleComponent
    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "Determines the width of the list on the view.")
    public void Width(int width) {
        if (width == -1) {
            width = -2;
        }
        super.Width(width);
    }

    @SimpleProperty(description = "Sets visibility of ShowFilterBar. True will show the bar, False will hide it.")
    @DesignerProperty(defaultValue = "False", editorType = PropertyTypeConstants.PROPERTY_TYPE_BOOLEAN)
    public void ShowFilterBar(boolean showFilter) {
        this.showFilter = showFilter;
        if (showFilter) {
            this.txtSearchBox.setVisibility(0);
        } else {
            this.txtSearchBox.setVisibility(8);
        }
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Returns current state of ShowFilterBar for visibility.")
    public boolean ShowFilterBar() {
        return this.showFilter;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "List of text elements to show in the ListView.  This will signal an error if the elements are not text strings.")
    public void Elements(YailList itemsList) {
        this.items = ElementsUtil.elements(itemsList, "Listview");
        this.itemsArrayList = itemsToArrayList(this.items.toStringArray());
        setAdapterData();
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    public YailList Elements() {
        return this.items;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "The TextView elements specified as a string with the items separated by commas such as: Cheese,Fruit,Bacon,Radish. Each word before the comma will be an element in the list.")
    @DesignerProperty(defaultValue = "", editorType = PropertyTypeConstants.PROPERTY_TYPE_STRING)
    public void ElementsFromString(String itemstring) {
        this.items = ElementsUtil.elementsFromString(itemstring);
        setAdapterData();
    }

    public void setAdapterData() {
        this.itemsArrayList = itemsToArrayList(this.items.toStringArray());
        this.mAdapter = new MyAdapter(this.container.$context(), this.itemsArrayList);
        this.view.setAdapter((ListAdapter) this.mAdapter);
        this.view.setAdapter((ListAdapter) this.mAdapter);
    }

    public Spannable[] itemsToColoredText() {
        int size = this.items.size();
        float displayTextSize = this.textSize;
        Spannable[] objects = new Spannable[size];
        for (int i = 1; i <= size; i++) {
            String itemString = this.items.get(i).toString();
            Spannable chars = new SpannableString(itemString);
            chars.setSpan(new ForegroundColorSpan(this.textColor), 0, chars.length(), 0);
            this.container.$form();
            if (!Form.getCompatibilityMode()) {
                displayTextSize = this.textSize * this.container.$form().deviceDensity();
            }
            chars.setSpan(new AbsoluteSizeSpan((int) displayTextSize), 0, chars.length(), 0);
            objects[i - 1] = chars;
        }
        return objects;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "The index of the currently selected item, starting at 1.  If no item is selected, the value will be 0.  If an attempt is made to set this to a number less than 1 or greater than the number of items in the ListView, SelectionIndex will be set to 0, and Selection will be set to the empty text.")
    public int SelectionIndex() {
        return this.selectionIndex;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Specifies the position of the selected item in the ListView. This could be used to retrievethe text at the chosen position. If an attempt is made to set this to a number less than 1 or greater than the number of items in the ListView, SelectionIndex will be set to 0, and Selection will be set to the empty text.")
    public void SelectionIndex(int index) {
        this.selectionIndex = ElementsUtil.selectionIndex(index, this.items);
        this.selection = ElementsUtil.setSelectionFromIndex(index, this.items);
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Returns the text last selected in the ListView.")
    public String Selection() {
        return this.selection;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "", editorType = PropertyTypeConstants.PROPERTY_TYPE_STRING)
    public void Selection(String value) {
        this.selection = value;
        this.selectionIndex = ElementsUtil.setSelectedIndexFromValue(value, this.items);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
        this.selection = (String) parent.getAdapter().getItem(position);
        this.selectionIndex = position + 1;
        AfterPicking();
    }

    @SimpleEvent(description = "Simple event to be raised after the an element has been chosen in the list. The selected element is available in the Selection property.")
    public void AfterPicking() {
        EventDispatcher.dispatchEvent(this, "AfterPicking", new Object[0]);
    }

    public void setBackgroundColor(int color) {
        this.backgroundColor = color;
        this.view.setBackgroundColor(this.backgroundColor);
        this.listViewLayout.setBackgroundColor(this.backgroundColor);
        this.view.setCacheColorHint(this.backgroundColor);
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "The color of the listview background.")
    public int BackgroundColor() {
        return this.backgroundColor;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = Component.DEFAULT_VALUE_COLOR_BLACK, editorType = PropertyTypeConstants.PROPERTY_TYPE_COLOR)
    public void BackgroundColor(int argb) {
        this.backgroundColor = argb;
        setBackgroundColor(this.backgroundColor);
    }

    @SimpleProperty(description = "The color of the item when it is selected.")
    public int SelectionColor() {
        return this.selectionColor;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = Component.DEFAULT_VALUE_COLOR_LTGRAY, editorType = PropertyTypeConstants.PROPERTY_TYPE_COLOR)
    public void SelectionColor(int argb) {
        this.selectionColor = argb;
        this.view.setSelector(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{argb, argb}));
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "The text color of the listview items.")
    public int TextColor() {
        return this.textColor;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = Component.DEFAULT_VALUE_COLOR_WHITE, editorType = PropertyTypeConstants.PROPERTY_TYPE_COLOR)
    public void TextColor(int argb) {
        this.textColor = argb;
        setAdapterData();
    }

    @SimpleProperty(description = "Allows you to specify a sort order for the ListPicker. The ListPicker can be sorted in Descending(-1), None (0), Ascending(1) ")
    @DesignerProperty(defaultValue = "0", editorType = PropertyTypeConstants.PROPERTY_TYPE_SORT_OPTIONS)
    public void SortOrder(int sortOrder) {
        if (this.items != null && this.items.size() != 0) {
            String[] strArray = this.items.toStringArray();
            if (sortOrder == 1 || sortOrder == -1) {
                if (sortOrder == 1) {
                    Arrays.sort(strArray);
                } else {
                    Arrays.sort(strArray, Collections.reverseOrder());
                }
                Elements(YailList.makeList(strArray));
                this.sortOrder = sortOrder;
            }
        }
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Returns the ListPicker SortOrder")
    public int SortOrder() {
        return this.sortOrder;
    }

    @SimpleProperty(description = "Sets up the ListView item style. Valid Styles are: Default, Swipe")
    @DesignerProperty(defaultValue = "Default", editorType = PropertyTypeConstants.PROPERTY_TYPE_LISTVIEW_ITEM_OPTIONS)
    public void ListViewItemStyle(String style) {
        if (!"default swipe ".contains(style.toLowerCase())) {
            throw new IllegalStateException("Invalid ListView Style.");
        }
        this.animationStyle = style;
        setAdapterData();
        setupStyle();
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "The font size of the ListView items")
    public float TextSize() {
        return this.textSize;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "14.0", editorType = PropertyTypeConstants.PROPERTY_TYPE_NON_NEGATIVE_FLOAT)
    public void TextSize(float size) {
        this.textSize = size;
        if (size > 1000.0f) {
            this.textSize = 999.0f;
        } else {
            this.textSize = size;
        }
        setAdapterData();
    }

    private void setupStyle() {
        if (this.animationStyle == null || this.animationStyle.equalsIgnoreCase("default")) {
            this.view.setAdapter((ListAdapter) this.mAdapter);
            return;
        }
        if (this.animationStyle.equalsIgnoreCase("bottom")) {
            setBottomAdapter();
            return;
        }
        if (this.animationStyle.equalsIgnoreCase("bottomright")) {
            setBottomRightAdapter();
            return;
        }
        if (this.animationStyle.equalsIgnoreCase("left")) {
            setLeftAdapter();
            return;
        }
        if (this.animationStyle.equalsIgnoreCase("scale")) {
            setScaleAdapter();
            return;
        }
        if (this.animationStyle.equalsIgnoreCase("alpha")) {
            setAlphaAdapter();
            return;
        }
        if (this.animationStyle.equalsIgnoreCase("swipe")) {
            setSwipeDismissAdapter();
        } else if (this.animationStyle.equalsIgnoreCase("right")) {
            setRightAdapter();
        } else {
            setRightAdapter();
        }
    }

    private void setScaleAdapter() {
        AnimationAdapter animAdapter = new ScaleInAnimationAdapter(this.mAdapter);
        animAdapter.setAbsListView(this.view);
        this.view.setAdapter((ListAdapter) animAdapter);
    }

    private void setAlphaAdapter() {
        AnimationAdapter animAdapter = new AlphaInAnimationAdapter(this.mAdapter);
        animAdapter.setAbsListView(this.view);
        this.view.setAdapter((ListAdapter) animAdapter);
    }

    private void setLeftAdapter() {
        AnimationAdapter animAdapter = new SwingLeftInAnimationAdapter(this.mAdapter);
        animAdapter.setAbsListView(this.view);
        this.view.setAdapter((ListAdapter) animAdapter);
    }

    private void setRightAdapter() {
        AnimationAdapter animAdapter = new SwingRightInAnimationAdapter(this.mAdapter);
        animAdapter.setAbsListView(this.view);
        this.view.setAdapter((ListAdapter) animAdapter);
    }

    private void setBottomAdapter() {
        AnimationAdapter animAdapter = new SwingBottomInAnimationAdapter(this.mAdapter);
        animAdapter.setAbsListView(this.view);
        this.view.setAdapter((ListAdapter) animAdapter);
    }

    private void setBottomRightAdapter() {
        AnimationAdapter animAdapter = new SwingBottomInAnimationAdapter(new SwingRightInAnimationAdapter(this.mAdapter));
        animAdapter.setAbsListView(this.view);
        this.view.setAdapter((ListAdapter) animAdapter);
    }

    private void _setBottomRightAdapter() {
        AnimationAdapter animAdapter = new SwingBottomInAnimationAdapter(new SwingRightInAnimationAdapter(this.mAdapter));
        animAdapter.setAbsListView(this.view);
        this.view.setAdapter((ListAdapter) animAdapter);
    }

    private void setSwipeDismissAdapter() {
        SwipeDismissAdapter adapter = new SwipeDismissAdapter(this.mAdapter, this);
        adapter.setAbsListView(this.view);
        this.view.setAdapter((ListAdapter) adapter);
    }

    @Override // com.nhaarman.listviewanimations.itemmanipulation.OnDismissCallback
    public void onDismiss(AbsListView view, int[] reverseSortedPositions) {
        String deletedItem = "";
        for (int position : reverseSortedPositions) {
            String deletedItem2 = this.mAdapter.get(position);
            deletedItem = deletedItem2;
            this.mAdapter.remove(position);
            AfterDeleting(deletedItem, position);
        }
        List<String> origList = Arrays.asList(this.items.toStringArray());
        ArrayList<String> itemsArrayList = new ArrayList<>();
        for (String anItem : origList) {
            if (!anItem.contains(deletedItem)) {
                itemsArrayList.add(anItem);
            }
        }
        this.items = YailList.makeList((List) itemsArrayList);
    }

    @SimpleEvent(description = "Event raised after an item is deleted")
    public void AfterDeleting(String deletedItem, int position) {
        EventDispatcher.dispatchEvent(this, "AfterDeleting", deletedItem, Integer.valueOf(position));
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Returns the text that will display at top of FilterBar")
    public String FilterBarText() {
        return this.filterBarText;
    }

    @SimpleProperty(description = "Allows you to setup a custom text to display for the ShowFilterBar. Default is 'Search list...'")
    public void FilterBarText(String filterBarText) {
        this.filterBarText = "Search List...";
        if (filterBarText != null && !filterBarText.trim().equalsIgnoreCase("")) {
            this.filterBarText = filterBarText;
        }
        this.txtSearchBox.setHint(this.filterBarText);
    }

    private class MyAdapter extends ArrayAdapter<String> {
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
                tv.setTextColor(ListView.this.textColor);
            }
            tv.setText(getItem(position));
            tv.setTextSize(ListView.this.TextSize());
            return tv;
        }
    }

    private ArrayList<String> itemsToArrayList(String[] items) {
        if (items == null || items.length == 0) {
            return new ArrayList<>(0);
        }
        ArrayList<String> alistItems = new ArrayList<>(items.length);
        Collections.addAll(alistItems, items);
        return alistItems;
    }
}
