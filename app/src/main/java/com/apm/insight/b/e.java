package com.apm.insight.b;

import androidx.annotation.CallSuper;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class e {
    public static long a;
    public static long b;
    public volatile boolean c = false;

    public boolean a() {
        return false;
    }

    @CallSuper
    public void b(String str) {
        this.c = false;
    }

    @CallSuper
    public void a(String str) {
        this.c = true;
    }
}
