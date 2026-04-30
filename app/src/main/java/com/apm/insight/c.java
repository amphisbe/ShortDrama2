package com.apm.insight;

import com.apm.insight.l.g;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class c {
    private static com.apm.insight.b.a a = new com.apm.insight.b.a();

    public static com.apm.insight.b.a a() {
        return a;
    }

    public static void a(Throwable th, String str) {
        if (!e.i().isEnsureEnable() || g.a(th)) {
            return;
        }
        com.apm.insight.f.b.a(th, str, "core_exception_monitor");
    }
}
