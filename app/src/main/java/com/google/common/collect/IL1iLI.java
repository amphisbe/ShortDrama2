package com.google.common.collect;

import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: renamed from: com.google.common.collect.丨IL1i丨LI, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class IL1iLI extends AbstractC2026llL1 implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final Comparator f7048ill;

    @Override // com.google.common.collect.AbstractC2026llL1, java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return this.f7048ill.compare(obj, obj2);
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof IL1iLI) {
            return this.f7048ill.equals(((IL1iLI) obj).f7048ill);
        }
        return false;
    }

    public int hashCode() {
        return this.f7048ill.hashCode();
    }

    public String toString() {
        return this.f7048ill.toString();
    }

    public IL1iLI(Comparator comparator) {
        this.f7048ill = (Comparator) p016IiL.LlLI1.m416llL1ii(comparator);
    }
}
