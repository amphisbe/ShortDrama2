package com.google.common.collect;

import com.google.common.collect.lLi1LL;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.google.common.collect.IL丨丨l, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class AbstractC1993ILl extends lLi1LL implements LillIL {
    private static final long serialVersionUID = 7431625294878419160L;

    @Override // com.google.common.collect.lLi1LL
    public Set<Object> createUnmodifiableEmptyCollection() {
        return Collections.EMPTY_SET;
    }

    @Override // com.google.common.collect.lLi1LL, com.google.common.collect.L11I, com.google.common.collect.Li1iLi
    public Set entries() {
        return (Set) super.entries();
    }

    @Override // com.google.common.collect.lLi1LL, com.google.common.collect.Li1iLi, com.google.common.collect.Lii1ii
    public Set get(Object obj) {
        return (Set) super.get(obj);
    }

    @Override // com.google.common.collect.lLi1LL, com.google.common.collect.Li1iLi
    public Set removeAll(Object obj) {
        return (Set) super.removeAll(obj);
    }

    @Override // com.google.common.collect.lLi1LL
    public Set replaceValues(Object obj, Iterable iterable) {
        return (Set) super.replaceValues(obj, iterable);
    }

    @Override // com.google.common.collect.lLi1LL
    public <E> Collection<E> unmodifiableCollectionSubclass(Collection<E> collection) {
        return Collections.unmodifiableSet((Set) collection);
    }

    @Override // com.google.common.collect.lLi1LL
    public Collection<Object> wrapCollection(Object obj, Collection<Object> collection) {
        return new lLi1LL.Lil(obj, (Set) collection);
    }

    public AbstractC1993ILl(Map map) {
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
