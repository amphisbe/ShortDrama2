package com.google.common.collect;

import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class LinkedHashMultiset<E> extends iILLL1 {
    public static <E> LinkedHashMultiset<E> create() {
        return create(3);
    }

    public static <E> LinkedHashMultiset<E> create(int i) {
        return new LinkedHashMultiset<>(i);
    }

    @Override // com.google.common.collect.iILLL1
    public I11 newBackingMap(int i) {
        return new LII1(i);
    }

    public LinkedHashMultiset(int i) {
        super(i);
    }

    public static <E> LinkedHashMultiset<E> create(Iterable<? extends E> iterable) {
        LinkedHashMultiset<E> linkedHashMultisetCreate = create(LI1l.m6041IiL(iterable));
        LllL.IL1Iii(linkedHashMultisetCreate, iterable);
        return linkedHashMultisetCreate;
    }

    @Override // com.google.common.collect.AbstractC2035il, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.il1L
    public /* bridge */ /* synthetic */ boolean contains(Object obj) {
        return super.contains(obj);
    }

    @Override // com.google.common.collect.AbstractC2035il, com.google.common.collect.il1L
    public /* bridge */ /* synthetic */ Set elementSet() {
        return super.elementSet();
    }

    @Override // com.google.common.collect.AbstractC2035il, com.google.common.collect.il1L
    public /* bridge */ /* synthetic */ Set entrySet() {
        return super.entrySet();
    }

    @Override // com.google.common.collect.AbstractC2035il, java.util.AbstractCollection, java.util.Collection
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }
}
