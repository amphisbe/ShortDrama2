package org.greenrobot.eclipse.jdt.internal.compiler.ast;

import Il1iLLi.AbstractC1188ili;
import Il1iLLi.C0018;
import Il1iLLi.C1187il;
import Il1iLLi.C1189lL;
import Il1iLLi.I1L11L;
import Il1iLLi.ILLIi;
import Il1iLLi.iIilII1;
import Il1iLLi.iil1;
import Il1iLLi.lIlIl;
import L1IIlli.IL;
import L1IIlli.InterfaceC1230il;
import L1IIlli.iILLL1;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.C3742il;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.lIiI;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class LlLI1 extends ILL {

    /* JADX INFO: renamed from: 丨I丨I, reason: contains not printable characters */
    public static InterfaceC1230il f18188II = iILLL1.I1I();

    /* JADX INFO: renamed from: I1l丨, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil f18189I1l;

    /* JADX INFO: renamed from: IL丨i, reason: contains not printable characters */
    public boolean f18190ILi;

    /* JADX INFO: renamed from: I丨ll丨, reason: contains not printable characters */
    public boolean f18191Ill;

    /* JADX INFO: renamed from: LIL, reason: collision with root package name */
    public I1L11L f32265LIL;

    /* JADX INFO: renamed from: i丨1i, reason: contains not printable characters */
    public I1L11L f18192i1i;

    /* JADX INFO: renamed from: i丨I1丨II, reason: contains not printable characters */
    public I1L11L f18193iI1II;

    /* JADX INFO: renamed from: l11IL, reason: collision with root package name */
    public IL f32267l11IL;

    /* JADX INFO: renamed from: li丨丨lIL丨, reason: contains not printable characters */
    public boolean f18194lilIL;

    /* JADX INFO: renamed from: 丨IL丨lLl, reason: contains not printable characters */
    public int f18197ILlLl;

    /* JADX INFO: renamed from: 丨Lii, reason: contains not printable characters */
    public C1187il f18198Lii;

    /* JADX INFO: renamed from: 丨I1IlL, reason: contains not printable characters */
    public ExpressionContext f18196I1IlL = ExpressionContext.VANILLA_CONTEXT;

    /* JADX INFO: renamed from: Ll11LL11, reason: collision with root package name */
    public int f32266Ll11LL11 = -1;

    /* JADX INFO: renamed from: l1LIiIl, reason: collision with root package name */
    public boolean f32268l1LIiIl = false;

    /* JADX INFO: renamed from: l丨Il丨iI, reason: contains not printable characters */
    public boolean f18195lIliI = false;

    public class IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public char[] f32269I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public I1L11L[] f32270IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public I1L11L f32271ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public AbstractC1188ili f32272Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public C3742il f18199IL;

        public void IL1Iii(I1L11L i1l11l) {
            I1L11L[] i1l11lArr = this.f32270IL1Iii;
            if (i1l11lArr == null) {
                this.f32270IL1Iii = new I1L11L[]{i1l11l};
                return;
            }
            int length = i1l11lArr.length;
            for (int i = 0; i < length; i++) {
                if (this.f32270IL1Iii[i].I11L(i1l11l) && org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(this.f32270IL1Iii[i].f361II.mo569I1L11L(), i1l11l.f361II.mo569I1L11L())) {
                    return;
                }
            }
            I1L11L[] i1l11lArr2 = this.f32270IL1Iii;
            I1L11L[] i1l11lArr3 = new I1L11L[1 + length];
            this.f32270IL1Iii = i1l11lArr3;
            System.arraycopy(i1l11lArr2, 0, i1l11lArr3, 0, length);
            this.f32270IL1Iii[length] = i1l11l;
        }

        public void ILil(AbstractC3741ILl[] abstractC3741ILlArr) {
            I1L11L i1l11lM732iILLl;
            int length = abstractC3741ILlArr == null ? 0 : abstractC3741ILlArr.length;
            for (int i = 0; i < length; i++) {
                AbstractC3741ILl abstractC3741ILl = abstractC3741ILlArr[i];
                if (abstractC3741ILl != null) {
                    I1L11L[] i1l11lArrMo632LlLiLL = abstractC3741ILl.mo632LlLiLL(this.f32269I1I);
                    int length2 = i1l11lArrMo632LlLiLL == null ? 0 : i1l11lArrMo632LlLiLL.length;
                    for (int i2 = 0; i2 < length2; i2++) {
                        I1L11L i1l11l = i1l11lArrMo632LlLiLL[i2];
                        if (i1l11l != null && this.f32271ILil != i1l11l && !i1l11l.m516i11LL() && !i1l11l.ILI1Ll(this.f32272Ilil) && (i1l11lM732iILLl = iIilII1.m732iILLl(i1l11l, this.f32271ILil, this.f18199IL)) != null && iIilII1.iIilII1(this.f32271ILil, i1l11lM732iILLl, this.f18199IL) && iIilII1.m731lIlii(this.f32271ILil, i1l11lM732iILLl, this.f18199IL)) {
                            I1L11L i1l11lMo503iILiiLl = i1l11lM732iILLl.mo503iILiiLl();
                            I1L11L i1l11lMo503iILiiLl2 = this.f32271ILil.mo503iILiiLl();
                            if (!i1l11lMo503iILiiLl2.I11L(i1l11lMo503iILiiLl) || org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.lIlIl(i1l11lMo503iILiiLl2.f361II.mo569I1L11L(), i1l11lMo503iILiiLl.f361II.mo569I1L11L())) {
                                IL1Iii(i1l11lMo503iILiiLl);
                            }
                        }
                    }
                    ILil(abstractC3741ILl.mo589L());
                }
            }
        }

        public IL1Iii(AbstractC3741ILl abstractC3741ILl, I1L11L i1l11l) {
            this.f32271ILil = i1l11l;
            this.f32269I1I = i1l11l.f360ILlLl;
            this.f18199IL = LlLI1.this.f18198Lii.llliI();
            this.f32272Ilil = LlLI1.this.f18198Lii;
            ILil(new AbstractC3741ILl[]{abstractC3741ILl});
        }

        public I1L11L[] I1I() {
            return this.f32270IL1Iii;
        }
    }

    public class ILil extends lIlIl {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public boolean f32273I1I;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public AbstractC1188ili f32274ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public LlLI1 f32275Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public boolean f18201IL = true;

        public ILil(LlLI1 llLI1, AbstractC1188ili abstractC1188ili, boolean z) {
            this.f32274ILil = abstractC1188ili;
            this.f32273I1I = z;
            this.f32275Ilil = llLI1;
        }

        /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
        public final void m14572ILl(AbstractC3741ILl abstractC3741ILl) {
            if (abstractC3741ILl.mo627L111(this.f32274ILil)) {
                return;
            }
            this.f18201IL = false;
            if (this.f32273I1I) {
                this.f32274ILil.mo559IlL1ll1().m15909IliLL1i(this.f32275Ilil, abstractC3741ILl);
            }
        }

        @Override // Il1iLLi.lIlIl
        public boolean ILL(lIiI liii) {
            m14572ILl(liii);
            return true;
        }

        public boolean Lil(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil) {
            lIlIl.ILil(this, lil);
            return this.f18201IL;
        }

        public boolean LlLI1(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr) {
            lIlIl.m776IL(this, lilArr);
            return this.f18201IL;
        }

        @Override // Il1iLLi.lIlIl
        /* JADX INFO: renamed from: Ll丨1 */
        public boolean mo778Ll1(AbstractC3741ILl abstractC3741ILl) {
            m14572ILl(abstractC3741ILl);
            return true;
        }

        @Override // Il1iLLi.lIlIl
        /* JADX INFO: renamed from: iI丨LLL1 */
        public boolean mo780iILLL1(iil1 iil1Var) {
            m14572ILl(iil1Var);
            return true;
        }
    }

    public LlLI1(IL il2) {
        this.f32267l11IL = il2;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: I11II丨i */
    public boolean mo14201I11IIi() {
        return true;
    }

    /* JADX INFO: renamed from: iL1丨1ll */
    public void mo14562iL11ll() {
    }

    /* JADX INFO: renamed from: ii丨丨LL, reason: contains not printable characters */
    public boolean mo14570iiLL() {
        return true;
    }

    public int l11(AbstractC1188ili abstractC1188ili) {
        while (abstractC1188ili != null) {
            int i = abstractC1188ili.f21687IL1Iii;
            if (i == 2) {
                p18811.Lil lil = ((ILLIi) abstractC1188ili).f370lL;
                if (lil instanceof iIlLiL) {
                    iIlLiL iillil = (iIlLiL) lil;
                    if (iillil != iillil.f32335l1) {
                        return 0;
                    }
                } else {
                    continue;
                }
            } else if (i == 4) {
                return ((C1189lL) abstractC1188ili).f505iILLL1.Liil1L1l(this);
            }
            abstractC1188ili = abstractC1188ili.f21688ILil;
        }
        return 0;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨IL1i丨LI */
    public boolean mo14037IL1iLI() {
        return true;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨IlL1ll1 */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil mo14022IlL1ll1(C1187il c1187il) {
        return mo14568IlLLl(c1187il, false);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨i */
    public boolean mo14039i(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, AbstractC1188ili abstractC1188ili) {
        return false;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨li1Ii1i */
    public boolean mo14042li1Ii1i(I1L11L i1l11l) {
        return true;
    }

    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil IlILI(C1187il c1187il, I1L11L i1l11l) {
        if (this.f18195lIliI) {
            return null;
        }
        int iMo605lIlii = i1l11l.mo605lIlii();
        if (iMo605lIlii == 17) {
            c1187il.mo559IlL1ll1().m16259iL(this);
            this.f18195lIliI = true;
        } else if (iMo605lIlii == 18) {
            c1187il.mo559IlL1ll1().m16098li(this);
            this.f18195lIliI = true;
        }
        return null;
    }

    /* JADX INFO: renamed from: IlL丨Ll, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil mo14568IlLLl(C1187il c1187il, boolean z) {
        this.f32221I1LI11 = p18811.iILLL1.f32995IL1Iii;
        this.f18198Lii = c1187il;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = this.f18189I1l;
        I1L11L i1l11lMo770iiIIi11 = lil == null ? null : lil.mo770iiIIi11(c1187il, mo14570iiLL());
        if (i1l11lMo770iiIIi11 == null) {
            c1187il.mo559IlL1ll1().m16259iL(this);
            return null;
        }
        if (!i1l11lMo770iiIIi11.Lil() && i1l11lMo770iiIIi11.mo605lIlii() != 25) {
            return IlILI(c1187il, i1l11lMo770iiIIi11);
        }
        this.f18193iI1II = i1l11lMo770iiIIi11;
        if (!z && !IliI(c1187il, i1l11lMo770iiIIi11, true)) {
            this.f32223LlIILI = null;
            return null;
        }
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2 = this.f18189I1l;
        if (lil2 instanceof C0018) {
            AbstractC3741ILl[] abstractC3741ILlArr = ((C0018) lil2).f526IIL;
            int length = abstractC3741ILlArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (abstractC3741ILlArr[i].m14860li11(37, false) != null) {
                    this.f18194lilIL = true;
                    break;
                }
                i++;
            }
        } else if (lil2.m14860li11(37, false) != null) {
            this.f18194lilIL = true;
        }
        if (c1187il.llliI().f18600i1i.f19117iiIIi11) {
            NullAnnotationMatching.m14627lLi1LL(i1l11lMo770iiIIi11, this, c1187il);
        }
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil3 = this.f18189I1l;
        this.f32223LlIILI = lil3;
        return lil3;
    }

    public boolean IliI(AbstractC1188ili abstractC1188ili, I1L11L i1l11l, boolean z) {
        ILil iLil = new ILil(this, abstractC1188ili, z);
        boolean zLil = iLil.Lil(i1l11l.f361II);
        if (!iLil.LlLI1(i1l11l.f21547LLl)) {
            zLil = false;
        }
        if (!iLil.LlLI1(i1l11l.f362i1iIiI)) {
            zLil = false;
        }
        boolean z2 = iLil.Lil(this.f18189I1l) ? zLil : false;
        this.f18190ILi |= !z2;
        return z2;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: Il丨iLL1i */
    public void mo14030IliLL1i(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil) {
        this.f18189I1l = lil;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: LL丨 */
    public boolean mo14202LL(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, I1L11L i1l11l) {
        if (!(lil instanceof org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1)) {
            return true;
        }
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1 llLI1 = (org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1) lil;
        if (i1l11l == null) {
            return !(llLI1.f18426IIL instanceof I1L11L);
        }
        if (llLI1.f18426IIL == i1l11l) {
            return false;
        }
        return (i1l11l.i1() && llLI1.f18426IIL == i1l11l.f21552lili) ? false : true;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111, Il1iLLi.InterfaceC1178LlIl
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil Lil() {
        I1L11L i1l11lMo770iiIIi11;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = this.f18189I1l;
        if (lil == null || (i1l11lMo770iiIIi11 = lil.mo770iiIIi11(this.f18198Lii, true)) == null || i1l11lMo770iiIIi11.mo605lIlii() == 17) {
            return null;
        }
        return i1l11lMo770iiIIi11.i1() ? i1l11lMo770iiIIi11.f21552lili : i1l11lMo770iiIIi11.f361II;
    }

    /* JADX INFO: renamed from: Lil丨I丨, reason: contains not printable characters */
    public int mo14569LilI() {
        return this.f32218ILiL;
    }

    public void l1L(IL il2) {
        this.f32267l11IL = il2;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: lIIiIlL丨 */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil mo14552lIIiIlL() {
        return this.f18189I1l;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111, Il1iLLi.InterfaceC1178LlIl
    /* JADX INFO: renamed from: ll丨L1ii */
    public ExpressionContext mo700llL1ii() {
        return this.f18196I1IlL;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨L */
    public void mo14038L(ExpressionContext expressionContext) {
        this.f18196I1IlL = expressionContext;
    }

    /* JADX INFO: renamed from: 丨iIli1, reason: contains not printable characters */
    public I1L11L[] m14571iIli1() {
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = this.f18189I1l;
        return new IL1Iii(lil instanceof C0018 ? (AbstractC3741ILl) ((C0018) lil).m9611ILLL1(this.f18198Lii) : (AbstractC3741ILl) lil, this.f18193iI1II).I1I();
    }

    public boolean i1iL1() {
        if (m14571iIli1() != null) {
            return true;
        }
        return false;
    }

    public LlLI1() {
    }
}
