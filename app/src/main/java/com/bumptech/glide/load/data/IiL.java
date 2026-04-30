package com.bumptech.glide.load.data;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: com.bumptech.glide.load.data.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class IiL extends FilterInputStream {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public static final int f4532IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public static final byte[] f4533L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public static final int f4534LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final byte f4535ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public int f4536;

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() {
        int i;
        int i2 = this.f4536;
        int i3 = (i2 < 2 || i2 > (i = f4532IIiI)) ? super.read() : i2 == i ? this.f4535ill : f4533L11[i2 - 2] & 255;
        if (i3 != -1) {
            this.f4536++;
        }
        return i3;
    }

    static {
        byte[] bArr = {-1, -31, 0, 28, 69, 120, 105, 102, 0, 0, 77, 77, 0, 0, 0, 0, 0, 8, 0, 1, 1, 18, 0, 2, 0, 0, 0, 1, 0};
        f4533L11 = bArr;
        int length = bArr.length;
        f4534LlIl = length;
        f4532IIiI = length + 2;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void mark(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void reset() {
        throw new UnsupportedOperationException();
    }

    public IiL(InputStream inputStream, int i) {
        super(inputStream);
        if (i >= -1 && i <= 8) {
            this.f4535ill = (byte) i;
            return;
        }
        throw new IllegalArgumentException("Cannot add invalid orientation: " + i);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j) throws IOException {
        long jSkip = super.skip(j);
        if (jSkip > 0) {
            this.f4536 = (int) (((long) this.f4536) + jSkip);
        }
        return jSkip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int i3;
        int i4 = this.f4536;
        int i5 = f4532IIiI;
        if (i4 > i5) {
            i3 = super.read(bArr, i, i2);
        } else if (i4 == i5) {
            bArr[i] = this.f4535ill;
            i3 = 1;
        } else if (i4 < 2) {
            i3 = super.read(bArr, i, 2 - i4);
        } else {
            int iMin = Math.min(i5 - i4, i2);
            System.arraycopy(f4533L11, this.f4536 - 2, bArr, i, iMin);
            i3 = iMin;
        }
        if (i3 > 0) {
            this.f4536 += i3;
        }
        return i3;
    }
}
