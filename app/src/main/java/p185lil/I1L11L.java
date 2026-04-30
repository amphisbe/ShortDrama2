package p185lil;

import Il1iLLi.AbstractC1188ili;
import Il1iLLi.C1187il;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.Annotation;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil;
import p18811.iILLL1;

/* JADX INFO: renamed from: l丨丨il.I1L丨11L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class I1L11L extends TypeReference {

    /* JADX INFO: renamed from: LIL, reason: collision with root package name */
    public char[] f31967LIL;

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public boolean mo14046L11() {
        return true;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    /* JADX INFO: renamed from: iL1丨1ll, reason: contains not printable characters */
    public TypeReference mo14047iL11ll(int i, Annotation[][] annotationArr, boolean z) {
        return null;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    public char[] Ili() {
        return this.f31967LIL;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: LLi丨l */
    public StringBuffer mo14032LLil(int i, StringBuffer stringBuffer) {
        return new StringBuffer();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    public Lil il(AbstractC1188ili abstractC1188ili, int i) {
        this.f32221I1LI11 = iILLL1.f32995IL1Iii;
        Lil lil = this.f32223LlIILI;
        if (lil != null) {
            if (lil.Lil()) {
                return this.f32223LlIILI;
            }
            int iMo605lIlii = this.f32223LlIILI.mo605lIlii();
            if (iMo605lIlii == 1 || iMo605lIlii == 2) {
                return this.f32223LlIILI.llI();
            }
            return null;
        }
        Lil lilMo14049LllL = mo14049LllL(abstractC1188ili);
        this.f32223LlIILI = lilMo14049LllL;
        if (lilMo14049LllL == null) {
            return null;
        }
        boolean zLil = lilMo14049LllL.Lil();
        if (!zLil) {
            lILi1lLl(abstractC1188ili);
            int iMo605lIlii2 = lilMo14049LllL.mo605lIlii();
            if ((iMo605lIlii2 != 1 && iMo605lIlii2 != 2) || (lilMo14049LllL = lilMo14049LllL.llI()) == null) {
                return null;
            }
        }
        if (lilMo14049LllL.I1IILIIL() && ((IL1Iii) lilMo14049LllL).f32412l1 == Lil.f18419Il1Ll1) {
            abstractC1188ili.mo559IlL1ll1().lL(this);
            return null;
        }
        if (m14522LlIl(lilMo14049LllL, abstractC1188ili)) {
            Li1iLi(lilMo14049LllL, abstractC1188ili);
        }
        if (lilMo14049LllL.mo646l() || lilMo14049LllL.iIlL1()) {
            lilMo14049LllL = abstractC1188ili.llliI().m14942lIlii(lilMo14049LllL, true);
        }
        if (!zLil) {
            return lilMo14049LllL;
        }
        this.f32223LlIILI = lilMo14049LllL;
        return lilMo14049LllL;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    public char[][] lILIlI() {
        char[] cArr = this.f31967LIL;
        if (cArr != null) {
            return new char[][]{cArr};
        }
        return null;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    /* JADX INFO: renamed from: 丨丨LllL, reason: contains not printable characters */
    public Lil mo14049LllL(AbstractC1188ili abstractC1188ili) {
        this.f32221I1LI11 = iILLL1.f32995IL1Iii;
        AbstractC3741ILl abstractC3741ILlI11li1 = abstractC1188ili.I11li1();
        this.f32223LlIILI = abstractC3741ILlI11li1;
        return abstractC3741ILlI11li1;
    }

    public I1L11L(char[] cArr, int i) {
        this.f31967LIL = cArr;
        this.f32219ilIlIiI = i;
        this.f32218ILiL = i;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    public void Li1iLi(Lil lil, AbstractC1188ili abstractC1188ili) {
        abstractC1188ili.mo559IlL1ll1().m15987Li(lil, this, abstractC1188ili.m867IIiI());
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(L1IIlli.IL1Iii iL1Iii, C1187il c1187il) {
        iL1Iii.m1433lilI1(this, c1187il);
        iL1Iii.LLL(this, c1187il);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: ii丨1, reason: contains not printable characters */
    public void mo14048ii1(L1IIlli.IL1Iii iL1Iii, IL il2) {
        iL1Iii.m1350II1LL(this, il2);
        iL1Iii.m1393iI1iI(this, il2);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    public void lILi1lLl(AbstractC1188ili abstractC1188ili) {
        abstractC1188ili.mo559IlL1ll1().m16261l1i1L(this, this.f32223LlIILI, abstractC1188ili.m867IIiI());
    }
}
