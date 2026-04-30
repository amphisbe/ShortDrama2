package com.google.common.collect;

import com.google.common.collect.il1L;
import java.util.Comparator;
import java.util.NavigableSet;
import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public interface Ii1I1LlI extends il1L, InterfaceC2022li {
    @Override // com.google.common.collect.InterfaceC2022li
    Comparator<Object> comparator();

    Ii1I1LlI descendingMultiset();

    @Override // com.google.common.collect.il1L
    NavigableSet<Object> elementSet();

    @Override // com.google.common.collect.il1L
    Set<il1L.IL1Iii> entrySet();

    il1L.IL1Iii firstEntry();

    Ii1I1LlI headMultiset(Object obj, BoundType boundType);

    il1L.IL1Iii lastEntry();

    il1L.IL1Iii pollFirstEntry();

    il1L.IL1Iii pollLastEntry();

    Ii1I1LlI subMultiset(Object obj, BoundType boundType, Object obj2, BoundType boundType2);

    Ii1I1LlI tailMultiset(Object obj, BoundType boundType);
}
