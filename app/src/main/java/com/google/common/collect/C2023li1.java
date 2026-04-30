package com.google.common.collect;

import com.google.common.collect.I1LilL;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;

/* JADX INFO: renamed from: com.google.common.collect.li丨1, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class C2023li1 implements InterfaceC2005iIi {

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public static final InterfaceC2005iIi f7006 = new IL1Iii();

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final NavigableMap f7007ill = I1LilL.iIlLiL();

    /* JADX INFO: renamed from: com.google.common.collect.li丨1$I1I */
    public static final class I1I extends AbstractC1998IiL {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Range f7008ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final Object f7009;

        public I1I(AbstractC2013iLI abstractC2013iLI, AbstractC2013iLI abstractC2013iLI2, Object obj) {
            this(Range.create(abstractC2013iLI, abstractC2013iLI2), obj);
        }

        public I1I(Range range, Object obj) {
            this.f7008ill = range;
            this.f7009 = obj;
        }

        public boolean Ilil(Comparable comparable) {
            return this.f7008ill.contains(comparable);
        }

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public AbstractC2013iLI m6235IiL() {
            return this.f7008ill.upperBound;
        }

        @Override // com.google.common.collect.AbstractC1998IiL, java.util.Map.Entry
        public Object getValue() {
            return this.f7009;
        }

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public AbstractC2013iLI m6236iILLL1() {
            return this.f7008ill.lowerBound;
        }

        @Override // com.google.common.collect.AbstractC1998IiL, java.util.Map.Entry
        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Range getKey() {
            return this.f7008ill;
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.li丨1$IL1Iii */
    public class IL1Iii implements InterfaceC2005iIi {
        @Override // com.google.common.collect.InterfaceC2005iIi
        public Map asMapOfRanges() {
            return Collections.EMPTY_MAP;
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.li丨1$ILil */
    public final class ILil extends I1LilL.lIiI {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Iterable f7010ill;

        public ILil(Iterable iterable) {
            this.f7010ill = iterable;
        }

        @Override // com.google.common.collect.I1LilL.lIiI
        public Iterator IL1Iii() {
            return this.f7010ill.iterator();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object get(Object obj) {
            if (!(obj instanceof Range)) {
                return null;
            }
            Range range = (Range) obj;
            I1I i1i = (I1I) C2023li1.this.f7007ill.get(range.lowerBound);
            if (i1i == null || !i1i.getKey().equals(range)) {
                return null;
            }
            return i1i.getValue();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return C2023li1.this.f7007ill.size();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            if (get(obj) != null) {
                return true;
            }
            return false;
        }
    }

    public static C2023li1 ILil() {
        return new C2023li1();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public Map.Entry m6231IL(Comparable comparable) {
        Map.Entry entryFloorEntry = this.f7007ill.floorEntry(AbstractC2013iLI.m6174IL(comparable));
        if (entryFloorEntry == null || !((I1I) entryFloorEntry.getValue()).Ilil(comparable)) {
            return null;
        }
        return (Map.Entry) entryFloorEntry.getValue();
    }

    @Override // com.google.common.collect.InterfaceC2005iIi
    public Map asMapOfRanges() {
        return new ILil(this.f7007ill.values());
    }

    public boolean equals(Object obj) {
        if (obj instanceof InterfaceC2005iIi) {
            return asMapOfRanges().equals(((InterfaceC2005iIi) obj).asMapOfRanges());
        }
        return false;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m6233iILLL1(AbstractC2013iLI abstractC2013iLI, AbstractC2013iLI abstractC2013iLI2, Object obj) {
        this.f7007ill.put(abstractC2013iLI, new I1I(abstractC2013iLI, abstractC2013iLI2, obj));
    }

    public String toString() {
        return this.f7007ill.values().toString();
    }

    public Object I1I(Comparable comparable) {
        Map.Entry entryM6231IL = m6231IL(comparable);
        if (entryM6231IL == null) {
            return null;
        }
        return entryM6231IL.getValue();
    }

    public void Ilil(Range range, Object obj) {
        if (!range.isEmpty()) {
            p016IiL.LlLI1.m416llL1ii(obj);
            m6232IiL(range);
            this.f7007ill.put(range.lowerBound, new I1I(range, obj));
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public void m6232IiL(Range range) {
        if (range.isEmpty()) {
            return;
        }
        Map.Entry entryLowerEntry = this.f7007ill.lowerEntry(range.lowerBound);
        if (entryLowerEntry != null) {
            I1I i1i = (I1I) entryLowerEntry.getValue();
            if (i1i.m6235IiL().compareTo(range.lowerBound) > 0) {
                if (i1i.m6235IiL().compareTo(range.upperBound) > 0) {
                    m6233iILLL1(range.upperBound, i1i.m6235IiL(), ((I1I) entryLowerEntry.getValue()).getValue());
                }
                m6233iILLL1(i1i.m6236iILLL1(), range.lowerBound, ((I1I) entryLowerEntry.getValue()).getValue());
            }
        }
        Map.Entry entryLowerEntry2 = this.f7007ill.lowerEntry(range.upperBound);
        if (entryLowerEntry2 != null) {
            I1I i1i2 = (I1I) entryLowerEntry2.getValue();
            if (i1i2.m6235IiL().compareTo(range.upperBound) > 0) {
                m6233iILLL1(range.upperBound, i1i2.m6235IiL(), ((I1I) entryLowerEntry2.getValue()).getValue());
            }
        }
        this.f7007ill.subMap(range.lowerBound, range.upperBound).clear();
    }

    public int hashCode() {
        return asMapOfRanges().hashCode();
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m6234lLi1LL(InterfaceC2005iIi interfaceC2005iIi) {
        for (Map.Entry<Range<Comparable>, Object> entry : interfaceC2005iIi.asMapOfRanges().entrySet()) {
            Ilil(entry.getKey(), entry.getValue());
        }
    }
}
