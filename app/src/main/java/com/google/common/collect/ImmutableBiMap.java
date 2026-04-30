package com.google.common.collect;

import com.google.common.collect.ImmutableMap;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Collector;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public abstract class ImmutableBiMap<K, V> extends ImmutableMap<K, V> implements I11li1 {
    private static final long serialVersionUID = 912559;

    public static final class IL1Iii extends ImmutableMap.ILil {
        public IL1Iii() {
        }

        public IL1Iii(int i) {
            super(i);
        }

        @Override // com.google.common.collect.ImmutableMap.ILil
        /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public ImmutableBiMap I1I() {
            throw new UnsupportedOperationException("Not supported for bimaps");
        }

        @Override // com.google.common.collect.ImmutableMap.ILil
        /* JADX INFO: renamed from: Lil, reason: merged with bridge method [inline-methods] */
        public ImmutableBiMap mo5966IL() {
            int i = this.f26529I1I;
            if (i == 0) {
                return ImmutableBiMap.of();
            }
            if (this.f26530IL1Iii != null) {
                if (this.f6648IL) {
                    this.f26531ILil = Arrays.copyOf(this.f26531ILil, i * 2);
                }
                ImmutableMap.ILil.m5989Ll1(this.f26531ILil, this.f26529I1I, this.f26530IL1Iii);
            }
            this.f6648IL = true;
            return new ililL1L1(this.f26531ILil, this.f26529I1I);
        }

        @Override // com.google.common.collect.ImmutableMap.ILil
        /* JADX INFO: renamed from: LlLI1, reason: merged with bridge method [inline-methods] */
        public IL1Iii Ilil(ImmutableMap.ILil iLil) {
            super.Ilil(iLil);
            return this;
        }

        @Override // com.google.common.collect.ImmutableMap.ILil
        /* JADX INFO: renamed from: iIi1, reason: merged with bridge method [inline-methods] */
        public IL1Iii mo5972il(Iterable iterable) {
            super.mo5972il(iterable);
            return this;
        }

        @Override // com.google.common.collect.ImmutableMap.ILil
        /* JADX INFO: renamed from: iIlLiL, reason: merged with bridge method [inline-methods] */
        public IL1Iii ILL(Map map) {
            super.ILL(map);
            return this;
        }

        @Override // com.google.common.collect.ImmutableMap.ILil
        /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public ImmutableBiMap IL1Iii() {
            return mo5966IL();
        }

        @Override // com.google.common.collect.ImmutableMap.ILil
        /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public IL1Iii mo5968L11I(Map.Entry entry) {
            super.mo5968L11I(entry);
            return this;
        }

        @Override // com.google.common.collect.ImmutableMap.ILil
        /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public IL1Iii mo5967IiL(Object obj, Object obj2) {
            super.mo5967IiL(obj, obj2);
            return this;
        }
    }

    public static class ILil extends ImmutableMap.lLi1LL {
        private static final long serialVersionUID = 0;

        @Override // com.google.common.collect.ImmutableMap.lLi1LL
        /* JADX INFO: renamed from: I1I, reason: merged with bridge method [inline-methods] */
        public IL1Iii ILil(int i) {
            return new IL1Iii(i);
        }

        public ILil(ImmutableBiMap immutableBiMap) {
            super(immutableBiMap);
        }
    }

    public static <K, V> ImmutableBiMap<K, V> copyOf(Map<? extends K, ? extends V> map) {
        if (map instanceof ImmutableBiMap) {
            ImmutableBiMap<K, V> immutableBiMap = (ImmutableBiMap) map;
            if (!immutableBiMap.isPartialView()) {
                return immutableBiMap;
            }
        }
        return copyOf((Iterable) map.entrySet());
    }

    public static <K, V> ImmutableBiMap<K, V> of() {
        return ililL1L1.f6941lliiI1;
    }

    @Deprecated
    public static <T, K, V> Collector<T, ?, ImmutableMap<K, V>> toImmutableMap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.I11li1
    public abstract ImmutableBiMap<V, K> inverse();

    public static <K, V> IL1Iii builder() {
        return new IL1Iii();
    }

    public static <K, V> IL1Iii builderWithExpectedSize(int i) {
        AbstractC2034i.ILil(i, "expectedSize");
        return new IL1Iii(i);
    }

    public static <K, V> ImmutableBiMap<K, V> of(K k, V v) {
        AbstractC2034i.IL1Iii(k, v);
        return new ililL1L1(new Object[]{k, v}, 1);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Deprecated
    public static <T, K, V> Collector<T, ?, ImmutableMap<K, V>> toImmutableMap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2, BinaryOperator<V> binaryOperator) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.ImmutableMap
    public final ImmutableSet<V> createValues() {
        throw new AssertionError("should never be called");
    }

    @Deprecated
    public final V forcePut(K k, V v) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.ImmutableMap
    public Object writeReplace() {
        return new ILil(this);
    }

    @SafeVarargs
    public static <K, V> ImmutableBiMap<K, V> ofEntries(Map.Entry<? extends K, ? extends V>... entryArr) {
        return copyOf((Iterable) Arrays.asList(entryArr));
    }

    public static <T, K, V> Collector<T, ?, ImmutableBiMap<K, V>> toImmutableBiMap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2) {
        return IIi1II.m5864lL(function, function2);
    }

    public static <K, V> ImmutableBiMap<K, V> of(K k, V v, K k2, V v2) {
        AbstractC2034i.IL1Iii(k, v);
        AbstractC2034i.IL1Iii(k2, v2);
        return new ililL1L1(new Object[]{k, v, k2, v2}, 2);
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public ImmutableSet<V> values() {
        return inverse().keySet();
    }

    public static <K, V> ImmutableBiMap<K, V> copyOf(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
        return new IL1Iii(iterable instanceof Collection ? ((Collection) iterable).size() : 4).mo5972il(iterable).IL1Iii();
    }

    public static <K, V> ImmutableBiMap<K, V> of(K k, V v, K k2, V v2, K k3, V v3) {
        AbstractC2034i.IL1Iii(k, v);
        AbstractC2034i.IL1Iii(k2, v2);
        AbstractC2034i.IL1Iii(k3, v3);
        return new ililL1L1(new Object[]{k, v, k2, v2, k3, v3}, 3);
    }

    public static <K, V> ImmutableBiMap<K, V> of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4) {
        AbstractC2034i.IL1Iii(k, v);
        AbstractC2034i.IL1Iii(k2, v2);
        AbstractC2034i.IL1Iii(k3, v3);
        AbstractC2034i.IL1Iii(k4, v4);
        return new ililL1L1(new Object[]{k, v, k2, v2, k3, v3, k4, v4}, 4);
    }

    public static <K, V> ImmutableBiMap<K, V> of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5) {
        AbstractC2034i.IL1Iii(k, v);
        AbstractC2034i.IL1Iii(k2, v2);
        AbstractC2034i.IL1Iii(k3, v3);
        AbstractC2034i.IL1Iii(k4, v4);
        AbstractC2034i.IL1Iii(k5, v5);
        return new ililL1L1(new Object[]{k, v, k2, v2, k3, v3, k4, v4, k5, v5}, 5);
    }

    public static <K, V> ImmutableBiMap<K, V> of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6) {
        AbstractC2034i.IL1Iii(k, v);
        AbstractC2034i.IL1Iii(k2, v2);
        AbstractC2034i.IL1Iii(k3, v3);
        AbstractC2034i.IL1Iii(k4, v4);
        AbstractC2034i.IL1Iii(k5, v5);
        AbstractC2034i.IL1Iii(k6, v6);
        return new ililL1L1(new Object[]{k, v, k2, v2, k3, v3, k4, v4, k5, v5, k6, v6}, 6);
    }

    public static <K, V> ImmutableBiMap<K, V> of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6, K k7, V v7) {
        AbstractC2034i.IL1Iii(k, v);
        AbstractC2034i.IL1Iii(k2, v2);
        AbstractC2034i.IL1Iii(k3, v3);
        AbstractC2034i.IL1Iii(k4, v4);
        AbstractC2034i.IL1Iii(k5, v5);
        AbstractC2034i.IL1Iii(k6, v6);
        AbstractC2034i.IL1Iii(k7, v7);
        return new ililL1L1(new Object[]{k, v, k2, v2, k3, v3, k4, v4, k5, v5, k6, v6, k7, v7}, 7);
    }

    public static <K, V> ImmutableBiMap<K, V> of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6, K k7, V v7, K k8, V v8) {
        AbstractC2034i.IL1Iii(k, v);
        AbstractC2034i.IL1Iii(k2, v2);
        AbstractC2034i.IL1Iii(k3, v3);
        AbstractC2034i.IL1Iii(k4, v4);
        AbstractC2034i.IL1Iii(k5, v5);
        AbstractC2034i.IL1Iii(k6, v6);
        AbstractC2034i.IL1Iii(k7, v7);
        AbstractC2034i.IL1Iii(k8, v8);
        return new ililL1L1(new Object[]{k, v, k2, v2, k3, v3, k4, v4, k5, v5, k6, v6, k7, v7, k8, v8}, 8);
    }

    public static <K, V> ImmutableBiMap<K, V> of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6, K k7, V v7, K k8, V v8, K k9, V v9) {
        AbstractC2034i.IL1Iii(k, v);
        AbstractC2034i.IL1Iii(k2, v2);
        AbstractC2034i.IL1Iii(k3, v3);
        AbstractC2034i.IL1Iii(k4, v4);
        AbstractC2034i.IL1Iii(k5, v5);
        AbstractC2034i.IL1Iii(k6, v6);
        AbstractC2034i.IL1Iii(k7, v7);
        AbstractC2034i.IL1Iii(k8, v8);
        AbstractC2034i.IL1Iii(k9, v9);
        return new ililL1L1(new Object[]{k, v, k2, v2, k3, v3, k4, v4, k5, v5, k6, v6, k7, v7, k8, v8, k9, v9}, 9);
    }

    public static <K, V> ImmutableBiMap<K, V> of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6, K k7, V v7, K k8, V v8, K k9, V v9, K k10, V v10) {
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
        return new ililL1L1(new Object[]{k, v, k2, v2, k3, v3, k4, v4, k5, v5, k6, v6, k7, v7, k8, v8, k9, v9, k10, v10}, 10);
    }
}
