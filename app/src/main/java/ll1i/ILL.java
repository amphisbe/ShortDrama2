package ll1i;

import com.google.zxing.datamatrix.encoder.SymbolShapeHint;
import java.util.Arrays;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class ILL {
    public static int I1I(float[] fArr, int[] iArr, int i, byte[] bArr) {
        Arrays.fill(bArr, (byte) 0);
        for (int i2 = 0; i2 < 6; i2++) {
            int iCeil = (int) Math.ceil(fArr[i2]);
            iArr[i2] = iCeil;
            if (i > iCeil) {
                Arrays.fill(bArr, (byte) 0);
                i = iCeil;
            }
            if (i == iCeil) {
                bArr[i2] = (byte) (bArr[i2] + 1);
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static int m13409IL(byte[] bArr) {
        int i = 0;
        for (int i2 = 0; i2 < 6; i2++) {
            i += bArr[i2];
        }
        return i;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static boolean m13411Ll1(char c) {
        return false;
    }

    public static String ILil(String str, SymbolShapeHint symbolShapeHint, com.google.zxing.IL1Iii iL1Iii, com.google.zxing.IL1Iii iL1Iii2) {
        int iIlil = 0;
        IiL[] iiLArr = {new IL1Iii(), new I1I(), new lIiI(), new C3675ILl(), new iILLL1(), new ILil()};
        L11I l11i = new L11I(str);
        l11i.m13424ILl(symbolShapeHint);
        l11i.m13427Ll1(iL1Iii, iL1Iii2);
        if (str.startsWith("[)>\u001e05\u001d") && str.endsWith("\u001e\u0004")) {
            l11i.m13431lIlii((char) 236);
            l11i.m13430lIiI(2);
            l11i.f17326IL += 7;
        } else if (str.startsWith("[)>\u001e06\u001d") && str.endsWith("\u001e\u0004")) {
            l11i.m13431lIlii((char) 237);
            l11i.m13430lIiI(2);
            l11i.f17326IL += 7;
        }
        while (l11i.m13428L11I()) {
            iiLArr[iIlil].IL1Iii(l11i);
            if (l11i.Ilil() >= 0) {
                iIlil = l11i.Ilil();
                l11i.m13434il();
            }
        }
        int iIL1Iii = l11i.IL1Iii();
        l11i.LlLI1();
        int iIL1Iii2 = l11i.m13429iILLL1().IL1Iii();
        if (iIL1Iii < iIL1Iii2 && iIlil != 0 && iIlil != 5 && iIlil != 4) {
            l11i.m13431lIlii((char) 254);
        }
        StringBuilder sbILil = l11i.ILil();
        if (sbILil.length() < iIL1Iii2) {
            sbILil.append((char) 129);
        }
        while (sbILil.length() < iIL1Iii2) {
            sbILil.append(Lil((char) 129, sbILil.length() + 1));
        }
        return l11i.ILil().toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:118:0x01d8, code lost:
    
        return r17;
     */
    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int m13408ILl(java.lang.CharSequence r21, int r22, int r23) {
        /*
            Method dump skipped, instruction units count: 481
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ll1i.ILL.m13408ILl(java.lang.CharSequence, int, int):int");
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static boolean m13410IiL(char c) {
        if (c == ' ') {
            return true;
        }
        if (c < '0' || c > '9') {
            return c >= 'A' && c <= 'Z';
        }
        return true;
    }

    public static char Lil(char c, int i) {
        int i2 = c + ((i * 149) % 253) + 1;
        if (i2 > 254) {
            i2 -= 254;
        }
        return (char) i2;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static boolean m13412L11I(char c) {
        return c >= ' ' && c <= '^';
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static boolean m13413iILLL1(char c) {
        return c >= 128 && c <= 255;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static boolean m13414lIiI(char c) {
        return c == '\r' || c == '*' || c == '>';
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static boolean m13415lLi1LL(char c) {
        return c >= '0' && c <= '9';
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static boolean m13416il(char c) {
        if (c == ' ') {
            return true;
        }
        if (c < '0' || c > '9') {
            return c >= 'a' && c <= 'z';
        }
        return true;
    }

    public static int IL1Iii(CharSequence charSequence, int i) {
        int length = charSequence.length();
        int i2 = 0;
        if (i < length) {
            char cCharAt = charSequence.charAt(i);
            while (m13415lLi1LL(cCharAt) && i < length) {
                i2++;
                i++;
                if (i < length) {
                    cCharAt = charSequence.charAt(i);
                }
            }
        }
        return i2;
    }

    public static boolean ILL(char c) {
        if (!m13414lIiI(c) && c != ' ') {
            if (c < '0' || c > '9') {
                if (c < 'A' || c > 'Z') {
                    return false;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    public static void Ilil(char c) {
        String hexString = Integer.toHexString(c);
        throw new IllegalArgumentException("Illegal character: " + c + " (0x" + ("0000".substring(0, 4 - hexString.length()) + hexString) + ')');
    }
}
