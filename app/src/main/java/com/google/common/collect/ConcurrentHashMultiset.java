package com.google.common.collect;

import com.google.common.collect.AbstractC2035il;
import com.google.common.collect.il1L;
import com.google.common.collect.ll1l;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;
import p280LllL.L11I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class ConcurrentHashMultiset<E> extends AbstractC2035il implements Serializable {
    private static final long serialVersionUID = 1;
    private final transient ConcurrentMap<E, AtomicInteger> countMap;

    public class I1I extends IliLL1i {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final /* synthetic */ ConcurrentHashMultiset f6470L11;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public il1L.IL1Iii f6471ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ Iterator f6472;

        public I1I(ConcurrentHashMultiset concurrentHashMultiset, Iterator it) {
            this.f6472 = it;
            this.f6470L11 = concurrentHashMultiset;
        }

        @Override // com.google.common.collect.AbstractC2015iLl
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public Iterator delegate() {
            return this.f6472;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Iterator
        public void remove() {
            p016IiL.LlLI1.I11L(this.f6471ill != null, "no calls to next() since the last call to remove()");
            this.f6470L11.setCount(this.f6471ill.getElement(), 0);
            this.f6471ill = null;
        }

        @Override // com.google.common.collect.IliLL1i, java.util.Iterator
        /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public il1L.IL1Iii next() {
            il1L.IL1Iii iL1Iii = (il1L.IL1Iii) super.next();
            this.f6471ill = iL1Iii;
            return iL1Iii;
        }
    }

    public class IL1Iii extends AbstractC2010iiLL {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ Set f6473ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ ConcurrentHashMultiset f6474;

        public IL1Iii(ConcurrentHashMultiset concurrentHashMultiset, Set set) {
            this.f6473ill = set;
            this.f6474 = concurrentHashMultiset;
        }

        @Override // com.google.common.collect.AbstractC2031IiIi, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return obj != null && L1li1.I1I(this.f6473ill, obj);
        }

        @Override // com.google.common.collect.AbstractC2031IiIi, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return obj != null && L1li1.m6039IL(this.f6473ill, obj);
        }

        @Override // com.google.common.collect.AbstractC2031IiIi, java.util.Collection, java.util.Set
        public boolean containsAll(Collection collection) {
            return standardContainsAll(collection);
        }

        @Override // com.google.common.collect.AbstractC2031IiIi, com.google.common.collect.AbstractC2015iLl
        public Set delegate() {
            return this.f6473ill;
        }

        @Override // com.google.common.collect.AbstractC2031IiIi, java.util.Collection, java.util.Set
        public boolean removeAll(Collection collection) {
            return standardRemoveAll(collection);
        }
    }

    public class ILil extends com.google.common.collect.I1I {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final Iterator f6475L11;

        public ILil() {
            this.f6475L11 = ConcurrentHashMultiset.this.countMap.entrySet().iterator();
        }

        @Override // com.google.common.collect.I1I
        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public il1L.IL1Iii IL1Iii() {
            while (this.f6475L11.hasNext()) {
                Map.Entry entry = (Map.Entry) this.f6475L11.next();
                int i = ((AtomicInteger) entry.getValue()).get();
                if (i != 0) {
                    return LI1l.m6044iILLL1(entry.getKey(), i);
                }
            }
            return (il1L.IL1Iii) ILil();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.ConcurrentHashMultiset$I丨L, reason: invalid class name */
    public class IL extends AbstractC2035il.ILil {
        public IL() {
            super();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public Object[] toArray() {
            return m5811iILLL1().toArray();
        }

        public /* synthetic */ IL(ConcurrentHashMultiset concurrentHashMultiset, IL1Iii iL1Iii) {
            this();
        }

        @Override // com.google.common.collect.AbstractC2035il.ILil, com.google.common.collect.LI1l.IL
        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public ConcurrentHashMultiset Ilil() {
            return ConcurrentHashMultiset.this;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public Object[] toArray(Object[] objArr) {
            return m5811iILLL1().toArray(objArr);
        }

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public final List m5811iILLL1() {
            ArrayList arrayListM6061lIiI = LLIIllII.m6061lIiI(size());
            lILIlI.IL1Iii(arrayListM6061lIiI, iterator());
            return arrayListM6061lIiI;
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.ConcurrentHashMultiset$l丨Li1LL, reason: invalid class name */
    public static class lLi1LL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final ll1l.ILil f26494IL1Iii = ll1l.IL1Iii(ConcurrentHashMultiset.class, "countMap");
    }

    public static <E> ConcurrentHashMultiset<E> create() {
        return new ConcurrentHashMultiset<>(new ConcurrentHashMap());
    }

    public boolean removeExactly(Object obj, int i) {
        int i2;
        int i3;
        if (i == 0) {
            return true;
        }
        AbstractC2034i.m6275IL(i, "occurrences");
        AtomicInteger atomicInteger = (AtomicInteger) I1LilL.I11L(this.countMap, obj);
        if (atomicInteger == null) {
            return false;
        }
        do {
            i2 = atomicInteger.get();
            if (i2 < i) {
                return false;
            }
            i3 = i2 - i;
        } while (!atomicInteger.compareAndSet(i2, i3));
        if (i3 == 0) {
            this.countMap.remove(obj, atomicInteger);
        }
        return true;
    }

    @Override // com.google.common.collect.AbstractC2035il, com.google.common.collect.il1L
    public int setCount(E e, int i) {
        AtomicInteger atomicIntegerPutIfAbsent;
        int i2;
        AtomicInteger atomicInteger;
        p016IiL.LlLI1.m416llL1ii(e);
        AbstractC2034i.ILil(i, "count");
        do {
            atomicIntegerPutIfAbsent = (AtomicInteger) I1LilL.I11L(this.countMap, e);
            if (atomicIntegerPutIfAbsent == null && (i == 0 || (atomicIntegerPutIfAbsent = this.countMap.putIfAbsent(e, new AtomicInteger(i))) == null)) {
                return 0;
            }
            do {
                i2 = atomicIntegerPutIfAbsent.get();
                if (i2 == 0) {
                    if (i != 0) {
                        atomicInteger = new AtomicInteger(i);
                        if (this.countMap.putIfAbsent(e, atomicInteger) == null) {
                            break;
                        }
                    } else {
                        return 0;
                    }
                }
            } while (!atomicIntegerPutIfAbsent.compareAndSet(i2, i));
            if (i == 0) {
                this.countMap.remove(e, atomicIntegerPutIfAbsent);
            }
            return i2;
        } while (!this.countMap.replace(e, atomicIntegerPutIfAbsent, atomicInteger));
        return 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public Object[] toArray() {
        return snapshot().toArray();
    }

    public static <E> ConcurrentHashMultiset<E> create(Iterable<? extends E> iterable) {
        ConcurrentHashMultiset<E> concurrentHashMultisetCreate = create();
        LllL.IL1Iii(concurrentHashMultisetCreate, iterable);
        return concurrentHashMultisetCreate;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        this.countMap.clear();
    }

    @Override // com.google.common.collect.il1L
    public int count(Object obj) {
        AtomicInteger atomicInteger = (AtomicInteger) I1LilL.I11L(this.countMap, obj);
        if (atomicInteger == null) {
            return 0;
        }
        return atomicInteger.get();
    }

    @Override // com.google.common.collect.AbstractC2035il
    public Set<E> createElementSet() {
        return new IL1Iii(this, this.countMap.keySet());
    }

    @Override // com.google.common.collect.AbstractC2035il
    @Deprecated
    public Set<il1L.IL1Iii> createEntrySet() {
        return new IL(this, null);
    }

    @Override // com.google.common.collect.AbstractC2035il
    public int distinctElements() {
        return this.countMap.size();
    }

    @Override // com.google.common.collect.AbstractC2035il
    public Iterator<E> elementIterator() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.AbstractC2035il
    public Iterator<il1L.IL1Iii> entryIterator() {
        return new I1I(this, new ILil());
    }

    @Override // com.google.common.collect.AbstractC2035il, java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return this.countMap.isEmpty();
    }

    @Override // com.google.common.collect.AbstractC2035il, com.google.common.collect.il1L
    public int remove(Object obj, int i) {
        int i2;
        int iMax;
        if (i == 0) {
            return count(obj);
        }
        AbstractC2034i.m6275IL(i, "occurrences");
        AtomicInteger atomicInteger = (AtomicInteger) I1LilL.I11L(this.countMap, obj);
        if (atomicInteger == null) {
            return 0;
        }
        do {
            i2 = atomicInteger.get();
            if (i2 == 0) {
                return 0;
            }
            iMax = Math.max(0, i2 - i);
        } while (!atomicInteger.compareAndSet(i2, iMax));
        if (iMax == 0) {
            this.countMap.remove(obj, atomicInteger);
        }
        return i2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.il1L
    public int size() {
        Iterator<AtomicInteger> it = this.countMap.values().iterator();
        long j = 0;
        while (it.hasNext()) {
            j += (long) it.next().get();
        }
        return L11I.Lil(j);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        return (T[]) snapshot().toArray(tArr);
    }

    public ConcurrentHashMultiset(ConcurrentMap<E, AtomicInteger> concurrentMap) {
        p016IiL.LlLI1.m411Ll1(concurrentMap.isEmpty(), "the backing map (%s) must be empty", concurrentMap);
        this.countMap = concurrentMap;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        Object object = objectInputStream.readObject();
        Objects.requireNonNull(object);
        lLi1LL.f26494IL1Iii.ILil(this, (ConcurrentMap) object);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private List<E> snapshot() {
        ArrayList arrayListM6061lIiI = LLIIllII.m6061lIiI(size());
        for (il1L.IL1Iii iL1Iii : entrySet()) {
            Object element = iL1Iii.getElement();
            for (int count = iL1Iii.getCount(); count > 0; count--) {
                arrayListM6061lIiI.add(element);
            }
        }
        return arrayListM6061lIiI;
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(this.countMap);
    }

    @Override // com.google.common.collect.AbstractC2035il, com.google.common.collect.il1L
    public int add(E e, int i) {
        AtomicInteger atomicIntegerPutIfAbsent;
        int i2;
        AtomicInteger atomicInteger;
        p016IiL.LlLI1.m416llL1ii(e);
        if (i == 0) {
            return count(e);
        }
        AbstractC2034i.m6275IL(i, "occurrences");
        do {
            atomicIntegerPutIfAbsent = (AtomicInteger) I1LilL.I11L(this.countMap, e);
            if (atomicIntegerPutIfAbsent == null && (atomicIntegerPutIfAbsent = this.countMap.putIfAbsent(e, new AtomicInteger(i))) == null) {
                return 0;
            }
            do {
                i2 = atomicIntegerPutIfAbsent.get();
                if (i2 != 0) {
                    try {
                    } catch (ArithmeticException unused) {
                        throw new IllegalArgumentException("Overflow adding " + i + " occurrences to a count of " + i2);
                    }
                } else {
                    atomicInteger = new AtomicInteger(i);
                    if (this.countMap.putIfAbsent(e, atomicInteger) == null) {
                        break;
                    }
                }
            } while (!atomicIntegerPutIfAbsent.compareAndSet(i2, com.google.common.math.IL.IL1Iii(i2, i)));
            return i2;
        } while (!this.countMap.replace(e, atomicIntegerPutIfAbsent, atomicInteger));
        return 0;
    }

    @Override // com.google.common.collect.AbstractC2035il, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.il1L
    public /* bridge */ /* synthetic */ boolean contains(Object obj) {
        return super.contains(obj);
    }

    @Override // com.google.common.collect.AbstractC2035il, com.google.common.collect.il1L
    public /* bridge */ /* synthetic */ Set elementSet() {
        return super.elementSet();
    }

    @Override // com.google.common.collect.AbstractC2035il, com.google.common.collect.il1L
    public /* bridge */ /* synthetic */ Set entrySet() {
        return super.entrySet();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        return LI1l.m6043L11I(this);
    }

    public static <E> ConcurrentHashMultiset<E> create(ConcurrentMap<E, AtomicInteger> concurrentMap) {
        return new ConcurrentHashMultiset<>(concurrentMap);
    }

    @Override // com.google.common.collect.AbstractC2035il, com.google.common.collect.il1L
    public boolean setCount(E e, int i, int i2) {
        p016IiL.LlLI1.m416llL1ii(e);
        AbstractC2034i.ILil(i, "oldCount");
        AbstractC2034i.ILil(i2, "newCount");
        AtomicInteger atomicInteger = (AtomicInteger) I1LilL.I11L(this.countMap, e);
        if (atomicInteger == null) {
            if (i != 0) {
                return false;
            }
            return i2 == 0 || this.countMap.putIfAbsent(e, new AtomicInteger(i2)) == null;
        }
        int i3 = atomicInteger.get();
        if (i3 == i) {
            if (i3 == 0) {
                if (i2 == 0) {
                    this.countMap.remove(e, atomicInteger);
                    return true;
                }
                AtomicInteger atomicInteger2 = new AtomicInteger(i2);
                return this.countMap.putIfAbsent(e, atomicInteger2) == null || this.countMap.replace(e, atomicInteger, atomicInteger2);
            }
            if (atomicInteger.compareAndSet(i3, i2)) {
                if (i2 == 0) {
                    this.countMap.remove(e, atomicInteger);
                }
                return true;
            }
        }
        return false;
    }
}
