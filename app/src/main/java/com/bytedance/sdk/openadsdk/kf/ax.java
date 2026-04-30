package com.bytedance.sdk.openadsdk.kf;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.Ofk.Ofk;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.Rct;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.pn;
import com.bytedance.sdk.openadsdk.core.settings.Db;
import com.bytedance.sdk.openadsdk.kf.gb.gq;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMConst;
import com.bytedance.sdk.openadsdk.utils.UF;
import com.bytedance.sdk.openadsdk.utils.iwK;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.facebook.internal.AnalyticsEvents;
import com.facebook.internal.NativeProtocol;
import com.smartdigimkt.m6.a;
import java.io.File;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class ax {
    private static volatile ax gb;

    private boolean ax(gq gqVar) {
        return gqVar == null;
    }

    public static ax gb() {
        if (gb == null) {
            synchronized (ax.class) {
                try {
                    if (gb == null) {
                        gb = new ax();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return gb;
    }

    public static void pFY(final bwT bwt) {
        if (iwK.gb(bwt) == null || TextUtils.isEmpty(bwt.GUg())) {
            return;
        }
        gb("download_gecko_start", false, new pFY() { // from class: com.bytedance.sdk.openadsdk.kf.ax.18
            @Override // com.bytedance.sdk.openadsdk.kf.pFY
            @Nullable
            public com.bytedance.sdk.openadsdk.kf.gb.ax getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("url", bwt.zC());
                jSONObject.put("channel_name", bwt.GUg());
                return gq.pFY().gb("download_gecko_start").gb(bwt.qX()).pFY(jSONObject.toString());
            }
        });
    }

    public static void gq() {
        gb("disk_log", false, new pFY() { // from class: com.bytedance.sdk.openadsdk.kf.ax.11
            @Override // com.bytedance.sdk.openadsdk.kf.pFY
            public com.bytedance.sdk.openadsdk.kf.gb.ax getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                File file = new File(CacheDirFactory.getRootDir());
                long j = 0;
                if (file.exists() && file.isDirectory()) {
                    for (File file2 : file.listFiles()) {
                        long jGb = ax.gb(file2);
                        j += jGb;
                        jSONObject.put(file2.getName(), jGb);
                    }
                }
                if (j < 524288000) {
                    return null;
                }
                return gq.pFY().gb("disk_log").pFY(jSONObject.toString());
            }
        });
    }

    public void ax() {
        gb("blind_mode_status", true, new pFY() { // from class: com.bytedance.sdk.openadsdk.kf.ax.9
            @Override // com.bytedance.sdk.openadsdk.kf.pFY
            public com.bytedance.sdk.openadsdk.kf.gb.ax getLogStats() throws Exception {
                return gq.pFY().gb("blind_mode_status");
            }
        });
    }

    private ax() {
    }

    public void pFY(final gq gqVar) {
        if (ax(gqVar)) {
            return;
        }
        gqVar.gb("show_backup_endcard");
        ZMn.jK().gb(new pFY() { // from class: com.bytedance.sdk.openadsdk.kf.ax.21
            @Override // com.bytedance.sdk.openadsdk.kf.pFY
            public com.bytedance.sdk.openadsdk.kf.gb.ax getLogStats() throws Exception {
                return gqVar;
            }
        });
    }

    public static void gb(final bwT bwt) {
        if (bwt == null) {
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        gb("bidding_receive", false, new pFY() { // from class: com.bytedance.sdk.openadsdk.kf.ax.1
            @Override // com.bytedance.sdk.openadsdk.kf.pFY
            @Nullable
            public com.bytedance.sdk.openadsdk.kf.gb.ax getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("reveice_ts", jCurrentTimeMillis);
                if (bwt.qX() == 3) {
                    jSONObject.put("is_icon_only", bwt.lw() ? 1 : 0);
                }
                return gq.pFY().gb("bidding_receive").pFY(jSONObject.toString());
            }
        });
    }

    public void pFY(final String str) {
        gb("close_playable_test_tool", false, new pFY() { // from class: com.bytedance.sdk.openadsdk.kf.ax.3
            @Override // com.bytedance.sdk.openadsdk.kf.pFY
            public com.bytedance.sdk.openadsdk.kf.gb.ax getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("playable_url", str);
                } catch (Throwable unused) {
                }
                return gq.pFY().gb("close_playable_test_tool").pFY(jSONObject.toString());
            }
        });
    }

    public static void pFY() {
        UF.ax(new Ofk("showFailLog") { // from class: com.bytedance.sdk.openadsdk.kf.ax.6
            @Override // java.lang.Runnable
            public void run() {
                try {
                    ax.gb().gb("show_fail_log", new JSONObject());
                } catch (Throwable th) {
                    CJb.ax("StatsLogManager", th.getMessage());
                }
            }
        });
    }

    public static void gb(bwT bwt, final long j) {
        if (bwt == null) {
            return;
        }
        gb("bidding_load", false, new pFY() { // from class: com.bytedance.sdk.openadsdk.kf.ax.12
            @Override // com.bytedance.sdk.openadsdk.kf.pFY
            @Nullable
            public com.bytedance.sdk.openadsdk.kf.gb.ax getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("duration", j);
                return gq.pFY().gb("bidding_load").pFY(jSONObject.toString());
            }
        });
    }

    public static void pFY(String str, String str2) {
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                final gq gqVarPFY = gq.pFY().gb(str).pFY(str2);
                ZMn.jK().gb(new pFY() { // from class: com.bytedance.sdk.openadsdk.kf.ax.13
                    @Override // com.bytedance.sdk.openadsdk.kf.pFY
                    public com.bytedance.sdk.openadsdk.kf.gb.ax getLogStats() throws Exception {
                        return gqVarPFY;
                    }
                }, false);
            }
        } catch (Throwable th) {
            CJb.ax("StatsLogManager", th.getMessage());
        }
    }

    public static void gb(final String str, final com.bytedance.sdk.openadsdk.gq.jK.pFY.gb gbVar) {
        if (gbVar == null) {
            return;
        }
        gb(str, false, new pFY() { // from class: com.bytedance.sdk.openadsdk.kf.ax.17
            @Override // com.bytedance.sdk.openadsdk.kf.pFY
            @Nullable
            public com.bytedance.sdk.openadsdk.kf.gb.ax getLogStats() throws Exception {
                JSONObject jSONObjectAx = gbVar.ax();
                if (jSONObjectAx == null) {
                    jSONObjectAx = new JSONObject();
                }
                com.bytedance.sdk.openadsdk.gq.jK.pFY.ax axVarGq = gbVar.gq();
                if (axVarGq != null) {
                    axVarGq.gb(jSONObjectAx);
                }
                return gq.pFY().gb(str).gb(gbVar.gb().qX()).pFY(jSONObjectAx.toString());
            }
        });
    }

    public static void gb(final bwT bwt, final JSONObject jSONObject) {
        if (iwK.gb(bwt) == null || TextUtils.isEmpty(bwt.GUg())) {
            return;
        }
        gb("download_gecko_end", false, new pFY() { // from class: com.bytedance.sdk.openadsdk.kf.ax.19
            @Override // com.bytedance.sdk.openadsdk.kf.pFY
            @Nullable
            public com.bytedance.sdk.openadsdk.kf.gb.ax getLogStats() throws Exception {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("url", bwt.zC());
                jSONObject2.put("channel_name", bwt.GUg());
                jSONObject2.put("data", jSONObject);
                return gq.pFY().gb("download_gecko_end").gb(bwt.qX()).pFY(jSONObject2.toString());
            }
        });
    }

    public void gb(final gq gqVar) {
        if (ax(gqVar)) {
            return;
        }
        gqVar.gb("express_ad_render");
        ZMn.jK().gb(new pFY() { // from class: com.bytedance.sdk.openadsdk.kf.ax.20
            @Override // com.bytedance.sdk.openadsdk.kf.pFY
            public com.bytedance.sdk.openadsdk.kf.gb.ax getLogStats() throws Exception {
                return gqVar;
            }
        });
    }

    public void gb(final String str) {
        gb("click_playable_test_tool", false, new pFY() { // from class: com.bytedance.sdk.openadsdk.kf.ax.2
            @Override // com.bytedance.sdk.openadsdk.kf.pFY
            public com.bytedance.sdk.openadsdk.kf.gb.ax getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("playable_url", str);
                } catch (Throwable unused) {
                }
                return gq.pFY().gb("click_playable_test_tool").pFY(jSONObject.toString());
            }
        });
    }

    public void gb(final String str, final int i, final String str2) {
        gb("use_playable_test_tool_error", false, new pFY() { // from class: com.bytedance.sdk.openadsdk.kf.ax.4
            @Override // com.bytedance.sdk.openadsdk.kf.pFY
            public com.bytedance.sdk.openadsdk.kf.gb.ax getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("playable_url", str);
                    jSONObject.put(NativeProtocol.BRIDGE_ARG_ERROR_CODE, i);
                    jSONObject.put(AnalyticsEvents.PARAMETER_SHARE_ERROR_MESSAGE, str2);
                } catch (Throwable unused) {
                }
                return gq.pFY().gb("use_playable_test_tool_error").pFY(jSONObject.toString());
            }
        });
    }

    public void gb(final long j, final long j2) {
        final long j3 = j2 - j;
        gb("general_label", false, new pFY() { // from class: com.bytedance.sdk.openadsdk.kf.ax.5
            @Override // com.bytedance.sdk.openadsdk.kf.pFY
            public com.bytedance.sdk.openadsdk.kf.gb.ax getLogStats() throws Exception {
                int i = !pn.pFY.get() ? 1 : 0;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("starttime", j);
                    jSONObject.put("endtime", j2);
                    jSONObject.put("start_type", i);
                } catch (Throwable unused) {
                }
                return gq.pFY().gb("general_label").Ofk(String.valueOf(j3)).pFY(jSONObject.toString());
            }
        });
    }

    public void gb(final String str, final JSONObject jSONObject) {
        if (str == null || jSONObject == null) {
            return;
        }
        gb(str, false, new pFY() { // from class: com.bytedance.sdk.openadsdk.kf.ax.7
            @Override // com.bytedance.sdk.openadsdk.kf.pFY
            public com.bytedance.sdk.openadsdk.kf.gb.ax getLogStats() throws Exception {
                return gq.pFY().gb(str).pFY(jSONObject.toString());
            }
        });
    }

    public void gb(final String str, final String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        gb(str, false, new pFY() { // from class: com.bytedance.sdk.openadsdk.kf.ax.8
            @Override // com.bytedance.sdk.openadsdk.kf.pFY
            public com.bytedance.sdk.openadsdk.kf.gb.ax getLogStats() throws Exception {
                return gq.pFY().gb(str).pFY(str2);
            }
        });
    }

    public void gb(final JSONObject jSONObject) {
        if (jSONObject == null) {
            CJb.gb("adRevenuePangle", "You must pass adRevenue json to pangle");
            return;
        }
        Object objOpt = jSONObject.opt("device_ad_mediation_platform");
        if (!(objOpt instanceof String) || TextUtils.isEmpty((String) objOpt)) {
            CJb.gb("adRevenuePangle", "You must pass device_ad_mediation_platform to pangle");
        } else {
            CJb.gb("adRevenuePangle", PAGMConst.ADN_NAME_PANGLE, "You successfully passed the parameters to pangle. The parameters are:", jSONObject);
            gb("ad_revenue", true, new pFY() { // from class: com.bytedance.sdk.openadsdk.kf.ax.10
                @Override // com.bytedance.sdk.openadsdk.kf.pFY
                public com.bytedance.sdk.openadsdk.kf.gb.ax getLogStats() throws Exception {
                    try {
                        jSONObject.put("event", 272);
                        jSONObject.put("uuid", Rct.ax(ZMn.gb()));
                        String strGb = "";
                        try {
                            if (Rct.gb(ZMn.gb()) != null) {
                                strGb = Rct.gb(ZMn.gb());
                            }
                        } catch (Throwable th) {
                            th.getMessage();
                        }
                        jSONObject.put("device_id", strGb);
                        jSONObject.put("platform", "android");
                        jSONObject.put("partner", "PangleSDK");
                    } catch (Throwable th2) {
                        th2.getMessage();
                    }
                    return gq.pFY().gb("ad_revenue").pFY(jSONObject.toString());
                }
            });
        }
    }

    public static long gb(File file) {
        if (file.isFile()) {
            return file.length();
        }
        long jGb = 0;
        for (File file2 : file.listFiles()) {
            jGb += gb(file2);
        }
        return jGb;
    }

    public static void gb(String str, boolean z, pFY pfy) {
        gb(str, z, 100, pfy);
    }

    public static void gb(String str, boolean z, int i, pFY pfy) {
        int iGb = Db.Bt().gb(str, i);
        if (TextUtils.isEmpty(str) || iGb == 0 || pfy == null) {
            return;
        }
        boolean z2 = iGb == 100;
        if (!z2) {
            z2 = ((int) ((Math.random() * 100.0d) + 1.0d)) <= iGb;
        }
        if (z2) {
            ZMn.jK().gb(pfy, z);
        }
    }

    public static void gb(long j, long j2, final String str, final int i) {
        if (j == 0) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        final long j3 = jElapsedRealtime - j;
        final long j4 = jElapsedRealtime - j2;
        final long j5 = j2 - j;
        gb("ad_show_cost_time", false, new pFY() { // from class: com.bytedance.sdk.openadsdk.kf.ax.14
            @Override // com.bytedance.sdk.openadsdk.kf.pFY
            public com.bytedance.sdk.openadsdk.kf.gb.ax getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("duration", j3);
                jSONObject.put("renderDuration", j4);
                jSONObject.put("showToRenderDuration", j5);
                jSONObject.put(ViewHierarchyConstants.TAG_KEY, str);
                jSONObject.put("renderType", i);
                return gq.pFY().gb("ad_show_cost_time").pFY(jSONObject.toString());
            }
        });
    }

    public static void gb(int i, String str) {
        gb(i, str, 0, (String) null);
    }

    public static void gb(final int i, final String str, final int i2, final String str2) {
        gb("ipv6_req", false, (pFY) new pFY<com.bytedance.sdk.openadsdk.kf.gb.ax>() { // from class: com.bytedance.sdk.openadsdk.kf.ax.15
            @Override // com.bytedance.sdk.openadsdk.kf.pFY
            @Nullable
            public com.bytedance.sdk.openadsdk.kf.gb.ax getLogStats() throws Exception {
                String str3;
                JSONObject jSONObject = new JSONObject();
                int i3 = i;
                if (i3 == 1) {
                    str3 = "success";
                } else if (i3 == -1) {
                    jSONObject.put(NativeProtocol.BRIDGE_ARG_ERROR_CODE, i2);
                    jSONObject.put("error_msg", str2);
                    str3 = a.r.o;
                } else {
                    str3 = "start";
                }
                if (!TextUtils.isEmpty(str)) {
                    jSONObject.put("url", str);
                }
                jSONObject.put("status", str3);
                return gq.pFY().gb("ipv6_req").pFY(jSONObject.toString());
            }
        });
    }

    public static void gb(final String str, final boolean z) {
        gb("img_error_param", false, new pFY() { // from class: com.bytedance.sdk.openadsdk.kf.ax.16
            @Override // com.bytedance.sdk.openadsdk.kf.pFY
            @Nullable
            public com.bytedance.sdk.openadsdk.kf.gb.ax getLogStats() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("is_new", z ? 1 : 0);
                    jSONObject.put("msg", str);
                } catch (Throwable unused) {
                }
                return gq.pFY().gb("img_error_param").pFY(jSONObject.toString());
            }
        });
    }
}
