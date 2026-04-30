package com.bytedance.sdk.openadsdk.utils;

import android.os.SystemClock;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class jK {
    private static boolean ax;
    private static WeakReference<com.bytedance.sdk.openadsdk.core.model.bwT> gb;
    private static long pFY;

    public static void gb(com.bytedance.sdk.openadsdk.core.model.bwT bwt) {
        com.bytedance.sdk.openadsdk.core.model.cHk chkPqc = bwt.pqc();
        if (chkPqc == null || TextUtils.isEmpty(chkPqc.gb())) {
            return;
        }
        gb = new WeakReference<>(bwt);
    }

    private static void pFY(final long j) {
        com.bytedance.sdk.openadsdk.core.model.bwT bwt;
        WeakReference<com.bytedance.sdk.openadsdk.core.model.bwT> weakReference = gb;
        if (weakReference == null || j <= 0 || (bwt = weakReference.get()) == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.gq.ax.gb(System.currentTimeMillis(), bwt, bwt.gq(), "store_duration", new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.utils.jK.1
            @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
            public JSONObject gb() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("duration", j);
                } catch (JSONException unused) {
                }
                return jSONObject;
            }
        });
        gb = null;
        ax = false;
    }

    public static boolean ax() {
        WeakReference<com.bytedance.sdk.openadsdk.core.model.bwT> weakReference = gb;
        if (weakReference == null || weakReference.get() == null) {
            return false;
        }
        ax = true;
        return true;
    }

    public static void gb(long j) {
        pFY(j);
    }

    public static void gb() {
        if (gb == null || ax) {
            return;
        }
        if (pFY > 0) {
            pFY(SystemClock.elapsedRealtime() - pFY);
        }
        gb = null;
        pFY = 0L;
    }

    public static void pFY() {
        if (gb == null || ax) {
            return;
        }
        pFY = SystemClock.elapsedRealtime();
    }
}
