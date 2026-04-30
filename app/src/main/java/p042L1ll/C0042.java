package p042L1ll;

import freemarker.core.BugException;
import freemarker.template.L111;
import freemarker.template.Lil;
import freemarker.template.TemplateModelException;
import java.lang.reflect.Array;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: L1丨ll.丨丨丨丨, reason: contains not printable characters */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class C0042 extends LIll {
    @Override // p042L1ll.LIll
    public void ILil(Class[] clsArr, int[] iArr) {
        Class[] clsArr2;
        int length = clsArr.length;
        Class[][] clsArrM1724L11I = m1724L11I();
        int i = length - 1;
        int i2 = i;
        while (true) {
            if (i2 < 0) {
                break;
            }
            Class[] clsArr3 = clsArrM1724L11I[i2];
            if (clsArr3 != null) {
                m1801lIiI(length, clsArr3, m1723IiL(i2));
                break;
            }
            i2--;
        }
        int i3 = length + 1;
        if (i3 < clsArrM1724L11I.length && (clsArr2 = clsArrM1724L11I[i3]) != null) {
            m1801lIiI(length, clsArr2, m1723IiL(i3));
        }
        while (i3 < clsArrM1724L11I.length) {
            m1801lIiI(i3, clsArr, iArr);
            i3++;
        }
        if (length > 0) {
            m1801lIiI(i, clsArr, iArr);
        }
    }

    @Override // p042L1ll.LIll
    public LL1IL Ilil(List list, iILLL1 iilll1) throws TemplateModelException {
        List list2 = list == null ? Collections.EMPTY_LIST : list;
        int size = list2.size();
        Class[][] clsArrM1724L11I = m1724L11I();
        Object[] objArr = new Object[size];
        int iMin = Math.min(size + 1, clsArrM1724L11I.length - 1);
        int[] iArrM1723IiL = null;
        loop0: while (iMin >= 0) {
            Class[] clsArr = clsArrM1724L11I[iMin];
            if (clsArr != null) {
                iArrM1723IiL = m1723IiL(iMin);
                if (iArrM1723IiL == LIll.f1153lLi1LL) {
                    iArrM1723IiL = null;
                }
                Iterator it = list2.iterator();
                int i = 0;
                while (i < size) {
                    int i2 = i < iMin ? i : iMin - 1;
                    Object objM1776ill = iilll1.m1776ill((L111) it.next(), clsArr[i2], iArrM1723IiL != null ? iArrM1723IiL[i2] : 0);
                    if (objM1776ill == Lil.f15082IL) {
                        break;
                    }
                    objArr[i] = objM1776ill;
                    i++;
                }
                break loop0;
            }
            if (iMin == 0) {
                return I11li1.f1126IL;
            }
            iMin--;
        }
        AbstractC1241lIII abstractC1241lIIIM1726lLi1LL = m1726lLi1LL(objArr, true);
        if (!(abstractC1241lIIIM1726lLi1LL instanceof ILL)) {
            return I11li1.ILil((iIlLiL) abstractC1241lIIIM1726lLi1LL, objArr);
        }
        ILL ill = (ILL) abstractC1241lIIIM1726lLi1LL;
        Object objM1800Ll1 = m1800Ll1(objArr, list2, ill, iilll1);
        if (!(objM1800Ll1 instanceof Object[])) {
            return I11li1.m1687lLi1LL(((Integer) objM1800Ll1).intValue());
        }
        Object[] objArr2 = (Object[]) objM1800Ll1;
        if (!this.f22265Ilil) {
            iILLL1.m1763il(ill.ILil(), objArr2);
        } else if (iArrM1723IiL != null) {
            I1I(objArr2, ill.ILil(), iArrM1723IiL);
        }
        return new L111(ill, objArr2);
    }

    public C0042(boolean z) {
        super(z);
    }

    @Override // p042L1ll.LIll
    public Class[] ILL(ILL ill) {
        Class[] clsArr = (Class[]) ill.ILil().clone();
        int length = clsArr.length - 1;
        Class<?> componentType = clsArr[length].getComponentType();
        if (componentType != null) {
            clsArr[length] = componentType;
            return clsArr;
        }
        throw new BugException("Only varargs methods should be handled here");
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final Object m1800Ll1(Object[] objArr, List list, ILL ill, iILLL1 iilll1) {
        Class[] clsArrILil = ill.ILil();
        int length = clsArrILil.length;
        int i = length - 1;
        Class<?> componentType = clsArrILil[i].getComponentType();
        int length2 = objArr.length;
        if (objArr.length != length) {
            Object[] objArr2 = new Object[length];
            System.arraycopy(objArr, 0, objArr2, 0, i);
            Object objNewInstance = Array.newInstance(componentType, length2 - i);
            for (int i2 = i; i2 < length2; i2++) {
                Object objM1771LIll = iilll1.m1771LIll((L111) list.get(i2), componentType);
                if (objM1771LIll == Lil.f15082IL) {
                    return Integer.valueOf(i2 + 1);
                }
                Array.set(objNewInstance, i2 - i, objM1771LIll);
            }
            objArr2[i] = objNewInstance;
            return objArr2;
        }
        Object objM1771LIll2 = iilll1.m1771LIll((L111) list.get(i), componentType);
        if (objM1771LIll2 == Lil.f15082IL) {
            return Integer.valueOf(length);
        }
        Object objNewInstance2 = Array.newInstance(componentType, 1);
        Array.set(objNewInstance2, 0, objM1771LIll2);
        objArr[i] = objNewInstance2;
        return objArr;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final void m1801lIiI(int i, Class[] clsArr, int[] iArr) {
        Class[] clsArr2 = m1724L11I()[i];
        if (clsArr2 != null) {
            int length = clsArr2.length;
            int length2 = clsArr.length;
            int iMin = Math.min(length2, length);
            for (int i2 = 0; i2 < iMin; i2++) {
                clsArr2[i2] = m1722IL(clsArr2[i2], clsArr[i2]);
            }
            if (length > length2) {
                Class cls = clsArr[length2 - 1];
                while (length2 < length) {
                    clsArr2[length2] = m1722IL(clsArr2[length2], cls);
                    length2++;
                }
            }
            if (this.f22265Ilil) {
                m1727il(i, iArr);
            }
        }
    }
}
