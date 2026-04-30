package com.inmobi.media;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class I5 {
    public static final Lazy a;
    public static String b;
    public static final String c;

    public static void a() {
        b = null;
        C6 c6 = (C6) a.getValue();
        if (c6 != null) {
            c6.a("cip");
        }
        Intrinsics.checkNotNull(c);
    }

    static {
        Lazy lazy = LazyKt.lazy(H5.a);
        a = lazy;
        String simpleName = I5.class.getSimpleName();
        c = simpleName;
        Intrinsics.checkNotNull(simpleName);
        C6 c6 = (C6) lazy.getValue();
        String string = null;
        if (c6 != null) {
            Intrinsics.checkNotNullParameter("cip", "key");
            string = c6.a.getString("cip", null);
        }
        b = string;
    }
}
