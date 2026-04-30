package p185lil;

import Il1iLLi.AbstractC1188ili;
import Il1iLLi.C1187il;
import Il1iLLi.I1L11L;
import Il1iLLi.IillIi;
import Il1iLLi.LII;
import Il1iLLi.LIlLi;
import Il1iLLi.LlLLL;
import L1IIlli.IL1Iii;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil;
import p046LIIi.ILil;
import p18811.iILLL1;

/* JADX INFO: renamed from: l丨丨il.iI1i丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class iI1iI extends C1110 {

    /* JADX INFO: renamed from: Ll11LL11, reason: collision with root package name */
    public int f32056Ll11LL11;

    /* JADX INFO: renamed from: l1LIiIl, reason: collision with root package name */
    public int f32057l1LIiIl;

    /* JADX INFO: renamed from: l丨Il丨iI, reason: contains not printable characters */
    public I1L11L f17893lIliI;

    /* JADX INFO: renamed from: 丨Lii, reason: contains not printable characters */
    public int f17894Lii;

    @Override // p185lil.C1110, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: LLi丨l */
    public StringBuffer mo14032LLil(int i, StringBuffer stringBuffer) {
        ILL ill = this.f17970I1l;
        if (ill != null) {
            ill.mo14032LLil(0, stringBuffer);
        }
        stringBuffer.append('#');
        stringBuffer.append(this.f17973iI1II);
        return stringBuffer;
    }

    /* JADX INFO: renamed from: iIL丨, reason: contains not printable characters */
    public Lil m14140iIL(AbstractC1188ili abstractC1188ili) {
        int iMo605lIlii;
        I1I i1i;
        this.f32221I1LI11 = iILLL1.f32995IL1Iii;
        ILL ill = this.f17970I1l;
        if (ill == null) {
            this.f17974I1IlL = abstractC1188ili.I11li1();
        } else if (abstractC1188ili.f21687IL1Iii == 3) {
            this.f17974I1IlL = ill.Lli((IL) abstractC1188ili);
        } else {
            this.f17974I1IlL = ill.mo14022IlL1ll1((C1187il) abstractC1188ili);
        }
        if (this.f17974I1IlL == null) {
            return null;
        }
        ILL ill2 = this.f17970I1l;
        I1I i1iM866I1L11L = (ill2 == null || !ill2.mo14046L11()) ? abstractC1188ili.m866I1L11L(this.f17974I1IlL, this.f17973iI1II, this) : abstractC1188ili.Ilil().m898ill(this.f17973iI1II, this.f18149lILiL & 7, this, true);
        if (!i1iM866I1L11L.Lil() && (((iMo605lIlii = i1iM866I1L11L.mo605lIlii()) == 5 || iMo605lIlii == 6 || iMo605lIlii == 7) && (i1i = ((LII) i1iM866I1L11L).f389ilILI) != null)) {
            i1iM866I1L11L = i1i;
        }
        if (i1iM866I1L11L.Lil() && (i1iM866I1L11L instanceof LlLLL)) {
            LlLLL llLLL = (LlLLL) i1iM866I1L11L;
            this.f32137LIL = llLLL;
            if (m14521IIi(llLLL, abstractC1188ili, this.f18149lILiL)) {
                abstractC1188ili.mo559IlL1ll1().m16034iilIl(this.f32137LIL, this, abstractC1188ili.m867IIiI());
            }
            Lil lil = this.f32137LIL.f473ILlLl;
            this.f32223LlIILI = lil;
            return lil;
        }
        if (this.f17970I1l.f32223LlIILI instanceof IillIi) {
            return null;
        }
        Lil lil2 = this.f17974I1IlL;
        if (lil2 instanceof AbstractC3741ILl) {
            AbstractC3741ILl abstractC3741ILl = (AbstractC3741ILl) lil2;
            char[] cArr = this.f17973iI1II;
            I1L11L i1l11lM929 = ILil.I11li1(lil2.mo550LIIlL(), cArr) ? abstractC1188ili.m929(abstractC3741ILl, I1I.f18369Li, this) : this.f17970I1l.mo14046L11() ? abstractC1188ili.m909li11(cArr, I1I.f18369Li, this) : abstractC1188ili.m917i11LL(abstractC3741ILl, cArr, I1I.f18369Li, this);
            if (i1l11lM929.Lil()) {
                this.f17893lIliI = i1l11lM929;
            } else {
                I1L11L i1l11l = ((LIlLi) i1l11lM929).f21583iIL;
                if (i1l11l == null) {
                    if (i1iM866I1L11L.Lil()) {
                        i1iM866I1L11L = new LII(abstractC3741ILl, i1iM866I1L11L.iIi1(), 1);
                    }
                    abstractC1188ili.mo559IlL1ll1().iL(this, i1iM866I1L11L, this.f17974I1IlL, abstractC1188ili.m867IIiI());
                } else {
                    this.f17893lIliI = i1l11l;
                }
            }
        }
        return null;
    }

    @Override // p185lil.C1110, Il1iLLi.InterfaceC1178LlIl
    public boolean iIlLiL() {
        return (this.f18149lILiL & 16384) != 0;
    }

    public iI1iI(char[] cArr, long j) {
        super(cArr, j);
        this.f18149lILiL |= 32768;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    public Lil Lli(IL il2) {
        return m14140iIL(il2);
    }

    @Override // p185lil.C1110, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(IL1Iii iL1Iii, C1187il c1187il) {
        ILL ill;
        if (iL1Iii.m1434llL1(this, c1187il) && (ill = this.f17970I1l) != null) {
            ill.iI(iL1Iii, c1187il);
        }
        iL1Iii.m1349IIiI(this, c1187il);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: ii丨1 */
    public void mo14048ii1(IL1Iii iL1Iii, IL il2) {
        ILL ill;
        if (iL1Iii.I1II(this, il2) && (ill = this.f17970I1l) != null) {
            ill.mo14048ii1(iL1Iii, il2);
        }
        iL1Iii.m1438lliiI1(this, il2);
    }

    @Override // p185lil.C1110, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨IlL1ll1 */
    public Lil mo14022IlL1ll1(C1187il c1187il) {
        return m14140iIL(c1187il);
    }
}
