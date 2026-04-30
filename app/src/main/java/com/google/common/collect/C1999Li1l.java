package com.google.common.collect;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import p016IiL.lIiI;
import p280LllL.L11I;

/* JADX INFO: renamed from: com.google.common.collect.Li1l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class C1999Li1l extends AbstractSet implements Serializable {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public transient int f6778IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public transient Object[] f6779L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public transient int f6780LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public transient Object f6781ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public transient int[] f6782;

    /* JADX INFO: renamed from: com.google.common.collect.Li1l$IL1Iii */
    public class IL1Iii implements Iterator {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public int f6783L11 = -1;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public int f6785ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public int f6786;

        public IL1Iii() {
            this.f6785ill = C1999Li1l.this.f6780LlIl;
            this.f6786 = C1999Li1l.this.ILL();
        }

        public final void IL1Iii() {
            if (C1999Li1l.this.f6780LlIl != this.f6785ill) {
                throw new ConcurrentModificationException();
            }
        }

        public void ILil() {
            this.f6785ill += 32;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f6786 >= 0;
        }

        @Override // java.util.Iterator
        public Object next() {
            IL1Iii();
            if (hasNext()) {
                int i = this.f6786;
                this.f6783L11 = i;
                Object objM6083L11I = C1999Li1l.this.m6083L11I(i);
                this.f6786 = C1999Li1l.this.mo6074Ll1(this.f6786);
                return objM6083L11I;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            boolean z;
            IL1Iii();
            if (this.f6783L11 >= 0) {
                z = true;
            } else {
                z = false;
            }
            AbstractC2034i.Ilil(z);
            ILil();
            C1999Li1l c1999Li1l = C1999Li1l.this;
            c1999Li1l.remove(c1999Li1l.m6083L11I(this.f6783L11));
            this.f6786 = C1999Li1l.this.I1I(this.f6786, this.f6783L11);
            this.f6783L11 = -1;
        }
    }

    public int I1I(int i, int i2) {
        return i - 1;
    }

    public void Lil(int i) {
        p016IiL.LlLI1.Ilil(i >= 0, "Expected size must be >= 0");
        this.f6780LlIl = L11I.m17185IiL(i, 1, LockFreeTaskQueueCore.MAX_CAPACITY_MASK);
    }

    public void LlLI1(int i, Object obj, int i2, int i3) {
        m60901(i, llI11I.m6293IL(i2, 0, i3));
        m6089l(i, obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public Object[] toArray() {
        if (m6086lIlii()) {
            return new Object[0];
        }
        Set setM6082IiL = m6082IiL();
        return setM6082IiL != null ? setM6082IiL.toArray() : Arrays.copyOf(iIi1(), this.f6778IIiI);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static C1999Li1l m6080iILLL1(int i) {
        return new C1999Li1l(i);
    }

    public final Object I11li1() {
        Object obj = this.f6781ill;
        Objects.requireNonNull(obj);
        return obj;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public void m6081ILl() {
        this.f6780LlIl += 32;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public Set m6082IiL() {
        Object obj = this.f6781ill;
        if (obj instanceof Set) {
            return (Set) obj;
        }
        return null;
    }

    /* JADX INFO: renamed from: Ll丨1 */
    public int mo6074Ll1(int i) {
        int i2 = i + 1;
        if (i2 < this.f6778IIiI) {
            return i2;
        }
        return -1;
    }

    public final Object[] iIi1() {
        Object[] objArr = this.f6779L11;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    public final int[] iIlLiL() {
        int[] iArr = this.f6782;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final int m6085lIiI() {
        return (1 << (this.f6780LlIl & 31)) - 1;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public boolean m6086lIlii() {
        return this.f6781ill == null;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final Set m6087lLi1LL(int i) {
        return new LinkedHashSet(i, 1.0f);
    }

    public C1999Li1l(int i) {
        Lil(i);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i = objectInputStream.readInt();
        if (i >= 0) {
            Lil(i);
            for (int i2 = 0; i2 < i; i2++) {
                add(objectInputStream.readObject());
            }
            return;
        }
        throw new InvalidObjectException("Invalid size: " + i);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(size());
        Iterator it = iterator();
        while (it.hasNext()) {
            objectOutputStream.writeObject(it.next());
        }
    }

    public final void I11L(int i) {
        int iMin;
        int length = iIlLiL().length;
        if (i > length && (iMin = Math.min(LockFreeTaskQueueCore.MAX_CAPACITY_MASK, (Math.max(1, length >>> 1) + length) | 1)) != length) {
            mo6077lL(iMin);
        }
    }

    public int ILL() {
        if (isEmpty()) {
            return -1;
        }
        return 0;
    }

    public Set Ilil() {
        Set setM6087lLi1LL = m6087lLi1LL(m6085lIiI() + 1);
        int iILL = ILL();
        while (iILL >= 0) {
            setM6087lLi1LL.add(m6083L11I(iILL));
            iILL = mo6074Ll1(iILL);
        }
        this.f6781ill = setM6087lLi1LL;
        this.f6782 = null;
        this.f6779L11 = null;
        m6081ILl();
        return setM6087lLi1LL;
    }

    /* JADX INFO: renamed from: I丨L */
    public int mo6072IL() {
        p016IiL.LlLI1.I11L(m6086lIlii(), "Arrays already allocated");
        int i = this.f6780LlIl;
        int iM6298il = llI11I.m6298il(i);
        this.f6781ill = llI11I.IL1Iii(iM6298il);
        m6084LlLLL(iM6298il - 1);
        this.f6782 = new int[i];
        this.f6779L11 = new Object[i];
        return i;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final Object m6083L11I(int i) {
        return iIi1()[i];
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public final void m6084LlLLL(int i) {
        this.f6780LlIl = llI11I.m6293IL(this.f6780LlIl, 32 - Integer.numberOfLeadingZeros(i), 31);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(Object obj) {
        if (m6086lIlii()) {
            mo6072IL();
        }
        Set setM6082IiL = m6082IiL();
        if (setM6082IiL != null) {
            return setM6082IiL.add(obj);
        }
        int[] iArrIIlLiL = iIlLiL();
        Object[] objArrIIi1 = iIi1();
        int i = this.f6778IIiI;
        int i2 = i + 1;
        int iM6187IL = AbstractC2016l11.m6187IL(obj);
        int iM6085lIiI = m6085lIiI();
        int i3 = iM6187IL & iM6085lIiI;
        int iM6294IiL = llI11I.m6294IiL(I11li1(), i3);
        if (iM6294IiL == 0) {
            if (i2 > iM6085lIiI) {
                iM6085lIiI = llliI(iM6085lIiI, llI11I.Ilil(iM6085lIiI), iM6187IL, i);
            } else {
                llI11I.m6295L11I(I11li1(), i3, i2);
            }
        } else {
            int iILil = llI11I.ILil(iM6187IL, iM6085lIiI);
            int i4 = 0;
            while (true) {
                int i5 = iM6294IiL - 1;
                int i6 = iArrIIlLiL[i5];
                if (llI11I.ILil(i6, iM6085lIiI) == iILil && lIiI.IL1Iii(obj, objArrIIi1[i5])) {
                    return false;
                }
                int iI1I = llI11I.I1I(i6, iM6085lIiI);
                i4++;
                if (iI1I == 0) {
                    if (i4 >= 9) {
                        return Ilil().add(obj);
                    }
                    if (i2 > iM6085lIiI) {
                        iM6085lIiI = llliI(iM6085lIiI, llI11I.Ilil(iM6085lIiI), iM6187IL, i);
                    } else {
                        iArrIIlLiL[i5] = llI11I.m6293IL(i6, i2, iM6085lIiI);
                    }
                } else {
                    iM6294IiL = iI1I;
                }
            }
        }
        I11L(i2);
        LlLI1(i, obj, iM6187IL, iM6085lIiI);
        this.f6778IIiI = i2;
        m6081ILl();
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        if (m6086lIlii()) {
            return;
        }
        m6081ILl();
        Set setM6082IiL = m6082IiL();
        if (setM6082IiL != null) {
            this.f6780LlIl = L11I.m17185IiL(size(), 3, LockFreeTaskQueueCore.MAX_CAPACITY_MASK);
            setM6082IiL.clear();
            this.f6781ill = null;
            this.f6778IIiI = 0;
            return;
        }
        Arrays.fill(iIi1(), 0, this.f6778IIiI, (Object) null);
        llI11I.m6296iILLL1(I11li1());
        Arrays.fill(iIlLiL(), 0, this.f6778IIiI, 0);
        this.f6778IIiI = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        if (m6086lIlii()) {
            return false;
        }
        Set setM6082IiL = m6082IiL();
        if (setM6082IiL != null) {
            return setM6082IiL.contains(obj);
        }
        int iM6187IL = AbstractC2016l11.m6187IL(obj);
        int iM6085lIiI = m6085lIiI();
        int iM6294IiL = llI11I.m6294IiL(I11li1(), iM6187IL & iM6085lIiI);
        if (iM6294IiL == 0) {
            return false;
        }
        int iILil = llI11I.ILil(iM6187IL, iM6085lIiI);
        do {
            int i = iM6294IiL - 1;
            int iM6088il = m6088il(i);
            if (llI11I.ILil(iM6088il, iM6085lIiI) == iILil && lIiI.IL1Iii(obj, m6083L11I(i))) {
                return true;
            }
            iM6294IiL = llI11I.I1I(iM6088il, iM6085lIiI);
        } while (iM6294IiL != 0);
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        if (size() == 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        Set setM6082IiL = m6082IiL();
        if (setM6082IiL != null) {
            return setM6082IiL.iterator();
        }
        return new IL1Iii();
    }

    public final int llliI(int i, int i2, int i3, int i4) {
        Object objIL1Iii = llI11I.IL1Iii(i2);
        int i5 = i2 - 1;
        if (i4 != 0) {
            llI11I.m6295L11I(objIL1Iii, i3 & i5, i4 + 1);
        }
        Object objI11li1 = I11li1();
        int[] iArrIIlLiL = iIlLiL();
        for (int i6 = 0; i6 <= i; i6++) {
            int iM6294IiL = llI11I.m6294IiL(objI11li1, i6);
            while (iM6294IiL != 0) {
                int i7 = iM6294IiL - 1;
                int i8 = iArrIIlLiL[i7];
                int iILil = llI11I.ILil(i8, i) | i6;
                int i9 = iILil & i5;
                int iM6294IiL2 = llI11I.m6294IiL(objIL1Iii, i9);
                llI11I.m6295L11I(objIL1Iii, i9, iM6294IiL);
                iArrIIlLiL[i7] = llI11I.m6293IL(iILil, iM6294IiL2, i5);
                iM6294IiL = llI11I.I1I(i8, i);
            }
        }
        this.f6781ill = objIL1Iii;
        m6084LlLLL(i5);
        return i5;
    }

    /* JADX INFO: renamed from: ll丨L1ii */
    public void mo6076llL1ii(int i, int i2) {
        Object objI11li1 = I11li1();
        int[] iArrIIlLiL = iIlLiL();
        Object[] objArrIIi1 = iIi1();
        int size = size();
        int i3 = size - 1;
        if (i < i3) {
            Object obj = objArrIIi1[i3];
            objArrIIi1[i] = obj;
            objArrIIi1[i3] = null;
            iArrIIlLiL[i] = iArrIIlLiL[i3];
            iArrIIlLiL[i3] = 0;
            int iM6187IL = AbstractC2016l11.m6187IL(obj) & i2;
            int iM6294IiL = llI11I.m6294IiL(objI11li1, iM6187IL);
            if (iM6294IiL == size) {
                llI11I.m6295L11I(objI11li1, iM6187IL, i + 1);
                return;
            }
            while (true) {
                int i4 = iM6294IiL - 1;
                int i5 = iArrIIlLiL[i4];
                int iI1I = llI11I.I1I(i5, i2);
                if (iI1I == size) {
                    iArrIIlLiL[i4] = llI11I.m6293IL(i5, i + 1, i2);
                    return;
                }
                iM6294IiL = iI1I;
            }
        } else {
            objArrIIi1[i] = null;
            iArrIIlLiL[i] = 0;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        if (m6086lIlii()) {
            return false;
        }
        Set setM6082IiL = m6082IiL();
        if (setM6082IiL != null) {
            return setM6082IiL.remove(obj);
        }
        int iM6085lIiI = m6085lIiI();
        int iM6297lLi1LL = llI11I.m6297lLi1LL(obj, null, iM6085lIiI, I11li1(), iIlLiL(), iIi1(), null);
        if (iM6297lLi1LL == -1) {
            return false;
        }
        mo6076llL1ii(iM6297lLi1LL, iM6085lIiI);
        this.f6778IIiI--;
        m6081ILl();
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        Set setM6082IiL = m6082IiL();
        if (setM6082IiL != null) {
            return setM6082IiL.size();
        }
        return this.f6778IIiI;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final int m6088il(int i) {
        return iIlLiL()[i];
    }

    /* JADX INFO: renamed from: 丨lL */
    public void mo6077lL(int i) {
        this.f6782 = Arrays.copyOf(iIlLiL(), i);
        this.f6779L11 = Arrays.copyOf(iIi1(), i);
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public final void m6089l(int i, Object obj) {
        iIi1()[i] = obj;
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public final void m60901(int i, int i2) {
        iIlLiL()[i] = i2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public Object[] toArray(Object[] objArr) {
        if (m6086lIlii()) {
            if (objArr.length > 0) {
                objArr[0] = null;
            }
            return objArr;
        }
        Set setM6082IiL = m6082IiL();
        if (setM6082IiL != null) {
            return setM6082IiL.toArray(objArr);
        }
        return ii1.m6169IiL(iIi1(), 0, this.f6778IIiI, objArr);
    }
}
