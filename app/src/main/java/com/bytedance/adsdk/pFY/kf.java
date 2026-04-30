package com.bytedance.adsdk.pFY;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
abstract class kf<K, V> {
    kf<K, V>.pFY pFY;

    public final class gb<T> implements Iterator<T> {
        int ax;
        final int gb;
        boolean gq = false;
        int pFY;

        public gb(int i) {
            this.gb = i;
            this.pFY = kf.this.gb();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.ax < this.pFY;
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.gq) {
                throw new IllegalStateException();
            }
            int i = this.ax - 1;
            this.ax = i;
            this.pFY--;
            this.gq = false;
            kf.this.gb(i);
        }

        @Override // java.util.Iterator
        public T next() {
            if (hasNext()) {
                T t = (T) kf.this.gb(this.ax, this.gb);
                this.ax++;
                this.gq = true;
                return t;
            }
            throw new NoSuchElementException();
        }
    }

    public final class pFY implements Set<K> {
        @Override // java.util.Set, java.util.Collection
        public Object[] toArray() {
            return kf.this.pFY(0);
        }

        public pFY() {
        }

        @Override // java.util.Set, java.util.Collection
        public boolean add(K k) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean addAll(Collection<? extends K> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public void clear() {
            kf.this.ax();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean contains(Object obj) {
            return kf.this.gb(obj) >= 0;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            return kf.gb(kf.this.pFY(), collection);
        }

        @Override // java.util.Set, java.util.Collection
        public int hashCode() {
            int iHashCode = 0;
            for (int iGb = kf.this.gb() - 1; iGb >= 0; iGb--) {
                Object objGb = kf.this.gb(iGb, 0);
                iHashCode += objGb == null ? 0 : objGb.hashCode();
            }
            return iHashCode;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean isEmpty() {
            return kf.this.gb() == 0;
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        public Iterator<K> iterator() {
            return new gb(0);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean remove(Object obj) {
            int iGb = kf.this.gb(obj);
            if (iGb < 0) {
                return false;
            }
            kf.this.gb(iGb);
            return true;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            return kf.pFY(kf.this.pFY(), collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            return kf.ax(kf.this.pFY(), collection);
        }

        @Override // java.util.Set, java.util.Collection
        public int size() {
            return kf.this.gb();
        }

        @Override // java.util.Set, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) kf.this.gb(tArr, 0);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean equals(Object obj) {
            return kf.gb(this, obj);
        }
    }

    public static <K, V> boolean ax(Map<K, V> map, Collection<?> collection) {
        int size = map.size();
        Iterator<K> it = map.keySet().iterator();
        while (it.hasNext()) {
            if (!collection.contains(it.next())) {
                it.remove();
            }
        }
        return size != map.size();
    }

    public static <K, V> boolean gb(Map<K, V> map, Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (!map.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    public static <K, V> boolean pFY(Map<K, V> map, Collection<?> collection) {
        int size = map.size();
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            map.remove(it.next());
        }
        return size != map.size();
    }

    public abstract void ax();

    public abstract int gb();

    public abstract int gb(Object obj);

    public abstract Object gb(int i, int i2);

    public abstract void gb(int i);

    public abstract Map<K, V> pFY();

    public Set<K> gq() {
        if (this.pFY == null) {
            this.pFY = new pFY();
        }
        return this.pFY;
    }

    public <T> T[] gb(T[] tArr, int i) {
        int iGb = gb();
        if (tArr.length < iGb) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), iGb));
        }
        for (int i2 = 0; i2 < iGb; i2++) {
            tArr[i2] = gb(i2, i);
        }
        if (tArr.length > iGb) {
            tArr[iGb] = null;
        }
        return tArr;
    }

    public Object[] pFY(int i) {
        int iGb = gb();
        Object[] objArr = new Object[iGb];
        for (int i2 = 0; i2 < iGb; i2++) {
            objArr[i2] = gb(i2, i);
        }
        return objArr;
    }

    public static <T> boolean gb(Set<T> set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                if (set.size() == set2.size()) {
                    if (set.containsAll(set2)) {
                        return true;
                    }
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }
}
