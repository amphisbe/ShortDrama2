package org.greenrobot.eclipse.jdt.internal.compiler.ast;

import Il1iLLi.AbstractC1188ili;
import Il1iLLi.C1187il;
import java.util.function.Consumer;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.C3742il;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil;
import p185lil.ILI;

/* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.compiler.ast.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class lLi1LL extends ILI {

    /* JADX INFO: renamed from: Ll11LL11, reason: collision with root package name */
    public static /* synthetic */ int[] f32354Ll11LL11;

    /* JADX INFO: renamed from: I丨ll丨, reason: contains not printable characters */
    public Annotation[][] f18290Ill;

    /* JADX INFO: renamed from: i丨1i, reason: contains not printable characters */
    public int f18291i1i;

    /* JADX INFO: renamed from: l11IL, reason: collision with root package name */
    public int f32355l11IL;

    /* JADX INFO: renamed from: 丨I1IlL, reason: contains not printable characters */
    public int f18292I1IlL;

    /* JADX INFO: renamed from: 丨Lii, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil f18293Lii;

    public lLi1LL(char[] cArr, int i, long j) {
        super(cArr, j);
        this.f18292I1IlL = this.f32218ILiL;
        this.f18291i1i = i;
        this.f18290Ill = null;
    }

    /* JADX INFO: renamed from: li丨lI丨1, reason: contains not printable characters */
    public static org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil m14667lilI1(AbstractC1188ili abstractC1188ili, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, Il1iLLi.ILil iLil, int i) {
        Il1iLLi.ILil[][] iLilArr = new Il1iLLi.ILil[i][];
        Il1iLLi.ILil[] iLilArrM14856iILilI = lil.m14856iILilI();
        if (iLilArrM14856iILilI == null) {
            for (int i2 = 1; i2 < i; i2++) {
                iLilArr[i2] = new Il1iLLi.ILil[]{iLil};
            }
        } else {
            int i3 = 0;
            for (int i4 = 0; i4 < i; i4++) {
                if (i3 >= iLilArrM14856iILilI.length || iLilArrM14856iILilI[i3] == null) {
                    if (i4 != 0) {
                        iLilArr[i4] = new Il1iLLi.ILil[]{iLil};
                    }
                    i3++;
                } else {
                    boolean zM14773LII1 = false;
                    int i5 = i3;
                    while (true) {
                        Il1iLLi.ILil iLil2 = iLilArrM14856iILilI[i5];
                        if (iLil2 == null) {
                            break;
                        }
                        zM14773LII1 |= iLil2.mo568lLi1LL().m14773LII1(96);
                        i5++;
                    }
                    if (!zM14773LII1 && i4 != 0) {
                        int i6 = i5 - i3;
                        Il1iLLi.ILil[] iLilArr2 = new Il1iLLi.ILil[i6 + 1];
                        iLilArr2[0] = iLil;
                        System.arraycopy(iLilArrM14856iILilI, i3, iLilArr2, 1, i6);
                        iLilArr[i4] = iLilArr2;
                    } else if (i5 > i3) {
                        int i7 = i5 - i3;
                        Il1iLLi.ILil[] iLilArr3 = new Il1iLLi.ILil[i7];
                        System.arraycopy(iLilArrM14856iILilI, i3, iLilArr3, 0, i7);
                        iLilArr[i4] = iLilArr3;
                    }
                    i3 = i5 + 1;
                }
            }
        }
        return abstractC1188ili.llliI().I11L(lil, iLilArr);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    public char[][] LIIIiI() {
        int i = this.f18291i1i;
        char[] cArr = new char[i * 2];
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = i2 * 2;
            cArr[i3] = AbstractJsonLexerKt.BEGIN_LIST;
            cArr[i3 + 1] = AbstractJsonLexerKt.END_LIST;
        }
        return new char[][]{p046LIIi.ILil.m1954Ll1(this.f32113LIL, cArr)};
    }

    /* JADX INFO: renamed from: llL丨1, reason: contains not printable characters */
    public static /* synthetic */ int[] m14668llL1() {
        int[] iArr = f32354Ll11LL11;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[TypeReference.AnnotationPosition.valuesCustom().length];
        try {
            iArr2[TypeReference.AnnotationPosition.ANY.ordinal()] = 3;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr2[TypeReference.AnnotationPosition.LEAF_TYPE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr2[TypeReference.AnnotationPosition.MAIN_TYPE.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        f32354Ll11LL11 = iArr2;
        return iArr2;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    public int LIlIlIL() {
        return this.f32355l11IL;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    /* JADX INFO: renamed from: LI丨I1 */
    public void mo14147LII1(Annotation[][] annotationArr) {
        this.f18290Ill = annotationArr;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    public Annotation[][] LLii1I(boolean z) {
        Annotation[][] annotationArr;
        int i;
        int i2;
        if (z || (annotationArr = this.f18290Ill) == null || annotationArr.length == 0 || (i = this.f32355l11IL) == 0 || i == (i2 = this.f18291i1i)) {
            return this.f18290Ill;
        }
        Annotation[][] annotationArr2 = new Annotation[i2][];
        int i3 = i2 - i;
        System.arraycopy(annotationArr, i3, annotationArr2, 0, i);
        System.arraycopy(this.f18290Ill, 0, annotationArr2, this.f32355l11IL, i3);
        return annotationArr2;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    public int l1L() {
        return this.f18291i1i;
    }

    @Override // p185lil.ILI, org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    /* JADX INFO: renamed from: 丨丨LllL */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil mo14049LllL(AbstractC1188ili abstractC1188ili) {
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = this.f32223LlIILI;
        if (lil != null) {
            return lil;
        }
        if (this.f18291i1i > 255) {
            abstractC1188ili.mo559IlL1ll1().m16190LilLL(this);
        }
        return abstractC1188ili.m903lIiI(abstractC1188ili.LiL1(this.f32113LIL), this.f18291i1i);
    }

    /* JADX INFO: renamed from: II丨丨1LL, reason: contains not printable characters */
    public static org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil m14666II1LL(AbstractC1188ili abstractC1188ili, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, int i, int i2, Consumer consumer) {
        C3742il c3742ilLlliI = abstractC1188ili.llliI();
        if (c3742ilLlliI.m14956ili() && abstractC1188ili.ILI1Ll(512, i)) {
            Il1iLLi.ILil iLilM14911I = c3742ilLlliI.m14911I();
            lil = m14667lilI1(abstractC1188ili, lil, iLilM14911I, i2);
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilIL1 = lil.IL1();
            if ((lilIL1.f18424ILlLl & 108086391056891904L) == 0 && lilIL1.I11L()) {
                if (consumer != null) {
                    consumer.accept(lilIL1);
                }
                return abstractC1188ili.m870ILl(abstractC1188ili.llliI().m14957lL(lilIL1, new Il1iLLi.ILil[]{iLilM14911I}), lil.mo14733L11(), lil.m14856iILilI());
            }
        }
        return lil;
    }

    @Override // p185lil.ILI, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: LLi丨l */
    public StringBuffer mo14032LLil(int i, StringBuffer stringBuffer) {
        int i2;
        super.mo14032LLil(i, stringBuffer);
        int i3 = 0;
        if ((this.f18149lILiL & 16384) != 0) {
            while (true) {
                i2 = this.f18291i1i;
                if (i3 >= i2 - 1) {
                    break;
                }
                Annotation[][] annotationArr = this.f18290Ill;
                if (annotationArr != null && annotationArr[i3] != null) {
                    stringBuffer.append(' ');
                    IL1Iii.m14515iI1iI(this.f18290Ill[i3], stringBuffer);
                    stringBuffer.append(' ');
                }
                stringBuffer.append("[]");
                i3++;
            }
            Annotation[][] annotationArr2 = this.f18290Ill;
            if (annotationArr2 != null && annotationArr2[i2 - 1] != null) {
                stringBuffer.append(' ');
                IL1Iii.m14515iI1iI(this.f18290Ill[this.f18291i1i - 1], stringBuffer);
                stringBuffer.append(' ');
            }
            stringBuffer.append("...");
            return stringBuffer;
        }
        while (i3 < this.f18291i1i) {
            Annotation[][] annotationArr3 = this.f18290Ill;
            if (annotationArr3 != null && annotationArr3[i3] != null) {
                stringBuffer.append(" ");
                IL1Iii.m14515iI1iI(this.f18290Ill[i3], stringBuffer);
                stringBuffer.append(" ");
            }
            stringBuffer.append("[]");
            i3++;
        }
        return stringBuffer;
    }

    @Override // p185lil.ILI, org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(L1IIlli.IL1Iii iL1Iii, C1187il c1187il) {
        int length;
        if (iL1Iii.mo562li1(this, c1187il)) {
            Annotation[][] annotationArr = this.f18254I1l;
            if (annotationArr != null) {
                Annotation[] annotationArr2 = annotationArr[0];
                if (annotationArr2 == null) {
                    length = 0;
                } else {
                    length = annotationArr2.length;
                }
                for (int i = 0; i < length; i++) {
                    annotationArr2[i].iI(iL1Iii, c1187il);
                }
            }
            Annotation[][] annotationArr3 = this.f18290Ill;
            if (annotationArr3 != null) {
                int length2 = annotationArr3.length;
                for (int i2 = 0; i2 < length2; i2++) {
                    Annotation[] annotationArr4 = this.f18290Ill[i2];
                    if (annotationArr4 != null) {
                        for (Annotation annotation : annotationArr4) {
                            annotation.iI(iL1Iii, c1187il);
                        }
                    }
                }
            }
        }
        iL1Iii.m1444IL1iLI(this, c1187il);
    }

    @Override // p185lil.ILI, org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: ii丨1 */
    public void mo14048ii1(L1IIlli.IL1Iii iL1Iii, IL il2) {
        int length;
        if (iL1Iii.m1431liIlil(this, il2)) {
            Annotation[][] annotationArr = this.f18254I1l;
            if (annotationArr != null) {
                Annotation[] annotationArr2 = annotationArr[0];
                if (annotationArr2 == null) {
                    length = 0;
                } else {
                    length = annotationArr2.length;
                }
                for (int i = 0; i < length; i++) {
                    annotationArr2[i].mo14048ii1(iL1Iii, il2);
                }
            }
            Annotation[][] annotationArr3 = this.f18290Ill;
            if (annotationArr3 != null) {
                int length2 = annotationArr3.length;
                for (int i2 = 0; i2 < length2; i2++) {
                    Annotation[] annotationArr4 = this.f18290Ill[i2];
                    if (annotationArr4 != null) {
                        for (Annotation annotation : annotationArr4) {
                            annotation.mo14048ii1(iL1Iii, il2);
                        }
                    }
                }
            }
        }
        iL1Iii.m1469li1Ii1i(this, il2);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil il(AbstractC1188ili abstractC1188ili, int i) {
        return m14666II1LL(abstractC1188ili, super.il(abstractC1188ili, i), this.f32219ilIlIiI, this.f18291i1i, new Consumer() { // from class: l丨丨il.丨il
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.f17955ill.f18293Lii = (Lil) obj;
            }
        });
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    public boolean lLi(TypeReference.AnnotationPosition annotationPosition) {
        int i = m14668llL1()[annotationPosition.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    if (super.lLi(annotationPosition)) {
                        return true;
                    }
                    org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = this.f32223LlIILI;
                    if ((lil == null || lil.I1()) && this.f18290Ill != null) {
                        int i2 = 0;
                        while (true) {
                            Annotation[][] annotationArr = this.f18290Ill;
                            if (i2 >= annotationArr.length) {
                                break;
                            }
                            if (TypeReference.m14633IlLLl(annotationArr[i2])) {
                                return true;
                            }
                            i2++;
                        }
                    }
                }
                return false;
            }
            return super.lLi(annotationPosition);
        }
        Annotation[][] annotationArr2 = this.f18290Ill;
        if (annotationArr2 != null && annotationArr2.length > 0) {
            return TypeReference.m14633IlLLl(annotationArr2[0]);
        }
        return super.lLi(annotationPosition);
    }

    public lLi1LL(char[] cArr, int i, Annotation[][] annotationArr, long j) {
        this(cArr, i, j);
        if (annotationArr != null) {
            this.f18149lILiL |= 1048576;
        }
        this.f18290Ill = annotationArr;
    }
}
