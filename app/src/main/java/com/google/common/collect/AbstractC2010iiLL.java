package com.google.common.collect;

import java.util.Collection;
import java.util.Set;

/* JADX INFO: renamed from: com.google.common.collect.ii丨丨LL, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class AbstractC2010iiLL extends AbstractC2031IiIi implements Set {
    @Override // com.google.common.collect.AbstractC2031IiIi, com.google.common.collect.AbstractC2015iLl
    public abstract Set delegate();

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        return obj == this || delegate().equals(obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return delegate().hashCode();
    }

    public boolean standardEquals(Object obj) {
        return AbstractC2021liIi.IL1Iii(this, obj);
    }

    public int standardHashCode() {
        return AbstractC2021liIi.m6223IL(this);
    }

    @Override // com.google.common.collect.AbstractC2031IiIi
    public boolean standardRemoveAll(Collection<?> collection) {
        return AbstractC2021liIi.m6230il(this, (Collection) p016IiL.LlLI1.m416llL1ii(collection));
    }
}
