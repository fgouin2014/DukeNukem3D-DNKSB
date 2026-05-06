package org.acra.collector;

import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: classes.dex */
public class ThreadCollector {
    public static String collect(Thread t) {
        StringBuilder result = new StringBuilder();
        if (t != null) {
            result.append("id=").append(t.getId()).append(IOUtils.LINE_SEPARATOR_UNIX);
            result.append("name=").append(t.getName()).append(IOUtils.LINE_SEPARATOR_UNIX);
            result.append("priority=").append(t.getPriority()).append(IOUtils.LINE_SEPARATOR_UNIX);
            if (t.getThreadGroup() != null) {
                result.append("groupName=").append(t.getThreadGroup().getName()).append(IOUtils.LINE_SEPARATOR_UNIX);
            }
        } else {
            result.append("No broken thread, this might be a silent exception.");
        }
        return result.toString();
    }
}
