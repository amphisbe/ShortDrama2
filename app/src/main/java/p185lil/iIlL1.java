package p185lil;

import Il1iLLi.AbstractC1185IiIi;
import Il1iLLi.AbstractC1188ili;
import Il1iLLi.C1187il;
import Il1iLLi.I1L11L;
import Il1iLLi.IIiI;
import Il1iLLi.ILLIi;
import Il1iLLi.IillIi;
import Il1iLLi.LII;
import Il1iLLi.LL;
import Il1iLLi.LlLLL;
import Il1iLLi.i1;
import L1IIlli.IL1Iii;
import lLL.i11LL;
import lLL.iIl1il;
import org.apache.commons.io.FilenameUtils;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil;
import org.greenrobot.eclipse.jdt.internal.compiler.problem.AbortMethod;
import p046LIIi.ILil;
import p178lLIL.IiL;
import p18811.iILLL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class iIlL1 extends I1IILIIL {

    /* JADX INFO: renamed from: I丨ll丨, reason: contains not printable characters */
    public Lil f17896Ill;

    /* JADX INFO: renamed from: LIL, reason: collision with root package name */
    public char[] f32058LIL;

    /* JADX INFO: renamed from: i丨1i, reason: contains not printable characters */
    public I1L11L[] f17897i1i;

    @Override // p185lil.lI1I1, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: I丨 */
    public iIl1il mo14023I(C1187il c1187il, i11LL i11ll, iIl1il iil1il) {
        return mo14082l(c1187il, i11ll, iil1il, true);
    }

    @Override // Il1iLLi.InterfaceC1178LlIl
    /* JADX INFO: renamed from: lI丨lii */
    public Lil[] mo699lIlii() {
        return null;
    }

    @Override // p185lil.I1IILIIL
    public char[][] I1i1LL1() {
        return new char[][]{this.f32058LIL};
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    public IIiI IL1() {
        if ((this.f18149lILiL & 7) != 2) {
            return null;
        }
        return (IIiI) this.f17825I1l;
    }

    @Override // p185lil.lI1I1
    public void IlILI(C1187il c1187il, IiL iiL, I11li1 i11li1, boolean z) {
        I1L11L i1l11l;
        Lil lil;
        I1L11L i1l11l2;
        int i = this.f18149lILiL & 7;
        if (i != 1) {
            if (i != 2) {
                return;
            }
            IIiI iIiI = (IIiI) this.f17825I1l;
            lI1I1.l1L(c1187il, iIiI, z);
            if (iIiI.f21560lili == -1) {
                if (z) {
                    iIiI.f21556Il1 = 1;
                    throw new AbortMethod(IiL.f17556l1IIi1, null);
                }
                return;
            }
            if (Lil.m14849iI1iI(iIiI.f473ILlLl, Lil.f32457Ll)) {
                if (z) {
                    iiL.m13791i1i(iIiI);
                }
                if (i11li1.f31960LIL == 14) {
                    iiL.m13878I11(iIiI.f21560lili, 1);
                    return;
                } else {
                    iiL.m13878I11(iIiI.f21560lili, -1);
                    return;
                }
            }
            iiL.m13791i1i(iIiI);
            if (z) {
                int i2 = iIiI.f473ILlLl.f18423lilIL;
                if (i2 == 7 || i2 == 8) {
                    iiL.m13853i11i();
                } else {
                    iiL.I1();
                }
            }
            iiL.m13702I11IIi(this.f32222LIIiL);
            iiL.m13869llI11I(i11li1.f17890iI1II.f32221I1LI11, this.f32222LIIiL);
            iiL.II1l(i11li1.f31960LIL, this.f32222LIIiL & 15);
            iiL.m13702I11IIi(i11li1.f17813i1i);
            iiL.m138261L1il(iIiI, false);
            return;
        }
        LlLLL llLLL = (LlLLL) this.f17825I1l;
        LIlIlIL(c1187il, llLLL, z);
        LlLLL llLLLMo715iI1iI = llLLL.mo715iI1iI();
        if (llLLLMo715iI1iI.m711L11()) {
            I1L11L[] i1l11lArr = this.f17897i1i;
            if (i1l11lArr == null || (i1l11l2 = i1l11lArr[0]) == null) {
                iiL.LII((byte) -78, llLLLMo715iI1iI, IiL.m13701iIli1(c1187il, llLLLMo715iI1iI, this.f17826iI1II, true));
            } else {
                iiL.m13722I1ii((byte) -72, i1l11l2, null);
            }
        } else {
            if ((this.f18149lILiL & 8160) != 0) {
                AbstractC3741ILl abstractC3741ILlL1ILIl = c1187il.m922lL().l1ILIl((this.f18149lILiL & 8160) >> 5);
                iiL.LIiiILi(c1187il.Ili(abstractC3741ILlL1ILIl, true, false), this, abstractC3741ILlL1ILIl, c1187il);
            } else {
                iiL.m13758L11I();
            }
            iiL.I1();
            I1L11L[] i1l11lArr2 = this.f17897i1i;
            if (i1l11lArr2 == null || (i1l11l = i1l11lArr2[0]) == null) {
                iiL.LII((byte) -76, llLLLMo715iI1iI, IiL.m13701iIli1(c1187il, llLLLMo715iI1iI, this.f17826iI1II, true));
            } else {
                iiL.m13722I1ii((byte) -72, i1l11l, null);
            }
        }
        Lil lil2 = this.f17896Ill;
        if (lil2 != null) {
            iiL.m13882LLlI1(lil2);
            lil = this.f17896Ill;
        } else {
            lil = llLLLMo715iI1iI.f473ILlLl;
        }
        if (z) {
            if (llLLLMo715iI1iI.m711L11()) {
                int i3 = lil.f18423lilIL;
                if (i3 == 7 || i3 == 8) {
                    iiL.m13853i11i();
                } else {
                    iiL.I1();
                }
            } else {
                int i4 = lil.f18423lilIL;
                if (i4 == 7 || i4 == 8) {
                    iiL.L1iI1();
                } else {
                    iiL.l1Lll();
                }
            }
        }
        iiL.m13702I11IIi(this.f32222LIIiL);
        iiL.m13869llI11I(i11li1.f17890iI1II.f32221I1LI11, this.f32222LIIiL);
        iiL.II1l(i11li1.f31960LIL, this.f32222LIIiL & 15);
        iiL.m13702I11IIi(i11li1.f17813i1i);
        I1L11L[] i1l11lArr3 = this.f17897i1i;
        m14162iIli1(c1187il, iiL, llLLLMo715iI1iI, i1l11lArr3 != null ? i1l11lArr3[1] : null, this.f17826iI1II, true, false);
    }

    /* JADX INFO: renamed from: IlIL丨il, reason: contains not printable characters */
    public void m14141IlILil(C1187il c1187il, iIl1il iil1il, boolean z) {
        if ((iil1il.f31128IL1Iii & 1) == 0 && this.f32221I1LI11 == iILLL1.f32995IL1Iii && (this.f18149lILiL & 1) != 0) {
            LlLLL llLLLMo715iI1iI = ((LlLLL) this.f17825I1l).mo715iI1iI();
            if ((this.f18149lILiL & 8160) != 0) {
                if ((!llLLLMo715iI1iI.m712LIll() || c1187il.m922lL().iIli(llLLLMo715iI1iI.f21620lili)) && (!llLLLMo715iI1iI.m716ill() || llLLLMo715iI1iI.f21620lili.mo548I() == c1187il.m922lL().mo548I())) {
                    return;
                }
                if (this.f17897i1i == null) {
                    this.f17897i1i = new I1L11L[2];
                }
                this.f17897i1i[!z ? 1 : 0] = ((LL) c1187il.m922lL().l1ILIl((this.f18149lILiL & 8160) >> 5)).m644li1(llLLLMo715iI1iI, z, false);
                c1187il.mo559IlL1ll1().m16197L1(llLLLMo715iI1iI, this, z);
            }
        }
    }

    @Override // p185lil.lI1I1
    public void IliI(C1187il c1187il, IiL iiL, Ll1 ll1, boolean z) {
        if (ll1.f17890iI1II.L1li1()) {
            lIiI liii = (lIiI) ll1.f17890iI1II;
            int i = (liii.f18149lILiL & 4032) >> 6;
            ILL ill = liii.f17935iI1II;
            if (ill instanceof iIlL1) {
                iIlL1 iill1 = (iIlL1) ill;
                if (iill1.f17825I1l == this.f17825I1l) {
                    I1L11L[] i1l11lArr = this.f17897i1i;
                    iill1.LI1(c1187il, iiL, i1l11lArr != null ? i1l11lArr[1] : null, liii.f32093LIL, i, liii.f32222LIIiL, z);
                    if (z) {
                        iiL.m13702I11IIi(ll1.f32222LIIiL);
                        return;
                    }
                    return;
                }
            }
            ILL ill2 = liii.f32093LIL;
            if ((ill2 instanceof iIlL1) && (i == 14 || i == 15)) {
                iIlL1 iill12 = (iIlL1) ill2;
                if (iill12.f17825I1l == this.f17825I1l && ill.f32221I1LI11 != iILLL1.f32995IL1Iii && ((ill.f32222LIIiL & 255) >> 4) != 11 && ((ill2.f32222LIIiL & 255) >> 4) != 11) {
                    I1L11L[] i1l11lArr2 = this.f17897i1i;
                    iill12.LI1(c1187il, iiL, i1l11lArr2 != null ? i1l11lArr2[1] : null, ill, i, liii.f32222LIIiL, z);
                    if (z) {
                        iiL.m13702I11IIi(ll1.f32222LIIiL);
                        return;
                    }
                    return;
                }
            }
        }
        int i2 = this.f18149lILiL & 7;
        if (i2 == 1) {
            int i3 = iiL.f31764I11L;
            LlLLL llLLLMo715iI1iI = ((LlLLL) this.f17825I1l).mo715iI1iI();
            if (!llLLLMo715iI1iI.m711L11()) {
                if ((this.f18149lILiL & 8160) != 0) {
                    AbstractC3741ILl abstractC3741ILlL1ILIl = c1187il.m922lL().l1ILIl((this.f18149lILiL & 8160) >> 5);
                    iiL.LIiiILi(c1187il.Ili(abstractC3741ILlL1ILIl, true, false), this, abstractC3741ILlL1ILIl, c1187il);
                } else {
                    m14142IiILI(iiL);
                }
            }
            iiL.m13849LlI1(i3, this.f32219ilIlIiI);
            ll1.f17890iI1II.mo14025ILI(c1187il, iiL, true);
            I1L11L[] i1l11lArr3 = this.f17897i1i;
            m14162iIli1(c1187il, iiL, llLLLMo715iI1iI, i1l11lArr3 != null ? i1l11lArr3[1] : null, this.f17826iI1II, true, z);
            if (z) {
                iiL.m13702I11IIi(ll1.f32222LIIiL);
                return;
            }
            return;
        }
        if (i2 != 2) {
            return;
        }
        IIiI iIiI = (IIiI) this.f17825I1l;
        if (iIiI.f21560lili != -1) {
            ll1.f17890iI1II.mo14025ILI(c1187il, iiL, true);
            if (iIiI.f473ILlLl.I1IILIIL()) {
                ILL ill3 = ll1.f17890iI1II;
                if ((ill3 instanceof lIlii) && ((lIlii) ill3).i1iL1().f32223LlIILI == Lil.f32458iIiII) {
                    iiL.m13882LLlI1(iIiI.f473ILlLl);
                }
            }
            iiL.m138261L1il(iIiI, z);
            if ((this.f18149lILiL & 8) != 0) {
                iIiI.m529ill(iiL.f31764I11L);
            }
            if (z) {
                iiL.m13702I11IIi(ll1.f32222LIIiL);
                return;
            }
            return;
        }
        ILL ill4 = ll1.f17890iI1II;
        iILLL1 iilll1 = ill4.f32221I1LI11;
        if (iilll1 != iILLL1.f32995IL1Iii) {
            if (z) {
                iiL.m13869llI11I(iilll1, ll1.f32222LIIiL);
                return;
            }
            return;
        }
        ill4.mo14025ILI(c1187il, iiL, true);
        if (z) {
            iiL.m13702I11IIi(ll1.f32222LIIiL);
            return;
        }
        int i4 = iIiI.f473ILlLl.f18423lilIL;
        if (i4 == 7 || i4 == 8) {
            iiL.m13828I();
        } else {
            iiL.m13862l();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void LI1(Il1iLLi.C1187il r18, p178lLIL.IiL r19, Il1iLLi.I1L11L r20, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL r21, int r22, int r23, boolean r24) {
        /*
            Method dump skipped, instruction units count: 392
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p185lil.iIlL1.LI1(Il1iLLi.丨il, l丨LIL.I丨iL, Il1iLLi.I1L丨11L, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, int, int, boolean):void");
    }

    @Override // p185lil.lI1I1, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    public int LIiiILi(iIl1il iil1il, i11LL i11ll) {
        if ((this.f32222LIIiL & 512) != 0) {
            return 4;
        }
        IIiI iIiIIL1 = IL1();
        return iIiIIL1 != null ? iil1il.m12958LlIl(iIiIIL1) : super.LIiiILi(iil1il, i11ll);
    }

    public Lil LLii1I(C1187il c1187il) {
        this.f32221I1LI11 = iILLL1.f32995IL1Iii;
        I1I i1i = this.f17825I1l;
        if (i1i instanceof LII) {
            c1187il.mo559IlL1ll1().m16184LLi1(this, (LlLLL) this.f17825I1l);
            return null;
        }
        if ((i1i instanceof IillIi) || (i1i instanceof i1)) {
            c1187il.mo559IlL1ll1().m16150II(this, (Lil) this.f17825I1l);
            return null;
        }
        c1187il.mo559IlL1ll1().Li1IL(this, this.f17825I1l);
        return null;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: LLi丨l */
    public StringBuffer mo14032LLil(int i, StringBuffer stringBuffer) {
        stringBuffer.append(this.f32058LIL);
        return stringBuffer;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    public AbstractC1185IiIi Ll1(boolean z) {
        int i = this.f18149lILiL & 7;
        if (i != 1 && i != 2) {
            return null;
        }
        if (z || (((AbstractC1185IiIi) this.f17825I1l).f475i1iIiI & 108086391056891904L) != 0) {
            return (AbstractC1185IiIi) this.f17825I1l;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0020  */
    @Override // p185lil.lI1I1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean i1iL1(p185lil.lI1I1 r2) {
        /*
            r1 = this;
            boolean r0 = r2 instanceof p185lil.iIlL1
            if (r0 == 0) goto L9
            l丨丨il.iIlL1 r2 = (p185lil.iIlL1) r2
            char[] r2 = r2.f32058LIL
            goto L21
        L9:
            boolean r0 = r2 instanceof p185lil.C1110
            if (r0 == 0) goto L20
            l丨丨il.丨丨 r2 = (p185lil.C1110) r2
            org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL r0 = r2.f17970I1l
            boolean r0 = r0.mo14046L11()
            if (r0 == 0) goto L20
            org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL r0 = r2.f17970I1l
            boolean r0 = r0 instanceof p185lil.C1iIl
            if (r0 != 0) goto L20
            char[] r2 = r2.f17973iI1II
            goto L21
        L20:
            r2 = 0
        L21:
            if (r2 == 0) goto L2d
            char[] r0 = r1.f32058LIL
            boolean r2 = p046LIIi.ILil.I11li1(r0, r2)
            if (r2 == 0) goto L2d
            r2 = 1
            return r2
        L2d:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p185lil.iIlL1.i1iL1(l丨丨il.lI1I1):boolean");
    }

    /* JADX INFO: renamed from: iIL丨, reason: contains not printable characters */
    public Lil m14143iIL(C1187il c1187il) {
        int i;
        LlLLL llLLL = (LlLLL) this.f17825I1l;
        this.f32221I1LI11 = llLLL.llliI(c1187il);
        this.f18149lILiL = (this.f18149lILiL & (-8)) | 1;
        ILLIi iLLIiM924llI11I = c1187il.m924llI11I();
        if (llLLL.m711L11()) {
            AbstractC3741ILl abstractC3741ILl = llLLL.f21620lili;
            if (abstractC3741ILl.mo14778i1I1I1l() && !c1187il.mo921ili()) {
                LL llM922lL = c1187il.m922lL();
                if (this.f32221I1LI11 == iILLL1.f32995IL1Iii && !iLLIiM924llI11I.f21563I11L && ((Lil.m14849iI1iI(llM922lL, abstractC3741ILl) || Lil.m14849iI1iI(llM922lL.f406IIL, abstractC3741ILl)) && iLLIiM924llI11I.m557il1L())) {
                    c1187il.mo559IlL1ll1().m15899IiLi(llLLL, this);
                }
            }
        } else {
            if (c1187il.m872IiL().m15575IL(4194304) != 256) {
                c1187il.mo559IlL1ll1().lL111i1(this, llLLL);
            }
            if (iLLIiM924llI11I.f21563I11L) {
                c1187il.mo559IlL1ll1().m15942LI1I(this, llLLL);
                return llLLL.f473ILlLl;
            }
            c1187il.m895ii1(llLLL.f21620lili, false);
        }
        if (m14521IIi(llLLL, c1187il, this.f18149lILiL)) {
            c1187il.mo559IlL1ll1().m16206iIIi1(llLLL, this);
        }
        if ((this.f18149lILiL & 8192) == 0 && Lil.m14849iI1iI(iLLIiM924llI11I.m922lL(), llLLL.mo715iI1iI().f21620lili) && (i = iLLIiM924llI11I.f3741) >= 0 && llLLL.f21672Ll >= i && (!llLLL.m711L11() || iLLIiM924llI11I.f21563I11L)) {
            c1187il.mo559IlL1ll1().m16212ii111i(this, 0, llLLL);
            this.f18149lILiL |= 536870912;
        }
        return llLLL.f473ILlLl;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x00dd  */
    @Override // p185lil.lI1I1
    /* JADX INFO: renamed from: ii丨丨LL */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public lLL.iIl1il mo14081iiLL(Il1iLLi.C1187il r18, lLL.i11LL r19, lLL.iIl1il r20, p185lil.Ll1 r21, boolean r22) {
        /*
            Method dump skipped, instruction units count: 395
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p185lil.iIlL1.mo14081iiLL(Il1iLLi.丨il, lLL.丨i1丨1丨LL, lLL.iIl1il丨, l丨丨il.Ll丨1, boolean):lLL.iIl1il丨");
    }

    @Override // p185lil.lI1I1
    public void l11(C1187il c1187il, IiL iiL, ILL ill, int i, int i2, boolean z) {
        int i3 = this.f18149lILiL & 7;
        if (i3 == 1) {
            LIlIlIL(c1187il, (LlLLL) this.f17825I1l, z);
        } else if (i3 == 2) {
            lI1I1.l1L(c1187il, (IIiI) this.f17825I1l, z);
        }
        I1L11L[] i1l11lArr = this.f17897i1i;
        LI1(c1187il, iiL, i1l11lArr == null ? null : i1l11lArr[1], ill, i, i2, z);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: l丨 */
    public iIl1il mo14082l(C1187il c1187il, i11LL i11ll, iIl1il iil1il, boolean z) {
        int i = this.f18149lILiL & 7;
        if (i == 1) {
            if (z || c1187il.m872IiL().f19115iILLL1 >= 3145728) {
                m14141IlILil(c1187il, iil1il, true);
            }
            LlLLL llLLL = (LlLLL) this.f17825I1l;
            if (llLLL.m833l() && c1187il.LIIIiI(llLLL) && !i11ll.ILL(llLLL.f21620lili.m14868l1L(), iil1il).mo12954ILl(llLLL)) {
                c1187il.mo559IlL1ll1().m161421ii(llLLL, this);
            }
        } else if (i == 2) {
            IIiI iIiI = (IIiI) this.f17825I1l;
            if (!iil1il.Lil(iIiI)) {
                c1187il.mo559IlL1ll1().iILi(iIiI, this, c1187il);
            }
            if ((iil1il.f31128IL1Iii & 3) == 0) {
                iIiI.f21556Il1 = 1;
            } else if (iIiI.f21556Il1 == 0) {
                iIiI.f21556Il1 = 2;
            }
        }
        if (z) {
            m14144IiL(c1187il, iil1il);
        }
        return iil1il;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨ILI */
    public void mo14025ILI(C1187il c1187il, IiL iiL, boolean z) {
        I1L11L i1l11l;
        I1L11L i1l11l2;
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
        int i2 = this.f18149lILiL;
        int i3 = i2 & 7;
        if (i3 == 1) {
            LlLLL llLLLMo715iI1iI = ((LlLLL) this.f17825I1l).mo715iI1iI();
            iILLL1 iilll1I11L = llLLLMo715iI1iI.I11L();
            if (iilll1I11L != iilll12) {
                if (z) {
                    iiL.m13869llI11I(iilll1I11L, this.f32222LIIiL);
                }
                iiL.m13849LlI1(i, this.f32219ilIlIiI);
                return;
            }
            if (llLLLMo715iI1iI.m711L11()) {
                if (!z && Lil.m14849iI1iI(((LlLLL) this.f17825I1l).mo715iI1iI().f21620lili, this.f17826iI1II.mo569I1L11L()) && (this.f32222LIIiL & 1024) == 0 && this.f17896Ill == null) {
                    iiL.m13849LlI1(i, this.f32219ilIlIiI);
                    return;
                }
                I1L11L[] i1l11lArr = this.f17897i1i;
                if (i1l11lArr == null || (i1l11l2 = i1l11lArr[0]) == null) {
                    iiL.LII((byte) -78, llLLLMo715iI1iI, IiL.m13701iIli1(c1187il, llLLLMo715iI1iI, this.f17826iI1II, true));
                } else {
                    iiL.m13722I1ii((byte) -72, i1l11l2, null);
                }
            } else {
                if (!z && (this.f32222LIIiL & 1024) == 0 && this.f17896Ill == null) {
                    iiL.m13849LlI1(i, this.f32219ilIlIiI);
                    return;
                }
                if ((this.f18149lILiL & 8160) != 0) {
                    AbstractC3741ILl abstractC3741ILlL1ILIl = c1187il.m922lL().l1ILIl((this.f18149lILiL & 8160) >> 5);
                    iiL.LIiiILi(c1187il.Ili(abstractC3741ILlL1ILIl, true, false), this, abstractC3741ILlL1ILIl, c1187il);
                } else {
                    m14142IiILI(iiL);
                }
                I1L11L[] i1l11lArr2 = this.f17897i1i;
                if (i1l11lArr2 == null || (i1l11l = i1l11lArr2[0]) == null) {
                    iiL.LII((byte) -76, llLLLMo715iI1iI, IiL.m13701iIli1(c1187il, llLLLMo715iI1iI, this.f17826iI1II, true));
                } else {
                    iiL.m13722I1ii((byte) -72, i1l11l, null);
                }
            }
        } else {
            if (i3 != 2) {
                iiL.m13849LlI1(i, this.f32219ilIlIiI);
                return;
            }
            IIiI iIiI = (IIiI) this.f17825I1l;
            if (iIiI.f21560lili == -1) {
                if (z) {
                    iIiI.f21556Il1 = 1;
                    throw new AbortMethod(IiL.f17556l1IIi1, null);
                }
                iiL.m13849LlI1(i, this.f32219ilIlIiI);
                return;
            }
            if (!z && (this.f32222LIIiL & 1024) == 0) {
                iiL.m13849LlI1(i, this.f32219ilIlIiI);
                return;
            } else if ((i2 & 524288) != 0) {
                illl(iIiI, c1187il);
                iiL.LIiiILi(c1187il.LLii1I(iIiI), this, iIiI, c1187il);
            } else {
                iiL.m13791i1i(iIiI);
            }
        }
        Lil lil = this.f17896Ill;
        if (lil != null) {
            iiL.m13882LLlI1(lil);
        }
        if (z) {
            iiL.m13702I11IIi(this.f32222LIIiL);
        } else {
            int i4 = this.f32222LIIiL;
            boolean z2 = (i4 & 1024) != 0;
            if (z2) {
                iiL.m13702I11IIi(i4);
            }
            int i5 = (z2 ? mo14087l1L(c1187il) : this.f32223LlIILI).f18423lilIL;
            if (i5 == 7 || i5 == 8) {
                iiL.m13828I();
            } else {
                iiL.m13862l();
            }
        }
        iiL.m13849LlI1(i, this.f32219ilIlIiI);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨IillIi */
    public void mo14083IillIi(AbstractC1188ili abstractC1188ili, Lil lil, Lil lil2) {
        if (lil == null || lil2 == null) {
            return;
        }
        I1I i1i = this.f17825I1l;
        if (i1i != null && i1i.Lil()) {
            int i = this.f18149lILiL;
            Lil lil3 = (i & 1) != 0 ? ((LlLLL) this.f17825I1l).mo715iI1iI().f473ILlLl : (i & 2) != 0 ? ((IIiI) this.f17825I1l).f473ILlLl : null;
            if (lil3 != null && lil3.IL1().mo14863IL1iLI()) {
                Lil lilI1 = lil3.i1(abstractC1188ili.I1I((lil2.ill1LI1l() || !lil.ill1LI1l()) ? lil : lil2));
                this.f17896Ill = lilI1;
                if (lilI1 instanceof AbstractC3741ILl) {
                    AbstractC3741ILl abstractC3741ILl = (AbstractC3741ILl) lilI1;
                    if (!abstractC3741ILl.mo627L111(abstractC1188ili)) {
                        abstractC1188ili.mo559IlL1ll1().m16150II(this, new IillIi(ILil.m1962ili11(FilenameUtils.EXTENSION_SEPARATOR, abstractC3741ILl.mo520lL()), abstractC3741ILl, 2));
                    }
                }
            }
        }
        super.mo14083IillIi(abstractC1188ili, lil, lil2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0032, code lost:
    
        if (r2 != 7) goto L48;
     */
    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨IlL1ll1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil mo14022IlL1ll1(Il1iLLi.C1187il r6) {
        /*
            Method dump skipped, instruction units count: 226
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p185lil.iIlL1.mo14022IlL1ll1(Il1iLLi.丨il):org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil");
    }

    /* JADX INFO: renamed from: 丨丨Ii丨L, reason: contains not printable characters */
    public void m14144IiL(C1187il c1187il, iIl1il iil1il) {
        IIiI iIiI;
        int i = this.f18149lILiL;
        if (((i & 8160) == 0 && (524288 & i) == 0) || this.f32221I1LI11 != iILLL1.f32995IL1Iii || (i & 7) != 2 || (iIiI = (IIiI) this.f17825I1l) == null || iIiI.m530l1IIi1(c1187il) || (iIiI.f475i1iIiI & 2048) == 0) {
            return;
        }
        int i2 = iIiI.f21556Il1;
        if (i2 == 1 || i2 == 2) {
            c1187il.LI1(iIiI);
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨丨l丨1L */
    public Lil mo14087l1L(AbstractC1188ili abstractC1188ili) {
        Lil lil = this.f32223LlIILI;
        Lil lil2 = this.f17896Ill;
        if (lil2 != null) {
            lil = lil2;
        }
        int i = this.f32222LIIiL;
        switch ((i & 255) >> 4) {
            case 2:
                lil = Lil.f32455Il1;
                break;
            case 3:
                lil = Lil.f18422i1iIiI;
                break;
            case 4:
                lil = Lil.f32461lili;
                break;
            case 5:
                lil = Lil.f18420IlL;
                break;
            case 7:
                lil = Lil.f32459iLl;
                break;
            case 8:
                lil = Lil.f32460iii;
                break;
            case 9:
                lil = Lil.f18421ilILI;
                break;
            case 10:
                lil = Lil.f32457Ll;
                break;
        }
        return (i & 512) != 0 ? abstractC1188ili.llliI().m14940lIiI(lil) : lil;
    }

    public iIlL1(char[] cArr, long j) {
        this.f32058LIL = cArr;
        this.f32219ilIlIiI = (int) (j >>> 32);
        this.f32218ILiL = (int) j;
    }

    /* JADX INFO: renamed from: I丨丨iILI, reason: contains not printable characters */
    public void m14142IiILI(IiL iiL) {
        iiL.m13758L11I();
    }

    @Override // p185lil.lI1I1, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    public boolean LIlLi(C1187il c1187il, i11LL i11ll, iIl1il iil1il, int i) {
        if (!super.LIlLi(c1187il, i11ll, iil1il, i) && c1187il.m872IiL().f19117iiIIi11) {
            I1I i1i = this.f17825I1l;
            if (i1i instanceof LlLLL) {
                return m14161iL11ll(c1187il, (LlLLL) i1i, ((long) this.f32218ILiL) + (((long) this.f32219ilIlIiI) << 32), i11ll, i);
            }
            return false;
        }
        return false;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(IL1Iii iL1Iii, C1187il c1187il) {
        iL1Iii.IIllLll1(this, c1187il);
        iL1Iii.LII(this, c1187il);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: ii丨1 */
    public void mo14048ii1(IL1Iii iL1Iii, IL il2) {
        iL1Iii.II1(this, il2);
        iL1Iii.LIlLi(this, il2);
    }
}
