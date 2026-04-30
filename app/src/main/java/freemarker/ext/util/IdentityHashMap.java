package freemarker.ext.util;

import com.safedk.android.analytics.brandsafety.m;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
@Deprecated
public class IdentityHashMap extends AbstractMap implements Map, Cloneable, Serializable {
    private static final int ENTRIES = 2;
    private static final int KEYS = 0;
    private static final int VALUES = 1;
    private static IL emptyHashIterator = new IL();
    public static final long serialVersionUID = 362498820763181265L;
    private transient int count;
    private transient Set entrySet;
    private transient Set keySet;
    private float loadFactor;
    private transient int modCount;
    private transient lLi1LL[] table;
    private int threshold;
    private transient Collection values;

    public class I1I extends AbstractSet {
        public I1I() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            IdentityHashMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            lLi1LL[] lli1llArr = IdentityHashMap.this.table;
            int iIdentityHashCode = key == null ? 0 : System.identityHashCode(key);
            for (lLi1LL lli1ll = lli1llArr[(Integer.MAX_VALUE & iIdentityHashCode) % lli1llArr.length]; lli1ll != null; lli1ll = lli1ll.f15012LlIl) {
                if (lli1ll.f15013ill == iIdentityHashCode && lli1ll.equals(entry)) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return IdentityHashMap.this.getHashIterator(2);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            lLi1LL[] lli1llArr = IdentityHashMap.this.table;
            int iIdentityHashCode = key == null ? 0 : System.identityHashCode(key);
            int length = (Integer.MAX_VALUE & iIdentityHashCode) % lli1llArr.length;
            lLi1LL lli1ll = null;
            for (lLi1LL lli1ll2 = lli1llArr[length]; lli1ll2 != null; lli1ll2 = lli1ll2.f15012LlIl) {
                if (lli1ll2.f15013ill == iIdentityHashCode && lli1ll2.equals(entry)) {
                    IdentityHashMap.access$308(IdentityHashMap.this);
                    if (lli1ll != null) {
                        lli1ll.f15012LlIl = lli1ll2.f15012LlIl;
                    } else {
                        lli1llArr[length] = lli1ll2.f15012LlIl;
                    }
                    IdentityHashMap.access$110(IdentityHashMap.this);
                    lli1ll2.f15011L11 = null;
                    return true;
                }
                lli1ll = lli1ll2;
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return IdentityHashMap.this.count;
        }
    }

    public class IL1Iii extends AbstractSet {
        public IL1Iii() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            IdentityHashMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return IdentityHashMap.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return IdentityHashMap.this.getHashIterator(0);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            int i = IdentityHashMap.this.count;
            IdentityHashMap.this.remove(obj);
            return IdentityHashMap.this.count != i;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return IdentityHashMap.this.count;
        }
    }

    public class ILil extends AbstractCollection {
        public ILil() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            IdentityHashMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return IdentityHashMap.this.containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return IdentityHashMap.this.getHashIterator(1);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return IdentityHashMap.this.count;
        }
    }

    /* JADX INFO: renamed from: freemarker.ext.util.IdentityHashMap$I丨L, reason: invalid class name */
    public static class IL implements Iterator {
        @Override // java.util.Iterator
        public boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator
        public Object next() {
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new IllegalStateException();
        }
    }

    /* JADX INFO: renamed from: freemarker.ext.util.IdentityHashMap$iI丨LLL1, reason: invalid class name */
    public class iILLL1 implements Iterator {

        /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
        public int f15005IIiI;

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public lLi1LL f15006L11;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public lLi1LL f15007LlIl;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public lLi1LL[] f15008ill;

        /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
        public int f15009lliiI1;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public int f15010;

        public iILLL1(int i) {
            lLi1LL[] lli1llArr = IdentityHashMap.this.table;
            this.f15008ill = lli1llArr;
            this.f15010 = lli1llArr.length;
            this.f15006L11 = null;
            this.f15007LlIl = null;
            this.f15009lliiI1 = IdentityHashMap.this.modCount;
            this.f15005IIiI = i;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            lLi1LL lli1ll = this.f15006L11;
            int i = this.f15010;
            lLi1LL[] lli1llArr = this.f15008ill;
            while (lli1ll == null && i > 0) {
                i--;
                lli1ll = lli1llArr[i];
            }
            this.f15006L11 = lli1ll;
            this.f15010 = i;
            return lli1ll != null;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (IdentityHashMap.this.modCount != this.f15009lliiI1) {
                throw new ConcurrentModificationException();
            }
            lLi1LL lli1ll = this.f15006L11;
            int i = this.f15010;
            lLi1LL[] lli1llArr = this.f15008ill;
            while (lli1ll == null && i > 0) {
                i--;
                lli1ll = lli1llArr[i];
            }
            this.f15006L11 = lli1ll;
            this.f15010 = i;
            if (lli1ll == null) {
                throw new NoSuchElementException();
            }
            this.f15007LlIl = lli1ll;
            this.f15006L11 = lli1ll.f15012LlIl;
            int i2 = this.f15005IIiI;
            return i2 == 0 ? lli1ll.f15014 : i2 == 1 ? lli1ll.f15011L11 : lli1ll;
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.f15007LlIl == null) {
                throw new IllegalStateException();
            }
            if (IdentityHashMap.this.modCount != this.f15009lliiI1) {
                throw new ConcurrentModificationException();
            }
            lLi1LL[] lli1llArr = IdentityHashMap.this.table;
            int length = (this.f15007LlIl.f15013ill & Integer.MAX_VALUE) % lli1llArr.length;
            lLi1LL lli1ll = null;
            for (lLi1LL lli1ll2 = lli1llArr[length]; lli1ll2 != null; lli1ll2 = lli1ll2.f15012LlIl) {
                if (lli1ll2 == this.f15007LlIl) {
                    IdentityHashMap.access$308(IdentityHashMap.this);
                    this.f15009lliiI1++;
                    if (lli1ll == null) {
                        lli1llArr[length] = lli1ll2.f15012LlIl;
                    } else {
                        lli1ll.f15012LlIl = lli1ll2.f15012LlIl;
                    }
                    IdentityHashMap.access$110(IdentityHashMap.this);
                    this.f15007LlIl = null;
                    return;
                }
                lli1ll = lli1ll2;
            }
            throw new ConcurrentModificationException();
        }
    }

    /* JADX INFO: renamed from: freemarker.ext.util.IdentityHashMap$l丨Li1LL, reason: invalid class name */
    public static class lLi1LL implements Map.Entry {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public Object f15011L11;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public lLi1LL f15012LlIl;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public int f15013ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public Object f15014;

        public Object clone() {
            int i = this.f15013ill;
            Object obj = this.f15014;
            Object obj2 = this.f15011L11;
            lLi1LL lli1ll = this.f15012LlIl;
            return new lLi1LL(i, obj, obj2, lli1ll == null ? null : (lLi1LL) lli1ll.clone());
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            if (this.f15014 == entry.getKey()) {
                Object obj2 = this.f15011L11;
                if (obj2 == null) {
                    if (entry.getValue() == null) {
                        return true;
                    }
                } else if (obj2.equals(entry.getValue())) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.f15014;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f15011L11;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            int i = this.f15013ill;
            Object obj = this.f15011L11;
            return i ^ (obj == null ? 0 : obj.hashCode());
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            Object obj2 = this.f15011L11;
            this.f15011L11 = obj;
            return obj2;
        }

        public String toString() {
            return this.f15014 + m.ae + this.f15011L11;
        }

        public lLi1LL(int i, Object obj, Object obj2, lLi1LL lli1ll) {
            this.f15013ill = i;
            this.f15014 = obj;
            this.f15011L11 = obj2;
            this.f15012LlIl = lli1ll;
        }
    }

    public IdentityHashMap(int i, float f) {
        this.modCount = 0;
        this.keySet = null;
        this.entrySet = null;
        this.values = null;
        if (i < 0) {
            throw new IllegalArgumentException("Illegal Initial Capacity: " + i);
        }
        if (f <= 0.0f || Float.isNaN(f)) {
            throw new IllegalArgumentException("Illegal Load factor: " + f);
        }
        i = i == 0 ? 1 : i;
        this.loadFactor = f;
        this.table = new lLi1LL[i];
        this.threshold = (int) (i * f);
    }

    public static /* synthetic */ int access$110(IdentityHashMap identityHashMap) {
        int i = identityHashMap.count;
        identityHashMap.count = i - 1;
        return i;
    }

    public static /* synthetic */ int access$308(IdentityHashMap identityHashMap) {
        int i = identityHashMap.modCount;
        identityHashMap.modCount = i + 1;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Iterator getHashIterator(int i) {
        return this.count == 0 ? emptyHashIterator : new iILLL1(i);
    }

    private void rehash() {
        lLi1LL[] lli1llArr = this.table;
        int length = lli1llArr.length;
        int i = (length * 2) + 1;
        lLi1LL[] lli1llArr2 = new lLi1LL[i];
        this.modCount++;
        this.threshold = (int) (i * this.loadFactor);
        this.table = lli1llArr2;
        while (true) {
            int i2 = length - 1;
            if (length <= 0) {
                return;
            }
            lLi1LL lli1ll = lli1llArr[i2];
            while (lli1ll != null) {
                lLi1LL lli1ll2 = lli1ll.f15012LlIl;
                int i3 = (lli1ll.f15013ill & Integer.MAX_VALUE) % i;
                lli1ll.f15012LlIl = lli1llArr2[i3];
                lli1llArr2[i3] = lli1ll;
                lli1ll = lli1ll2;
            }
            length = i2;
        }
    }

    public int capacity() {
        return this.table.length;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        lLi1LL[] lli1llArr = this.table;
        this.modCount++;
        int length = lli1llArr.length;
        while (true) {
            length--;
            if (length < 0) {
                this.count = 0;
                return;
            }
            lli1llArr[length] = null;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        lLi1LL[] lli1llArr = this.table;
        if (obj != null) {
            int iIdentityHashCode = System.identityHashCode(obj);
            for (lLi1LL lli1ll = lli1llArr[(Integer.MAX_VALUE & iIdentityHashCode) % lli1llArr.length]; lli1ll != null; lli1ll = lli1ll.f15012LlIl) {
                if (lli1ll.f15013ill == iIdentityHashCode && obj == lli1ll.f15014) {
                    return true;
                }
            }
        } else {
            for (lLi1LL lli1ll2 = lli1llArr[0]; lli1ll2 != null; lli1ll2 = lli1ll2.f15012LlIl) {
                if (lli1ll2.f15014 == null) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        lLi1LL[] lli1llArr = this.table;
        if (obj == null) {
            int length = lli1llArr.length;
            while (true) {
                int i = length - 1;
                if (length <= 0) {
                    return false;
                }
                for (lLi1LL lli1ll = lli1llArr[i]; lli1ll != null; lli1ll = lli1ll.f15012LlIl) {
                    if (lli1ll.f15011L11 == null) {
                        return true;
                    }
                }
                length = i;
            }
        } else {
            int length2 = lli1llArr.length;
            while (true) {
                int i2 = length2 - 1;
                if (length2 <= 0) {
                    return false;
                }
                for (lLi1LL lli1ll2 = lli1llArr[i2]; lli1ll2 != null; lli1ll2 = lli1ll2.f15012LlIl) {
                    if (obj.equals(lli1ll2.f15011L11)) {
                        return true;
                    }
                }
                length2 = i2;
            }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        if (this.entrySet == null) {
            this.entrySet = new I1I();
        }
        return this.entrySet;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        lLi1LL[] lli1llArr = this.table;
        if (obj == null) {
            for (lLi1LL lli1ll = lli1llArr[0]; lli1ll != null; lli1ll = lli1ll.f15012LlIl) {
                if (lli1ll.f15014 == null) {
                    return lli1ll.f15011L11;
                }
            }
            return null;
        }
        int iIdentityHashCode = System.identityHashCode(obj);
        for (lLi1LL lli1ll2 = lli1llArr[(Integer.MAX_VALUE & iIdentityHashCode) % lli1llArr.length]; lli1ll2 != null; lli1ll2 = lli1ll2.f15012LlIl) {
            if (lli1ll2.f15013ill == iIdentityHashCode && obj == lli1ll2.f15014) {
                return lli1ll2.f15011L11;
            }
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return this.count == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        if (this.keySet == null) {
            this.keySet = new IL1Iii();
        }
        return this.keySet;
    }

    public float loadFactor() {
        return this.loadFactor;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        int iIdentityHashCode;
        int length;
        lLi1LL[] lli1llArr = this.table;
        if (obj != null) {
            iIdentityHashCode = System.identityHashCode(obj);
            length = (iIdentityHashCode & Integer.MAX_VALUE) % lli1llArr.length;
            for (lLi1LL lli1ll = lli1llArr[length]; lli1ll != null; lli1ll = lli1ll.f15012LlIl) {
                if (lli1ll.f15013ill == iIdentityHashCode && obj == lli1ll.f15014) {
                    Object obj3 = lli1ll.f15011L11;
                    lli1ll.f15011L11 = obj2;
                    return obj3;
                }
            }
        } else {
            iIdentityHashCode = 0;
            for (lLi1LL lli1ll2 = lli1llArr[0]; lli1ll2 != null; lli1ll2 = lli1ll2.f15012LlIl) {
                if (lli1ll2.f15014 == null) {
                    Object obj4 = lli1ll2.f15011L11;
                    lli1ll2.f15011L11 = obj2;
                    return obj4;
                }
            }
            length = 0;
        }
        this.modCount++;
        if (this.count >= this.threshold) {
            rehash();
            lli1llArr = this.table;
            length = (Integer.MAX_VALUE & iIdentityHashCode) % lli1llArr.length;
        }
        lli1llArr[length] = new lLi1LL(iIdentityHashCode, obj, obj2, lli1llArr[length]);
        this.count++;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        lLi1LL[] lli1llArr = this.table;
        if (obj != null) {
            int iIdentityHashCode = System.identityHashCode(obj);
            int length = (Integer.MAX_VALUE & iIdentityHashCode) % lli1llArr.length;
            lLi1LL lli1ll = null;
            for (lLi1LL lli1ll2 = lli1llArr[length]; lli1ll2 != null; lli1ll2 = lli1ll2.f15012LlIl) {
                if (lli1ll2.f15013ill == iIdentityHashCode && obj == lli1ll2.f15014) {
                    this.modCount++;
                    if (lli1ll != null) {
                        lli1ll.f15012LlIl = lli1ll2.f15012LlIl;
                    } else {
                        lli1llArr[length] = lli1ll2.f15012LlIl;
                    }
                    this.count--;
                    Object obj2 = lli1ll2.f15011L11;
                    lli1ll2.f15011L11 = null;
                    return obj2;
                }
                lli1ll = lli1ll2;
            }
        } else {
            lLi1LL lli1ll3 = null;
            for (lLi1LL lli1ll4 = lli1llArr[0]; lli1ll4 != null; lli1ll4 = lli1ll4.f15012LlIl) {
                if (lli1ll4.f15014 == null) {
                    this.modCount++;
                    if (lli1ll3 != null) {
                        lli1ll3.f15012LlIl = lli1ll4.f15012LlIl;
                    } else {
                        lli1llArr[0] = lli1ll4.f15012LlIl;
                    }
                    this.count--;
                    Object obj3 = lli1ll4.f15011L11;
                    lli1ll4.f15011L11 = null;
                    return obj3;
                }
                lli1ll3 = lli1ll4;
            }
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.count;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection values() {
        if (this.values == null) {
            this.values = new ILil();
        }
        return this.values;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.table = new lLi1LL[objectInputStream.readInt()];
        int i = objectInputStream.readInt();
        for (int i2 = 0; i2 < i; i2++) {
            put(objectInputStream.readObject(), objectInputStream.readObject());
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(this.table.length);
        objectOutputStream.writeInt(this.count);
        for (int length = this.table.length - 1; length >= 0; length--) {
            for (lLi1LL lli1ll = this.table[length]; lli1ll != null; lli1ll = lli1ll.f15012LlIl) {
                objectOutputStream.writeObject(lli1ll.f15014);
                objectOutputStream.writeObject(lli1ll.f15011L11);
            }
        }
    }

    @Override // java.util.AbstractMap
    public Object clone() {
        try {
            IdentityHashMap identityHashMap = (IdentityHashMap) super.clone();
            identityHashMap.table = new lLi1LL[this.table.length];
            int length = this.table.length;
            while (true) {
                int i = length - 1;
                lLi1LL lli1ll = null;
                if (length > 0) {
                    lLi1LL[] lli1llArr = identityHashMap.table;
                    lLi1LL lli1ll2 = this.table[i];
                    if (lli1ll2 != null) {
                        lli1ll = (lLi1LL) lli1ll2.clone();
                    }
                    lli1llArr[i] = lli1ll;
                    length = i;
                } else {
                    identityHashMap.keySet = null;
                    identityHashMap.entrySet = null;
                    identityHashMap.values = null;
                    identityHashMap.modCount = 0;
                    return identityHashMap;
                }
            }
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void putAll(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    public IdentityHashMap(int i) {
        this(i, 0.75f);
    }

    public IdentityHashMap() {
        this(11, 0.75f);
    }

    public IdentityHashMap(Map map) {
        this(Math.max(map.size() * 2, 11), 0.75f);
        putAll(map);
    }
}
