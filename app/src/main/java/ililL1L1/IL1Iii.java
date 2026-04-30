package ililL1L1;

import java.io.OutputStream;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class IL1Iii extends OutputStream {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public long f15815ill = 0;

    @Override // java.io.OutputStream
    public void write(int i) {
        this.f15815ill++;
    }

    public long ILil() {
        return this.f15815ill;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) {
        this.f15815ill += (long) bArr.length;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) {
        int i3;
        if (i >= 0 && i <= bArr.length && i2 >= 0 && (i3 = i + i2) <= bArr.length && i3 >= 0) {
            this.f15815ill += (long) i2;
            return;
        }
        throw new IndexOutOfBoundsException();
    }
}
