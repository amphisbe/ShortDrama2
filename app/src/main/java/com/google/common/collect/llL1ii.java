package com.google.common.collect;

import com.google.common.collect.lLi1LL;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.NavigableSet;
import java.util.SortedSet;

/* JADX INFO: renamed from: com.google.common.collect.ll丨L1ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public abstract class llL1ii extends AbstractC1993ILl implements LillIL {
    private static final long serialVersionUID = 430848587173315748L;

    @Override // com.google.common.collect.lLi1LL
    public abstract SortedSet createCollection();

    @Override // com.google.common.collect.AbstractC1993ILl, com.google.common.collect.lLi1LL
    public <E> SortedSet<E> unmodifiableCollectionSubclass(Collection<E> collection) {
        return collection instanceof NavigableSet ? AbstractC2021liIi.m6228lIiI((NavigableSet) collection) : Collections.unmodifiableSortedSet((SortedSet) collection);
    }

    @Override // com.google.common.collect.AbstractC1993ILl, com.google.common.collect.lLi1LL
    public Collection<Object> wrapCollection(Object obj, Collection<Object> collection) {
        return collection instanceof NavigableSet ? new lLi1LL.C2027ILl(obj, (NavigableSet) collection, null) : new lLi1LL.LlLI1(obj, (SortedSet) collection, null);
    }

    public llL1ii(Map map) {
        super(map);
    }

    @Override // com.google.common.collect.AbstractC1993ILl, com.google.common.collect.L11I, com.google.common.collect.Li1iLi
    public Map asMap() {
        return super.asMap();
    }

    @Override // com.google.common.collect.AbstractC1993ILl, com.google.common.collect.lLi1LL
    public SortedSet<Object> createUnmodifiableEmptyCollection() {
        return unmodifiableCollectionSubclass((Collection) createCollection());
    }

    @Override // com.google.common.collect.AbstractC1993ILl, com.google.common.collect.lLi1LL, com.google.common.collect.Li1iLi, com.google.common.collect.Lii1ii
    public SortedSet get(Object obj) {
        return (SortedSet) super.get(obj);
    }

    @Override // com.google.common.collect.AbstractC1993ILl, com.google.common.collect.lLi1LL, com.google.common.collect.Li1iLi
    public SortedSet removeAll(Object obj) {
        return (SortedSet) super.removeAll(obj);
    }

    @Override // com.google.common.collect.AbstractC1993ILl, com.google.common.collect.lLi1LL
    public SortedSet replaceValues(Object obj, Iterable iterable) {
        return (SortedSet) super.replaceValues(obj, iterable);
    }

    @Override // com.google.common.collect.lLi1LL, com.google.common.collect.L11I, com.google.common.collect.Li1iLi
    public Collection values() {
        return super.values();
    }
}
