package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.Objects;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class LlLl111l extends ContiguousSet {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final Range f6838ill;

    public class I1I extends IlILI {
        public I1I() {
        }

        @Override // com.google.common.collect.IlILI
        /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public ImmutableSortedSet IL1Iii() {
            return LlLl111l.this;
        }

        @Override // java.util.List
        /* JADX INFO: renamed from: I1I, reason: merged with bridge method [inline-methods] */
        public Comparable get(int i) {
            p016IiL.LlLI1.Lil(i, size());
            LlLl111l llLl111l = LlLl111l.this;
            return llLl111l.domain.mo6211iILLL1(llLl111l.first(), i);
        }

        @Override // com.google.common.collect.IlILI, com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection
        public Object writeReplace() {
            return super.writeReplace();
        }
    }

    public class IL1Iii extends lIiI {

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final Comparable f6841;

        public IL1Iii(Comparable comparable) {
            super(comparable);
            this.f6841 = LlLl111l.this.last();
        }

        @Override // com.google.common.collect.lIiI
        /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public Comparable IL1Iii(Comparable comparable) {
            if (LlLl111l.ILil(comparable, this.f6841)) {
                return null;
            }
            return LlLl111l.this.domain.mo6212lLi1LL(comparable);
        }
    }

    public class ILil extends lIiI {

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final Comparable f6843;

        public ILil(Comparable comparable) {
            super(comparable);
            this.f6843 = LlLl111l.this.first();
        }

        @Override // com.google.common.collect.lIiI
        /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public Comparable IL1Iii(Comparable comparable) {
            if (LlLl111l.ILil(comparable, this.f6843)) {
                return null;
            }
            return LlLl111l.this.domain.mo6210IiL(comparable);
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.LlLl111l$I丨L, reason: invalid class name */
    public static final class IL implements Serializable {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Range f6844ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final lIlIl f6845;

        public /* synthetic */ IL(Range range, lIlIl lilil, IL1Iii iL1Iii) {
            this(range, lilil);
        }

        public IL(Range range, lIlIl lilil) {
            this.f6844ill = range;
            this.f6845 = lilil;
        }

        private Object readResolve() {
            return new LlLl111l(this.f6844ill, this.f6845);
        }
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            return this.f6838ill.contains((Comparable) obj);
        } catch (ClassCastException unused) {
            return false;
        }
    }

    @Override // com.google.common.collect.ImmutableSet, java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof LlLl111l) {
            LlLl111l llLl111l = (LlLl111l) obj;
            if (this.domain.equals(llLl111l.domain)) {
                return first().equals(llLl111l.first()) && last().equals(llLl111l.last());
            }
        }
        return super.equals(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return false;
    }

    @Override // com.google.common.collect.ImmutableCollection
    public boolean isPartialView() {
        return false;
    }

    @Override // com.google.common.collect.ContiguousSet
    public Range range() {
        BoundType boundType = BoundType.CLOSED;
        return range(boundType, boundType);
    }

    public static boolean ILil(Comparable comparable, Comparable comparable2) {
        return comparable2 != null && Range.compareOrThrow(comparable, comparable2) == 0;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.SortedSet
    /* JADX INFO: renamed from: I1I, reason: merged with bridge method [inline-methods] */
    public Comparable first() {
        Comparable comparableMo6177Ll1 = this.f6838ill.lowerBound.mo6177Ll1(this.domain);
        Objects.requireNonNull(comparableMo6177Ll1);
        return comparableMo6177Ll1;
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.SortedSet
    /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
    public Comparable last() {
        Comparable comparableMo6182il = this.f6838ill.upperBound.mo6182il(this.domain);
        Objects.requireNonNull(comparableMo6182il);
        return comparableMo6182il;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final ContiguousSet m6103IL(Range range) {
        return this.f6838ill.isConnected(range) ? ContiguousSet.create(this.f6838ill.intersection(range), this.domain) : new iIIi1(this.domain);
    }

    @Override // com.google.common.collect.ImmutableSet
    public ImmutableList createAsList() {
        return this.domain.f6988ill ? new I1I() : super.createAsList();
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet
    public liIlil descendingIterator() {
        return new ILil(last());
    }

    @Override // com.google.common.collect.ContiguousSet, com.google.common.collect.ImmutableSortedSet
    public ContiguousSet headSetImpl(Comparable comparable, boolean z) {
        return m6103IL(Range.upTo(comparable, BoundType.forBoolean(z)));
    }

    @Override // com.google.common.collect.ImmutableSortedSet, com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public liIlil iterator() {
        return new IL1Iii(first());
    }

    @Override // com.google.common.collect.ContiguousSet
    public Range range(BoundType boundType, BoundType boundType2) {
        return Range.create(this.f6838ill.lowerBound.Lil(boundType, this.domain), this.f6838ill.upperBound.LlLI1(boundType2, this.domain));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        long jIL1Iii = this.domain.IL1Iii(first(), last());
        if (jIL1Iii >= 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return ((int) jIL1Iii) + 1;
    }

    @Override // com.google.common.collect.ContiguousSet, com.google.common.collect.ImmutableSortedSet
    public ContiguousSet subSetImpl(Comparable comparable, boolean z, Comparable comparable2, boolean z2) {
        return (comparable.compareTo(comparable2) != 0 || z || z2) ? m6103IL(Range.range(comparable, BoundType.forBoolean(z), comparable2, BoundType.forBoolean(z2))) : new iIIi1(this.domain);
    }

    @Override // com.google.common.collect.ContiguousSet, com.google.common.collect.ImmutableSortedSet
    public ContiguousSet tailSetImpl(Comparable comparable, boolean z) {
        return m6103IL(Range.downTo(comparable, BoundType.forBoolean(z)));
    }

    @Override // com.google.common.collect.ContiguousSet, com.google.common.collect.ImmutableSortedSet, com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
    public Object writeReplace() {
        return new IL(this.f6838ill, this.domain, null);
    }

    public LlLl111l(Range range, lIlIl lilil) {
        super(lilil);
        this.f6838ill = range;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        return L1li1.IL1Iii(this, collection);
    }

    @Override // com.google.common.collect.ImmutableSet, java.util.Collection, java.util.Set
    public int hashCode() {
        return AbstractC2021liIi.m6223IL(this);
    }

    @Override // com.google.common.collect.ImmutableSortedSet
    public int indexOf(Object obj) {
        if (!contains(obj)) {
            return -1;
        }
        Objects.requireNonNull(obj);
        return (int) this.domain.IL1Iii(first(), (Comparable) obj);
    }

    @Override // com.google.common.collect.ContiguousSet
    public ContiguousSet intersection(ContiguousSet contiguousSet) {
        p016IiL.LlLI1.m416llL1ii(contiguousSet);
        p016IiL.LlLI1.m409IL(this.domain.equals(contiguousSet.domain));
        if (contiguousSet.isEmpty()) {
            return contiguousSet;
        }
        Comparable comparable = (Comparable) AbstractC2026llL1.m6249lLi1LL().mo6164IL(first(), (Comparable) contiguousSet.first());
        Comparable comparable2 = (Comparable) AbstractC2026llL1.m6249lLi1LL().Ilil(last(), (Comparable) contiguousSet.last());
        if (comparable.compareTo(comparable2) <= 0) {
            return ContiguousSet.create(Range.closed(comparable, comparable2), this.domain);
        }
        return new iIIi1(this.domain);
    }
}
