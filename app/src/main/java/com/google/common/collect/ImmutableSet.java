package com.google.common.collect;

import com.google.common.collect.ImmutableCollection;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;
import java.util.stream.Collector;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public abstract class ImmutableSet<E> extends ImmutableCollection<E> implements Set<E> {
    private static final int CUTOFF = 751619276;
    private static final double DESIRED_LOAD_FACTOR = 0.7d;
    static final int MAX_TABLE_SIZE = 1073741824;
    private static final long serialVersionUID = 912559;
    private transient ImmutableList<E> asList;

    public static class IL1Iii extends ImmutableCollection.IL1Iii {

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public int f26546Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public Object[] f6702IL;

        public IL1Iii() {
            super(4);
        }

        public IL1Iii(int i, boolean z) {
            super(i);
            if (z) {
                this.f6702IL = new Object[ImmutableSet.chooseTableSize(i)];
            }
        }

        public IL1Iii ILL(Object... objArr) {
            if (this.f6702IL == null) {
                super.ILil(objArr);
                return this;
            }
            for (Object obj : objArr) {
                IL1Iii(obj);
            }
            return this;
        }

        /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
        public final void m6010ILl(Object obj) {
            Objects.requireNonNull(this.f6702IL);
            int length = this.f6702IL.length - 1;
            int iHashCode = obj.hashCode();
            int iI1I = AbstractC2016l11.I1I(iHashCode);
            while (true) {
                int i = iI1I & length;
                Object[] objArr = this.f6702IL;
                Object obj2 = objArr[i];
                if (obj2 == null) {
                    objArr[i] = obj;
                    this.f26546Ilil += iHashCode;
                    super.m5975iILLL1(obj);
                    return;
                } else if (obj2.equals(obj)) {
                    return;
                } else {
                    iI1I = i + 1;
                }
            }
        }

        @Override // com.google.common.collect.ImmutableCollection.ILil
        /* JADX INFO: renamed from: Lil, reason: merged with bridge method [inline-methods] */
        public ImmutableSet Ilil() {
            ImmutableSet immutableSetConstruct;
            int i = this.f26528ILil;
            if (i == 0) {
                return ImmutableSet.of();
            }
            if (i == 1) {
                Object obj = this.f26527IL1Iii[0];
                Objects.requireNonNull(obj);
                return ImmutableSet.of(obj);
            }
            if (this.f6702IL == null || ImmutableSet.chooseTableSize(i) != this.f6702IL.length) {
                immutableSetConstruct = ImmutableSet.construct(this.f26528ILil, this.f26527IL1Iii);
                this.f26528ILil = immutableSetConstruct.size();
            } else {
                Object[] objArrCopyOf = ImmutableSet.shouldTrim(this.f26528ILil, this.f26527IL1Iii.length) ? Arrays.copyOf(this.f26527IL1Iii, this.f26528ILil) : this.f26527IL1Iii;
                immutableSetConstruct = new C2006iIli(objArrCopyOf, this.f26546Ilil, this.f6702IL, r5.length - 1, this.f26528ILil);
            }
            this.f26526I1I = true;
            this.f6702IL = null;
            return immutableSetConstruct;
        }

        public IL1Iii LlLI1(IL1Iii iL1Iii) {
            if (this.f6702IL == null) {
                m5973IiL(iL1Iii.f26527IL1Iii, iL1Iii.f26528ILil);
                return this;
            }
            for (int i = 0; i < iL1Iii.f26528ILil; i++) {
                Object obj = iL1Iii.f26527IL1Iii[i];
                Objects.requireNonNull(obj);
                IL1Iii(obj);
            }
            return this;
        }

        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
        public IL1Iii mo6011Ll1(Iterable iterable) {
            p016IiL.LlLI1.m416llL1ii(iterable);
            if (this.f6702IL != null) {
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    IL1Iii(it.next());
                }
                return this;
            }
            super.I1I(iterable);
            return this;
        }

        /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
        public IL1Iii mo6012lIiI(Iterator it) {
            p016IiL.LlLI1.m416llL1ii(it);
            while (it.hasNext()) {
                IL1Iii(it.next());
            }
            return this;
        }

        @Override // com.google.common.collect.ImmutableCollection.ILil
        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public IL1Iii IL1Iii(Object obj) {
            p016IiL.LlLI1.m416llL1ii(obj);
            if (this.f6702IL != null && ImmutableSet.chooseTableSize(this.f26528ILil) <= this.f6702IL.length) {
                m6010ILl(obj);
                return this;
            }
            this.f6702IL = null;
            super.m5975iILLL1(obj);
            return this;
        }
    }

    public static class ILil implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Object[] f6703ill;

        public Object readResolve() {
            return ImmutableSet.copyOf(this.f6703ill);
        }

        public ILil(Object[] objArr) {
            this.f6703ill = objArr;
        }
    }

    public static int chooseTableSize(int i) {
        int iMax = Math.max(i, 2);
        if (iMax >= CUTOFF) {
            p016IiL.LlLI1.Ilil(iMax < 1073741824, "collection too large");
            return 1073741824;
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1) << 1;
        while (((double) iHighestOneBit) * DESIRED_LOAD_FACTOR < iMax) {
            iHighestOneBit <<= 1;
        }
        return iHighestOneBit;
    }

    public static <E> ImmutableSet<E> copyOf(Collection<? extends E> collection) {
        if ((collection instanceof ImmutableSet) && !(collection instanceof SortedSet)) {
            ImmutableSet<E> immutableSet = (ImmutableSet) collection;
            if (!immutableSet.isPartialView()) {
                return immutableSet;
            }
        }
        Object[] array = collection.toArray();
        return construct(array.length, array);
    }

    public static <E> ImmutableSet<E> of() {
        return C2006iIli.f26593LLL;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean shouldTrim(int i, int i2) {
        return i < (i2 >> 1) + (i2 >> 2);
    }

    public boolean isHashCodeFast() {
        return false;
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public abstract liIlil iterator();

    public static <E> IL1Iii builder() {
        return new IL1Iii();
    }

    public static <E> IL1Iii builderWithExpectedSize(int i) {
        AbstractC2034i.ILil(i, "expectedSize");
        return new IL1Iii(i, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <E> ImmutableSet<E> construct(int i, Object... objArr) {
        if (i == 0) {
            return of();
        }
        if (i == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return of(obj);
        }
        int iChooseTableSize = chooseTableSize(i);
        Object[] objArr2 = new Object[iChooseTableSize];
        int i2 = iChooseTableSize - 1;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            Object objIL1Iii = ii1.IL1Iii(objArr[i5], i5);
            int iHashCode = objIL1Iii.hashCode();
            int iI1I = AbstractC2016l11.I1I(iHashCode);
            while (true) {
                int i6 = iI1I & i2;
                Object obj2 = objArr2[i6];
                if (obj2 == null) {
                    objArr[i4] = objIL1Iii;
                    objArr2[i6] = objIL1Iii;
                    i3 += iHashCode;
                    i4++;
                    break;
                }
                if (obj2.equals(objIL1Iii)) {
                    break;
                }
                iI1I++;
            }
        }
        Arrays.fill(objArr, i4, i, (Object) null);
        if (i4 == 1) {
            Object obj3 = objArr[0];
            Objects.requireNonNull(obj3);
            return new iiLl(obj3);
        }
        if (chooseTableSize(i4) < iChooseTableSize / 2) {
            return construct(i4, objArr);
        }
        if (shouldTrim(i4, objArr.length)) {
            objArr = Arrays.copyOf(objArr, i4);
        }
        return new C2006iIli(objArr, i3, objArr2, i2, i4);
    }

    public static <E> ImmutableSet<E> of(E e) {
        return new iiLl(e);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // com.google.common.collect.ImmutableCollection
    public ImmutableList<E> asList() {
        ImmutableList<E> immutableList = this.asList;
        if (immutableList != null) {
            return immutableList;
        }
        ImmutableList<E> immutableListCreateAsList = createAsList();
        this.asList = immutableListCreateAsList;
        return immutableListCreateAsList;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof ImmutableSet) && isHashCodeFast() && ((ImmutableSet) obj).isHashCodeFast() && hashCode() != obj.hashCode()) {
            return false;
        }
        return AbstractC2021liIi.IL1Iii(this, obj);
    }

    @Override // com.google.common.collect.ImmutableCollection
    public Object writeReplace() {
        return new ILil(toArray());
    }

    public static <E> ImmutableSet<E> of(E e, E e2) {
        return construct(2, e, e2);
    }

    public static <E> Collector<E, ?, ImmutableSet<E>> toImmutableSet() {
        return IIi1II.m5852L111();
    }

    public ImmutableList<E> createAsList() {
        return ImmutableList.asImmutableList(toArray());
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return AbstractC2021liIi.m6223IL(this);
    }

    public static <E> ImmutableSet<E> of(E e, E e2, E e3) {
        return construct(3, e, e2, e3);
    }

    public static <E> ImmutableSet<E> of(E e, E e2, E e3, E e4) {
        return construct(4, e, e2, e3, e4);
    }

    public static <E> ImmutableSet<E> copyOf(Iterable<? extends E> iterable) {
        if (iterable instanceof Collection) {
            return copyOf((Collection) iterable);
        }
        return copyOf(iterable.iterator());
    }

    public static <E> ImmutableSet<E> of(E e, E e2, E e3, E e4, E e5) {
        return construct(5, e, e2, e3, e4, e5);
    }

    @SafeVarargs
    public static <E> ImmutableSet<E> of(E e, E e2, E e3, E e4, E e5, E e6, E... eArr) {
        p016IiL.LlLI1.Ilil(eArr.length <= 2147483641, "the total number of elements must fit in an int");
        int length = eArr.length + 6;
        Object[] objArr = new Object[length];
        objArr[0] = e;
        objArr[1] = e2;
        objArr[2] = e3;
        objArr[3] = e4;
        objArr[4] = e5;
        objArr[5] = e6;
        System.arraycopy(eArr, 0, objArr, 6, eArr.length);
        return construct(length, objArr);
    }

    public static <E> ImmutableSet<E> copyOf(Iterator<? extends E> it) {
        if (!it.hasNext()) {
            return of();
        }
        E next = it.next();
        if (!it.hasNext()) {
            return of((Object) next);
        }
        return new IL1Iii().IL1Iii(next).mo6012lIiI(it).Ilil();
    }

    public static <E> ImmutableSet<E> copyOf(E[] eArr) {
        int length = eArr.length;
        if (length == 0) {
            return of();
        }
        if (length != 1) {
            return construct(eArr.length, (Object[]) eArr.clone());
        }
        return of((Object) eArr[0]);
    }
}
