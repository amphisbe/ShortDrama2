package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: renamed from: com.google.common.collect.iLiliI丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class iLiliI extends AbstractC2026llL1 implements Serializable {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public static final iLiliI f6938ill = new iLiliI();
    private static final long serialVersionUID = 0;

    private Object readResolve() {
        return f6938ill;
    }

    @Override // com.google.common.collect.AbstractC2026llL1
    /* JADX INFO: renamed from: ILL, reason: merged with bridge method [inline-methods] */
    public Comparable mo6164IL(Comparable comparable, Comparable comparable2) {
        return (Comparable) C20431.f7085ill.Ilil(comparable, comparable2);
    }

    @Override // com.google.common.collect.AbstractC2026llL1
    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Comparable Ilil(Comparable comparable, Comparable comparable2) {
        return (Comparable) C20431.f7085ill.mo6164IL(comparable, comparable2);
    }

    public String toString() {
        return "Ordering.natural().reverse()";
    }

    @Override // com.google.common.collect.AbstractC2026llL1
    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public AbstractC2026llL1 mo6166L11I() {
        return AbstractC2026llL1.m6249lLi1LL();
    }

    @Override // com.google.common.collect.AbstractC2026llL1, java.util.Comparator
    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public int compare(Comparable comparable, Comparable comparable2) {
        p016IiL.LlLI1.m416llL1ii(comparable);
        if (comparable == comparable2) {
            return 0;
        }
        return comparable2.compareTo(comparable);
    }
}
