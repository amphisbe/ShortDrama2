package org.jdom2;

import com.thinkup.core.common.n.mo;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class IllegalDataException extends IllegalArgumentException {
    private static final long serialVersionUID = 200;

    public IllegalDataException(String str, String str2, String str3) {
        super("The data \"" + str + "\" is not legal for a JDOM " + str2 + ": " + str3 + mo.ono);
    }

    public IllegalDataException(String str, String str2) {
        super("The data \"" + str + "\" is not legal for a JDOM " + str2 + mo.ono);
    }

    public IllegalDataException(String str) {
        super(str);
    }
}
