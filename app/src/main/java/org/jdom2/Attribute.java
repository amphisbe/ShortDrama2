package org.jdom2;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.safedk.android.analytics.brandsafety.m;
import com.tapjoy.TJAdUnitConstants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.TreeMap;
import kotlinx.coroutines.DebugKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class Attribute extends ILil implements iILLL1, Serializable, Cloneable {
    private static final long serialVersionUID = 200;
    protected String name;
    protected Namespace namespace;
    protected transient Element parent;
    protected boolean specified;
    protected AttributeType type;
    protected String value;
    public static final AttributeType UNDECLARED_TYPE = AttributeType.UNDECLARED;
    public static final AttributeType CDATA_TYPE = AttributeType.CDATA;
    public static final AttributeType ID_TYPE = AttributeType.ID;
    public static final AttributeType IDREF_TYPE = AttributeType.IDREF;
    public static final AttributeType IDREFS_TYPE = AttributeType.IDREFS;
    public static final AttributeType ENTITY_TYPE = AttributeType.ENTITY;
    public static final AttributeType ENTITIES_TYPE = AttributeType.ENTITIES;
    public static final AttributeType NMTOKEN_TYPE = AttributeType.NMTOKEN;
    public static final AttributeType NMTOKENS_TYPE = AttributeType.NMTOKENS;
    public static final AttributeType NOTATION_TYPE = AttributeType.NOTATION;
    public static final AttributeType ENUMERATED_TYPE = AttributeType.ENUMERATION;

    public Attribute() {
        this.type = AttributeType.UNDECLARED;
        this.specified = true;
    }

    private static final List<Namespace> orderFirst(Namespace namespace, List<Namespace> list) {
        if (list.get(0) == namespace) {
            return list;
        }
        TreeMap treeMap = new TreeMap();
        for (Namespace namespace2 : list) {
            if (namespace2 != namespace) {
                treeMap.put(namespace2.getPrefix(), namespace2);
            }
        }
        ArrayList arrayList = new ArrayList(treeMap.size() + 1);
        arrayList.add(namespace);
        arrayList.addAll(treeMap.values());
        return Collections.unmodifiableList(arrayList);
    }

    public Attribute setAttributeType(AttributeType attributeType) {
        if (attributeType == null) {
            attributeType = AttributeType.UNDECLARED;
        }
        this.type = attributeType;
        this.specified = true;
        return this;
    }

    public Attribute detach() {
        Element element = this.parent;
        if (element != null) {
            element.removeAttribute(this);
        }
        return this;
    }

    public AttributeType getAttributeType() {
        return this.type;
    }

    public boolean getBooleanValue() throws DataConversionException {
        String strTrim = this.value.trim();
        if (strTrim.equalsIgnoreCase("true") || strTrim.equalsIgnoreCase("on") || strTrim.equalsIgnoreCase("1") || strTrim.equalsIgnoreCase("yes")) {
            return true;
        }
        if (strTrim.equalsIgnoreCase(TJAdUnitConstants.String.FALSE) || strTrim.equalsIgnoreCase(DebugKt.DEBUG_PROPERTY_VALUE_OFF) || strTrim.equalsIgnoreCase("0") || strTrim.equalsIgnoreCase("no")) {
            return false;
        }
        throw new DataConversionException(this.name, TypedValues.Custom.S_BOOLEAN);
    }

    public Document getDocument() {
        Element element = this.parent;
        if (element == null) {
            return null;
        }
        return element.getDocument();
    }

    public double getDoubleValue() throws DataConversionException {
        try {
            return Double.valueOf(this.value.trim()).doubleValue();
        } catch (NumberFormatException unused) {
            String strTrim = this.value.trim();
            if ("INF".equals(strTrim)) {
                return Double.POSITIVE_INFINITY;
            }
            if ("-INF".equals(strTrim)) {
                return Double.NEGATIVE_INFINITY;
            }
            throw new DataConversionException(this.name, "double");
        }
    }

    public float getFloatValue() throws DataConversionException {
        try {
            return Float.valueOf(this.value.trim()).floatValue();
        } catch (NumberFormatException unused) {
            throw new DataConversionException(this.name, TypedValues.Custom.S_FLOAT);
        }
    }

    public int getIntValue() throws DataConversionException {
        try {
            return Integer.parseInt(this.value.trim());
        } catch (NumberFormatException unused) {
            throw new DataConversionException(this.name, m.w);
        }
    }

    public long getLongValue() throws DataConversionException {
        try {
            return Long.parseLong(this.value.trim());
        } catch (NumberFormatException unused) {
            throw new DataConversionException(this.name, "long");
        }
    }

    public String getName() {
        return this.name;
    }

    public Namespace getNamespace() {
        return this.namespace;
    }

    public String getNamespacePrefix() {
        return this.namespace.getPrefix();
    }

    public String getNamespaceURI() {
        return this.namespace.getURI();
    }

    public Element getParent() {
        return this.parent;
    }

    public String getQualifiedName() {
        String prefix = this.namespace.getPrefix();
        if ("".equals(prefix)) {
            return getName();
        }
        return prefix + AbstractJsonLexerKt.COLON + getName();
    }

    public String getValue() {
        return this.value;
    }

    public boolean isSpecified() {
        return this.specified;
    }

    public Attribute setName(String str) {
        if (str == null) {
            throw new NullPointerException("Can not set a null name for an Attribute.");
        }
        String strILil = IiL.ILil(str);
        if (strILil != null) {
            throw new IllegalNameException(str, "attribute", strILil);
        }
        this.name = str;
        this.specified = true;
        return this;
    }

    public Attribute setNamespace(Namespace namespace) {
        if (namespace == null) {
            namespace = Namespace.NO_NAMESPACE;
        }
        if (namespace != Namespace.NO_NAMESPACE && "".equals(namespace.getPrefix())) {
            throw new IllegalNameException("", "attribute namespace", "An attribute namespace without a prefix can only be the NO_NAMESPACE namespace");
        }
        this.namespace = namespace;
        this.specified = true;
        return this;
    }

    public Attribute setParent(Element element) {
        this.parent = element;
        return this;
    }

    public void setSpecified(boolean z) {
        this.specified = z;
    }

    public Attribute setValue(String str) {
        if (str == null) {
            throw new NullPointerException("Can not set a null value for an Attribute");
        }
        String strM15514IL = IiL.m15514IL(str);
        if (strM15514IL != null) {
            throw new IllegalDataException(str, "attribute", strM15514IL);
        }
        this.value = str;
        this.specified = true;
        return this;
    }

    public String toString() {
        return "[Attribute: " + getQualifiedName() + "=\"" + this.value + "\"]";
    }

    @Override // org.jdom2.ILil
    public Attribute clone() {
        Attribute attribute = (Attribute) super.clone();
        attribute.parent = null;
        return attribute;
    }

    @Override // org.jdom2.iILLL1
    public List<Namespace> getNamespacesInScope() {
        if (getParent() == null) {
            ArrayList arrayList = new ArrayList(3);
            arrayList.add(getNamespace());
            arrayList.add(Namespace.XML_NAMESPACE);
            return Collections.unmodifiableList(arrayList);
        }
        return orderFirst(getNamespace(), getParent().getNamespacesInScope());
    }

    public List<Namespace> getNamespacesInherited() {
        if (getParent() == null) {
            return Collections.singletonList(Namespace.XML_NAMESPACE);
        }
        return orderFirst(getNamespace(), getParent().getNamespacesInScope());
    }

    public List<Namespace> getNamespacesIntroduced() {
        if (getParent() == null) {
            return Collections.singletonList(getNamespace());
        }
        return Collections.EMPTY_LIST;
    }

    @Deprecated
    public Attribute setAttributeType(int i) {
        setAttributeType(AttributeType.byIndex(i));
        return this;
    }

    public Attribute(String str, String str2, Namespace namespace) {
        this(str, str2, AttributeType.UNDECLARED, namespace);
    }

    @Deprecated
    public Attribute(String str, String str2, int i, Namespace namespace) {
        this(str, str2, AttributeType.byIndex(i), namespace);
    }

    public Attribute(String str, String str2, AttributeType attributeType, Namespace namespace) {
        this.type = AttributeType.UNDECLARED;
        this.specified = true;
        setName(str);
        setValue(str2);
        setAttributeType(attributeType);
        setNamespace(namespace);
    }

    public Attribute(String str, String str2) {
        this(str, str2, AttributeType.UNDECLARED, Namespace.NO_NAMESPACE);
    }

    public Attribute(String str, String str2, AttributeType attributeType) {
        this(str, str2, attributeType, Namespace.NO_NAMESPACE);
    }

    @Deprecated
    public Attribute(String str, String str2, int i) {
        this(str, str2, i, Namespace.NO_NAMESPACE);
    }
}
