package com.tapjoy.internal;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class e0 extends Thread {
    public final /* synthetic */ HashMap a;
    public final /* synthetic */ g0 b;

    public e0(g0 g0Var, HashMap map) {
        this.b = g0Var;
        this.a = map;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() throws Throwable {
        super.run();
        e2 e2Var = this.b.e;
        String url = this.b.a + this.b.c;
        HashMap map = this.a;
        e2Var.getClass();
        Intrinsics.checkNotNullParameter(url, "url");
        e2.a(url, "", null, "application/x-www-form-urlencoded", e2.a(map));
    }
}
