package org.greenrobot.eclipse.jdt.internal.compiler.lookup;

import Il1iLLi.I1L11L;
import Il1iLLi.LlLLL;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.Annotation;
import p185lil.C1110;
import p185lil.I1IILIIL;
import p185lil.iIlLiL;
import p185lil.lI1I1;
import p185lil.lLi1LL;

/* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.compiler.lookup.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class iILLL1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public I1L11L f32580I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public char[] f32581IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public Object f32582ILil;

    /* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.compiler.lookup.iI丨LLL1$IL1Iii */
    public static class IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public char[] f32583I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public AbstractC3741ILl f32584IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public C3742il f32585ILil;

        public char[] IL1Iii() {
            return this.f32583I1I;
        }

        public LlLLL ILil() {
            if (this.f32584IL1Iii.mo837iLI()) {
                this.f32584IL1Iii = (AbstractC3741ILl) BinaryTypeBinding.m14714iIlI(this.f32584IL1Iii, this.f32585ILil, false);
            }
            return this.f32584IL1Iii.LLlIiil(this.f32583I1I, false);
        }

        public IL1Iii(AbstractC3741ILl abstractC3741ILl, C3742il c3742il, char[] cArr) {
            this.f32584IL1Iii = abstractC3741ILl;
            this.f32585ILil = c3742il;
            this.f32583I1I = cArr;
        }
    }

    public iILLL1(char[] cArr, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL ill, I1L11L i1l11l) {
        this(cArr, m14893IL(ill), i1l11l);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static Object m14893IL(org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL ill) {
        I1I i1i;
        if (ill == null) {
            return null;
        }
        p18811.iILLL1 iilll1 = ill.f32221I1LI11;
        if (iilll1 != null && iilll1 != p18811.iILLL1.f32995IL1Iii) {
            return iilll1;
        }
        if (ill instanceof Annotation) {
            return ((Annotation) ill).I1i1LL1();
        }
        if (ill instanceof lLi1LL) {
            org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL[] illArr = ((lLi1LL) ill).f17944I1l;
            int length = illArr == null ? 0 : illArr.length;
            Object[] objArr = new Object[length];
            for (int i = 0; i < length; i++) {
                objArr[i] = m14893IL(illArr[i]);
            }
            return objArr;
        }
        if (ill instanceof iIlLiL) {
            return ((iIlLiL) ill).f17899iI1II;
        }
        if (ill instanceof lI1I1) {
            LlLLL llLLLMo14044LilI = ill instanceof C1110 ? ((C1110) ill).mo14044LilI() : ((ill instanceof I1IILIIL) && (i1i = ((I1IILIIL) ill).f17825I1l) != null && i1i.mo507llL1ii() == 1) ? (LlLLL) i1i : null;
            if (llLLLMo14044LilI != null && (llLLLMo14044LilI.f472lilIL & 16384) > 0) {
                return llLLLMo14044LilI;
            }
        }
        return null;
    }

    public iILLL1(char[] cArr, Object obj, I1L11L i1l11l) {
        this.f32581IL1Iii = cArr;
        this.f32582ILil = obj;
        this.f32580I1I = i1l11l;
    }

    public Object I1I() {
        Object obj = this.f32582ILil;
        if (obj instanceof IL1Iii) {
            this.f32582ILil = ((IL1Iii) obj).ILil();
        } else if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            for (int i = 0; i < objArr.length; i++) {
                Object obj2 = objArr[i];
                if (obj2 instanceof IL1Iii) {
                    objArr[i] = ((IL1Iii) obj2).ILil();
                }
            }
        }
        return this.f32582ILil;
    }

    public I1L11L IL1Iii() {
        return this.f32580I1I;
    }

    public char[] ILil() {
        return this.f32581IL1Iii;
    }

    public void Ilil(I1L11L i1l11l) {
        this.f32580I1I = i1l11l;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m14894lLi1LL(Object obj) {
        this.f32582ILil = obj;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer(5);
        stringBuffer.append(this.f32581IL1Iii);
        stringBuffer.append(" = ");
        stringBuffer.append(this.f32582ILil);
        return stringBuffer.toString();
    }
}
