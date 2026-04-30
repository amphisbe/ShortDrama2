package com.google.common.collect;

import java.util.Comparator;
import p016IiL.L11I;

/* JADX INFO: renamed from: com.google.common.collect.llL丨1, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class AbstractC2026llL1 implements Comparator {
    @Override // java.util.Comparator
    public abstract int compare(Object obj, Object obj2);

    public static AbstractC2026llL1 ILil(Comparator comparator) {
        return comparator instanceof AbstractC2026llL1 ? (AbstractC2026llL1) comparator : new IL1iLI(comparator);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static AbstractC2026llL1 m6249lLi1LL() {
        return C20431.f7085ill;
    }

    public AbstractC2026llL1 IL1Iii(Comparator comparator) {
        return new lI11lLL(this, (Comparator) p016IiL.LlLI1.m416llL1ii(comparator));
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public AbstractC2026llL1 m6250IiL(L11I l11i) {
        return new C2038lL(l11i, this);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I */
    public AbstractC2026llL1 mo6166L11I() {
        return new C2039lilI(this);
    }

    public ImmutableList I1I(Iterable iterable) {
        return ImmutableList.sortedCopyOf(this, iterable);
    }

    public Object Ilil(Object obj, Object obj2) {
        if (compare(obj, obj2) <= 0) {
            return obj;
        }
        return obj2;
    }

    /* JADX INFO: renamed from: I丨L */
    public Object mo6164IL(Object obj, Object obj2) {
        if (compare(obj, obj2) >= 0) {
            return obj;
        }
        return obj2;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public AbstractC2026llL1 m6251iILLL1() {
        return m6250IiL(I1LilL.ILL());
    }
}
