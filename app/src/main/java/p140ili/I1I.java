package p140ili;

import com.google.zxing.WriterException;
import com.google.zxing.common.CharacterSetECI;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.google.zxing.qrcode.decoder.Mode;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class I1I {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final int[] f30858IL1Iii = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 36, -1, -1, -1, 37, 38, -1, -1, -1, -1, 39, 40, -1, 41, 42, 43, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 44, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, -1, -1, -1, -1, -1};

    public static byte[] Lil(byte[] bArr, int i) {
        int length = bArr.length;
        int[] iArr = new int[length + i];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = bArr[i2] & 255;
        }
        new II1.I1I(II1.IL1Iii.f150Ll1).ILil(iArr, i);
        byte[] bArr2 = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr2[i3] = (byte) iArr[length + i3];
        }
        return bArr2;
    }

    public static boolean iIi1(String str) {
        try {
            byte[] bytes = str.getBytes("Shift_JIS");
            int length = bytes.length;
            if (length % 2 != 0) {
                return false;
            }
            for (int i = 0; i < length; i += 2) {
                int i2 = bytes[i] & 255;
                if ((i2 < 129 || i2 > 159) && (i2 < 224 || i2 > 235)) {
                    return false;
                }
            }
            return true;
        } catch (UnsupportedEncodingException unused) {
            return false;
        }
    }

    public static p1911ILLL1.IL1Iii iIlLiL(ErrorCorrectionLevel errorCorrectionLevel, Mode mode, IIllLll1.IL1Iii iL1Iii, IIllLll1.IL1Iii iL1Iii2) {
        return m11115lIiI(m11113L11I(mode, iL1Iii, iL1Iii2, m11115lIiI(m11113L11I(mode, iL1Iii, iL1Iii2, p1911ILLL1.IL1Iii.Ilil(1)), errorCorrectionLevel)), errorCorrectionLevel);
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static p1911ILLL1.IL1Iii m11115lIiI(int i, ErrorCorrectionLevel errorCorrectionLevel) throws WriterException {
        for (int i2 = 1; i2 <= 40; i2++) {
            p1911ILLL1.IL1Iii iL1IiiIlil = p1911ILLL1.IL1Iii.Ilil(i2);
            if (m11120lL(i, iL1IiiIlil, errorCorrectionLevel)) {
                return iL1IiiIlil;
            }
        }
        throw new WriterException("Data too big");
    }

    public static /* synthetic */ class IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final /* synthetic */ int[] f30859IL1Iii;

        static {
            int[] iArr = new int[Mode.values().length];
            f30859IL1Iii = iArr;
            try {
                iArr[Mode.NUMERIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f30859IL1Iii[Mode.ALPHANUMERIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f30859IL1Iii[Mode.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f30859IL1Iii[Mode.KANJI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static void I11li1(int i, IIllLll1.IL1Iii iL1Iii) throws WriterException {
        int i2 = i << 3;
        if (iL1Iii.m251L11I() > i2) {
            throw new WriterException("data bits cannot fit in the QR Code" + iL1Iii.m251L11I() + " > " + i2);
        }
        for (int i3 = 0; i3 < 4 && iL1Iii.m251L11I() < i2; i3++) {
            iL1Iii.IL1Iii(false);
        }
        int iM251L11I = iL1Iii.m251L11I() & 7;
        if (iM251L11I > 0) {
            while (iM251L11I < 8) {
                iL1Iii.IL1Iii(false);
                iM251L11I++;
            }
        }
        int iM254il = i - iL1Iii.m254il();
        for (int i4 = 0; i4 < iM254il; i4++) {
            iL1Iii.I1I((i4 & 1) == 0 ? 236 : 17, 8);
        }
        if (iL1Iii.m251L11I() != i2) {
            throw new WriterException("Bits size does not equal capacity");
        }
    }

    public static void I1I(String str, Mode mode, IIllLll1.IL1Iii iL1Iii, String str2) throws WriterException {
        int i = IL1Iii.f30859IL1Iii[mode.ordinal()];
        if (i == 1) {
            m11111IiL(str, iL1Iii);
            return;
        }
        if (i == 2) {
            ILil(str, iL1Iii);
        } else if (i == 3) {
            IL1Iii(str, iL1Iii, str2);
        } else {
            if (i != 4) {
                throw new WriterException("Invalid mode: ".concat(String.valueOf(mode)));
            }
            Ilil(str, iL1Iii);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x008d  */
    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static p140ili.iILLL1 m11109ILl(java.lang.String r6, com.google.zxing.qrcode.decoder.ErrorCorrectionLevel r7, java.util.Map r8) throws com.google.zxing.WriterException {
        /*
            Method dump skipped, instruction units count: 235
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p140ili.I1I.m11109ILl(java.lang.String, com.google.zxing.qrcode.decoder.ErrorCorrectionLevel, java.util.Map):i丨li丨.iI丨LLL1");
    }

    public static void Ilil(String str, IIllLll1.IL1Iii iL1Iii) throws WriterException {
        int i;
        try {
            byte[] bytes = str.getBytes("Shift_JIS");
            int length = bytes.length;
            for (int i2 = 0; i2 < length; i2 += 2) {
                int i3 = ((bytes[i2] & 255) << 8) | (bytes[i2 + 1] & 255);
                int i4 = 33088;
                if (i3 >= 33088 && i3 <= 40956) {
                    i = i3 - i4;
                } else if (i3 < 57408 || i3 > 60351) {
                    i = -1;
                } else {
                    i4 = 49472;
                    i = i3 - i4;
                }
                if (i == -1) {
                    throw new WriterException("Invalid byte sequence");
                }
                iL1Iii.I1I(((i >> 8) * 192) + (i & 255), 13);
            }
        } catch (UnsupportedEncodingException e) {
            throw new WriterException(e);
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static void m11110IL(CharacterSetECI characterSetECI, IIllLll1.IL1Iii iL1Iii) {
        iL1Iii.I1I(Mode.ECI.getBits(), 4);
        iL1Iii.I1I(characterSetECI.getValue(), 8);
    }

    public static int LlLI1(int i) {
        int[] iArr = f30858IL1Iii;
        if (i < iArr.length) {
            return iArr[i];
        }
        return -1;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static Mode m11112Ll1(String str, String str2) {
        if ("Shift_JIS".equals(str2) && iIi1(str)) {
            return Mode.KANJI;
        }
        boolean z = false;
        boolean z2 = false;
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt >= '0' && cCharAt <= '9') {
                z2 = true;
            } else {
                if (LlLI1(cCharAt) == -1) {
                    return Mode.BYTE;
                }
                z = true;
            }
        }
        return z ? Mode.ALPHANUMERIC : z2 ? Mode.NUMERIC : Mode.BYTE;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static void m11117llL1ii(int i, int i2, int i3, int i4, int[] iArr, int[] iArr2) throws WriterException {
        if (i4 >= i3) {
            throw new WriterException("Block ID too large");
        }
        int i5 = i % i3;
        int i6 = i3 - i5;
        int i7 = i / i3;
        int i8 = i7 + 1;
        int i9 = i2 / i3;
        int i10 = i9 + 1;
        int i11 = i7 - i9;
        int i12 = i8 - i10;
        if (i11 != i12) {
            throw new WriterException("EC bytes mismatch");
        }
        if (i3 != i6 + i5) {
            throw new WriterException("RS blocks mismatch");
        }
        if (i != ((i9 + i11) * i6) + ((i10 + i12) * i5)) {
            throw new WriterException("Total bytes mismatch");
        }
        if (i4 < i6) {
            iArr[0] = i9;
            iArr2[0] = i11;
        } else {
            iArr[0] = i10;
            iArr2[0] = i12;
        }
    }

    public static void IL1Iii(String str, IIllLll1.IL1Iii iL1Iii, String str2) throws WriterException {
        try {
            for (byte b : str.getBytes(str2)) {
                iL1Iii.I1I(b, 8);
            }
        } catch (UnsupportedEncodingException e) {
            throw new WriterException(e);
        }
    }

    public static int ILL(IIllLll1.IL1Iii iL1Iii, ErrorCorrectionLevel errorCorrectionLevel, p1911ILLL1.IL1Iii iL1Iii2, ILil iLil) throws WriterException {
        int i = Integer.MAX_VALUE;
        int i2 = -1;
        for (int i3 = 0; i3 < 8; i3++) {
            lLi1LL.IL1Iii(iL1Iii, errorCorrectionLevel, iL1Iii2, i3, iLil);
            int iM11119il = m11119il(iLil);
            if (iM11119il < i) {
                i2 = i3;
                i = iM11119il;
            }
        }
        return i2;
    }

    public static void ILil(CharSequence charSequence, IIllLll1.IL1Iii iL1Iii) throws WriterException {
        int length = charSequence.length();
        int i = 0;
        while (i < length) {
            int iLlLI1 = LlLI1(charSequence.charAt(i));
            if (iLlLI1 != -1) {
                int i2 = i + 1;
                if (i2 < length) {
                    int iLlLI12 = LlLI1(charSequence.charAt(i2));
                    if (iLlLI12 != -1) {
                        iL1Iii.I1I((iLlLI1 * 45) + iLlLI12, 11);
                        i += 2;
                    } else {
                        throw new WriterException();
                    }
                } else {
                    iL1Iii.I1I(iLlLI1, 6);
                    i = i2;
                }
            } else {
                throw new WriterException();
            }
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static void m11111IiL(CharSequence charSequence, IIllLll1.IL1Iii iL1Iii) {
        int length = charSequence.length();
        int i = 0;
        while (i < length) {
            int iCharAt = charSequence.charAt(i) - '0';
            int i2 = i + 2;
            if (i2 < length) {
                iL1Iii.I1I((iCharAt * 100) + ((charSequence.charAt(i + 1) - '0') * 10) + (charSequence.charAt(i2) - '0'), 10);
                i += 3;
            } else {
                i++;
                if (i < length) {
                    iL1Iii.I1I((iCharAt * 10) + (charSequence.charAt(i) - '0'), 7);
                    i = i2;
                } else {
                    iL1Iii.I1I(iCharAt, 4);
                }
            }
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static int m11113L11I(Mode mode, IIllLll1.IL1Iii iL1Iii, IIllLll1.IL1Iii iL1Iii2, p1911ILLL1.IL1Iii iL1Iii3) {
        return iL1Iii.m251L11I() + mode.getCharacterCountBits(iL1Iii3) + iL1Iii2.m251L11I();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static void m11114iILLL1(Mode mode, IIllLll1.IL1Iii iL1Iii) {
        iL1Iii.I1I(mode.getBits(), 4);
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static IIllLll1.IL1Iii m11116lIlii(IIllLll1.IL1Iii iL1Iii, int i, int i2, int i3) throws WriterException {
        if (iL1Iii.m254il() == i2) {
            ArrayList arrayList = new ArrayList(i3);
            int i4 = 0;
            int i5 = 0;
            int iMax = 0;
            int iMax2 = 0;
            while (i4 < i3) {
                int[] iArr = new int[1];
                int[] iArr2 = new int[1];
                int i6 = i;
                int i7 = i2;
                int i8 = i3;
                m11117llL1ii(i6, i7, i8, i4, iArr, iArr2);
                int i9 = iArr[0];
                byte[] bArr = new byte[i9];
                iL1Iii.Lil(i5 << 3, bArr, 0, i9);
                byte[] bArrLil = Lil(bArr, iArr2[0]);
                arrayList.add(new p140ili.IL1Iii(bArr, bArrLil));
                iMax = Math.max(iMax, i9);
                iMax2 = Math.max(iMax2, bArrLil.length);
                i5 += iArr[0];
                i4++;
                i = i6;
                i2 = i7;
                i3 = i8;
            }
            int i10 = i;
            if (i2 == i5) {
                IIllLll1.IL1Iii iL1Iii2 = new IIllLll1.IL1Iii();
                for (int i11 = 0; i11 < iMax; i11++) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        byte[] bArrIL1Iii = ((p140ili.IL1Iii) it.next()).IL1Iii();
                        if (i11 < bArrIL1Iii.length) {
                            iL1Iii2.I1I(bArrIL1Iii[i11], 8);
                        }
                    }
                }
                for (int i12 = 0; i12 < iMax2; i12++) {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        byte[] bArrILil = ((p140ili.IL1Iii) it2.next()).ILil();
                        if (i12 < bArrILil.length) {
                            iL1Iii2.I1I(bArrILil[i12], 8);
                        }
                    }
                }
                if (i10 == iL1Iii2.m254il()) {
                    return iL1Iii2;
                }
                throw new WriterException("Interleaving error: " + i10 + " and " + iL1Iii2.m254il() + " differ.");
            }
            throw new WriterException("Data bytes does not match offset");
        }
        throw new WriterException("Number of bits and data bytes does not match");
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static void m11118lLi1LL(int i, p1911ILLL1.IL1Iii iL1Iii, Mode mode, IIllLll1.IL1Iii iL1Iii2) throws WriterException {
        int characterCountBits = mode.getCharacterCountBits(iL1Iii);
        int i2 = 1 << characterCountBits;
        if (i < i2) {
            iL1Iii2.I1I(i, characterCountBits);
            return;
        }
        throw new WriterException(i + " is bigger than " + (i2 - 1));
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static int m11119il(ILil iLil) {
        return IL.IL1Iii(iLil) + IL.I1I(iLil) + IL.m11124IL(iLil) + IL.Ilil(iLil);
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public static boolean m11120lL(int i, p1911ILLL1.IL1Iii iL1Iii, ErrorCorrectionLevel errorCorrectionLevel) {
        if (iL1Iii.m15604IL() - iL1Iii.I1I(errorCorrectionLevel).m15606IL() >= (i + 7) / 8) {
            return true;
        }
        return false;
    }
}
