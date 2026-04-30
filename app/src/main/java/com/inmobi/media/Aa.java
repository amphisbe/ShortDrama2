package com.inmobi.media;

import com.inmobi.commons.core.configs.AdConfig;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class Aa {
    public static C2127b5 a;
    public static F3 b;
    public static final AtomicBoolean c = new AtomicBoolean(false);

    public static void a() {
        LinkedHashMap linkedHashMap = O2.a;
        if (((AdConfig) AbstractC2354p5.a("ads", "null cannot be cast to non-null type com.inmobi.commons.core.configs.AdConfig", null)).getPingV2().getEnabled() && c.compareAndSet(false, true)) {
            Pa pa = new Pa();
            a = new C2127b5(pa);
            b = new F3(pa);
            C2127b5 c2127b5 = a;
            if (c2127b5 != null) {
                O4 o4 = c2127b5.e;
                o4.getClass();
                Ca ca = Ca.c;
                if (o4.a(ca)) {
                    o4.d = ca;
                    o4.a();
                    o4.c();
                    o4.d();
                }
            }
            F3 f3 = b;
            if (f3 != null) {
                W9 w9 = f3.e;
                w9.getClass();
                Ca ca2 = Ca.c;
                if (w9.a(ca2)) {
                    w9.d = ca2;
                    w9.a();
                }
            }
        }
    }
}
