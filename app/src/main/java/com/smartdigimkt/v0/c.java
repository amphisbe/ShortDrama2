package com.smartdigimkt.v0;

import android.content.Context;
import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class c {
    private static final String A = "landscape";
    private static final String z = "portrait";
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
    public String s;
    public String t;
    public String u;
    public int v;
    public String w;
    public String x;
    public JSONObject y;
    public String c = "android";
    public String a = n.l();
    public String b = n.j();
    public String f = com.smartdigimkt.n8.c.y();

    private JSONObject a(Context context, boolean z2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("cid", n.e() + "");
            jSONObject.put("dmt", n.p() + "");
            jSONObject.put("dmf", n.d());
            jSONObject.put("ct", n.f());
            jSONObject.put(com.smartdigimkt.n8.b.a("aW1laQ=="), this.e);
            jSONObject.put(com.smartdigimkt.n8.b.a("bWFj"), this.w);
            jSONObject.put("oaid", this.q);
            jSONObject.put("android_id", this.d);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public c(Context context) {
        String strFillCDataParam;
        String str;
        String str2;
        this.d = com.smartdigimkt.n8.c.a(context);
        int iH = n.h(context);
        this.g = String.valueOf(iH);
        this.h = n.a(context, iH);
        this.i = com.smartdigimkt.n8.c.w();
        this.j = com.smartdigimkt.u.a.f().b();
        this.k = com.smartdigimkt.u.a.f().a();
        this.l = String.valueOf(v.g(context));
        this.m = String.valueOf(v.f(context));
        this.r = String.valueOf(v.d(context));
        this.s = com.smartdigimkt.u.a.f().h().toString();
        this.u = com.smartdigimkt.n8.c.I();
        this.v = com.smartdigimkt.o6.a.b().d();
        if (context.getResources().getConfiguration().orientation == 2) {
            this.n = "landscape";
        } else {
            this.n = "portrait";
        }
        com.smartdigimkt.s6.c cVarB = com.smartdigimkt.m6.b.p().b();
        if (cVarB != null) {
            strFillCDataParam = cVarB.fillCDataParam("at_device1|||at_device2|||at_device3");
        } else {
            strFillCDataParam = "|||";
        }
        String[] strArrSplit = strFillCDataParam.split("\\|\\|\\|");
        if (strArrSplit != null) {
            if (strArrSplit.length <= 0) {
                str = "";
            } else {
                str = strArrSplit[0];
            }
            this.e = str;
            if (strArrSplit.length <= 1) {
                str2 = "";
            } else {
                str2 = strArrSplit[1];
            }
            this.w = str2;
            this.q = strArrSplit.length > 2 ? strArrSplit[2] : "";
        }
        this.o = com.smartdigimkt.b0.a.s2;
        this.p = com.smartdigimkt.b0.a.t2;
        this.t = n.o();
        this.x = d.b();
        this.y = a(context, true);
    }

    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(DeviceRequestsHelper.DEVICE_INFO_DEVICE, this.a);
            jSONObject.put("system_version", this.b);
            jSONObject.put("network_type", this.g);
            jSONObject.put("network_type_str", this.h);
            jSONObject.put("device_ua", this.i);
            com.smartdigimkt.v6.d dVarN = com.smartdigimkt.n8.c.N();
            if (dVarN != null) {
                jSONObject.put("has_wx", dVarN.d());
                jSONObject.put("integrated_wx", dVarN.c());
                jSONObject.put("opensdk_ver", dVarN.a() + "");
                jSONObject.put("wx_api_ver", dVarN.b() + "");
            }
            jSONObject.put("brand", this.u);
            jSONObject.put("mnc", com.smartdigimkt.n8.c.q(com.smartdigimkt.m6.b.p().k()));
            jSONObject.put("mcc", com.smartdigimkt.n8.c.p(com.smartdigimkt.m6.b.p().k()));
            jSONObject.put("plantform", this.c);
            jSONObject.put(com.smartdigimkt.n8.b.a("ZGV2aWNlX2ltZWk="), this.e);
            jSONObject.put("android_id", this.d);
            jSONObject.put("google_ad_id", this.f);
            jSONObject.put("oaid", this.q);
            jSONObject.put("az_aid_info", this.x);
            jSONObject.put("appkey", this.j);
            jSONObject.put(com.smartdigimkt.f3.b.u, this.k);
            jSONObject.put("screen_width", this.l);
            jSONObject.put("screen_height", this.m);
            jSONObject.put("orientation", this.n);
            jSONObject.put("scale", this.r);
            jSONObject.put("b", this.o);
            jSONObject.put("c", this.p);
            jSONObject.put("web_env", this.s);
            jSONObject.put("f", this.t);
            jSONObject.put(com.smartdigimkt.w7.a.n0, this.v);
            if (n.q() != 0) {
                jSONObject.put("tun", n.q() + "");
            }
            jSONObject.put("dvi", com.smartdigimkt.r4.a.c(this.y.toString()));
            jSONObject.put(com.smartdigimkt.p0.b.g, (com.smartdigimkt.k8.a.e().b().z() == 2 && com.smartdigimkt.n8.f.b()) ? "1" : "0");
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return jSONObject;
        }
    }
}
