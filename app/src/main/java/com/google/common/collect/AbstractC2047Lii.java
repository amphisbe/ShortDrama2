package com.google.common.collect;

import java.util.Collection;
import java.util.Set;

/* JADX INFO: renamed from: com.google.common.collect.丨丨Li丨i, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class AbstractC2047Lii extends AbstractC2031IiIi implements il1L {
    public abstract il1L IL1Iii();

    public abstract Set entrySet();

    @Override // com.google.common.collect.il1L
    public int setCount(Object obj, int i) {
        return IL1Iii().setCount(obj, i);
    }

    @Override // com.google.common.collect.AbstractC2031IiIi
    public boolean standardRemove(Object obj) {
        return remove(obj, 1) > 0;
    }

    @Override // java.util.Collection, com.google.common.collect.il1L
    public boolean equals(Object obj) {
        return obj == this || IL1Iii().equals(obj);
    }

    @Override // com.google.common.collect.il1L
    public boolean setCount(Object obj, int i, int i2) {
        return IL1Iii().setCount(obj, i, i2);
    }

    @Override // com.google.common.collect.il1L
    public int add(Object obj, int i) {
        return IL1Iii().add(obj, i);
    }

    @Override // com.google.common.collect.il1L
    public int count(Object obj) {
        return IL1Iii().count(obj);
    }

    @Override // java.util.Collection, com.google.common.collect.il1L
    public int hashCode() {
        return IL1Iii().hashCode();
    }

    @Override // com.google.common.collect.il1L
    public int remove(Object obj, int i) {
        return IL1Iii().remove(obj, i);
    }

    @Override // com.google.common.collect.AbstractC2031IiIi
    public boolean standardAddAll(Collection collection) {
        return LI1l.I1I(this, collection);
    }

    @Override // com.google.common.collect.AbstractC2031IiIi
    public void standardClear() {
        lILIlI.m6190IL(entrySet().iterator());
    }

    @Override // com.google.common.collect.AbstractC2031IiIi
    public boolean standardContains(Object obj) {
        if (count(obj) > 0) {
            return true;
        }
        return false;
    }

    @Override // com.google.common.collect.AbstractC2031IiIi
    public boolean standardRemoveAll(Collection collection) {
        return LI1l.m6047il(this, collection);
    }

    @Override // com.google.common.collect.AbstractC2031IiIi
    public boolean standardRetainAll(Collection collection) {
        return LI1l.ILL(this, collection);
    }

    @Override // com.google.common.collect.AbstractC2031IiIi
    public String standardToString() {
        return entrySet().toString();
    }
}
