package com.google.appinventor.components.common;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public enum ComponentCategory {
    USERINTERFACE("User Interface"),
    LAYOUT("Layout"),
    MEDIA("Media"),
    ANIMATION("Drawing and Animation"),
    MAPS("Maps"),
    SENSORS("Sensors"),
    SOCIAL("Social"),
    STORAGE("Storage"),
    CONNECTIVITY("Connectivity"),
    LEGOMINDSTORMS("LEGO® MINDSTORMS®"),
    VISUALIZATION("Visualization"),
    MONETIZE("Monetize"),
    ADVANCED("Advanced"),
    INTERNAL("For internal use only"),
    EXPERIMENTAL("Experimental"),
    EXTENSION("Extension"),
    UNINITIALIZED("Uninitialized");

    private static final Map<String, String> DOC_MAP = new HashMap();
    private String name;

    static {
        DOC_MAP.put("User Interface", "userinterface");
        DOC_MAP.put("Layout", "layout");
        DOC_MAP.put("Media", "media");
        DOC_MAP.put("Drawing and Animation", "animation");
        DOC_MAP.put("Maps", "maps");
        DOC_MAP.put("Sensors", "sensors");
        DOC_MAP.put("Social", "social");
        DOC_MAP.put("Storage", "storage");
        DOC_MAP.put("Connectivity", "connectivity");
        DOC_MAP.put("LEGO® MINDSTORMS®", "legomindstorms");
        DOC_MAP.put("Other stuff", "other");
        DOC_MAP.put("Experimental", "experimental");
        DOC_MAP.put("Not ready for prime time", "notready");
        DOC_MAP.put("Advanced", "advanced");
        DOC_MAP.put("Monetize", "monetize");
        DOC_MAP.put("Extension", "extension");
    }

    ComponentCategory(String categoryName) {
        this.name = categoryName;
    }

    public String getName() {
        return this.name;
    }

    public String getDocName() {
        return DOC_MAP.get(this.name);
    }
}
