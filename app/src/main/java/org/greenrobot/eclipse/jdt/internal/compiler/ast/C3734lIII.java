package org.greenrobot.eclipse.jdt.internal.compiler.ast;

import Il1iLLi.AbstractC1188ili;
import Il1iLLi.C1187il;
import java.util.function.Consumer;
import kotlin.text.Typography;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.io.FilenameUtils;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.lIiI;
import p18811.iILLL1;

/* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.compiler.ast.lI丨II, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class C3734lIII extends lLi1LL {

    /* JADX INFO: renamed from: l丨Il丨iI, reason: contains not printable characters */
    public static final org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] f18279lIliI = new org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[0];

    /* JADX INFO: renamed from: l1LIiIl, reason: collision with root package name */
    public TypeReference[] f32343l1LIiIl;

    public C3734lIII(char[] cArr, TypeReference[] typeReferenceArr, int i, long j) {
        super(cArr, i, j);
        this.f18292I1IlL = this.f32218ILiL;
        this.f32343l1LIiIl = typeReferenceArr;
        for (TypeReference typeReference : typeReferenceArr) {
            if ((typeReference.f18149lILiL & 1048576) != 0) {
                this.f18149lILiL |= 1048576;
                return;
            }
        }
    }

    @Override // p185lil.ILI
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil I1i(C1187il c1187il, AbstractC3741ILl abstractC3741ILl) {
        return LlLl111l(c1187il, abstractC3741ILl, true, 0);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.lLi1LL, org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    public char[][] LIIIiI() {
        StringBuffer stringBuffer = new StringBuffer(5);
        stringBuffer.append(this.f32113LIL);
        stringBuffer.append(Typography.less);
        int length = this.f32343l1LIiIl.length;
        for (int i = 0; i < length; i++) {
            if (i > 0) {
                stringBuffer.append(AbstractJsonLexerKt.COMMA);
            }
            stringBuffer.append(p046LIIi.ILil.Lil(this.f32343l1LIiIl[i].LIIIiI(), FilenameUtils.EXTENSION_SEPARATOR));
        }
        stringBuffer.append(Typography.greater);
        int length2 = stringBuffer.length();
        char[] cArrM1954Ll1 = new char[length2];
        stringBuffer.getChars(0, length2, cArrM1954Ll1, 0);
        int i2 = this.f18291i1i;
        if (i2 > 0) {
            char[] cArr = new char[i2 * 2];
            for (int i3 = 0; i3 < i2; i3++) {
                int i4 = i3 * 2;
                cArr[i4] = AbstractJsonLexerKt.BEGIN_LIST;
                cArr[i4 + 1] = AbstractJsonLexerKt.END_LIST;
            }
            cArrM1954Ll1 = p046LIIi.ILil.m1954Ll1(cArrM1954Ll1, cArr);
        }
        return new char[][]{cArrM1954Ll1};
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    public boolean LLIIllII() {
        return true;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    /* JADX INFO: renamed from: 丨L1l */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil mo14194L1l(IL il2, int i) {
        return LlLl111l(il2, null, false, i);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    /* JADX INFO: renamed from: 丨丨1 */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil mo141581(C1187il c1187il, boolean z, int i) {
        return LlLl111l(c1187il, null, z, i);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.lLi1LL, p185lil.ILI, org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    /* JADX INFO: renamed from: 丨丨LllL */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil mo14049LllL(AbstractC1188ili abstractC1188ili) {
        return null;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.lLi1LL, p185lil.ILI, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: LLi丨l */
    public StringBuffer mo14032LLil(int i, StringBuffer stringBuffer) {
        int i2;
        Annotation[] annotationArr;
        Annotation[][] annotationArr2 = this.f18254I1l;
        int i3 = 0;
        if (annotationArr2 != null && (annotationArr = annotationArr2[0]) != null) {
            IL1Iii.m14515iI1iI(annotationArr, stringBuffer);
            stringBuffer.append(' ');
        }
        stringBuffer.append(this.f32113LIL);
        stringBuffer.append("<");
        int length = this.f32343l1LIiIl.length;
        if (length > 0) {
            int i4 = length - 1;
            for (int i5 = 0; i5 < i4; i5++) {
                this.f32343l1LIiIl[i5].LLL(0, stringBuffer);
                stringBuffer.append(", ");
            }
            this.f32343l1LIiIl[i4].LLL(0, stringBuffer);
        }
        stringBuffer.append(">");
        Annotation[][] annotationArrM14636IlILil = m14636IlILil();
        if ((this.f18149lILiL & 16384) == 0) {
            while (i3 < this.f18291i1i) {
                if (annotationArrM14636IlILil != null && annotationArrM14636IlILil[i3] != null) {
                    stringBuffer.append(" ");
                    IL1Iii.m14515iI1iI(annotationArrM14636IlILil[i3], stringBuffer);
                    stringBuffer.append(" ");
                }
                stringBuffer.append("[]");
                i3++;
            }
            return stringBuffer;
        }
        while (true) {
            i2 = this.f18291i1i;
            if (i3 >= i2 - 1) {
                break;
            }
            if (annotationArrM14636IlILil != null && annotationArrM14636IlILil[i3] != null) {
                stringBuffer.append(" ");
                IL1Iii.m14515iI1iI(annotationArrM14636IlILil[i3], stringBuffer);
                stringBuffer.append(" ");
            }
            stringBuffer.append("[]");
            i3++;
        }
        if (annotationArrM14636IlILil != null && annotationArrM14636IlILil[i2 - 1] != null) {
            stringBuffer.append(" ");
            IL1Iii.m14515iI1iI(annotationArrM14636IlILil[this.f18291i1i - 1], stringBuffer);
            stringBuffer.append(" ");
        }
        stringBuffer.append("...");
        return stringBuffer;
    }

    public final org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil LiiLI(AbstractC1188ili abstractC1188ili, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil) {
        int i = this.f18291i1i;
        if (i <= 0) {
            return lil;
        }
        if (i > 255) {
            abstractC1188ili.mo559IlL1ll1().m16190LilLL(this);
        }
        return abstractC1188ili.m903lIiI(lil, this.f18291i1i);
    }

    public final org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil LlLl111l(AbstractC1188ili abstractC1188ili, AbstractC3741ILl abstractC3741ILl, boolean z, int i) {
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil;
        this.f32221I1LI11 = iILLL1.f32995IL1Iii;
        int i2 = this.f18149lILiL;
        if ((i2 & 262144) != 0 && (lil = this.f32223LlIILI) != null) {
            if (lil.Lil()) {
                return this.f32223LlIILI;
            }
            int iMo605lIlii = this.f32223LlIILI.mo605lIlii();
            if (iMo605lIlii == 1 || iMo605lIlii == 2 || iMo605lIlii == 5) {
                return this.f32223LlIILI.llI();
            }
            return null;
        }
        this.f18149lILiL = i2 | 262144;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilIi = ii(abstractC1188ili, abstractC3741ILl, z);
        if (lilIi == null) {
            this.f32223LlIILI = LiiLI(abstractC1188ili, this.f32223LlIILI);
            m14642lIiILl1(abstractC1188ili, 0);
            return null;
        }
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilLiiLI = LiiLI(abstractC1188ili, lilIi);
        if (!this.f32223LlIILI.Lil() && this.f32223LlIILI.mo14733L11() == lilLiiLI.mo14733L11()) {
            m14642lIiILl1(abstractC1188ili, 0);
            return lilLiiLI;
        }
        this.f32223LlIILI = lilLiiLI;
        m14642lIiILl1(abstractC1188ili, i);
        int i3 = this.f18291i1i;
        if (i3 > 0) {
            this.f32223LlIILI = lLi1LL.m14666II1LL(abstractC1188ili, this.f32223LlIILI, this.f32219ilIlIiI, i3, new Consumer() { // from class: l丨丨il.LiL1
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    this.f17887ill.f18293Lii = (Lil) obj;
                }
            });
        }
        return this.f32223LlIILI;
    }

    public final org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil ii(AbstractC1188ili abstractC1188ili, AbstractC3741ILl abstractC3741ILl, boolean z) {
        AbstractC3741ILl abstractC3741ILlMo764lliiI1;
        AbstractC3741ILl abstractC3741ILl2;
        TypeReference typeReference;
        AbstractC3741ILl abstractC3741ILlMo764lliiI12;
        int i = 0;
        int i2 = 1;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = null;
        if (abstractC3741ILl == null) {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilLiL1 = abstractC1188ili.LiL1(this.f32113LIL);
            this.f32223LlIILI = lilLiL1;
            if (!lilLiL1.Lil()) {
                lILi1lLl(abstractC1188ili);
                int iMo605lIlii = this.f32223LlIILI.mo605lIlii();
                if (iMo605lIlii == 1 || iMo605lIlii == 2 || iMo605lIlii == 5) {
                    org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilLlI = this.f32223LlIILI.llI();
                    if (lilLlI instanceof AbstractC3741ILl) {
                        abstractC3741ILl2 = (AbstractC3741ILl) lilLlI;
                    }
                }
                boolean z2 = abstractC1188ili.f21687IL1Iii == 3;
                int length = this.f32343l1LIiIl.length;
                while (i < length) {
                    TypeReference typeReference2 = this.f32343l1LIiIl[i];
                    if (z2) {
                        typeReference2.Lli((IL) abstractC1188ili);
                    } else {
                        typeReference2.m14638LI1l((C1187il) abstractC1188ili, z);
                    }
                    i++;
                }
                return null;
            }
            abstractC3741ILl2 = (AbstractC3741ILl) this.f32223LlIILI;
            abstractC3741ILlMo764lliiI1 = abstractC3741ILl2.mo764lliiI1();
            if (abstractC3741ILlMo764lliiI1 != null && abstractC3741ILl2.m14772LI1l()) {
                abstractC3741ILlMo764lliiI1 = abstractC1188ili.llliI().m14943llL1ii(abstractC3741ILlMo764lliiI1);
            }
        } else {
            AbstractC3741ILl abstractC3741ILlM902lIIiIlL = abstractC1188ili.m902lIIiIlL(this.f32113LIL, abstractC3741ILl);
            this.f32223LlIILI = abstractC3741ILlM902lIIiIlL;
            if (!abstractC3741ILlM902lIIiIlL.Lil()) {
                abstractC1188ili.mo559IlL1ll1().m16245ILI(this, abstractC3741ILlM902lIIiIlL, abstractC3741ILl);
                return null;
            }
            if (m14522LlIl(abstractC3741ILlM902lIIiIlL, abstractC1188ili)) {
                abstractC1188ili.mo559IlL1ll1().Lli(abstractC3741ILlM902lIIiIlL, this);
            }
            AbstractC3741ILl abstractC3741ILlMo764lliiI13 = abstractC3741ILlM902lIIiIlL.mo764lliiI1();
            if (abstractC3741ILlMo764lliiI13 == null || !org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.lIlIl(abstractC3741ILlMo764lliiI13.mo569I1L11L(), abstractC3741ILl.mo569I1L11L())) {
                abstractC3741ILlMo764lliiI1 = abstractC3741ILl;
                abstractC3741ILl2 = abstractC3741ILlM902lIIiIlL;
            } else {
                abstractC3741ILl2 = abstractC3741ILlM902lIIiIlL;
                abstractC3741ILlMo764lliiI1 = abstractC3741ILlMo764lliiI13;
            }
        }
        boolean z3 = abstractC1188ili.f21687IL1Iii == 3;
        if (z3) {
            IL il2 = (IL) abstractC1188ili;
            typeReference = il2.f18403iILLL1;
            il2.f18403iILLL1 = null;
        } else {
            typeReference = null;
        }
        boolean z4 = (this.f18149lILiL & 524288) != 0;
        int length2 = this.f32343l1LIiIl.length;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr = new org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[length2];
        AbstractC3741ILl abstractC3741ILl3 = (AbstractC3741ILl) abstractC3741ILl2.m14868l1L();
        int i3 = 0;
        boolean z5 = false;
        while (i3 < length2) {
            TypeReference typeReference3 = this.f32343l1LIiIl[i3];
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilMo14204I11 = z3 ? typeReference3.mo14204I11((IL) abstractC1188ili, abstractC3741ILl3, i3) : typeReference3.ii1((C1187il) abstractC1188ili, abstractC3741ILl3, i3);
            this.f18149lILiL = (typeReference3.f18149lILiL & 1048576) | this.f18149lILiL;
            if (lilMo14204I11 == null) {
                z5 = true;
            } else {
                lilArr[i3] = lilMo14204I11;
            }
            i3++;
            i = 0;
            i2 = 1;
            lil = null;
        }
        if (z5) {
            return lil;
        }
        if (z3) {
            IL il3 = (IL) abstractC1188ili;
            il3.f18403iILLL1 = typeReference;
            if (il3.m14801LllL(abstractC3741ILl3, this)) {
                return lil;
            }
        }
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1[] llLI1ArrMo636iiLL = abstractC3741ILl3.mo636iiLL();
        if (llLI1ArrMo636iiLL == org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18365i1i) {
            if (abstractC1188ili.m872IiL().f19134il < 3211264) {
                i2 = i;
            }
            if ((abstractC3741ILl3.f18424ILlLl & 128) == 0 && i2 != 0) {
                this.f32223LlIILI = abstractC3741ILl2;
                abstractC1188ili.mo559IlL1ll1().LLi(i, this, abstractC3741ILl2, lilArr);
                return lil;
            }
            if (i2 == 0) {
                if (!this.f32223LlIILI.Lil()) {
                    return abstractC3741ILl2;
                }
                this.f32223LlIILI = abstractC3741ILl2;
                return abstractC3741ILl2;
            }
        } else if (length2 != llLI1ArrMo636iiLL.length) {
            if (!z4) {
                abstractC1188ili.mo559IlL1ll1().LLl(this, abstractC3741ILl2, lilArr);
                return lil;
            }
        } else if (!abstractC3741ILl2.mo14788llI11I() && (abstractC3741ILlMo764lliiI12 = abstractC3741ILl2.mo764lliiI1()) != null && abstractC3741ILlMo764lliiI12.m14851IL11L()) {
            abstractC1188ili.mo559IlL1ll1().m15911I1(this, abstractC1188ili.llliI().m14919LlIl(abstractC3741ILl3, abstractC3741ILlMo764lliiI12), lilArr);
            return lil;
        }
        lIiI liiiM14918LIll = abstractC1188ili.llliI().m14918LIll(abstractC3741ILl3, lilArr, abstractC3741ILlMo764lliiI1);
        if (z4) {
            liiiM14918LIll.f18586LlI1 = f18279lIliI;
        } else if (z) {
            liiiM14918LIll.m148961ILLL1(abstractC1188ili, this.f32343l1LIiIl);
        } else {
            abstractC1188ili.LlLI1(this);
        }
        if (m14522LlIl(liiiM14918LIll, abstractC1188ili)) {
            Li1iLi(liiiM14918LIll, abstractC1188ili);
        }
        l11(abstractC1188ili, this.f32343l1LIiIl);
        if (!this.f32223LlIILI.Lil()) {
            return liiiM14918LIll;
        }
        this.f32223LlIILI = liiiM14918LIll;
        return liiiM14918LIll;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    public TypeReference[][] l1ILIl() {
        return new TypeReference[][]{this.f32343l1LIiIl};
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    /* JADX INFO: renamed from: 丨iIli1 */
    public void mo14620iIli1(AbstractC1188ili abstractC1188ili) {
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = this.f32223LlIILI;
        if (lil != null && (lil.IL1() instanceof lIiI)) {
            lIiI liii = (lIiI) this.f32223LlIILI.IL1();
            if (liii.f18586LlI1 != null) {
                liii.m148961ILLL1(abstractC1188ili, this.f32343l1LIiIl);
            }
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.lLi1LL, p185lil.ILI, org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(L1IIlli.IL1Iii iL1Iii, C1187il c1187il) {
        int length;
        if (iL1Iii.LIIiL(this, c1187il)) {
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
            Annotation[][] annotationArrLLii1I = LLii1I(true);
            if (annotationArrLLii1I != null) {
                for (Annotation[] annotationArr3 : annotationArrLLii1I) {
                    if (annotationArr3 != null) {
                        for (Annotation annotation : annotationArr3) {
                            annotation.iI(iL1Iii, c1187il);
                        }
                    }
                }
            }
            int length2 = this.f32343l1LIiIl.length;
            for (int i2 = 0; i2 < length2; i2++) {
                this.f32343l1LIiIl[i2].iI(iL1Iii, c1187il);
            }
        }
        iL1Iii.m1358IliLL1i(this, c1187il);
    }

    @Override // p185lil.ILI, org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    /* JADX INFO: renamed from: iL1丨1ll */
    public TypeReference mo14047iL11ll(int i, Annotation[][] annotationArr, boolean z) {
        C3734lIII c3734lIII = new C3734lIII(this.f32113LIL, this.f32343l1LIiIl, l1L() + i, m14635IiL(i, annotationArr), (((long) this.f32219ilIlIiI) << 32) + ((long) this.f32218ILiL));
        c3734lIII.f18254I1l = this.f18254I1l;
        c3734lIII.f18149lILiL |= this.f18149lILiL & 1048576;
        if (!z) {
            c3734lIII.f32355l11IL = i;
        }
        return c3734lIII;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.lLi1LL, p185lil.ILI, org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: ii丨1 */
    public void mo14048ii1(L1IIlli.IL1Iii iL1Iii, IL il2) {
        int length;
        if (iL1Iii.LlIILI(this, il2)) {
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
            Annotation[][] annotationArrLLii1I = LLii1I(true);
            if (annotationArrLLii1I != null) {
                for (Annotation[] annotationArr3 : annotationArrLLii1I) {
                    for (Annotation annotation : annotationArr3) {
                        annotation.mo14048ii1(iL1Iii, il2);
                    }
                }
            }
            int length2 = this.f32343l1LIiIl.length;
            for (int i2 = 0; i2 < length2; i2++) {
                this.f32343l1LIiIl[i2].mo14048ii1(iL1Iii, il2);
            }
        }
        iL1Iii.m1449L(this, il2);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.lLi1LL, org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    public boolean lLi(TypeReference.AnnotationPosition annotationPosition) {
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil;
        if (super.lLi(annotationPosition)) {
            return true;
        }
        if (annotationPosition == TypeReference.AnnotationPosition.ANY && (((lil = this.f32223LlIILI) == null || lil.I1()) && this.f32343l1LIiIl != null)) {
            int i = 0;
            while (true) {
                TypeReference[] typeReferenceArr = this.f32343l1LIiIl;
                if (i >= typeReferenceArr.length) {
                    break;
                }
                if (typeReferenceArr[i].lLi(annotationPosition)) {
                    return true;
                }
                i++;
            }
        }
        return false;
    }

    public C3734lIII(char[] cArr, TypeReference[] typeReferenceArr, int i, Annotation[][] annotationArr, long j) {
        this(cArr, typeReferenceArr, i, j);
        mo14147LII1(annotationArr);
        if (annotationArr != null) {
            this.f18149lILiL |= 1048576;
        }
    }
}
