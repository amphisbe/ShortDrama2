package com.google.common.collect;

import com.google.common.collect.LI1l;
import com.google.common.collect.iiLIL;
import com.google.common.collect.il1L;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract class LIiiILi extends AbstractC2047Lii implements Ii1I1LlI {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public transient Set f6750L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public transient Comparator f6751ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public transient NavigableSet f6752;

    public class IL1Iii extends LI1l.IL {
        public IL1Iii() {
        }

        @Override // com.google.common.collect.LI1l.IL
        public il1L Ilil() {
            return LIiiILi.this;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return LIiiILi.this.I1I();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return LIiiILi.this.mo6048IL().entrySet().size();
        }
    }

    public abstract Iterator I1I();

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public abstract Ii1I1LlI mo6048IL();

    @Override // com.google.common.collect.AbstractC2031IiIi, java.util.Collection
    public Object[] toArray() {
        return standardToArray();
    }

    public Set ILil() {
        return new IL1Iii();
    }

    @Override // com.google.common.collect.Ii1I1LlI, com.google.common.collect.InterfaceC2022li
    public Comparator comparator() {
        Comparator comparator = this.f6751ill;
        if (comparator != null) {
            return comparator;
        }
        AbstractC2026llL1 abstractC2026llL1Mo6166L11I = AbstractC2026llL1.ILil(mo6048IL().comparator()).mo6166L11I();
        this.f6751ill = abstractC2026llL1Mo6166L11I;
        return abstractC2026llL1Mo6166L11I;
    }

    @Override // com.google.common.collect.il1L
    public NavigableSet elementSet() {
        NavigableSet navigableSet = this.f6752;
        if (navigableSet != null) {
            return navigableSet;
        }
        iiLIL.ILil iLil = new iiLIL.ILil(this);
        this.f6752 = iLil;
        return iLil;
    }

    @Override // com.google.common.collect.AbstractC2047Lii, com.google.common.collect.il1L
    public Set entrySet() {
        Set set = this.f6750L11;
        if (set != null) {
            return set;
        }
        Set setILil = ILil();
        this.f6750L11 = setILil;
        return setILil;
    }

    @Override // com.google.common.collect.AbstractC2031IiIi, java.util.Collection, java.util.Set
    public Object[] toArray(Object[] objArr) {
        return standardToArray(objArr);
    }

    @Override // com.google.common.collect.AbstractC2031IiIi, com.google.common.collect.AbstractC2015iLl
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public il1L delegate() {
        return mo6048IL();
    }

    @Override // com.google.common.collect.Ii1I1LlI
    public Ii1I1LlI descendingMultiset() {
        return mo6048IL();
    }

    @Override // com.google.common.collect.Ii1I1LlI
    public il1L.IL1Iii firstEntry() {
        return mo6048IL().lastEntry();
    }

    @Override // com.google.common.collect.Ii1I1LlI
    public Ii1I1LlI headMultiset(Object obj, BoundType boundType) {
        return mo6048IL().tailMultiset(obj, boundType).descendingMultiset();
    }

    @Override // com.google.common.collect.Ii1I1LlI
    public il1L.IL1Iii lastEntry() {
        return mo6048IL().firstEntry();
    }

    @Override // com.google.common.collect.Ii1I1LlI
    public il1L.IL1Iii pollFirstEntry() {
        return mo6048IL().pollLastEntry();
    }

    @Override // com.google.common.collect.Ii1I1LlI
    public il1L.IL1Iii pollLastEntry() {
        return mo6048IL().pollFirstEntry();
    }

    @Override // com.google.common.collect.Ii1I1LlI
    public Ii1I1LlI subMultiset(Object obj, BoundType boundType, Object obj2, BoundType boundType2) {
        return mo6048IL().subMultiset(obj2, boundType2, obj, boundType).descendingMultiset();
    }

    @Override // com.google.common.collect.Ii1I1LlI
    public Ii1I1LlI tailMultiset(Object obj, BoundType boundType) {
        return mo6048IL().headMultiset(obj, boundType).descendingMultiset();
    }

    @Override // com.google.common.collect.AbstractC2015iLl
    public String toString() {
        return entrySet().toString();
    }
}
