package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class D4 {
    public static final P9 a(C2504yc c2504yc) {
        Intrinsics.checkNotNullParameter(c2504yc, "<this>");
        P9 p9 = new P9();
        byte[] value = c2504yc.c;
        if (value != null) {
            Intrinsics.checkNotNullParameter(value, "value");
            if (value.length == 0) {
                p9.b = new byte[0];
            } else {
                byte[] bArr = new byte[value.length];
                p9.b = bArr;
                System.arraycopy(value, 0, bArr, 0, value.length);
            }
        }
        p9.f = c2504yc.b;
        p9.e = c2504yc.e;
        p9.d = c2504yc.a;
        Integer num = c2504yc.d;
        p9.c = Integer.valueOf(num != null ? num.intValue() : 0);
        return p9;
    }

    public static final boolean a(String str) {
        if (str == null || StringsKt.trim((CharSequence) str).toString().length() == 0) {
            return true;
        }
        return (StringsKt.startsWith$default(str, com.safedk.android.analytics.brandsafety.creatives.discoveries.d.v, false, 2, (Object) null) || StringsKt.startsWith$default(str, com.safedk.android.analytics.brandsafety.creatives.discoveries.d.u, false, 2, (Object) null)) ? false : true;
    }

    public static final void a(Thread thread, String name) {
        Intrinsics.checkNotNullParameter(thread, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        try {
            thread.start();
        } catch (InternalError e) {
            e.toString();
        }
    }
}
