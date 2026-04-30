package com.inmobi.media;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableIterator;

/* JADX INFO: renamed from: com.inmobi.media.g8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class C2213g8 implements Iterator, KMutableIterator {
    public int a;
    public final /* synthetic */ C2229h8 b;

    public C2213g8(C2229h8 c2229h8) {
        this.b = c2229h8;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.a < this.b.B;
    }

    @Override // java.util.Iterator
    public final Object next() {
        try {
            ArrayList arrayList = this.b.A;
            int i = this.a;
            this.a = i + 1;
            C2164d8 c2164d8 = (C2164d8) arrayList.get(i);
            Intrinsics.checkNotNull(c2164d8);
            return c2164d8;
        } catch (IndexOutOfBoundsException e) {
            this.a--;
            throw new NoSuchElementException(e.getMessage());
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
