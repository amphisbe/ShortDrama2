package org.jdom2;

import org.jdom2.Content;
import org.jdom2.output.Format;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class Text extends Content {
    static final String EMPTY_STRING = "";
    private static final long serialVersionUID = 200;
    protected String value;

    public Text(Content.CType cType) {
        super(cType);
    }

    public void append(String str) {
        if (str == null) {
            return;
        }
        String strM15514IL = IiL.m15514IL(str);
        if (strM15514IL != null) {
            throw new IllegalDataException(str, "character content", strM15514IL);
        }
        if (str.length() > 0) {
            this.value += str;
        }
    }

    public Text() {
        this(Content.CType.Text);
    }

    public static String normalizeString(String str) {
        return str == null ? "" : Format.I1I(str);
    }

    @Override // org.jdom2.Content
    public Text detach() {
        return (Text) super.detach();
    }

    @Override // org.jdom2.Content
    public Element getParent() {
        return (Element) super.getParent();
    }

    public String getText() {
        return this.value;
    }

    @Override // org.jdom2.Content
    public String getValue() {
        return this.value;
    }

    @Override // org.jdom2.Content
    public Text setParent(Parent parent) {
        return (Text) super.setParent(parent);
    }

    public Text setText(String str) {
        if (str == null) {
            this.value = "";
            return this;
        }
        String strM15514IL = IiL.m15514IL(str);
        if (strM15514IL != null) {
            throw new IllegalDataException(str, "character content", strM15514IL);
        }
        this.value = str;
        return this;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(64);
        sb.append("[Text: ");
        sb.append(getText());
        sb.append("]");
        return sb.toString();
    }

    public Text(String str) {
        this(Content.CType.Text);
        setText(str);
    }

    public String getTextNormalize() {
        return normalizeString(getText());
    }

    public String getTextTrim() {
        return Format.llliI(getText());
    }

    @Override // org.jdom2.Content, org.jdom2.ILil
    public Text clone() {
        Text text = (Text) super.clone();
        text.value = this.value;
        return text;
    }

    public void append(Text text) {
        if (text == null) {
            return;
        }
        this.value += text.getText();
    }
}
