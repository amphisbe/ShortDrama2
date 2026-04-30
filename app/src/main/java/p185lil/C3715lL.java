package p185lil;

import Il1iLLi.AbstractC1188ili;
import Il1iLLi.C1187il;
import Il1iLLi.I1L11L;
import Il1iLLi.ILI1Ll;
import Il1iLLi.LI11;
import L1IIlli.IL1Iii;
import lLL.i11LL;
import lLL.iIl1il;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.C1;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.ExpressionContext;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.L111;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.NullAnnotationMatching;
import org.greenrobot.eclipse.jdt.internal.compiler.flow.UnconditionalFlowInfo;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.C3742il;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILil;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil;
import p178lLIL.I1I;
import p178lLIL.IiL;
import p18811.IL;
import p18811.iILLL1;

/* JADX INFO: renamed from: l丨丨il.丨lL, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class C3715lL extends C1 {

    /* JADX INFO: renamed from: IL丨i, reason: contains not printable characters */
    public int f17956ILi;

    /* JADX INFO: renamed from: I丨ll丨, reason: contains not printable characters */
    public iILLL1 f17957Ill;

    /* JADX INFO: renamed from: LIL, reason: collision with root package name */
    public ILL f32124LIL;

    /* JADX INFO: renamed from: Ll, reason: collision with root package name */
    public Lil f32126Ll;

    /* JADX INFO: renamed from: i丨1i, reason: contains not printable characters */
    public ILL f17958i1i;

    /* JADX INFO: renamed from: i丨I1丨II, reason: contains not printable characters */
    public ILL f17959iI1II;

    /* JADX INFO: renamed from: l11IL, reason: collision with root package name */
    public iILLL1 f32128l11IL;

    /* JADX INFO: renamed from: lili, reason: collision with root package name */
    public boolean f32130lili;

    /* JADX INFO: renamed from: li丨丨lIL丨, reason: contains not printable characters */
    public int f17960lilIL;

    /* JADX INFO: renamed from: 丨I1IlL, reason: contains not printable characters */
    public iILLL1 f17962I1IlL;

    /* JADX INFO: renamed from: 丨IL丨lLl, reason: contains not printable characters */
    public Lil f17963ILlLl;

    /* JADX INFO: renamed from: 丨i1iIiI, reason: contains not printable characters */
    public Lil f17966i1iIiI;

    /* JADX INFO: renamed from: 丨Lii, reason: contains not printable characters */
    public int f17965Lii = -1;

    /* JADX INFO: renamed from: Ll11LL11, reason: collision with root package name */
    public int f32127Ll11LL11 = -1;

    /* JADX INFO: renamed from: l1LIiIl, reason: collision with root package name */
    public int f32129l1LIiIl = -1;

    /* JADX INFO: renamed from: l丨Il丨iI, reason: contains not printable characters */
    public int f17961lIliI = 1;

    /* JADX INFO: renamed from: 丨I丨I, reason: contains not printable characters */
    public ExpressionContext f17964II = ExpressionContext.VANILLA_CONTEXT;

    /* JADX INFO: renamed from: LLl, reason: collision with root package name */
    public boolean f32125LLl = false;

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    public void lLIL1(C1187il c1187il, IiL iiL, I1I i1i, I1I i1i2, boolean z) {
        iILLL1 iilll1;
        iILLL1 iilll12;
        int i = iiL.f31764I11L;
        iILLL1 iilll13 = this.f32221I1LI11;
        iILLL1 iilll14 = iILLL1.f32995IL1Iii;
        if ((iilll13 != iilll14 && iilll13.mo15564() == 5) || ((this.f32124LIL.f32222LIIiL & 255) >> 4) != 5 || ((this.f17958i1i.f32222LIIiL & 255) >> 4) != 5) {
            super.lLIL1(c1187il, iiL, i1i, i1i2, z);
            return;
        }
        ILL ill = this.f17959iI1II;
        iILLL1 iilll15 = ill.f32221I1LI11;
        iILLL1 iilll1LIlIl = ill.lIlIl();
        boolean z2 = (iilll15 == iilll14 || iilll15.IL1Iii()) && (iilll1LIlIl == iilll14 || iilll1LIlIl.IL1Iii());
        boolean z3 = (iilll15 == iilll14 || !iilll15.IL1Iii()) && (iilll1LIlIl == iilll14 || !iilll1LIlIl.IL1Iii());
        I1I i1i3 = new I1I(iiL);
        boolean z4 = iilll15 == iilll14 && iilll1LIlIl == iilll14;
        ILL ill2 = this.f17959iI1II;
        I1I i1i4 = new I1I(iiL);
        ill2.lLIL1(c1187il, iiL, null, i1i4, z4);
        int i2 = this.f17965Lii;
        if (i2 != -1) {
            iiL.LIIL(c1187il, i2);
            iiL.mo13726IL(c1187il, this.f17965Lii);
        }
        if (z2) {
            this.f32124LIL.lLIL1(c1187il, iiL, i1i, i1i2, z);
            if (z3 && (i1i2 != null ? i1i != null || (iilll1 = this.f17962I1IlL) == null || iilll1 == iilll14 || iilll1.IL1Iii() : i1i == null || (iilll12 = this.f17962I1IlL) == null || iilll12 == iilll14 || !iilll12.IL1Iii())) {
                int i3 = iiL.f31764I11L;
                iiL.i1iL1(i1i3);
                iiL.m13849LlI1(i3, this.f32124LIL.f32218ILiL);
            }
        }
        if (z3) {
            i1i4.mo13696L11I();
            int i4 = this.f32127Ll11LL11;
            if (i4 != -1) {
                iiL.LIIL(c1187il, i4);
                iiL.mo13726IL(c1187il, this.f32127Ll11LL11);
            }
            this.f17958i1i.lLIL1(c1187il, iiL, i1i, i1i2, z);
            i1i3.mo13696L11I();
        }
        int i5 = this.f32129l1LIiIl;
        if (i5 != -1) {
            iiL.LIIL(c1187il, i5);
        }
        iiL.m13849LlI1(i, this.f32218ILiL);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨ILI */
    public void mo14025ILI(C1187il c1187il, IiL iiL, boolean z) {
        int i = iiL.f31764I11L;
        iILLL1 iilll1 = this.f32221I1LI11;
        iILLL1 iilll12 = iILLL1.f32995IL1Iii;
        if (iilll1 != iilll12) {
            if (z) {
                iiL.m13869llI11I(iilll1, this.f32222LIIiL);
            }
            iiL.m13849LlI1(i, this.f32219ilIlIiI);
            return;
        }
        iILLL1 iilll1LIlIl = this.f17959iI1II.lIlIl();
        if (iilll1LIlIl == iilll12) {
            iilll1LIlIl = this.f17959iI1II.mo14174iIIi1();
        }
        boolean z2 = iilll1LIlIl == iilll12 || iilll1LIlIl.IL1Iii();
        boolean z3 = iilll1LIlIl == iilll12 || !iilll1LIlIl.IL1Iii();
        I1I i1i = new I1I(iiL);
        I1I i1i2 = new I1I(iiL);
        i1i2.f17530lLi1LL |= 2;
        this.f17959iI1II.lLIL1(c1187il, iiL, null, i1i2, iilll1LIlIl == iilll12);
        int i2 = this.f17965Lii;
        if (i2 != -1) {
            iiL.LIIL(c1187il, i2);
            iiL.mo13726IL(c1187il, this.f17965Lii);
        }
        if (z2) {
            this.f32124LIL.mo14025ILI(c1187il, iiL, z);
            if (z3) {
                int i3 = iiL.f31764I11L;
                iiL.i1iL1(i1i);
                iiL.m13849LlI1(i3, this.f32124LIL.f32218ILiL);
                if (z) {
                    int i4 = this.f32223LlIILI.f18423lilIL;
                    if (i4 == 7 || i4 == 8) {
                        iiL.m13707IIiI(2);
                    } else {
                        iiL.m13707IIiI(1);
                    }
                }
            }
        }
        if (z3) {
            int i5 = this.f32127Ll11LL11;
            if (i5 != -1) {
                iiL.LIIL(c1187il, i5);
                iiL.mo13726IL(c1187il, this.f32127Ll11LL11);
            }
            if (i1i2.Ilil() > 0) {
                i1i2.mo13696L11I();
            }
            this.f17958i1i.mo14025ILI(c1187il, iiL, z);
            if (z) {
                iiL.m13879ILI(this.f32223LlIILI);
            }
            if (z2) {
                i1i.mo13696L11I();
            }
        }
        int i6 = this.f32129l1LIiIl;
        if (i6 != -1) {
            iiL.LIIL(c1187il, i6);
        }
        if (z) {
            iiL.m13702I11IIi(this.f32222LIIiL);
        }
        iiL.m13849LlI1(i, this.f32219ilIlIiI);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: I11II丨i, reason: contains not printable characters */
    public boolean mo14201I11IIi() {
        return this.f32124LIL.mo14201I11IIi() || this.f17958i1i.mo14201I11IIi();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    public ILL[] IIi1II() {
        ILL[] illArrIIi1II = this.f32124LIL.IIi1II();
        ILL[] illArrIIi1II2 = this.f17958i1i.IIi1II();
        if (illArrIIi1II.length == 0) {
            return illArrIIi1II2;
        }
        if (illArrIIi1II2.length == 0) {
            return illArrIIi1II;
        }
        ILL[] illArr = new ILL[illArrIIi1II.length + illArrIIi1II2.length];
        System.arraycopy(illArrIIi1II, 0, illArr, 0, illArrIIi1II.length);
        System.arraycopy(illArrIIi1II2, 0, illArr, illArrIIi1II.length, illArrIIi1II2.length);
        return illArr;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.C1
    /* JADX INFO: renamed from: IiL丨丨 */
    public StringBuffer mo14129IiL(int i, StringBuffer stringBuffer) {
        this.f17959iI1II.mo14032LLil(i, stringBuffer).append(" ? ");
        this.f32124LIL.mo14032LLil(0, stringBuffer).append(" : ");
        return this.f17958i1i.mo14032LLil(0, stringBuffer);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: Il丨iLL1i */
    public void mo14030IliLL1i(Lil lil) {
        this.f17963ILlLl = lil;
    }

    public boolean LIIIiI(C1187il c1187il, Lil lil) {
        boolean z;
        Lil lil2 = this.f32126Ll;
        if (lil2 == null || !lil2.Lil()) {
            z = true;
        } else {
            if (this.f32124LIL.L1ii1(this.f32126Ll, lil) || this.f32126Ll.Liil1L1l(lil)) {
                this.f32124LIL.mo14083IillIi(c1187il, lil, this.f32126Ll);
                if (this.f32126Ll.LIiiILi(lil)) {
                    c1187il.mo559IlL1ll1().m15908IlIl(this.f32124LIL, this.f32126Ll, lil);
                }
                ILL ill = this.f32124LIL;
                if ((ill instanceof lIlii) && (ill.f18149lILiL & 16416) == 0) {
                    lIlii.IliI(c1187il, lil, (lIlii) ill);
                }
            } else if (LL(this.f32126Ll, lil, this.f32124LIL, c1187il)) {
                this.f32124LIL.mo14083IillIi(c1187il, lil, this.f32126Ll);
                ILL ill2 = this.f32124LIL;
                if ((ill2 instanceof lIlii) && (ill2.f18149lILiL & 16416) == 0) {
                    lIlii.IliI(c1187il, lil, (lIlii) ill2);
                }
            } else {
                c1187il.mo559IlL1ll1().m15915II11L(this.f32126Ll, lil, this.f32124LIL, null);
                z = false;
            }
            z = true;
        }
        Lil lil3 = this.f17966i1iIiI;
        if (lil3 != null && lil3.Lil()) {
            if (this.f17958i1i.L1ii1(this.f17966i1iIiI, lil) || this.f17966i1iIiI.Liil1L1l(lil)) {
                this.f17958i1i.mo14083IillIi(c1187il, lil, this.f17966i1iIiI);
                if (this.f17966i1iIiI.LIiiILi(lil)) {
                    c1187il.mo559IlL1ll1().m15908IlIl(this.f17958i1i, this.f17966i1iIiI, lil);
                }
                ILL ill3 = this.f17958i1i;
                if ((ill3 instanceof lIlii) && (ill3.f18149lILiL & 16416) == 0) {
                    lIlii.IliI(c1187il, lil, (lIlii) ill3);
                }
            } else {
                if (!LL(this.f17966i1iIiI, lil, this.f17958i1i, c1187il)) {
                    c1187il.mo559IlL1ll1().m15915II11L(this.f17966i1iIiI, lil, this.f17958i1i, null);
                    return false;
                }
                this.f17958i1i.mo14083IillIi(c1187il, lil, this.f17966i1iIiI);
                ILL ill4 = this.f17958i1i;
                if ((ill4 instanceof lIlii) && (ill4.f18149lILiL & 16416) == 0) {
                    lIlii.IliI(c1187il, lil, (lIlii) ill4);
                    return z;
                }
            }
        }
        return z;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    public int LIiiILi(iIl1il iil1il, i11LL i11ll) {
        if ((this.f32222LIIiL & 512) != 0) {
            return 4;
        }
        return this.f17961lIliI;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    public boolean LIlLi(C1187il c1187il, i11LL i11ll, iIl1il iil1il, int i) {
        int i2 = this.f17961lIliI;
        if ((i2 & 2) != 0) {
            c1187il.mo559IlL1ll1().ii1(this);
            return true;
        }
        if ((i2 & 16) == 0) {
            return true;
        }
        c1187il.mo559IlL1ll1().m16243I11(this);
        return true;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: LL丨, reason: contains not printable characters */
    public boolean mo14202LL(Lil lil, I1L11L i1l11l) {
        return this.f32124LIL.mo14202LL(lil, i1l11l) && this.f17958i1i.mo14202LL(lil, i1l11l);
    }

    public final void l1ILIl(iIl1il iil1il, iIl1il iil1il2, i11LL i11ll) {
        if (this.f17960lilIL == -1) {
            this.f17960lilIL = this.f32124LIL.LIiiILi(iil1il, i11ll);
        }
        int iLIiiILi = this.f17958i1i.LIiiILi(iil1il2, i11ll);
        this.f17956ILi = iLIiiILi;
        int i = this.f17960lilIL;
        if (i == iLIiiILi) {
            this.f17961lIliI = i;
            return;
        }
        if (iil1il.m12953IIiI() != 0) {
            this.f17961lIliI = this.f17956ILi;
            return;
        }
        if (iil1il2.m12953IIiI() != 0) {
            this.f17961lIliI = this.f17960lilIL;
            return;
        }
        int iM14525iil1 = ILL.m14525iil1(0, this.f17960lilIL | this.f17956ILi);
        if (iM14525iil1 > 0) {
            this.f17961lIliI = iM14525iil1;
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    public boolean lI11lLL(Lil lil, AbstractC1188ili abstractC1188ili) {
        return this.f32124LIL.lI11lLL(lil, abstractC1188ili) && this.f17958i1i.lI11lLL(lil, abstractC1188ili);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    public iILLL1 lIlIl() {
        iILLL1 iilll1 = this.f17957Ill;
        return iilll1 == null ? this.f32221I1LI11 : iilll1;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111, Il1iLLi.InterfaceC1178LlIl
    /* JADX INFO: renamed from: ll丨L1ii */
    public ExpressionContext mo700llL1ii() {
        return this.f17964II;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨IL1i丨LI */
    public boolean mo14037IL1iLI() {
        int i;
        int i2;
        if (!this.f32130lili) {
            return false;
        }
        if (this.f32125LLl) {
            return true;
        }
        ExpressionContext expressionContext = this.f17964II;
        if ((expressionContext != ExpressionContext.ASSIGNMENT_CONTEXT && expressionContext != ExpressionContext.INVOCATION_CONTEXT) || this.f32126Ll == null || this.f17966i1iIiI == null) {
            return false;
        }
        if (this.f32124LIL.mo14037IL1iLI() || this.f17958i1i.mo14037IL1iLI()) {
            return true;
        }
        if ((this.f32126Ll.ill1LI1l() || ((i2 = this.f32126Ll.f18423lilIL) >= 26 && i2 <= 33)) && (this.f17966i1iIiI.ill1LI1l() || ((i = this.f17966i1iIiI.f18423lilIL) >= 26 && i <= 33))) {
            return false;
        }
        this.f32125LLl = true;
        return true;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨L */
    public void mo14038L(ExpressionContext expressionContext) {
        this.f17964II = expressionContext;
    }

    public C3715lL(ILL ill, ILL ill2, ILL ill3) {
        this.f17959iI1II = ill;
        this.f32124LIL = ill2;
        this.f17958i1i = ill3;
        this.f32219ilIlIiI = ill.f32219ilIlIiI;
        this.f32218ILiL = ill3.f32218ILiL;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: IL11L丨 */
    public boolean mo14027IL11L(Lil lil, AbstractC1188ili abstractC1188ili) {
        if (mo14037IL1iLI()) {
            if (this.f32124LIL.mo14027IL11L(lil, abstractC1188ili) && this.f17958i1i.mo14027IL11L(lil, abstractC1188ili)) {
                return true;
            }
            return false;
        }
        return super.mo14027IL11L(lil, abstractC1188ili);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: I丨 */
    public iIl1il mo14023I(C1187il c1187il, i11LL i11ll, iIl1il iil1il) {
        int i;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        iIl1il iil1ilM12949IiL;
        boolean z7 = false;
        if ((iil1il.m12953IIiI() & 3) != 0) {
            i = 1;
        } else {
            i = 0;
        }
        iILLL1 iilll1LIlIl = this.f17959iI1II.lIlIl();
        iILLL1 iilll1 = iILLL1.f32995IL1Iii;
        if (iilll1LIlIl != iilll1 && iilll1LIlIl.IL1Iii()) {
            z = true;
        } else {
            z = false;
        }
        if (iilll1LIlIl != iilll1 && !iilll1LIlIl.IL1Iii()) {
            z2 = true;
        } else {
            z2 = false;
        }
        int iM12953IIiI = iil1il.m12953IIiI();
        ILL ill = this.f17959iI1II;
        if (iilll1LIlIl == iilll1) {
            z3 = true;
        } else {
            z3 = false;
        }
        iIl1il iil1ilMo14082l = ill.mo14082l(c1187il, i11ll, iil1il, z3);
        i11ll.f16978Li++;
        iIl1il iil1ilMo12961L11I = iil1ilMo14082l.mo12967lIiI().mo12961L11I();
        IL ilM872IiL = c1187il.m872IiL();
        if (z2) {
            if ((iM12953IIiI & 3) == 0) {
                iil1ilMo12961L11I.mo12952I1L11L(1);
            }
            if (!L111.m14548iI1LI(this.f17959iI1II) || ilM872IiL.f19103L111) {
                this.f32124LIL.lL(iil1ilMo12961L11I, c1187il, i, false);
            }
        }
        this.f17965Lii = c1187il.m924llI11I().m556LI1l(iil1ilMo12961L11I);
        iIl1il iil1ilMo14023I = this.f32124LIL.mo14023I(c1187il, i11ll, iil1ilMo12961L11I);
        this.f32124LIL.lI1I1(c1187il, i11ll, iil1ilMo14023I);
        this.f17960lilIL = -1;
        if (ilM872IiL.f32968LI11) {
            this.f17960lilIL = this.f32124LIL.LIiiILi(iil1ilMo14023I, i11ll);
            i11ll.m13007IiL();
        }
        iIl1il iil1ilMo12961L11I2 = iil1ilMo14082l.mo12959Ll1().mo12961L11I();
        if (z) {
            if ((iM12953IIiI & 3) == 0) {
                iil1ilMo12961L11I2.mo12952I1L11L(1);
            }
            if (!L111.m14548iI1LI(this.f17959iI1II) || ilM872IiL.f19103L111) {
                this.f17958i1i.lL(iil1ilMo12961L11I2, c1187il, i, true);
            }
        }
        this.f32127Ll11LL11 = c1187il.m924llI11I().m556LI1l(iil1ilMo12961L11I2);
        iIl1il iil1ilMo14023I2 = this.f17958i1i.mo14023I(c1187il, i11ll, iil1ilMo12961L11I2);
        this.f17958i1i.lI1I1(c1187il, i11ll, iil1ilMo14023I2);
        i11ll.f16978Li--;
        if (z) {
            iil1ilM12949IiL = iil1ilMo14023I.I1I(iil1ilMo14023I2);
            int i2 = this.f17960lilIL;
            if (i2 != -1) {
                this.f17961lIliI = i2;
            } else {
                this.f17961lIliI = this.f32124LIL.LIiiILi(iil1ilMo14023I, i11ll);
            }
        } else if (z2) {
            iIl1il iil1ilI1I = iil1ilMo14023I2.I1I(iil1ilMo14023I);
            this.f17961lIliI = this.f17958i1i.LIiiILi(iil1ilMo14023I2, i11ll);
            iil1ilM12949IiL = iil1ilI1I;
        } else {
            l1ILIl(iil1ilMo14023I, iil1ilMo14023I2, i11ll);
            iILLL1 iilll12 = this.f17962I1IlL;
            if (iilll12 != null && iilll12 != iilll1 && iilll12.IL1Iii()) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (iilll12 != null && iilll12 != iilll1 && !iilll12.IL1Iii()) {
                z5 = true;
            } else {
                z5 = false;
            }
            iILLL1 iilll13 = this.f32128l11IL;
            if (iilll13 != null && iilll13 != iilll1 && iilll13.IL1Iii()) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (iilll13 != null && iilll13 != iilll1 && !iilll13.IL1Iii()) {
                z7 = true;
            }
            UnconditionalFlowInfo unconditionalFlowInfoMo12973li11 = iil1ilMo14023I.mo12967lIiI().mo12973li11();
            UnconditionalFlowInfo unconditionalFlowInfoMo12973li112 = iil1ilMo14023I2.mo12967lIiI().mo12973li11();
            UnconditionalFlowInfo unconditionalFlowInfoI1 = iil1ilMo14023I.mo12959Ll1().i1();
            UnconditionalFlowInfo unconditionalFlowInfoI12 = iil1ilMo14023I2.mo12959Ll1().i1();
            if (z5) {
                unconditionalFlowInfoMo12973li11.mo12952I1L11L(1);
            }
            if (z7) {
                unconditionalFlowInfoMo12973li112.mo12952I1L11L(1);
            }
            if (z4) {
                unconditionalFlowInfoI1.mo12952I1L11L(1);
            }
            if (z6) {
                unconditionalFlowInfoI12.mo12952I1L11L(1);
            }
            iil1ilM12949IiL = iIl1il.m12949IiL(unconditionalFlowInfoMo12973li11.mo12981(unconditionalFlowInfoMo12973li112), unconditionalFlowInfoI1.mo12981(unconditionalFlowInfoI12));
        }
        this.f32129l1LIiIl = c1187il.m924llI11I().m556LI1l(iil1ilM12949IiL);
        iil1ilM12949IiL.mo12952I1L11L(iM12953IIiI);
        return iil1ilM12949IiL;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: LIIl丨丨L */
    public boolean mo14148LIIlL(Lil lil, Lil lil2, AbstractC1188ili abstractC1188ili) {
        if (super.mo14148LIIlL(lil, lil2, abstractC1188ili)) {
            return true;
        }
        if (mo14037IL1iLI() && this.f32124LIL.mo14148LIIlL(lil, lil2, abstractC1188ili) && this.f17958i1i.mo14148LIIlL(lil, lil2, abstractC1188ili)) {
            return true;
        }
        return false;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(IL1Iii iL1Iii, C1187il c1187il) {
        if (iL1Iii.LIIIiI(this, c1187il)) {
            this.f17959iI1II.iI(iL1Iii, c1187il);
            this.f32124LIL.iI(iL1Iii, c1187il);
            this.f17958i1i.iI(iL1Iii, c1187il);
        }
        iL1Iii.m1430lIlii(this, c1187il);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨IlL1ll1 */
    public Lil mo14022IlL1ll1(C1187il c1187il) {
        boolean z;
        boolean z2;
        Lil lilL1ii1;
        iILLL1 iilll1;
        iILLL1 iilll12;
        iILLL1 iilll13;
        Lil lilM14940lIiI;
        Lil lilM14940lIiI2;
        ExpressionContext expressionContext;
        C3742il c3742ilLlliI = c1187il.llliI();
        long j = c1187il.m872IiL().f19110L11I;
        if (j >= 3211264) {
            z = true;
        } else {
            z = false;
        }
        if (j >= 3407872) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.f32130lili = z2;
        if (z2 && ((expressionContext = this.f17964II) == ExpressionContext.ASSIGNMENT_CONTEXT || expressionContext == ExpressionContext.INVOCATION_CONTEXT)) {
            this.f32124LIL.mo14038L(expressionContext);
            this.f32124LIL.mo14030IliLL1i(this.f17963ILlLl);
            this.f17958i1i.mo14038L(this.f17964II);
            this.f17958i1i.mo14030IliLL1i(this.f17963ILlLl);
        }
        iILLL1 iilll14 = this.f32221I1LI11;
        iILLL1 iilll15 = iILLL1.f32995IL1Iii;
        Lil lil = null;
        if (iilll14 != iilll15) {
            this.f32221I1LI11 = iilll15;
            ILL ill = this.f17959iI1II;
            ILil iLil = Lil.f18420IlL;
            Lil lilMo14134IiIi = ill.mo14134IiIi(c1187il, iLil);
            this.f17959iI1II.mo14083IillIi(c1187il, iLil, lilMo14134IiIi);
            ILL ill2 = this.f32124LIL;
            if (ill2 instanceof lIlii) {
                ill2.f18149lILiL |= 32;
            }
            this.f32126Ll = ill2.mo14022IlL1ll1(c1187il);
            ILL ill3 = this.f17958i1i;
            if (ill3 instanceof lIlii) {
                ill3.f18149lILiL |= 32;
            }
            Lil lilMo14022IlL1ll1 = ill3.mo14022IlL1ll1(c1187il);
            this.f17966i1iIiI = lilMo14022IlL1ll1;
            if (lilMo14134IiIi == null || this.f32126Ll == null || lilMo14022IlL1ll1 == null) {
                return null;
            }
        } else {
            if (this.f32126Ll.mo507llL1ii() == 65540) {
                this.f32126Ll = this.f32124LIL.mo14022IlL1ll1(c1187il);
            }
            if (this.f17966i1iIiI.mo507llL1ii() == 65540) {
                this.f17966i1iIiI = this.f17958i1i.mo14022IlL1ll1(c1187il);
            }
            Lil lil2 = this.f32126Ll;
            if (lil2 != null && lil2.Lil()) {
                Lil lil3 = this.f17966i1iIiI;
                if (lil3 == null || !lil3.Lil()) {
                    this.f32223LlIILI = null;
                    return null;
                }
            } else {
                this.f32223LlIILI = null;
                return null;
            }
        }
        if (mo14037IL1iLI()) {
            Lil lil4 = this.f17963ILlLl;
            if (lil4 != null && lil4.mo579iliiL(true)) {
                if (LIIIiI(c1187il, this.f17963ILlLl)) {
                    lil = this.f17963ILlLl;
                }
                this.f32223LlIILI = lil;
                return lil;
            }
            return new ILI1Ll(this);
        }
        Lil lilM14940lIiI3 = this.f32126Ll;
        Lil lilM14940lIiI4 = this.f17966i1iIiI;
        if (z && Lil.lIlIl(lilM14940lIiI3, lilM14940lIiI4)) {
            if (lilM14940lIiI3.ill1LI1l()) {
                if (lilM14940lIiI4.ill1LI1l()) {
                    LI11 li11 = Lil.f32458iIiII;
                    if (lilM14940lIiI3 == li11) {
                        lilM14940lIiI4 = c3742ilLlliI.m14940lIiI(lilM14940lIiI4);
                    } else if (lilM14940lIiI4 == li11) {
                        lilM14940lIiI3 = c3742ilLlliI.m14940lIiI(lilM14940lIiI3);
                    }
                } else {
                    if (lilM14940lIiI4.ill1LI1l()) {
                        lilM14940lIiI2 = lilM14940lIiI4;
                    } else {
                        lilM14940lIiI2 = c3742ilLlliI.m14940lIiI(lilM14940lIiI4);
                    }
                    if (lilM14940lIiI3.m14857iil1() && lilM14940lIiI2.m14857iil1()) {
                        lilM14940lIiI4 = lilM14940lIiI2;
                    } else if (lilM14940lIiI3 != Lil.f32458iIiII) {
                        lilM14940lIiI4 = c3742ilLlliI.m14940lIiI(lilM14940lIiI4);
                    }
                }
            } else if (lilM14940lIiI4.ill1LI1l()) {
                if (lilM14940lIiI3.ill1LI1l()) {
                    lilM14940lIiI = lilM14940lIiI3;
                } else {
                    lilM14940lIiI = c3742ilLlliI.m14940lIiI(lilM14940lIiI3);
                }
                if (lilM14940lIiI.m14857iil1() && lilM14940lIiI4.m14857iil1()) {
                    lilM14940lIiI3 = lilM14940lIiI;
                } else if (lilM14940lIiI4 != Lil.f32458iIiII) {
                    lilM14940lIiI3 = c3742ilLlliI.m14940lIiI(lilM14940lIiI3);
                }
            } else {
                Lil lilM14940lIiI5 = c3742ilLlliI.m14940lIiI(lilM14940lIiI3);
                Lil lilM14940lIiI6 = c3742ilLlliI.m14940lIiI(lilM14940lIiI4);
                if (lilM14940lIiI5.m14857iil1() && lilM14940lIiI6.m14857iil1()) {
                    lilM14940lIiI3 = lilM14940lIiI5;
                    lilM14940lIiI4 = lilM14940lIiI6;
                }
            }
        }
        iILLL1 iilll16 = this.f17959iI1II.f32221I1LI11;
        if (iilll16 != iilll15 && (iilll12 = this.f32124LIL.f32221I1LI11) != iilll15 && (iilll13 = this.f17958i1i.f32221I1LI11) != iilll15) {
            if (!iilll16.IL1Iii()) {
                iilll12 = iilll13;
            }
            this.f32221I1LI11 = iilll12;
        }
        if (Lil.m14849iI1iI(lilM14940lIiI3, lilM14940lIiI4)) {
            this.f32124LIL.mo14083IillIi(c1187il, lilM14940lIiI3, this.f32126Ll);
            this.f17958i1i.mo14083IillIi(c1187il, lilM14940lIiI4, this.f17966i1iIiI);
            if (Lil.m14849iI1iI(lilM14940lIiI3, Lil.f18420IlL)) {
                this.f17962I1IlL = this.f32124LIL.lIlIl();
                iILLL1 iilll1LIlIl = this.f17958i1i.lIlIl();
                this.f32128l11IL = iilll1LIlIl;
                iILLL1 iilll17 = this.f17962I1IlL;
                if (iilll17 != iilll15 && iilll1LIlIl != iilll15 && iilll17.IL1Iii() == this.f32128l11IL.IL1Iii()) {
                    this.f17957Ill = this.f17962I1IlL;
                } else {
                    iILLL1 iilll1LIlIl2 = this.f17959iI1II.lIlIl();
                    if (iilll1LIlIl2 != iilll15) {
                        if (iilll1LIlIl2.IL1Iii()) {
                            iilll1 = this.f17962I1IlL;
                        } else {
                            iilll1 = this.f32128l11IL;
                        }
                        this.f17957Ill = iilll1;
                    }
                }
            }
            Lil lilM14621ILl = NullAnnotationMatching.m14621ILl(lilM14940lIiI3, lilM14940lIiI4);
            this.f32223LlIILI = lilM14621ILl;
            return lilM14621ILl;
        }
        if (lilM14940lIiI3.m14857iil1() && lilM14940lIiI4.m14857iil1()) {
            ILil iLil2 = Lil.f18422i1iIiI;
            if (!Lil.m14849iI1iI(lilM14940lIiI3, iLil2) || !Lil.m14849iI1iI(lilM14940lIiI4, Lil.f32461lili)) {
                ILil iLil3 = Lil.f32461lili;
                if (!Lil.m14849iI1iI(lilM14940lIiI3, iLil3) || !Lil.m14849iI1iI(lilM14940lIiI4, iLil2)) {
                    if ((Lil.m14849iI1iI(lilM14940lIiI3, iLil2) || Lil.m14849iI1iI(lilM14940lIiI3, iLil3) || Lil.m14849iI1iI(lilM14940lIiI3, Lil.f32455Il1)) && Lil.m14849iI1iI(lilM14940lIiI4, Lil.f32457Ll) && this.f17958i1i.L1ii1(lilM14940lIiI4, lilM14940lIiI3)) {
                        this.f32124LIL.mo14083IillIi(c1187il, lilM14940lIiI3, this.f32126Ll);
                        this.f17958i1i.mo14083IillIi(c1187il, lilM14940lIiI3, this.f17966i1iIiI);
                        this.f32223LlIILI = lilM14940lIiI3;
                        return lilM14940lIiI3;
                    }
                    if ((Lil.m14849iI1iI(lilM14940lIiI4, iLil2) || Lil.m14849iI1iI(lilM14940lIiI4, iLil3) || Lil.m14849iI1iI(lilM14940lIiI4, Lil.f32455Il1)) && Lil.m14849iI1iI(lilM14940lIiI3, Lil.f32457Ll) && this.f32124LIL.L1ii1(lilM14940lIiI3, lilM14940lIiI4)) {
                        this.f32124LIL.mo14083IillIi(c1187il, lilM14940lIiI4, this.f32126Ll);
                        this.f17958i1i.mo14083IillIi(c1187il, lilM14940lIiI4, this.f17966i1iIiI);
                        this.f32223LlIILI = lilM14940lIiI4;
                        return lilM14940lIiI4;
                    }
                    if (ILil.m14762IlLLl(lilM14940lIiI3.f18423lilIL, 10) && ILil.m14762IlLLl(lilM14940lIiI4.f18423lilIL, 10)) {
                        ILL ill4 = this.f32124LIL;
                        ILil iLil4 = Lil.f32457Ll;
                        ill4.mo14083IillIi(c1187il, iLil4, this.f32126Ll);
                        this.f17958i1i.mo14083IillIi(c1187il, iLil4, this.f17966i1iIiI);
                        this.f32223LlIILI = iLil4;
                        return iLil4;
                    }
                    if (ILil.m14762IlLLl(lilM14940lIiI3.f18423lilIL, 7) && ILil.m14762IlLLl(lilM14940lIiI4.f18423lilIL, 7)) {
                        ILL ill5 = this.f32124LIL;
                        ILil iLil5 = Lil.f32459iLl;
                        ill5.mo14083IillIi(c1187il, iLil5, this.f32126Ll);
                        this.f17958i1i.mo14083IillIi(c1187il, iLil5, this.f17966i1iIiI);
                        this.f32223LlIILI = iLil5;
                        return iLil5;
                    }
                    if (ILil.m14762IlLLl(lilM14940lIiI3.f18423lilIL, 9) && ILil.m14762IlLLl(lilM14940lIiI4.f18423lilIL, 9)) {
                        ILL ill6 = this.f32124LIL;
                        ILil iLil6 = Lil.f18421ilILI;
                        ill6.mo14083IillIi(c1187il, iLil6, this.f32126Ll);
                        this.f17958i1i.mo14083IillIi(c1187il, iLil6, this.f17966i1iIiI);
                        this.f32223LlIILI = iLil6;
                        return iLil6;
                    }
                    ILL ill7 = this.f32124LIL;
                    ILil iLil7 = Lil.f32460iii;
                    ill7.mo14083IillIi(c1187il, iLil7, this.f32126Ll);
                    this.f17958i1i.mo14083IillIi(c1187il, iLil7, this.f17966i1iIiI);
                    this.f32223LlIILI = iLil7;
                    return iLil7;
                }
            }
            ILL ill8 = this.f32124LIL;
            ILil iLil8 = Lil.f32461lili;
            ill8.mo14083IillIi(c1187il, iLil8, this.f32126Ll);
            this.f17958i1i.mo14083IillIi(c1187il, iLil8, this.f17966i1iIiI);
            this.f32223LlIILI = iLil8;
            return iLil8;
        }
        if (lilM14940lIiI3.ill1LI1l() && lilM14940lIiI3 != Lil.f32458iIiII) {
            if (z) {
                lilM14940lIiI3 = c3742ilLlliI.m14940lIiI(lilM14940lIiI3);
            } else {
                c1187il.mo559IlL1ll1().m16152ILI(this, lilM14940lIiI3, lilM14940lIiI4);
                return null;
            }
        }
        if (lilM14940lIiI4.ill1LI1l() && lilM14940lIiI4 != Lil.f32458iIiII) {
            if (z) {
                lilM14940lIiI4 = c3742ilLlliI.m14940lIiI(lilM14940lIiI4);
            } else {
                c1187il.mo559IlL1ll1().m16152ILI(this, lilM14940lIiI3, lilM14940lIiI4);
                return null;
            }
        }
        if (z) {
            LI11 li112 = Lil.f32458iIiII;
            if (lilM14940lIiI3 == li112) {
                lilL1ii1 = lilM14940lIiI4;
            } else if (lilM14940lIiI4 == li112) {
                lilL1ii1 = lilM14940lIiI3;
            } else {
                lilL1ii1 = c1187il.L1ii1(new Lil[]{lilM14940lIiI3, lilM14940lIiI4});
            }
            if (lilL1ii1 != null) {
                this.f32124LIL.mo14083IillIi(c1187il, lilL1ii1, this.f32126Ll);
                this.f17958i1i.mo14083IillIi(c1187il, lilL1ii1, this.f17966i1iIiI);
                Lil lilMo773LLlI1 = lilL1ii1.mo773LLlI1(c1187il, this.f32219ilIlIiI, this.f32218ILiL);
                this.f32223LlIILI = lilMo773LLlI1;
                return lilMo773LLlI1;
            }
        } else {
            if (lilM14940lIiI4.Liil1L1l(lilM14940lIiI3)) {
                this.f32124LIL.mo14083IillIi(c1187il, lilM14940lIiI3, this.f32126Ll);
                this.f17958i1i.mo14083IillIi(c1187il, lilM14940lIiI3, this.f17966i1iIiI);
                this.f32223LlIILI = lilM14940lIiI3;
                return lilM14940lIiI3;
            }
            if (lilM14940lIiI3.Liil1L1l(lilM14940lIiI4)) {
                this.f32124LIL.mo14083IillIi(c1187il, lilM14940lIiI4, this.f32126Ll);
                this.f17958i1i.mo14083IillIi(c1187il, lilM14940lIiI4, this.f17966i1iIiI);
                this.f32223LlIILI = lilM14940lIiI4;
                return lilM14940lIiI4;
            }
        }
        c1187il.mo559IlL1ll1().m16152ILI(this, lilM14940lIiI3, lilM14940lIiI4);
        return null;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨i */
    public boolean mo14039i(Lil lil, AbstractC1188ili abstractC1188ili) {
        if (mo14037IL1iLI()) {
            if (this.f32124LIL.mo14027IL11L(lil, abstractC1188ili) || this.f32124LIL.mo14039i(lil, abstractC1188ili)) {
                if (!this.f17958i1i.mo14027IL11L(lil, abstractC1188ili) && !this.f17958i1i.mo14039i(lil, abstractC1188ili)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return super.mo14039i(lil, abstractC1188ili);
    }
}
