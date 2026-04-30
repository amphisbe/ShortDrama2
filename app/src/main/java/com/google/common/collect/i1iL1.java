package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class i1iL1 extends AbstractC1998IiL implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final Object f6924ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final Object f6925;

    @Override // com.google.common.collect.AbstractC1998IiL, java.util.Map.Entry
    public final Object getKey() {
        return this.f6924ill;
    }

    @Override // com.google.common.collect.AbstractC1998IiL, java.util.Map.Entry
    public final Object getValue() {
        return this.f6925;
    }

    @Override // com.google.common.collect.AbstractC1998IiL, java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException();
    }

    public i1iL1(Object obj, Object obj2) {
        this.f6924ill = obj;
        this.f6925 = obj2;
    }
}
