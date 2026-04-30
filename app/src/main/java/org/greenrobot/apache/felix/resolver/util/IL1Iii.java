package org.greenrobot.apache.felix.resolver.util;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class IL1Iii implements Set, Cloneable {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Object[] f18115ill;

    /* JADX INFO: renamed from: org.greenrobot.apache.felix.resolver.util.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public class C1113IL1Iii implements Iterator {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public int f18116ill = 0;

        public C1113IL1Iii() {
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f18116ill < IL1Iii.this.f18115ill.length;
        }

        @Override // java.util.Iterator
        public Object next() {
            Object[] objArr = IL1Iii.this.f18115ill;
            int i = this.f18116ill;
            this.f18116ill = i + 1;
            return objArr[i];
        }

        @Override // java.util.Iterator
        public void remove() {
            IL1Iii iL1Iii = IL1Iii.this;
            int i = this.f18116ill - 1;
            this.f18116ill = i;
            iL1Iii.m14415lLi1LL(i);
        }
    }

    public IL1Iii() {
        this.f18115ill = new Object[0];
    }

    @Override // java.util.Set, java.util.Collection
    public boolean add(Object obj) {
        Object[] objArr = this.f18115ill;
        if (objArr.length == 0) {
            this.f18115ill = new Object[]{obj};
        } else {
            for (Object obj2 : objArr) {
                if (obj2 == null) {
                    if (obj == null) {
                        return false;
                    }
                } else {
                    if (obj2.equals(obj)) {
                        return false;
                    }
                }
            }
            Object[] objArr2 = new Object[objArr.length + 1];
            System.arraycopy(objArr, 0, objArr2, 0, objArr.length);
            objArr2[objArr.length] = obj;
            this.f18115ill = objArr2;
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public Object[] toArray() {
        return (Object[]) this.f18115ill.clone();
    }

    public static int Ilil(Object obj, Object[] objArr, int i) {
        if (obj == null) {
            while (true) {
                int i2 = i - 1;
                if (i <= 0) {
                    return -1;
                }
                if (objArr[i2] == null) {
                    return i2;
                }
                i = i2;
            }
        } else {
            while (true) {
                int i3 = i - 1;
                if (i <= 0) {
                    return -1;
                }
                if (obj.equals(objArr[i3])) {
                    return i3;
                }
                i = i3;
            }
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static Object[] m14414IL(Object[] objArr, int i, Class cls) {
        Object[] objArr2 = cls == Object[].class ? new Object[i] : (Object[]) Array.newInstance(cls.getComponentType(), i);
        System.arraycopy(objArr, 0, objArr2, 0, Math.min(objArr.length, i));
        return objArr2;
    }

    @Override // java.util.Set, java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean contains(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean containsAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean equals(Object obj) {
        if (!(obj instanceof IL1Iii)) {
            return false;
        }
        Object[] objArr = this.f18115ill;
        Object[] objArr2 = ((IL1Iii) obj).f18115ill;
        if (objArr == objArr2) {
            return true;
        }
        int length = objArr.length;
        if (length != objArr2.length) {
            return false;
        }
        int i = length;
        while (true) {
            int i2 = i - 1;
            if (i <= 0) {
                return true;
            }
            Object obj2 = objArr[i2];
            int i3 = length;
            while (true) {
                int i4 = i3 - 1;
                if (i3 <= 0) {
                    return false;
                }
                Object obj3 = objArr2[i4];
                if (obj2 != obj3 && (obj2 == null || !obj2.equals(obj3))) {
                    i3 = i4;
                }
            }
            i = i2;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public int hashCode() {
        return Arrays.hashCode(this.f18115ill);
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return new C1113IL1Iii();
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m14415lLi1LL(int i) {
        Object[] objArr = this.f18115ill;
        int length = objArr.length;
        Object[] objArr2 = new Object[length - 1];
        int i2 = (length - i) - 1;
        if (i > 0) {
            System.arraycopy(objArr, 0, objArr2, 0, i);
        }
        if (i2 > 0) {
            System.arraycopy(objArr, i + 1, objArr2, i, i2);
        }
        this.f18115ill = objArr2;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean remove(Object obj) {
        Object[] objArr = this.f18115ill;
        int iIlil = Ilil(obj, objArr, objArr.length);
        if (iIlil < 0) {
            return false;
        }
        m14415lLi1LL(iIlil);
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Set, java.util.Collection
    public int size() {
        return this.f18115ill.length;
    }

    @Override // java.util.Set, java.util.Collection
    public Object[] toArray(Object[] objArr) {
        Object[] objArr2 = this.f18115ill;
        int length = objArr2.length;
        if (objArr.length < length) {
            return m14414IL(objArr2, length, objArr.getClass());
        }
        System.arraycopy(objArr2, 0, objArr, 0, length);
        if (objArr.length > length) {
            objArr[length] = null;
        }
        return objArr;
    }

    public IL1Iii(IL1Iii iL1Iii) {
        this.f18115ill = iL1Iii.f18115ill;
    }

    public static Object[] I1I(Object[] objArr, int i) {
        return m14414IL(objArr, i, objArr.getClass());
    }

    /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
    public IL1Iii clone() {
        try {
            return (IL1Iii) super.clone();
        } catch (CloneNotSupportedException e) {
            InternalError internalError = new InternalError();
            internalError.initCause(e);
            throw internalError;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public boolean addAll(Collection collection) {
        Object[] array = collection.toArray();
        if (array.length == 0) {
            return false;
        }
        Object[] objArr = this.f18115ill;
        int length = objArr.length;
        int i = 0;
        for (Object obj : array) {
            if (Ilil(obj, objArr, length) < 0 && Ilil(obj, array, i) < 0) {
                array[i] = obj;
                i++;
            }
        }
        if (i <= 0) {
            return false;
        }
        Object[] objArrI1I = I1I(objArr, length + i);
        System.arraycopy(array, 0, objArrI1I, length, i);
        this.f18115ill = objArrI1I;
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean isEmpty() {
        if (size() == 0) {
            return true;
        }
        return false;
    }
}
