package com.google.common.collect;

import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.google.common.collect.iiilI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public interface InterfaceC2008iiilI {

    /* JADX INFO: renamed from: com.google.common.collect.iiilI$IL1Iii */
    public interface IL1Iii {
        Object IL1Iii();

        Object ILil();

        Object getValue();
    }

    Set<IL1Iii> cellSet();

    Set<Object> columnKeySet();

    Map<Object, Map<Object, Object>> columnMap();

    Object get(Object obj, Object obj2);

    Object put(Object obj, Object obj2, Object obj3);

    Set<Object> rowKeySet();

    Map<Object, Map<Object, Object>> rowMap();

    int size();
}
