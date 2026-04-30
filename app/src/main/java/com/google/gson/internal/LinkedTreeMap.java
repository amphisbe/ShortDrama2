package com.google.gson.internal;

import com.safedk.android.analytics.brandsafety.m;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class LinkedTreeMap<K, V> extends AbstractMap<K, V> implements Serializable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final Comparator<Comparable> NATURAL_ORDER = new IL1Iii();
    private final boolean allowNullValues;
    private final Comparator<? super K> comparator;
    private LinkedTreeMap<K, V>.ILil entrySet;
    final lLi1LL header;
    private LinkedTreeMap<K, V>.I1I keySet;
    int modCount;
    lLi1LL root;
    int size;

    public final class I1I extends AbstractSet {

        public class IL1Iii extends IL {
            public IL1Iii() {
                super();
            }

            @Override // java.util.Iterator
            public Object next() {
                return IL1Iii().f7667lliiI1;
            }
        }

        public I1I() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            LinkedTreeMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return LinkedTreeMap.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new IL1Iii();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return LinkedTreeMap.this.removeInternalByKey(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return LinkedTreeMap.this.size;
        }
    }

    public class ILil extends AbstractSet {

        public class IL1Iii extends IL {
            public IL1Iii() {
                super();
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
            public Map.Entry next() {
                return IL1Iii();
            }
        }

        public ILil() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            LinkedTreeMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && LinkedTreeMap.this.findByEntry((Map.Entry) obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new IL1Iii();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            lLi1LL lli1llFindByEntry;
            if (!(obj instanceof Map.Entry) || (lli1llFindByEntry = LinkedTreeMap.this.findByEntry((Map.Entry) obj)) == null) {
                return false;
            }
            LinkedTreeMap.this.removeInternal(lli1llFindByEntry, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return LinkedTreeMap.this.size;
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.LinkedTreeMap$I丨L, reason: invalid class name */
    public abstract class IL implements Iterator {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public int f7657L11;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public lLi1LL f7659ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public lLi1LL f7660 = null;

        public IL() {
            this.f7659ill = LinkedTreeMap.this.header.f7664LlIl;
            this.f7657L11 = LinkedTreeMap.this.modCount;
        }

        public final lLi1LL IL1Iii() {
            lLi1LL lli1ll = this.f7659ill;
            LinkedTreeMap linkedTreeMap = LinkedTreeMap.this;
            if (lli1ll == linkedTreeMap.header) {
                throw new NoSuchElementException();
            }
            if (linkedTreeMap.modCount != this.f7657L11) {
                throw new ConcurrentModificationException();
            }
            this.f7659ill = lli1ll.f7664LlIl;
            this.f7660 = lli1ll;
            return lli1ll;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f7659ill != LinkedTreeMap.this.header;
        }

        @Override // java.util.Iterator
        public final void remove() {
            lLi1LL lli1ll = this.f7660;
            if (lli1ll == null) {
                throw new IllegalStateException();
            }
            LinkedTreeMap.this.removeInternal(lli1ll, true);
            this.f7660 = null;
            this.f7657L11 = LinkedTreeMap.this.modCount;
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.LinkedTreeMap$l丨Li1LL, reason: invalid class name */
    public static final class lLi1LL implements Map.Entry {

        /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
        public int f7661I1L11L;

        /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
        public lLi1LL f7662IIiI;

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public lLi1LL f7663L11;

        /* JADX INFO: renamed from: LLL, reason: collision with root package name */
        public final boolean f27367LLL;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public lLi1LL f7664LlIl;

        /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
        public Object f7665iI1iI;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public lLi1LL f7666ill;

        /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
        public final Object f7667lliiI1;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public lLi1LL f7668;

        public lLi1LL(boolean z) {
            this.f7667lliiI1 = null;
            this.f27367LLL = z;
            this.f7662IIiI = this;
            this.f7664LlIl = this;
        }

        public lLi1LL IL1Iii() {
            lLi1LL lli1ll = this;
            for (lLi1LL lli1ll2 = this.f7668; lli1ll2 != null; lli1ll2 = lli1ll2.f7668) {
                lli1ll = lli1ll2;
            }
            return lli1ll;
        }

        public lLi1LL ILil() {
            lLi1LL lli1ll = this;
            for (lLi1LL lli1ll2 = this.f7663L11; lli1ll2 != null; lli1ll2 = lli1ll2.f7663L11) {
                lli1ll = lli1ll2;
            }
            return lli1ll;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object obj2 = this.f7667lliiI1;
                if (obj2 != null ? obj2.equals(entry.getKey()) : entry.getKey() == null) {
                    Object obj3 = this.f7665iI1iI;
                    if (obj3 == null) {
                        if (entry.getValue() == null) {
                            return true;
                        }
                    } else if (obj3.equals(entry.getValue())) {
                        return true;
                    }
                }
            }
            return false;
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.f7667lliiI1;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f7665iI1iI;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            Object obj = this.f7667lliiI1;
            int iHashCode = obj == null ? 0 : obj.hashCode();
            Object obj2 = this.f7665iI1iI;
            return iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            if (obj == null && !this.f27367LLL) {
                throw new NullPointerException("value == null");
            }
            Object obj2 = this.f7665iI1iI;
            this.f7665iI1iI = obj;
            return obj2;
        }

        public String toString() {
            return this.f7667lliiI1 + m.ae + this.f7665iI1iI;
        }

        public lLi1LL(boolean z, lLi1LL lli1ll, Object obj, lLi1LL lli1ll2, lLi1LL lli1ll3) {
            this.f7666ill = lli1ll;
            this.f7667lliiI1 = obj;
            this.f27367LLL = z;
            this.f7661I1L11L = 1;
            this.f7664LlIl = lli1ll2;
            this.f7662IIiI = lli1ll3;
            lli1ll3.f7664LlIl = this;
            lli1ll2.f7662IIiI = this;
        }
    }

    public LinkedTreeMap() {
        this(NATURAL_ORDER, true);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.root = null;
        this.size = 0;
        this.modCount++;
        lLi1LL lli1ll = this.header;
        lli1ll.f7662IIiI = lli1ll;
        lli1ll.f7664LlIl = lli1ll;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public lLi1LL findByObject(Object obj) {
        if (obj != 0) {
            try {
                return find(obj, false);
            } catch (ClassCastException unused) {
            }
        }
        return null;
    }

    public class IL1Iii implements Comparator {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    }

    public LinkedTreeMap(boolean z) {
        this(NATURAL_ORDER, z);
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("Deserialization is unsupported");
    }

    private void rebalance(lLi1LL lli1ll, boolean z) {
        while (lli1ll != null) {
            lLi1LL lli1ll2 = lli1ll.f7668;
            lLi1LL lli1ll3 = lli1ll.f7663L11;
            int i = lli1ll2 != null ? lli1ll2.f7661I1L11L : 0;
            int i2 = lli1ll3 != null ? lli1ll3.f7661I1L11L : 0;
            int i3 = i - i2;
            if (i3 == -2) {
                lLi1LL lli1ll4 = lli1ll3.f7668;
                lLi1LL lli1ll5 = lli1ll3.f7663L11;
                int i4 = (lli1ll4 != null ? lli1ll4.f7661I1L11L : 0) - (lli1ll5 != null ? lli1ll5.f7661I1L11L : 0);
                if (i4 == -1 || (i4 == 0 && !z)) {
                    rotateLeft(lli1ll);
                } else {
                    rotateRight(lli1ll3);
                    rotateLeft(lli1ll);
                }
                if (z) {
                    return;
                }
            } else if (i3 == 2) {
                lLi1LL lli1ll6 = lli1ll2.f7668;
                lLi1LL lli1ll7 = lli1ll2.f7663L11;
                int i5 = (lli1ll6 != null ? lli1ll6.f7661I1L11L : 0) - (lli1ll7 != null ? lli1ll7.f7661I1L11L : 0);
                if (i5 == 1 || (i5 == 0 && !z)) {
                    rotateRight(lli1ll);
                } else {
                    rotateLeft(lli1ll2);
                    rotateRight(lli1ll);
                }
                if (z) {
                    return;
                }
            } else if (i3 == 0) {
                lli1ll.f7661I1L11L = i + 1;
                if (z) {
                    return;
                }
            } else {
                lli1ll.f7661I1L11L = Math.max(i, i2) + 1;
                if (!z) {
                    return;
                }
            }
            lli1ll = lli1ll.f7666ill;
        }
    }

    private void replaceInParent(lLi1LL lli1ll, lLi1LL lli1ll2) {
        lLi1LL lli1ll3 = lli1ll.f7666ill;
        lli1ll.f7666ill = null;
        if (lli1ll2 != null) {
            lli1ll2.f7666ill = lli1ll3;
        }
        if (lli1ll3 == null) {
            this.root = lli1ll2;
        } else if (lli1ll3.f7668 == lli1ll) {
            lli1ll3.f7668 = lli1ll2;
        } else {
            lli1ll3.f7663L11 = lli1ll2;
        }
    }

    private void rotateLeft(lLi1LL lli1ll) {
        lLi1LL lli1ll2 = lli1ll.f7668;
        lLi1LL lli1ll3 = lli1ll.f7663L11;
        lLi1LL lli1ll4 = lli1ll3.f7668;
        lLi1LL lli1ll5 = lli1ll3.f7663L11;
        lli1ll.f7663L11 = lli1ll4;
        if (lli1ll4 != null) {
            lli1ll4.f7666ill = lli1ll;
        }
        replaceInParent(lli1ll, lli1ll3);
        lli1ll3.f7668 = lli1ll;
        lli1ll.f7666ill = lli1ll3;
        int iMax = Math.max(lli1ll2 != null ? lli1ll2.f7661I1L11L : 0, lli1ll4 != null ? lli1ll4.f7661I1L11L : 0) + 1;
        lli1ll.f7661I1L11L = iMax;
        lli1ll3.f7661I1L11L = Math.max(iMax, lli1ll5 != null ? lli1ll5.f7661I1L11L : 0) + 1;
    }

    private void rotateRight(lLi1LL lli1ll) {
        lLi1LL lli1ll2 = lli1ll.f7668;
        lLi1LL lli1ll3 = lli1ll.f7663L11;
        lLi1LL lli1ll4 = lli1ll2.f7668;
        lLi1LL lli1ll5 = lli1ll2.f7663L11;
        lli1ll.f7668 = lli1ll5;
        if (lli1ll5 != null) {
            lli1ll5.f7666ill = lli1ll;
        }
        replaceInParent(lli1ll, lli1ll2);
        lli1ll2.f7663L11 = lli1ll;
        lli1ll.f7666ill = lli1ll2;
        int iMax = Math.max(lli1ll3 != null ? lli1ll3.f7661I1L11L : 0, lli1ll5 != null ? lli1ll5.f7661I1L11L : 0) + 1;
        lli1ll.f7661I1L11L = iMax;
        lli1ll2.f7661I1L11L = Math.max(iMax, lli1ll4 != null ? lli1ll4.f7661I1L11L : 0) + 1;
    }

    private Object writeReplace() throws ObjectStreamException {
        return new LinkedHashMap(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        LinkedTreeMap<K, V>.ILil iLil = this.entrySet;
        if (iLil != null) {
            return iLil;
        }
        LinkedTreeMap<K, V>.ILil iLil2 = new ILil();
        this.entrySet = iLil2;
        return iLil2;
    }

    public lLi1LL find(K k, boolean z) {
        int iCompareTo;
        lLi1LL lli1ll;
        Comparator<? super K> comparator = this.comparator;
        lLi1LL lli1ll2 = this.root;
        if (lli1ll2 != null) {
            Comparable comparable = comparator == NATURAL_ORDER ? (Comparable) k : null;
            while (true) {
                iCompareTo = comparable != null ? comparable.compareTo(lli1ll2.f7667lliiI1) : comparator.compare(k, (Object) lli1ll2.f7667lliiI1);
                if (iCompareTo == 0) {
                    return lli1ll2;
                }
                lLi1LL lli1ll3 = iCompareTo < 0 ? lli1ll2.f7668 : lli1ll2.f7663L11;
                if (lli1ll3 == null) {
                    break;
                }
                lli1ll2 = lli1ll3;
            }
        } else {
            iCompareTo = 0;
        }
        lLi1LL lli1ll4 = lli1ll2;
        if (!z) {
            return null;
        }
        lLi1LL lli1ll5 = this.header;
        if (lli1ll4 != null) {
            lli1ll = new lLi1LL(this.allowNullValues, lli1ll4, k, lli1ll5, lli1ll5.f7662IIiI);
            if (iCompareTo < 0) {
                lli1ll4.f7668 = lli1ll;
            } else {
                lli1ll4.f7663L11 = lli1ll;
            }
            rebalance(lli1ll4, true);
        } else {
            if (comparator == NATURAL_ORDER && !(k instanceof Comparable)) {
                throw new ClassCastException(k.getClass().getName() + " is not Comparable");
            }
            lli1ll = new lLi1LL(this.allowNullValues, lli1ll4, k, lli1ll5, lli1ll5.f7662IIiI);
            this.root = lli1ll;
        }
        this.size++;
        this.modCount++;
        return lli1ll;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        LinkedTreeMap<K, V>.I1I i1i = this.keySet;
        if (i1i != null) {
            return i1i;
        }
        LinkedTreeMap<K, V>.I1I i1i2 = new I1I();
        this.keySet = i1i2;
        return i1i2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k, V v) {
        if (k == null) {
            throw new NullPointerException("key == null");
        }
        if (v == null && !this.allowNullValues) {
            throw new NullPointerException("value == null");
        }
        lLi1LL lli1llFind = find(k, true);
        V v2 = (V) lli1llFind.f7665iI1iI;
        lli1llFind.f7665iI1iI = v;
        return v2;
    }

    public void removeInternal(lLi1LL lli1ll, boolean z) {
        int i;
        if (z) {
            lLi1LL lli1ll2 = lli1ll.f7662IIiI;
            lli1ll2.f7664LlIl = lli1ll.f7664LlIl;
            lli1ll.f7664LlIl.f7662IIiI = lli1ll2;
        }
        lLi1LL lli1ll3 = lli1ll.f7668;
        lLi1LL lli1ll4 = lli1ll.f7663L11;
        lLi1LL lli1ll5 = lli1ll.f7666ill;
        int i2 = 0;
        if (lli1ll3 == null || lli1ll4 == null) {
            if (lli1ll3 != null) {
                replaceInParent(lli1ll, lli1ll3);
                lli1ll.f7668 = null;
            } else if (lli1ll4 != null) {
                replaceInParent(lli1ll, lli1ll4);
                lli1ll.f7663L11 = null;
            } else {
                replaceInParent(lli1ll, null);
            }
            rebalance(lli1ll5, false);
            this.size--;
            this.modCount++;
            return;
        }
        lLi1LL lli1llILil = lli1ll3.f7661I1L11L > lli1ll4.f7661I1L11L ? lli1ll3.ILil() : lli1ll4.IL1Iii();
        removeInternal(lli1llILil, false);
        lLi1LL lli1ll6 = lli1ll.f7668;
        if (lli1ll6 != null) {
            i = lli1ll6.f7661I1L11L;
            lli1llILil.f7668 = lli1ll6;
            lli1ll6.f7666ill = lli1llILil;
            lli1ll.f7668 = null;
        } else {
            i = 0;
        }
        lLi1LL lli1ll7 = lli1ll.f7663L11;
        if (lli1ll7 != null) {
            i2 = lli1ll7.f7661I1L11L;
            lli1llILil.f7663L11 = lli1ll7;
            lli1ll7.f7666ill = lli1llILil;
            lli1ll.f7663L11 = null;
        }
        lli1llILil.f7661I1L11L = Math.max(i, i2) + 1;
        replaceInParent(lli1ll, lli1llILil);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.size;
    }

    public LinkedTreeMap(Comparator<? super K> comparator, boolean z) {
        this.size = 0;
        this.modCount = 0;
        this.comparator = comparator == null ? NATURAL_ORDER : comparator;
        this.allowNullValues = z;
        this.header = new lLi1LL(z);
    }

    private boolean equal(Object obj, Object obj2) {
        return Objects.equals(obj, obj2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        if (findByObject(obj) != null) {
            return true;
        }
        return false;
    }

    public lLi1LL findByEntry(Map.Entry<?, ?> entry) {
        lLi1LL lli1llFindByObject = findByObject(entry.getKey());
        if (lli1llFindByObject != null && equal(lli1llFindByObject.f7665iI1iI, entry.getValue())) {
            return lli1llFindByObject;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        lLi1LL lli1llFindByObject = findByObject(obj);
        if (lli1llFindByObject != null) {
            return (V) lli1llFindByObject.f7665iI1iI;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        lLi1LL lli1llRemoveInternalByKey = removeInternalByKey(obj);
        if (lli1llRemoveInternalByKey != null) {
            return (V) lli1llRemoveInternalByKey.f7665iI1iI;
        }
        return null;
    }

    public lLi1LL removeInternalByKey(Object obj) {
        lLi1LL lli1llFindByObject = findByObject(obj);
        if (lli1llFindByObject != null) {
            removeInternal(lli1llFindByObject, true);
        }
        return lli1llFindByObject;
    }
}
