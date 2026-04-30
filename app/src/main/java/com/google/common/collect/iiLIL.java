package com.google.common.collect;

import com.google.common.collect.LI1l;
import com.google.common.collect.il1L;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.NoSuchElementException;
import java.util.SortedSet;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class iiLIL {

    public static class IL1Iii extends LI1l.I1I implements SortedSet {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Ii1I1LlI f6939ill;

        @Override // com.google.common.collect.LI1l.I1I
        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public final Ii1I1LlI Ilil() {
            return this.f6939ill;
        }

        public IL1Iii(Ii1I1LlI ii1I1LlI) {
            this.f6939ill = ii1I1LlI;
        }

        @Override // java.util.SortedSet
        public Comparator comparator() {
            return Ilil().comparator();
        }

        @Override // java.util.SortedSet
        public Object first() {
            return iiLIL.m6172IL(Ilil().firstEntry());
        }

        @Override // java.util.SortedSet
        public SortedSet headSet(Object obj) {
            return Ilil().headMultiset(obj, BoundType.OPEN).elementSet();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return LI1l.Ilil(Ilil().entrySet().iterator());
        }

        @Override // java.util.SortedSet
        public Object last() {
            return iiLIL.m6172IL(Ilil().lastEntry());
        }

        @Override // java.util.SortedSet
        public SortedSet subSet(Object obj, Object obj2) {
            return Ilil().subMultiset(obj, BoundType.CLOSED, obj2, BoundType.OPEN).elementSet();
        }

        @Override // java.util.SortedSet
        public SortedSet tailSet(Object obj) {
            return Ilil().tailMultiset(obj, BoundType.CLOSED).elementSet();
        }
    }

    public static class ILil extends IL1Iii implements NavigableSet {
        @Override // java.util.NavigableSet
        public NavigableSet descendingSet() {
            return new ILil(Ilil().descendingMultiset());
        }

        @Override // java.util.NavigableSet
        public NavigableSet headSet(Object obj, boolean z) {
            return new ILil(Ilil().headMultiset(obj, BoundType.forBoolean(z)));
        }

        @Override // java.util.NavigableSet
        public NavigableSet subSet(Object obj, boolean z, Object obj2, boolean z2) {
            return new ILil(Ilil().subMultiset(obj, BoundType.forBoolean(z), obj2, BoundType.forBoolean(z2)));
        }

        @Override // java.util.NavigableSet
        public NavigableSet tailSet(Object obj, boolean z) {
            return new ILil(Ilil().tailMultiset(obj, BoundType.forBoolean(z)));
        }

        public ILil(Ii1I1LlI ii1I1LlI) {
            super(ii1I1LlI);
        }

        @Override // java.util.NavigableSet
        public Object ceiling(Object obj) {
            return iiLIL.I1I(Ilil().tailMultiset(obj, BoundType.CLOSED).firstEntry());
        }

        @Override // java.util.NavigableSet
        public Iterator descendingIterator() {
            return descendingSet().iterator();
        }

        @Override // java.util.NavigableSet
        public Object floor(Object obj) {
            return iiLIL.I1I(Ilil().headMultiset(obj, BoundType.CLOSED).lastEntry());
        }

        @Override // java.util.NavigableSet
        public Object higher(Object obj) {
            return iiLIL.I1I(Ilil().tailMultiset(obj, BoundType.OPEN).firstEntry());
        }

        @Override // java.util.NavigableSet
        public Object lower(Object obj) {
            return iiLIL.I1I(Ilil().headMultiset(obj, BoundType.OPEN).lastEntry());
        }

        @Override // java.util.NavigableSet
        public Object pollFirst() {
            return iiLIL.I1I(Ilil().pollFirstEntry());
        }

        @Override // java.util.NavigableSet
        public Object pollLast() {
            return iiLIL.I1I(Ilil().pollLastEntry());
        }
    }

    public static Object I1I(il1L.IL1Iii iL1Iii) {
        if (iL1Iii == null) {
            return null;
        }
        return iL1Iii.getElement();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static Object m6172IL(il1L.IL1Iii iL1Iii) {
        if (iL1Iii != null) {
            return iL1Iii.getElement();
        }
        throw new NoSuchElementException();
    }
}
