package com.bytedance.sdk.openadsdk.gq.gb;

import android.content.Context;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.bytedance.sdk.openadsdk.utils.OR;
import com.bytedance.sdk.openadsdk.utils.Wm;
import com.bytedance.sdk.openadsdk.utils.iwK;
import com.bytedance.sdk.openadsdk.utils.rpe;
import com.smartdigimkt.b0.a;
import com.smartdigimkt.x.g;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class ax {
    private final Context ax;
    private long gb;
    private final boolean gq;
    private final String jK;
    private int pFY;

    public static class gb {
        private static final ax gb = new ax();
    }

    private boolean ax() {
        try {
            if (!new File("/system/bin/su").exists()) {
                if (!new File("/system/xbin/su").exists()) {
                    return false;
                }
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static ax gb() {
        return gb.gb;
    }

    public List<com.bytedance.sdk.openadsdk.gq.gb> pFY(List<com.bytedance.sdk.openadsdk.gq.gb> list) {
        ArrayList arrayList = new ArrayList();
        for (com.bytedance.sdk.openadsdk.gq.gb gbVar : list) {
            try {
                JSONObject jSONObjectAx = gbVar.ax();
                jSONObjectAx.putOpt("_ad_staging_flag", 1);
                arrayList.add(new com.bytedance.sdk.openadsdk.gq.gb(gbVar.gb, jSONObjectAx));
            } catch (Exception e) {
                CJb.ax("AdLogParamsGenerate", e.getMessage());
            }
        }
        return arrayList;
    }

    private ax() {
        this.gq = ax();
        this.ax = ZMn.gb().getApplicationContext();
        this.jK = jK();
    }

    private String cHk() {
        StringBuilder sb = new StringBuilder();
        try {
            if (rpe.jK()) {
                sb.append("MIUI-");
            } else if (rpe.pFY()) {
                sb.append("FLYME-");
            } else {
                String strPn = rpe.pn();
                if (rpe.gb(strPn)) {
                    sb.append("EMUI-");
                }
                if (!TextUtils.isEmpty(strPn)) {
                    sb.append(strPn);
                    sb.append("-");
                }
            }
            sb.append(Build.VERSION.INCREMENTAL);
        } catch (Throwable unused) {
        }
        return sb.toString();
    }

    private String jK() {
        return DeviceUtils.ax(this.ax) ? "tv" : DeviceUtils.pFY(this.ax) ? "android_pad" : "android";
    }

    public String gb(List<com.bytedance.sdk.openadsdk.gq.gb> list) {
        return iwK.jK((list.size() <= 0 || list.get(0) == null || list.get(0).ax() == null) ? "" : list.get(0).ax().optString("app_log_url"));
    }

    private int gq() {
        int rawOffset = TimeZone.getDefault().getRawOffset() / 3600000;
        if (rawOffset < -12) {
            rawOffset = -12;
        }
        if (rawOffset > 12) {
            return 12;
        }
        return rawOffset;
    }

    private void gb(com.bytedance.sdk.openadsdk.gq.gb gbVar, boolean z) {
        if (gbVar == null) {
            return;
        }
        try {
            String strOptString = z ? gbVar.ax().optJSONObject("params").optString("log_extra", "") : gbVar.ax().optString("log_extra", "");
            long jGb = bwT.gb(strOptString);
            int iGq = bwT.gq(strOptString);
            if (jGb == 0) {
                jGb = this.gb;
            }
            this.gb = jGb;
            if (iGq == 0) {
                iGq = this.pFY;
            }
            this.pFY = iGq;
        } catch (Exception e) {
            CJb.ax("AdLogParamsGenerate", "getInfoFromLogExtra exception", e.getMessage());
        }
    }

    public JSONObject pFY() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("ua", iwK.gq());
            jSONObject.put("ad_sdk_version", BuildConfig.VERSION_NAME);
            jSONObject.put("app_version", iwK.Ofk());
            jSONObject.put("sim_op", gb(this.ax));
            jSONObject.put("root", this.gq ? 1 : 0);
            jSONObject.put("timezone", gq());
            jSONObject.put("access", Wm.gb(this.ax));
            jSONObject.put("os", "Android");
            jSONObject.put(a.h1, Build.VERSION.RELEASE);
            jSONObject.put("os_api", Build.VERSION.SDK_INT);
            jSONObject.put("device_type", this.jK);
            jSONObject.put("device_model", Build.MODEL);
            jSONObject.put("device_brand", Build.BRAND);
            jSONObject.put("device_manufacturer", Build.MANUFACTURER);
            jSONObject.put("language", Locale.getDefault().getLanguage());
            jSONObject.put("resolution", Lb.jK(this.ax) + "x" + Lb.ax(this.ax));
            jSONObject.put("display_density", gb(Lb.LQ(this.ax)));
            jSONObject.put("density_dpi", Lb.LQ(this.ax));
            jSONObject.put("aid", "1371");
            jSONObject.put("device_id", com.bytedance.sdk.openadsdk.core.Rct.gb(this.ax));
            jSONObject.put("rom", cHk());
            jSONObject.put("cpu_abi", Build.CPU_ABI);
            jSONObject.put("ut", this.pFY);
            jSONObject.put("uid", this.gb);
            jSONObject.put("google_aid", com.bytedance.sdk.openadsdk.BPf.gb.pFY.gb.gb().pFY());
            jSONObject.put("locale_language", DeviceUtils.gq());
            jSONObject.put("screen_bright", Math.ceil(DeviceUtils.jK() * 10.0f) / 10.0d);
            jSONObject.put("is_screen_off", !DeviceUtils.pFY() ? 1 : 0);
            com.bytedance.sdk.openadsdk.core.settings.cHk chkGq = ZMn.gq();
            jSONObject.put("force_language", com.bytedance.sdk.component.utils.bwT.gb(this.ax, "tt_choose_language"));
            if (chkGq.lK("mnc")) {
                jSONObject.put("mnc", OR.ax());
            }
            if (chkGq.lK("mcc")) {
                jSONObject.put("mcc", OR.pFY());
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public JSONObject gb(List<com.bytedance.sdk.openadsdk.gq.gb> list, long j, JSONObject jSONObject, boolean z) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            gb(list.get(0), z);
            jSONObject2.put(g.B, jSONObject);
            JSONArray jSONArray = new JSONArray();
            Iterator<com.bytedance.sdk.openadsdk.gq.gb> it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().gb(z));
            }
            if (z) {
                jSONObject2.put("event_v3", jSONArray);
                jSONObject2.put("magic_tag", "ss_app_log");
            } else {
                jSONObject2.put("event", jSONArray);
            }
            jSONObject2.put("_gen_time", j);
            jSONObject2.put("local_time", j / 1000);
        } catch (JSONException unused) {
        }
        return jSONObject2;
    }

    public List<com.bytedance.sdk.openadsdk.gq.gb> gb(List<com.bytedance.sdk.openadsdk.gq.gb> list, boolean z) {
        ArrayList arrayList = new ArrayList();
        for (com.bytedance.sdk.openadsdk.gq.gb gbVar : list) {
            try {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObjectAx = gbVar.ax();
                jSONObject.putOpt("event", jSONObjectAx.optString("label"));
                long jOptLong = jSONObjectAx.optLong("event_ts", System.currentTimeMillis());
                jSONObject.putOpt("local_time_ms", Long.valueOf(jOptLong));
                jSONObject.putOpt("datetime", com.bytedance.sdk.openadsdk.gq.cHk.ax.format(new Date(jOptLong)));
                JSONObject jSONObject2 = new JSONObject();
                Iterator<String> itKeys = jSONObjectAx.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (!TextUtils.equals(next, "label")) {
                        jSONObject2.putOpt(next, jSONObjectAx.opt(next));
                    }
                }
                if (z) {
                    jSONObject2.putOpt("_ad_staging_flag", 3);
                }
                jSONObject.putOpt("params", jSONObject2);
                arrayList.add(new com.bytedance.sdk.openadsdk.gq.cHk(gbVar.gb, jSONObject));
            } catch (Exception e) {
                CJb.ax("AdLogParamsGenerate", e.getMessage());
            }
        }
        return arrayList;
    }

    private String gb(Context context) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager == null) {
                return "";
            }
            return telephonyManager.getSimOperator();
        } catch (Throwable unused) {
            return "";
        }
    }

    private String gb(int i) {
        if (i == 120) {
            return "ldpi";
        }
        if (i == 160) {
            return "mdpi";
        }
        if (i == 240) {
            return "hdpi";
        }
        if (i == 320) {
            return "xhdpi";
        }
        if (i == 480) {
            return "xxhdpi";
        }
        if (i != 640) {
            return "mdpi";
        }
        return "xxxhdpi";
    }
}
