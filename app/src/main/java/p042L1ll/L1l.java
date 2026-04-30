package p042L1ll;

import freemarker.template.L111;
import freemarker.template.Lil;
import freemarker.template.TemplateModelException;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: L1丨ll.L丨1l, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class L1l extends LIll {
    @Override // p042L1ll.LIll
    public void ILil(Class[] clsArr, int[] iArr) {
    }

    @Override // p042L1ll.LIll
    public LL1IL Ilil(List list, iILLL1 iilll1) throws TemplateModelException {
        if (list == null) {
            list = Collections.EMPTY_LIST;
        }
        int size = list.size();
        Class[][] clsArrM1724L11I = m1724L11I();
        if (clsArrM1724L11I.length <= size) {
            return I11li1.f1126IL;
        }
        Class[] clsArr = clsArrM1724L11I[size];
        if (clsArr == null) {
            return I11li1.f1126IL;
        }
        Object[] objArr = new Object[size];
        int[] iArrM1723IiL = m1723IiL(size);
        if (iArrM1723IiL == LIll.f1153lLi1LL) {
            iArrM1723IiL = null;
        }
        Iterator it = list.iterator();
        for (int i = 0; i < size; i++) {
            Object objM1776ill = iilll1.m1776ill((L111) it.next(), clsArr[i], iArrM1723IiL != null ? iArrM1723IiL[i] : 0);
            if (objM1776ill == Lil.f15082IL) {
                return I11li1.m1687lLi1LL(i + 1);
            }
            objArr[i] = objM1776ill;
        }
        AbstractC1241lIII abstractC1241lIIIM1726lLi1LL = m1726lLi1LL(objArr, false);
        if (!(abstractC1241lIIIM1726lLi1LL instanceof ILL)) {
            return I11li1.ILil((iIlLiL) abstractC1241lIIIM1726lLi1LL, objArr);
        }
        ILL ill = (ILL) abstractC1241lIIIM1726lLi1LL;
        if (!this.f22265Ilil) {
            iILLL1.m1763il(ill.ILil(), objArr);
        } else if (iArrM1723IiL != null) {
            I1I(objArr, ill.ILil(), iArrM1723IiL);
        }
        return new L111(ill, objArr);
    }

    public L1l(boolean z) {
        super(z);
    }

    @Override // p042L1ll.LIll
    public Class[] ILL(ILL ill) {
        return ill.ILil();
    }
}
