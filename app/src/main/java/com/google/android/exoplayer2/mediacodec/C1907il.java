package com.google.android.exoplayer2.mediacodec;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.android.exoplayer2.mediacodec.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class C1907il {

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public int f25844Ilil;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public int f25842IL1Iii = 0;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int f25843ILil = -1;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public int f25841I1I = 0;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int[] f5454IL = new int[16];

    public void ILil() {
        this.f25842IL1Iii = 0;
        this.f25843ILil = -1;
        this.f25841I1I = 0;
    }

    public final void I1I() {
        int[] iArr = this.f5454IL;
        int length = iArr.length << 1;
        if (length < 0) {
            throw new IllegalStateException();
        }
        int[] iArr2 = new int[length];
        int length2 = iArr.length;
        int i = this.f25842IL1Iii;
        int i2 = length2 - i;
        System.arraycopy(iArr, i, iArr2, 0, i2);
        System.arraycopy(this.f5454IL, 0, iArr2, i2, i);
        this.f25842IL1Iii = 0;
        this.f25843ILil = this.f25841I1I - 1;
        this.f5454IL = iArr2;
        this.f25844Ilil = iArr2.length - 1;
    }

    public void IL1Iii(int i) {
        if (this.f25841I1I == this.f5454IL.length) {
            I1I();
        }
        int i2 = (this.f25843ILil + 1) & this.f25844Ilil;
        this.f25843ILil = i2;
        this.f5454IL[i2] = i;
        this.f25841I1I++;
    }

    public int Ilil() {
        int i = this.f25841I1I;
        if (i == 0) {
            throw new NoSuchElementException();
        }
        int[] iArr = this.f5454IL;
        int i2 = this.f25842IL1Iii;
        int i3 = iArr[i2];
        this.f25842IL1Iii = (i2 + 1) & this.f25844Ilil;
        this.f25841I1I = i - 1;
        return i3;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean m5012IL() {
        return this.f25841I1I == 0;
    }

    public C1907il() {
        this.f25844Ilil = r0.length - 1;
    }
}
