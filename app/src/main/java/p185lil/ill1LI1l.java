package p185lil;

import Il1iLLi.C1187il;
import L1IIlli.IL1Iii;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.Annotation;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.iILLL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class ill1LI1l extends Annotation {

    /* JADX INFO: renamed from: l1LIiIl, reason: collision with root package name */
    public iiIIi11[] f32077l1LIiIl;

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.Annotation
    public iILLL1[] IlILI() {
        iiIIi11[] iiiii11Arr = this.f32077l1LIiIl;
        int length = iiiii11Arr == null ? 0 : iiiii11Arr.length;
        if (length == 0) {
            return I1I.f18368I1IlL;
        }
        iILLL1[] iilll1Arr = new iILLL1[length];
        for (int i = 0; i < length; i++) {
            iilll1Arr[i] = this.f32077l1LIiIl[i].f32073LlIILI;
        }
        return iilll1Arr;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.Annotation
    /* JADX INFO: renamed from: Lii1i丨i */
    public iiIIi11[] mo14095Lii1ii() {
        iiIIi11[] iiiii11Arr = this.f32077l1LIiIl;
        return iiiii11Arr == null ? Annotation.f18140I1IlL : iiiii11Arr;
    }

    public ill1LI1l(TypeReference typeReference, int i) {
        this.f18144i1i = typeReference;
        this.f32219ilIlIiI = i;
        this.f32218ILiL = typeReference.f32218ILiL;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.Annotation, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: LLi丨l */
    public StringBuffer mo14032LLil(int i, StringBuffer stringBuffer) {
        super.mo14032LLil(i, stringBuffer);
        stringBuffer.append('(');
        iiIIi11[] iiiii11Arr = this.f32077l1LIiIl;
        if (iiiii11Arr != null) {
            int length = iiiii11Arr.length;
            for (int i2 = 0; i2 < length; i2++) {
                if (i2 > 0) {
                    stringBuffer.append(AbstractJsonLexerKt.COMMA);
                }
                this.f32077l1LIiIl[i2].LLL(i, stringBuffer);
            }
        }
        stringBuffer.append(')');
        return stringBuffer;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.Annotation, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(IL1Iii iL1Iii, C1187il c1187il) {
        if (iL1Iii.IL(this, c1187il)) {
            TypeReference typeReference = this.f18144i1i;
            if (typeReference != null) {
                typeReference.iI(iL1Iii, c1187il);
            }
            iiIIi11[] iiiii11Arr = this.f32077l1LIiIl;
            if (iiiii11Arr != null) {
                int length = iiiii11Arr.length;
                for (int i = 0; i < length; i++) {
                    this.f32077l1LIiIl[i].iI(iL1Iii, c1187il);
                }
            }
        }
        iL1Iii.l1Lll(this, c1187il);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.Annotation, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: ii丨1 */
    public void mo14048ii1(IL1Iii iL1Iii, IL il2) {
        if (iL1Iii.m1455LillIL(this, il2)) {
            TypeReference typeReference = this.f18144i1i;
            if (typeReference != null) {
                typeReference.mo14048ii1(iL1Iii, il2);
            }
            iiIIi11[] iiiii11Arr = this.f32077l1LIiIl;
            if (iiiii11Arr != null) {
                int length = iiiii11Arr.length;
                for (int i = 0; i < length; i++) {
                    this.f32077l1LIiIl[i].m14156I(iL1Iii, il2);
                }
            }
        }
        iL1Iii.I1IILIIL(this, il2);
    }
}
