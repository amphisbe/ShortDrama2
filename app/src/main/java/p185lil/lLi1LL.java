package p185lil;

import Il1iLLi.C1187il;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import lLL.i11LL;
import lLL.iIl1il;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.ExpressionContext;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.IL;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.Ll1;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.l;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil;
import p178lLIL.IiL;
import p18811.iILLL1;

/* JADX INFO: renamed from: l丨丨il.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class lLi1LL extends ILL {

    /* JADX INFO: renamed from: I1l丨, reason: contains not printable characters */
    public ILL[] f17944I1l;

    /* JADX INFO: renamed from: i丨I1丨II, reason: contains not printable characters */
    public IL1Iii f17945iI1II;

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨ILI */
    public void mo14025ILI(C1187il c1187il, IiL iiL, boolean z) {
        m14192iiLL(null, null, c1187il, iiL, z);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: I丨 */
    public iIl1il mo14023I(C1187il c1187il, i11LL i11ll, iIl1il iil1il) {
        C1187il c1187il2;
        i11LL i11ll2;
        if (this.f17944I1l == null) {
            return iil1il;
        }
        boolean z = c1187il.m872IiL().f32981ill1LI1l;
        boolean zM14956ili = c1187il.llliI().m14956ili();
        int length = this.f17944I1l.length;
        int i = 0;
        while (i < length) {
            iIl1il iil1ilI1 = this.f17944I1l[i].mo14023I(c1187il, i11ll, iil1il).i1();
            if (z && Ll1.lI11lLL(this.f17944I1l[i].f32223LlIILI)) {
                iil1ilI1 = Ll1.m14584iIIi1(c1187il, this.f17944I1l[i], iil1ilI1, i11ll, false);
            }
            iIl1il iil1il2 = iil1ilI1;
            if (zM14956ili) {
                c1187il2 = c1187il;
                i11ll2 = i11ll;
                L1iI1(c1187il2, this.f17945iI1II.m14732IlLLl(), this.f17944I1l[i], i11ll2, iil1il2);
            } else {
                c1187il2 = c1187il;
                i11ll2 = i11ll;
            }
            i++;
            c1187il = c1187il2;
            i11ll = i11ll2;
            iil1il = iil1il2;
        }
        return iil1il;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: LLi丨l */
    public StringBuffer mo14032LLil(int i, StringBuffer stringBuffer) {
        stringBuffer.append(AbstractJsonLexerKt.BEGIN_OBJ);
        if (this.f17944I1l != null) {
            int i2 = 20;
            for (int i3 = 0; i3 < this.f17944I1l.length; i3++) {
                if (i3 > 0) {
                    stringBuffer.append(", ");
                }
                this.f17944I1l[i3].mo14032LLil(0, stringBuffer);
                i2--;
                if (i2 == 0) {
                    stringBuffer.append('\n');
                    org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii.m14511I1L11L(i + 1, stringBuffer);
                    i2 = 20;
                }
            }
        }
        stringBuffer.append(AbstractJsonLexerKt.END_OBJ);
        return stringBuffer;
    }

    /* JADX INFO: renamed from: ii丨丨LL, reason: contains not printable characters */
    public void m14192iiLL(TypeReference typeReference, IL il2, C1187il c1187il, IiL iiL, boolean z) {
        int i = iiL.f31764I11L;
        ILL[] illArr = this.f17944I1l;
        int length = illArr == null ? 0 : illArr.length;
        iiL.m13795iLI(length);
        iiL.mo13729IlL(typeReference, il2, this.f17945iI1II);
        if (this.f17944I1l != null) {
            IL1Iii iL1Iii = this.f17945iI1II;
            int i2 = iL1Iii.f32411iIL > 1 ? -1 : iL1Iii.f32412l1.f18423lilIL;
            for (int i3 = 0; i3 < length; i3++) {
                ILL ill = this.f17944I1l[i3];
                iILLL1 iilll1 = ill.f32221I1LI11;
                if (iilll1 != iILLL1.f32995IL1Iii) {
                    switch (i2) {
                        case 2:
                        case 3:
                        case 4:
                        case 7:
                        case 10:
                            if (iilll1.LL1IL() != 0) {
                                iiL.I1();
                                iiL.m13795iLI(i3);
                                ill.mo14025ILI(c1187il, iiL, true);
                                iiL.LlLI1(i2, false);
                            }
                            break;
                        case 5:
                            if (iilll1.IL1Iii()) {
                                iiL.I1();
                                iiL.m13795iLI(i3);
                                ill.mo14025ILI(c1187il, iiL, true);
                                iiL.LlLI1(i2, false);
                            }
                            break;
                        case 6:
                        default:
                            if (!(ill instanceof l)) {
                                iiL.I1();
                                iiL.m13795iLI(i3);
                                ill.mo14025ILI(c1187il, iiL, true);
                                iiL.LlLI1(i2, false);
                            }
                            break;
                        case 8:
                        case 9:
                            double dMo15563l = iilll1.mo15563l();
                            if (dMo15563l == -0.0d || dMo15563l != 0.0d) {
                                iiL.I1();
                                iiL.m13795iLI(i3);
                                ill.mo14025ILI(c1187il, iiL, true);
                                iiL.LlLI1(i2, false);
                            }
                            break;
                    }
                } else if (!(ill instanceof l)) {
                    iiL.I1();
                    iiL.m13795iLI(i3);
                    ill.mo14025ILI(c1187il, iiL, true);
                    iiL.LlLI1(i2, false);
                }
            }
        }
        if (z) {
            iiL.m13702I11IIi(this.f32222LIIiL);
        } else {
            iiL.m13862l();
        }
        iiL.m13849LlI1(i, this.f32219ilIlIiI);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨IiIi */
    public Lil mo14134IiIi(C1187il c1187il, Lil lil) {
        AbstractC3741ILl abstractC3741ILlLL;
        Lil lilMo14022IlL1ll1;
        this.f32221I1LI11 = iILLL1.f32995IL1Iii;
        int i = 1;
        if (lil instanceof IL1Iii) {
            if ((this.f18149lILiL & 1) == 0) {
                Lil lilIL1 = lil.IL1();
                if (!lilIL1.L1ii1()) {
                    c1187il.mo559IlL1ll1().IlLLII1I(lilIL1, this);
                }
            }
            IL1Iii iL1Iii = (IL1Iii) lil;
            this.f17945iI1II = iL1Iii;
            this.f32223LlIILI = iL1Iii;
            if (this.f17944I1l == null) {
                return iL1Iii;
            }
            Lil lilM14732IlLLl = iL1Iii.m14732IlLLl();
            int length = this.f17944I1l.length;
            for (int i2 = 0; i2 < length; i2++) {
                ILL ill = this.f17944I1l[i2];
                ill.mo14038L(ExpressionContext.ASSIGNMENT_CONTEXT);
                ill.mo14030IliLL1i(lilM14732IlLLl);
                Lil lilMo14134IiIi = ill instanceof lLi1LL ? ill.mo14134IiIi(c1187il, lilM14732IlLLl) : ill.mo14022IlL1ll1(c1187il);
                if (lilMo14134IiIi != null) {
                    if (Lil.lIlIl(lilM14732IlLLl, lilMo14134IiIi)) {
                        c1187il.m890iILLL1().LLIIllII(lilM14732IlLLl, lilMo14134IiIi);
                    }
                    if (ill.L1ii1(lilMo14134IiIi, lilM14732IlLLl) || lilMo14134IiIi.Liil1L1l(lilM14732IlLLl)) {
                        ill.mo14083IillIi(c1187il, lilM14732IlLLl, lilMo14134IiIi);
                    } else if (LL(lilMo14134IiIi, lilM14732IlLLl, ill, c1187il)) {
                        ill.mo14083IillIi(c1187il, lilM14732IlLLl, lilMo14134IiIi);
                    } else {
                        c1187il.mo559IlL1ll1().m15915II11L(lilMo14134IiIi, lilM14732IlLLl, ill, null);
                    }
                }
            }
            return this.f17945iI1II;
        }
        ILL[] illArr = this.f17944I1l;
        if (illArr == null) {
            lilMo14022IlL1ll1 = c1187il.lL();
        } else {
            ILL ill2 = illArr[0];
            int i3 = 1;
            while (ill2 != null && (ill2 instanceof lLi1LL)) {
                i3++;
                ILL[] illArr2 = ((lLi1LL) ill2).f17944I1l;
                if (illArr2 == null) {
                    abstractC3741ILlLL = c1187il.lL();
                    ill2 = null;
                    break;
                }
                ill2 = illArr2[0];
            }
            abstractC3741ILlLL = null;
            lilMo14022IlL1ll1 = ill2 != null ? ill2.mo14022IlL1ll1(c1187il) : abstractC3741ILlLL;
            int length2 = this.f17944I1l.length;
            while (i < length2) {
                ILL ill3 = this.f17944I1l[i];
                if (ill3 != null) {
                    ill3.mo14022IlL1ll1(c1187il);
                }
                i++;
            }
            i = i3;
        }
        if (lilMo14022IlL1ll1 != null) {
            this.f32223LlIILI = c1187il.m903lIiI(lilMo14022IlL1ll1, i);
            if (lil != null) {
                c1187il.mo559IlL1ll1().m15915II11L(this.f32223LlIILI, lil, this, null);
            }
        }
        return null;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(L1IIlli.IL1Iii iL1Iii, C1187il c1187il) {
        ILL[] illArr;
        if (iL1Iii.i1iL1(this, c1187il) && (illArr = this.f17944I1l) != null) {
            int length = illArr.length;
            for (int i = 0; i < length; i++) {
                this.f17944I1l[i].iI(iL1Iii, c1187il);
            }
        }
        iL1Iii.m1364IL(this, c1187il);
    }
}
