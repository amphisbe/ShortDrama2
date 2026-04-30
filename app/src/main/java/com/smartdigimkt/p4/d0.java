package com.smartdigimkt.p4;

import android.os.Trace;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class d0 {
    public static void a(String str) {
        if (f0.a >= 18) {
            b(str);
        }
    }

    private static void b(String str) {
        Trace.beginSection(str);
    }

    private static void b() {
        Trace.endSection();
    }

    private d0() {
    }

    public static void a() {
        if (f0.a >= 18) {
            b();
        }
    }
}
