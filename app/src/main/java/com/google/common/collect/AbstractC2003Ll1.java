package com.google.common.collect;

import java.util.Iterator;

/* JADX INFO: renamed from: com.google.common.collect.Ll丨1, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class AbstractC2003Ll1 implements LiiLI {
    public abstract void add(Range range);

    public void addAll(LiiLI liiLI) {
        addAll(liiLI.asRanges());
    }

    @Override // com.google.common.collect.LiiLI
    public abstract boolean encloses(Range range);

    public boolean enclosesAll(LiiLI liiLI) {
        return enclosesAll(liiLI.asRanges());
    }

    public abstract Range rangeContaining(Comparable comparable);

    public abstract void remove(Range range);

    @Override // com.google.common.collect.LiiLI
    public void removeAll(LiiLI liiLI) {
        removeAll(liiLI.asRanges());
    }

    public void addAll(Iterable iterable) {
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            add((Range) it.next());
        }
    }

    public boolean enclosesAll(Iterable iterable) {
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            if (!encloses((Range) it.next())) {
                return false;
            }
        }
        return true;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof LiiLI) {
            return asRanges().equals(((LiiLI) obj).asRanges());
        }
        return false;
    }

    public void removeAll(Iterable iterable) {
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            remove((Range) it.next());
        }
    }

    public void clear() {
        remove(Range.all());
    }

    public boolean contains(Comparable comparable) {
        if (rangeContaining(comparable) != null) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return asRanges().hashCode();
    }

    @Override // com.google.common.collect.LiiLI
    public boolean isEmpty() {
        return asRanges().isEmpty();
    }

    public final String toString() {
        return asRanges().toString();
    }
}
