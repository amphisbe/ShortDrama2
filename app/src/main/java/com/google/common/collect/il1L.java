package com.google.common.collect;

import java.util.Collection;
import java.util.Set;

/* JADX INFO: renamed from: com.google.common.collect.il1L丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public interface il1L extends Collection {

    /* JADX INFO: renamed from: com.google.common.collect.il1L丨$IL1Iii */
    public interface IL1Iii {
        int getCount();

        Object getElement();

        String toString();
    }

    int add(Object obj, int i);

    @Override // java.util.Collection, com.google.common.collect.il1L
    boolean contains(Object obj);

    @Override // java.util.Collection
    boolean containsAll(Collection<?> collection);

    int count(Object obj);

    Set<Object> elementSet();

    Set<IL1Iii> entrySet();

    @Override // com.google.common.collect.il1L
    boolean equals(Object obj);

    @Override // com.google.common.collect.il1L
    int hashCode();

    int remove(Object obj, int i);

    @Override // java.util.Collection
    boolean remove(Object obj);

    int setCount(Object obj, int i);

    boolean setCount(Object obj, int i, int i2);

    @Override // java.util.Collection, com.google.common.collect.il1L
    int size();
}
