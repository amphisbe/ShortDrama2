package org.greenrobot.eclipse.core.runtime;

import java.util.EventObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class Preferences$PropertyChangeEvent extends EventObject {
    private static final long serialVersionUID = 1;
    private Object newValue;
    private Object oldValue;
    private String propertyName;

    public Object getNewValue() {
        return this.newValue;
    }

    public Object getOldValue() {
        return this.oldValue;
    }

    public String getProperty() {
        return this.propertyName;
    }

    public Preferences$PropertyChangeEvent(Object obj, String str, Object obj2, Object obj3) {
        super(obj);
        if (str != null) {
            this.propertyName = str;
            this.oldValue = obj2;
            this.newValue = obj3;
            return;
        }
        throw new IllegalArgumentException();
    }
}
