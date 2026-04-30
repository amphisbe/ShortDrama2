package com.bytedance.sdk.openadsdk.core.settings;

import android.text.TextUtils;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import com.smartdigimkt.m6.a;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class Czi {
    public static final Czi gb = new Czi(null);
    public static String pFY = "";
    public String ax;
    public boolean cHk;
    public boolean gq;
    public boolean jK;

    public Czi(String str) {
        this.ax = "https://lf-static.tiktokpangle-cdn-us.com/obj/ad-pattern-tx/3p_monitor.9db44671.js";
        this.gq = true;
        this.jK = true;
        this.cHk = true;
        try {
            JSONObject jSONObjectOptJSONObject = PangleNetworkBridge.jsonObjectInit(str).optJSONObject("performance_js");
            String strOptString = jSONObjectOptJSONObject.optString("url", "https://lf-static.tiktokpangle-cdn-us.com/obj/ad-pattern-tx/3p_monitor.9db44671.js");
            if (!TextUtils.isEmpty(strOptString)) {
                this.ax = strOptString;
            }
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("execute_time");
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                arrayList.add(jSONArrayOptJSONArray.optString(i));
            }
            this.gq = arrayList.contains("load_finish");
            this.cHk = arrayList.contains("load_fail");
            this.jK = arrayList.contains(a.r.v);
        } catch (Exception unused) {
        }
    }
}
