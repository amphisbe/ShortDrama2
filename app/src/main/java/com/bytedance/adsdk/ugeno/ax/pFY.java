package com.bytedance.adsdk.ugeno.ax;

import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.ax.gb;
import com.bytedance.adsdk.ugeno.jK;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class pFY {
    public static String gb(String str, JSONObject jSONObject) {
        gb gbVarAx;
        gb.InterfaceC0195gb interfaceC0195gbGb;
        if (!TextUtils.isEmpty(str) && jSONObject != null) {
            try {
                if (str.startsWith("${") && str.endsWith("}") && (gbVarAx = jK.gb().ax()) != null && (interfaceC0195gbGb = gbVarAx.gb(str.substring(2, str.length() - 1))) != null) {
                    return (String) interfaceC0195gbGb.gb(jSONObject);
                }
            } catch (Throwable unused) {
            }
        }
        return str;
    }
}
