package p185lil;

import Il1iLLi.AbstractC1185IiIi;
import Il1iLLi.AbstractC1188ili;
import Il1iLLi.C1187il;
import Il1iLLi.IIiI;
import Il1iLLi.ILLIi;
import Il1iLLi.IillIi;
import Il1iLLi.LII;
import Il1iLLi.LIiiILi;
import Il1iLLi.LL;
import Il1iLLi.LlLLL;
import Il1iLLi.i1;
import L1IIlli.IL1Iii;
import lLL.i11LL;
import lLL.iIl1il;
import org.apache.commons.io.FilenameUtils;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.lIlii;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil;
import p046LIIi.ILil;
import p178lLIL.IiL;
import p18811.iILLL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class ILI1Ll extends I1IILIIL {

    /* JADX INFO: renamed from: I丨ll丨, reason: contains not printable characters */
    public LlLLL[] f17844Ill;

    /* JADX INFO: renamed from: LIL, reason: collision with root package name */
    public char[][] f31983LIL;

    /* JADX INFO: renamed from: Ll11LL11, reason: collision with root package name */
    public LIiiILi[] f31984Ll11LL11;

    /* JADX INFO: renamed from: i丨1i, reason: contains not printable characters */
    public long[] f17845i1i;

    /* JADX INFO: renamed from: l11IL, reason: collision with root package name */
    public int f31985l11IL;

    /* JADX INFO: renamed from: l1LIiIl, reason: collision with root package name */
    public Lil f31986l1LIiIl;

    /* JADX INFO: renamed from: l丨Il丨iI, reason: contains not printable characters */
    public Lil[] f17846lIliI;

    /* JADX INFO: renamed from: 丨I1IlL, reason: contains not printable characters */
    public int[] f17847I1IlL;

    /* JADX INFO: renamed from: 丨Lii, reason: contains not printable characters */
    public LIiiILi f17848Lii;

    @Override // p185lil.lI1I1, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: I丨 */
    public iIl1il mo14023I(C1187il c1187il, i11LL i11ll, iIl1il iil1il) {
        return mo14082l(c1187il, i11ll, iil1il, true);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: LLi丨l */
    public StringBuffer mo14032LLil(int i, StringBuffer stringBuffer) {
        for (int i2 = 0; i2 < this.f31983LIL.length; i2++) {
            if (i2 > 0) {
                stringBuffer.append(FilenameUtils.EXTENSION_SEPARATOR);
            }
            stringBuffer.append(this.f31983LIL[i2]);
        }
        return stringBuffer;
    }

    @Override // Il1iLLi.InterfaceC1178LlIl
    /* JADX INFO: renamed from: lI丨lii */
    public Lil[] mo699lIlii() {
        return null;
    }

    @Override // p185lil.I1IILIIL
    public char[][] I1i1LL1() {
        return this.f31983LIL;
    }

    /* JADX INFO: renamed from: IiL丨丨, reason: contains not printable characters */
    public boolean m14077IiL() {
        return this.f17844Ill != null || (this.f18149lILiL & 7) == 1;
    }

    /* JADX INFO: renamed from: IlIL丨il, reason: contains not printable characters */
    public Lil m14078IlILil() {
        LlLLL[] llLLLArr = this.f17844Ill;
        int length = llLLLArr == null ? 0 : llLLLArr.length;
        if (length == 0) {
            return this.f17826iI1II;
        }
        if (length == 1) {
            Lil lil = this.f31986l1LIiIl;
            return lil != null ? lil : ((AbstractC1185IiIi) this.f17825I1l).f473ILlLl;
        }
        Lil[] lilArr = this.f17846lIliI;
        Lil lil2 = lilArr == null ? null : lilArr[length - 2];
        return lil2 != null ? lil2 : llLLLArr[length - 2].f473ILlLl;
    }

    @Override // p185lil.I1IILIIL, p185lil.lI1I1
    /* JADX INFO: renamed from: IlL丨Ll */
    public LlLLL mo14043IlLLl() {
        LlLLL[] llLLLArr = this.f17844Ill;
        if (llLLLArr != null) {
            return llLLLArr[llLLLArr.length - 1];
        }
        I1I i1i = this.f17825I1l;
        if (i1i == null || (this.f18149lILiL & 7) != 1) {
            return null;
        }
        return (LlLLL) i1i;
    }

    public Lil Ili(C1187il c1187il) {
        int i;
        int length = this.f31983LIL.length;
        LlLLL llLLL = (this.f18149lILiL & 1) != 0 ? (LlLLL) this.f17825I1l : null;
        I1I i1i = this.f17825I1l;
        Lil lil = ((AbstractC1185IiIi) i1i).f473ILlLl;
        int i2 = this.f31985l11IL;
        if (i2 == length) {
            this.f32221I1LI11 = ((LlLLL) i1i).llliI(c1187il);
            return (lil == null || (this.f18149lILiL & 8192) != 0) ? lil : lil.mo773LLlI1(c1187il, this.f32219ilIlIiI, this.f32218ILiL);
        }
        int i3 = length - i2;
        this.f17844Ill = new LlLLL[i3];
        this.f17847I1IlL = new int[i3];
        this.f32221I1LI11 = ((AbstractC1185IiIi) i1i).llliI(c1187il);
        int i4 = (this.f18149lILiL & 8160) >> 5;
        while (i2 < length) {
            char[] cArr = this.f31983LIL[i2];
            if (lil == null) {
                return null;
            }
            this.f18149lILiL &= -8161;
            long j = this.f17845i1i[i2];
            LlLLL llLLLM866I1L11L = c1187il.m866I1L11L(lil.mo773LLlI1(c1187il, (int) (j >>> 32), (int) j), cArr, this);
            int i5 = i2 - this.f31985l11IL;
            this.f17844Ill[i5] = llLLLM866I1L11L;
            this.f17847I1IlL[i5] = (this.f18149lILiL & 8160) >> 5;
            if (!llLLLM866I1L11L.Lil()) {
                this.f32221I1LI11 = iILLL1.f32995IL1Iii;
                c1187il.mo559IlL1ll1().LIIL(this, llLLLM866I1L11L, i2, lil);
                mo701lL(i4);
                return null;
            }
            if (llLLL != null) {
                Lil lilM14852LIl = lil.m14852LIl(llLLLM866I1L11L.f21620lili);
                LlLLL llLLLMo715iI1iI = llLLL.mo715iI1iI();
                if (Lil.lIlIl(lilM14852LIl, lil) || llLLLMo715iI1iI.f473ILlLl.IL1().mo14863IL1iLI()) {
                    lILIlI(i2 - 1, llLLLMo715iI1iI.f473ILlLl.i1(lilM14852LIl));
                }
            }
            int i6 = i2 + 1;
            if (m14521IIi(llLLLM866I1L11L, c1187il, i6 == length ? this.f18149lILiL : 0)) {
                c1187il.mo559IlL1ll1().m16206iIIi1(llLLLM866I1L11L, this);
            }
            iILLL1 iilll1 = this.f32221I1LI11;
            iILLL1 iilll12 = iILLL1.f32995IL1Iii;
            if (iilll1 != iilll12) {
                this.f32221I1LI11 = llLLLM866I1L11L.llliI(c1187il);
            }
            if (llLLLM866I1L11L.m711L11()) {
                if ((llLLLM866I1L11L.f472lilIL & 16384) != 0 && !c1187il.mo921ili()) {
                    AbstractC3741ILl abstractC3741ILl = llLLLM866I1L11L.mo715iI1iI().f21620lili;
                    ILLIi iLLIiM924llI11I = c1187il.m924llI11I();
                    LL llM922lL = iLLIiM924llI11I.m922lL();
                    if ((this.f18149lILiL & 8192) == 0 && Lil.m14849iI1iI(llM922lL, abstractC3741ILl) && (i = iLLIiM924llI11I.f3741) >= 0 && llLLLM866I1L11L.f21672Ll >= i && (!llLLLM866I1L11L.m711L11() || iLLIiM924llI11I.f21563I11L)) {
                        c1187il.mo559IlL1ll1().m16212ii111i(this, i2, llLLLM866I1L11L);
                    }
                    if ((Lil.m14849iI1iI(llM922lL, abstractC3741ILl) || Lil.m14849iI1iI(llM922lL.f406IIL, abstractC3741ILl)) && llLLLM866I1L11L.llliI(c1187il) == iilll12 && !iLLIiM924llI11I.f21563I11L && iLLIiM924llI11I.m557il1L()) {
                        c1187il.mo559IlL1ll1().m15899IiLi(llLLLM866I1L11L, this);
                    }
                }
                c1187il.mo559IlL1ll1().m16203iI(this, llLLLM866I1L11L, i2);
                if (Lil.lIlIl(llLLLM866I1L11L.f21620lili, lil)) {
                    c1187il.mo559IlL1ll1().Il1(this, llLLLM866I1L11L);
                }
            }
            lil = llLLLM866I1L11L.f473ILlLl;
            i2 = i6;
            llLLL = llLLLM866I1L11L;
        }
        mo701lL(i4);
        Lil lil2 = this.f17844Ill[i3 - 1].f473ILlLl;
        return (lil2 == null || (this.f18149lILiL & 8192) != 0) ? lil2 : lil2.mo773LLlI1(c1187il, this.f32219ilIlIiI, this.f32218ILiL);
    }

    @Override // p185lil.lI1I1
    public void IliI(C1187il c1187il, IiL iiL, Ll1 ll1, boolean z) {
        int i = iiL.f31764I11L;
        LlLLL llLLLLI1 = LI1(c1187il, iiL);
        iiL.m13849LlI1(i, this.f32219ilIlIiI);
        ll1.f17890iI1II.mo14025ILI(c1187il, iiL, true);
        m14162iIli1(c1187il, iiL, llLLLLI1, this.f17848Lii, m14078IlILil(), false, z);
        if (z) {
            iiL.m13702I11IIi(ll1.f32222LIIiL);
        }
    }

    @Override // p185lil.I1IILIIL, Il1iLLi.InterfaceC1178LlIl
    /* JADX INFO: renamed from: L11丨丨丨1 */
    public void mo695L111(int i) {
        this.f31985l11IL = i;
    }

    public LlLLL LI1(C1187il c1187il, IiL iiL) {
        LlLLL llLLLMo715iI1iI;
        Lil lil;
        Lil lil2;
        int i;
        boolean z;
        LlLLL[] llLLLArr = this.f17844Ill;
        int length = llLLLArr == null ? 0 : llLLLArr.length;
        boolean z2 = true;
        boolean z3 = length == 0 || !llLLLArr[0].m711L11();
        boolean z4 = c1187il.m872IiL().f19115iILLL1 >= 3145728;
        int i2 = this.f18149lILiL & 7;
        if (i2 == 1) {
            llLLLMo715iI1iI = ((LlLLL) this.f17825I1l).mo715iI1iI();
            lil = this.f31986l1LIiIl;
            lil2 = this.f17826iI1II;
            if (llLLLMo715iI1iI.I11L() == iILLL1.f32995IL1Iii && ((z3 && !llLLLMo715iI1iI.m711L11()) || lil != null)) {
                int i3 = iiL.f31764I11L;
                if ((this.f18149lILiL & 8160) != 0) {
                    AbstractC3741ILl abstractC3741ILlL1ILIl = c1187il.m922lL().l1ILIl((this.f18149lILiL & 8160) >> 5);
                    iiL.LIiiILi(c1187il.Ili(abstractC3741ILlL1ILIl, true, false), this, abstractC3741ILlL1ILIl, c1187il);
                } else {
                    m14079IiILI(iiL);
                }
                iiL.m13849LlI1(i3, this.f32219ilIlIiI);
            }
        } else {
            if (i2 != 2) {
                return null;
            }
            IIiI iIiI = (IIiI) this.f17825I1l;
            Lil lil3 = iIiI.f473ILlLl;
            if (z3) {
                iILLL1 iilll1I11L = iIiI.I11L();
                if (iilll1I11L != iILLL1.f32995IL1Iii) {
                    iiL.m13869llI11I(iilll1I11L, 0);
                } else if ((this.f18149lILiL & 524288) != 0) {
                    illl(iIiI, c1187il);
                    iiL.LIiiILi(c1187il.LLii1I(iIiI), this, iIiI, c1187il);
                } else {
                    iiL.m13791i1i(iIiI);
                }
            }
            llLLLMo715iI1iI = null;
            lil2 = lil3;
            lil = null;
        }
        int length2 = this.f17845i1i.length;
        if (this.f17844Ill == null) {
            return llLLLMo715iI1iI;
        }
        int i4 = 0;
        LlLLL llLLL = llLLLMo715iI1iI;
        while (i4 < length) {
            int i5 = iiL.f31764I11L;
            LlLLL llLLLMo715iI1iI2 = this.f17844Ill[i4].mo715iI1iI();
            Lil[] lilArr = this.f17846lIliI;
            Lil lil4 = lilArr == null ? null : lilArr[i4];
            if (llLLL != null) {
                boolean zM711L11 = llLLLMo715iI1iI2.m711L11();
                iILLL1 iilll1I11L2 = llLLL.I11L();
                if (iilll1I11L2 != iILLL1.f32995IL1Iii) {
                    if (i4 > 0 && !llLLL.m711L11()) {
                        iiL.Ii11i();
                        iiL.m13862l();
                    }
                    if (!zM711L11) {
                        iiL.m13869llI11I(iilll1I11L2, 0);
                    }
                    i = length;
                    z = true;
                } else {
                    if (!zM711L11 || ((i4 > 0 && z4) || lil != null)) {
                        LIiiILi[] lIiiILiArr = this.f31984Ll11LL11;
                        LIiiILi lIiiILi = lIiiILiArr == null ? null : lIiiILiArr[i4];
                        if (lIiiILi == null) {
                            Lil lilM13701iIli1 = IiL.m13701iIli1(c1187il, llLLL, lil2, i4 == 0 && this.f31985l11IL == 1);
                            if (llLLL.m711L11()) {
                                iiL.LII((byte) -78, llLLL, lilM13701iIli1);
                            } else {
                                iiL.LII((byte) -76, llLLL, lilM13701iIli1);
                            }
                        } else {
                            iiL.m13722I1ii((byte) -72, lIiiILi, null);
                        }
                        if (lil != null) {
                            iiL.m13882LLlI1(lil);
                        } else {
                            lil = llLLL.f473ILlLl;
                        }
                        if (zM711L11) {
                            iiL.m13862l();
                        }
                    } else {
                        if (llLLL == llLLLMo715iI1iI) {
                            if (llLLL.m711L11() && Lil.lIlIl(llLLLMo715iI1iI.f21620lili, this.f17826iI1II.mo569I1L11L())) {
                                LIiiILi[] lIiiILiArr2 = this.f31984Ll11LL11;
                                LIiiILi lIiiILi2 = lIiiILiArr2 == null ? null : lIiiILiArr2[i4];
                                if (lIiiILi2 == null) {
                                    iiL.LII((byte) -78, llLLL, IiL.m13701iIli1(c1187il, llLLL, lil2, i4 == 0 && this.f31985l11IL == 1));
                                } else {
                                    iiL.m13722I1ii((byte) -72, lIiiILi2, null);
                                }
                                iiL.m13862l();
                            }
                        } else if (!llLLL.m711L11()) {
                            iiL.Ii11i();
                            iiL.m13862l();
                        }
                        lil = llLLL.f473ILlLl;
                    }
                    z = true;
                    int i6 = ((length2 - length) + i4) - 1;
                    if (i6 >= 0) {
                        i = length;
                        iiL.m13849LlI1(i5, (int) (this.f17845i1i[i6] >>> 32));
                    } else {
                        i = length;
                    }
                    lil2 = lil;
                }
            } else {
                i = length;
                z = z2;
            }
            i4++;
            lil = lil4;
            length = i;
            llLLL = llLLLMo715iI1iI2;
            z2 = z;
        }
        return llLLL;
    }

    public void LIIIiI(C1187il c1187il, iIl1il iil1il) {
        IIiI iIiI;
        int i = this.f18149lILiL;
        if (((i & 8160) == 0 && (524288 & i) == 0) || this.f32221I1LI11 != iILLL1.f32995IL1Iii || (i & 7) != 2 || (iIiI = (IIiI) this.f17825I1l) == null || iIiI.m530l1IIi1(c1187il)) {
            return;
        }
        int i2 = iIiI.f21556Il1;
        if (i2 == 1 || i2 == 2) {
            c1187il.LI1(iIiI);
        }
    }

    public Lil LLii1I(int i) {
        if (i == 0) {
            return this.f31986l1LIiIl;
        }
        Lil[] lilArr = this.f17846lIliI;
        if (lilArr == null) {
            return null;
        }
        return lilArr[i - 1];
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    public AbstractC1185IiIi Ll1(boolean z) {
        if (this.f17825I1l == null || !m14077IiL()) {
            return null;
        }
        LlLLL[] llLLLArr = this.f17844Ill;
        LlLLL llLLL = llLLLArr == null ? (LlLLL) this.f17825I1l : llLLLArr[llLLLArr.length - 1];
        if (z || llLLL.LL1IL() || llLLL.m832lIII()) {
            return llLLL;
        }
        return null;
    }

    @Override // p185lil.lI1I1
    public boolean i1iL1(lI1I1 li1i1) {
        int length;
        if (li1i1 instanceof C1110) {
            return li1i1.i1iL1(this);
        }
        if (!(li1i1 instanceof ILI1Ll)) {
            return false;
        }
        ILI1Ll iLI1Ll = (ILI1Ll) li1i1;
        if (this.f31983LIL.length != iLI1Ll.f31983LIL.length || this.f17825I1l != iLI1Ll.f17825I1l) {
            return false;
        }
        LlLLL[] llLLLArr = this.f17844Ill;
        if (llLLLArr == null) {
            return iLI1Ll.f17844Ill == null;
        }
        LlLLL[] llLLLArr2 = iLI1Ll.f17844Ill;
        if (llLLLArr2 == null || (length = llLLLArr.length) != llLLLArr2.length) {
            return false;
        }
        for (int i = 0; i < length; i++) {
            if (this.f17844Ill[i] != iLI1Ll.f17844Ill[i]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: iIL丨, reason: contains not printable characters */
    public final void m14080iIL(C1187il c1187il, i11LL i11ll, iIl1il iil1il, boolean z) {
        IIiI iIiI;
        int i = this.f18149lILiL;
        if ((i & 7) == 2 && (iIiI = (IIiI) this.f17825I1l) != null) {
            Lil lil = iIiI.f473ILlLl;
            if ((lil.f18424ILlLl & 2) == 0 && (z || lil.f18423lilIL != 11)) {
                if ((i & 131072) == 0) {
                    i11ll.mo12990ill(c1187il, iIiI, this, 3, iil1il);
                }
                iil1il.mo129801(iIiI);
                i11ll.mo13002l(iIiI, 4);
            }
        }
        if (this.f17844Ill != null) {
            if ((this.f18149lILiL & 7) == 1) {
                m14161iL11ll(c1187il, (LlLLL) this.f17825I1l, this.f17845i1i[this.f31985l11IL - 1], i11ll, 0);
            }
            int length = this.f17844Ill.length - 1;
            for (int i2 = 0; i2 < length; i2++) {
                m14161iL11ll(c1187il, this.f17844Ill[i2], this.f17845i1i[this.f31985l11IL + i2], i11ll, 0);
            }
        }
    }

    @Override // p185lil.lI1I1
    /* JADX INFO: renamed from: ii丨丨LL, reason: contains not printable characters */
    public iIl1il mo14081iiLL(C1187il c1187il, i11LL i11ll, iIl1il iil1il, Ll1 ll1, boolean z) {
        LlLLL llLLL;
        int i;
        LlLLL[] llLLLArr = this.f17844Ill;
        int i2 = 0;
        int length = llLLLArr == null ? 0 : llLLLArr.length;
        boolean z2 = length == 0 || !llLLLArr[0].m711L11();
        boolean z3 = c1187il.m872IiL().f19115iILLL1 >= 3145728;
        int i3 = this.f18149lILiL & 7;
        if (i3 != 1) {
            if (i3 == 2) {
                IIiI iIiI = (IIiI) this.f17825I1l;
                if (!iil1il.Lil(iIiI)) {
                    c1187il.mo559IlL1ll1().iILi(iIiI, this, c1187il);
                }
                if ((iil1il.f31128IL1Iii & 3) == 0) {
                    iIiI.f21556Il1 = 1;
                } else if (iIiI.f21556Il1 == 0) {
                    iIiI.f21556Il1 = 2;
                }
                if (z2) {
                    m14080iIL(c1187il, i11ll, iil1il, true);
                }
            }
            llLLL = null;
        } else {
            llLLL = (LlLLL) this.f17825I1l;
            if (z2 || z3) {
                l1ILIl(c1187il, llLLL, 0, iil1il);
            }
            if (llLLL.m833l() && this.f17844Ill != null && c1187il.LIIIiI(llLLL) && !i11ll.ILL(llLLL.f21620lili.m14868l1L(), iil1il).mo12954ILl(llLLL)) {
                c1187il.mo559IlL1ll1().m161421ii(llLLL, this);
            }
        }
        if (z2) {
            LIIIiI(c1187il, iil1il);
        }
        if (this.f17844Ill != null) {
            while (true) {
                i = length - 1;
                if (i2 >= i) {
                    break;
                }
                LlLLL[] llLLLArr2 = this.f17844Ill;
                LlLLL llLLL2 = llLLLArr2[i2];
                i2++;
                if (!llLLLArr2[i2].m711L11() || z3) {
                    l1ILIl(c1187il, llLLL2, i2, iil1il);
                }
            }
            llLLL = this.f17844Ill[i];
        }
        if (z) {
            if (length == 0 && llLLL.m833l() && c1187il.LIIIiI(llLLL) && !i11ll.ILL(llLLL.f21620lili, iil1il).mo12954ILl(llLLL)) {
                c1187il.mo559IlL1ll1().m161421ii(llLLL, this);
            }
            l1ILIl(c1187il, llLLL, length, iil1il);
        }
        ILL ill = ll1.f17890iI1II;
        if (ill != null) {
            iil1il = ill.mo14023I(c1187il, i11ll, iil1il).i1();
        }
        if (llLLL.m831LlLLL()) {
            if (length == 0 && this.f31985l11IL == 1 && llLLL.m833l() && !z && c1187il.IlILI(llLLL)) {
                if (iil1il.iIi1(llLLL)) {
                    c1187il.mo559IlL1ll1().I1i1LL1(llLLL, this);
                } else {
                    i11ll.m13005IIi(llLLL, this, iil1il);
                }
                iil1il.mo12968lIII(llLLL);
            } else {
                c1187il.mo559IlL1ll1().l1Lll(llLLL, this);
                if (length == 0 && c1187il.IlILI(llLLL)) {
                    iil1il.mo12968lIII(llLLL);
                }
            }
        }
        l1ILIl(c1187il, llLLL, -1, iil1il);
        return iil1il;
    }

    public void l1ILIl(C1187il c1187il, LlLLL llLLL, int i, iIl1il iil1il) {
        int i2;
        int length;
        int length2;
        if ((iil1il.f31128IL1Iii & 1) == 0 && llLLL.llliI(c1187il) == iILLL1.f32995IL1Iii) {
            if (llLLL.m712LIll()) {
                if (i < 0) {
                    LlLLL[] llLLLArr = this.f17844Ill;
                    length2 = llLLLArr == null ? 0 : llLLLArr.length;
                } else {
                    length2 = i;
                }
                LlLLL llLLLM14084IiL = m14084IiL(length2);
                AbstractC3741ILl abstractC3741ILl = llLLLM14084IiL.f21620lili;
                if (c1187il.m922lL().iIli(abstractC3741ILl) || !Lil.lIlIl(abstractC3741ILl, c1187il.m922lL())) {
                    return;
                }
                m14085I(llLLL, i, ((LL) abstractC3741ILl).m644li1(llLLLM14084IiL, i >= 0, false));
                c1187il.mo559IlL1ll1().m16197L1(llLLLM14084IiL, this, i >= 0);
                return;
            }
            if (llLLL.m716ill()) {
                if (i == 0 || (i < 0 && this.f17847I1IlL == null)) {
                    i2 = (this.f18149lILiL & 8160) >> 5;
                } else {
                    int[] iArr = this.f17847I1IlL;
                    i2 = iArr[i < 0 ? iArr.length - 1 : i - 1];
                }
                if (i2 <= 0 || llLLL.f21620lili.mo548I() == c1187il.m922lL().mo548I()) {
                    return;
                }
                if (i < 0) {
                    LlLLL[] llLLLArr2 = this.f17844Ill;
                    length = llLLLArr2 == null ? 0 : llLLLArr2.length;
                } else {
                    length = i;
                }
                LlLLL llLLLM14084IiL2 = m14084IiL(length);
                m14085I(llLLL, i, ((LL) c1187il.m922lL().l1ILIl(i2)).m644li1(llLLLM14084IiL2, i >= 0, false));
                c1187il.mo559IlL1ll1().m16197L1(llLLLM14084IiL2, this, i >= 0);
            }
        }
    }

    public void lILIlI(int i, Lil lil) {
        if (lil == null) {
            return;
        }
        if (i == 0) {
            this.f31986l1LIiIl = lil;
            return;
        }
        if (this.f17846lIliI == null) {
            this.f17846lIliI = new Lil[this.f17844Ill.length];
        }
        this.f17846lIliI[i - 1] = lil;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x001b, code lost:
    
        if (r0 != 2) goto L14;
     */
    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public p18811.iILLL1 lIlIl() {
        /*
            r3 = this;
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil r0 = r3.f32223LlIILI
            int r0 = r0.f18423lilIL
            r1 = 5
            if (r0 == r1) goto Lc
            r1 = 33
            if (r0 == r1) goto Lc
            goto L1d
        Lc:
            丨11.iI丨LLL1 r0 = r3.f32221I1LI11
            丨11.iI丨LLL1 r1 = p18811.iILLL1.f32995IL1Iii
            if (r0 == r1) goto L13
            return r0
        L13:
            int r0 = r3.f18149lILiL
            r0 = r0 & 7
            r1 = 1
            if (r0 == r1) goto L20
            r2 = 2
            if (r0 == r2) goto L2d
        L1d:
            丨11.iI丨LLL1 r0 = p18811.iILLL1.f32995IL1Iii
            return r0
        L20:
            Il1iLLi.L丨lLLL[] r0 = r3.f17844Ill
            if (r0 != 0) goto L2d
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I r0 = r3.f17825I1l
            Il1iLLi.L丨lLLL r0 = (Il1iLLi.LlLLL) r0
            丨11.iI丨LLL1 r0 = r0.I11L()
            return r0
        L2d:
            Il1iLLi.L丨lLLL[] r0 = r3.f17844Ill
            int r2 = r0.length
            int r2 = r2 - r1
            r0 = r0[r2]
            丨11.iI丨LLL1 r0 = r0.I11L()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p185lil.ILI1Ll.lIlIl():丨11.iI丨LLL1");
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: l丨, reason: contains not printable characters */
    public iIl1il mo14082l(C1187il c1187il, i11LL i11ll, iIl1il iil1il, boolean z) {
        LlLLL[] llLLLArr = this.f17844Ill;
        int length = llLLLArr == null ? 0 : llLLLArr.length;
        boolean z2 = length == 0 ? z : !llLLLArr[0].m711L11();
        boolean z3 = c1187il.m872IiL().f19115iILLL1 >= 3145728;
        int i = this.f18149lILiL & 7;
        if (i == 1) {
            if (z2 || z3) {
                l1ILIl(c1187il, (LlLLL) this.f17825I1l, 0, iil1il);
            }
            LlLLL llLLL = (LlLLL) this.f17825I1l;
            if (this.f31985l11IL == 1 && llLLL.m833l() && c1187il.LIIIiI(llLLL) && !i11ll.ILL(llLLL.f21620lili.m14868l1L(), iil1il).mo12954ILl(llLLL)) {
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
        if (z2) {
            m14080iIL(c1187il, i11ll, iil1il, true);
        }
        if (z2) {
            LIIIiI(c1187il, iil1il);
        }
        if (this.f17844Ill != null) {
            int i2 = 0;
            while (i2 < length) {
                if ((i2 < length + (-1) ? !this.f17844Ill[i2 + 1].m711L11() : z) || z3) {
                    l1ILIl(c1187il, this.f17844Ill[i2], i2 + 1, iil1il);
                }
                i2++;
            }
        }
        return iil1il;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨ILI */
    public void mo14025ILI(C1187il c1187il, IiL iiL, boolean z) {
        int i = iiL.f31764I11L;
        iILLL1 iilll1 = this.f32221I1LI11;
        iILLL1 iilll12 = iILLL1.f32995IL1Iii;
        if (iilll1 == iilll12) {
            LlLLL llLLLLI1 = LI1(c1187il, iiL);
            if (llLLLLI1 != null) {
                boolean zM711L11 = llLLLLI1.m711L11();
                iILLL1 iilll1I11L = llLLLLI1.I11L();
                if (iilll1I11L != iilll12) {
                    if (!zM711L11) {
                        iiL.Ii11i();
                        iiL.m13862l();
                    }
                    if (z) {
                        iiL.m13869llI11I(iilll1I11L, this.f32222LIIiL);
                    }
                } else {
                    boolean z2 = llLLLLI1 == this.f17825I1l && (this.f31985l11IL == 1 || Lil.m14849iI1iI(llLLLLI1.f21620lili, c1187il.I11li1())) && this.f17844Ill == null;
                    LlLLL[] llLLLArr = this.f17844Ill;
                    Lil lilLLii1I = LLii1I(llLLLArr == null ? 0 : llLLLArr.length);
                    if (z || !((z2 || c1187il.m872IiL().f19115iILLL1 < 3145728) && (this.f32222LIIiL & 1024) == 0 && lilLLii1I == null)) {
                        int i2 = iiL.f31764I11L;
                        if (llLLLLI1.f21620lili == null) {
                            iiL.m13816llL1ii();
                            if (z) {
                                iiL.m13702I11IIi(this.f32222LIIiL);
                            } else {
                                iiL.m13862l();
                            }
                        } else {
                            LIiiILi[] lIiiILiArr = this.f31984Ll11LL11;
                            LIiiILi lIiiILi = lIiiILiArr == null ? null : lIiiILiArr[lIiiILiArr.length - 1];
                            if (lIiiILi == null) {
                                Lil lilM13701iIli1 = IiL.m13701iIli1(c1187il, llLLLLI1, m14078IlILil(), z2);
                                if (zM711L11) {
                                    iiL.LII((byte) -78, llLLLLI1, lilM13701iIli1);
                                } else {
                                    iiL.LII((byte) -76, llLLLLI1, lilM13701iIli1);
                                }
                            } else {
                                iiL.m13722I1ii((byte) -72, lIiiILi, null);
                            }
                            if (lilLLii1I != null) {
                                iiL.m13882LLlI1(lilLLii1I);
                            }
                            if (z) {
                                iiL.m13702I11IIi(this.f32222LIIiL);
                            } else {
                                int i3 = this.f32222LIIiL;
                                boolean z3 = (i3 & 1024) != 0;
                                if (z3) {
                                    iiL.m13702I11IIi(i3);
                                }
                                int i4 = (z3 ? mo14087l1L(c1187il) : llLLLLI1.f473ILlLl).f18423lilIL;
                                if (i4 == 7 || i4 == 8) {
                                    iiL.m13828I();
                                } else {
                                    iiL.m13862l();
                                }
                            }
                        }
                        long[] jArr = this.f17845i1i;
                        iiL.m13849LlI1(i2, (int) (jArr[jArr.length - 1] >>> 32));
                    } else if (!zM711L11) {
                        iiL.Ii11i();
                        iiL.m13862l();
                    }
                }
            }
        } else if (z) {
            iiL.m13869llI11I(iilll1, this.f32222LIIiL);
        }
        iiL.m13849LlI1(i, this.f32219ilIlIiI);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨IillIi, reason: contains not printable characters */
    public void mo14083IillIi(AbstractC1188ili abstractC1188ili, Lil lil, Lil lil2) {
        I1I i1i;
        if (lil == null || lil2 == null) {
            return;
        }
        LlLLL[] llLLLArr = this.f17844Ill;
        int length = llLLLArr == null ? 0 : llLLLArr.length;
        LlLLL llLLL = length == 0 ? ((this.f18149lILiL & 1) == 0 || (i1i = this.f17825I1l) == null || !i1i.Lil()) ? null : (LlLLL) this.f17825I1l : llLLLArr[length - 1];
        if (llLLL != null) {
            Lil lil3 = llLLL.mo715iI1iI().f473ILlLl;
            if (lil3.IL1().mo14863IL1iLI()) {
                Lil lilI1 = lil3.i1((lil2.ill1LI1l() || !lil.ill1LI1l()) ? lil : lil2);
                lILIlI(length, lilI1);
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

    /* JADX INFO: renamed from: 丨丨Ii丨L, reason: contains not printable characters */
    public LlLLL m14084IiL(int i) {
        return i == 0 ? ((LlLLL) this.f17825I1l).mo715iI1iI() : this.f17844Ill[i - 1].mo715iI1iI();
    }

    /* JADX INFO: renamed from: 丨丨I丨, reason: contains not printable characters */
    public void m14085I(LlLLL llLLL, int i, LIiiILi lIiiILi) {
        if (i < 0) {
            this.f17848Lii = lIiiILi;
            return;
        }
        if (this.f31984Ll11LL11 == null) {
            LlLLL[] llLLLArr = this.f17844Ill;
            this.f31984Ll11LL11 = new LIiiILi[llLLLArr != null ? 1 + llLLLArr.length : 1];
        }
        this.f31984Ll11LL11[i] = lIiiILi;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨丨l丨1L, reason: contains not printable characters */
    public Lil mo14087l1L(AbstractC1188ili abstractC1188ili) {
        Lil lil = this.f32223LlIILI;
        LlLLL[] llLLLArr = this.f17844Ill;
        Lil lilLLii1I = LLii1I(llLLLArr == null ? 0 : llLLLArr.length);
        if (lilLLii1I != null) {
            lil = lilLLii1I;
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

    public ILI1Ll(char[][] cArr, long[] jArr, int i, int i2) {
        this.f31983LIL = cArr;
        this.f17845i1i = jArr;
        this.f32219ilIlIiI = i;
        this.f32218ILiL = i2;
    }

    @Override // p185lil.lI1I1
    public void IlILI(C1187il c1187il, IiL iiL, I11li1 i11li1, boolean z) {
        boolean z2;
        LIiiILi lIiiILi;
        LlLLL llLLLLI1 = LI1(c1187il, iiL);
        LIlIlIL(c1187il, llLLLLI1, z);
        int length = 0;
        if (llLLLLI1 == this.f17825I1l && ((this.f31985l11IL == 1 || Lil.m14849iI1iI(llLLLLI1.f21620lili, c1187il.I11li1())) && this.f17844Ill == null)) {
            z2 = true;
        } else {
            z2 = false;
        }
        Lil lilM13701iIli1 = IiL.m13701iIli1(c1187il, llLLLLI1, m14078IlILil(), z2);
        LIiiILi[] lIiiILiArr = this.f31984Ll11LL11;
        if (lIiiILiArr == null) {
            lIiiILi = null;
        } else {
            lIiiILi = lIiiILiArr[lIiiILiArr.length - 1];
        }
        if (llLLLLI1.m711L11()) {
            if (lIiiILi == null) {
                iiL.LII((byte) -78, llLLLLI1, lilM13701iIli1);
            } else {
                iiL.m13722I1ii((byte) -72, lIiiILi, lilM13701iIli1);
            }
        } else {
            iiL.I1();
            if (lIiiILi == null) {
                iiL.LII((byte) -76, llLLLLI1, null);
            } else {
                iiL.m13722I1ii((byte) -72, lIiiILi, null);
            }
        }
        LlLLL[] llLLLArr = this.f17844Ill;
        if (llLLLArr != null) {
            length = llLLLArr.length;
        }
        Lil lilLLii1I = LLii1I(length);
        if (lilLLii1I != null) {
            iiL.m13882LLlI1(lilLLii1I);
        } else {
            lilLLii1I = llLLLLI1.f473ILlLl;
        }
        if (z) {
            if (llLLLLI1.m711L11()) {
                int i = lilLLii1I.f18423lilIL;
                if (i != 7 && i != 8) {
                    iiL.I1();
                } else {
                    iiL.m13853i11i();
                }
            } else {
                int i2 = lilLLii1I.f18423lilIL;
                if (i2 != 7 && i2 != 8) {
                    iiL.l1Lll();
                } else {
                    iiL.L1iI1();
                }
            }
        }
        iiL.m13702I11IIi(this.f32222LIIiL);
        iiL.m13869llI11I(i11li1.f17890iI1II.f32221I1LI11, this.f32222LIIiL);
        iiL.II1l(i11li1.f31960LIL, this.f32222LIIiL & 15);
        iiL.m13702I11IIi(i11li1.f17813i1i);
        m14162iIli1(c1187il, iiL, llLLLLI1, this.f17848Lii, m14078IlILil(), false, false);
    }

    /* JADX INFO: renamed from: I丨丨iILI, reason: contains not printable characters */
    public void m14079IiILI(IiL iiL) {
        iiL.m13758L11I();
    }

    @Override // p185lil.lI1I1, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    public boolean LIlLi(C1187il c1187il, i11LL i11ll, iIl1il iil1il, int i) {
        LlLLL llLLL;
        long j;
        if (super.LIlLi(c1187il, i11ll, iil1il, i)) {
            return true;
        }
        LlLLL[] llLLLArr = this.f17844Ill;
        if (llLLLArr == null) {
            if ((this.f18149lILiL & 7) == 1) {
                llLLL = (LlLLL) this.f17825I1l;
                j = this.f17845i1i[0];
            } else {
                llLLL = null;
                j = 0;
            }
        } else {
            llLLL = llLLLArr[llLLLArr.length - 1];
            long[] jArr = this.f17845i1i;
            j = jArr[jArr.length - 1];
        }
        LlLLL llLLL2 = llLLL;
        if (llLLL2 == null) {
            return false;
        }
        return m14161iL11ll(c1187il, llLLL2, j, i11ll, i);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(IL1Iii iL1Iii, C1187il c1187il) {
        iL1Iii.m1383LiI1(this, c1187il);
        iL1Iii.LI11(this, c1187il);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: ii丨1 */
    public void mo14048ii1(IL1Iii iL1Iii, IL il2) {
        iL1Iii.I1Iili1(this, il2);
        iL1Iii.LiL1(this, il2);
    }

    @Override // p185lil.lI1I1
    public void l11(C1187il c1187il, IiL iiL, ILL ill, int i, int i2, boolean z) {
        boolean z2;
        LIiiILi lIiiILi;
        LlLLL llLLLLI1 = LI1(c1187il, iiL);
        LIlIlIL(c1187il, llLLLLI1, z);
        int length = 0;
        if (llLLLLI1 == this.f17825I1l && ((this.f31985l11IL == 1 || Lil.m14849iI1iI(llLLLLI1.f21620lili, c1187il.I11li1())) && this.f17844Ill == null)) {
            z2 = true;
        } else {
            z2 = false;
        }
        Lil lilM13701iIli1 = IiL.m13701iIli1(c1187il, llLLLLI1, m14078IlILil(), z2);
        LIiiILi[] lIiiILiArr = this.f31984Ll11LL11;
        if (lIiiILiArr == null) {
            lIiiILi = null;
        } else {
            lIiiILi = lIiiILiArr[lIiiILiArr.length - 1];
        }
        if (llLLLLI1.m711L11()) {
            if (lIiiILi == null) {
                iiL.LII((byte) -78, llLLLLI1, lilM13701iIli1);
            } else {
                iiL.m13722I1ii((byte) -72, lIiiILi, null);
            }
        } else {
            iiL.I1();
            if (lIiiILi == null) {
                iiL.LII((byte) -76, llLLLLI1, lilM13701iIli1);
            } else {
                iiL.m13722I1ii((byte) -72, lIiiILi, null);
            }
        }
        int i3 = (this.f32222LIIiL & 255) >> 4;
        if (i3 != 0 && i3 != 1 && i3 != 11) {
            LlLLL[] llLLLArr = this.f17844Ill;
            if (llLLLArr != null) {
                length = llLLLArr.length;
            }
            Lil lilLLii1I = LLii1I(length);
            if (lilLLii1I != null) {
                iiL.m13882LLlI1(lilLLii1I);
            }
            iiL.m13702I11IIi(this.f32222LIIiL);
            if (ill == lIlii.f32346l1LIiIl) {
                iiL.m13869llI11I(ill.f32221I1LI11, this.f32222LIIiL);
            } else {
                ill.mo14025ILI(c1187il, iiL, true);
            }
            iiL.II1l(i, i3);
            iiL.m13702I11IIi(i2);
        } else {
            iiL.m13855iIIi1(c1187il, null, ill);
        }
        m14162iIli1(c1187il, iiL, llLLLLI1, this.f17848Lii, m14078IlILil(), false, z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0028, code lost:
    
        if (r2 != 7) goto L115;
     */
    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨IlL1ll1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil mo14022IlL1ll1(Il1iLLi.C1187il r15) {
        /*
            Method dump skipped, instruction units count: 506
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p185lil.ILI1Ll.mo14022IlL1ll1(Il1iLLi.丨il):org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil");
    }

    /* JADX INFO: renamed from: 丨丨LllL, reason: contains not printable characters */
    public Lil m14086LllL(C1187il c1187il) {
        I1I i1iM14917LIl = c1187il.llliI().m14917LIl(this.f31983LIL, c1187il.mo878LL());
        if (i1iM14917LIl instanceof Lil) {
            this.f31985l11IL = -1;
            this.f17825I1l = i1iM14917LIl;
            c1187il.mo559IlL1ll1().m16150II(this, (Lil) this.f17825I1l);
            return null;
        }
        I1I i1i = this.f17825I1l;
        if (i1i instanceof LII) {
            c1187il.mo559IlL1ll1().m16184LLi1(this, (LlLLL) this.f17825I1l);
            return null;
        }
        if (!(i1i instanceof IillIi) && !(i1i instanceof i1)) {
            c1187il.mo559IlL1ll1().Li1IL(this, this.f17825I1l);
            return null;
        }
        c1187il.mo559IlL1ll1().m16150II(this, (Lil) this.f17825I1l);
        return null;
    }
}
