package com.google.common.collect;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableTable;
import com.google.common.collect.InterfaceC2008iiilI;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.common.collect.I丨ILLI, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class IILLI extends l1iII {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public static final ImmutableTable f6733IIiI = new IILLI(ImmutableList.of(), ImmutableSet.of(), ImmutableSet.of());

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final int[] f6734L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final int[] f6735LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final ImmutableMap f6736ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImmutableMap f6737;

    @Override // com.google.common.collect.ImmutableTable, com.google.common.collect.InterfaceC2008iiilI
    public ImmutableMap columnMap() {
        return ImmutableMap.copyOf((Map) this.f6737);
    }

    @Override // com.google.common.collect.l1iII
    public InterfaceC2008iiilI.IL1Iii getCell(int i) {
        Map.Entry entry = (Map.Entry) this.f6736ill.entrySet().asList().get(this.f6734L11[i]);
        ImmutableMap immutableMap = (ImmutableMap) entry.getValue();
        Map.Entry entry2 = (Map.Entry) immutableMap.entrySet().asList().get(this.f6735LlIl[i]);
        return ImmutableTable.cellOf(entry.getKey(), entry2.getKey(), entry2.getValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.l1iII
    public Object getValue(int i) {
        ImmutableMap immutableMap = (ImmutableMap) this.f6736ill.values().asList().get(this.f6734L11[i]);
        return immutableMap.values().asList().get(this.f6735LlIl[i]);
    }

    @Override // com.google.common.collect.ImmutableTable, com.google.common.collect.InterfaceC2008iiilI
    public ImmutableMap rowMap() {
        return ImmutableMap.copyOf((Map) this.f6736ill);
    }

    @Override // com.google.common.collect.ImmutableTable, com.google.common.collect.InterfaceC2008iiilI
    public int size() {
        return this.f6734L11.length;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public IILLI(ImmutableList immutableList, ImmutableSet immutableSet, ImmutableSet immutableSet2) {
        ImmutableMap immutableMapM5840il = I1LilL.m5840il(immutableSet);
        LinkedHashMap linkedHashMapM5837lIlii = I1LilL.m5837lIlii();
        liIlil it = immutableSet.iterator();
        while (it.hasNext()) {
            linkedHashMapM5837lIlii.put(it.next(), new LinkedHashMap());
        }
        LinkedHashMap linkedHashMapM5837lIlii2 = I1LilL.m5837lIlii();
        liIlil it2 = immutableSet2.iterator();
        while (it2.hasNext()) {
            linkedHashMapM5837lIlii2.put(it2.next(), new LinkedHashMap());
        }
        int[] iArr = new int[immutableList.size()];
        int[] iArr2 = new int[immutableList.size()];
        for (int i = 0; i < immutableList.size(); i++) {
            InterfaceC2008iiilI.IL1Iii iL1Iii = (InterfaceC2008iiilI.IL1Iii) immutableList.get(i);
            Object objILil = iL1Iii.ILil();
            Object objIL1Iii = iL1Iii.IL1Iii();
            Object value = iL1Iii.getValue();
            Integer num = (Integer) immutableMapM5840il.get(objILil);
            Objects.requireNonNull(num);
            iArr[i] = num.intValue();
            Map map = (Map) linkedHashMapM5837lIlii.get(objILil);
            Objects.requireNonNull(map);
            Map map2 = map;
            iArr2[i] = map2.size();
            ILil(objILil, objIL1Iii, map2.put(objIL1Iii, value), value);
            Map map3 = (Map) linkedHashMapM5837lIlii2.get(objIL1Iii);
            Objects.requireNonNull(map3);
            map3.put(objILil, value);
        }
        this.f6734L11 = iArr;
        this.f6735LlIl = iArr2;
        ImmutableMap.ILil iLil = new ImmutableMap.ILil(linkedHashMapM5837lIlii.size());
        for (Map.Entry entry : linkedHashMapM5837lIlii.entrySet()) {
            iLil.mo5967IiL(entry.getKey(), ImmutableMap.copyOf((Map) entry.getValue()));
        }
        this.f6736ill = iLil.mo5966IL();
        ImmutableMap.ILil iLil2 = new ImmutableMap.ILil(linkedHashMapM5837lIlii2.size());
        for (Map.Entry entry2 : linkedHashMapM5837lIlii2.entrySet()) {
            iLil2.mo5967IiL(entry2.getKey(), ImmutableMap.copyOf((Map) entry2.getValue()));
        }
        this.f6737 = iLil2.mo5966IL();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.l1iII, com.google.common.collect.ImmutableTable
    public Object writeReplace() {
        ImmutableMap immutableMapM5840il = I1LilL.m5840il(columnKeySet());
        int[] iArr = new int[cellSet().size()];
        liIlil it = cellSet().iterator();
        int i = 0;
        while (it.hasNext()) {
            Integer num = (Integer) immutableMapM5840il.get(((InterfaceC2008iiilI.IL1Iii) it.next()).IL1Iii());
            Objects.requireNonNull(num);
            iArr[i] = num.intValue();
            i++;
        }
        return ImmutableTable.ILil.IL1Iii(this, this.f6734L11, iArr);
    }
}
