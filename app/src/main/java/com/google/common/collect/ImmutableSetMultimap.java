package com.google.common.collect;

import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.ImmutableSortedSet;
import com.google.common.collect.ll1l;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.Comparator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Stream;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class ImmutableSetMultimap<K, V> extends ImmutableMultimap<K, V> implements LillIL {
    private static final long serialVersionUID = 0;
    private final transient ImmutableSet<V> emptySet;
    private transient ImmutableSet<Map.Entry<K, V>> entries;
    private transient ImmutableSetMultimap<V, K> inverse;

    public static final class I1I {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final ll1l.ILil f26547IL1Iii = ll1l.IL1Iii(ImmutableSetMultimap.class, "emptySet");
    }

    public static final class IL1Iii extends ImmutableMultimap.I1I {
        public IL1Iii() {
        }

        public IL1Iii(int i) {
            super(i);
        }

        public ImmutableSetMultimap ILL() {
            Map map = this.f26537IL1Iii;
            if (map == null) {
                return ImmutableSetMultimap.of();
            }
            Collection collectionEntrySet = map.entrySet();
            Comparator comparator = this.f26538ILil;
            if (comparator != null) {
                collectionEntrySet = AbstractC2026llL1.ILil(comparator).m6251iILLL1().I1I(collectionEntrySet);
            }
            return ImmutableSetMultimap.fromMapBuilderEntries(collectionEntrySet, this.f26536I1I);
        }

        @Override // com.google.common.collect.ImmutableMultimap.I1I
        public ImmutableCollection.ILil Ilil(int i) {
            Comparator comparator = this.f26536I1I;
            return comparator == null ? ImmutableSet.builderWithExpectedSize(i) : new ImmutableSortedSet.IL1Iii(comparator, i);
        }

        @Override // com.google.common.collect.ImmutableMultimap.I1I
        /* JADX INFO: renamed from: I丨L */
        public int mo5993IL(int i, Iterable iterable) {
            return iterable instanceof Set ? Math.max(i, ((Set) iterable).size()) : i;
        }

        @Override // com.google.common.collect.ImmutableMultimap.I1I
        /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public IL1Iii mo5984iILLL1(Map.Entry entry) {
            super.mo5984iILLL1(entry);
            return this;
        }

        public IL1Iii Lil(Iterable iterable) {
            super.m5995L11I(iterable);
            return this;
        }

        @Override // com.google.common.collect.ImmutableMultimap.I1I
        /* JADX INFO: renamed from: LlLI1, reason: merged with bridge method [inline-methods] */
        public IL1Iii mo5988il(Object obj, Iterable iterable) {
            super.mo5988il(obj, iterable);
            return this;
        }

        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
        public IL1Iii m6015Ll1(ImmutableMultimap.I1I i1i) {
            super.ILil(i1i);
            return this;
        }

        @Override // com.google.common.collect.ImmutableMultimap.I1I
        /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public IL1Iii mo5987lLi1LL(Object obj, Object obj2) {
            super.mo5987lLi1LL(obj, obj2);
            return this;
        }
    }

    public static final class ILil extends ImmutableSet {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final transient ImmutableSetMultimap f6704ill;

        @Override // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return false;
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return this.f6704ill.containsEntry(entry.getKey(), entry.getValue());
        }

        @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public liIlil iterator() {
            return this.f6704ill.entryIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f6704ill.size();
        }

        public ILil(ImmutableSetMultimap immutableSetMultimap) {
            this.f6704ill = immutableSetMultimap;
        }

        @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
        public Object writeReplace() {
            return super.writeReplace();
        }
    }

    public static <K, V> ImmutableSetMultimap<K, V> copyOf(Li1iLi li1iLi) {
        return copyOf(li1iLi, null);
    }

    public static <K, V> ImmutableSetMultimap<K, V> of() {
        return LLil.f6772ill;
    }

    public static <K, V> IL1Iii builder() {
        return new IL1Iii();
    }

    public static <K, V> IL1Iii builderWithExpectedKeys(int i) {
        AbstractC2034i.ILil(i, "expectedKeys");
        return new IL1Iii(i);
    }

    private static <K, V> ImmutableSetMultimap<K, V> copyOf(Li1iLi li1iLi, Comparator<? super V> comparator) {
        p016IiL.LlLI1.m416llL1ii(li1iLi);
        if (li1iLi.isEmpty() && comparator == null) {
            return of();
        }
        if (li1iLi instanceof ImmutableSetMultimap) {
            ImmutableSetMultimap<K, V> immutableSetMultimap = (ImmutableSetMultimap) li1iLi;
            if (!immutableSetMultimap.isPartialView()) {
                return immutableSetMultimap;
            }
        }
        return fromMapEntries(li1iLi.asMap().entrySet(), comparator);
    }

    private static <V> ImmutableSet<V> emptySet(Comparator<? super V> comparator) {
        return comparator == null ? ImmutableSet.of() : ImmutableSortedSet.emptySet(comparator);
    }

    public static <K, V> ImmutableSetMultimap<K, V> of(K k, V v) {
        IL1Iii iL1IiiBuilder = builder();
        iL1IiiBuilder.mo5987lLi1LL(k, v);
        return iL1IiiBuilder.ILL();
    }

    private static <V> ImmutableSet<V> valueSet(Comparator<? super V> comparator, Collection<? extends V> collection) {
        return comparator == null ? ImmutableSet.copyOf((Collection) collection) : ImmutableSortedSet.copyOf((Comparator) comparator, (Collection) collection);
    }

    private static <V> ImmutableSet.IL1Iii valuesBuilder(Comparator<? super V> comparator) {
        return comparator == null ? new ImmutableSet.IL1Iii() : new ImmutableSortedSet.IL1Iii(comparator);
    }

    @Override // com.google.common.collect.ImmutableMultimap
    public ImmutableSetMultimap<V, K> inverse() {
        ImmutableSetMultimap<V, K> immutableSetMultimap = this.inverse;
        if (immutableSetMultimap != null) {
            return immutableSetMultimap;
        }
        ImmutableSetMultimap<V, K> immutableSetMultimapInvert = invert();
        this.inverse = immutableSetMultimapInvert;
        return immutableSetMultimapInvert;
    }

    public Comparator<? super V> valueComparator() {
        ImmutableSet<V> immutableSet = this.emptySet;
        if (immutableSet instanceof ImmutableSortedSet) {
            return ((ImmutableSortedSet) immutableSet).comparator();
        }
        return null;
    }

    public ImmutableSetMultimap(ImmutableMap<K, ImmutableSet<V>> immutableMap, int i, Comparator<? super V> comparator) {
        super(immutableMap, i);
        this.emptySet = emptySet(comparator);
    }

    public static <T, K, V> Collector<T, ?, ImmutableSetMultimap<K, V>> flatteningToImmutableSetMultimap(Function<? super T, ? extends K> function, Function<? super T, ? extends Stream<? extends V>> function2) {
        return IIi1II.iIlLiL(function, function2);
    }

    public static <K, V> ImmutableSetMultimap<K, V> fromMapBuilderEntries(Collection<? extends Map.Entry<K, ImmutableCollection.ILil>> collection, Comparator<? super V> comparator) {
        if (collection.isEmpty()) {
            return of();
        }
        ImmutableMap.ILil iLil = new ImmutableMap.ILil(collection.size());
        int size = 0;
        for (Map.Entry<K, ImmutableCollection.ILil> entry : collection) {
            K key = entry.getKey();
            ImmutableSet immutableSetValueSet = valueSet(comparator, ((ImmutableSet.IL1Iii) entry.getValue()).Ilil());
            if (!immutableSetValueSet.isEmpty()) {
                iLil.mo5967IiL(key, immutableSetValueSet);
                size += immutableSetValueSet.size();
            }
        }
        return new ImmutableSetMultimap<>(iLil.mo5966IL(), size, comparator);
    }

    public static <K, V> ImmutableSetMultimap<K, V> fromMapEntries(Collection<? extends Map.Entry<? extends K, ? extends Collection<? extends V>>> collection, Comparator<? super V> comparator) {
        if (collection.isEmpty()) {
            return of();
        }
        ImmutableMap.ILil iLil = new ImmutableMap.ILil(collection.size());
        int size = 0;
        for (Map.Entry<? extends K, ? extends Collection<? extends V>> entry : collection) {
            K key = entry.getKey();
            ImmutableSet immutableSetValueSet = valueSet(comparator, entry.getValue());
            if (!immutableSetValueSet.isEmpty()) {
                iLil.mo5967IiL(key, immutableSetValueSet);
                size += immutableSetValueSet.size();
            }
        }
        return new ImmutableSetMultimap<>(iLil.mo5966IL(), size, comparator);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private ImmutableSetMultimap<V, K> invert() {
        IL1Iii iL1IiiBuilder = builder();
        liIlil it = entries().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            iL1IiiBuilder.mo5987lLi1LL(entry.getValue(), entry.getKey());
        }
        ImmutableSetMultimap<V, K> immutableSetMultimapILL = iL1IiiBuilder.ILL();
        immutableSetMultimapILL.inverse = this;
        return immutableSetMultimapILL;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        Comparator comparator = (Comparator) objectInputStream.readObject();
        int i = objectInputStream.readInt();
        if (i >= 0) {
            ImmutableMap.ILil iLilBuilder = ImmutableMap.builder();
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                Object object = objectInputStream.readObject();
                Objects.requireNonNull(object);
                int i4 = objectInputStream.readInt();
                if (i4 > 0) {
                    ImmutableSet.IL1Iii iL1IiiValuesBuilder = valuesBuilder(comparator);
                    for (int i5 = 0; i5 < i4; i5++) {
                        Object object2 = objectInputStream.readObject();
                        Objects.requireNonNull(object2);
                        iL1IiiValuesBuilder.IL1Iii(object2);
                    }
                    ImmutableSet immutableSetIlil = iL1IiiValuesBuilder.Ilil();
                    if (immutableSetIlil.size() == i4) {
                        iLilBuilder.mo5967IiL(object, immutableSetIlil);
                        i2 += i4;
                    } else {
                        throw new InvalidObjectException("Duplicate key-value pairs exist for key " + object);
                    }
                } else {
                    throw new InvalidObjectException("Invalid value count " + i4);
                }
            }
            try {
                ImmutableMultimap.lLi1LL.f26539IL1Iii.ILil(this, iLilBuilder.mo5966IL());
                ImmutableMultimap.lLi1LL.f26540ILil.IL1Iii(this, i2);
                I1I.f26547IL1Iii.ILil(this, emptySet(comparator));
                return;
            } catch (IllegalArgumentException e) {
                throw ((InvalidObjectException) new InvalidObjectException(e.getMessage()).initCause(e));
            }
        }
        throw new InvalidObjectException("Invalid key count " + i);
    }

    public static <T, K, V> Collector<T, ?, ImmutableSetMultimap<K, V>> toImmutableSetMultimap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2) {
        return IIi1II.m5867LLlI1(function, function2);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(valueComparator());
        ll1l.m6248il(this, objectOutputStream);
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.L11I, com.google.common.collect.Li1iLi
    public ImmutableSet<Map.Entry<K, V>> entries() {
        ImmutableSet<Map.Entry<K, V>> immutableSet = this.entries;
        if (immutableSet != null) {
            return immutableSet;
        }
        ILil iLil = new ILil(this);
        this.entries = iLil;
        return iLil;
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.Li1iLi, com.google.common.collect.Lii1ii
    public ImmutableSet<V> get(K k) {
        return (ImmutableSet) p016IiL.ILL.IL1Iii((ImmutableSet) this.map.get(k), this.emptySet);
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.Li1iLi
    @Deprecated
    public final ImmutableSet<V> removeAll(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.ImmutableMultimap
    @Deprecated
    /* JADX INFO: renamed from: replaceValues */
    public final ImmutableSet<V> mo5992replaceValues(K k, Iterable<? extends V> iterable) {
        throw new UnsupportedOperationException();
    }

    public static <K, V> ImmutableSetMultimap<K, V> of(K k, V v, K k2, V v2) {
        IL1Iii iL1IiiBuilder = builder();
        iL1IiiBuilder.mo5987lLi1LL(k, v);
        iL1IiiBuilder.mo5987lLi1LL(k2, v2);
        return iL1IiiBuilder.ILL();
    }

    public static <K, V> ImmutableSetMultimap<K, V> copyOf(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
        return new IL1Iii().Lil(iterable).ILL();
    }

    public static <K, V> ImmutableSetMultimap<K, V> of(K k, V v, K k2, V v2, K k3, V v3) {
        IL1Iii iL1IiiBuilder = builder();
        iL1IiiBuilder.mo5987lLi1LL(k, v);
        iL1IiiBuilder.mo5987lLi1LL(k2, v2);
        iL1IiiBuilder.mo5987lLi1LL(k3, v3);
        return iL1IiiBuilder.ILL();
    }

    public static <K, V> ImmutableSetMultimap<K, V> of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4) {
        IL1Iii iL1IiiBuilder = builder();
        iL1IiiBuilder.mo5987lLi1LL(k, v);
        iL1IiiBuilder.mo5987lLi1LL(k2, v2);
        iL1IiiBuilder.mo5987lLi1LL(k3, v3);
        iL1IiiBuilder.mo5987lLi1LL(k4, v4);
        return iL1IiiBuilder.ILL();
    }

    public static <K, V> ImmutableSetMultimap<K, V> of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5) {
        IL1Iii iL1IiiBuilder = builder();
        iL1IiiBuilder.mo5987lLi1LL(k, v);
        iL1IiiBuilder.mo5987lLi1LL(k2, v2);
        iL1IiiBuilder.mo5987lLi1LL(k3, v3);
        iL1IiiBuilder.mo5987lLi1LL(k4, v4);
        iL1IiiBuilder.mo5987lLi1LL(k5, v5);
        return iL1IiiBuilder.ILL();
    }
}
