package com.google.common.collect;

import java.util.ListIterator;

/* JADX INFO: renamed from: com.google.common.collect.L11Li丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class L11Li extends LLi implements ListIterator {
    public final ListIterator ILil() {
        return (ListIterator) this.f6771ill;
    }

    @Override // java.util.ListIterator
    public void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public void set(Object obj) {
        throw new UnsupportedOperationException();
    }

    public L11Li(ListIterator listIterator) {
        super(listIterator);
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return ILil().hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return ILil().nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return IL1Iii(ILil().previous());
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return ILil().previousIndex();
    }
}
