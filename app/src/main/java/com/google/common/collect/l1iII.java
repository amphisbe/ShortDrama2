package com.google.common.collect;

import com.google.common.collect.InterfaceC2008iiilI;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: renamed from: com.google.common.collect.l1i丨I丨I丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class l1iII extends ImmutableTable {

    /* JADX INFO: renamed from: com.google.common.collect.l1i丨I丨I丨$I1I */
    public final class I1I extends ImmutableList {
        public I1I() {
        }

        @Override // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return true;
        }

        @Override // java.util.List
        public Object get(int i) {
            return l1iII.this.getValue(i);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return l1iII.this.size();
        }

        @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection
        public Object writeReplace() {
            return super.writeReplace();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.l1i丨I丨I丨$ILil */
    public final class ILil extends l1ILIl {
        public ILil() {
        }

        @Override // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return false;
        }

        @Override // com.google.common.collect.l1ILIl
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public InterfaceC2008iiilI.IL1Iii get(int i) {
            return l1iII.this.getCell(i);
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object obj) {
            if (obj instanceof InterfaceC2008iiilI.IL1Iii) {
                InterfaceC2008iiilI.IL1Iii iL1Iii = (InterfaceC2008iiilI.IL1Iii) obj;
                Object obj2 = l1iII.this.get(iL1Iii.ILil(), iL1Iii.IL1Iii());
                if (obj2 != null && obj2.equals(iL1Iii.getValue())) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return l1iII.this.size();
        }

        @Override // com.google.common.collect.l1ILIl, com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
        public Object writeReplace() {
            return super.writeReplace();
        }
    }

    public static /* synthetic */ int IL1Iii(Comparator comparator, Comparator comparator2, InterfaceC2008iiilI.IL1Iii iL1Iii, InterfaceC2008iiilI.IL1Iii iL1Iii2) {
        int iCompare = comparator == null ? 0 : comparator.compare(iL1Iii.ILil(), iL1Iii2.ILil());
        if (iCompare != 0) {
            return iCompare;
        }
        if (comparator2 == null) {
            return 0;
        }
        return comparator2.compare(iL1Iii.IL1Iii(), iL1Iii2.IL1Iii());
    }

    public abstract InterfaceC2008iiilI.IL1Iii getCell(int i);

    public abstract Object getValue(int i);

    @Override // com.google.common.collect.ImmutableTable
    public abstract Object writeReplace();

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static l1iII m6188IL(Iterable iterable, Comparator comparator, Comparator comparator2) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        ImmutableList immutableListCopyOf = ImmutableList.copyOf(iterable);
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            InterfaceC2008iiilI.IL1Iii iL1Iii = (InterfaceC2008iiilI.IL1Iii) it.next();
            linkedHashSet.add(iL1Iii.ILil());
            linkedHashSet2.add(iL1Iii.IL1Iii());
        }
        return Ilil(immutableListCopyOf, comparator == null ? ImmutableSet.copyOf((Collection) linkedHashSet) : ImmutableSet.copyOf((Collection) ImmutableList.sortedCopyOf(comparator, linkedHashSet)), comparator2 == null ? ImmutableSet.copyOf((Collection) linkedHashSet2) : ImmutableSet.copyOf((Collection) ImmutableList.sortedCopyOf(comparator2, linkedHashSet2)));
    }

    public final void ILil(Object obj, Object obj2, Object obj3, Object obj4) {
        p016IiL.LlLI1.m408ILl(obj3 == null, "Duplicate key: (row=%s, column=%s), values: [%s, %s].", obj, obj2, obj4, obj3);
    }

    @Override // com.google.common.collect.ImmutableTable, com.google.common.collect.lIlii
    public final ImmutableSet createCellSet() {
        return isEmpty() ? ImmutableSet.of() : new ILil();
    }

    @Override // com.google.common.collect.ImmutableTable, com.google.common.collect.lIlii
    public final ImmutableCollection createValues() {
        return isEmpty() ? ImmutableList.of() : new I1I();
    }

    public static l1iII I1I(List list, final Comparator comparator, final Comparator comparator2) {
        p016IiL.LlLI1.m416llL1ii(list);
        if (comparator != null || comparator2 != null) {
            Collections.sort(list, new Comparator() { // from class: com.google.common.collect.丨l丨L1
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return l1iII.IL1Iii(comparator, comparator2, (InterfaceC2008iiilI.IL1Iii) obj, (InterfaceC2008iiilI.IL1Iii) obj2);
                }
            });
        }
        return m6188IL(list, comparator, comparator2);
    }

    public static l1iII Ilil(ImmutableList immutableList, ImmutableSet immutableSet, ImmutableSet immutableSet2) {
        if (immutableList.size() > (((long) immutableSet.size()) * ((long) immutableSet2.size())) / 2) {
            return new LllI11(immutableList, immutableSet, immutableSet2);
        }
        return new IILLI(immutableList, immutableSet, immutableSet2);
    }
}
