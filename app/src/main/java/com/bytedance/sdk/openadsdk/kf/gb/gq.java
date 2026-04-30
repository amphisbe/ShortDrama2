package com.bytedance.sdk.openadsdk.kf.gb;

import android.os.Build;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.component.utils.fw;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.id;
import com.bytedance.sdk.openadsdk.kf.gb.gq;
import com.bytedance.sdk.openadsdk.utils.iwK;
import com.bytedance.sdk.openadsdk.utils.lw;
import com.facebook.internal.NativeProtocol;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class gq<T extends gq> implements ax {
    private String Czi;
    private String Db;
    private String Is;
    private String LQ;
    private String Rct;
    private String ax;
    private String gb;
    private String id;
    private String pFY;
    private final String gq = BuildConfig.VERSION_NAME;
    private long jK = System.currentTimeMillis() / 1000;
    private int cHk = 0;
    private int Ofk = 0;

    private T YM() {
        return this;
    }

    public static gq<gq> pFY() {
        return new gq<>();
    }

    public String Czi() {
        return TextUtils.isEmpty(BuildConfig.VERSION_NAME) ? "" : BuildConfig.VERSION_NAME;
    }

    public long Ofk() {
        return this.jK;
    }

    public String ax() {
        return this.gb;
    }

    public String cHk() {
        return this.ax;
    }

    @Override // com.bytedance.sdk.openadsdk.kf.gb.ax
    public JSONObject gb() {
        JSONObject jSONObjectJsonObjectInit;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("ad_sdk_version", Czi());
            jSONObject.put("app_version", iwK.Ofk());
            jSONObject.put("timestamp", Ofk());
            jSONObject.put("conn_type", fw.pFY(ZMn.gb()));
            jSONObject.put("appid", TextUtils.isEmpty(id.pFY().gq()) ? "" : id.pFY().gq());
            jSONObject.put("device_info", kf());
            if (!TextUtils.isEmpty(ax())) {
                jSONObject.put("type", ax());
            }
            jSONObject.put(NativeProtocol.BRIDGE_ARG_ERROR_CODE, Is());
            if (!TextUtils.isEmpty(Rct())) {
                jSONObject.put("error_msg", Rct());
            }
            if (!TextUtils.isEmpty(jK())) {
                jSONObject.put("rit", jK());
            }
            if (!TextUtils.isEmpty(cHk())) {
                jSONObject.put("creative_id", cHk());
            }
            if (id() > 0) {
                jSONObject.put("adtype", id());
            }
            if (!TextUtils.isEmpty(LQ())) {
                jSONObject.put("req_id", LQ());
            }
            if (!TextUtils.isEmpty(Db())) {
                jSONObject.put("extra", Db());
            }
            String strGq = gq();
            if (TextUtils.isEmpty(strGq)) {
                jSONObjectJsonObjectInit = new JSONObject();
            } else {
                try {
                    jSONObjectJsonObjectInit = PangleNetworkBridge.jsonObjectInit(strGq);
                } catch (Throwable unused) {
                    jSONObjectJsonObjectInit = null;
                }
            }
            if (jSONObjectJsonObjectInit != null) {
                jSONObjectJsonObjectInit.put("os_version_int", Build.VERSION.SDK_INT);
                jSONObjectJsonObjectInit.put("pangle_client_unique_id", "pangle-" + this.Db + "-" + System.currentTimeMillis());
                jSONObject.put("event_extra", jSONObjectJsonObjectInit.toString());
            } else if (!TextUtils.isEmpty(strGq)) {
                jSONObject.put("event_extra", strGq);
            }
            if (!TextUtils.isEmpty(pn())) {
                jSONObject.put("duration", pn());
            }
        } catch (Throwable th) {
            CJb.ax("LogStatsBase", th.getMessage());
        }
        return jSONObject;
    }

    public String gq() {
        return this.Is;
    }

    public String jK() {
        return this.pFY;
    }

    private JSONObject kf() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("os", 1);
            jSONObject.put("model", Build.MODEL);
            jSONObject.put("vendor", Build.MANUFACTURER);
            jSONObject.put("package_name", iwK.cHk());
            jSONObject.put("ua", iwK.gq());
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    public T Czi(String str) {
        this.LQ = str;
        return (T) YM();
    }

    public String Db() {
        return this.LQ;
    }

    public int Is() {
        return this.Ofk;
    }

    public String LQ() {
        return this.Czi;
    }

    public T Ofk(String str) {
        this.Rct = str;
        return (T) YM();
    }

    public String Rct() {
        return this.id;
    }

    public T ax(String str) {
        this.pFY = str;
        return (T) YM();
    }

    public T cHk(String str) {
        this.id = str;
        return (T) YM();
    }

    public T gq(String str) {
        this.ax = str;
        return (T) YM();
    }

    public int id() {
        return this.cHk;
    }

    public T jK(String str) {
        this.Czi = str;
        return (T) YM();
    }

    public T pFY(String str) {
        this.Is = str;
        return (T) YM();
    }

    public String pn() {
        return this.Rct;
    }

    private gq() {
        try {
            try {
                this.Db = lw.gb();
            } catch (Throwable unused) {
                this.Db = "";
            }
        } catch (Throwable unused2) {
            StringBuilder sb = new StringBuilder();
            sb.append(System.currentTimeMillis());
            this.Db = sb.toString();
        }
    }

    public T pFY(int i) {
        this.Ofk = i;
        return (T) YM();
    }

    public T gb(String str) {
        this.gb = str;
        return (T) YM();
    }

    public T gb(int i) {
        this.cHk = i;
        return (T) YM();
    }
}
