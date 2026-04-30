package org.greenrobot.eclipse.jdt.internal.compiler.ast;

import Il1iLLi.AbstractC1188ili;
import Il1iLLi.C1187il;
import Il1iLLi.LiL1;
import kotlin.text.Typography;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.io.FilenameUtils;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.lIiI;
import p185lil.LII;
import p185lil.iILLL1;

/* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.compiler.ast.L丨lLLL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class LlLLL extends iILLL1 {

    /* JADX INFO: renamed from: Ll11LL11, reason: collision with root package name */
    public AbstractC3741ILl[] f32313Ll11LL11;

    /* JADX INFO: renamed from: 丨Lii, reason: contains not printable characters */
    public TypeReference[][] f18245Lii;

    public LlLLL(char[][] cArr, TypeReference[][] typeReferenceArr, int i, long[] jArr) {
        super(cArr, i, jArr);
        this.f18245Lii = typeReferenceArr;
        for (TypeReference[] typeReferenceArr2 : typeReferenceArr) {
            if (typeReferenceArr2 != null) {
                for (TypeReference typeReference : typeReferenceArr2) {
                    if ((typeReference.f18149lILiL & 1048576) != 0) {
                        this.f18149lILiL |= 1048576;
                        return;
                    }
                }
            }
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    public boolean LLIIllII() {
        return true;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    /* JADX INFO: renamed from: 丨L1l */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil mo14194L1l(IL il2, int i) {
        return ii(il2, false, i);
    }

    @Override // p185lil.iILLL1, p185lil.LII, org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    /* JADX INFO: renamed from: 丨丨LllL */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil mo14049LllL(AbstractC1188ili abstractC1188ili) {
        return null;
    }

    /* JADX INFO: renamed from: II丨丨1LL, reason: contains not printable characters */
    public void m14618II1LL(AbstractC3741ILl abstractC3741ILl, AbstractC1188ili abstractC1188ili, int i) {
        int i2;
        AbstractC3741ILl abstractC3741ILl2;
        if (i > 0 && (abstractC3741ILl2 = this.f32313Ll11LL11[i - 1]) != null) {
            m14618II1LL(abstractC3741ILl2, abstractC1188ili, i2);
        }
        if (abstractC3741ILl.m14864ILI()) {
            lIiI liii = (lIiI) abstractC3741ILl;
            if (liii.ilii().mo636iiLL() != null) {
                liii.m148961ILLL1(abstractC1188ili, this.f18245Lii[i]);
            }
        }
    }

    @Override // p185lil.iILLL1, org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    public char[][] LIIIiI() {
        int length = this.f32033LIL.length;
        char[][] cArr = new char[length][];
        for (int i = 0; i < length; i++) {
            TypeReference[] typeReferenceArr = this.f18245Lii[i];
            if (typeReferenceArr == null) {
                cArr[i] = this.f32033LIL[i];
            } else {
                StringBuffer stringBuffer = new StringBuffer(5);
                stringBuffer.append(this.f32033LIL[i]);
                stringBuffer.append(Typography.less);
                int length2 = typeReferenceArr.length;
                for (int i2 = 0; i2 < length2; i2++) {
                    if (i2 > 0) {
                        stringBuffer.append(AbstractJsonLexerKt.COMMA);
                    }
                    stringBuffer.append(p046LIIi.ILil.Lil(typeReferenceArr[i2].LIIIiI(), FilenameUtils.EXTENSION_SEPARATOR));
                }
                stringBuffer.append(Typography.greater);
                int length3 = stringBuffer.length();
                char[] cArr2 = new char[length3];
                cArr[i] = cArr2;
                stringBuffer.getChars(0, length3, cArr2, 0);
            }
        }
        int i3 = this.f17900Ill;
        if (i3 <= 0) {
            return cArr;
        }
        char[] cArr3 = new char[i3 * 2];
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = i4 * 2;
            cArr3[i5] = AbstractJsonLexerKt.BEGIN_LIST;
            cArr3[i5 + 1] = AbstractJsonLexerKt.END_LIST;
        }
        int i6 = length - 1;
        cArr[i6] = p046LIIi.ILil.m1954Ll1(cArr[i6], cArr3);
        return cArr;
    }

    @Override // p185lil.iILLL1, p185lil.LII, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: LLi丨l */
    public StringBuffer mo14032LLil(int i, StringBuffer stringBuffer) {
        int i2;
        int i3;
        Annotation[] annotationArr;
        int length = this.f32033LIL.length;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            i2 = length - 1;
            if (i5 >= i2) {
                break;
            }
            Annotation[][] annotationArr2 = this.f18254I1l;
            if (annotationArr2 != null && (annotationArr = annotationArr2[i5]) != null) {
                IL1Iii.m14515iI1iI(annotationArr, stringBuffer);
                stringBuffer.append(' ');
            }
            stringBuffer.append(this.f32033LIL[i5]);
            TypeReference[] typeReferenceArr = this.f18245Lii[i5];
            if (typeReferenceArr != null) {
                stringBuffer.append(Typography.less);
                int length2 = typeReferenceArr.length;
                if (length2 > 0) {
                    int i6 = length2 - 1;
                    for (int i7 = 0; i7 < i6; i7++) {
                        typeReferenceArr[i7].LLL(0, stringBuffer);
                        stringBuffer.append(", ");
                    }
                    typeReferenceArr[i6].LLL(0, stringBuffer);
                }
                stringBuffer.append(Typography.greater);
            }
            stringBuffer.append(FilenameUtils.EXTENSION_SEPARATOR);
            i5++;
        }
        Annotation[][] annotationArr3 = this.f18254I1l;
        if (annotationArr3 != null && annotationArr3[i2] != null) {
            stringBuffer.append(" ");
            IL1Iii.m14515iI1iI(this.f18254I1l[i2], stringBuffer);
            stringBuffer.append(' ');
        }
        stringBuffer.append(this.f32033LIL[i2]);
        TypeReference[] typeReferenceArr2 = this.f18245Lii[i2];
        if (typeReferenceArr2 != null) {
            stringBuffer.append(Typography.less);
            int length3 = typeReferenceArr2.length;
            if (length3 > 0) {
                int i8 = length3 - 1;
                for (int i9 = 0; i9 < i8; i9++) {
                    typeReferenceArr2[i9].LLL(0, stringBuffer);
                    stringBuffer.append(", ");
                }
                typeReferenceArr2[i8].LLL(0, stringBuffer);
            }
            stringBuffer.append(Typography.greater);
        }
        Annotation[][] annotationArrM14636IlILil = m14636IlILil();
        if ((this.f18149lILiL & 16384) == 0) {
            while (i4 < this.f17900Ill) {
                if (annotationArrM14636IlILil != null && annotationArrM14636IlILil[i4] != null) {
                    stringBuffer.append(" ");
                    IL1Iii.m14515iI1iI(annotationArrM14636IlILil[i4], stringBuffer);
                    stringBuffer.append(" ");
                }
                stringBuffer.append("[]");
                i4++;
            }
            return stringBuffer;
        }
        while (true) {
            i3 = this.f17900Ill;
            if (i4 >= i3 - 1) {
                break;
            }
            if (annotationArrM14636IlILil != null && annotationArrM14636IlILil[i4] != null) {
                stringBuffer.append(" ");
                IL1Iii.m14515iI1iI(annotationArrM14636IlILil[i4], stringBuffer);
                stringBuffer.append(" ");
            }
            stringBuffer.append("[]");
            i4++;
        }
        if (annotationArrM14636IlILil != null && annotationArrM14636IlILil[i3 - 1] != null) {
            stringBuffer.append(" ");
            IL1Iii.m14515iI1iI(annotationArrM14636IlILil[this.f17900Ill - 1], stringBuffer);
            stringBuffer.append(" ");
        }
        stringBuffer.append("...");
        return stringBuffer;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference] */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v2, types: [org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil] */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r1v2, types: [org.greenrobot.eclipse.jdt.internal.compiler.lookup.丨il] */
    /* JADX WARN: Type inference failed for: r2v19, types: [org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[]] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil] */
    /* JADX WARN: Type inference failed for: r7v2 */
    public final org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil LiiLI(AbstractC1188ili abstractC1188ili, boolean z) {
        boolean z2;
        LiL1 liL1;
        Object obj;
        AbstractC3741ILl abstractC3741ILlLI1I1;
        ?? r15;
        LiL1 liL12;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilIi1;
        boolean z3 = abstractC1188ili.f21687IL1Iii == 3;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I i1iM888iIl1il = abstractC1188ili.m888iIl1il(this.f32033LIL);
        ?? r7 = 0;
        if (i1iM888iIl1il != null && !i1iM888iIl1il.Lil()) {
            this.f32223LlIILI = (AbstractC3741ILl) i1iM888iIl1il;
            lILi1lLl(abstractC1188ili);
            int length = this.f32033LIL.length;
            for (int i = 0; i < length; i++) {
                TypeReference[] typeReferenceArr = this.f18245Lii[i];
                if (typeReferenceArr != null) {
                    for (TypeReference typeReference : typeReferenceArr) {
                        if (z3) {
                            typeReference.Lli((IL) abstractC1188ili);
                        } else {
                            typeReference.m14638LI1l((C1187il) abstractC1188ili, z);
                        }
                    }
                }
            }
            return null;
        }
        LiL1 liL13 = i1iM888iIl1il == null ? null : (LiL1) i1iM888iIl1il;
        I1II(abstractC1188ili, liL13);
        int length2 = this.f32033LIL.length;
        this.f32313Ll11LL11 = new AbstractC3741ILl[length2];
        int length3 = liL13 == null ? 0 : liL13.f425ILlLl.length;
        AbstractC3741ILl abstractC3741ILlLlliI = null;
        boolean z4 = true;
        while (length3 < length2) {
            I1i(length3, abstractC1188ili, liL13);
            if (!this.f32223LlIILI.Lil()) {
                lILi1lLl(abstractC1188ili);
                while (length3 < length2) {
                    TypeReference[] typeReferenceArr2 = this.f18245Lii[length3];
                    if (typeReferenceArr2 != null) {
                        for (TypeReference typeReference2 : typeReferenceArr2) {
                            if (z3) {
                                typeReference2.Lli((IL) abstractC1188ili);
                            } else {
                                typeReference2.mo14022IlL1ll1((C1187il) abstractC1188ili);
                            }
                        }
                    }
                    length3++;
                }
                return r7;
            }
            AbstractC3741ILl abstractC3741ILlM14918LIll = (AbstractC3741ILl) this.f32223LlIILI;
            if (abstractC3741ILlLlliI == null) {
                abstractC3741ILlLlliI = abstractC3741ILlM14918LIll.mo764lliiI1();
                if (abstractC3741ILlLlliI != null && abstractC3741ILlM14918LIll.m14772LI1l()) {
                    abstractC3741ILlLlliI = abstractC1188ili.llliI().m14943llL1ii(abstractC3741ILlLlliI);
                }
            } else {
                Annotation[][] annotationArr = this.f18254I1l;
                if (annotationArr != null) {
                    LII.m14120lilI1(abstractC1188ili, abstractC3741ILlM14918LIll, annotationArr[length3 - 1]);
                }
                if (z4 && abstractC3741ILlM14918LIll.mo14788llI11I() && (abstractC3741ILlLlliI.m14864ILI() || abstractC3741ILlLlliI.mo646l())) {
                    abstractC1188ili.mo559IlL1ll1().lLl1I(this, abstractC3741ILlM14918LIll, abstractC3741ILlLlliI, length3);
                    abstractC3741ILlLlliI = abstractC3741ILlLlliI.llliI();
                    z4 = false;
                }
                AbstractC3741ILl abstractC3741ILlMo764lliiI1 = abstractC3741ILlM14918LIll.mo764lliiI1();
                if (abstractC3741ILlMo764lliiI1 != null && org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.lIlIl(abstractC3741ILlMo764lliiI1.mo569I1L11L(), abstractC3741ILlLlliI.mo569I1L11L())) {
                    abstractC3741ILlLlliI = abstractC3741ILlMo764lliiI1;
                }
            }
            TypeReference[] typeReferenceArr3 = this.f18245Lii[length3];
            if (typeReferenceArr3 != null) {
                if (z3) {
                    IL il2 = (IL) abstractC1188ili;
                    TypeReference typeReference3 = il2.f18403iILLL1;
                    il2.f18403iILLL1 = r7;
                    r15 = typeReference3;
                } else {
                    r15 = r7;
                }
                int length4 = typeReferenceArr3.length;
                boolean z5 = length4 == 0 && length3 == length2 + (-1) && (this.f18149lILiL & 524288) != 0;
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr = new org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[length4];
                ?? r18 = r7;
                AbstractC3741ILl abstractC3741ILl = (AbstractC3741ILl) abstractC3741ILlM14918LIll.m14868l1L();
                int i2 = 0;
                boolean z6 = false;
                while (i2 < length4) {
                    boolean z7 = z3;
                    TypeReference typeReference4 = typeReferenceArr3[i2];
                    if (z7) {
                        liL12 = liL13;
                        lilIi1 = typeReference4.mo14204I11((IL) abstractC1188ili, abstractC3741ILl, i2);
                    } else {
                        liL12 = liL13;
                        lilIi1 = typeReference4.ii1((C1187il) abstractC1188ili, abstractC3741ILl, i2);
                    }
                    if (lilIi1 == null) {
                        z6 = true;
                    } else {
                        lilArr[i2] = lilIi1;
                    }
                    i2++;
                    z3 = z7;
                    liL13 = liL12;
                    r18 = 0;
                }
                if (z6) {
                    return r18;
                }
                if (z3) {
                    IL il3 = (IL) abstractC1188ili;
                    il3.f18403iILLL1 = r15;
                    if (il3.m14801LllL(abstractC3741ILl, this)) {
                        return r18;
                    }
                }
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1[] llLI1ArrMo636iiLL = abstractC3741ILl.mo636iiLL();
                if (llLI1ArrMo636iiLL == org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18365i1i) {
                    if (abstractC1188ili.m872IiL().f19134il >= 3211264) {
                        abstractC1188ili.mo559IlL1ll1().LLi(length3, this, abstractC3741ILlM14918LIll, lilArr);
                        return r18;
                    }
                    if (abstractC3741ILlLlliI != null && abstractC3741ILlLlliI.iIlL1()) {
                        abstractC3741ILlM14918LIll = abstractC1188ili.llliI().m14918LIll(abstractC3741ILl, r18, abstractC3741ILlLlliI);
                    }
                    this.f32223LlIILI = abstractC3741ILlM14918LIll;
                    return abstractC3741ILlM14918LIll;
                }
                if (length4 != llLI1ArrMo636iiLL.length && !z5) {
                    abstractC1188ili.mo559IlL1ll1().Ll(this, abstractC3741ILlM14918LIll, lilArr, length3);
                    return null;
                }
                if (z4) {
                    if (abstractC3741ILlM14918LIll.m14772LI1l()) {
                        AbstractC3741ILl abstractC3741ILlMo764lliiI12 = abstractC3741ILlM14918LIll.mo764lliiI1();
                        if (abstractC3741ILlMo764lliiI12 != null && abstractC3741ILlMo764lliiI12.m14851IL11L()) {
                            abstractC1188ili.mo559IlL1ll1().m15911I1(this, abstractC1188ili.llliI().m14919LlIl(abstractC3741ILl, abstractC3741ILlMo764lliiI12), lilArr);
                            z4 = false;
                        }
                    } else if (abstractC3741ILlLlliI != null && abstractC3741ILlLlliI.m14851IL11L()) {
                        abstractC3741ILlLlliI = abstractC3741ILlLlliI.llliI();
                        this.f32313Ll11LL11[length3 - 1] = abstractC3741ILlLlliI;
                    }
                }
                lIiI liiiM14918LIll = abstractC1188ili.llliI().m14918LIll(abstractC3741ILl, lilArr, abstractC3741ILlLlliI);
                if (z5) {
                    liiiM14918LIll.f18586LlI1 = C3734lIII.f18279lIliI;
                } else if (z) {
                    liiiM14918LIll.m148961ILLL1(abstractC1188ili, typeReferenceArr3);
                } else {
                    abstractC1188ili.LlLI1(this);
                }
                abstractC3741ILlLlliI = liiiM14918LIll;
                z2 = z3;
                liL1 = liL13;
                obj = null;
            } else {
                z2 = z3;
                liL1 = liL13;
                AbstractC3741ILl abstractC3741ILl2 = (AbstractC3741ILl) abstractC3741ILlM14918LIll.m14868l1L();
                if (z2 && ((IL) abstractC1188ili).m14801LllL(abstractC3741ILl2, this)) {
                    return null;
                }
                if (abstractC3741ILl2.mo646l()) {
                    if (z4 && abstractC3741ILlLlliI != null && abstractC3741ILlLlliI.iIlL1() && abstractC3741ILl2.m14772LI1l()) {
                        obj = null;
                        abstractC1188ili.mo559IlL1ll1().llLil1l(this, abstractC1188ili.llliI().m14918LIll(abstractC3741ILl2, null, abstractC3741ILlLlliI), length3);
                        z4 = false;
                    } else {
                        obj = null;
                    }
                    abstractC3741ILlLI1I1 = abstractC1188ili.llliI().m14919LlIl(abstractC3741ILl2, abstractC3741ILlLlliI);
                } else {
                    obj = null;
                    abstractC3741ILlLI1I1 = abstractC1188ili.llliI().lI1I1(abstractC3741ILl2, abstractC3741ILlLlliI);
                }
                abstractC3741ILlLlliI = abstractC3741ILlLI1I1;
            }
            if (m14522LlIl(abstractC3741ILlLlliI, abstractC1188ili)) {
                L11LlL(abstractC3741ILlLlliI, abstractC1188ili, length3);
            }
            this.f32223LlIILI = abstractC3741ILlLlliI;
            this.f32313Ll11LL11[length3] = abstractC3741ILlLlliI;
            m14121llL1(abstractC1188ili.llliI(), this.f32223LlIILI);
            length3++;
            r7 = obj;
            z3 = z2;
            liL13 = liL1;
        }
        return this.f32223LlIILI;
    }

    /* JADX INFO: renamed from: iIi丨, reason: contains not printable characters */
    public final void m14619iIi(AbstractC1188ili abstractC1188ili) {
        int i = this.f17900Ill;
        if (i > 0) {
            if (i > 255) {
                abstractC1188ili.mo559IlL1ll1().m16190LilLL(this);
            }
            this.f32223LlIILI = abstractC1188ili.m903lIiI(this.f32223LlIILI, this.f17900Ill);
        }
    }

    public final org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil ii(AbstractC1188ili abstractC1188ili, boolean z, int i) {
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil;
        this.f32221I1LI11 = p18811.iILLL1.f32995IL1Iii;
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
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilLiiLI = LiiLI(abstractC1188ili, z);
        m14619iIi(abstractC1188ili);
        m14642lIiILl1(abstractC1188ili, i);
        int i3 = this.f17900Ill;
        if (i3 > 0) {
            this.f32223LlIILI = lLi1LL.m14666II1LL(abstractC1188ili, this.f32223LlIILI, this.f32219ilIlIiI, i3, null);
        }
        TypeReference[][] typeReferenceArr = this.f18245Lii;
        if (typeReferenceArr != null) {
            l11(abstractC1188ili, typeReferenceArr[typeReferenceArr.length - 1]);
        }
        return lilLiiLI == null ? lilLiiLI : this.f32223LlIILI;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    public TypeReference[][] l1ILIl() {
        return this.f18245Lii;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    /* JADX INFO: renamed from: 丨iIli1, reason: contains not printable characters */
    public void mo14620iIli1(AbstractC1188ili abstractC1188ili) {
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = this.f32223LlIILI;
        if (lil == null || !lil.Lil()) {
            return;
        }
        m14618II1LL((AbstractC3741ILl) this.f32223LlIILI.IL1(), abstractC1188ili, this.f18245Lii.length - 1);
    }

    @Override // p185lil.iILLL1, p185lil.LII, org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(L1IIlli.IL1Iii iL1Iii, C1187il c1187il) {
        int length;
        int length2;
        if (iL1Iii.I1LI11(this, c1187il)) {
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
            Annotation[][] annotationArrLLii1I = LLii1I(true);
            if (annotationArrLLii1I != null) {
                for (Annotation[] annotationArr3 : annotationArrLLii1I) {
                    if (annotationArr3 == null) {
                        length = 0;
                    } else {
                        length = annotationArr3.length;
                    }
                    for (int i3 = 0; i3 < length; i3++) {
                        annotationArr3[i3].iI(iL1Iii, c1187il);
                    }
                }
            }
            int length4 = this.f18245Lii.length;
            for (int i4 = 0; i4 < length4; i4++) {
                TypeReference[] typeReferenceArr = this.f18245Lii[i4];
                if (typeReferenceArr != null) {
                    int length5 = typeReferenceArr.length;
                    for (int i5 = 0; i5 < length5; i5++) {
                        this.f18245Lii[i4][i5].iI(iL1Iii, c1187il);
                    }
                }
            }
        }
        iL1Iii.Li(this, c1187il);
    }

    @Override // p185lil.LII, org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    /* JADX INFO: renamed from: iL1丨1ll */
    public TypeReference mo14047iL11ll(int i, Annotation[][] annotationArr, boolean z) {
        LlLLL llLLL = new LlLLL(this.f32033LIL, this.f18245Lii, l1L() + i, m14635IiL(i, annotationArr), this.f17878i1i);
        llLLL.f18254I1l = this.f18254I1l;
        llLLL.f18149lILiL |= this.f18149lILiL & 1048576;
        if (!z) {
            llLLL.f32062l11IL = i;
        }
        return llLLL;
    }

    @Override // p185lil.iILLL1, p185lil.LII, org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: ii丨1 */
    public void mo14048ii1(L1IIlli.IL1Iii iL1Iii, IL il2) {
        int length;
        int length2;
        if (iL1Iii.liliiL1(this, il2)) {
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
            Annotation[][] annotationArrLLii1I = LLii1I(true);
            if (annotationArrLLii1I != null) {
                for (Annotation[] annotationArr3 : annotationArrLLii1I) {
                    if (annotationArr3 == null) {
                        length = 0;
                    } else {
                        length = annotationArr3.length;
                    }
                    for (int i3 = 0; i3 < length; i3++) {
                        annotationArr3[i3].mo14048ii1(iL1Iii, il2);
                    }
                }
            }
            int length4 = this.f18245Lii.length;
            for (int i4 = 0; i4 < length4; i4++) {
                TypeReference[] typeReferenceArr = this.f18245Lii[i4];
                if (typeReferenceArr != null) {
                    int length5 = typeReferenceArr.length;
                    for (int i5 = 0; i5 < length5; i5++) {
                        this.f18245Lii[i4][i5].mo14048ii1(iL1Iii, il2);
                    }
                }
            }
        }
        iL1Iii.m1372LIIlL(this, il2);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    public boolean lLi(TypeReference.AnnotationPosition annotationPosition) {
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil;
        if (super.lLi(annotationPosition)) {
            return true;
        }
        if (annotationPosition == TypeReference.AnnotationPosition.ANY && (((lil = this.f32223LlIILI) == null || lil.I1()) && this.f18245Lii != null)) {
            int i = 0;
            while (true) {
                TypeReference[][] typeReferenceArr = this.f18245Lii;
                if (i >= typeReferenceArr.length) {
                    break;
                }
                TypeReference[] typeReferenceArr2 = typeReferenceArr[i];
                if (typeReferenceArr2 != null) {
                    for (TypeReference typeReference : typeReferenceArr2) {
                        if (typeReference.lLi(annotationPosition)) {
                            return true;
                        }
                    }
                }
                i++;
            }
        }
        return false;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    /* JADX INFO: renamed from: 丨丨1 */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil mo141581(C1187il c1187il, boolean z, int i) {
        return ii(c1187il, z, i);
    }

    public LlLLL(char[][] cArr, TypeReference[][] typeReferenceArr, int i, Annotation[][] annotationArr, long[] jArr) {
        this(cArr, typeReferenceArr, i, jArr);
        mo14147LII1(annotationArr);
        if (annotationArr != null) {
            this.f18149lILiL |= 1048576;
        }
    }
}
