package com.google.common.collect;

import com.google.common.collect.ImmutableTable;
import com.google.common.collect.InterfaceC2008iiilI;

/* JADX INFO: renamed from: com.google.common.collect.llIl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class C2025llIl extends ImmutableTable {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final Object f7012L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final Object f7013ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final Object f7014;

    public C2025llIl(Object obj, Object obj2, Object obj3) {
        this.f7013ill = p016IiL.LlLI1.m416llL1ii(obj);
        this.f7014 = p016IiL.LlLI1.m416llL1ii(obj2);
        this.f7012L11 = p016IiL.LlLI1.m416llL1ii(obj3);
    }

    @Override // com.google.common.collect.ImmutableTable, com.google.common.collect.InterfaceC2008iiilI
    public int size() {
        return 1;
    }

    @Override // com.google.common.collect.ImmutableTable
    public Object writeReplace() {
        return ImmutableTable.ILil.IL1Iii(this, new int[]{0}, new int[]{0});
    }

    @Override // com.google.common.collect.ImmutableTable
    /* JADX INFO: renamed from: column, reason: merged with bridge method [inline-methods] */
    public ImmutableMap mo6031column(Object obj) {
        p016IiL.LlLI1.m416llL1ii(obj);
        return containsColumn(obj) ? ImmutableMap.of(this.f7013ill, this.f7012L11) : ImmutableMap.of();
    }

    @Override // com.google.common.collect.ImmutableTable, com.google.common.collect.InterfaceC2008iiilI
    public ImmutableMap columnMap() {
        return ImmutableMap.of(this.f7014, ImmutableMap.of(this.f7013ill, this.f7012L11));
    }

    @Override // com.google.common.collect.ImmutableTable, com.google.common.collect.lIlii
    public ImmutableSet createCellSet() {
        return ImmutableSet.of(ImmutableTable.cellOf(this.f7013ill, this.f7014, this.f7012L11));
    }

    @Override // com.google.common.collect.ImmutableTable, com.google.common.collect.lIlii
    public ImmutableCollection createValues() {
        return ImmutableSet.of(this.f7012L11);
    }

    @Override // com.google.common.collect.ImmutableTable, com.google.common.collect.InterfaceC2008iiilI
    public ImmutableMap rowMap() {
        return ImmutableMap.of(this.f7013ill, ImmutableMap.of(this.f7014, this.f7012L11));
    }

    public C2025llIl(InterfaceC2008iiilI.IL1Iii iL1Iii) {
        this(iL1Iii.ILil(), iL1Iii.IL1Iii(), iL1Iii.getValue());
    }
}
