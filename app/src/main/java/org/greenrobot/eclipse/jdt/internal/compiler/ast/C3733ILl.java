package org.greenrobot.eclipse.jdt.internal.compiler.ast;

import Il1iLLi.C1187il;
import Il1iLLi.ILLIi;
import Il1iLLi.LL;
import Il1iLLi.LlLLL;
import java.util.List;
import lLL.i11LL;
import lLL.iIl1il;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import p178lLIL.IiL;
import p185lil.L11;
import p18811.IL;
import p18811.iILLL1;

/* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.compiler.ast.IL丨丨l, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class C3733ILl extends p185lil.ILil {

    /* JADX INFO: renamed from: Ll11LL11, reason: collision with root package name */
    public int f32234Ll11LL11;

    /* JADX INFO: renamed from: l11IL, reason: collision with root package name */
    public L11 f32235l11IL;

    /* JADX INFO: renamed from: 丨I1IlL, reason: contains not printable characters */
    public LlLLL f18158I1IlL;

    /* JADX INFO: renamed from: 丨Lii, reason: contains not printable characters */
    public int f18159Lii;

    public C3733ILl() {
    }

    public C3733ILl(char[] cArr, int i, int i2) {
        this.f17851i1i = cArr;
        this.f32219ilIlIiI = i;
        this.f32218ILiL = i2;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    public void LI11(C1187il c1187il, IiL iiL) {
        boolean zM711L11;
        if ((this.f18149lILiL & Integer.MIN_VALUE) == 0) {
            return;
        }
        int i = iiL.f31764I11L;
        if (this.f31996ii1IlLLL != null && (!(zM711L11 = this.f18158I1IlL.m711L11()) || this.f18158I1IlL.I11L() == iILLL1.f32995IL1Iii)) {
            if (!zM711L11) {
                iiL.m13758L11I();
            }
            this.f31996ii1IlLLL.mo14025ILI(c1187il, iiL, true);
            if (zM711L11) {
                iiL.LII((byte) -77, this.f18158I1IlL, null);
            } else {
                iiL.LII((byte) -75, this.f18158I1IlL, null);
            }
        }
        iiL.m13849LlI1(i, this.f32219ilIlIiI);
    }

    public iIl1il LII(ILLIi iLLIi, i11LL i11ll, iIl1il iil1il) {
        ILLIi iLLIi2;
        i11LL i11ll2;
        LlLLL llLLL = this.f18158I1IlL;
        if (llLLL != null && !llLLL.m709IIiI() && this.f18158I1IlL.m710IIi() && !iLLIi.Li().f18235Ill.f22102iIi1) {
            iLLIi.mo559IlL1ll1().m15889ILL1(this);
        }
        LlLLL llLLL2 = this.f18158I1IlL;
        if (llLLL2 != null && llLLL2.Lil() && this.f18158I1IlL.m711L11() && this.f18158I1IlL.llliI(iLLIi) == iILLL1.f32995IL1Iii && this.f18158I1IlL.f21620lili.m14865IillIi() && !this.f18158I1IlL.f21620lili.mo14788llI11I()) {
            iLLIi.mo559IlL1ll1().m16176L1lLi1((LL) this.f18158I1IlL.f21620lili, this);
        }
        ILL ill = this.f31996ii1IlLLL;
        if (ill != null) {
            iil1il = ill.mo14023I(iLLIi, i11ll, iil1il).i1();
            iil1il.mo12968lIII(this.f18158I1IlL);
        }
        iIl1il iil1il2 = iil1il;
        if (this.f31996ii1IlLLL != null && this.f18158I1IlL != null) {
            IL ilM872IiL = iLLIi.m872IiL();
            if (!ilM872IiL.f19117iiIIi11 || (!this.f18158I1IlL.m832lIII() && ilM872IiL.f19110L11I < 3407872)) {
                iLLIi2 = iLLIi;
                i11ll2 = i11ll;
            } else {
                int iLIiiILi = this.f31996ii1IlLLL.LIiiILi(iil1il2, i11ll);
                LlLLL llLLL3 = this.f18158I1IlL;
                ILL ill2 = this.f31996ii1IlLLL;
                iLLIi2 = iLLIi;
                i11ll2 = i11ll;
                NullAnnotationMatching.Ilil(iLLIi2, i11ll2, llLLL3, iil1il2, iLIiiILi, ill2, ill2.f32223LlIILI);
            }
            this.f31996ii1IlLLL.lI1I1(iLLIi2, i11ll2, iil1il2);
        }
        return iil1il2;
    }

    public void LIlLi(int i, List list) {
        TypeReference.IL1Iii iL1Iii = new TypeReference.IL1Iii(this.f17850Ill, i, list);
        int length = this.f31994LIL.length;
        for (int i2 = 0; i2 < length; i2++) {
            this.f31994LIL[i2].iI(iL1Iii, null);
        }
    }

    /* JADX INFO: renamed from: iil1丨, reason: contains not printable characters */
    public void m14545iil1(ILLIi iLLIi) {
        AbstractC3741ILl abstractC3741ILl;
        L11 l112 = this.f32235l11IL;
        if (l112 != null) {
            LlLLL llLLL = iLLIi.f371l;
            int i = iLLIi.f3741;
            try {
                LlLLL llLLL2 = this.f18158I1IlL;
                iLLIi.f371l = llLLL2;
                if (llLLL2 != null) {
                    iLLIi.f3741 = llLLL2.f21672Ll;
                }
                l112.m14103iILilI(iLLIi);
                iLLIi.f371l = llLLL;
                iLLIi.f3741 = i;
                return;
            } catch (Throwable th) {
                iLLIi.f371l = llLLL;
                iLLIi.f3741 = i;
                throw th;
            }
        }
        LlLLL llLLL3 = this.f18158I1IlL;
        if (llLLL3 == null || (abstractC3741ILl = llLLL3.f21620lili) == null || abstractC3741ILl.lI1I1()) {
            return;
        }
        int iM2512iILLL1 = this.f18158I1IlL.f472lilIL & 7;
        p234LI.LlLI1 llLI1Mo559IlL1ll1 = iLLIi.mo559IlL1ll1();
        int iIL1Iii = llLI1Mo559IlL1ll1.IL1Iii(-1610612250);
        if (iIL1Iii != 256) {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL ilM905lIlii = iLLIi.m905lIlii();
            if (ilM905lIlii != null) {
                iM2512iILLL1 = LlIII.llI.m2512iILLL1(ilM905lIlii.m14800I(), iM2512iILLL1);
            }
            llLI1Mo559IlL1ll1.m16148I1II1(this.f32219ilIlIiI, this.f32218ILiL, iIL1Iii, (this.f18158I1IlL.f472lilIL & (-8)) | iM2512iILLL1);
        }
    }

    public boolean lI1I1() {
        LlLLL llLLL = this.f18158I1IlL;
        return llLLL != null ? llLLL.m831LlLLL() : (this.f17849I1l & 16) != 0;
    }

    public boolean li() {
        LlLLL llLLL = this.f18158I1IlL;
        return llLLL != null ? llLLL.m711L11() : (this.f17849I1l & 8) != 0;
    }

    @Override // p185lil.ILil
    /* JADX INFO: renamed from: l丨 */
    public int mo14089l() {
        return this.f17850Ill == null ? 3 : 1;
    }

    @Override // p185lil.ILil, org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: 丨1 */
    public StringBuffer mo140651(int i, StringBuffer stringBuffer) {
        L11 l112 = this.f32235l11IL;
        if (l112 != null) {
            l112.LLL(i, stringBuffer);
        }
        return super.mo140651(i, stringBuffer);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0088  */
    /* JADX INFO: renamed from: 丨IillIi */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo14126IillIi(Il1iLLi.ILLIi r15) {
        /*
            Method dump skipped, instruction units count: 551
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.compiler.ast.C3733ILl.mo14126IillIi(Il1iLLi.ILL丨Ii):void");
    }

    public void iIlL1(L1IIlli.IL1Iii iL1Iii, ILLIi iLLIi) {
        if (iL1Iii.LiiLIiIL(this, iLLIi)) {
            L11 l112 = this.f32235l11IL;
            if (l112 != null) {
                l112.iI(iL1Iii, iLLIi);
            }
            Annotation[] annotationArr = this.f31994LIL;
            if (annotationArr != null) {
                int length = annotationArr.length;
                for (int i = 0; i < length; i++) {
                    this.f31994LIL[i].iI(iL1Iii, iLLIi);
                }
            }
            TypeReference typeReference = this.f17850Ill;
            if (typeReference != null) {
                typeReference.iI(iL1Iii, iLLIi);
            }
            ILL ill = this.f31996ii1IlLLL;
            if (ill != null) {
                ill.iI(iL1Iii, iLLIi);
            }
        }
        iL1Iii.Ll1(this, iLLIi);
    }
}
