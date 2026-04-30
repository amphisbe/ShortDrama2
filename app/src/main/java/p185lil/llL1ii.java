package p185lil;

import Il1iLLi.C1187il;
import Il1iLLi.LlLLL;
import L1IIlli.IL1Iii;
import java.util.ArrayList;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import lLL.i11LL;
import lLL.iIl1il;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.C1118;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.L111;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil;
import p178lLIL.I1I;
import p178lLIL.IiL;
import p18811.Ll1;
import p18811.iILLL1;

/* JADX INFO: renamed from: l丨丨il.ll丨L1ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class llL1ii extends L111 {

    /* JADX INFO: renamed from: I1LI11, reason: collision with root package name */
    public ILL f32102I1LI11;

    /* JADX INFO: renamed from: LIIiL, reason: collision with root package name */
    public ILL[] f32103LIIiL;

    /* JADX INFO: renamed from: LlIILI, reason: collision with root package name */
    public I1I[] f32104LlIILI;

    /* JADX INFO: renamed from: ii1IlLLL, reason: collision with root package name */
    public boolean f32105ii1IlLLL = false;

    /* JADX INFO: renamed from: liliiL1, reason: collision with root package name */
    public I1I f32106liliiL1;

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    public iILLL1[] ILI1Ll(C1187il c1187il, Lil lil, C1118 c1118) {
        int i = 0;
        c1187il.f487ILl = this;
        if (this.f32102I1LI11 == null) {
            if (c1118.f32365l11IL != null) {
                c1187il.mo559IlL1ll1().i1iL1(this);
            }
            c1118.f32365l11IL = this;
            return iILLL1.f32996ILil;
        }
        llL1ii[] lll1iiArr = c1118.f18310I1IlL;
        int i2 = c1118.f32364Ll11LL11;
        c1118.f32364Ll11LL11 = i2 + 1;
        lll1iiArr[i2] = this;
        if (lil != null && lil.mo14778i1I1I1l()) {
            ILL ill = this.f32102I1LI11;
            if (ill instanceof iIlL1) {
                ((iIlL1) ill).mo694IiL((AbstractC3741ILl) lil);
            }
        }
        Lil lilMo14022IlL1ll1 = this.f32102I1LI11.mo14022IlL1ll1(c1187il);
        if (lilMo14022IlL1ll1 == null || lil == null) {
            return iILLL1.f32996ILil;
        }
        ILL[] illArr = this.f32103LIIiL;
        if (illArr == null || illArr.length <= 1) {
            return new iILLL1[]{m141891iIl(c1187il, lilMo14022IlL1ll1, lil, c1118, this.f32102I1LI11)};
        }
        ArrayList arrayList = new ArrayList();
        ILL[] illArr2 = this.f32103LIIiL;
        int length = illArr2.length;
        while (i < length) {
            ILL ill2 = illArr2[i];
            if (ill2 != this.f32102I1LI11) {
                if (lil.mo14778i1I1I1l() && (ill2 instanceof iIlL1)) {
                    ((iIlL1) ill2).mo694IiL((AbstractC3741ILl) lil);
                }
                ill2.mo14022IlL1ll1(c1187il);
            }
            C1187il c1187il2 = c1187il;
            Lil lil2 = lil;
            C1118 c11182 = c1118;
            iILLL1 iilll1M141891iIl = m141891iIl(c1187il2, lilMo14022IlL1ll1, lil2, c11182, ill2);
            if (iilll1M141891iIl != iILLL1.f32995IL1Iii) {
                arrayList.add(iilll1M141891iIl);
            }
            i++;
            c1187il = c1187il2;
            lil = lil2;
            c1118 = c11182;
        }
        return arrayList.size() > 0 ? (iILLL1[]) arrayList.toArray(new iILLL1[arrayList.size()]) : iILLL1.f32996ILil;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: i丨ILiiLl */
    public void mo14051iILiiLl(C1187il c1187il) {
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: I丨 */
    public iIl1il mo14023I(C1187il c1187il, i11LL i11ll, iIl1il iil1il) {
        ILL[] illArr = this.f32103LIIiL;
        if (illArr == null || illArr.length <= 1) {
            ILL ill = this.f32102I1LI11;
            if (ill != null) {
                m14188l(c1187il, i11ll, iil1il, ill);
            }
        } else {
            for (ILL ill2 : illArr) {
                m14188l(c1187il, i11ll, iil1il, ill2);
            }
        }
        return iil1il;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    public void LI11(C1187il c1187il, IiL iiL) {
        if ((this.f18149lILiL & Integer.MIN_VALUE) == 0) {
            return;
        }
        int i = iiL.f31764I11L;
        I1I[] i1iArr = this.f32104LlIILI;
        if (i1iArr != null) {
            int length = i1iArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                this.f32104LlIILI[i2].mo13696L11I();
            }
        } else {
            this.f32106liliiL1.mo13696L11I();
        }
        iiL.m13849LlI1(i, this.f32219ilIlIiI);
    }

    /* JADX INFO: renamed from: l丨, reason: contains not printable characters */
    public final void m14188l(C1187il c1187il, i11LL i11ll, iIl1il iil1il, ILL ill) {
        if (ill.f32221I1LI11 == iILLL1.f32995IL1Iii && !ill.f32223LlIILI.mo14778i1I1I1l()) {
            c1187il.mo559IlL1ll1().m16158IillIi(ill);
        }
        ill.mo14023I(c1187il, i11ll, iil1il);
    }

    public llL1ii(ILL ill, int i, int i2) {
        this.f32102I1LI11 = ill;
        this.f32218ILiL = i;
        this.f32219ilIlIiI = i2;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(IL1Iii iL1Iii, C1187il c1187il) {
        if (iL1Iii.m1481IiL(this, c1187il)) {
            ILL[] illArr = this.f32103LIIiL;
            if (illArr != null && illArr.length > 1) {
                for (ILL ill : illArr) {
                    ill.iI(iL1Iii, c1187il);
                }
            } else {
                ILL ill2 = this.f32102I1LI11;
                if (ill2 != null) {
                    ill2.iI(iL1Iii, c1187il);
                }
            }
        }
        iL1Iii.m1428lIiI(this, c1187il);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: 丨1 */
    public StringBuffer mo140651(int i, StringBuffer stringBuffer) {
        String str;
        String str2;
        org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii.m14511I1L11L(i, stringBuffer);
        if (this.f32102I1LI11 == null) {
            stringBuffer.append("default ");
            if (this.f32105ii1IlLLL) {
                str2 = "->";
            } else {
                str2 = ":";
            }
            stringBuffer.append(str2);
            return stringBuffer;
        }
        stringBuffer.append("case ");
        ILL[] illArr = this.f32103LIIiL;
        if (illArr != null && illArr.length > 0) {
            int length = illArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                this.f32103LIIiL[i2].mo14032LLil(0, stringBuffer);
                if (i2 < length - 1) {
                    stringBuffer.append(AbstractJsonLexerKt.COMMA);
                }
            }
        } else {
            this.f32102I1LI11.mo14032LLil(0, stringBuffer);
        }
        if (this.f32105ii1IlLLL) {
            str = " ->";
        } else {
            str = " :";
        }
        stringBuffer.append(str);
        return stringBuffer;
    }

    /* JADX INFO: renamed from: 丨1丨iIl, reason: contains not printable characters */
    public iILLL1 m141891iIl(C1187il c1187il, Lil lil, Lil lil2, C1118 c1118, ILL ill) {
        if (!ill.L1ii1(lil, lil2) && !lil.Liil1L1l(lil2)) {
            if (LL(lil, lil2, ill, c1187il)) {
                return ill.f32221I1LI11;
            }
        } else if (lil.mo14778i1I1I1l()) {
            if (((ill.f18149lILiL & 534773760) >> 21) != 0) {
                c1187il.mo559IlL1ll1().LLlIiil(ill);
            }
            if ((ill instanceof I1IILIIL) && (ill.f18149lILiL & 7) == 1) {
                I1IILIIL i1iiliil = (I1IILIIL) ill;
                LlLLL llLLLMo14044LilI = i1iiliil.mo14044LilI();
                if ((llLLLMo14044LilI.f472lilIL & 16384) == 0) {
                    c1187il.mo559IlL1ll1().I1LilL(i1iiliil, llLLLMo14044LilI);
                } else if (i1iiliil instanceof ILI1Ll) {
                    c1187il.mo559IlL1ll1().lI1I1(i1iiliil, llLLLMo14044LilI);
                }
                return Ll1.m15583l1IIi1(llLLLMo14044LilI.mo715iI1iI().f21672Ll + 1);
            }
        } else {
            return ill.f32221I1LI11;
        }
        c1187il.mo559IlL1ll1().m15915II11L(lil, lil2, this.f32102I1LI11, c1118.f18303I1l);
        return iILLL1.f32995IL1Iii;
    }
}
