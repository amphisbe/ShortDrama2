package com.google.common.collect;

import java.io.Serializable;
import p016IiL.L11I;
import p016IiL.lIiI;

/* JADX INFO: renamed from: com.google.common.collect.丨lL, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class C2038lL extends AbstractC2026llL1 implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final L11I f7079ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final AbstractC2026llL1 f7080;

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C2038lL) {
            C2038lL c2038lL = (C2038lL) obj;
            if (this.f7079ill.equals(c2038lL.f7079ill) && this.f7080.equals(c2038lL.f7080)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.common.collect.AbstractC2026llL1, java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return this.f7080.compare(this.f7079ill.apply(obj), this.f7079ill.apply(obj2));
    }

    public int hashCode() {
        return lIiI.ILil(this.f7079ill, this.f7080);
    }

    public String toString() {
        return this.f7080 + ".onResultOf(" + this.f7079ill + ")";
    }

    public C2038lL(L11I l11i, AbstractC2026llL1 abstractC2026llL1) {
        this.f7079ill = (L11I) p016IiL.LlLI1.m416llL1ii(l11i);
        this.f7080 = (AbstractC2026llL1) p016IiL.LlLI1.m416llL1ii(abstractC2026llL1);
    }
}
