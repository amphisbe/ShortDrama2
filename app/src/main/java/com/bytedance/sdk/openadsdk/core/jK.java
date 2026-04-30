package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import com.bytedance.sdk.openadsdk.core.cHk;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class jK extends cHk {
    private static volatile jK gb;

    @Override // com.bytedance.sdk.openadsdk.core.cHk
    public /* bridge */ /* synthetic */ cHk.ax gb() {
        return super.gb();
    }

    public static jK gb(Context context) {
        if (gb == null) {
            synchronized (jK.class) {
                try {
                    if (gb == null) {
                        gb = new jK(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return gb;
    }

    private jK(Context context) {
        super(context);
    }
}
