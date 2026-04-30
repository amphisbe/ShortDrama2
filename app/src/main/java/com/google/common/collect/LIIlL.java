package com.google.common.collect;

import java.util.concurrent.ConcurrentMap;

/* JADX INFO: renamed from: com.google.common.collect.LIIl丨丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class LIIlL extends AbstractC2032L implements ConcurrentMap {
    public abstract ConcurrentMap IL1Iii();

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public Object replace(Object obj, Object obj2) {
        return IL1Iii().replace(obj, obj2);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean replace(Object obj, Object obj2, Object obj3) {
        return IL1Iii().replace(obj, obj2, obj3);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public Object putIfAbsent(Object obj, Object obj2) {
        return IL1Iii().putIfAbsent(obj, obj2);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean remove(Object obj, Object obj2) {
        return IL1Iii().remove(obj, obj2);
    }
}
