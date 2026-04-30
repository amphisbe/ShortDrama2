package p048LIl;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class ILil extends FilterInputStream {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final long f1441ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public int f1442;

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() {
        return (int) Math.max(this.f1441ill - ((long) this.f1442), ((FilterInputStream) this).in.available());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() {
        int i;
        i = super.read();
        ILil(i >= 0 ? 1 : -1);
        return i;
    }

    public static InputStream I1I(InputStream inputStream, long j) {
        return new ILil(inputStream, j);
    }

    public final int ILil(int i) throws IOException {
        if (i >= 0) {
            this.f1442 += i;
            return i;
        }
        if (this.f1441ill - ((long) this.f1442) <= 0) {
            return i;
        }
        throw new IOException("Failed to read all expected data, expected: " + this.f1441ill + ", but read: " + this.f1442);
    }

    public ILil(InputStream inputStream, long j) {
        super(inputStream);
        this.f1441ill = j;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i, int i2) {
        return ILil(super.read(bArr, i, i2));
    }
}
