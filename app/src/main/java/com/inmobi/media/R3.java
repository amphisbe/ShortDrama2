package com.inmobi.media;

import java.io.Closeable;
import java.io.InputStream;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class R3 implements Closeable, AutoCloseable {
    public final InputStream[] a;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        for (InputStream inputStream : this.a) {
            Ge.a(inputStream);
        }
    }

    public R3(InputStream[] inputStreamArr) {
        this.a = inputStreamArr;
    }
}
