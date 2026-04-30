package org.jdom2;

import com.thinkup.core.common.n.mo;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class IllegalTargetException extends IllegalArgumentException {
    private static final long serialVersionUID = 200;

    public IllegalTargetException(String str, String str2) {
        super("The target \"" + str + "\" is not legal for JDOM/XML Processing Instructions: " + str2 + mo.ono);
    }

    public IllegalTargetException(String str) {
        super(str);
    }
}
