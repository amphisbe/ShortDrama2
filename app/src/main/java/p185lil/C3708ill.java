package p185lil;

import Il1iLLi.AbstractC1188ili;
import Il1iLLi.C1187il;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.Annotation;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil;

/* JADX INFO: renamed from: l丨丨il.il丨l丨, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class C3708ill extends TypeReference {

    /* JADX INFO: renamed from: LIL, reason: collision with root package name */
    public TypeReference[] f32078LIL;

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    public char[] Ili() {
        return null;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    /* JADX INFO: renamed from: 丨丨LllL */
    public Lil mo14049LllL(AbstractC1188ili abstractC1188ili) {
        return null;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: LLi丨l */
    public StringBuffer mo14032LLil(int i, StringBuffer stringBuffer) {
        TypeReference[] typeReferenceArr = this.f32078LIL;
        int length = typeReferenceArr == null ? 0 : typeReferenceArr.length;
        IL1Iii.m14511I1L11L(i, stringBuffer);
        for (int i2 = 0; i2 < length; i2++) {
            this.f32078LIL[i2].mo14032LLil(0, stringBuffer);
            if (i2 != length - 1) {
                stringBuffer.append(" & ");
            }
        }
        return stringBuffer;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    /* JADX INFO: renamed from: iL1丨1ll */
    public TypeReference mo14047iL11ll(int i, Annotation[][] annotationArr, boolean z) {
        throw new UnsupportedOperationException();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: ii丨1 */
    public void mo14048ii1(L1IIlli.IL1Iii iL1Iii, IL il2) {
        throw new UnsupportedOperationException("Unexpected traversal request: IntersectionTypeReference in class scope");
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    public char[][] lILIlI() {
        return this.f32078LIL[0].lILIlI();
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f5 A[SYNTHETIC] */
    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    /* JADX INFO: renamed from: 丨丨1, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil mo141581(Il1iLLi.C1187il r21, boolean r22, int r23) {
        /*
            Method dump skipped, instruction units count: 311
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p185lil.C3708ill.mo141581(Il1iLLi.丨il, boolean, int):org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil");
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    /* JADX INFO: renamed from: 丨丨I丨, reason: contains not printable characters */
    public TypeReference[] mo14159I() {
        return this.f32078LIL;
    }

    public C3708ill(TypeReference[] typeReferenceArr) {
        this.f32078LIL = typeReferenceArr;
        this.f32219ilIlIiI = typeReferenceArr[0].f32219ilIlIiI;
        this.f32218ILiL = typeReferenceArr[typeReferenceArr.length - 1].f32218ILiL;
        for (TypeReference typeReference : typeReferenceArr) {
            if ((typeReference.f18149lILiL & 1048576) != 0) {
                this.f18149lILiL |= 1048576;
                return;
            }
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(L1IIlli.IL1Iii iL1Iii, C1187il c1187il) {
        int length;
        if (iL1Iii.lILi1lLl(this, c1187il)) {
            TypeReference[] typeReferenceArr = this.f32078LIL;
            if (typeReferenceArr == null) {
                length = 0;
            } else {
                length = typeReferenceArr.length;
            }
            for (int i = 0; i < length; i++) {
                this.f32078LIL[i].iI(iL1Iii, c1187il);
            }
        }
        iL1Iii.m1476(this, c1187il);
    }
}
