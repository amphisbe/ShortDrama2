package com.google.common.collect;

import com.google.common.collect.lIiILl1;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.google.common.collect.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class L11I implements Li1iLi {
    private transient Map<Object, Collection<Object>> asMap;
    private transient Collection<Map.Entry<Object, Object>> entries;
    private transient Set<Object> keySet;
    private transient il1L keys;
    private transient Collection<Object> values;

    /* JADX INFO: renamed from: com.google.common.collect.L丨1丨1丨I$I1I */
    public class I1I extends AbstractCollection {
        public I1I() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            L11I.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return L11I.this.containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return L11I.this.valueIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return L11I.this.size();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.L丨1丨1丨I$IL1Iii */
    public class IL1Iii extends lIiILl1.IL {
        public IL1Iii() {
        }

        @Override // com.google.common.collect.lIiILl1.IL
        public Li1iLi IL1Iii() {
            return L11I.this;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return L11I.this.entryIterator();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.L丨1丨1丨I$ILil */
    public class ILil extends IL1Iii implements Set {
        public ILil() {
            super();
        }

        @Override // java.util.Collection, java.util.Set
        public boolean equals(Object obj) {
            return AbstractC2021liIi.IL1Iii(this, obj);
        }

        @Override // java.util.Collection, java.util.Set
        public int hashCode() {
            return AbstractC2021liIi.m6223IL(this);
        }
    }

    public abstract Map createAsMap();

    public abstract Collection createEntries();

    public abstract Set createKeySet();

    public abstract il1L createKeys();

    public abstract Collection createValues();

    public abstract Iterator entryIterator();

    @Override // com.google.common.collect.Li1iLi
    public abstract boolean put(Object obj, Object obj2);

    public boolean putAll(Object obj, Iterable iterable) {
        p016IiL.LlLI1.m416llL1ii(iterable);
        if (iterable instanceof Collection) {
            Collection<? extends Object> collection = (Collection) iterable;
            return !collection.isEmpty() && get(obj).addAll(collection);
        }
        Iterator it = iterable.iterator();
        return it.hasNext() && lILIlI.IL1Iii(get(obj), it);
    }

    @Override // com.google.common.collect.Li1iLi
    public Map asMap() {
        Map<Object, Collection<Object>> map = this.asMap;
        if (map != null) {
            return map;
        }
        Map<Object, Collection<Object>> mapCreateAsMap = createAsMap();
        this.asMap = mapCreateAsMap;
        return mapCreateAsMap;
    }

    @Override // com.google.common.collect.Li1iLi
    public Collection entries() {
        Collection<Map.Entry<Object, Object>> collection = this.entries;
        if (collection != null) {
            return collection;
        }
        Collection<Map.Entry<Object, Object>> collectionCreateEntries = createEntries();
        this.entries = collectionCreateEntries;
        return collectionCreateEntries;
    }

    @Override // com.google.common.collect.Li1iLi
    public Set keySet() {
        Set<Object> set = this.keySet;
        if (set != null) {
            return set;
        }
        Set<Object> setCreateKeySet = createKeySet();
        this.keySet = setCreateKeySet;
        return setCreateKeySet;
    }

    public il1L keys() {
        il1L il1l = this.keys;
        if (il1l != null) {
            return il1l;
        }
        il1L il1lCreateKeys = createKeys();
        this.keys = il1lCreateKeys;
        return il1lCreateKeys;
    }

    @Override // com.google.common.collect.Li1iLi
    public Collection values() {
        Collection<Object> collection = this.values;
        if (collection != null) {
            return collection;
        }
        Collection<Object> collectionCreateValues = createValues();
        this.values = collectionCreateValues;
        return collectionCreateValues;
    }

    @Override // com.google.common.collect.Li1iLi
    public boolean containsEntry(Object obj, Object obj2) {
        Collection collection = (Collection) asMap().get(obj);
        if (collection != null && collection.contains(obj2)) {
            return true;
        }
        return false;
    }

    public boolean containsValue(Object obj) {
        Iterator it = asMap().values().iterator();
        while (it.hasNext()) {
            if (((Collection) it.next()).contains(obj)) {
                return true;
            }
        }
        return false;
    }

    public boolean equals(Object obj) {
        return lIiILl1.IL1Iii(this, obj);
    }

    public int hashCode() {
        return asMap().hashCode();
    }

    @Override // com.google.common.collect.Li1iLi
    public boolean isEmpty() {
        if (size() == 0) {
            return true;
        }
        return false;
    }

    @Override // com.google.common.collect.Li1iLi
    public boolean remove(Object obj, Object obj2) {
        Collection collection = (Collection) asMap().get(obj);
        if (collection != null && collection.remove(obj2)) {
            return true;
        }
        return false;
    }

    public String toString() {
        return asMap().toString();
    }

    public Iterator<Object> valueIterator() {
        return I1LilL.m5844LLlI1(entries().iterator());
    }

    @Override // com.google.common.collect.Li1iLi
    public boolean putAll(Li1iLi li1iLi) {
        boolean zPut = false;
        for (Map.Entry<Object, Object> entry : li1iLi.entries()) {
            zPut |= put(entry.getKey(), entry.getValue());
        }
        return zPut;
    }
}
