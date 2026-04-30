package com.google.common.collect;

import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.il1L;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.function.ToIntFunction;
import java.util.stream.Collector;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public abstract class ImmutableMultiset<E> extends AbstractC2004iIL implements il1L {
    private static final long serialVersionUID = 912559;
    private transient ImmutableList<E> asList;
    private transient ImmutableSet<il1L.IL1Iii> entrySet;

    public final class I1I extends l1ILIl {
        private static final long serialVersionUID = 0;

        public I1I() {
        }

        public /* synthetic */ I1I(ImmutableMultiset immutableMultiset, IL1Iii iL1Iii) {
            this();
        }

        private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
            throw new InvalidObjectException("Use EntrySetSerializedForm");
        }

        @Override // com.google.common.collect.l1ILIl
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public il1L.IL1Iii get(int i) {
            return ImmutableMultiset.this.getEntry(i);
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object obj) {
            if (obj instanceof il1L.IL1Iii) {
                il1L.IL1Iii iL1Iii = (il1L.IL1Iii) obj;
                if (iL1Iii.getCount() > 0 && ImmutableMultiset.this.count(iL1Iii.getElement()) == iL1Iii.getCount()) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.common.collect.ImmutableSet, java.util.Collection, java.util.Set
        public int hashCode() {
            return ImmutableMultiset.this.hashCode();
        }

        @Override // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return ImmutableMultiset.this.isPartialView();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return ImmutableMultiset.this.elementSet().size();
        }

        @Override // com.google.common.collect.l1ILIl, com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
        public Object writeReplace() {
            return new IL(ImmutableMultiset.this);
        }
    }

    public class IL1Iii extends liIlil {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final /* synthetic */ Iterator f6669L11;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public final /* synthetic */ ImmutableMultiset f6670LlIl;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public int f6671ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public Object f6672;

        public IL1Iii(ImmutableMultiset immutableMultiset, Iterator it) {
            this.f6669L11 = it;
            this.f6670LlIl = immutableMultiset;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f6671ill > 0 || this.f6669L11.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            if (this.f6671ill <= 0) {
                il1L.IL1Iii iL1Iii = (il1L.IL1Iii) this.f6669L11.next();
                this.f6672 = iL1Iii.getElement();
                this.f6671ill = iL1Iii.getCount();
            }
            this.f6671ill--;
            Object obj = this.f6672;
            Objects.requireNonNull(obj);
            return obj;
        }
    }

    public static class ILil extends ImmutableCollection.ILil {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public boolean f26541I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public I11 f26542IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public boolean f26543ILil;

        public ILil() {
            this(4);
        }

        @Override // com.google.common.collect.ImmutableCollection.ILil
        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public ILil IL1Iii(Object obj) {
            return ILL(obj, 1);
        }

        public ILil(int i) {
            this.f26543ILil = false;
            this.f26541I1I = false;
            this.f26542IL1Iii = I11.I1I(i);
        }

        /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
        public static I11 m5996lIiI(Iterable iterable) {
            if (iterable instanceof C1997I1ii) {
                return ((C1997I1ii) iterable).f6728ill;
            }
            if (iterable instanceof iILLL1) {
                return ((iILLL1) iterable).backingMap;
            }
            return null;
        }

        public ILil ILL(Object obj, int i) {
            Objects.requireNonNull(this.f26542IL1Iii);
            if (i == 0) {
                return this;
            }
            if (this.f26543ILil) {
                this.f26542IL1Iii = new I11(this.f26542IL1Iii);
                this.f26541I1I = false;
            }
            this.f26543ILil = false;
            p016IiL.LlLI1.m416llL1ii(obj);
            I11 i11 = this.f26542IL1Iii;
            i11.I11li1(obj, i + i11.m6315lLi1LL(obj));
            return this;
        }

        @Override // com.google.common.collect.ImmutableCollection.ILil
        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public ImmutableMultiset Ilil() {
            Objects.requireNonNull(this.f26542IL1Iii);
            if (this.f26542IL1Iii.LL1IL() == 0) {
                return ImmutableMultiset.of();
            }
            if (this.f26541I1I) {
                this.f26542IL1Iii = new I11(this.f26542IL1Iii);
                this.f26541I1I = false;
            }
            this.f26543ILil = true;
            return new C1997I1ii(this.f26542IL1Iii);
        }

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public ILil mo5999L11I(Iterable iterable) {
            Objects.requireNonNull(this.f26542IL1Iii);
            if (!(iterable instanceof il1L)) {
                super.I1I(iterable);
                return this;
            }
            il1L il1lM6040IL = LI1l.m6040IL(iterable);
            I11 i11M5996lIiI = m5996lIiI(il1lM6040IL);
            if (i11M5996lIiI != null) {
                I11 i11 = this.f26542IL1Iii;
                i11.m6308IL(Math.max(i11.LL1IL(), i11M5996lIiI.LL1IL()));
                for (int iIlil = i11M5996lIiI.Ilil(); iIlil >= 0; iIlil = i11M5996lIiI.iIi1(iIlil)) {
                    ILL(i11M5996lIiI.m6310L11I(iIlil), i11M5996lIiI.ILL(iIlil));
                }
            } else {
                Set<il1L.IL1Iii> setEntrySet = il1lM6040IL.entrySet();
                I11 i112 = this.f26542IL1Iii;
                i112.m6308IL(Math.max(i112.LL1IL(), setEntrySet.size()));
                for (il1L.IL1Iii iL1Iii : il1lM6040IL.entrySet()) {
                    ILL(iL1Iii.getElement(), iL1Iii.getCount());
                }
            }
            return this;
        }

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public ILil mo5997IiL(Object... objArr) {
            super.ILil(objArr);
            return this;
        }

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public ILil mo6001il(Iterator it) {
            super.m5977IL(it);
            return this;
        }

        public ILil(boolean z) {
            this.f26543ILil = false;
            this.f26541I1I = false;
            this.f26542IL1Iii = null;
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.ImmutableMultiset$I丨L, reason: invalid class name */
    public static class IL implements Serializable {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final ImmutableMultiset f6673ill;

        public Object readResolve() {
            return this.f6673ill.entrySet();
        }

        public IL(ImmutableMultiset immutableMultiset) {
            this.f6673ill = immutableMultiset;
        }
    }

    public static /* synthetic */ int IL1Iii(Object obj) {
        return 1;
    }

    public static <E> ImmutableMultiset<E> copyOf(E[] eArr) {
        return copyFromElements(eArr);
    }

    public static <E> ImmutableMultiset<E> of() {
        return C1997I1ii.f6726LlIl;
    }

    public static <E> Collector<E, ?, ImmutableMultiset<E>> toImmutableMultiset() {
        return IIi1II.m5855LlLLL(Function.identity(), new ToIntFunction() { // from class: com.google.common.collect.I1i1LL1
            @Override // java.util.function.ToIntFunction
            public final int applyAsInt(Object obj) {
                return ImmutableMultiset.IL1Iii(obj);
            }
        });
    }

    public abstract /* synthetic */ int count(Object obj);

    @Override // com.google.common.collect.il1L
    public abstract ImmutableSet<E> elementSet();

    public abstract il1L.IL1Iii getEntry(int i);

    @Override // com.google.common.collect.il1L
    @Deprecated
    public final int setCount(E e, int i) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.ImmutableCollection
    public abstract Object writeReplace();

    public static <E> ILil builder() {
        return new ILil();
    }

    private static <E> ImmutableMultiset<E> copyFromElements(E... eArr) {
        return new ILil().mo5997IiL(eArr).Ilil();
    }

    public static <E> ImmutableMultiset<E> copyFromEntries(Collection<? extends il1L.IL1Iii> collection) {
        ILil iLil = new ILil(collection.size());
        for (il1L.IL1Iii iL1Iii : collection) {
            iLil.ILL(iL1Iii.getElement(), iL1Iii.getCount());
        }
        return iLil.Ilil();
    }

    public static <E> ImmutableMultiset<E> copyOf(Iterable<? extends E> iterable) {
        if (iterable instanceof ImmutableMultiset) {
            ImmutableMultiset<E> immutableMultiset = (ImmutableMultiset) iterable;
            if (!immutableMultiset.isPartialView()) {
                return immutableMultiset;
            }
        }
        ILil iLil = new ILil(LI1l.m6041IiL(iterable));
        iLil.mo5999L11I(iterable);
        return iLil.Ilil();
    }

    public static <E> ImmutableMultiset<E> of(E e) {
        return copyFromElements(e);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <T, E> Collector<T, ?, ImmutableMultiset<E>> toImmutableMultiset(Function<? super T, ? extends E> function, ToIntFunction<? super T> toIntFunction) {
        return IIi1II.m5855LlLLL(function, toIntFunction);
    }

    @Override // com.google.common.collect.il1L
    @Deprecated
    public final int add(E e, int i) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.ImmutableCollection
    public ImmutableList<E> asList() {
        ImmutableList<E> immutableList = this.asList;
        if (immutableList != null) {
            return immutableList;
        }
        ImmutableList<E> immutableListAsList = super.asList();
        this.asList = immutableListAsList;
        return immutableListAsList;
    }

    @Override // com.google.common.collect.il1L
    public ImmutableSet<il1L.IL1Iii> entrySet() {
        ImmutableSet<il1L.IL1Iii> immutableSet = this.entrySet;
        if (immutableSet != null) {
            return immutableSet;
        }
        ImmutableSet<il1L.IL1Iii> immutableSetCreateEntrySet = createEntrySet();
        this.entrySet = immutableSetCreateEntrySet;
        return immutableSetCreateEntrySet;
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public liIlil iterator() {
        return new IL1Iii(this, entrySet().iterator());
    }

    @Override // com.google.common.collect.il1L
    @Deprecated
    public final int remove(Object obj, int i) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.il1L
    @Deprecated
    public final boolean setCount(E e, int i, int i2) {
        throw new UnsupportedOperationException();
    }

    private ImmutableSet<il1L.IL1Iii> createEntrySet() {
        if (isEmpty()) {
            return ImmutableSet.of();
        }
        return new I1I(this, null);
    }

    public static <E> ImmutableMultiset<E> of(E e, E e2) {
        return copyFromElements(e, e2);
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        if (count(obj) > 0) {
            return true;
        }
        return false;
    }

    @Override // com.google.common.collect.ImmutableCollection
    public int copyIntoArray(Object[] objArr, int i) {
        liIlil it = entrySet().iterator();
        while (it.hasNext()) {
            il1L.IL1Iii iL1Iii = (il1L.IL1Iii) it.next();
            Arrays.fill(objArr, i, iL1Iii.getCount() + i, iL1Iii.getElement());
            i += iL1Iii.getCount();
        }
        return i;
    }

    @Override // java.util.Collection, com.google.common.collect.il1L
    public boolean equals(Object obj) {
        return LI1l.m6046lLi1LL(this, obj);
    }

    @Override // java.util.Collection, com.google.common.collect.il1L
    public int hashCode() {
        return AbstractC2021liIi.m6223IL(entrySet());
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return entrySet().toString();
    }

    public static <E> ImmutableMultiset<E> of(E e, E e2, E e3) {
        return copyFromElements(e, e2, e3);
    }

    public static <E> ImmutableMultiset<E> of(E e, E e2, E e3, E e4) {
        return copyFromElements(e, e2, e3, e4);
    }

    public static <E> ImmutableMultiset<E> of(E e, E e2, E e3, E e4, E e5) {
        return copyFromElements(e, e2, e3, e4, e5);
    }

    public static <E> ImmutableMultiset<E> of(E e, E e2, E e3, E e4, E e5, E e6, E... eArr) {
        return new ILil().IL1Iii(e).IL1Iii(e2).IL1Iii(e3).IL1Iii(e4).IL1Iii(e5).IL1Iii(e6).mo5997IiL(eArr).Ilil();
    }

    public static <E> ImmutableMultiset<E> copyOf(Iterator<? extends E> it) {
        return new ILil().mo6001il(it).Ilil();
    }
}
