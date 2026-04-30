package com.google.common.collect;

import java.io.Serializable;
import java.lang.Comparable;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class TreeRangeSet<C extends Comparable<?>> extends AbstractC2003Ll1 implements Serializable {
    private transient Set<Range<C>> asDescendingSetOfRanges;
    private transient Set<Range<C>> asRanges;
    private transient LiiLI complement;
    final NavigableMap<AbstractC2013iLI, Range<C>> rangesByLowerBound;

    public final class I1I extends TreeRangeSet {
        public I1I() {
            super(new IL(TreeRangeSet.this.rangesByLowerBound));
        }

        @Override // com.google.common.collect.TreeRangeSet, com.google.common.collect.AbstractC2003Ll1
        public void add(Range range) {
            TreeRangeSet.this.remove(range);
        }

        @Override // com.google.common.collect.TreeRangeSet, com.google.common.collect.LiiLI
        public LiiLI complement() {
            return TreeRangeSet.this;
        }

        @Override // com.google.common.collect.TreeRangeSet, com.google.common.collect.AbstractC2003Ll1
        public boolean contains(Comparable comparable) {
            return !TreeRangeSet.this.contains(comparable);
        }

        @Override // com.google.common.collect.TreeRangeSet, com.google.common.collect.AbstractC2003Ll1
        public void remove(Range range) {
            TreeRangeSet.this.add(range);
        }
    }

    public final class ILil extends AbstractC2031IiIi implements Set {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Collection f6894ill;

        public ILil(Collection collection) {
            this.f6894ill = collection;
        }

        @Override // com.google.common.collect.AbstractC2015iLl
        public Collection delegate() {
            return this.f6894ill;
        }

        @Override // java.util.Collection, java.util.Set
        public boolean equals(Object obj) {
            return AbstractC2021liIi.IL1Iii(this, obj);
        }

        @Override // java.util.Collection, java.util.Set
        public int hashCode() {
            return AbstractC2021liIi.m6223IL(this);
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.TreeRangeSet$I丨L, reason: invalid class name */
    public static final class IL extends ILL {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final Range f6896L11;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final NavigableMap f6897ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final NavigableMap f6898;

        /* JADX INFO: renamed from: com.google.common.collect.TreeRangeSet$I丨L$IL1Iii */
        public class IL1Iii extends com.google.common.collect.I1I {

            /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
            public final /* synthetic */ I1II f6899IIiI;

            /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
            public AbstractC2013iLI f6900L11;

            /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
            public final /* synthetic */ AbstractC2013iLI f6901LlIl;

            /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
            public final /* synthetic */ IL f6902lliiI1;

            public IL1Iii(IL il2, AbstractC2013iLI abstractC2013iLI, I1II i1ii) {
                this.f6901LlIl = abstractC2013iLI;
                this.f6899IIiI = i1ii;
                this.f6902lliiI1 = il2;
                this.f6900L11 = abstractC2013iLI;
            }

            @Override // com.google.common.collect.I1I
            /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public Map.Entry IL1Iii() {
                Range rangeCreate;
                if (this.f6902lliiI1.f6896L11.upperBound.ILL(this.f6900L11) || this.f6900L11 == AbstractC2013iLI.IL1Iii()) {
                    return (Map.Entry) ILil();
                }
                if (this.f6899IIiI.hasNext()) {
                    Range range = (Range) this.f6899IIiI.next();
                    rangeCreate = Range.create(this.f6900L11, range.lowerBound);
                    this.f6900L11 = range.upperBound;
                } else {
                    rangeCreate = Range.create(this.f6900L11, AbstractC2013iLI.IL1Iii());
                    this.f6900L11 = AbstractC2013iLI.IL1Iii();
                }
                return I1LilL.m5832L11I(rangeCreate.lowerBound, rangeCreate);
            }
        }

        /* JADX INFO: renamed from: com.google.common.collect.TreeRangeSet$I丨L$ILil */
        public class ILil extends com.google.common.collect.I1I {

            /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
            public final /* synthetic */ I1II f6903IIiI;

            /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
            public AbstractC2013iLI f6904L11;

            /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
            public final /* synthetic */ AbstractC2013iLI f6905LlIl;

            /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
            public final /* synthetic */ IL f6906lliiI1;

            public ILil(IL il2, AbstractC2013iLI abstractC2013iLI, I1II i1ii) {
                this.f6905LlIl = abstractC2013iLI;
                this.f6903IIiI = i1ii;
                this.f6906lliiI1 = il2;
                this.f6904L11 = abstractC2013iLI;
            }

            @Override // com.google.common.collect.I1I
            /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public Map.Entry IL1Iii() {
                if (this.f6904L11 == AbstractC2013iLI.I1I()) {
                    return (Map.Entry) ILil();
                }
                if (this.f6903IIiI.hasNext()) {
                    Range range = (Range) this.f6903IIiI.next();
                    Range rangeCreate = Range.create(range.upperBound, this.f6904L11);
                    this.f6904L11 = range.lowerBound;
                    if (this.f6906lliiI1.f6896L11.lowerBound.ILL(rangeCreate.lowerBound)) {
                        return I1LilL.m5832L11I(rangeCreate.lowerBound, rangeCreate);
                    }
                } else if (this.f6906lliiI1.f6896L11.lowerBound.ILL(AbstractC2013iLI.I1I())) {
                    Range rangeCreate2 = Range.create(AbstractC2013iLI.I1I(), this.f6904L11);
                    this.f6904L11 = AbstractC2013iLI.I1I();
                    return I1LilL.m5832L11I(AbstractC2013iLI.I1I(), rangeCreate2);
                }
                return (Map.Entry) ILil();
            }
        }

        public IL(NavigableMap navigableMap) {
            this(navigableMap, Range.all());
        }

        public IL(NavigableMap navigableMap, Range range) {
            this.f6897ill = navigableMap;
            this.f6898 = new lLi1LL(navigableMap);
            this.f6896L11 = range;
        }

        @Override // com.google.common.collect.I1LilL.lIiI
        public Iterator IL1Iii() {
            Collection collectionValues;
            AbstractC2013iLI abstractC2013iLII1I;
            if (this.f6896L11.hasLowerBound()) {
                collectionValues = this.f6898.tailMap((AbstractC2013iLI) this.f6896L11.lowerEndpoint(), this.f6896L11.lowerBoundType() == BoundType.CLOSED).values();
            } else {
                collectionValues = this.f6898.values();
            }
            I1II i1iiIIi1 = lILIlI.iIi1(collectionValues.iterator());
            if (this.f6896L11.contains(AbstractC2013iLI.I1I()) && (!i1iiIIi1.hasNext() || ((Range) i1iiIIi1.peek()).lowerBound != AbstractC2013iLI.I1I())) {
                abstractC2013iLII1I = AbstractC2013iLI.I1I();
            } else {
                if (!i1iiIIi1.hasNext()) {
                    return lILIlI.m6191IiL();
                }
                abstractC2013iLII1I = ((Range) i1iiIIi1.next()).upperBound;
            }
            return new IL1Iii(this, abstractC2013iLII1I, i1iiIIi1);
        }

        @Override // com.google.common.collect.ILL
        public Iterator ILil() {
            AbstractC2013iLI abstractC2013iLI;
            I1II i1iiIIi1 = lILIlI.iIi1(this.f6898.headMap(this.f6896L11.hasUpperBound() ? (AbstractC2013iLI) this.f6896L11.upperEndpoint() : AbstractC2013iLI.IL1Iii(), this.f6896L11.hasUpperBound() && this.f6896L11.upperBoundType() == BoundType.CLOSED).descendingMap().values().iterator());
            if (i1iiIIi1.hasNext()) {
                abstractC2013iLI = ((Range) i1iiIIi1.peek()).upperBound == AbstractC2013iLI.IL1Iii() ? ((Range) i1iiIIi1.next()).lowerBound : (AbstractC2013iLI) this.f6897ill.higherKey(((Range) i1iiIIi1.peek()).upperBound);
            } else {
                if (!this.f6896L11.contains(AbstractC2013iLI.I1I()) || this.f6897ill.containsKey(AbstractC2013iLI.I1I())) {
                    return lILIlI.m6191IiL();
                }
                abstractC2013iLI = (AbstractC2013iLI) this.f6897ill.higherKey(AbstractC2013iLI.I1I());
            }
            return new ILil(this, (AbstractC2013iLI) p016IiL.ILL.IL1Iii(abstractC2013iLI, AbstractC2013iLI.IL1Iii()), i1iiIIi1);
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Range get(Object obj) {
            if (obj instanceof AbstractC2013iLI) {
                try {
                    AbstractC2013iLI abstractC2013iLI = (AbstractC2013iLI) obj;
                    Map.Entry entryFirstEntry = tailMap(abstractC2013iLI, true).firstEntry();
                    if (entryFirstEntry != null && ((AbstractC2013iLI) entryFirstEntry.getKey()).equals(abstractC2013iLI)) {
                        return (Range) entryFirstEntry.getValue();
                    }
                } catch (ClassCastException unused) {
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public final NavigableMap m6147iILLL1(Range range) {
            if (!this.f6896L11.isConnected(range)) {
                return ImmutableSortedMap.of();
            }
            return new IL(this.f6897ill, range.intersection(this.f6896L11));
        }

        @Override // java.util.NavigableMap
        /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
        public NavigableMap headMap(AbstractC2013iLI abstractC2013iLI, boolean z) {
            return m6147iILLL1(Range.upTo(abstractC2013iLI, BoundType.forBoolean(z)));
        }

        @Override // java.util.NavigableMap
        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public NavigableMap tailMap(AbstractC2013iLI abstractC2013iLI, boolean z) {
            return m6147iILLL1(Range.downTo(abstractC2013iLI, BoundType.forBoolean(z)));
        }

        @Override // java.util.SortedMap
        public Comparator comparator() {
            return AbstractC2026llL1.m6249lLi1LL();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            if (get(obj) != null) {
                return true;
            }
            return false;
        }

        @Override // java.util.NavigableMap
        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public NavigableMap subMap(AbstractC2013iLI abstractC2013iLI, boolean z, AbstractC2013iLI abstractC2013iLI2, boolean z2) {
            return m6147iILLL1(Range.range(abstractC2013iLI, BoundType.forBoolean(z), abstractC2013iLI2, BoundType.forBoolean(z2)));
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return lILIlI.m6203l(IL1Iii());
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.TreeRangeSet$I丨iL, reason: invalid class name */
    public static final class IiL extends ILL {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final NavigableMap f6907L11;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public final NavigableMap f6908LlIl;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Range f6909ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final Range f6910;

        /* JADX INFO: renamed from: com.google.common.collect.TreeRangeSet$I丨iL$IL1Iii */
        public class IL1Iii extends com.google.common.collect.I1I {

            /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
            public final /* synthetic */ IiL f6911IIiI;

            /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
            public final /* synthetic */ Iterator f6912L11;

            /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
            public final /* synthetic */ AbstractC2013iLI f6913LlIl;

            public IL1Iii(IiL iiL, Iterator it, AbstractC2013iLI abstractC2013iLI) {
                this.f6912L11 = it;
                this.f6913LlIl = abstractC2013iLI;
                this.f6911IIiI = iiL;
            }

            @Override // com.google.common.collect.I1I
            /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public Map.Entry IL1Iii() {
                if (!this.f6912L11.hasNext()) {
                    return (Map.Entry) ILil();
                }
                Range range = (Range) this.f6912L11.next();
                if (this.f6913LlIl.ILL(range.lowerBound)) {
                    return (Map.Entry) ILil();
                }
                Range rangeIntersection = range.intersection(this.f6911IIiI.f6910);
                return I1LilL.m5832L11I(rangeIntersection.lowerBound, rangeIntersection);
            }
        }

        /* JADX INFO: renamed from: com.google.common.collect.TreeRangeSet$I丨iL$ILil */
        public class ILil extends com.google.common.collect.I1I {

            /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
            public final /* synthetic */ Iterator f6914L11;

            /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
            public final /* synthetic */ IiL f6915LlIl;

            public ILil(IiL iiL, Iterator it) {
                this.f6914L11 = it;
                this.f6915LlIl = iiL;
            }

            @Override // com.google.common.collect.I1I
            /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public Map.Entry IL1Iii() {
                if (!this.f6914L11.hasNext()) {
                    return (Map.Entry) ILil();
                }
                Range range = (Range) this.f6914L11.next();
                if (this.f6915LlIl.f6910.lowerBound.compareTo(range.upperBound) >= 0) {
                    return (Map.Entry) ILil();
                }
                Range rangeIntersection = range.intersection(this.f6915LlIl.f6910);
                return this.f6915LlIl.f6909ill.contains(rangeIntersection.lowerBound) ? I1LilL.m5832L11I(rangeIntersection.lowerBound, rangeIntersection) : (Map.Entry) ILil();
            }
        }

        public IiL(Range range, Range range2, NavigableMap navigableMap) {
            this.f6909ill = (Range) p016IiL.LlLI1.m416llL1ii(range);
            this.f6910 = (Range) p016IiL.LlLI1.m416llL1ii(range2);
            this.f6907L11 = (NavigableMap) p016IiL.LlLI1.m416llL1ii(navigableMap);
            this.f6908LlIl = new lLi1LL(navigableMap);
        }

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        private NavigableMap m6152IiL(Range range) {
            return !range.isConnected(this.f6909ill) ? ImmutableSortedMap.of() : new IiL(this.f6909ill.intersection(range), this.f6910, this.f6907L11);
        }

        @Override // com.google.common.collect.I1LilL.lIiI
        public Iterator IL1Iii() {
            Iterator it;
            if (this.f6910.isEmpty()) {
                return lILIlI.m6191IiL();
            }
            if (this.f6909ill.upperBound.ILL(this.f6910.lowerBound)) {
                return lILIlI.m6191IiL();
            }
            if (this.f6909ill.lowerBound.ILL(this.f6910.lowerBound)) {
                it = this.f6908LlIl.tailMap(this.f6910.lowerBound, false).values().iterator();
            } else {
                it = this.f6907L11.tailMap((AbstractC2013iLI) this.f6909ill.lowerBound.mo6178L11I(), this.f6909ill.lowerBoundType() == BoundType.CLOSED).values().iterator();
            }
            return new IL1Iii(this, it, (AbstractC2013iLI) AbstractC2026llL1.m6249lLi1LL().Ilil(this.f6909ill.upperBound, AbstractC2013iLI.m6174IL(this.f6910.upperBound)));
        }

        @Override // com.google.common.collect.ILL
        public Iterator ILil() {
            if (this.f6910.isEmpty()) {
                return lILIlI.m6191IiL();
            }
            AbstractC2013iLI abstractC2013iLI = (AbstractC2013iLI) AbstractC2026llL1.m6249lLi1LL().Ilil(this.f6909ill.upperBound, AbstractC2013iLI.m6174IL(this.f6910.upperBound));
            return new ILil(this, this.f6907L11.headMap((AbstractC2013iLI) abstractC2013iLI.mo6178L11I(), abstractC2013iLI.mo6175ILl() == BoundType.CLOSED).descendingMap().values().iterator());
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
        public Range get(Object obj) {
            if (obj instanceof AbstractC2013iLI) {
                try {
                    AbstractC2013iLI abstractC2013iLI = (AbstractC2013iLI) obj;
                    if (this.f6909ill.contains(abstractC2013iLI) && abstractC2013iLI.compareTo(this.f6910.lowerBound) >= 0 && abstractC2013iLI.compareTo(this.f6910.upperBound) < 0) {
                        if (abstractC2013iLI.equals(this.f6910.lowerBound)) {
                            Range range = (Range) I1LilL.m5843(this.f6907L11.floorEntry(abstractC2013iLI));
                            if (range != null && range.upperBound.compareTo(this.f6910.lowerBound) > 0) {
                                return range.intersection(this.f6910);
                            }
                        } else {
                            Range range2 = (Range) this.f6907L11.get(abstractC2013iLI);
                            if (range2 != null) {
                                return range2.intersection(this.f6910);
                            }
                        }
                    }
                } catch (ClassCastException unused) {
                }
            }
            return null;
        }

        @Override // java.util.NavigableMap
        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public NavigableMap tailMap(AbstractC2013iLI abstractC2013iLI, boolean z) {
            return m6152IiL(Range.downTo(abstractC2013iLI, BoundType.forBoolean(z)));
        }

        @Override // java.util.SortedMap
        public Comparator comparator() {
            return AbstractC2026llL1.m6249lLi1LL();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            if (get(obj) != null) {
                return true;
            }
            return false;
        }

        @Override // java.util.NavigableMap
        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public NavigableMap subMap(AbstractC2013iLI abstractC2013iLI, boolean z, AbstractC2013iLI abstractC2013iLI2, boolean z2) {
            return m6152IiL(Range.range(abstractC2013iLI, BoundType.forBoolean(z), abstractC2013iLI2, BoundType.forBoolean(z2)));
        }

        @Override // java.util.NavigableMap
        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public NavigableMap headMap(AbstractC2013iLI abstractC2013iLI, boolean z) {
            return m6152IiL(Range.upTo(abstractC2013iLI, BoundType.forBoolean(z)));
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return lILIlI.m6203l(IL1Iii());
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.TreeRangeSet$iI丨LLL1, reason: invalid class name */
    public final class iILLL1 extends TreeRangeSet {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Range f6916ill;

        /* JADX WARN: Illegal instructions before constructor call */
        public iILLL1(Range range) {
            super(new IiL(Range.all(), range, TreeRangeSet.this.rangesByLowerBound));
            this.f6916ill = range;
        }

        @Override // com.google.common.collect.TreeRangeSet, com.google.common.collect.AbstractC2003Ll1
        public void add(Range range) {
            p016IiL.LlLI1.m414lIiI(this.f6916ill.encloses(range), "Cannot add range %s to subRangeSet(%s)", range, this.f6916ill);
            TreeRangeSet.this.add(range);
        }

        @Override // com.google.common.collect.TreeRangeSet, com.google.common.collect.AbstractC2003Ll1
        public void clear() {
            TreeRangeSet.this.remove(this.f6916ill);
        }

        @Override // com.google.common.collect.TreeRangeSet, com.google.common.collect.AbstractC2003Ll1
        public boolean contains(Comparable comparable) {
            return this.f6916ill.contains(comparable) && TreeRangeSet.this.contains(comparable);
        }

        @Override // com.google.common.collect.TreeRangeSet, com.google.common.collect.AbstractC2003Ll1, com.google.common.collect.LiiLI
        public boolean encloses(Range range) {
            Range rangeRangeEnclosing;
            return (this.f6916ill.isEmpty() || !this.f6916ill.encloses(range) || (rangeRangeEnclosing = TreeRangeSet.this.rangeEnclosing(range)) == null || rangeRangeEnclosing.intersection(this.f6916ill).isEmpty()) ? false : true;
        }

        @Override // com.google.common.collect.TreeRangeSet, com.google.common.collect.AbstractC2003Ll1
        public Range rangeContaining(Comparable comparable) {
            Range<C> rangeRangeContaining;
            if (this.f6916ill.contains(comparable) && (rangeRangeContaining = TreeRangeSet.this.rangeContaining(comparable)) != null) {
                return rangeRangeContaining.intersection(this.f6916ill);
            }
            return null;
        }

        @Override // com.google.common.collect.TreeRangeSet, com.google.common.collect.AbstractC2003Ll1
        public void remove(Range range) {
            if (range.isConnected(this.f6916ill)) {
                TreeRangeSet.this.remove(range.intersection(this.f6916ill));
            }
        }

        @Override // com.google.common.collect.TreeRangeSet
        public LiiLI subRangeSet(Range range) {
            return range.encloses(this.f6916ill) ? this : range.isConnected(this.f6916ill) ? new iILLL1(this.f6916ill.intersection(range)) : ImmutableRangeSet.of();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.TreeRangeSet$l丨Li1LL, reason: invalid class name */
    public static final class lLi1LL extends ILL {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final NavigableMap f6918ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final Range f6919;

        /* JADX INFO: renamed from: com.google.common.collect.TreeRangeSet$l丨Li1LL$IL1Iii */
        public class IL1Iii extends com.google.common.collect.I1I {

            /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
            public final /* synthetic */ Iterator f6920L11;

            /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
            public final /* synthetic */ lLi1LL f6921LlIl;

            public IL1Iii(lLi1LL lli1ll, Iterator it) {
                this.f6920L11 = it;
                this.f6921LlIl = lli1ll;
            }

            @Override // com.google.common.collect.I1I
            /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public Map.Entry IL1Iii() {
                if (!this.f6920L11.hasNext()) {
                    return (Map.Entry) ILil();
                }
                Range range = (Range) this.f6920L11.next();
                return this.f6921LlIl.f6919.upperBound.ILL(range.upperBound) ? (Map.Entry) ILil() : I1LilL.m5832L11I(range.upperBound, range);
            }
        }

        /* JADX INFO: renamed from: com.google.common.collect.TreeRangeSet$l丨Li1LL$ILil */
        public class ILil extends com.google.common.collect.I1I {

            /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
            public final /* synthetic */ I1II f6922L11;

            /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
            public final /* synthetic */ lLi1LL f6923LlIl;

            public ILil(lLi1LL lli1ll, I1II i1ii) {
                this.f6922L11 = i1ii;
                this.f6923LlIl = lli1ll;
            }

            @Override // com.google.common.collect.I1I
            /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public Map.Entry IL1Iii() {
                if (!this.f6922L11.hasNext()) {
                    return (Map.Entry) ILil();
                }
                Range range = (Range) this.f6922L11.next();
                return this.f6923LlIl.f6919.lowerBound.ILL(range.upperBound) ? I1LilL.m5832L11I(range.upperBound, range) : (Map.Entry) ILil();
            }
        }

        public lLi1LL(NavigableMap navigableMap) {
            this.f6918ill = navigableMap;
            this.f6919 = Range.all();
        }

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        private NavigableMap m6158iILLL1(Range range) {
            return range.isConnected(this.f6919) ? new lLi1LL(this.f6918ill, range.intersection(this.f6919)) : ImmutableSortedMap.of();
        }

        @Override // com.google.common.collect.I1LilL.lIiI
        public Iterator IL1Iii() {
            Map.Entry entryLowerEntry;
            Iterator it = (this.f6919.hasLowerBound() && (entryLowerEntry = this.f6918ill.lowerEntry((AbstractC2013iLI) this.f6919.lowerEndpoint())) != null) ? this.f6919.lowerBound.ILL(((Range) entryLowerEntry.getValue()).upperBound) ? this.f6918ill.tailMap((AbstractC2013iLI) entryLowerEntry.getKey(), true).values().iterator() : this.f6918ill.tailMap((AbstractC2013iLI) this.f6919.lowerEndpoint(), true).values().iterator() : this.f6918ill.values().iterator();
            return new IL1Iii(this, it);
        }

        @Override // com.google.common.collect.ILL
        public Iterator ILil() {
            I1II i1iiIIi1 = lILIlI.iIi1((this.f6919.hasUpperBound() ? this.f6918ill.headMap((AbstractC2013iLI) this.f6919.upperEndpoint(), false).descendingMap().values() : this.f6918ill.descendingMap().values()).iterator());
            if (i1iiIIi1.hasNext() && this.f6919.upperBound.ILL(((Range) i1iiIIi1.peek()).upperBound)) {
                i1iiIIi1.next();
            }
            return new ILil(this, i1iiIIi1);
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Range get(Object obj) {
            Map.Entry entryLowerEntry;
            if (obj instanceof AbstractC2013iLI) {
                try {
                    AbstractC2013iLI abstractC2013iLI = (AbstractC2013iLI) obj;
                    if (this.f6919.contains(abstractC2013iLI) && (entryLowerEntry = this.f6918ill.lowerEntry(abstractC2013iLI)) != null && ((Range) entryLowerEntry.getValue()).upperBound.equals(abstractC2013iLI)) {
                        return (Range) entryLowerEntry.getValue();
                    }
                } catch (ClassCastException unused) {
                }
            }
            return null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean isEmpty() {
            return this.f6919.equals(Range.all()) ? this.f6918ill.isEmpty() : !IL1Iii().hasNext();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.f6919.equals(Range.all()) ? this.f6918ill.size() : lILIlI.m6203l(IL1Iii());
        }

        @Override // java.util.NavigableMap
        /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
        public NavigableMap headMap(AbstractC2013iLI abstractC2013iLI, boolean z) {
            return m6158iILLL1(Range.upTo(abstractC2013iLI, BoundType.forBoolean(z)));
        }

        @Override // java.util.NavigableMap
        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public NavigableMap tailMap(AbstractC2013iLI abstractC2013iLI, boolean z) {
            return m6158iILLL1(Range.downTo(abstractC2013iLI, BoundType.forBoolean(z)));
        }

        @Override // java.util.SortedMap
        public Comparator comparator() {
            return AbstractC2026llL1.m6249lLi1LL();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            if (get(obj) != null) {
                return true;
            }
            return false;
        }

        @Override // java.util.NavigableMap
        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public NavigableMap subMap(AbstractC2013iLI abstractC2013iLI, boolean z, AbstractC2013iLI abstractC2013iLI2, boolean z2) {
            return m6158iILLL1(Range.range(abstractC2013iLI, BoundType.forBoolean(z), abstractC2013iLI2, BoundType.forBoolean(z2)));
        }

        public lLi1LL(NavigableMap navigableMap, Range range) {
            this.f6918ill = navigableMap;
            this.f6919 = range;
        }
    }

    public static <C extends Comparable<?>> TreeRangeSet<C> create() {
        return new TreeRangeSet<>(new TreeMap());
    }

    @Override // com.google.common.collect.AbstractC2003Ll1
    public /* bridge */ /* synthetic */ void addAll(LiiLI liiLI) {
        super.addAll(liiLI);
    }

    @Override // com.google.common.collect.AbstractC2003Ll1
    public /* bridge */ /* synthetic */ boolean enclosesAll(LiiLI liiLI) {
        return super.enclosesAll(liiLI);
    }

    @Override // com.google.common.collect.AbstractC2003Ll1, com.google.common.collect.LiiLI
    public /* bridge */ /* synthetic */ void removeAll(LiiLI liiLI) {
        super.removeAll(liiLI);
    }

    private TreeRangeSet(NavigableMap<AbstractC2013iLI, Range<C>> navigableMap) {
        this.rangesByLowerBound = navigableMap;
    }

    public static <C extends Comparable<?>> TreeRangeSet<C> create(LiiLI liiLI) {
        TreeRangeSet<C> treeRangeSetCreate = create();
        treeRangeSetCreate.addAll(liiLI);
        return treeRangeSetCreate;
    }

    @Override // com.google.common.collect.AbstractC2003Ll1
    public /* bridge */ /* synthetic */ void addAll(Iterable iterable) {
        super.addAll(iterable);
    }

    public Set<Range<C>> asDescendingSetOfRanges() {
        Set<Range<C>> set = this.asDescendingSetOfRanges;
        if (set != null) {
            return set;
        }
        ILil iLil = new ILil(this.rangesByLowerBound.descendingMap().values());
        this.asDescendingSetOfRanges = iLil;
        return iLil;
    }

    @Override // com.google.common.collect.LiiLI
    public Set<Range<C>> asRanges() {
        Set<Range<C>> set = this.asRanges;
        if (set != null) {
            return set;
        }
        ILil iLil = new ILil(this.rangesByLowerBound.values());
        this.asRanges = iLil;
        return iLil;
    }

    @Override // com.google.common.collect.LiiLI
    public LiiLI complement() {
        LiiLI liiLI = this.complement;
        if (liiLI != null) {
            return liiLI;
        }
        I1I i1i = new I1I();
        this.complement = i1i;
        return i1i;
    }

    @Override // com.google.common.collect.AbstractC2003Ll1
    public /* bridge */ /* synthetic */ boolean enclosesAll(Iterable iterable) {
        return super.enclosesAll(iterable);
    }

    @Override // com.google.common.collect.AbstractC2003Ll1
    public /* bridge */ /* synthetic */ void removeAll(Iterable iterable) {
        super.removeAll(iterable);
    }

    public Range<C> span() {
        Map.Entry<AbstractC2013iLI, Range<C>> entryFirstEntry = this.rangesByLowerBound.firstEntry();
        Map.Entry<AbstractC2013iLI, Range<C>> entryLastEntry = this.rangesByLowerBound.lastEntry();
        if (entryFirstEntry == null || entryLastEntry == null) {
            throw new NoSuchElementException();
        }
        return Range.create(entryFirstEntry.getValue().lowerBound, entryLastEntry.getValue().upperBound);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Range<C> rangeEnclosing(Range<C> range) {
        p016IiL.LlLI1.m416llL1ii(range);
        Map.Entry<AbstractC2013iLI, Range<C>> entryFloorEntry = this.rangesByLowerBound.floorEntry(range.lowerBound);
        if (entryFloorEntry != null && entryFloorEntry.getValue().encloses(range)) {
            return entryFloorEntry.getValue();
        }
        return null;
    }

    private void replaceRangeWithSameLowerBound(Range<C> range) {
        if (range.isEmpty()) {
            this.rangesByLowerBound.remove(range.lowerBound);
        } else {
            this.rangesByLowerBound.put(range.lowerBound, range);
        }
    }

    @Override // com.google.common.collect.AbstractC2003Ll1
    public void add(Range<C> range) {
        p016IiL.LlLI1.m416llL1ii(range);
        if (range.isEmpty()) {
            return;
        }
        AbstractC2013iLI abstractC2013iLI = range.lowerBound;
        AbstractC2013iLI abstractC2013iLI2 = range.upperBound;
        Map.Entry<AbstractC2013iLI, Range<C>> entryLowerEntry = this.rangesByLowerBound.lowerEntry(abstractC2013iLI);
        if (entryLowerEntry != null) {
            Range<C> value = entryLowerEntry.getValue();
            if (value.upperBound.compareTo(abstractC2013iLI) >= 0) {
                if (value.upperBound.compareTo(abstractC2013iLI2) >= 0) {
                    abstractC2013iLI2 = value.upperBound;
                }
                abstractC2013iLI = value.lowerBound;
            }
        }
        Map.Entry<AbstractC2013iLI, Range<C>> entryFloorEntry = this.rangesByLowerBound.floorEntry(abstractC2013iLI2);
        if (entryFloorEntry != null) {
            Range<C> value2 = entryFloorEntry.getValue();
            if (value2.upperBound.compareTo(abstractC2013iLI2) >= 0) {
                abstractC2013iLI2 = value2.upperBound;
            }
        }
        this.rangesByLowerBound.subMap(abstractC2013iLI, abstractC2013iLI2).clear();
        replaceRangeWithSameLowerBound(Range.create(abstractC2013iLI, abstractC2013iLI2));
    }

    @Override // com.google.common.collect.AbstractC2003Ll1
    public /* bridge */ /* synthetic */ void clear() {
        super.clear();
    }

    @Override // com.google.common.collect.AbstractC2003Ll1
    public /* bridge */ /* synthetic */ boolean contains(Comparable comparable) {
        return super.contains(comparable);
    }

    @Override // com.google.common.collect.AbstractC2003Ll1, com.google.common.collect.LiiLI
    public boolean encloses(Range<C> range) {
        p016IiL.LlLI1.m416llL1ii(range);
        Map.Entry<AbstractC2013iLI, Range<C>> entryFloorEntry = this.rangesByLowerBound.floorEntry(range.lowerBound);
        if (entryFloorEntry != null && entryFloorEntry.getValue().encloses(range)) {
            return true;
        }
        return false;
    }

    @Override // com.google.common.collect.AbstractC2003Ll1
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    public boolean intersects(Range<C> range) {
        p016IiL.LlLI1.m416llL1ii(range);
        Map.Entry<AbstractC2013iLI, Range<C>> entryCeilingEntry = this.rangesByLowerBound.ceilingEntry(range.lowerBound);
        if (entryCeilingEntry != null && entryCeilingEntry.getValue().isConnected(range) && !entryCeilingEntry.getValue().intersection(range).isEmpty()) {
            return true;
        }
        Map.Entry<AbstractC2013iLI, Range<C>> entryLowerEntry = this.rangesByLowerBound.lowerEntry(range.lowerBound);
        if (entryLowerEntry != null && entryLowerEntry.getValue().isConnected(range) && !entryLowerEntry.getValue().intersection(range).isEmpty()) {
            return true;
        }
        return false;
    }

    @Override // com.google.common.collect.AbstractC2003Ll1, com.google.common.collect.LiiLI
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // com.google.common.collect.AbstractC2003Ll1
    public Range<C> rangeContaining(C c) {
        p016IiL.LlLI1.m416llL1ii(c);
        Map.Entry<AbstractC2013iLI, Range<C>> entryFloorEntry = this.rangesByLowerBound.floorEntry(AbstractC2013iLI.m6174IL(c));
        if (entryFloorEntry != null && entryFloorEntry.getValue().contains(c)) {
            return entryFloorEntry.getValue();
        }
        return null;
    }

    @Override // com.google.common.collect.AbstractC2003Ll1
    public void remove(Range<C> range) {
        p016IiL.LlLI1.m416llL1ii(range);
        if (range.isEmpty()) {
            return;
        }
        Map.Entry<AbstractC2013iLI, Range<C>> entryLowerEntry = this.rangesByLowerBound.lowerEntry(range.lowerBound);
        if (entryLowerEntry != null) {
            Range<C> value = entryLowerEntry.getValue();
            if (value.upperBound.compareTo(range.lowerBound) >= 0) {
                if (range.hasUpperBound() && value.upperBound.compareTo(range.upperBound) >= 0) {
                    replaceRangeWithSameLowerBound(Range.create(range.upperBound, value.upperBound));
                }
                replaceRangeWithSameLowerBound(Range.create(value.lowerBound, range.lowerBound));
            }
        }
        Map.Entry<AbstractC2013iLI, Range<C>> entryFloorEntry = this.rangesByLowerBound.floorEntry(range.upperBound);
        if (entryFloorEntry != null) {
            Range<C> value2 = entryFloorEntry.getValue();
            if (range.hasUpperBound() && value2.upperBound.compareTo(range.upperBound) >= 0) {
                replaceRangeWithSameLowerBound(Range.create(range.upperBound, value2.upperBound));
            }
        }
        this.rangesByLowerBound.subMap(range.lowerBound, range.upperBound).clear();
    }

    public LiiLI subRangeSet(Range<C> range) {
        if (range.equals(Range.all())) {
            return this;
        }
        return new iILLL1(range);
    }

    public static <C extends Comparable<?>> TreeRangeSet<C> create(Iterable<Range<C>> iterable) {
        TreeRangeSet<C> treeRangeSetCreate = create();
        treeRangeSetCreate.addAll(iterable);
        return treeRangeSetCreate;
    }
}
