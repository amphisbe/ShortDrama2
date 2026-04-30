package com.google.common.collect;

import java.util.Comparator;
import java.util.Iterator;
import java.util.SortedSet;

/* JADX INFO: renamed from: com.google.common.collect.Lil丨I丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract class LilI extends AbstractC2010iiLL implements SortedSet {
    /* JADX INFO: renamed from: IL1Iii */
    public abstract SortedSet delegate();

    @Override // com.google.common.collect.AbstractC2031IiIi
    public boolean standardContains(Object obj) {
        return iL11ll.IL1Iii(comparator(), tailSet(obj).first(), obj) == 0;
    }

    @Override // com.google.common.collect.AbstractC2031IiIi
    public boolean standardRemove(Object obj) {
        try {
            Iterator it = tailSet(obj).iterator();
            if (it.hasNext()) {
                if (iL11ll.IL1Iii(comparator(), it.next(), obj) == 0) {
                    it.remove();
                    return true;
                }
            }
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    @Override // java.util.SortedSet
    public Comparator comparator() {
        return delegate().comparator();
    }

    @Override // java.util.SortedSet
    public Object first() {
        return delegate().first();
    }

    @Override // java.util.SortedSet
    public SortedSet headSet(Object obj) {
        return delegate().headSet(obj);
    }

    @Override // java.util.SortedSet
    public Object last() {
        return delegate().last();
    }

    @Override // java.util.SortedSet
    public SortedSet subSet(Object obj, Object obj2) {
        return delegate().subSet(obj, obj2);
    }

    @Override // java.util.SortedSet
    public SortedSet tailSet(Object obj) {
        return delegate().tailSet(obj);
    }
}
