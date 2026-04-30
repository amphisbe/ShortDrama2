package p259llii;

import L1IIlli.IL;
import com.google.android.material.internal.ViewUtils;
import iiiL.AbstractC3382ili;
import iiiL.C3378lIII;
import iiiL.C3385LLlI1;
import iiiL.ILI;
import iiiL.IillIi;
import iiiL.iIlL1;
import iiiL.iLiLI;
import org.apache.commons.io.FilenameUtils;
import org.greenrobot.eclipse.jdt.core.I11L;
import org.greenrobot.eclipse.jdt.core.InterfaceC3730lIII;
import org.greenrobot.eclipse.jdt.core.JavaModelException;
import org.greenrobot.eclipse.jdt.core.L11;
import org.greenrobot.eclipse.jdt.core.iILLL1;
import org.greenrobot.eclipse.jdt.core.iIlLiL;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.Annotation;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.C3733ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.C3735il;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.I1I;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.L111;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.L11I;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.llliI;
import org.greenrobot.eclipse.jdt.internal.compiler.env.iILLl;
import org.greenrobot.eclipse.jdt.internal.compiler.env.l;
import org.greenrobot.eclipse.jdt.internal.compiler.env.l1IIi1;
import org.greenrobot.eclipse.jdt.internal.compiler.env.lIlii;
import org.greenrobot.eclipse.jdt.internal.core.C3748LLlI1;
import org.greenrobot.eclipse.jdt.internal.core.Ll1;
import p185lil.C3706ILl;
import p185lil.IIi;
import p185lil.IL11L;
import p185lil.LIll;
import p185lil.iILiiLl;
import p185lil.lLi1LL;
import p234LI.LlLI1;

/* JADX INFO: renamed from: 丨llii丨.丨丨, reason: contains not printable characters */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class C1145 extends llI {

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public int f33934Ilil;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public lIlii f20278IiL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public char[] f20279L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public iILLL1 f20280iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public L11I f20281lLi1LL;

    /* JADX INFO: renamed from: 丨llii丨.丨丨$IL1Iii */
    public static class IL1Iii extends RuntimeException {
        private static final long serialVersionUID = 1;
    }

    public C1145(int i, LlLI1 llLI1) {
        super(llLI1, FilenameUtils.EXTENSION_SEPARATOR);
        this.f33934Ilil = i;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static L11I m16923ILl(l lVar, LlLI1 llLI1, IL il2) {
        try {
            return new C1145(0, llLI1).iIi1(lVar, il2);
        } catch (JavaModelException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static L11I m16924lIiI(iILLl[] iilllArr, int i, LlLI1 llLI1, IL il2) {
        try {
            return new C1145(i, llLI1).iIlLiL(iilllArr, il2);
        } catch (JavaModelException unused) {
            return null;
        }
    }

    public final char[] I11L() {
        if (this.f20279L11I == null) {
            this.f20279L11I = this.f20278IiL.Lil();
        }
        return this.f20279L11I;
    }

    public final LIll Lil(C3385LLlI1 c3385LLlI1, IL il2) {
        C3706ILl c3706ILl = new C3706ILl(0);
        LIll lIll = new LIll(c3706ILl, 0);
        int iLLL = c3385LLlI1.LLL();
        int iMo10349ILLIi = c3385LLlI1.mo10349ILLIi();
        lIll.f31993LIIiL = iLLL;
        lIll.f32219ilIlIiI = iLLL;
        lIll.f31997liliiL1 = iMo10349ILLIi;
        lIll.f32218ILiL = iMo10349ILLIi;
        lIll.f17849I1l = c3385LLlI1.getModifiers();
        I11L[] i11lArrI1IILIIL = c3385LLlI1.I1IILIIL();
        int length = i11lArrI1IILIIL.length;
        if (length <= 0) {
            return lIll;
        }
        L111[] l111Arr = new L111[length];
        for (int i = 0; i < length; i++) {
            IL11L il11lM16926llL1ii = m16926llL1ii((iiiL.IL11L) i11lArrI1IILIIL[i], il2);
            if ((il11lM16926llL1ii.f18149lILiL & 512) != 0) {
                iILiiLl iiliill = new iILiiLl(il11lM16926llL1ii);
                iiliill.f17814I1l = il11lM16926llL1ii.f17829I1l;
                il11lM16926llL1ii.f17829I1l = null;
                il11lM16926llL1ii.f17834iI1II = null;
                il11lM16926llL1ii.f31981lili = iiliill;
                l111Arr[i] = iiliill;
            } else {
                l111Arr[i] = il11lM16926llL1ii;
            }
        }
        c3706ILl.f31998I1LI11 = l111Arr;
        return lIll;
    }

    public final iILiiLl LlLI1(I11L i11l, C3733ILl c3733ILl, IL il2) {
        IL11L il11lM16926llL1ii = m16926llL1ii((iiiL.IL11L) i11l, il2);
        iILiiLl iiliill = new iILiiLl(il11lM16926llL1ii);
        iiliill.f17814I1l = il11lM16926llL1ii.f17829I1l;
        il11lM16926llL1ii.f17829I1l = null;
        il11lM16926llL1ii.f17834iI1II = null;
        il11lM16926llL1ii.f31981lili = iiliill;
        if (c3733ILl != null) {
            il11lM16926llL1ii.f31968I1LI11 &= -16385;
            iiliill.f31965l11IL = c3733ILl;
            iiliill.f17814I1l = null;
        }
        return iiliill;
    }

    public final L11I iIi1(l lVar, IL il2) {
        this.f20281lLi1LL = new L11I(this.f33915ILil, il2, 0);
        this.f20278IiL = (lIlii) ((org.greenrobot.eclipse.jdt.internal.core.I11L) lVar).li().m14463lIiI();
        return new iILLL1(this.f33915ILil, true).m16875Il1(this.f20278IiL, il2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final L11I iIlLiL(iILLl[] iilllArr, IL il2) throws JavaModelException {
        C1145 c1145;
        L11I l11i = new L11I(this.f33915ILil, il2, 0);
        this.f20281lLi1LL = l11i;
        if (iilllArr.length == 0) {
            return l11i;
        }
        C3748LLlI1 c3748LLlI1 = (C3748LLlI1) iilllArr[0];
        org.greenrobot.eclipse.jdt.core.LlLI1 llLI1M14463lIiI = c3748LLlI1.m152031iIl().m14463lIiI();
        lIlii lilii = (lIlii) llLI1M14463lIiI;
        this.f20278IiL = lilii;
        Ll1 ll1 = (Ll1) ((org.greenrobot.eclipse.jdt.internal.core.LlLI1) lilii).m15092IIiI();
        if (this.f33913I1I && (ll1.f32707LLL >= Ll1.f18740I1L11L || (ll1.f18741iI1iI && (this.f33934Ilil & 32) != 0))) {
            return (this.f33934Ilil & 32) == 0 ? new iILLL1(this.f33915ILil, true).m16875Il1(this.f20278IiL, il2) : new iILLL1(this.f33915ILil, true).m16788l1Ii(this.f20278IiL, il2);
        }
        int iLiil1L1l = c3748LLlI1.Liil1L1l();
        int iLiL1 = c3748LLlI1.LiL1();
        String[] strArr = ((org.greenrobot.eclipse.jdt.internal.core.l) llLI1M14463lIiI.getParent()).f32770iIilII1;
        if (strArr.length > 0) {
            c1145 = this;
            this.f20281lLi1LL.f32300I1LI11 = c1145.ILil(strArr, iLiil1L1l, iLiL1, false, 0);
        } else {
            c1145 = this;
        }
        iIlLiL[] iillilArrMo14475li11 = c3748LLlI1.m152031iIl().m14463lIiI().mo14475li11();
        int length = iillilArrMo14475li11.length;
        c1145.f20281lLi1LL.f32312liliiL1 = new IIi[length];
        int i = 0;
        while (i < length) {
            C3378lIII c3378lIII = (C3378lIII) iillilArrMo14475li11[i];
            l1IIi1 l1iii1 = (l1IIi1) c3378lIII.m15092IIiI();
            String strLli = c3378lIII.Lli();
            c1145.f20281lLi1LL.f32312liliiL1[i] = c1145.ILil(p172ll1lLI.LlLI1.m13638LlIl(FilenameUtils.EXTENSION_SEPARATOR, strLli, 0, strLli.length()), l1iii1.LLL(), l1iii1.m14705ILLIi(), c3378lIII.m10486IiIi(), l1iii1.getModifiers());
            i++;
            c1145 = this;
        }
        try {
            int length2 = iilllArr.length;
            IL11L[] il11lArr = new IL11L[length2];
            for (int i2 = 0; i2 < length2; i2++) {
                il11lArr[i2] = m16926llL1ii((iiiL.IL11L) ((C3748LLlI1) iilllArr[i2]).m152031iIl(), il2);
            }
            L11I l11i2 = c1145.f20281lLi1LL;
            l11i2.f32302LIIiL = il11lArr;
            return l11i2;
        } catch (IL1Iii unused) {
            return new iILLL1(c1145.f33915ILil, true).m16788l1Ii(c1145.f20278IiL, il2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v2, types: [org.greenrobot.eclipse.jdt.internal.compiler.ast.llliI] */
    /* JADX WARN: Type inference failed for: r7v3, types: [org.greenrobot.eclipse.jdt.internal.compiler.ast.llliI] */
    /* JADX WARN: Type inference failed for: r7v4, types: [l丨丨il.I丨L] */
    /* JADX WARN: Type inference failed for: r7v5, types: [org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final ILil m16925lIlii(iLiLI ilili, AbstractC3382ili abstractC3382ili, IL il2) {
        org.greenrobot.eclipse.jdt.internal.compiler.ast.iILLl[] iilllArr;
        ?? lllii;
        ?? r7;
        int i;
        I11L[] i11lArrI1IILIIL;
        int length;
        int length2;
        int iLiil1L1l = abstractC3382ili.Liil1L1l();
        int iLiL1 = abstractC3382ili.LiL1();
        char[][] cArrM104991iIl = abstractC3382ili.m104991iIl();
        if (cArrM104991iIl == null || (length2 = cArrM104991iIl.length) <= 0) {
            iilllArr = null;
        } else {
            char[][][] cArrILI1Ll = abstractC3382ili.ILI1Ll();
            iilllArr = new org.greenrobot.eclipse.jdt.internal.compiler.ast.iILLl[length2];
            for (int i2 = 0; i2 < length2; i2++) {
                iilllArr[i2] = I1I(cArrM104991iIl[i2], cArrILI1Ll[i2], iLiil1L1l, iLiL1);
            }
        }
        int modifiers = abstractC3382ili.getModifiers();
        if (abstractC3382ili.mo2614I()) {
            C3735il c3735il = new C3735il(il2);
            c3735il.f18149lILiL &= -129;
            c3735il.f18296ILlLl = iilllArr;
            r7 = c3735il;
        } else {
            if (abstractC3382ili.LII()) {
                lllii = new p185lil.IL(il2);
                IillIi iillIi = (IillIi) abstractC3382ili;
                boolean z = (iillIi.f30280i1 == -1 && iillIi.f15651ili11 == -1) ? false : true;
                if ((this.f33934Ilil & 16) != 0 && z) {
                    char[] cArrII = p046LIIi.ILil.iI(I11L(), iillIi.f30280i1, iillIi.f15651ili11 + 1);
                    if (cArrII != null) {
                        ILL illLlliI = llliI(cArrII);
                        if (illLlliI != null) {
                            lllii.f17855II = illLlliI;
                        }
                    } else {
                        z = false;
                    }
                }
                if (z) {
                    modifiers |= 131072;
                }
            } else {
                lllii = new llliI(il2);
            }
            lllii.f18287lilIL = Ilil(abstractC3382ili.mo10379iI1LI(), iLiil1L1l, iLiL1);
            lllii.f18288ILlLl = iilllArr;
            r7 = lllii;
        }
        r7.f32233liliiL1 = ilili.IL1Iii().toCharArray();
        boolean z2 = (modifiers & 128) != 0;
        r7.f32230ii1IlLLL = modifiers & (-129);
        r7.f32219ilIlIiI = iLiil1L1l;
        r7.f32218ILiL = iLiL1;
        r7.f32226LIIiL = abstractC3382ili.LLL();
        r7.f32229LlIILI = abstractC3382ili.mo10349ILLIi();
        if (this.f33913I1I) {
            r7.f18150I1l = m16927lL(ilili);
        }
        String[] parameterTypes = ilili.getParameterTypes();
        char[][] cArrIIi1 = abstractC3382ili.iIi1();
        int length3 = parameterTypes == null ? 0 : parameterTypes.length;
        if (length3 > 0) {
            InterfaceC3730lIII[] interfaceC3730lIIIArrM10470IliLL1i = ilili.m10470IliLL1i();
            i = 32;
            long j = (((long) iLiil1L1l) << 32) + ((long) iLiL1);
            r7.f32227LIL = new I1I[length3];
            for (int i3 = 0; i3 < length3; i3++) {
                TypeReference typeReferenceM16895IL = m16895IL(parameterTypes[i3], iLiil1L1l, iLiL1);
                if (z2 && i3 == length3 - 1) {
                    typeReferenceM16895IL.f18149lILiL |= 16384;
                }
                r7.f32227LIL[i3] = new I1I(cArrIIi1[i3], j, typeReferenceM16895IL, 0);
                if (this.f33913I1I) {
                    r7.f32227LIL[i3].f31994LIL = m16927lL(interfaceC3730lIIIArrM10470IliLL1i[i3]);
                }
            }
        } else {
            i = 32;
        }
        char[][] cArrM10498L111 = abstractC3382ili.m10498L111();
        int length4 = cArrM10498L111 == null ? 0 : cArrM10498L111.length;
        if (length4 > 0) {
            r7.f18153i1i = new TypeReference[length4];
            for (int i4 = 0; i4 < length4; i4++) {
                r7.f18153i1i[i4] = Ilil(cArrM10498L111[i4], iLiil1L1l, iLiL1);
            }
        }
        if ((this.f33934Ilil & i) == 0 || (length = (i11lArrI1IILIIL = abstractC3382ili.I1IILIIL()).length) == 0) {
            return r7;
        }
        L111[] l111Arr = new L111[length];
        for (int i5 = 0; i5 < length; i5++) {
            IL11L il11lM16926llL1ii = m16926llL1ii((iiiL.IL11L) i11lArrI1IILIIL[i5], il2);
            if ((il11lM16926llL1ii.f18149lILiL & 512) != 0) {
                iILiiLl iiliill = new iILiiLl(il11lM16926llL1ii);
                iiliill.f17814I1l = il11lM16926llL1ii.f17829I1l;
                il11lM16926llL1ii.f17829I1l = null;
                il11lM16926llL1ii.f17834iI1II = null;
                il11lM16926llL1ii.f31981lili = iiliill;
                l111Arr[i5] = iiliill;
            } else {
                l111Arr[i5] = il11lM16926llL1ii;
            }
        }
        r7.f18152Ill = l111Arr;
        return r7;
    }

    public final ILL llliI(char[] cArr) {
        if (this.f20280iILLL1 == null) {
            this.f20280iILLL1 = new iILLL1(this.f33915ILil, true);
        }
        return this.f20280iILLL1.m16795ll1iI(cArr, 0, cArr.length, this.f20281lLi1LL);
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final IL11L m16926llL1ii(iiiL.IL11L il11l, IL il2) {
        C3385LLlI1[] c3385LLlI1ArrLII;
        int length;
        int length2;
        int i;
        int i2;
        C3748LLlI1 c3748LLlI1 = (C3748LLlI1) il11l.m15092IIiI();
        if (c3748LLlI1.iIlL1()) {
            throw new IL1Iii();
        }
        IL11L il11l2 = new IL11L(il2);
        if (c3748LLlI1.LI11() != null) {
            il11l2.f18149lILiL |= 1024;
        } else if (il11l.Ilil()) {
            il11l2.f31977ii1IlLLL = p046LIIi.ILil.f22451IL1Iii;
            il11l2.f18149lILiL |= ViewUtils.EDGE_TO_EDGE_FLAGS;
        } else if (il11l.m10340lLi1LL()) {
            il11l2.f18149lILiL |= 256;
        }
        if ((il11l2.f18149lILiL & 512) == 0) {
            il11l2.f31977ii1IlLLL = c3748LLlI1.getName();
        }
        il11l2.f31977ii1IlLLL = c3748LLlI1.getName();
        int iLiil1L1l = c3748LLlI1.Liil1L1l();
        il11l2.f32219ilIlIiI = iLiil1L1l;
        int iLiL1 = c3748LLlI1.LiL1();
        il11l2.f32218ILiL = iLiL1;
        il11l2.f31968I1LI11 = c3748LLlI1.getModifiers();
        il11l2.f17830ILi = c3748LLlI1.LLL();
        int iMo10349ILLIi = c3748LLlI1.mo10349ILLIi();
        il11l2.f17835lilIL = iMo10349ILLIi;
        il11l2.f17839II = iMo10349ILLIi;
        if (this.f33913I1I) {
            il11l2.f31975LlIILI = m16927lL(il11l);
        }
        char[][] cArrM15201iil1 = c3748LLlI1.m15201iil1();
        if (cArrM15201iil1.length > 0) {
            int length3 = cArrM15201iil1.length;
            char[][][] cArrM15205IillIi = c3748LLlI1.m15205IillIi();
            il11l2.f31978iii = new org.greenrobot.eclipse.jdt.internal.compiler.ast.iILLl[length3];
            for (int i3 = 0; i3 < length3; i3++) {
                il11l2.f31978iii[i3] = I1I(cArrM15201iil1[i3], cArrM15205IillIi[i3], iLiil1L1l, iLiL1);
            }
        }
        if (c3748LLlI1.I11li1() != null) {
            TypeReference typeReferenceM16900lLi1LL = m16900lLi1LL(c3748LLlI1.I11li1(), iLiil1L1l, iLiL1, true);
            il11l2.f17829I1l = typeReferenceM16900lLi1LL;
            typeReferenceM16900lLi1LL.f18149lILiL |= 16;
        }
        char[][] cArrM15202l = c3748LLlI1.m15202l();
        int length4 = cArrM15202l == null ? 0 : cArrM15202l.length;
        if (length4 > 0) {
            il11l2.f17834iI1II = new TypeReference[length4];
            for (int i4 = 0; i4 < length4; i4++) {
                il11l2.f17834iI1II[i4] = m16900lLi1LL(cArrM15202l[i4], iLiil1L1l, iLiL1, true);
                il11l2.f17834iI1II[i4].f18149lILiL |= 16;
            }
        }
        if ((this.f33934Ilil & 8) != 0) {
            iiiL.IL11L[] il11lArrLIlLi = c3748LLlI1.LIlLi();
            int length5 = il11lArrLIlLi.length;
            il11l2.f17831Ill = new IL11L[length5];
            for (int i5 = 0; i5 < length5; i5++) {
                il11l2.f17831Ill[i5] = m16926llL1ii(il11lArrLIlLi[i5], il2);
                il11l2.f17831Ill[i5].f31969Il1 = il11l2;
            }
        }
        iIlL1[] iill1ArrILI1Ll = null;
        if ((this.f33934Ilil & 32) != 0) {
            c3385LLlI1ArrLII = c3748LLlI1.LII();
            length = c3385LLlI1ArrLII.length;
        } else {
            c3385LLlI1ArrLII = null;
            length = 0;
        }
        if ((this.f33934Ilil & 1) != 0) {
            iill1ArrILI1Ll = c3748LLlI1.ILI1Ll();
            length2 = iill1ArrILI1Ll.length;
        } else {
            length2 = 0;
        }
        int i6 = length2 + length;
        if (i6 > 0) {
            il11l2.f31971LIL = new C3733ILl[i6];
            for (int i7 = 0; i7 < length; i7++) {
                il11l2.f31971LIL[i7] = Lil(c3385LLlI1ArrLII[i7], il2);
            }
            int i8 = 0;
            while (length < i6) {
                il11l2.f31971LIL[length] = I11li1(iill1ArrILI1Ll[i8], il11l2, il2);
                length++;
                i8++;
            }
        }
        int i9 = this.f33934Ilil;
        int i10 = (i9 & 2) != 0 ? 1 : 0;
        boolean z = (i9 & 4) != 0;
        if (i10 != 0 || z) {
            iLiLI[] ililiArrLi = c3748LLlI1.li();
            int length6 = ililiArrLi.length;
            int iLi1l = IL11L.Li1l(il11l2.f31968I1LI11);
            boolean z2 = iLi1l == 2 || iLi1l == 4;
            if (z2) {
                i = z ? length6 : 0;
                i2 = 0;
            } else {
                i2 = i10;
                i = 0;
                for (iLiLI ilili : ililiArrLi) {
                    if (ilili.m10472L()) {
                        if (i10 != 0) {
                            i++;
                            i2 = 0;
                        }
                    } else if (z) {
                        i++;
                    }
                }
            }
            ILil[] iLilArr = new ILil[i + i2];
            il11l2.f17833i1i = iLilArr;
            if (i2 != 0) {
                iLilArr[0] = il11l2.iIlL1(false, false);
            }
            boolean z3 = false;
            int i11 = 0;
            for (iLiLI ilili2 : ililiArrLi) {
                AbstractC3382ili abstractC3382ili = (AbstractC3382ili) ilili2.m15092IIiI();
                boolean zMo2614I = abstractC3382ili.mo2614I();
                if ((abstractC3382ili.getModifiers() & 1024) != 0) {
                    z3 = true;
                }
                if ((zMo2614I && i10 != 0) || (!zMo2614I && z)) {
                    ILil iLilM16925lIlii = m16925lIlii(ilili2, abstractC3382ili, il2);
                    if (z2 || iLilM16925lIlii.I1IILIIL()) {
                        iLilM16925lIlii.f32230ii1IlLLL |= 16777216;
                    }
                    il11l2.f17833i1i[i11 + i2] = iLilM16925lIlii;
                    i11++;
                }
            }
            if (z3) {
                il11l2.f18149lILiL |= 2048;
            }
        }
        return il11l2;
    }

    public final C3733ILl I11li1(iIlL1 iill1, IL11L il11l, IL il2) {
        boolean z;
        C3733ILl c3733ILl;
        char[] cArrM10491iI1LI;
        ILI ili2 = (ILI) iill1.m15092IIiI();
        C3733ILl c3733ILl2 = new C3733ILl();
        int iLiil1L1l = ili2.Liil1L1l();
        int iLiL1 = ili2.LiL1();
        c3733ILl2.f17851i1i = iill1.IL1Iii().toCharArray();
        c3733ILl2.f32219ilIlIiI = iLiil1L1l;
        c3733ILl2.f32218ILiL = iLiL1;
        c3733ILl2.f31993LIIiL = ili2.LLL();
        c3733ILl2.f31997liliiL1 = ili2.mo10349ILLIi();
        int modifiers = ili2.getModifiers();
        if ((modifiers & 16384) != 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            c3733ILl2.f17849I1l = modifiers & (-16385);
        } else {
            c3733ILl2.f17849I1l = modifiers;
            c3733ILl2.f17850Ill = Ilil(ili2.getTypeName(), iLiil1L1l, iLiL1);
        }
        if (this.f33913I1I) {
            c3733ILl2.f31994LIL = m16927lL(iill1);
        }
        if ((this.f33934Ilil & 16) != 0 && (cArrM10491iI1LI = ili2.m10491iI1LI()) != null) {
            if (this.f20280iILLL1 == null) {
                this.f20280iILLL1 = new iILLL1(this.f33915ILil, true);
            }
            this.f20280iILLL1.LIl(c3733ILl2, il11l, this.f20281lLi1LL, cArrM10491iI1LI);
        }
        if ((this.f33934Ilil & 32) != 0) {
            I11L[] i11lArrI1IILIIL = ili2.I1IILIIL();
            int length = i11lArrI1IILIIL.length;
            C3733ILl c3733ILl3 = null;
            if (length == 1) {
                I11L i11l = i11lArrI1IILIIL[0];
                if (z) {
                    c3733ILl3 = c3733ILl2;
                }
                c3733ILl2.f31996ii1IlLLL = LlLI1(i11l, c3733ILl3, il2);
                return c3733ILl2;
            }
            if (length > 1) {
                lLi1LL lli1ll = new lLi1LL();
                c3733ILl2.f31996ii1IlLLL = lli1ll;
                ILL[] illArr = new ILL[length];
                lli1ll.f17944I1l = illArr;
                for (int i = 0; i < length; i++) {
                    I11L i11l2 = i11lArrI1IILIIL[i];
                    if (z) {
                        c3733ILl = c3733ILl2;
                    } else {
                        c3733ILl = null;
                    }
                    illArr[i] = LlLI1(i11l2, c3733ILl, il2);
                }
            }
        }
        return c3733ILl2;
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public final Annotation[] m16927lL(org.greenrobot.eclipse.jdt.core.lLi1LL lli1ll) throws JavaModelException {
        iILLL1[] annotations = lli1ll.getAnnotations();
        int length = annotations.length;
        Annotation[] annotationArr = new Annotation[length];
        if (length > 0) {
            char[] cArrI11L = I11L();
            int i = 0;
            for (iILLL1 iilll1 : annotations) {
                L11 l11Mo10494IIi = iilll1.mo10494IIi();
                int offset = l11Mo10494IIi.getOffset();
                char[] cArrII = p046LIIi.ILil.iI(cArrI11L, offset, l11Mo10494IIi.getLength() + offset);
                if (cArrII != null) {
                    ILL illLlliI = llliI(cArrII);
                    if (illLlliI instanceof Annotation) {
                        annotationArr[i] = (Annotation) illLlliI;
                        i++;
                    }
                }
            }
            if (length != i) {
                Annotation[] annotationArr2 = new Annotation[i];
                System.arraycopy(annotationArr, 0, annotationArr2, 0, i);
                return annotationArr2;
            }
        }
        return annotationArr;
    }
}
