package org.greenrobot.eclipse.jdt.internal.compiler.ast;

import Il1iLLi.AbstractC1188ili;
import Il1iLLi.C1189lL;
import Il1iLLi.ILLIi;
import Il1iLLi.L111;
import Il1iLLi.LL;
import Il1iLLi.Li1l;
import L1IIlli.IL;
import java.util.Arrays;
import java.util.Comparator;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;
import org.greenrobot.eclipse.jdt.internal.compiler.env.lIlii;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.C3742il;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.TypeConstants;
import org.greenrobot.eclipse.jdt.internal.compiler.problem.AbortCompilationUnit;
import org.greenrobot.eclipse.jdt.internal.compiler.problem.AbortMethod;
import org.greenrobot.eclipse.jdt.internal.compiler.problem.AbortType;
import p185lil.IIi;
import p185lil.IL11L;
import p185lil.L11;
import p185lil.L1iI1;
import p185lil.lLIL1;
import p18811.lIiI;
import p259llii.lLi1LL;

/* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.compiler.ast.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class L11I extends org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii implements p18811.Lil {

    /* JADX INFO: renamed from: iLl, reason: collision with root package name */
    public static final Comparator f32299iLl = new IL1Iii();

    /* JADX INFO: renamed from: I1LI11, reason: collision with root package name */
    public IIi f32300I1LI11;

    /* JADX INFO: renamed from: IL丨i, reason: contains not printable characters */
    public int f18234ILi;

    /* JADX INFO: renamed from: Il1, reason: collision with root package name */
    public LlLI1[] f32301Il1;

    /* JADX INFO: renamed from: I丨ll丨, reason: contains not printable characters */
    public IL f18235Ill;

    /* JADX INFO: renamed from: LIIiL, reason: collision with root package name */
    public IL11L[] f32302LIIiL;

    /* JADX INFO: renamed from: LIL, reason: collision with root package name */
    public C1189lL f32303LIL;

    /* JADX INFO: renamed from: LLl, reason: collision with root package name */
    public Annotation[] f32304LLl;

    /* JADX INFO: renamed from: Ll, reason: collision with root package name */
    public long[] f32305Ll;

    /* JADX INFO: renamed from: Ll11LL11, reason: collision with root package name */
    public L11 f32306Ll11LL11;

    /* JADX INFO: renamed from: LlIILI, reason: collision with root package name */
    public L1iI1 f32307LlIILI;

    /* JADX INFO: renamed from: ii1IlLLL, reason: collision with root package name */
    public int[][] f32308ii1IlLLL;

    /* JADX INFO: renamed from: i丨1i, reason: contains not printable characters */
    public p234LI.LlLI1 f18236i1i;

    /* JADX INFO: renamed from: l1LIiIl, reason: collision with root package name */
    public lLi1LL[] f32310l1LIiIl;

    /* JADX INFO: renamed from: lili, reason: collision with root package name */
    public int f32311lili;

    /* JADX INFO: renamed from: liliiL1, reason: collision with root package name */
    public IIi[] f32312liliiL1;

    /* JADX INFO: renamed from: li丨丨lIL丨, reason: contains not printable characters */
    public LlIII.ILil f18238lilIL;

    /* JADX INFO: renamed from: l丨Il丨iI, reason: contains not printable characters */
    public lLIL1[] f18239lIliI;

    /* JADX INFO: renamed from: 丨I1IlL, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.L11I[] f18240I1IlL;

    /* JADX INFO: renamed from: 丨IL丨lLl, reason: contains not printable characters */
    public boolean[] f18241ILlLl;

    /* JADX INFO: renamed from: 丨I丨I, reason: contains not printable characters */
    public lIiI[] f18242II;

    /* JADX INFO: renamed from: 丨Lii, reason: contains not printable characters */
    public boolean f18243Lii;

    /* JADX INFO: renamed from: 丨i1iIiI, reason: contains not printable characters */
    public int f18244i1iIiI;

    /* JADX INFO: renamed from: I1l丨, reason: contains not printable characters */
    public boolean f18233I1l = false;

    /* JADX INFO: renamed from: i丨I1丨II, reason: contains not printable characters */
    public boolean f18237iI1II = false;

    /* JADX INFO: renamed from: l11IL, reason: collision with root package name */
    public int f32309l11IL = 0;

    /* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.compiler.ast.L丨1丨1丨I$IL1Iii */
    public class IL1Iii implements Comparator {
        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            return ((lLIL1) obj).f32219ilIlIiI - ((lLIL1) obj2).f32219ilIlIiI;
        }
    }

    public void ILI1Ll(L1IIlli.IL1Iii iL1Iii, C1189lL c1189lL) {
        m14614l(iL1Iii, c1189lL, true);
    }

    @Override // p18811.Lil
    public void ILL(int i) {
    }

    public void LiL1() {
        this.f18243Lii = true;
        int i = this.f32309l11IL;
        for (int i2 = 0; i2 < i; i2++) {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.L11I l11i = this.f18240I1IlL[i2];
            if ((l11i.f419lilli.m14800I().f18149lILiL & Integer.MIN_VALUE) != 0) {
                l11i.mo761i1lil();
            }
        }
    }

    @Override // p18811.Lil
    public void iIi1() {
        this.f18233I1l = true;
    }

    @Override // p18811.Lil
    /* JADX INFO: renamed from: 丨l丨 */
    public L11I mo14075l() {
        return this;
    }

    public void I1() {
        IL11L il11l = new IL11L(this.f18235Ill);
        il11l.f31977ii1IlLLL = TypeConstants.f32527LiiLIiIL;
        il11l.f31968I1LI11 = 512;
        il11l.f17841i1iIiI = this.f32306Ll11LL11;
        this.f32302LIIiL[0] = il11l;
    }

    @Override // p18811.Lil
    public IL I11L() {
        return this.f18235Ill;
    }

    public boolean I1IILIIL() {
        return this.f18235Ill.f1016il;
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public void m14605I() {
        L111[] l111Arr = this.f32303LIL.f510il;
        if (l111Arr != null) {
            int length = l111Arr.length;
            for (int i = 0; i < length; i++) {
                C1189lL c1189lL = this.f32303LIL;
                IIi iIi = c1189lL.f510il[i].f388II;
                if (iIi != null && (iIi.f18149lILiL & 2) == 0) {
                    c1189lL.mo559IlL1ll1().m16095lii111(iIi);
                }
            }
        }
    }

    public void L1iI1() {
        int i = 0;
        if (this.f18233I1l) {
            IL11L[] il11lArr = this.f32302LIIiL;
            if (il11lArr != null) {
                int length = il11lArr.length;
                while (i < length) {
                    IL11L il11l = this.f32302LIIiL[i];
                    il11l.f31980l1LIiIl = true;
                    il11l.m14072ili(this.f32303LIL);
                    i++;
                }
                return;
            }
            return;
        }
        try {
            IL11L[] il11lArr2 = this.f32302LIIiL;
            if (il11lArr2 != null) {
                int length2 = il11lArr2.length;
                while (i < length2) {
                    this.f32302LIIiL[i].m14072ili(this.f32303LIL);
                    i++;
                }
            }
            L1iI1 l1iI1 = this.f32307LlIILI;
            if (l1iI1 != null) {
                l1iI1.lL();
            }
        } catch (AbortCompilationUnit unused) {
        }
    }

    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL LI11(C3742il c3742il) {
        lIlii lilii;
        Li1l li1l;
        L1iI1 l1iI1 = this.f32307LlIILI;
        if (l1iI1 != null && (li1l = l1iI1.f32024l11IL) != null) {
            return li1l;
        }
        IL il2 = this.f18235Ill;
        return (il2 == null || (lilii = il2.f22099Ilil) == null) ? c3742il.f32609liliiL1 : lilii.mo2803ili11(c3742il);
    }

    public void LL(org.greenrobot.eclipse.jdt.internal.compiler.lookup.L11I l11i) {
        int i = this.f32309l11IL;
        if (i == 0) {
            this.f18240I1IlL = new org.greenrobot.eclipse.jdt.internal.compiler.lookup.L11I[5];
        } else {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.L11I[] l11iArr = this.f18240I1IlL;
            if (i == l11iArr.length) {
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.L11I[] l11iArr2 = new org.greenrobot.eclipse.jdt.internal.compiler.lookup.L11I[i * 2];
                this.f18240I1IlL = l11iArr2;
                System.arraycopy(l11iArr, 0, l11iArr2, 0, i);
            }
        }
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.L11I[] l11iArr3 = this.f18240I1IlL;
        int i2 = this.f32309l11IL;
        this.f32309l11IL = i2 + 1;
        l11iArr3[i2] = l11i;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public StringBuffer LLL(int i, StringBuffer stringBuffer) {
        int i2 = 0;
        if (this.f32300I1LI11 != null) {
            org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii.m14511I1L11L(i, stringBuffer).append("package ");
            this.f32300I1LI11.m14098iILilI(0, stringBuffer, false).append(";\n");
        }
        if (this.f32312liliiL1 != null) {
            for (int i3 = 0; i3 < this.f32312liliiL1.length; i3++) {
                org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii.m14511I1L11L(i, stringBuffer).append("import ");
                IIi iIi = this.f32312liliiL1[i3];
                if (iIi.m14099iiIIi11()) {
                    stringBuffer.append("static ");
                }
                iIi.LLL(0, stringBuffer).append(";\n");
            }
        }
        L1iI1 l1iI1 = this.f32307LlIILI;
        if (l1iI1 != null) {
            l1iI1.LLL(i, stringBuffer).append(IOUtils.LINE_SEPARATOR_UNIX);
            return stringBuffer;
        }
        if (this.f32302LIIiL != null) {
            while (true) {
                IL11L[] il11lArr = this.f32302LIIiL;
                if (i2 >= il11lArr.length) {
                    break;
                }
                il11lArr[i2].LLL(i, stringBuffer).append(IOUtils.LINE_SEPARATOR_UNIX);
                i2++;
            }
        }
        return stringBuffer;
    }

    public int Liil1L1l(LlLI1 llLI1) {
        int i = this.f32311lili;
        if (i == 0) {
            this.f32301Il1 = new LlLI1[5];
        } else {
            LlLI1[] llLI1Arr = this.f32301Il1;
            if (i == llLI1Arr.length) {
                LlLI1[] llLI1Arr2 = new LlLI1[i * 2];
                this.f32301Il1 = llLI1Arr2;
                System.arraycopy(llLI1Arr, 0, llLI1Arr2, 0, i);
            }
        }
        LlLI1[] llLI1Arr3 = this.f32301Il1;
        int i2 = this.f32311lili;
        this.f32311lili = i2 + 1;
        llLI1Arr3[i2] = llLI1;
        return llLI1.f18198Lii.Ilil().f18404lLi1LL.m14061iLI(llLI1);
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public void m14606LlLiLL() {
        if (this.f18233I1l) {
            return;
        }
        try {
            IL11L[] il11lArr = this.f32302LIIiL;
            if (il11lArr != null) {
                int length = il11lArr.length;
                for (int i = 0; i < length; i++) {
                    this.f32302LIIiL[i].LIlLi(this.f32303LIL);
                }
            }
            L1iI1 l1iI1 = this.f32307LlIILI;
            if (l1iI1 != null) {
                l1iI1.m14109LlLiLL(this.f32303LIL);
            }
            LiL1();
        } catch (AbortCompilationUnit unused) {
            this.f18233I1l = true;
        }
    }

    /* JADX INFO: renamed from: iIl1il丨, reason: contains not printable characters */
    public boolean m14607iIl1il(p046LIIi.IL1Iii iL1Iii) {
        int iM15862l1iII;
        if (this.f18244i1iIiI == 0 || (iM15862l1iII = p234LI.LlLI1.m15862l1iII(iL1Iii.ILil())) == 0) {
            return false;
        }
        int iMo1982iILLL1 = iL1Iii.mo1982iILLL1();
        int iMo1980IL = iL1Iii.mo1980IL();
        int i = this.f18244i1iIiI;
        for (int i2 = 0; i2 < i; i2++) {
            long j = this.f32305Ll[i2];
            int i3 = (int) (j >>> 32);
            int i4 = (int) j;
            if (iMo1982iILLL1 >= i3 && iMo1980IL <= i4 && this.f18242II[i2].m15598IiL(iM15862l1iII)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public final void m14609iILilI(IL11L il11l) {
        IL11L[] il11lArr = il11l.f17831Ill;
        if (il11lArr != null) {
            int length = il11lArr.length;
            for (int i = 0; i < length; i++) {
                m14609iILilI(il11l.f17831Ill[i]);
            }
        }
        LL ll2 = il11l.f17837I1IlL;
        if (ll2 != null && ll2.mo14730Ll1()) {
            this.f18235Ill.f1010L11I = true;
        }
        LL ll3 = il11l.f17837I1IlL;
        if (ll3 != null) {
            ll3.m629LLIl11l();
        }
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public void m14610iiIIi11() {
        IL11L[] il11lArr = this.f32302LIIiL;
        if (il11lArr != null) {
            int length = il11lArr.length;
            for (int i = 0; i < length; i++) {
                m14609iILilI(this.f32302LIIiL[i]);
            }
            int i2 = this.f32309l11IL;
            for (int i3 = 0; i3 < i2; i3++) {
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.L11I l11i = this.f18240I1IlL[i3];
                l11i.m629LLIl11l();
                l11i.f32470l1i = null;
            }
        }
        int i4 = this.f32311lili;
        if (i4 > 0) {
            for (int i5 = 0; i5 < i4; i5++) {
                this.f32301Il1[i5].mo14562iL11ll();
            }
        }
        IL il2 = this.f18235Ill;
        il2.f1009Ll1 = null;
        for (L1IIlli.ILil iLil : il2.m1562IL()) {
            iLil.f991Lii = null;
            iLil.f987iI1II = null;
            iLil.f22083LIL = null;
            iLil.f988lIliI = null;
            iLil.f984ILi = null;
        }
        this.f32304LLl = null;
        C1189lL c1189lL = this.f32303LIL;
        if (c1189lL != null) {
            c1189lL.l1L();
        }
    }

    public final boolean ill1LI1l(p18811.Lil lil) {
        boolean z = lil instanceof iIlLiL;
        if (z && lil != ((iIlLiL) lil).lILi1lLl()) {
            return true;
        }
        AbstractC1188ili abstractC1188ili = lil instanceof ILil ? ((ILil) lil).f32225I1LI11 : lil instanceof IL11L ? ((IL11L) lil).f31979l11IL : z ? ((iIlLiL) lil).f32333iLl : null;
        if (abstractC1188ili != null) {
            return ill1LI1l(abstractC1188ili.f21688ILil.mo875LIIlL());
        }
        return false;
    }

    /* JADX INFO: renamed from: i丨1I1I1l, reason: contains not printable characters */
    public void m14611i1I1I1l(lLIL1 llil1, boolean z) {
        LlIII.ILil iLil = this.f18238lilIL;
        if (iLil != null) {
            if (iLil.ILil(llil1.f32219ilIlIiI)) {
                return;
            } else {
                this.f18238lilIL.IL1Iii(llil1.f32219ilIlIiI);
            }
        } else if (z) {
            this.f18238lilIL = new LlIII.ILil(this.f18234ILi + 10);
            for (int i = 0; i < this.f18234ILi; i++) {
                this.f18238lilIL.IL1Iii(this.f18239lIliI[i].f32219ilIlIiI);
            }
            if (this.f18238lilIL.ILil(llil1.f32219ilIlIiI)) {
                return;
            } else {
                this.f18238lilIL.IL1Iii(llil1.f32219ilIlIiI);
            }
        }
        lLIL1[] llil1Arr = this.f18239lIliI;
        if (llil1Arr == null) {
            this.f18239lIliI = new lLIL1[10];
            this.f18234ILi = 0;
        } else {
            int length = llil1Arr.length;
            if (this.f18234ILi == length) {
                lLIL1[] llil1Arr2 = new lLIL1[length + 10];
                this.f18239lIliI = llil1Arr2;
                System.arraycopy(llil1Arr, 0, llil1Arr2, 0, length);
            }
        }
        lLIL1[] llil1Arr3 = this.f18239lIliI;
        int i2 = this.f18234ILi;
        this.f18234ILi = i2 + 1;
        llil1Arr3[i2] = llil1;
    }

    public char[] l1Lll() {
        IL il2 = this.f18235Ill;
        lIlii lilii = il2.f22099Ilil;
        if (lilii != null) {
            return lilii.I1();
        }
        char[] cArrM1566iILLL1 = il2.m1566iILLL1();
        int iM1972iILLl = p046LIIi.ILil.m1972iILLl(IOUtils.DIR_SEPARATOR_UNIX, cArrM1566iILLL1) + 1;
        if (iM1972iILLl == 0 || iM1972iILLl < p046LIIi.ILil.m1972iILLl('\\', cArrM1566iILLL1)) {
            iM1972iILLl = p046LIIi.ILil.m1972iILLl('\\', cArrM1566iILLL1) + 1;
        }
        int iM1972iILLl2 = p046LIIi.ILil.m1972iILLl(FilenameUtils.EXTENSION_SEPARATOR, cArrM1566iILLL1);
        if (iM1972iILLl2 == -1) {
            iM1972iILLl2 = cArrM1566iILLL1.length;
        }
        return p046LIIi.ILil.iI(cArrM1566iILLL1, iM1972iILLl, iM1972iILLl2);
    }

    @Override // p18811.Lil
    /* JADX INFO: renamed from: lIi丨I */
    public boolean mo14062lIiI() {
        return this.f18233I1l;
    }

    public char[] lL() {
        return this.f18235Ill.m1566iILLL1();
    }

    /* JADX INFO: renamed from: l丨, reason: contains not printable characters */
    public void m14614l(L1IIlli.IL1Iii iL1Iii, C1189lL c1189lL, boolean z) {
        L1iI1 l1iI1;
        Annotation[] annotationArr;
        if (z && this.f18233I1l) {
            return;
        }
        try {
            if (iL1Iii.III(this, this.f32303LIL)) {
                if (this.f32302LIIiL != null && m14617i11LL()) {
                    ILLIi iLLIi = this.f32302LIIiL[0].f31974Ll11LL11;
                    L11 l112 = this.f32306Ll11LL11;
                    if (l112 != null && iLLIi != null) {
                        l112.iI(iL1Iii, iLLIi);
                    }
                    IIi iIi = this.f32300I1LI11;
                    if (iIi != null && iLLIi != null && (annotationArr = iIi.f17854iI1II) != null) {
                        for (Annotation annotation : annotationArr) {
                            annotation.iI(iL1Iii, iLLIi);
                        }
                    }
                }
                IIi iIi2 = this.f32300I1LI11;
                if (iIi2 != null) {
                    iIi2.I1(iL1Iii, this.f32303LIL);
                }
                IIi[] iIiArr = this.f32312liliiL1;
                if (iIiArr != null) {
                    int length = iIiArr.length;
                    for (int i = 0; i < length; i++) {
                        this.f32312liliiL1[i].I1(iL1Iii, this.f32303LIL);
                    }
                }
                IL11L[] il11lArr = this.f32302LIIiL;
                if (il11lArr != null) {
                    int length2 = il11lArr.length;
                    for (int i2 = 0; i2 < length2; i2++) {
                        this.f32302LIIiL[i2].LIiiILi(iL1Iii, this.f32303LIL);
                    }
                }
                if (m14613lIIiIlL() && (l1iI1 = this.f32307LlIILI) != null) {
                    l1iI1.Liil1L1l(iL1Iii, this.f32303LIL);
                }
            }
            iL1Iii.m1417iLI(this, this.f32303LIL);
        } catch (AbortCompilationUnit unused) {
        }
    }

    @Override // p18811.Lil
    /* JADX INFO: renamed from: l丨Li1LL */
    public void mo14064lLi1LL(int i, p046LIIi.IL1Iii iL1Iii) {
        if (i == 8) {
            throw new AbortType(this.f18235Ill, iL1Iii);
        }
        if (i == 16) {
            throw new AbortMethod(this.f18235Ill, iL1Iii);
        }
        throw new AbortCompilationUnit(this.f18235Ill, iL1Iii);
    }

    /* JADX INFO: renamed from: 丨1, reason: contains not printable characters */
    public final void m146151() {
        lLi1LL[] lli1llArr = this.f32310l1LIiIl;
        if (lli1llArr == null && this.f18239lIliI == null) {
            return;
        }
        int i = this.f18234ILi;
        int i2 = 0;
        int length = lli1llArr == null ? 0 : lli1llArr.length;
        if (i == 0) {
            if (length != 0) {
                while (i2 < length) {
                    lLi1LL lli1ll = this.f32310l1LIiIl[i2];
                    if (lli1ll != null) {
                        this.f32303LIL.mo559IlL1ll1().m15919Ii(lli1ll.f33920IL1Iii, lli1ll.f33921ILil);
                    }
                    i2++;
                }
                return;
            }
            return;
        }
        if (length == 0) {
            lLIL1[] llil1Arr = this.f18239lIliI;
            if (llil1Arr.length != i) {
                lLIL1[] llil1Arr2 = new lLIL1[i];
                this.f18239lIliI = llil1Arr2;
                System.arraycopy(llil1Arr, 0, llil1Arr2, 0, i);
            }
            Arrays.sort(this.f18239lIliI, f32299iLl);
            while (i2 < i) {
                this.f32303LIL.mo559IlL1ll1().IlI(this.f18239lIliI[i2]);
                i2++;
            }
            return;
        }
        lLIL1[] llil1Arr3 = this.f18239lIliI;
        if (llil1Arr3.length != i) {
            lLIL1[] llil1Arr4 = new lLIL1[i];
            this.f18239lIliI = llil1Arr4;
            System.arraycopy(llil1Arr3, 0, llil1Arr4, 0, i);
        }
        Arrays.sort(this.f18239lIliI, f32299iLl);
        int i3 = 1;
        int i4 = -1;
        int i5 = 0;
        loop2: while (i2 < i) {
            lLIL1 llil1 = this.f18239lIliI[i2];
            int i6 = llil1.f17940iI1II;
            if (i4 != i6) {
                i3 = 1;
                i4 = i6;
            } else {
                i3++;
            }
            if (i5 >= length) {
                break;
            }
            while (i5 < length) {
                lLi1LL[] lli1llArr2 = this.f32310l1LIiIl;
                lLi1LL lli1ll2 = lli1llArr2[i5];
                if (lli1ll2 != null) {
                    int i7 = lli1ll2.f33919I1I;
                    if (i6 < i7) {
                        this.f32303LIL.mo559IlL1ll1().IlI(llil1);
                    } else if (i6 != i7) {
                        this.f32303LIL.mo559IlL1ll1().m15919Ii(lli1ll2.f33920IL1Iii, lli1ll2.f33921ILil);
                    } else if (lli1ll2.f20263IL != i3) {
                        int i8 = i5 + 1;
                        while (true) {
                            if (i8 >= length) {
                                this.f32303LIL.mo559IlL1ll1().IlI(llil1);
                                break;
                            }
                            lLi1LL[] lli1llArr3 = this.f32310l1LIiIl;
                            lLi1LL lli1ll3 = lli1llArr3[i8];
                            if (lli1ll3 != null) {
                                if (i6 != lli1ll3.f33919I1I) {
                                    this.f32303LIL.mo559IlL1ll1().IlI(llil1);
                                    break;
                                } else if (lli1ll3.f20263IL == i3) {
                                    lli1llArr3[i8] = null;
                                    break;
                                }
                            }
                            i8++;
                        }
                    } else {
                        lli1llArr2[i5] = null;
                        i5++;
                    }
                    i2++;
                }
                i5++;
            }
            break loop2;
        }
        while (i2 < i) {
            this.f32303LIL.mo559IlL1ll1().IlI(this.f18239lIliI[i2]);
            i2++;
        }
        if (i5 < length) {
            while (i5 < length) {
                lLi1LL lli1ll4 = this.f32310l1LIiIl[i5];
                if (lli1ll4 != null) {
                    this.f32303LIL.mo559IlL1ll1().m15919Ii(lli1ll4.f33920IL1Iii, lli1ll4.f33921ILil);
                }
                i5++;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0052 A[EDGE_INSN: B:166:0x0052->B:30:0x0052 BREAK  A[LOOP:4: B:39:0x0072->B:111:0x019d], PHI: r1 r2 r10
  0x0052: PHI (r1v30 int) = (r1v7 int), (r1v7 int), (r1v7 int), (r1v7 int), (r1v15 int), (r1v7 int) binds: [B:29:0x0050, B:37:0x006a, B:166:0x0052, B:46:0x008e, B:168:0x0052, B:34:0x0065] A[DONT_GENERATE, DONT_INLINE]
  0x0052: PHI (r2v23 int) = (r2v4 int), (r2v4 int), (r2v4 int), (r2v4 int), (r2v13 int), (r2v4 int) binds: [B:29:0x0050, B:37:0x006a, B:166:0x0052, B:46:0x008e, B:168:0x0052, B:34:0x0065] A[DONT_GENERATE, DONT_INLINE]
  0x0052: PHI (r10v11 boolean) = (r10v2 boolean), (r10v2 boolean), (r10v2 boolean), (r10v2 boolean), (r10v5 boolean), (r10v2 boolean) binds: [B:29:0x0050, B:37:0x006a, B:166:0x0052, B:46:0x008e, B:168:0x0052, B:34:0x0065] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m14616i11i() {
        /*
            Method dump skipped, instruction units count: 570
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.compiler.ast.L11I.m14616i11i():void");
    }

    public L11I(p234LI.LlLI1 llLI1, IL il2, int i) {
        this.f18236i1i = llLI1;
        this.f18235Ill = il2;
        this.f32219ilIlIiI = 0;
        this.f32218ILiL = i - 1;
    }

    /* JADX INFO: renamed from: iI丨1LI, reason: contains not printable characters */
    public void m14608iI1LI(lIiI liii, Annotation annotation, int i, int i2, p18811.Lil lil) {
        if (!ill1LI1l(lil)) {
            lIiI[] liiiArr = this.f18242II;
            if (liiiArr == null) {
                this.f18242II = new lIiI[3];
                this.f32304LLl = new Annotation[3];
                this.f32305Ll = new long[3];
            } else {
                int length = liiiArr.length;
                int i3 = this.f18244i1iIiI;
                if (length == i3) {
                    lIiI[] liiiArr2 = new lIiI[i3 * 2];
                    this.f18242II = liiiArr2;
                    System.arraycopy(liiiArr, 0, liiiArr2, 0, i3);
                    Annotation[] annotationArr = this.f32304LLl;
                    int i4 = this.f18244i1iIiI;
                    Annotation[] annotationArr2 = new Annotation[i4 * 2];
                    this.f32304LLl = annotationArr2;
                    System.arraycopy(annotationArr, 0, annotationArr2, 0, i4);
                    long[] jArr = this.f32305Ll;
                    int i5 = this.f18244i1iIiI;
                    long[] jArr2 = new long[i5 * 2];
                    this.f32305Ll = jArr2;
                    System.arraycopy(jArr, 0, jArr2, 0, i5);
                }
            }
            long j = (((long) i) << 32) + ((long) i2);
            int i6 = this.f18244i1iIiI;
            for (int i7 = 0; i7 < i6; i7++) {
                if (this.f32304LLl[i7] == annotation && this.f32305Ll[i7] == j && this.f18242II[i7].m15597IL(liii)) {
                    return;
                }
            }
            lIiI[] liiiArr3 = this.f18242II;
            int i8 = this.f18244i1iIiI;
            liiiArr3[i8] = liii;
            this.f32304LLl[i8] = annotation;
            long[] jArr3 = this.f32305Ll;
            this.f18244i1iIiI = i8 + 1;
            jArr3[i8] = j;
        }
    }

    /* JADX INFO: renamed from: i丨ILiiLl, reason: contains not printable characters */
    public void m14612iILiiLl() {
        int i;
        p234LI.LlLI1 llLI1Mo559IlL1ll1;
        int iIL1Iii;
        ILLIi iLLIi;
        boolean zM14617i11LL = m14617i11LL();
        boolean zM14613lIIiIlL = m14613lIIiIlL();
        IL11L[] il11lArr = this.f32302LIIiL;
        if (il11lArr != null && zM14617i11LL) {
            IL11L il11l = il11lArr[0];
            if (il11l.f17841i1iIiI == null) {
                int i2 = il11l.f17830ILi;
                il11l.f17841i1iIiI = new L11(i2, i2);
            }
            il11l.IL1(this.f32303LIL);
            L11 l112 = this.f32306Ll11LL11;
            if (l112 != null && (iLLIi = il11l.f31974Ll11LL11) != null) {
                l112.m14103iILilI(iLLIi);
            }
            i = 1;
        } else {
            L1iI1 l1iI1 = this.f32307LlIILI;
            if (l1iI1 != null && zM14613lIIiIlL) {
                L11 l113 = this.f32306Ll11LL11;
                if (l113 != null) {
                    l113.m14103iILilI((ILLIi) l1iI1.f17868lilIL);
                } else if (l1iI1.f32024l11IL != null && (iIL1Iii = (llLI1Mo559IlL1ll1 = this.f32303LIL.mo559IlL1ll1()).IL1Iii(-1610612250)) != 256) {
                    L1iI1 l1iI12 = this.f32307LlIILI;
                    llLI1Mo559IlL1ll1.m15891ILiiIi(l1iI12.f17873Lii, l1iI12.f32025l1LIiIl, iIL1Iii);
                }
            } else {
                L11 l114 = this.f32306Ll11LL11;
                if (l114 != null) {
                    l114.m14104iiIIi11(this.f32303LIL);
                }
            }
            i = 0;
        }
        IIi iIi = this.f32300I1LI11;
        if (iIi != null && iIi.f17854iI1II != null && !zM14617i11LL) {
            this.f32303LIL.mo559IlL1ll1().m15959LLil1iI(this.f32300I1LI11.f17854iI1II[0]);
        }
        try {
            IL11L[] il11lArr2 = this.f32302LIIiL;
            if (il11lArr2 != null) {
                int length = il11lArr2.length;
                while (i < length) {
                    this.f32302LIIiL[i].IL1(this.f32303LIL);
                    i++;
                }
            }
            if (!this.f18235Ill.ILL()) {
                m14605I();
            }
            m146151();
        } catch (AbortCompilationUnit unused) {
            this.f18233I1l = true;
        }
    }

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public boolean m14613lIIiIlL() {
        return p046LIIi.ILil.I11li1(l1Lll(), TypeConstants.f32535LliLiLl);
    }

    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public boolean m14617i11LL() {
        return p046LIIi.ILil.I11li1(l1Lll(), TypeConstants.f32527LiiLIiIL);
    }
}
