package com.google.common.collect;

import com.google.common.collect.ImmutableCollection;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import p016IiL.lIiI;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public final class HashBiMap<K, V> extends AbstractMap<K, V> implements I11li1, Serializable {
    private static final int ABSENT = -1;
    private static final int ENDPOINT = -2;
    private transient Set<Map.Entry<K, V>> entrySet;
    private transient int firstInInsertionOrder;
    private transient int[] hashTableKToV;
    private transient int[] hashTableVToK;
    private transient I11li1 inverse;
    private transient Set<K> keySet;
    transient K[] keys;
    private transient int lastInInsertionOrder;
    transient int modCount;
    private transient int[] nextInBucketKToV;
    private transient int[] nextInBucketVToK;
    private transient int[] nextInInsertionOrder;
    private transient int[] prevInInsertionOrder;
    transient int size;
    private transient Set<V> valueSet;
    transient V[] values;

    public final class I1I extends L11I {
        public I1I() {
            super(HashBiMap.this);
        }

        @Override // com.google.common.collect.HashBiMap.L11I
        /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public Map.Entry IL1Iii(int i) {
            return new IL1Iii(i);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Object value = entry.getValue();
                int iFindEntryByKey = HashBiMap.this.findEntryByKey(key);
                if (iFindEntryByKey != -1 && lIiI.IL1Iii(value, HashBiMap.this.values[iFindEntryByKey])) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            int iM6187IL = AbstractC2016l11.m6187IL(key);
            int iFindEntryByKey = HashBiMap.this.findEntryByKey(key, iM6187IL);
            if (iFindEntryByKey == -1 || !lIiI.IL1Iii(value, HashBiMap.this.values[iFindEntryByKey])) {
                return false;
            }
            HashBiMap.this.removeEntryKeyHashKnown(iFindEntryByKey, iM6187IL);
            return true;
        }
    }

    public final class IL1Iii extends AbstractC1998IiL {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Object f6488ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public int f6489;

        public IL1Iii(int i) {
            this.f6488ill = AbstractC2033L1l.IL1Iii(HashBiMap.this.keys[i]);
            this.f6489 = i;
        }

        public void Ilil() {
            int i = this.f6489;
            if (i != -1) {
                HashBiMap hashBiMap = HashBiMap.this;
                if (i <= hashBiMap.size && lIiI.IL1Iii(hashBiMap.keys[i], this.f6488ill)) {
                    return;
                }
            }
            this.f6489 = HashBiMap.this.findEntryByKey(this.f6488ill);
        }

        @Override // com.google.common.collect.AbstractC1998IiL, java.util.Map.Entry
        public Object getKey() {
            return this.f6488ill;
        }

        @Override // com.google.common.collect.AbstractC1998IiL, java.util.Map.Entry
        public Object getValue() {
            Ilil();
            int i = this.f6489;
            if (i == -1) {
                return AbstractC2033L1l.ILil();
            }
            return AbstractC2033L1l.IL1Iii(HashBiMap.this.values[i]);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.AbstractC1998IiL, java.util.Map.Entry
        public Object setValue(Object obj) {
            Ilil();
            int i = this.f6489;
            if (i == -1) {
                HashBiMap.this.put(this.f6488ill, obj);
                return AbstractC2033L1l.ILil();
            }
            Object objIL1Iii = AbstractC2033L1l.IL1Iii(HashBiMap.this.values[i]);
            if (!lIiI.IL1Iii(objIL1Iii, obj)) {
                HashBiMap.this.replaceValueInEntry(this.f6489, obj, false);
                return objIL1Iii;
            }
            return obj;
        }
    }

    public static final class ILil extends AbstractC1998IiL {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public int f6490L11;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final HashBiMap f6491ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final Object f6492;

        private void Ilil() {
            int i = this.f6490L11;
            if (i != -1) {
                HashBiMap hashBiMap = this.f6491ill;
                if (i <= hashBiMap.size && lIiI.IL1Iii(this.f6492, hashBiMap.values[i])) {
                    return;
                }
            }
            this.f6490L11 = this.f6491ill.findEntryByValue(this.f6492);
        }

        @Override // com.google.common.collect.AbstractC1998IiL, java.util.Map.Entry
        public Object getKey() {
            return this.f6492;
        }

        public ILil(HashBiMap hashBiMap, int i) {
            this.f6491ill = hashBiMap;
            this.f6492 = AbstractC2033L1l.IL1Iii(hashBiMap.values[i]);
            this.f6490L11 = i;
        }

        @Override // com.google.common.collect.AbstractC1998IiL, java.util.Map.Entry
        public Object getValue() {
            Ilil();
            int i = this.f6490L11;
            if (i == -1) {
                return AbstractC2033L1l.ILil();
            }
            return AbstractC2033L1l.IL1Iii(this.f6491ill.keys[i]);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.AbstractC1998IiL, java.util.Map.Entry
        public Object setValue(Object obj) {
            Ilil();
            int i = this.f6490L11;
            if (i == -1) {
                this.f6491ill.putInverse(this.f6492, obj, false);
                return AbstractC2033L1l.ILil();
            }
            Object objIL1Iii = AbstractC2033L1l.IL1Iii(this.f6491ill.keys[i]);
            if (!lIiI.IL1Iii(objIL1Iii, obj)) {
                this.f6491ill.replaceKeyInEntry(this.f6490L11, obj, false);
                return objIL1Iii;
            }
            return obj;
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.HashBiMap$I丨L, reason: invalid class name */
    public static class IL extends AbstractMap implements I11li1, Serializable {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final HashBiMap f6493ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public transient Set f6494;

        @Override // java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public Set values() {
            return this.f6493ill.keySet();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            this.f6493ill.clear();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return this.f6493ill.containsValue(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsValue(Object obj) {
            return this.f6493ill.containsKey(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set entrySet() {
            Set set = this.f6494;
            if (set != null) {
                return set;
            }
            lLi1LL lli1ll = new lLi1LL(this.f6493ill);
            this.f6494 = lli1ll;
            return lli1ll;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object get(Object obj) {
            return this.f6493ill.getInverse(obj);
        }

        @Override // com.google.common.collect.I11li1
        public I11li1 inverse() {
            return this.f6493ill;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set keySet() {
            return this.f6493ill.values();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object put(Object obj, Object obj2) {
            return this.f6493ill.putInverse(obj, obj2, false);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object remove(Object obj) {
            return this.f6493ill.removeInverse(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.f6493ill.size;
        }

        public IL(HashBiMap hashBiMap) {
            this.f6493ill = hashBiMap;
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            this.f6493ill.inverse = this;
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.HashBiMap$I丨iL, reason: invalid class name */
    public final class IiL extends L11I {
        public IiL() {
            super(HashBiMap.this);
        }

        @Override // com.google.common.collect.HashBiMap.L11I
        public Object IL1Iii(int i) {
            return AbstractC2033L1l.IL1Iii(HashBiMap.this.values[i]);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return HashBiMap.this.containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            int iM6187IL = AbstractC2016l11.m6187IL(obj);
            int iFindEntryByValue = HashBiMap.this.findEntryByValue(obj, iM6187IL);
            if (iFindEntryByValue != -1) {
                HashBiMap.this.removeEntryValueHashKnown(iFindEntryByValue, iM6187IL);
                return true;
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.HashBiMap$L丨1丨1丨I, reason: invalid class name */
    public static abstract class L11I extends AbstractSet {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final HashBiMap f6496ill;

        /* JADX INFO: renamed from: com.google.common.collect.HashBiMap$L丨1丨1丨I$IL1Iii */
        public class IL1Iii implements Iterator {

            /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
            public int f6498L11;

            /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
            public int f6499LlIl;

            /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
            public int f6500ill;

            /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
            public int f6501 = -1;

            public IL1Iii() {
                this.f6500ill = L11I.this.f6496ill.firstInInsertionOrder;
                HashBiMap hashBiMap = L11I.this.f6496ill;
                this.f6498L11 = hashBiMap.modCount;
                this.f6499LlIl = hashBiMap.size;
            }

            public final void IL1Iii() {
                if (L11I.this.f6496ill.modCount != this.f6498L11) {
                    throw new ConcurrentModificationException();
                }
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                IL1Iii();
                if (this.f6500ill != -2 && this.f6499LlIl > 0) {
                    return true;
                }
                return false;
            }

            @Override // java.util.Iterator
            public Object next() {
                if (hasNext()) {
                    Object objIL1Iii = L11I.this.IL1Iii(this.f6500ill);
                    this.f6501 = this.f6500ill;
                    this.f6500ill = L11I.this.f6496ill.nextInInsertionOrder[this.f6500ill];
                    this.f6499LlIl--;
                    return objIL1Iii;
                }
                throw new NoSuchElementException();
            }

            @Override // java.util.Iterator
            public void remove() {
                boolean z;
                IL1Iii();
                if (this.f6501 != -1) {
                    z = true;
                } else {
                    z = false;
                }
                AbstractC2034i.Ilil(z);
                L11I.this.f6496ill.removeEntry(this.f6501);
                int i = this.f6500ill;
                HashBiMap hashBiMap = L11I.this.f6496ill;
                if (i == hashBiMap.size) {
                    this.f6500ill = this.f6501;
                }
                this.f6501 = -1;
                this.f6498L11 = hashBiMap.modCount;
            }
        }

        public abstract Object IL1Iii(int i);

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.f6496ill.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new IL1Iii();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f6496ill.size;
        }

        public L11I(HashBiMap hashBiMap) {
            this.f6496ill = hashBiMap;
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.HashBiMap$iI丨LLL1, reason: invalid class name */
    public final class iILLL1 extends L11I {
        public iILLL1() {
            super(HashBiMap.this);
        }

        @Override // com.google.common.collect.HashBiMap.L11I
        public Object IL1Iii(int i) {
            return AbstractC2033L1l.IL1Iii(HashBiMap.this.keys[i]);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return HashBiMap.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            int iM6187IL = AbstractC2016l11.m6187IL(obj);
            int iFindEntryByKey = HashBiMap.this.findEntryByKey(obj, iM6187IL);
            if (iFindEntryByKey != -1) {
                HashBiMap.this.removeEntryKeyHashKnown(iFindEntryByKey, iM6187IL);
                return true;
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.HashBiMap$l丨Li1LL, reason: invalid class name */
    public static class lLi1LL extends L11I {
        @Override // com.google.common.collect.HashBiMap.L11I
        /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public Map.Entry IL1Iii(int i) {
            return new ILil(this.f6496ill, i);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Object value = entry.getValue();
                int iFindEntryByValue = this.f6496ill.findEntryByValue(key);
                if (iFindEntryByValue != -1 && lIiI.IL1Iii(this.f6496ill.keys[iFindEntryByValue], value)) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            int iM6187IL = AbstractC2016l11.m6187IL(key);
            int iFindEntryByValue = this.f6496ill.findEntryByValue(key, iM6187IL);
            if (iFindEntryByValue == -1 || !lIiI.IL1Iii(this.f6496ill.keys[iFindEntryByValue], value)) {
                return false;
            }
            this.f6496ill.removeEntryValueHashKnown(iFindEntryByValue, iM6187IL);
            return true;
        }

        public lLi1LL(HashBiMap hashBiMap) {
            super(hashBiMap);
        }
    }

    public static <K, V> HashBiMap<K, V> create() {
        return create(16);
    }

    private void deleteFromTableKToV(int i, int i2) {
        p016IiL.LlLI1.m409IL(i != -1);
        int iBucket = bucket(i2);
        int[] iArr = this.hashTableKToV;
        int i3 = iArr[iBucket];
        if (i3 == i) {
            int[] iArr2 = this.nextInBucketKToV;
            iArr[iBucket] = iArr2[i];
            iArr2[i] = -1;
            return;
        }
        int i4 = this.nextInBucketKToV[i3];
        while (true) {
            int i5 = i3;
            i3 = i4;
            if (i3 == -1) {
                throw new AssertionError("Expected to find entry with key " + this.keys[i]);
            }
            if (i3 == i) {
                int[] iArr3 = this.nextInBucketKToV;
                iArr3[i5] = iArr3[i];
                iArr3[i] = -1;
                return;
            }
            i4 = this.nextInBucketKToV[i3];
        }
    }

    private void deleteFromTableVToK(int i, int i2) {
        p016IiL.LlLI1.m409IL(i != -1);
        int iBucket = bucket(i2);
        int[] iArr = this.hashTableVToK;
        int i3 = iArr[iBucket];
        if (i3 == i) {
            int[] iArr2 = this.nextInBucketVToK;
            iArr[iBucket] = iArr2[i];
            iArr2[i] = -1;
            return;
        }
        int i4 = this.nextInBucketVToK[i3];
        while (true) {
            int i5 = i3;
            i3 = i4;
            if (i3 == -1) {
                throw new AssertionError("Expected to find entry with value " + this.values[i]);
            }
            if (i3 == i) {
                int[] iArr3 = this.nextInBucketVToK;
                iArr3[i5] = iArr3[i];
                iArr3[i] = -1;
                return;
            }
            i4 = this.nextInBucketVToK[i3];
        }
    }

    private static int[] expandAndFillWithAbsent(int[] iArr, int i) {
        int length = iArr.length;
        int[] iArrCopyOf = Arrays.copyOf(iArr, i);
        Arrays.fill(iArrCopyOf, length, i, -1);
        return iArrCopyOf;
    }

    private void insertIntoTableKToV(int i, int i2) {
        p016IiL.LlLI1.m409IL(i != -1);
        int iBucket = bucket(i2);
        int[] iArr = this.nextInBucketKToV;
        int[] iArr2 = this.hashTableKToV;
        iArr[i] = iArr2[iBucket];
        iArr2[iBucket] = i;
    }

    private void insertIntoTableVToK(int i, int i2) {
        p016IiL.LlLI1.m409IL(i != -1);
        int iBucket = bucket(i2);
        int[] iArr = this.nextInBucketVToK;
        int[] iArr2 = this.hashTableVToK;
        iArr[i] = iArr2[iBucket];
        iArr2[iBucket] = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void replaceKeyInEntry(int i, K k, boolean z) {
        int i2;
        p016IiL.LlLI1.m409IL(i != -1);
        int iM6187IL = AbstractC2016l11.m6187IL(k);
        int iFindEntryByKey = findEntryByKey(k, iM6187IL);
        int i3 = this.lastInInsertionOrder;
        if (iFindEntryByKey == -1) {
            i2 = -2;
        } else {
            if (!z) {
                throw new IllegalArgumentException("Key already present in map: " + k);
            }
            i3 = this.prevInInsertionOrder[iFindEntryByKey];
            i2 = this.nextInInsertionOrder[iFindEntryByKey];
            removeEntryKeyHashKnown(iFindEntryByKey, iM6187IL);
            if (i == this.size) {
                i = iFindEntryByKey;
            }
        }
        if (i3 == i) {
            i3 = this.prevInInsertionOrder[i];
        } else if (i3 == this.size) {
            i3 = iFindEntryByKey;
        }
        if (i2 == i) {
            iFindEntryByKey = this.nextInInsertionOrder[i];
        } else if (i2 != this.size) {
            iFindEntryByKey = i2;
        }
        setSucceeds(this.prevInInsertionOrder[i], this.nextInInsertionOrder[i]);
        deleteFromTableKToV(i, AbstractC2016l11.m6187IL(this.keys[i]));
        this.keys[i] = k;
        insertIntoTableKToV(i, AbstractC2016l11.m6187IL(k));
        setSucceeds(i3, i);
        setSucceeds(i, iFindEntryByKey);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void replaceValueInEntry(int i, V v, boolean z) {
        p016IiL.LlLI1.m409IL(i != -1);
        int iM6187IL = AbstractC2016l11.m6187IL(v);
        int iFindEntryByValue = findEntryByValue(v, iM6187IL);
        if (iFindEntryByValue != -1) {
            if (!z) {
                throw new IllegalArgumentException("Value already present in map: " + v);
            }
            removeEntryValueHashKnown(iFindEntryByValue, iM6187IL);
            if (i == this.size) {
                i = iFindEntryByValue;
            }
        }
        deleteFromTableVToK(i, AbstractC2016l11.m6187IL(this.values[i]));
        this.values[i] = v;
        insertIntoTableVToK(i, iM6187IL);
    }

    private void setSucceeds(int i, int i2) {
        if (i == -2) {
            this.firstInInsertionOrder = i2;
        } else {
            this.nextInInsertionOrder[i] = i2;
        }
        if (i2 == -2) {
            this.lastInInsertionOrder = i;
        } else {
            this.prevInInsertionOrder[i2] = i;
        }
    }

    public int findEntryByKey(Object obj) {
        return findEntryByKey(obj, AbstractC2016l11.m6187IL(obj));
    }

    public int findEntryByValue(Object obj) {
        return findEntryByValue(obj, AbstractC2016l11.m6187IL(obj));
    }

    public V forcePut(K k, V v) {
        return put(k, v, true);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k, V v) {
        return put(k, v, false);
    }

    public void removeEntry(int i) {
        removeEntryKeyHashKnown(i, AbstractC2016l11.m6187IL(this.keys[i]));
    }

    private int bucket(int i) {
        return i & (this.hashTableKToV.length - 1);
    }

    public static <K, V> HashBiMap<K, V> create(int i) {
        return new HashBiMap<>(i);
    }

    private static int[] createFilledWithAbsent(int i) {
        int[] iArr = new int[i];
        Arrays.fill(iArr, -1);
        return iArr;
    }

    private void ensureCapacity(int i) {
        int[] iArr = this.nextInBucketKToV;
        if (iArr.length < i) {
            int iM5976lLi1LL = ImmutableCollection.ILil.m5976lLi1LL(iArr.length, i);
            this.keys = (K[]) Arrays.copyOf(this.keys, iM5976lLi1LL);
            this.values = (V[]) Arrays.copyOf(this.values, iM5976lLi1LL);
            this.nextInBucketKToV = expandAndFillWithAbsent(this.nextInBucketKToV, iM5976lLi1LL);
            this.nextInBucketVToK = expandAndFillWithAbsent(this.nextInBucketVToK, iM5976lLi1LL);
            this.prevInInsertionOrder = expandAndFillWithAbsent(this.prevInInsertionOrder, iM5976lLi1LL);
            this.nextInInsertionOrder = expandAndFillWithAbsent(this.nextInInsertionOrder, iM5976lLi1LL);
        }
        if (this.hashTableKToV.length < i) {
            int iIL1Iii = AbstractC2016l11.IL1Iii(i, 1.0d);
            this.hashTableKToV = createFilledWithAbsent(iIL1Iii);
            this.hashTableVToK = createFilledWithAbsent(iIL1Iii);
            for (int i2 = 0; i2 < this.size; i2++) {
                int iBucket = bucket(AbstractC2016l11.m6187IL(this.keys[i2]));
                int[] iArr2 = this.nextInBucketKToV;
                int[] iArr3 = this.hashTableKToV;
                iArr2[i2] = iArr3[iBucket];
                iArr3[iBucket] = i2;
                int iBucket2 = bucket(AbstractC2016l11.m6187IL(this.values[i2]));
                int[] iArr4 = this.nextInBucketVToK;
                int[] iArr5 = this.hashTableVToK;
                iArr4[i2] = iArr5[iBucket2];
                iArr5[iBucket2] = i2;
            }
        }
    }

    private void moveEntryToIndex(int i, int i2) {
        int i3;
        int i4;
        if (i == i2) {
            return;
        }
        int i5 = this.prevInInsertionOrder[i];
        int i6 = this.nextInInsertionOrder[i];
        setSucceeds(i5, i2);
        setSucceeds(i2, i6);
        K[] kArr = this.keys;
        K k = kArr[i];
        V[] vArr = this.values;
        V v = vArr[i];
        kArr[i2] = k;
        vArr[i2] = v;
        int iBucket = bucket(AbstractC2016l11.m6187IL(k));
        int[] iArr = this.hashTableKToV;
        int i7 = iArr[iBucket];
        if (i7 == i) {
            iArr[iBucket] = i2;
        } else {
            int i8 = this.nextInBucketKToV[i7];
            while (true) {
                i3 = i7;
                i7 = i8;
                if (i7 == i) {
                    break;
                } else {
                    i8 = this.nextInBucketKToV[i7];
                }
            }
            this.nextInBucketKToV[i3] = i2;
        }
        int[] iArr2 = this.nextInBucketKToV;
        iArr2[i2] = iArr2[i];
        iArr2[i] = -1;
        int iBucket2 = bucket(AbstractC2016l11.m6187IL(v));
        int[] iArr3 = this.hashTableVToK;
        int i9 = iArr3[iBucket2];
        if (i9 == i) {
            iArr3[iBucket2] = i2;
        } else {
            int i10 = this.nextInBucketVToK[i9];
            while (true) {
                i4 = i9;
                i9 = i10;
                if (i9 == i) {
                    break;
                } else {
                    i10 = this.nextInBucketVToK[i9];
                }
            }
            this.nextInBucketVToK[i4] = i2;
        }
        int[] iArr4 = this.nextInBucketVToK;
        iArr4[i2] = iArr4[i];
        iArr4[i] = -1;
    }

    private void removeEntry(int i, int i2, int i3) {
        p016IiL.LlLI1.m409IL(i != -1);
        deleteFromTableKToV(i, i2);
        deleteFromTableVToK(i, i3);
        setSucceeds(this.prevInInsertionOrder[i], this.nextInInsertionOrder[i]);
        moveEntryToIndex(this.size - 1, i);
        K[] kArr = this.keys;
        int i4 = this.size;
        kArr[i4 - 1] = null;
        this.values[i4 - 1] = null;
        this.size = i4 - 1;
        this.modCount++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        Arrays.fill(this.keys, 0, this.size, (Object) null);
        Arrays.fill(this.values, 0, this.size, (Object) null);
        Arrays.fill(this.hashTableKToV, -1);
        Arrays.fill(this.hashTableVToK, -1);
        Arrays.fill(this.nextInBucketKToV, 0, this.size, -1);
        Arrays.fill(this.nextInBucketVToK, 0, this.size, -1);
        Arrays.fill(this.prevInInsertionOrder, 0, this.size, -1);
        Arrays.fill(this.nextInInsertionOrder, 0, this.size, -1);
        this.size = 0;
        this.firstInInsertionOrder = -2;
        this.lastInInsertionOrder = -2;
        this.modCount++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.entrySet;
        if (set != null) {
            return set;
        }
        I1I i1i = new I1I();
        this.entrySet = i1i;
        return i1i;
    }

    public int findEntryByKey(Object obj, int i) {
        return findEntry(obj, i, this.hashTableKToV, this.nextInBucketKToV, this.keys);
    }

    public int findEntryByValue(Object obj, int i) {
        return findEntry(obj, i, this.hashTableVToK, this.nextInBucketVToK, this.values);
    }

    public void init(int i) {
        AbstractC2034i.ILil(i, "expectedSize");
        int iIL1Iii = AbstractC2016l11.IL1Iii(i, 1.0d);
        this.size = 0;
        this.keys = (K[]) new Object[i];
        this.values = (V[]) new Object[i];
        this.hashTableKToV = createFilledWithAbsent(iIL1Iii);
        this.hashTableVToK = createFilledWithAbsent(iIL1Iii);
        this.nextInBucketKToV = createFilledWithAbsent(i);
        this.nextInBucketVToK = createFilledWithAbsent(i);
        this.firstInInsertionOrder = -2;
        this.lastInInsertionOrder = -2;
        this.prevInInsertionOrder = createFilledWithAbsent(i);
        this.nextInInsertionOrder = createFilledWithAbsent(i);
    }

    @Override // com.google.common.collect.I11li1
    public I11li1 inverse() {
        I11li1 i11li1 = this.inverse;
        if (i11li1 != null) {
            return i11li1;
        }
        IL il2 = new IL(this);
        this.inverse = il2;
        return il2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.keySet;
        if (set != null) {
            return set;
        }
        iILLL1 iilll1 = new iILLL1();
        this.keySet = iilll1;
        return iilll1;
    }

    public V put(K k, V v, boolean z) {
        int iM6187IL = AbstractC2016l11.m6187IL(k);
        int iFindEntryByKey = findEntryByKey(k, iM6187IL);
        if (iFindEntryByKey != -1) {
            V v2 = this.values[iFindEntryByKey];
            if (lIiI.IL1Iii(v2, v)) {
                return v;
            }
            replaceValueInEntry(iFindEntryByKey, v, z);
            return v2;
        }
        int iM6187IL2 = AbstractC2016l11.m6187IL(v);
        int iFindEntryByValue = findEntryByValue(v, iM6187IL2);
        if (!z) {
            p016IiL.LlLI1.m411Ll1(iFindEntryByValue == -1, "Value already present: %s", v);
        } else if (iFindEntryByValue != -1) {
            removeEntryValueHashKnown(iFindEntryByValue, iM6187IL2);
        }
        ensureCapacity(this.size + 1);
        K[] kArr = this.keys;
        int i = this.size;
        kArr[i] = k;
        this.values[i] = v;
        insertIntoTableKToV(i, iM6187IL);
        insertIntoTableVToK(this.size, iM6187IL2);
        setSucceeds(this.lastInInsertionOrder, this.size);
        setSucceeds(this.size, -2);
        this.size++;
        this.modCount++;
        return null;
    }

    public void removeEntryKeyHashKnown(int i, int i2) {
        removeEntry(i, i2, AbstractC2016l11.m6187IL(this.values[i]));
    }

    public void removeEntryValueHashKnown(int i, int i2) {
        removeEntry(i, AbstractC2016l11.m6187IL(this.keys[i]), i2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.size;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<V> values() {
        Set<V> set = this.valueSet;
        if (set != null) {
            return set;
        }
        IiL iiL = new IiL();
        this.valueSet = iiL;
        return iiL;
    }

    private HashBiMap(int i) {
        init(i);
    }

    public static <K, V> HashBiMap<K, V> create(Map<? extends K, ? extends V> map) {
        HashBiMap<K, V> hashBiMapCreate = create(map.size());
        hashBiMapCreate.putAll(map);
        return hashBiMapCreate;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int iM6244IiL = ll1l.m6244IiL(objectInputStream);
        init(16);
        ll1l.I1I(this, objectInputStream, iM6244IiL);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        ll1l.m6245L11I(this, objectOutputStream);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        if (findEntryByKey(obj) != -1) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        if (findEntryByValue(obj) != -1) {
            return true;
        }
        return false;
    }

    public int findEntry(Object obj, int i, int[] iArr, int[] iArr2, Object[] objArr) {
        int i2 = iArr[bucket(i)];
        while (i2 != -1) {
            if (lIiI.IL1Iii(objArr[i2], obj)) {
                return i2;
            }
            i2 = iArr2[i2];
        }
        return -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        int iFindEntryByKey = findEntryByKey(obj);
        if (iFindEntryByKey == -1) {
            return null;
        }
        return this.values[iFindEntryByKey];
    }

    public K getInverse(Object obj) {
        int iFindEntryByValue = findEntryByValue(obj);
        if (iFindEntryByValue == -1) {
            return null;
        }
        return this.keys[iFindEntryByValue];
    }

    public K putInverse(V v, K k, boolean z) {
        boolean z2;
        int i;
        int iM6187IL = AbstractC2016l11.m6187IL(v);
        int iFindEntryByValue = findEntryByValue(v, iM6187IL);
        if (iFindEntryByValue != -1) {
            K k2 = this.keys[iFindEntryByValue];
            if (lIiI.IL1Iii(k2, k)) {
                return k;
            }
            replaceKeyInEntry(iFindEntryByValue, k, z);
            return k2;
        }
        int i2 = this.lastInInsertionOrder;
        int iM6187IL2 = AbstractC2016l11.m6187IL(k);
        int iFindEntryByKey = findEntryByKey(k, iM6187IL2);
        if (z) {
            if (iFindEntryByKey != -1) {
                i2 = this.prevInInsertionOrder[iFindEntryByKey];
                removeEntryKeyHashKnown(iFindEntryByKey, iM6187IL2);
            }
        } else {
            if (iFindEntryByKey == -1) {
                z2 = true;
            } else {
                z2 = false;
            }
            p016IiL.LlLI1.m411Ll1(z2, "Key already present: %s", k);
        }
        ensureCapacity(this.size + 1);
        K[] kArr = this.keys;
        int i3 = this.size;
        kArr[i3] = k;
        this.values[i3] = v;
        insertIntoTableKToV(i3, iM6187IL2);
        insertIntoTableVToK(this.size, iM6187IL);
        if (i2 == -2) {
            i = this.firstInInsertionOrder;
        } else {
            i = this.nextInInsertionOrder[i2];
        }
        setSucceeds(i2, this.size);
        setSucceeds(this.size, i);
        this.size++;
        this.modCount++;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        int iM6187IL = AbstractC2016l11.m6187IL(obj);
        int iFindEntryByKey = findEntryByKey(obj, iM6187IL);
        if (iFindEntryByKey == -1) {
            return null;
        }
        V v = this.values[iFindEntryByKey];
        removeEntryKeyHashKnown(iFindEntryByKey, iM6187IL);
        return v;
    }

    public K removeInverse(Object obj) {
        int iM6187IL = AbstractC2016l11.m6187IL(obj);
        int iFindEntryByValue = findEntryByValue(obj, iM6187IL);
        if (iFindEntryByValue == -1) {
            return null;
        }
        K k = this.keys[iFindEntryByValue];
        removeEntryValueHashKnown(iFindEntryByValue, iM6187IL);
        return k;
    }
}
