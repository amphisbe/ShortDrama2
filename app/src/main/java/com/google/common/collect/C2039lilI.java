package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: renamed from: com.google.common.collect.丨lilI, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class C2039lilI extends AbstractC2026llL1 implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final AbstractC2026llL1 f7082ill;

    @Override // com.google.common.collect.AbstractC2026llL1
    public Object Ilil(Object obj, Object obj2) {
        return this.f7082ill.mo6164IL(obj, obj2);
    }

    @Override // com.google.common.collect.AbstractC2026llL1
    /* JADX INFO: renamed from: I丨L */
    public Object mo6164IL(Object obj, Object obj2) {
        return this.f7082ill.Ilil(obj, obj2);
    }

    @Override // com.google.common.collect.AbstractC2026llL1
    /* JADX INFO: renamed from: L丨1丨1丨I */
    public AbstractC2026llL1 mo6166L11I() {
        return this.f7082ill;
    }

    @Override // com.google.common.collect.AbstractC2026llL1, java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return this.f7082ill.compare(obj2, obj);
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C2039lilI) {
            return this.f7082ill.equals(((C2039lilI) obj).f7082ill);
        }
        return false;
    }

    public int hashCode() {
        return -this.f7082ill.hashCode();
    }

    public String toString() {
        return this.f7082ill + ".reverse()";
    }

    public C2039lilI(AbstractC2026llL1 abstractC2026llL1) {
        this.f7082ill = (AbstractC2026llL1) p016IiL.LlLI1.m416llL1ii(abstractC2026llL1);
    }
}
