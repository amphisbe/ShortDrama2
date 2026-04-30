package com.google.common.collect;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public interface Li1iLi {
    Map<Object, Collection<Object>> asMap();

    void clear();

    boolean containsEntry(Object obj, Object obj2);

    boolean containsKey(Object obj);

    Collection<Map.Entry<Object, Object>> entries();

    Collection<Object> get(Object obj);

    boolean isEmpty();

    Set<Object> keySet();

    boolean put(Object obj, Object obj2);

    boolean putAll(Li1iLi li1iLi);

    boolean remove(Object obj, Object obj2);

    Collection<Object> removeAll(Object obj);

    int size();

    Collection<Object> values();
}
