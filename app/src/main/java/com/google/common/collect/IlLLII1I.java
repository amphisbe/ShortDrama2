package com.google.common.collect;

import com.google.common.collect.I1LilL;
import com.google.common.collect.IIllLll1;
import java.util.Comparator;
import java.util.Map;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class IlLLII1I extends IIllLll1 implements InterfaceC2008iiilI {
    private static final long serialVersionUID = 0;

    public class ILil extends IIllLll1.L11I implements SortedMap {
        public ILil() {
            super();
        }

        @Override // java.util.SortedMap
        public Comparator comparator() {
            return IlLLII1I.this.Ilil().comparator();
        }

        @Override // java.util.SortedMap
        public Object firstKey() {
            return IlLLII1I.this.Ilil().firstKey();
        }

        @Override // java.util.SortedMap
        public Object lastKey() {
            return IlLLII1I.this.Ilil().lastKey();
        }

        @Override // com.google.common.collect.I1LilL.iIi1
        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public SortedSet mo6268iILLL1() {
            return new I1LilL.LlLI1(this);
        }

        @Override // java.util.SortedMap
        public SortedMap headMap(Object obj) {
            p016IiL.LlLI1.m416llL1ii(obj);
            return new IlLLII1I(IlLLII1I.this.Ilil().headMap(obj), IlLLII1I.this.factory).rowMap();
        }

        @Override // com.google.common.collect.I1LilL.iIi1, java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public SortedSet keySet() {
            return (SortedSet) super.keySet();
        }

        @Override // java.util.SortedMap
        public SortedMap subMap(Object obj, Object obj2) {
            p016IiL.LlLI1.m416llL1ii(obj);
            p016IiL.LlLI1.m416llL1ii(obj2);
            return new IlLLII1I(IlLLII1I.this.Ilil().subMap(obj, obj2), IlLLII1I.this.factory).rowMap();
        }

        @Override // java.util.SortedMap
        public SortedMap tailMap(Object obj) {
            p016IiL.LlLI1.m416llL1ii(obj);
            return new IlLLII1I(IlLLII1I.this.Ilil().tailMap(obj), IlLLII1I.this.factory).rowMap();
        }
    }

    public final SortedMap Ilil() {
        return (SortedMap) this.backingMap;
    }

    @Override // com.google.common.collect.IIllLll1
    public SortedMap<Object, Map<Object, Object>> createRowMap() {
        return new ILil();
    }

    @Override // com.google.common.collect.IIllLll1, com.google.common.collect.InterfaceC2008iiilI
    public SortedSet rowKeySet() {
        return (SortedSet) rowMap().keySet();
    }

    @Override // com.google.common.collect.IIllLll1, com.google.common.collect.InterfaceC2008iiilI
    public SortedMap rowMap() {
        return (SortedMap) super.rowMap();
    }

    public IlLLII1I(SortedMap sortedMap, p016IiL.lL lLVar) {
        super(sortedMap, lLVar);
    }
}
