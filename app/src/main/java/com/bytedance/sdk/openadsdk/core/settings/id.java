package com.bytedance.sdk.openadsdk.core.settings;

import com.bytedance.sdk.component.utils.CJb;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class id {
    private static final AtomicInteger gb = new AtomicInteger(1);

    public static boolean gb() {
        return gb.get() == 1;
    }

    public static void gb(int i) {
        boolean z = true;
        if (i == 1 || i == 2) {
            try {
                AtomicInteger atomicInteger = gb;
                if (atomicInteger.get() != i) {
                    try {
                        atomicInteger.set(i);
                    } catch (Throwable th) {
                        th = th;
                        CJb.ax("SdkSwitch", th.getMessage());
                    }
                } else {
                    z = false;
                }
            } catch (Throwable th2) {
                th = th2;
                z = false;
            }
            if (z) {
                gb();
                if (gb()) {
                    com.bytedance.sdk.openadsdk.gq.gb.gq.pFY();
                } else {
                    com.bytedance.sdk.openadsdk.gq.gb.gq.ax();
                }
            }
        }
    }
}
