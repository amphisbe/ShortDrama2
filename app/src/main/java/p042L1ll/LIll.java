package p042L1ll;

import freemarker.template.utility.NullArgumentException;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: L1丨ll.LI丨丨l丨l, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class LIll {

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static final int[][] f1152iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final int[] f1153lLi1LL;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public Class[][] f22263IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int[][] f22264ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final boolean f22265Ilil;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final Map f22262I1I = new ConcurrentHashMap(6, 0.75f, 1);

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final List f1154IL = new LinkedList();

    static {
        int[] iArr = new int[0];
        f1153lLi1LL = iArr;
        f1152iILLL1 = new int[][]{iArr};
    }

    public void I1I(Object[] objArr, Class[] clsArr, int[] iArr) {
        int length = clsArr.length;
        int length2 = objArr.length;
        int i = 0;
        while (i < length2) {
            int i2 = i < length ? i : length - 1;
            if ((iArr[i2] & 1) != 0) {
                Object obj = objArr[i];
                if (obj instanceof Number) {
                    Number numberM1761lIiI = iILLL1.m1761lIiI((Number) obj, clsArr[i2], this.f22265Ilil);
                    if (numberM1761lIiI != null) {
                        objArr[i] = numberM1761lIiI;
                    }
                }
            }
            i++;
        }
    }

    public abstract Class[] ILL(ILL ill);

    public abstract void ILil(Class[] clsArr, int[] iArr);

    public abstract LL1IL Ilil(List list, iILLL1 iilll1);

    public void IL1Iii(LlIl llIl2) {
        this.f1154IL.add(llIl2);
        Class[] clsArrILL = ILL(llIl2);
        int length = clsArrILL.length;
        Class[][] clsArr = this.f22263IL1Iii;
        if (clsArr == null) {
            Class[][] clsArr2 = new Class[length + 1][];
            this.f22263IL1Iii = clsArr2;
            clsArr2[length] = (Class[]) clsArrILL.clone();
        } else if (clsArr.length <= length) {
            Class[][] clsArr3 = new Class[length + 1][];
            System.arraycopy(clsArr, 0, clsArr3, 0, clsArr.length);
            this.f22263IL1Iii = clsArr3;
            clsArr3[length] = (Class[]) clsArrILL.clone();
        } else {
            Class[] clsArr4 = clsArr[length];
            if (clsArr4 == null) {
                clsArr[length] = (Class[]) clsArrILL.clone();
            } else {
                for (int i = 0; i < clsArrILL.length; i++) {
                    clsArr4[i] = m1722IL(clsArr4[i], clsArrILL[i]);
                }
            }
        }
        int[] iArr = f1153lLi1LL;
        if (this.f22265Ilil) {
            for (int i2 = 0; i2 < length; i2++) {
                int iIL1Iii = ili11.IL1Iii(clsArrILL[i2]);
                if (iIL1Iii != 0) {
                    if (iArr == f1153lLi1LL) {
                        iArr = new int[length];
                    }
                    iArr[i2] = iIL1Iii;
                }
            }
            m1727il(length, iArr);
        }
        if (!this.f22265Ilil) {
            clsArrILL = this.f22263IL1Iii[length];
        }
        ILil(clsArrILL, iArr);
    }

    /* JADX WARN: Code restructure failed: missing block: B:80:0x0104, code lost:
    
        if (r8.size() > 1) goto L81;
     */
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Class m1722IL(java.lang.Class r8, java.lang.Class r9) {
        /*
            Method dump skipped, instruction units count: 270
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p042L1ll.LIll.m1722IL(java.lang.Class, java.lang.Class):java.lang.Class");
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final int[] m1723IiL(int i) {
        int[][] iArr = this.f22264ILil;
        if (iArr == null || iArr.length <= i) {
            return null;
        }
        return iArr[i];
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public Class[][] m1724L11I() {
        return this.f22263IL1Iii;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public Iterator m1725iILLL1() {
        return this.f1154IL.iterator();
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final AbstractC1241lIII m1726lLi1LL(Object[] objArr, boolean z) {
        AbstractC1241lIII abstractC1241lIIIM1699IL;
        ILil iLil = new ILil(objArr, this.f22265Ilil);
        AbstractC1241lIII abstractC1241lIII = (AbstractC1241lIII) this.f22262I1I.get(iLil);
        if (abstractC1241lIII != null) {
            return abstractC1241lIII;
        }
        synchronized (this.f22262I1I) {
            try {
                abstractC1241lIIIM1699IL = (AbstractC1241lIII) this.f22262I1I.get(iLil);
                if (abstractC1241lIIIM1699IL == null) {
                    abstractC1241lIIIM1699IL = iLil.m1699IL(this.f1154IL, z);
                    this.f22262I1I.put(iLil, abstractC1241lIIIM1699IL);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return abstractC1241lIIIM1699IL;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final void m1727il(int i, int[] iArr) {
        int i2;
        NullArgumentException.check("srcTypesFlagsByParamIdx", iArr);
        int i3 = 0;
        if (i == 0) {
            int[][] iArr2 = this.f22264ILil;
            if (iArr2 == null) {
                this.f22264ILil = f1152iILLL1;
                return;
            } else {
                if (iArr2 != f1152iILLL1) {
                    iArr2[0] = f1153lLi1LL;
                    return;
                }
                return;
            }
        }
        int[][] iArr3 = this.f22264ILil;
        if (iArr3 == null) {
            this.f22264ILil = new int[i + 1][];
        } else if (iArr3.length <= i) {
            int[][] iArr4 = new int[i + 1][];
            System.arraycopy(iArr3, 0, iArr4, 0, iArr3.length);
            this.f22264ILil = iArr4;
        }
        int[][] iArr5 = this.f22264ILil;
        int[] iArr6 = iArr5[i];
        if (iArr6 == null) {
            int[] iArr7 = f1153lLi1LL;
            if (iArr != iArr7) {
                int length = iArr.length;
                int[] iArr8 = new int[i];
                while (i3 < i) {
                    iArr8[i3] = iArr[i3 < length ? i3 : length - 1];
                    i3++;
                }
                iArr7 = iArr8;
            }
            this.f22264ILil[i] = iArr7;
            return;
        }
        if (iArr == iArr6) {
            return;
        }
        if (iArr6 == f1153lLi1LL && i > 0) {
            iArr6 = new int[i];
            iArr5[i] = iArr6;
        }
        int i4 = 0;
        while (i4 < i) {
            if (iArr != f1153lLi1LL) {
                int length2 = iArr.length;
                i2 = iArr[i4 < length2 ? i4 : length2 - 1];
            } else {
                i2 = 0;
            }
            int i5 = iArr6[i4];
            if (i5 != i2) {
                int i6 = i2 | i5;
                if ((i6 & 2044) != 0) {
                    i6 |= 1;
                }
                iArr6[i4] = i6;
            }
            i4++;
        }
    }

    public LIll(boolean z) {
        this.f22265Ilil = z;
    }
}
