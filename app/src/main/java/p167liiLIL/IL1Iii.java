package p167liiLIL;

import LlIII.C1;
import LlIII.IL;
import LlIII.IiL;
import LlIII.LlLLL;
import LlIII.l;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.io.UTFDataFormatException;
import java.util.regex.Pattern;
import org.apache.commons.io.IOUtils;
import p046LIIi.ILil;
import p172ll1lLI.L11I;
import p172ll1lLI.Ll1;
import p172ll1lLI.LlLI1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class IL1Iii {

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public static int f31357iIi1 = 2048;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public int f31359I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public lLi1LL f31360IL1Iii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public String[][] f31361ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int f31362ILil;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public byte[] f17224ILl;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public int[] f31363Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int f17225IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public IL f17226IiL;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public int f31364Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public int f31365LlLI1;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public IiL f17227Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public IL f17228L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int f17229iILLL1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public char[] f17230lIiI;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public char f17231lIlii;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public int f17232llL1ii;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public int f17233lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public int f17234il;

    /* JADX INFO: renamed from: iIlLiL, reason: collision with root package name */
    public static final char[] f31358iIlLiL = "INDEX VERSION 1.131".toCharArray();

    /* JADX INFO: renamed from: I11li1, reason: collision with root package name */
    public static boolean f31356I11li1 = false;

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public static final LlLLL f17223lL = new LlLLL(20);

    /* JADX INFO: renamed from: li丨丨iLIL.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public static class C1103IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public int f31366IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public int[] f31367ILil;

        public void IL1Iii(int i) {
            int i2 = this.f31366IL1Iii;
            int[] iArr = this.f31367ILil;
            if (i2 == iArr.length) {
                int i3 = i2 * 3;
                if (i3 < 7) {
                    i3 = 7;
                }
                int[] iArr2 = new int[i3];
                this.f31367ILil = iArr2;
                System.arraycopy(iArr, 0, iArr2, 0, i2);
            }
            int[] iArr3 = this.f31367ILil;
            int i4 = this.f31366IL1Iii;
            this.f31366IL1Iii = i4 + 1;
            iArr3[i4] = i;
        }

        public int[] ILil() {
            int i = this.f31366IL1Iii;
            int[] iArr = new int[i];
            System.arraycopy(this.f31367ILil, 0, iArr, 0, i);
            return iArr;
        }

        public C1103IL1Iii(int[] iArr) {
            this.f31367ILil = iArr;
            this.f31366IL1Iii = iArr.length;
        }
    }

    public IL1Iii() {
        this.f17231lIlii = IOUtils.DIR_SEPARATOR_UNIX;
        this.f31362ILil = -1;
        this.f31359I1I = -1;
        this.f17225IL = -1;
        this.f31363Ilil = null;
        this.f17233lLi1LL = -1;
        this.f17234il = -1;
        this.f31361ILL = null;
        this.f17227Ll1 = null;
        this.f17230lIiI = null;
        this.f17226IiL = null;
        this.f17228L11I = null;
    }

    public synchronized void I11L() {
        try {
            int i = this.f17234il - 1;
            this.f17234il = i;
            if (i < 0) {
                this.f17234il = -1;
                this.f31361ILL = null;
                IiL iiL = this.f17227Ll1;
                if (iiL != null) {
                    if (this.f17230lIiI == null) {
                        this.f17227Ll1 = null;
                    } else if (iiL.f2034L11 > 1) {
                        IiL iiL2 = new IiL(3);
                        char[] cArr = this.f17230lIiI;
                        iiL2.m2485IL(cArr, this.f17227Ll1.I1I(cArr));
                        this.f17227Ll1 = iiL2;
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized String Lil(int i) {
        int i2;
        String[] strArr;
        try {
            if (this.f31361ILL == null) {
                this.f31361ILL = new String[this.f31359I1I][];
            }
            i2 = i / 100;
            strArr = this.f31361ILL[i2];
        } catch (Throwable th) {
            throw th;
        }
        if (strArr == null) {
            boolean z = true;
            if (i2 != this.f31359I1I - 1) {
                z = false;
            }
            int[] iArr = this.f31363Ilil;
            int i3 = iArr[i2];
            int i4 = (z ? this.f17229iILLL1 : iArr[i2 + 1]) - i3;
            if (i4 < 0) {
                throw new IllegalArgumentException();
            }
            this.f17224ILl = new byte[i4];
            this.f31364Lil = 0;
            InputStream inputStreamMo13261L11I = this.f31360IL1Iii.mo13261L11I();
            try {
                try {
                    inputStreamMo13261L11I.skip(i3);
                    if (inputStreamMo13261L11I.read(this.f17224ILl, 0, i4) != i4) {
                        throw new IOException();
                    }
                    int i5 = z ? this.f17225IL : 100;
                    String[] strArr2 = new String[i5];
                    try {
                        m13264ILl(strArr2, null, 0, i5);
                        this.f31361ILL[i2] = strArr2;
                        strArr = strArr2;
                    } catch (IOException e) {
                        this.f17224ILl = null;
                        throw e;
                    }
                } finally {
                    inputStreamMo13261L11I.close();
                    this.f31360IL1Iii.IL1Iii();
                }
            } catch (IOException e2) {
                this.f17224ILl = null;
                throw e2;
            }
            throw th;
        }
        this.f17224ILl = null;
        return strArr[i - (i2 * 100)];
    }

    public synchronized int[] LlLI1(Object obj) {
        if (obj instanceof int[]) {
            return (int[]) obj;
        }
        InputStream inputStreamMo13261L11I = this.f31360IL1Iii.mo13261L11I();
        try {
            inputStreamMo13261L11I.skip(((Integer) obj).intValue());
            byte[] bArr = new byte[f31357iIi1];
            this.f17224ILl = bArr;
            this.f31364Lil = 0;
            this.f31365LlLI1 = inputStreamMo13261L11I.read(bArr, 0, bArr.length);
            return iIlLiL(inputStreamMo13261L11I, I11li1(inputStreamMo13261L11I));
        } finally {
            inputStreamMo13261L11I.close();
            this.f31360IL1Iii.IL1Iii();
            this.f17224ILl = null;
        }
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final synchronized String[] m13268Ll1() {
        if (this.f31359I1I <= 0) {
            return ILil.f22450I1I;
        }
        InputStream inputStreamMo13261L11I = this.f31360IL1Iii.mo13261L11I();
        try {
            int i = 0;
            inputStreamMo13261L11I.skip(this.f31363Ilil[0]);
            byte[] bArr = new byte[f31357iIi1];
            this.f17224ILl = bArr;
            this.f31364Lil = 0;
            this.f31365LlLI1 = inputStreamMo13261L11I.read(bArr, 0, bArr.length);
            int i2 = this.f31359I1I - 1;
            String[] strArr = new String[(i2 * 100) + this.f17225IL];
            while (i < this.f31359I1I) {
                m13264ILl(strArr, inputStreamMo13261L11I, i * 100, i < i2 ? 100 : this.f17225IL);
                i++;
            }
            return strArr;
        } finally {
            inputStreamMo13261L11I.close();
            this.f31360IL1Iii.IL1Iii();
            this.f17224ILl = null;
        }
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public final void m13270LlLLL(int[] iArr, FileOutputStream fileOutputStream) throws IOException {
        int length = iArr.length;
        m13280(fileOutputStream, length);
        LlLI1.m13645ill(iArr);
        int i = this.f17233lLi1LL;
        if (i == 1) {
            int i2 = 0;
            while (true) {
                int i3 = this.f31364Lil;
                if ((i3 + length) - i2 < 2048) {
                    break;
                }
                int i4 = 2048 - i3;
                int i5 = 0;
                while (i5 < i4) {
                    byte[] bArr = this.f17224ILl;
                    int i6 = this.f31364Lil;
                    this.f31364Lil = i6 + 1;
                    bArr[i6] = (byte) iArr[i2];
                    i5++;
                    i2++;
                }
                fileOutputStream.write(this.f17224ILl, 0, this.f31364Lil);
                this.f31364Lil = 0;
            }
            while (i2 < length) {
                byte[] bArr2 = this.f17224ILl;
                int i7 = this.f31364Lil;
                this.f31364Lil = i7 + 1;
                bArr2[i7] = (byte) iArr[i2];
                i2++;
            }
            this.f17232llL1ii += length;
            return;
        }
        if (i != 2) {
            for (int i8 : iArr) {
                m13280(fileOutputStream, i8);
            }
            return;
        }
        int i9 = 0;
        while (true) {
            int i10 = this.f31364Lil;
            if (((length - i9) * 2) + i10 < 2048) {
                break;
            }
            int i11 = (2048 - i10) / 2;
            for (int i12 = 0; i12 < i11; i12++) {
                byte[] bArr3 = this.f17224ILl;
                int i13 = this.f31364Lil;
                int i14 = i13 + 1;
                this.f31364Lil = i14;
                int i15 = iArr[i9];
                bArr3[i13] = (byte) (i15 >> 8);
                this.f31364Lil = i13 + 2;
                i9++;
                bArr3[i14] = (byte) i15;
            }
            fileOutputStream.write(this.f17224ILl, 0, this.f31364Lil);
            this.f31364Lil = 0;
        }
        while (i9 < length) {
            byte[] bArr4 = this.f17224ILl;
            int i16 = this.f31364Lil;
            int i17 = i16 + 1;
            this.f31364Lil = i17;
            int i18 = iArr[i9];
            bArr4[i16] = (byte) (i18 >> 8);
            this.f31364Lil = i16 + 2;
            i9++;
            bArr4[i17] = (byte) i18;
        }
        this.f17232llL1ii += length * 2;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final synchronized IiL m13272lIiI(char[] cArr, boolean z) {
        try {
            int iIL1Iii = this.f17226IiL.IL1Iii(cArr);
            if (iIL1Iii == Integer.MIN_VALUE) {
                return null;
            }
            IiL iiL = this.f17227Ll1;
            int i = 0;
            if (iiL == null) {
                this.f17227Ll1 = new IiL(3);
            } else {
                IiL iiL2 = (IiL) iiL.I1I(cArr);
                if (iiL2 != null) {
                    if (z) {
                        Object[] objArr = iiL2.f2037;
                        int length = objArr.length;
                        while (i < length) {
                            Object obj = objArr[i];
                            if (obj instanceof Integer) {
                                objArr[i] = LlLI1(obj);
                            }
                            i++;
                        }
                    }
                    return iiL2;
                }
            }
            InputStream inputStreamMo13261L11I = this.f31360IL1Iii.mo13261L11I();
            this.f17224ILl = new byte[f31357iIi1];
            try {
                try {
                    inputStreamMo13261L11I.skip(iIL1Iii);
                    this.f31364Lil = 0;
                    byte[] bArr = this.f17224ILl;
                    this.f31365LlLI1 = inputStreamMo13261L11I.read(bArr, 0, bArr.length);
                    int iI11li1 = I11li1(inputStreamMo13261L11I);
                    if (iI11li1 < 0) {
                        try {
                            System.err.println("-------------------- DEBUG --------------------");
                            System.err.println("file = " + this.f31360IL1Iii);
                            System.err.println("offset = " + iIL1Iii);
                            System.err.println("size = " + iI11li1);
                            System.err.println("--------------------   END   --------------------");
                        } catch (OutOfMemoryError e) {
                            e.printStackTrace();
                            System.err.println("-------------------- DEBUG --------------------");
                            System.err.println("file = " + this.f31360IL1Iii);
                            System.err.println("offset = " + iIL1Iii);
                            System.err.println("size = " + iI11li1);
                            System.err.println("--------------------   END   --------------------");
                            throw e;
                        }
                    }
                    IiL iiL3 = new IiL(iI11li1);
                    int i2 = -1;
                    char[][] cArr2 = null;
                    int i3 = 0;
                    for (int i4 = 0; i4 < iI11li1; i4++) {
                        char[] cArrIIi1 = iIi1(inputStreamMo13261L11I);
                        int iI11li12 = I11li1(inputStreamMo13261L11I);
                        if (iI11li12 <= 0) {
                            iiL3.Ilil(cArrIIi1, new int[]{-iI11li12});
                        } else if (iI11li12 < 256) {
                            iiL3.Ilil(cArrIIi1, iIlLiL(inputStreamMo13261L11I, iI11li12));
                        } else {
                            int iI11li13 = I11li1(inputStreamMo13261L11I);
                            if (z) {
                                if (cArr2 == null) {
                                    cArr2 = new char[iI11li1][];
                                }
                                if (i3 == 0) {
                                    i2 = iI11li13;
                                }
                                cArr2[i3] = cArrIIi1;
                                i3++;
                            }
                            iiL3.Ilil(cArrIIi1, Integer.valueOf(iI11li13));
                        }
                    }
                    this.f17227Ll1.m2485IL(f17223lL.I1I(cArr), iiL3);
                    if (iiL3.f2034L11 >= 20000) {
                        cArr = null;
                    }
                    this.f17230lIiI = cArr;
                    if (cArr2 != null && i3 > 0) {
                        inputStreamMo13261L11I = this.f31360IL1Iii.mo13261L11I();
                        try {
                            try {
                                inputStreamMo13261L11I.skip(i2);
                                this.f31364Lil = 0;
                                byte[] bArr2 = this.f17224ILl;
                                this.f31365LlLI1 = inputStreamMo13261L11I.read(bArr2, 0, bArr2.length);
                                while (i < i3) {
                                    iiL3.m2485IL(cArr2[i], iIlLiL(inputStreamMo13261L11I, I11li1(inputStreamMo13261L11I)));
                                    i++;
                                }
                            } catch (IOException e2) {
                                this.f17224ILl = null;
                                throw e2;
                            }
                        } finally {
                            inputStreamMo13261L11I.close();
                            this.f31360IL1Iii.IL1Iii();
                        }
                    }
                    this.f17224ILl = null;
                    return iiL3;
                } catch (IOException e3) {
                    this.f17224ILl = null;
                    throw e3;
                }
            } catch (Throwable th) {
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public synchronized void m13278lL() {
        this.f17234il++;
    }

    public final int I11li1(InputStream inputStream) {
        if (this.f31364Lil + 4 >= this.f31365LlLI1) {
            m13274lIlii(inputStream);
        }
        byte[] bArr = this.f17224ILl;
        int i = this.f31364Lil;
        int i2 = i + 1;
        this.f31364Lil = i2;
        int i3 = (bArr[i] & 255) << 24;
        int i4 = i + 2;
        this.f31364Lil = i4;
        int i5 = i3 + ((bArr[i2] & 255) << 16);
        int i6 = i + 3;
        this.f31364Lil = i6;
        int i7 = i5 + ((bArr[i4] & 255) << 8);
        this.f31364Lil = i + 4;
        return i7 + (bArr[i6] & 255);
    }

    public IiL I1I(char[][] cArr, char[] cArr2, int i, IiL iiL) {
        Object objI1I;
        int i2;
        IL1Iii iL1Iii = this;
        IiL iiL2 = null;
        if (iL1Iii.f17226IiL == null) {
            return null;
        }
        if (cArr2 == null) {
            boolean z = false;
            for (char[] cArr3 : cArr) {
                IiL iiLM13272lIiI = iL1Iii.m13272lIiI(cArr3, true);
                if (iiLM13272lIiI != null) {
                    char[][] cArr4 = iiLM13272lIiI.f2036ill;
                    Object[] objArr = iiLM13272lIiI.f2037;
                    if (iiL2 == null) {
                        iiL2 = new IiL(iiLM13272lIiI.f2034L11);
                    }
                    int length = cArr4.length;
                    IiL iiLILil = iiL2;
                    for (int i3 = 0; i3 < length; i3++) {
                        char[] cArr5 = cArr4[i3];
                        if (cArr5 != null) {
                            iiLILil = iL1Iii.ILil(iiLILil, cArr5, objArr[i3], iiL, z);
                        }
                    }
                    iiL2 = iiLILil;
                }
                z = iiL2 != null;
            }
            if (iiL2 != null && iL1Iii.f31361ILL == null) {
                iL1Iii.m13265IL();
            }
            return iiL2;
        }
        if (i == 4) {
            Pattern patternCompile = Pattern.compile(new String(cArr2));
            int length2 = cArr.length;
            boolean z2 = false;
            int i4 = 0;
            while (i4 < length2) {
                IiL iiLM13272lIiI2 = iL1Iii.m13272lIiI(cArr[i4], false);
                if (iiLM13272lIiI2 != null) {
                    char[][] cArr6 = iiLM13272lIiI2.f2036ill;
                    Object[] objArr2 = iiLM13272lIiI2.f2037;
                    int length3 = cArr6.length;
                    IiL iiLILil2 = iiL2;
                    int i5 = 0;
                    while (i5 < length3) {
                        char[] cArr7 = cArr6[i5];
                        if (cArr7 != null && patternCompile.matcher(new String(cArr7)).matches()) {
                            iiLILil2 = iL1Iii.ILil(iiLILil2, cArr7, objArr2[i5], iiL, z2);
                        }
                        i5++;
                        iL1Iii = this;
                    }
                    iiL2 = iiLILil2;
                }
                z2 = iiL2 != null;
                i4++;
                iL1Iii = this;
            }
            return iiL2;
        }
        if (i == 8) {
            IiL iiLILil3 = null;
            boolean z3 = false;
            for (char[] cArr8 : cArr) {
                IiL iiLM13272lIiI3 = iL1Iii.m13272lIiI(cArr8, false);
                if (iiLM13272lIiI3 != null && (objI1I = iiLM13272lIiI3.I1I(cArr2)) != null) {
                    iiLILil3 = iL1Iii.ILil(iiLILil3, cArr2, objI1I, iiL, z3);
                }
                z3 = iiLILil3 != null;
            }
            return iiLILil3;
        }
        if (i == 9) {
            boolean z4 = false;
            for (char[] cArr9 : cArr) {
                IiL iiLM13272lIiI4 = iL1Iii.m13272lIiI(cArr9, false);
                if (iiLM13272lIiI4 != null) {
                    char[][] cArr10 = iiLM13272lIiI4.f2036ill;
                    Object[] objArr3 = iiLM13272lIiI4.f2037;
                    int length4 = cArr10.length;
                    IiL iiLILil4 = iiL2;
                    for (int i6 = 0; i6 < length4; i6++) {
                        char[] cArr11 = cArr10[i6];
                        if (cArr11 != null && cArr2[0] == cArr11[0] && ILil.m1941IIiI(cArr2, cArr11)) {
                            iiLILil4 = iL1Iii.ILil(iiLILil4, cArr11, objArr3[i6], iiL, z4);
                        }
                    }
                    iiL2 = iiLILil4;
                }
                z4 = iiL2 != null;
            }
            return iiL2;
        }
        boolean z5 = false;
        for (char[] cArr12 : cArr) {
            IiL iiLM13272lIiI5 = iL1Iii.m13272lIiI(cArr12, false);
            if (iiLM13272lIiI5 != null) {
                char[][] cArr13 = iiLM13272lIiI5.f2036ill;
                Object[] objArr4 = iiLM13272lIiI5.f2037;
                int length5 = cArr13.length;
                IiL iiLILil5 = iiL2;
                int i7 = 0;
                while (i7 < length5) {
                    int i8 = i7;
                    char[] cArr14 = cArr13[i8];
                    if (cArr14 == null || !IL.m13284iILLL1(cArr2, cArr14, i)) {
                        i2 = i8;
                    } else {
                        i2 = i8;
                        iiLILil5 = iL1Iii.ILil(iiLILil5, cArr14, objArr4[i8], iiL, z5);
                    }
                    i7 = i2 + 1;
                }
                iiL2 = iiLILil5;
            }
            z5 = iiL2 != null;
        }
        return iiL2;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0123  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public p167liiLIL.IL1Iii ILL(p167liiLIL.IiL r17) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 351
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p167liiLIL.IL1Iii.ILL(li丨丨iLIL.I丨iL):li丨丨iLIL.IL1Iii");
    }

    public final IiL ILil(IiL iiL, char[] cArr, Object obj, IiL iiL2, boolean z) {
        if (iiL == null) {
            iiL = new IiL(13);
        }
        ILil iLil = z ? (ILil) iiL.I1I(cArr) : null;
        if (iiL2 == null) {
            if (iLil == null) {
                iiL.Ilil(cArr, new ILil(cArr, obj));
                return iiL;
            }
            iLil.ILil(obj);
            return iiL;
        }
        l lVar = iiL2.f31377ILil;
        if (iLil == null) {
            iLil = new ILil(cArr, null);
        }
        for (int i : LlLI1(obj)) {
            String strLil = Lil(i);
            if (!lVar.IL1Iii(strLil)) {
                iLil.IL1Iii(strLil);
            }
        }
        if (!iLil.Ilil()) {
            iiL.m2485IL(cArr, iLil);
        }
        return iiL;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final void m13264ILl(String[] strArr, InputStream inputStream, int i, int i2) {
        String str = new String(iIi1(inputStream));
        int i3 = i + 1;
        strArr[i] = str;
        int i4 = 1;
        while (i4 < i2) {
            if (inputStream != null && this.f31364Lil + 2 >= this.f31365LlLI1) {
                m13274lIlii(inputStream);
            }
            byte[] bArr = this.f17224ILl;
            int i5 = this.f31364Lil;
            int i6 = i5 + 1;
            this.f31364Lil = i6;
            int i7 = bArr[i5] & 255;
            this.f31364Lil = i5 + 2;
            int i8 = bArr[i6] & 255;
            String str2 = new String(iIi1(inputStream));
            if (i7 > 0) {
                if (i8 > 0) {
                    int length = str.length();
                    str = String.valueOf(str.substring(0, i7)) + str2 + str.substring(length - i8, length);
                } else {
                    str = String.valueOf(str.substring(0, i7)) + str2;
                }
            } else if (i8 > 0) {
                int length2 = str.length();
                str = str2 + str.substring(length2 - i8, length2);
            } else {
                str = str2;
            }
            strArr[i3] = str;
            i4++;
            i3++;
        }
    }

    public final String[] Ilil(String[] strArr, int[] iArr, l lVar, IiL iiL) {
        String[] strArr2;
        int length = strArr.length;
        l lVar2 = iiL.f31377ILil;
        Object[] objArr = lVar2.f2071ill;
        Object[] objArr2 = lVar2.f2072;
        int i = 0;
        if (length == 0) {
            int length2 = objArr2.length;
            for (int i2 = 0; i2 < length2; i2++) {
                if (objArr2[i2] != null) {
                    lVar.Ilil(objArr[i2], null);
                }
            }
            int i3 = lVar.f2069L11;
            String[] strArr3 = new String[i3];
            int i4 = 0;
            for (Object obj : lVar.f2071ill) {
                if (obj != null) {
                    strArr3[i4] = (String) obj;
                    i4++;
                }
            }
            LlLI1.m13660(strArr3);
            while (i < i3) {
                lVar.Ilil(strArr3[i], Integer.valueOf(i));
                i++;
            }
            return strArr3;
        }
        for (int i5 = 0; i5 < length; i5++) {
            iArr[i5] = i5;
        }
        int length3 = objArr.length;
        int i6 = 0;
        for (int i7 = 0; i7 < length3; i7++) {
            String str = (String) objArr[i7];
            if (str != null) {
                int i8 = 0;
                while (true) {
                    if (i8 >= length) {
                        if (objArr2[i7] != null) {
                            lVar.Ilil(str, null);
                        }
                    } else if (!str.equals(strArr[i8])) {
                        i8++;
                    } else if (objArr2[i7] == null) {
                        iArr[i8] = -2;
                        i6++;
                    } else {
                        iArr[i8] = -1;
                    }
                }
            }
        }
        if (i6 > 0 || lVar.f2069L11 > 0) {
            int i9 = (lVar.f2069L11 + length) - i6;
            String[] strArr4 = new String[i9];
            int i10 = 0;
            for (int i11 = 0; i11 < length; i11++) {
                if (iArr[i11] >= -1) {
                    strArr4[i10] = strArr[i11];
                    i10++;
                }
            }
            for (Object obj2 : lVar.f2071ill) {
                if (obj2 != null) {
                    strArr4[i10] = (String) obj2;
                    i10++;
                }
            }
            LlLI1.m13660(strArr4);
            for (int i12 = 0; i12 < i9; i12++) {
                if (lVar.IL1Iii(strArr4[i12])) {
                    lVar.Ilil(strArr4[i12], Integer.valueOf(i12));
                }
            }
            strArr2 = strArr4;
        } else {
            strArr2 = strArr;
        }
        int i13 = -1;
        while (i < length) {
            int i14 = iArr[i];
            if (i14 != -2) {
                if (i14 != -1) {
                    i13++;
                    if (strArr2[i13].equals(strArr[i])) {
                        iArr[i] = i13;
                        i++;
                    }
                } else {
                    i13++;
                    String str2 = strArr2[i13];
                    if (str2.equals(strArr[i])) {
                        lVar.Ilil(str2, Integer.valueOf(i13));
                    }
                }
            }
            i++;
        }
        return strArr2;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m13265IL() throws IOException {
        this.f31361ILL = new String[this.f31359I1I][];
        InputStream inputStreamMo13261L11I = this.f31360IL1Iii.mo13261L11I();
        try {
            try {
                if (this.f31359I1I > 5) {
                    f31357iIi1 <<= 1;
                }
                inputStreamMo13261L11I.skip(this.f31363Ilil[0]);
                byte[] bArr = new byte[f31357iIi1];
                this.f17224ILl = bArr;
                this.f31364Lil = 0;
                this.f31365LlLI1 = inputStreamMo13261L11I.read(bArr, 0, bArr.length);
                int i = 0;
                while (true) {
                    int i2 = this.f31359I1I;
                    if (i >= i2) {
                        inputStreamMo13261L11I.close();
                        this.f31360IL1Iii.IL1Iii();
                        this.f17224ILl = null;
                        f31357iIi1 = 2048;
                        return;
                    }
                    int i3 = i == i2 + (-1) ? this.f17225IL : 100;
                    String[] strArr = new String[i3];
                    this.f31361ILL[i] = strArr;
                    m13264ILl(strArr, inputStreamMo13261L11I, 0, i3);
                    i++;
                }
            } catch (IOException e) {
                this.f31361ILL = null;
                throw e;
            }
        } catch (Throwable th) {
            inputStreamMo13261L11I.close();
            this.f31360IL1Iii.IL1Iii();
            this.f17224ILl = null;
            f31357iIi1 = 2048;
            throw th;
        }
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final void m13267L111(FileOutputStream fileOutputStream, char[] cArr) throws IOException {
        int i = this.f31364Lil;
        if (i + 2 >= 2048) {
            fileOutputStream.write(this.f17224ILl, 0, i);
            this.f31364Lil = 0;
        }
        int length = cArr.length;
        byte[] bArr = this.f17224ILl;
        int i2 = this.f31364Lil;
        int i3 = i2 + 1;
        this.f31364Lil = i3;
        bArr[i2] = (byte) ((length >>> 8) & 255);
        int i4 = i2 + 2;
        this.f31364Lil = i4;
        bArr[i3] = (byte) (length & 255);
        this.f17232llL1ii += 2;
        int i5 = length * 3;
        if (i5 <= 2048) {
            if (i5 + i4 > 2048) {
                fileOutputStream.write(bArr, 0, i4);
                this.f31364Lil = 0;
            }
            m13281LLlI1(fileOutputStream, cArr, 0, length);
            return;
        }
        int i6 = 0;
        while (i6 < length) {
            fileOutputStream.write(this.f17224ILl, 0, this.f31364Lil);
            this.f31364Lil = 0;
            int i7 = length - i6;
            if (682 < i7) {
                i7 = 682;
            }
            int i8 = i7 + i6;
            m13281LLlI1(fileOutputStream, cArr, i6, i8);
            i6 = i8;
        }
    }

    public final void LL1IL(int i) throws IOException {
        if (i > 0) {
            RandomAccessFile randomAccessFile = new RandomAccessFile(this.f31360IL1Iii.mo13259IiL(), "rw");
            try {
                randomAccessFile.seek(this.f31362ILil);
                randomAccessFile.writeInt(i);
                this.f31362ILil = i;
            } finally {
                randomAccessFile.close();
            }
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final void m13269L11I(IL1Iii iL1Iii, int[] iArr, FileOutputStream fileOutputStream) throws IOException {
        for (char[] cArr : iL1Iii.f17226IiL.f2032ill) {
            if (cArr != null && !this.f17227Ll1.ILil(cArr)) {
                this.f17227Ll1.m2485IL(cArr, null);
            }
        }
        for (char[] cArr2 : this.f17227Ll1.f2036ill) {
            if (cArr2 != null) {
                m13277il(cArr2, iL1Iii, iArr, fileOutputStream);
            }
        }
        this.f17227Ll1 = null;
    }

    public final char[] iIi1(InputStream inputStream) throws UTFDataFormatException {
        int i;
        if (inputStream != null && this.f31364Lil + 2 >= this.f31365LlLI1) {
            m13274lIlii(inputStream);
        }
        byte[] bArr = this.f17224ILl;
        int i2 = this.f31364Lil;
        int i3 = i2 + 1;
        this.f31364Lil = i3;
        int i4 = (bArr[i2] & 255) << 8;
        this.f31364Lil = i2 + 2;
        int i5 = i4 + (bArr[i3] & 255);
        char[] cArr = new char[i5];
        int i6 = 0;
        while (i6 < i5) {
            int i7 = this.f31365LlLI1;
            int i8 = ((i7 - this.f31364Lil) / 3) + i6;
            if (i8 > i5 || inputStream == null || (i7 != this.f17224ILl.length && inputStream.available() == 0)) {
                i8 = i5;
            }
            while (i6 < i8) {
                byte[] bArr2 = this.f17224ILl;
                int i9 = this.f31364Lil;
                int i10 = i9 + 1;
                this.f31364Lil = i10;
                byte b = bArr2[i9];
                switch (b & 240) {
                    case 0:
                    case 16:
                    case 32:
                    case 48:
                    case 64:
                    case 80:
                    case 96:
                    case 112:
                        cArr[i6] = (char) b;
                        i6++;
                        break;
                    case 192:
                    case 208:
                        this.f31364Lil = i9 + 2;
                        char c = (char) bArr2[i10];
                        if ((c & 192) != 128) {
                            throw new UTFDataFormatException();
                        }
                        i = i6 + 1;
                        cArr[i6] = (char) ((c & '?') | ((char) ((b & 31) << 6)));
                        i6 = i;
                        break;
                        break;
                    case 224:
                        int i11 = i9 + 2;
                        this.f31364Lil = i11;
                        char c2 = (char) bArr2[i10];
                        this.f31364Lil = i9 + 3;
                        char c3 = (char) bArr2[i11];
                        if ((c2 & c3 & 192) != 128) {
                            throw new UTFDataFormatException();
                        }
                        i = i6 + 1;
                        cArr[i6] = (char) ((c3 & '?') | ((char) (((char) ((b & 15) << 12)) | ((c2 & '?') << 6))));
                        i6 = i;
                        break;
                        break;
                    default:
                        throw new UTFDataFormatException();
                }
            }
            if (i6 < i5 && inputStream != null) {
                m13274lIlii(inputStream);
            }
        }
        return cArr;
    }

    public final int[] iIlLiL(InputStream inputStream, int i) {
        int[] iArr = new int[i];
        if (i != 0) {
            int i2 = this.f17233lLi1LL;
            int i3 = 0;
            if (i2 == 1) {
                while (i3 < i) {
                    int i4 = (this.f31365LlLI1 + i3) - this.f31364Lil;
                    if (i4 > i) {
                        i4 = i;
                    }
                    while (i3 < i4) {
                        byte[] bArr = this.f17224ILl;
                        int i5 = this.f31364Lil;
                        this.f31364Lil = i5 + 1;
                        iArr[i3] = bArr[i5] & 255;
                        i3++;
                    }
                    if (i3 < i && inputStream != null) {
                        m13274lIlii(inputStream);
                    }
                }
            } else if (i2 != 2) {
                while (i3 < i) {
                    iArr[i3] = I11li1(inputStream);
                    i3++;
                }
            } else {
                while (i3 < i) {
                    int i6 = ((this.f31365LlLI1 - this.f31364Lil) / 2) + i3;
                    if (i6 > i) {
                        i6 = i;
                    }
                    while (i3 < i6) {
                        byte[] bArr2 = this.f17224ILl;
                        int i7 = this.f31364Lil;
                        int i8 = i7 + 1;
                        this.f31364Lil = i8;
                        int i9 = (bArr2[i7] & 255) << 8;
                        this.f31364Lil = i7 + 2;
                        iArr[i3] = i9 + (bArr2[i8] & 255);
                        i3++;
                    }
                    if (i3 < i && inputStream != null) {
                        m13274lIlii(inputStream);
                    }
                }
            }
        }
        return iArr;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m13271iILLL1(boolean z) {
        if (this.f31360IL1Iii.Ilil()) {
            if (z) {
                InputStream inputStreamMo13261L11I = this.f31360IL1Iii.mo13261L11I();
                if (inputStreamMo13261L11I == null) {
                    throw new IOException("Failed to use the index file");
                }
                byte[] bArr = new byte[f31357iIi1];
                this.f17224ILl = bArr;
                this.f31364Lil = 0;
                this.f31365LlLI1 = inputStreamMo13261L11I.read(bArr, 0, 128);
                try {
                    if (!ILil.I11li1(iIi1(inputStreamMo13261L11I), f31358iIlLiL)) {
                        throw new IOException(L11I.f31643LIlLi);
                    }
                    int iI11li1 = I11li1(inputStreamMo13261L11I);
                    this.f31362ILil = iI11li1;
                    if (iI11li1 > 0) {
                        inputStreamMo13261L11I.skip(iI11li1 - this.f31365LlLI1);
                        this.f31364Lil = 0;
                        byte[] bArr2 = this.f17224ILl;
                        this.f31365LlLI1 = inputStreamMo13261L11I.read(bArr2, 0, bArr2.length);
                        m13275llL1ii(inputStreamMo13261L11I);
                    }
                    return;
                } finally {
                    inputStreamMo13261L11I.close();
                    this.f31360IL1Iii.IL1Iii();
                }
            }
            if (!this.f31360IL1Iii.mo13258IL()) {
                if (f31356I11li1) {
                    System.out.println("initialize - Failed to delete index " + this.f31360IL1Iii);
                }
                throw new IOException("Failed to delete index " + this.f31360IL1Iii);
            }
        }
        if (!this.f31360IL1Iii.I1I()) {
            if (f31356I11li1) {
                System.out.println("initialize - Failed to create new index " + this.f31360IL1Iii);
            }
            throw new IOException("Failed to create new index " + this.f31360IL1Iii);
        }
        FileOutputStream fileOutputStream = new FileOutputStream(this.f31360IL1Iii.mo13259IiL(), false);
        try {
            this.f17224ILl = new byte[f31357iIi1];
            this.f31364Lil = 0;
            m13267L111(fileOutputStream, f31358iIlLiL);
            m13280(fileOutputStream, -1);
            int i = this.f31364Lil;
            if (i > 0) {
                fileOutputStream.write(this.f17224ILl, 0, i);
                this.f31364Lil = 0;
            }
        } finally {
            fileOutputStream.close();
        }
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public final void m13273lIII(FileOutputStream fileOutputStream) throws IOException {
        m13280(fileOutputStream, this.f31359I1I);
        int i = this.f31364Lil;
        if (i + 3 >= 2048) {
            fileOutputStream.write(this.f17224ILl, 0, i);
            this.f31364Lil = 0;
        }
        byte[] bArr = this.f17224ILl;
        int i2 = this.f31364Lil;
        int i3 = i2 + 1;
        this.f31364Lil = i3;
        bArr[i2] = (byte) this.f17225IL;
        int i4 = i2 + 2;
        this.f31364Lil = i4;
        bArr[i3] = (byte) this.f17233lLi1LL;
        this.f31364Lil = i2 + 3;
        bArr[i4] = (byte) this.f17231lIlii;
        this.f17232llL1ii += 3;
        for (int i5 = 0; i5 < this.f31359I1I; i5++) {
            m13280(fileOutputStream, this.f31363Ilil[i5]);
        }
        m13280(fileOutputStream, this.f17229iILLL1);
        m13280(fileOutputStream, this.f17226IiL.f2030L11);
        IL il2 = this.f17226IiL;
        char[][] cArr = il2.f2032ill;
        int[] iArr = il2.f2033;
        int length = cArr.length;
        for (int i6 = 0; i6 < length; i6++) {
            char[] cArr2 = cArr[i6];
            if (cArr2 != null) {
                m13267L111(fileOutputStream, cArr2);
                m13280(fileOutputStream, iArr[i6]);
            }
        }
        int i7 = this.f31364Lil;
        if (i7 > 0) {
            fileOutputStream.write(this.f17224ILl, 0, i7);
            this.f31364Lil = 0;
        }
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final void m13274lIlii(InputStream inputStream) {
        if (this.f31365LlLI1 >= this.f17224ILl.length || inputStream.available() != 0) {
            int i = this.f31365LlLI1;
            int i2 = this.f31364Lil;
            int i3 = i - i2;
            if (i3 > 0) {
                byte[] bArr = this.f17224ILl;
                System.arraycopy(bArr, i2, bArr, 0, i3);
            }
            this.f31365LlLI1 = i3 + inputStream.read(this.f17224ILl, i3, this.f31364Lil);
            this.f31364Lil = 0;
        }
    }

    public final void llliI(String[] strArr, FileOutputStream fileOutputStream) throws IOException {
        if (strArr.length == 0) {
            throw new IllegalArgumentException();
        }
        this.f17224ILl = new byte[2048];
        int i = 0;
        this.f31364Lil = 0;
        this.f17232llL1ii = 0;
        m13267L111(fileOutputStream, f31358iIlLiL);
        this.f31362ILil = this.f17232llL1ii;
        byte b = -1;
        m13280(fileOutputStream, -1);
        int length = strArr.length;
        int i2 = length / 100;
        this.f31359I1I = i2 + 1;
        int i3 = length % 100;
        this.f17225IL = i3;
        int i4 = 100;
        if (i3 == 0) {
            this.f31359I1I = i2;
            this.f17225IL = 100;
        }
        int i5 = 1;
        this.f17233lLi1LL = length <= 127 ? 1 : length <= 32767 ? 2 : 4;
        int i6 = this.f31359I1I;
        this.f31363Ilil = new int[i6];
        int i7 = i6 - 1;
        int i8 = 0;
        while (i8 < this.f31359I1I) {
            this.f31363Ilil[i8] = this.f17232llL1ii;
            int i9 = i8 == i7 ? this.f17225IL : i4;
            int i10 = i8 * 100;
            String str = strArr[i10];
            m13267L111(fileOutputStream, str.toCharArray());
            int i11 = i5;
            while (i11 < i9) {
                String str2 = strArr[i10 + i11];
                byte b2 = b;
                int length2 = str.length();
                int length3 = str2.length();
                int i12 = length2 < length3 ? length2 : length3;
                int i13 = i;
                while (str.charAt(i13) == str2.charAt(i13) && i12 != (i13 = i13 + 1)) {
                }
                int i14 = i13 > 255 ? 255 : i13;
                int i15 = 0;
                do {
                    length2--;
                    length3--;
                    if (str.charAt(length2) != str2.charAt(length3)) {
                        break;
                    }
                    i15++;
                    if (length3 == i14) {
                        break;
                    }
                } while (length2 != 0);
                int i16 = i15 <= 255 ? i15 : 255;
                int i17 = this.f31364Lil;
                if (i17 + 2 >= 2048) {
                    fileOutputStream.write(this.f17224ILl, 0, i17);
                    this.f31364Lil = 0;
                }
                byte[] bArr = this.f17224ILl;
                int i18 = this.f31364Lil;
                int i19 = i18 + 1;
                this.f31364Lil = i19;
                bArr[i18] = (byte) i14;
                this.f31364Lil = i18 + 2;
                bArr[i19] = (byte) i16;
                this.f17232llL1ii += 2;
                int length4 = str2.length() - i16;
                m13267L111(fileOutputStream, i14 < length4 ? ILil.iI(str2.toCharArray(), i14, length4) : ILil.f22451IL1Iii);
                i11++;
                str = str2;
                b = b2;
                i = 0;
                i4 = 100;
                i5 = 1;
            }
            i8++;
        }
        this.f17229iILLL1 = this.f17232llL1ii + i5;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m13276lLi1LL(IiL iiL, int i) {
        char[][] cArr = iiL.f2036ill;
        Object[] objArr = iiL.f2037;
        int length = cArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            char[] cArr2 = cArr[i2];
            if (cArr2 != null) {
                Ll1 ll1 = (Ll1) objArr[i2];
                IiL iiL2 = (IiL) this.f17227Ll1.I1I(cArr2);
                if (iiL2 == null) {
                    IiL iiL3 = this.f17227Ll1;
                    IiL iiL4 = new IiL(ll1.f31632ILil);
                    iiL3.m2485IL(cArr2, iiL4);
                    iiL2 = iiL4;
                }
                for (char[] cArr3 : ll1.f31631IL1Iii) {
                    if (cArr3 != null) {
                        Object objI1I = iiL2.I1I(cArr3);
                        if (objI1I == null) {
                            iiL2.Ilil(cArr3, new int[]{i});
                        } else if (objI1I instanceof C1103IL1Iii) {
                            ((C1103IL1Iii) objI1I).IL1Iii(i);
                        } else {
                            C1103IL1Iii c1103IL1Iii = new C1103IL1Iii((int[]) objI1I);
                            c1103IL1Iii.IL1Iii(i);
                            iiL2.m2485IL(cArr3, c1103IL1Iii);
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final void m13277il(char[] cArr, IL1Iii iL1Iii, int[] iArr, FileOutputStream fileOutputStream) throws IOException {
        int[] iArr2;
        C1103IL1Iii c1103IL1Iii;
        IiL iiL = (IiL) this.f17227Ll1.I1I(cArr);
        if (iiL == null) {
            iiL = new IiL(3);
        }
        IiL iiLM13272lIiI = iL1Iii.m13272lIiI(cArr, true);
        if (iiLM13272lIiI != null) {
            char[][] cArr2 = iiLM13272lIiI.f2036ill;
            Object[] objArr = iiLM13272lIiI.f2037;
            int length = cArr2.length;
            int i = 0;
            int i2 = 0;
            while (i2 < length) {
                char[] cArr3 = cArr2[i2];
                if (cArr3 != null) {
                    int[] iArr3 = (int[]) objArr[i2];
                    int length2 = iArr3.length;
                    int[] iArr4 = new int[length2];
                    int i3 = i;
                    int i4 = i3;
                    while (i3 < length2) {
                        int i5 = iArr[iArr3[i3]];
                        if (i5 > -1) {
                            iArr4[i4] = i5;
                            i4++;
                        }
                        i3++;
                        i = 0;
                    }
                    if (i4 >= length2) {
                        iArr2 = iArr4;
                    } else if (i4 != 0) {
                        int[] iArr5 = new int[i4];
                        System.arraycopy(iArr4, i, iArr5, i, i4);
                        iArr2 = iArr5;
                    }
                    Object objI1I = iiL.I1I(cArr3);
                    if (objI1I == null) {
                        iiL.Ilil(cArr3, iArr2);
                    } else {
                        if (objI1I instanceof C1103IL1Iii) {
                            c1103IL1Iii = (C1103IL1Iii) objI1I;
                        } else {
                            C1103IL1Iii c1103IL1Iii2 = new C1103IL1Iii((int[]) objI1I);
                            iiL.m2485IL(cArr3, c1103IL1Iii2);
                            c1103IL1Iii = c1103IL1Iii2;
                        }
                        for (int i6 = i; i6 < i4; i6++) {
                            c1103IL1Iii.IL1Iii(iArr2[i6]);
                        }
                    }
                }
                i2++;
                i = 0;
            }
            iL1Iii.f17227Ll1.m2485IL(cArr, null);
        }
        m132821(cArr, iiL, fileOutputStream);
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public final void m13279l(FileOutputStream fileOutputStream) throws IOException {
        IiL iiL = this.f17227Ll1;
        char[][] cArr = iiL.f2036ill;
        Object[] objArr = iiL.f2037;
        int length = cArr.length;
        for (int i = 0; i < length; i++) {
            char[] cArr2 = cArr[i];
            if (cArr2 != null) {
                m132821(cArr2, (IiL) objArr[i], fileOutputStream);
            }
        }
        this.f17227Ll1 = null;
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public final void m13280(FileOutputStream fileOutputStream, int i) throws IOException {
        int i2 = this.f31364Lil;
        if (i2 + 4 >= 2048) {
            fileOutputStream.write(this.f17224ILl, 0, i2);
            this.f31364Lil = 0;
        }
        byte[] bArr = this.f17224ILl;
        int i3 = this.f31364Lil;
        int i4 = i3 + 1;
        this.f31364Lil = i4;
        bArr[i3] = (byte) (i >> 24);
        int i5 = i3 + 2;
        this.f31364Lil = i5;
        bArr[i4] = (byte) (i >> 16);
        int i6 = i3 + 3;
        this.f31364Lil = i6;
        bArr[i5] = (byte) (i >> 8);
        this.f31364Lil = i3 + 4;
        bArr[i6] = (byte) i;
        this.f17232llL1ii += 4;
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public final void m13281LLlI1(FileOutputStream fileOutputStream, char[] cArr, int i, int i2) {
        int i3 = this.f31364Lil;
        while (i < i2) {
            int i4 = i + 1;
            char c = cArr[i];
            if ((c & 127) == c) {
                byte[] bArr = this.f17224ILl;
                int i5 = this.f31364Lil;
                this.f31364Lil = i5 + 1;
                bArr[i5] = (byte) c;
            } else if ((c & 2047) == c) {
                byte[] bArr2 = this.f17224ILl;
                int i6 = this.f31364Lil;
                int i7 = i6 + 1;
                this.f31364Lil = i7;
                bArr2[i6] = (byte) (((byte) (((byte) (c >> 6)) & 31)) | 192);
                this.f31364Lil = i6 + 2;
                bArr2[i7] = (byte) (((byte) (c & '?')) | 128);
            } else {
                byte[] bArr3 = this.f17224ILl;
                int i8 = this.f31364Lil;
                int i9 = i8 + 1;
                this.f31364Lil = i9;
                bArr3[i8] = (byte) (((byte) (((byte) (c >> '\f')) & 15)) | 224);
                int i10 = i8 + 2;
                this.f31364Lil = i10;
                bArr3[i9] = (byte) (((byte) (((byte) (c >> 6)) & 63)) | 128);
                this.f31364Lil = i8 + 3;
                bArr3[i10] = (byte) (((byte) (c & '?')) | 128);
            }
            i = i4;
        }
        this.f17232llL1ii += this.f31364Lil - i3;
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public final void m132821(char[] cArr, IiL iiL, FileOutputStream fileOutputStream) throws IOException {
        Object[] objArr = iiL.f2037;
        int length = objArr.length;
        for (int i = 0; i < length; i++) {
            Object objILil = objArr[i];
            if (objILil != null) {
                if (objILil instanceof C1103IL1Iii) {
                    objILil = ((C1103IL1Iii) objILil).ILil();
                    objArr[i] = objILil;
                }
                int[] iArr = (int[]) objILil;
                if (iArr.length >= 256) {
                    objArr[i] = Integer.valueOf(this.f17232llL1ii);
                    m13270LlLLL(iArr, fileOutputStream);
                }
            }
        }
        this.f17226IiL.ILil(cArr, this.f17232llL1ii);
        this.f17227Ll1.m2485IL(cArr, null);
        m13280(fileOutputStream, iiL.f2034L11);
        char[][] cArr2 = iiL.f2036ill;
        int length2 = cArr2.length;
        for (int i2 = 0; i2 < length2; i2++) {
            Object obj = objArr[i2];
            if (obj != null) {
                m13267L111(fileOutputStream, cArr2[i2]);
                if (obj instanceof int[]) {
                    int[] iArr2 = (int[]) obj;
                    if (iArr2.length == 1) {
                        m13280(fileOutputStream, -iArr2[0]);
                    } else {
                        m13270LlLLL(iArr2, fileOutputStream);
                    }
                } else {
                    m13280(fileOutputStream, 256);
                    m13280(fileOutputStream, ((Integer) obj).intValue());
                }
            }
        }
    }

    public C1 IL1Iii(String str, IiL iiL) {
        String[] strArrM13268Ll1 = m13268Ll1();
        C1 c1 = new C1(strArrM13268Ll1.length);
        int i = 0;
        if (str == null) {
            if (iiL == null) {
                int length = strArrM13268Ll1.length;
                while (i < length) {
                    c1.IL1Iii(strArrM13268Ll1[i]);
                    i++;
                }
            } else {
                l lVar = iiL.f31377ILil;
                int length2 = strArrM13268Ll1.length;
                while (i < length2) {
                    String str2 = strArrM13268Ll1[i];
                    if (!lVar.IL1Iii(str2)) {
                        c1.IL1Iii(str2);
                    }
                    i++;
                }
            }
        } else if (iiL == null) {
            int length3 = strArrM13268Ll1.length;
            for (int i2 = 0; i2 < length3; i2++) {
                if (strArrM13268Ll1[i2].startsWith(str, 0)) {
                    c1.IL1Iii(strArrM13268Ll1[i2]);
                }
            }
        } else {
            l lVar2 = iiL.f31377ILil;
            for (String str3 : strArrM13268Ll1) {
                if (str3.startsWith(str, 0) && !lVar2.IL1Iii(str3)) {
                    c1.IL1Iii(str3);
                }
            }
        }
        return c1;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final void m13266IiL(IL1Iii iL1Iii, File file) throws IOException {
        int i;
        if (file.exists() && !file.delete()) {
            if (f31356I11li1) {
                System.out.println("initializeFrom - Failed to delete temp index " + this.f31360IL1Iii);
            }
        } else if (!file.createNewFile()) {
            if (f31356I11li1) {
                System.out.println("initializeFrom - Failed to create temp index " + this.f31360IL1Iii);
            }
            throw new IOException("Failed to create temp index " + this.f31360IL1Iii);
        }
        IL il2 = iL1Iii.f17226IiL;
        if (il2 == null) {
            i = 8;
        } else {
            i = il2.f2030L11;
        }
        this.f17226IiL = new IL(i);
        this.f17228L11I = new IL(i);
        this.f17227Ll1 = new IiL(i);
        this.f17231lIlii = iL1Iii.f17231lIlii;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final void m13275llL1ii(InputStream inputStream) throws IOException {
        this.f31359I1I = I11li1(inputStream);
        byte[] bArr = this.f17224ILl;
        int i = this.f31364Lil;
        int i2 = i + 1;
        this.f31364Lil = i2;
        this.f17225IL = bArr[i] & 255;
        int i3 = i + 2;
        this.f31364Lil = i3;
        this.f17233lLi1LL = bArr[i2] & 255;
        this.f31364Lil = i + 3;
        this.f17231lIlii = (char) (bArr[i3] & 255);
        long jMo13260Ll1 = this.f31360IL1Iii.mo13260Ll1();
        if (jMo13260Ll1 != -1 && this.f31359I1I > jMo13260Ll1) {
            if (f31356I11li1) {
                System.out.println("Index file is corrupted " + this.f31360IL1Iii);
            }
            throw new IOException("Index file is corrupted " + this.f31360IL1Iii);
        }
        this.f31363Ilil = new int[this.f31359I1I];
        int i4 = 0;
        for (int i5 = 0; i5 < this.f31359I1I; i5++) {
            this.f31363Ilil[i5] = I11li1(inputStream);
        }
        this.f17229iILLL1 = I11li1(inputStream);
        int iI11li1 = I11li1(inputStream);
        this.f17226IiL = new IL(iI11li1);
        this.f17228L11I = new IL(iI11li1);
        if (jMo13260Ll1 != -1 && iI11li1 > jMo13260Ll1) {
            if (f31356I11li1) {
                System.out.println("Index file is corrupted " + this.f31360IL1Iii);
            }
            throw new IOException("Index file is corrupted " + this.f31360IL1Iii);
        }
        char[] cArr = null;
        while (i4 < iI11li1) {
            char[] cArrI1I = f17223lL.I1I(iIi1(inputStream));
            int iI11li12 = I11li1(inputStream);
            this.f17226IiL.ILil(cArrI1I, iI11li12);
            if (cArr != null) {
                this.f17228L11I.ILil(cArr, iI11li12);
            }
            i4++;
            cArr = cArrI1I;
        }
        if (cArr != null) {
            this.f17228L11I.ILil(cArr, this.f31362ILil);
        }
        this.f17227Ll1 = new IiL(3);
    }

    public IL1Iii(lLi1LL lli1ll) {
        this();
        if (lli1ll != null) {
            this.f31360IL1Iii = lli1ll;
            return;
        }
        throw new IllegalArgumentException();
    }
}
