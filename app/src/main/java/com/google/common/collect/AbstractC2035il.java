package com.google.common.collect;

import com.google.common.collect.LI1l;
import com.google.common.collect.il1L;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: com.google.common.collect.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class AbstractC2035il extends AbstractCollection implements il1L {
    private transient Set<Object> elementSet;
    private transient Set<il1L.IL1Iii> entrySet;

    /* JADX INFO: renamed from: com.google.common.collect.丨il$IL1Iii */
    public class IL1Iii extends LI1l.I1I {
        public IL1Iii() {
        }

        @Override // com.google.common.collect.LI1l.I1I
        public il1L Ilil() {
            return AbstractC2035il.this;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return AbstractC2035il.this.elementIterator();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.丨il$ILil */
    public class ILil extends LI1l.IL {
        public ILil() {
        }

        @Override // com.google.common.collect.LI1l.IL
        public il1L Ilil() {
            return AbstractC2035il.this;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return AbstractC2035il.this.entryIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return AbstractC2035il.this.distinctElements();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        add(obj, 1);
        return true;
    }

    public abstract int distinctElements();

    public abstract Iterator elementIterator();

    public abstract Iterator entryIterator();

    public abstract int remove(Object obj, int i);

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.il1L
    public final boolean remove(Object obj) {
        return remove(obj, 1) > 0;
    }

    public int setCount(Object obj, int i) {
        return LI1l.m6042Ll1(this, obj, i);
    }

    public int add(Object obj, int i) {
        throw new UnsupportedOperationException();
    }

    public Set<Object> createElementSet() {
        return new IL1Iii();
    }

    public Set<il1L.IL1Iii> createEntrySet() {
        return new ILil();
    }

    public Set elementSet() {
        Set<Object> set = this.elementSet;
        if (set != null) {
            return set;
        }
        Set<Object> setCreateElementSet = createElementSet();
        this.elementSet = setCreateElementSet;
        return setCreateElementSet;
    }

    public Set entrySet() {
        Set<il1L.IL1Iii> set = this.entrySet;
        if (set != null) {
            return set;
        }
        Set<il1L.IL1Iii> setCreateEntrySet = createEntrySet();
        this.entrySet = setCreateEntrySet;
        return setCreateEntrySet;
    }

    public boolean setCount(Object obj, int i, int i2) {
        return LI1l.m6045lIiI(this, obj, i, i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection<Object> collection) {
        return LI1l.I1I(this, collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.il1L
    public boolean contains(Object obj) {
        if (count(obj) > 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, com.google.common.collect.il1L
    public final boolean equals(Object obj) {
        return LI1l.m6046lLi1LL(this, obj);
    }

    @Override // java.util.Collection, com.google.common.collect.il1L
    public final int hashCode() {
        return entrySet().hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return entrySet().isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection<?> collection) {
        return LI1l.m6047il(this, collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection<?> collection) {
        return LI1l.ILL(this, collection);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return entrySet().toString();
    }
}
