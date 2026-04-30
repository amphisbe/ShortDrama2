package com.bytedance.sdk.openadsdk.mediation.Ofk.pFY;

import android.util.Pair;
import com.bytedance.sdk.openadsdk.mediation.Rct.jK.jK;
import com.bytedance.sdk.openadsdk.mediation.jK.gb.gq;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class pFY {
    public static volatile gb gb;
    private static final AtomicBoolean pFY = new AtomicBoolean(false);

    public static void gb() {
        if (gb == null) {
            synchronized (pFY.class) {
                try {
                    if (gb == null) {
                        gb = new ax();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static void ax() {
        if (gb == null) {
            gb();
        }
        gb.gb();
    }

    public static void pFY() {
        if (pFY.compareAndSet(false, true)) {
            Pair<Integer, Integer> pairJK = jK.gb().jK();
            if (gb == null) {
                gb();
            }
            gb.gb(((Integer) pairJK.first).intValue(), ((Integer) pairJK.second).intValue());
        }
    }

    public static void gb(gq gqVar) {
        if (gb == null) {
            gb();
        }
        gb.gb(gqVar);
    }
}
