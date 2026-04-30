package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.util.Assertions;
import java.util.Arrays;

/* JADX INFO: renamed from: com.google.android.exoplayer2.extractor.ts.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class IL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public boolean f25756I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final int f25757IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public boolean f25758ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public int f25759Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public byte[] f5374IL;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m4948IL() {
        this.f25758ILil = false;
        this.f25756I1I = false;
    }

    public boolean I1I() {
        return this.f25756I1I;
    }

    public void IL1Iii(byte[] bArr, int i, int i2) {
        if (this.f25758ILil) {
            int i3 = i2 - i;
            byte[] bArr2 = this.f5374IL;
            int length = bArr2.length;
            int i4 = this.f25759Ilil;
            if (length < i4 + i3) {
                this.f5374IL = Arrays.copyOf(bArr2, (i4 + i3) * 2);
            }
            System.arraycopy(bArr, i, this.f5374IL, this.f25759Ilil, i3);
            this.f25759Ilil += i3;
        }
    }

    public boolean ILil(int i) {
        if (!this.f25758ILil) {
            return false;
        }
        this.f25759Ilil -= i;
        this.f25758ILil = false;
        this.f25756I1I = true;
        return true;
    }

    public void Ilil(int i) {
        Assertions.checkState(!this.f25758ILil);
        boolean z = i == this.f25757IL1Iii;
        this.f25758ILil = z;
        if (z) {
            this.f25759Ilil = 3;
            this.f25756I1I = false;
        }
    }

    public IL(int i, int i2) {
        this.f25757IL1Iii = i;
        byte[] bArr = new byte[i2 + 3];
        this.f5374IL = bArr;
        bArr[2] = 1;
    }
}
