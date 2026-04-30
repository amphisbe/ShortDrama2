package org.greenrobot.eclipse.jdt.internal.compiler.ast;

import Il1iLLi.AbstractC1188ili;
import Il1iLLi.C1187il;
import Il1iLLi.I1L11L;
import Il1iLLi.ILLIi;
import java.util.List;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.C3742il;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.TypeConstants;
import p178lLIL.IiL;

/* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.compiler.ast.丨iI丨丨LLl, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class iILLl extends p185lil.ILil {

    /* JADX INFO: renamed from: l11IL, reason: collision with root package name */
    public TypeReference[] f32356l11IL;

    /* JADX INFO: renamed from: 丨I1IlL, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1 f18294I1IlL;

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    public void LI11(C1187il c1187il, IiL iiL) {
    }

    @Override // p185lil.ILil
    /* JADX INFO: renamed from: l丨 */
    public int mo14089l() {
        return 6;
    }

    /* JADX INFO: renamed from: 丨IillIi, reason: contains not printable characters */
    public void m14670IillIi(AbstractC1188ili abstractC1188ili) {
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1 llLI1;
        I1L11L i1l11l;
        C1187il c1187ilM857iiLL = AbstractC1188ili.m857iiLL(abstractC1188ili);
        if (c1187ilM857iiLL != null) {
            Il1iLLi.ILil[] iLilArrI1 = IL1Iii.i1(c1187ilM857iiLL, this.f31994LIL, this.f18294I1IlL, false);
            C3742il c3742ilLlliI = abstractC1188ili.llliI();
            boolean z = c3742ilLlliI.f18600i1i.f19117iiIIi11;
            if (iLilArrI1 != null && iLilArrI1.length > 0) {
                this.f18294I1IlL.mo587IiIi(iLilArrI1, z);
                abstractC1188ili.Li().f18235Ill.f1010L11I = true;
            }
            if (z && (llLI1 = this.f18294I1IlL) != null && llLI1.Lil()) {
                if (!this.f18294I1IlL.I1() && abstractC1188ili.ILI1Ll(128, I1I())) {
                    Il1iLLi.ILil[] iLilArr = {c3742ilLlliI.m14911I()};
                    org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1 llLI12 = this.f18294I1IlL;
                    org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1 llLI13 = (org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1) c3742ilLlliI.m14957lL(llLI12, iLilArr);
                    this.f18294I1IlL = llLI13;
                    if (abstractC1188ili instanceof ILLIi) {
                        p18811.Lil lil = ((ILLIi) abstractC1188ili).f370lL;
                        if ((lil instanceof ILil) && (i1l11l = ((ILil) lil).f32231l11IL) != null) {
                            i1l11l.m486Li1IL1(llLI12, llLI13);
                        }
                    }
                }
                this.f18294I1IlL.m14883li(abstractC1188ili, this);
            }
        }
    }

    public void LII(AbstractC1188ili abstractC1188ili) {
        TypeReference typeReference = this.f17850Ill;
        if (typeReference != null) {
            typeReference.mo14620iIli1(abstractC1188ili);
        }
        TypeReference[] typeReferenceArr = this.f32356l11IL;
        if (typeReferenceArr != null) {
            int length = typeReferenceArr.length;
            for (int i = 0; i < length; i++) {
                this.f32356l11IL[i].mo14620iIli1(abstractC1188ili);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v8 */
    public void LIlLi(int i, int i2, List list) {
        boolean z;
        TypeReference.IL1Iii iL1Iii = new TypeReference.IL1Iii(this, i, i2, list);
        Annotation[] annotationArr = this.f31994LIL;
        int i3 = 0;
        if (annotationArr != null) {
            int length = annotationArr.length;
            for (int i4 = 0; i4 < length; i4++) {
                this.f31994LIL[i4].iI(iL1Iii, null);
            }
        }
        int i5 = iL1Iii.f32320I1I;
        if (i5 == 0) {
            iL1Iii.f32320I1I = 17;
        } else if (i5 == 1) {
            iL1Iii.f32320I1I = 18;
        }
        TypeReference typeReference = this.f17850Ill;
        if (typeReference != null) {
            boolean zLII = typeReference.f32223LlIILI.LII();
            TypeReference typeReference2 = this.f17850Ill;
            z = zLII;
            if ((typeReference2.f18149lILiL & 1048576) != 0) {
                iL1Iii.f32323Ilil = zLII ? 1 : 0;
                typeReference2.iI(iL1Iii, null);
                z = zLII;
            }
        } else {
            z = false;
        }
        TypeReference[] typeReferenceArr = this.f32356l11IL;
        if (typeReferenceArr != null) {
            int length2 = typeReferenceArr.length;
            int i6 = z;
            while (i3 < length2) {
                TypeReference typeReference3 = this.f32356l11IL[i3];
                if ((typeReference3.f18149lILiL & 1048576) != 0) {
                    i6++;
                    iL1Iii.f32323Ilil = i6;
                    typeReference3.iI(iL1Iii, null);
                }
                i3++;
                i6 = i6;
            }
        }
    }

    public final void lI1I1(AbstractC1188ili abstractC1188ili, boolean z) {
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I i1iM898ill;
        if (this.f18294I1IlL != null && (i1iM898ill = abstractC1188ili.f21688ILil.m898ill(this.f17851i1i, 4, this, false)) != null && this.f18294I1IlL != i1iM898ill && i1iM898ill.Lil() && (i1iM898ill.mo507llL1ii() != 4100 || !z)) {
            abstractC1188ili.mo559IlL1ll1().m161401i(this, i1iM898ill);
        }
        if (this.f31994LIL != null || abstractC1188ili.llliI().m14956ili()) {
            m14670IillIi(abstractC1188ili);
        }
        if (p046LIIi.ILil.I11li1(this.f17851i1i, TypeConstants.f32528Liil1L1l)) {
            if (abstractC1188ili.m872IiL().f19110L11I < 3538944) {
                abstractC1188ili.mo559IlL1ll1().m16146I11i(this);
            } else {
                abstractC1188ili.mo559IlL1ll1().IiLlL(this);
            }
        }
    }

    @Override // p185lil.ILil, org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: 丨1 */
    public StringBuffer mo140651(int i, StringBuffer stringBuffer) {
        Annotation[] annotationArr = this.f31994LIL;
        if (annotationArr != null) {
            IL1Iii.m14515iI1iI(annotationArr, stringBuffer);
            stringBuffer.append(' ');
        }
        stringBuffer.append(this.f17851i1i);
        if (this.f17850Ill != null) {
            stringBuffer.append(" extends ");
            this.f17850Ill.LLL(0, stringBuffer);
        }
        if (this.f32356l11IL != null) {
            for (int i2 = 0; i2 < this.f32356l11IL.length; i2++) {
                stringBuffer.append(" & ");
                this.f32356l11IL[i2].LLL(0, stringBuffer);
            }
        }
        return stringBuffer;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(L1IIlli.IL1Iii iL1Iii, C1187il c1187il) {
        if (iL1Iii.m1443I1IlL(this, c1187il)) {
            Annotation[] annotationArr = this.f31994LIL;
            if (annotationArr != null) {
                int length = annotationArr.length;
                for (int i = 0; i < length; i++) {
                    this.f31994LIL[i].iI(iL1Iii, c1187il);
                }
            }
            TypeReference typeReference = this.f17850Ill;
            if (typeReference != null) {
                typeReference.iI(iL1Iii, c1187il);
            }
            TypeReference[] typeReferenceArr = this.f32356l11IL;
            if (typeReferenceArr != null) {
                int length2 = typeReferenceArr.length;
                for (int i2 = 0; i2 < length2; i2++) {
                    this.f32356l11IL[i2].iI(iL1Iii, c1187il);
                }
            }
        }
        iL1Iii.m1382LilI(this, c1187il);
    }

    /* JADX INFO: renamed from: iil1丨, reason: contains not printable characters */
    public void m14669iil1(L1IIlli.IL1Iii iL1Iii, IL il2) {
        if (iL1Iii.l11IL(this, il2)) {
            Annotation[] annotationArr = this.f31994LIL;
            if (annotationArr != null) {
                int length = annotationArr.length;
                for (int i = 0; i < length; i++) {
                    this.f31994LIL[i].mo14048ii1(iL1Iii, il2);
                }
            }
            TypeReference typeReference = this.f17850Ill;
            if (typeReference != null) {
                typeReference.mo14048ii1(iL1Iii, il2);
            }
            TypeReference[] typeReferenceArr = this.f32356l11IL;
            if (typeReferenceArr != null) {
                int length2 = typeReferenceArr.length;
                for (int i2 = 0; i2 < length2; i2++) {
                    this.f32356l11IL[i2].mo14048ii1(iL1Iii, il2);
                }
            }
        }
        iL1Iii.m1460iIli1(this, il2);
    }

    @Override // p185lil.ILil, org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: i丨ILiiLl */
    public void mo14051iILiiLl(C1187il c1187il) {
        lI1I1(c1187il, c1187il.m924llI11I().f21563I11L);
    }

    public void li(IL il2) {
        lI1I1(il2, il2.m922lL().mo14788llI11I());
    }
}
