package org.jdom2;

import org.jdom2.Content;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class DocType extends Content {
    private static final long serialVersionUID = 200;
    protected String elementName;
    protected String internalSubset;
    protected String publicID;
    protected String systemID;

    public DocType() {
        super(Content.CType.DocType);
    }

    public DocType(String str, String str2, String str3) {
        super(Content.CType.DocType);
        setElementName(str);
        setPublicID(str2);
        setSystemID(str3);
    }

    @Override // org.jdom2.Content
    public DocType detach() {
        return (DocType) super.detach();
    }

    public String getElementName() {
        return this.elementName;
    }

    public String getInternalSubset() {
        return this.internalSubset;
    }

    @Override // org.jdom2.Content
    public Document getParent() {
        return (Document) super.getParent();
    }

    public String getPublicID() {
        return this.publicID;
    }

    public String getSystemID() {
        return this.systemID;
    }

    @Override // org.jdom2.Content
    public String getValue() {
        return "";
    }

    public void setInternalSubset(String str) {
        this.internalSubset = str;
    }

    @Override // org.jdom2.Content
    public DocType setParent(Parent parent) {
        return (DocType) super.setParent(parent);
    }

    public String toString() {
        return "[DocType: " + new org.jdom2.output.IL1Iii().m15539lLi1LL(this) + "]";
    }

    public DocType setElementName(String str) {
        String strM15527lL = IiL.m15527lL(str);
        if (strM15527lL == null) {
            this.elementName = str;
            return this;
        }
        throw new IllegalNameException(str, "DocType", strM15527lL);
    }

    public DocType setPublicID(String str) {
        String strIIlLiL = IiL.iIlLiL(str);
        if (strIIlLiL == null) {
            this.publicID = str;
            return this;
        }
        throw new IllegalDataException(str, "DocType", strIIlLiL);
    }

    public DocType setSystemID(String str) {
        String strI11li1 = IiL.I11li1(str);
        if (strI11li1 == null) {
            this.systemID = str;
            return this;
        }
        throw new IllegalDataException(str, "DocType", strI11li1);
    }

    @Override // org.jdom2.Content, org.jdom2.ILil
    public DocType clone() {
        return (DocType) super.clone();
    }

    public DocType(String str, String str2) {
        this(str, null, str2);
    }

    public DocType(String str) {
        this(str, null, null);
    }
}
