package p186ll;

import LlIII.llI;
import iI11.IL;
import iI11.LlLI1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import org.greenrobot.eclipse.jface.text.BadLocationException;
import p259llii.AbstractC3814LLlI1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract class I1I {
    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static int m14207IiL(CharSequence charSequence, int i, int i2, int i3) {
        int i4 = i * i3;
        int length = charSequence.length();
        int i5 = -1;
        int iIL1Iii = 0;
        for (int i6 = 0; i6 < length && iIL1Iii < i4; i6++) {
            char cCharAt = charSequence.charAt(i6);
            if (cCharAt != '\t') {
                if (!m14209L11I(cCharAt)) {
                    break;
                }
                iIL1Iii++;
            } else {
                iIL1Iii = IL1Iii(i2, iIL1Iii);
            }
            i5 = i6;
        }
        if (iIL1Iii < i4) {
            return -1;
        }
        return i5 + 1;
    }

    public static String I1I(String str, int i, int i2) {
        if (i < 0 || i2 < 0 || str == null) {
            throw new IllegalArgumentException();
        }
        int length = str.length();
        int iIL1Iii = 0;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < length; i5++) {
            char cCharAt = str.charAt(i5);
            if (cCharAt != '\t') {
                if (!m14209L11I(cCharAt)) {
                    break;
                }
                iIL1Iii++;
            } else {
                iIL1Iii = IL1Iii(i, iIL1Iii);
            }
            i3++;
            if (iIL1Iii >= i2) {
                i4 += i3;
                if (i2 == 0) {
                    iIL1Iii = 0;
                    i3 = 0;
                } else {
                    iIL1Iii %= i2;
                    i3 = 0;
                }
            }
        }
        return i4 == 0 ? llI.f2057 : i4 == length ? str : str.substring(0, i4);
    }

    public static int IL1Iii(int i, int i2) {
        return i == 0 ? i2 : i2 + (i - (i2 % i));
    }

    public static int ILL(CharSequence charSequence, int i) {
        if (i < 0 || charSequence == null) {
            throw new IllegalArgumentException();
        }
        int length = charSequence.length();
        int iIL1Iii = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = charSequence.charAt(i2);
            if (cCharAt != '\t') {
                if (!m14209L11I(cCharAt)) {
                    break;
                }
                iIL1Iii++;
            } else {
                iIL1Iii = IL1Iii(i, iIL1Iii);
            }
        }
        return iIL1Iii;
    }

    public static String ILil(String str, int i, int i2, int i3, String str2, String str3) {
        if (i2 < 0 || i3 < 0 || str == null || i < 0 || str2 == null || str3 == null) {
            throw new IllegalArgumentException();
        }
        try {
            IL il2 = new IL();
            il2.Ilil(str);
            int iMo10001IiL = il2.mo10001IiL();
            if (iMo10001IiL != 1) {
                StringBuffer stringBuffer = new StringBuffer();
                for (int i4 = 0; i4 < iMo10001IiL; i4++) {
                    LlLI1 llLI1Mo10008iILLL1 = il2.mo10008iILLL1(i4);
                    int offset = llLI1Mo10008iILLL1.getOffset();
                    String strSubstring = str.substring(offset, llLI1Mo10008iILLL1.getLength() + offset);
                    if (i4 == 0) {
                        stringBuffer.append(strSubstring);
                    } else {
                        stringBuffer.append(str3);
                        stringBuffer.append(str2);
                        if (i3 != 0) {
                            stringBuffer.append(m14211lIiI(strSubstring, i, i2, i3));
                        } else {
                            stringBuffer.append(strSubstring);
                        }
                    }
                }
                str = stringBuffer.toString();
                return str;
            }
        } catch (BadLocationException unused) {
        }
        return str;
    }

    public static int Ilil(Map map) {
        if (map == null) {
            throw new IllegalArgumentException();
        }
        int iM14210iILLL1 = m14210iILLL1(map);
        return "mixed".equals(map.get("org.greenrobot.eclipse.jdt.core.formatter.tabulation.char")) ? m14212lLi1LL(map, "org.greenrobot.eclipse.jdt.core.formatter.indentation.size", iM14210iILLL1) : iM14210iILLL1;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static p233L1.IL[] m14206IL(String str, int i, int i2, int i3, String str2) {
        IL il2;
        int iMo10001IiL;
        int i4;
        if (i2 < 0 || i3 < 0 || str == null || i < 0 || str2 == null) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList();
        try {
            il2 = new IL();
            il2.Ilil(str);
            iMo10001IiL = il2.mo10001IiL();
        } catch (BadLocationException unused) {
        }
        if (iMo10001IiL == 1) {
            return (p233L1.IL[]) arrayList.toArray(new p233L1.IL[arrayList.size()]);
        }
        for (i4 = 1; i4 < iMo10001IiL; i4++) {
            LlLI1 llLI1Mo10008iILLL1 = il2.mo10008iILLL1(i4);
            int offset = llLI1Mo10008iILLL1.getOffset();
            String strSubstring = str.substring(offset, llLI1Mo10008iILLL1.getLength() + offset);
            int iM14207IiL = m14207IiL(strSubstring, i, i2, i3);
            if (iM14207IiL >= 0) {
                arrayList.add(new p233L1.IL(offset, iM14207IiL, str2));
            } else {
                arrayList.add(new p233L1.IL(offset, m14208Ll1(strSubstring, i2, i3), ""));
            }
        }
        return (p233L1.IL[]) arrayList.toArray(new p233L1.IL[arrayList.size()]);
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static int m14208Ll1(CharSequence charSequence, int i, int i2) {
        if (i2 < 0 || i < 0 || charSequence == null) {
            throw new IllegalArgumentException();
        }
        if (i2 == 0) {
            return 0;
        }
        return ILL(charSequence, i) / i2;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static int m14210iILLL1(Map map) {
        if (map != null) {
            return m14212lLi1LL(map, "org.greenrobot.eclipse.jdt.core.formatter.tabulation.size", 4);
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static String m14211lIiI(String str, int i, int i2, int i3) {
        String str2;
        if (i2 < 0 || i3 < 0 || str == null) {
            throw new IllegalArgumentException();
        }
        if (i <= 0 || i3 == 0) {
            return str;
        }
        int i4 = i * i3;
        int length = str.length();
        int i5 = 0;
        int i6 = 0;
        int iIL1Iii = 0;
        while (true) {
            str2 = null;
            if (i6 >= length) {
                break;
            }
            char cCharAt = str.charAt(i6);
            if (cCharAt != '\t') {
                if (!m14209L11I(cCharAt)) {
                    i5 = i6;
                    break;
                }
                iIL1Iii++;
            } else {
                iIL1Iii = IL1Iii(i2, iIL1Iii);
            }
            if (iIL1Iii == i4) {
                i5 = i6 + 1;
                break;
            }
            if (iIL1Iii > i4) {
                i5 = i6 + 1;
                char[] cArr = new char[iIL1Iii - i4];
                Arrays.fill(cArr, ' ');
                str2 = new String(cArr);
                break;
            }
            i6++;
        }
        String strSubstring = i5 == length ? llI.f2057 : str.substring(i5);
        if (str2 == null) {
            return strSubstring;
        }
        return str2 + strSubstring;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static boolean m14213il(char c) {
        return c == '\n' || c == '\r';
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static boolean m14209L11I(char c) {
        if (AbstractC3814LLlI1.m169431(c) && !m14213il(c)) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static int m14212lLi1LL(Map map, String str, int i) {
        try {
            return Integer.parseInt((String) map.get(str));
        } catch (NumberFormatException unused) {
            return i;
        }
    }
}
