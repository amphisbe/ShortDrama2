package p185lil;

import Il1iLLi.C1187il;
import L1IIlli.IL1Iii;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.Annotation;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL;

/* JADX INFO: renamed from: l丨丨il.I丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class I extends Annotation {
    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.Annotation
    /* JADX INFO: renamed from: Lii1i丨i, reason: contains not printable characters */
    public iiIIi11[] mo14095Lii1ii() {
        return Annotation.f18140I1IlL;
    }

    public I(TypeReference typeReference, int i) {
        this.f18144i1i = typeReference;
        this.f32219ilIlIiI = i;
        this.f32218ILiL = typeReference.f32218ILiL;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.Annotation, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(IL1Iii iL1Iii, C1187il c1187il) {
        TypeReference typeReference;
        if (iL1Iii.mo1474lL1(this, c1187il) && (typeReference = this.f18144i1i) != null) {
            typeReference.iI(iL1Iii, c1187il);
        }
        iL1Iii.m1400iILilI(this, c1187il);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.Annotation, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: ii丨1 */
    public void mo14048ii1(IL1Iii iL1Iii, IL il2) {
        TypeReference typeReference;
        if (iL1Iii.m1425l1iII(this, il2) && (typeReference = this.f18144i1i) != null) {
            typeReference.mo14048ii1(iL1Iii, il2);
        }
        iL1Iii.I1(this, il2);
    }
}
