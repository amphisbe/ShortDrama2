package p185lil;

import Il1iLLi.C1187il;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import lLL.i11LL;
import lLL.iIl1il;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.l;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.lIlii;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILil;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil;
import p18811.iILLL1;

/* JADX INFO: renamed from: l丨丨il.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class IiL extends lI1I1 {

    /* JADX INFO: renamed from: I1l丨, reason: contains not printable characters */
    public ILL f17856I1l;

    /* JADX INFO: renamed from: i丨I1丨II, reason: contains not printable characters */
    public ILL f17857iI1II;

    @Override // p185lil.lI1I1
    public void IlILI(C1187il c1187il, p178lLIL.IiL iiL, I11li1 i11li1, boolean z) {
        this.f17856I1l.mo14025ILI(c1187il, iiL, true);
        ILL ill = this.f17856I1l;
        if ((ill instanceof lIlii) && ((lIlii) ill).i1iL1().f32223LlIILI == Lil.f32458iIiII) {
            iiL.m13882LLlI1(this.f17856I1l.f32223LlIILI);
        }
        this.f17857iI1II.mo14025ILI(c1187il, iiL, true);
        iiL.m13853i11i();
        iiL.Lil(this.f32223LlIILI.f18423lilIL);
        if (z) {
            int i = this.f32223LlIILI.f18423lilIL;
            if (i == 7 || i == 8) {
                iiL.lL();
            } else {
                iiL.I1IILIIL();
            }
        }
        iiL.m13702I11IIi(this.f32222LIIiL);
        iiL.m13869llI11I(i11li1.f17890iI1II.f32221I1LI11, this.f32222LIIiL);
        iiL.II1l(i11li1.f31960LIL, this.f32222LIIiL & 15);
        iiL.m13702I11IIi(i11li1.f17813i1i);
        iiL.LlLI1(this.f32223LlIILI.f18423lilIL, false);
    }

    @Override // p185lil.lI1I1
    public void IliI(C1187il c1187il, p178lLIL.IiL iiL, Ll1 ll1, boolean z) {
        int i = iiL.f31764I11L;
        this.f17856I1l.mo14025ILI(c1187il, iiL, true);
        ILL ill = this.f17856I1l;
        if ((ill instanceof lIlii) && ((lIlii) ill).i1iL1().f32223LlIILI == Lil.f32458iIiII) {
            iiL.m13882LLlI1(this.f17856I1l.f32223LlIILI);
        }
        iiL.m13849LlI1(i, this.f32219ilIlIiI);
        this.f17857iI1II.mo14025ILI(c1187il, iiL, true);
        ll1.f17890iI1II.mo14025ILI(c1187il, iiL, true);
        iiL.LlLI1(this.f32223LlIILI.f18423lilIL, z);
        if (z) {
            iiL.m13702I11IIi(ll1.f32222LIIiL);
        }
    }

    @Override // p185lil.lI1I1, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: I丨 */
    public iIl1il mo14023I(C1187il c1187il, i11LL i11ll, iIl1il iil1il) {
        iIl1il iil1ilMo14023I = this.f17856I1l.mo14023I(c1187il, i11ll, iil1il);
        this.f17856I1l.LIlLi(c1187il, i11ll, iil1ilMo14023I, 1);
        iIl1il iil1ilMo14023I2 = this.f17857iI1II.mo14023I(c1187il, i11ll, iil1ilMo14023I);
        this.f17857iI1II.lI1I1(c1187il, i11ll, iil1ilMo14023I2);
        i11ll.m13011LlLLL();
        return iil1ilMo14023I2;
    }

    @Override // p185lil.lI1I1, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    public int LIiiILi(iIl1il iil1il, i11LL i11ll) {
        Lil lil = this.f32223LlIILI;
        if (lil != null && (lil.f18424ILlLl & 108086391056891904L) == 0 && lil.mo148611()) {
            return 48;
        }
        return super.LIiiILi(iil1il, i11ll);
    }

    @Override // p185lil.lI1I1, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    public boolean LIlLi(C1187il c1187il, i11LL i11ll, iIl1il iil1il, int i) {
        if ((this.f32223LlIILI.f18424ILlLl & 36028797018963968L) == 0) {
            return super.LIlLi(c1187il, i11ll, iil1il, i);
        }
        c1187il.mo559IlL1ll1().m16006iI1iI(this);
        return true;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: LLi丨l */
    public StringBuffer mo14032LLil(int i, StringBuffer stringBuffer) {
        this.f17856I1l.mo14032LLil(0, stringBuffer).append(AbstractJsonLexerKt.BEGIN_LIST);
        StringBuffer stringBufferMo14032LLil = this.f17857iI1II.mo14032LLil(0, stringBuffer);
        stringBufferMo14032LLil.append(AbstractJsonLexerKt.END_LIST);
        return stringBufferMo14032LLil;
    }

    @Override // p185lil.lI1I1
    public void l11(C1187il c1187il, p178lLIL.IiL iiL, ILL ill, int i, int i2, boolean z) {
        this.f17856I1l.mo14025ILI(c1187il, iiL, true);
        ILL ill2 = this.f17856I1l;
        if ((ill2 instanceof lIlii) && ((lIlii) ill2).i1iL1().f32223LlIILI == Lil.f32458iIiII) {
            iiL.m13882LLlI1(this.f17856I1l.f32223LlIILI);
        }
        this.f17857iI1II.mo14025ILI(c1187il, iiL, true);
        iiL.m13853i11i();
        iiL.Lil(this.f32223LlIILI.f18423lilIL);
        int i3 = this.f32222LIIiL;
        int i4 = (i3 & 255) >> 4;
        if (i4 == 0 || i4 == 1 || i4 == 11) {
            iiL.m13855iIIi1(c1187il, null, ill);
        } else {
            iiL.m13702I11IIi(i3);
            if (ill == lIlii.f32346l1LIiIl) {
                iiL.m13869llI11I(ill.f32221I1LI11, this.f32222LIIiL);
            } else {
                ill.mo14025ILI(c1187il, iiL, true);
            }
            iiL.II1l(i, i4);
            iiL.m13702I11IIi(i2);
        }
        iiL.LlLI1(this.f32223LlIILI.f18423lilIL, z);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨ILI */
    public void mo14025ILI(C1187il c1187il, p178lLIL.IiL iiL, boolean z) {
        int i = iiL.f31764I11L;
        this.f17856I1l.mo14025ILI(c1187il, iiL, true);
        ILL ill = this.f17856I1l;
        if ((ill instanceof lIlii) && ((lIlii) ill).i1iL1().f32223LlIILI == Lil.f32458iIiII) {
            iiL.m13882LLlI1(this.f17856I1l.f32223LlIILI);
        }
        this.f17857iI1II.mo14025ILI(c1187il, iiL, true);
        iiL.Lil(this.f32223LlIILI.f18423lilIL);
        if (z) {
            iiL.m13702I11IIi(this.f32222LIIiL);
        } else {
            int i2 = this.f32222LIIiL;
            boolean z2 = (i2 & 1024) != 0;
            if (z2) {
                iiL.m13702I11IIi(i2);
            }
            int i3 = (z2 ? mo14087l1L(c1187il) : this.f32223LlIILI).f18423lilIL;
            if (i3 == 7 || i3 == 8) {
                iiL.m13828I();
            } else {
                iiL.m13862l();
            }
        }
        iiL.m13849LlI1(i, this.f32219ilIlIiI);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨IlL1ll1 */
    public Lil mo14022IlL1ll1(C1187il c1187il) {
        this.f32221I1LI11 = iILLL1.f32995IL1Iii;
        ILL ill = this.f17856I1l;
        if ((ill instanceof lIlii) && (((lIlii) ill).i1iL1() instanceof l)) {
            this.f17856I1l.f18149lILiL |= 32;
        }
        Lil lilMo14022IlL1ll1 = this.f17856I1l.mo14022IlL1ll1(c1187il);
        if (lilMo14022IlL1ll1 != null) {
            this.f17856I1l.mo14083IillIi(c1187il, lilMo14022IlL1ll1, lilMo14022IlL1ll1);
            if (lilMo14022IlL1ll1.I1IILIIL()) {
                Lil lilM14732IlLLl = ((IL1Iii) lilMo14022IlL1ll1).m14732IlLLl();
                if ((this.f18149lILiL & 8192) == 0) {
                    lilM14732IlLLl = lilM14732IlLLl.mo773LLlI1(c1187il, this.f32219ilIlIiI, this.f32218ILiL);
                }
                this.f32223LlIILI = lilM14732IlLLl;
            } else {
                c1187il.mo559IlL1ll1().lL11L1l1(lilMo14022IlL1ll1, this);
            }
        }
        ILL ill2 = this.f17857iI1II;
        ILil iLil = Lil.f32457Ll;
        Lil lilMo14134IiIi = ill2.mo14134IiIi(c1187il, iLil);
        if (lilMo14134IiIi != null) {
            this.f17857iI1II.mo14083IillIi(c1187il, iLil, lilMo14134IiIi);
        }
        return this.f32223LlIILI;
    }

    public IiL(ILL ill, ILL ill2) {
        this.f17856I1l = ill;
        this.f17857iI1II = ill2;
        this.f32219ilIlIiI = ill.f32219ilIlIiI;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(L1IIlli.IL1Iii iL1Iii, C1187il c1187il) {
        if (iL1Iii.LIlIlIL(this, c1187il)) {
            this.f17856I1l.iI(iL1Iii, c1187il);
            this.f17857iI1II.iI(iL1Iii, c1187il);
        }
        iL1Iii.m1399iILLL1(this, c1187il);
    }

    @Override // p185lil.lI1I1
    /* JADX INFO: renamed from: ii丨丨LL */
    public iIl1il mo14081iiLL(C1187il c1187il, i11LL i11ll, iIl1il iil1il, Ll1 ll1, boolean z) {
        i11ll.m13011LlLLL();
        ILL ill = ll1.f17890iI1II;
        if (ill == null) {
            return mo14023I(c1187il, i11ll, iil1il);
        }
        iIl1il iil1ilMo14023I = ill.mo14023I(c1187il, i11ll, mo14023I(c1187il, i11ll, iil1il).i1());
        if (c1187il.llliI().m14956ili()) {
            L1iI1(c1187il, this.f32223LlIILI, ll1.f17890iI1II, i11ll, iil1ilMo14023I);
        }
        return iil1ilMo14023I;
    }
}
