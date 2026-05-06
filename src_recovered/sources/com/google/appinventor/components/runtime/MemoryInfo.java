package com.google.appinventor.components.runtime;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Environment;
import android.os.StatFs;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.UsesPermissions;
import com.google.appinventor.components.common.ComponentCategory;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes.dex */
@UsesPermissions(permissionNames = "android.permission.READ_EXTERNAL_STORAGE")
@DesignerComponent(category = ComponentCategory.SENSORS, description = "xxxxxxxx Add description to ODE ", iconName = "images/memoryinfo.png", nonVisible = true, version = 1)
@SimpleObject
public class MemoryInfo extends AndroidNonvisibleComponent implements Component {
    private static final String LOG_TAG = "MemoryInfo";
    private final Context context;

    public MemoryInfo(ComponentContainer container) {
        super(container.$form());
        this.context = container.$context();
    }

    @SimpleFunction(description = "Total free RAM size in Gigabytes")
    public long MemoryFree() {
        ActivityManager.MemoryInfo mi = new ActivityManager.MemoryInfo();
        ActivityManager activityManager = (ActivityManager) this.context.getSystemService("activity");
        activityManager.getMemoryInfo(mi);
        long availableMegs = mi.availMem / FileUtils.ONE_MB;
        return availableMegs;
    }

    @SimpleFunction(description = "Total RAM size in Gigabytes")
    public long MemoryTotal() {
        ActivityManager.MemoryInfo mi = new ActivityManager.MemoryInfo();
        ActivityManager activityManager = (ActivityManager) this.context.getSystemService("activity");
        activityManager.getMemoryInfo(mi);
        long availableMegs = mi.totalMem / FileUtils.ONE_MB;
        return availableMegs;
    }

    @SimpleFunction(description = "Returns size of used-memory in Gigabytes")
    public long MemoryUsed() {
        long totalRamValue = MemoryTotal();
        long freeRamValue = MemoryFree();
        long usedRamValue = totalRamValue - freeRamValue;
        return usedRamValue;
    }

    @SimpleFunction(description = "Returns size of available internal storage in Gigabytes")
    public long InternalStorageAvailable() {
        java.io.File path = Environment.getDataDirectory();
        StatFs stat = new StatFs(path.getPath());
        long blockSize = stat.getBlockSize();
        long availableBlocks = stat.getAvailableBlocks();
        return (availableBlocks * blockSize) / FileUtils.ONE_MB;
    }

    @SimpleFunction(description = "Returns total size of internal storage in Gigabytes")
    public long InternalStorageTotal() {
        java.io.File path = Environment.getDataDirectory();
        StatFs stat = new StatFs(path.getPath());
        long blockSize = stat.getBlockSize();
        long totalBlocks = stat.getBlockCount();
        return (totalBlocks * blockSize) / FileUtils.ONE_MB;
    }

    @SimpleFunction(description = "Returns size of used-internal-storage in Gigabytes")
    public long InternalStorageUsed() {
        long totalInternalValue = InternalStorageTotal();
        long freeInternalValue = InternalStorageAvailable();
        long usedInternalValue = totalInternalValue - freeInternalValue;
        return usedInternalValue;
    }

    @SimpleFunction(description = "Returns available size of external storage in Gigabytes")
    public long ExternalStorageAvailable() {
        if (!externalStorageAvailable()) {
            return 0L;
        }
        java.io.File path = Environment.getExternalStorageDirectory();
        StatFs stat = new StatFs(path.getPath());
        long blockSize = stat.getBlockSize();
        long availableBlocks = stat.getAvailableBlocks();
        return (availableBlocks * blockSize) / FileUtils.ONE_MB;
    }

    @SimpleFunction(description = "Returns total external storage size in Gigabytes")
    public long ExternalStorageTotal() {
        if (!externalStorageAvailable()) {
            return 0L;
        }
        java.io.File path = Environment.getExternalStorageDirectory();
        StatFs stat = new StatFs(path.getPath());
        long blockSize = stat.getBlockSize();
        long totalBlocks = stat.getBlockCount();
        return (totalBlocks * blockSize) / FileUtils.ONE_MB;
    }

    @SimpleFunction(description = "Returns size of used-external-storage in Gigabytes")
    public long ExternalStorageUsed() {
        long totalExternalValue = ExternalStorageTotal();
        long freeExternalValue = ExternalStorageAvailable();
        long usedExternalValue = totalExternalValue - freeExternalValue;
        return usedExternalValue;
    }

    public boolean externalStorageAvailable() {
        return Environment.getExternalStorageState().equals("mounted");
    }
}
