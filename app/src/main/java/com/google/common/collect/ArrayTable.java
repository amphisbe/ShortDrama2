package com.google.common.collect;

import com.google.common.collect.I1LilL;
import com.google.common.collect.ILIIiI;
import com.google.common.collect.InterfaceC2008iiilI;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p016IiL.lIiI;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public final class ArrayTable<R, C, V> extends lIlii implements Serializable {
    private static final long serialVersionUID = 0;
    private final V[][] array;
    private final ImmutableMap<C, Integer> columnKeyToIndex;
    private final ImmutableList<C> columnList;
    private transient ArrayTable<R, C, V>.iILLL1 columnMap;
    private final ImmutableMap<R, Integer> rowKeyToIndex;
    private final ImmutableList<R> rowList;
    private transient ArrayTable<R, C, V>.L11I rowMap;

    public class I1I extends com.google.common.collect.ILil {
        public I1I(int i) {
            super(i);
        }

        @Override // com.google.common.collect.ILil
        public Object IL1Iii(int i) {
            return ArrayTable.this.getValue(i);
        }
    }

    public class IL1Iii extends com.google.common.collect.ILil {
        public IL1Iii(int i) {
            super(i);
        }

        @Override // com.google.common.collect.ILil
        /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public InterfaceC2008iiilI.IL1Iii IL1Iii(int i) {
            return ArrayTable.this.getCell(i);
        }
    }

    public class ILil extends ILIIiI.ILil {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final /* synthetic */ int f6456L11;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public final /* synthetic */ ArrayTable f6457LlIl;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final int f6458ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final int f6459;

        public ILil(ArrayTable arrayTable, int i) {
            this.f6456L11 = i;
            this.f6457LlIl = arrayTable;
            this.f6458ill = i / arrayTable.columnList.size();
            this.f6459 = i % arrayTable.columnList.size();
        }

        @Override // com.google.common.collect.InterfaceC2008iiilI.IL1Iii
        public Object IL1Iii() {
            return this.f6457LlIl.columnList.get(this.f6459);
        }

        @Override // com.google.common.collect.InterfaceC2008iiilI.IL1Iii
        public Object ILil() {
            return this.f6457LlIl.rowList.get(this.f6458ill);
        }

        @Override // com.google.common.collect.InterfaceC2008iiilI.IL1Iii
        public Object getValue() {
            return this.f6457LlIl.at(this.f6458ill, this.f6459);
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.ArrayTable$I丨L, reason: invalid class name */
    public static abstract class IL extends I1LilL.lIiI {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final ImmutableMap f6460ill;

        /* JADX INFO: renamed from: com.google.common.collect.ArrayTable$I丨L$IL1Iii */
        public class IL1Iii extends AbstractC1998IiL {

            /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
            public final /* synthetic */ int f6461ill;

            /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
            public final /* synthetic */ IL f6462;

            public IL1Iii(IL il2, int i) {
                this.f6461ill = i;
                this.f6462 = il2;
            }

            @Override // com.google.common.collect.AbstractC1998IiL, java.util.Map.Entry
            public Object getKey() {
                return this.f6462.I1I(this.f6461ill);
            }

            @Override // com.google.common.collect.AbstractC1998IiL, java.util.Map.Entry
            public Object getValue() {
                return this.f6462.Ilil(this.f6461ill);
            }

            @Override // com.google.common.collect.AbstractC1998IiL, java.util.Map.Entry
            public Object setValue(Object obj) {
                return this.f6462.mo5803lLi1LL(this.f6461ill, obj);
            }
        }

        /* JADX INFO: renamed from: com.google.common.collect.ArrayTable$I丨L$ILil */
        public class ILil extends com.google.common.collect.ILil {
            public ILil(int i) {
                super(i);
            }

            @Override // com.google.common.collect.ILil
            /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
            public Map.Entry IL1Iii(int i) {
                return IL.this.ILil(i);
            }
        }

        public /* synthetic */ IL(ImmutableMap immutableMap, IL1Iii iL1Iii) {
            this(immutableMap);
        }

        public abstract Object Ilil(int i);

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public abstract String mo5802IL();

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public abstract Object mo5803lLi1LL(int i, Object obj);

        public IL(ImmutableMap immutableMap) {
            this.f6460ill = immutableMap;
        }

        public Object I1I(int i) {
            return this.f6460ill.keySet().asList().get(i);
        }

        @Override // com.google.common.collect.I1LilL.lIiI
        public Iterator IL1Iii() {
            return new ILil(size());
        }

        @Override // com.google.common.collect.I1LilL.lIiI, java.util.AbstractMap, java.util.Map
        public void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return this.f6460ill.containsKey(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object get(Object obj) {
            Integer num = (Integer) this.f6460ill.get(obj);
            if (num == null) {
                return null;
            }
            return Ilil(num.intValue());
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean isEmpty() {
            return this.f6460ill.isEmpty();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set keySet() {
            return this.f6460ill.keySet();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object put(Object obj, Object obj2) {
            Integer num = (Integer) this.f6460ill.get(obj);
            if (num != null) {
                return mo5803lLi1LL(num.intValue(), obj2);
            }
            throw new IllegalArgumentException(mo5802IL() + " " + obj + " not in " + this.f6460ill.keySet());
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object remove(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.f6460ill.size();
        }

        public Map.Entry ILil(int i) {
            p016IiL.LlLI1.Lil(i, size());
            return new IL1Iii(this, i);
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.ArrayTable$I丨iL, reason: invalid class name */
    public class IiL extends IL {

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final int f6465;

        public IiL(int i) {
            super(ArrayTable.this.columnKeyToIndex, null);
            this.f6465 = i;
        }

        @Override // com.google.common.collect.ArrayTable.IL
        public Object Ilil(int i) {
            return ArrayTable.this.at(this.f6465, i);
        }

        @Override // com.google.common.collect.ArrayTable.IL
        /* JADX INFO: renamed from: I丨L */
        public String mo5802IL() {
            return "Column";
        }

        @Override // com.google.common.collect.ArrayTable.IL
        /* JADX INFO: renamed from: l丨Li1LL */
        public Object mo5803lLi1LL(int i, Object obj) {
            return ArrayTable.this.set(this.f6465, i, obj);
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.ArrayTable$L丨1丨1丨I, reason: invalid class name */
    public class L11I extends IL {
        public /* synthetic */ L11I(ArrayTable arrayTable, IL1Iii iL1Iii) {
            this();
        }

        public L11I() {
            super(ArrayTable.this.rowKeyToIndex, null);
        }

        @Override // com.google.common.collect.ArrayTable.IL
        /* JADX INFO: renamed from: I丨L */
        public String mo5802IL() {
            return "Row";
        }

        @Override // com.google.common.collect.ArrayTable.IL, java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Map put(Object obj, Map map) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ArrayTable.IL
        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Map mo5803lLi1LL(int i, Map map) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ArrayTable.IL
        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Map Ilil(int i) {
            return new IiL(i);
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.ArrayTable$iI丨LLL1, reason: invalid class name */
    public class iILLL1 extends IL {
        public /* synthetic */ iILLL1(ArrayTable arrayTable, IL1Iii iL1Iii) {
            this();
        }

        public iILLL1() {
            super(ArrayTable.this.columnKeyToIndex, null);
        }

        @Override // com.google.common.collect.ArrayTable.IL
        /* JADX INFO: renamed from: I丨L */
        public String mo5802IL() {
            return "Column";
        }

        @Override // com.google.common.collect.ArrayTable.IL, java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Map put(Object obj, Map map) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ArrayTable.IL
        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Map mo5803lLi1LL(int i, Map map) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ArrayTable.IL
        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Map Ilil(int i) {
            return new lLi1LL(i);
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.ArrayTable$l丨Li1LL, reason: invalid class name */
    public class lLi1LL extends IL {

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final int f6469;

        public lLi1LL(int i) {
            super(ArrayTable.this.rowKeyToIndex, null);
            this.f6469 = i;
        }

        @Override // com.google.common.collect.ArrayTable.IL
        public Object Ilil(int i) {
            return ArrayTable.this.at(i, this.f6469);
        }

        @Override // com.google.common.collect.ArrayTable.IL
        /* JADX INFO: renamed from: I丨L */
        public String mo5802IL() {
            return "Row";
        }

        @Override // com.google.common.collect.ArrayTable.IL
        /* JADX INFO: renamed from: l丨Li1LL */
        public Object mo5803lLi1LL(int i, Object obj) {
            return ArrayTable.this.set(i, this.f6469, obj);
        }
    }

    private ArrayTable(Iterable<? extends R> iterable, Iterable<? extends C> iterable2) {
        ImmutableList<R> immutableListCopyOf = ImmutableList.copyOf(iterable);
        this.rowList = immutableListCopyOf;
        ImmutableList<C> immutableListCopyOf2 = ImmutableList.copyOf(iterable2);
        this.columnList = immutableListCopyOf2;
        p016IiL.LlLI1.m409IL(immutableListCopyOf.isEmpty() == immutableListCopyOf2.isEmpty());
        this.rowKeyToIndex = I1LilL.m5840il(immutableListCopyOf);
        this.columnKeyToIndex = I1LilL.m5840il(immutableListCopyOf2);
        this.array = (V[][]) ((Object[][]) Array.newInstance((Class<?>) Object.class, immutableListCopyOf.size(), immutableListCopyOf2.size()));
        eraseAll();
    }

    public static <R, C, V> ArrayTable<R, C, V> create(Iterable<? extends R> iterable, Iterable<? extends C> iterable2) {
        return new ArrayTable<>(iterable, iterable2);
    }

    public static <R, C, V> ArrayTable<R, C, V> create(InterfaceC2008iiilI interfaceC2008iiilI) {
        return interfaceC2008iiilI instanceof ArrayTable ? new ArrayTable<>((ArrayTable) interfaceC2008iiilI) : new ArrayTable<>(interfaceC2008iiilI);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public InterfaceC2008iiilI.IL1Iii getCell(int i) {
        return new ILil(this, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public V getValue(int i) {
        return at(i / this.columnList.size(), i % this.columnList.size());
    }

    public V at(int i, int i2) {
        p016IiL.LlLI1.Lil(i, this.rowList.size());
        p016IiL.LlLI1.Lil(i2, this.columnList.size());
        return this.array[i][i2];
    }

    @Override // com.google.common.collect.lIlii
    public Iterator<InterfaceC2008iiilI.IL1Iii> cellIterator() {
        return new IL1Iii(size());
    }

    @Override // com.google.common.collect.lIlii
    @Deprecated
    public void clear() {
        throw new UnsupportedOperationException();
    }

    public ImmutableList<C> columnKeyList() {
        return this.columnList;
    }

    @Override // com.google.common.collect.InterfaceC2008iiilI
    public ImmutableSet<C> columnKeySet() {
        return this.columnKeyToIndex.keySet();
    }

    @Override // com.google.common.collect.InterfaceC2008iiilI
    public Map<C, Map<R, V>> columnMap() {
        ArrayTable<R, C, V>.iILLL1 iilll1 = this.columnMap;
        if (iilll1 != null) {
            return iilll1;
        }
        ArrayTable<R, C, V>.iILLL1 iilll12 = new iILLL1(this, null);
        this.columnMap = iilll12;
        return iilll12;
    }

    @Override // com.google.common.collect.lIlii
    public boolean containsColumn(Object obj) {
        return this.columnKeyToIndex.containsKey(obj);
    }

    @Override // com.google.common.collect.lIlii
    public boolean containsRow(Object obj) {
        return this.rowKeyToIndex.containsKey(obj);
    }

    @Override // com.google.common.collect.lIlii
    public boolean containsValue(Object obj) {
        for (V[] vArr : this.array) {
            for (V v : vArr) {
                if (lIiI.IL1Iii(obj, v)) {
                    return true;
                }
            }
        }
        return false;
    }

    public V erase(Object obj, Object obj2) {
        Integer num = this.rowKeyToIndex.get(obj);
        Integer num2 = this.columnKeyToIndex.get(obj2);
        if (num == null || num2 == null) {
            return null;
        }
        return set(num.intValue(), num2.intValue(), null);
    }

    public void eraseAll() {
        for (V[] vArr : this.array) {
            Arrays.fill(vArr, (Object) null);
        }
    }

    @Override // com.google.common.collect.lIlii, com.google.common.collect.InterfaceC2008iiilI
    public V get(Object obj, Object obj2) {
        Integer num = this.rowKeyToIndex.get(obj);
        Integer num2 = this.columnKeyToIndex.get(obj2);
        if (num == null || num2 == null) {
            return null;
        }
        return at(num.intValue(), num2.intValue());
    }

    @Override // com.google.common.collect.lIlii
    public boolean isEmpty() {
        return this.rowList.isEmpty() || this.columnList.isEmpty();
    }

    @Deprecated
    public V remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    public ImmutableList<R> rowKeyList() {
        return this.rowList;
    }

    @Override // com.google.common.collect.InterfaceC2008iiilI
    public ImmutableSet<R> rowKeySet() {
        return this.rowKeyToIndex.keySet();
    }

    @Override // com.google.common.collect.InterfaceC2008iiilI
    public Map<R, Map<C, V>> rowMap() {
        ArrayTable<R, C, V>.L11I l11i = this.rowMap;
        if (l11i != null) {
            return l11i;
        }
        ArrayTable<R, C, V>.L11I l11i2 = new L11I(this, null);
        this.rowMap = l11i2;
        return l11i2;
    }

    public V set(int i, int i2, V v) {
        p016IiL.LlLI1.Lil(i, this.rowList.size());
        p016IiL.LlLI1.Lil(i2, this.columnList.size());
        V[] vArr = this.array[i];
        V v2 = vArr[i2];
        vArr[i2] = v;
        return v2;
    }

    @Override // com.google.common.collect.InterfaceC2008iiilI
    public int size() {
        return this.rowList.size() * this.columnList.size();
    }

    public V[][] toArray(Class<V> cls) {
        V[][] vArr = (V[][]) ((Object[][]) Array.newInstance((Class<?>) cls, this.rowList.size(), this.columnList.size()));
        for (int i = 0; i < this.rowList.size(); i++) {
            V[] vArr2 = this.array[i];
            System.arraycopy(vArr2, 0, vArr[i], 0, vArr2.length);
        }
        return vArr;
    }

    @Override // com.google.common.collect.lIlii
    public Iterator<V> valuesIterator() {
        return new I1I(size());
    }

    @Override // com.google.common.collect.lIlii, com.google.common.collect.InterfaceC2008iiilI
    public Set<InterfaceC2008iiilI.IL1Iii> cellSet() {
        return super.cellSet();
    }

    public Map<R, V> column(C c) {
        p016IiL.LlLI1.m416llL1ii(c);
        Integer num = this.columnKeyToIndex.get(c);
        if (num == null) {
            return Collections.EMPTY_MAP;
        }
        return new lLi1LL(num.intValue());
    }

    @Override // com.google.common.collect.lIlii
    public boolean contains(Object obj, Object obj2) {
        if (containsRow(obj) && containsColumn(obj2)) {
            return true;
        }
        return false;
    }

    @Override // com.google.common.collect.lIlii
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.common.collect.lIlii
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.common.collect.lIlii, com.google.common.collect.InterfaceC2008iiilI
    public V put(R r, C c, V v) {
        boolean z;
        p016IiL.LlLI1.m416llL1ii(r);
        p016IiL.LlLI1.m416llL1ii(c);
        Integer num = this.rowKeyToIndex.get(r);
        boolean z2 = false;
        if (num != null) {
            z = true;
        } else {
            z = false;
        }
        p016IiL.LlLI1.m414lIiI(z, "Row %s not in %s", r, this.rowList);
        Integer num2 = this.columnKeyToIndex.get(c);
        if (num2 != null) {
            z2 = true;
        }
        p016IiL.LlLI1.m414lIiI(z2, "Column %s not in %s", c, this.columnList);
        return set(num.intValue(), num2.intValue(), v);
    }

    @Override // com.google.common.collect.lIlii
    public void putAll(InterfaceC2008iiilI interfaceC2008iiilI) {
        super.putAll(interfaceC2008iiilI);
    }

    public Map<C, V> row(R r) {
        p016IiL.LlLI1.m416llL1ii(r);
        Integer num = this.rowKeyToIndex.get(r);
        if (num == null) {
            return Collections.EMPTY_MAP;
        }
        return new IiL(num.intValue());
    }

    @Override // com.google.common.collect.lIlii
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Override // com.google.common.collect.lIlii
    public Collection<V> values() {
        return super.values();
    }

    private ArrayTable(InterfaceC2008iiilI interfaceC2008iiilI) {
        this(interfaceC2008iiilI.rowKeySet(), interfaceC2008iiilI.columnKeySet());
        putAll(interfaceC2008iiilI);
    }

    private ArrayTable(ArrayTable<R, C, V> arrayTable) {
        ImmutableList<R> immutableList = arrayTable.rowList;
        this.rowList = immutableList;
        ImmutableList<C> immutableList2 = arrayTable.columnList;
        this.columnList = immutableList2;
        this.rowKeyToIndex = arrayTable.rowKeyToIndex;
        this.columnKeyToIndex = arrayTable.columnKeyToIndex;
        V[][] vArr = (V[][]) ((Object[][]) Array.newInstance((Class<?>) Object.class, immutableList.size(), immutableList2.size()));
        this.array = vArr;
        for (int i = 0; i < this.rowList.size(); i++) {
            V[] vArr2 = arrayTable.array[i];
            System.arraycopy(vArr2, 0, vArr[i], 0, vArr2.length);
        }
    }
}
