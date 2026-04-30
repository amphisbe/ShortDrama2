package org.jdom2.located;

import org.jdom2.EntityRef;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class LocatedEntityRef extends EntityRef {
    private static final long serialVersionUID = 200;
    private int col;
    private int line;

    public LocatedEntityRef(String str) {
        super(str);
    }

    public LocatedEntityRef(String str, String str2) {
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

    public LocatedEntityRef(String str, String str2, String str3) {
        super(str, str2, str3);
    }
}
