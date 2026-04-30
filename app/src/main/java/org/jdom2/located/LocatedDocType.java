package org.jdom2.located;

import org.jdom2.DocType;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class LocatedDocType extends DocType {
    private static final long serialVersionUID = 200;
    private int col;
    private int line;

    public LocatedDocType(String str, String str2, String str3) {
        super(str, str2, str3);
    }

    public LocatedDocType(String str, String str2) {
        super(str, str2);
    }

    public int getColumn() {
        return this.col;
    }

    public int getLine() {
        return this.line;
    }

    public void setColumn(int i) {
        this.col = i;
    }

    public void setLine(int i) {
        this.line = i;
    }

    public LocatedDocType(String str) {
        super(str);
    }
}
