package com.google.appinventor.components.runtime;

import android.content.Intent;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.PropertyCategory;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.annotations.UsesActivities;
import com.google.appinventor.components.annotations.UsesLibraries;
import com.google.appinventor.components.annotations.androidmanifest.ActivityElement;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.common.PropertyTypeConstants;
import com.google.appinventor.components.runtime.util.ElementsUtil;
import com.google.appinventor.components.runtime.util.YailList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@SimpleObject
@UsesActivities(activities = {@ActivityElement(configChanges = "orientation|keyboardHidden", name = "com.google.appinventor.components.runtime.ListPickerCustomActivity", screenOrientation = "behind")})
@DesignerComponent(category = ComponentCategory.USERINTERFACE, description = "<p>A button that, when clicked on, displays a list of Images and Texts for the user to choose among. These images and texts can be specified through the Designer or Blocks Editor by setting the <code>ElementsFromString</code> property to their string-separated concatenation (for example, <em>choice 1|choice1.png, choice 2|choice2.png, choice 3|choice3.png</em>) or by setting the <code>Elements</code> property to a List in the Blocks editor.</p><p>Setting property ShowFilterBar to true, will make the list searchable.  Other properties affect the appearance of the button (<code>TextAlignment</code>, <code>BackgroundColor</code>, etc.) and whether it can be clicked on (<code>Enabled</code>).</p><p>Use the ListPickerStyle to change the appearance when the ListPicker is opened.<p>Use the ListPickerItemStyle to change the how the items appear in the picker. You can use Right, Left, Bottom, BottomRight, Alpha, Scale. Use Swipe if you want to to provide ability to swipe-to-delete ListPicker items.", version = 9)
@UsesLibraries(libraries = "listviewanimations.jar")
public class ListPickerCustom extends Picker implements ActivityResultListener, Deleteable, OnResumeListener {
    private static final boolean DEFAULT_ENABLED = false;
    public static final int DEFAULT_ITEM_BACKGROUND_COLOR = -16777216;
    public static final int DEFAULT_ITEM_TEXT_COLOR = -1;
    private String LOG_TAG;
    private String animationStyle;
    private YailList deletedItems;
    private Form form;
    private boolean isRepl;
    private int itemBackgroundColor;
    private int itemTextColor;
    private YailList items;
    private boolean resumedFromListFlag;
    private String selection;
    private int selectionIndex;
    private boolean showFilter;
    private int sortOrder;
    private String title;
    private static final String LIST_ACTIVITY_CLASS = ListPickerCustomActivity.class.getName();
    static final String LIST_ACTIVITY_ARG_NAME = LIST_ACTIVITY_CLASS + ".list";
    static final String LIST_ACTIVITY_RESULT_NAME = LIST_ACTIVITY_CLASS + ".selection";
    static final String LIST_ACTIVITY_RESULT_INDEX = LIST_ACTIVITY_CLASS + ".index";
    static final String LIST_ACTIVITY_ITEMS = LIST_ACTIVITY_CLASS + ".items";
    static final String LIST_ACTIVITY_ITEMS_DELETED = LIST_ACTIVITY_CLASS + ".deleteditems";
    static final String LIST_ACTIVITY_ANIMATION = LIST_ACTIVITY_CLASS + ".animation.style";
    static final String LIST_ACTIVITY_ANIM_TYPE = LIST_ACTIVITY_CLASS + ".anim";
    static final String LIST_ACTIVITY_SHOW_SEARCH_BAR = LIST_ACTIVITY_CLASS + ".search";
    static final String LIST_ACTIVITY_TITLE = LIST_ACTIVITY_CLASS + ".title";
    static final String LIST_ACTIVITY_ORIENTATION_TYPE = LIST_ACTIVITY_CLASS + ".orientation";
    static final String LIST_ACTIVITY_ITEM_TEXT_COLOR = LIST_ACTIVITY_CLASS + ".itemtextcolor";
    static final String LIST_ACTIVITY_BACKGROUND_COLOR = LIST_ACTIVITY_CLASS + ".backgroundcolor";
    static final String LIST_ACTIVITY_IS_REPL = LIST_ACTIVITY_CLASS + ".isrepl";

    public ListPickerCustom(ComponentContainer container) {
        super(container);
        this.isRepl = false;
        this.sortOrder = 0;
        this.showFilter = false;
        this.title = "";
        this.resumedFromListFlag = false;
        this.deletedItems = new YailList();
        this.LOG_TAG = "ListPickerCustom";
        this.items = new YailList();
        SelectionIndex(0);
        this.itemTextColor = -1;
        this.itemBackgroundColor = -16777216;
        container.$form().registerForOnResume(this);
        if (container.$form() instanceof ReplForm) {
            this.isRepl = true;
        }
    }

    @Override // com.google.appinventor.components.runtime.OnResumeListener
    public void onResume() {
        if (this.resumedFromListFlag) {
            this.container.$form().getWindow().setSoftInputMode(3);
            this.resumedFromListFlag = false;
        }
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "The selected item.  When directly changed by the programmer, the SelectionIndex property is also changed to the first item in the ListPicker with the given value.  If the value does not appear, SelectionIndex will be set to 0.")
    public String Selection() {
        return this.selection;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "", editorType = PropertyTypeConstants.PROPERTY_TYPE_STRING)
    public void Selection(String value) {
        this.selection = value;
        this.selectionIndex = ElementsUtil.setSelectedIndexFromValue(value, this.items);
    }

    @SimpleProperty(description = "Sets up the ListPicker item style. Valid Styles are: Default, Alpha, Left, Right, Bottom, BottomRight, Scale, Swipe")
    @DesignerProperty(defaultValue = "Default", editorType = PropertyTypeConstants.PROPERTY_TYPE_PICKER_ITEM_OPTIONS)
    public void ListPickerItemStyle(String style) {
        if (!"default left right bottom alpha swipe scale bottomright".contains(style.toLowerCase())) {
            throw new IllegalStateException("Invalid PickerItem Style.");
        }
        this.animationStyle = style;
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "Sets up the ListPicker item style. Valid Styles are: Default, Alpha, Left, Right, Bottom, BottomRight, Scale, Swipe")
    public String ListPickerItemStyle() {
        return this.animationStyle;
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

    @SimpleProperty
    @DesignerProperty(defaultValue = "False", editorType = PropertyTypeConstants.PROPERTY_TYPE_BOOLEAN)
    public void ShowFilterBar(boolean showFilter) {
        this.showFilter = showFilter;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Returns current state of ShowFilterBar indicating if Search Filter Bar will be displayed on ListPicker or not")
    public boolean ShowFilterBar() {
        return this.showFilter;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = Component.DEFAULT_VALUE_COLOR_WHITE, editorType = PropertyTypeConstants.PROPERTY_TYPE_COLOR)
    public void ItemTextColor(int argb) {
        this.itemTextColor = argb;
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "The text color of the ListPicker items.")
    public int ItemTextColor() {
        return this.itemTextColor;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = Component.DEFAULT_VALUE_COLOR_BLACK, editorType = PropertyTypeConstants.PROPERTY_TYPE_COLOR)
    public void ItemBackgroundColor(int argb) {
        this.itemBackgroundColor = argb;
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "The background color of the ListPicker items.")
    public int ItemBackgroundColor() {
        return this.itemBackgroundColor;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "The index of the currently selected item, starting at 1.  If no item is selected, the value will be 0.  If an attempt is made to set this to a number less than 1 or greater than the number of items in the ListPicker, SelectionIndex will be set to 0, and Selection will be set to the empty text.")
    public int SelectionIndex() {
        return this.selectionIndex;
    }

    @SimpleProperty
    public void SelectionIndex(int index) {
        this.selectionIndex = ElementsUtil.selectionIndex(index, this.items);
        this.selection = ElementsUtil.setSelectionFromIndex(index, this.items);
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    public YailList Elements() {
        return this.items;
    }

    @SimpleProperty
    public void Elements(YailList itemList) {
        this.items = ElementsUtil.elements(itemList, "ListPicker");
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    @DesignerProperty(defaultValue = "", editorType = PropertyTypeConstants.PROPERTY_TYPE_STRING)
    public void ElementsFromString(String itemstring) {
        this.items = ElementsUtil.elementsFromString(itemstring);
    }

    @SimpleFunction(description = "List 1 would be text to display and list 2 will be image to display")
    public void ElementsFromLists(YailList listItems, YailList listImages) {
        String[] strArrayListItems = listItems.toStringArray();
        String[] strArrayListImages = listImages.toStringArray();
        String csvItems = "";
        int i = 0;
        while (i < strArrayListItems.length) {
            csvItems = csvItems + "," + strArrayListItems[i] + "|" + (i < strArrayListImages.length ? strArrayListImages[i] : "NO_IMAGE");
            i++;
        }
        if (!csvItems.equals("")) {
            csvItems = csvItems.substring(1);
        }
        this.items = ElementsUtil.elementsFromString(csvItems);
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "Optional title displayed at the top of the list of choices.")
    public String Title() {
        return this.title;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "", editorType = PropertyTypeConstants.PROPERTY_TYPE_STRING)
    public void Title(String title) {
        this.title = title;
    }

    @Override // com.google.appinventor.components.runtime.Picker
    public Intent getIntent() {
        Intent intent = new Intent();
        intent.setClassName(this.container.$context(), LIST_ACTIVITY_CLASS);
        intent.putExtra(LIST_ACTIVITY_ARG_NAME, this.items.toStringArray());
        intent.putExtra(LIST_ACTIVITY_IS_REPL, this.isRepl + "");
        intent.putExtra(LIST_ACTIVITY_SHOW_SEARCH_BAR, String.valueOf(this.showFilter));
        if (!this.title.equals("")) {
            intent.putExtra(LIST_ACTIVITY_TITLE, this.title);
        }
        String openAnim = this.container.$form().getOpenAnimType();
        intent.putExtra(LIST_ACTIVITY_ANIM_TYPE, openAnim);
        intent.putExtra(LIST_ACTIVITY_ANIMATION, this.animationStyle);
        intent.putExtra(LIST_ACTIVITY_ORIENTATION_TYPE, this.container.$form().ScreenOrientation());
        intent.putExtra(LIST_ACTIVITY_ITEM_TEXT_COLOR, this.itemTextColor);
        intent.putExtra(LIST_ACTIVITY_BACKGROUND_COLOR, this.itemBackgroundColor);
        return intent;
    }

    @Override // com.google.appinventor.components.runtime.ActivityResultListener
    public void resultReturned(int requestCode, int resultCode, Intent data) {
        if (requestCode == this.requestCode) {
            if (resultCode == -1 || resultCode == 0) {
                if (data.hasExtra(LIST_ACTIVITY_ITEMS)) {
                    ArrayList<String> stringArrayListExtra = data.getStringArrayListExtra(LIST_ACTIVITY_ITEMS);
                    this.deletedItems = YailList.makeList((List) data.getStringArrayListExtra(LIST_ACTIVITY_ITEMS_DELETED));
                    this.items = YailList.makeList((List) stringArrayListExtra);
                }
                if (resultCode == -1) {
                    if (data.hasExtra(LIST_ACTIVITY_RESULT_NAME)) {
                        this.selection = data.getStringExtra(LIST_ACTIVITY_RESULT_NAME);
                    } else {
                        this.selection = "";
                    }
                    this.selectionIndex = data.getIntExtra(LIST_ACTIVITY_RESULT_INDEX, 0);
                }
                AfterPicking();
                this.resumedFromListFlag = true;
            }
        }
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Returns list of deleted items from last swipe")
    public YailList DeletedItems() {
        return this.deletedItems;
    }

    private YailList loadDeletedItems(YailList origList, ArrayList<String> deletedItems) {
        ArrayList<String> newList = new ArrayList<>();
        for (String anItem : origList.toStringArray()) {
            if (!deletedItems.contains(anItem)) {
                newList.add(anItem);
            }
        }
        return YailList.makeList((List) newList);
    }

    @Override // com.google.appinventor.components.runtime.Deleteable
    public void onDelete() {
        this.container.$form().unregisterForActivityResult(this);
    }
}
