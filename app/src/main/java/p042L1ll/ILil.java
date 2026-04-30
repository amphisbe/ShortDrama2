package p042L1ll;

import freemarker.core.BugException;
import freemarker.template.L111;
import java.math.BigDecimal;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import li1.lL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class ILil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Class[] f22255IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final boolean f22256ILil;

    public static class IL1Iii {
    }

    /* JADX INFO: renamed from: L1丨ll.ILil$ILil, reason: collision with other inner class name */
    public static final class C0037ILil extends ILL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final LlIl f22257IL1Iii;

        @Override // p042L1ll.ILL
        public String IL1Iii() {
            return this.f22257IL1Iii.IL1Iii();
        }

        @Override // p042L1ll.ILL
        public Class[] ILil() {
            return this.f22257IL1Iii.ILil();
        }

        @Override // p042L1ll.ILL
        public boolean Ilil() {
            return this.f22257IL1Iii.Ilil();
        }

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public final void m1702IiL(iILLL1 iilll1, Object[] objArr) {
            Class[] clsArrILil = this.f22257IL1Iii.ILil();
            int length = clsArrILil.length;
            for (int i = 0; i < length; i++) {
                Class cls = clsArrILil[i];
                Object obj = objArr[i];
                if (obj != null) {
                    if (cls.isArray() && (obj instanceof List)) {
                        objArr[i] = iilll1.m1784LLlI1((List) obj, cls, null);
                    }
                    if (obj.getClass().isArray() && cls.isAssignableFrom(List.class)) {
                        objArr[i] = iilll1.m1775iILLL1(obj);
                    }
                    if (obj instanceof Ll1) {
                        if (cls == Character.class || cls == Character.TYPE || (!cls.isAssignableFrom(String.class) && cls.isAssignableFrom(Character.class))) {
                            objArr[i] = Character.valueOf(((Ll1) obj).IL1Iii());
                        } else {
                            objArr[i] = ((Ll1) obj).ILil();
                        }
                    }
                }
            }
        }

        @Override // p042L1ll.ILL
        /* JADX INFO: renamed from: iI丨LLL1 */
        public boolean mo1696iILLL1() {
            return this.f22257IL1Iii.mo1696iILLL1();
        }

        @Override // p042L1ll.ILL
        /* JADX INFO: renamed from: l丨Li1LL */
        public boolean mo1697lLi1LL() {
            return this.f22257IL1Iii.mo1697lLi1LL();
        }

        public C0037ILil(LlIl llIl2) {
            this.f22257IL1Iii = llIl2;
        }

        @Override // p042L1ll.ILL
        public Object I1I(iILLL1 iilll1, Object[] objArr) {
            m1702IiL(iilll1, objArr);
            return this.f22257IL1Iii.I1I(iilll1, objArr);
        }

        @Override // p042L1ll.ILL
        /* JADX INFO: renamed from: I丨L */
        public L111 mo1695IL(iILLL1 iilll1, Object obj, Object[] objArr) {
            m1702IiL(iilll1, objArr);
            return this.f22257IL1Iii.mo1695IL(iilll1, obj, objArr);
        }
    }

    public int hashCode() {
        int i = 0;
        int iHashCode = 0;
        while (true) {
            Class[] clsArr = this.f22255IL1Iii;
            if (i >= clsArr.length) {
                return iHashCode;
            }
            iHashCode ^= clsArr[i].hashCode();
            i++;
        }
    }

    public static Class Ilil(Class[] clsArr, int i, int i2, boolean z) {
        int i3;
        return (!z || i2 < (i3 = i + (-1))) ? clsArr[i2] : clsArr[i3].getComponentType();
    }

    public LinkedList I1I(List list, boolean z) {
        LinkedList linkedList = new LinkedList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            LlIl llIl2 = (LlIl) it.next();
            int iM1701lLi1LL = m1701lLi1LL(llIl2, z);
            if (iM1701lLi1LL != 2) {
                if (iM1701lLi1LL == 0) {
                    linkedList.add(llIl2);
                } else {
                    if (iM1701lLi1LL != 1) {
                        throw new BugException();
                    }
                    linkedList.add(new C0037ILil(llIl2));
                }
            }
        }
        return linkedList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00c9, code lost:
    
        if (java.util.Collection.class.isAssignableFrom(r1) != false) goto L51;
     */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0118  */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v7, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int IL1Iii(java.lang.Class[] r25, java.lang.Class[] r26, boolean r27) {
        /*
            Method dump skipped, instruction units count: 499
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p042L1ll.ILil.IL1Iii(java.lang.Class[], java.lang.Class[], boolean):int");
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ILil)) {
            return false;
        }
        ILil iLil = (ILil) obj;
        if (iLil.f22255IL1Iii.length != this.f22255IL1Iii.length) {
            return false;
        }
        int i = 0;
        while (true) {
            Class[] clsArr = this.f22255IL1Iii;
            if (i >= clsArr.length) {
                return true;
            }
            if (iLil.f22255IL1Iii[i] != clsArr[i]) {
                return false;
            }
            i++;
        }
    }

    public ILil(Object[] objArr, boolean z) {
        Class<?> cls;
        int length = objArr.length;
        Class[] clsArr = new Class[length];
        for (int i = 0; i < length; i++) {
            Object obj = objArr[i];
            if (obj == null) {
                if (z) {
                    cls = IL1Iii.class;
                } else {
                    cls = Object.class;
                }
            } else {
                cls = obj.getClass();
            }
            clsArr[i] = cls;
        }
        this.f22255IL1Iii = clsArr;
        this.f22256ILil = z;
    }

    public final int ILil(Class cls, Class cls2) {
        Class clsM13069ILl;
        Class<?> clsM13069ILl2;
        if (cls.isPrimitive()) {
            clsM13069ILl = lL.m13069ILl(cls);
        } else {
            clsM13069ILl = cls;
        }
        if (cls2.isPrimitive()) {
            clsM13069ILl2 = lL.m13069ILl(cls2);
        } else {
            clsM13069ILl2 = cls2;
        }
        if (clsM13069ILl == clsM13069ILl2) {
            if (clsM13069ILl != cls) {
                if (clsM13069ILl2 != cls2) {
                    return 0;
                }
                return 1;
            }
            if (clsM13069ILl2 == cls2) {
                return 0;
            }
            return -1;
        }
        if (clsM13069ILl2.isAssignableFrom(clsM13069ILl)) {
            return 2;
        }
        if (clsM13069ILl.isAssignableFrom(clsM13069ILl2)) {
            return -2;
        }
        if (clsM13069ILl == Character.class && clsM13069ILl2.isAssignableFrom(String.class)) {
            return 2;
        }
        if (clsM13069ILl2 != Character.class || !clsM13069ILl.isAssignableFrom(String.class)) {
            return 0;
        }
        return -2;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public AbstractC1241lIII m1699IL(List list, boolean z) {
        LinkedList<ILL> linkedListI1I = I1I(list, z);
        if (linkedListI1I.isEmpty()) {
            return iIlLiL.f22287IL1Iii;
        }
        if (linkedListI1I.size() == 1) {
            return (AbstractC1241lIII) linkedListI1I.getFirst();
        }
        LinkedList linkedList = new LinkedList();
        for (ILL ill : linkedListI1I) {
            Iterator it = linkedList.iterator();
            boolean z2 = false;
            while (it.hasNext()) {
                int iIL1Iii = IL1Iii(ill.ILil(), ((ILL) it.next()).ILil(), z);
                if (iIL1Iii > 0) {
                    it.remove();
                } else if (iIL1Iii < 0) {
                    z2 = true;
                }
            }
            if (!z2) {
                linkedList.addLast(ill);
            }
        }
        if (linkedList.size() > 1) {
            return iIlLiL.f22288ILil;
        }
        return (AbstractC1241lIII) linkedList.getFirst();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final int m1700iILLL1(Class cls, Class cls2) {
        Class clsM13069ILl;
        if (cls.isAssignableFrom(cls2) && cls2 != Ll1.class) {
            return 0;
        }
        boolean z = this.f22256ILil;
        Class cls3 = Character.TYPE;
        if (z) {
            if (cls.isPrimitive()) {
                if (cls2 == IL1Iii.class) {
                    return 2;
                }
                clsM13069ILl = lL.m13069ILl(cls);
                if (cls2 == clsM13069ILl) {
                    return 0;
                }
            } else {
                if (cls2 == IL1Iii.class) {
                    return 0;
                }
                clsM13069ILl = cls;
            }
            if (Number.class.isAssignableFrom(cls2) && Number.class.isAssignableFrom(clsM13069ILl)) {
                if (AbstractC1237ill.I1I(cls2, clsM13069ILl) != Integer.MAX_VALUE) {
                    return 0;
                }
                return 2;
            }
            if (cls.isArray()) {
                if (!List.class.isAssignableFrom(cls2)) {
                    return 2;
                }
                return 1;
            }
            if (cls2.isArray() && cls.isAssignableFrom(List.class)) {
                return 1;
            }
            if (cls2 != Ll1.class || (!cls.isAssignableFrom(String.class) && !cls.isAssignableFrom(Character.class) && cls != cls3)) {
                return 2;
            }
            return 1;
        }
        if (cls.isPrimitive()) {
            if (cls == Boolean.TYPE) {
                if (cls2 == Boolean.class) {
                    return 0;
                }
                return 2;
            }
            if (cls == Double.TYPE && (cls2 == Double.class || cls2 == Float.class || cls2 == Long.class || cls2 == Integer.class || cls2 == Short.class || cls2 == Byte.class)) {
                return 0;
            }
            if (cls == Integer.TYPE && (cls2 == Integer.class || cls2 == Short.class || cls2 == Byte.class)) {
                return 0;
            }
            if (cls == Long.TYPE && (cls2 == Long.class || cls2 == Integer.class || cls2 == Short.class || cls2 == Byte.class)) {
                return 0;
            }
            if (cls == Float.TYPE && (cls2 == Float.class || cls2 == Long.class || cls2 == Integer.class || cls2 == Short.class || cls2 == Byte.class)) {
                return 0;
            }
            if (cls == cls3) {
                if (cls2 == Character.class) {
                    return 0;
                }
                return 2;
            }
            if (cls == Byte.TYPE && cls2 == Byte.class) {
                return 0;
            }
            if (cls == Short.TYPE && (cls2 == Short.class || cls2 == Byte.class)) {
                return 0;
            }
            if (BigDecimal.class.isAssignableFrom(cls2) && lL.m13072Ll1(cls)) {
                return 0;
            }
        }
        return 2;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final int m1701lLi1LL(LlIl llIl2, boolean z) {
        Class[] clsArrILil = llIl2.ILil();
        int length = this.f22255IL1Iii.length;
        int length2 = clsArrILil.length - (z ? 1 : 0);
        if (z) {
            if (length < length2) {
                return 2;
            }
        } else if (length != length2) {
            return 2;
        }
        int i = 0;
        for (int i2 = 0; i2 < length2; i2++) {
            int iM1700iILLL1 = m1700iILLL1(clsArrILil[i2], this.f22255IL1Iii[i2]);
            if (iM1700iILLL1 == 2) {
                return 2;
            }
            if (i < iM1700iILLL1) {
                i = iM1700iILLL1;
            }
        }
        if (z) {
            Class<?> componentType = clsArrILil[length2].getComponentType();
            while (length2 < length) {
                int iM1700iILLL12 = m1700iILLL1(componentType, this.f22255IL1Iii[length2]);
                if (iM1700iILLL12 == 2) {
                    return 2;
                }
                if (i < iM1700iILLL12) {
                    i = iM1700iILLL12;
                }
                length2++;
            }
        }
        return i;
    }
}
