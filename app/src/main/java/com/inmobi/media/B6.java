package com.inmobi.media;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class B6 {
    public static C6 a(Context context, String fileKey) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fileKey, "fileKey");
        Intrinsics.checkNotNullParameter(fileKey, "fileKey");
        String str = "com.im.keyValueStore." + fileKey;
        C6 c6 = (C6) C6.b.get(str);
        if (c6 == null) {
            c6 = new C6(context, str);
            C6 c62 = (C6) C6.b.putIfAbsent(str, c6);
            if (c62 != null) {
                return c62;
            }
        }
        return c6;
    }
}
