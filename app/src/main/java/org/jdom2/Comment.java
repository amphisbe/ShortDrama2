package org.jdom2;

import org.jdom2.Content;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class Comment extends Content {
    private static final long serialVersionUID = 200;
    protected String text;

    public Comment() {
        super(Content.CType.Comment);
    }

    public Comment(String str) {
        super(Content.CType.Comment);
        setText(str);
    }

    @Override // org.jdom2.Content
    public Comment detach() {
        return (Comment) super.detach();
    }

    public String getText() {
        return this.text;
    }

    @Override // org.jdom2.Content
    public String getValue() {
        return this.text;
    }

    @Override // org.jdom2.Content
    public Comment setParent(Parent parent) {
        return (Comment) super.setParent(parent);
    }

    public String toString() {
        return "[Comment: " + new org.jdom2.output.IL1Iii().Ilil(this) + "]";
    }

    public Comment setText(String str) {
        String strIlil = IiL.Ilil(str);
        if (strIlil == null) {
            this.text = str;
            return this;
        }
        throw new IllegalDataException(str, "comment", strIlil);
    }

    @Override // org.jdom2.Content, org.jdom2.ILil
    public Comment clone() {
        return (Comment) super.clone();
    }
}
