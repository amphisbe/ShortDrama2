package p185lil;

import Il1iLLi.AbstractC1188ili;
import Il1iLLi.C1187il;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.Annotation;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.lLi1LL;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.C3742il;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil;
import org.greenrobot.eclipse.jdt.internal.compiler.problem.AbortCompilation;
import p046LIIi.ILil;

/* JADX INFO: renamed from: l丨丨il.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class iILLL1 extends LII {

    /* JADX INFO: renamed from: I丨ll丨, reason: contains not printable characters */
    public int f17900Ill;

    /* JADX INFO: renamed from: l11IL, reason: collision with root package name */
    public int f32062l11IL;

    /* JADX INFO: renamed from: 丨I1IlL, reason: contains not printable characters */
    public Annotation[][] f17901I1IlL;

    public iILLL1(char[][] cArr, int i, long[] jArr) {
        super(cArr, jArr);
        this.f17900Ill = i;
        this.f17901I1IlL = null;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    public char[][] LIIIiI() {
        int i = this.f17900Ill;
        char[] cArr = new char[i * 2];
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = i2 * 2;
            cArr[i3] = AbstractJsonLexerKt.BEGIN_LIST;
            cArr[i3 + 1] = AbstractJsonLexerKt.END_LIST;
        }
        char[][] cArr2 = this.f32033LIL;
        int length = cArr2.length;
        char[][] cArr3 = new char[length][];
        int i4 = length - 1;
        System.arraycopy(cArr2, 0, cArr3, 0, i4);
        cArr3[i4] = ILil.m1954Ll1(this.f32033LIL[i4], cArr);
        return cArr3;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    public int LIlIlIL() {
        return this.f32062l11IL;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    /* JADX INFO: renamed from: LI丨I1, reason: contains not printable characters */
    public void mo14147LII1(Annotation[][] annotationArr) {
        this.f17901I1IlL = annotationArr;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    public Annotation[][] LLii1I(boolean z) {
        Annotation[][] annotationArr;
        int i;
        int i2;
        if (z || (annotationArr = this.f17901I1IlL) == null || annotationArr.length == 0 || (i = this.f32062l11IL) == 0 || i == (i2 = this.f17900Ill)) {
            return this.f17901I1IlL;
        }
        Annotation[][] annotationArr2 = new Annotation[i2][];
        int i3 = i2 - i;
        System.arraycopy(annotationArr, i3, annotationArr2, 0, i);
        System.arraycopy(this.f17901I1IlL, 0, annotationArr2, this.f32062l11IL, i3);
        return annotationArr2;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    public int l1L() {
        return this.f17900Ill;
    }

    @Override // p185lil.LII, org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    /* JADX INFO: renamed from: 丨丨LllL */
    public Lil mo14049LllL(AbstractC1188ili abstractC1188ili) {
        Lil lil = this.f32223LlIILI;
        if (lil != null) {
            return lil;
        }
        if (this.f17900Ill > 255) {
            abstractC1188ili.mo559IlL1ll1().m16190LilLL(this);
        }
        C3742il c3742ilLlliI = abstractC1188ili.llliI();
        try {
            try {
                c3742ilLlliI.f18607II = this;
                Lil lilMo14049LllL = super.mo14049LllL(abstractC1188ili);
                if (lilMo14049LllL == null) {
                    return null;
                }
                IL1Iii iL1IiiM903lIiI = abstractC1188ili.m903lIiI(lilMo14049LllL, this.f17900Ill);
                this.f32223LlIILI = iL1IiiM903lIiI;
                return iL1IiiM903lIiI;
            } catch (AbortCompilation e) {
                e.updateContext(this, abstractC1188ili.Li().f18235Ill);
                throw e;
            }
        } finally {
            c3742ilLlliI.f18607II = null;
        }
        c3742ilLlliI.f18607II = null;
    }

    @Override // p185lil.LII, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: LLi丨l */
    public StringBuffer mo14032LLil(int i, StringBuffer stringBuffer) {
        int i2;
        super.mo14032LLil(i, stringBuffer);
        int i3 = 0;
        if ((this.f18149lILiL & 16384) != 0) {
            while (true) {
                i2 = this.f17900Ill;
                if (i3 >= i2 - 1) {
                    break;
                }
                Annotation[][] annotationArr = this.f17901I1IlL;
                if (annotationArr != null && annotationArr[i3] != null) {
                    stringBuffer.append(' ');
                    org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii.m14515iI1iI(this.f17901I1IlL[i3], stringBuffer);
                    stringBuffer.append(' ');
                }
                stringBuffer.append("[]");
                i3++;
            }
            Annotation[][] annotationArr2 = this.f17901I1IlL;
            if (annotationArr2 != null && annotationArr2[i2 - 1] != null) {
                stringBuffer.append(' ');
                org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii.m14515iI1iI(this.f17901I1IlL[this.f17900Ill - 1], stringBuffer);
                stringBuffer.append(' ');
            }
            stringBuffer.append("...");
            return stringBuffer;
        }
        while (i3 < this.f17900Ill) {
            Annotation[][] annotationArr3 = this.f17901I1IlL;
            if (annotationArr3 != null && annotationArr3[i3] != null) {
                stringBuffer.append(" ");
                org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii.m14515iI1iI(this.f17901I1IlL[i3], stringBuffer);
                stringBuffer.append(" ");
            }
            stringBuffer.append("[]");
            i3++;
        }
        return stringBuffer;
    }

    @Override // p185lil.LII, org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(L1IIlli.IL1Iii iL1Iii, C1187il c1187il) {
        int length;
        int length2;
        if (iL1Iii.mo1357IlLLl(this, c1187il)) {
            Annotation[][] annotationArr = this.f18254I1l;
            if (annotationArr != null) {
                int length3 = annotationArr.length;
                for (int i = 0; i < length3; i++) {
                    Annotation[] annotationArr2 = this.f18254I1l[i];
                    if (annotationArr2 == null) {
                        length2 = 0;
                    } else {
                        length2 = annotationArr2.length;
                    }
                    for (int i2 = 0; i2 < length2; i2++) {
                        this.f18254I1l[i][i2].iI(iL1Iii, c1187il);
                    }
                }
            }
            Annotation[][] annotationArr3 = this.f17901I1IlL;
            if (annotationArr3 != null) {
                int length4 = annotationArr3.length;
                for (int i3 = 0; i3 < length4; i3++) {
                    Annotation[] annotationArr4 = this.f17901I1IlL[i3];
                    if (annotationArr4 == null) {
                        length = 0;
                    } else {
                        length = annotationArr4.length;
                    }
                    for (int i4 = 0; i4 < length; i4++) {
                        annotationArr4[i4].iI(iL1Iii, c1187il);
                    }
                }
            }
        }
        iL1Iii.Ilil(this, c1187il);
    }

    @Override // p185lil.LII, org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: ii丨1 */
    public void mo14048ii1(L1IIlli.IL1Iii iL1Iii, IL il2) {
        int length;
        int length2;
        if (iL1Iii.l1L(this, il2)) {
            Annotation[][] annotationArr = this.f18254I1l;
            if (annotationArr != null) {
                int length3 = annotationArr.length;
                for (int i = 0; i < length3; i++) {
                    Annotation[] annotationArr2 = this.f18254I1l[i];
                    if (annotationArr2 == null) {
                        length2 = 0;
                    } else {
                        length2 = annotationArr2.length;
                    }
                    for (int i2 = 0; i2 < length2; i2++) {
                        this.f18254I1l[i][i2].mo14048ii1(iL1Iii, il2);
                    }
                }
            }
            Annotation[][] annotationArr3 = this.f17901I1IlL;
            if (annotationArr3 != null) {
                int length4 = annotationArr3.length;
                for (int i3 = 0; i3 < length4; i3++) {
                    Annotation[] annotationArr4 = this.f17901I1IlL[i3];
                    if (annotationArr4 == null) {
                        length = 0;
                    } else {
                        length = annotationArr4.length;
                    }
                    for (int i4 = 0; i4 < length; i4++) {
                        annotationArr4[i4].mo14048ii1(iL1Iii, il2);
                    }
                }
            }
        }
        iL1Iii.m1437lLi1LL(this, il2);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    public Lil il(AbstractC1188ili abstractC1188ili, int i) {
        return lLi1LL.m14666II1LL(abstractC1188ili, super.il(abstractC1188ili, i), this.f32219ilIlIiI, this.f17900Ill, null);
    }

    public iILLL1(char[][] cArr, int i, Annotation[][] annotationArr, long[] jArr) {
        this(cArr, i, jArr);
        this.f17901I1IlL = annotationArr;
        if (annotationArr != null) {
            this.f18149lILiL |= 1048576;
        }
    }
}
