package com.google.common.collect;

import com.google.common.collect.ImmutableSet;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.SortedSet;
import java.util.stream.Collector;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class ImmutableSortedSet<E> extends ImmutableSet<E> implements NavigableSet<E>, InterfaceC2022li {
    private static final long serialVersionUID = 912559;
    final transient Comparator<? super E> comparator;
    transient ImmutableSortedSet<E> descendingSet;

    public static final class IL1Iii extends ImmutableSet.IL1Iii {

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public final Comparator f6718lLi1LL;

        public IL1Iii(Comparator comparator) {
            this.f6718lLi1LL = (Comparator) p016IiL.LlLI1.m416llL1ii(comparator);
        }

        @Override // com.google.common.collect.ImmutableSet.IL1Iii
        /* JADX INFO: renamed from: I11li1, reason: merged with bridge method [inline-methods] */
        public ImmutableSortedSet Ilil() {
            ImmutableSortedSet immutableSortedSetConstruct = ImmutableSortedSet.construct(this.f6718lLi1LL, this.f26528ILil, this.f26527IL1Iii);
            this.f26528ILil = immutableSortedSetConstruct.size();
            this.f26526I1I = true;
            return immutableSortedSetConstruct;
        }

        public IL1Iii(Comparator comparator, int i) {
            super(i, false);
            this.f6718lLi1LL = (Comparator) p016IiL.LlLI1.m416llL1ii(comparator);
        }

        @Override // com.google.common.collect.ImmutableSet.IL1Iii
        /* JADX INFO: renamed from: iIi1, reason: merged with bridge method [inline-methods] */
        public IL1Iii mo6011Ll1(Iterable iterable) {
            super.mo6011Ll1(iterable);
            return this;
        }

        @Override // com.google.common.collect.ImmutableSet.IL1Iii
        /* JADX INFO: renamed from: iIlLiL, reason: merged with bridge method [inline-methods] */
        public IL1Iii mo6012lIiI(Iterator it) {
            super.mo6012lIiI(it);
            return this;
        }

        @Override // com.google.common.collect.ImmutableSet.IL1Iii
        /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public IL1Iii ILL(Object... objArr) {
            super.ILL(objArr);
            return this;
        }

        @Override // com.google.common.collect.ImmutableSet.IL1Iii
        /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public IL1Iii IL1Iii(Object obj) {
            super.IL1Iii(obj);
            return this;
        }

        @Override // com.google.common.collect.ImmutableSet.IL1Iii
        /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public IL1Iii LlLI1(ImmutableSet.IL1Iii iL1Iii) {
            super.LlLI1(iL1Iii);
            return this;
        }
    }

    public static class ILil implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Comparator f6719ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final Object[] f6720;

        public Object readResolve() {
            return new IL1Iii(this.f6719ill).ILL(this.f6720).Ilil();
        }

        public ILil(Comparator comparator, Object[] objArr) {
            this.f6719ill = comparator;
            this.f6720 = objArr;
        }
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>([TE;)Lcom/google/common/collect/ImmutableSortedSet<TE;>; */
    public static ImmutableSortedSet copyOf(Comparable[] comparableArr) {
        return construct(AbstractC2026llL1.m6249lLi1LL(), comparableArr.length, (Comparable[]) comparableArr.clone());
    }

    public static <E> ImmutableSortedSet<E> of() {
        return LIL1li.f7054;
    }

    @Override // java.util.NavigableSet
    public E ceiling(E e) {
        return (E) LllL.m6327lLi1LL(tailSet((Object) e, true), null);
    }

    public abstract ImmutableSortedSet<E> createDescendingSet();

    @Override // java.util.NavigableSet
    public abstract liIlil descendingIterator();

    @Override // java.util.NavigableSet
    public E floor(E e) {
        return (E) lILIlI.Lil(headSet((Object) e, true).descendingIterator(), null);
    }

    public abstract ImmutableSortedSet<E> headSetImpl(E e, boolean z);

    @Override // java.util.NavigableSet
    public E higher(E e) {
        return (E) LllL.m6327lLi1LL(tailSet((Object) e, false), null);
    }

    public abstract int indexOf(Object obj);

    @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public abstract liIlil iterator();

    @Override // java.util.NavigableSet
    public E lower(E e) {
        return (E) lILIlI.Lil(headSet((Object) e, false).descendingIterator(), null);
    }

    public abstract ImmutableSortedSet<E> subSetImpl(E e, boolean z, E e2, boolean z2);

    public abstract ImmutableSortedSet<E> tailSetImpl(E e, boolean z);

    public int unsafeCompare(Object obj, Object obj2) {
        return unsafeCompare(this.comparator, obj, obj2);
    }

    @Deprecated
    public static <E> IL1Iii builder() {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static <E> IL1Iii builderWithExpectedSize(int i) {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <E> ImmutableSortedSet<E> construct(Comparator<? super E> comparator, int i, E... eArr) {
        if (i == 0) {
            return emptySet(comparator);
        }
        ii1.I1I(eArr, i);
        Arrays.sort(eArr, 0, i, comparator);
        int i2 = 1;
        for (int i3 = 1; i3 < i; i3++) {
            I1.I1I i1i = (Object) eArr[i3];
            if (comparator.compare(i1i, (Object) eArr[i2 - 1]) != 0) {
                eArr[i2] = i1i;
                i2++;
            }
        }
        Arrays.fill(eArr, i2, i, (Object) null);
        if (i2 < eArr.length / 2) {
            eArr = (E[]) Arrays.copyOf(eArr, i2);
        }
        return new LIL1li(ImmutableList.asImmutableList(eArr, i2), comparator);
    }

    public static <E> ImmutableSortedSet<E> copyOf(Iterable<? extends E> iterable) {
        return copyOf(AbstractC2026llL1.m6249lLi1LL(), iterable);
    }

    public static <E extends Comparable<?>> IL1Iii naturalOrder() {
        return new IL1Iii(AbstractC2026llL1.m6249lLi1LL());
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;)Lcom/google/common/collect/ImmutableSortedSet<TE;>; */
    public static ImmutableSortedSet of(Comparable comparable) {
        return new LIL1li(ImmutableList.of(comparable), AbstractC2026llL1.m6249lLi1LL());
    }

    public static <E> IL1Iii orderedBy(Comparator<E> comparator) {
        return new IL1Iii(comparator);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <E extends Comparable<?>> IL1Iii reverseOrder() {
        return new IL1Iii(Collections.reverseOrder());
    }

    @Deprecated
    public static <E> Collector<E, ?, ImmutableSet<E>> toImmutableSet() {
        throw new UnsupportedOperationException();
    }

    public static int unsafeCompare(Comparator<?> comparator, Object obj, Object obj2) {
        return comparator.compare(obj, obj2);
    }

    @Override // java.util.SortedSet, com.google.common.collect.InterfaceC2022li
    public Comparator<? super E> comparator() {
        return this.comparator;
    }

    @Override // java.util.NavigableSet
    public ImmutableSortedSet<E> descendingSet() {
        ImmutableSortedSet<E> immutableSortedSet = this.descendingSet;
        if (immutableSortedSet != null) {
            return immutableSortedSet;
        }
        ImmutableSortedSet<E> immutableSortedSetCreateDescendingSet = createDescendingSet();
        this.descendingSet = immutableSortedSetCreateDescendingSet;
        immutableSortedSetCreateDescendingSet.descendingSet = this;
        return immutableSortedSetCreateDescendingSet;
    }

    @Override // java.util.NavigableSet
    @Deprecated
    public final E pollFirst() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet
    @Deprecated
    public final E pollLast() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
    public Object writeReplace() {
        return new ILil(this.comparator, toArray());
    }

    public ImmutableSortedSet(Comparator<? super E> comparator) {
        this.comparator = comparator;
    }

    public static <E> ImmutableSortedSet<E> copyOfSorted(SortedSet<E> sortedSet) {
        Comparator comparatorIL1Iii = I1Iili1.IL1Iii(sortedSet);
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) sortedSet);
        if (immutableListCopyOf.isEmpty()) {
            return emptySet(comparatorIL1Iii);
        }
        return new LIL1li(immutableListCopyOf, comparatorIL1Iii);
    }

    public static <E> LIL1li emptySet(Comparator<? super E> comparator) {
        if (AbstractC2026llL1.m6249lLi1LL().equals(comparator)) {
            return LIL1li.f7054;
        }
        return new LIL1li(ImmutableList.of(), comparator);
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;TE;)Lcom/google/common/collect/ImmutableSortedSet<TE;>; */
    public static ImmutableSortedSet of(Comparable comparable, Comparable comparable2) {
        return construct(AbstractC2026llL1.m6249lLi1LL(), 2, comparable, comparable2);
    }

    public static <E> Collector<E, ?, ImmutableSortedSet<E>> toImmutableSortedSet(Comparator<? super E> comparator) {
        return IIi1II.m5857l1IIi1(comparator);
    }

    @Override // java.util.SortedSet
    public E first() {
        return (E) iterator().next();
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public ImmutableSortedSet<E> headSet(E e) {
        return headSet((Object) e, false);
    }

    @Override // java.util.SortedSet
    public E last() {
        return (E) descendingIterator().next();
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public ImmutableSortedSet<E> subSet(E e, E e2) {
        return subSet((Object) e, true, (Object) e2, false);
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public ImmutableSortedSet<E> tailSet(E e) {
        return tailSet((Object) e, true);
    }

    public static <E> ImmutableSortedSet<E> copyOf(Collection<? extends E> collection) {
        return copyOf((Comparator) AbstractC2026llL1.m6249lLi1LL(), (Collection) collection);
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;TE;TE;)Lcom/google/common/collect/ImmutableSortedSet<TE;>; */
    public static ImmutableSortedSet of(Comparable comparable, Comparable comparable2, Comparable comparable3) {
        return construct(AbstractC2026llL1.m6249lLi1LL(), 3, comparable, comparable2, comparable3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.NavigableSet
    public ImmutableSortedSet<E> headSet(E e, boolean z) {
        return headSetImpl(p016IiL.LlLI1.m416llL1ii(e), z);
    }

    @Override // java.util.NavigableSet
    public ImmutableSortedSet<E> subSet(E e, boolean z, E e2, boolean z2) {
        p016IiL.LlLI1.m416llL1ii(e);
        p016IiL.LlLI1.m416llL1ii(e2);
        p016IiL.LlLI1.m409IL(this.comparator.compare(e, e2) <= 0);
        return subSetImpl(e, z, e2, z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.NavigableSet
    public ImmutableSortedSet<E> tailSet(E e, boolean z) {
        return tailSetImpl(p016IiL.LlLI1.m416llL1ii(e), z);
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;TE;TE;TE;)Lcom/google/common/collect/ImmutableSortedSet<TE;>; */
    public static ImmutableSortedSet of(Comparable comparable, Comparable comparable2, Comparable comparable3, Comparable comparable4) {
        return construct(AbstractC2026llL1.m6249lLi1LL(), 4, comparable, comparable2, comparable3, comparable4);
    }

    public static <E> ImmutableSortedSet<E> copyOf(Iterator<? extends E> it) {
        return copyOf(AbstractC2026llL1.m6249lLi1LL(), it);
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;TE;TE;TE;TE;)Lcom/google/common/collect/ImmutableSortedSet<TE;>; */
    public static ImmutableSortedSet of(Comparable comparable, Comparable comparable2, Comparable comparable3, Comparable comparable4, Comparable comparable5) {
        return construct(AbstractC2026llL1.m6249lLi1LL(), 5, comparable, comparable2, comparable3, comparable4, comparable5);
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;TE;TE;TE;TE;TE;[TE;)Lcom/google/common/collect/ImmutableSortedSet<TE;>; */
    public static ImmutableSortedSet of(Comparable comparable, Comparable comparable2, Comparable comparable3, Comparable comparable4, Comparable comparable5, Comparable comparable6, Comparable... comparableArr) {
        int length = comparableArr.length + 6;
        Comparable[] comparableArr2 = new Comparable[length];
        comparableArr2[0] = comparable;
        comparableArr2[1] = comparable2;
        comparableArr2[2] = comparable3;
        comparableArr2[3] = comparable4;
        comparableArr2[4] = comparable5;
        comparableArr2[5] = comparable6;
        System.arraycopy(comparableArr, 0, comparableArr2, 6, comparableArr.length);
        return construct(AbstractC2026llL1.m6249lLi1LL(), length, comparableArr2);
    }

    public static <E> ImmutableSortedSet<E> copyOf(Comparator<? super E> comparator, Iterator<? extends E> it) {
        return new IL1Iii(comparator).mo6012lIiI(it).Ilil();
    }

    public static <E> ImmutableSortedSet<E> copyOf(Comparator<? super E> comparator, Iterable<? extends E> iterable) {
        p016IiL.LlLI1.m416llL1ii(comparator);
        if (I1Iili1.ILil(comparator, iterable) && (iterable instanceof ImmutableSortedSet)) {
            ImmutableSortedSet<E> immutableSortedSet = (ImmutableSortedSet) iterable;
            if (!immutableSortedSet.isPartialView()) {
                return immutableSortedSet;
            }
        }
        Object[] objArrLlLI1 = LllL.LlLI1(iterable);
        return construct(comparator, objArrLlLI1.length, objArrLlLI1);
    }

    public static <E> ImmutableSortedSet<E> copyOf(Comparator<? super E> comparator, Collection<? extends E> collection) {
        return copyOf((Comparator) comparator, (Iterable) collection);
    }

    @Deprecated
    public static <E> ImmutableSortedSet<E> of(E e) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static <Z> ImmutableSortedSet<Z> copyOf(Z[] zArr) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static <E> ImmutableSortedSet<E> of(E e, E e2) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static <E> ImmutableSortedSet<E> of(E e, E e2, E e3) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static <E> ImmutableSortedSet<E> of(E e, E e2, E e3, E e4) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static <E> ImmutableSortedSet<E> of(E e, E e2, E e3, E e4, E e5) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static <E> ImmutableSortedSet<E> of(E e, E e2, E e3, E e4, E e5, E e6, E... eArr) {
        throw new UnsupportedOperationException();
    }
}
