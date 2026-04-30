package com.google.common.collect;

import java.util.Objects;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class LLL1 extends ImmutableList {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public static final ImmutableList f6768L11 = new LLL1(new Object[0], 0);

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final transient Object[] f6769ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final transient int f6770;

    @Override // com.google.common.collect.ImmutableCollection
    public int internalArrayStart() {
        return 0;
    }

    @Override // com.google.common.collect.ImmutableCollection
    public boolean isPartialView() {
        return false;
    }

    @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection
    public int copyIntoArray(Object[] objArr, int i) {
        System.arraycopy(this.f6769ill, 0, objArr, i, this.f6770);
        return i + this.f6770;
    }

    @Override // java.util.List
    public Object get(int i) {
        p016IiL.LlLI1.Lil(i, this.f6770);
        Object obj = this.f6769ill[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // com.google.common.collect.ImmutableCollection
    public Object[] internalArray() {
        return this.f6769ill;
    }

    @Override // com.google.common.collect.ImmutableCollection
    public int internalArrayEnd() {
        return this.f6770;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f6770;
    }

    public LLL1(Object[] objArr, int i) {
        this.f6769ill = objArr;
        this.f6770 = i;
    }

    @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection
    public Object writeReplace() {
        return super.writeReplace();
    }
}
