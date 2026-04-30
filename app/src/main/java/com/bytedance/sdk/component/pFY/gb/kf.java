package com.bytedance.sdk.component.pFY.gb;

import java.io.Closeable;
import java.io.InputStream;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class kf implements Closeable, AutoCloseable {
    public abstract InputStream ax();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public abstract void close();

    public abstract long gb();

    public abstract byte[] gq();

    public abstract id jK();

    public abstract String pFY();
}
