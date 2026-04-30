package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p016IiL.lIiI;

/* JADX INFO: renamed from: com.google.common.collect.丨L, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class AbstractC2032L extends AbstractC2015iLl implements Map {
    @Override // com.google.common.collect.AbstractC2015iLl
    public abstract Map delegate();

    public boolean equals(Object obj) {
        return obj == this || delegate().equals(obj);
    }

    public void clear() {
        delegate().clear();
    }

    public boolean containsKey(Object obj) {
        return delegate().containsKey(obj);
    }

    public boolean containsValue(Object obj) {
        return delegate().containsValue(obj);
    }

    public Set<Map.Entry<Object, Object>> entrySet() {
        return delegate().entrySet();
    }

    public Object get(Object obj) {
        return delegate().get(obj);
    }

    public int hashCode() {
        return delegate().hashCode();
    }

    public boolean isEmpty() {
        return delegate().isEmpty();
    }

    public Set<Object> keySet() {
        return delegate().keySet();
    }

    public Object put(Object obj, Object obj2) {
        return delegate().put(obj, obj2);
    }

    public void putAll(Map<Object, Object> map) {
        delegate().putAll(map);
    }

    public Object remove(Object obj) {
        return delegate().remove(obj);
    }

    public int size() {
        return delegate().size();
    }

    public void standardClear() {
        lILIlI.m6190IL(entrySet().iterator());
    }

    public boolean standardContainsKey(Object obj) {
        return I1LilL.m5839lLi1LL(this, obj);
    }

    public boolean standardContainsValue(Object obj) {
        return I1LilL.m5834iILLL1(this, obj);
    }

    public boolean standardEquals(Object obj) {
        return I1LilL.m5829IiL(this, obj);
    }

    public int standardHashCode() {
        return AbstractC2021liIi.m6223IL(entrySet());
    }

    public boolean standardIsEmpty() {
        return !entrySet().iterator().hasNext();
    }

    public void standardPutAll(Map<Object, Object> map) {
        I1LilL.I11li1(this, map);
    }

    public Object standardRemove(Object obj) {
        Iterator<Map.Entry<Object, Object>> it = entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<Object, Object> next = it.next();
            if (lIiI.IL1Iii(next.getKey(), obj)) {
                Object value = next.getValue();
                it.remove();
                return value;
            }
        }
        return null;
    }

    public String standardToString() {
        return I1LilL.m5842l(this);
    }

    public Collection<Object> values() {
        return delegate().values();
    }
}
