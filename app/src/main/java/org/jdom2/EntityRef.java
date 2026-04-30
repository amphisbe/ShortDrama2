package org.jdom2;

import org.jdom2.Content;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class EntityRef extends Content {
    private static final long serialVersionUID = 200;
    protected String name;
    protected String publicID;
    protected String systemID;

    public EntityRef() {
        super(Content.CType.EntityRef);
    }

    public EntityRef(String str) {
        this(str, null, null);
    }

    @Override // org.jdom2.Content
    public EntityRef detach() {
        return (EntityRef) super.detach();
    }

    public String getName() {
        return this.name;
    }

    @Override // org.jdom2.Content
    public Element getParent() {
        return (Element) super.getParent();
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

    @Override // org.jdom2.Content
    public EntityRef setParent(Parent parent) {
        return (EntityRef) super.setParent(parent);
    }

    public String toString() {
        return "[EntityRef: &" + this.name + ";]";
    }

    public EntityRef(String str, String str2) {
        this(str, null, str2);
    }

    public EntityRef setName(String str) {
        String strM15527lL = IiL.m15527lL(str);
        if (strM15527lL == null) {
            this.name = str;
            return this;
        }
        throw new IllegalNameException(str, "EntityRef", strM15527lL);
    }

    public EntityRef setPublicID(String str) {
        String strIIlLiL = IiL.iIlLiL(str);
        if (strIIlLiL == null) {
            this.publicID = str;
            return this;
        }
        throw new IllegalDataException(str, "EntityRef", strIIlLiL);
    }

    public EntityRef setSystemID(String str) {
        String strI11li1 = IiL.I11li1(str);
        if (strI11li1 == null) {
            this.systemID = str;
            return this;
        }
        throw new IllegalDataException(str, "EntityRef", strI11li1);
    }

    public EntityRef(String str, String str2, String str3) {
        super(Content.CType.EntityRef);
        setName(str);
        setPublicID(str2);
        setSystemID(str3);
    }

    @Override // org.jdom2.Content, org.jdom2.ILil
    public EntityRef clone() {
        return (EntityRef) super.clone();
    }
}
