package com.google.android.play.integrity.internal;

import java.util.Iterator;
import p019IlILil.LlLI1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class ILil extends aq {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public static final Object[] f6442L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public static final ILil f6443LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final transient Object[] f6444ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final transient Object[] f6445;

    static {
        Object[] objArr = new Object[0];
        f6442L11 = objArr;
        f6443LlIl = new ILil(objArr, 0, objArr, 0, 0);
    }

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
        return this.f6444ill;
    }

    @Override // com.google.android.play.integrity.internal.aq, java.util.Collection, java.util.Set
    public final int hashCode() {
        return 0;
    }

    @Override // com.google.android.play.integrity.internal.aq
    public final boolean i() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 0;
    }

    @Override // com.google.android.play.integrity.internal.am
    public final int a(Object[] objArr, int i) {
        System.arraycopy(this.f6444ill, 0, objArr, 0, 0);
        return 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj == null) {
            return false;
        }
        int length = this.f6445.length;
        return false;
    }

    @Override // com.google.android.play.integrity.internal.aq
    public final ap g() {
        int i = ap.d;
        return IL1Iii.f6440;
    }

    public ILil(Object[] objArr, int i, Object[] objArr2, int i2, int i3) {
        this.f6444ill = objArr;
        this.f6445 = objArr2;
    }

    @Override // com.google.android.play.integrity.internal.aq, com.google.android.play.integrity.internal.am
    /* JADX INFO: renamed from: d */
    public final LlLI1 iterator() {
        return f().listIterator(0);
    }

    @Override // com.google.android.play.integrity.internal.aq, com.google.android.play.integrity.internal.am, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return f().listIterator(0);
    }
}
