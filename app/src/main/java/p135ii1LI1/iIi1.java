package p135ii1LI1;

import L1IIlli.Ll1;
import L1IIlli.lIiI;
import java.util.ArrayList;
import kotlin.text.Typography;
import liLi.I1I;
import org.apache.commons.io.FilenameUtils;
import org.greenrobot.eclipse.jdt.core.ILLIi;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.TypeConstants;
import p046LIIi.IL1Iii;
import p046LIIi.ILil;
import p185lil.IIi;
import p185lil.IL11L;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class iIi1 implements lIiI, IiL {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public lIlii f16089ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public char[] f16090 = ILil.f22451IL1Iii;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public char[][] f16087L11 = new char[5][];

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public int f16088LlIl = 0;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public int f16086IIiI = 0;

    @Override // L1IIlli.lIiI
    public void I1I(char[][] cArr, int i, int i2) {
        int length = cArr.length;
        int i3 = 0;
        while (true) {
            int i4 = length - 1;
            if (i3 >= i4) {
                mo1620IiL(cArr[i4], 0);
                return;
            } else {
                mo1627lLi1LL(cArr[i3], 0);
                i3++;
            }
        }
    }

    @Override // L1IIlli.lIiI
    public void IL1Iii() {
    }

    @Override // L1IIlli.lIiI
    /* JADX INFO: renamed from: IL丨丨l */
    public void mo1618ILl(int i, int i2, int i3, int i4, char[][] cArr, boolean z, int i5) {
    }

    @Override // L1IIlli.lIiI
    public void Ilil(int i) {
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public final char[] m11003IIi(char[] cArr) {
        int length = cArr.length;
        int i = length - 1;
        int i2 = -1;
        int i3 = 0;
        int i4 = -1;
        while (true) {
            if (i < 0) {
                break;
            }
            char c = cArr[i];
            if (c != '.') {
                if (c == '<') {
                    i3--;
                    if (i3 == 0) {
                        i4 = i;
                    }
                } else if (c == '>') {
                    i3++;
                }
            } else if (i3 == 0) {
                i2 = i;
                break;
            }
            i--;
        }
        return i4 < 0 ? i2 < 0 ? cArr : ILil.iI(cArr, i2 + 1, length) : ILil.iI(cArr, i2 + 1, i4);
    }

    @Override // L1IIlli.lIiI
    /* JADX INFO: renamed from: Ll丨1 */
    public void mo1621Ll1(IL1Iii iL1Iii) {
    }

    @Override // L1IIlli.lIiI
    public void iIi1(char[][] cArr, int i, int i2) {
        for (char[] cArr2 : cArr) {
            mo1627lLi1LL(cArr2, 0);
        }
    }

    @Override // L1IIlli.lIiI
    public void iIlLiL(int[] iArr) {
    }

    @Override // L1IIlli.lIiI
    public /* synthetic */ void llliI(int i) {
        Ll1.IL1Iii(this, i);
    }

    @Override // L1IIlli.lIiI
    /* JADX INFO: renamed from: 丨il */
    public void mo1628il(char[][] cArr, int i, int i2) {
        int length = cArr.length;
        int i3 = 0;
        while (true) {
            int i4 = length - 1;
            if (i3 >= i4) {
                m11006LlLLL(cArr[i4], 0);
                return;
            } else {
                mo1627lLi1LL(cArr[i3], 0);
                i3++;
            }
        }
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public static char[] m11002L1l(IL11L il11l) {
        if (il11l.f31977ii1IlLLL == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        char[] cArr = null;
        int length = 0;
        for (IL11L il11l2 = il11l.f31969Il1; il11l2 != null && (cArr = il11l2.f31977ii1IlLLL) != null; il11l2 = il11l2.f31969Il1) {
            arrayList.add(0, cArr);
            length += cArr.length + 1;
        }
        if (cArr == null) {
            return null;
        }
        int size = arrayList.size();
        if (size == 1) {
            return cArr;
        }
        char[] cArr2 = new char[length];
        int i = 0;
        int i2 = 0;
        while (true) {
            int i3 = size - 1;
            if (i >= i3) {
                char[] cArr3 = (char[]) arrayList.get(i3);
                System.arraycopy(cArr3, 0, cArr2, i2, cArr3.length);
                return cArr2;
            }
            char[] cArr4 = (char[]) arrayList.get(i);
            System.arraycopy(cArr4, 0, cArr2, i2, cArr4.length);
            int length2 = i2 + cArr4.length;
            cArr2[length2] = FilenameUtils.EXTENSION_SEPARATOR;
            i++;
            i2 = length2 + 1;
        }
    }

    @Override // L1IIlli.lIiI
    public void I11li1(int i, ILL ill) {
        this.f16086IIiI--;
    }

    @Override // L1IIlli.lIiI
    public void ILL(lIiI.IL1Iii iL1Iii) {
        this.f16089ill.m10985Ll1(iL1Iii.f1038IL, iL1Iii.f22122Ilil);
        this.f16086IIiI++;
    }

    @Override // L1IIlli.lIiI
    public void ILil(char[] cArr, int i, int i2) {
        if (ILil.LL1IL(Typography.less, cArr) > 0) {
            cArr = ILLIi.m14444ill(ILLIi.m14455(ILLIi.m14448lIlii(cArr, false)).toCharArray());
        }
        this.f16089ill.m10986L11I(cArr, i);
        int iM1972iILLl = ILil.m1972iILLl(FilenameUtils.EXTENSION_SEPARATOR, cArr);
        if (iM1972iILLl != -1) {
            for (char[] cArr2 : ILil.m1962ili11(FilenameUtils.EXTENSION_SEPARATOR, ILil.iI(cArr, 0, iM1972iILLl))) {
                this.f16089ill.m10993lL(cArr2);
            }
        }
    }

    @Override // L1IIlli.lIiI
    /* JADX INFO: renamed from: I丨L */
    public void mo1619IL(int i, int i2) {
        this.f16086IIiI++;
    }

    @Override // L1IIlli.lIiI
    /* JADX INFO: renamed from: I丨iL */
    public void mo1620IiL(char[] cArr, int i) {
        this.f16089ill.llliI(cArr);
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final void m11004L111(lIiI.L11I l11i) {
        this.f16089ill.Ilil(l11i.f22137I1I, this.f16090, l11i.f1056IL, this.f16086IIiI > 0 ? IiL.f16073L111 : LL1IL(), l11i.f22139ILL);
        m11009lIII(l11i);
        m11007ill(l11i.f1056IL);
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public void m11005LIll() {
        int i = this.f16088LlIl;
        if (i > 0) {
            char[][] cArr = this.f16087L11;
            int i2 = i - 1;
            this.f16088LlIl = i2;
            cArr[i2] = null;
            return;
        }
        if (I1I.f17103ILLIi) {
            try {
                this.f16087L11[-1] = null;
            } catch (ArrayIndexOutOfBoundsException e) {
                e.printStackTrace();
            }
        }
    }

    public char[][] LL1IL() {
        int i = this.f16088LlIl;
        if (i == 0) {
            return null;
        }
        char[][] cArr = new char[i][];
        System.arraycopy(this.f16087L11, 0, cArr, 0, i);
        return cArr;
    }

    @Override // L1IIlli.lIiI
    public void Lil(lIiI.ILil iLil) {
        this.f16089ill.m10990llL1ii(iLil.f1049iILLL1, iLil.f1054il, iLil.f1053lLi1LL, iLil.f1047Ll1);
        char[][] cArr = iLil.f1054il;
        int length = cArr == null ? 0 : cArr.length;
        IL11L il11l = iLil.f22123I11li1;
        char[] cArr2 = il11l != null ? il11l.f31977ii1IlLLL : null;
        if (cArr2 == null || cArr2.length == 0) {
            this.f16086IIiI++;
        } else {
            this.f16089ill.LlLI1(cArr2, m11002L1l(il11l), iLil.f1049iILLL1, length, null, iLil.f1054il, iLil.f22126ILL, iLil.f1053lLi1LL, iLil.f22128Ilil, iLil.f22130LlLI1, iLil.f1052llL1ii, iLil.f1047Ll1, m11010iILLl(iLil.f1051lIlii));
            this.f16086IIiI++;
        }
    }

    @Override // L1IIlli.lIiI
    public void LlLI1(char[] cArr, int i) {
        this.f16089ill.m10988lIiI(cArr);
    }

    @Override // L1IIlli.lIiI
    /* JADX INFO: renamed from: L丨1丨1丨I */
    public void mo1622L11I(lIiI.I1I i1i) {
        char[] cArr;
        this.f16089ill.iIi1(i1i.f1036lLi1LL);
        lIiI.iILLL1[] iilll1Arr = i1i.f1034iILLL1;
        if (iilll1Arr != null) {
            for (lIiI.iILLL1 iilll1 : iilll1Arr) {
                if (iilll1 != null && (cArr = iilll1.f22144IL1Iii) != null && cArr != ILil.f22451IL1Iii) {
                    this.f16089ill.I11li1(cArr);
                }
            }
        }
        m11008l1IIi1(i1i.f1031IiL);
        m11008l1IIi1(i1i.f1037il);
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public void m11006LlLLL(char[] cArr, int i) {
        this.f16089ill.m10991lLi1LL(cArr);
    }

    @Override // L1IIlli.lIiI
    /* JADX INFO: renamed from: iI丨LLL1 */
    public void mo1623iILLL1(lIiI.ILil iLil) {
        char[][] cArr = iLil.f1054il;
        this.f16089ill.m10984IiL(iLil.f1049iILLL1, cArr == null ? 0 : cArr.length, null, cArr, iLil.f22126ILL, iLil.f22128Ilil, iLil.f22130LlLI1, iLil.f1052llL1ii, iLil.f1047Ll1, m11010iILLl(iLil.f1051lIlii));
        this.f16086IIiI++;
    }

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public void m11007ill(char[] cArr) {
        int i = this.f16088LlIl;
        char[][] cArr2 = this.f16087L11;
        if (i == cArr2.length) {
            char[][] cArr3 = new char[i * 2][];
            this.f16087L11 = cArr3;
            System.arraycopy(cArr2, 0, cArr3, 0, i);
        }
        char[][] cArr4 = this.f16087L11;
        int i2 = this.f16088LlIl;
        this.f16088LlIl = i2 + 1;
        cArr4[i2] = cArr;
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public final void m11008l1IIi1(lIiI.IL[] ilArr) {
        char[] cArr;
        if (ilArr == null) {
            return;
        }
        for (lIiI.IL il2 : ilArr) {
            if (il2 != null && (cArr = il2.f22133IL1Iii) != null && cArr != ILil.f22451IL1Iii) {
                this.f16089ill.iIlLiL(cArr);
                char[][] cArr2 = il2.f22134ILil;
                if (cArr2 != null && cArr2 != ILil.f22452ILil) {
                    for (char[] cArr3 : cArr2) {
                        if (cArr3 != null && cArr3 != ILil.f22451IL1Iii) {
                            this.f16089ill.I11li1(cArr3);
                        }
                    }
                }
            }
        }
    }

    @Override // L1IIlli.lIiI
    /* JADX INFO: renamed from: lIi丨I */
    public void mo1624lIiI(lIiI.L11I l11i) {
        int iLi1l = IL11L.Li1l(l11i.f22137I1I);
        if (iLi1l == 1) {
            m11012LLlI1(l11i);
            return;
        }
        if (iLi1l == 2) {
            llI(l11i);
        } else if (iLi1l == 3) {
            m11011(l11i);
        } else {
            if (iLi1l != 4) {
                return;
            }
            m11004L111(l11i);
        }
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public final void m11009lIII(lIiI.L11I l11i) {
        org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil[] iLilArr = l11i.f22142Lil.f17833i1i;
        int length = iLilArr == null ? 0 : iLilArr.length;
        for (int i = 0; i < length; i++) {
            org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil iLil = iLilArr[i];
            if (iLil.mo14544i11LL() && !iLil.mo14535iIl1il()) {
                return;
            }
        }
        lIlii lilii = this.f16089ill;
        char[] cArr = l11i.f1056IL;
        char[] cArr2 = this.f16090;
        if (cArr2 == null) {
            cArr2 = ILil.f22451IL1Iii;
        }
        lilii.m10992il(cArr, cArr2, l11i.f22137I1I, m11010iILLl(l11i.f1055ILl));
    }

    @Override // L1IIlli.lIiI
    /* JADX INFO: renamed from: lI丨lii */
    public void mo1625lIlii(int i) {
        this.f16086IIiI--;
    }

    public final void llI(lIiI.L11I l11i) {
        char[][] cArr;
        char[][] cArr2 = l11i.f1057IiL;
        if (cArr2 != null) {
            int length = cArr2.length;
            for (int i = 0; i < length; i++) {
                char[][] cArr3 = l11i.f1057IiL;
                cArr3[i] = m11003IIi(cArr3[i]);
            }
        }
        char[][] cArrLL1IL = this.f16086IIiI > 0 ? IiL.f16073L111 : LL1IL();
        lIiI.C1229il[] c1229ilArr = l11i.f1059L11I;
        if (c1229ilArr != null) {
            int length2 = c1229ilArr.length;
            cArr = new char[length2][];
            for (int i2 = 0; i2 < length2; i2++) {
                lIiI.C1229il c1229il = l11i.f1059L11I[i2];
                cArr[i2] = ILLIi.m14449llL1ii(c1229il.f1066IL, c1229il.f1067iILLL1);
            }
        } else {
            cArr = null;
        }
        this.f16089ill.Lil(l11i.f22137I1I, this.f16090, l11i.f1056IL, cArrLL1IL, l11i.f1057IiL, cArr, l11i.f22139ILL);
        m11009lIII(l11i);
        m11007ill(l11i.f1056IL);
    }

    @Override // L1IIlli.lIiI
    /* JADX INFO: renamed from: ll丨L1ii */
    public void mo1626llL1ii(int i, int i2, int i3) {
        this.f16086IIiI--;
    }

    @Override // L1IIlli.lIiI
    /* JADX INFO: renamed from: l丨Li1LL */
    public void mo1627lLi1LL(char[] cArr, int i) {
        this.f16089ill.m10993lL(cArr);
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public final int m11010iILLl(int i) {
        return this.f16086IIiI > 0 ? i | 4 : i;
    }

    @Override // L1IIlli.lIiI
    /* JADX INFO: renamed from: 丨l丨 */
    public void mo1630l(char[] cArr, int i, int i2) {
        this.f16089ill.m10989lIlii(cArr, i);
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public final void m11011(lIiI.L11I l11i) {
        char[][] cArr = l11i.f1057IiL;
        if (cArr != null) {
            int length = cArr.length;
            for (int i = 0; i < length; i++) {
                char[][] cArr2 = l11i.f1057IiL;
                cArr2[i] = m11003IIi(cArr2[i]);
            }
        }
        char[][] cArrLL1IL = this.f16086IIiI > 0 ? IiL.f16073L111 : LL1IL();
        char[] cArrLil = l11i.f1060iILLL1;
        if (cArrLil == null) {
            cArrLil = ILil.Lil(TypeConstants.f18563llI11I, FilenameUtils.EXTENSION_SEPARATOR);
        }
        this.f16089ill.ILL(l11i.f22137I1I, this.f16090, l11i.f1056IL, cArrLL1IL, cArrLil, l11i.f1057IiL, l11i.f22139ILL);
        m11009lIII(l11i);
        m11007ill(l11i.f1056IL);
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public final void m11012LLlI1(lIiI.L11I l11i) {
        char[][] cArr;
        char[] cArr2 = l11i.f1060iILLL1;
        if (cArr2 != null) {
            char[] cArrM11003IIi = m11003IIi(cArr2);
            l11i.f1060iILLL1 = cArrM11003IIi;
            this.f16089ill.m10986L11I(cArrM11003IIi, 0);
        }
        char[][] cArr3 = l11i.f1057IiL;
        if (cArr3 != null) {
            int length = cArr3.length;
            for (int i = 0; i < length; i++) {
                char[][] cArr4 = l11i.f1057IiL;
                cArr4[i] = m11003IIi(cArr4[i]);
            }
        }
        char[][] cArrLL1IL = this.f16086IIiI > 0 ? IiL.f16073L111 : LL1IL();
        lIiI.C1229il[] c1229ilArr = l11i.f1059L11I;
        if (c1229ilArr != null) {
            int length2 = c1229ilArr.length;
            cArr = new char[length2][];
            for (int i2 = 0; i2 < length2; i2++) {
                lIiI.C1229il c1229il = l11i.f1059L11I[i2];
                char[] cArr5 = c1229il.f1066IL;
                char[][] cArr6 = c1229il.f1067iILLL1;
                if (cArr6 == null) {
                    cArr6 = ILil.f22452ILil;
                }
                cArr[i2] = ILLIi.m14449llL1ii(cArr5, cArr6);
            }
        } else {
            cArr = null;
        }
        this.f16089ill.m10987iILLL1(l11i.f22137I1I, this.f16090, l11i.f1056IL, cArrLL1IL, l11i.f1060iILLL1, l11i.f1057IiL, cArr, l11i.f22139ILL);
        m11009lIII(l11i);
        m11007ill(l11i.f1056IL);
    }

    @Override // L1IIlli.lIiI
    /* JADX INFO: renamed from: 丨丨丨1丨 */
    public void mo16311(int i) {
        this.f16086IIiI--;
    }

    public iIi1(lIlii lilii) {
        this.f16089ill = lilii;
    }

    @Override // L1IIlli.lIiI
    public void I11L(int i) {
        m11005LIll();
    }

    @Override // L1IIlli.lIiI
    /* JADX INFO: renamed from: 丨lL */
    public void mo1629lL(IIi iIi) {
        this.f16090 = ILil.Lil(iIi.m14096I(), FilenameUtils.EXTENSION_SEPARATOR);
    }
}
