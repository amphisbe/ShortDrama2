package com.bytedance.sdk.openadsdk.gq.gb;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class gb {
    public static final pFY gb = new pFY(0);
    public static final pFY pFY = new pFY(1);
    public static final pFY ax = new pFY(2);
    public static final pFY gq = new pFY(0);
    public static final pFY jK = new pFY(1);
    public static final pFY cHk = new pFY(2);

    public static void gb(pFY pfy, boolean z, int i, long j) {
        try {
            pfy.Czi.getAndSet(true);
            if (z) {
                pfy.gb.incrementAndGet();
                pfy.ax.addAndGet(j);
                return;
            }
            pfy.pFY.incrementAndGet();
            Integer num = pfy.cHk.get(Integer.valueOf(i));
            if (num != null) {
                pfy.cHk.put(Integer.valueOf(i), Integer.valueOf(num.intValue() + 1));
            } else {
                pfy.cHk.put(Integer.valueOf(i), 1);
            }
        } catch (Throwable unused) {
        }
    }

    public static void pFY() {
        try {
            com.bytedance.sdk.openadsdk.kf.ax.pFY("net_upload_monitor", com.bytedance.sdk.openadsdk.multipro.gq.gb.pFY("tt_sdk_event_net_ad", "tt_sdk_event_net_ad", ""));
            com.bytedance.sdk.openadsdk.multipro.gq.gb.gb("tt_sdk_event_net_ad");
            com.bytedance.sdk.openadsdk.kf.ax.pFY("net_upload_monitor", com.bytedance.sdk.openadsdk.multipro.gq.gb.pFY("tt_sdk_event_net_state", "tt_sdk_event_net_state", ""));
            com.bytedance.sdk.openadsdk.multipro.gq.gb.gb("tt_sdk_event_net_state");
            com.bytedance.sdk.openadsdk.kf.ax.pFY("net_upload_monitor", com.bytedance.sdk.openadsdk.multipro.gq.gb.pFY("tt_sdk_event_net_trail", "tt_sdk_event_net_trail", ""));
            com.bytedance.sdk.openadsdk.multipro.gq.gb.gb("tt_sdk_event_net_trail");
            com.bytedance.sdk.openadsdk.kf.ax.pFY("db_upload_monitor", com.bytedance.sdk.openadsdk.multipro.gq.gb.pFY("tt_sdk_event_db_ad", "tt_sdk_event_db_ad", ""));
            com.bytedance.sdk.openadsdk.multipro.gq.gb.gb("tt_sdk_event_db_ad");
            com.bytedance.sdk.openadsdk.kf.ax.pFY("db_upload_monitor", com.bytedance.sdk.openadsdk.multipro.gq.gb.pFY("tt_sdk_event_db_state", "tt_sdk_event_db_state", ""));
            com.bytedance.sdk.openadsdk.multipro.gq.gb.gb("tt_sdk_event_db_state");
            com.bytedance.sdk.openadsdk.kf.ax.pFY("db_upload_monitor", com.bytedance.sdk.openadsdk.multipro.gq.gb.pFY("tt_sdk_event_db_trail", "tt_sdk_event_db_trail", ""));
            com.bytedance.sdk.openadsdk.multipro.gq.gb.gb("tt_sdk_event_db_trail");
        } catch (Throwable unused) {
        }
    }

    public static void gb(pFY pfy, boolean z) {
        try {
            pfy.Czi.getAndSet(true);
            if (z) {
                pfy.gb.incrementAndGet();
            } else {
                pfy.pFY.incrementAndGet();
            }
        } catch (Throwable unused) {
        }
    }

    public static void gb(pFY pfy) {
        try {
            pfy.Czi.getAndSet(true);
            pfy.jK.incrementAndGet();
        } catch (Throwable unused) {
        }
    }

    public static void gb() {
        try {
            pFY pfy = gb;
            if (pfy.Czi.get()) {
                com.bytedance.sdk.openadsdk.multipro.gq.gb.gb("tt_sdk_event_net_ad", "tt_sdk_event_net_ad", pfy.gb().toString());
            }
            pFY pfy2 = pFY;
            if (pfy2.Czi.get()) {
                com.bytedance.sdk.openadsdk.multipro.gq.gb.gb("tt_sdk_event_net_state", "tt_sdk_event_net_state", pfy2.gb().toString());
            }
            pFY pfy3 = ax;
            if (pfy3.Czi.get()) {
                com.bytedance.sdk.openadsdk.multipro.gq.gb.gb("tt_sdk_event_net_trail", "tt_sdk_event_net_trail", pfy3.gb().toString());
            }
            pFY pfy4 = gq;
            if (pfy4.Czi.get()) {
                com.bytedance.sdk.openadsdk.multipro.gq.gb.gb("tt_sdk_event_db_ad", "tt_sdk_event_db_ad", pfy4.pFY().toString());
            }
            pFY pfy5 = jK;
            if (pfy5.Czi.get()) {
                com.bytedance.sdk.openadsdk.multipro.gq.gb.gb("tt_sdk_event_db_state", "tt_sdk_event_db_state", pfy5.pFY().toString());
            }
            pFY pfy6 = cHk;
            if (pfy6.Czi.get()) {
                com.bytedance.sdk.openadsdk.multipro.gq.gb.gb("tt_sdk_event_db_trail", "tt_sdk_event_db_trail", pfy6.pFY().toString());
            }
        } catch (Throwable unused) {
        }
    }
}
