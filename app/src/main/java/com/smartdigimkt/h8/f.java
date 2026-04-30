package com.smartdigimkt.h8;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
class f {
    private static final int d = 2048;
    private static final String e = "Invalid String";
    private char[] a;
    public byte[] b;
    public int c;

    public f(int i) {
        this(new byte[i], 0);
    }

    public static int f(int i) {
        if ((i >> 7) == 0) {
            return 1;
        }
        if ((i >> 14) == 0) {
            return 2;
        }
        if ((i >> 21) == 0) {
            return 3;
        }
        return (i >> 28) == 0 ? 4 : 5;
    }

    public byte a() {
        byte[] bArr = this.b;
        int i = this.c;
        this.c = i + 1;
        return bArr[i];
    }

    public int b() {
        byte[] bArr = this.b;
        int i = this.c;
        int i2 = ((bArr[i + 1] & 255) << 8) | (bArr[i] & 255);
        int i3 = i + 3;
        int i4 = i2 | ((bArr[i + 2] & 255) << 16);
        this.c = i + 4;
        return (bArr[i3] << 24) | i4;
    }

    public int c(int i) {
        byte[] bArr = this.b;
        int i2 = ((bArr[i + 1] & 255) << 8) | (bArr[i] & 255);
        return (bArr[i + 3] << 24) | i2 | ((bArr[i + 2] & 255) << 16);
    }

    public short d() {
        byte[] bArr = this.b;
        int i = this.c;
        int i2 = i + 1;
        int i3 = bArr[i] & 255;
        this.c = i + 2;
        return (short) ((bArr[i2] << 8) | i3);
    }

    public int e() {
        byte[] bArr = this.b;
        int i = this.c;
        int i2 = i + 1;
        this.c = i2;
        byte b = bArr[i];
        if ((b >> 7) == 0) {
            return b;
        }
        int i3 = i + 2;
        this.c = i3;
        int i4 = (bArr[i2] << 7) | (b & 127);
        if ((i4 >> 14) == 0) {
            return i4;
        }
        int i5 = i + 3;
        this.c = i5;
        int i6 = (i4 & 16383) | (bArr[i3] << 14);
        if ((i6 >> 21) == 0) {
            return i6;
        }
        int i7 = i + 4;
        this.c = i7;
        int i8 = (i6 & 2097151) | (bArr[i5] << 21);
        if ((i8 >> 28) == 0) {
            return i8;
        }
        this.c = i + 5;
        return (bArr[i7] << 28) | (i8 & 268435455);
    }

    public f(byte[] bArr) {
        this(bArr, 0);
    }

    public final void a(byte b) {
        byte[] bArr = this.b;
        int i = this.c;
        this.c = i + 1;
        bArr[i] = b;
    }

    public void b(int i, int i2) {
        byte[] bArr = this.b;
        bArr[i] = (byte) i2;
        bArr[i + 1] = (byte) (i2 >> 8);
        bArr[i + 2] = (byte) (i2 >> 16);
        bArr[i + 3] = (byte) (i2 >> 24);
    }

    public int c(com.smartdigimkt.i8.a aVar) {
        int iB = b();
        return aVar != null ? aVar.b(iB) : iB;
    }

    public long d(int i) {
        byte[] bArr = this.b;
        long j = (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40);
        return (((long) bArr[i + 7]) << 56) | j | ((255 & ((long) bArr[i + 6])) << 48);
    }

    public void g(int i) {
        byte[] bArr = this.b;
        int i2 = this.c;
        bArr[i2] = (byte) i;
        bArr[i2 + 1] = (byte) (i >> 8);
        bArr[i2 + 2] = (byte) (i >> 16);
        this.c = i2 + 4;
        bArr[i2 + 3] = (byte) (i >> 24);
    }

    public void h(int i) {
        this.c = c(this.c, i);
    }

    public f(byte[] bArr, int i) {
        this.a = null;
        this.b = bArr;
        this.c = i;
    }

    public void a(short s) {
        byte[] bArr = this.b;
        int i = this.c;
        bArr[i] = (byte) s;
        this.c = i + 2;
        bArr[i + 1] = (byte) (s >> 8);
    }

    public long d(com.smartdigimkt.i8.a aVar) {
        long jC = c();
        return aVar != null ? aVar.b(jC) : jC;
    }

    public int c(int i, int i2) {
        while ((i2 & (-128)) != 0) {
            this.b[i] = (byte) ((i2 & 127) | 128);
            i2 >>>= 7;
            i++;
        }
        int i3 = i + 1;
        this.b[i] = (byte) i2;
        return i3;
    }

    public void a(int i, long j) {
        byte[] bArr = this.b;
        bArr[i] = (byte) j;
        bArr[i + 1] = (byte) (j >> 8);
        bArr[i + 2] = (byte) (j >> 16);
        bArr[i + 3] = (byte) (j >> 24);
        bArr[i + 4] = (byte) (j >> 32);
        bArr[i + 5] = (byte) (j >> 40);
        bArr[i + 6] = (byte) (j >> 48);
        bArr[i + 7] = (byte) (j >> 56);
    }

    public float b(com.smartdigimkt.i8.a aVar) {
        return Float.intBitsToFloat(c(aVar));
    }

    public long c() {
        long jD = d(this.c);
        this.c += 8;
        return jD;
    }

    public String e(int i) {
        if (i < 0) {
            return null;
        }
        if (i == 0) {
            return "";
        }
        String str = i > 2048 ? new String(this.b, this.c, i, StandardCharsets.UTF_8) : a(this.b, this.c, i);
        this.c += i;
        return str;
    }

    public String b(com.smartdigimkt.i8.a aVar, int i) {
        String str;
        if (aVar != null && i > 0) {
            byte[] bArr = this.b;
            int i2 = this.c;
            byte[] bArrB = aVar.b(Arrays.copyOfRange(bArr, i2, i2 + i));
            if (bArrB == null) {
                str = null;
            } else {
                str = bArrB.length > 2048 ? new String(bArrB, StandardCharsets.UTF_8) : a(bArrB, 0, bArrB.length);
            }
            this.c += i;
            return str;
        }
        return e(i);
    }

    public void c(String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        a(str);
    }

    public static int b(String str) {
        int length = str.length();
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = i + 1;
            char cCharAt = str.charAt(i);
            if (cCharAt < 128) {
                i2++;
            } else if (cCharAt < 2048) {
                i2 += 2;
            } else if (cCharAt < 55296 || cCharAt > 57343) {
                i2 += 3;
            } else {
                i += 2;
                i2 += 4;
            }
            i = i3;
        }
        return i2;
    }

    public void a(long j) {
        a(this.c, j);
        this.c += 8;
    }

    private char[] b(int i) {
        char[] cArr;
        char[] cArr2 = this.a;
        if (cArr2 == null) {
            if (i <= 256) {
                cArr = new char[256];
            } else {
                cArr = new char[2048];
            }
            this.a = cArr;
            return cArr;
        }
        if (cArr2.length >= i) {
            return cArr2;
        }
        char[] cArr3 = new char[2048];
        this.a = cArr3;
        return cArr3;
    }

    public double a(com.smartdigimkt.i8.a aVar) {
        return Double.longBitsToDouble(d(aVar));
    }

    public byte[] a(int i) {
        byte[] bArr = new byte[i];
        System.arraycopy(this.b, this.c, bArr, 0, i);
        this.c += i;
        return bArr;
    }

    public byte[] a(com.smartdigimkt.i8.a aVar, int i) {
        byte[] bArrA = a(i);
        return aVar != null ? aVar.b(bArrA) : bArrA;
    }

    public void a(byte[] bArr) {
        int length = bArr.length;
        if (length > 0) {
            System.arraycopy(bArr, 0, this.b, this.c, length);
            this.c += length;
        }
    }

    public synchronized String a(byte[] bArr, int i, int i2) {
        char[] cArrB;
        int i3;
        int i4;
        try {
            cArrB = b(i2);
            int i5 = i2 + i;
            i3 = 0;
            while (i < i5) {
                int i6 = i + 1;
                byte b = bArr[i];
                if (b > 0) {
                    cArrB[i3] = (char) b;
                    i3++;
                    i = i6;
                } else {
                    if (b < -32) {
                        i += 2;
                        byte b2 = bArr[i6];
                        if (b >= -62 && b2 <= -65) {
                            i4 = i3 + 1;
                            cArrB[i3] = (char) ((b2 & 63) | ((b & 31) << 6));
                        } else {
                            throw new IllegalArgumentException(e);
                        }
                    } else if (b < -16) {
                        int i7 = i + 2;
                        byte b3 = bArr[i6];
                        i += 3;
                        byte b4 = bArr[i7];
                        if ((b != -32 || b3 >= -96) && ((b != -19 || b3 < -96) && b3 <= -65 && b4 <= -65)) {
                            i4 = i3 + 1;
                            cArrB[i3] = (char) (((b3 & 63) << 6) | ((b & 15) << 12) | (b4 & 63));
                        } else {
                            throw new IllegalArgumentException(e);
                        }
                    } else {
                        byte b5 = bArr[i6];
                        int i8 = i + 3;
                        byte b6 = bArr[i + 2];
                        i += 4;
                        byte b7 = bArr[i8];
                        if (b5 <= -65 && (((b << 28) + (b5 + 112)) >> 30) == 0 && b6 <= -65 && b7 <= -65) {
                            int i9 = ((b5 & 63) << 12) | ((b & 7) << 18) | ((b6 & 63) << 6) | (b7 & 63);
                            int i10 = i3 + 1;
                            cArrB[i3] = (char) ((i9 >>> 10) + 55232);
                            i3 += 2;
                            cArrB[i10] = (char) ((i9 & 1023) + 56320);
                        } else {
                            throw new IllegalArgumentException(e);
                        }
                    }
                    i3 = i4;
                }
            }
            if (i <= i5) {
            } else {
                throw new IllegalArgumentException(e);
            }
        } finally {
        }
        return new String(cArrB, 0, i3);
    }

    private void a(String str) {
        byte[] bArr = this.b;
        int i = this.c;
        int length = str.length();
        int i2 = 0;
        while (i2 < length) {
            int i3 = i2 + 1;
            char cCharAt = str.charAt(i2);
            if (cCharAt < 128) {
                bArr[i] = (byte) cCharAt;
                i++;
            } else if (cCharAt < 2048) {
                int i4 = i + 1;
                bArr[i] = (byte) ((cCharAt >>> 6) | 192);
                i += 2;
                bArr[i4] = (byte) ((cCharAt & '?') | 128);
            } else if (cCharAt >= 55296 && cCharAt <= 57343) {
                i2 += 2;
                int iCharAt = ((cCharAt << '\n') + str.charAt(i3)) - 56613888;
                bArr[i] = (byte) ((iCharAt >>> 18) | 240);
                bArr[i + 1] = (byte) (((iCharAt >>> 12) & 63) | 128);
                int i5 = i + 3;
                bArr[i + 2] = (byte) (((iCharAt >>> 6) & 63) | 128);
                i += 4;
                bArr[i5] = (byte) ((iCharAt & 63) | 128);
            } else {
                bArr[i] = (byte) ((cCharAt >>> '\f') | 224);
                int i6 = i + 2;
                bArr[i + 1] = (byte) (((cCharAt >>> 6) & 63) | 128);
                i += 3;
                bArr[i6] = (byte) ((cCharAt & '?') | 128);
            }
            i2 = i3;
        }
        this.c = i;
    }

    public long a(int i, int i2) {
        long jD = 0;
        if (i2 <= 0) {
            return 0L;
        }
        int i3 = i2 >> 3;
        int i4 = i2 & 7;
        int i5 = 0;
        int i6 = i;
        for (int i7 = 0; i7 < i3; i7++) {
            jD ^= d(i6);
            i6 += 8;
        }
        int i8 = i4 << 3;
        while (i5 < i8) {
            jD ^= (((long) this.b[i6]) & 255) << i5;
            i5 += 8;
            i6++;
        }
        int i9 = (i & 7) << 3;
        return (jD >>> (64 - i9)) | (jD << i9);
    }
}
