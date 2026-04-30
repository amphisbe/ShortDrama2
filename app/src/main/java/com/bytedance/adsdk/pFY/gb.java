package com.bytedance.adsdk.pFY;

import com.applovin.impl.sdk.utils.JsonUtils;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class gb<E> implements Collection<E>, Set<E> {
    private static Object[] Czi;
    private static int Ofk;
    private static int cHk;
    private static Object[] jK;
    private kf<E, E> LQ;
    Object[] gb;
    private int[] id;
    int pFY;
    private static final int[] ax = new int[0];
    private static final Object[] gq = new Object[0];

    public gb() {
        this(0);
    }

    private int gb(Object obj, int i) {
        int i2 = this.pFY;
        if (i2 == 0) {
            return -1;
        }
        int iGb = pFY.gb(this.id, i2, i);
        if (iGb < 0 || obj.equals(this.gb[iGb])) {
            return iGb;
        }
        int i3 = iGb + 1;
        while (i3 < i2 && this.id[i3] == i) {
            if (obj.equals(this.gb[i3])) {
                return i3;
            }
            i3++;
        }
        for (int i4 = iGb - 1; i4 >= 0 && this.id[i4] == i; i4--) {
            if (obj.equals(this.gb[i4])) {
                return i4;
            }
        }
        return ~i3;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(E e) {
        int i;
        int iGb;
        if (e == null) {
            iGb = gb();
            i = 0;
        } else {
            int iHashCode = e.hashCode();
            i = iHashCode;
            iGb = gb(e, iHashCode);
        }
        if (iGb >= 0) {
            return false;
        }
        int i2 = ~iGb;
        int i3 = this.pFY;
        int[] iArr = this.id;
        if (i3 >= iArr.length) {
            int i4 = 8;
            if (i3 >= 8) {
                i4 = (i3 >> 1) + i3;
            } else if (i3 < 4) {
                i4 = 4;
            }
            Object[] objArr = this.gb;
            gq(i4);
            int[] iArr2 = this.id;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr, 0, this.gb, 0, objArr.length);
            }
            gb(iArr, objArr, this.pFY);
        }
        int i5 = this.pFY;
        if (i2 < i5) {
            int[] iArr3 = this.id;
            int i6 = i2 + 1;
            System.arraycopy(iArr3, i2, iArr3, i6, i5 - i2);
            Object[] objArr2 = this.gb;
            System.arraycopy(objArr2, i2, objArr2, i6, this.pFY - i2);
        }
        this.id[i2] = i;
        this.gb[i2] = e;
        this.pFY++;
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            if (size() != set.size()) {
                return false;
            }
            for (int i = 0; i < this.pFY; i++) {
                try {
                    if (!set.contains(pFY(i))) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
            return true;
        }
        return false;
    }

    public E pFY(int i) {
        return (E) this.gb[i];
    }

    @Override // java.util.Collection, java.util.Set
    public Object[] toArray() {
        int i = this.pFY;
        Object[] objArr = new Object[i];
        System.arraycopy(this.gb, 0, objArr, 0, i);
        return objArr;
    }

    public gb(int i) {
        if (i == 0) {
            this.id = ax;
            this.gb = gq;
        } else {
            gq(i);
        }
        this.pFY = 0;
    }

    private void gq(int i) {
        if (i == 8) {
            synchronized (gb.class) {
                Object[] objArr = Czi;
                if (objArr != null) {
                    this.gb = objArr;
                    Czi = (Object[]) objArr[0];
                    this.id = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    Ofk--;
                    return;
                }
            }
        } else if (i == 4) {
            synchronized (gb.class) {
                Object[] objArr2 = jK;
                if (objArr2 != null) {
                    this.gb = objArr2;
                    jK = (Object[]) objArr2[0];
                    this.id = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    cHk--;
                    return;
                }
            }
        }
        this.id = new int[i];
        this.gb = new Object[i];
    }

    private kf<E, E> pFY() {
        if (this.LQ == null) {
            this.LQ = new kf<E, E>() { // from class: com.bytedance.adsdk.pFY.gb.1
                @Override // com.bytedance.adsdk.pFY.kf
                public int gb() {
                    return gb.this.pFY;
                }

                @Override // com.bytedance.adsdk.pFY.kf
                public void ax() {
                    gb.this.clear();
                }

                @Override // com.bytedance.adsdk.pFY.kf
                public Object gb(int i, int i2) {
                    return gb.this.gb[i];
                }

                @Override // com.bytedance.adsdk.pFY.kf
                public Map<E, E> pFY() {
                    throw new UnsupportedOperationException("not a map");
                }

                @Override // com.bytedance.adsdk.pFY.kf
                public int gb(Object obj) {
                    return gb.this.gb(obj);
                }

                @Override // com.bytedance.adsdk.pFY.kf
                public void gb(int i) {
                    gb.this.ax(i);
                }
            };
        }
        return this.LQ;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean addAll(Collection<? extends E> collection) {
        gb(this.pFY + collection.size());
        Iterator<? extends E> it = collection.iterator();
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    public E ax(int i) {
        Object[] objArr = this.gb;
        E e = (E) objArr[i];
        int i2 = this.pFY;
        if (i2 <= 1) {
            gb(this.id, objArr, i2);
            this.id = ax;
            this.gb = gq;
            this.pFY = 0;
            return e;
        }
        int[] iArr = this.id;
        if (iArr.length <= 8 || i2 >= iArr.length / 3) {
            int i3 = i2 - 1;
            this.pFY = i3;
            if (i < i3) {
                int i4 = i + 1;
                System.arraycopy(iArr, i4, iArr, i, i3 - i);
                Object[] objArr2 = this.gb;
                System.arraycopy(objArr2, i4, objArr2, i, this.pFY - i);
            }
            this.gb[this.pFY] = null;
            return e;
        }
        gq(i2 > 8 ? i2 + (i2 >> 1) : 8);
        this.pFY--;
        if (i > 0) {
            System.arraycopy(iArr, 0, this.id, 0, i);
            System.arraycopy(objArr, 0, this.gb, 0, i);
        }
        int i5 = this.pFY;
        if (i < i5) {
            int i6 = i + 1;
            System.arraycopy(iArr, i6, this.id, i, i5 - i);
            System.arraycopy(objArr, i6, this.gb, i, this.pFY - i);
        }
        return e;
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        int i = this.pFY;
        if (i != 0) {
            gb(this.id, this.gb, i);
            this.id = ax;
            this.gb = gq;
            this.pFY = 0;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int[] iArr = this.id;
        int i = this.pFY;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += iArr[i3];
        }
        return i2;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.pFY <= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean retainAll(Collection<?> collection) {
        boolean z = false;
        for (int i = this.pFY - 1; i >= 0; i--) {
            if (!collection.contains(this.gb[i])) {
                ax(i);
                z = true;
            }
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public int size() {
        return this.pFY;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        if (gb(obj) >= 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean containsAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        return pFY().gq().iterator();
    }

    @Override // java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        int iGb = gb(obj);
        if (iGb >= 0) {
            ax(iGb);
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean removeAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] tArr) {
        if (tArr.length < this.pFY) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), this.pFY));
        }
        System.arraycopy(this.gb, 0, tArr, 0, this.pFY);
        int length = tArr.length;
        int i = this.pFY;
        if (length > i) {
            tArr[i] = null;
        }
        return tArr;
    }

    public String toString() {
        if (isEmpty()) {
            return JsonUtils.EMPTY_JSON;
        }
        StringBuilder sb = new StringBuilder(this.pFY * 14);
        sb.append(AbstractJsonLexerKt.BEGIN_OBJ);
        for (int i = 0; i < this.pFY; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            E ePFY = pFY(i);
            if (ePFY != this) {
                sb.append(ePFY);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append(AbstractJsonLexerKt.END_OBJ);
        return sb.toString();
    }

    private int gb() {
        int i = this.pFY;
        if (i == 0) {
            return -1;
        }
        int iGb = pFY.gb(this.id, i, 0);
        if (iGb < 0 || this.gb[iGb] == null) {
            return iGb;
        }
        int i2 = iGb + 1;
        while (i2 < i && this.id[i2] == 0) {
            if (this.gb[i2] == null) {
                return i2;
            }
            i2++;
        }
        for (int i3 = iGb - 1; i3 >= 0 && this.id[i3] == 0; i3--) {
            if (this.gb[i3] == null) {
                return i3;
            }
        }
        return ~i2;
    }

    private static void gb(int[] iArr, Object[] objArr, int i) {
        if (iArr.length == 8) {
            synchronized (gb.class) {
                try {
                    if (Ofk < 10) {
                        objArr[0] = Czi;
                        objArr[1] = iArr;
                        for (int i2 = i - 1; i2 >= 2; i2--) {
                            objArr[i2] = null;
                        }
                        Czi = objArr;
                        Ofk++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (gb.class) {
                try {
                    if (cHk < 10) {
                        objArr[0] = jK;
                        objArr[1] = iArr;
                        for (int i3 = i - 1; i3 >= 2; i3--) {
                            objArr[i3] = null;
                        }
                        jK = objArr;
                        cHk++;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public void gb(int i) {
        int[] iArr = this.id;
        if (iArr.length < i) {
            Object[] objArr = this.gb;
            gq(i);
            int i2 = this.pFY;
            if (i2 > 0) {
                System.arraycopy(iArr, 0, this.id, 0, i2);
                System.arraycopy(objArr, 0, this.gb, 0, this.pFY);
            }
            gb(iArr, objArr, this.pFY);
        }
    }

    public int gb(Object obj) {
        return obj == null ? gb() : gb(obj, obj.hashCode());
    }
}
