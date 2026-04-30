package com.bytedance.sdk.openadsdk.core;

import android.os.Build;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class lw {
    private static final AtomicInteger ax;
    private static final AtomicInteger gb;
    private static final AtomicInteger gq;
    private static final AtomicInteger pFY;

    public static void gb() {
        try {
            long jGb = com.bytedance.sdk.openadsdk.multipro.gq.gq.gb("encrypt_statistics_file", "upload_time_key", 0L);
            if (jGb <= 0 || System.currentTimeMillis() - jGb < 86400000) {
                if (jGb <= 0 || jGb > System.currentTimeMillis()) {
                    com.bytedance.sdk.openadsdk.multipro.gq.gq.gb("encrypt_statistics_file", "upload_time_key", Long.valueOf(System.currentTimeMillis()));
                    return;
                }
                return;
            }
            pFY();
            synchronized (lw.class) {
                gb.set(0);
                pFY.set(0);
                ax.set(0);
                gq.set(0);
                com.bytedance.sdk.openadsdk.multipro.gq.gq.gb("encrypt_statistics_file");
                com.bytedance.sdk.openadsdk.multipro.gq.gq.gb("encrypt_statistics_file", "upload_time_key", Long.valueOf(System.currentTimeMillis()));
            }
        } catch (Throwable unused) {
        }
    }

    private static void pFY() {
        final int i = gb.get();
        final int i2 = pFY.get();
        final int i3 = ax.get();
        final int i4 = gq.get();
        com.bytedance.sdk.openadsdk.kf.ax.gb("crypt_v4_statistics", false, new com.bytedance.sdk.openadsdk.kf.pFY() { // from class: com.bytedance.sdk.openadsdk.core.lw.1
            @Override // com.bytedance.sdk.openadsdk.kf.pFY
            @Nullable
            public com.bytedance.sdk.openadsdk.kf.gb.ax getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("encrypt_success_count", i);
                    jSONObject.put("encrypt_fail_count", i2);
                    jSONObject.put("decrypt_success_count", i3);
                    jSONObject.put("decrypt_fail_count", i4);
                } catch (Throwable unused) {
                }
                return com.bytedance.sdk.openadsdk.kf.gb.gq.pFY().gb("crypt_v4_statistics").pFY(jSONObject.toString());
            }
        });
    }

    static {
        AtomicInteger atomicInteger = new AtomicInteger();
        gb = atomicInteger;
        AtomicInteger atomicInteger2 = new AtomicInteger();
        pFY = atomicInteger2;
        AtomicInteger atomicInteger3 = new AtomicInteger();
        ax = atomicInteger3;
        AtomicInteger atomicInteger4 = new AtomicInteger();
        gq = atomicInteger4;
        atomicInteger.addAndGet(com.bytedance.sdk.openadsdk.multipro.gq.gq.gb("encrypt_statistics_file", "encrypt_success_count", 0));
        atomicInteger2.addAndGet(com.bytedance.sdk.openadsdk.multipro.gq.gq.gb("encrypt_statistics_file", "encrypt_fail_count", 0));
        atomicInteger3.addAndGet(com.bytedance.sdk.openadsdk.multipro.gq.gq.gb("encrypt_statistics_file", "decrypt_success_count", 0));
        atomicInteger4.addAndGet(com.bytedance.sdk.openadsdk.multipro.gq.gq.gb("encrypt_statistics_file", "decrypt_fail_count", 0));
    }

    public static synchronized void pFY(boolean z) {
        if (z) {
            com.bytedance.sdk.openadsdk.multipro.gq.gq.gb("encrypt_statistics_file", "encrypt_success_count", Integer.valueOf(gb.incrementAndGet()));
        } else {
            com.bytedance.sdk.openadsdk.multipro.gq.gq.gb("encrypt_statistics_file", "encrypt_fail_count", Integer.valueOf(pFY.incrementAndGet()));
        }
    }

    public static void gb(final int i, final PangleEncryptConstant.CryptDataScene cryptDataScene, final int i2) {
        com.bytedance.sdk.openadsdk.kf.ax.gb("crypt_v4_fail", false, new com.bytedance.sdk.openadsdk.kf.pFY() { // from class: com.bytedance.sdk.openadsdk.core.lw.2
            @Override // com.bytedance.sdk.openadsdk.kf.pFY
            @Nullable
            public com.bytedance.sdk.openadsdk.kf.gb.ax getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("crypt", i);
                    jSONObject.put("scene", cryptDataScene.value());
                    jSONObject.put("reason", i2);
                    if (i2 == 6) {
                        jSONObject.put("model", Build.MODEL);
                        jSONObject.put("vendor", Build.MANUFACTURER);
                    }
                } catch (Throwable unused) {
                }
                return com.bytedance.sdk.openadsdk.kf.gb.gq.pFY().gb("crypt_v4_fail").pFY(jSONObject.toString());
            }
        });
    }

    public static synchronized void gb(boolean z) {
        if (z) {
            com.bytedance.sdk.openadsdk.multipro.gq.gq.gb("encrypt_statistics_file", "decrypt_success_count", Integer.valueOf(ax.incrementAndGet()));
        } else {
            com.bytedance.sdk.openadsdk.multipro.gq.gq.gb("encrypt_statistics_file", "decrypt_fail_count", Integer.valueOf(ax.incrementAndGet()));
        }
    }

    public static void gb(JSONObject jSONObject) {
        pFY(jSONObject != null && jSONObject.optInt("cypher") == 4);
    }
}
