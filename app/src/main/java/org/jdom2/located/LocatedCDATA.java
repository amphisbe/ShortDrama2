package org.jdom2.located;

import org.jdom2.CDATA;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class LocatedCDATA extends CDATA {
    private static final long serialVersionUID = 200;
    private int col;
    private int line;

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

    public LocatedCDATA(String str) {
        super(str);
    }
}
