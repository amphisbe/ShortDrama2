package p042L1ll;

import freemarker.core.C3259i1l;
import freemarker.core.C3275iilIl;
import freemarker.core.C3305ll;
import freemarker.core.LL1L11;
import freemarker.core._TemplateModelException;
import freemarker.template.L111;
import freemarker.template.Lil;
import freemarker.template.TemplateModelException;
import java.lang.reflect.Array;
import java.lang.reflect.Member;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import li1.lL;

/* JADX INFO: renamed from: L1丨ll.I1L丨11L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class I1L11L {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final Member f1130ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final Class[] f1131;

    public final TemplateModelException I1I(int i, L111 l111, Class cls) {
        C3305ll c3305ll = new C3305ll(I.m1710lLi1LL(this.f1130ill), " couldn't be called: Can't convert the ", new C3259i1l(Integer.valueOf(i + 1)), " argument's value to the target Java type, ", lL.m13074iILLL1(cls), ". The type of the actual value was: ", new C3275iilIl(l111));
        if ((l111 instanceof LL1L11) && cls.isAssignableFrom(String.class)) {
            c3305ll.m9797IiL("A markup output value can be converted to markup string like value?markup_string. But consider if the Java method whose argument it will be can handle markup strings properly.");
        }
        return new _TemplateModelException(c3305ll);
    }

    public final Object[] ILL(List list, Class[] clsArr, boolean z, iILLL1 iilll1) throws TemplateModelException {
        Object objM1771LIll;
        if (list == null) {
            return null;
        }
        int length = clsArr.length;
        int size = list.size();
        Object[] objArr = new Object[length];
        Iterator it = list.iterator();
        int i = z ? length - 1 : length;
        int i2 = 0;
        int i3 = 0;
        while (i3 < i) {
            Class cls = clsArr[i3];
            L111 l111 = (L111) it.next();
            Object objM1771LIll2 = iilll1.m1771LIll(l111, cls);
            if (objM1771LIll2 == Lil.f15082IL) {
                throw I1I(i3, l111, cls);
            }
            if (objM1771LIll2 == null && cls.isPrimitive()) {
                throw m1691lLi1LL(i3, cls);
            }
            objArr[i3] = objM1771LIll2;
            i3++;
        }
        if (z) {
            Class cls2 = clsArr[length - 1];
            Class<?> componentType = cls2.getComponentType();
            if (!it.hasNext()) {
                objArr[i3] = Array.newInstance(componentType, 0);
                return objArr;
            }
            L111 l1112 = (L111) it.next();
            int i4 = size - i3;
            if (i4 == 1 && (objM1771LIll = iilll1.m1771LIll(l1112, cls2)) != Lil.f15082IL) {
                objArr[i3] = objM1771LIll;
                return objArr;
            }
            Object objNewInstance = Array.newInstance(componentType, i4);
            while (i2 < i4) {
                L111 l1113 = (L111) (i2 == 0 ? l1112 : it.next());
                Object objM1771LIll3 = iilll1.m1771LIll(l1113, componentType);
                if (objM1771LIll3 == Lil.f15082IL) {
                    throw I1I(i3 + i2, l1113, componentType);
                }
                if (objM1771LIll3 == null && componentType.isPrimitive()) {
                    throw m1691lLi1LL(i3 + i2, componentType);
                }
                Array.set(objNewInstance, i2, objM1771LIll3);
                i2++;
            }
            objArr[i3] = objNewInstance;
        }
        return objArr;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public Object[] m1689IiL(List list, iILLL1 iilll1) throws _TemplateModelException {
        List list2 = list == null ? Collections.EMPTY_LIST : list;
        boolean zM1705IiL = I.m1705IiL(this.f1130ill);
        int length = this.f1131.length;
        if (zM1705IiL) {
            int i = length - 1;
            if (i > list2.size()) {
                throw new _TemplateModelException(I.m1710lLi1LL(this.f1130ill), " takes at least ", Integer.valueOf(i), i == 1 ? " argument" : " arguments", ", but ", Integer.valueOf(list2.size()), " was given.");
            }
        } else if (length != list2.size()) {
            throw new _TemplateModelException(I.m1710lLi1LL(this.f1130ill), " takes ", Integer.valueOf(length), length == 1 ? " argument" : " arguments", ", but ", Integer.valueOf(list2.size()), " was given.");
        }
        return ILL(list2, this.f1131, zM1705IiL, iilll1);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public Member m1690iILLL1() {
        return this.f1130ill;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final TemplateModelException m1691lLi1LL(int i, Class cls) {
        return new _TemplateModelException(I.m1710lLi1LL(this.f1130ill), " couldn't be called: The value of the ", new C3259i1l(Integer.valueOf(i + 1)), " argument was null, but the target Java parameter type (", lL.m13074iILLL1(cls), ") is primitive and so can't store null.");
    }

    public I1L11L(Member member, Class[] clsArr) {
        this.f1130ill = member;
        this.f1131 = clsArr;
    }
}
