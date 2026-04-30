package p185lil;

import Il1iLLi.C1187il;
import Il1iLLi.I1L11L;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.Annotation;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.TypeConstants;
import p046LIIi.ILil;
import p18811.iILLL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class I11L extends iil1 {

    /* JADX INFO: renamed from: IL丨i, reason: contains not printable characters */
    public Annotation[] f17811ILi;

    /* JADX INFO: renamed from: li丨丨lIL丨, reason: contains not printable characters */
    public lLi1LL f17812lilIL;

    public void Li1iLi(Annotation annotation) {
        Annotation[] annotationArr = this.f17811ILi;
        int length = annotationArr.length;
        Annotation[] annotationArr2 = new Annotation[length + 1];
        this.f17811ILi = annotationArr2;
        System.arraycopy(annotationArr, 0, annotationArr2, 0, length);
        Annotation[] annotationArr3 = this.f17811ILi;
        annotationArr3[length] = annotation;
        this.f17812lilIL.f17944I1l = annotationArr3;
        annotation.I1LilL(length == 0 ? this : null);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.Annotation, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨IlL1ll1, reason: contains not printable characters */
    public Lil mo14022IlL1ll1(C1187il c1187il) {
        if (this.f18143Ill != null) {
            return this.f32223LlIILI;
        }
        this.f32221I1LI11 = iILLL1.f32995IL1Iii;
        AbstractC3741ILl abstractC3741ILl = (AbstractC3741ILl) this.f32223LlIILI;
        if (!abstractC3741ILl.Lil()) {
            abstractC3741ILl = (AbstractC3741ILl) abstractC3741ILl.llI();
        }
        Annotation annotation = this.f17811ILi[0];
        AbstractC3741ILl abstractC3741ILl2 = (AbstractC3741ILl) annotation.f32223LlIILI;
        if (!abstractC3741ILl2.LlLl111l() && m14522LlIl(abstractC3741ILl, c1187il)) {
            c1187il.mo559IlL1ll1().Lli(abstractC3741ILl, annotation);
        }
        Annotation.m14490iL11ll(annotation, c1187il, abstractC3741ILl, abstractC3741ILl2, true);
        AbstractC3741ILl abstractC3741ILlMo628LIll = abstractC3741ILl2.mo628LIll();
        this.f32223LlIILI = abstractC3741ILlMo628LIll;
        if (!abstractC3741ILlMo628LIll.Lil()) {
            return this.f32223LlIILI;
        }
        I1L11L[] i1l11lArrLiIi = abstractC3741ILlMo628LIll.liIi();
        iiIIi11 iiiii11 = mo14095Lii1ii()[0];
        for (I1L11L i1l11l : i1l11lArrLiIi) {
            if (ILil.I11li1(i1l11l.f360ILlLl, TypeConstants.f32536i1)) {
                iiiii11.f32072LIIiL = i1l11l;
                iiiii11.m14157LlLiLL(c1187il, i1l11l.f361II);
            }
        }
        this.f18143Ill = c1187il.llliI().llliI((AbstractC3741ILl) this.f32223LlIILI, IlILI());
        return this.f32223LlIILI;
    }

    public I11L(Annotation annotation, AbstractC3741ILl abstractC3741ILl, C1187il c1187il) {
        char[][] cArr = abstractC3741ILl.f32435l1;
        if (cArr.length == 1) {
            this.f18144i1i = new ILI(cArr[0], 0L);
        } else {
            this.f18144i1i = new LII(cArr, new long[cArr.length]);
        }
        this.f32219ilIlIiI = annotation.f32219ilIlIiI;
        this.f32218ILiL = annotation.f32218ILiL;
        this.f32223LlIILI = abstractC3741ILl;
        this.f32205LIL = annotation.f32205LIL;
        this.f17811ILi = new Annotation[0];
        lLi1LL lli1ll = new lLi1LL();
        this.f17812lilIL = lli1ll;
        this.f32076l1LIiIl = lli1ll;
        Li1iLi(annotation);
    }
}
