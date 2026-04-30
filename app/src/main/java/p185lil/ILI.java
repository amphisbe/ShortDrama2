package p185lil;

import Il1iLLi.AbstractC1188ili;
import Il1iLLi.C1187il;
import Il1iLLi.ILLIi;
import Il1iLLi.LL;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.Annotation;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.lLi1LL;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.L11I;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.TypeConstants;

/* JADX INFO: renamed from: l丨丨il.丨ILI, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class ILI extends TypeReference {

    /* JADX INFO: renamed from: LIL, reason: collision with root package name */
    public char[] f32113LIL;

    public Lil I1i(C1187il c1187il, AbstractC3741ILl abstractC3741ILl) {
        boolean z;
        this.f32223LlIILI = c1187il.m902lIIiIlL(this.f32113LIL, abstractC3741ILl);
        m14642lIiILl1(c1187il, 0);
        Lil lilLlI = this.f32223LlIILI;
        if (lilLlI.Lil()) {
            z = false;
        } else {
            c1187il.mo559IlL1ll1().m16245ILI(this, lilLlI, abstractC3741ILl);
            lilLlI = ((AbstractC3741ILl) lilLlI).llI();
            if (lilLlI == null) {
                return null;
            }
            z = true;
        }
        if (m14522LlIl(lilLlI, c1187il)) {
            Li1iLi(lilLlI, c1187il);
        }
        Lil lilM14942lIlii = c1187il.llliI().m14942lIlii(lilLlI, false);
        if (lilM14942lIlii.m14851IL11L() && (this.f18149lILiL & 1073741824) == 0 && c1187il.m872IiL().m15575IL(536936448) != 256) {
            c1187il.mo559IlL1ll1().lILI(this, lilM14942lIlii);
        }
        if (z) {
            return lilM14942lIlii;
        }
        this.f32223LlIILI = lilM14942lIlii;
        return lilM14942lIlii;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    public char[] Ili() {
        return this.f32113LIL;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: LLi丨l */
    public StringBuffer mo14032LLil(int i, StringBuffer stringBuffer) {
        Annotation[] annotationArr;
        Annotation[][] annotationArr2 = this.f18254I1l;
        if (annotationArr2 != null && (annotationArr = annotationArr2[0]) != null) {
            IL1Iii.m14515iI1iI(annotationArr, stringBuffer);
            stringBuffer.append(' ');
        }
        stringBuffer.append(this.f32113LIL);
        return stringBuffer;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    /* JADX INFO: renamed from: Lii1i丨i, reason: contains not printable characters */
    public boolean mo14195Lii1ii() {
        char[] cArr = this.f32113LIL;
        return cArr == TypeConstants.f18464L11 || cArr == TypeConstants.f18479LlIl || cArr == TypeConstants.f18445IIiI || cArr == TypeConstants.f18532lliiI1 || cArr == TypeConstants.f32518LLL || cArr == TypeConstants.f18488iI1iI || cArr == TypeConstants.f18444I1L11L || cArr == TypeConstants.f18448ILLIi || cArr == TypeConstants.f18533li11 || cArr == TypeConstants.f32543iIilII1;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    public char[][] lILIlI() {
        return new char[][]{this.f32113LIL};
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    /* JADX INFO: renamed from: 丨丨LllL */
    public Lil mo14049LllL(AbstractC1188ili abstractC1188ili) {
        Lil lil = this.f32223LlIILI;
        if (lil != null) {
            return lil;
        }
        Lil lilLiL1 = abstractC1188ili.LiL1(this.f32113LIL);
        this.f32223LlIILI = lilLiL1;
        if (lilLiL1 instanceof LlLI1) {
            I1I i1i = ((LlLI1) lilLiL1).f18426IIL;
            if (i1i instanceof LL) {
                abstractC1188ili.m895ii1((AbstractC3741ILl) i1i, true);
            }
        } else if (lilLiL1 instanceof L11I) {
            L11I l11i = (L11I) lilLiL1;
            ILLIi iLLIiM924llI11I = abstractC1188ili.m924llI11I();
            if (iLLIiM924llI11I != null && !iLLIiM924llI11I.f21563I11L) {
                iLLIiM924llI11I.m895ii1(l11i, false);
            }
        }
        if (abstractC1188ili.f21687IL1Iii == 3 && this.f32223LlIILI.Lil() && ((IL) abstractC1188ili).m14801LllL(this.f32223LlIILI, this)) {
            return null;
        }
        return this.f32223LlIILI;
    }

    public ILI(char[] cArr, long j) {
        this.f32113LIL = cArr;
        this.f32219ilIlIiI = (int) (j >>> 32);
        this.f32218ILiL = (int) (j & 4294967295L);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(L1IIlli.IL1Iii iL1Iii, C1187il c1187il) {
        Annotation[][] annotationArr;
        int length;
        if (iL1Iii.iiilI(this, c1187il) && (annotationArr = this.f18254I1l) != null) {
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
        iL1Iii.lI1I1(this, c1187il);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    /* JADX INFO: renamed from: iL1丨1ll */
    public TypeReference mo14047iL11ll(int i, Annotation[][] annotationArr, boolean z) {
        lLi1LL lli1ll = new lLi1LL(this.f32113LIL, l1L() + i, m14635IiL(i, annotationArr), (((long) this.f32219ilIlIiI) << 32) + ((long) this.f32218ILiL));
        lli1ll.f18254I1l = this.f18254I1l;
        lli1ll.f18149lILiL |= this.f18149lILiL & 1048576;
        if (!z) {
            lli1ll.f32355l11IL = i;
        }
        return lli1ll;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: ii丨1 */
    public void mo14048ii1(L1IIlli.IL1Iii iL1Iii, IL il2) {
        Annotation[][] annotationArr;
        int length;
        if (iL1Iii.ll1i(this, il2) && (annotationArr = this.f18254I1l) != null) {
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
        iL1Iii.li(this, il2);
    }
}
