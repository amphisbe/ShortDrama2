package p185lil;

import Il1iLLi.AbstractC1185IiIi;
import Il1iLLi.AbstractC1188ili;
import Il1iLLi.C1187il;
import Il1iLLi.I1L11L;
import Il1iLLi.IIiI;
import Il1iLLi.ILLIi;
import Il1iLLi.IillIi;
import Il1iLLi.InterfaceC1178LlIl;
import Il1iLLi.L11;
import Il1iLLi.LII;
import Il1iLLi.LL;
import Il1iLLi.LiL1;
import Il1iLLi.LlLLL;
import Il1iLLi.i1;
import L1IIlli.IL1Iii;
import lLL.i11LL;
import lLL.iIl1il;
import org.apache.commons.io.FilenameUtils;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.lIlii;
import org.greenrobot.eclipse.jdt.internal.compiler.flow.UnconditionalFlowInfo;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.IiL;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil;
import p046LIIi.ILil;
import p18811.iILLL1;

/* JADX INFO: renamed from: l丨丨il.丨丨, reason: contains not printable characters */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class C1110 extends lI1I1 implements InterfaceC1178LlIl {

    /* JADX INFO: renamed from: I1l丨, reason: contains not printable characters */
    public ILL f17970I1l;

    /* JADX INFO: renamed from: I丨ll丨, reason: contains not printable characters */
    public long f17971Ill;

    /* JADX INFO: renamed from: LIL, reason: collision with root package name */
    public LlLLL f32137LIL;

    /* JADX INFO: renamed from: i丨1i, reason: contains not printable characters */
    public I1L11L[] f17972i1i;

    /* JADX INFO: renamed from: i丨I1丨II, reason: contains not printable characters */
    public char[] f17973iI1II;

    /* JADX INFO: renamed from: l11IL, reason: collision with root package name */
    public Lil f32138l11IL;

    /* JADX INFO: renamed from: 丨I1IlL, reason: contains not printable characters */
    public Lil f17974I1IlL;

    @Override // Il1iLLi.InterfaceC1178LlIl
    public IiL Ilil(AbstractC1188ili abstractC1188ili) {
        return null;
    }

    @Override // p185lil.lI1I1, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: I丨 */
    public iIl1il mo14023I(C1187il c1187il, i11LL i11ll, iIl1il iil1il) {
        return mo14082l(c1187il, i11ll, iil1il, true);
    }

    @Override // Il1iLLi.InterfaceC1178LlIl
    /* JADX INFO: renamed from: L11丨丨丨1 */
    public void mo695L111(int i) {
    }

    @Override // p185lil.lI1I1
    /* JADX INFO: renamed from: ii丨丨LL */
    public iIl1il mo14081iiLL(C1187il c1187il, i11LL i11ll, iIl1il iil1il, Ll1 ll1, boolean z) {
        if (z) {
            if (this.f32137LIL.m833l() && this.f17970I1l.mo14046L11() && c1187il.LIIIiI(this.f32137LIL) && !i11ll.ILL(this.f32137LIL.f21620lili.m14868l1L(), iil1il).mo12954ILl(this.f32137LIL)) {
                c1187il.mo559IlL1ll1().m161421ii(this.f32137LIL, this);
            }
            I1i1LL1(c1187il, iil1il, true);
        }
        UnconditionalFlowInfo unconditionalFlowInfoI1 = this.f17970I1l.mo14082l(c1187il, i11ll, iil1il, true ^ this.f32137LIL.m711L11()).i1();
        this.f17970I1l.LII(c1187il, i11ll, unconditionalFlowInfoI1);
        ILL ill = ll1.f17890iI1II;
        if (ill != null) {
            unconditionalFlowInfoI1 = ill.mo14023I(c1187il, i11ll, unconditionalFlowInfoI1).i1();
        }
        I1i1LL1(c1187il, unconditionalFlowInfoI1, false);
        if (!this.f32137LIL.m831LlLLL()) {
            if ((this.f32137LIL.m832lIII() || this.f32137LIL.f473ILlLl.mo14863IL1iLI()) && !z && this.f17970I1l.mo14046L11()) {
                ILL ill2 = this.f17970I1l;
                if (!(ill2 instanceof C1iIl) && Lil.m14849iI1iI(ill2.f32223LlIILI, this.f32137LIL.f21620lili) && (this.f17970I1l.f18149lILiL & 534773760) == 0) {
                    unconditionalFlowInfoI1.mo12968lIII(this.f32137LIL);
                }
            }
            return unconditionalFlowInfoI1;
        }
        if (this.f32137LIL.m833l() && !z && this.f17970I1l.mo14046L11()) {
            ILL ill3 = this.f17970I1l;
            if (!(ill3 instanceof C1iIl) && (ill3.f18149lILiL & 534773760) == 0 && c1187il.IlILI(this.f32137LIL)) {
                if (unconditionalFlowInfoI1.iIi1(this.f32137LIL)) {
                    c1187il.mo559IlL1ll1().I1i1LL1(this.f32137LIL, this);
                } else {
                    i11ll.m13005IIi(this.f32137LIL, this, unconditionalFlowInfoI1);
                }
                unconditionalFlowInfoI1.mo12968lIII(this.f32137LIL);
                return unconditionalFlowInfoI1;
            }
        }
        c1187il.mo559IlL1ll1().l1Lll(this.f32137LIL, this);
        return unconditionalFlowInfoI1;
    }

    @Override // Il1iLLi.InterfaceC1178LlIl
    /* JADX INFO: renamed from: lI丨II */
    public /* synthetic */ int mo698lIII() {
        return L11.ILil(this);
    }

    @Override // Il1iLLi.InterfaceC1178LlIl
    /* JADX INFO: renamed from: lI丨lii */
    public Lil[] mo699lIlii() {
        return null;
    }

    @Override // Il1iLLi.InterfaceC1178LlIl
    public /* synthetic */ int llliI() {
        return L11.IL1Iii(this);
    }

    public void I1i1LL1(C1187il c1187il, iIl1il iil1il, boolean z) {
        if ((iil1il.f31128IL1Iii & 1) != 0) {
            return;
        }
        LlLLL llLLLMo715iI1iI = this.f32137LIL.mo715iI1iI();
        if (this.f32137LIL.m712LIll()) {
            if (!c1187il.m922lL().iIli(llLLLMo715iI1iI.f21620lili) && Lil.lIlIl(c1187il.m922lL(), llLLLMo715iI1iI.f21620lili) && this.f32137LIL.llliI(c1187il) == iILLL1.f32995IL1Iii) {
                if (this.f17972i1i == null) {
                    this.f17972i1i = new I1L11L[2];
                }
                this.f17972i1i[!z ? 1 : 0] = ((LL) llLLLMo715iI1iI.f21620lili).m644li1(llLLLMo715iI1iI, z, false);
                c1187il.mo559IlL1ll1().m16197L1(llLLLMo715iI1iI, this, z);
                return;
            }
            return;
        }
        ILL ill = this.f17970I1l;
        if (ill instanceof l) {
            LL ll2 = (LL) ((l) ill).f17949iI1II;
            if (this.f17972i1i == null) {
                this.f17972i1i = new I1L11L[2];
            }
            this.f17972i1i[!z ? 1 : 0] = ll2.m644li1(llLLLMo715iI1iI, z, iIlLiL());
            c1187il.mo559IlL1ll1().m16197L1(llLLLMo715iI1iI, this, z);
            return;
        }
        if (!this.f32137LIL.m716ill() || (this.f18149lILiL & 8160) == 0) {
            return;
        }
        LiL1 liL1Mo548I = this.f32137LIL.f21620lili.mo548I();
        LL llM922lL = c1187il.m922lL();
        if (liL1Mo548I != llM922lL.mo548I()) {
            LL ll3 = (LL) llM922lL.l1ILIl((this.f18149lILiL & 8160) >> 5);
            if (this.f17972i1i == null) {
                this.f17972i1i = new I1L11L[2];
            }
            this.f17972i1i[!z ? 1 : 0] = ll3.m644li1(llLLLMo715iI1iI, z, iIlLiL());
            c1187il.mo559IlL1ll1().m16197L1(llLLLMo715iI1iI, this, z);
        }
    }

    @Override // Il1iLLi.InterfaceC1178LlIl
    public boolean IL1Iii() {
        ILL ill = this.f17970I1l;
        return ill != null && ill.mo14045LllI11();
    }

    @Override // p185lil.lI1I1
    public void IlILI(C1187il c1187il, p178lLIL.IiL iiL, I11li1 i11li1, boolean z) {
        I1L11L i1l11l;
        Lil lil;
        I1L11L i1l11l2;
        LIlIlIL(c1187il, this.f32137LIL, z);
        LlLLL llLLLMo715iI1iI = this.f32137LIL.mo715iI1iI();
        ILL ill = this.f17970I1l;
        boolean zM711L11 = llLLLMo715iI1iI.m711L11();
        ill.mo14025ILI(c1187il, iiL, !zM711L11);
        if (zM711L11) {
            I1L11L[] i1l11lArr = this.f17972i1i;
            if (i1l11lArr == null || (i1l11l2 = i1l11lArr[0]) == null) {
                iiL.LII((byte) -78, llLLLMo715iI1iI, p178lLIL.IiL.m13701iIli1(c1187il, llLLLMo715iI1iI, this.f17974I1IlL, this.f17970I1l.mo14198LIll()));
            } else {
                iiL.m13722I1ii((byte) -72, i1l11l2, null);
            }
        } else {
            iiL.I1();
            I1L11L[] i1l11lArr2 = this.f17972i1i;
            if (i1l11lArr2 == null || (i1l11l = i1l11lArr2[0]) == null) {
                iiL.LII((byte) -76, llLLLMo715iI1iI, p178lLIL.IiL.m13701iIli1(c1187il, llLLLMo715iI1iI, this.f17974I1IlL, this.f17970I1l.mo14198LIll()));
            } else {
                iiL.m13722I1ii((byte) -72, i1l11l, null);
            }
        }
        Lil lil2 = this.f32138l11IL;
        if (lil2 != null) {
            iiL.m13882LLlI1(lil2);
            lil = this.f32138l11IL;
        } else {
            lil = llLLLMo715iI1iI.f473ILlLl;
        }
        if (z) {
            if (zM711L11) {
                int i = lil.f18423lilIL;
                if (i == 7 || i == 8) {
                    iiL.m13853i11i();
                } else {
                    iiL.I1();
                }
            } else {
                int i2 = lil.f18423lilIL;
                if (i2 == 7 || i2 == 8) {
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
        I1L11L[] i1l11lArr3 = this.f17972i1i;
        m14162iIli1(c1187il, iiL, llLLLMo715iI1iI, i1l11lArr3 != null ? i1l11lArr3[1] : null, this.f17974I1IlL, this.f17970I1l.mo14198LIll(), false);
    }

    @Override // p185lil.lI1I1
    /* JADX INFO: renamed from: IlL丨Ll */
    public LlLLL mo14043IlLLl() {
        return this.f32137LIL;
    }

    @Override // p185lil.lI1I1
    public void IliI(C1187il c1187il, p178lLIL.IiL iiL, Ll1 ll1, boolean z) {
        int i = iiL.f31764I11L;
        LlLLL llLLLMo715iI1iI = this.f32137LIL.mo715iI1iI();
        this.f17970I1l.mo14025ILI(c1187il, iiL, !llLLLMo715iI1iI.m711L11());
        iiL.m13849LlI1(i, this.f32219ilIlIiI);
        ll1.f17890iI1II.mo14025ILI(c1187il, iiL, true);
        I1L11L[] i1l11lArr = this.f17972i1i;
        m14162iIli1(c1187il, iiL, llLLLMo715iI1iI, i1l11lArr == null ? null : i1l11lArr[1], this.f17974I1IlL, this.f17970I1l.mo14198LIll(), z);
        if (z) {
            iiL.m13702I11IIi(ll1.f32222LIIiL);
        }
    }

    @Override // Il1iLLi.InterfaceC1178LlIl
    /* JADX INFO: renamed from: I丨iL */
    public void mo694IiL(AbstractC3741ILl abstractC3741ILl) {
        this.f17974I1IlL = abstractC3741ILl;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: LLi丨l */
    public StringBuffer mo14032LLil(int i, StringBuffer stringBuffer) {
        StringBuffer stringBufferMo14032LLil = this.f17970I1l.mo14032LLil(0, stringBuffer);
        stringBufferMo14032LLil.append(FilenameUtils.EXTENSION_SEPARATOR);
        stringBufferMo14032LLil.append(this.f17973iI1II);
        return stringBufferMo14032LLil;
    }

    @Override // p185lil.lI1I1
    /* JADX INFO: renamed from: Lil丨I丨 */
    public LlLLL mo14044LilI() {
        return this.f32137LIL;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    public AbstractC1185IiIi Ll1(boolean z) {
        LlLLL llLLL = this.f32137LIL;
        if (llLLL == null) {
            return null;
        }
        if (z || (llLLL.f475i1iIiI & 108086391056891904L) != 0) {
            return llLLL;
        }
        return null;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii, Il1iLLi.InterfaceC1178LlIl
    /* JADX INFO: renamed from: Ll丨1 */
    public boolean mo696Ll1() {
        return this.f17970I1l.mo696Ll1();
    }

    @Override // p185lil.lI1I1
    public boolean i1iL1(lI1I1 li1i1) {
        char[][] cArrIlll = null;
        cArr = null;
        cArr = null;
        char[] cArr = null;
        if (this.f17970I1l.mo14046L11() && !(this.f17970I1l instanceof C1iIl)) {
            if (li1i1 instanceof iIlL1) {
                cArr = ((iIlL1) li1i1).f32058LIL;
            } else if (li1i1 instanceof C1110) {
                C1110 c1110 = (C1110) li1i1;
                if (c1110.f17970I1l.mo14046L11() && !(c1110.f17970I1l instanceof C1iIl)) {
                    cArr = c1110.f17973iI1II;
                }
            }
            return cArr != null && ILil.I11li1(this.f17973iI1II, cArr);
        }
        char[][] cArrIlll2 = illl(1);
        if (cArrIlll2 == null) {
            return false;
        }
        if (li1i1 instanceof C1110) {
            cArrIlll = ((C1110) li1i1).illl(1);
        } else if (li1i1 instanceof ILI1Ll) {
            ILI1Ll iLI1Ll = (ILI1Ll) li1i1;
            if (iLI1Ll.f17825I1l instanceof IIiI) {
                return false;
            }
            cArrIlll = iLI1Ll.f31983LIL;
        }
        return ILil.m1975l(cArrIlll2, cArrIlll);
    }

    public boolean iIlLiL() {
        return this.f17970I1l.mo14191();
    }

    public final char[][] illl(int i) {
        if (this.f17970I1l.mo14046L11() && !(this.f17970I1l instanceof C1iIl)) {
            char[][] cArr = new char[i][];
            cArr[0] = this.f17973iI1II;
            return cArr;
        }
        ILL ill = this.f17970I1l;
        if (!(ill instanceof C1110)) {
            return null;
        }
        char[][] cArrIlll = ((C1110) ill).illl(i + 1);
        if (cArrIlll != null) {
            cArrIlll[cArrIlll.length - i] = this.f17973iI1II;
        }
        return cArrIlll;
    }

    @Override // p185lil.lI1I1
    public void l11(C1187il c1187il, p178lLIL.IiL iiL, ILL ill, int i, int i2, boolean z) {
        I1L11L i1l11l;
        I1L11L i1l11l2;
        LIlIlIL(c1187il, this.f32137LIL, z);
        LlLLL llLLLMo715iI1iI = this.f32137LIL.mo715iI1iI();
        ILL ill2 = this.f17970I1l;
        boolean zM711L11 = llLLLMo715iI1iI.m711L11();
        ill2.mo14025ILI(c1187il, iiL, !zM711L11);
        if (zM711L11) {
            I1L11L[] i1l11lArr = this.f17972i1i;
            if (i1l11lArr == null || (i1l11l2 = i1l11lArr[0]) == null) {
                iiL.LII((byte) -78, llLLLMo715iI1iI, p178lLIL.IiL.m13701iIli1(c1187il, llLLLMo715iI1iI, this.f17974I1IlL, this.f17970I1l.mo14198LIll()));
            } else {
                iiL.m13722I1ii((byte) -72, i1l11l2, null);
            }
        } else {
            iiL.I1();
            I1L11L[] i1l11lArr2 = this.f17972i1i;
            if (i1l11lArr2 == null || (i1l11l = i1l11lArr2[0]) == null) {
                iiL.LII((byte) -76, llLLLMo715iI1iI, p178lLIL.IiL.m13701iIli1(c1187il, llLLLMo715iI1iI, this.f17974I1IlL, this.f17970I1l.mo14198LIll()));
            } else {
                iiL.m13722I1ii((byte) -72, i1l11l, null);
            }
        }
        int i3 = (this.f32222LIIiL & 255) >> 4;
        if (i3 == 0 || i3 == 1 || i3 == 11) {
            iiL.m13855iIIi1(c1187il, null, ill);
        } else {
            Lil lil = this.f32138l11IL;
            if (lil != null) {
                iiL.m13882LLlI1(lil);
            }
            iiL.m13702I11IIi(this.f32222LIIiL);
            if (ill == lIlii.f32346l1LIiIl) {
                iiL.m13869llI11I(ill.f32221I1LI11, this.f32222LIIiL);
            } else {
                ill.mo14025ILI(c1187il, iiL, true);
            }
            iiL.II1l(i, i3);
            iiL.m13702I11IIi(i2);
        }
        I1L11L[] i1l11lArr3 = this.f17972i1i;
        m14162iIli1(c1187il, iiL, llLLLMo715iI1iI, i1l11lArr3 != null ? i1l11lArr3[1] : null, this.f17974I1IlL, this.f17970I1l.mo14198LIll(), z);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    public iILLL1 lIlIl() {
        Lil lil = this.f32223LlIILI;
        if (lil == null) {
            return iILLL1.f32995IL1Iii;
        }
        int i = lil.f18423lilIL;
        if (i != 5 && i != 33) {
            return iILLL1.f32995IL1Iii;
        }
        iILLL1 iilll1 = this.f32221I1LI11;
        return iilll1 != iILLL1.f32995IL1Iii ? iilll1 : this.f32137LIL.I11L();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: l丨 */
    public iIl1il mo14082l(C1187il c1187il, i11LL i11ll, iIl1il iil1il, boolean z) {
        boolean zM711L11 = this.f32137LIL.m711L11();
        this.f17970I1l.mo14082l(c1187il, i11ll, iil1il, !zM711L11);
        if (!zM711L11) {
            this.f17970I1l.LIlLi(c1187il, i11ll, iil1il, 1);
        }
        if (z || c1187il.m872IiL().f19115iILLL1 >= 3145728) {
            I1i1LL1(c1187il, iil1il, true);
        }
        if (c1187il.m872IiL().f19115iILLL1 >= 3342336) {
            LlLLL llLLL = this.f32137LIL;
            if (this.f17970I1l.mo14046L11() && llLLL.m833l() && c1187il.LIIIiI(llLLL) && !i11ll.ILL(llLLL.f21620lili.m14868l1L(), iil1il).mo12954ILl(llLLL)) {
                c1187il.mo559IlL1ll1().m161421ii(llLLL, this);
            }
        }
        return iil1il;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨ILI */
    public void mo14025ILI(C1187il c1187il, p178lLIL.IiL iiL, boolean z) {
        I1L11L i1l11l;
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
        LlLLL llLLLMo715iI1iI = this.f32137LIL.mo715iI1iI();
        boolean zM711L11 = llLLLMo715iI1iI.m711L11();
        boolean z2 = this.f17970I1l instanceof C3712i;
        iILLL1 iilll1I11L = llLLLMo715iI1iI.I11L();
        if (iilll1I11L != iilll12) {
            if (!z2) {
                this.f17970I1l.mo14025ILI(c1187il, iiL, !zM711L11);
                if (!zM711L11) {
                    iiL.Ii11i();
                    iiL.m13862l();
                }
            }
            if (z) {
                iiL.m13869llI11I(iilll1I11L, this.f32222LIIiL);
            }
            iiL.m13849LlI1(i, this.f32219ilIlIiI);
            return;
        }
        if (z || !((z2 || c1187il.m872IiL().f19115iILLL1 < 3145728) && (this.f32222LIIiL & 1024) == 0 && this.f32138l11IL == null)) {
            this.f17970I1l.mo14025ILI(c1187il, iiL, !zM711L11);
            if ((this.f18149lILiL & 262144) != 0) {
                iiL.m13882LLlI1(this.f17974I1IlL);
            }
            i = iiL.f31764I11L;
            if (llLLLMo715iI1iI.f21620lili == null) {
                iiL.m13816llL1ii();
                if (z) {
                    iiL.m13702I11IIi(this.f32222LIIiL);
                } else {
                    iiL.m13862l();
                }
            } else {
                I1L11L[] i1l11lArr = this.f17972i1i;
                if (i1l11lArr == null || (i1l11l = i1l11lArr[0]) == null) {
                    Lil lilM13701iIli1 = p178lLIL.IiL.m13701iIli1(c1187il, llLLLMo715iI1iI, this.f17974I1IlL, this.f17970I1l.mo14198LIll());
                    if (zM711L11) {
                        iiL.LII((byte) -78, llLLLMo715iI1iI, lilM13701iIli1);
                    } else {
                        iiL.LII((byte) -76, llLLLMo715iI1iI, lilM13701iIli1);
                    }
                } else {
                    iiL.m13722I1ii((byte) -72, i1l11l, null);
                }
                Lil lil = this.f32138l11IL;
                if (lil != null) {
                    iiL.m13882LLlI1(lil);
                }
                if (z) {
                    iiL.m13702I11IIi(this.f32222LIIiL);
                } else {
                    int i2 = this.f32222LIIiL;
                    boolean z3 = (i2 & 1024) != 0;
                    if (z3) {
                        iiL.m13702I11IIi(i2);
                    }
                    int i3 = (z3 ? mo14087l1L(c1187il) : llLLLMo715iI1iI.f473ILlLl).f18423lilIL;
                    if (i3 == 7 || i3 == 8) {
                        iiL.m13828I();
                    } else {
                        iiL.m13862l();
                    }
                }
            }
        } else if (!z2) {
            this.f17970I1l.mo14025ILI(c1187il, iiL, !zM711L11);
            if (!zM711L11) {
                iiL.Ii11i();
                iiL.m13862l();
            }
        } else if (zM711L11 && Lil.lIlIl(this.f32137LIL.mo715iI1iI().f21620lili, this.f17974I1IlL.mo569I1L11L())) {
            I1L11L[] i1l11lArr2 = this.f17972i1i;
            I1L11L i1l11l2 = i1l11lArr2 == null ? null : i1l11lArr2[0];
            if (i1l11l2 == null) {
                iiL.LII((byte) -78, llLLLMo715iI1iI, p178lLIL.IiL.m13701iIli1(c1187il, llLLLMo715iI1iI, this.f17974I1IlL, this.f17970I1l.mo14198LIll()));
            } else {
                iiL.m13722I1ii((byte) -72, i1l11l2, null);
            }
            int i4 = llLLLMo715iI1iI.f473ILlLl.f18423lilIL;
            if (i4 == 7 || i4 == 8) {
                iiL.m13828I();
            } else {
                iiL.m13862l();
            }
        }
        iiL.m13849LlI1(i, this.f32218ILiL);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨IillIi */
    public void mo14083IillIi(AbstractC1188ili abstractC1188ili, Lil lil, Lil lil2) {
        if (lil == null || lil2 == null) {
            return;
        }
        LlLLL llLLL = this.f32137LIL;
        if (llLLL != null && llLLL.Lil()) {
            LlLLL llLLLMo715iI1iI = this.f32137LIL.mo715iI1iI();
            if (llLLLMo715iI1iI.f473ILlLl.IL1().mo14863IL1iLI()) {
                Lil lilI1 = llLLLMo715iI1iI.f473ILlLl.i1((lil2.ill1LI1l() || !lil.ill1LI1l()) ? lil : lil2);
                this.f32138l11IL = lilI1;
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

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨IlL1ll1 */
    public Lil mo14022IlL1ll1(C1187il c1187il) {
        boolean z;
        ILL ill = this.f17970I1l;
        if (ill instanceof lIlii) {
            ill.f18149lILiL |= 32;
            z = true;
        } else {
            z = false;
        }
        Lil lilMo14022IlL1ll1 = ill.mo14022IlL1ll1(c1187il);
        this.f17974I1IlL = lilMo14022IlL1ll1;
        if (lilMo14022IlL1ll1 == null) {
            this.f32221I1LI11 = iILLL1.f32995IL1Iii;
            return null;
        }
        if (z && Lil.m14849iI1iI(((lIlii) this.f17970I1l).f17936I1l.f32223LlIILI, lilMo14022IlL1ll1)) {
            c1187il.mo559IlL1ll1().m15963LiL1Li((lIlii) this.f17970I1l);
        }
        LlLLL llLLLM866I1L11L = c1187il.m866I1L11L(this.f17974I1IlL, this.f17973iI1II, this);
        this.f32137LIL = llLLLM866I1L11L;
        if (!llLLLM866I1L11L.Lil()) {
            this.f32221I1LI11 = iILLL1.f32995IL1Iii;
            if (this.f17970I1l.f32223LlIILI instanceof IillIi) {
                return null;
            }
            AbstractC3741ILl abstractC3741ILl = llLLLM866I1L11L.f21620lili;
            if (abstractC3741ILl == null || !abstractC3741ILl.l1Lll() || !(abstractC3741ILl.mo581i1lL1l() instanceof i1)) {
                c1187il.mo559IlL1ll1().m16192Lilil(this, this.f17974I1IlL);
            }
            if (llLLLM866I1L11L instanceof LII) {
                LII lii = (LII) llLLLM866I1L11L;
                LlLLL llLLL = lii.f389ilILI;
                int iMo605lIlii = lii.mo605lIlii();
                if ((iMo605lIlii == 2 || iMo605lIlii == 5 || iMo605lIlii == 6 || iMo605lIlii == 7) && llLLL != null) {
                    llLLLM866I1L11L = llLLL;
                }
            }
            if (!llLLLM866I1L11L.Lil()) {
                return null;
            }
        }
        Lil lil = this.f17974I1IlL;
        Lil lilM14852LIl = lil.m14852LIl(llLLLM866I1L11L.f21620lili);
        this.f17974I1IlL = lilM14852LIl;
        this.f17970I1l.mo14083IillIi(c1187il, lilM14852LIl, lilM14852LIl);
        if (Lil.lIlIl(this.f17974I1IlL, lil) && Lil.lIlIl(this.f17970I1l.mo14087l1L(c1187il), this.f17974I1IlL)) {
            this.f18149lILiL |= 262144;
        }
        if (m14521IIi(llLLLM866I1L11L, c1187il, this.f18149lILiL)) {
            c1187il.mo559IlL1ll1().m16206iIIi1(llLLLM866I1L11L, this);
        }
        boolean zMo14198LIll = this.f17970I1l.mo14198LIll();
        this.f32221I1LI11 = zMo14198LIll ? llLLLM866I1L11L.llliI(c1187il) : iILLL1.f32995IL1Iii;
        if (llLLLM866I1L11L.m711L11()) {
            if (!zMo14198LIll) {
                ILL ill2 = this.f17970I1l;
                if (!(ill2 instanceof I1IILIIL) || (((I1IILIIL) ill2).f18149lILiL & 4) == 0) {
                    c1187il.mo559IlL1ll1().m16160IiLL(this, llLLLM866I1L11L);
                }
            }
            AbstractC3741ILl abstractC3741ILl2 = this.f32137LIL.f21620lili;
            if (!zMo14198LIll && Lil.lIlIl(abstractC3741ILl2, this.f17974I1IlL) && abstractC3741ILl2.mo627L111(c1187il)) {
                c1187il.mo559IlL1ll1().Il1(this, llLLLM866I1L11L);
            }
            if (abstractC3741ILl2.mo14778i1I1I1l() && !c1187il.mo921ili()) {
                ILLIi iLLIiM924llI11I = c1187il.m924llI11I();
                LL llM922lL = c1187il.m922lL();
                if (this.f32221I1LI11 == iILLL1.f32995IL1Iii && !iLLIiM924llI11I.f21563I11L && ((Lil.m14849iI1iI(llM922lL, abstractC3741ILl2) || Lil.m14849iI1iI(llM922lL.f406IIL, abstractC3741ILl2)) && iLLIiM924llI11I.m557il1L())) {
                    c1187il.mo559IlL1ll1().m15899IiLi(this.f32137LIL, this);
                }
            }
        }
        Lil lilMo773LLlI1 = llLLLM866I1L11L.f473ILlLl;
        if (lilMo773LLlI1 != null) {
            if ((this.f18149lILiL & 8192) == 0) {
                lilMo773LLlI1 = lilMo773LLlI1.mo773LLlI1(c1187il, this.f32219ilIlIiI, this.f32218ILiL);
            }
            this.f32223LlIILI = lilMo773LLlI1;
            if ((lilMo773LLlI1.f18424ILlLl & 128) != 0) {
                c1187il.mo559IlL1ll1().m16150II(this, lilMo773LLlI1);
                return null;
            }
        }
        return lilMo773LLlI1;
    }

    @Override // Il1iLLi.InterfaceC1178LlIl
    /* JADX INFO: renamed from: 丨lL */
    public void mo701lL(int i) {
        int i2 = this.f18149lILiL & (-8161);
        this.f18149lILiL = i2;
        if (i > 0) {
            this.f18149lILiL = ((i & 255) << 5) | i2;
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨丨l丨1L */
    public Lil mo14087l1L(AbstractC1188ili abstractC1188ili) {
        Lil lil = this.f32223LlIILI;
        Lil lil2 = this.f32138l11IL;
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

    public C1110(char[] cArr, long j) {
        this.f17973iI1II = cArr;
        this.f17971Ill = j;
        this.f32219ilIlIiI = (int) (j >>> 32);
        this.f32218ILiL = (int) (j & 4294967295L);
        this.f18149lILiL |= 1;
    }

    @Override // p185lil.lI1I1, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    public boolean LIlLi(C1187il c1187il, i11LL i11ll, iIl1il iil1il, int i) {
        if (i11ll.I11L(this)) {
            return true;
        }
        return m14161iL11ll(c1187il, this.f32137LIL, this.f17971Ill, i11ll, i);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(IL1Iii iL1Iii, C1187il c1187il) {
        if (iL1Iii.LLIIllII(this, c1187il)) {
            this.f17970I1l.iI(iL1Iii, c1187il);
        }
        iL1Iii.m14871(this, c1187il);
    }
}
