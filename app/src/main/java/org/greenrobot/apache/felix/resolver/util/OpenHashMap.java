package org.greenrobot.apache.felix.resolver.util;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class OpenHashMap<K, V> implements Serializable, Cloneable, SortedMap<K, V> {
    private static final long serialVersionUID = 0;
    protected transient boolean containsNullKey;
    protected V defRetValue;
    protected transient SortedSet<Map.Entry<K, V>> entries;
    protected final float f;
    protected transient Iterable<Map.Entry<K, V>> fast;
    protected transient int first;
    protected transient Object[] key;
    protected transient SortedSet<K> keys;
    protected transient int last;
    protected transient long[] link;
    protected transient int mask;
    protected transient int maxFill;
    protected transient int n;
    protected int size;
    protected transient Object[] value;
    protected transient Collection<V> values;

    public static abstract class I1I extends AbstractCollection {
        @Override // java.util.AbstractCollection, java.util.Collection
        public Object[] toArray() {
            Object[] objArr = new Object[size()];
            OpenHashMap.unwrap(iterator(), objArr);
            return objArr;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean add(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            StringBuilder sb = new StringBuilder();
            Iterator it = iterator();
            int size = size();
            sb.append("{");
            boolean z = true;
            while (true) {
                int i = size - 1;
                if (size == 0) {
                    sb.append("}");
                    return sb.toString();
                }
                if (z) {
                    z = false;
                } else {
                    sb.append(", ");
                }
                Object next = it.next();
                if (this == next) {
                    sb.append("(this collection)");
                } else {
                    sb.append(String.valueOf(next));
                }
                size = i;
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean addAll(Collection collection) {
            Iterator it = collection.iterator();
            int size = collection.size();
            boolean z = false;
            while (true) {
                int i = size - 1;
                if (size == 0) {
                    return z;
                }
                if (add(it.next())) {
                    z = true;
                }
                size = i;
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean containsAll(Collection collection) {
            int size = collection.size();
            Iterator it = collection.iterator();
            while (true) {
                int i = size - 1;
                if (size == 0) {
                    return true;
                }
                if (!contains(it.next())) {
                    return false;
                }
                size = i;
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            if (size() == 0) {
                return true;
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection collection) {
            int size = collection.size();
            Iterator it = collection.iterator();
            boolean z = false;
            while (true) {
                int i = size - 1;
                if (size == 0) {
                    return z;
                }
                if (remove(it.next())) {
                    z = true;
                }
                size = i;
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection collection) {
            int size = size();
            Iterator it = iterator();
            boolean z = false;
            while (true) {
                int i = size - 1;
                if (size == 0) {
                    return z;
                }
                if (!collection.contains(it.next())) {
                    it.remove();
                    z = true;
                }
                size = i;
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public Object[] toArray(Object[] objArr) {
            if (objArr.length < size()) {
                objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), size());
            }
            OpenHashMap.unwrap(iterator(), objArr);
            return objArr;
        }
    }

    public class IL1Iii implements Iterable {
        public IL1Iii() {
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return new iILLL1();
        }
    }

    public final class ILL extends IL implements SortedSet {
        public ILL() {
        }

        @Override // java.util.SortedSet
        public Comparator comparator() {
            return null;
        }

        public /* synthetic */ ILL(OpenHashMap openHashMap, ILL ill) {
            this();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* JADX INFO: renamed from: I1I, reason: merged with bridge method [inline-methods] */
        public lLi1LL iterator() {
            return new lLi1LL();
        }

        @Override // java.util.SortedSet
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public Map.Entry first() {
            OpenHashMap openHashMap = OpenHashMap.this;
            if (openHashMap.size != 0) {
                return new C3727il(openHashMap.first);
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.SortedSet
        /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public SortedSet headSet(Map.Entry entry) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.SortedSet
        /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
        public SortedSet subSet(Map.Entry entry, Map.Entry entry2) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.SortedSet
        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Map.Entry last() {
            OpenHashMap openHashMap = OpenHashMap.this;
            if (openHashMap.size != 0) {
                return new C3727il(openHashMap.last);
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            OpenHashMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Object obj2;
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            if (key == null) {
                OpenHashMap openHashMap = OpenHashMap.this;
                if (!openHashMap.containsNullKey) {
                    return false;
                }
                Object obj3 = openHashMap.value[openHashMap.n];
                if (obj3 == null) {
                    if (entry.getValue() != null) {
                        return false;
                    }
                } else if (!obj3.equals(entry.getValue())) {
                    return false;
                }
                return true;
            }
            Object[] objArr = OpenHashMap.this.key;
            int iMix = OpenHashMap.mix(key.hashCode()) & OpenHashMap.this.mask;
            Object obj4 = objArr[iMix];
            if (obj4 == null) {
                return false;
            }
            if (key.equals(obj4)) {
                Object obj5 = OpenHashMap.this.value[iMix];
                Object value = entry.getValue();
                return obj5 == null ? value == null : obj5.equals(value);
            }
            do {
                iMix = (iMix + 1) & OpenHashMap.this.mask;
                obj2 = objArr[iMix];
                if (obj2 == null) {
                    return false;
                }
            } while (!key.equals(obj2));
            Object obj6 = OpenHashMap.this.value[iMix];
            Object value2 = entry.getValue();
            return obj6 == null ? value2 == null : obj6.equals(value2);
        }

        @Override // java.util.SortedSet
        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public SortedSet tailSet(Map.Entry entry) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (key == null) {
                OpenHashMap openHashMap = OpenHashMap.this;
                if (!openHashMap.containsNullKey) {
                    return false;
                }
                Object obj2 = openHashMap.value[openHashMap.n];
                if (obj2 == null) {
                    if (value != null) {
                        return false;
                    }
                } else if (!obj2.equals(value)) {
                    return false;
                }
                OpenHashMap.this.removeNullEntry();
                return true;
            }
            Object[] objArr = OpenHashMap.this.key;
            int iMix = OpenHashMap.mix(key.hashCode()) & OpenHashMap.this.mask;
            Object obj3 = objArr[iMix];
            if (obj3 == null) {
                return false;
            }
            if (obj3.equals(key)) {
                Object obj4 = OpenHashMap.this.value[iMix];
                if (obj4 == null) {
                    if (value != null) {
                        return false;
                    }
                } else if (!obj4.equals(value)) {
                    return false;
                }
                OpenHashMap.this.removeEntry(iMix);
                return true;
            }
            while (true) {
                iMix = (iMix + 1) & OpenHashMap.this.mask;
                Object obj5 = objArr[iMix];
                if (obj5 == null) {
                    return false;
                }
                if (obj5.equals(key)) {
                    Object obj6 = OpenHashMap.this.value[iMix];
                    if (obj6 == null) {
                        if (value == null) {
                            break;
                        }
                    } else if (obj6.equals(value)) {
                        break;
                    }
                }
            }
            OpenHashMap.this.removeEntry(iMix);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return OpenHashMap.this.size;
        }
    }

    public class ILil extends I1I {
        public ILil() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            OpenHashMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return OpenHashMap.this.containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return new lIiI();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return OpenHashMap.this.size;
        }
    }

    /* JADX INFO: renamed from: org.greenrobot.apache.felix.resolver.util.OpenHashMap$I丨iL, reason: invalid class name */
    public final class IiL extends Ll1 implements Iterator {
        public IiL() {
            super(OpenHashMap.this, null);
        }

        @Override // java.util.Iterator
        public Object next() {
            return OpenHashMap.this.key[ILil()];
        }
    }

    /* JADX INFO: renamed from: org.greenrobot.apache.felix.resolver.util.OpenHashMap$Ll丨1, reason: invalid class name */
    public class Ll1 {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public int f18123L11;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public int f18124LlIl;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public int f18125ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public int f18126;

        public Ll1() {
            this.f18125ill = -1;
            this.f18126 = -1;
            this.f18123L11 = -1;
            this.f18124LlIl = -1;
            this.f18126 = OpenHashMap.this.first;
            this.f18124LlIl = 0;
        }

        public final void IL1Iii() {
            if (this.f18124LlIl < 0) {
                if (this.f18125ill == -1) {
                    this.f18124LlIl = 0;
                    return;
                }
                if (this.f18126 == -1) {
                    this.f18124LlIl = OpenHashMap.this.size;
                    return;
                }
                int i = OpenHashMap.this.first;
                this.f18124LlIl = 1;
                while (i != this.f18125ill) {
                    i = (int) OpenHashMap.this.link[i];
                    this.f18124LlIl++;
                }
            }
        }

        public boolean hasNext() {
            return this.f18126 != -1;
        }

        public int ILil() {
            if (hasNext()) {
                int i = this.f18126;
                this.f18123L11 = i;
                this.f18126 = (int) OpenHashMap.this.link[i];
                this.f18125ill = i;
                int i2 = this.f18124LlIl;
                if (i2 >= 0) {
                    this.f18124LlIl = i2 + 1;
                }
                return i;
            }
            throw new NoSuchElementException();
        }

        public void remove() {
            Object obj;
            OpenHashMap openHashMap;
            IL1Iii();
            int i = this.f18123L11;
            if (i != -1) {
                if (i == this.f18125ill) {
                    this.f18124LlIl--;
                    this.f18125ill = (int) (OpenHashMap.this.link[i] >>> 32);
                } else {
                    this.f18126 = (int) OpenHashMap.this.link[i];
                }
                OpenHashMap openHashMap2 = OpenHashMap.this;
                openHashMap2.size--;
                int i2 = this.f18125ill;
                if (i2 == -1) {
                    openHashMap2.first = this.f18126;
                } else {
                    long[] jArr = openHashMap2.link;
                    long j = jArr[i2];
                    jArr[i2] = j ^ (((((long) this.f18126) & 4294967295L) ^ j) & 4294967295L);
                }
                int i3 = this.f18126;
                if (i3 == -1) {
                    openHashMap2.last = i2;
                } else {
                    long[] jArr2 = openHashMap2.link;
                    long j2 = jArr2[i3];
                    jArr2[i3] = ((((4294967295L & ((long) i2)) << 32) ^ j2) & (-4294967296L)) ^ j2;
                }
                this.f18123L11 = -1;
                int i4 = openHashMap2.n;
                if (i == i4) {
                    openHashMap2.containsNullKey = false;
                    openHashMap2.value[i4] = null;
                    return;
                }
                Object[] objArr = openHashMap2.key;
                while (true) {
                    int i5 = (i + 1) & OpenHashMap.this.mask;
                    while (true) {
                        obj = objArr[i5];
                        if (obj != null) {
                            int iMix = OpenHashMap.mix(obj.hashCode());
                            openHashMap = OpenHashMap.this;
                            int i6 = openHashMap.mask;
                            int i7 = iMix & i6;
                            if (i <= i5) {
                                if (i >= i7 || i7 > i5) {
                                    break;
                                } else {
                                    i5 = (i5 + 1) & i6;
                                }
                            } else if (i >= i7 && i7 > i5) {
                                break;
                            } else {
                                i5 = (i5 + 1) & i6;
                            }
                        } else {
                            objArr[i] = null;
                            OpenHashMap.this.value[i] = null;
                            return;
                        }
                    }
                    objArr[i] = obj;
                    Object[] objArr2 = openHashMap.value;
                    objArr2[i] = objArr2[i5];
                    if (this.f18126 == i5) {
                        this.f18126 = i;
                    }
                    if (this.f18125ill == i5) {
                        this.f18125ill = i;
                    }
                    openHashMap.fixPointers(i5, i);
                    i = i5;
                }
            } else {
                throw new IllegalStateException();
            }
        }

        public /* synthetic */ Ll1(OpenHashMap openHashMap, Ll1 ll1) {
            this();
        }

        public /* synthetic */ Ll1(OpenHashMap openHashMap, Ll1 ll1, Ll1 ll12) {
            this();
        }
    }

    /* JADX INFO: renamed from: org.greenrobot.apache.felix.resolver.util.OpenHashMap$L丨1丨1丨I, reason: invalid class name */
    public final class L11I extends IL implements SortedSet {
        public L11I() {
        }

        @Override // java.util.SortedSet
        public Comparator comparator() {
            return null;
        }

        public /* synthetic */ L11I(OpenHashMap openHashMap, L11I l11i) {
            this();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            OpenHashMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return OpenHashMap.this.containsKey(obj);
        }

        @Override // java.util.SortedSet
        public Object first() {
            OpenHashMap openHashMap = OpenHashMap.this;
            if (openHashMap.size != 0) {
                return openHashMap.key[openHashMap.first];
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.SortedSet
        public final SortedSet headSet(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new IiL();
        }

        @Override // java.util.SortedSet
        public Object last() {
            OpenHashMap openHashMap = OpenHashMap.this;
            if (openHashMap.size != 0) {
                return openHashMap.key[openHashMap.last];
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            OpenHashMap openHashMap = OpenHashMap.this;
            int i = openHashMap.size;
            openHashMap.remove(obj);
            return OpenHashMap.this.size != i;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return OpenHashMap.this.size;
        }

        @Override // java.util.SortedSet
        public final SortedSet subSet(Object obj, Object obj2) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.SortedSet
        public final SortedSet tailSet(Object obj) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: org.greenrobot.apache.felix.resolver.util.OpenHashMap$iI丨LLL1, reason: invalid class name */
    public class iILLL1 extends Ll1 implements Iterator {

        /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
        public final C3727il f18128lliiI1;

        public iILLL1() {
            super(OpenHashMap.this, null);
            this.f18128lliiI1 = new C3727il();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: I1I, reason: merged with bridge method [inline-methods] */
        public C3727il next() {
            this.f18128lliiI1.f18131ill = ILil();
            return this.f18128lliiI1;
        }
    }

    /* JADX INFO: renamed from: org.greenrobot.apache.felix.resolver.util.OpenHashMap$lIi丨I, reason: invalid class name */
    public final class lIiI extends Ll1 implements Iterator {
        public lIiI() {
            super(OpenHashMap.this, null);
        }

        @Override // java.util.Iterator
        public Object next() {
            return OpenHashMap.this.value[ILil()];
        }
    }

    /* JADX INFO: renamed from: org.greenrobot.apache.felix.resolver.util.OpenHashMap$l丨Li1LL, reason: invalid class name */
    public class lLi1LL extends Ll1 implements Iterator {

        /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
        public C3727il f18130lliiI1;

        public lLi1LL() {
            super(OpenHashMap.this, null);
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: I1I, reason: merged with bridge method [inline-methods] */
        public C3727il next() {
            C3727il c3727il = new C3727il(ILil());
            this.f18130lliiI1 = c3727il;
            return c3727il;
        }

        @Override // org.greenrobot.apache.felix.resolver.util.OpenHashMap.Ll1, java.util.Iterator
        public void remove() {
            super.remove();
            this.f18130lliiI1.f18131ill = -1;
        }
    }

    /* JADX INFO: renamed from: org.greenrobot.apache.felix.resolver.util.OpenHashMap$丨il, reason: invalid class name and case insensitive filesystem */
    public final class C3727il implements Map.Entry {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public int f18131ill;

        public C3727il(int i) {
            this.f18131ill = i;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = OpenHashMap.this.key[this.f18131ill];
            if (obj2 == null) {
                if (entry.getKey() != null) {
                    return false;
                }
            } else if (!obj2.equals(entry.getKey())) {
                return false;
            }
            Object obj3 = OpenHashMap.this.value[this.f18131ill];
            return obj3 == null ? entry.getValue() == null : obj3.equals(entry.getValue());
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return OpenHashMap.this.key[this.f18131ill];
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return OpenHashMap.this.value[this.f18131ill];
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            Object obj = OpenHashMap.this.key[this.f18131ill];
            int iHashCode = obj == null ? 0 : obj.hashCode();
            Object obj2 = OpenHashMap.this.value[this.f18131ill];
            return iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            Object[] objArr = OpenHashMap.this.value;
            int i = this.f18131ill;
            Object obj2 = objArr[i];
            objArr[i] = obj;
            return obj2;
        }

        public String toString() {
            return OpenHashMap.this.key[this.f18131ill] + "=>" + OpenHashMap.this.value[this.f18131ill];
        }

        public C3727il() {
        }
    }

    public OpenHashMap(int i, float f) {
        this.first = -1;
        this.last = -1;
        if (f <= 0.0f || f > 1.0f) {
            throw new IllegalArgumentException("Load factor must be greater than 0 and smaller than or equal to 1");
        }
        if (i < 0) {
            throw new IllegalArgumentException("The expected number of elements must be nonnegative");
        }
        this.f = f;
        int iArraySize = arraySize(i, f);
        this.n = iArraySize;
        this.mask = iArraySize - 1;
        this.maxFill = maxFill(iArraySize, f);
        int i2 = this.n;
        this.key = new Object[i2 + 1];
        this.value = new Object[i2 + 1];
        this.link = new long[i2 + 1];
    }

    private static int arraySize(int i, float f) {
        long jMax = Math.max(2L, nextPowerOfTwo((long) Math.ceil(i / f)));
        if (jMax <= FileUtils.ONE_GB) {
            return (int) jMax;
        }
        throw new IllegalArgumentException("Too large (" + i + " expected elements with load factor " + f + ")");
    }

    private int insert(K k, V v) {
        int i;
        Object obj;
        if (k != null) {
            Object[] objArr = this.key;
            int iMix = mix(k.hashCode()) & this.mask;
            Object obj2 = objArr[iMix];
            if (obj2 != null) {
                if (obj2.equals(k)) {
                    return iMix;
                }
                do {
                    iMix = (iMix + 1) & this.mask;
                    obj = objArr[iMix];
                    if (obj == null) {
                    }
                } while (!obj.equals(k));
                return iMix;
            }
            objArr[iMix] = k;
            i = iMix;
        } else {
            if (this.containsNullKey) {
                return this.n;
            }
            this.containsNullKey = true;
            i = this.n;
        }
        this.value[i] = v;
        int i2 = this.size;
        if (i2 == 0) {
            this.last = i;
            this.first = i;
            this.link[i] = -1;
        } else {
            long[] jArr = this.link;
            int i3 = this.last;
            long j = jArr[i3];
            jArr[i3] = j ^ (((((long) i) & 4294967295L) ^ j) & 4294967295L);
            jArr[i] = ((((long) i3) & 4294967295L) << 32) | 4294967295L;
            this.last = i;
        }
        this.size = i2 + 1;
        if (i2 < this.maxFill) {
            return -1;
        }
        rehash(arraySize(i2 + 2, this.f));
        return -1;
    }

    private static int maxFill(int i, float f) {
        return Math.min((int) Math.ceil(i * f), i - 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int mix(int i) {
        int i2 = i * (-1640531527);
        return i2 ^ (i2 >>> 16);
    }

    private static int nextPowerOfTwo(int i) {
        if (i == 0) {
            return 1;
        }
        int i2 = i - 1;
        int i3 = i2 | (i2 >> 1);
        int i4 = i3 | (i3 >> 2);
        int i5 = i4 | (i4 >> 4);
        int i6 = i5 | (i5 >> 8);
        return (i6 | (i6 >> 16)) + 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public V removeNullEntry() {
        int i;
        this.containsNullKey = false;
        Object[] objArr = this.value;
        int i2 = this.n;
        V v = (V) objArr[i2];
        objArr[i2] = null;
        this.size--;
        fixPointers(i2);
        if (this.size < this.maxFill / 4 && (i = this.n) > 16) {
            rehash(i / 2);
        }
        return v;
    }

    private void tryCapacity(long j) {
        int iMin = (int) Math.min(FileUtils.ONE_GB, Math.max(2L, nextPowerOfTwo((long) Math.ceil(j / this.f))));
        if (iMin > this.n) {
            rehash(iMin);
        }
    }

    private static <K> int unwrap(Iterator<? extends K> it, K[] kArr, int i, int i2) {
        int i3;
        if (i2 < 0) {
            throw new IllegalArgumentException("The maximum number of elements (" + i2 + ") is negative");
        }
        if (i < 0 || i + i2 > kArr.length) {
            throw new IllegalArgumentException();
        }
        int i4 = i2;
        while (true) {
            i3 = i4 - 1;
            if (i4 == 0 || !it.hasNext()) {
                break;
            }
            kArr[i] = it.next();
            i++;
            i4 = i3;
        }
        return (i2 - i3) - 1;
    }

    @Override // java.util.SortedMap
    public Comparator<? super K> comparator() {
        return null;
    }

    public void defaultReturnValue(V v) {
        this.defRetValue = v;
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        Map map;
        int size;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map) || size() != (size = (map = (Map) obj).size())) {
            return false;
        }
        Iterator<Map.Entry<K, V>> it = fast().iterator();
        while (true) {
            int i = size - 1;
            if (size <= 0) {
                return true;
            }
            Map.Entry<K, V> next = it.next();
            K key = next.getKey();
            V value = next.getValue();
            Object obj2 = map.get(key);
            if (value == null) {
                if (obj2 != null) {
                    return false;
                }
            } else if (!value.equals(obj2)) {
                return false;
            }
            size = i;
        }
    }

    public void fixPointers(int i) {
        if (this.size == 0) {
            this.last = -1;
            this.first = -1;
            return;
        }
        if (this.first == i) {
            long[] jArr = this.link;
            int i2 = (int) jArr[i];
            this.first = i2;
            if (i2 >= 0) {
                jArr[i2] = (-4294967296L) | jArr[i2];
                return;
            }
            return;
        }
        if (this.last == i) {
            long[] jArr2 = this.link;
            int i3 = (int) (jArr2[i] >>> 32);
            this.last = i3;
            if (i3 >= 0) {
                jArr2[i3] = jArr2[i3] | 4294967295L;
                return;
            }
            return;
        }
        long[] jArr3 = this.link;
        long j = jArr3[i];
        int i4 = (int) (j >>> 32);
        int i5 = (int) j;
        long j2 = jArr3[i4];
        jArr3[i4] = (4294967295L & ((j & 4294967295L) ^ j2)) ^ j2;
        long j3 = jArr3[i5];
        jArr3[i5] = ((-4294967296L) & ((j & (-4294967296L)) ^ j3)) ^ j3;
    }

    public V getOrCompute(K k) {
        int i;
        Object obj;
        if (k != null) {
            Object[] objArr = this.key;
            int iMix = mix(k.hashCode()) & this.mask;
            Object obj2 = objArr[iMix];
            if (obj2 != null) {
                if (obj2.equals(k)) {
                    return (V) this.value[iMix];
                }
                do {
                    iMix = (iMix + 1) & this.mask;
                    obj = objArr[iMix];
                    if (obj == null) {
                    }
                } while (!obj.equals(k));
                return (V) this.value[iMix];
            }
            i = iMix;
            objArr[i] = k;
        } else {
            if (this.containsNullKey) {
                return (V) this.value[this.n];
            }
            this.containsNullKey = true;
            i = this.n;
        }
        Object[] objArr2 = this.value;
        V vCompute = compute(k);
        objArr2[i] = vCompute;
        int i2 = this.size;
        if (i2 == 0) {
            this.last = i;
            this.first = i;
            this.link[i] = -1;
        } else {
            long[] jArr = this.link;
            int i3 = this.last;
            long j = jArr[i3];
            jArr[i3] = j ^ (((((long) i) & 4294967295L) ^ j) & 4294967295L);
            jArr[i] = ((((long) i3) & 4294967295L) << 32) | 4294967295L;
            this.last = i;
        }
        this.size = i2 + 1;
        if (i2 >= this.maxFill) {
            rehash(arraySize(i2 + 2, this.f));
        }
        return vCompute;
    }

    public boolean trim() {
        int iArraySize = arraySize(this.size, this.f);
        if (iArraySize >= this.n) {
            return true;
        }
        try {
            rehash(iArraySize);
            return true;
        } catch (OutOfMemoryError unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: org.greenrobot.apache.felix.resolver.util.OpenHashMap$I丨L, reason: invalid class name */
    public static abstract class IL extends I1I implements Cloneable {
        @Override // java.util.Collection
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Set)) {
                return false;
            }
            Set set = (Set) obj;
            return set.size() == size() && containsAll(set);
        }

        @Override // java.util.Collection
        public int hashCode() {
            int iHashCode;
            int size = size();
            Iterator it = iterator();
            int i = 0;
            while (true) {
                int i2 = size - 1;
                if (size == 0) {
                    return i;
                }
                Object next = it.next();
                if (next == null) {
                    iHashCode = 0;
                } else {
                    iHashCode = next.hashCode();
                }
                i += iHashCode;
                size = i2;
            }
        }
    }

    private void ensureCapacity(int i) {
        int iArraySize = arraySize(i, this.f);
        if (iArraySize > this.n) {
            rehash(iArraySize);
        }
    }

    private static long nextPowerOfTwo(long j) {
        if (j == 0) {
            return 1L;
        }
        long j2 = j - 1;
        long j3 = j2 | (j2 >> 1);
        long j4 = j3 | (j3 >> 2);
        long j5 = j4 | (j4 >> 4);
        long j6 = j5 | (j5 >> 8);
        long j7 = j6 | (j6 >> 16);
        return (j7 | (j7 >> 32)) + 1;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        int i;
        objectInputStream.defaultReadObject();
        int iArraySize = arraySize(this.size, this.f);
        this.n = iArraySize;
        this.maxFill = maxFill(iArraySize, this.f);
        int i2 = this.n;
        this.mask = i2 - 1;
        Object[] objArr = new Object[i2 + 1];
        this.key = objArr;
        Object[] objArr2 = new Object[i2 + 1];
        this.value = objArr2;
        boolean z = true;
        long[] jArr = new long[i2 + 1];
        this.link = jArr;
        int i3 = -1;
        this.last = -1;
        this.first = -1;
        int i4 = this.size;
        int i5 = -1;
        while (true) {
            int i6 = i4 - 1;
            if (i4 == 0) {
                break;
            }
            Object object = objectInputStream.readObject();
            Object object2 = objectInputStream.readObject();
            if (object == null) {
                i = this.n;
                this.containsNullKey = z;
            } else {
                int iMix = mix(object.hashCode()) & this.mask;
                while (objArr[iMix] != null) {
                    iMix = (iMix + 1) & this.mask;
                    i3 = -1;
                }
                objArr[iMix] = object;
                i = iMix;
            }
            objArr2[i] = object2;
            if (this.first != i3) {
                long j = jArr[i5];
                jArr[i5] = (((((long) i) & 4294967295L) ^ j) & 4294967295L) ^ j;
                long j2 = jArr[i];
                jArr[i] = j2 ^ ((((4294967295L & ((long) i5)) << 32) ^ j2) & (-4294967296L));
            } else {
                this.first = i;
                jArr[i] = jArr[i] | (-4294967296L);
            }
            i5 = i;
            i4 = i6;
            z = true;
            i3 = -1;
        }
        this.last = i5;
        if (i5 != i3) {
            jArr[i5] = jArr[i5] | 4294967295L;
        }
    }

    private int realSize() {
        return this.containsNullKey ? this.size - 1 : this.size;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public V removeEntry(int i) {
        int i2;
        Object[] objArr = this.value;
        V v = (V) objArr[i];
        objArr[i] = null;
        this.size--;
        fixPointers(i);
        shiftKeys(i);
        if (this.size < this.maxFill / 4 && (i2 = this.n) > 16) {
            rehash(i2 / 2);
        }
        return v;
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        Object[] objArr = this.key;
        Object[] objArr2 = this.value;
        Ll1 ll1 = null;
        Ll1 ll12 = new Ll1(this, ll1, ll1);
        objectOutputStream.defaultWriteObject();
        int i = this.size;
        while (true) {
            int i2 = i - 1;
            if (i == 0) {
                return;
            }
            int iILil = ll12.ILil();
            objectOutputStream.writeObject(objArr[iILil]);
            objectOutputStream.writeObject(objArr2[iILil]);
            i = i2;
        }
    }

    @Override // java.util.Map
    public void clear() {
        if (this.size != 0) {
            this.size = 0;
            this.containsNullKey = false;
            Arrays.fill(this.key, (Object) null);
            Arrays.fill(this.value, (Object) null);
            this.last = -1;
            this.first = -1;
        }
    }

    public OpenHashMap<K, V> clone() {
        try {
            OpenHashMap<K, V> openHashMap = (OpenHashMap) super.clone();
            openHashMap.fast = null;
            openHashMap.keys = null;
            openHashMap.values = null;
            openHashMap.entries = null;
            openHashMap.containsNullKey = this.containsNullKey;
            openHashMap.key = (Object[]) this.key.clone();
            openHashMap.value = (Object[]) this.value.clone();
            openHashMap.link = (long[]) this.link.clone();
            return openHashMap;
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    public V compute(K k) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        Object obj2;
        if (obj == null) {
            return this.containsNullKey;
        }
        Object[] objArr = this.key;
        int iMix = mix(obj.hashCode()) & this.mask;
        Object obj3 = objArr[iMix];
        if (obj3 == null) {
            return false;
        }
        if (obj.equals(obj3)) {
            return true;
        }
        do {
            iMix = (iMix + 1) & this.mask;
            obj2 = objArr[iMix];
            if (obj2 == null) {
                return false;
            }
        } while (!obj.equals(obj2));
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0036, code lost:
    
        return true;
     */
    @Override // java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean containsValue(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object[] r0 = r5.value
            java.lang.Object[] r1 = r5.key
            boolean r2 = r5.containsNullKey
            r3 = 1
            if (r2 == 0) goto L11
            int r2 = r5.n
            r2 = r0[r2]
            if (r2 != 0) goto L11
            if (r6 == 0) goto L1b
        L11:
            int r2 = r5.n
            r2 = r0[r2]
            boolean r2 = r2.equals(r6)
            if (r2 == 0) goto L1c
        L1b:
            return r3
        L1c:
            int r2 = r5.n
        L1e:
            int r4 = r2 + (-1)
            if (r2 != 0) goto L24
            r6 = 0
            return r6
        L24:
            r2 = r1[r4]
            if (r2 == 0) goto L2e
            r2 = r0[r4]
            if (r2 != 0) goto L2e
            if (r6 == 0) goto L36
        L2e:
            r2 = r0[r4]
            boolean r2 = r2.equals(r6)
            if (r2 == 0) goto L37
        L36:
            return r3
        L37:
            r2 = r4
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.apache.felix.resolver.util.OpenHashMap.containsValue(java.lang.Object):boolean");
    }

    public V defaultReturnValue() {
        return this.defRetValue;
    }

    @Override // java.util.SortedMap, java.util.Map
    public SortedSet<Map.Entry<K, V>> entrySet() {
        if (this.entries == null) {
            this.entries = new ILL(this, null);
        }
        return this.entries;
    }

    public Iterable<Map.Entry<K, V>> fast() {
        if (this.fast == null) {
            this.fast = new IL1Iii();
        }
        return this.fast;
    }

    @Override // java.util.SortedMap
    public K firstKey() {
        if (this.size != 0) {
            return (K) this.key[this.first];
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Map
    public V get(Object obj) {
        Object obj2;
        if (obj == null) {
            return this.containsNullKey ? (V) this.value[this.n] : this.defRetValue;
        }
        Object[] objArr = this.key;
        int iMix = mix(obj.hashCode()) & this.mask;
        Object obj3 = objArr[iMix];
        if (obj3 == null) {
            return this.defRetValue;
        }
        if (obj.equals(obj3)) {
            return (V) this.value[iMix];
        }
        do {
            iMix = (iMix + 1) & this.mask;
            obj2 = objArr[iMix];
            if (obj2 == null) {
                return this.defRetValue;
            }
        } while (!obj.equals(obj2));
        return (V) this.value[iMix];
    }

    @Override // java.util.SortedMap
    public SortedMap<K, V> headMap(K k) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.size == 0;
    }

    @Override // java.util.SortedMap, java.util.Map
    public SortedSet<K> keySet() {
        if (this.keys == null) {
            this.keys = new L11I(this, null);
        }
        return this.keys;
    }

    @Override // java.util.SortedMap
    public K lastKey() {
        if (this.size != 0) {
            return (K) this.key[this.last];
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        if (this.f <= 0.5d) {
            ensureCapacity(map.size());
        } else {
            tryCapacity(size() + map.size());
        }
        int size = map.size();
        if (map instanceof OpenHashMap) {
            Iterator<Map.Entry<K, V>> it = ((OpenHashMap) map).fast().iterator();
            while (true) {
                int i = size - 1;
                if (size == 0) {
                    return;
                }
                Map.Entry<K, V> next = it.next();
                put(next.getKey(), next.getValue());
                size = i;
            }
        } else {
            Iterator<Map.Entry<? extends K, ? extends V>> it2 = map.entrySet().iterator();
            while (true) {
                int i2 = size - 1;
                if (size == 0) {
                    return;
                }
                Map.Entry<? extends K, ? extends V> next2 = it2.next();
                put(next2.getKey(), next2.getValue());
                size = i2;
            }
        }
    }

    public void rehash(int i) {
        int iMix;
        Object[] objArr;
        int i2 = i;
        Object[] objArr2 = this.key;
        Object[] objArr3 = this.value;
        int i3 = i2 - 1;
        int i4 = i2 + 1;
        Object[] objArr4 = new Object[i4];
        Object[] objArr5 = new Object[i4];
        int i5 = this.first;
        long[] jArr = this.link;
        long[] jArr2 = new long[i4];
        this.first = -1;
        int i6 = this.size;
        int i7 = -1;
        int i8 = -1;
        while (true) {
            int i9 = i6 - 1;
            if (i6 == 0) {
                break;
            }
            Object obj = objArr2[i5];
            if (obj == null) {
                iMix = i2;
            } else {
                iMix = mix(obj.hashCode()) & i3;
                while (objArr4[iMix] != null) {
                    iMix = (iMix + 1) & i3;
                }
                objArr4[iMix] = objArr2[i5];
            }
            objArr5[iMix] = objArr3[i5];
            if (i8 != -1) {
                long j = jArr2[i7];
                objArr = objArr2;
                jArr2[i7] = j ^ ((j ^ (((long) iMix) & 4294967295L)) & 4294967295L);
                long j2 = jArr2[iMix];
                jArr2[iMix] = j2 ^ ((((((long) i7) & 4294967295L) << 32) ^ j2) & (-4294967296L));
            } else {
                objArr = objArr2;
                this.first = iMix;
                jArr2[iMix] = -1;
            }
            i8 = i5;
            i7 = iMix;
            i6 = i9;
            objArr2 = objArr;
            i5 = (int) jArr[i5];
            i2 = i;
        }
        this.link = jArr2;
        this.last = i7;
        if (i7 != -1) {
            jArr2[i7] = jArr2[i7] | 4294967295L;
        }
        this.n = i2;
        this.mask = i3;
        this.maxFill = maxFill(i2, this.f);
        this.key = objArr4;
        this.value = objArr5;
    }

    @Override // java.util.Map
    public V remove(Object obj) {
        Object obj2;
        if (obj == null) {
            return this.containsNullKey ? removeNullEntry() : this.defRetValue;
        }
        Object[] objArr = this.key;
        int iMix = mix(obj.hashCode()) & this.mask;
        Object obj3 = objArr[iMix];
        if (obj3 == null) {
            return this.defRetValue;
        }
        if (obj.equals(obj3)) {
            return removeEntry(iMix);
        }
        do {
            iMix = (iMix + 1) & this.mask;
            obj2 = objArr[iMix];
            if (obj2 == null) {
                return this.defRetValue;
            }
        } while (!obj.equals(obj2));
        return removeEntry(iMix);
    }

    public V removeFirst() {
        int i;
        int i2 = this.size;
        if (i2 == 0) {
            throw new NoSuchElementException();
        }
        int i3 = this.first;
        long[] jArr = this.link;
        int i4 = (int) jArr[i3];
        this.first = i4;
        if (i4 >= 0) {
            jArr[i4] = jArr[i4] | (-4294967296L);
        }
        this.size = i2 - 1;
        Object[] objArr = this.value;
        V v = (V) objArr[i3];
        int i5 = this.n;
        if (i3 == i5) {
            this.containsNullKey = false;
            objArr[i5] = null;
        } else {
            shiftKeys(i3);
        }
        if (this.size < this.maxFill / 4 && (i = this.n) > 16) {
            rehash(i / 2);
        }
        return v;
    }

    public V removeLast() {
        int i;
        int i2 = this.size;
        if (i2 == 0) {
            throw new NoSuchElementException();
        }
        int i3 = this.last;
        long[] jArr = this.link;
        int i4 = (int) (jArr[i3] >>> 32);
        this.last = i4;
        if (i4 >= 0) {
            jArr[i4] = jArr[i4] | 4294967295L;
        }
        this.size = i2 - 1;
        Object[] objArr = this.value;
        V v = (V) objArr[i3];
        int i5 = this.n;
        if (i3 == i5) {
            this.containsNullKey = false;
            objArr[i5] = null;
        } else {
            shiftKeys(i3);
        }
        if (this.size < this.maxFill / 4 && (i = this.n) > 16) {
            rehash(i / 2);
        }
        return v;
    }

    public final void shiftKeys(int i) {
        Object obj;
        Object[] objArr = this.key;
        while (true) {
            int i2 = (i + 1) & this.mask;
            while (true) {
                obj = objArr[i2];
                if (obj == null) {
                    objArr[i] = null;
                    this.value[i] = null;
                    return;
                }
                int iMix = mix(obj.hashCode());
                int i3 = this.mask;
                int i4 = iMix & i3;
                if (i <= i2) {
                    if (i >= i4 || i4 > i2) {
                        break;
                    } else {
                        i2 = (i2 + 1) & i3;
                    }
                } else if (i < i4 || i4 <= i2) {
                    i2 = (i2 + 1) & i3;
                }
            }
            objArr[i] = obj;
            Object[] objArr2 = this.value;
            objArr2[i] = objArr2[i2];
            fixPointers(i2, i);
            i = i2;
        }
    }

    @Override // java.util.Map
    public int size() {
        return this.size;
    }

    @Override // java.util.SortedMap
    public SortedMap<K, V> subMap(K k, K k2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.SortedMap
    public SortedMap<K, V> tailMap(K k) {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        Iterator<Map.Entry<K, V>> it = fast().iterator();
        int size = size();
        sb.append("{");
        boolean z = true;
        while (true) {
            int i = size - 1;
            if (size == 0) {
                sb.append("}");
                return sb.toString();
            }
            if (z) {
                z = false;
            } else {
                sb.append(", ");
            }
            Map.Entry<K, V> next = it.next();
            if (this == next.getKey()) {
                sb.append("(this map)");
            } else {
                sb.append(String.valueOf(next.getKey()));
            }
            sb.append("=>");
            if (this == next.getValue()) {
                sb.append("(this map)");
            } else {
                sb.append(String.valueOf(next.getValue()));
            }
            size = i;
        }
    }

    @Override // java.util.SortedMap, java.util.Map
    public Collection<V> values() {
        if (this.values == null) {
            this.values = new ILil();
        }
        return this.values;
    }

    @Override // java.util.Map
    public int hashCode() {
        Object obj;
        int iHashCode;
        int iRealSize = realSize();
        int iHashCode2 = 0;
        int i = 0;
        int i2 = 0;
        int iHashCode3 = 0;
        while (true) {
            int i3 = iRealSize - 1;
            if (iRealSize == 0) {
                break;
            }
            while (true) {
                obj = this.key[i];
                if (obj != null) {
                    break;
                }
                i++;
            }
            if (this != obj) {
                iHashCode3 = obj.hashCode();
            }
            Object obj2 = this.value[i];
            if (this != obj2) {
                if (obj2 == null) {
                    iHashCode = 0;
                } else {
                    iHashCode = obj2.hashCode();
                }
                iHashCode3 = iHashCode ^ iHashCode3;
            }
            i2 += iHashCode3;
            i++;
            iRealSize = i3;
        }
        if (this.containsNullKey) {
            Object obj3 = this.value[this.n];
            if (obj3 != null) {
                iHashCode2 = obj3.hashCode();
            }
            return i2 + iHashCode2;
        }
        return i2;
    }

    @Override // java.util.Map
    public V put(K k, V v) {
        int iInsert = insert(k, v);
        if (iInsert < 0) {
            return this.defRetValue;
        }
        Object[] objArr = this.value;
        V v2 = (V) objArr[iInsert];
        objArr[iInsert] = v;
        return v2;
    }

    public boolean trim(int i) {
        int iNextPowerOfTwo = nextPowerOfTwo((int) Math.ceil(i / this.f));
        if (i <= iNextPowerOfTwo) {
            return true;
        }
        try {
            rehash(iNextPowerOfTwo);
            return true;
        } catch (OutOfMemoryError unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <K> int unwrap(Iterator<? extends K> it, K[] kArr) {
        return unwrap(it, kArr, 0, kArr.length);
    }

    public void fixPointers(int i, int i2) {
        if (this.size == 1) {
            this.last = i2;
            this.first = i2;
            this.link[i2] = -1;
            return;
        }
        if (this.first == i) {
            this.first = i2;
            long[] jArr = this.link;
            long j = jArr[i];
            int i3 = (int) j;
            jArr[i3] = ((-4294967296L) & (((4294967295L & ((long) i2)) << 32) ^ jArr[(int) j])) ^ jArr[i3];
            jArr[i2] = jArr[i];
            return;
        }
        if (this.last == i) {
            this.last = i2;
            long[] jArr2 = this.link;
            long j2 = jArr2[i];
            int i4 = (int) (j2 >>> 32);
            jArr2[i4] = ((jArr2[(int) (j2 >>> 32)] ^ (((long) i2) & 4294967295L)) & 4294967295L) ^ jArr2[i4];
            jArr2[i2] = jArr2[i];
            return;
        }
        long[] jArr3 = this.link;
        long j3 = jArr3[i];
        int i5 = (int) (j3 >>> 32);
        int i6 = (int) j3;
        long j4 = jArr3[i5];
        long j5 = ((long) i2) & 4294967295L;
        jArr3[i5] = ((j4 ^ j5) & 4294967295L) ^ j4;
        long j6 = jArr3[i6];
        jArr3[i6] = ((-4294967296L) & ((j5 << 32) ^ j6)) ^ j6;
        jArr3[i2] = j3;
    }

    public OpenHashMap(int i) {
        this(i, 0.75f);
    }

    public OpenHashMap() {
        this(16, 0.75f);
    }

    public OpenHashMap(Map<? extends K, ? extends V> map, float f) {
        this(map.size(), f);
        putAll(map);
    }

    public OpenHashMap(Map<? extends K, ? extends V> map) {
        this(map, 0.75f);
    }

    public OpenHashMap(K[] kArr, V[] vArr, float f) {
        this(kArr.length, f);
        if (kArr.length == vArr.length) {
            for (int i = 0; i < kArr.length; i++) {
                put(kArr[i], vArr[i]);
            }
            return;
        }
        throw new IllegalArgumentException("The key array and the value array have different lengths (" + kArr.length + " and " + vArr.length + ")");
    }

    public OpenHashMap(K[] kArr, V[] vArr) {
        this(kArr, vArr, 0.75f);
    }
}
