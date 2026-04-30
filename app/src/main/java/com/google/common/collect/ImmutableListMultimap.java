package com.google.common.collect;

import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableMultimap;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.Comparator;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Stream;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class ImmutableListMultimap<K, V> extends ImmutableMultimap<K, V> implements Lii1ii {
    private static final long serialVersionUID = 0;
    private transient ImmutableListMultimap<V, K> inverse;

    public static final class IL1Iii extends ImmutableMultimap.I1I {
        public IL1Iii() {
        }

        public IL1Iii(int i) {
            super(i);
        }

        public ImmutableListMultimap ILL() {
            return (ImmutableListMultimap) super.IL1Iii();
        }

        @Override // com.google.common.collect.ImmutableMultimap.I1I
        /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public IL1Iii mo5984iILLL1(Map.Entry entry) {
            super.mo5984iILLL1(entry);
            return this;
        }

        public IL1Iii Lil(Li1iLi li1iLi) {
            super.m5994IiL(li1iLi);
            return this;
        }

        public IL1Iii LlLI1(Iterable iterable) {
            super.m5995L11I(iterable);
            return this;
        }

        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
        public IL1Iii m5983Ll1(ImmutableMultimap.I1I i1i) {
            super.ILil(i1i);
            return this;
        }

        @Override // com.google.common.collect.ImmutableMultimap.I1I
        /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public IL1Iii mo5987lLi1LL(Object obj, Object obj2) {
            super.mo5987lLi1LL(obj, obj2);
            return this;
        }

        @Override // com.google.common.collect.ImmutableMultimap.I1I
        /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public IL1Iii mo5988il(Object obj, Iterable iterable) {
            super.mo5988il(obj, iterable);
            return this;
        }
    }

    public static <K, V> ImmutableListMultimap<K, V> copyOf(Li1iLi li1iLi) {
        if (li1iLi.isEmpty()) {
            return of();
        }
        if (li1iLi instanceof ImmutableListMultimap) {
            ImmutableListMultimap<K, V> immutableListMultimap = (ImmutableListMultimap) li1iLi;
            if (!immutableListMultimap.isPartialView()) {
                return immutableListMultimap;
            }
        }
        return fromMapEntries(li1iLi.asMap().entrySet(), null);
    }

    public static <K, V> ImmutableListMultimap<K, V> of() {
        return C2048l1L.f7108ill;
    }

    public static <K, V> IL1Iii builder() {
        return new IL1Iii();
    }

    public static <K, V> IL1Iii builderWithExpectedKeys(int i) {
        AbstractC2034i.ILil(i, "expectedKeys");
        return new IL1Iii(i);
    }

    public static <K, V> ImmutableListMultimap<K, V> of(K k, V v) {
        IL1Iii iL1IiiBuilder = builder();
        iL1IiiBuilder.mo5987lLi1LL(k, v);
        return iL1IiiBuilder.ILL();
    }

    @Override // com.google.common.collect.ImmutableMultimap
    public ImmutableListMultimap<V, K> inverse() {
        ImmutableListMultimap<V, K> immutableListMultimap = this.inverse;
        if (immutableListMultimap != null) {
            return immutableListMultimap;
        }
        ImmutableListMultimap<V, K> immutableListMultimapInvert = invert();
        this.inverse = immutableListMultimapInvert;
        return immutableListMultimapInvert;
    }

    public ImmutableListMultimap(ImmutableMap<K, ImmutableList<V>> immutableMap, int i) {
        super(immutableMap, i);
    }

    public static <T, K, V> Collector<T, ?, ImmutableListMultimap<K, V>> flatteningToImmutableListMultimap(Function<? super T, ? extends K> function, Function<? super T, ? extends Stream<? extends V>> function2) {
        return IIi1II.iIi1(function, function2);
    }

    public static <K, V> ImmutableListMultimap<K, V> fromMapBuilderEntries(Collection<? extends Map.Entry<K, ImmutableCollection.ILil>> collection, Comparator<? super V> comparator) {
        ImmutableList immutableListLil;
        if (collection.isEmpty()) {
            return of();
        }
        ImmutableMap.ILil iLil = new ImmutableMap.ILil(collection.size());
        int size = 0;
        for (Map.Entry<K, ImmutableCollection.ILil> entry : collection) {
            K key = entry.getKey();
            ImmutableList.IL1Iii iL1Iii = (ImmutableList.IL1Iii) entry.getValue();
            if (comparator == null) {
                immutableListLil = iL1Iii.Ilil();
            } else {
                immutableListLil = iL1Iii.Lil(comparator);
            }
            iLil.mo5967IiL(key, immutableListLil);
            size += immutableListLil.size();
        }
        return new ImmutableListMultimap<>(iLil.mo5966IL(), size);
    }

    public static <K, V> ImmutableListMultimap<K, V> fromMapEntries(Collection<? extends Map.Entry<? extends K, ? extends Collection<? extends V>>> collection, Comparator<? super V> comparator) {
        ImmutableList immutableListSortedCopyOf;
        if (collection.isEmpty()) {
            return of();
        }
        ImmutableMap.ILil iLil = new ImmutableMap.ILil(collection.size());
        int size = 0;
        for (Map.Entry<? extends K, ? extends Collection<? extends V>> entry : collection) {
            K key = entry.getKey();
            Collection<? extends V> value = entry.getValue();
            if (comparator == null) {
                immutableListSortedCopyOf = ImmutableList.copyOf((Collection) value);
            } else {
                immutableListSortedCopyOf = ImmutableList.sortedCopyOf(comparator, value);
            }
            if (!immutableListSortedCopyOf.isEmpty()) {
                iLil.mo5967IiL(key, immutableListSortedCopyOf);
                size += immutableListSortedCopyOf.size();
            }
        }
        return new ImmutableListMultimap<>(iLil.mo5966IL(), size);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private ImmutableListMultimap<V, K> invert() {
        IL1Iii iL1IiiBuilder = builder();
        liIlil it = entries().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            iL1IiiBuilder.mo5987lLi1LL(entry.getValue(), entry.getKey());
        }
        ImmutableListMultimap<V, K> immutableListMultimapILL = iL1IiiBuilder.ILL();
        immutableListMultimapILL.inverse = this;
        return immutableListMultimapILL;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i = objectInputStream.readInt();
        if (i >= 0) {
            ImmutableMap.ILil iLilBuilder = ImmutableMap.builder();
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                Object object = objectInputStream.readObject();
                Objects.requireNonNull(object);
                int i4 = objectInputStream.readInt();
                if (i4 > 0) {
                    ImmutableList.IL1Iii iL1IiiBuilder = ImmutableList.builder();
                    for (int i5 = 0; i5 < i4; i5++) {
                        Object object2 = objectInputStream.readObject();
                        Objects.requireNonNull(object2);
                        iL1IiiBuilder.IL1Iii(object2);
                    }
                    iLilBuilder.mo5967IiL(object, iL1IiiBuilder.Ilil());
                    i2 += i4;
                } else {
                    throw new InvalidObjectException("Invalid value count " + i4);
                }
            }
            try {
                ImmutableMultimap.lLi1LL.f26539IL1Iii.ILil(this, iLilBuilder.mo5966IL());
                ImmutableMultimap.lLi1LL.f26540ILil.IL1Iii(this, i2);
                return;
            } catch (IllegalArgumentException e) {
                throw ((InvalidObjectException) new InvalidObjectException(e.getMessage()).initCause(e));
            }
        }
        throw new InvalidObjectException("Invalid key count " + i);
    }

    public static <T, K, V> Collector<T, ?, ImmutableListMultimap<K, V>> toImmutableListMultimap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2) {
        return IIi1II.llliI(function, function2);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        ll1l.m6248il(this, objectOutputStream);
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.Li1iLi, com.google.common.collect.Lii1ii
    public ImmutableList<V> get(K k) {
        ImmutableList<V> immutableList = (ImmutableList) this.map.get(k);
        return immutableList == null ? ImmutableList.of() : immutableList;
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.Li1iLi
    @Deprecated
    public final ImmutableList<V> removeAll(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.ImmutableMultimap
    @Deprecated
    /* JADX INFO: renamed from: replaceValues, reason: merged with bridge method [inline-methods] */
    public final ImmutableList<V> mo5992replaceValues(K k, Iterable<? extends V> iterable) {
        throw new UnsupportedOperationException();
    }

    public static <K, V> ImmutableListMultimap<K, V> of(K k, V v, K k2, V v2) {
        IL1Iii iL1IiiBuilder = builder();
        iL1IiiBuilder.mo5987lLi1LL(k, v);
        iL1IiiBuilder.mo5987lLi1LL(k2, v2);
        return iL1IiiBuilder.ILL();
    }

    public static <K, V> ImmutableListMultimap<K, V> copyOf(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
        return new IL1Iii().LlLI1(iterable).ILL();
    }

    public static <K, V> ImmutableListMultimap<K, V> of(K k, V v, K k2, V v2, K k3, V v3) {
        IL1Iii iL1IiiBuilder = builder();
        iL1IiiBuilder.mo5987lLi1LL(k, v);
        iL1IiiBuilder.mo5987lLi1LL(k2, v2);
        iL1IiiBuilder.mo5987lLi1LL(k3, v3);
        return iL1IiiBuilder.ILL();
    }

    public static <K, V> ImmutableListMultimap<K, V> of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4) {
        IL1Iii iL1IiiBuilder = builder();
        iL1IiiBuilder.mo5987lLi1LL(k, v);
        iL1IiiBuilder.mo5987lLi1LL(k2, v2);
        iL1IiiBuilder.mo5987lLi1LL(k3, v3);
        iL1IiiBuilder.mo5987lLi1LL(k4, v4);
        return iL1IiiBuilder.ILL();
    }

    public static <K, V> ImmutableListMultimap<K, V> of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5) {
        IL1Iii iL1IiiBuilder = builder();
        iL1IiiBuilder.mo5987lLi1LL(k, v);
        iL1IiiBuilder.mo5987lLi1LL(k2, v2);
        iL1IiiBuilder.mo5987lLi1LL(k3, v3);
        iL1IiiBuilder.mo5987lLi1LL(k4, v4);
        iL1IiiBuilder.mo5987lLi1LL(k5, v5);
        return iL1IiiBuilder.ILL();
    }
}
