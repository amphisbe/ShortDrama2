package com.smartdigimkt.q1;

import android.content.Context;
import android.text.TextUtils;
import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.smartdigimkt.n8.c;
import com.smartdigimkt.v0.n;
import com.smartdigimkt.v0.v;
import com.smartdigimkt.v6.d;
import com.tapjoy.TJAdUnitConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class a {
    public String d;
    public String e;
    public String g;
    public String h;
    public String i;
    public String j;
    public String k;
    public String l;
    public String m;
    public String n;
    public String o;
    public String p;
    public String q;
    public String r;
    public String c = "android";
    public String a = n.l();
    public String b = n.j();
    public String f = c.y();

    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(DeviceRequestsHelper.DEVICE_INFO_DEVICE, this.a);
            jSONObject.put("system_version", this.b);
            jSONObject.put("network_type", this.h);
            jSONObject.put("network_type_str", this.i);
            jSONObject.put("device_ua", this.j);
            d dVarN = c.N();
            if (dVarN != null) {
                jSONObject.put("has_wx", dVarN.d());
                jSONObject.put("integrated_wx", dVarN.c());
                jSONObject.put("opensdk_ver", dVarN.a() + "");
                jSONObject.put("wx_api_ver", dVarN.b() + "");
            }
            jSONObject.put("mnc", c.q(com.smartdigimkt.m6.b.p().k()));
            jSONObject.put("mcc", c.p(com.smartdigimkt.m6.b.p().k()));
            jSONObject.put("plantform", this.c);
            jSONObject.put(com.smartdigimkt.n8.b.a("ZGV2aWNlX2ltZWk="), this.d);
            jSONObject.put("android_id", this.e);
            jSONObject.put("google_ad_id", this.f);
            jSONObject.put("oaid", this.g);
            jSONObject.put("az_aid_info", this.r);
            jSONObject.put("appkey", this.k);
            jSONObject.put(com.smartdigimkt.f3.b.u, this.l);
            jSONObject.put("screen_width", this.m);
            jSONObject.put("screen_height", this.n);
            jSONObject.put("orientation", this.o);
            jSONObject.put("scale", this.p);
            if (n.q() != 0) {
                jSONObject.put("tun", n.q());
            }
            jSONObject.put("f", this.q);
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return jSONObject;
        }
    }

    public a(Context context) {
        String strFillCDataParam;
        this.e = c.a(context);
        int iH = n.h(context);
        this.h = String.valueOf(iH);
        this.i = n.a(context, iH);
        this.j = c.w();
        this.k = com.smartdigimkt.u.a.f().b();
        this.l = com.smartdigimkt.u.a.f().a();
        this.m = String.valueOf(v.g(context));
        this.n = String.valueOf(v.f(context));
        this.p = String.valueOf(v.d(context));
        if (context.getResources().getConfiguration().orientation == 2) {
            this.o = TJAdUnitConstants.String.LANDSCAPE;
        } else {
            this.o = TJAdUnitConstants.String.PORTRAIT;
        }
        com.smartdigimkt.s6.c cVarB = com.smartdigimkt.m6.b.p().b();
        if (cVarB == null) {
            strFillCDataParam = "";
        } else {
            strFillCDataParam = cVarB.fillCDataParam("at_device1|||at_device2|||at_device3");
        }
        if (TextUtils.isEmpty(strFillCDataParam)) {
            this.d = "";
            this.g = "";
        } else {
            String[] strArrSplit = strFillCDataParam.split("\\|\\|\\|");
            try {
                this.d = strArrSplit[0];
            } catch (Throwable unused) {
            }
            try {
                this.g = strArrSplit[2];
            } catch (Throwable unused2) {
            }
        }
        this.q = n.o();
        this.r = com.smartdigimkt.v0.d.b();
    }
}
