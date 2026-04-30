package com.google.common.collect;

import com.google.common.collect.ImmutableCollection;
import com.safedk.android.analytics.brandsafety.m;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.SortedMap;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Collector;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract class ImmutableMap<K, V> implements Map<K, V>, Serializable {
    static final Map.Entry<?, ?>[] EMPTY_ENTRY_ARRAY = new Map.Entry[0];
    private static final long serialVersionUID = 912559;
    private transient ImmutableSet<Map.Entry<K, V>> entrySet;
    private transient ImmutableSet<K> keySet;
    private transient ImmutableSetMultimap<K, V> multimapView;
    private transient ImmutableCollection<V> values;

    public static abstract class I1I extends ImmutableMap {

        public class IL1Iii extends IlLLl {
            public IL1Iii() {
            }

            @Override // com.google.common.collect.IlLLl
            public ImmutableMap IL1Iii() {
                return I1I.this;
            }

            @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
            public liIlil iterator() {
                return I1I.this.IL1Iii();
            }

            @Override // com.google.common.collect.IlLLl, com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
            public Object writeReplace() {
                return super.writeReplace();
            }
        }

        public abstract liIlil IL1Iii();

        @Override // com.google.common.collect.ImmutableMap
        public ImmutableSet createEntrySet() {
            return new IL1Iii();
        }

        @Override // com.google.common.collect.ImmutableMap
        public ImmutableSet createKeySet() {
            return new C2017l1L(this);
        }

        @Override // com.google.common.collect.ImmutableMap
        public ImmutableCollection createValues() {
            return new LIlIlIL(this);
        }

        @Override // com.google.common.collect.ImmutableMap, java.util.Map
        public /* bridge */ /* synthetic */ Set entrySet() {
            return super.entrySet();
        }

        @Override // com.google.common.collect.ImmutableMap, java.util.Map
        public /* bridge */ /* synthetic */ Set keySet() {
            return super.keySet();
        }

        @Override // com.google.common.collect.ImmutableMap, java.util.Map
        public /* bridge */ /* synthetic */ Collection values() {
            return super.values();
        }

        @Override // com.google.common.collect.ImmutableMap
        public Object writeReplace() {
            return super.writeReplace();
        }
    }

    public class IL1Iii extends liIlil {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ liIlil f6646ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ ImmutableMap f6647;

        public IL1Iii(ImmutableMap immutableMap, liIlil liilil) {
            this.f6646ill = liilil;
            this.f6647 = immutableMap;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f6646ill.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            return ((Map.Entry) this.f6646ill.next()).getKey();
        }
    }

    public static class ILil {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public int f26529I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public Comparator f26530IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public Object[] f26531ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public IL1Iii f26532Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public boolean f6648IL;

        public static final class IL1Iii {

            /* JADX INFO: renamed from: I1I, reason: collision with root package name */
            public final Object f26533I1I;

            /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
            public final Object f26534IL1Iii;

            /* JADX INFO: renamed from: ILil, reason: collision with root package name */
            public final Object f26535ILil;

            public IllegalArgumentException IL1Iii() {
                return new IllegalArgumentException("Multiple entries with same key: " + this.f26534IL1Iii + m.ae + this.f26535ILil + " and " + this.f26534IL1Iii + m.ae + this.f26533I1I);
            }

            public IL1Iii(Object obj, Object obj2, Object obj3) {
                this.f26534IL1Iii = obj;
                this.f26535ILil = obj2;
                this.f26533I1I = obj3;
            }
        }

        public ILil() {
            this(4);
        }

        public ImmutableMap I1I() {
            return ILil(false);
        }

        /* JADX INFO: renamed from: I丨L */
        public ImmutableMap mo5966IL() {
            return ILil(true);
        }

        public ILil(int i) {
            this.f26531ILil = new Object[i * 2];
            this.f26529I1I = 0;
            this.f6648IL = false;
        }

        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
        public static void m5989Ll1(Object[] objArr, int i, Comparator comparator) {
            Map.Entry[] entryArr = new Map.Entry[i];
            for (int i2 = 0; i2 < i; i2++) {
                int i3 = i2 * 2;
                Object obj = objArr[i3];
                Objects.requireNonNull(obj);
                Object obj2 = objArr[i3 + 1];
                Objects.requireNonNull(obj2);
                entryArr[i2] = new AbstractMap.SimpleImmutableEntry(obj, obj2);
            }
            Arrays.sort(entryArr, 0, i, AbstractC2026llL1.ILil(comparator).m6250IiL(I1LilL.m5830L111()));
            for (int i4 = 0; i4 < i; i4++) {
                int i5 = i4 * 2;
                objArr[i5] = entryArr[i4].getKey();
                objArr[i5 + 1] = entryArr[i4].getValue();
            }
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        private void m5990lLi1LL(int i) {
            int i2 = i * 2;
            Object[] objArr = this.f26531ILil;
            if (i2 > objArr.length) {
                this.f26531ILil = Arrays.copyOf(objArr, ImmutableCollection.ILil.m5976lLi1LL(objArr.length, i2));
                this.f6648IL = false;
            }
        }

        public final ImmutableMap ILil(boolean z) {
            Object[] objArrM5991iILLL1;
            IL1Iii iL1Iii;
            IL1Iii iL1Iii2;
            if (z && (iL1Iii2 = this.f26532Ilil) != null) {
                throw iL1Iii2.IL1Iii();
            }
            int length = this.f26529I1I;
            if (this.f26530IL1Iii == null) {
                objArrM5991iILLL1 = this.f26531ILil;
            } else {
                if (this.f6648IL) {
                    this.f26531ILil = Arrays.copyOf(this.f26531ILil, length * 2);
                }
                objArrM5991iILLL1 = this.f26531ILil;
                if (!z) {
                    objArrM5991iILLL1 = m5991iILLL1(objArrM5991iILLL1, this.f26529I1I);
                    if (objArrM5991iILLL1.length < this.f26531ILil.length) {
                        length = objArrM5991iILLL1.length >>> 1;
                    }
                }
                m5989Ll1(objArrM5991iILLL1, length, this.f26530IL1Iii);
            }
            this.f6648IL = true;
            ii111i ii111iVarILil = ii111i.ILil(length, objArrM5991iILLL1, this);
            if (!z || (iL1Iii = this.f26532Ilil) == null) {
                return ii111iVarILil;
            }
            throw iL1Iii.IL1Iii();
        }

        /* JADX INFO: renamed from: I丨iL */
        public ILil mo5967IiL(Object obj, Object obj2) {
            m5990lLi1LL(this.f26529I1I + 1);
            AbstractC2034i.IL1Iii(obj, obj2);
            Object[] objArr = this.f26531ILil;
            int i = this.f26529I1I;
            objArr[i * 2] = obj;
            objArr[(i * 2) + 1] = obj2;
            this.f26529I1I = i + 1;
            return this;
        }

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public final Object[] m5991iILLL1(Object[] objArr, int i) {
            HashSet hashSet = new HashSet();
            BitSet bitSet = new BitSet();
            for (int i2 = i - 1; i2 >= 0; i2--) {
                Object obj = objArr[i2 * 2];
                Objects.requireNonNull(obj);
                if (!hashSet.add(obj)) {
                    bitSet.set(i2);
                }
            }
            if (bitSet.isEmpty()) {
                return objArr;
            }
            Object[] objArr2 = new Object[(i - bitSet.cardinality()) * 2];
            int i3 = 0;
            int i4 = 0;
            while (i3 < i * 2) {
                if (bitSet.get(i3 >>> 1)) {
                    i3 += 2;
                } else {
                    int i5 = i4 + 1;
                    int i6 = i3 + 1;
                    Object obj2 = objArr[i3];
                    Objects.requireNonNull(obj2);
                    objArr2[i4] = obj2;
                    i4 += 2;
                    i3 += 2;
                    Object obj3 = objArr[i6];
                    Objects.requireNonNull(obj3);
                    objArr2[i5] = obj3;
                }
            }
            return objArr2;
        }

        /* JADX INFO: renamed from: 丨il */
        public ILil mo5972il(Iterable iterable) {
            if (iterable instanceof Collection) {
                m5990lLi1LL(this.f26529I1I + ((Collection) iterable).size());
            }
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                mo5968L11I((Map.Entry) it.next());
            }
            return this;
        }

        public ImmutableMap IL1Iii() {
            return mo5966IL();
        }

        public ILil ILL(Map map) {
            return mo5972il(map.entrySet());
        }

        public ILil Ilil(ILil iLil) {
            p016IiL.LlLI1.m416llL1ii(iLil);
            m5990lLi1LL(this.f26529I1I + iLil.f26529I1I);
            System.arraycopy(iLil.f26531ILil, 0, this.f26531ILil, this.f26529I1I * 2, iLil.f26529I1I * 2);
            this.f26529I1I += iLil.f26529I1I;
            return this;
        }

        /* JADX INFO: renamed from: L丨1丨1丨I */
        public ILil mo5968L11I(Map.Entry entry) {
            return mo5967IiL(entry.getKey(), entry.getValue());
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.ImmutableMap$I丨L, reason: invalid class name */
    public final class IL extends I1I {

        /* JADX INFO: renamed from: com.google.common.collect.ImmutableMap$I丨L$IL1Iii */
        public class IL1Iii extends liIlil {

            /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
            public final /* synthetic */ Iterator f6650ill;

            /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
            public final /* synthetic */ IL f6651;

            /* JADX INFO: renamed from: com.google.common.collect.ImmutableMap$I丨L$IL1Iii$IL1Iii, reason: collision with other inner class name */
            public class C0405IL1Iii extends AbstractC1998IiL {

                /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
                public final /* synthetic */ Map.Entry f6652ill;

                /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
                public final /* synthetic */ IL1Iii f6653;

                public C0405IL1Iii(IL1Iii iL1Iii, Map.Entry entry) {
                    this.f6652ill = entry;
                    this.f6653 = iL1Iii;
                }

                @Override // com.google.common.collect.AbstractC1998IiL, java.util.Map.Entry
                /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
                public ImmutableSet getValue() {
                    return ImmutableSet.of(this.f6652ill.getValue());
                }

                @Override // com.google.common.collect.AbstractC1998IiL, java.util.Map.Entry
                public Object getKey() {
                    return this.f6652ill.getKey();
                }
            }

            public IL1Iii(IL il2, Iterator it) {
                this.f6650ill = it;
                this.f6651 = il2;
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
            public Map.Entry next() {
                return new C0405IL1Iii(this, (Map.Entry) this.f6650ill.next());
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f6650ill.hasNext();
            }
        }

        public IL() {
        }

        public /* synthetic */ IL(ImmutableMap immutableMap, IL1Iii iL1Iii) {
            this();
        }

        @Override // com.google.common.collect.ImmutableMap.I1I
        public liIlil IL1Iii() {
            return new IL1Iii(this, ImmutableMap.this.entrySet().iterator());
        }

        @Override // com.google.common.collect.ImmutableMap, java.util.Map
        /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public ImmutableSet get(Object obj) {
            Object obj2 = ImmutableMap.this.get(obj);
            if (obj2 == null) {
                return null;
            }
            return ImmutableSet.of(obj2);
        }

        @Override // com.google.common.collect.ImmutableMap, java.util.Map
        public boolean containsKey(Object obj) {
            return ImmutableMap.this.containsKey(obj);
        }

        @Override // com.google.common.collect.ImmutableMap.I1I, com.google.common.collect.ImmutableMap
        public ImmutableSet createKeySet() {
            return ImmutableMap.this.keySet();
        }

        @Override // com.google.common.collect.ImmutableMap, java.util.Map
        public int hashCode() {
            return ImmutableMap.this.hashCode();
        }

        @Override // com.google.common.collect.ImmutableMap
        public boolean isHashCodeFast() {
            return ImmutableMap.this.isHashCodeFast();
        }

        @Override // com.google.common.collect.ImmutableMap
        public boolean isPartialView() {
            return ImmutableMap.this.isPartialView();
        }

        @Override // java.util.Map
        public int size() {
            return ImmutableMap.this.size();
        }

        @Override // com.google.common.collect.ImmutableMap.I1I, com.google.common.collect.ImmutableMap
        public Object writeReplace() {
            return super.writeReplace();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.ImmutableMap$l丨Li1LL, reason: invalid class name */
    public static class lLi1LL implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Object f6654ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final Object f6655;

        public final Object IL1Iii() {
            Object[] objArr = (Object[]) this.f6654ill;
            Object[] objArr2 = (Object[]) this.f6655;
            ILil ILil2 = ILil(objArr.length);
            for (int i = 0; i < objArr.length; i++) {
                ILil2.mo5967IiL(objArr[i], objArr2[i]);
            }
            return ILil2.mo5966IL();
        }

        public ILil ILil(int i) {
            return new ILil(i);
        }

        public final Object readResolve() {
            Object obj = this.f6654ill;
            if (!(obj instanceof ImmutableSet)) {
                return IL1Iii();
            }
            ImmutableSet immutableSet = (ImmutableSet) obj;
            ImmutableCollection immutableCollection = (ImmutableCollection) this.f6655;
            ILil ILil2 = ILil(immutableSet.size());
            liIlil it = immutableSet.iterator();
            liIlil it2 = immutableCollection.iterator();
            while (it.hasNext()) {
                ILil2.mo5967IiL(it.next(), it2.next());
            }
            return ILil2.mo5966IL();
        }

        public lLi1LL(ImmutableMap immutableMap) {
            Object[] objArr = new Object[immutableMap.size()];
            Object[] objArr2 = new Object[immutableMap.size()];
            liIlil it = immutableMap.entrySet().iterator();
            int i = 0;
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                objArr[i] = entry.getKey();
                objArr2[i] = entry.getValue();
                i++;
            }
            this.f6654ill = objArr;
            this.f6655 = objArr2;
        }
    }

    public static <K, V> ImmutableMap<K, V> copyOf(Map<? extends K, ? extends V> map) {
        if ((map instanceof ImmutableMap) && !(map instanceof SortedMap)) {
            ImmutableMap<K, V> immutableMap = (ImmutableMap) map;
            if (!immutableMap.isPartialView()) {
                return immutableMap;
            }
        }
        return copyOf(map.entrySet());
    }

    public static <K, V> ImmutableMap<K, V> of() {
        return ii111i.f7063LlIl;
    }

    public static <T, K, V> Collector<T, ?, ImmutableMap<K, V>> toImmutableMap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2) {
        return IIi1II.m5865l(function, function2);
    }

    public abstract ImmutableSet<Map.Entry<K, V>> createEntrySet();

    public abstract ImmutableSet<K> createKeySet();

    public abstract ImmutableCollection<V> createValues();

    @Override // java.util.Map
    public abstract V get(Object obj);

    public boolean isHashCodeFast() {
        return false;
    }

    public abstract boolean isPartialView();

    public static <K, V> ILil builder() {
        return new ILil();
    }

    public static <K, V> ILil builderWithExpectedSize(int i) {
        AbstractC2034i.ILil(i, "expectedSize");
        return new ILil(i);
    }

    public static void checkNoConflict(boolean z, String str, Object obj, Object obj2) {
        if (!z) {
            throw conflictException(str, obj, obj2);
        }
    }

    public static IllegalArgumentException conflictException(String str, Object obj, Object obj2) {
        return new IllegalArgumentException("Multiple entries with same " + str + ": " + obj + " and " + obj2);
    }

    public static <K, V> ImmutableMap<K, V> of(K k, V v) {
        AbstractC2034i.IL1Iii(k, v);
        return ii111i.IL1Iii(1, new Object[]{k, v});
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <T, K, V> Collector<T, ?, ImmutableMap<K, V>> toImmutableMap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2, BinaryOperator<V> binaryOperator) {
        return IIi1II.m58681(function, function2, binaryOperator);
    }

    @Override // java.util.Map
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public ImmutableSet<Map.Entry<K, V>> entrySet() {
        ImmutableSet<Map.Entry<K, V>> immutableSet = this.entrySet;
        if (immutableSet != null) {
            return immutableSet;
        }
        ImmutableSet<Map.Entry<K, V>> immutableSetCreateEntrySet = createEntrySet();
        this.entrySet = immutableSetCreateEntrySet;
        return immutableSetCreateEntrySet;
    }

    @Override // java.util.Map
    public ImmutableSet<K> keySet() {
        ImmutableSet<K> immutableSet = this.keySet;
        if (immutableSet != null) {
            return immutableSet;
        }
        ImmutableSet<K> immutableSetCreateKeySet = createKeySet();
        this.keySet = immutableSetCreateKeySet;
        return immutableSetCreateKeySet;
    }

    @Override // java.util.Map
    @Deprecated
    public final V put(K k, V v) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final void putAll(Map<? extends K, ? extends V> map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final V remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public ImmutableCollection<V> values() {
        ImmutableCollection<V> immutableCollection = this.values;
        if (immutableCollection != null) {
            return immutableCollection;
        }
        ImmutableCollection<V> immutableCollectionCreateValues = createValues();
        this.values = immutableCollectionCreateValues;
        return immutableCollectionCreateValues;
    }

    public Object writeReplace() {
        return new lLi1LL(this);
    }

    public static <K, V> Map.Entry<K, V> entryOf(K k, V v) {
        AbstractC2034i.IL1Iii(k, v);
        return new AbstractMap.SimpleImmutableEntry(k, v);
    }

    @SafeVarargs
    public static <K, V> ImmutableMap<K, V> ofEntries(Map.Entry<? extends K, ? extends V>... entryArr) {
        return copyOf(Arrays.asList(entryArr));
    }

    public ImmutableSetMultimap<K, V> asMultimap() {
        if (isEmpty()) {
            return ImmutableSetMultimap.of();
        }
        ImmutableSetMultimap<K, V> immutableSetMultimap = this.multimapView;
        if (immutableSetMultimap == null) {
            ImmutableSetMultimap<K, V> immutableSetMultimap2 = new ImmutableSetMultimap<>(new IL(this, null), size(), null);
            this.multimapView = immutableSetMultimap2;
            return immutableSetMultimap2;
        }
        return immutableSetMultimap;
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        if (get(obj) != null) {
            return true;
        }
        return false;
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        return I1LilL.m5829IiL(this, obj);
    }

    @Override // java.util.Map
    public final V getOrDefault(Object obj, V v) {
        V v2 = get(obj);
        if (v2 != null) {
            return v2;
        }
        return v;
    }

    @Override // java.util.Map
    public int hashCode() {
        return AbstractC2021liIi.m6223IL(entrySet());
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        if (size() == 0) {
            return true;
        }
        return false;
    }

    public liIlil keyIterator() {
        return new IL1Iii(this, entrySet().iterator());
    }

    public String toString() {
        return I1LilL.m5842l(this);
    }

    public static <K, V> ImmutableMap<K, V> of(K k, V v, K k2, V v2) {
        AbstractC2034i.IL1Iii(k, v);
        AbstractC2034i.IL1Iii(k2, v2);
        return ii111i.IL1Iii(2, new Object[]{k, v, k2, v2});
    }

    public static <K, V> ImmutableMap<K, V> copyOf(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
        ILil iLil = new ILil(iterable instanceof Collection ? ((Collection) iterable).size() : 4);
        iLil.mo5972il(iterable);
        return iLil.IL1Iii();
    }

    public static <K, V> ImmutableMap<K, V> of(K k, V v, K k2, V v2, K k3, V v3) {
        AbstractC2034i.IL1Iii(k, v);
        AbstractC2034i.IL1Iii(k2, v2);
        AbstractC2034i.IL1Iii(k3, v3);
        return ii111i.IL1Iii(3, new Object[]{k, v, k2, v2, k3, v3});
    }

    public static <K, V> ImmutableMap<K, V> of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4) {
        AbstractC2034i.IL1Iii(k, v);
        AbstractC2034i.IL1Iii(k2, v2);
        AbstractC2034i.IL1Iii(k3, v3);
        AbstractC2034i.IL1Iii(k4, v4);
        return ii111i.IL1Iii(4, new Object[]{k, v, k2, v2, k3, v3, k4, v4});
    }

    public static <K, V> ImmutableMap<K, V> of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5) {
        AbstractC2034i.IL1Iii(k, v);
        AbstractC2034i.IL1Iii(k2, v2);
        AbstractC2034i.IL1Iii(k3, v3);
        AbstractC2034i.IL1Iii(k4, v4);
        AbstractC2034i.IL1Iii(k5, v5);
        return ii111i.IL1Iii(5, new Object[]{k, v, k2, v2, k3, v3, k4, v4, k5, v5});
    }

    public static <K, V> ImmutableMap<K, V> of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6) {
        AbstractC2034i.IL1Iii(k, v);
        AbstractC2034i.IL1Iii(k2, v2);
        AbstractC2034i.IL1Iii(k3, v3);
        AbstractC2034i.IL1Iii(k4, v4);
        AbstractC2034i.IL1Iii(k5, v5);
        AbstractC2034i.IL1Iii(k6, v6);
        return ii111i.IL1Iii(6, new Object[]{k, v, k2, v2, k3, v3, k4, v4, k5, v5, k6, v6});
    }

    public static <K, V> ImmutableMap<K, V> of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6, K k7, V v7) {
        AbstractC2034i.IL1Iii(k, v);
        AbstractC2034i.IL1Iii(k2, v2);
        AbstractC2034i.IL1Iii(k3, v3);
        AbstractC2034i.IL1Iii(k4, v4);
        AbstractC2034i.IL1Iii(k5, v5);
        AbstractC2034i.IL1Iii(k6, v6);
        AbstractC2034i.IL1Iii(k7, v7);
        return ii111i.IL1Iii(7, new Object[]{k, v, k2, v2, k3, v3, k4, v4, k5, v5, k6, v6, k7, v7});
    }

    public static <K, V> ImmutableMap<K, V> of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6, K k7, V v7, K k8, V v8) {
        AbstractC2034i.IL1Iii(k, v);
        AbstractC2034i.IL1Iii(k2, v2);
        AbstractC2034i.IL1Iii(k3, v3);
        AbstractC2034i.IL1Iii(k4, v4);
        AbstractC2034i.IL1Iii(k5, v5);
        AbstractC2034i.IL1Iii(k6, v6);
        AbstractC2034i.IL1Iii(k7, v7);
        AbstractC2034i.IL1Iii(k8, v8);
        return ii111i.IL1Iii(8, new Object[]{k, v, k2, v2, k3, v3, k4, v4, k5, v5, k6, v6, k7, v7, k8, v8});
    }

    public static <K, V> ImmutableMap<K, V> of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6, K k7, V v7, K k8, V v8, K k9, V v9) {
        AbstractC2034i.IL1Iii(k, v);
        AbstractC2034i.IL1Iii(k2, v2);
        AbstractC2034i.IL1Iii(k3, v3);
        AbstractC2034i.IL1Iii(k4, v4);
        AbstractC2034i.IL1Iii(k5, v5);
        AbstractC2034i.IL1Iii(k6, v6);
        AbstractC2034i.IL1Iii(k7, v7);
        AbstractC2034i.IL1Iii(k8, v8);
        AbstractC2034i.IL1Iii(k9, v9);
        return ii111i.IL1Iii(9, new Object[]{k, v, k2, v2, k3, v3, k4, v4, k5, v5, k6, v6, k7, v7, k8, v8, k9, v9});
    }

    public static <K, V> ImmutableMap<K, V> of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6, K k7, V v7, K k8, V v8, K k9, V v9, K k10, V v10) {
        AbstractC2034i.IL1Iii(k, v);
        AbstractC2034i.IL1Iii(k2, v2);
        AbstractC2034i.IL1Iii(k3, v3);
        AbstractC2034i.IL1Iii(k4, v4);
        AbstractC2034i.IL1Iii(k5, v5);
        AbstractC2034i.IL1Iii(k6, v6);
        AbstractC2034i.IL1Iii(k7, v7);
        AbstractC2034i.IL1Iii(k8, v8);
        AbstractC2034i.IL1Iii(k9, v9);
        AbstractC2034i.IL1Iii(k10, v10);
        return ii111i.IL1Iii(10, new Object[]{k, v, k2, v2, k3, v3, k4, v4, k5, v5, k6, v6, k7, v7, k8, v8, k9, v9, k10, v10});
    }
}
