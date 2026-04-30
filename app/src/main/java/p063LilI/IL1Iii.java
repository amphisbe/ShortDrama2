package p063LilI;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.SparseArray;
import androidx.core.view.ViewCompat;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class IL1Iii {

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static final byte[] f1913IiL = {0, 7, 8, 15};

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static final byte[] f1914L11I = {0, 119, -120, -1};

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static final byte[] f1915il = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final Canvas f23045I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Paint f23046IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Paint f23047ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final C0065IL1Iii f23048Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final ILil f1916IL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public Bitmap f1917iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final L11I f1918lLi1LL;

    /* JADX INFO: renamed from: Lil丨I丨.IL1Iii$L丨1丨1丨I, reason: invalid class name */
    public static final class L11I {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final int f23067IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final int f23068ILil;

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public ILil f1927IiL;

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public IL f1928L11I;

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final SparseArray f23066I1I = new SparseArray();

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final SparseArray f1926IL = new SparseArray();

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public final SparseArray f23069Ilil = new SparseArray();

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public final SparseArray f1930lLi1LL = new SparseArray();

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public final SparseArray f1929iILLL1 = new SparseArray();

        public void IL1Iii() {
            this.f23066I1I.clear();
            this.f1926IL.clear();
            this.f23069Ilil.clear();
            this.f1930lLi1LL.clear();
            this.f1929iILLL1.clear();
            this.f1927IiL = null;
            this.f1928L11I = null;
        }

        public L11I(int i, int i2) {
            this.f23067IL1Iii = i;
            this.f23068ILil = i2;
        }
    }

    /* JADX INFO: renamed from: Lil丨I丨.IL1Iii$iI丨LLL1, reason: invalid class name */
    public static final class iILLL1 {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final int f23070I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final int f23071IL1Iii;

        /* JADX INFO: renamed from: ILL, reason: collision with root package name */
        public final SparseArray f23072ILL;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final boolean f23073ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public final int f23074Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final int f1931IL;

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public final int f1932IiL;

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public final int f1933L11I;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public final int f1934iILLL1;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public final int f1935lLi1LL;

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public final int f1936il;

        public void IL1Iii(iILLL1 iilll1) {
            SparseArray sparseArray = iilll1.f23072ILL;
            for (int i = 0; i < sparseArray.size(); i++) {
                this.f23072ILL.put(sparseArray.keyAt(i), (IiL) sparseArray.valueAt(i));
            }
        }

        public iILLL1(int i, boolean z, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, SparseArray sparseArray) {
            this.f23071IL1Iii = i;
            this.f23073ILil = z;
            this.f23070I1I = i2;
            this.f1931IL = i3;
            this.f23074Ilil = i4;
            this.f1935lLi1LL = i5;
            this.f1934iILLL1 = i6;
            this.f1932IiL = i7;
            this.f1933L11I = i8;
            this.f1936il = i9;
            this.f23072ILL = sparseArray;
        }
    }

    public static void ILL(I1I i1i, C0065IL1Iii c0065IL1Iii, int i, int i2, int i3, Paint paint, Canvas canvas) {
        int[] iArr = i == 3 ? c0065IL1Iii.f1920IL : i == 2 ? c0065IL1Iii.f23052I1I : c0065IL1Iii.f23054ILil;
        m2403il(i1i.f23049I1I, iArr, i, i2, i3, paint, canvas);
        m2403il(i1i.f1919IL, iArr, i, i2, i3 + 1, paint, canvas);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static int m2396IiL(ParsableBitArray parsableBitArray, int[] iArr, byte[] bArr, int i, int i2, Paint paint, Canvas canvas) {
        boolean z;
        int i3;
        int bits;
        int bits2;
        boolean z2 = false;
        while (true) {
            int bits3 = parsableBitArray.readBits(4);
            if (bits3 != 0) {
                z = z2;
                i3 = 1;
            } else if (parsableBitArray.readBit()) {
                if (parsableBitArray.readBit()) {
                    int bits4 = parsableBitArray.readBits(2);
                    if (bits4 == 0) {
                        z = z2;
                        i3 = 1;
                        bits3 = 0;
                    } else if (bits4 == 1) {
                        bits3 = 0;
                        i3 = 2;
                        z = z2;
                    } else if (bits4 == 2) {
                        bits = parsableBitArray.readBits(4) + 9;
                        bits2 = parsableBitArray.readBits(4);
                    } else if (bits4 != 3) {
                        z = z2;
                        bits3 = 0;
                        i3 = 0;
                    } else {
                        bits = parsableBitArray.readBits(8) + 25;
                        bits2 = parsableBitArray.readBits(4);
                    }
                } else {
                    bits = parsableBitArray.readBits(2) + 4;
                    bits2 = parsableBitArray.readBits(4);
                }
                z = z2;
                i3 = bits;
                bits3 = bits2;
            } else {
                int bits5 = parsableBitArray.readBits(3);
                if (bits5 != 0) {
                    z = z2;
                    i3 = bits5 + 2;
                    bits3 = 0;
                } else {
                    z = true;
                    bits3 = 0;
                    i3 = 0;
                }
            }
            if (i3 != 0 && paint != null) {
                if (bArr != null) {
                    bits3 = bArr[bits3];
                }
                paint.setColor(iArr[bits3]);
                canvas.drawRect(i, i2, i + i3, 1 + i2, paint);
            }
            i += i3;
            if (z) {
                return i;
            }
            z2 = z;
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static int m2398L11I(ParsableBitArray parsableBitArray, int[] iArr, byte[] bArr, int i, int i2, Paint paint, Canvas canvas) {
        boolean z;
        int bits;
        boolean z2 = false;
        while (true) {
            int bits2 = parsableBitArray.readBits(8);
            if (bits2 != 0) {
                z = z2;
                bits = 1;
            } else if (parsableBitArray.readBit()) {
                z = z2;
                bits = parsableBitArray.readBits(7);
                bits2 = parsableBitArray.readBits(8);
            } else {
                int bits3 = parsableBitArray.readBits(7);
                if (bits3 != 0) {
                    z = z2;
                    bits = bits3;
                    bits2 = 0;
                } else {
                    z = true;
                    bits2 = 0;
                    bits = 0;
                }
            }
            if (bits != 0 && paint != null) {
                if (bArr != null) {
                    bits2 = bArr[bits2];
                }
                paint.setColor(iArr[bits2]);
                canvas.drawRect(i, i2, i + bits, 1 + i2, paint);
            }
            i += bits;
            if (z) {
                return i;
            }
            z2 = z;
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static int m2399iILLL1(ParsableBitArray parsableBitArray, int[] iArr, byte[] bArr, int i, int i2, Paint paint, Canvas canvas) {
        boolean z;
        int i3;
        int bits;
        int bits2;
        boolean z2 = false;
        while (true) {
            int bits3 = parsableBitArray.readBits(2);
            if (bits3 != 0) {
                z = z2;
                i3 = 1;
            } else {
                if (parsableBitArray.readBit()) {
                    bits = parsableBitArray.readBits(3) + 3;
                    bits2 = parsableBitArray.readBits(2);
                } else {
                    if (parsableBitArray.readBit()) {
                        z = z2;
                        i3 = 1;
                    } else {
                        int bits4 = parsableBitArray.readBits(2);
                        if (bits4 == 0) {
                            z = true;
                        } else if (bits4 == 1) {
                            z = z2;
                            i3 = 2;
                        } else if (bits4 == 2) {
                            bits = parsableBitArray.readBits(4) + 12;
                            bits2 = parsableBitArray.readBits(2);
                        } else if (bits4 != 3) {
                            z = z2;
                        } else {
                            bits = parsableBitArray.readBits(8) + 29;
                            bits2 = parsableBitArray.readBits(2);
                        }
                        bits3 = 0;
                        i3 = 0;
                    }
                    bits3 = 0;
                }
                z = z2;
                i3 = bits;
                bits3 = bits2;
            }
            if (i3 != 0 && paint != null) {
                if (bArr != null) {
                    bits3 = bArr[bits3];
                }
                paint.setColor(iArr[bits3]);
                canvas.drawRect(i, i2, i + i3, 1 + i2, paint);
            }
            i += i3;
            if (z) {
                return i;
            }
            z2 = z;
        }
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static ILil m2400lIiI(ParsableBitArray parsableBitArray) {
        int i;
        int i2;
        int i3;
        int bits;
        parsableBitArray.skipBits(4);
        boolean bit = parsableBitArray.readBit();
        parsableBitArray.skipBits(3);
        int bits2 = parsableBitArray.readBits(16);
        int bits3 = parsableBitArray.readBits(16);
        if (bit) {
            int bits4 = parsableBitArray.readBits(16);
            int bits5 = parsableBitArray.readBits(16);
            int bits6 = parsableBitArray.readBits(16);
            bits = parsableBitArray.readBits(16);
            i3 = bits5;
            i2 = bits6;
            i = bits4;
        } else {
            i = 0;
            i2 = 0;
            i3 = bits2;
            bits = bits3;
        }
        return new ILil(bits2, bits3, i, i3, i2, bits);
    }

    public static final class I1I {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final byte[] f23049I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final int f23050IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final boolean f23051ILil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final byte[] f1919IL;

        public I1I(int i, boolean z, byte[] bArr, byte[] bArr2) {
            this.f23050IL1Iii = i;
            this.f23051ILil = z;
            this.f23049I1I = bArr;
            this.f1919IL = bArr2;
        }
    }

    /* JADX INFO: renamed from: Lil丨I丨.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public static final class C0065IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final int[] f23052I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final int f23053IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final int[] f23054ILil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final int[] f1920IL;

        public C0065IL1Iii(int i, int[] iArr, int[] iArr2, int[] iArr3) {
            this.f23053IL1Iii = i;
            this.f23054ILil = iArr;
            this.f23052I1I = iArr2;
            this.f1920IL = iArr3;
        }
    }

    public static final class ILil {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final int f23055I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final int f23056IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final int f23057ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public final int f23058Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final int f1921IL;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public final int f1922lLi1LL;

        public ILil(int i, int i2, int i3, int i4, int i5, int i6) {
            this.f23056IL1Iii = i;
            this.f23057ILil = i2;
            this.f23055I1I = i3;
            this.f1921IL = i4;
            this.f23058Ilil = i5;
            this.f1922lLi1LL = i6;
        }
    }

    /* JADX INFO: renamed from: Lil丨I丨.IL1Iii$I丨L, reason: invalid class name */
    public static final class IL {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final int f23059I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final int f23060IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final int f23061ILil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final SparseArray f1923IL;

        public IL(int i, int i2, int i3, SparseArray sparseArray) {
            this.f23060IL1Iii = i;
            this.f23061ILil = i2;
            this.f23059I1I = i3;
            this.f1923IL = sparseArray;
        }
    }

    /* JADX INFO: renamed from: Lil丨I丨.IL1Iii$I丨iL, reason: invalid class name */
    public static final class IiL {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final int f23062I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final int f23063IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final int f23064ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public final int f23065Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final int f1924IL;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public final int f1925lLi1LL;

        public IiL(int i, int i2, int i3, int i4, int i5, int i6) {
            this.f23063IL1Iii = i;
            this.f23064ILil = i2;
            this.f23062I1I = i3;
            this.f1924IL = i4;
            this.f23065Ilil = i5;
            this.f1925lLi1LL = i6;
        }
    }

    /* JADX INFO: renamed from: Lil丨I丨.IL1Iii$l丨Li1LL, reason: invalid class name */
    public static final class lLi1LL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final int f23075IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final int f23076ILil;

        public lLi1LL(int i, int i2) {
            this.f23075IL1Iii = i;
            this.f23076ILil = i2;
        }
    }

    public static int[] I1I() {
        return new int[]{0, -1, ViewCompat.MEASURED_STATE_MASK, -8421505};
    }

    public static byte[] IL1Iii(int i, int i2, ParsableBitArray parsableBitArray) {
        byte[] bArr = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr[i3] = (byte) parsableBitArray.readBits(i2);
        }
        return bArr;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static I1I m2394ILl(ParsableBitArray parsableBitArray) {
        byte[] bArr;
        int bits = parsableBitArray.readBits(16);
        parsableBitArray.skipBits(4);
        int bits2 = parsableBitArray.readBits(2);
        boolean bit = parsableBitArray.readBit();
        parsableBitArray.skipBits(1);
        byte[] bArr2 = Util.EMPTY_BYTE_ARRAY;
        if (bits2 != 1) {
            if (bits2 == 0) {
                int bits3 = parsableBitArray.readBits(16);
                int bits4 = parsableBitArray.readBits(16);
                if (bits3 > 0) {
                    bArr2 = new byte[bits3];
                    parsableBitArray.readBytes(bArr2, 0, bits3);
                }
                if (bits4 > 0) {
                    bArr = new byte[bits4];
                    parsableBitArray.readBytes(bArr, 0, bits4);
                }
            }
            return new I1I(bits, bit, bArr2, bArr);
        }
        parsableBitArray.skipBits(parsableBitArray.readBits(8) * 16);
        bArr = bArr2;
        return new I1I(bits, bit, bArr2, bArr);
    }

    public static int[] Ilil() {
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i = 0; i < 256; i++) {
            if (i < 8) {
                iArr[i] = m2402lLi1LL(63, (i & 1) != 0 ? 255 : 0, (i & 2) != 0 ? 255 : 0, (i & 4) == 0 ? 0 : 255);
            } else {
                int i2 = i & 136;
                if (i2 == 0) {
                    iArr[i] = m2402lLi1LL(255, ((i & 1) != 0 ? 85 : 0) + ((i & 16) != 0 ? 170 : 0), ((i & 2) != 0 ? 85 : 0) + ((i & 32) != 0 ? 170 : 0), ((i & 4) == 0 ? 0 : 85) + ((i & 64) == 0 ? 0 : 170));
                } else if (i2 == 8) {
                    iArr[i] = m2402lLi1LL(127, ((i & 1) != 0 ? 85 : 0) + ((i & 16) != 0 ? 170 : 0), ((i & 2) != 0 ? 85 : 0) + ((i & 32) != 0 ? 170 : 0), ((i & 4) == 0 ? 0 : 85) + ((i & 64) == 0 ? 0 : 170));
                } else if (i2 == 128) {
                    iArr[i] = m2402lLi1LL(255, ((i & 1) != 0 ? 43 : 0) + 127 + ((i & 16) != 0 ? 85 : 0), ((i & 2) != 0 ? 43 : 0) + 127 + ((i & 32) != 0 ? 85 : 0), ((i & 4) == 0 ? 0 : 43) + 127 + ((i & 64) == 0 ? 0 : 85));
                } else if (i2 == 136) {
                    iArr[i] = m2402lLi1LL(255, ((i & 1) != 0 ? 43 : 0) + ((i & 16) != 0 ? 85 : 0), ((i & 2) != 0 ? 43 : 0) + ((i & 32) != 0 ? 85 : 0), ((i & 4) == 0 ? 0 : 43) + ((i & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static int[] m2395IL() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i = 1; i < 16; i++) {
            if (i < 8) {
                iArr[i] = m2402lLi1LL(255, (i & 1) != 0 ? 255 : 0, (i & 2) != 0 ? 255 : 0, (i & 4) != 0 ? 255 : 0);
            } else {
                iArr[i] = m2402lLi1LL(255, (i & 1) != 0 ? 127 : 0, (i & 2) != 0 ? 127 : 0, (i & 4) == 0 ? 0 : 127);
            }
        }
        return iArr;
    }

    public static IL Lil(ParsableBitArray parsableBitArray, int i) {
        int bits = parsableBitArray.readBits(8);
        int bits2 = parsableBitArray.readBits(4);
        int bits3 = parsableBitArray.readBits(2);
        parsableBitArray.skipBits(2);
        int i2 = i - 2;
        SparseArray sparseArray = new SparseArray();
        while (i2 > 0) {
            int bits4 = parsableBitArray.readBits(8);
            parsableBitArray.skipBits(8);
            i2 -= 6;
            sparseArray.put(bits4, new lLi1LL(parsableBitArray.readBits(16), parsableBitArray.readBits(16)));
        }
        return new IL(bits, bits2, bits3, sparseArray);
    }

    public static iILLL1 LlLI1(ParsableBitArray parsableBitArray, int i) {
        int i2;
        int bits;
        int bits2;
        char c;
        int bits3 = parsableBitArray.readBits(8);
        int i3 = 4;
        parsableBitArray.skipBits(4);
        boolean bit = parsableBitArray.readBit();
        parsableBitArray.skipBits(3);
        int i4 = 16;
        int bits4 = parsableBitArray.readBits(16);
        int bits5 = parsableBitArray.readBits(16);
        int bits6 = parsableBitArray.readBits(3);
        int bits7 = parsableBitArray.readBits(3);
        int i5 = 2;
        parsableBitArray.skipBits(2);
        int bits8 = parsableBitArray.readBits(8);
        int bits9 = parsableBitArray.readBits(8);
        int bits10 = parsableBitArray.readBits(4);
        int bits11 = parsableBitArray.readBits(2);
        parsableBitArray.skipBits(2);
        int i6 = i - 10;
        SparseArray sparseArray = new SparseArray();
        while (i6 > 0) {
            int bits12 = parsableBitArray.readBits(i4);
            int bits13 = parsableBitArray.readBits(i5);
            int bits14 = parsableBitArray.readBits(i5);
            int bits15 = parsableBitArray.readBits(12);
            parsableBitArray.skipBits(i3);
            int bits16 = parsableBitArray.readBits(12);
            int i7 = i6 - 6;
            if (bits13 != 1) {
                i2 = 2;
                if (bits13 != 2) {
                    bits2 = 0;
                    bits = 0;
                    i6 = i7;
                    c = '\b';
                }
                sparseArray.put(bits12, new IiL(bits13, bits14, bits15, bits16, bits2, bits));
                i4 = 16;
                i5 = i2;
                i3 = 4;
            } else {
                i2 = 2;
            }
            c = '\b';
            i6 -= 8;
            bits2 = parsableBitArray.readBits(8);
            bits = parsableBitArray.readBits(8);
            sparseArray.put(bits12, new IiL(bits13, bits14, bits15, bits16, bits2, bits));
            i4 = 16;
            i5 = i2;
            i3 = 4;
        }
        return new iILLL1(bits3, bit, bits4, bits5, bits6, bits7, bits8, bits9, bits10, bits11, sparseArray);
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static C0065IL1Iii m2397Ll1(ParsableBitArray parsableBitArray, int i) {
        int bits;
        int i2;
        int bits2;
        int bits3;
        int bits4;
        int i3 = 8;
        int bits5 = parsableBitArray.readBits(8);
        parsableBitArray.skipBits(8);
        int i4 = 2;
        int i5 = i - 2;
        int[] iArrI1I = I1I();
        int[] iArrM2395IL = m2395IL();
        int[] iArrIlil = Ilil();
        while (i5 > 0) {
            int bits6 = parsableBitArray.readBits(i3);
            int bits7 = parsableBitArray.readBits(i3);
            int[] iArr = (bits7 & 128) != 0 ? iArrI1I : (bits7 & 64) != 0 ? iArrM2395IL : iArrIlil;
            if ((bits7 & 1) != 0) {
                bits3 = parsableBitArray.readBits(i3);
                bits4 = parsableBitArray.readBits(i3);
                bits = parsableBitArray.readBits(i3);
                bits2 = parsableBitArray.readBits(i3);
                i2 = i5 - 6;
            } else {
                int bits8 = parsableBitArray.readBits(6) << i4;
                int bits9 = parsableBitArray.readBits(4) << 4;
                bits = parsableBitArray.readBits(4) << 4;
                i2 = i5 - 4;
                bits2 = parsableBitArray.readBits(i4) << 6;
                bits3 = bits8;
                bits4 = bits9;
            }
            if (bits3 == 0) {
                bits2 = 255;
                bits4 = 0;
                bits = 0;
            }
            double d = bits3;
            double d2 = bits4 - 128;
            double d3 = bits - 128;
            iArr[bits6] = m2402lLi1LL((byte) (255 - (bits2 & 255)), Util.constrainValue((int) (d + (1.402d * d2)), 0, 255), Util.constrainValue((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 0, 255), Util.constrainValue((int) (d + (d3 * 1.772d)), 0, 255));
            i5 = i2;
            bits5 = bits5;
            i3 = 8;
            i4 = 2;
        }
        return new C0065IL1Iii(bits5, iArrI1I, iArrM2395IL, iArrIlil);
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static void m2401llL1ii(ParsableBitArray parsableBitArray, L11I l11i) {
        iILLL1 iilll1;
        int bits = parsableBitArray.readBits(8);
        int bits2 = parsableBitArray.readBits(16);
        int bits3 = parsableBitArray.readBits(16);
        int bytePosition = parsableBitArray.getBytePosition() + bits3;
        if (bits3 * 8 > parsableBitArray.bitsLeft()) {
            Log.w("DvbParser", "Data field length exceeds limit");
            parsableBitArray.skipBits(parsableBitArray.bitsLeft());
            return;
        }
        switch (bits) {
            case 16:
                if (bits2 == l11i.f23067IL1Iii) {
                    IL il2 = l11i.f1928L11I;
                    IL ilLil = Lil(parsableBitArray, bits3);
                    if (ilLil.f23059I1I != 0) {
                        l11i.f1928L11I = ilLil;
                        l11i.f23066I1I.clear();
                        l11i.f1926IL.clear();
                        l11i.f23069Ilil.clear();
                    } else if (il2 != null && il2.f23061ILil != ilLil.f23061ILil) {
                        l11i.f1928L11I = ilLil;
                    }
                }
                break;
            case 17:
                IL il3 = l11i.f1928L11I;
                if (bits2 == l11i.f23067IL1Iii && il3 != null) {
                    iILLL1 iilll1LlLI1 = LlLI1(parsableBitArray, bits3);
                    if (il3.f23059I1I == 0 && (iilll1 = (iILLL1) l11i.f23066I1I.get(iilll1LlLI1.f23071IL1Iii)) != null) {
                        iilll1LlLI1.IL1Iii(iilll1);
                    }
                    l11i.f23066I1I.put(iilll1LlLI1.f23071IL1Iii, iilll1LlLI1);
                }
                break;
            case 18:
                if (bits2 == l11i.f23067IL1Iii) {
                    C0065IL1Iii c0065IL1IiiM2397Ll1 = m2397Ll1(parsableBitArray, bits3);
                    l11i.f1926IL.put(c0065IL1IiiM2397Ll1.f23053IL1Iii, c0065IL1IiiM2397Ll1);
                } else if (bits2 == l11i.f23068ILil) {
                    C0065IL1Iii c0065IL1IiiM2397Ll12 = m2397Ll1(parsableBitArray, bits3);
                    l11i.f1930lLi1LL.put(c0065IL1IiiM2397Ll12.f23053IL1Iii, c0065IL1IiiM2397Ll12);
                }
                break;
            case 19:
                if (bits2 == l11i.f23067IL1Iii) {
                    I1I i1iM2394ILl = m2394ILl(parsableBitArray);
                    l11i.f23069Ilil.put(i1iM2394ILl.f23050IL1Iii, i1iM2394ILl);
                } else if (bits2 == l11i.f23068ILil) {
                    I1I i1iM2394ILl2 = m2394ILl(parsableBitArray);
                    l11i.f1929iILLL1.put(i1iM2394ILl2.f23050IL1Iii, i1iM2394ILl2);
                }
                break;
            case 20:
                if (bits2 == l11i.f23067IL1Iii) {
                    l11i.f1927IiL = m2400lIiI(parsableBitArray);
                }
                break;
        }
        parsableBitArray.skipBytes(bytePosition - parsableBitArray.getBytePosition());
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static int m2402lLi1LL(int i, int i2, int i3, int i4) {
        return (i << 24) | (i2 << 16) | (i3 << 8) | i4;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static void m2403il(byte[] bArr, int[] iArr, int i, int i2, int i3, Paint paint, Canvas canvas) {
        int[] iArr2;
        Paint paint2;
        Canvas canvas2;
        byte[] bArr2;
        byte[] bArr3;
        ParsableBitArray parsableBitArray = new ParsableBitArray(bArr);
        byte[] bArrIL1Iii = null;
        byte[] bArrIL1Iii2 = null;
        int iM2399iILLL1 = i2;
        int i4 = i3;
        byte[] bArrIL1Iii3 = null;
        while (parsableBitArray.bitsLeft() != 0) {
            int bits = parsableBitArray.readBits(8);
            if (bits != 240) {
                switch (bits) {
                    case 16:
                        iArr2 = iArr;
                        Paint paint3 = paint;
                        canvas2 = canvas;
                        if (i == 3) {
                            bArr3 = bArrIL1Iii3 == null ? f1914L11I : bArrIL1Iii3;
                        } else if (i != 2) {
                            bArr2 = null;
                            paint2 = paint3;
                            iM2399iILLL1 = m2399iILLL1(parsableBitArray, iArr2, bArr2, iM2399iILLL1, i4, paint2, canvas2);
                            parsableBitArray.byteAlign();
                        } else {
                            bArr3 = bArrIL1Iii2 == null ? f1913IiL : bArrIL1Iii2;
                        }
                        paint2 = paint3;
                        bArr2 = bArr3;
                        iM2399iILLL1 = m2399iILLL1(parsableBitArray, iArr2, bArr2, iM2399iILLL1, i4, paint2, canvas2);
                        parsableBitArray.byteAlign();
                        break;
                    case 17:
                        iArr2 = iArr;
                        Paint paint4 = paint;
                        canvas2 = canvas;
                        paint2 = paint4;
                        iM2399iILLL1 = m2396IiL(parsableBitArray, iArr2, i == 3 ? bArrIL1Iii == null ? f1915il : bArrIL1Iii : null, iM2399iILLL1, i4, paint2, canvas2);
                        parsableBitArray.byteAlign();
                        break;
                    case 18:
                        iArr2 = iArr;
                        paint2 = paint;
                        canvas2 = canvas;
                        iM2399iILLL1 = m2398L11I(parsableBitArray, iArr2, null, iM2399iILLL1, i4, paint2, canvas2);
                        break;
                    default:
                        switch (bits) {
                            case 32:
                                bArrIL1Iii2 = IL1Iii(4, 4, parsableBitArray);
                                break;
                            case 33:
                                bArrIL1Iii3 = IL1Iii(4, 8, parsableBitArray);
                                break;
                            case 34:
                                bArrIL1Iii = IL1Iii(16, 8, parsableBitArray);
                                break;
                        }
                        iArr2 = iArr;
                        paint2 = paint;
                        canvas2 = canvas;
                        break;
                }
            } else {
                iArr2 = iArr;
                paint2 = paint;
                canvas2 = canvas;
                i4 += 2;
                iM2399iILLL1 = i2;
            }
            iArr = iArr2;
            paint = paint2;
            canvas = canvas2;
        }
    }

    public List ILil(byte[] bArr, int i) {
        SparseArray sparseArray;
        int i2;
        ParsableBitArray parsableBitArray = new ParsableBitArray(bArr, i);
        while (parsableBitArray.bitsLeft() >= 48 && parsableBitArray.readBits(8) == 15) {
            m2401llL1ii(parsableBitArray, this.f1918lLi1LL);
        }
        L11I l11i = this.f1918lLi1LL;
        IL il2 = l11i.f1928L11I;
        if (il2 == null) {
            return Collections.EMPTY_LIST;
        }
        ILil iLil = l11i.f1927IiL;
        if (iLil == null) {
            iLil = this.f1916IL;
        }
        Bitmap bitmap = this.f1917iILLL1;
        if (bitmap == null || iLil.f23056IL1Iii + 1 != bitmap.getWidth() || iLil.f23057ILil + 1 != this.f1917iILLL1.getHeight()) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iLil.f23056IL1Iii + 1, iLil.f23057ILil + 1, Bitmap.Config.ARGB_8888);
            this.f1917iILLL1 = bitmapCreateBitmap;
            this.f23045I1I.setBitmap(bitmapCreateBitmap);
        }
        ArrayList arrayList = new ArrayList();
        SparseArray sparseArray2 = il2.f1923IL;
        int i3 = 0;
        while (i3 < sparseArray2.size()) {
            this.f23045I1I.save();
            lLi1LL lli1ll = (lLi1LL) sparseArray2.valueAt(i3);
            iILLL1 iilll1 = (iILLL1) this.f1918lLi1LL.f23066I1I.get(sparseArray2.keyAt(i3));
            int i4 = lli1ll.f23075IL1Iii + iLil.f23055I1I;
            int i5 = lli1ll.f23076ILil + iLil.f23058Ilil;
            this.f23045I1I.clipRect(i4, i5, Math.min(iilll1.f23070I1I + i4, iLil.f1921IL), Math.min(iilll1.f1931IL + i5, iLil.f1922lLi1LL));
            C0065IL1Iii c0065IL1Iii = (C0065IL1Iii) this.f1918lLi1LL.f1926IL.get(iilll1.f1934iILLL1);
            if (c0065IL1Iii == null && (c0065IL1Iii = (C0065IL1Iii) this.f1918lLi1LL.f1930lLi1LL.get(iilll1.f1934iILLL1)) == null) {
                c0065IL1Iii = this.f23048Ilil;
            }
            C0065IL1Iii c0065IL1Iii2 = c0065IL1Iii;
            SparseArray sparseArray3 = iilll1.f23072ILL;
            int i6 = 0;
            while (i6 < sparseArray3.size()) {
                int iKeyAt = sparseArray3.keyAt(i6);
                IiL iiL = (IiL) sparseArray3.valueAt(i6);
                I1I i1i = (I1I) this.f1918lLi1LL.f23069Ilil.get(iKeyAt);
                if (i1i == null) {
                    i1i = (I1I) this.f1918lLi1LL.f1929iILLL1.get(iKeyAt);
                }
                if (i1i != null) {
                    sparseArray = sparseArray2;
                    i2 = i6;
                    ILL(i1i, c0065IL1Iii2, iilll1.f1935lLi1LL, iiL.f23062I1I + i4, iiL.f1924IL + i5, i1i.f23051ILil ? null : this.f23046IL1Iii, this.f23045I1I);
                } else {
                    sparseArray = sparseArray2;
                    i2 = i6;
                }
                i6 = i2 + 1;
                sparseArray2 = sparseArray;
            }
            SparseArray sparseArray4 = sparseArray2;
            if (iilll1.f23073ILil) {
                int i7 = iilll1.f1935lLi1LL;
                this.f23047ILil.setColor(i7 == 3 ? c0065IL1Iii2.f1920IL[iilll1.f1932IiL] : i7 == 2 ? c0065IL1Iii2.f23052I1I[iilll1.f1933L11I] : c0065IL1Iii2.f23054ILil[iilll1.f1936il]);
                this.f23045I1I.drawRect(i4, i5, iilll1.f23070I1I + i4, iilll1.f1931IL + i5, this.f23047ILil);
            }
            arrayList.add(new Cue.Builder().setBitmap(Bitmap.createBitmap(this.f1917iILLL1, i4, i5, iilll1.f23070I1I, iilll1.f1931IL)).setPosition(i4 / iLil.f23056IL1Iii).setPositionAnchor(0).setLine(i5 / iLil.f23057ILil, 0).setLineAnchor(0).setSize(iilll1.f23070I1I / iLil.f23056IL1Iii).setBitmapHeight(iilll1.f1931IL / iLil.f23057ILil).build());
            this.f23045I1I.drawColor(0, PorterDuff.Mode.CLEAR);
            this.f23045I1I.restore();
            i3++;
            sparseArray2 = sparseArray4;
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public void m2404lIlii() {
        this.f1918lLi1LL.IL1Iii();
    }

    public IL1Iii(int i, int i2) {
        Paint paint = new Paint();
        this.f23046IL1Iii = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setPathEffect(null);
        Paint paint2 = new Paint();
        this.f23047ILil = paint2;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        paint2.setPathEffect(null);
        this.f23045I1I = new Canvas();
        this.f1916IL = new ILil(719, 575, 0, 719, 0, 575);
        this.f23048Ilil = new C0065IL1Iii(0, I1I(), m2395IL(), Ilil());
        this.f1918lLi1LL = new L11I(i, i2);
    }
}
