package com.google.android.play.integrity.internal;

import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.Objects;
import p019IlILil.ILL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class IL1Iii extends ap {

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public static final ap f6440 = new IL1Iii(new Object[0], 0);

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final transient Object[] f6441ill;

    @Override // com.google.android.play.integrity.internal.am
    public final int b() {
        return 0;
    }

    @Override // com.google.android.play.integrity.internal.am
    public final int c() {
        return 0;
    }

    @Override // com.google.android.play.integrity.internal.am
    public final Object[] e() {
        return this.f6441ill;
    }

    @Override // java.util.List
    public final Object get(int i) {
        ILL.IL1Iii(i, 0, TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX);
        Object obj = this.f6441ill[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return 0;
    }

    @Override // com.google.android.play.integrity.internal.ap, com.google.android.play.integrity.internal.am
    public final int a(Object[] objArr, int i) {
        System.arraycopy(this.f6441ill, 0, objArr, 0, 0);
        return 0;
    }

    public IL1Iii(Object[] objArr, int i) {
        this.f6441ill = objArr;
    }
}
