package com.google.common.collect;

import java.io.Serializable;
import java.lang.Comparable;
import java.util.Comparator;
import java.util.Iterator;
import java.util.SortedSet;
import p016IiL.llL1ii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class Range<C extends Comparable> extends II1LL implements llL1ii, Serializable {
    private static final Range<Comparable> ALL = new Range<>(AbstractC2013iLI.I1I(), AbstractC2013iLI.IL1Iii());
    private static final long serialVersionUID = 0;
    final AbstractC2013iLI lowerBound;
    final AbstractC2013iLI upperBound;

    public String toString() {
        return toString(this.lowerBound, this.upperBound);
    }

    public static /* synthetic */ class IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final /* synthetic */ int[] f26582IL1Iii;

        static {
            int[] iArr = new int[BoundType.values().length];
            f26582IL1Iii = iArr;
            try {
                iArr[BoundType.OPEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f26582IL1Iii[BoundType.CLOSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static class ILil extends AbstractC2026llL1 implements Serializable {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public static final AbstractC2026llL1 f6871ill = new ILil();
        private static final long serialVersionUID = 0;

        @Override // com.google.common.collect.AbstractC2026llL1, java.util.Comparator
        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int compare(Range range, Range range2) {
            return li1Ii1i.ILL().mo6290lLi1LL(range.lowerBound, range2.lowerBound).mo6290lLi1LL(range.upperBound, range2.upperBound).mo6291il();
        }
    }

    public static <C extends Comparable<?>> Range<C> all() {
        return (Range<C>) ALL;
    }

    public static <C extends Comparable<?>> Range<C> create(AbstractC2013iLI abstractC2013iLI, AbstractC2013iLI abstractC2013iLI2) {
        return new Range<>(abstractC2013iLI, abstractC2013iLI2);
    }

    public static <C extends Comparable<?>> Range<C> downTo(C c, BoundType boundType) {
        int i = IL1Iii.f26582IL1Iii[boundType.ordinal()];
        if (i == 1) {
            return greaterThan(c);
        }
        if (i == 2) {
            return atLeast(c);
        }
        throw new AssertionError();
    }

    public static <C extends Comparable<?>> AbstractC2026llL1 rangeLexOrdering() {
        return ILil.f6871ill;
    }

    private static String toString(AbstractC2013iLI abstractC2013iLI, AbstractC2013iLI abstractC2013iLI2) {
        StringBuilder sb = new StringBuilder(16);
        abstractC2013iLI.mo6179iILLL1(sb);
        sb.append("..");
        abstractC2013iLI2.mo6176IiL(sb);
        return sb.toString();
    }

    public static <C extends Comparable<?>> Range<C> upTo(C c, BoundType boundType) {
        int i = IL1Iii.f26582IL1Iii[boundType.ordinal()];
        if (i == 1) {
            return lessThan(c);
        }
        if (i == 2) {
            return atMost(c);
        }
        throw new AssertionError();
    }

    @Override // p016IiL.llL1ii
    @Deprecated
    public boolean apply(C c) {
        return contains(c);
    }

    public boolean encloses(Range<C> range) {
        return this.lowerBound.compareTo(range.lowerBound) <= 0 && this.upperBound.compareTo(range.upperBound) >= 0;
    }

    @Override // p016IiL.llL1ii
    public boolean equals(Object obj) {
        if (obj instanceof Range) {
            Range range = (Range) obj;
            if (this.lowerBound.equals(range.lowerBound) && this.upperBound.equals(range.upperBound)) {
                return true;
            }
        }
        return false;
    }

    public Range<C> gap(Range<C> range) {
        if (this.lowerBound.compareTo(range.upperBound) >= 0 || range.lowerBound.compareTo(this.upperBound) >= 0) {
            boolean z = this.lowerBound.compareTo(range.lowerBound) < 0;
            Range<C> range2 = z ? this : range;
            if (!z) {
                range = this;
            }
            return create(range2.upperBound, range.lowerBound);
        }
        throw new IllegalArgumentException("Ranges have a nonempty intersection: " + this + ", " + range);
    }

    public boolean hasLowerBound() {
        return this.lowerBound != AbstractC2013iLI.I1I();
    }

    public boolean hasUpperBound() {
        return this.upperBound != AbstractC2013iLI.IL1Iii();
    }

    public int hashCode() {
        return (this.lowerBound.hashCode() * 31) + this.upperBound.hashCode();
    }

    public Range<C> intersection(Range<C> range) {
        int iCompareTo = this.lowerBound.compareTo(range.lowerBound);
        int iCompareTo2 = this.upperBound.compareTo(range.upperBound);
        if (iCompareTo >= 0 && iCompareTo2 <= 0) {
            return this;
        }
        if (iCompareTo <= 0 && iCompareTo2 >= 0) {
            return range;
        }
        AbstractC2013iLI abstractC2013iLI = iCompareTo >= 0 ? this.lowerBound : range.lowerBound;
        AbstractC2013iLI abstractC2013iLI2 = iCompareTo2 <= 0 ? this.upperBound : range.upperBound;
        p016IiL.LlLI1.m414lIiI(abstractC2013iLI.compareTo(abstractC2013iLI2) <= 0, "intersection is undefined for disconnected ranges %s and %s", this, range);
        return create(abstractC2013iLI, abstractC2013iLI2);
    }

    public boolean isConnected(Range<C> range) {
        return this.lowerBound.compareTo(range.upperBound) <= 0 && range.lowerBound.compareTo(this.upperBound) <= 0;
    }

    public boolean isEmpty() {
        return this.lowerBound.equals(this.upperBound);
    }

    public AbstractC2013iLI lowerBound() {
        return this.lowerBound;
    }

    public BoundType lowerBoundType() {
        return this.lowerBound.mo6180lIiI();
    }

    public C lowerEndpoint() {
        return (C) this.lowerBound.mo6178L11I();
    }

    public Object readResolve() {
        return equals(ALL) ? all() : this;
    }

    public Range<C> span(Range<C> range) {
        int iCompareTo = this.lowerBound.compareTo(range.lowerBound);
        int iCompareTo2 = this.upperBound.compareTo(range.upperBound);
        if (iCompareTo <= 0 && iCompareTo2 >= 0) {
            return this;
        }
        if (iCompareTo < 0 || iCompareTo2 > 0) {
            return create(iCompareTo <= 0 ? this.lowerBound : range.lowerBound, iCompareTo2 >= 0 ? this.upperBound : range.upperBound);
        }
        return range;
    }

    public AbstractC2013iLI upperBound() {
        return this.upperBound;
    }

    public BoundType upperBoundType() {
        return this.upperBound.mo6175ILl();
    }

    public C upperEndpoint() {
        return (C) this.upperBound.mo6178L11I();
    }

    private Range(AbstractC2013iLI abstractC2013iLI, AbstractC2013iLI abstractC2013iLI2) {
        this.lowerBound = (AbstractC2013iLI) p016IiL.LlLI1.m416llL1ii(abstractC2013iLI);
        this.upperBound = (AbstractC2013iLI) p016IiL.LlLI1.m416llL1ii(abstractC2013iLI2);
        if (abstractC2013iLI.compareTo(abstractC2013iLI2) <= 0 && abstractC2013iLI != AbstractC2013iLI.IL1Iii() && abstractC2013iLI2 != AbstractC2013iLI.I1I()) {
            return;
        }
        throw new IllegalArgumentException("Invalid range: " + toString(abstractC2013iLI, abstractC2013iLI2));
    }

    public static <C extends Comparable<?>> Range<C> atLeast(C c) {
        return create(AbstractC2013iLI.m6174IL(c), AbstractC2013iLI.IL1Iii());
    }

    public static <C extends Comparable<?>> Range<C> atMost(C c) {
        return create(AbstractC2013iLI.I1I(), AbstractC2013iLI.ILil(c));
    }

    public static <C extends Comparable<?>> Range<C> closed(C c, C c2) {
        return create(AbstractC2013iLI.m6174IL(c), AbstractC2013iLI.ILil(c2));
    }

    public static <C extends Comparable<?>> Range<C> closedOpen(C c, C c2) {
        return create(AbstractC2013iLI.m6174IL(c), AbstractC2013iLI.m6174IL(c2));
    }

    public static int compareOrThrow(Comparable comparable, Comparable comparable2) {
        return comparable.compareTo(comparable2);
    }

    public static <C extends Comparable<?>> Range<C> encloseAll(Iterable<C> iterable) {
        p016IiL.LlLI1.m416llL1ii(iterable);
        if (iterable instanceof SortedSet) {
            SortedSet sortedSet = (SortedSet) iterable;
            Comparator comparator = sortedSet.comparator();
            if (AbstractC2026llL1.m6249lLi1LL().equals(comparator) || comparator == null) {
                return closed((Comparable) sortedSet.first(), (Comparable) sortedSet.last());
            }
        }
        Iterator<C> it = iterable.iterator();
        Comparable comparable = (Comparable) p016IiL.LlLI1.m416llL1ii(it.next());
        Comparable comparable2 = comparable;
        while (it.hasNext()) {
            Comparable comparable3 = (Comparable) p016IiL.LlLI1.m416llL1ii(it.next());
            comparable = (Comparable) AbstractC2026llL1.m6249lLi1LL().Ilil(comparable, comparable3);
            comparable2 = (Comparable) AbstractC2026llL1.m6249lLi1LL().mo6164IL(comparable2, comparable3);
        }
        return closed(comparable, comparable2);
    }

    public static <C extends Comparable<?>> Range<C> greaterThan(C c) {
        return create(AbstractC2013iLI.ILil(c), AbstractC2013iLI.IL1Iii());
    }

    public static <C extends Comparable<?>> Range<C> lessThan(C c) {
        return create(AbstractC2013iLI.I1I(), AbstractC2013iLI.m6174IL(c));
    }

    public static <C extends Comparable<?>> Range<C> open(C c, C c2) {
        return create(AbstractC2013iLI.ILil(c), AbstractC2013iLI.m6174IL(c2));
    }

    public static <C extends Comparable<?>> Range<C> openClosed(C c, C c2) {
        return create(AbstractC2013iLI.ILil(c), AbstractC2013iLI.ILil(c2));
    }

    public static <C extends Comparable<?>> Range<C> range(C c, BoundType boundType, C c2, BoundType boundType2) {
        AbstractC2013iLI abstractC2013iLIM6174IL;
        AbstractC2013iLI abstractC2013iLIILil;
        p016IiL.LlLI1.m416llL1ii(boundType);
        p016IiL.LlLI1.m416llL1ii(boundType2);
        BoundType boundType3 = BoundType.OPEN;
        if (boundType == boundType3) {
            abstractC2013iLIM6174IL = AbstractC2013iLI.ILil(c);
        } else {
            abstractC2013iLIM6174IL = AbstractC2013iLI.m6174IL(c);
        }
        if (boundType2 == boundType3) {
            abstractC2013iLIILil = AbstractC2013iLI.m6174IL(c2);
        } else {
            abstractC2013iLIILil = AbstractC2013iLI.ILil(c2);
        }
        return create(abstractC2013iLIM6174IL, abstractC2013iLIILil);
    }

    public static <C extends Comparable<?>> Range<C> singleton(C c) {
        return closed(c, c);
    }

    public Range<C> canonical(lIlIl lilil) {
        p016IiL.LlLI1.m416llL1ii(lilil);
        AbstractC2013iLI abstractC2013iLIIlil = this.lowerBound.Ilil(lilil);
        AbstractC2013iLI abstractC2013iLIIlil2 = this.upperBound.Ilil(lilil);
        if (abstractC2013iLIIlil == this.lowerBound && abstractC2013iLIIlil2 == this.upperBound) {
            return this;
        }
        return create(abstractC2013iLIIlil, abstractC2013iLIIlil2);
    }

    public boolean contains(C c) {
        p016IiL.LlLI1.m416llL1ii(c);
        if (this.lowerBound.ILL(c) && !this.upperBound.ILL(c)) {
            return true;
        }
        return false;
    }

    public boolean containsAll(Iterable<? extends C> iterable) {
        if (LllL.ILL(iterable)) {
            return true;
        }
        if (iterable instanceof SortedSet) {
            SortedSet sortedSet = (SortedSet) iterable;
            Comparator comparator = sortedSet.comparator();
            if (AbstractC2026llL1.m6249lLi1LL().equals(comparator) || comparator == null) {
                if (contains((Comparable) sortedSet.first()) && contains((Comparable) sortedSet.last())) {
                    return true;
                }
                return false;
            }
        }
        Iterator<? extends C> it = iterable.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }
}
