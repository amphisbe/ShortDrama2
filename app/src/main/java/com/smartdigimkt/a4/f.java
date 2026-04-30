package com.smartdigimkt.a4;

import com.smartdigimkt.a4.i;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public interface f<T extends i> {
    public static final int a = 0;
    public static final int b = 1;
    public static final int c = 2;
    public static final int d = 3;
    public static final int e = 4;

    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    int d();

    Map<String, String> e();

    T f();

    byte[] g();

    a h();

    public static class a extends Exception {
        public a(Throwable th) {
            super(th);
        }
    }
}
