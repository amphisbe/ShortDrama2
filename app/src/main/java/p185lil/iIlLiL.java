package p185lil;

import Il1iLLi.C1187il;
import Il1iLLi.ILil;
import Il1iLLi.LL;
import Il1iLLi.LlLLL;
import lLL.i11LL;
import lLL.iIl1il;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.C3742il;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.TypeConstants;
import p178lLIL.IiL;
import p18811.iILLL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class iIlLiL extends ILL {

    /* JADX INFO: renamed from: I1l丨, reason: contains not printable characters */
    public TypeReference f17898I1l;

    /* JADX INFO: renamed from: LIL, reason: collision with root package name */
    public LlLLL f32059LIL;

    /* JADX INFO: renamed from: i丨I1丨II, reason: contains not printable characters */
    public Lil f17899iI1II;

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨IlL1ll1 */
    public Lil mo14022IlL1ll1(C1187il c1187il) {
        this.f32221I1LI11 = iILLL1.f32995IL1Iii;
        Lil lilM14638LI1l = this.f17898I1l.m14638LI1l(c1187il, true);
        this.f17899iI1II = lilM14638LI1l;
        if (lilM14638LI1l == null) {
            return null;
        }
        C3742il c3742ilLlliI = c1187il.llliI();
        Lil lilM14942lIlii = c3742ilLlliI.m14942lIlii(this.f17899iI1II, true);
        this.f17899iI1II = lilM14942lIlii;
        if (lilM14942lIlii.I1IILIIL()) {
            Lil lil = ((IL1Iii) this.f17899iI1II).f32412l1;
            if (lil == Lil.f18419Il1Ll1) {
                c1187il.mo559IlL1ll1().lL(this);
                return null;
            }
            if (lil.mo14863IL1iLI()) {
                c1187il.mo559IlL1ll1().Ii1I1LlI((LlLI1) lil, this);
            }
        } else if (this.f17899iI1II.mo14863IL1iLI()) {
            c1187il.mo559IlL1ll1().Ii1I1LlI((LlLI1) this.f17899iI1II, this);
        }
        AbstractC3741ILl abstractC3741ILlM876LIl = c1187il.m876LIl();
        if (c1187il.m872IiL().f19110L11I >= 3211264) {
            Lil lil2 = this.f17899iI1II;
            Lil lilL1Lll = lil2.f18423lilIL == 6 ? c3742ilLlliI.l1Lll(TypeConstants.f18516iLl, c1187il) : c1187il.I1I(lil2);
            if (c3742ilLlliI.m14956ili()) {
                lilL1Lll = c3742ilLlliI.m14957lL(lilL1Lll, new ILil[]{c3742ilLlliI.m14911I()});
            }
            this.f32223LlIILI = c3742ilLlliI.m14918LIll(abstractC3741ILlM876LIl, new Lil[]{lilL1Lll}, null);
        } else {
            this.f32223LlIILI = abstractC3741ILlM876LIl;
        }
        return this.f32223LlIILI;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: LLi丨l */
    public StringBuffer mo14032LLil(int i, StringBuffer stringBuffer) {
        StringBuffer stringBufferLLL = this.f17898I1l.LLL(0, stringBuffer);
        stringBufferLLL.append(".class");
        return stringBufferLLL;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨ILI */
    public void mo14025ILI(C1187il c1187il, IiL iiL, boolean z) {
        int i = iiL.f31764I11L;
        if (z) {
            iiL.L1ii1(c1187il, this.f17898I1l.f32223LlIILI, this.f32059LIL);
            iiL.m13702I11IIi(this.f32222LIIiL);
        }
        iiL.m13849LlI1(i, this.f32219ilIlIiI);
    }

    public iIlLiL(int i, TypeReference typeReference) {
        this.f17898I1l = typeReference;
        typeReference.f18149lILiL |= 1073741824;
        this.f32219ilIlIiI = typeReference.f32219ilIlIiI;
        this.f32218ILiL = i;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: I丨 */
    public iIl1il mo14023I(C1187il c1187il, i11LL i11ll, iIl1il iil1il) {
        LL llM922lL = c1187il.IL1().m922lL();
        if (!llM922lL.LII() && !this.f17899iI1II.ill1LI1l() && c1187il.m872IiL().f32964ILL < 3211264) {
            this.f32059LIL = llM922lL.ILIIiI(this.f17899iI1II, c1187il);
        }
        return iil1il;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(L1IIlli.IL1Iii iL1Iii, C1187il c1187il) {
        if (iL1Iii.Ili(this, c1187il)) {
            this.f17898I1l.iI(iL1Iii, c1187il);
        }
        iL1Iii.LlLI1(this, c1187il);
    }
}
