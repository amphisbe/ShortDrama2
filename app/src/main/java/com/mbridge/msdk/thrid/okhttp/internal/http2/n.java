package com.mbridge.msdk.thrid.okhttp.internal.http2;

import java.io.IOException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class n extends IOException {
    public final b a;

    public n(b bVar) {
        super("stream was reset: " + bVar);
        this.a = bVar;
    }
}
