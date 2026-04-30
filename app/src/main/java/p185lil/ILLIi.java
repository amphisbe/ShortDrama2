package p185lil;

import Il1iLLi.AbstractC1188ili;
import Il1iLLi.C1187il;
import Il1iLLi.I1L11L;
import Il1iLLi.IillIi;
import Il1iLLi.LIlLi;
import L1IIlli.IL1Iii;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil;
import p046LIIi.ILil;
import p18811.iILLL1;

/* JADX INFO: renamed from: l丨丨il.ILL丨Ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class ILLIi extends iILilI {

    /* JADX INFO: renamed from: Il1, reason: collision with root package name */
    public int f31991Il1;

    public ILLIi(char[] cArr, long j) {
        this.f17906iI1II = cArr;
        this.f32067l11IL = j;
        this.f32219ilIlIiI = (int) (j >>> 32);
        this.f32218ILiL = (int) j;
        this.f18149lILiL |= 32768;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v46, types: [org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil] */
    /* JADX WARN: Type inference failed for: r0v47, types: [org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil] */
    /* JADX WARN: Type inference failed for: r0v49, types: [org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I, org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l] */
    /* JADX WARN: Type inference failed for: r11v0, types: [Il1iLLi.丨ili丨] */
    private Lil i1iL1(AbstractC1188ili abstractC1188ili) {
        boolean zMo14863IL1iLI;
        I1L11L i1l11l;
        int iMo605lIlii;
        I1L11L i1l11l2;
        this.f32221I1LI11 = iILLL1.f32995IL1Iii;
        ILL ill = this.f17902I1l;
        if (ill == null) {
            this.f17912Lii = abstractC1188ili.I11li1();
        } else if (abstractC1188ili.f21687IL1Iii == 3) {
            this.f17912Lii = ill.Lli((IL) abstractC1188ili);
        } else {
            this.f17912Lii = ill.mo14022IlL1ll1((C1187il) abstractC1188ili);
        }
        ILL[] illArr = this.f32063LIL;
        int i = 0;
        if (illArr != null) {
            this.f32069lili = false;
            int length = illArr.length;
            this.f17913i1iIiI = new Lil[length];
            zMo14863IL1iLI = false;
            for (int i2 = 0; i2 < length; i2++) {
                ILL ill2 = this.f32063LIL[i2];
                if (abstractC1188ili.f21687IL1Iii == 3) {
                    this.f17913i1iIiI[i2] = ill2.Lli((IL) abstractC1188ili);
                } else {
                    this.f17913i1iIiI[i2] = ill2.mo14022IlL1ll1((C1187il) abstractC1188ili);
                }
                Lil lil = this.f17913i1iIiI[i2];
                if (lil == null) {
                    this.f32069lili = true;
                } else if (!zMo14863IL1iLI) {
                    zMo14863IL1iLI = lil.mo14863IL1iLI();
                }
            }
            if (this.f32069lili) {
                return null;
            }
        } else {
            zMo14863IL1iLI = false;
        }
        if (this.f17912Lii == null) {
            return null;
        }
        this.f17912Lii = abstractC1188ili.llliI().m14942lIlii(this.f17902I1l.f32223LlIILI, true);
        AbstractC3741ILl abstractC3741ILlI11li1 = abstractC1188ili.I11li1();
        if (abstractC3741ILlI11li1 != null && abstractC3741ILlI11li1.Liil1L1l(this.f17912Lii)) {
            this.f18149lILiL |= 16384;
        }
        if (this.f17912Lii.ill1LI1l()) {
            abstractC1188ili.mo559IlL1ll1().ll11IIi(this, this.f17912Lii, this.f17913i1iIiI, abstractC1188ili.m867IIiI());
            return null;
        }
        I1L11L i1l11lM917i11LL = abstractC1188ili.m917i11LL(this.f17912Lii, this.f17906iI1II, this.f17913i1iIiI, this);
        this.f17905i1i = i1l11lM917i11LL;
        if (!i1l11lM917i11LL.Lil()) {
            Lil lilMo764lliiI1 = this.f17912Lii;
            I1L11L i1l11lM917i11LL2 = this.f17905i1i;
            while (!i1l11lM917i11LL2.Lil() && (lilMo764lliiI1.li() || lilMo764lliiI1.lI1I1())) {
                lilMo764lliiI1 = lilMo764lliiI1.mo764lliiI1();
                i1l11lM917i11LL2 = abstractC1188ili.m917i11LL(lilMo764lliiI1, this.f17906iI1II, this.f17913i1iIiI, this);
            }
            if (i1l11lM917i11LL2.Lil()) {
                this.f17905i1i = i1l11lM917i11LL2;
            } else {
                ?? Mo764lliiI1 = this.f17912Lii;
                I1L11L i1l11lM929 = this.f17905i1i;
                if (!i1l11lM929.Lil() && ILil.I11li1(this.f17906iI1II, Mo764lliiI1.mo520lL())) {
                    i1l11lM929 = abstractC1188ili.m929((AbstractC3741ILl) Mo764lliiI1, this.f17913i1iIiI, this);
                }
                while (!i1l11lM929.Lil() && (Mo764lliiI1.li() || Mo764lliiI1.lI1I1())) {
                    Mo764lliiI1 = Mo764lliiI1.mo764lliiI1();
                    if (ILil.I11li1(this.f17906iI1II, Mo764lliiI1.mo520lL())) {
                        i1l11lM929 = abstractC1188ili.m929(Mo764lliiI1, this.f17913i1iIiI, this);
                    }
                }
                if (i1l11lM929.Lil()) {
                    this.f17905i1i = i1l11lM929;
                }
            }
        }
        if (!this.f17905i1i.Lil() && (((iMo605lIlii = this.f17905i1i.mo605lIlii()) == 3 || iMo605lIlii == 5 || iMo605lIlii == 6 || iMo605lIlii == 7) && (i1l11l2 = ((LIlLi) this.f17905i1i).f21583iIL) != null)) {
            this.f17905i1i = i1l11l2;
        }
        if (!this.f17905i1i.Lil()) {
            if (this.f17902I1l.f32223LlIILI instanceof IillIi) {
                return null;
            }
            I1L11L i1l11l3 = this.f17905i1i;
            if (i1l11l3.f21552lili == null) {
                Lil lil2 = this.f17912Lii;
                if (!(lil2 instanceof AbstractC3741ILl)) {
                    abstractC1188ili.mo559IlL1ll1().ll11IIi(this, this.f17912Lii, this.f17913i1iIiI, abstractC1188ili.m867IIiI());
                    return null;
                }
                i1l11l3.f21552lili = (AbstractC3741ILl) lil2;
            }
            abstractC1188ili.mo559IlL1ll1().m16172L1I(this, this.f17905i1i, abstractC1188ili.m867IIiI());
            I1L11L i1l11l4 = this.f17905i1i;
            if ((i1l11l4 instanceof LIlLi) && (i1l11l = ((LIlLi) i1l11l4).f21583iIL) != null) {
                this.f17905i1i = i1l11l;
            }
            I1L11L i1l11l5 = this.f17905i1i;
            Lil lil3 = i1l11l5 != null ? i1l11l5.f361II : null;
            this.f32223LlIILI = lil3;
            return lil3;
        }
        if (zMo14863IL1iLI) {
            abstractC1188ili.mo559IlL1ll1().m16172L1I(this, new LIlLi(this.f17905i1i, this.f17906iI1II, this.f17913i1iIiI, 1), abstractC1188ili.m867IIiI());
        } else if (!this.f17905i1i.LL()) {
            int length2 = this.f17913i1iIiI.length;
            while (true) {
                if (i >= length2) {
                    break;
                }
                if (Lil.lIlIl(this.f17905i1i.f21547LLl[i].mo569I1L11L(), this.f17913i1iIiI[i].mo569I1L11L())) {
                    abstractC1188ili.mo559IlL1ll1().m16172L1I(this, new LIlLi(this.f17905i1i, this.f17906iI1II, this.f17913i1iIiI, 1), abstractC1188ili.m867IIiI());
                    break;
                }
                i++;
            }
        } else {
            Lil[] lilArr = this.f17913i1iIiI;
            int length3 = lilArr.length;
            if (this.f17905i1i.f21547LLl.length != length3 || !lilArr[length3 - 1].I1IILIIL()) {
                abstractC1188ili.mo559IlL1ll1().m16172L1I(this, new LIlLi(this.f17905i1i, this.f17906iI1II, this.f17913i1iIiI, 1), abstractC1188ili.m867IIiI());
            }
        }
        if (m14523ill(this.f17905i1i, abstractC1188ili, true, this)) {
            abstractC1188ili.mo559IlL1ll1().m15979L1ILII(this.f17905i1i, this, abstractC1188ili.m867IIiI());
        }
        Lil lil4 = this.f17905i1i.f361II;
        this.f32223LlIILI = lil4;
        return lil4;
    }

    @Override // p185lil.iILilI, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: LLi丨l */
    public StringBuffer mo14032LLil(int i, StringBuffer stringBuffer) {
        ILL ill = this.f17902I1l;
        if (ill != null) {
            ill.mo14032LLil(0, stringBuffer);
        }
        stringBuffer.append('#');
        stringBuffer.append(this.f17906iI1II);
        stringBuffer.append('(');
        if (this.f32063LIL != null) {
            for (int i2 = 0; i2 < this.f32063LIL.length; i2++) {
                if (i2 > 0) {
                    stringBuffer.append(", ");
                }
                this.f32063LIL[i2].mo14032LLil(0, stringBuffer);
            }
        }
        stringBuffer.append(')');
        return stringBuffer;
    }

    @Override // p185lil.iILilI, Il1iLLi.InterfaceC1178LlIl
    public boolean iIlLiL() {
        return (this.f18149lILiL & 16384) != 0;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    public Lil Lli(IL il2) {
        return i1iL1(il2);
    }

    @Override // p185lil.iILilI, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(IL1Iii iL1Iii, C1187il c1187il) {
        if (iL1Iii.m1395iIi(this, c1187il)) {
            ILL ill = this.f17902I1l;
            if (ill != null) {
                ill.iI(iL1Iii, c1187il);
            }
            ILL[] illArr = this.f32063LIL;
            if (illArr != null) {
                int length = illArr.length;
                for (int i = 0; i < length; i++) {
                    this.f32063LIL[i].iI(iL1Iii, c1187il);
                }
            }
        }
        iL1Iii.m1347I1L11L(this, c1187il);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: ii丨1 */
    public void mo14048ii1(IL1Iii iL1Iii, IL il2) {
        if (iL1Iii.LiiLI(this, il2)) {
            ILL ill = this.f17902I1l;
            if (ill != null) {
                ill.mo14048ii1(iL1Iii, il2);
            }
            ILL[] illArr = this.f32063LIL;
            if (illArr != null) {
                int length = illArr.length;
                for (int i = 0; i < length; i++) {
                    this.f32063LIL[i].mo14048ii1(iL1Iii, il2);
                }
            }
        }
        iL1Iii.m1352ILLIi(this, il2);
    }

    @Override // p185lil.iILilI, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨IlL1ll1 */
    public Lil mo14022IlL1ll1(C1187il c1187il) {
        return i1iL1(c1187il);
    }

    public ILLIi(char[] cArr, long j, IIiI[] iIiIArr) {
        this(cArr, j);
        this.f32063LIL = iIiIArr;
    }
}
