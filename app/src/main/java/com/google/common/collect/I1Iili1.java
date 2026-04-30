package com.google.common.collect;

import java.util.Comparator;
import java.util.SortedSet;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class I1Iili1 {
    public static Comparator IL1Iii(SortedSet sortedSet) {
        Comparator comparator = sortedSet.comparator();
        if (comparator == null) {
            return AbstractC2026llL1.m6249lLi1LL();
        }
        return comparator;
    }

    public static boolean ILil(Comparator comparator, Iterable iterable) {
        Comparator<Object> comparator2;
        p016IiL.LlLI1.m416llL1ii(comparator);
        p016IiL.LlLI1.m416llL1ii(iterable);
        if (iterable instanceof SortedSet) {
            comparator2 = IL1Iii((SortedSet) iterable);
        } else if (iterable instanceof InterfaceC2022li) {
            comparator2 = ((InterfaceC2022li) iterable).comparator();
        } else {
            return false;
        }
        return comparator.equals(comparator2);
    }
}
