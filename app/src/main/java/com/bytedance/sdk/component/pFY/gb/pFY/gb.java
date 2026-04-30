package com.bytedance.sdk.component.pFY.gb.pFY;

import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class gb implements ax, pFY, Cloneable, ByteChannel, AutoCloseable {
    private static final byte[] ax = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};
    jK gb;
    long pFY;

    public String ax() {
        try {
            return gb(this.pFY, id.gb);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public void close() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gb)) {
            return false;
        }
        gb gbVar = (gb) obj;
        long j = this.pFY;
        if (j != gbVar.pFY) {
            return false;
        }
        long j2 = 0;
        if (j == 0) {
            return true;
        }
        jK jKVar = this.gb;
        jK jKVar2 = gbVar.gb;
        int i = jKVar.pFY;
        int i2 = jKVar2.pFY;
        while (j2 < this.pFY) {
            long jMin = Math.min(jKVar.ax - i, jKVar2.ax - i2);
            int i3 = 0;
            while (i3 < jMin) {
                int i4 = i + 1;
                int i5 = i2 + 1;
                if (jKVar.gb[i] != jKVar2.gb[i2]) {
                    return false;
                }
                i3++;
                i = i4;
                i2 = i5;
            }
            if (i == jKVar.ax) {
                jKVar = jKVar.cHk;
                i = jKVar.pFY;
            }
            if (i2 == jKVar2.ax) {
                jKVar2 = jKVar2.cHk;
                i2 = jKVar2.pFY;
            }
            j2 += jMin;
        }
        return true;
    }

    @Override // java.io.Flushable
    public void flush() {
    }

    public boolean gb() {
        return this.pFY == 0;
    }

    /* JADX INFO: renamed from: gq, reason: merged with bridge method [inline-methods] */
    public gb clone() {
        gb gbVar = new gb();
        if (this.pFY == 0) {
            return gbVar;
        }
        jK jKVarGb = this.gb.gb();
        gbVar.gb = jKVarGb;
        jKVarGb.Czi = jKVarGb;
        jKVarGb.cHk = jKVarGb;
        jK jKVar = this.gb;
        while (true) {
            jKVar = jKVar.cHk;
            if (jKVar == this.gb) {
                gbVar.pFY = this.pFY;
                return gbVar;
            }
            gbVar.gb.Czi.gb(jKVar.gb());
        }
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    public byte pFY() {
        long j = this.pFY;
        if (j == 0) {
            throw new IllegalStateException("size == 0");
        }
        jK jKVar = this.gb;
        int i = jKVar.pFY;
        int i2 = jKVar.ax;
        int i3 = i + 1;
        byte b = jKVar.gb[i];
        this.pFY = j - 1;
        if (i3 != i2) {
            jKVar.pFY = i3;
            return b;
        }
        this.gb = jKVar.pFY();
        cHk.gb(jKVar);
        return b;
    }

    public String gb(long j, Charset charset) throws EOFException {
        id.gb(this.pFY, 0L, j);
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        if (j > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: ".concat(String.valueOf(j)));
        }
        if (j == 0) {
            return "";
        }
        jK jKVar = this.gb;
        int i = jKVar.pFY;
        if (((long) i) + j > jKVar.ax) {
            return new String(gb(j), charset);
        }
        String str = new String(jKVar.gb, i, (int) j, charset);
        int i2 = (int) (((long) jKVar.pFY) + j);
        jKVar.pFY = i2;
        this.pFY -= j;
        if (i2 == jKVar.ax) {
            this.gb = jKVar.pFY();
            cHk.gb(jKVar);
        }
        return str;
    }

    public int hashCode() {
        jK jKVar = this.gb;
        if (jKVar == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = jKVar.ax;
            for (int i3 = jKVar.pFY; i3 < i2; i3++) {
                i = (i * 31) + jKVar.gb[i3];
            }
            jKVar = jKVar.cHk;
        } while (jKVar != this.gb);
        return i;
    }

    public final gq jK() {
        long j = this.pFY;
        if (j <= 2147483647L) {
            return gq((int) j);
        }
        throw new IllegalArgumentException("size > Integer.MAX_VALUE: " + this.pFY);
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        jK jKVar = this.gb;
        if (jKVar == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), jKVar.ax - jKVar.pFY);
        byteBuffer.put(jKVar.gb, jKVar.pFY, iMin);
        int i = jKVar.pFY + iMin;
        jKVar.pFY = i;
        this.pFY -= (long) iMin;
        if (i == jKVar.ax) {
            this.gb = jKVar.pFY();
            cHk.gb(jKVar);
        }
        return iMin;
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer == null) {
            throw new IllegalArgumentException("source == null");
        }
        int iRemaining = byteBuffer.remaining();
        int i = iRemaining;
        while (i > 0) {
            jK jKVarAx = ax(1);
            int iMin = Math.min(i, 8192 - jKVarAx.ax);
            byteBuffer.get(jKVarAx.gb, jKVarAx.ax, iMin);
            i -= iMin;
            jKVarAx.ax += iMin;
        }
        this.pFY += (long) iRemaining;
        return iRemaining;
    }

    public jK ax(int i) {
        if (i > 0 && i <= 8192) {
            jK jKVar = this.gb;
            if (jKVar == null) {
                jK jKVarGb = cHk.gb();
                this.gb = jKVarGb;
                jKVarGb.Czi = jKVarGb;
                jKVarGb.cHk = jKVarGb;
                return jKVarGb;
            }
            jK jKVar2 = jKVar.Czi;
            return (jKVar2.ax + i > 8192 || !jKVar2.jK) ? jKVar2.gb(cHk.gb()) : jKVar2;
        }
        throw new IllegalArgumentException();
    }

    public String toString() {
        return jK().toString();
    }

    public final gq gq(int i) {
        if (i == 0) {
            return gq.ax;
        }
        return new Czi(this, i);
    }

    public gb pFY(byte[] bArr, int i, int i2) {
        if (bArr != null) {
            long j = i2;
            id.gb(bArr.length, i, j);
            int i3 = i2 + i;
            while (i < i3) {
                jK jKVarAx = ax(1);
                int iMin = Math.min(i3 - i, 8192 - jKVarAx.ax);
                System.arraycopy(bArr, i, jKVarAx.gb, jKVarAx.ax, iMin);
                i += iMin;
                jKVarAx.ax += iMin;
            }
            this.pFY += j;
            return this;
        }
        throw new IllegalArgumentException("source == null");
    }

    public byte[] gb(long j) throws EOFException {
        id.gb(this.pFY, 0L, j);
        if (j <= 2147483647L) {
            byte[] bArr = new byte[(int) j];
            gb(bArr);
            return bArr;
        }
        throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: ".concat(String.valueOf(j)));
    }

    public void gb(byte[] bArr) throws EOFException {
        int i = 0;
        while (i < bArr.length) {
            int iGb = gb(bArr, i, bArr.length - i);
            if (iGb == -1) {
                throw new EOFException();
            }
            i += iGb;
        }
    }

    public gb pFY(int i) {
        jK jKVarAx = ax(1);
        byte[] bArr = jKVarAx.gb;
        int i2 = jKVarAx.ax;
        jKVarAx.ax = i2 + 1;
        bArr[i2] = (byte) i;
        this.pFY++;
        return this;
    }

    public int gb(byte[] bArr, int i, int i2) {
        id.gb(bArr.length, i, i2);
        jK jKVar = this.gb;
        if (jKVar == null) {
            return -1;
        }
        int iMin = Math.min(i2, jKVar.ax - jKVar.pFY);
        System.arraycopy(jKVar.gb, jKVar.pFY, bArr, i, iMin);
        int i3 = jKVar.pFY + iMin;
        jKVar.pFY = i3;
        this.pFY -= (long) iMin;
        if (i3 == jKVar.ax) {
            this.gb = jKVar.pFY();
            cHk.gb(jKVar);
        }
        return iMin;
    }

    public gb pFY(long j) {
        if (j == 0) {
            return pFY(48);
        }
        int iNumberOfTrailingZeros = (Long.numberOfTrailingZeros(Long.highestOneBit(j)) / 4) + 1;
        jK jKVarAx = ax(iNumberOfTrailingZeros);
        byte[] bArr = jKVarAx.gb;
        int i = jKVarAx.ax;
        for (int i2 = (i + iNumberOfTrailingZeros) - 1; i2 >= i; i2--) {
            bArr[i2] = ax[(int) (15 & j)];
            j >>>= 4;
        }
        jKVarAx.ax += iNumberOfTrailingZeros;
        this.pFY += (long) iNumberOfTrailingZeros;
        return this;
    }

    public gb gb(String str) {
        return gb(str, 0, str.length());
    }

    public gb gb(String str, int i, int i2) {
        char cCharAt;
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i < 0) {
            throw new IllegalArgumentException("beginIndex < 0: ".concat(String.valueOf(i)));
        }
        if (i2 >= i) {
            if (i2 > str.length()) {
                throw new IllegalArgumentException("endIndex > string.length: " + i2 + " > " + str.length());
            }
            while (i < i2) {
                char cCharAt2 = str.charAt(i);
                if (cCharAt2 < 128) {
                    jK jKVarAx = ax(1);
                    byte[] bArr = jKVarAx.gb;
                    int i3 = jKVarAx.ax - i;
                    int iMin = Math.min(i2, 8192 - i3);
                    int i4 = i + 1;
                    bArr[i + i3] = (byte) cCharAt2;
                    while (true) {
                        i = i4;
                        if (i >= iMin || (cCharAt = str.charAt(i)) >= 128) {
                            break;
                        }
                        i4 = i + 1;
                        bArr[i + i3] = (byte) cCharAt;
                    }
                    int i5 = jKVarAx.ax;
                    int i6 = (i3 + i) - i5;
                    jKVarAx.ax = i5 + i6;
                    this.pFY += (long) i6;
                } else {
                    if (cCharAt2 < 2048) {
                        pFY((cCharAt2 >> 6) | 192);
                        pFY((cCharAt2 & '?') | 128);
                    } else if (cCharAt2 >= 55296 && cCharAt2 <= 57343) {
                        int i7 = i + 1;
                        char cCharAt3 = i7 < i2 ? str.charAt(i7) : (char) 0;
                        if (cCharAt2 <= 56319 && cCharAt3 >= 56320 && cCharAt3 <= 57343) {
                            int i8 = (((cCharAt2 & 10239) << 10) | (9215 & cCharAt3)) + 65536;
                            pFY((i8 >> 18) | 240);
                            pFY(((i8 >> 12) & 63) | 128);
                            pFY(((i8 >> 6) & 63) | 128);
                            pFY((i8 & 63) | 128);
                            i += 2;
                        } else {
                            pFY(63);
                            i = i7;
                        }
                    } else {
                        pFY((cCharAt2 >> '\f') | 224);
                        pFY(((cCharAt2 >> 6) & 63) | 128);
                        pFY((cCharAt2 & '?') | 128);
                    }
                    i++;
                }
            }
            return this;
        }
        throw new IllegalArgumentException("endIndex < beginIndex: " + i2 + " < " + i);
    }

    public gb gb(int i) {
        if (i < 128) {
            pFY(i);
            return this;
        }
        if (i < 2048) {
            pFY((i >> 6) | 192);
            pFY((i & 63) | 128);
            return this;
        }
        if (i < 65536) {
            if (i >= 55296 && i <= 57343) {
                pFY(63);
                return this;
            }
            pFY((i >> 12) | 224);
            pFY(((i >> 6) & 63) | 128);
            pFY((i & 63) | 128);
            return this;
        }
        if (i <= 1114111) {
            pFY((i >> 18) | 240);
            pFY(((i >> 12) & 63) | 128);
            pFY(((i >> 6) & 63) | 128);
            pFY((i & 63) | 128);
            return this;
        }
        throw new IllegalArgumentException("Unexpected code point: " + Integer.toHexString(i));
    }

    public gb gb(String str, int i, int i2, Charset charset) {
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i < 0) {
            throw new IllegalAccessError("beginIndex < 0: ".concat(String.valueOf(i)));
        }
        if (i2 >= i) {
            if (i2 > str.length()) {
                throw new IllegalArgumentException("endIndex > string.length: " + i2 + " > " + str.length());
            }
            if (charset != null) {
                if (charset.equals(id.gb)) {
                    return gb(str, i, i2);
                }
                byte[] bytes = str.substring(i, i2).getBytes(charset);
                return pFY(bytes, 0, bytes.length);
            }
            throw new IllegalArgumentException("charset == null");
        }
        throw new IllegalArgumentException("endIndex < beginIndex: " + i2 + " < " + i);
    }
}
