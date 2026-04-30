package com.google.common.collect;

import java.io.Serializable;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class HashBasedTable<R, C, V> extends IIllLll1 {
    private static final long serialVersionUID = 0;

    public static class IL1Iii implements p016IiL.lL, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final int f6485ill;

        @Override // p016IiL.lL
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public Map get() {
            return I1LilL.iIi1(this.f6485ill);
        }

        public IL1Iii(int i) {
            this.f6485ill = i;
        }
    }

    public static <R, C, V> HashBasedTable<R, C, V> create() {
        return new HashBasedTable<>(new LinkedHashMap(), new IL1Iii(0));
    }

    public static <R, C, V> HashBasedTable<R, C, V> create(int i, int i2) {
        AbstractC2034i.ILil(i2, "expectedCellsPerRow");
        return new HashBasedTable<>(I1LilL.iIi1(i), new IL1Iii(i2));
    }

    public HashBasedTable(Map<R, Map<C, V>> map, IL1Iii iL1Iii) {
        super(map, iL1Iii);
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

    @Override // com.google.common.collect.IIllLll1
    public /* bridge */ /* synthetic */ Map row(Object obj) {
        return super.row(obj);
    }

    @Override // com.google.common.collect.IIllLll1, com.google.common.collect.InterfaceC2008iiilI
    public /* bridge */ /* synthetic */ Set rowKeySet() {
        return super.rowKeySet();
    }

    @Override // com.google.common.collect.IIllLll1, com.google.common.collect.InterfaceC2008iiilI
    public /* bridge */ /* synthetic */ Map rowMap() {
        return super.rowMap();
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

    public static <R, C, V> HashBasedTable<R, C, V> create(InterfaceC2008iiilI interfaceC2008iiilI) {
        HashBasedTable<R, C, V> hashBasedTableCreate = create();
        hashBasedTableCreate.putAll(interfaceC2008iiilI);
        return hashBasedTableCreate;
    }
}
