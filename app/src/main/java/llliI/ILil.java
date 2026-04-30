package Lllii;

import LlIII.llI;
import kotlin.text.Typography;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.greenrobot.eclipse.jdt.core.compiler.InvalidInputException;
import p259llii.L111;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class ILil {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public IL1Iii[] f23302I1I;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public boolean f23304ILL;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public L111 f23306Ilil;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public int[] f2259IiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int[] f2261iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public int[] f2262lLi1LL;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int f2258IL = -1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public int f2260L11I = -1;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public int f2263il = -1;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public int f23303IL1Iii = 0;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int f23305ILil = Integer.MAX_VALUE;

    public static class IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public int f23307I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public int f23308IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public char[] f23309ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public int f23310Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public int f2264IL;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public int f2265lLi1LL;

        public String toString() {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(this.f23309ILil);
            stringBuffer.append(AbstractJsonLexerKt.BEGIN_LIST);
            stringBuffer.append(this.f23308IL1Iii);
            stringBuffer.append(AbstractJsonLexerKt.END_LIST);
            stringBuffer.append(AbstractJsonLexerKt.BEGIN_OBJ);
            stringBuffer.append(this.f23307I1I);
            stringBuffer.append(AbstractJsonLexerKt.COMMA);
            stringBuffer.append(this.f2264IL);
            stringBuffer.append(AbstractJsonLexerKt.END_OBJ);
            stringBuffer.append(this.f23310Ilil);
            return stringBuffer.toString();
        }
    }

    public int I1I() {
        return 0;
    }

    public boolean IL1Iii(int i) {
        return i < 1 || m2704IiL(i + (-1)) < m2704IiL(i);
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public void m2708lIiI() {
        this.f2258IL = -1;
    }

    public int ILL(int i) {
        if (i > 0) {
            return i - 1;
        }
        return 0;
    }

    public boolean ILil() {
        return this.f23304ILL;
    }

    public int Ilil() {
        int iM2710il = m2710il(this.f2258IL);
        this.f2258IL = iM2710il;
        return iM2710il;
    }

    public IL1Iii LlLI1(int i) {
        if (i < 0) {
            IL1Iii iL1Iii = new IL1Iii();
            iL1Iii.f23308IL1Iii = 62;
            iL1Iii.f23309ILil = p046LIIi.ILil.f22451IL1Iii;
            return iL1Iii;
        }
        int i2 = this.f23305ILil;
        if (i2 >= 0 && i > i2) {
            return LlLI1(i2);
        }
        int length = this.f23302I1I.length;
        int i3 = this.f23303IL1Iii;
        if (i > i3) {
            int i4 = i - i3;
            while (true) {
                int i5 = i4 - 1;
                if (i4 == 0) {
                    break;
                }
                m2705Ll1();
                i4 = i5;
            }
        } else if (i3 - length >= i) {
            return null;
        }
        return this.f23302I1I[i % length];
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final void m2705Ll1() {
        int iMo16582l1IIi1;
        int length = this.f23302I1I.length;
        boolean z = true;
        while (z) {
            try {
                iMo16582l1IIi1 = this.f23306Ilil.mo16582l1IIi1();
                if (iMo16582l1IIi1 == 86) {
                    this.f23304ILL = true;
                } else if (iMo16582l1IIi1 == 7) {
                    this.f23304ILL = false;
                }
            } catch (InvalidInputException unused) {
            }
            if (iMo16582l1IIi1 != 62) {
                int iIIi1 = this.f23306Ilil.iIi1();
                int iLlLI1 = this.f23306Ilil.LlLI1();
                int i = this.f2263il;
                int i2 = i + 1;
                int[] iArr = this.f2262lLi1LL;
                if (iArr.length != 0 && i2 < iArr.length && iIIi1 >= iArr[i2]) {
                    L111 l111 = this.f23306Ilil;
                    int[] iArr2 = this.f2261iILLL1;
                    int i3 = i + 1;
                    this.f2263il = i3;
                    l111.L1iI1(iArr2[i3] + 1, l111.f20084Ll1 - 1);
                }
                IL1Iii iL1Iii = new IL1Iii();
                iL1Iii.f23308IL1Iii = iMo16582l1IIi1;
                iL1Iii.f23309ILil = this.f23306Ilil.mo16587llL1ii();
                iL1Iii.f23307I1I = iIIi1;
                iL1Iii.f2264IL = iLlLI1;
                L111 l1112 = this.f23306Ilil;
                iL1Iii.f23310Ilil = llI.Lil(iLlLI1, l1112.f20085L1l, 0, l1112.f20103iILLl);
                int i4 = this.f2263il;
                if (i4 != this.f2260L11I) {
                    int i5 = this.f2259IiL[i4];
                    if ((i5 & 2) == 0) {
                        iL1Iii.f2265lLi1LL = 1;
                        if ((i5 & 1) != 0) {
                            iL1Iii.f2265lLi1LL = 1 | 2;
                        }
                    }
                }
                this.f2260L11I = i4;
                IL1Iii[] iL1IiiArr = this.f23302I1I;
                int i6 = this.f23303IL1Iii + 1;
                this.f23303IL1Iii = i6;
                iL1IiiArr[i6 % length] = iL1Iii;
            } else {
                int iIIi12 = this.f23306Ilil.iIi1();
                int iLlLI12 = this.f23306Ilil.LlLI1();
                IL1Iii iL1Iii2 = new IL1Iii();
                iL1Iii2.f23308IL1Iii = iMo16582l1IIi1;
                iL1Iii2.f23309ILil = p046LIIi.ILil.f22451IL1Iii;
                iL1Iii2.f23307I1I = iIIi12;
                iL1Iii2.f2264IL = iLlLI12;
                L111 l1113 = this.f23306Ilil;
                iL1Iii2.f23310Ilil = llI.Lil(iLlLI12, l1113.f20085L1l, 0, l1113.f20103iILLl);
                IL1Iii[] iL1IiiArr2 = this.f23302I1I;
                int i7 = this.f23303IL1Iii + 1;
                this.f23303IL1Iii = i7;
                iL1IiiArr2[i7 % length] = iL1Iii2;
                this.f23305ILil = i7;
            }
            z = false;
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean m2709lLi1LL(int i) {
        int i2 = this.f23305ILil;
        if (i2 >= 0 && i > i2) {
            return false;
        }
        int i3 = this.f23303IL1Iii;
        return i > i3 || i3 - this.f23302I1I.length < i;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        String str = new String(this.f23306Ilil.f33814LlLI1);
        int i = this.f2258IL;
        int i2 = 0;
        int i3 = -1;
        if (i < 0) {
            while (true) {
                int[] iArr = this.f2262lLi1LL;
                if (i2 >= iArr.length) {
                    break;
                }
                int i4 = iArr[i2];
                int i5 = this.f2261iILLL1[i2];
                stringBuffer.append(str.substring(i3 + 1, i4));
                stringBuffer.append(Typography.less);
                stringBuffer.append('@');
                stringBuffer.append(str.substring(i4, i5 + 1));
                stringBuffer.append('@');
                stringBuffer.append(Typography.greater);
                i2++;
                i3 = i5;
            }
            stringBuffer.append(str.substring(i3 + 1));
        } else {
            IL1Iii iL1IiiLlLI1 = LlLI1(i);
            int i6 = iL1IiiLlLI1.f23308IL1Iii;
            int i7 = iL1IiiLlLI1.f23307I1I;
            int i8 = iL1IiiLlLI1.f2264IL;
            while (true) {
                int[] iArr2 = this.f2262lLi1LL;
                if (i2 >= iArr2.length) {
                    break;
                }
                int i9 = iArr2[i2];
                int i10 = this.f2261iILLL1[i2];
                if (i7 < i3 || i8 > i9) {
                    stringBuffer.append(str.substring(i3 + 1, i9));
                } else {
                    stringBuffer.append(str.substring(i3 + 1, i7));
                    stringBuffer.append(Typography.less);
                    stringBuffer.append('#');
                    int i11 = i8 + 1;
                    stringBuffer.append(str.substring(i7, i11));
                    stringBuffer.append('#');
                    stringBuffer.append(Typography.greater);
                    stringBuffer.append(str.substring(i11, i9));
                }
                stringBuffer.append(Typography.less);
                stringBuffer.append('@');
                stringBuffer.append(str.substring(i9, i10 + 1));
                stringBuffer.append('@');
                stringBuffer.append(Typography.greater);
                i2++;
                i3 = i10;
            }
            if (i7 >= i3) {
                stringBuffer.append(str.substring(i3 + 1, i7));
                stringBuffer.append(Typography.less);
                stringBuffer.append('#');
                if (i6 == 62) {
                    stringBuffer.append("EOF#>");
                } else {
                    int i12 = i8 + 1;
                    stringBuffer.append(str.substring(i7, i12));
                    stringBuffer.append('#');
                    stringBuffer.append(Typography.greater);
                    stringBuffer.append(str.substring(i12));
                }
            } else {
                stringBuffer.append(str.substring(i3 + 1));
            }
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public int m2710il(int i) {
        int i2 = this.f23305ILil;
        return i < i2 ? i + 1 : i2;
    }

    public ILil(int i, L111 l111, int[] iArr, int[] iArr2, int[] iArr3, int i2, int i3, int i4) {
        IL1Iii[] iL1IiiArr = new IL1Iii[i];
        this.f23302I1I = iL1IiiArr;
        iL1IiiArr[0] = new IL1Iii();
        IL1Iii iL1Iii = this.f23302I1I[0];
        iL1Iii.f23308IL1Iii = i2;
        iL1Iii.f23309ILil = p046LIIi.ILil.f22451IL1Iii;
        iL1Iii.f23307I1I = i3;
        iL1Iii.f2264IL = i3;
        iL1Iii.f23310Ilil = 0;
        this.f2262lLi1LL = iArr;
        this.f2261iILLL1 = iArr2;
        this.f2259IiL = iArr3;
        this.f23304ILL = false;
        l111.L1iI1(i3, i4);
        this.f23306Ilil = l111;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public void m2702ILl(int i) {
        this.f2258IL = ILL(i);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int m2703IL(int i) {
        return LlLI1(i).f2264IL;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public int m2704IiL(int i) {
        return LlLI1(i).f23310Ilil;
    }

    public int Lil(int i) {
        return LlLI1(i).f23307I1I;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public char[] m2706L11I(int i) {
        return LlLI1(i).f23309ILil;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int m2707iILLL1(int i) {
        return LlLI1(i).f23308IL1Iii;
    }
}
