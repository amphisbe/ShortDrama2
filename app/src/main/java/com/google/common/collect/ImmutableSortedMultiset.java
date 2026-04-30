package com.google.common.collect;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMultiset;
import com.google.common.collect.il1L;
import com.google.common.math.IL;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.ToIntFunction;
import java.util.stream.Collector;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class ImmutableSortedMultiset<E> extends ImmutableMultiset<E> implements Ii1I1LlI {
    private static final long serialVersionUID = 912559;
    transient ImmutableSortedMultiset<E> descendingMultiset;

    public static class IL1Iii extends ImmutableMultiset.ILil {

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public Object[] f26548Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final Comparator f6711IL;

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public boolean f6712IiL;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public int f6713iILLL1;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public int[] f6714lLi1LL;

        public IL1Iii(Comparator comparator) {
            super(true);
            this.f6711IL = (Comparator) p016IiL.LlLI1.m416llL1ii(comparator);
            this.f26548Ilil = new Object[4];
            this.f6714lLi1LL = new int[4];
        }

        public final void I11li1() {
            iIlLiL(false);
            int i = 0;
            int i2 = 0;
            while (true) {
                int i3 = this.f6713iILLL1;
                if (i >= i3) {
                    Arrays.fill(this.f26548Ilil, i2, i3, (Object) null);
                    Arrays.fill(this.f6714lLi1LL, i2, this.f6713iILLL1, 0);
                    this.f6713iILLL1 = i2;
                    return;
                }
                int[] iArr = this.f6714lLi1LL;
                int i4 = iArr[i];
                if (i4 > 0) {
                    Object[] objArr = this.f26548Ilil;
                    objArr[i2] = objArr[i];
                    iArr[i2] = i4;
                    i2++;
                }
                i++;
            }
        }

        @Override // com.google.common.collect.ImmutableMultiset.ILil
        /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public IL1Iii IL1Iii(Object obj) {
            return ILL(obj, 1);
        }

        @Override // com.google.common.collect.ImmutableMultiset.ILil
        /* JADX INFO: renamed from: Lil, reason: merged with bridge method [inline-methods] */
        public IL1Iii mo5997IiL(Object... objArr) {
            for (Object obj : objArr) {
                IL1Iii(obj);
            }
            return this;
        }

        @Override // com.google.common.collect.ImmutableMultiset.ILil
        /* JADX INFO: renamed from: LlLI1, reason: merged with bridge method [inline-methods] */
        public IL1Iii mo5999L11I(Iterable iterable) {
            if (iterable instanceof il1L) {
                for (il1L.IL1Iii iL1Iii : ((il1L) iterable).entrySet()) {
                    ILL(iL1Iii.getElement(), iL1Iii.getCount());
                }
            } else {
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    IL1Iii(it.next());
                }
            }
            return this;
        }

        public final void iIlLiL(boolean z) {
            int i = this.f6713iILLL1;
            if (i == 0) {
                return;
            }
            Object[] objArrCopyOf = Arrays.copyOf(this.f26548Ilil, i);
            Arrays.sort(objArrCopyOf, this.f6711IL);
            int i2 = 1;
            for (int i3 = 1; i3 < objArrCopyOf.length; i3++) {
                if (this.f6711IL.compare(objArrCopyOf[i2 - 1], objArrCopyOf[i3]) < 0) {
                    objArrCopyOf[i2] = objArrCopyOf[i3];
                    i2++;
                }
            }
            Arrays.fill(objArrCopyOf, i2, this.f6713iILLL1, (Object) null);
            if (z) {
                int i4 = i2 * 4;
                int i5 = this.f6713iILLL1;
                if (i4 > i5 * 3) {
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, IL.m6339iILLL1(i5, (i5 / 2) + 1));
                }
            }
            int[] iArr = new int[objArrCopyOf.length];
            for (int i6 = 0; i6 < this.f6713iILLL1; i6++) {
                int iBinarySearch = Arrays.binarySearch(objArrCopyOf, 0, i2, this.f26548Ilil[i6], this.f6711IL);
                int i7 = this.f6714lLi1LL[i6];
                if (i7 >= 0) {
                    iArr[iBinarySearch] = iArr[iBinarySearch] + i7;
                } else {
                    iArr[iBinarySearch] = ~i7;
                }
            }
            this.f26548Ilil = objArrCopyOf;
            this.f6714lLi1LL = iArr;
            this.f6713iILLL1 = i2;
        }

        /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
        public final void m6027lL() {
            int i = this.f6713iILLL1;
            Object[] objArr = this.f26548Ilil;
            if (i == objArr.length) {
                iIlLiL(true);
            } else if (this.f6712IiL) {
                this.f26548Ilil = Arrays.copyOf(objArr, objArr.length);
            }
            this.f6712IiL = false;
        }

        @Override // com.google.common.collect.ImmutableMultiset.ILil
        /* JADX INFO: renamed from: iIi1, reason: merged with bridge method [inline-methods] */
        public ImmutableSortedMultiset Ilil() {
            I11li1();
            int i = this.f6713iILLL1;
            if (i == 0) {
                return ImmutableSortedMultiset.emptyMultiset(this.f6711IL);
            }
            LIL1li lIL1li = (LIL1li) ImmutableSortedSet.construct(this.f6711IL, i, this.f26548Ilil);
            long[] jArr = new long[this.f6713iILLL1 + 1];
            int i2 = 0;
            while (i2 < this.f6713iILLL1) {
                int i3 = i2 + 1;
                jArr[i3] = jArr[i2] + ((long) this.f6714lLi1LL[i2]);
                i2 = i3;
            }
            this.f6712IiL = true;
            return new iLiiI(lIL1li, jArr, 0, this.f6713iILLL1);
        }

        @Override // com.google.common.collect.ImmutableMultiset.ILil
        /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public IL1Iii ILL(Object obj, int i) {
            p016IiL.LlLI1.m416llL1ii(obj);
            AbstractC2034i.ILil(i, "occurrences");
            if (i == 0) {
                return this;
            }
            m6027lL();
            Object[] objArr = this.f26548Ilil;
            int i2 = this.f6713iILLL1;
            objArr[i2] = obj;
            this.f6714lLi1LL[i2] = i;
            this.f6713iILLL1 = i2 + 1;
            return this;
        }

        @Override // com.google.common.collect.ImmutableMultiset.ILil
        /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public IL1Iii mo6001il(Iterator it) {
            while (it.hasNext()) {
                IL1Iii(it.next());
            }
            return this;
        }
    }

    public static final class ILil implements Serializable {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final int[] f6715L11;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Comparator f6716ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final Object[] f6717;

        public Object readResolve() {
            int length = this.f6717.length;
            IL1Iii iL1Iii = new IL1Iii(this.f6716ill);
            for (int i = 0; i < length; i++) {
                iL1Iii.ILL(this.f6717[i], this.f6715L11[i]);
            }
            return iL1Iii.Ilil();
        }

        public ILil(Ii1I1LlI ii1I1LlI) {
            this.f6716ill = ii1I1LlI.comparator();
            int size = ii1I1LlI.entrySet().size();
            this.f6717 = new Object[size];
            this.f6715L11 = new int[size];
            int i = 0;
            for (il1L.IL1Iii iL1Iii : ii1I1LlI.entrySet()) {
                this.f6717[i] = iL1Iii.getElement();
                this.f6715L11[i] = iL1Iii.getCount();
                i++;
            }
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static /* synthetic */ int m6022IL(Object obj) {
        return 1;
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>([TE;)Lcom/google/common/collect/ImmutableSortedMultiset<TE;>; */
    public static ImmutableSortedMultiset copyOf(Comparable[] comparableArr) {
        return copyOf(AbstractC2026llL1.m6249lLi1LL(), Arrays.asList(comparableArr));
    }

    public static <E> ImmutableSortedMultiset<E> of() {
        return iLiiI.f6951lliiI1;
    }

    @Deprecated
    public static <E> Collector<E, ?, ImmutableMultiset<E>> toImmutableMultiset() {
        throw new UnsupportedOperationException();
    }

    public static <E> Collector<E, ?, ImmutableSortedMultiset<E>> toImmutableSortedMultiset(Comparator<? super E> comparator) {
        return toImmutableSortedMultiset(comparator, Function.identity(), new ToIntFunction() { // from class: com.google.common.collect.LIIIiI
            @Override // java.util.function.ToIntFunction
            public final int applyAsInt(Object obj) {
                return ImmutableSortedMultiset.m6022IL(obj);
            }
        });
    }

    @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.il1L
    public abstract /* synthetic */ int count(Object obj);

    @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.il1L
    public abstract ImmutableSortedSet<E> elementSet();

    public abstract /* synthetic */ il1L.IL1Iii firstEntry();

    @Override // com.google.common.collect.Ii1I1LlI
    public abstract ImmutableSortedMultiset<E> headMultiset(E e, BoundType boundType);

    public abstract /* synthetic */ il1L.IL1Iii lastEntry();

    @Override // com.google.common.collect.Ii1I1LlI
    public abstract ImmutableSortedMultiset<E> tailMultiset(E e, BoundType boundType);

    @Deprecated
    public static <E> IL1Iii builder() {
        throw new UnsupportedOperationException();
    }

    public static <E> ImmutableSortedMultiset<E> copyOf(Iterable<? extends E> iterable) {
        return copyOf(AbstractC2026llL1.m6249lLi1LL(), iterable);
    }

    public static <E extends Comparable<?>> IL1Iii naturalOrder() {
        return new IL1Iii(AbstractC2026llL1.m6249lLi1LL());
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;)Lcom/google/common/collect/ImmutableSortedMultiset<TE;>; */
    public static ImmutableSortedMultiset of(Comparable comparable) {
        return new iLiiI((LIL1li) ImmutableSortedSet.of(comparable), new long[]{0, 1}, 0, 1);
    }

    public static <E> IL1Iii orderedBy(Comparator<E> comparator) {
        return new IL1Iii(comparator);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <E extends Comparable<?>> IL1Iii reverseOrder() {
        return new IL1Iii(AbstractC2026llL1.m6249lLi1LL().mo6166L11I());
    }

    @Deprecated
    public static <T, E> Collector<T, ?, ImmutableMultiset<E>> toImmutableMultiset(Function<? super T, ? extends E> function, ToIntFunction<? super T> toIntFunction) {
        throw new UnsupportedOperationException();
    }

    public static <T, E> Collector<T, ?, ImmutableSortedMultiset<E>> toImmutableSortedMultiset(final Comparator<? super E> comparator, final Function<? super T, ? extends E> function, final ToIntFunction<? super T> toIntFunction) {
        p016IiL.LlLI1.m416llL1ii(comparator);
        p016IiL.LlLI1.m416llL1ii(function);
        p016IiL.LlLI1.m416llL1ii(toIntFunction);
        return Collector.of(new Supplier() { // from class: com.google.common.collect.IlIL丨il
            @Override // java.util.function.Supplier
            public final Object get() {
                return TreeMultiset.create(comparator);
            }
        }, new BiConsumer() { // from class: com.google.common.collect.LLii1I
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                ImmutableSortedMultiset.mapAndAdd(obj2, (il1L) obj, function, toIntFunction);
            }
        }, new BinaryOperator() { // from class: com.google.common.collect.Ili
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return ImmutableSortedMultiset.m6023lLi1LL((il1L) obj, (il1L) obj2);
            }
        }, new Function() { // from class: com.google.common.collect.IiL丨丨
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ImmutableSortedMultiset.copyOfSortedEntries(comparator, ((il1L) obj).entrySet());
            }
        }, new Collector.Characteristics[0]);
    }

    @Override // com.google.common.collect.Ii1I1LlI
    public ImmutableSortedMultiset<E> descendingMultiset() {
        ImmutableSortedMultiset<E> immutableSortedMultisetEmptyMultiset = this.descendingMultiset;
        if (immutableSortedMultisetEmptyMultiset == null) {
            immutableSortedMultisetEmptyMultiset = isEmpty() ? emptyMultiset(AbstractC2026llL1.ILil(comparator()).mo6166L11I()) : new IL1(this);
            this.descendingMultiset = immutableSortedMultisetEmptyMultiset;
        }
        return immutableSortedMultisetEmptyMultiset;
    }

    @Override // com.google.common.collect.Ii1I1LlI
    @Deprecated
    public final il1L.IL1Iii pollFirstEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.Ii1I1LlI
    @Deprecated
    public final il1L.IL1Iii pollLastEntry() {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.Ii1I1LlI
    public ImmutableSortedMultiset<E> subMultiset(E e, BoundType boundType, E e2, BoundType boundType2) {
        p016IiL.LlLI1.m414lIiI(comparator().compare(e, e2) <= 0, "Expected lowerBound <= upperBound but %s > %s", e, e2);
        return tailMultiset((Object) e, boundType).headMultiset((Object) e2, boundType2);
    }

    @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.ImmutableCollection
    public Object writeReplace() {
        return new ILil(this);
    }

    public static <E> ImmutableSortedMultiset<E> copyOfSorted(Ii1I1LlI ii1I1LlI) {
        return copyOfSortedEntries(ii1I1LlI.comparator(), LLIIllII.m6059L11I(ii1I1LlI.entrySet()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <E> ImmutableSortedMultiset<E> copyOfSortedEntries(Comparator<? super E> comparator, Collection<il1L.IL1Iii> collection) {
        if (collection.isEmpty()) {
            return emptyMultiset(comparator);
        }
        ImmutableList.IL1Iii iL1Iii = new ImmutableList.IL1Iii(collection.size());
        long[] jArr = new long[collection.size() + 1];
        int i = 0;
        for (il1L.IL1Iii iL1Iii2 : collection) {
            iL1Iii.IL1Iii(iL1Iii2.getElement());
            int i2 = i + 1;
            jArr[i2] = jArr[i] + ((long) iL1Iii2.getCount());
            i = i2;
        }
        return new iLiiI(new LIL1li(iL1Iii.Ilil(), comparator), jArr, 0, collection.size());
    }

    public static <E> ImmutableSortedMultiset<E> emptyMultiset(Comparator<? super E> comparator) {
        if (AbstractC2026llL1.m6249lLi1LL().equals(comparator)) {
            return iLiiI.f6951lliiI1;
        }
        return new iLiiI(comparator);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static /* synthetic */ il1L m6023lLi1LL(il1L il1l, il1L il1l2) {
        il1l.addAll(il1l2);
        return il1l;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T, E> void mapAndAdd(T t, il1L il1l, Function<? super T, ? extends E> function, ToIntFunction<? super T> toIntFunction) {
        il1l.add(p016IiL.LlLI1.m416llL1ii(function.apply(t)), toIntFunction.applyAsInt(t));
    }

    @Override // com.google.common.collect.Ii1I1LlI, com.google.common.collect.InterfaceC2022li
    public final Comparator<? super E> comparator() {
        return elementSet().comparator();
    }

    public static <E> ImmutableSortedMultiset<E> copyOf(Iterator<? extends E> it) {
        return copyOf(AbstractC2026llL1.m6249lLi1LL(), it);
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;TE;)Lcom/google/common/collect/ImmutableSortedMultiset<TE;>; */
    public static ImmutableSortedMultiset of(Comparable comparable, Comparable comparable2) {
        return copyOf(AbstractC2026llL1.m6249lLi1LL(), Arrays.asList(comparable, comparable2));
    }

    public static <E> ImmutableSortedMultiset<E> copyOf(Comparator<? super E> comparator, Iterator<? extends E> it) {
        p016IiL.LlLI1.m416llL1ii(comparator);
        return new IL1Iii(comparator).mo6001il(it).Ilil();
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;TE;TE;)Lcom/google/common/collect/ImmutableSortedMultiset<TE;>; */
    public static ImmutableSortedMultiset of(Comparable comparable, Comparable comparable2, Comparable comparable3) {
        return copyOf(AbstractC2026llL1.m6249lLi1LL(), Arrays.asList(comparable, comparable2, comparable3));
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;TE;TE;TE;)Lcom/google/common/collect/ImmutableSortedMultiset<TE;>; */
    public static ImmutableSortedMultiset of(Comparable comparable, Comparable comparable2, Comparable comparable3, Comparable comparable4) {
        return copyOf(AbstractC2026llL1.m6249lLi1LL(), Arrays.asList(comparable, comparable2, comparable3, comparable4));
    }

    public static <E> ImmutableSortedMultiset<E> copyOf(Comparator<? super E> comparator, Iterable<? extends E> iterable) {
        if (iterable instanceof ImmutableSortedMultiset) {
            ImmutableSortedMultiset<E> immutableSortedMultiset = (ImmutableSortedMultiset) iterable;
            if (comparator.equals(immutableSortedMultiset.comparator())) {
                return immutableSortedMultiset.isPartialView() ? copyOfSortedEntries(comparator, immutableSortedMultiset.entrySet().asList()) : immutableSortedMultiset;
            }
        }
        return new IL1Iii(comparator).mo5999L11I(iterable).Ilil();
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;TE;TE;TE;TE;)Lcom/google/common/collect/ImmutableSortedMultiset<TE;>; */
    public static ImmutableSortedMultiset of(Comparable comparable, Comparable comparable2, Comparable comparable3, Comparable comparable4, Comparable comparable5) {
        return copyOf(AbstractC2026llL1.m6249lLi1LL(), Arrays.asList(comparable, comparable2, comparable3, comparable4, comparable5));
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;TE;TE;TE;TE;TE;[TE;)Lcom/google/common/collect/ImmutableSortedMultiset<TE;>; */
    public static ImmutableSortedMultiset of(Comparable comparable, Comparable comparable2, Comparable comparable3, Comparable comparable4, Comparable comparable5, Comparable comparable6, Comparable... comparableArr) {
        ArrayList arrayListM6058Ll1 = LLIIllII.m6058Ll1(comparableArr.length + 6);
        Collections.addAll(arrayListM6058Ll1, comparable, comparable2, comparable3, comparable4, comparable5, comparable6);
        Collections.addAll(arrayListM6058Ll1, comparableArr);
        return copyOf(AbstractC2026llL1.m6249lLi1LL(), arrayListM6058Ll1);
    }

    @Deprecated
    public static <Z> ImmutableSortedMultiset<Z> copyOf(Z[] zArr) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static <E> ImmutableSortedMultiset<E> of(E e) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static <E> ImmutableSortedMultiset<E> of(E e, E e2) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static <E> ImmutableSortedMultiset<E> of(E e, E e2, E e3) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static <E> ImmutableSortedMultiset<E> of(E e, E e2, E e3, E e4) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static <E> ImmutableSortedMultiset<E> of(E e, E e2, E e3, E e4, E e5) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static <E> ImmutableSortedMultiset<E> of(E e, E e2, E e3, E e4, E e5, E e6, E... eArr) {
        throw new UnsupportedOperationException();
    }
}
