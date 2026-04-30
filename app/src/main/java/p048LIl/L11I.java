package p048LIl;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: LI丨l.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class L11I extends FilterInputStream {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public int f1444ill;

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i) {
        super.mark(i);
        this.f1444ill = i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        if (ILil(1L) == -1) {
            return -1;
        }
        int i = super.read();
        I1I(1L);
        return i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() {
        super.reset();
        this.f1444ill = Integer.MIN_VALUE;
    }

    public final void I1I(long j) {
        int i = this.f1444ill;
        if (i == Integer.MIN_VALUE || j == -1) {
            return;
        }
        this.f1444ill = (int) (((long) i) - j);
    }

    public final long ILil(long j) {
        int i = this.f1444ill;
        if (i == 0) {
            return -1L;
        }
        return (i == Integer.MIN_VALUE || j <= ((long) i)) ? j : i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() {
        int i = this.f1444ill;
        return i == Integer.MIN_VALUE ? super.available() : Math.min(i, super.available());
    }

    public L11I(InputStream inputStream) {
        super(inputStream);
        this.f1444ill = Integer.MIN_VALUE;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j) throws IOException {
        long jILil = ILil(j);
        if (jILil == -1) {
            return 0L;
        }
        long jSkip = super.skip(jILil);
        I1I(jSkip);
        return jSkip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int iILil = (int) ILil(i2);
        if (iILil == -1) {
            return -1;
        }
        int i3 = super.read(bArr, i, iILil);
        I1I(i3);
        return i3;
    }
}
