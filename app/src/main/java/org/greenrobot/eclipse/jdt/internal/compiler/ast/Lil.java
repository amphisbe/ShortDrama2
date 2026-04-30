package org.greenrobot.eclipse.jdt.internal.compiler.ast;

import Il1iLLi.C1187il;
import Il1iLLi.IIiI;
import lLL.i11LL;
import lLL.i1I1I1l;
import lLL.iIl1il;
import org.greenrobot.eclipse.jdt.internal.compiler.flow.UnconditionalFlowInfo;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.lIiI;
import p178lLIL.IiL;
import p185lil.C3706ILl;
import p18811.iILLL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class Lil extends L111 {

    /* JADX INFO: renamed from: I1LI11, reason: collision with root package name */
    public I11li1 f32256I1LI11;

    /* JADX INFO: renamed from: I1l丨, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil f18182I1l;

    /* JADX INFO: renamed from: I丨ll丨, reason: contains not printable characters */
    public C1187il f18183Ill;

    /* JADX INFO: renamed from: LIIiL, reason: collision with root package name */
    public ILL f32257LIIiL;

    /* JADX INFO: renamed from: LIL, reason: collision with root package name */
    public p178lLIL.I1I f32258LIL;

    /* JADX INFO: renamed from: LlIILI, reason: collision with root package name */
    public L111 f32260LlIILI;

    /* JADX INFO: renamed from: ii1IlLLL, reason: collision with root package name */
    public int f32261ii1IlLLL;

    /* JADX INFO: renamed from: i丨1i, reason: contains not printable characters */
    public p178lLIL.I1I f18184i1i;

    /* JADX INFO: renamed from: i丨I1丨II, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil f18185iI1II;

    /* JADX INFO: renamed from: l11IL, reason: collision with root package name */
    public IIiI f32262l11IL;

    /* JADX INFO: renamed from: 丨I1IlL, reason: contains not printable characters */
    public IIiI f18186I1IlL;

    /* JADX INFO: renamed from: 丨Lii, reason: contains not printable characters */
    public IIiI f18187Lii;

    /* JADX INFO: renamed from: l丨Il丨iI, reason: contains not printable characters */
    public static final char[] f18180lIliI = " iterator".toCharArray();

    /* JADX INFO: renamed from: IL丨i, reason: contains not printable characters */
    public static final char[] f18178ILi = " index".toCharArray();

    /* JADX INFO: renamed from: li丨丨lIL丨, reason: contains not printable characters */
    public static final char[] f18179lilIL = " collection".toCharArray();

    /* JADX INFO: renamed from: 丨IL丨lLl, reason: contains not printable characters */
    public static final char[] f18181ILlLl = " max".toCharArray();

    /* JADX INFO: renamed from: liliiL1, reason: collision with root package name */
    public int f32264liliiL1 = -1;

    /* JADX INFO: renamed from: Ll11LL11, reason: collision with root package name */
    public int f32259Ll11LL11 = -1;

    /* JADX INFO: renamed from: l1LIiIl, reason: collision with root package name */
    public int f32263l1LIiIl = -1;

    /* JADX INFO: renamed from: l丨, reason: contains not printable characters */
    public static org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil m14567l(C1187il c1187il, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil) {
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArrMo636iiLL;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2;
        if (lil == null) {
            return null;
        }
        boolean z = c1187il.m872IiL().f32964ILL == 3145728;
        if (lil.LI11() && (lil2 = ((Il1iLLi.iIi1) lil).f18430Lilil) != null && lil2.I1IILIIL()) {
            lil = lil2;
        }
        if (lil.I1IILIIL()) {
            return ((org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii) lil).m14732IlLLl();
        }
        if (!(lil instanceof AbstractC3741ILl)) {
            return null;
        }
        AbstractC3741ILl abstractC3741ILl = (AbstractC3741ILl) lil;
        AbstractC3741ILl abstractC3741ILlM14860li11 = abstractC3741ILl.m14860li11(38, false);
        if (abstractC3741ILlM14860li11 == null && z) {
            abstractC3741ILlM14860li11 = abstractC3741ILl.m14860li11(59, false);
        }
        if (abstractC3741ILlM14860li11 == null) {
            return null;
        }
        int iMo507llL1ii = abstractC3741ILlM14860li11.mo507llL1ii();
        if (iMo507llL1ii == 260) {
            lilArrMo636iiLL = ((lIiI) abstractC3741ILlM14860li11).f18586LlI1;
        } else {
            if (iMo507llL1ii == 1028) {
                return c1187il.lL();
            }
            if (iMo507llL1ii != 2052) {
                return null;
            }
            lilArrMo636iiLL = abstractC3741ILlM14860li11.mo636iiLL();
        }
        if (lilArrMo636iiLL.length != 1) {
            return null;
        }
        return lilArrMo636iiLL[0];
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    public boolean ill1LI1l() {
        return false;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: I丨 */
    public iIl1il mo14023I(C1187il c1187il, i11LL i11ll, iIl1il iil1il) {
        UnconditionalFlowInfo unconditionalFlowInfo;
        C1187il c1187il2;
        IIiI iIiI;
        iIl1il iil1ilMo12959Ll1;
        UnconditionalFlowInfo unconditionalFlowInfoMo12981;
        this.f32258LIL = new p178lLIL.I1I();
        this.f18184i1i = new p178lLIL.I1I();
        int i = (iil1il.m12953IIiI() & 3) != 0 ? 1 : 0;
        iIl1il iil1ilMo14023I = this.f32256I1LI11.mo14023I(this.f18183Ill, i11ll, iil1il);
        iIl1il iil1ilMo14023I2 = this.f32257LIIiL.mo14023I(this.f18183Ill, i11ll, iil1ilMo14023I.mo12961L11I());
        this.f32257LIIiL.LIlLi(c1187il, i11ll, iil1ilMo14023I2.mo12961L11I(), 1);
        IIiI iIiI2 = this.f32256I1LI11.f18146I1IlL;
        iil1ilMo14023I2.LL1IL(iIiI2);
        this.f32259Ll11LL11 = c1187il.m924llI11I().m556LI1l(iil1ilMo14023I2);
        i1I1I1l i1i1i1l = new i1I1I1l(i11ll, iil1ilMo14023I, this, this.f32258LIL, this.f18184i1i, this.f18183Ill, true);
        UnconditionalFlowInfo unconditionalFlowInfoMo12956L11 = iil1ilMo14023I2.mo12956L11();
        unconditionalFlowInfoMo12956L11.mo12978(iIiI2);
        if (c1187il.m872IiL().f19117iiIIi11) {
            unconditionalFlowInfo = unconditionalFlowInfoMo12956L11;
            c1187il2 = c1187il;
            iIiI = iIiI2;
            int iIlil = NullAnnotationMatching.Ilil(c1187il2, i11ll, iIiI, null, NullAnnotationMatching.Lil(this.f18185iI1II), this.f32257LIIiL, this.f18185iI1II);
            if ((iIiI.f473ILlLl.f18424ILlLl & 2) == 0) {
                unconditionalFlowInfo.llI(iIiI, iIlil);
            }
        } else {
            unconditionalFlowInfo = unconditionalFlowInfoMo12956L11;
            c1187il2 = c1187il;
            iIiI = iIiI2;
        }
        L111 l111 = this.f32260LlIILI;
        if (l111 == null || (l111.mo14092i1I1I1l() && c1187il2.m872IiL().f19115iILLL1 <= 3080192)) {
            iil1ilMo12959Ll1 = iil1ilMo14023I2.mo12959Ll1();
            L111 l1112 = this.f32260LlIILI;
            if ((l1112 instanceof C3706ILl) && !l1112.mo14092i1I1I1l()) {
                this.f18183Ill.illl(unconditionalFlowInfo, i1i1i1l, null, null);
            }
            unconditionalFlowInfoMo12981 = unconditionalFlowInfo;
        } else {
            if (this.f32260LlIILI.lL(unconditionalFlowInfo, this.f18183Ill, i, true) < 2) {
                unconditionalFlowInfoMo12981 = this.f32260LlIILI.mo14023I(this.f18183Ill, i1i1i1l, unconditionalFlowInfo).mo12973li11();
                if (this.f32260LlIILI instanceof C3706ILl) {
                    Ll1.lIlIl(this.f32256I1LI11);
                    this.f18183Ill.illl(unconditionalFlowInfoMo12981, i1i1i1l, null, null);
                }
            } else {
                unconditionalFlowInfoMo12981 = unconditionalFlowInfo;
            }
            iil1ilMo12959Ll1 = iil1ilMo14023I.mo12973li11().IL1Iii(iil1ilMo14023I2.mo12959Ll1());
            int i2 = unconditionalFlowInfoMo12981.f31128IL1Iii;
            UnconditionalFlowInfo unconditionalFlowInfo2 = i1i1i1l.f16954Ill;
            if ((i2 & unconditionalFlowInfo2.f31128IL1Iii & 1) != 0) {
                this.f18184i1i = null;
            } else {
                unconditionalFlowInfoMo12981 = unconditionalFlowInfoMo12981.mo12981(unconditionalFlowInfo2);
                i1i1i1l.m12988LlIl(this.f18183Ill, unconditionalFlowInfoMo12981);
                iil1ilMo12959Ll1.I1I(unconditionalFlowInfoMo12981);
            }
        }
        L111 l1113 = this.f32260LlIILI;
        boolean z = l1113 == null || l1113.mo14092i1I1I1l() || (this.f32260LlIILI.f18149lILiL & 1) != 0;
        int i3 = this.f32261ii1IlLLL;
        if (i3 != 0) {
            if (i3 == 1 || i3 == 2) {
                this.f18186I1IlL.f21556Il1 = 1;
            }
        } else if (!z || iIiI.f21560lili != -1) {
            this.f32262l11IL.f21556Il1 = 1;
            if (this.f18184i1i != null) {
                this.f18186I1IlL.f21556Il1 = 1;
                this.f18187Lii.f21556Il1 = 1;
            }
        }
        i1i1i1l.m12984IIiI(c1187il2, unconditionalFlowInfoMo12981);
        if (i1i1i1l.LLL()) {
            iIl1il iil1ilMo12961L11I = iil1ilMo14023I.mo12961L11I();
            if (this.f18184i1i != null) {
                iil1ilMo12961L11I = iil1ilMo12961L11I.mo12981(iil1ilMo12961L11I.mo12973li11().ILil(unconditionalFlowInfoMo12981).i1());
            }
            i1i1i1l.m12985ILLIi(iil1ilMo12961L11I);
        }
        iIl1il iil1ilIL1Iii = i1i1i1l.f16952iI1II;
        if ((iil1ilIL1Iii.f31128IL1Iii & 3) == 0) {
            iil1ilIL1Iii = iil1ilMo14023I.IL1Iii(iil1ilIL1Iii);
        }
        UnconditionalFlowInfo unconditionalFlowInfoM12950LIll = iIl1il.m12950LIll(iil1ilIL1Iii, false, iil1ilMo12959Ll1, false, true);
        unconditionalFlowInfoM12950LIll.mo12972lliiI1(this.f32256I1LI11.f18146I1IlL);
        this.f32263l1LIiIl = c1187il2.m924llI11I().m556LI1l(unconditionalFlowInfoM12950LIll);
        return unconditionalFlowInfoM12950LIll;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    public void LI11(C1187il c1187il, IiL iiL) {
        if ((this.f18149lILiL & Integer.MIN_VALUE) == 0) {
            return;
        }
        int i = iiL.f31764I11L;
        L111 l111 = this.f32260LlIILI;
        boolean z = l111 == null || l111.mo14092i1I1I1l() || (this.f32260LlIILI.f18149lILiL & 1) != 0;
        if (z && this.f32256I1LI11.f18146I1IlL.f21560lili == -1 && this.f32261ii1IlLLL == 0) {
            this.f32257LIIiL.mo14025ILI(this.f18183Ill, iiL, false);
            iiL.ill1LI1l(this.f18183Ill);
            int i2 = this.f32263l1LIiIl;
            if (i2 != -1) {
                iiL.LIIL(c1187il, i2);
                iiL.mo13726IL(c1187il, this.f32263l1LIiIl);
            }
            iiL.m13849LlI1(i, this.f32219ilIlIiI);
            return;
        }
        int i3 = this.f32261ii1IlLLL;
        if (i3 == 0) {
            this.f32257LIIiL.mo14025ILI(this.f18183Ill, iiL, true);
            iiL.m138261L1il(this.f32262l11IL, true);
            iiL.mo13819lLi1LL(this.f32262l11IL);
            if (this.f18184i1i != null) {
                iiL.m13816llL1ii();
                iiL.m138261L1il(this.f18187Lii, false);
                iiL.mo13819lLi1LL(this.f18187Lii);
                iiL.Ili();
                iiL.m138261L1il(this.f18186I1IlL, false);
                iiL.mo13819lLi1LL(this.f18186I1IlL);
            }
        } else if (i3 == 1 || i3 == 2) {
            this.f32257LIIiL.mo14025ILI(this.f18183Ill, iiL, true);
            iiL.m13867lilI(this.f18182I1l);
            iiL.m138261L1il(this.f18186I1IlL, false);
            iiL.mo13819lLi1LL(this.f18186I1IlL);
        }
        p178lLIL.I1I i1i = new p178lLIL.I1I(iiL);
        i1i.f17530lLi1LL |= 2;
        p178lLIL.I1I i1i2 = new p178lLIL.I1I(iiL);
        i1i2.f17530lLi1LL |= 2;
        this.f32258LIL.m13697iILLL1(iiL);
        p178lLIL.I1I i1i3 = this.f18184i1i;
        if (i1i3 == null) {
            i1i2.mo13696L11I();
            int i4 = iiL.f31764I11L;
            int i5 = this.f32261ii1IlLLL;
            if (i5 == 0) {
                iiL.m13816llL1ii();
                iiL.lILi1lLl(this.f32258LIL);
            } else if (i5 == 1 || i5 == 2) {
                iiL.m13791i1i(this.f18186I1IlL);
                iiL.m13751LiI1();
                iiL.lILi1lLl(this.f32258LIL);
            }
            iiL.m13849LlI1(i4, this.f32256I1LI11.f32219ilIlIiI);
        } else {
            i1i3.m13697iILLL1(iiL);
            this.f18184i1i.f17530lLi1LL |= 2;
            iiL.i1iL1(i1i2);
        }
        i1i.mo13696L11I();
        int i6 = this.f32261ii1IlLLL;
        if (i6 != 0) {
            if (i6 == 1 || i6 == 2) {
                iiL.m13791i1i(this.f18186I1IlL);
                iiL.I1Iili1();
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = this.f32256I1LI11.f18146I1IlL.f473ILlLl;
                if (lil.f18423lilIL != 1) {
                    if (this.f32264liliiL1 != -1) {
                        iiL.m13882LLlI1(this.f18185iI1II);
                        iiL.m13702I11IIi(this.f32264liliiL1);
                    } else {
                        iiL.m13882LLlI1(lil);
                    }
                }
                IIiI iIiI = this.f32256I1LI11.f18146I1IlL;
                if (iIiI.f21560lili == -1) {
                    int i7 = iIiI.f473ILlLl.f18423lilIL;
                    if (i7 == 7 || i7 == 8) {
                        iiL.m13828I();
                    } else {
                        iiL.m13862l();
                    }
                } else {
                    iiL.m138261L1il(iIiI, false);
                    iiL.m13768iILLL1(this.f32256I1LI11.f18146I1IlL);
                    int i8 = this.f32259Ll11LL11;
                    if (i8 != -1) {
                        iiL.mo13726IL(c1187il, i8);
                    }
                }
            }
        } else if (this.f32256I1LI11.f18146I1IlL.f21560lili != -1) {
            iiL.m13791i1i(this.f32262l11IL);
            if (this.f18184i1i == null) {
                iiL.Ili();
            } else {
                iiL.m13791i1i(this.f18186I1IlL);
            }
            iiL.Lil(this.f18185iI1II.f18423lilIL);
            int i9 = this.f32264liliiL1;
            if (i9 != -1) {
                iiL.m13702I11IIi(i9);
            }
            iiL.m138261L1il(this.f32256I1LI11.f18146I1IlL, false);
            iiL.m13768iILLL1(this.f32256I1LI11.f18146I1IlL);
            int i10 = this.f32259Ll11LL11;
            if (i10 != -1) {
                iiL.mo13726IL(c1187il, i10);
            }
        }
        if (!z) {
            this.f32260LlIILI.LI11(this.f18183Ill, iiL);
        }
        iiL.m13868lilli(this.f32256I1LI11.f18146I1IlL);
        int i11 = this.f32259Ll11LL11;
        if (i11 != -1) {
            iiL.LIIL(c1187il, i11);
        }
        p178lLIL.I1I i1i4 = this.f18184i1i;
        if (i1i4 != null) {
            i1i4.mo13696L11I();
            int i12 = iiL.f31764I11L;
            int i13 = this.f32261ii1IlLLL;
            if (i13 == 0) {
                if (!z || this.f32256I1LI11.f18146I1IlL.f21560lili >= 0) {
                    iiL.m13878I11(this.f18186I1IlL.f21560lili, 1);
                }
                i1i2.mo13696L11I();
                iiL.m13791i1i(this.f18186I1IlL);
                iiL.m13791i1i(this.f18187Lii);
                iiL.Li1iLi(i1i);
            } else if (i13 == 1 || i13 == 2) {
                i1i2.mo13696L11I();
                iiL.m13791i1i(this.f18186I1IlL);
                iiL.m13751LiI1();
                iiL.m138751(i1i);
            }
            iiL.m13849LlI1(i12, this.f32256I1LI11.f32219ilIlIiI);
        }
        int i14 = this.f32261ii1IlLLL;
        if (i14 == 0) {
            iiL.m13868lilli(this.f18186I1IlL);
            iiL.m13868lilli(this.f18187Lii);
            iiL.m13868lilli(this.f32262l11IL);
        } else if (i14 == 1 || i14 == 2) {
            iiL.m13868lilli(this.f18186I1IlL);
        }
        iiL.ill1LI1l(this.f18183Ill);
        int i15 = this.f32263l1LIiIl;
        if (i15 != -1) {
            iiL.LIIL(c1187il, i15);
            iiL.mo13726IL(c1187il, this.f32263l1LIiIl);
        }
        this.f32258LIL.mo13696L11I();
        iiL.m13849LlI1(i, this.f32219ilIlIiI);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: i丨ILiiLl */
    public void mo14051iILiiLl(C1187il c1187il) {
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArrMo636iiLL;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil;
        C1187il c1187il2 = new C1187il(c1187il);
        this.f18183Ill = c1187il2;
        c1187il2.f21684LlLI1 = this;
        this.f32256I1LI11.mo14051iILiiLl(c1187il2);
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilM14504iLiLI = this.f32256I1LI11.f17850Ill.f32223LlIILI;
        ILL ill = this.f32257LIIiL;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii iL1IiiM903lIiI = null;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilMo14022IlL1ll1 = ill == null ? null : ill.mo14022IlL1ll1(c1187il);
        if (this.f32256I1LI11.m14503iI1L1Ll(c1187il)) {
            if (this.f32256I1LI11.f17850Ill.l1L() > 0 || this.f32256I1LI11.f17850Ill.LIlIlIL() > 0) {
                c1187il.mo559IlL1ll1().m16174L1LlII(this.f32256I1LI11);
            }
            if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f32458iIiII, lilMo14022IlL1ll1)) {
                c1187il.mo559IlL1ll1().m16258iILl(this.f32256I1LI11);
            } else if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f18419Il1Ll1, lilMo14022IlL1ll1)) {
                c1187il.mo559IlL1ll1().m15960LLlIl(this.f32256I1LI11);
            }
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilM14567l = m14567l(this.f18183Ill, lilMo14022IlL1ll1);
            lilM14504iLiLI = lilM14567l == null ? lilMo14022IlL1ll1 : this.f32256I1LI11.m14504iLiLI(lilM14567l);
            IIiI iIiI = this.f32256I1LI11.f18146I1IlL;
            if (iIiI != null && iIiI.Lil()) {
                this.f32256I1LI11.m14502Li1IL1(this.f18183Ill);
            }
        }
        if (lilM14504iLiLI != null && lilMo14022IlL1ll1 != null) {
            boolean z = this.f18183Ill.m872IiL().f32964ILL == 3145728;
            if (lilMo14022IlL1ll1.LI11() && (lil = ((Il1iLLi.iIi1) lilMo14022IlL1ll1).f18430Lilil) != null && lil.I1IILIIL()) {
                lilMo14022IlL1ll1 = lil;
            }
            if (lilMo14022IlL1ll1.I1IILIIL()) {
                this.f32261ii1IlLLL = 0;
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilM14732IlLLl = ((org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii) lilMo14022IlL1ll1).m14732IlLLl();
                this.f18185iI1II = lilM14732IlLLl;
                if (!lilM14732IlLLl.Liil1L1l(lilM14504iLiLI) && !this.f18183Ill.LIlLi(this.f18185iI1II, lilM14504iLiLI)) {
                    this.f18183Ill.mo559IlL1ll1().m16155Ii(this.f32257LIIiL, this.f18185iI1II, lilM14504iLiLI);
                } else if (this.f18185iI1II.LIiiILi(lilM14504iLiLI)) {
                    this.f18183Ill.mo559IlL1ll1().I11ill(this.f32257LIIiL, this.f18185iI1II, lilM14504iLiLI);
                }
                int i = this.f18185iI1II.f18423lilIL;
                if (lilM14504iLiLI.ill1LI1l()) {
                    this.f32257LIIiL.mo14083IillIi(this.f18183Ill, lilMo14022IlL1ll1, lilMo14022IlL1ll1);
                    if (this.f18185iI1II.ill1LI1l()) {
                        this.f32264liliiL1 = (lilM14504iLiLI.f18423lilIL << 4) + i;
                    } else {
                        int i2 = this.f18183Ill.llliI().m14940lIiI(this.f18185iI1II).f18423lilIL;
                        this.f32264liliiL1 = 1024;
                        if (lilM14504iLiLI.ill1LI1l()) {
                            this.f32264liliiL1 |= (lilM14504iLiLI.f18423lilIL << 4) + i2;
                            this.f18183Ill.mo559IlL1ll1().iI(this.f32257LIIiL, this.f18185iI1II, lilM14504iLiLI);
                        }
                    }
                } else if (this.f18185iI1II.ill1LI1l()) {
                    this.f32257LIIiL.mo14083IillIi(this.f18183Ill, lilMo14022IlL1ll1, lilMo14022IlL1ll1);
                    int i3 = this.f18183Ill.llliI().m14940lIiI(this.f18185iI1II).f18423lilIL;
                    this.f32264liliiL1 = (i << 4) | 512 | i;
                    this.f18183Ill.mo559IlL1ll1().iI(this.f32257LIIiL, this.f18185iI1II, lilM14504iLiLI);
                } else {
                    iL1IiiM903lIiI = c1187il.m903lIiI(lilM14504iLiLI, 1);
                    this.f32257LIIiL.mo14083IillIi(this.f18183Ill, iL1IiiM903lIiI, lilMo14022IlL1ll1);
                }
            } else if (lilMo14022IlL1ll1 instanceof AbstractC3741ILl) {
                AbstractC3741ILl abstractC3741ILl = (AbstractC3741ILl) lilMo14022IlL1ll1;
                AbstractC3741ILl abstractC3741ILlM14860li11 = abstractC3741ILl.m14860li11(38, false);
                if (abstractC3741ILlM14860li11 == null && z) {
                    abstractC3741ILlM14860li11 = abstractC3741ILl.m14860li11(59, false);
                }
                if (abstractC3741ILlM14860li11 != null) {
                    org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilMo569I1L11L = lilMo14022IlL1ll1.mo569I1L11L();
                    this.f18182I1l = lilMo569I1L11L;
                    if (z) {
                        if (((AbstractC3741ILl) lilMo569I1L11L).m14860li11(59, false) == null) {
                            this.f18182I1l = abstractC3741ILlM14860li11;
                            this.f32257LIIiL.mo14083IillIi(this.f18183Ill, abstractC3741ILlM14860li11, lilMo14022IlL1ll1);
                        } else {
                            this.f32257LIIiL.mo14083IillIi(this.f18183Ill, lilMo14022IlL1ll1, lilMo14022IlL1ll1);
                        }
                    } else if (((AbstractC3741ILl) lilMo569I1L11L).m14860li11(38, false) == null) {
                        this.f18182I1l = abstractC3741ILlM14860li11;
                        this.f32257LIIiL.mo14083IillIi(this.f18183Ill, abstractC3741ILlM14860li11, lilMo14022IlL1ll1);
                    } else {
                        this.f32257LIIiL.mo14083IillIi(this.f18183Ill, lilMo14022IlL1ll1, lilMo14022IlL1ll1);
                    }
                    int iMo507llL1ii = abstractC3741ILlM14860li11.mo507llL1ii();
                    if (iMo507llL1ii == 260) {
                        lilArrMo636iiLL = ((lIiI) abstractC3741ILlM14860li11).f18586LlI1;
                    } else if (iMo507llL1ii == 1028) {
                        this.f32261ii1IlLLL = 1;
                        AbstractC3741ILl abstractC3741ILlLL = this.f18183Ill.lL();
                        this.f18185iI1II = abstractC3741ILlLL;
                        if (!abstractC3741ILlLL.Liil1L1l(lilM14504iLiLI) && !this.f18183Ill.LIlLi(this.f18185iI1II, lilM14504iLiLI)) {
                            this.f18183Ill.mo559IlL1ll1().m16155Ii(this.f32257LIIiL, this.f18185iI1II, lilM14504iLiLI);
                        }
                    } else if (iMo507llL1ii == 2052) {
                        lilArrMo636iiLL = abstractC3741ILlM14860li11.mo636iiLL();
                    }
                    if (lilArrMo636iiLL.length == 1) {
                        this.f32261ii1IlLLL = 2;
                        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2 = lilArrMo636iiLL[0];
                        this.f18185iI1II = lil2;
                        if (!lil2.Liil1L1l(lilM14504iLiLI) && !this.f18183Ill.LIlLi(this.f18185iI1II, lilM14504iLiLI)) {
                            this.f18183Ill.mo559IlL1ll1().m16155Ii(this.f32257LIIiL, this.f18185iI1II, lilM14504iLiLI);
                        } else if (this.f18185iI1II.LIiiILi(lilM14504iLiLI)) {
                            this.f18183Ill.mo559IlL1ll1().I11ill(this.f32257LIIiL, this.f18185iI1II, lilM14504iLiLI);
                        }
                        int i4 = this.f18185iI1II.f18423lilIL;
                        if (lilM14504iLiLI.ill1LI1l()) {
                            if (this.f18185iI1II.ill1LI1l()) {
                                this.f32264liliiL1 = (lilM14504iLiLI.f18423lilIL << 4) + i4;
                            } else {
                                int i5 = this.f18183Ill.llliI().m14940lIiI(this.f18185iI1II).f18423lilIL;
                                this.f32264liliiL1 = 1024;
                                if (lilM14504iLiLI.ill1LI1l()) {
                                    this.f32264liliiL1 |= (lilM14504iLiLI.f18423lilIL << 4) + i5;
                                }
                            }
                        } else if (this.f18185iI1II.ill1LI1l()) {
                            this.f32264liliiL1 = i4 | (i4 << 4) | 512;
                        }
                    }
                }
            }
            int i6 = this.f32261ii1IlLLL;
            if (i6 == 0) {
                char[] cArr = f18178ILi;
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILil iLil = org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f32457Ll;
                IIiI iIiI2 = new IIiI(cArr, (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil) iLil, 0, false);
                this.f18186I1IlL = iIiI2;
                this.f18183Ill.IliI(iIiI2);
                IIiI iIiI3 = this.f18186I1IlL;
                iILLL1 iilll1 = iILLL1.f32995IL1Iii;
                iIiI3.mo774L111(iilll1);
                IIiI iIiI4 = new IIiI(f18181ILlLl, (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil) iLil, 0, false);
                this.f18187Lii = iIiI4;
                this.f18183Ill.IliI(iIiI4);
                this.f18187Lii.mo774L111(iilll1);
                if (iL1IiiM903lIiI == null) {
                    this.f32262l11IL = new IIiI(f18179lilIL, lilMo14022IlL1ll1, 0, false);
                } else {
                    this.f32262l11IL = new IIiI(f18179lilIL, (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil) iL1IiiM903lIiI, 0, false);
                }
                this.f18183Ill.IliI(this.f32262l11IL);
                this.f32262l11IL.mo774L111(iilll1);
            } else if (i6 == 1 || i6 == 2) {
                IIiI iIiI5 = new IIiI(f18180lIliI, (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil) this.f18183Ill.ill1LI1l(), 0, false);
                this.f18186I1IlL = iIiI5;
                this.f18183Ill.IliI(iIiI5);
                this.f18186I1IlL.mo774L111(iILLL1.f32995IL1Iii);
            } else if (z) {
                this.f18183Ill.mo559IlL1ll1().m16105ll1111i(this.f32257LIIiL);
            } else {
                this.f18183Ill.mo559IlL1ll1().m16215il1(this.f32257LIIiL);
            }
        }
        L111 l111 = this.f32260LlIILI;
        if (l111 != null) {
            l111.mo14051iILiiLl(this.f18183Ill);
        }
    }

    public Lil(I11li1 i11li1, int i) {
        this.f32256I1LI11 = i11li1;
        this.f32219ilIlIiI = i;
        this.f32261ii1IlLLL = -1;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(L1IIlli.IL1Iii iL1Iii, C1187il c1187il) {
        if (iL1Iii.LliLiLl(this, c1187il)) {
            this.f32256I1LI11.iI(iL1Iii, this.f18183Ill);
            ILL ill = this.f32257LIIiL;
            if (ill != null) {
                ill.iI(iL1Iii, this.f18183Ill);
            }
            L111 l111 = this.f32260LlIILI;
            if (l111 != null) {
                l111.iI(iL1Iii, this.f18183Ill);
            }
        }
        iL1Iii.LIiiILi(this, c1187il);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: 丨1 */
    public StringBuffer mo140651(int i, StringBuffer stringBuffer) {
        IL1Iii.m14511I1L11L(i, stringBuffer).append("for (");
        this.f32256I1LI11.m140901iIl(0, stringBuffer);
        stringBuffer.append(" : ");
        ILL ill = this.f32257LIIiL;
        if (ill != null) {
            ill.LLL(0, stringBuffer).append(") ");
        } else {
            stringBuffer.append(')');
        }
        if (this.f32260LlIILI == null) {
            stringBuffer.append(';');
            return stringBuffer;
        }
        stringBuffer.append('\n');
        this.f32260LlIILI.mo140651(i + 1, stringBuffer);
        return stringBuffer;
    }
}
