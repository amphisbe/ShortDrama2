package com.google.common.collect;

import com.google.common.collect.Ii11i;
import com.google.common.collect.ImmutableList;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.lang.Comparable;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.function.Function;
import java.util.stream.Collector;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class ImmutableRangeMap<K extends Comparable<?>, V> implements InterfaceC2005iIi, Serializable {
    private static final ImmutableRangeMap<Comparable<?>, Object> EMPTY = new ImmutableRangeMap<>(ImmutableList.of(), ImmutableList.of());
    private static final long serialVersionUID = 0;
    private final transient ImmutableList<Range<K>> ranges;
    private final transient ImmutableList<V> values;

    public static final class I1I {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final List f26544IL1Iii = LLIIllII.m6057IiL();

        public ImmutableRangeMap IL1Iii() {
            Collections.sort(this.f26544IL1Iii, Range.rangeLexOrdering().m6251iILLL1());
            ImmutableList.IL1Iii iL1Iii = new ImmutableList.IL1Iii(this.f26544IL1Iii.size());
            ImmutableList.IL1Iii iL1Iii2 = new ImmutableList.IL1Iii(this.f26544IL1Iii.size());
            for (int i = 0; i < this.f26544IL1Iii.size(); i++) {
                Range range = (Range) ((Map.Entry) this.f26544IL1Iii.get(i)).getKey();
                if (i > 0) {
                    Range range2 = (Range) ((Map.Entry) this.f26544IL1Iii.get(i - 1)).getKey();
                    if (range.isConnected(range2) && !range.intersection(range2).isEmpty()) {
                        throw new IllegalArgumentException("Overlapping ranges: range " + range2 + " overlaps with entry " + range);
                    }
                }
                iL1Iii.IL1Iii(range);
                iL1Iii2.IL1Iii(((Map.Entry) this.f26544IL1Iii.get(i)).getValue());
            }
            return new ImmutableRangeMap(iL1Iii.Ilil(), iL1Iii2.Ilil());
        }

        public I1I ILil(I1I i1i) {
            this.f26544IL1Iii.addAll(i1i.f26544IL1Iii);
            return this;
        }

        public I1I I1I(Range range, Object obj) {
            p016IiL.LlLI1.m416llL1ii(range);
            p016IiL.LlLI1.m416llL1ii(obj);
            p016IiL.LlLI1.m411Ll1(!range.isEmpty(), "Range must not be empty, but was %s", range);
            this.f26544IL1Iii.add(I1LilL.m5832L11I(range, obj));
            return this;
        }
    }

    public class IL1Iii extends ImmutableList {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final /* synthetic */ Range f6674L11;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public final /* synthetic */ ImmutableRangeMap f6675LlIl;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ int f6676ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ int f6677;

        @Override // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return true;
        }

        public IL1Iii(ImmutableRangeMap immutableRangeMap, int i, int i2, Range range) {
            this.f6676ill = i;
            this.f6677 = i2;
            this.f6674L11 = range;
            this.f6675LlIl = immutableRangeMap;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.List
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public Range get(int i) {
            p016IiL.LlLI1.Lil(i, this.f6676ill);
            return (i == 0 || i == this.f6676ill + (-1)) ? ((Range) this.f6675LlIl.ranges.get(i + this.f6677)).intersection(this.f6674L11) : (Range) this.f6675LlIl.ranges.get(i + this.f6677);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f6676ill;
        }

        @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection
        public Object writeReplace() {
            return super.writeReplace();
        }
    }

    public class ILil extends ImmutableRangeMap {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final /* synthetic */ ImmutableRangeMap f6678L11;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ Range f6679ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ ImmutableRangeMap f6680;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ILil(ImmutableRangeMap immutableRangeMap, ImmutableList immutableList, ImmutableList immutableList2, Range range, ImmutableRangeMap immutableRangeMap2) {
            super(immutableList, immutableList2);
            this.f6679ill = range;
            this.f6680 = immutableRangeMap2;
            this.f6678L11 = immutableRangeMap;
        }

        @Override // com.google.common.collect.ImmutableRangeMap
        /* JADX INFO: renamed from: subRangeMap, reason: merged with bridge method [inline-methods] */
        public ImmutableRangeMap mo6003subRangeMap(Range range) {
            return this.f6679ill.isConnected(range) ? this.f6680.mo6003subRangeMap((Range) range.intersection(this.f6679ill)) : ImmutableRangeMap.of();
        }

        @Override // com.google.common.collect.ImmutableRangeMap
        /* JADX INFO: renamed from: asDescendingMapOfRanges */
        public /* bridge */ /* synthetic */ Map mo6002asDescendingMapOfRanges() {
            return super.mo6002asDescendingMapOfRanges();
        }

        @Override // com.google.common.collect.ImmutableRangeMap, com.google.common.collect.InterfaceC2005iIi
        public /* bridge */ /* synthetic */ Map asMapOfRanges() {
            return super.asMapOfRanges();
        }

        @Override // com.google.common.collect.ImmutableRangeMap
        public Object writeReplace() {
            return super.writeReplace();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.ImmutableRangeMap$I丨L, reason: invalid class name */
    public static class IL implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final ImmutableMap f6681ill;

        public Object IL1Iii() {
            I1I i1i = new I1I();
            liIlil it = this.f6681ill.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                i1i.I1I((Range) entry.getKey(), entry.getValue());
            }
            return i1i.IL1Iii();
        }

        public Object readResolve() {
            return this.f6681ill.isEmpty() ? ImmutableRangeMap.of() : IL1Iii();
        }

        public IL(ImmutableMap immutableMap) {
            this.f6681ill = immutableMap;
        }
    }

    public static <K extends Comparable<?>, V> ImmutableRangeMap<K, V> of() {
        return (ImmutableRangeMap<K, V>) EMPTY;
    }

    public static <K extends Comparable<?>, V> I1I builder() {
        return new I1I();
    }

    public static <K extends Comparable<?>, V> ImmutableRangeMap<K, V> copyOf(InterfaceC2005iIi interfaceC2005iIi) {
        if (interfaceC2005iIi instanceof ImmutableRangeMap) {
            return (ImmutableRangeMap) interfaceC2005iIi;
        }
        Map<Range<Comparable>, Object> mapAsMapOfRanges = interfaceC2005iIi.asMapOfRanges();
        ImmutableList.IL1Iii iL1Iii = new ImmutableList.IL1Iii(mapAsMapOfRanges.size());
        ImmutableList.IL1Iii iL1Iii2 = new ImmutableList.IL1Iii(mapAsMapOfRanges.size());
        for (Map.Entry<Range<Comparable>, Object> entry : mapAsMapOfRanges.entrySet()) {
            iL1Iii.IL1Iii(entry.getKey());
            iL1Iii2.IL1Iii(entry.getValue());
        }
        return new ImmutableRangeMap<>(iL1Iii.Ilil(), iL1Iii2.Ilil());
    }

    public static <K extends Comparable<?>, V> ImmutableRangeMap<K, V> of(Range<K> range, V v) {
        return new ImmutableRangeMap<>(ImmutableList.of(range), ImmutableList.of(v));
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // 
    /* JADX INFO: renamed from: asDescendingMapOfRanges, reason: merged with bridge method [inline-methods] */
    public ImmutableMap<Range<K>, V> mo6002asDescendingMapOfRanges() {
        return this.ranges.isEmpty() ? ImmutableMap.of() : new ImmutableSortedMap(new LIL1li(this.ranges.reverse(), Range.rangeLexOrdering().mo6166L11I()), this.values.reverse());
    }

    @Override // com.google.common.collect.InterfaceC2005iIi
    public ImmutableMap<Range<K>, V> asMapOfRanges() {
        return this.ranges.isEmpty() ? ImmutableMap.of() : new ImmutableSortedMap(new LIL1li(this.ranges, Range.rangeLexOrdering()), this.values);
    }

    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    public boolean equals(Object obj) {
        if (obj instanceof InterfaceC2005iIi) {
            return asMapOfRanges().equals(((InterfaceC2005iIi) obj).asMapOfRanges());
        }
        return false;
    }

    public V get(K k) {
        int iIL1Iii = Ii11i.IL1Iii(this.ranges, new IiILI(), AbstractC2013iLI.m6174IL(k), Ii11i.I1I.ANY_PRESENT, Ii11i.ILil.NEXT_LOWER);
        if (iIL1Iii != -1 && this.ranges.get(iIL1Iii).contains(k)) {
            return this.values.get(iIL1Iii);
        }
        return null;
    }

    public Map.Entry<Range<K>, V> getEntry(K k) {
        int iIL1Iii = Ii11i.IL1Iii(this.ranges, new IiILI(), AbstractC2013iLI.m6174IL(k), Ii11i.I1I.ANY_PRESENT, Ii11i.ILil.NEXT_LOWER);
        if (iIL1Iii == -1) {
            return null;
        }
        Range<K> range = this.ranges.get(iIL1Iii);
        if (range.contains(k)) {
            return I1LilL.m5832L11I(range, this.values.get(iIL1Iii));
        }
        return null;
    }

    @Deprecated
    public final void put(Range<K> range, V v) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public final void putAll(InterfaceC2005iIi interfaceC2005iIi) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public final void putCoalescing(Range<K> range, V v) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public final void remove(Range<K> range) {
        throw new UnsupportedOperationException();
    }

    public Range<K> span() {
        if (this.ranges.isEmpty()) {
            throw new NoSuchElementException();
        }
        return Range.create(this.ranges.get(0).lowerBound, this.ranges.get(r1.size() - 1).upperBound);
    }

    @Override // 
    /* JADX INFO: renamed from: subRangeMap */
    public ImmutableRangeMap<K, V> mo6003subRangeMap(Range<K> range) {
        if (((Range) p016IiL.LlLI1.m416llL1ii(range)).isEmpty()) {
            return of();
        }
        if (this.ranges.isEmpty() || range.encloses(span())) {
            return this;
        }
        ImmutableList<Range<K>> immutableList = this.ranges;
        LI1 li12 = new LI1();
        AbstractC2013iLI abstractC2013iLI = range.lowerBound;
        Ii11i.I1I i1i = Ii11i.I1I.FIRST_AFTER;
        Ii11i.ILil iLil = Ii11i.ILil.NEXT_HIGHER;
        int iIL1Iii = Ii11i.IL1Iii(immutableList, li12, abstractC2013iLI, i1i, iLil);
        int iIL1Iii2 = Ii11i.IL1Iii(this.ranges, new IiILI(), range.upperBound, Ii11i.I1I.ANY_PRESENT, iLil);
        return iIL1Iii >= iIL1Iii2 ? of() : new ILil(this, new IL1Iii(this, iIL1Iii2 - iIL1Iii, iIL1Iii, range), this.values.subList(iIL1Iii, iIL1Iii2), range, this);
    }

    public Object writeReplace() {
        return new IL(asMapOfRanges());
    }

    public ImmutableRangeMap(ImmutableList<Range<K>> immutableList, ImmutableList<V> immutableList2) {
        this.ranges = immutableList;
        this.values = immutableList2;
    }

    public static <T, K extends Comparable<? super K>, V> Collector<T, ?, ImmutableRangeMap<K, V>> toImmutableRangeMap(Function<? super T, Range<K>> function, Function<? super T, ? extends V> function2) {
        return IIi1II.m5859lIII(function, function2);
    }

    public int hashCode() {
        return asMapOfRanges().hashCode();
    }

    public String toString() {
        return asMapOfRanges().toString();
    }
}
