package org.jdom2;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.jdom2.filter.Filter;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class Document extends ILil implements Parent {
    private static final long serialVersionUID = 200;
    protected String baseURI;
    transient I1I content;
    private transient HashMap<String, Object> propertyMap;

    public Document() {
        this.content = new I1I(this);
        this.baseURI = null;
        this.propertyMap = null;
    }

    @Override // org.jdom2.Parent
    public /* bridge */ /* synthetic */ Parent addContent(int i, Collection collection) {
        return addContent(i, (Collection<? extends Content>) collection);
    }

    public final boolean equals(Object obj) {
        return obj == this;
    }

    @Override // org.jdom2.Parent
    public Content getContent(int i) {
        return this.content.get(i);
    }

    @Override // org.jdom2.Parent
    public p212Ii1.IL1Iii getDescendants() {
        return new IL(this);
    }

    @Override // org.jdom2.Parent
    public Document getDocument() {
        return this;
    }

    @Override // org.jdom2.Parent, org.jdom2.iILLL1
    public List<Namespace> getNamespacesInScope() {
        return Collections.unmodifiableList(Arrays.asList(Namespace.NO_NAMESPACE, Namespace.XML_NAMESPACE));
    }

    @Override // org.jdom2.Parent
    public List<Namespace> getNamespacesIntroduced() {
        return Collections.unmodifiableList(Arrays.asList(Namespace.NO_NAMESPACE, Namespace.XML_NAMESPACE));
    }

    @Override // org.jdom2.Parent
    public Parent getParent() {
        return null;
    }

    @Override // org.jdom2.Parent
    public List<Content> removeContent() {
        ArrayList arrayList = new ArrayList(this.content);
        this.content.clear();
        return arrayList;
    }

    public Document setContent(Collection<? extends Content> collection) {
        this.content.m15488Ll1(collection);
        return this;
    }

    @Override // org.jdom2.Parent
    public void canContainContent(Content content, int i, boolean z) {
        if (content instanceof Element) {
            int iI11li1 = this.content.I11li1();
            if (z && iI11li1 == i) {
                return;
            }
            if (iI11li1 >= 0) {
                throw new IllegalAddException("Cannot add a second root element, only one is allowed");
            }
            if (this.content.iIlLiL() >= i) {
                throw new IllegalAddException("A root element cannot be added before the DocType");
            }
        }
        if (content instanceof DocType) {
            int iIIlLiL = this.content.iIlLiL();
            if (z && iIIlLiL == i) {
                return;
            }
            if (iIIlLiL >= 0) {
                throw new IllegalAddException("Cannot add a second doctype, only one is allowed");
            }
            int iI11li12 = this.content.I11li1();
            if (iI11li12 != -1 && iI11li12 < i) {
                throw new IllegalAddException("A DocType cannot be added after the root element");
            }
        }
        if (content instanceof CDATA) {
            throw new IllegalAddException("A CDATA is not allowed at the document root");
        }
        if (content instanceof Text) {
            throw new IllegalAddException("A Text is not allowed at the document root");
        }
        if (content instanceof EntityRef) {
            throw new IllegalAddException("An EntityRef is not allowed at the document root");
        }
    }

    public Element detachRootElement() {
        int iI11li1 = this.content.I11li1();
        if (iI11li1 < 0) {
            return null;
        }
        return (Element) removeContent(iI11li1);
    }

    public final String getBaseURI() {
        return this.baseURI;
    }

    @Override // org.jdom2.Parent
    public List<Content> getContent() {
        if (hasRootElement()) {
            return this.content;
        }
        throw new IllegalStateException("Root element not set");
    }

    @Override // org.jdom2.Parent
    public int getContentSize() {
        return this.content.size();
    }

    @Override // org.jdom2.Parent
    public <F extends Content> p212Ii1.IL1Iii getDescendants(Filter<F> filter) {
        return new lLi1LL(new IL(this), filter);
    }

    public DocType getDocType() {
        int iIIlLiL = this.content.iIlLiL();
        if (iIIlLiL < 0) {
            return null;
        }
        return (DocType) this.content.get(iIIlLiL);
    }

    @Override // org.jdom2.Parent
    public List<Namespace> getNamespacesInherited() {
        return Collections.EMPTY_LIST;
    }

    public Object getProperty(String str) {
        HashMap<String, Object> map = this.propertyMap;
        if (map == null) {
            return null;
        }
        return map.get(str);
    }

    public Element getRootElement() {
        int iI11li1 = this.content.I11li1();
        if (iI11li1 >= 0) {
            return (Element) this.content.get(iI11li1);
        }
        throw new IllegalStateException("Root element not set");
    }

    public boolean hasRootElement() {
        return this.content.I11li1() >= 0;
    }

    @Override // org.jdom2.Parent
    public int indexOf(Content content) {
        return this.content.indexOf(content);
    }

    public final void setBaseURI(String str) {
        this.baseURI = str;
    }

    public Document setContent(int i, Content content) {
        this.content.set(i, content);
        return this;
    }

    public Document setDocType(DocType docType) {
        if (docType == null) {
            int iIIlLiL = this.content.iIlLiL();
            if (iIIlLiL >= 0) {
                this.content.remove(iIIlLiL);
            }
            return this;
        }
        if (docType.getParent() != null) {
            throw new IllegalAddException(docType, "The DocType already is attached to a document");
        }
        int iIIlLiL2 = this.content.iIlLiL();
        if (iIIlLiL2 < 0) {
            this.content.add(0, docType);
            return this;
        }
        this.content.set(iIIlLiL2, docType);
        return this;
    }

    public void setProperty(String str, Object obj) {
        if (this.propertyMap == null) {
            this.propertyMap = new HashMap<>();
        }
        this.propertyMap.put(str, obj);
    }

    public Document setRootElement(Element element) {
        int iI11li1 = this.content.I11li1();
        if (iI11li1 < 0) {
            this.content.add(element);
            return this;
        }
        this.content.set(iI11li1, element);
        return this;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[Document: ");
        DocType docType = getDocType();
        if (docType != null) {
            sb.append(docType.toString());
            sb.append(", ");
        } else {
            sb.append(" No DOCTYPE declaration, ");
        }
        Element rootElement = hasRootElement() ? getRootElement() : null;
        if (rootElement != null) {
            sb.append("Root is ");
            sb.append(rootElement.toString());
        } else {
            sb.append(" No root element");
        }
        sb.append("]");
        return sb.toString();
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.content = new I1I(this);
        int i = objectInputStream.readInt();
        while (true) {
            i--;
            if (i >= 0) {
                addContent((Content) objectInputStream.readObject());
            } else {
                return;
            }
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        int size = this.content.size();
        objectOutputStream.writeInt(size);
        for (int i = 0; i < size; i++) {
            objectOutputStream.writeObject(getContent(i));
        }
    }

    @Override // org.jdom2.Parent
    public /* bridge */ /* synthetic */ Parent addContent(Collection collection) {
        return addContent((Collection<? extends Content>) collection);
    }

    @Override // org.jdom2.ILil
    public Document clone() {
        Document document = (Document) super.clone();
        document.content = new I1I(document);
        for (int i = 0; i < this.content.size(); i++) {
            Content contentM15486ILl = this.content.get(i);
            if (contentM15486ILl instanceof Element) {
                document.content.add(((Element) contentM15486ILl).clone());
            } else if (contentM15486ILl instanceof Comment) {
                document.content.add(((Comment) contentM15486ILl).clone());
            } else if (contentM15486ILl instanceof ProcessingInstruction) {
                document.content.add(((ProcessingInstruction) contentM15486ILl).clone());
            } else if (contentM15486ILl instanceof DocType) {
                document.content.add(((DocType) contentM15486ILl).clone());
            }
        }
        return document;
    }

    @Override // org.jdom2.Parent
    public List<Content> cloneContent() {
        int contentSize = getContentSize();
        ArrayList arrayList = new ArrayList(contentSize);
        for (int i = 0; i < contentSize; i++) {
            arrayList.add(getContent(i).clone());
        }
        return arrayList;
    }

    public final int hashCode() {
        return super.hashCode();
    }

    @Override // org.jdom2.Parent
    public <F extends Content> List<F> removeContent(Filter<F> filter) {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.content.m15492llL1ii(filter).iterator();
        while (it.hasNext()) {
            arrayList.add((Content) it.next());
            it.remove();
        }
        return arrayList;
    }

    public Document setContent(int i, Collection<? extends Content> collection) {
        this.content.remove(i);
        this.content.addAll(i, collection);
        return this;
    }

    public Document(Element element, DocType docType, String str) {
        this.content = new I1I(this);
        this.baseURI = null;
        this.propertyMap = null;
        if (element != null) {
            setRootElement(element);
        }
        if (docType != null) {
            setDocType(docType);
        }
        if (str != null) {
            setBaseURI(str);
        }
    }

    @Override // org.jdom2.Parent
    public Document addContent(Content content) {
        this.content.add(content);
        return this;
    }

    @Override // org.jdom2.Parent
    public <F extends Content> List<F> getContent(Filter<F> filter) {
        if (hasRootElement()) {
            return this.content.m15492llL1ii(filter);
        }
        throw new IllegalStateException("Root element not set");
    }

    public Document setContent(Content content) {
        this.content.clear();
        this.content.add(content);
        return this;
    }

    @Override // org.jdom2.Parent
    public Document addContent(Collection<? extends Content> collection) {
        this.content.addAll(collection);
        return this;
    }

    @Override // org.jdom2.Parent
    public Document addContent(int i, Content content) {
        this.content.add(i, content);
        return this;
    }

    @Override // org.jdom2.Parent
    public Document addContent(int i, Collection<? extends Content> collection) {
        this.content.addAll(i, collection);
        return this;
    }

    @Override // org.jdom2.Parent
    public boolean removeContent(Content content) {
        return this.content.remove(content);
    }

    @Override // org.jdom2.Parent
    public Content removeContent(int i) {
        return this.content.remove(i);
    }

    public Document(Element element, DocType docType) {
        this(element, docType, null);
    }

    public Document(Element element) {
        this(element, null, null);
    }

    public Document(List<? extends Content> list) {
        this.content = new I1I(this);
        this.baseURI = null;
        this.propertyMap = null;
        setContent(list);
    }
}
