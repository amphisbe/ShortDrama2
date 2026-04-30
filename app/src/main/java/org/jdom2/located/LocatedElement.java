package org.jdom2.located;

import org.jdom2.Element;
import org.jdom2.Namespace;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class LocatedElement extends Element {
    private static final long serialVersionUID = 200;
    private int col;
    private int line;

    public LocatedElement(String str, Namespace namespace) {
        super(str, namespace);
    }

    public LocatedElement(String str) {
        super(str);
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

    public LocatedElement(String str, String str2) {
        super(str, str2);
    }

    public LocatedElement(String str, String str2, String str3) {
        super(str, str2, str3);
    }
}
