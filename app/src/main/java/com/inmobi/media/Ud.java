package com.inmobi.media;

import android.content.Context;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class Ud {
    public static final C6 a;
    public static int b;
    public static Integer c;

    public static int a() {
        if (b == -1) {
            C6 c6 = a;
            int i = 0;
            if (c6 != null) {
                Intrinsics.checkNotNullParameter("count", "key");
                i = c6.a.getInt("count", 0);
            }
            b = i;
        }
        return b;
    }

    static {
        C6 c6A;
        Context contextD = Uc.d();
        if (contextD != null) {
            ConcurrentHashMap concurrentHashMap = C6.b;
            c6A = B6.a(contextD, "imtelemetrydboverflow");
        } else {
            c6A = null;
        }
        a = c6A;
        b = -1;
    }
}
