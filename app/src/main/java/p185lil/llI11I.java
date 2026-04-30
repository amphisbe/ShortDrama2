package p185lil;

import Il1iLLi.AbstractC1188ili;
import Il1iLLi.C1187il;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.Annotation;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil;

/* JADX INFO: renamed from: l丨丨il.丨ll丨I11I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class llI11I extends TypeReference {

    /* JADX INFO: renamed from: LIL, reason: collision with root package name */
    public TypeReference[] f32131LIL;

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    /* JADX INFO: renamed from: Ii丨丨Li, reason: contains not printable characters */
    public boolean mo14205IiLi() {
        return true;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    public char[] Ili() {
        return null;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    /* JADX INFO: renamed from: iL1丨1ll */
    public TypeReference mo14047iL11ll(int i, Annotation[][] annotationArr, boolean z) {
        return this;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    /* JADX INFO: renamed from: 丨丨LllL */
    public Lil mo14049LllL(AbstractC1188ili abstractC1188ili) {
        return null;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: LLi丨l */
    public StringBuffer mo14032LLil(int i, StringBuffer stringBuffer) {
        TypeReference[] typeReferenceArr = this.f32131LIL;
        int length = typeReferenceArr == null ? 0 : typeReferenceArr.length;
        IL1Iii.m14511I1L11L(i, stringBuffer);
        for (int i2 = 0; i2 < length; i2++) {
            this.f32131LIL[i2].mo14032LLil(0, stringBuffer);
            if (i2 != length - 1) {
                stringBuffer.append(" | ");
            }
        }
        return stringBuffer;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    public char[][] lILIlI() {
        return this.f32131LIL[0].lILIlI();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    /* JADX INFO: renamed from: 丨丨1 */
    public Lil mo141581(C1187il c1187il, boolean z, int i) {
        int length = this.f32131LIL.length;
        Lil[] lilArr = new Lil[length];
        boolean z2 = false;
        for (int i2 = 0; i2 < length; i2++) {
            Lil lilMo141581 = this.f32131LIL[i2].mo141581(c1187il, z, i);
            if (lilMo141581 == null) {
                return null;
            }
            int iMo507llL1ii = lilMo141581.mo507llL1ii();
            if (iMo507llL1ii != 260) {
                if (iMo507llL1ii == 4100) {
                    c1187il.mo559IlL1ll1().IiLIl1I(lilMo141581, this.f32131LIL[i2]);
                    z2 = true;
                }
            } else if (lilMo141581.mo14859lIIiIlL()) {
                c1187il.mo559IlL1ll1().lii1(lilMo141581, this.f32131LIL[i2]);
                z2 = true;
            }
            if (lilMo141581.m14860li11(21, true) == null && lilMo141581.Lil()) {
                c1187il.mo559IlL1ll1().LIlLi(this.f32131LIL[i2], lilMo141581);
                z2 = true;
            }
            lilArr[i2] = lilMo141581;
            for (int i3 = 0; i3 < i2; i3++) {
                if (lilArr[i3].Liil1L1l(lilMo141581)) {
                    c1187il.mo559IlL1ll1().LIi(this.f32131LIL[i3], lilArr[i3], lilMo141581);
                } else if (lilMo141581.Liil1L1l(lilArr[i3])) {
                    c1187il.mo559IlL1ll1().LIi(this.f32131LIL[i2], lilMo141581, lilArr[i3]);
                }
                z2 = true;
            }
        }
        if (z2) {
            return null;
        }
        Lil lilL1ii1 = c1187il.L1ii1(lilArr);
        this.f32223LlIILI = lilL1ii1;
        return lilL1ii1;
    }

    public llI11I(TypeReference[] typeReferenceArr) {
        this.f18149lILiL |= 536870912;
        this.f32131LIL = typeReferenceArr;
        this.f32219ilIlIiI = typeReferenceArr[0].f32219ilIlIiI;
        this.f32218ILiL = typeReferenceArr[typeReferenceArr.length - 1].f32218ILiL;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(L1IIlli.IL1Iii iL1Iii, C1187il c1187il) {
        int length;
        if (iL1Iii.m1468li(this, c1187il)) {
            TypeReference[] typeReferenceArr = this.f32131LIL;
            if (typeReferenceArr == null) {
                length = 0;
            } else {
                length = typeReferenceArr.length;
            }
            for (int i = 0; i < length; i++) {
                this.f32131LIL[i].iI(iL1Iii, c1187il);
            }
        }
        iL1Iii.IIi1II(this, c1187il);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: ii丨1 */
    public void mo14048ii1(L1IIlli.IL1Iii iL1Iii, IL il2) {
        int length;
        if (iL1Iii.LIii(this, il2)) {
            TypeReference[] typeReferenceArr = this.f32131LIL;
            if (typeReferenceArr == null) {
                length = 0;
            } else {
                length = typeReferenceArr.length;
            }
            for (int i = 0; i < length; i++) {
                this.f32131LIL[i].mo14048ii1(iL1Iii, il2);
            }
        }
        iL1Iii.m1457i(this, il2);
    }
}
