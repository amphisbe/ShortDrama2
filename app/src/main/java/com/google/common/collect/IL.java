package com.google.common.collect;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.common.collect.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class IL extends lLi1LL implements Lii1ii {
    private static final long serialVersionUID = 6588350623831699109L;

    @Override // com.google.common.collect.lLi1LL
    public List<Object> createUnmodifiableEmptyCollection() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.google.common.collect.lLi1LL, com.google.common.collect.Li1iLi, com.google.common.collect.Lii1ii
    public List get(Object obj) {
        return (List) super.get(obj);
    }

    @Override // com.google.common.collect.lLi1LL, com.google.common.collect.Li1iLi
    public List removeAll(Object obj) {
        return (List) super.removeAll(obj);
    }

    @Override // com.google.common.collect.lLi1LL
    public List replaceValues(Object obj, Iterable iterable) {
        return (List) super.replaceValues(obj, iterable);
    }

    @Override // com.google.common.collect.lLi1LL
    public <E> Collection<E> unmodifiableCollectionSubclass(Collection<E> collection) {
        return Collections.unmodifiableList((List) collection);
    }

    @Override // com.google.common.collect.lLi1LL
    public Collection<Object> wrapCollection(Object obj, Collection<Object> collection) {
        return wrapList(obj, (List) collection, null);
    }

    public IL(Map map) {
        super(map);
    }

    @Override // com.google.common.collect.L11I, com.google.common.collect.Li1iLi
    public Map asMap() {
        return super.asMap();
    }

    @Override // com.google.common.collect.L11I
    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.common.collect.lLi1LL, com.google.common.collect.L11I, com.google.common.collect.Li1iLi
    public boolean put(Object obj, Object obj2) {
        return super.put(obj, obj2);
    }
}
