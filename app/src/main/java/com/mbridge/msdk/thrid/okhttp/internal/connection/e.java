package com.mbridge.msdk.thrid.okhttp.internal.connection;

import java.io.IOException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class e extends RuntimeException {
    private IOException a;
    private IOException b;

    public IOException a() {
        return this.a;
    }

    public void a(IOException iOException) {
        com.mbridge.msdk.thrid.okhttp.internal.c.a((Throwable) this.a, (Throwable) iOException);
        this.b = iOException;
    }

    public IOException b() {
        return this.b;
    }

    public e(IOException iOException) {
        super(iOException);
        this.a = iOException;
        this.b = iOException;
    }
}
