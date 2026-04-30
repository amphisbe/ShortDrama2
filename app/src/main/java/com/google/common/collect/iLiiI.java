package com.google.common.collect;

import com.google.common.collect.il1L;
import java.util.Comparator;
import p280LllL.L11I;

/* JADX INFO: renamed from: com.google.common.collect.i丨L丨iiI, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class iLiiI extends ImmutableSortedMultiset {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public static final long[] f6950IIiI = {0};

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public static final ImmutableSortedMultiset f6951lliiI1 = new iLiiI(AbstractC2026llL1.m6249lLi1LL());

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final transient int f6952L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final transient int f6953LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final transient LIL1li f6954ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final transient long[] f6955;

    public iLiiI(Comparator comparator) {
        this.f6954ill = ImmutableSortedSet.emptySet(comparator);
        this.f6955 = f6950IIiI;
        this.f6952L11 = 0;
        this.f6953LlIl = 0;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public ImmutableSortedMultiset m6185IiL(int i, int i2) {
        p016IiL.LlLI1.I11li1(i, i2, this.f6953LlIl);
        return i == i2 ? ImmutableSortedMultiset.emptyMultiset(comparator()) : (i == 0 && i2 == this.f6953LlIl) ? this : new iLiiI(this.f6954ill.IL1Iii(i, i2), this.f6955, this.f6952L11 + i, i2 - i);
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.ImmutableMultiset, com.google.common.collect.il1L
    public int count(Object obj) {
        int iIndexOf = this.f6954ill.indexOf(obj);
        if (iIndexOf >= 0) {
            return m6186iILLL1(iIndexOf);
        }
        return 0;
    }

    @Override // com.google.common.collect.ImmutableMultiset
    public il1L.IL1Iii getEntry(int i) {
        return LI1l.m6044iILLL1(this.f6954ill.asList().get(i), m6186iILLL1(i));
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.Ii1I1LlI
    public ImmutableSortedMultiset headMultiset(Object obj, BoundType boundType) {
        return m6185IiL(0, this.f6954ill.ILil(obj, p016IiL.LlLI1.m416llL1ii(boundType) == BoundType.CLOSED));
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final int m6186iILLL1(int i) {
        long[] jArr = this.f6955;
        int i2 = this.f6952L11;
        return (int) (jArr[(i2 + i) + 1] - jArr[i2 + i]);
    }

    @Override // com.google.common.collect.ImmutableCollection
    public boolean isPartialView() {
        return this.f6952L11 > 0 || this.f6953LlIl < this.f6955.length - 1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.il1L
    public int size() {
        long[] jArr = this.f6955;
        int i = this.f6952L11;
        return L11I.Lil(jArr[this.f6953LlIl + i] - jArr[i]);
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.Ii1I1LlI
    public ImmutableSortedMultiset tailMultiset(Object obj, BoundType boundType) {
        return m6185IiL(this.f6954ill.I1I(obj, p016IiL.LlLI1.m416llL1ii(boundType) == BoundType.CLOSED), this.f6953LlIl);
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.Ii1I1LlI
    public il1L.IL1Iii firstEntry() {
        if (isEmpty()) {
            return null;
        }
        return getEntry(0);
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.Ii1I1LlI
    public il1L.IL1Iii lastEntry() {
        if (isEmpty()) {
            return null;
        }
        return getEntry(this.f6953LlIl - 1);
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.ImmutableMultiset, com.google.common.collect.ImmutableCollection
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.ImmutableMultiset, com.google.common.collect.il1L
    public ImmutableSortedSet elementSet() {
        return this.f6954ill;
    }

    public iLiiI(LIL1li lIL1li, long[] jArr, int i, int i2) {
        this.f6954ill = lIL1li;
        this.f6955 = jArr;
        this.f6952L11 = i;
        this.f6953LlIl = i2;
    }
}
