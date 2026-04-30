package com.google.common.collect;

import com.google.common.collect.InterfaceC2008iiilI;
import java.util.AbstractCollection;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.google.common.collect.lI丨lii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public abstract class lIlii implements InterfaceC2008iiilI {
    private transient Set<InterfaceC2008iiilI.IL1Iii> cellSet;
    private transient Collection<Object> values;

    /* JADX INFO: renamed from: com.google.common.collect.lI丨lii$I1I */
    public class I1I extends AbstractCollection {
        public I1I() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            lIlii.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return lIlii.this.containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return lIlii.this.valuesIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return lIlii.this.size();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.lI丨lii$IL1Iii */
    public class IL1Iii extends LLi {
        public IL1Iii(Iterator it) {
            super(it);
        }

        @Override // com.google.common.collect.LLi
        /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public Object IL1Iii(InterfaceC2008iiilI.IL1Iii iL1Iii) {
            return iL1Iii.getValue();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.lI丨lii$ILil */
    public class ILil extends AbstractSet {
        public ILil() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            lIlii.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (obj instanceof InterfaceC2008iiilI.IL1Iii) {
                InterfaceC2008iiilI.IL1Iii iL1Iii = (InterfaceC2008iiilI.IL1Iii) obj;
                Map map = (Map) I1LilL.I11L(lIlii.this.rowMap(), iL1Iii.ILil());
                if (map != null && L1li1.I1I(map.entrySet(), I1LilL.m5832L11I(iL1Iii.IL1Iii(), iL1Iii.getValue()))) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return lIlii.this.cellIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (obj instanceof InterfaceC2008iiilI.IL1Iii) {
                InterfaceC2008iiilI.IL1Iii iL1Iii = (InterfaceC2008iiilI.IL1Iii) obj;
                Map map = (Map) I1LilL.I11L(lIlii.this.rowMap(), iL1Iii.ILil());
                if (map != null && L1li1.m6039IL(map.entrySet(), I1LilL.m5832L11I(iL1Iii.IL1Iii(), iL1Iii.getValue()))) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return lIlii.this.size();
        }
    }

    public abstract Iterator cellIterator();

    public abstract void clear();

    @Override // com.google.common.collect.InterfaceC2008iiilI
    public abstract Object put(Object obj, Object obj2, Object obj3);

    @Override // com.google.common.collect.InterfaceC2008iiilI
    public Set cellSet() {
        Set<InterfaceC2008iiilI.IL1Iii> set = this.cellSet;
        if (set != null) {
            return set;
        }
        Set<InterfaceC2008iiilI.IL1Iii> setCreateCellSet = createCellSet();
        this.cellSet = setCreateCellSet;
        return setCreateCellSet;
    }

    public Set<InterfaceC2008iiilI.IL1Iii> createCellSet() {
        return new ILil();
    }

    public Collection<Object> createValues() {
        return new I1I();
    }

    public Collection values() {
        Collection<Object> collection = this.values;
        if (collection != null) {
            return collection;
        }
        Collection<Object> collectionCreateValues = createValues();
        this.values = collectionCreateValues;
        return collectionCreateValues;
    }

    public Iterator<Object> valuesIterator() {
        return new IL1Iii(cellSet().iterator());
    }

    public boolean contains(Object obj, Object obj2) {
        Map map = (Map) I1LilL.I11L(rowMap(), obj);
        if (map != null && I1LilL.m5841lL(map, obj2)) {
            return true;
        }
        return false;
    }

    public boolean containsColumn(Object obj) {
        return I1LilL.m5841lL(columnMap(), obj);
    }

    public boolean containsRow(Object obj) {
        return I1LilL.m5841lL(rowMap(), obj);
    }

    public boolean containsValue(Object obj) {
        Iterator<Map<Object, Object>> it = rowMap().values().iterator();
        while (it.hasNext()) {
            if (it.next().containsValue(obj)) {
                return true;
            }
        }
        return false;
    }

    public boolean equals(Object obj) {
        return ILIIiI.IL1Iii(this, obj);
    }

    @Override // com.google.common.collect.InterfaceC2008iiilI
    public Object get(Object obj, Object obj2) {
        Map map = (Map) I1LilL.I11L(rowMap(), obj);
        if (map == null) {
            return null;
        }
        return I1LilL.I11L(map, obj2);
    }

    public int hashCode() {
        return cellSet().hashCode();
    }

    public boolean isEmpty() {
        if (size() == 0) {
            return true;
        }
        return false;
    }

    public void putAll(InterfaceC2008iiilI interfaceC2008iiilI) {
        for (InterfaceC2008iiilI.IL1Iii iL1Iii : interfaceC2008iiilI.cellSet()) {
            put(iL1Iii.ILil(), iL1Iii.IL1Iii(), iL1Iii.getValue());
        }
    }

    public String toString() {
        return rowMap().toString();
    }
}
