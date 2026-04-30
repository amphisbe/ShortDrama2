package p079LilIi;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: L丨ilI丨i.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class IL extends FilterInputStream implements AutoCloseable {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public int f2416IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public int f2417L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public int f2418LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public volatile byte[] f2419ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public int f2420;

    public IL(InputStream inputStream) {
        this(inputStream, 65536);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() {
        InputStream inputStream = ((FilterInputStream) this).in;
        if (this.f2419ill != null && inputStream != null) {
            return (this.f2420 - this.f2416IIiI) + inputStream.available();
        }
        return 0;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i) {
        this.f2417L11 = Math.max(this.f2417L11, i);
        this.f2418LlIl = this.f2416IIiI;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() {
        byte[] bArr = this.f2419ill;
        InputStream inputStream = ((FilterInputStream) this).in;
        if (bArr == null || inputStream == null) {
            throw I1I();
        }
        if (this.f2416IIiI >= this.f2420 && ILil(inputStream, bArr) == -1) {
            return -1;
        }
        if (bArr != this.f2419ill && (bArr = this.f2419ill) == null) {
            throw I1I();
        }
        int i = this.f2420;
        int i2 = this.f2416IIiI;
        if (i - i2 <= 0) {
            return -1;
        }
        this.f2416IIiI = i2 + 1;
        return bArr[i2] & 255;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() {
        if (this.f2419ill == null) {
            throw new IOException("Stream is closed");
        }
        int i = this.f2418LlIl;
        if (-1 == i) {
            throw new IL1Iii("Mark has been invalidated, pos: " + this.f2416IIiI + " markLimit: " + this.f2417L11);
        }
        this.f2416IIiI = i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized long skip(long j) {
        if (j < 1) {
            return 0L;
        }
        byte[] bArr = this.f2419ill;
        if (bArr == null) {
            throw I1I();
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream == null) {
            throw I1I();
        }
        int i = this.f2420;
        int i2 = this.f2416IIiI;
        if (i - i2 >= j) {
            this.f2416IIiI = (int) (((long) i2) + j);
            return j;
        }
        long j2 = ((long) i) - ((long) i2);
        this.f2416IIiI = i;
        if (this.f2418LlIl == -1 || j > this.f2417L11) {
            return j2 + inputStream.skip(j - j2);
        }
        if (ILil(inputStream, bArr) == -1) {
            return j2;
        }
        int i3 = this.f2420;
        int i4 = this.f2416IIiI;
        if (i3 - i4 >= j - j2) {
            this.f2416IIiI = (int) ((((long) i4) + j) - j2);
            return j;
        }
        long j3 = (j2 + ((long) i3)) - ((long) i4);
        this.f2416IIiI = i3;
        return j3;
    }

    /* JADX INFO: renamed from: L丨ilI丨i.I丨L$IL1Iii */
    public static class IL1Iii extends IOException {
        private static final long serialVersionUID = -4338378848813561759L;

        public IL1Iii(String str) {
            super(str);
        }
    }

    public IL(InputStream inputStream, int i) {
        super(inputStream);
        this.f2418LlIl = -1;
        this.f2419ill = ILil.m2829IL().I1I(i);
    }

    public static IOException I1I() throws IOException {
        throw new IOException("BufferedInputStream is closed");
    }

    public final int ILil(InputStream inputStream, byte[] bArr) throws IOException {
        int i = this.f2418LlIl;
        if (i != -1) {
            int i2 = this.f2416IIiI - i;
            int i3 = this.f2417L11;
            if (i2 < i3) {
                if (i == 0 && i3 > bArr.length && this.f2420 == bArr.length) {
                    int length = bArr.length * 2;
                    if (length <= i3) {
                        i3 = length;
                    }
                    byte[] bArrI1I = ILil.m2829IL().I1I(i3);
                    System.arraycopy(bArr, 0, bArrI1I, 0, bArr.length);
                    this.f2419ill = bArrI1I;
                    ILil.m2829IL().m2832iILLL1(bArr);
                    bArr = bArrI1I;
                } else if (i > 0) {
                    System.arraycopy(bArr, i, bArr, 0, bArr.length - i);
                }
                int i4 = this.f2416IIiI - this.f2418LlIl;
                this.f2416IIiI = i4;
                this.f2418LlIl = 0;
                this.f2420 = 0;
                int i5 = inputStream.read(bArr, i4, bArr.length - i4);
                int i6 = this.f2416IIiI;
                if (i5 > 0) {
                    i6 += i5;
                }
                this.f2420 = i6;
                return i5;
            }
        }
        int i7 = inputStream.read(bArr);
        if (i7 > 0) {
            this.f2418LlIl = -1;
            this.f2416IIiI = 0;
            this.f2420 = i7;
        }
        return i7;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f2419ill != null) {
            ILil.m2829IL().m2832iILLL1(this.f2419ill);
            this.f2419ill = null;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        ((FilterInputStream) this).in = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i, int i2) {
        int i3;
        int iMin;
        byte[] bArr2 = this.f2419ill;
        if (bArr2 == null) {
            throw I1I();
        }
        if (i2 == 0) {
            return 0;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream != null) {
            int i4 = this.f2416IIiI;
            int i5 = this.f2420;
            if (i4 < i5) {
                int iMin2 = Math.min(i5 - i4, i2);
                System.arraycopy(bArr2, this.f2416IIiI, bArr, i, iMin2);
                this.f2416IIiI += iMin2;
                if (iMin2 == i2 || inputStream.available() == 0) {
                    return iMin2;
                }
                i += iMin2;
                i3 = i2 - iMin2;
            } else {
                i3 = i2;
            }
            while (true) {
                if (this.f2418LlIl == -1 && i3 >= bArr2.length) {
                    iMin = inputStream.read(bArr, i, i3);
                    if (iMin == -1) {
                        return i3 != i2 ? i2 - i3 : -1;
                    }
                } else {
                    if (ILil(inputStream, bArr2) == -1) {
                        return i3 != i2 ? i2 - i3 : -1;
                    }
                    if (bArr2 != this.f2419ill && (bArr2 = this.f2419ill) == null) {
                        throw I1I();
                    }
                    iMin = Math.min(this.f2420 - this.f2416IIiI, i3);
                    System.arraycopy(bArr2, this.f2416IIiI, bArr, i, iMin);
                    this.f2416IIiI += iMin;
                }
                i3 -= iMin;
                if (i3 == 0) {
                    return i2;
                }
                if (inputStream.available() == 0) {
                    return i2 - i3;
                }
                i += iMin;
            }
        } else {
            throw I1I();
        }
    }
}
