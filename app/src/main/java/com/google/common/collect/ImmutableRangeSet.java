package com.google.common.collect;

import com.google.common.collect.Ii11i;
import com.google.common.collect.ImmutableList;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.lang.Comparable;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.stream.Collector;
import p280LllL.L11I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class ImmutableRangeSet<C extends Comparable> extends AbstractC2003Ll1 implements Serializable {
    private transient ImmutableRangeSet<C> complement;
    private final transient ImmutableList<Range<C>> ranges;
    private static final ImmutableRangeSet<Comparable<?>> EMPTY = new ImmutableRangeSet<>(ImmutableList.of());
    private static final ImmutableRangeSet<Comparable<?>> ALL = new ImmutableRangeSet<>(ImmutableList.of(Range.all()));

    public static class I1I implements Serializable {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final ImmutableList f6682ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final lIlIl f6683;

        public Object readResolve() {
            return new ImmutableRangeSet(this.f6682ill).asSet(this.f6683);
        }

        public I1I(ImmutableList immutableList, lIlIl lilil) {
            this.f6682ill = immutableList;
            this.f6683 = lilil;
        }
    }

    public class IL1Iii extends ImmutableList {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final /* synthetic */ Range f6684L11;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public final /* synthetic */ ImmutableRangeSet f6685LlIl;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ int f6686ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ int f6687;

        @Override // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return true;
        }

        public IL1Iii(ImmutableRangeSet immutableRangeSet, int i, int i2, Range range) {
            this.f6686ill = i;
            this.f6687 = i2;
            this.f6684L11 = range;
            this.f6685LlIl = immutableRangeSet;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.List
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public Range get(int i) {
            p016IiL.LlLI1.Lil(i, this.f6686ill);
            return (i == 0 || i == this.f6686ill + (-1)) ? ((Range) this.f6685LlIl.ranges.get(i + this.f6687)).intersection(this.f6684L11) : (Range) this.f6685LlIl.ranges.get(i + this.f6687);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f6686ill;
        }

        @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection
        public Object writeReplace() {
            return super.writeReplace();
        }
    }

    public final class ILil extends ImmutableSortedSet {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final lIlIl f6689ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public transient Integer f6690;

        public class IL1Iii extends com.google.common.collect.I1I {

            /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
            public final Iterator f6692L11;

            /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
            public Iterator f6693LlIl = lILIlI.m6191IiL();

            public IL1Iii() {
                this.f6692L11 = ImmutableRangeSet.this.ranges.iterator();
            }

            @Override // com.google.common.collect.I1I
            /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public Comparable IL1Iii() {
                while (!this.f6693LlIl.hasNext()) {
                    if (!this.f6692L11.hasNext()) {
                        return (Comparable) ILil();
                    }
                    this.f6693LlIl = ContiguousSet.create((Range) this.f6692L11.next(), ILil.this.f6689ill).iterator();
                }
                return (Comparable) this.f6693LlIl.next();
            }
        }

        /* JADX INFO: renamed from: com.google.common.collect.ImmutableRangeSet$ILil$ILil, reason: collision with other inner class name */
        public class C0406ILil extends com.google.common.collect.I1I {

            /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
            public final Iterator f6695L11;

            /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
            public Iterator f6696LlIl = lILIlI.m6191IiL();

            public C0406ILil() {
                this.f6695L11 = ImmutableRangeSet.this.ranges.reverse().iterator();
            }

            @Override // com.google.common.collect.I1I
            /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public Comparable IL1Iii() {
                while (!this.f6696LlIl.hasNext()) {
                    if (!this.f6695L11.hasNext()) {
                        return (Comparable) ILil();
                    }
                    this.f6696LlIl = ContiguousSet.create((Range) this.f6695L11.next(), ILil.this.f6689ill).descendingIterator();
                }
                return (Comparable) this.f6696LlIl.next();
            }
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object obj) {
            if (obj == null) {
                return false;
            }
            try {
                return ImmutableRangeSet.this.contains((Comparable) obj);
            } catch (ClassCastException unused) {
                return false;
            }
        }

        public ILil(lIlIl lilil) {
            super(AbstractC2026llL1.m6249lLi1LL());
            this.f6689ill = lilil;
        }

        private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
            throw new InvalidObjectException("Use SerializedForm");
        }

        public ImmutableSortedSet I1I(Range range) {
            return ImmutableRangeSet.this.m6005subRangeSet(range).asSet(this.f6689ill);
        }

        @Override // com.google.common.collect.ImmutableSortedSet
        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public ImmutableSortedSet subSetImpl(Comparable comparable, boolean z, Comparable comparable2, boolean z2) {
            return (z || z2 || Range.compareOrThrow(comparable, comparable2) != 0) ? I1I(Range.range(comparable, BoundType.forBoolean(z), comparable2, BoundType.forBoolean(z2))) : ImmutableSortedSet.of();
        }

        @Override // com.google.common.collect.ImmutableSortedSet
        public ImmutableSortedSet createDescendingSet() {
            return new Ll1(this);
        }

        @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet
        public liIlil descendingIterator() {
            return new C0406ILil();
        }

        @Override // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return ImmutableRangeSet.this.ranges.isPartialView();
        }

        @Override // com.google.common.collect.ImmutableSortedSet, com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public liIlil iterator() {
            return new IL1Iii();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            Integer numValueOf = this.f6690;
            if (numValueOf == null) {
                liIlil it = ImmutableRangeSet.this.ranges.iterator();
                long size = 0;
                while (it.hasNext()) {
                    size += (long) ContiguousSet.create((Range) it.next(), this.f6689ill).size();
                    if (size >= 2147483647L) {
                        break;
                    }
                }
                numValueOf = Integer.valueOf(L11I.Lil(size));
                this.f6690 = numValueOf;
            }
            return numValueOf.intValue();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            return ImmutableRangeSet.this.ranges.toString();
        }

        @Override // com.google.common.collect.ImmutableSortedSet, com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
        public Object writeReplace() {
            return new I1I(ImmutableRangeSet.this.ranges, this.f6689ill);
        }

        @Override // com.google.common.collect.ImmutableSortedSet
        /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public ImmutableSortedSet headSetImpl(Comparable comparable, boolean z) {
            return I1I(Range.upTo(comparable, BoundType.forBoolean(z)));
        }

        @Override // com.google.common.collect.ImmutableSortedSet
        /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
        public ImmutableSortedSet tailSetImpl(Comparable comparable, boolean z) {
            return I1I(Range.downTo(comparable, BoundType.forBoolean(z)));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.ImmutableSortedSet
        public int indexOf(Object obj) {
            if (contains(obj)) {
                Objects.requireNonNull(obj);
                Comparable comparable = (Comparable) obj;
                liIlil it = ImmutableRangeSet.this.ranges.iterator();
                long size = 0;
                while (it.hasNext()) {
                    Range range = (Range) it.next();
                    if (range.contains(comparable)) {
                        return L11I.Lil(size + ((long) ContiguousSet.create(range, this.f6689ill).indexOf(comparable)));
                    }
                    size += (long) ContiguousSet.create(range, this.f6689ill).size();
                }
                throw new AssertionError("impossible");
            }
            return -1;
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.ImmutableRangeSet$I丨L, reason: invalid class name */
    public static class IL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final List f26545IL1Iii = LLIIllII.m6057IiL();

        public ImmutableRangeSet I1I() {
            ImmutableList.IL1Iii iL1Iii = new ImmutableList.IL1Iii(this.f26545IL1Iii.size());
            Collections.sort(this.f26545IL1Iii, Range.rangeLexOrdering());
            I1II i1iiIIi1 = lILIlI.iIi1(this.f26545IL1Iii.iterator());
            while (i1iiIIi1.hasNext()) {
                Range rangeSpan = (Range) i1iiIIi1.next();
                while (i1iiIIi1.hasNext()) {
                    Range<C> range = (Range) i1iiIIi1.peek();
                    if (rangeSpan.isConnected(range)) {
                        p016IiL.LlLI1.m414lIiI(rangeSpan.intersection(range).isEmpty(), "Overlapping ranges not permitted but found %s overlapping %s", rangeSpan, range);
                        rangeSpan = rangeSpan.span((Range) i1iiIIi1.next());
                    }
                }
                iL1Iii.IL1Iii(rangeSpan);
            }
            ImmutableList immutableListIlil = iL1Iii.Ilil();
            return immutableListIlil.isEmpty() ? ImmutableRangeSet.of() : (immutableListIlil.size() == 1 && ((Range) LllL.m6328il(immutableListIlil)).equals(Range.all())) ? ImmutableRangeSet.all() : new ImmutableRangeSet(immutableListIlil);
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public IL m6009IL(IL il2) {
            ILil(il2.f26545IL1Iii);
            return this;
        }

        public IL IL1Iii(Range range) {
            p016IiL.LlLI1.m411Ll1(!range.isEmpty(), "range must not be empty, but was %s", range);
            this.f26545IL1Iii.add(range);
            return this;
        }

        public IL ILil(Iterable iterable) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                IL1Iii((Range) it.next());
            }
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.ImmutableRangeSet$iI丨LLL1, reason: invalid class name */
    public static final class iILLL1 implements Serializable {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final ImmutableList f6697ill;

        public Object readResolve() {
            return this.f6697ill.isEmpty() ? ImmutableRangeSet.of() : this.f6697ill.equals(ImmutableList.of(Range.all())) ? ImmutableRangeSet.all() : new ImmutableRangeSet(this.f6697ill);
        }

        public iILLL1(ImmutableList immutableList) {
            this.f6697ill = immutableList;
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.ImmutableRangeSet$l丨Li1LL, reason: invalid class name */
    public final class lLi1LL extends ImmutableList {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final int f6698L11;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final boolean f6700ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final boolean f6701;

        @Override // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public lLi1LL() {
            boolean zHasLowerBound = ((Range) ImmutableRangeSet.this.ranges.get(0)).hasLowerBound();
            this.f6700ill = zHasLowerBound;
            boolean zHasUpperBound = ((Range) LllL.m6323iILLL1(ImmutableRangeSet.this.ranges)).hasUpperBound();
            this.f6701 = zHasUpperBound;
            int size = ImmutableRangeSet.this.ranges.size();
            size = zHasLowerBound ? size : size - 1;
            this.f6698L11 = zHasUpperBound ? size + 1 : size;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.List
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public Range get(int i) {
            p016IiL.LlLI1.Lil(i, this.f6698L11);
            return Range.create(this.f6700ill ? i == 0 ? AbstractC2013iLI.I1I() : ((Range) ImmutableRangeSet.this.ranges.get(i - 1)).upperBound : ((Range) ImmutableRangeSet.this.ranges.get(i)).upperBound, (this.f6701 && i == this.f6698L11 + (-1)) ? AbstractC2013iLI.IL1Iii() : ((Range) ImmutableRangeSet.this.ranges.get(i + (!this.f6700ill ? 1 : 0))).lowerBound);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f6698L11;
        }

        @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection
        public Object writeReplace() {
            return super.writeReplace();
        }
    }

    public ImmutableRangeSet(ImmutableList<Range<C>> immutableList) {
        this.ranges = immutableList;
    }

    public static <C extends Comparable> ImmutableRangeSet<C> copyOf(LiiLI liiLI) {
        p016IiL.LlLI1.m416llL1ii(liiLI);
        if (liiLI.isEmpty()) {
            return of();
        }
        if (liiLI.encloses(Range.all())) {
            return all();
        }
        if (liiLI instanceof ImmutableRangeSet) {
            ImmutableRangeSet<C> immutableRangeSet = (ImmutableRangeSet) liiLI;
            if (!immutableRangeSet.isPartialView()) {
                return immutableRangeSet;
            }
        }
        return new ImmutableRangeSet<>(ImmutableList.copyOf((Collection) liiLI.asRanges()));
    }

    public static <C extends Comparable> ImmutableRangeSet<C> of() {
        return EMPTY;
    }

    @Override // com.google.common.collect.AbstractC2003Ll1
    @Deprecated
    public void addAll(LiiLI liiLI) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.AbstractC2003Ll1
    public /* bridge */ /* synthetic */ boolean enclosesAll(LiiLI liiLI) {
        return super.enclosesAll(liiLI);
    }

    @Override // com.google.common.collect.AbstractC2003Ll1, com.google.common.collect.LiiLI
    @Deprecated
    public void removeAll(LiiLI liiLI) {
        throw new UnsupportedOperationException();
    }

    public static <C extends Comparable> ImmutableRangeSet<C> all() {
        return ALL;
    }

    public static <C extends Comparable<?>> IL builder() {
        return new IL();
    }

    private ImmutableList<Range<C>> intersectRanges(Range<C> range) {
        if (this.ranges.isEmpty() || range.isEmpty()) {
            return ImmutableList.of();
        }
        if (range.encloses(span())) {
            return this.ranges;
        }
        int iIL1Iii = range.hasLowerBound() ? Ii11i.IL1Iii(this.ranges, new LI1(), range.lowerBound, Ii11i.I1I.FIRST_AFTER, Ii11i.ILil.NEXT_HIGHER) : 0;
        int iIL1Iii2 = (range.hasUpperBound() ? Ii11i.IL1Iii(this.ranges, new IiILI(), range.upperBound, Ii11i.I1I.FIRST_PRESENT, Ii11i.ILil.NEXT_HIGHER) : this.ranges.size()) - iIL1Iii;
        return iIL1Iii2 == 0 ? ImmutableList.of() : new IL1Iii(this, iIL1Iii2, iIL1Iii, range);
    }

    public static <C extends Comparable> ImmutableRangeSet<C> of(Range<C> range) {
        p016IiL.LlLI1.m416llL1ii(range);
        return range.isEmpty() ? of() : range.equals(Range.all()) ? all() : new ImmutableRangeSet<>(ImmutableList.of(range));
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // com.google.common.collect.AbstractC2003Ll1
    @Deprecated
    public void add(Range<C> range) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.AbstractC2003Ll1
    @Deprecated
    public void addAll(Iterable<Range<C>> iterable) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: asDescendingSetOfRanges, reason: merged with bridge method [inline-methods] */
    public ImmutableSet<Range<C>> m6004asDescendingSetOfRanges() {
        return this.ranges.isEmpty() ? ImmutableSet.of() : new LIL1li(this.ranges.reverse(), Range.rangeLexOrdering().mo6166L11I());
    }

    @Override // com.google.common.collect.LiiLI
    public ImmutableSet<Range<C>> asRanges() {
        return this.ranges.isEmpty() ? ImmutableSet.of() : new LIL1li(this.ranges, Range.rangeLexOrdering());
    }

    @Override // com.google.common.collect.LiiLI
    public ImmutableRangeSet<C> complement() {
        ImmutableRangeSet<C> immutableRangeSet = this.complement;
        if (immutableRangeSet != null) {
            return immutableRangeSet;
        }
        if (this.ranges.isEmpty()) {
            ImmutableRangeSet<C> immutableRangeSetAll = all();
            this.complement = immutableRangeSetAll;
            return immutableRangeSetAll;
        }
        if (this.ranges.size() == 1 && this.ranges.get(0).equals(Range.all())) {
            ImmutableRangeSet<C> immutableRangeSetOf = of();
            this.complement = immutableRangeSetOf;
            return immutableRangeSetOf;
        }
        ImmutableRangeSet<C> immutableRangeSet2 = new ImmutableRangeSet<>(new lLi1LL(), this);
        this.complement = immutableRangeSet2;
        return immutableRangeSet2;
    }

    @Override // com.google.common.collect.AbstractC2003Ll1, com.google.common.collect.LiiLI
    public boolean encloses(Range<C> range) {
        int iILil = Ii11i.ILil(this.ranges, new IiILI(), range.lowerBound, AbstractC2026llL1.m6249lLi1LL(), Ii11i.I1I.ANY_PRESENT, Ii11i.ILil.NEXT_LOWER);
        return iILil != -1 && this.ranges.get(iILil).encloses(range);
    }

    @Override // com.google.common.collect.AbstractC2003Ll1
    public /* bridge */ /* synthetic */ boolean enclosesAll(Iterable iterable) {
        return super.enclosesAll(iterable);
    }

    public boolean intersects(Range<C> range) {
        int iILil = Ii11i.ILil(this.ranges, new IiILI(), range.lowerBound, AbstractC2026llL1.m6249lLi1LL(), Ii11i.I1I.ANY_PRESENT, Ii11i.ILil.NEXT_HIGHER);
        if (iILil < this.ranges.size() && this.ranges.get(iILil).isConnected(range) && !this.ranges.get(iILil).intersection(range).isEmpty()) {
            return true;
        }
        if (iILil <= 0) {
            return false;
        }
        int i = iILil - 1;
        return this.ranges.get(i).isConnected(range) && !this.ranges.get(i).intersection(range).isEmpty();
    }

    @Override // com.google.common.collect.AbstractC2003Ll1, com.google.common.collect.LiiLI
    public boolean isEmpty() {
        return this.ranges.isEmpty();
    }

    public boolean isPartialView() {
        return this.ranges.isPartialView();
    }

    @Override // com.google.common.collect.AbstractC2003Ll1
    public Range<C> rangeContaining(C c) {
        int iILil = Ii11i.ILil(this.ranges, new IiILI(), AbstractC2013iLI.m6174IL(c), AbstractC2026llL1.m6249lLi1LL(), Ii11i.I1I.ANY_PRESENT, Ii11i.ILil.NEXT_LOWER);
        if (iILil != -1) {
            Range<C> range = this.ranges.get(iILil);
            if (range.contains(c)) {
                return range;
            }
        }
        return null;
    }

    @Override // com.google.common.collect.AbstractC2003Ll1
    @Deprecated
    public void remove(Range<C> range) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.AbstractC2003Ll1
    @Deprecated
    public void removeAll(Iterable<Range<C>> iterable) {
        throw new UnsupportedOperationException();
    }

    public Range<C> span() {
        if (this.ranges.isEmpty()) {
            throw new NoSuchElementException();
        }
        return Range.create(this.ranges.get(0).lowerBound, this.ranges.get(r1.size() - 1).upperBound);
    }

    /* JADX INFO: renamed from: subRangeSet, reason: merged with bridge method [inline-methods] */
    public ImmutableRangeSet<C> m6005subRangeSet(Range<C> range) {
        if (!isEmpty()) {
            Range<C> rangeSpan = span();
            if (range.encloses(rangeSpan)) {
                return this;
            }
            if (range.isConnected(rangeSpan)) {
                return new ImmutableRangeSet<>(intersectRanges(range));
            }
        }
        return of();
    }

    public Object writeReplace() {
        return new iILLL1(this.ranges);
    }

    private ImmutableRangeSet(ImmutableList<Range<C>> immutableList, ImmutableRangeSet<C> immutableRangeSet) {
        this.ranges = immutableList;
        this.complement = immutableRangeSet;
    }

    public static <E extends Comparable<? super E>> Collector<Range<E>, ?, ImmutableRangeSet<E>> toImmutableRangeSet() {
        return IIi1II.LL1IL();
    }

    public static <C extends Comparable<?>> ImmutableRangeSet<C> unionOf(Iterable<Range<C>> iterable) {
        return copyOf(TreeRangeSet.create(iterable));
    }

    public ImmutableSortedSet<C> asSet(lIlIl lilil) {
        p016IiL.LlLI1.m416llL1ii(lilil);
        if (isEmpty()) {
            return ImmutableSortedSet.of();
        }
        Range<C> rangeCanonical = span().canonical(lilil);
        if (rangeCanonical.hasLowerBound()) {
            if (!rangeCanonical.hasUpperBound()) {
                try {
                    lilil.mo6209IL();
                } catch (NoSuchElementException unused) {
                    throw new IllegalArgumentException("Neither the DiscreteDomain nor this range set are bounded above");
                }
            }
            return new ILil(lilil);
        }
        throw new IllegalArgumentException("Neither the DiscreteDomain nor this range set are bounded below");
    }

    @Override // com.google.common.collect.AbstractC2003Ll1
    public /* bridge */ /* synthetic */ void clear() {
        super.clear();
    }

    @Override // com.google.common.collect.AbstractC2003Ll1
    public /* bridge */ /* synthetic */ boolean contains(Comparable comparable) {
        return super.contains(comparable);
    }

    public ImmutableRangeSet<C> difference(LiiLI liiLI) {
        TreeRangeSet treeRangeSetCreate = TreeRangeSet.create(this);
        treeRangeSetCreate.removeAll(liiLI);
        return copyOf(treeRangeSetCreate);
    }

    @Override // com.google.common.collect.AbstractC2003Ll1
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    public ImmutableRangeSet<C> intersection(LiiLI liiLI) {
        TreeRangeSet treeRangeSetCreate = TreeRangeSet.create(this);
        treeRangeSetCreate.removeAll(liiLI.complement());
        return copyOf(treeRangeSetCreate);
    }

    public ImmutableRangeSet<C> union(LiiLI liiLI) {
        return unionOf(LllL.m6319IL(asRanges(), liiLI.asRanges()));
    }

    public static <C extends Comparable<?>> ImmutableRangeSet<C> copyOf(Iterable<Range<C>> iterable) {
        return new IL().ILil(iterable).I1I();
    }
}
