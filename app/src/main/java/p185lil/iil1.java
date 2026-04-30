package p185lil;

import Il1iLLi.C1187il;
import L1IIlli.IL1Iii;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.Annotation;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.TypeConstants;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.iILLL1;

/* JADX INFO: renamed from: l丨丨il.iil1丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class iil1 extends Annotation {

    /* JADX INFO: renamed from: l1LIiIl, reason: collision with root package name */
    public ILL f32076l1LIiIl;

    /* JADX INFO: renamed from: l丨Il丨iI, reason: contains not printable characters */
    public iiIIi11[] f17920lIliI;

    public iil1(TypeReference typeReference, int i) {
        this.f18144i1i = typeReference;
        this.f32219ilIlIiI = i;
        this.f32218ILiL = typeReference.f32218ILiL;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.Annotation
    /* JADX INFO: renamed from: Lii1i丨i */
    public iiIIi11[] mo14095Lii1ii() {
        if (this.f17920lIliI == null) {
            char[] cArr = TypeConstants.f32536i1;
            ILL ill = this.f32076l1LIiIl;
            this.f17920lIliI = new iiIIi11[]{new iiIIi11(cArr, ill.f32219ilIlIiI, ill.f32218ILiL, ill)};
        }
        return this.f17920lIliI;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.Annotation
    public iILLL1[] IlILI() {
        return new iILLL1[]{mo14095Lii1ii()[0].f32073LlIILI};
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.Annotation, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: LLi丨l */
    public StringBuffer mo14032LLil(int i, StringBuffer stringBuffer) {
        super.mo14032LLil(i, stringBuffer);
        stringBuffer.append('(');
        this.f32076l1LIiIl.mo14032LLil(i, stringBuffer);
        stringBuffer.append(')');
        return stringBuffer;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.Annotation, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(IL1Iii iL1Iii, C1187il c1187il) {
        if (iL1Iii.IlLLII1I(this, c1187il)) {
            TypeReference typeReference = this.f18144i1i;
            if (typeReference != null) {
                typeReference.iI(iL1Iii, c1187il);
            }
            ILL ill = this.f32076l1LIiIl;
            if (ill != null) {
                ill.iI(iL1Iii, c1187il);
            }
        }
        iL1Iii.m1436l(this, c1187il);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.Annotation, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: ii丨1 */
    public void mo14048ii1(IL1Iii iL1Iii, IL il2) {
        if (iL1Iii.lI(this, il2)) {
            TypeReference typeReference = this.f18144i1i;
            if (typeReference != null) {
                typeReference.mo14048ii1(iL1Iii, il2);
            }
            ILL ill = this.f32076l1LIiIl;
            if (ill != null) {
                ill.mo14048ii1(iL1Iii, il2);
            }
        }
        iL1Iii.m14421iIl(this, il2);
    }

    public iil1() {
    }
}
