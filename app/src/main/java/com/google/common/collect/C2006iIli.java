package com.google.common.collect;

/* JADX INFO: renamed from: com.google.common.collect.iIli, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class C2006iIli extends ImmutableSet {

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public static final C2006iIli f26593LLL;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public static final Object[] f6926lliiI1;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final transient int f6927IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final transient Object[] f6928L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final transient int f6929LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final transient Object[] f6930ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final transient int f6931;

    static {
        Object[] objArr = new Object[0];
        f6926lliiI1 = objArr;
        f26593LLL = new C2006iIli(objArr, 0, objArr, 0, 0);
    }

    @Override // com.google.common.collect.ImmutableCollection
    public int internalArrayStart() {
        return 0;
    }

    @Override // com.google.common.collect.ImmutableSet
    public boolean isHashCodeFast() {
        return true;
    }

    @Override // com.google.common.collect.ImmutableCollection
    public boolean isPartialView() {
        return false;
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        Object[] objArr = this.f6928L11;
        if (obj == null || objArr.length == 0) {
            return false;
        }
        int iM6187IL = AbstractC2016l11.m6187IL(obj);
        while (true) {
            int i = iM6187IL & this.f6929LlIl;
            Object obj2 = objArr[i];
            if (obj2 == null) {
                return false;
            }
            if (obj2.equals(obj)) {
                return true;
            }
            iM6187IL = i + 1;
        }
    }

    @Override // com.google.common.collect.ImmutableCollection
    public int copyIntoArray(Object[] objArr, int i) {
        System.arraycopy(this.f6930ill, 0, objArr, i, this.f6927IIiI);
        return i + this.f6927IIiI;
    }

    @Override // com.google.common.collect.ImmutableSet
    public ImmutableList createAsList() {
        return ImmutableList.asImmutableList(this.f6930ill, this.f6927IIiI);
    }

    @Override // com.google.common.collect.ImmutableSet, java.util.Collection, java.util.Set
    public int hashCode() {
        return this.f6931;
    }

    @Override // com.google.common.collect.ImmutableCollection
    public Object[] internalArray() {
        return this.f6930ill;
    }

    @Override // com.google.common.collect.ImmutableCollection
    public int internalArrayEnd() {
        return this.f6927IIiI;
    }

    @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public liIlil iterator() {
        return asList().iterator();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f6927IIiI;
    }

    public C2006iIli(Object[] objArr, int i, Object[] objArr2, int i2, int i3) {
        this.f6930ill = objArr;
        this.f6931 = i;
        this.f6928L11 = objArr2;
        this.f6929LlIl = i2;
        this.f6927IIiI = i3;
    }

    @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
    public Object writeReplace() {
        return super.writeReplace();
    }
}
