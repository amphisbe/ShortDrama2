package com.google.common.collect;

import java.util.Comparator;
import java.util.SortedMap;

/* JADX INFO: renamed from: com.google.common.collect.iL1丨1ll, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract class iL11ll extends AbstractC2032L implements SortedMap {
    public static int IL1Iii(Comparator comparator, Object obj, Object obj2) {
        return comparator == null ? ((Comparable) obj).compareTo(obj2) : comparator.compare(obj, obj2);
    }
}
