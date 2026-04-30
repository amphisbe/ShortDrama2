package com.google.common.collect;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class ILil extends I1L {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final int f6594ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public int f6595;

    public ILil(int i) {
        this(i, 0);
    }

    public abstract Object IL1Iii(int i);

    public ILil(int i, int i2) {
        p016IiL.LlLI1.iIi1(i2, i);
        this.f6594ill = i;
        this.f6595 = i2;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f6595 < this.f6594ill;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f6595 > 0;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f6595;
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f6595 - 1;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (hasNext()) {
            int i = this.f6595;
            this.f6595 = i + 1;
            return IL1Iii(i);
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (hasPrevious()) {
            int i = this.f6595 - 1;
            this.f6595 = i;
            return IL1Iii(i);
        }
        throw new NoSuchElementException();
    }
}
