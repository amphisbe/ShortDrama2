package liIi;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;

/* JADX INFO: renamed from: liIi.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class lLi1LL {

    /* JADX INFO: renamed from: liIi.l丨Li1LL$IL1Iii */
    public static final class IL1Iii extends FilterInputStream {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public long f17094ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public long f17095;

        @Override // java.io.FilterInputStream, java.io.InputStream
        public synchronized void mark(int i) {
            ((FilterInputStream) this).in.mark(i);
            this.f17095 = this.f17094ill;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read() throws IOException {
            if (this.f17094ill == 0) {
                return -1;
            }
            int i = ((FilterInputStream) this).in.read();
            if (i != -1) {
                this.f17094ill--;
            }
            return i;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public synchronized void reset() {
            if (!((FilterInputStream) this).in.markSupported()) {
                throw new IOException("Mark not supported");
            }
            if (this.f17095 == -1) {
                throw new IOException("Mark not set");
            }
            ((FilterInputStream) this).in.reset();
            this.f17094ill = this.f17095;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int available() {
            return (int) Math.min(((FilterInputStream) this).in.available(), this.f17094ill);
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public long skip(long j) throws IOException {
            long jSkip = ((FilterInputStream) this).in.skip(Math.min(j, this.f17094ill));
            this.f17094ill -= jSkip;
            return jSkip;
        }

        public IL1Iii(InputStream inputStream, long j) {
            super(inputStream);
            this.f17095 = -1L;
            this.f17094ill = j;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            long j = this.f17094ill;
            if (j == 0) {
                return -1;
            }
            int i3 = ((FilterInputStream) this).in.read(bArr, i, (int) Math.min(i2, j));
            if (i3 != -1) {
                this.f17094ill -= (long) i3;
            }
            return i3;
        }
    }

    public static InputStream ILil(InputStream inputStream, long j) {
        return new IL1Iii(inputStream, j);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static byte[] m13150IL(InputStream inputStream) {
        return Ilil(inputStream, new ArrayDeque(20), 0);
    }

    public static int I1I(long j) {
        if (j > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (j < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) j;
    }

    public static byte[] IL1Iii(Queue queue, int i) {
        if (queue.isEmpty()) {
            return new byte[0];
        }
        byte[] bArr = (byte[]) queue.remove();
        if (bArr.length == i) {
            return bArr;
        }
        int length = i - bArr.length;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, i);
        while (length > 0) {
            byte[] bArr2 = (byte[]) queue.remove();
            int iMin = Math.min(length, bArr2.length);
            System.arraycopy(bArr2, 0, bArrCopyOf, i - length, iMin);
            length -= iMin;
        }
        return bArrCopyOf;
    }

    public static byte[] Ilil(InputStream inputStream, Queue queue, int i) throws IOException {
        int i2;
        int iMin = Math.min(8192, Math.max(128, Integer.highestOneBit(i) * 2));
        while (i < 2147483639) {
            int iMin2 = Math.min(iMin, 2147483639 - i);
            byte[] bArr = new byte[iMin2];
            queue.add(bArr);
            int i3 = 0;
            while (i3 < iMin2) {
                int i4 = inputStream.read(bArr, i3, iMin2 - i3);
                if (i4 == -1) {
                    return IL1Iii(queue, i);
                }
                i3 += i4;
                i += i4;
            }
            long j = iMin;
            if (iMin < 4096) {
                i2 = 4;
            } else {
                i2 = 2;
            }
            iMin = I1I(j * ((long) i2));
        }
        if (inputStream.read() == -1) {
            return IL1Iii(queue, 2147483639);
        }
        throw new OutOfMemoryError("input is too large to fit in a byte array");
    }
}
