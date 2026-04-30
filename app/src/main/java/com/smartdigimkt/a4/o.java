package com.smartdigimkt.a4;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class o extends Exception {
    public static final int b = 1;
    public static final int c = 2;
    public final int a;

    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    public o(int i) {
        this.a = i;
    }

    public o(int i, Exception exc) {
        super(exc);
        this.a = i;
    }
}
