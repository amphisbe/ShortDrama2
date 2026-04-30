package com.google.common.collect;

import com.google.common.collect.ImmutableList;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Spliterator;
import java.util.Spliterators;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class ImmutableCollection<E> extends AbstractCollection<E> implements Serializable {
    private static final Object[] EMPTY_ARRAY = new Object[0];
    static final int SPLITERATOR_CHARACTERISTICS = 1296;
    private static final long serialVersionUID = 912559;

    public static abstract class IL1Iii extends ILil {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public boolean f26526I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public Object[] f26527IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public int f26528ILil;

        @Override // com.google.common.collect.ImmutableCollection.ILil
        public ILil ILil(Object... objArr) {
            m5973IiL(objArr, objArr.length);
            return this;
        }

        @Override // com.google.common.collect.ImmutableCollection.ILil
        public ILil I1I(Iterable iterable) {
            if (iterable instanceof Collection) {
                Collection collection = (Collection) iterable;
                m5974L11I(collection.size());
                if (collection instanceof ImmutableCollection) {
                    this.f26528ILil = ((ImmutableCollection) collection).copyIntoArray(this.f26527IL1Iii, this.f26528ILil);
                    return this;
                }
            }
            super.I1I(iterable);
            return this;
        }

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public final void m5974L11I(int i) {
            Object[] objArr = this.f26527IL1Iii;
            int iM5976lLi1LL = ILil.m5976lLi1LL(objArr.length, this.f26528ILil + i);
            if (iM5976lLi1LL > objArr.length || this.f26526I1I) {
                this.f26527IL1Iii = Arrays.copyOf(this.f26527IL1Iii, iM5976lLi1LL);
                this.f26526I1I = false;
            }
        }

        public IL1Iii(int i) {
            AbstractC2034i.ILil(i, "initialCapacity");
            this.f26527IL1Iii = new Object[i];
            this.f26528ILil = 0;
        }

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public final void m5973IiL(Object[] objArr, int i) {
            ii1.I1I(objArr, i);
            m5974L11I(i);
            System.arraycopy(objArr, 0, this.f26527IL1Iii, this.f26528ILil, i);
            this.f26528ILil += i;
        }

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public IL1Iii m5975iILLL1(Object obj) {
            p016IiL.LlLI1.m416llL1ii(obj);
            m5974L11I(1);
            Object[] objArr = this.f26527IL1Iii;
            int i = this.f26528ILil;
            this.f26528ILil = i + 1;
            objArr[i] = obj;
            return this;
        }
    }

    public static abstract class ILil {
        public abstract ILil IL1Iii(Object obj);

        public ILil ILil(Object... objArr) {
            for (Object obj : objArr) {
                IL1Iii(obj);
            }
            return this;
        }

        public abstract ImmutableCollection Ilil();

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public static int m5976lLi1LL(int i, int i2) {
            if (i2 < 0) {
                throw new IllegalArgumentException("cannot store more than MAX_VALUE elements");
            }
            if (i2 <= i) {
                return i;
            }
            int iHighestOneBit = i + (i >> 1) + 1;
            if (iHighestOneBit < i2) {
                iHighestOneBit = Integer.highestOneBit(i2 - 1) << 1;
            }
            if (iHighestOneBit < 0) {
                return Integer.MAX_VALUE;
            }
            return iHighestOneBit;
        }

        public ILil I1I(Iterable iterable) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                IL1Iii(it.next());
            }
            return this;
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public ILil m5977IL(Iterator it) {
            while (it.hasNext()) {
                IL1Iii(it.next());
            }
            return this;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public abstract boolean contains(Object obj);

    public Object[] internalArray() {
        return null;
    }

    public abstract boolean isPartialView();

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public abstract liIlil iterator();

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray() {
        return toArray(EMPTY_ARRAY);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean add(E e) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean addAll(Collection<? extends E> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    public int internalArrayEnd() {
        throw new UnsupportedOperationException();
    }

    public int internalArrayStart() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean removeAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean retainAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Spliterator<E> spliterator() {
        return Spliterators.spliterator(this, SPLITERATOR_CHARACTERISTICS);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final <T> T[] toArray(T[] tArr) {
        p016IiL.LlLI1.m416llL1ii(tArr);
        int size = size();
        if (tArr.length < size) {
            Object[] objArrInternalArray = internalArray();
            if (objArrInternalArray != null) {
                return (T[]) lilI1.IL1Iii(objArrInternalArray, internalArrayStart(), internalArrayEnd(), tArr);
            }
            tArr = (T[]) ii1.Ilil(tArr, size);
        } else if (tArr.length > size) {
            tArr[size] = null;
        }
        copyIntoArray(tArr, 0);
        return tArr;
    }

    public Object writeReplace() {
        return new ImmutableList.IL(toArray());
    }

    public ImmutableList<E> asList() {
        if (isEmpty()) {
            return ImmutableList.of();
        }
        return ImmutableList.asImmutableList(toArray());
    }

    public int copyIntoArray(Object[] objArr, int i) {
        liIlil it = iterator();
        while (it.hasNext()) {
            objArr[i] = it.next();
            i++;
        }
        return i;
    }
}
