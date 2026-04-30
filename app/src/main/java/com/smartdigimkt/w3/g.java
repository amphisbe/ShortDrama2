package com.smartdigimkt.w3;

import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class g extends Exception {
    public static final int c = 0;
    public static final int d = 1;
    public static final int e = 2;
    public final int a;
    public final int b;

    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    public static g a(Exception exc, int i) {
        return new g(1, null, exc, i);
    }

    public static g a(IOException iOException) {
        return new g(0, null, iOException, -1);
    }

    public Exception b() {
        com.smartdigimkt.p4.a.b(this.a == 1);
        return (Exception) getCause();
    }

    public IOException c() {
        com.smartdigimkt.p4.a.b(this.a == 0);
        return (IOException) getCause();
    }

    public RuntimeException d() {
        com.smartdigimkt.p4.a.b(this.a == 2);
        return (RuntimeException) getCause();
    }

    private g(int i, String str, Throwable th, int i2) {
        super(str, th);
        this.a = i;
        this.b = i2;
    }

    public static g a(RuntimeException runtimeException) {
        return new g(2, null, runtimeException, -1);
    }
}
