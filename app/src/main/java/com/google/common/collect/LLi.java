package com.google.common.collect;

import java.util.Iterator;

/* JADX INFO: renamed from: com.google.common.collect.LLi丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class LLi implements Iterator {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final Iterator f6771ill;

    public abstract Object IL1Iii(Object obj);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6771ill.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return IL1Iii(this.f6771ill.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f6771ill.remove();
    }

    public LLi(Iterator it) {
        this.f6771ill = (Iterator) p016IiL.LlLI1.m416llL1ii(it);
    }
}
