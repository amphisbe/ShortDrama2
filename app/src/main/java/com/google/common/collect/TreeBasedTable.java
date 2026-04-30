package com.google.common.collect;

import com.google.common.collect.I1LilL;
import com.google.common.collect.IIllLll1;
import java.io.Serializable;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import p016IiL.L11I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class TreeBasedTable<R, C, V> extends IlLLII1I {
    private static final long serialVersionUID = 0;
    private final Comparator<? super C> columnComparator;

    public class I1I extends IIllLll1.IiL implements SortedMap {

        /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
        public final Object f6872IIiI;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public final Object f6873LlIl;

        /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
        public transient SortedMap f6874lliiI1;

        public I1I(TreeBasedTable treeBasedTable, Object obj) {
            this(obj, null, null);
        }

        public I1I(Object obj, Object obj2, Object obj3) {
            super(obj);
            this.f6873LlIl = obj2;
            this.f6872IIiI = obj3;
            p016IiL.LlLI1.m409IL(obj2 == null || obj3 == null || m6118lLi1LL(obj2, obj3) <= 0);
        }

        @Override // java.util.AbstractMap, java.util.Map, java.util.SortedMap
        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public SortedSet keySet() {
            return new I1LilL.LlLI1(this);
        }

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public boolean m6116L11I(Object obj) {
            if (obj == null) {
                return false;
            }
            Object obj2 = this.f6873LlIl;
            if (obj2 != null && m6118lLi1LL(obj2, obj) > 0) {
                return false;
            }
            Object obj3 = this.f6872IIiI;
            return obj3 == null || m6118lLi1LL(obj3, obj) > 0;
        }

        @Override // java.util.SortedMap
        public Comparator comparator() {
            return TreeBasedTable.this.columnComparator();
        }

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public void m6119il() {
            SortedMap sortedMap = this.f6874lliiI1;
            if (sortedMap == null || (sortedMap.isEmpty() && TreeBasedTable.this.backingMap.containsKey(this.f6542ill))) {
                this.f6874lliiI1 = (SortedMap) TreeBasedTable.this.backingMap.get(this.f6542ill);
            }
        }

        @Override // com.google.common.collect.IIllLll1.IiL
        public void I1I() {
            m6119il();
            SortedMap sortedMap = this.f6874lliiI1;
            if (sortedMap != null && sortedMap.isEmpty()) {
                TreeBasedTable.this.backingMap.remove(this.f6542ill);
                this.f6874lliiI1 = null;
                this.f6543 = null;
            }
        }

        @Override // com.google.common.collect.IIllLll1.IiL, java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            if (m6116L11I(obj) && super.containsKey(obj)) {
                return true;
            }
            return false;
        }

        @Override // java.util.SortedMap
        public Object firstKey() {
            m5872IL();
            Map map = this.f6543;
            if (map != null) {
                return ((SortedMap) map).firstKey();
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.SortedMap
        public SortedMap headMap(Object obj) {
            p016IiL.LlLI1.m409IL(m6116L11I(p016IiL.LlLI1.m416llL1ii(obj)));
            return new I1I(this.f6542ill, this.f6873LlIl, obj);
        }

        @Override // com.google.common.collect.IIllLll1.IiL
        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public SortedMap ILil() {
            m6119il();
            SortedMap sortedMapTailMap = this.f6874lliiI1;
            if (sortedMapTailMap != null) {
                Object obj = this.f6873LlIl;
                if (obj != null) {
                    sortedMapTailMap = sortedMapTailMap.tailMap(obj);
                }
                Object obj2 = this.f6872IIiI;
                if (obj2 != null) {
                    return sortedMapTailMap.headMap(obj2);
                }
                return sortedMapTailMap;
            }
            return null;
        }

        @Override // java.util.SortedMap
        public Object lastKey() {
            m5872IL();
            Map map = this.f6543;
            if (map != null) {
                return ((SortedMap) map).lastKey();
            }
            throw new NoSuchElementException();
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public int m6118lLi1LL(Object obj, Object obj2) {
            return comparator().compare(obj, obj2);
        }

        @Override // com.google.common.collect.IIllLll1.IiL, java.util.AbstractMap, java.util.Map
        public Object put(Object obj, Object obj2) {
            p016IiL.LlLI1.m409IL(m6116L11I(p016IiL.LlLI1.m416llL1ii(obj)));
            return super.put(obj, obj2);
        }

        @Override // java.util.SortedMap
        public SortedMap subMap(Object obj, Object obj2) {
            boolean z;
            if (m6116L11I(p016IiL.LlLI1.m416llL1ii(obj)) && m6116L11I(p016IiL.LlLI1.m416llL1ii(obj2))) {
                z = true;
            } else {
                z = false;
            }
            p016IiL.LlLI1.m409IL(z);
            return new I1I(this.f6542ill, obj, obj2);
        }

        @Override // java.util.SortedMap
        public SortedMap tailMap(Object obj) {
            p016IiL.LlLI1.m409IL(m6116L11I(p016IiL.LlLI1.m416llL1ii(obj)));
            return new I1I(this.f6542ill, obj, this.f6872IIiI);
        }
    }

    public class IL1Iii extends com.google.common.collect.I1I {

        /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
        public final /* synthetic */ Comparator f6875IIiI;

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public Object f6876L11;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public final /* synthetic */ Iterator f6877LlIl;

        /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
        public final /* synthetic */ TreeBasedTable f6878lliiI1;

        public IL1Iii(TreeBasedTable treeBasedTable, Iterator it, Comparator comparator) {
            this.f6877LlIl = it;
            this.f6875IIiI = comparator;
            this.f6878lliiI1 = treeBasedTable;
        }

        @Override // com.google.common.collect.I1I
        public Object IL1Iii() {
            while (this.f6877LlIl.hasNext()) {
                Object next = this.f6877LlIl.next();
                Object obj = this.f6876L11;
                if (obj == null || this.f6875IIiI.compare(next, obj) != 0) {
                    this.f6876L11 = next;
                    return next;
                }
            }
            this.f6876L11 = null;
            return ILil();
        }
    }

    public static class ILil implements p016IiL.lL, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Comparator f6879ill;

        @Override // p016IiL.lL
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public Map get() {
            return new TreeMap(this.f6879ill);
        }

        public ILil(Comparator comparator) {
            this.f6879ill = comparator;
        }
    }

    public static <R extends Comparable, C extends Comparable, V> TreeBasedTable<R, C, V> create() {
        return new TreeBasedTable<>(AbstractC2026llL1.m6249lLi1LL(), AbstractC2026llL1.m6249lLi1LL());
    }

    public TreeBasedTable(Comparator<? super R> comparator, Comparator<? super C> comparator2) {
        super(new TreeMap(comparator), new ILil(comparator2));
        this.columnComparator = comparator2;
    }

    public static <R, C, V> TreeBasedTable<R, C, V> create(Comparator<? super R> comparator, Comparator<? super C> comparator2) {
        p016IiL.LlLI1.m416llL1ii(comparator);
        p016IiL.LlLI1.m416llL1ii(comparator2);
        return new TreeBasedTable<>(comparator, comparator2);
    }

    @Deprecated
    public Comparator<? super C> columnComparator() {
        return this.columnComparator;
    }

    @Override // com.google.common.collect.IIllLll1
    public SortedMap<C, V> row(R r) {
        return new I1I(this, r);
    }

    @Override // com.google.common.collect.IlLLII1I, com.google.common.collect.IIllLll1, com.google.common.collect.InterfaceC2008iiilI
    public SortedSet<R> rowKeySet() {
        return super.rowKeySet();
    }

    @Override // com.google.common.collect.IlLLII1I, com.google.common.collect.IIllLll1, com.google.common.collect.InterfaceC2008iiilI
    public SortedMap<R, Map<C, V>> rowMap() {
        return super.rowMap();
    }

    @Override // com.google.common.collect.IIllLll1, com.google.common.collect.lIlii, com.google.common.collect.InterfaceC2008iiilI
    public /* bridge */ /* synthetic */ Set cellSet() {
        return super.cellSet();
    }

    @Override // com.google.common.collect.IIllLll1, com.google.common.collect.lIlii
    public /* bridge */ /* synthetic */ void clear() {
        super.clear();
    }

    @Override // com.google.common.collect.IIllLll1
    public /* bridge */ /* synthetic */ Map column(Object obj) {
        return super.column(obj);
    }

    @Override // com.google.common.collect.IIllLll1, com.google.common.collect.InterfaceC2008iiilI
    public /* bridge */ /* synthetic */ Set columnKeySet() {
        return super.columnKeySet();
    }

    @Override // com.google.common.collect.IIllLll1, com.google.common.collect.InterfaceC2008iiilI
    public /* bridge */ /* synthetic */ Map columnMap() {
        return super.columnMap();
    }

    @Override // com.google.common.collect.IIllLll1, com.google.common.collect.lIlii
    public /* bridge */ /* synthetic */ boolean contains(Object obj, Object obj2) {
        return super.contains(obj, obj2);
    }

    @Override // com.google.common.collect.IIllLll1, com.google.common.collect.lIlii
    public /* bridge */ /* synthetic */ boolean containsColumn(Object obj) {
        return super.containsColumn(obj);
    }

    @Override // com.google.common.collect.IIllLll1, com.google.common.collect.lIlii
    public /* bridge */ /* synthetic */ boolean containsRow(Object obj) {
        return super.containsRow(obj);
    }

    @Override // com.google.common.collect.IIllLll1, com.google.common.collect.lIlii
    public /* bridge */ /* synthetic */ boolean containsValue(Object obj) {
        return super.containsValue(obj);
    }

    @Override // com.google.common.collect.IIllLll1
    public Iterator<C> createColumnKeyIterator() {
        Comparator<? super C> comparatorColumnComparator = columnComparator();
        return new IL1Iii(this, lILIlI.m6198lIlii(LllL.iIi1(this.backingMap.values(), new L11I() { // from class: com.google.common.collect.i11LI
            @Override // p016IiL.L11I
            public final Object apply(Object obj) {
                return ((Map) obj).keySet().iterator();
            }
        }), comparatorColumnComparator), comparatorColumnComparator);
    }

    @Override // com.google.common.collect.lIlii
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.common.collect.IIllLll1, com.google.common.collect.lIlii, com.google.common.collect.InterfaceC2008iiilI
    public /* bridge */ /* synthetic */ Object get(Object obj, Object obj2) {
        return super.get(obj, obj2);
    }

    @Override // com.google.common.collect.lIlii
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.common.collect.IIllLll1, com.google.common.collect.lIlii
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // com.google.common.collect.IIllLll1, com.google.common.collect.lIlii, com.google.common.collect.InterfaceC2008iiilI
    public /* bridge */ /* synthetic */ Object put(Object obj, Object obj2, Object obj3) {
        return super.put(obj, obj2, obj3);
    }

    @Override // com.google.common.collect.lIlii
    public /* bridge */ /* synthetic */ void putAll(InterfaceC2008iiilI interfaceC2008iiilI) {
        super.putAll(interfaceC2008iiilI);
    }

    @Override // com.google.common.collect.IIllLll1
    public /* bridge */ /* synthetic */ Object remove(Object obj, Object obj2) {
        return super.remove(obj, obj2);
    }

    @Deprecated
    public Comparator<? super R> rowComparator() {
        Comparator<? super R> comparator = rowKeySet().comparator();
        Objects.requireNonNull(comparator);
        return comparator;
    }

    @Override // com.google.common.collect.IIllLll1, com.google.common.collect.InterfaceC2008iiilI
    public /* bridge */ /* synthetic */ int size() {
        return super.size();
    }

    @Override // com.google.common.collect.lIlii
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Override // com.google.common.collect.IIllLll1, com.google.common.collect.lIlii
    public /* bridge */ /* synthetic */ Collection values() {
        return super.values();
    }

    public static <R, C, V> TreeBasedTable<R, C, V> create(TreeBasedTable<R, C, ? extends V> treeBasedTable) {
        TreeBasedTable<R, C, V> treeBasedTable2 = new TreeBasedTable<>(treeBasedTable.rowComparator(), treeBasedTable.columnComparator());
        treeBasedTable2.putAll(treeBasedTable);
        return treeBasedTable2;
    }
}
