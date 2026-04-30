package com.google.common.collect;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.common.collect.lIi丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class lIiI extends liIlil {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Object f6987ill;

    public abstract Object IL1Iii(Object obj);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6987ill != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object obj = this.f6987ill;
        if (obj == null) {
            throw new NoSuchElementException();
        }
        this.f6987ill = IL1Iii(obj);
        return obj;
    }

    public lIiI(Object obj) {
        this.f6987ill = obj;
    }
}
