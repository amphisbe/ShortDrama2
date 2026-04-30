package com.google.common.collect;

import java.util.Collection;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: renamed from: com.google.common.collect.Lil, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class AbstractC2000Lil extends llL1ii {
    @Override // com.google.common.collect.lLi1LL
    public SortedMap<Object, Collection<Object>> backingMap() {
        return (SortedMap) super.backingMap();
    }

    public AbstractC2000Lil(SortedMap sortedMap) {
        super(sortedMap);
    }

    @Override // com.google.common.collect.llL1ii, com.google.common.collect.AbstractC1993ILl, com.google.common.collect.L11I, com.google.common.collect.Li1iLi
    public SortedMap asMap() {
        return (SortedMap) super.asMap();
    }

    @Override // com.google.common.collect.lLi1LL, com.google.common.collect.L11I
    public Set<Object> createKeySet() {
        return createMaybeNavigableKeySet();
    }

    @Override // com.google.common.collect.L11I, com.google.common.collect.Li1iLi
    public SortedSet keySet() {
        return (SortedSet) super.keySet();
    }
}
