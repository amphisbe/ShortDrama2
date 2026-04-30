package p039L11;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import p073L1l.ILil;

/* JADX INFO: renamed from: L11丨.lI丨II, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class C1225lIII extends FilterInputStream implements AutoCloseable {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public int f945IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public int f946L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public int f947LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public volatile byte[] f948ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final ILil f949lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public int f950;

    public C1225lIII(InputStream inputStream, ILil iLil) {
        this(inputStream, iLil, 65536);
    }

    public synchronized void I1I() {
        this.f946L11 = this.f948ill.length;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() {
        InputStream inputStream;
        inputStream = ((FilterInputStream) this).in;
        if (this.f948ill == null || inputStream == null) {
            throw m1299IL();
        }
        return (this.f950 - this.f945IIiI) + inputStream.available();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i) {
        this.f946L11 = Math.max(this.f946L11, i);
        this.f947LlIl = this.f945IIiI;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() {
        byte[] bArr = this.f948ill;
        InputStream inputStream = ((FilterInputStream) this).in;
        if (bArr == null || inputStream == null) {
            throw m1299IL();
        }
        if (this.f945IIiI >= this.f950 && ILil(inputStream, bArr) == -1) {
            return -1;
        }
        if (bArr != this.f948ill && (bArr = this.f948ill) == null) {
            throw m1299IL();
        }
        int i = this.f950;
        int i2 = this.f945IIiI;
        if (i - i2 <= 0) {
            return -1;
        }
        this.f945IIiI = i2 + 1;
        return bArr[i2] & 255;
    }

    public synchronized void release() {
        if (this.f948ill != null) {
            this.f949lliiI1.put(this.f948ill);
            this.f948ill = null;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() {
        if (this.f948ill == null) {
            throw new IOException("Stream is closed");
        }
        int i = this.f947LlIl;
        if (-1 == i) {
            throw new IL1Iii("Mark has been invalidated, pos: " + this.f945IIiI + " markLimit: " + this.f946L11);
        }
        this.f945IIiI = i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized long skip(long j) {
        if (j < 1) {
            return 0L;
        }
        byte[] bArr = this.f948ill;
        if (bArr == null) {
            throw m1299IL();
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream == null) {
            throw m1299IL();
        }
        int i = this.f950;
        int i2 = this.f945IIiI;
        if (i - i2 >= j) {
            this.f945IIiI = (int) (((long) i2) + j);
            return j;
        }
        long j2 = ((long) i) - ((long) i2);
        this.f945IIiI = i;
        if (this.f947LlIl == -1 || j > this.f946L11) {
            long jSkip = inputStream.skip(j - j2);
            if (jSkip > 0) {
                this.f947LlIl = -1;
            }
            return j2 + jSkip;
        }
        if (ILil(inputStream, bArr) == -1) {
            return j2;
        }
        int i3 = this.f950;
        int i4 = this.f945IIiI;
        if (i3 - i4 >= j - j2) {
            this.f945IIiI = (int) ((((long) i4) + j) - j2);
            return j;
        }
        long j3 = (j2 + ((long) i3)) - ((long) i4);
        this.f945IIiI = i3;
        return j3;
    }

    /* JADX INFO: renamed from: L11丨.lI丨II$IL1Iii */
    public static class IL1Iii extends IOException {
        private static final long serialVersionUID = -4338378848813561757L;

        public IL1Iii(String str) {
            super(str);
        }
    }

    public C1225lIII(InputStream inputStream, ILil iLil, int i) {
        super(inputStream);
        this.f947LlIl = -1;
        this.f949lliiI1 = iLil;
        this.f948ill = (byte[]) iLil.I1I(i, byte[].class);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static IOException m1299IL() throws IOException {
        throw new IOException("BufferedInputStream is closed");
    }

    public final int ILil(InputStream inputStream, byte[] bArr) throws IOException {
        int i = this.f947LlIl;
        if (i != -1) {
            int i2 = this.f945IIiI - i;
            int i3 = this.f946L11;
            if (i2 < i3) {
                if (i == 0 && i3 > bArr.length && this.f950 == bArr.length) {
                    int length = bArr.length * 2;
                    if (length <= i3) {
                        i3 = length;
                    }
                    byte[] bArr2 = (byte[]) this.f949lliiI1.I1I(i3, byte[].class);
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    this.f948ill = bArr2;
                    this.f949lliiI1.put(bArr);
                    bArr = bArr2;
                } else if (i > 0) {
                    System.arraycopy(bArr, i, bArr, 0, bArr.length - i);
                }
                int i4 = this.f945IIiI - this.f947LlIl;
                this.f945IIiI = i4;
                this.f947LlIl = 0;
                this.f950 = 0;
                int i5 = inputStream.read(bArr, i4, bArr.length - i4);
                int i6 = this.f945IIiI;
                if (i5 > 0) {
                    i6 += i5;
                }
                this.f950 = i6;
                return i5;
            }
        }
        int i7 = inputStream.read(bArr);
        if (i7 > 0) {
            this.f947LlIl = -1;
            this.f945IIiI = 0;
            this.f950 = i7;
        }
        return i7;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f948ill != null) {
            this.f949lliiI1.put(this.f948ill);
            this.f948ill = null;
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
        int i4;
        byte[] bArr2 = this.f948ill;
        if (bArr2 == null) {
            throw m1299IL();
        }
        if (i2 == 0) {
            return 0;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream != null) {
            int i5 = this.f945IIiI;
            int i6 = this.f950;
            if (i5 < i6) {
                int i7 = i6 - i5 >= i2 ? i2 : i6 - i5;
                System.arraycopy(bArr2, i5, bArr, i, i7);
                this.f945IIiI += i7;
                if (i7 == i2 || inputStream.available() == 0) {
                    return i7;
                }
                i += i7;
                i3 = i2 - i7;
            } else {
                i3 = i2;
            }
            while (true) {
                if (this.f947LlIl == -1 && i3 >= bArr2.length) {
                    i4 = inputStream.read(bArr, i, i3);
                    if (i4 == -1) {
                        return i3 != i2 ? i2 - i3 : -1;
                    }
                } else {
                    if (ILil(inputStream, bArr2) == -1) {
                        return i3 != i2 ? i2 - i3 : -1;
                    }
                    if (bArr2 != this.f948ill && (bArr2 = this.f948ill) == null) {
                        throw m1299IL();
                    }
                    int i8 = this.f950;
                    int i9 = this.f945IIiI;
                    i4 = i8 - i9 >= i3 ? i3 : i8 - i9;
                    System.arraycopy(bArr2, i9, bArr, i, i4);
                    this.f945IIiI += i4;
                }
                i3 -= i4;
                if (i3 == 0) {
                    return i2;
                }
                if (inputStream.available() == 0) {
                    return i2 - i3;
                }
                i += i4;
            }
        } else {
            throw m1299IL();
        }
    }
}
