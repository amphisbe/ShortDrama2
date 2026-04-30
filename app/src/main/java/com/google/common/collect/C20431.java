package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: renamed from: com.google.common.collect.丨丨1, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class C20431 extends AbstractC2026llL1 implements Serializable {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public static final C20431 f7085ill = new C20431();
    private static final long serialVersionUID = 0;

    private Object readResolve() {
        return f7085ill;
    }

    @Override // com.google.common.collect.AbstractC2026llL1
    /* JADX INFO: renamed from: L丨1丨1丨I */
    public AbstractC2026llL1 mo6166L11I() {
        return iLiliI.f6938ill;
    }

    public String toString() {
        return "Ordering.natural()";
    }

    @Override // com.google.common.collect.AbstractC2026llL1, java.util.Comparator
    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public int compare(Comparable comparable, Comparable comparable2) {
        p016IiL.LlLI1.m416llL1ii(comparable);
        p016IiL.LlLI1.m416llL1ii(comparable2);
        return comparable.compareTo(comparable2);
    }
}
