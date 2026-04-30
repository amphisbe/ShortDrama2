package com.google.common.collect;

import com.google.common.collect.ImmutableCollection;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import java.util.stream.Collector;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class ImmutableList<E> extends ImmutableCollection<E> implements List<E>, RandomAccess {
    private static final I1L EMPTY_ITR = new ILil(LLL1.f6768L11, 0);
    private static final long serialVersionUID = -889275714;

    public static class I1I extends ImmutableList {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final transient ImmutableList f6639ill;

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator() {
            return super.listIterator();
        }

        @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object obj) {
            return this.f6639ill.contains(obj);
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public int indexOf(Object obj) {
            int iLastIndexOf = this.f6639ill.lastIndexOf(obj);
            if (iLastIndexOf >= 0) {
                return IL1Iii(iLastIndexOf);
            }
            return -1;
        }

        @Override // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return this.f6639ill.isPartialView();
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public int lastIndexOf(Object obj) {
            int iIndexOf = this.f6639ill.indexOf(obj);
            if (iIndexOf >= 0) {
                return IL1Iii(iIndexOf);
            }
            return -1;
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator(int i) {
            return super.listIterator(i);
        }

        @Override // com.google.common.collect.ImmutableList
        public ImmutableList reverse() {
            return this.f6639ill;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f6639ill.size();
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public ImmutableList subList(int i, int i2) {
            p016IiL.LlLI1.I11li1(i, i2, size());
            return this.f6639ill.subList(ILil(i2), ILil(i)).reverse();
        }

        public I1I(ImmutableList immutableList) {
            this.f6639ill = immutableList;
        }

        public final int IL1Iii(int i) {
            return (size() - 1) - i;
        }

        public final int ILil(int i) {
            return size() - i;
        }

        @Override // java.util.List
        public Object get(int i) {
            p016IiL.LlLI1.Lil(i, size());
            return this.f6639ill.get(IL1Iii(i));
        }

        @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.iterator();
        }

        @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection
        public Object writeReplace() {
            return super.writeReplace();
        }
    }

    public static final class IL1Iii extends ImmutableCollection.IL1Iii {
        public IL1Iii() {
            this(4);
        }

        @Override // com.google.common.collect.ImmutableCollection.ILil
        /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public ImmutableList Ilil() {
            this.f26526I1I = true;
            return ImmutableList.asImmutableList(this.f26527IL1Iii, this.f26528ILil);
        }

        public ImmutableList Lil(Comparator comparator) {
            this.f26526I1I = true;
            Arrays.sort(this.f26527IL1Iii, 0, this.f26528ILil, comparator);
            return ImmutableList.asImmutableList(this.f26527IL1Iii, this.f26528ILil);
        }

        public IL1Iii(int i) {
            super(i);
        }

        public IL1Iii LlLI1(IL1Iii iL1Iii) {
            m5973IiL(iL1Iii.f26527IL1Iii, iL1Iii.f26528ILil);
            return this;
        }

        public IL1Iii ILL(Object... objArr) {
            super.ILil(objArr);
            return this;
        }

        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
        public IL1Iii m5979Ll1(Iterable iterable) {
            super.I1I(iterable);
            return this;
        }

        /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
        public IL1Iii m5980lIiI(Iterator it) {
            super.m5977IL(it);
            return this;
        }

        @Override // com.google.common.collect.ImmutableCollection.ILil
        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public IL1Iii IL1Iii(Object obj) {
            super.m5975iILLL1(obj);
            return this;
        }
    }

    public static class ILil extends com.google.common.collect.ILil {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final ImmutableList f6640L11;

        @Override // com.google.common.collect.ILil
        public Object IL1Iii(int i) {
            return this.f6640L11.get(i);
        }

        public ILil(ImmutableList immutableList, int i) {
            super(immutableList.size(), i);
            this.f6640L11 = immutableList;
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.ImmutableList$I丨L, reason: invalid class name */
    public static class IL implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Object[] f6641ill;

        public Object readResolve() {
            return ImmutableList.copyOf(this.f6641ill);
        }

        public IL(Object[] objArr) {
            this.f6641ill = objArr;
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.ImmutableList$l丨Li1LL, reason: invalid class name */
    public class lLi1LL extends ImmutableList {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final transient int f6643ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final transient int f6644;

        @Override // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return true;
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator() {
            return super.listIterator();
        }

        public lLi1LL(int i, int i2) {
            this.f6643ill = i;
            this.f6644 = i2;
        }

        @Override // java.util.List
        public Object get(int i) {
            p016IiL.LlLI1.Lil(i, this.f6644);
            return ImmutableList.this.get(i + this.f6643ill);
        }

        @Override // com.google.common.collect.ImmutableCollection
        public Object[] internalArray() {
            return ImmutableList.this.internalArray();
        }

        @Override // com.google.common.collect.ImmutableCollection
        public int internalArrayEnd() {
            return ImmutableList.this.internalArrayStart() + this.f6643ill + this.f6644;
        }

        @Override // com.google.common.collect.ImmutableCollection
        public int internalArrayStart() {
            return ImmutableList.this.internalArrayStart() + this.f6643ill;
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator(int i) {
            return super.listIterator(i);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f6644;
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public ImmutableList subList(int i, int i2) {
            p016IiL.LlLI1.I11li1(i, i2, this.f6644);
            ImmutableList immutableList = ImmutableList.this;
            int i3 = this.f6643ill;
            return immutableList.subList(i + i3, i2 + i3);
        }

        @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.iterator();
        }

        @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection
        public Object writeReplace() {
            return super.writeReplace();
        }
    }

    public static <E> ImmutableList<E> asImmutableList(Object[] objArr) {
        return asImmutableList(objArr, objArr.length);
    }

    public static <E> ImmutableList<E> copyOf(Iterable<? extends E> iterable) {
        p016IiL.LlLI1.m416llL1ii(iterable);
        return iterable instanceof Collection ? copyOf((Collection) iterable) : copyOf(iterable.iterator());
    }

    public static <E> ImmutableList<E> of() {
        return LLL1.f6768L11;
    }

    public static <E extends Comparable<? super E>> ImmutableList<E> sortedCopyOf(Iterable<? extends E> iterable) {
        Comparable[] comparableArr = (Comparable[]) LllL.m6326llL1ii(iterable, new Comparable[0]);
        ii1.ILil(comparableArr);
        Arrays.sort(comparableArr);
        return asImmutableList(comparableArr);
    }

    @Override // com.google.common.collect.ImmutableCollection
    @Deprecated
    public final ImmutableList<E> asList() {
        return this;
    }

    public static <E> ImmutableList<E> asImmutableList(Object[] objArr, int i) {
        return i == 0 ? of() : new LLL1(objArr, i);
    }

    public static <E> IL1Iii builder() {
        return new IL1Iii();
    }

    public static <E> IL1Iii builderWithExpectedSize(int i) {
        AbstractC2034i.ILil(i, "expectedSize");
        return new IL1Iii(i);
    }

    public static <E> ImmutableList<E> of(E e) {
        return construct(e);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // java.util.List
    @Deprecated
    public final void add(int i, E e) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final boolean addAll(int i, Collection<? extends E> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        return LLIIllII.m6056IL(this, obj);
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public liIlil iterator() {
        return listIterator();
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        return LLIIllII.m6062lLi1LL(this, obj);
    }

    @Override // java.util.List
    @Deprecated
    public final E remove(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final E set(int i, E e) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public ImmutableList<E> subList(int i, int i2) {
        p016IiL.LlLI1.I11li1(i, i2, size());
        int i3 = i2 - i;
        return i3 == size() ? this : i3 == 0 ? of() : subListUnchecked(i, i2);
    }

    public ImmutableList<E> subListUnchecked(int i, int i2) {
        return new lLi1LL(i, i2 - i);
    }

    @Override // com.google.common.collect.ImmutableCollection
    public Object writeReplace() {
        return new IL(toArray());
    }

    private static <E> ImmutableList<E> construct(Object... objArr) {
        return asImmutableList(ii1.ILil(objArr));
    }

    public static <E> ImmutableList<E> of(E e, E e2) {
        return construct(e, e2);
    }

    public static <E> Collector<E, ?, ImmutableList<E>> toImmutableList() {
        return IIi1II.I11L();
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        if (indexOf(obj) >= 0) {
            return true;
        }
        return false;
    }

    @Override // com.google.common.collect.ImmutableCollection
    public int copyIntoArray(Object[] objArr, int i) {
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            objArr[i + i2] = get(i2);
        }
        return i + size;
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        return LLIIllII.I1I(this, obj);
    }

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        int size = size();
        int i = 1;
        for (int i2 = 0; i2 < size; i2++) {
            i = ~(~((i * 31) + get(i2).hashCode()));
        }
        return i;
    }

    @Override // java.util.List
    public I1L listIterator() {
        return listIterator(0);
    }

    public ImmutableList<E> reverse() {
        if (size() <= 1) {
            return this;
        }
        return new I1I(this);
    }

    public static <E> ImmutableList<E> of(E e, E e2, E e3) {
        return construct(e, e2, e3);
    }

    @Override // java.util.List
    public I1L listIterator(int i) {
        p016IiL.LlLI1.iIi1(i, size());
        if (isEmpty()) {
            return EMPTY_ITR;
        }
        return new ILil(this, i);
    }

    public static <E> ImmutableList<E> copyOf(Collection<? extends E> collection) {
        if (collection instanceof ImmutableCollection) {
            ImmutableList<E> immutableListAsList = ((ImmutableCollection) collection).asList();
            return immutableListAsList.isPartialView() ? asImmutableList(immutableListAsList.toArray()) : immutableListAsList;
        }
        return construct(collection.toArray());
    }

    public static <E> ImmutableList<E> of(E e, E e2, E e3, E e4) {
        return construct(e, e2, e3, e4);
    }

    public static <E> ImmutableList<E> sortedCopyOf(Comparator<? super E> comparator, Iterable<? extends E> iterable) {
        p016IiL.LlLI1.m416llL1ii(comparator);
        Object[] objArrLlLI1 = LllL.LlLI1(iterable);
        ii1.ILil(objArrLlLI1);
        Arrays.sort(objArrLlLI1, comparator);
        return asImmutableList(objArrLlLI1);
    }

    public static <E> ImmutableList<E> of(E e, E e2, E e3, E e4, E e5) {
        return construct(e, e2, e3, e4, e5);
    }

    public static <E> ImmutableList<E> of(E e, E e2, E e3, E e4, E e5, E e6) {
        return construct(e, e2, e3, e4, e5, e6);
    }

    public static <E> ImmutableList<E> of(E e, E e2, E e3, E e4, E e5, E e6, E e7) {
        return construct(e, e2, e3, e4, e5, e6, e7);
    }

    public static <E> ImmutableList<E> copyOf(Iterator<? extends E> it) {
        if (!it.hasNext()) {
            return of();
        }
        E next = it.next();
        if (!it.hasNext()) {
            return of((Object) next);
        }
        return new IL1Iii().IL1Iii(next).m5980lIiI(it).Ilil();
    }

    public static <E> ImmutableList<E> of(E e, E e2, E e3, E e4, E e5, E e6, E e7, E e8) {
        return construct(e, e2, e3, e4, e5, e6, e7, e8);
    }

    public static <E> ImmutableList<E> of(E e, E e2, E e3, E e4, E e5, E e6, E e7, E e8, E e9) {
        return construct(e, e2, e3, e4, e5, e6, e7, e8, e9);
    }

    public static <E> ImmutableList<E> of(E e, E e2, E e3, E e4, E e5, E e6, E e7, E e8, E e9, E e10) {
        return construct(e, e2, e3, e4, e5, e6, e7, e8, e9, e10);
    }

    public static <E> ImmutableList<E> of(E e, E e2, E e3, E e4, E e5, E e6, E e7, E e8, E e9, E e10, E e11) {
        return construct(e, e2, e3, e4, e5, e6, e7, e8, e9, e10, e11);
    }

    @SafeVarargs
    public static <E> ImmutableList<E> of(E e, E e2, E e3, E e4, E e5, E e6, E e7, E e8, E e9, E e10, E e11, E e12, E... eArr) {
        p016IiL.LlLI1.Ilil(eArr.length <= 2147483635, "the total number of elements must fit in an int");
        Object[] objArr = new Object[eArr.length + 12];
        objArr[0] = e;
        objArr[1] = e2;
        objArr[2] = e3;
        objArr[3] = e4;
        objArr[4] = e5;
        objArr[5] = e6;
        objArr[6] = e7;
        objArr[7] = e8;
        objArr[8] = e9;
        objArr[9] = e10;
        objArr[10] = e11;
        objArr[11] = e12;
        System.arraycopy(eArr, 0, objArr, 12, eArr.length);
        return construct(objArr);
    }

    public static <E> ImmutableList<E> copyOf(E[] eArr) {
        if (eArr.length == 0) {
            return of();
        }
        return construct((Object[]) eArr.clone());
    }
}
