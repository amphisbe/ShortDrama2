package com.google.common.collect;

import com.google.common.collect.il1L;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class IL1 extends ImmutableSortedMultiset {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final transient ImmutableSortedMultiset f6557ill;

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.ImmutableMultiset, com.google.common.collect.il1L
    public int count(Object obj) {
        return this.f6557ill.count(obj);
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.Ii1I1LlI
    public ImmutableSortedMultiset descendingMultiset() {
        return this.f6557ill;
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.Ii1I1LlI
    public il1L.IL1Iii firstEntry() {
        return this.f6557ill.lastEntry();
    }

    @Override // com.google.common.collect.ImmutableMultiset
    public il1L.IL1Iii getEntry(int i) {
        return this.f6557ill.entrySet().asList().reverse().get(i);
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.Ii1I1LlI
    public ImmutableSortedMultiset headMultiset(Object obj, BoundType boundType) {
        return this.f6557ill.tailMultiset(obj, boundType).descendingMultiset();
    }

    @Override // com.google.common.collect.ImmutableCollection
    public boolean isPartialView() {
        return this.f6557ill.isPartialView();
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.Ii1I1LlI
    public il1L.IL1Iii lastEntry() {
        return this.f6557ill.firstEntry();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.il1L
    public int size() {
        return this.f6557ill.size();
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.Ii1I1LlI
    public ImmutableSortedMultiset tailMultiset(Object obj, BoundType boundType) {
        return this.f6557ill.headMultiset(obj, boundType).descendingMultiset();
    }

    public IL1(ImmutableSortedMultiset immutableSortedMultiset) {
        this.f6557ill = immutableSortedMultiset;
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.ImmutableMultiset, com.google.common.collect.ImmutableCollection
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.ImmutableMultiset, com.google.common.collect.il1L
    public ImmutableSortedSet elementSet() {
        return this.f6557ill.elementSet().descendingSet();
    }
}
