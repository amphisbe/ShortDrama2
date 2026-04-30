package com.bumptech.glide.load.data;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class I1I extends OutputStream implements AutoCloseable {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public p073L1l.ILil f4519L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public int f4520LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final OutputStream f4521ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public byte[] f4522;

    public I1I(OutputStream outputStream, p073L1l.ILil iLil) {
        this(outputStream, iLil, 65536);
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        byte[] bArr = this.f4522;
        int i2 = this.f4520LlIl;
        this.f4520LlIl = i2 + 1;
        bArr[i2] = (byte) i;
        I1I();
    }

    public I1I(OutputStream outputStream, p073L1l.ILil iLil, int i) {
        this.f4521ill = outputStream;
        this.f4519L11 = iLil;
        this.f4522 = (byte[]) iLil.I1I(i, byte[].class);
    }

    public final void I1I() throws IOException {
        if (this.f4520LlIl == this.f4522.length) {
            ILil();
        }
    }

    public final void ILil() throws IOException {
        int i = this.f4520LlIl;
        if (i > 0) {
            this.f4521ill.write(this.f4522, 0, i);
            this.f4520LlIl = 0;
        }
    }

    public final void release() {
        byte[] bArr = this.f4522;
        if (bArr != null) {
            this.f4519L11.put(bArr);
            this.f4522 = null;
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            flush();
            this.f4521ill.close();
            release();
        } catch (Throwable th) {
            this.f4521ill.close();
            throw th;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        ILil();
        this.f4521ill.flush();
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        int i3 = 0;
        do {
            int i4 = i2 - i3;
            int i5 = i + i3;
            int i6 = this.f4520LlIl;
            if (i6 == 0 && i4 >= this.f4522.length) {
                this.f4521ill.write(bArr, i5, i4);
                return;
            }
            int iMin = Math.min(i4, this.f4522.length - i6);
            System.arraycopy(bArr, i5, this.f4522, this.f4520LlIl, iMin);
            this.f4520LlIl += iMin;
            i3 += iMin;
            I1I();
        } while (i3 < i2);
    }
}
