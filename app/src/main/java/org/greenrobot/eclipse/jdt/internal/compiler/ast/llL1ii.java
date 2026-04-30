package org.greenrobot.eclipse.jdt.internal.compiler.ast;

import Il1iLLi.AbstractC1188ili;
import Il1iLLi.C1187il;
import Il1iLLi.IIiI;
import Il1iLLi.LlLLL;
import lLL.i11LL;
import lLL.iIl1il;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference;
import org.greenrobot.eclipse.jdt.internal.compiler.flow.UnconditionalFlowInfo;
import p178lLIL.IiL;
import p185lil.lI1I1;
import p185lil.lIlii;
import p18811.iILLL1;

/* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.compiler.ast.ll丨L1ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class llL1ii extends C1 {

    /* JADX INFO: renamed from: LIL, reason: collision with root package name */
    public TypeReference f32353LIL;

    /* JADX INFO: renamed from: i丨I1丨II, reason: contains not printable characters */
    public ILL f18289iI1II;

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.C1
    /* JADX INFO: renamed from: IiL丨丨 */
    public StringBuffer mo14129IiL(int i, StringBuffer stringBuffer) {
        this.f18289iI1II.mo14032LLil(i, stringBuffer).append(" instanceof ");
        return this.f32353LIL.LLL(0, stringBuffer);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: I丨 */
    public iIl1il mo14023I(C1187il c1187il, i11LL i11ll, iIl1il iil1il) {
        LlLLL llLLLMo14043IlLLl;
        IIiI iIiIIL1 = this.f18289iI1II.IL1();
        if (iIiIIL1 != null && (iIiIIL1.f473ILlLl.f18424ILlLl & 2) == 0) {
            UnconditionalFlowInfo unconditionalFlowInfoI1 = this.f18289iI1II.mo14023I(c1187il, i11ll, iil1il).i1();
            iIl1il iil1ilMo12961L11I = unconditionalFlowInfoI1.mo12961L11I();
            iil1ilMo12961L11I.mo129801(iIiIIL1);
            i11ll.mo12990ill(c1187il, iIiIIL1, this.f18289iI1II, 1025, unconditionalFlowInfoI1);
            return iIl1il.m12949IiL(iil1ilMo12961L11I, unconditionalFlowInfoI1.mo12961L11I());
        }
        if ((this.f18289iI1II instanceof lI1I1) && c1187il.m872IiL().f32968LI11 && (llLLLMo14043IlLLl = ((lI1I1) this.f18289iI1II).mo14043IlLLl()) != null && (2 & llLLLMo14043IlLLl.f473ILlLl.f18424ILlLl) == 0) {
            i11ll.llI((lI1I1) this.f18289iI1II, 1);
        }
        return this.f18289iI1II.mo14023I(c1187il, i11ll, iil1il).i1();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: i丨丨Ll */
    public void mo14181iLl(AbstractC1188ili abstractC1188ili, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil) {
        if (this.f18289iI1II.f32223LlIILI != org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f32458iIiII) {
            abstractC1188ili.mo559IlL1ll1().m16260iii(this, lil);
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨ILI */
    public void mo14025ILI(C1187il c1187il, IiL iiL, boolean z) {
        int i = iiL.f31764I11L;
        this.f18289iI1II.mo14025ILI(c1187il, iiL, true);
        TypeReference typeReference = this.f32353LIL;
        iiL.LLL1(typeReference, typeReference.f32223LlIILI);
        if (z) {
            iiL.m13702I11IIi(this.f32222LIIiL);
        } else {
            iiL.m13862l();
        }
        iiL.m13849LlI1(i, this.f32219ilIlIiI);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨IlL1ll1 */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil mo14022IlL1ll1(C1187il c1187il) {
        this.f32221I1LI11 = iILLL1.f32995IL1Iii;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilM14638LI1l = this.f32353LIL.m14638LI1l(c1187il, true);
        ILL ill = this.f18289iI1II;
        if (ill instanceof lIlii) {
            ((lIlii) ill).LIlIlIL(lilM14638LI1l);
        }
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilMo14022IlL1ll1 = this.f18289iI1II.mo14022IlL1ll1(c1187il);
        if (lilMo14022IlL1ll1 != null && lilM14638LI1l != null && this.f32353LIL.lLi(TypeReference.AnnotationPosition.ANY) && (!lilMo14022IlL1ll1.Liil1L1l(lilM14638LI1l) || NullAnnotationMatching.ILil(lilM14638LI1l, lilMo14022IlL1ll1, -1).m14630L11I())) {
            c1187il.mo559IlL1ll1().m16086lIiII(this.f32353LIL);
        }
        if (lilMo14022IlL1ll1 == null || lilM14638LI1l == null) {
            return null;
        }
        if (!lilM14638LI1l.L1ii1()) {
            c1187il.mo559IlL1ll1().lI(lilM14638LI1l, this);
        } else if (lilM14638LI1l.Lil() && ((lilMo14022IlL1ll1 != org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f32458iIiII && lilMo14022IlL1ll1.ill1LI1l()) || !m145291iIl(c1187il, lilM14638LI1l, lilMo14022IlL1ll1, null))) {
            c1187il.mo559IlL1ll1().m15990LiLlI(this, lilMo14022IlL1ll1, lilM14638LI1l);
        }
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILil iLil = org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f18420IlL;
        this.f32223LlIILI = iLil;
        return iLil;
    }

    public llL1ii(ILL ill, TypeReference typeReference) {
        this.f18289iI1II = ill;
        this.f32353LIL = typeReference;
        typeReference.f18149lILiL |= 1073741824;
        this.f18149lILiL |= 1984;
        this.f32219ilIlIiI = ill.f32219ilIlIiI;
        this.f32218ILiL = typeReference.f32218ILiL;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(L1IIlli.IL1Iii iL1Iii, C1187il c1187il) {
        if (iL1Iii.m1422iL(this, c1187il)) {
            this.f18289iI1II.iI(iL1Iii, c1187il);
            this.f32353LIL.iI(iL1Iii, c1187il);
        }
        iL1Iii.lIlIl(this, c1187il);
    }
}
