package com.mbridge.msdk.setting;

import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.p0;
import com.safedk.android.internal.partials.MintegralNetworkBridge;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class g extends b {
    public String L0() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(com.smartdigimkt.o1.b.h, k());
            jSONObject.put(com.smartdigimkt.o1.b.m, m());
            jSONObject.put(com.smartdigimkt.o1.b.o, B0());
            jSONObject.put("plct", Z());
            jSONObject.put(com.smartdigimkt.o1.b.B, i());
            jSONObject.put(com.smartdigimkt.o1.b.C, I0());
            jSONObject.put(com.smartdigimkt.o1.b.G, J0());
            jSONObject.put("plctb", a0());
            jSONObject.put(com.smartdigimkt.o1.b.c0, o0());
            jSONObject.put(com.smartdigimkt.o1.b.j, P());
            jSONObject.put(com.smartdigimkt.o1.b.k, E());
            jSONObject.put(com.smartdigimkt.o1.b.i0, l0());
            jSONObject.put(com.smartdigimkt.o1.b.a0, W());
            jSONObject.put(com.smartdigimkt.o1.b.t0, e());
            jSONObject.put(com.smartdigimkt.o1.b.P2, h());
            jSONObject.put(com.smartdigimkt.o1.b.U2, U());
            jSONObject.put(com.smartdigimkt.o1.b.j3, N());
            jSONObject.put(com.smartdigimkt.o1.b.x3, E0());
            jSONObject.put(com.smartdigimkt.o1.b.u3, f());
            jSONObject.put("ct", t());
            jSONObject.put("isDefault", D());
            jSONObject.put(com.smartdigimkt.o1.b.j4, n0());
            jSONObject.put("vtag", v0());
            return jSONObject.toString();
        } catch (Throwable th) {
            if (!MBridgeConstans.DEBUG) {
                return null;
            }
            p0.b("Setting", "toJSON", th);
            return null;
        }
    }

    public static g C(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return b.b(MintegralNetworkBridge.jsonObjectInit(str));
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                p0.b("Setting", "parseSetting", e);
            }
            return null;
        }
    }
}
