package LlIII;

import Il1iLLi.I1L11L;
import Il1iLLi.LIll;
import java.util.Arrays;
import java.util.Comparator;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;

/* JADX INFO: renamed from: LlIII.丨丨LLlI1, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class AbstractC1294LLlI1 {

    /* JADX INFO: renamed from: LlIII.丨丨LLlI1$IL1Iii */
    public class IL1Iii implements Comparator {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public int compare(LIll lIll, LIll lIll2) {
            return lIll.f18431LlI1 - lIll2.f18431LlI1;
        }
    }

    public static AbstractC3741ILl[] Ilil(AbstractC3741ILl[] abstractC3741ILlArr) {
        int length = abstractC3741ILlArr.length;
        AbstractC3741ILl[] abstractC3741ILlArr2 = new AbstractC3741ILl[length];
        AbstractC3741ILl[] abstractC3741ILlArr3 = new AbstractC3741ILl[length];
        System.arraycopy(abstractC3741ILlArr, 0, abstractC3741ILlArr2, 0, length);
        int iILil = 0;
        for (int i = 0; i < length; i++) {
            iILil = ILil(abstractC3741ILlArr2, i, abstractC3741ILlArr3, iILil);
        }
        return abstractC3741ILlArr3;
    }

    public static void I1I(LIll[] lIllArr) {
        Arrays.sort(lIllArr, new IL1Iii());
    }

    public static I1L11L[] IL1Iii(I1L11L[] i1l11lArr, int i) {
        if (i != 0) {
            if (i <= 0 || i1l11lArr[0].m510li11()) {
                I1L11L[] i1l11lArr2 = new I1L11L[i];
                int i2 = 0;
                for (int i3 = 0; i3 < i; i3++) {
                    if (!i1l11lArr[i3].m510li11()) {
                        i1l11lArr2[i2] = i1l11lArr[i3];
                        i2++;
                    }
                }
                for (int i4 = 0; i4 < i; i4++) {
                    if (i1l11lArr[i4].m510li11()) {
                        i1l11lArr2[i2] = i1l11lArr[i4];
                        i2++;
                    }
                }
                return i1l11lArr2;
            }
        }
        return i1l11lArr;
    }

    public static int ILil(AbstractC3741ILl[] abstractC3741ILlArr, int i, AbstractC3741ILl[] abstractC3741ILlArr2, int i2) {
        AbstractC3741ILl abstractC3741ILl = abstractC3741ILlArr[i];
        if (abstractC3741ILl == null) {
            return i2;
        }
        int iM2532IL = m2532IL(abstractC3741ILl.mo581i1lL1l(), abstractC3741ILlArr, abstractC3741ILlArr2, i2);
        for (AbstractC3741ILl abstractC3741ILl2 : abstractC3741ILlArr[i].mo589L()) {
            iM2532IL = m2532IL(abstractC3741ILl2, abstractC3741ILlArr, abstractC3741ILlArr2, iM2532IL);
        }
        int i3 = iM2532IL + 1;
        abstractC3741ILlArr2[iM2532IL] = abstractC3741ILlArr[i];
        abstractC3741ILlArr[i] = null;
        return i3;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static int m2532IL(AbstractC3741ILl abstractC3741ILl, AbstractC3741ILl[] abstractC3741ILlArr, AbstractC3741ILl[] abstractC3741ILlArr2, int i) {
        if (abstractC3741ILl.f18423lilIL != 1) {
            int i2 = 0;
            while (i2 < abstractC3741ILlArr.length && !org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(abstractC3741ILlArr[i2], abstractC3741ILl)) {
                i2++;
            }
            if (i2 < abstractC3741ILlArr.length) {
                return ILil(abstractC3741ILlArr, i2, abstractC3741ILlArr2, i);
            }
        }
        return i;
    }
}
