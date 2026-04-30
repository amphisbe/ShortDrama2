package com.google.common.collect;

import com.google.common.collect.L1li1;
import java.io.Serializable;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedSet;
import java.util.concurrent.ConcurrentHashMap;
import p016IiL.lIlii;
import p016IiL.llL1ii;

/* JADX INFO: renamed from: com.google.common.collect.liIi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class AbstractC2021liIi {

    /* JADX INFO: renamed from: com.google.common.collect.liIi$IL1Iii */
    public class IL1Iii extends iILLL1 {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ Set f6994ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ Set f6995;

        /* JADX INFO: renamed from: com.google.common.collect.liIi$IL1Iii$IL1Iii, reason: collision with other inner class name */
        public class C0411IL1Iii extends com.google.common.collect.I1I {

            /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
            public final Iterator f6997L11;

            /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
            public final Iterator f6998LlIl;

            public C0411IL1Iii() {
                this.f6997L11 = IL1Iii.this.f6994ill.iterator();
                this.f6998LlIl = IL1Iii.this.f6995.iterator();
            }

            @Override // com.google.common.collect.I1I
            public Object IL1Iii() {
                if (this.f6997L11.hasNext()) {
                    return this.f6997L11.next();
                }
                while (this.f6998LlIl.hasNext()) {
                    Object next = this.f6998LlIl.next();
                    if (!IL1Iii.this.f6994ill.contains(next)) {
                        return next;
                    }
                }
                return ILil();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public IL1Iii(Set set, Set set2) {
            super(null);
            this.f6994ill = set;
            this.f6995 = set2;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public liIlil iterator() {
            return new C0411IL1Iii();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.f6994ill.contains(obj) || this.f6995.contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return this.f6994ill.isEmpty() && this.f6995.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            int size = this.f6994ill.size();
            Iterator it = this.f6995.iterator();
            while (it.hasNext()) {
                if (!this.f6994ill.contains(it.next())) {
                    size++;
                }
            }
            return size;
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.liIi$ILil */
    public class ILil extends iILLL1 {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ Set f6999ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ Set f7000;

        /* JADX INFO: renamed from: com.google.common.collect.liIi$ILil$IL1Iii */
        public class IL1Iii extends com.google.common.collect.I1I {

            /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
            public final Iterator f7001L11;

            public IL1Iii() {
                this.f7001L11 = ILil.this.f6999ill.iterator();
            }

            @Override // com.google.common.collect.I1I
            public Object IL1Iii() {
                while (this.f7001L11.hasNext()) {
                    Object next = this.f7001L11.next();
                    if (ILil.this.f7000.contains(next)) {
                        return next;
                    }
                }
                return ILil();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ILil(Set set, Set set2) {
            super(null);
            this.f6999ill = set;
            this.f7000 = set2;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* JADX INFO: renamed from: IL1Iii */
        public liIlil iterator() {
            return new IL1Iii();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.f6999ill.contains(obj) && this.f7000.contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection collection) {
            return this.f6999ill.containsAll(collection) && this.f7000.containsAll(collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return Collections.disjoint(this.f7000, this.f6999ill);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            Iterator it = this.f6999ill.iterator();
            int i = 0;
            while (it.hasNext()) {
                if (this.f7000.contains(it.next())) {
                    i++;
                }
            }
            return i;
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.liIi$I丨L, reason: invalid class name */
    public static class IL extends I1I implements SortedSet {
        @Override // java.util.SortedSet
        public Comparator comparator() {
            return ((SortedSet) this.f6740ill).comparator();
        }

        @Override // java.util.SortedSet
        public Object first() {
            return lILIlI.m6192Ll1(this.f6740ill.iterator(), this.f6741);
        }

        @Override // java.util.SortedSet
        public SortedSet headSet(Object obj) {
            return new IL(((SortedSet) this.f6740ill).headSet(obj), this.f6741);
        }

        @Override // java.util.SortedSet
        public Object last() {
            SortedSet sortedSetHeadSet = (SortedSet) this.f6740ill;
            while (true) {
                Object objLast = sortedSetHeadSet.last();
                if (this.f6741.apply(objLast)) {
                    return objLast;
                }
                sortedSetHeadSet = sortedSetHeadSet.headSet(objLast);
            }
        }

        @Override // java.util.SortedSet
        public SortedSet subSet(Object obj, Object obj2) {
            return new IL(((SortedSet) this.f6740ill).subSet(obj, obj2), this.f6741);
        }

        @Override // java.util.SortedSet
        public SortedSet tailSet(Object obj) {
            return new IL(((SortedSet) this.f6740ill).tailSet(obj), this.f6741);
        }

        public IL(SortedSet sortedSet, llL1ii lll1ii) {
            super(sortedSet, lll1ii);
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.liIi$I丨iL, reason: invalid class name */
    public static final class IiL extends LilI implements NavigableSet, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public transient IiL f7003L11;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final NavigableSet f7004ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final SortedSet f7005;

        @Override // com.google.common.collect.AbstractC2010iiLL, com.google.common.collect.AbstractC2031IiIi, com.google.common.collect.AbstractC2015iLl
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public SortedSet delegate() {
            return this.f7005;
        }

        @Override // java.util.NavigableSet
        public Object ceiling(Object obj) {
            return this.f7004ill.ceiling(obj);
        }

        @Override // java.util.NavigableSet
        public Iterator descendingIterator() {
            return lILIlI.m6197lIII(this.f7004ill.descendingIterator());
        }

        @Override // java.util.NavigableSet
        public NavigableSet descendingSet() {
            IiL iiL = this.f7003L11;
            if (iiL != null) {
                return iiL;
            }
            IiL iiL2 = new IiL(this.f7004ill.descendingSet());
            this.f7003L11 = iiL2;
            iiL2.f7003L11 = this;
            return iiL2;
        }

        @Override // java.util.NavigableSet
        public Object floor(Object obj) {
            return this.f7004ill.floor(obj);
        }

        @Override // java.util.NavigableSet
        public NavigableSet headSet(Object obj, boolean z) {
            return AbstractC2021liIi.m6228lIiI(this.f7004ill.headSet(obj, z));
        }

        @Override // java.util.NavigableSet
        public Object higher(Object obj) {
            return this.f7004ill.higher(obj);
        }

        @Override // java.util.NavigableSet
        public Object lower(Object obj) {
            return this.f7004ill.lower(obj);
        }

        @Override // java.util.NavigableSet
        public Object pollFirst() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.NavigableSet
        public Object pollLast() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.NavigableSet
        public NavigableSet subSet(Object obj, boolean z, Object obj2, boolean z2) {
            return AbstractC2021liIi.m6228lIiI(this.f7004ill.subSet(obj, z, obj2, z2));
        }

        @Override // java.util.NavigableSet
        public NavigableSet tailSet(Object obj, boolean z) {
            return AbstractC2021liIi.m6228lIiI(this.f7004ill.tailSet(obj, z));
        }

        public IiL(NavigableSet navigableSet) {
            this.f7004ill = (NavigableSet) p016IiL.LlLI1.m416llL1ii(navigableSet);
            this.f7005 = Collections.unmodifiableSortedSet(navigableSet);
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.liIi$iI丨LLL1, reason: invalid class name */
    public static abstract class iILLL1 extends AbstractSet {
        public /* synthetic */ iILLL1(IL1Iii iL1Iii) {
            this();
        }

        /* JADX INFO: renamed from: IL1Iii */
        public abstract liIlil iterator();

        public iILLL1() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean add(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean addAll(Collection collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean removeAll(Collection collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean retainAll(Collection collection) {
            throw new UnsupportedOperationException();
        }
    }

    public static boolean IL1Iii(Set set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                if (set.size() == set2.size()) {
                    if (set.containsAll(set2)) {
                        return true;
                    }
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    public static boolean ILL(Set set, Iterator it) {
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= set.remove(it.next());
        }
        return zRemove;
    }

    /* JADX INFO: renamed from: com.google.common.collect.liIi$I1I */
    public static class I1I extends L1li1.IL1Iii implements Set {
        public I1I(Set set, llL1ii lll1ii) {
            super(set, lll1ii);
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

    /* JADX INFO: renamed from: com.google.common.collect.liIi$l丨Li1LL, reason: invalid class name */
    public static abstract class lLi1LL extends AbstractSet {
        @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection collection) {
            return AbstractC2021liIi.m6230il(this, collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection collection) {
            return super.retainAll((Collection) p016IiL.LlLI1.m416llL1ii(collection));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static SortedSet I1I(SortedSet sortedSet, llL1ii lll1ii) {
        if (!(sortedSet instanceof I1I)) {
            return new IL((SortedSet) p016IiL.LlLI1.m416llL1ii(sortedSet), (llL1ii) p016IiL.LlLI1.m416llL1ii(lll1ii));
        }
        I1I i1i = (I1I) sortedSet;
        return new IL((SortedSet) i1i.f6740ill, lIlii.I1I(i1i.f6741, lll1ii));
    }

    public static Set ILil(Set set, llL1ii lll1ii) {
        if (set instanceof SortedSet) {
            return I1I((SortedSet) set, lll1ii);
        }
        if (!(set instanceof I1I)) {
            return new I1I((Set) p016IiL.LlLI1.m416llL1ii(set), (llL1ii) p016IiL.LlLI1.m416llL1ii(lll1ii));
        }
        I1I i1i = (I1I) set;
        return new I1I((Set) i1i.f6740ill, lIlii.I1I(i1i.f6741, lll1ii));
    }

    public static iILLL1 Ilil(Set set, Set set2) {
        p016IiL.LlLI1.m415lIlii(set, "set1");
        p016IiL.LlLI1.m415lIlii(set2, "set2");
        return new ILil(set, set2);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static HashSet m6224IiL(int i) {
        return new HashSet(I1LilL.m5828IL(i));
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static iILLL1 m6225Ll1(Set set, Set set2) {
        p016IiL.LlLI1.m415lIlii(set, "set1");
        p016IiL.LlLI1.m415lIlii(set2, "set2");
        return new IL1Iii(set, set2);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static HashSet m6227iILLL1() {
        return new HashSet();
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static NavigableSet m6228lIiI(NavigableSet navigableSet) {
        return ((navigableSet instanceof ImmutableCollection) || (navigableSet instanceof IiL)) ? navigableSet : new IiL(navigableSet);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static Set m6229lLi1LL() {
        return Collections.newSetFromMap(new ConcurrentHashMap());
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static int m6223IL(Set set) {
        int iHashCode;
        int i = 0;
        for (Object obj : set) {
            if (obj != null) {
                iHashCode = obj.hashCode();
            } else {
                iHashCode = 0;
            }
            i = ~(~(i + iHashCode));
        }
        return i;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static Set m6226L11I() {
        return Collections.newSetFromMap(I1LilL.m5838llL1ii());
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static boolean m6230il(Set set, Collection collection) {
        p016IiL.LlLI1.m416llL1ii(collection);
        if (collection instanceof il1L) {
            collection = ((il1L) collection).elementSet();
        }
        if ((collection instanceof Set) && collection.size() > set.size()) {
            return lILIlI.I11li1(set.iterator(), collection);
        }
        return ILL(set, collection.iterator());
    }
}
