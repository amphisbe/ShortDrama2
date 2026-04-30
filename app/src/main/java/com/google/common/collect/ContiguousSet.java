package com.google.common.collect;

import com.google.common.collect.ImmutableSortedSet;
import java.lang.Comparable;
import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract class ContiguousSet<C extends Comparable> extends ImmutableSortedSet<C> {
    final lIlIl domain;

    public static ContiguousSet<Integer> closed(int i, int i2) {
        return create(Range.closed(Integer.valueOf(i), Integer.valueOf(i2)), lIlIl.ILil());
    }

    public static ContiguousSet<Integer> closedOpen(int i, int i2) {
        return create(Range.closedOpen(Integer.valueOf(i), Integer.valueOf(i2)), lIlIl.ILil());
    }

    @Override // com.google.common.collect.ImmutableSortedSet
    public abstract ContiguousSet<C> headSetImpl(C c, boolean z);

    public abstract ContiguousSet<C> intersection(ContiguousSet<C> contiguousSet);

    public abstract Range<C> range();

    public abstract Range<C> range(BoundType boundType, BoundType boundType2);

    @Override // com.google.common.collect.ImmutableSortedSet
    public abstract ContiguousSet<C> subSetImpl(C c, boolean z, C c2, boolean z2);

    @Override // com.google.common.collect.ImmutableSortedSet
    public abstract ContiguousSet<C> tailSetImpl(C c, boolean z);

    @Deprecated
    public static <E> ImmutableSortedSet.IL1Iii builder() {
        throw new UnsupportedOperationException();
    }

    public static ContiguousSet<Long> closed(long j, long j2) {
        return create(Range.closed(Long.valueOf(j), Long.valueOf(j2)), lIlIl.I1I());
    }

    public static ContiguousSet<Long> closedOpen(long j, long j2) {
        return create(Range.closedOpen(Long.valueOf(j), Long.valueOf(j2)), lIlIl.I1I());
    }

    @Override // com.google.common.collect.ImmutableSortedSet
    public ImmutableSortedSet<C> createDescendingSet() {
        return new Ll1(this);
    }

    public ContiguousSet(lIlIl lilil) {
        super(AbstractC2026llL1.m6249lLi1LL());
        this.domain = lilil;
    }

    public static <C extends Comparable> ContiguousSet<C> create(Range<C> range, lIlIl lilil) {
        Range<C> rangeIntersection;
        p016IiL.LlLI1.m416llL1ii(range);
        p016IiL.LlLI1.m416llL1ii(lilil);
        try {
            if (!range.hasLowerBound()) {
                rangeIntersection = range.intersection(Range.atLeast(lilil.Ilil()));
            } else {
                rangeIntersection = range;
            }
            if (!range.hasUpperBound()) {
                rangeIntersection = rangeIntersection.intersection(Range.atMost(lilil.mo6209IL()));
            }
            if (!rangeIntersection.isEmpty()) {
                Comparable comparableMo6177Ll1 = range.lowerBound.mo6177Ll1(lilil);
                Objects.requireNonNull(comparableMo6177Ll1);
                Comparable comparableMo6182il = range.upperBound.mo6182il(lilil);
                Objects.requireNonNull(comparableMo6182il);
                if (Range.compareOrThrow(comparableMo6177Ll1, comparableMo6182il) <= 0) {
                    return new LlLl111l(rangeIntersection, lilil);
                }
            }
            return new iIIi1(lilil);
        } catch (NoSuchElementException e) {
            throw new IllegalArgumentException(e);
        }
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return range().toString();
    }

    @Override // com.google.common.collect.ImmutableSortedSet, com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet, java.util.SortedSet
    public ContiguousSet<C> headSet(C c) {
        return headSetImpl((Comparable) p016IiL.LlLI1.m416llL1ii(c), false);
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet, java.util.SortedSet
    public ContiguousSet<C> subSet(C c, C c2) {
        p016IiL.LlLI1.m416llL1ii(c);
        p016IiL.LlLI1.m416llL1ii(c2);
        p016IiL.LlLI1.m409IL(comparator().compare(c, c2) <= 0);
        return subSetImpl((Comparable) c, true, (Comparable) c2, false);
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet, java.util.SortedSet
    public ContiguousSet<C> tailSet(C c) {
        return tailSetImpl((Comparable) p016IiL.LlLI1.m416llL1ii(c), true);
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet
    public ContiguousSet<C> headSet(C c, boolean z) {
        return headSetImpl((Comparable) p016IiL.LlLI1.m416llL1ii(c), z);
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet
    public ContiguousSet<C> tailSet(C c, boolean z) {
        return tailSetImpl((Comparable) p016IiL.LlLI1.m416llL1ii(c), z);
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet
    public ContiguousSet<C> subSet(C c, boolean z, C c2, boolean z2) {
        p016IiL.LlLI1.m416llL1ii(c);
        p016IiL.LlLI1.m416llL1ii(c2);
        p016IiL.LlLI1.m409IL(comparator().compare(c, c2) <= 0);
        return subSetImpl((Comparable) c, z, (Comparable) c2, z2);
    }
}
