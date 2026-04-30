package org.greenrobot.eclipse.jdt.internal.compiler.ast;

import Il1iLLi.AbstractC1188ili;
import Il1iLLi.C1187il;
import Il1iLLi.IIiI;
import Il1iLLi.lIlIl;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import lLL.i11LL;
import lLL.iIl1il;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference;
import org.greenrobot.eclipse.jdt.internal.compiler.flow.UnconditionalFlowInfo;
import p178lLIL.IiL;
import p185lil.C3715lL;
import p185lil.ILI;
import p185lil.LII;
import p185lil.lIlii;
import p185lil.lLi1LL;
import p18811.iILLL1;
import p259llii.C3812lIII;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class I11li1 extends p185lil.ILil {

    /* JADX INFO: renamed from: 丨I1IlL, reason: contains not printable characters */
    public IIiI f18146I1IlL;

    public class IL1Iii extends lIlIl {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ Set f32213I1I;

        public IL1Iii(Set set) {
            this.f32213I1I = set;
        }

        @Override // Il1iLLi.lIlIl
        /* JADX INFO: renamed from: lIi丨I */
        public boolean mo781lIiI(org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1 llLI1) {
            if (llLI1.LI11()) {
                this.f32213I1I.add(llLI1);
            }
            return super.mo781lIiI(llLI1);
        }
    }

    public class ILil extends IIiI {

        /* JADX INFO: renamed from: iL丨LILi丨, reason: contains not printable characters */
        public final /* synthetic */ C1187il f18147iLLILi;

        /* JADX INFO: renamed from: l1, reason: collision with root package name */
        public boolean f32216l1;

        @Override // Il1iLLi.IIiI
        /* JADX INFO: renamed from: 丨iI丨丨LLl */
        public void mo532iILLl() {
            this.f32216l1 = true;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ILil(I11li1 i11li1, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, int i, boolean z, C1187il c1187il) {
            super(i11li1, lil, i, z);
            this.f18147iLLILi = c1187il;
            this.f32216l1 = false;
        }

        @Override // Il1iLLi.IIiI
        /* JADX INFO: renamed from: I丨Ii */
        public void mo526IIi() {
            if (this.f32216l1) {
                return;
            }
            this.f18147iLLILi.mo559IlL1ll1().m16087lIliL(I11li1.this);
            this.f473ILlLl = null;
            this.f32216l1 = true;
        }
    }

    public boolean iIlL1() {
        return false;
    }

    @Override // p185lil.ILil
    /* JADX INFO: renamed from: l丨 */
    public int mo14089l() {
        return 4;
    }

    /* JADX INFO: renamed from: 丨ILI */
    public boolean mo14123ILI() {
        return false;
    }

    public static ILL li(ILL ill) {
        if (ill instanceof LlLI1) {
            return ill;
        }
        if (ill instanceof C3715lL) {
            C3715lL c3715lL = (C3715lL) ill;
            ILL illLi = li(c3715lL.f32124LIL);
            if (illLi == null) {
                illLi = li(c3715lL.f17958i1i);
            }
            if (illLi != null) {
                return illLi;
            }
        }
        if (!(ill instanceof C3736LLlI1)) {
            return null;
        }
        Iterator it = ((C3736LLlI1) ill).f32368iIL.iterator();
        while (it.hasNext()) {
            ILL illLi2 = li((ILL) it.next());
            if (illLi2 != null) {
                return illLi2;
            }
        }
        return null;
    }

    @Override // p185lil.ILil, org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: I丨 */
    public iIl1il mo14023I(C1187il c1187il, i11LL i11ll, iIl1il iil1il) {
        UnconditionalFlowInfo unconditionalFlowInfoMo12973li11;
        C1187il c1187il2;
        i11LL i11ll2;
        I11li1 i11li1;
        if ((iil1il.f31128IL1Iii & 1) == 0) {
            this.f18149lILiL |= 1073741824;
        }
        ILL ill = this.f31996ii1IlLLL;
        if (ill == null) {
            return iil1il;
        }
        ill.lI1I1(c1187il, i11ll, iil1il);
        boolean z = this.f18146I1IlL != null && iil1il.m12953IIiI() == 0 && c1187il.m872IiL().f32981ill1LI1l && Ll1.lI11lLL(this.f31996ii1IlLLL.f32223LlIILI);
        if (z) {
            unconditionalFlowInfoMo12973li11 = iil1il.mo12973li11();
            Ll1.m14578i1lL1l(this, this.f18146I1IlL, this.f31996ii1IlLLL, iil1il);
        } else {
            unconditionalFlowInfoMo12973li11 = null;
        }
        UnconditionalFlowInfo unconditionalFlowInfo = unconditionalFlowInfoMo12973li11;
        UnconditionalFlowInfo unconditionalFlowInfoI1 = this.f31996ii1IlLLL.mo14023I(c1187il, i11ll, iil1il).i1();
        if (z) {
            c1187il2 = c1187il;
            i11ll2 = i11ll;
            Ll1.m14580IL1iLI(c1187il2, unconditionalFlowInfo, unconditionalFlowInfoI1, i11ll2, this, this.f31996ii1IlLLL, this.f18146I1IlL);
            i11li1 = this;
        } else {
            c1187il2 = c1187il;
            i11ll2 = i11ll;
            i11li1 = this;
            Ll1.m14583i(c1187il2, 2, i11li1.f31996ii1IlLLL);
        }
        int iLIiiILi = i11li1.f31996ii1IlLLL.LIiiILi(unconditionalFlowInfoI1, i11ll2);
        if (unconditionalFlowInfoI1.Lil(i11li1.f18146I1IlL)) {
            i11li1.f18149lILiL &= -9;
        } else {
            i11li1.f18149lILiL |= 8;
        }
        unconditionalFlowInfoI1.LL1IL(i11li1.f18146I1IlL);
        if (c1187il2.m872IiL().f19117iiIIi11) {
            IIiI iIiI = i11li1.f18146I1IlL;
            ILL ill2 = i11li1.f31996ii1IlLLL;
            iLIiiILi = NullAnnotationMatching.Ilil(c1187il2, i11ll2, iIiI, unconditionalFlowInfoI1, iLIiiILi, ill2, ill2.f32223LlIILI);
            unconditionalFlowInfoI1 = unconditionalFlowInfoI1;
        }
        IIiI iIiI2 = i11li1.f18146I1IlL;
        if ((iIiI2.f473ILlLl.f18424ILlLl & 2) == 0) {
            unconditionalFlowInfoI1.llI(iIiI2, iLIiiILi);
        }
        return unconditionalFlowInfoI1;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    public void LI11(C1187il c1187il, IiL iiL) {
        IIiI iIiI = this.f18146I1IlL;
        if (iIiI.f21560lili != -1) {
            iiL.m13768iILLL1(iIiI);
        }
        if ((this.f18149lILiL & Integer.MIN_VALUE) == 0) {
            return;
        }
        int i = iiL.f31764I11L;
        ILL ill = this.f31996ii1IlLLL;
        if (ill != null) {
            if (this.f18146I1IlL.f21560lili >= 0) {
                ill.mo14025ILI(c1187il, iiL, true);
                if (this.f18146I1IlL.f473ILlLl.I1IILIIL()) {
                    ILL ill2 = this.f31996ii1IlLLL;
                    if ((ill2 instanceof lIlii) && ((lIlii) ill2).i1iL1().f32223LlIILI == org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f32458iIiII) {
                        iiL.m13882LLlI1(this.f18146I1IlL.f473ILlLl);
                    }
                }
                iiL.m138261L1il(this.f18146I1IlL, false);
                if ((this.f18149lILiL & 8) != 0) {
                    this.f18146I1IlL.m529ill(iiL.f31764I11L);
                }
            } else if (ill.f32221I1LI11 == iILLL1.f32995IL1Iii) {
                ill.mo14025ILI(c1187il, iiL, false);
            }
        }
        iiL.m13849LlI1(i, this.f32219ilIlIiI);
    }

    public final org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil LII(C1187il c1187il) {
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilM903lIiI;
        ILL ill = this.f31996ii1IlLLL;
        if (ill instanceof lLi1LL) {
            c1187il.mo559IlL1ll1().m16157IiLl(this);
            lilM903lIiI = c1187il.m903lIiI(c1187il.lL(), 1);
        } else {
            ILL illLi = li(ill);
            if (illLi instanceof LL1IL) {
                c1187il.mo559IlL1ll1().lilll(this);
                lilM903lIiI = org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f32458iIiII;
            } else if (illLi != null) {
                c1187il.mo559IlL1ll1().m15887IL1lll(this);
                lilM903lIiI = org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f32458iIiII;
            } else {
                lilM903lIiI = null;
            }
        }
        if (this.f17850Ill.l1L() > 0 || this.f17850Ill.LIlIlIL() > 0) {
            c1187il.mo559IlL1ll1().m16174L1LlII(this);
            lilM903lIiI = c1187il.m903lIiI(c1187il.lL(), 1);
        }
        if ((this.f18149lILiL & 4194304) == 0) {
            return lilM903lIiI;
        }
        c1187il.mo559IlL1ll1().L1LLL(this);
        return this.f31996ii1IlLLL.mo14022IlL1ll1(c1187il);
    }

    public void LIlLi() {
        int i = this.f17849I1l;
        if ((65519 & i) != 0) {
            this.f17849I1l = (i & (-4194305)) | 8388608;
        }
    }

    /* JADX INFO: renamed from: Li1丨IL1, reason: contains not printable characters */
    public void m14502Li1IL1(C1187il c1187il) {
        if (c1187il.m892iL11ll(this.f18146I1IlL.f475i1iIiI, this.f17850Ill, this.f31994LIL)) {
            return;
        }
        this.f18146I1IlL.f475i1iIiI &= -108086391056891905L;
    }

    /* JADX INFO: renamed from: iI1L1丨Ll, reason: contains not printable characters */
    public boolean m14503iI1L1Ll(AbstractC1188ili abstractC1188ili) {
        TypeReference typeReference = this.f17850Ill;
        return typeReference != null && typeReference.LLlIiil(abstractC1188ili);
    }

    /* JADX INFO: renamed from: iil1丨, reason: contains not printable characters */
    public void m14505iil1(int i, IIiI iIiI, List list) {
        m14507ili(new TypeReference.IL1Iii(this, i, iIiI, list), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x012f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0130  */
    @Override // p185lil.ILil, org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: i丨ILiiLl */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo14051iILiiLl(Il1iLLi.C1187il r15) {
        /*
            Method dump skipped, instruction units count: 598
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.compiler.ast.I11li1.mo14051iILiiLl(Il1iLLi.丨il):void");
    }

    public final org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1[] lI1I1(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil) {
        HashSet hashSet = new HashSet();
        lIlIl.ILil(new IL1Iii(hashSet), lil);
        if (hashSet.isEmpty()) {
            return null;
        }
        return (org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1[]) hashSet.toArray(new org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1[hashSet.size()]);
    }

    public boolean lLIL1() {
        if (this.f17851i1i != C3812lIII.f20246li1Ii1i) {
            return false;
        }
        TypeReference typeReference = this.f17850Ill;
        return ((typeReference instanceof ILI) || ((typeReference instanceof LII) && !(typeReference instanceof p185lil.iILLL1))) && this.f31996ii1IlLLL == null && !typeReference.mo14195Lii1ii();
    }

    /* JADX INFO: renamed from: 丨IillIi, reason: contains not printable characters */
    public void m14506IillIi(int i, int i2, List list) {
        iI(new TypeReference.IL1Iii(this, i, i2, list), null);
    }

    public I11li1(char[] cArr, int i, int i2) {
        this.f17851i1i = cArr;
        this.f32219ilIlIiI = i;
        this.f32218ILiL = i2;
        this.f31992I1LI11 = i2;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(L1IIlli.IL1Iii iL1Iii, C1187il c1187il) {
        if (iL1Iii.ilIlIiI(this, c1187il)) {
            Annotation[] annotationArr = this.f31994LIL;
            if (annotationArr != null) {
                int length = annotationArr.length;
                for (int i = 0; i < length; i++) {
                    this.f31994LIL[i].iI(iL1Iii, c1187il);
                }
            }
            this.f17850Ill.iI(iL1Iii, c1187il);
            ILL ill = this.f31996ii1IlLLL;
            if (ill != null) {
                ill.iI(iL1Iii, c1187il);
            }
        }
        iL1Iii.m1378LLil(this, c1187il);
    }

    /* JADX INFO: renamed from: iLiLI丨, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil m14504iLiLI(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil) {
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1[] llLI1ArrLI1I1 = lI1I1(lil);
        if (llLI1ArrLI1I1 != null && llLI1ArrLI1I1.length > 0) {
            lil = lil.IliI(this.f18146I1IlL.f21558iLl, llLI1ArrLI1I1);
        }
        this.f17850Ill.f32223LlIILI = lil;
        IIiI iIiI = this.f18146I1IlL;
        if (iIiI != null) {
            iIiI.f473ILlLl = lil;
            iIiI.mo532iILLl();
        }
        return this.f17850Ill.f32223LlIILI;
    }

    /* JADX INFO: renamed from: 丨ili丨, reason: contains not printable characters */
    public final void m14507ili(L1IIlli.IL1Iii iL1Iii, C1187il c1187il) {
        if (iL1Iii.ilIlIiI(this, c1187il)) {
            Annotation[] annotationArr = this.f31994LIL;
            if (annotationArr != null) {
                int length = annotationArr.length;
                for (int i = 0; i < length; i++) {
                    this.f31994LIL[i].iI(iL1Iii, c1187il);
                }
            }
            this.f17850Ill.iI(iL1Iii, c1187il);
        }
        iL1Iii.m1378LLil(this, c1187il);
    }
}
