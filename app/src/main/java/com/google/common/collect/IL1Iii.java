package com.google.common.collect;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import p016IiL.lIiI;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class IL1Iii extends AbstractC2032L implements I11li1, Serializable {
    private static final long serialVersionUID = 0;
    private transient Map<Object, Object> delegate;
    private transient Set<Map.Entry<Object, Object>> entrySet;
    transient IL1Iii inverse;
    private transient Set<Object> keySet;
    private transient Set<Object> valueSet;

    public class I1I extends AbstractC2010iiLL {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Set f6580ill;

        public I1I() {
            this.f6580ill = IL1Iii.this.delegate.entrySet();
        }

        @Override // com.google.common.collect.AbstractC2031IiIi, java.util.Collection
        public Object[] toArray() {
            return standardToArray();
        }

        @Override // com.google.common.collect.AbstractC2031IiIi, java.util.Collection, java.util.Set
        public void clear() {
            IL1Iii.this.clear();
        }

        @Override // com.google.common.collect.AbstractC2031IiIi, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return IL1Iii.this.entrySetIterator();
        }

        @Override // com.google.common.collect.AbstractC2031IiIi, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (!this.f6580ill.contains(obj) || !(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            IL1Iii.this.inverse.delegate.remove(entry.getValue());
            this.f6580ill.remove(entry);
            return true;
        }

        @Override // com.google.common.collect.AbstractC2031IiIi, java.util.Collection, java.util.Set
        public Object[] toArray(Object[] objArr) {
            return standardToArray(objArr);
        }

        public /* synthetic */ I1I(IL1Iii iL1Iii, C0402IL1Iii c0402IL1Iii) {
            this();
        }

        @Override // com.google.common.collect.AbstractC2031IiIi, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return I1LilL.Ilil(delegate(), obj);
        }

        @Override // com.google.common.collect.AbstractC2031IiIi, java.util.Collection, java.util.Set
        public boolean containsAll(Collection collection) {
            return standardContainsAll(collection);
        }

        @Override // com.google.common.collect.AbstractC2031IiIi, com.google.common.collect.AbstractC2015iLl
        public Set delegate() {
            return this.f6580ill;
        }

        @Override // com.google.common.collect.AbstractC2031IiIi, java.util.Collection, java.util.Set
        public boolean removeAll(Collection collection) {
            return standardRemoveAll(collection);
        }

        @Override // com.google.common.collect.AbstractC2031IiIi, java.util.Collection, java.util.Set
        public boolean retainAll(Collection collection) {
            return standardRetainAll(collection);
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public class C0402IL1Iii implements Iterator {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final /* synthetic */ IL1Iii f6582L11;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public Map.Entry f6583ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ Iterator f6584;

        public C0402IL1Iii(IL1Iii iL1Iii, Iterator it) {
            this.f6584 = it;
            this.f6582L11 = iL1Iii;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            Map.Entry entry = (Map.Entry) this.f6584.next();
            this.f6583ill = entry;
            return this.f6582L11.new ILil(entry);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f6584.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            Map.Entry entry = this.f6583ill;
            if (entry == null) {
                throw new IllegalStateException("no calls to next() since the last call to remove()");
            }
            Object value = entry.getValue();
            this.f6584.remove();
            this.f6582L11.I1I(value);
            this.f6583ill = null;
        }
    }

    public class ILil extends i1lL1l {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Map.Entry f6585ill;

        public ILil(Map.Entry entry) {
            this.f6585ill = entry;
        }

        @Override // com.google.common.collect.AbstractC2015iLl
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public Map.Entry delegate() {
            return this.f6585ill;
        }

        @Override // com.google.common.collect.i1lL1l, java.util.Map.Entry
        public Object setValue(Object obj) {
            IL1Iii.this.checkValue(obj);
            p016IiL.LlLI1.I11L(IL1Iii.this.entrySet().contains(this), "entry no longer in map");
            if (lIiI.IL1Iii(obj, getValue())) {
                return obj;
            }
            p016IiL.LlLI1.m411Ll1(!IL1Iii.this.containsValue(obj), "value already present: %s", obj);
            Object value = this.f6585ill.setValue(obj);
            p016IiL.LlLI1.I11L(lIiI.IL1Iii(obj, IL1Iii.this.get(getKey())), "entry no longer in map");
            IL1Iii.this.m5903IL(getKey(), true, value, obj);
            return value;
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.IL1Iii$I丨L, reason: invalid class name */
    public static class IL extends IL1Iii {
        private static final long serialVersionUID = 0;

        public IL(Map map, IL1Iii iL1Iii) {
            super(map, iL1Iii, null);
        }

        @Override // com.google.common.collect.IL1Iii
        public Object checkKey(Object obj) {
            return this.inverse.checkValue(obj);
        }

        @Override // com.google.common.collect.IL1Iii
        public Object checkValue(Object obj) {
            return this.inverse.checkKey(obj);
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            Object object = objectInputStream.readObject();
            Objects.requireNonNull(object);
            setInverse((IL1Iii) object);
        }

        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.defaultWriteObject();
            objectOutputStream.writeObject(inverse());
        }

        @Override // com.google.common.collect.IL1Iii, com.google.common.collect.AbstractC2015iLl
        public /* bridge */ /* synthetic */ Object delegate() {
            return super.delegate();
        }

        public Object readResolve() {
            return inverse().inverse();
        }

        @Override // com.google.common.collect.IL1Iii, com.google.common.collect.AbstractC2032L, java.util.Map
        public /* bridge */ /* synthetic */ Collection values() {
            return super.values();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.IL1Iii$iI丨LLL1, reason: invalid class name */
    public class iILLL1 extends AbstractC2010iiLL {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Set f6587ill;

        public iILLL1() {
            this.f6587ill = IL1Iii.this.inverse.keySet();
        }

        @Override // com.google.common.collect.AbstractC2031IiIi, java.util.Collection
        public Object[] toArray() {
            return standardToArray();
        }

        @Override // com.google.common.collect.AbstractC2031IiIi, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return I1LilL.m5844LLlI1(IL1Iii.this.entrySet().iterator());
        }

        @Override // com.google.common.collect.AbstractC2031IiIi, java.util.Collection, java.util.Set
        public Object[] toArray(Object[] objArr) {
            return standardToArray(objArr);
        }

        public /* synthetic */ iILLL1(IL1Iii iL1Iii, C0402IL1Iii c0402IL1Iii) {
            this();
        }

        @Override // com.google.common.collect.AbstractC2031IiIi, com.google.common.collect.AbstractC2015iLl
        public Set delegate() {
            return this.f6587ill;
        }

        @Override // com.google.common.collect.AbstractC2015iLl
        public String toString() {
            return standardToString();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.IL1Iii$l丨Li1LL, reason: invalid class name */
    public class lLi1LL extends AbstractC2010iiLL {
        public lLi1LL() {
        }

        public /* synthetic */ lLi1LL(IL1Iii iL1Iii, C0402IL1Iii c0402IL1Iii) {
            this();
        }

        @Override // com.google.common.collect.AbstractC2031IiIi, java.util.Collection, java.util.Set
        public void clear() {
            IL1Iii.this.clear();
        }

        @Override // com.google.common.collect.AbstractC2031IiIi, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return I1LilL.m5831Ll1(IL1Iii.this.entrySet().iterator());
        }

        @Override // com.google.common.collect.AbstractC2031IiIi, com.google.common.collect.AbstractC2015iLl
        public Set delegate() {
            return IL1Iii.this.delegate.keySet();
        }

        @Override // com.google.common.collect.AbstractC2031IiIi, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (contains(obj)) {
                IL1Iii.this.ILil(obj);
                return true;
            }
            return false;
        }

        @Override // com.google.common.collect.AbstractC2031IiIi, java.util.Collection, java.util.Set
        public boolean removeAll(Collection collection) {
            return standardRemoveAll(collection);
        }

        @Override // com.google.common.collect.AbstractC2031IiIi, java.util.Collection, java.util.Set
        public boolean retainAll(Collection collection) {
            return standardRetainAll(collection);
        }
    }

    public /* synthetic */ IL1Iii(Map map, IL1Iii iL1Iii, C0402IL1Iii c0402IL1Iii) {
        this(map, iL1Iii);
    }

    public abstract Object checkKey(Object obj);

    public Object checkValue(Object obj) {
        return obj;
    }

    public Object forcePut(Object obj, Object obj2) {
        return IL1Iii(obj, obj2, true);
    }

    @Override // com.google.common.collect.AbstractC2032L, java.util.Map
    public Object put(Object obj, Object obj2) {
        return IL1Iii(obj, obj2, false);
    }

    public IL1Iii(Map map, Map map2) {
        setDelegates(map, map2);
    }

    public final void I1I(Object obj) {
        this.inverse.delegate.remove(obj);
    }

    public final Object ILil(Object obj) {
        Object objIL1Iii = AbstractC2033L1l.IL1Iii(this.delegate.remove(obj));
        I1I(objIL1Iii);
        return objIL1Iii;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m5903IL(Object obj, boolean z, Object obj2, Object obj3) {
        if (z) {
            I1I(AbstractC2033L1l.IL1Iii(obj2));
        }
        this.inverse.delegate.put(obj3, obj);
    }

    @Override // com.google.common.collect.AbstractC2032L, java.util.Map
    public void clear() {
        this.delegate.clear();
        this.inverse.delegate.clear();
    }

    @Override // com.google.common.collect.AbstractC2032L, java.util.Map
    public boolean containsValue(Object obj) {
        return this.inverse.containsKey(obj);
    }

    @Override // com.google.common.collect.AbstractC2015iLl
    public Map<Object, Object> delegate() {
        return this.delegate;
    }

    @Override // com.google.common.collect.AbstractC2032L, java.util.Map
    public Set entrySet() {
        Set<Map.Entry<Object, Object>> set = this.entrySet;
        if (set != null) {
            return set;
        }
        I1I i1i = new I1I(this, null);
        this.entrySet = i1i;
        return i1i;
    }

    public Iterator<Map.Entry<Object, Object>> entrySetIterator() {
        return new C0402IL1Iii(this, this.delegate.entrySet().iterator());
    }

    public I11li1 inverse() {
        return this.inverse;
    }

    @Override // com.google.common.collect.AbstractC2032L, java.util.Map
    public Set keySet() {
        Set<Object> set = this.keySet;
        if (set != null) {
            return set;
        }
        lLi1LL lli1ll = new lLi1LL(this, null);
        this.keySet = lli1ll;
        return lli1ll;
    }

    public IL1Iii makeInverse(Map<Object, Object> map) {
        return new IL(map, this);
    }

    public void setDelegates(Map<Object, Object> map, Map<Object, Object> map2) {
        p016IiL.LlLI1.m419lL(this.delegate == null);
        p016IiL.LlLI1.m419lL(this.inverse == null);
        p016IiL.LlLI1.m409IL(map.isEmpty());
        p016IiL.LlLI1.m409IL(map2.isEmpty());
        p016IiL.LlLI1.m409IL(map != map2);
        this.delegate = map;
        this.inverse = makeInverse(map2);
    }

    public void setInverse(IL1Iii iL1Iii) {
        this.inverse = iL1Iii;
    }

    @Override // com.google.common.collect.AbstractC2032L, java.util.Map
    public Set values() {
        Set<Object> set = this.valueSet;
        if (set != null) {
            return set;
        }
        iILLL1 iilll1 = new iILLL1(this, null);
        this.valueSet = iilll1;
        return iilll1;
    }

    public final Object IL1Iii(Object obj, Object obj2, boolean z) {
        checkKey(obj);
        checkValue(obj2);
        boolean zContainsKey = containsKey(obj);
        if (zContainsKey && lIiI.IL1Iii(obj2, get(obj))) {
            return obj2;
        }
        if (z) {
            inverse().remove(obj2);
        } else {
            p016IiL.LlLI1.m411Ll1(!containsValue(obj2), "value already present: %s", obj2);
        }
        Object objPut = this.delegate.put(obj, obj2);
        m5903IL(obj, zContainsKey, objPut, obj2);
        return objPut;
    }

    @Override // com.google.common.collect.AbstractC2032L, java.util.Map
    public void putAll(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.common.collect.AbstractC2032L, java.util.Map
    public Object remove(Object obj) {
        if (containsKey(obj)) {
            return ILil(obj);
        }
        return null;
    }

    public IL1Iii(Map map, IL1Iii iL1Iii) {
        this.delegate = map;
        this.inverse = iL1Iii;
    }
}
