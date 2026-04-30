package org.jdom2;

import org.jdom2.Content;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class CDATA extends Text {
    private static final long serialVersionUID = 200;

    public CDATA() {
        super(Content.CType.CDATA);
    }

    @Override // org.jdom2.Text
    public void append(String str) {
        String str2;
        if (str == null || "".equals(str)) {
            return;
        }
        if (this.value == "") {
            str2 = str;
        } else {
            str2 = this.value + str;
        }
        String strI1I = IiL.I1I(str2);
        if (strI1I != null) {
            throw new IllegalDataException(str, "CDATA section", strI1I);
        }
        this.value = str2;
    }

    public CDATA(String str) {
        super(Content.CType.CDATA);
        setText(str);
    }

    @Override // org.jdom2.Text
    public CDATA setText(String str) {
        if (str == null || "".equals(str)) {
            this.value = "";
            return this;
        }
        String strI1I = IiL.I1I(str);
        if (strI1I != null) {
            throw new IllegalDataException(str, "CDATA section", strI1I);
        }
        this.value = str;
        return this;
    }

    @Override // org.jdom2.Text
    public String toString() {
        StringBuilder sb = new StringBuilder(64);
        sb.append("[CDATA: ");
        sb.append(getText());
        sb.append("]");
        return sb.toString();
    }

    @Override // org.jdom2.Text, org.jdom2.Content
    public CDATA detach() {
        return (CDATA) super.detach();
    }

    @Override // org.jdom2.Text, org.jdom2.Content
    public CDATA setParent(Parent parent) {
        return (CDATA) super.setParent(parent);
    }

    @Override // org.jdom2.Text, org.jdom2.Content
    public CDATA clone() {
        return (CDATA) super.clone();
    }

    @Override // org.jdom2.Text
    public void append(Text text) {
        if (text == null) {
            return;
        }
        append(text.getText());
    }
}
