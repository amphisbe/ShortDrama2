package com.inmobi.media;

import android.content.Context;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class V5 {
    public static C6 a;

    public static final C6 a() {
        C6 c6A;
        if (a == null) {
            Context contextD = Uc.d();
            if (contextD != null) {
                ConcurrentHashMap concurrentHashMap = C6.b;
                c6A = B6.a(contextD, "CrashSession-store");
            } else {
                c6A = null;
            }
            a = c6A;
        }
        return a;
    }

    public static final long a(AbstractC2368q3 crashType) {
        Intrinsics.checkNotNullParameter(crashType, "crashType");
        C6 c6A = a();
        if (c6A == null) {
            return 0L;
        }
        String key = crashType.b;
        Intrinsics.checkNotNullParameter(key, "key");
        return c6A.a.getLong(key, 0L);
    }
}
