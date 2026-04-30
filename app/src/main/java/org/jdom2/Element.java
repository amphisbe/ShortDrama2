package org.jdom2;

import androidx.media3.extractor.text.ttml.TtmlNode;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.TreeMap;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jdom2.Content;
import org.jdom2.I1I;
import org.jdom2.filter.ElementFilter;
import org.jdom2.filter.Filter;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class Element extends Content implements Parent {
    private static final int INITIAL_ARRAY_SIZE = 5;
    private static final long serialVersionUID = 200;
    transient List<Namespace> additionalNamespaces;
    transient IL1Iii attributes;
    transient I1I content;
    protected String name;
    protected Namespace namespace;

    public Element() {
        super(Content.CType.Element);
        this.additionalNamespaces = null;
        this.attributes = null;
        this.content = new I1I(this);
    }

    @Override // org.jdom2.Parent
    public /* bridge */ /* synthetic */ Parent addContent(int i, Collection collection) {
        return addContent(i, (Collection<? extends Content>) collection);
    }

    public Attribute getAttribute(String str) {
        return getAttribute(str, Namespace.NO_NAMESPACE);
    }

    public String getAttributeValue(String str) {
        if (this.attributes == null) {
            return null;
        }
        return getAttributeValue(str, Namespace.NO_NAMESPACE);
    }

    public Element getChild(String str, Namespace namespace) {
        Iterator it = this.content.m15492llL1ii(new ElementFilter(str, namespace)).iterator();
        if (it.hasNext()) {
            return (Element) it.next();
        }
        return null;
    }

    public String getChildText(String str) {
        Element child = getChild(str);
        if (child == null) {
            return null;
        }
        return child.getText();
    }

    public String getChildTextNormalize(String str) {
        Element child = getChild(str);
        if (child == null) {
            return null;
        }
        return child.getTextNormalize();
    }

    public String getChildTextTrim(String str) {
        Element child = getChild(str);
        if (child == null) {
            return null;
        }
        return child.getTextTrim();
    }

    public List<Element> getChildren() {
        return this.content.m15492llL1ii(new ElementFilter());
    }

    @Override // org.jdom2.Parent
    public List<Content> getContent() {
        return this.content;
    }

    @Override // org.jdom2.Parent
    public p212Ii1.IL1Iii getDescendants() {
        return new IL(this);
    }

    public Namespace getNamespace() {
        return this.namespace;
    }

    public URI getXMLBaseURI() throws URISyntaxException {
        URI uriResolve = null;
        for (Parent parent = this; parent != null; parent = parent.getParent()) {
            uriResolve = parent instanceof Element ? resolve(((Element) parent).getAttributeValue(TtmlNode.RUBY_BASE, Namespace.XML_NAMESPACE), uriResolve) : resolve(((Document) parent).getBaseURI(), uriResolve);
            if (uriResolve != null && uriResolve.isAbsolute()) {
                return uriResolve;
            }
        }
        return uriResolve;
    }

    public boolean removeAttribute(String str) {
        return removeAttribute(str, Namespace.NO_NAMESPACE);
    }

    public boolean removeChild(String str) {
        return removeChild(str, Namespace.NO_NAMESPACE);
    }

    public boolean removeChildren(String str) {
        return removeChildren(str, Namespace.NO_NAMESPACE);
    }

    @Override // org.jdom2.Parent
    public List<Content> removeContent() {
        ArrayList arrayList = new ArrayList(this.content);
        this.content.clear();
        return arrayList;
    }

    public Element setAttribute(String str, String str2) {
        Attribute attribute = getAttribute(str);
        if (attribute == null) {
            setAttribute(new Attribute(str, str2));
            return this;
        }
        attribute.setValue(str2);
        return this;
    }

    public Element setContent(Collection<? extends Content> collection) {
        this.content.m15488Ll1(collection);
        return this;
    }

    public void sortContent(Comparator<? super Content> comparator) {
        this.content.sort(comparator);
    }

    private final URI resolve(String str, URI uri) throws URISyntaxException {
        if (str == null) {
            return uri;
        }
        URI uri2 = new URI(str);
        return uri == null ? uri2 : uri2.resolve(uri);
    }

    public boolean addNamespaceDeclaration(Namespace namespace) {
        if (this.additionalNamespaces == null) {
            this.additionalNamespaces = new ArrayList(5);
        }
        Iterator<Namespace> it = this.additionalNamespaces.iterator();
        while (it.hasNext()) {
            if (it.next() == namespace) {
                return false;
            }
        }
        String strM15521lIiI = IiL.m15521lIiI(namespace, this);
        if (strM15521lIiI == null) {
            return this.additionalNamespaces.add(namespace);
        }
        throw new IllegalAddException(this, namespace, strM15521lIiI);
    }

    @Override // org.jdom2.Parent
    public void canContainContent(Content content, int i, boolean z) throws IllegalAddException {
        if (content instanceof DocType) {
            throw new IllegalAddException("A DocType is not allowed except at the document level");
        }
    }

    public boolean coalesceText(boolean z) {
        Iterator descendants = z ? getDescendants() : this.content.iterator();
        boolean z2 = false;
        while (true) {
            Text text = null;
            while (descendants.hasNext()) {
                Content content = (Content) descendants.next();
                if (content.getCType() == Content.CType.Text) {
                    Text text2 = (Text) content;
                    if ("".equals(text2.getValue())) {
                        descendants.remove();
                    } else if (text == null || text.getParent() != text2.getParent()) {
                        text = text2;
                    } else {
                        text.append(text2.getValue());
                        descendants.remove();
                    }
                    z2 = true;
                }
            }
            return z2;
        }
    }

    @Override // org.jdom2.Content
    public Element detach() {
        return (Element) super.detach();
    }

    public List<Namespace> getAdditionalNamespaces() {
        List<Namespace> list = this.additionalNamespaces;
        return list == null ? Collections.EMPTY_LIST : Collections.unmodifiableList(list);
    }

    public Attribute getAttribute(String str, Namespace namespace) {
        if (this.attributes == null) {
            return null;
        }
        return getAttributeList().m15509lIiI(str, namespace);
    }

    public IL1Iii getAttributeList() {
        if (this.attributes == null) {
            this.attributes = new IL1Iii(this);
        }
        return this.attributes;
    }

    public List<Element> getChildren(String str) {
        return getChildren(str, Namespace.NO_NAMESPACE);
    }

    @Override // org.jdom2.Parent
    public <E extends Content> List<E> getContent(Filter<E> filter) {
        return this.content.m15492llL1ii(filter);
    }

    @Override // org.jdom2.Parent
    public int getContentSize() {
        return this.content.size();
    }

    @Override // org.jdom2.Parent
    public <F extends Content> p212Ii1.IL1Iii getDescendants(Filter<F> filter) {
        return new lLi1LL(new IL(this), filter);
    }

    public String getName() {
        return this.name;
    }

    public Namespace getNamespace(String str) {
        if (str == null) {
            return null;
        }
        if ("xml".equals(str)) {
            return Namespace.XML_NAMESPACE;
        }
        if (str.equals(getNamespacePrefix())) {
            return getNamespace();
        }
        if (this.additionalNamespaces != null) {
            for (int i = 0; i < this.additionalNamespaces.size(); i++) {
                Namespace namespace = this.additionalNamespaces.get(i);
                if (str.equals(namespace.getPrefix())) {
                    return namespace;
                }
            }
        }
        IL1Iii<Attribute> iL1Iii = this.attributes;
        if (iL1Iii != null) {
            for (Attribute attribute : iL1Iii) {
                if (str.equals(attribute.getNamespacePrefix())) {
                    return attribute.getNamespace();
                }
            }
        }
        Parent parent = this.parent;
        if (parent instanceof Element) {
            return ((Element) parent).getNamespace(str);
        }
        return null;
    }

    public String getNamespacePrefix() {
        return this.namespace.getPrefix();
    }

    public String getNamespaceURI() {
        return this.namespace.getURI();
    }

    @Override // org.jdom2.Content, org.jdom2.iILLL1
    public List<Namespace> getNamespacesInScope() {
        TreeMap treeMap = new TreeMap();
        Namespace namespace = Namespace.XML_NAMESPACE;
        treeMap.put(namespace.getPrefix(), namespace);
        treeMap.put(getNamespacePrefix(), getNamespace());
        if (this.additionalNamespaces != null) {
            for (Namespace namespace2 : getAdditionalNamespaces()) {
                if (!treeMap.containsKey(namespace2.getPrefix())) {
                    treeMap.put(namespace2.getPrefix(), namespace2);
                }
            }
        }
        if (this.attributes != null) {
            Iterator<Attribute> it = getAttributes().iterator();
            while (it.hasNext()) {
                Namespace namespace3 = it.next().getNamespace();
                if (!treeMap.containsKey(namespace3.getPrefix())) {
                    treeMap.put(namespace3.getPrefix(), namespace3);
                }
            }
        }
        Element parentElement = getParentElement();
        if (parentElement != null) {
            for (Namespace namespace4 : parentElement.getNamespacesInScope()) {
                if (!treeMap.containsKey(namespace4.getPrefix())) {
                    treeMap.put(namespace4.getPrefix(), namespace4);
                }
            }
        }
        if (parentElement == null && !treeMap.containsKey("")) {
            Namespace namespace5 = Namespace.NO_NAMESPACE;
            treeMap.put(namespace5.getPrefix(), namespace5);
        }
        ArrayList arrayList = new ArrayList(treeMap.size());
        arrayList.add(getNamespace());
        treeMap.remove(getNamespacePrefix());
        arrayList.addAll(treeMap.values());
        return Collections.unmodifiableList(arrayList);
    }

    public String getQualifiedName() {
        if ("".equals(this.namespace.getPrefix())) {
            return getName();
        }
        return this.namespace.getPrefix() + AbstractJsonLexerKt.COLON + this.name;
    }

    public String getText() {
        if (this.content.size() == 0) {
            return "";
        }
        if (this.content.size() == 1) {
            Content contentM15486ILl = this.content.get(0);
            return contentM15486ILl instanceof Text ? ((Text) contentM15486ILl).getText() : "";
        }
        StringBuilder sb = new StringBuilder();
        boolean z = false;
        for (int i = 0; i < this.content.size(); i++) {
            Content contentM15486ILl2 = this.content.get(i);
            if (contentM15486ILl2 instanceof Text) {
                sb.append(((Text) contentM15486ILl2).getText());
                z = true;
            }
        }
        return !z ? "" : sb.toString();
    }

    @Override // org.jdom2.Content
    public String getValue() {
        StringBuilder sb = new StringBuilder();
        for (Content content : getContent()) {
            if ((content instanceof Element) || (content instanceof Text)) {
                sb.append(content.getValue());
            }
        }
        return sb.toString();
    }

    public boolean hasAdditionalNamespaces() {
        List<Namespace> list = this.additionalNamespaces;
        return (list == null || list.isEmpty()) ? false : true;
    }

    public boolean hasAttributes() {
        IL1Iii iL1Iii = this.attributes;
        return (iL1Iii == null || iL1Iii.isEmpty()) ? false : true;
    }

    @Override // org.jdom2.Parent
    public int indexOf(Content content) {
        return this.content.indexOf(content);
    }

    public boolean isRootElement() {
        return this.parent instanceof Document;
    }

    public boolean removeAttribute(String str, Namespace namespace) {
        if (this.attributes == null) {
            return false;
        }
        return getAttributeList().m15511llL1ii(str, namespace);
    }

    public boolean removeChild(String str, Namespace namespace) {
        Iterator it = this.content.m15492llL1ii(new ElementFilter(str, namespace)).iterator();
        if (!it.hasNext()) {
            return false;
        }
        it.next();
        it.remove();
        return true;
    }

    public boolean removeChildren(String str, Namespace namespace) {
        Iterator it = this.content.m15492llL1ii(new ElementFilter(str, namespace)).iterator();
        boolean z = false;
        while (it.hasNext()) {
            it.next();
            it.remove();
            z = true;
        }
        return z;
    }

    public void removeNamespaceDeclaration(Namespace namespace) {
        List<Namespace> list = this.additionalNamespaces;
        if (list == null) {
            return;
        }
        list.remove(namespace);
    }

    public Element setContent(int i, Content content) {
        this.content.set(i, content);
        return this;
    }

    public Element setNamespace(Namespace namespace) {
        String strM15526il;
        if (namespace == null) {
            namespace = Namespace.NO_NAMESPACE;
        }
        if (this.additionalNamespaces != null && (strM15526il = IiL.m15526il(namespace, getAdditionalNamespaces())) != null) {
            throw new IllegalAddException(this, namespace, strM15526il);
        }
        if (hasAttributes()) {
            Iterator<Attribute> it = getAttributes().iterator();
            while (it.hasNext()) {
                String strM15517Ll1 = IiL.m15517Ll1(namespace, it.next());
                if (strM15517Ll1 != null) {
                    throw new IllegalAddException(this, namespace, strM15517Ll1);
                }
            }
        }
        this.namespace = namespace;
        return this;
    }

    public Element setText(String str) {
        this.content.clear();
        if (str != null) {
            addContent((Content) new Text(str));
        }
        return this;
    }

    public void sortAttributes(Comparator<? super Attribute> comparator) {
        IL1Iii iL1Iii = this.attributes;
        if (iL1Iii != null) {
            iL1Iii.sort(comparator);
        }
    }

    public <E extends Content> void sortContent(Filter<E> filter, Comparator<? super E> comparator) {
        ((I1I.IL) getContent(filter)).sort(comparator);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(64);
        sb.append("[Element: <");
        sb.append(getQualifiedName());
        String namespaceURI = getNamespaceURI();
        if (!"".equals(namespaceURI)) {
            sb.append(" [Namespace: ");
            sb.append(namespaceURI);
            sb.append("]");
        }
        sb.append("/>]");
        return sb.toString();
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.content = new I1I(this);
        int i = objectInputStream.readInt();
        while (true) {
            i--;
            if (i < 0) {
                break;
            } else {
                addNamespaceDeclaration((Namespace) objectInputStream.readObject());
            }
        }
        int i2 = objectInputStream.readInt();
        while (true) {
            i2--;
            if (i2 < 0) {
                break;
            } else {
                setAttribute((Attribute) objectInputStream.readObject());
            }
        }
        int i3 = objectInputStream.readInt();
        while (true) {
            i3--;
            if (i3 >= 0) {
                addContent((Content) objectInputStream.readObject());
            } else {
                return;
            }
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        if (hasAdditionalNamespaces()) {
            int size = this.additionalNamespaces.size();
            objectOutputStream.writeInt(size);
            for (int i = 0; i < size; i++) {
                objectOutputStream.writeObject(this.additionalNamespaces.get(i));
            }
        } else {
            objectOutputStream.writeInt(0);
        }
        if (hasAttributes()) {
            int size2 = this.attributes.size();
            objectOutputStream.writeInt(size2);
            for (int i2 = 0; i2 < size2; i2++) {
                objectOutputStream.writeObject(this.attributes.get(i2));
            }
        } else {
            objectOutputStream.writeInt(0);
        }
        int size3 = this.content.size();
        objectOutputStream.writeInt(size3);
        for (int i3 = 0; i3 < size3; i3++) {
            objectOutputStream.writeObject(this.content.get(i3));
        }
    }

    @Override // org.jdom2.Parent
    public /* bridge */ /* synthetic */ Parent addContent(Collection collection) {
        return addContent((Collection<? extends Content>) collection);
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

    public String getAttributeValue(String str, String str2) {
        return this.attributes == null ? str2 : getAttributeValue(str, Namespace.NO_NAMESPACE, str2);
    }

    public List<Attribute> getAttributes() {
        return getAttributeList();
    }

    public String getChildText(String str, Namespace namespace) {
        Element child = getChild(str, namespace);
        if (child == null) {
            return null;
        }
        return child.getText();
    }

    public String getChildTextNormalize(String str, Namespace namespace) {
        Element child = getChild(str, namespace);
        if (child == null) {
            return null;
        }
        return child.getTextNormalize();
    }

    public String getChildTextTrim(String str, Namespace namespace) {
        Element child = getChild(str, namespace);
        if (child == null) {
            return null;
        }
        return child.getTextTrim();
    }

    public List<Element> getChildren(String str, Namespace namespace) {
        return this.content.m15492llL1ii(new ElementFilter(str, namespace));
    }

    @Override // org.jdom2.Parent
    public Content getContent(int i) {
        return this.content.get(i);
    }

    @Override // org.jdom2.Content, org.jdom2.Parent
    public List<Namespace> getNamespacesInherited() {
        if (getParentElement() == null) {
            ArrayList arrayList = new ArrayList(getNamespacesInScope());
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Namespace namespace = (Namespace) it.next();
                if (namespace != Namespace.NO_NAMESPACE && namespace != Namespace.XML_NAMESPACE) {
                    it.remove();
                }
            }
            return Collections.unmodifiableList(arrayList);
        }
        HashMap map = new HashMap();
        for (Namespace namespace2 : getParentElement().getNamespacesInScope()) {
            map.put(namespace2.getPrefix(), namespace2);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Namespace namespace3 : getNamespacesInScope()) {
            if (namespace3 == map.get(namespace3.getPrefix())) {
                arrayList2.add(namespace3);
            }
        }
        return Collections.unmodifiableList(arrayList2);
    }

    @Override // org.jdom2.Content, org.jdom2.Parent
    public List<Namespace> getNamespacesIntroduced() {
        if (getParentElement() == null) {
            ArrayList arrayList = new ArrayList(getNamespacesInScope());
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Namespace namespace = (Namespace) it.next();
                if (namespace == Namespace.XML_NAMESPACE || namespace == Namespace.NO_NAMESPACE) {
                    it.remove();
                }
            }
            return Collections.unmodifiableList(arrayList);
        }
        HashMap map = new HashMap();
        for (Namespace namespace2 : getParentElement().getNamespacesInScope()) {
            map.put(namespace2.getPrefix(), namespace2);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Namespace namespace3 : getNamespacesInScope()) {
            if (!map.containsKey(namespace3.getPrefix()) || namespace3 != map.get(namespace3.getPrefix())) {
                arrayList2.add(namespace3);
            }
        }
        return Collections.unmodifiableList(arrayList2);
    }

    public String getTextNormalize() {
        return Text.normalizeString(getText());
    }

    public String getTextTrim() {
        return getText().trim();
    }

    public boolean isAncestor(Element element) {
        for (Parent parent = element.getParent(); parent instanceof Element; parent = parent.getParent()) {
            if (parent == this) {
                return true;
            }
        }
        return false;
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

    public Element setAttributes(Collection<? extends Attribute> collection) {
        getAttributeList().m15512il(collection);
        return this;
    }

    public Parent setContent(int i, Collection<? extends Content> collection) {
        this.content.remove(i);
        this.content.addAll(i, collection);
        return this;
    }

    public Element setName(String str) {
        String strM15525lLi1LL = IiL.m15525lLi1LL(str);
        if (strM15525lLi1LL == null) {
            this.name = str;
            return this;
        }
        throw new IllegalNameException(str, "element", strM15525lLi1LL);
    }

    public void sortChildren(Comparator<? super Element> comparator) {
        ((I1I.IL) getChildren()).sort(comparator);
    }

    @Override // org.jdom2.Content, org.jdom2.ILil
    public Element clone() {
        Element element = (Element) super.clone();
        element.content = new I1I(element);
        element.attributes = this.attributes == null ? null : new IL1Iii(element);
        if (this.attributes != null) {
            for (int i = 0; i < this.attributes.size(); i++) {
                element.attributes.add(this.attributes.get(i).clone());
            }
        }
        if (this.additionalNamespaces != null) {
            element.additionalNamespaces = new ArrayList(this.additionalNamespaces);
        }
        for (int i2 = 0; i2 < this.content.size(); i2++) {
            element.content.add(this.content.get(i2).clone());
        }
        return element;
    }

    public boolean removeAttribute(Attribute attribute) {
        if (this.attributes == null) {
            return false;
        }
        return getAttributeList().remove(attribute);
    }

    public Element(String str, Namespace namespace) {
        super(Content.CType.Element);
        this.additionalNamespaces = null;
        this.attributes = null;
        this.content = new I1I(this);
        setName(str);
        setNamespace(namespace);
    }

    public Element addContent(String str) {
        return addContent((Content) new Text(str));
    }

    public String getAttributeValue(String str, Namespace namespace) {
        if (this.attributes == null) {
            return null;
        }
        return getAttributeValue(str, namespace, null);
    }

    public Element getChild(String str) {
        return getChild(str, Namespace.NO_NAMESPACE);
    }

    public Element setAttribute(String str, String str2, Namespace namespace) {
        Attribute attribute = getAttribute(str, namespace);
        if (attribute == null) {
            setAttribute(new Attribute(str, str2, namespace));
            return this;
        }
        attribute.setValue(str2);
        return this;
    }

    public Element setContent(Content content) {
        this.content.clear();
        this.content.add(content);
        return this;
    }

    @Override // org.jdom2.Parent
    public Element addContent(Content content) {
        this.content.add(content);
        return this;
    }

    @Override // org.jdom2.Parent
    public Element addContent(Collection<? extends Content> collection) {
        this.content.addAll(collection);
        return this;
    }

    public String getAttributeValue(String str, Namespace namespace, String str2) {
        Attribute attributeM15509lIiI;
        return (this.attributes == null || (attributeM15509lIiI = getAttributeList().m15509lIiI(str, namespace)) == null) ? str2 : attributeM15509lIiI.getValue();
    }

    @Override // org.jdom2.Parent
    public Element addContent(int i, Content content) {
        this.content.add(i, content);
        return this;
    }

    @Override // org.jdom2.Parent
    public Element addContent(int i, Collection<? extends Content> collection) {
        this.content.addAll(i, collection);
        return this;
    }

    @Override // org.jdom2.Parent
    public boolean removeContent(Content content) {
        return this.content.remove(content);
    }

    public Element setAttribute(Attribute attribute) {
        getAttributeList().add(attribute);
        return this;
    }

    @Override // org.jdom2.Parent
    public Content removeContent(int i) {
        return this.content.remove(i);
    }

    public Element(String str) {
        this(str, (Namespace) null);
    }

    public Element(String str, String str2) {
        this(str, Namespace.getNamespace("", str2));
    }

    public Element(String str, String str2, String str3) {
        this(str, Namespace.getNamespace(str2, str3));
    }
}
