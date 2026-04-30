package org.greenrobot.eclipse.jdt.internal.compiler.ast;

import Il1iLLi.I1L11L;
import Il1iLLi.IIiI;
import Il1iLLi.ILLIi;
import Il1iLLi.LL;
import Il1iLLi.iIl1il;
import Il1iLLi.lI11lLL;
import java.util.ArrayList;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.TypeConstants;
import org.greenrobot.eclipse.jdt.internal.compiler.problem.AbortMethod;
import p178lLIL.IiL;
import p185lil.C3714ili;
import p185lil.IL11L;
import p185lil.ILI;
import p185lil.L11;
import p185lil.iiIIi11;
import p259llii.iILLL1;

/* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.compiler.ast.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class C3735il extends ILil {

    /* JADX INFO: renamed from: li丨丨lIL丨, reason: contains not printable characters */
    public p185lil.LL1IL f18295lilIL;

    /* JADX INFO: renamed from: 丨IL丨lLl, reason: contains not printable characters */
    public iILLl[] f18296ILlLl;

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil
    public boolean LiL1() {
        return true;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil
    /* JADX INFO: renamed from: 丨i1丨1丨LL */
    public boolean mo14544i11LL() {
        return true;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil
    public void LII() {
        int i;
        LL llM922lL = this.f32225I1LI11.m922lL();
        if (!p046LIIi.ILil.I11li1(llM922lL.f32434iIL, this.f32233liliiL1)) {
            this.f32225I1LI11.mo559IlL1ll1().m16108ll1lLI(this);
        }
        I1L11L i1l11l = this.f32231l11IL;
        if (i1l11l != null && !i1l11l.I1IILIIL()) {
            llM922lL.f18424ILlLl |= 1152921504606846976L;
        }
        p185lil.LL1IL ll1il = this.f18295lilIL;
        if (ll1il != null) {
            if (llM922lL.f18423lilIL != 1 || (i = ll1il.f32044ii1IlLLL) == 3) {
                ll1il.mo14051iILiiLl(this.f32225I1LI11);
            } else {
                if (i == 2) {
                    this.f32225I1LI11.mo559IlL1ll1().li(this.f18295lilIL);
                }
                this.f18295lilIL = null;
            }
        }
        if ((this.f32230ii1IlLLL & 16777216) != 0) {
            this.f32225I1LI11.mo559IlL1ll1().LlIII(this);
        }
        super.LII();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil
    /* JADX INFO: renamed from: iIl1il丨 */
    public boolean mo14535iIl1il() {
        return (this.f18149lILiL & 128) != 0;
    }

    public final void iIlL1(IL il2, L1IIlli.ILil iLil) {
        iLil.l1Lll(this.f32231l11IL);
        int i = iLil.f22090liliiL1;
        int iL1iI1 = iLil.L1iI1(this.f32231l11IL);
        if (!this.f32231l11IL.I1() && !this.f32231l11IL.m510li11()) {
            IL11L il11l = il2.f18404lLi1LL;
            int i2 = iLil.f22090liliiL1;
            iLil.m1497ILLIi();
            IiL iiL = iLil.f22081ILiL;
            iiL.m13728IilL(this, iLil);
            AbstractC3741ILl abstractC3741ILl = this.f32231l11IL.f21552lili;
            int i3 = abstractC3741ILl.mo14778i1I1I1l() ? 2 : 0;
            int iIl = i3 + 1;
            if (abstractC3741ILl.m14865IillIi()) {
                this.f32225I1LI11.f373LLlI1 = abstractC3741ILl.mo763iLl();
                this.f32225I1LI11.Li1iLi(abstractC3741ILl.il() + 1 + i3, iiL);
                iIl = iIl + abstractC3741ILl.il() + abstractC3741ILl.LLI();
            } else {
                this.f32225I1LI11.Li1iLi(iIl, iiL);
            }
            I1I[] i1iArr = this.f32227LIL;
            if (i1iArr != null) {
                int length = i1iArr.length;
                for (int i4 = 0; i4 < length; i4++) {
                    IIiI iIiI = this.f32227LIL[i4].f18146I1IlL;
                    iiL.m13768iILLL1(iIiI);
                    iIiI.m529ill(0);
                    int i5 = iIiI.f473ILlLl.f18423lilIL;
                    iIl = (i5 == 7 || i5 == 8) ? iIl + 2 : iIl + 1;
                }
            }
            ILLIi iLLIi = il11l.f17840Lii;
            iLLIi.Li1iLi(iIl, iiL);
            p185lil.LL1IL ll1il = this.f18295lilIL;
            boolean z = ll1il == null || ll1il.f32044ii1IlLLL != 3;
            boolean z2 = this.f32225I1LI11.m872IiL().f32964ILL >= 3145728;
            if (z && z2) {
                m14671iil1(this.f32225I1LI11, iiL, abstractC3741ILl);
                int i6 = this.f32232l1LIiIl;
                if (i6 <= 0) {
                    i6 = this.f32219ilIlIiI;
                }
                iiL.m13849LlI1(0, i6);
            }
            p185lil.LL1IL ll1il2 = this.f18295lilIL;
            if (ll1il2 != null) {
                ll1il2.LI11(this.f32225I1LI11, iiL);
            }
            if (z) {
                if (!z2) {
                    m14671iil1(this.f32225I1LI11, iiL, abstractC3741ILl);
                }
                C3733ILl[] c3733ILlArr = il11l.f31971LIL;
                if (c3733ILlArr != null) {
                    int length2 = c3733ILlArr.length;
                    for (int i7 = 0; i7 < length2; i7++) {
                        C3733ILl c3733ILl = il11l.f31971LIL[i7];
                        if (!c3733ILl.li()) {
                            c3733ILl.LI11(iLLIi, iiL);
                        }
                    }
                }
            }
            L111[] l111Arr = this.f18152Ill;
            if (l111Arr != null) {
                int length3 = l111Arr.length;
                for (int i8 = 0; i8 < length3; i8++) {
                    this.f18152Ill[i8].LI11(this.f32225I1LI11, iiL);
                }
            }
            if (this.f18157Lii) {
                throw new AbortMethod(this.f32225I1LI11.Li().f18235Ill, null);
            }
            if ((this.f18149lILiL & 64) != 0) {
                iiL.mo13861ii1();
            }
            iiL.ill1LI1l(this.f32225I1LI11);
            int i9 = this.f18155lIliI;
            if (i9 <= 0) {
                i9 = this.f32219ilIlIiI;
            }
            iiL.m13849LlI1(0, i9);
            try {
                iLil.m1558LLlI1(i2, this.f32225I1LI11);
                iL1iI1++;
                if ((iiL instanceof p178lLIL.iIi1) && z && il11l.f31971LIL != null) {
                    ((p178lLIL.iIi1) iiL).m13911L1ILII();
                }
            } catch (NegativeArraySizeException unused) {
                throw new AbortMethod(this.f32225I1LI11.Li().f18235Ill, null);
            }
        }
        iLil.m1505LIll(this.f32231l11IL, i, iL1iI1);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil
    /* JADX INFO: renamed from: iI丨1LI */
    public void mo14100iI1LI(iILLL1 iilll1, L11I l11i) {
        if ((this.f18149lILiL & 128) == 0 || this.f18295lilIL != null) {
            iilll1.m16771lLili(this, l11i, false);
            return;
        }
        p185lil.LL1IL ll1ilM14199iIL = C3714ili.m14199iIL();
        this.f18295lilIL = ll1ilM14199iIL;
        ll1ilM14199iIL.f32219ilIlIiI = this.f32219ilIlIiI;
        ll1ilM14199iIL.f32218ILiL = this.f32218ILiL;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil
    public void l1Lll(int i, List list) {
        ILI ili2 = new ILI(this.f32233liliiL1, 0L);
        ili2.f32223LlIILI = this.f32231l11IL.f21552lili;
        TypeReference.IL1Iii iL1Iii = new TypeReference.IL1Iii(ili2, i, list);
        int length = this.f18150I1l.length;
        for (int i2 = 0; i2 < length; i2++) {
            this.f18150I1l[i2].iI(iL1Iii, null);
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil
    public iILLl[] lI1I1() {
        return this.f18296ILlLl;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil
    public void lL(IL il2, L1IIlli.ILil iLil) {
        L1IIlli.IL ilI11L;
        int i;
        int i2;
        boolean z;
        IL11L il11l;
        if (this.f18157Lii) {
            if (this.f32231l11IL == null) {
                return;
            }
            p046LIIi.IL1Iii[] iL1IiiArrM1565L11I = this.f32225I1LI11.Li().f18235Ill.m1565L11I();
            int length = iL1IiiArrM1565L11I.length;
            p046LIIi.IL1Iii[] iL1IiiArr = new p046LIIi.IL1Iii[length];
            System.arraycopy(iL1IiiArrM1565L11I, 0, iL1IiiArr, 0, length);
            iLil.ILL(this, this.f32231l11IL, iL1IiiArr);
            return;
        }
        if (il2 == null || (il11l = il2.f18404lLi1LL) == null) {
            ilI11L = null;
            i = 0;
            i2 = 0;
        } else {
            ilI11L = il11l.I11L();
            i = ilI11L.f22095I1I;
            i2 = 0;
        }
        int i3 = i2;
        do {
            try {
                i2 = iLil.f22090liliiL1;
                iIlL1(il2, iLil);
            } catch (AbortMethod e) {
                L1IIlli.IL il3 = e.compilationResult;
                z = true;
                if (il3 == IiL.f31763llI) {
                    iLil.f22090liliiL1 = i2;
                    iLil.f986i1i--;
                    iLil.f22081ILiL.mo13784ilI1ILI();
                    if (ilI11L != null) {
                        ilI11L.f22095I1I = i;
                    }
                } else if (il3 == IiL.f17556l1IIi1) {
                    iLil.f22090liliiL1 = i2;
                    iLil.f986i1i--;
                    iLil.f22081ILiL.mo13703I1ILII1();
                    if (ilI11L != null) {
                        ilI11L.f22095I1I = i;
                    }
                } else {
                    i3 = 1;
                }
            }
            z = false;
        } while (z);
        if (i3 != 0) {
            p046LIIi.IL1Iii[] iL1IiiArrILil = this.f32225I1LI11.Li().f18235Ill.ILil();
            int length2 = iL1IiiArrILil.length;
            p046LIIi.IL1Iii[] iL1IiiArr2 = new p046LIIi.IL1Iii[length2];
            System.arraycopy(iL1IiiArrILil, 0, iL1IiiArr2, 0, length2);
            iLil.m1512Ll1(this, this.f32231l11IL, iL1IiiArr2, i2);
        }
    }

    public boolean lLIL1(C3733ILl c3733ILl) {
        Annotation[] annotationArr = c3733ILl.f31994LIL;
        if (annotationArr != null) {
            int length = annotationArr.length;
            for (int i = 0; i < length; i++) {
                Annotation annotation = c3733ILl.f31994LIL[i];
                int i2 = annotation.f32223LlIILI.f18423lilIL;
                if (i2 == 80) {
                    return true;
                }
                if (i2 == 81) {
                    iiIIi11[] iiiii11ArrMo14095Lii1ii = annotation.mo14095Lii1ii();
                    if (iiiii11ArrMo14095Lii1ii == Annotation.f18140I1IlL) {
                        return true;
                    }
                    for (int i3 = 0; i3 < iiiii11ArrMo14095Lii1ii.length; i3++) {
                        if (p046LIIi.ILil.I11li1(iiiii11ArrMo14095Lii1ii[i3].f32071I1LI11, TypeConstants.f32539i1iI)) {
                            return iiiii11ArrMo14095Lii1ii[i3].f32074liliiL1 instanceof lIiI;
                        }
                    }
                } else if (i2 != 82) {
                    continue;
                } else {
                    iiIIi11[] iiiii11ArrMo14095Lii1ii2 = annotation.mo14095Lii1ii();
                    if (iiiii11ArrMo14095Lii1ii2 == Annotation.f18140I1IlL) {
                        return true;
                    }
                    for (int i4 = 0; i4 < iiiii11ArrMo14095Lii1ii2.length; i4++) {
                        if (p046LIIi.ILil.I11li1(iiiii11ArrMo14095Lii1ii2[i4].f32071I1LI11, TypeConstants.f32531Ll11)) {
                            return iiiii11ArrMo14095Lii1ii2[i4].f32074liliiL1 instanceof l1IIi1;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil
    /* JADX INFO: renamed from: l丨 */
    public void mo14541l() {
        AbstractC3741ILl abstractC3741ILl;
        I1L11L i1l11l = this.f32231l11IL;
        if (i1l11l == null || this.f32228Ll11LL11 != null) {
            super.mo14541l();
            return;
        }
        if ((this.f18149lILiL & 128) != 0 || (abstractC3741ILl = i1l11l.f21552lili) == null || abstractC3741ILl.lI1I1()) {
            return;
        }
        int iM2512iILLL1 = this.f32231l11IL.f359lilIL & 7;
        IL ilIlil = this.f32225I1LI11.Ilil();
        p234LI.LlLI1 llLI1Mo559IlL1ll1 = this.f32225I1LI11.mo559IlL1ll1();
        int iIL1Iii = llLI1Mo559IlL1ll1.IL1Iii(-1610612250);
        if (iIL1Iii != 256) {
            if (ilIlil != null) {
                iM2512iILLL1 = LlIII.llI.m2512iILLL1(ilIlil.m14800I(), iM2512iILLL1);
            }
            llLI1Mo559IlL1ll1.m16148I1II1(this.f32219ilIlIiI, this.f32218ILiL, iIL1Iii, iM2512iILLL1 | (this.f32231l11IL.f359lilIL & (-8)));
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil
    /* JADX INFO: renamed from: 丨1 */
    public StringBuffer mo145421(int i, StringBuffer stringBuffer) {
        stringBuffer.append(" {");
        if (this.f18295lilIL != null) {
            stringBuffer.append('\n');
            this.f18295lilIL.mo140651(i, stringBuffer);
        }
        if (this.f18152Ill != null) {
            for (int i2 = 0; i2 < this.f18152Ill.length; i2++) {
                stringBuffer.append('\n');
                this.f18152Ill[i2].mo140651(i, stringBuffer);
            }
        }
        stringBuffer.append('\n');
        IL1Iii.m14511I1L11L(i != 0 ? i - 1 : 0, stringBuffer).append(AbstractJsonLexerKt.END_OBJ);
        return stringBuffer;
    }

    /* JADX INFO: renamed from: 丨ILI, reason: contains not printable characters */
    public boolean m14672ILI(ArrayList arrayList) {
        p185lil.LL1IL ll1il;
        C3735il c3735il;
        if (this.f32231l11IL == null || (ll1il = this.f18295lilIL) == null || ll1il.f32041LIIiL == null || ll1il.iIlLiL() || !this.f18295lilIL.f32041LIIiL.Lil() || (c3735il = (C3735il) this.f32225I1LI11.lILIlI().lLIL1(this.f18295lilIL.f32041LIIiL.mo503iILiiLl())) == null) {
            return false;
        }
        if (this == c3735il) {
            return true;
        }
        if (arrayList == null) {
            arrayList = new ArrayList(1);
        } else {
            int iIndexOf = arrayList.indexOf(this);
            if (iIndexOf >= 0) {
                return iIndexOf == 0;
            }
        }
        arrayList.add(this);
        return c3735il.m14672ILI(arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0087  */
    /* JADX INFO: renamed from: 丨IillIi, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m14673IillIi(org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL r12, lLL.C3656LI11 r13, lLL.iIl1il r14, int r15) {
        /*
            Method dump skipped, instruction units count: 536
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.compiler.ast.C3735il.m14673IillIi(org.greenrobot.eclipse.jdt.internal.compiler.lookup.I丨L, lLL.LI11, lLL.iIl1il丨, int):void");
    }

    public C3735il(L1IIlli.IL il2) {
        super(il2);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil
    public void LIlLi(L1IIlli.IL1Iii iL1Iii, IL il2) {
        if (iL1Iii.mo1419iiIiiL(this, il2)) {
            L11 l112 = this.f32228Ll11LL11;
            if (l112 != null) {
                l112.iI(iL1Iii, this.f32225I1LI11);
            }
            Annotation[] annotationArr = this.f18150I1l;
            if (annotationArr != null) {
                int length = annotationArr.length;
                for (int i = 0; i < length; i++) {
                    this.f18150I1l[i].iI(iL1Iii, this.f32225I1LI11);
                }
            }
            iILLl[] iilllArr = this.f18296ILlLl;
            if (iilllArr != null) {
                int length2 = iilllArr.length;
                for (int i2 = 0; i2 < length2; i2++) {
                    this.f18296ILlLl[i2].iI(iL1Iii, this.f32225I1LI11);
                }
            }
            I1I[] i1iArr = this.f32227LIL;
            if (i1iArr != null) {
                int length3 = i1iArr.length;
                for (int i3 = 0; i3 < length3; i3++) {
                    this.f32227LIL[i3].iI(iL1Iii, this.f32225I1LI11);
                }
            }
            TypeReference[] typeReferenceArr = this.f18153i1i;
            if (typeReferenceArr != null) {
                int length4 = typeReferenceArr.length;
                for (int i4 = 0; i4 < length4; i4++) {
                    this.f18153i1i[i4].iI(iL1Iii, this.f32225I1LI11);
                }
            }
            p185lil.LL1IL ll1il = this.f18295lilIL;
            if (ll1il != null) {
                ll1il.iI(iL1Iii, this.f32225I1LI11);
            }
            L111[] l111Arr = this.f18152Ill;
            if (l111Arr != null) {
                int length5 = l111Arr.length;
                for (int i5 = 0; i5 < length5; i5++) {
                    this.f18152Ill[i5].iI(iL1Iii, this.f32225I1LI11);
                }
            }
        }
        iL1Iii.mo1386LllI11(this, il2);
    }

    /* JADX INFO: renamed from: iil1丨, reason: contains not printable characters */
    public void m14671iil1(ILLIi iLLIi, IiL iiL, AbstractC3741ILl abstractC3741ILl) {
        if (abstractC3741ILl.m14865IillIi()) {
            iIl1il iil1il = (iIl1il) abstractC3741ILl;
            lI11lLL[] li11lllArrM765lll = iil1il.m765lll();
            if (li11lllArrM765lll != null) {
                for (lI11lLL li11lll : li11lllArrM765lll) {
                    if (li11lll.f21645iIL != null) {
                        iiL.m13758L11I();
                        iiL.m13791i1i(li11lll);
                        iiL.LII((byte) -75, li11lll.f21645iIL, null);
                    }
                }
            }
            lI11lLL[] li11lllArrMo763iLl = iil1il.mo763iLl();
            if (li11lllArrMo763iLl != null) {
                for (lI11lLL li11lll2 : li11lllArrMo763iLl) {
                    if (li11lll2.f21645iIL != null) {
                        iiL.m13758L11I();
                        iiL.m13791i1i(li11lll2);
                        iiL.LII((byte) -75, li11lll2.f21645iIL, null);
                    }
                }
            }
        }
    }
}
