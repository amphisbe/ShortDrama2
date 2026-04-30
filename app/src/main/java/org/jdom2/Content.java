package org.jdom2;

import java.io.Serializable;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class Content extends ILil implements Serializable, iILLL1 {
    private static final long serialVersionUID = 200;
    protected final CType ctype;
    protected transient Parent parent = null;

    public enum CType {
        Comment,
        Element,
        ProcessingInstruction,
        EntityRef,
        Text,
        CDATA,
        DocType
    }

    public final boolean equals(Object obj) {
        return obj == this;
    }

    public abstract String getValue();

    public Content detach() {
        Parent parent = this.parent;
        if (parent != null) {
            parent.removeContent(this);
        }
        return this;
    }

    public final CType getCType() {
        return this.ctype;
    }

    public Document getDocument() {
        Parent parent = this.parent;
        if (parent == null) {
            return null;
        }
        return parent.getDocument();
    }

    public List<Namespace> getNamespacesIntroduced() {
        return Collections.EMPTY_LIST;
    }

    public Parent getParent() {
        return this.parent;
    }

    public Content setParent(Parent parent) {
        this.parent = parent;
        return this;
    }

    public Content(CType cType) {
        this.ctype = cType;
    }

    @Override // org.jdom2.ILil
    public Content clone() {
        Content content = (Content) super.clone();
        content.parent = null;
        return content;
    }

    @Override // org.jdom2.iILLL1
    public List<Namespace> getNamespacesInScope() {
        Element parentElement = getParentElement();
        if (parentElement == null) {
            return Collections.singletonList(Namespace.XML_NAMESPACE);
        }
        return parentElement.getNamespacesInScope();
    }

    public List<Namespace> getNamespacesInherited() {
        return getNamespacesInScope();
    }

    public final Element getParentElement() {
        Parent parent = getParent();
        if (!(parent instanceof Element)) {
            parent = null;
        }
        return (Element) parent;
    }

    public final int hashCode() {
        return super.hashCode();
    }
}
