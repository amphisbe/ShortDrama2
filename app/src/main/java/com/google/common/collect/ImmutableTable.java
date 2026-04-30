package com.google.common.collect;

import com.google.common.collect.ILIIiI;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.InterfaceC2008iiilI;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Collector;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class ImmutableTable<R, C, V> extends lIlii implements Serializable {
    private static final long serialVersionUID = 912559;

    public static final class IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public Comparator f26549I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final List f26550IL1Iii = LLIIllII.m6057IiL();

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public Comparator f26551ILil;

        public IL1Iii I1I(IL1Iii iL1Iii) {
            this.f26550IL1Iii.addAll(iL1Iii.f26550IL1Iii);
            return this;
        }

        public ImmutableTable ILil() {
            int size = this.f26550IL1Iii.size();
            return size != 0 ? size != 1 ? l1iII.I1I(this.f26550IL1Iii, this.f26551ILil, this.f26549I1I) : new C2025llIl((InterfaceC2008iiilI.IL1Iii) LllL.m6328il(this.f26550IL1Iii)) : ImmutableTable.of();
        }

        public IL1Iii Ilil(Object obj, Object obj2, Object obj3) {
            this.f26550IL1Iii.add(ImmutableTable.cellOf(obj, obj2, obj3));
            return this;
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public IL1Iii m6033IL(InterfaceC2008iiilI.IL1Iii iL1Iii) {
            if (!(iL1Iii instanceof ILIIiI.I1I)) {
                Ilil(iL1Iii.ILil(), iL1Iii.IL1Iii(), iL1Iii.getValue());
                return this;
            }
            p016IiL.LlLI1.m415lIlii(iL1Iii.ILil(), "row");
            p016IiL.LlLI1.m415lIlii(iL1Iii.IL1Iii(), "column");
            p016IiL.LlLI1.m415lIlii(iL1Iii.getValue(), "value");
            this.f26550IL1Iii.add(iL1Iii);
            return this;
        }

        public ImmutableTable IL1Iii() {
            return ILil();
        }
    }

    public static final class ILil implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
        public final int[] f6721IIiI;

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final Object[] f6722L11;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public final int[] f6723LlIl;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Object[] f6724ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final Object[] f6725;

        public static ILil IL1Iii(ImmutableTable immutableTable, int[] iArr, int[] iArr2) {
            return new ILil(immutableTable.rowKeySet().toArray(), immutableTable.columnKeySet().toArray(), immutableTable.values().toArray(), iArr, iArr2);
        }

        public Object readResolve() {
            Object[] objArr = this.f6722L11;
            if (objArr.length == 0) {
                return ImmutableTable.of();
            }
            int i = 0;
            if (objArr.length == 1) {
                return ImmutableTable.of(this.f6724ill[0], this.f6725[0], objArr[0]);
            }
            ImmutableList.IL1Iii iL1Iii = new ImmutableList.IL1Iii(objArr.length);
            while (true) {
                Object[] objArr2 = this.f6722L11;
                if (i >= objArr2.length) {
                    return l1iII.Ilil(iL1Iii.Ilil(), ImmutableSet.copyOf(this.f6724ill), ImmutableSet.copyOf(this.f6725));
                }
                iL1Iii.IL1Iii(ImmutableTable.cellOf(this.f6724ill[this.f6723LlIl[i]], this.f6725[this.f6721IIiI[i]], objArr2[i]));
                i++;
            }
        }

        public ILil(Object[] objArr, Object[] objArr2, Object[] objArr3, int[] iArr, int[] iArr2) {
            this.f6724ill = objArr;
            this.f6725 = objArr2;
            this.f6722L11 = objArr3;
            this.f6723LlIl = iArr;
            this.f6721IIiI = iArr2;
        }
    }

    public static <R, C, V> ImmutableTable<R, C, V> copyOf(InterfaceC2008iiilI interfaceC2008iiilI) {
        return interfaceC2008iiilI instanceof ImmutableTable ? (ImmutableTable) interfaceC2008iiilI : copyOf(interfaceC2008iiilI.cellSet());
    }

    public static <R, C, V> ImmutableTable<R, C, V> of() {
        return IILLI.f6733IIiI;
    }

    public static <T, R, C, V> Collector<T, ?, ImmutableTable<R, C, V>> toImmutableTable(Function<? super T, ? extends R> function, Function<? super T, ? extends C> function2, Function<? super T, ? extends V> function3) {
        return C1lIii.m6302lLi1LL(function, function2, function3);
    }

    @Override // com.google.common.collect.InterfaceC2008iiilI
    public abstract ImmutableMap<C, Map<R, V>> columnMap();

    @Override // com.google.common.collect.lIlii
    public abstract ImmutableSet<InterfaceC2008iiilI.IL1Iii> createCellSet();

    @Override // com.google.common.collect.lIlii
    public abstract ImmutableCollection<V> createValues();

    @Override // com.google.common.collect.InterfaceC2008iiilI
    public abstract ImmutableMap<R, Map<C, V>> rowMap();

    @Override // com.google.common.collect.InterfaceC2008iiilI
    public abstract /* synthetic */ int size();

    public abstract Object writeReplace();

    public static <R, C, V> IL1Iii builder() {
        return new IL1Iii();
    }

    public static <R, C, V> InterfaceC2008iiilI.IL1Iii cellOf(R r, C c, V v) {
        return ILIIiI.ILil(p016IiL.LlLI1.m415lIlii(r, "rowKey"), p016IiL.LlLI1.m415lIlii(c, "columnKey"), p016IiL.LlLI1.m415lIlii(v, "value"));
    }

    public static <R, C, V> ImmutableTable<R, C, V> of(R r, C c, V v) {
        return new C2025llIl(r, c, v);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <T, R, C, V> Collector<T, ?, ImmutableTable<R, C, V>> toImmutableTable(Function<? super T, ? extends R> function, Function<? super T, ? extends C> function2, Function<? super T, ? extends V> function3, BinaryOperator<V> binaryOperator) {
        return C1lIii.m6301iILLL1(function, function2, function3, binaryOperator);
    }

    @Override // com.google.common.collect.lIlii
    public final liIlil cellIterator() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.lIlii, com.google.common.collect.InterfaceC2008iiilI
    public ImmutableSet<InterfaceC2008iiilI.IL1Iii> cellSet() {
        return (ImmutableSet) super.cellSet();
    }

    @Override // com.google.common.collect.lIlii
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // 
    /* JADX INFO: renamed from: column */
    public ImmutableMap<R, V> mo6031column(C c) {
        p016IiL.LlLI1.m415lIlii(c, "columnKey");
        return (ImmutableMap) p016IiL.ILL.IL1Iii((ImmutableMap) columnMap().get(c), ImmutableMap.of());
    }

    @Override // com.google.common.collect.InterfaceC2008iiilI
    public ImmutableSet<C> columnKeySet() {
        return columnMap().keySet();
    }

    @Override // com.google.common.collect.lIlii, com.google.common.collect.InterfaceC2008iiilI
    @Deprecated
    public final V put(R r, C c, V v) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.lIlii
    @Deprecated
    public final void putAll(InterfaceC2008iiilI interfaceC2008iiilI) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public final V remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: row, reason: merged with bridge method [inline-methods] */
    public ImmutableMap<C, V> m6032row(R r) {
        p016IiL.LlLI1.m415lIlii(r, "rowKey");
        return (ImmutableMap) p016IiL.ILL.IL1Iii((ImmutableMap) rowMap().get(r), ImmutableMap.of());
    }

    @Override // com.google.common.collect.InterfaceC2008iiilI
    public ImmutableSet<R> rowKeySet() {
        return rowMap().keySet();
    }

    @Override // com.google.common.collect.lIlii
    public ImmutableCollection<V> values() {
        return (ImmutableCollection) super.values();
    }

    @Override // com.google.common.collect.lIlii
    public final Iterator<V> valuesIterator() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.lIlii
    public boolean contains(Object obj, Object obj2) {
        if (get(obj, obj2) != null) {
            return true;
        }
        return false;
    }

    @Override // com.google.common.collect.lIlii
    public /* bridge */ /* synthetic */ boolean containsColumn(Object obj) {
        return super.containsColumn(obj);
    }

    @Override // com.google.common.collect.lIlii
    public /* bridge */ /* synthetic */ boolean containsRow(Object obj) {
        return super.containsRow(obj);
    }

    @Override // com.google.common.collect.lIlii
    public boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    @Override // com.google.common.collect.lIlii
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.common.collect.lIlii, com.google.common.collect.InterfaceC2008iiilI
    public /* bridge */ /* synthetic */ Object get(Object obj, Object obj2) {
        return super.get(obj, obj2);
    }

    @Override // com.google.common.collect.lIlii
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.common.collect.lIlii
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // com.google.common.collect.lIlii
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    public static <R, C, V> ImmutableTable<R, C, V> copyOf(Iterable<? extends InterfaceC2008iiilI.IL1Iii> iterable) {
        IL1Iii iL1IiiBuilder = builder();
        Iterator<? extends InterfaceC2008iiilI.IL1Iii> it = iterable.iterator();
        while (it.hasNext()) {
            iL1IiiBuilder.m6033IL(it.next());
        }
        return iL1IiiBuilder.IL1Iii();
    }
}
