package com.smartdigimkt.a7;

import android.text.TextUtils;
import com.smartdigimkt.l8.e;
import com.thinkup.core.oo.n0;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class c extends e {
    public static final String a0 = "send_count";
    public static final int b0 = 5;
    public String A;
    public String B;
    public String C;
    public String D;
    public String E;
    public String F;
    public String G;
    public String H;
    public String I;
    public String J;
    public String K;
    public String L;
    public String M;
    public String N;
    public String O;
    public String P;
    public String Q;
    public JSONObject R;
    public String S;
    public JSONObject W;
    public String X;
    public String Y;
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;
    public String i;
    public String j;
    public String m;
    public String n;
    public String o;
    public String p;
    public String q;
    public String r;
    public String s;
    public String t;
    public String u;
    public String v;
    public String w;
    public String x;
    public String y;
    public String z;
    public int k = -1;
    public int l = -1;
    public int T = -1;
    public int U = -1;
    public int V = -1;
    public int Z = com.smartdigimkt.m6.b.p().j();

    private c() {
    }

    public void a(a aVar) {
        if (aVar != null) {
            this.b = aVar.Z();
            this.c = aVar.Y();
            this.N = aVar.I();
            this.j = String.valueOf(aVar.u());
            this.i = aVar.i();
            this.X = aVar.F();
            this.Y = aVar.w();
        }
    }

    public c(String str, String str2) {
        this.N = str;
        this.O = str2;
    }

    public void a(com.smartdigimkt.v6.a aVar) {
        if (aVar != null) {
            this.b = aVar.f;
            this.c = aVar.a;
            this.f = String.valueOf(aVar.d);
            this.m = String.valueOf(aVar.c);
            this.X = aVar.h;
            this.Y = aVar.g;
            this.Z = aVar.m;
        }
    }

    @Override // com.smartdigimkt.a7.e
    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("key", this.a);
            jSONObject.put("requestid", this.b);
            jSONObject.put("unitid", this.c);
            jSONObject.put("psid", this.d);
            jSONObject.put("sessionid", this.e);
            jSONObject.put("groupid", this.f);
            jSONObject.put("unitgroupid", this.g);
            jSONObject.put("timestamp", this.h);
            jSONObject.put(e.a.D, this.i);
            jSONObject.put("refresh", this.j);
            int i = this.k;
            if (i != -1) {
                jSONObject.put("refresh_v2", i);
            }
            int i2 = this.l;
            if (i2 != -1) {
                jSONObject.put("load_mode", i2);
            }
            int i3 = this.V;
            if (i3 != -1) {
                jSONObject.put("is_s", i3);
            }
            jSONObject.put("traffic_group_id", this.m);
            jSONObject.put("msg", this.n);
            jSONObject.put("msg1", this.o);
            jSONObject.put("msg2", this.p);
            jSONObject.put("msg3", this.q);
            jSONObject.put("msg4", this.r);
            jSONObject.put("msg5", this.s);
            jSONObject.put("msg6", this.t);
            jSONObject.put("msg7", this.u);
            jSONObject.put("msg8", this.v);
            jSONObject.put("msg9", this.w);
            jSONObject.put("msg10", this.x);
            jSONObject.put("msg11", this.y);
            jSONObject.put("msg12", this.z);
            jSONObject.put("msg13", this.A);
            jSONObject.put("msg14", this.B);
            jSONObject.put("msg15", this.C);
            jSONObject.put("msg16", this.D);
            jSONObject.put("msg17", this.E);
            jSONObject.put("msg18", this.F);
            jSONObject.put("msg19", this.G);
            jSONObject.put("msg20", this.H);
            jSONObject.put("msg21", this.I);
            jSONObject.put("msg22", this.J);
            jSONObject.put("msg23", this.K);
            jSONObject.put("msg24", this.L);
            jSONObject.put("msg25", this.M);
            jSONObject.put(n0.o.mnm, this.P);
            jSONObject.put("cp_pl_id", this.Q);
            JSONObject jSONObject2 = this.R;
            if (jSONObject2 != null) {
                jSONObject.put("p_c", jSONObject2);
            }
            jSONObject.put("real_p", this.S);
            int i4 = this.T;
            if (i4 != -1) {
                jSONObject.put("real_g", i4);
            }
            int i5 = this.U;
            if (i5 != -1) {
                jSONObject.put("real_t", i5);
            }
            JSONObject jSONObject3 = this.W;
            if (jSONObject3 != null) {
                jSONObject.put(com.smartdigimkt.w7.a.p0, jSONObject3);
            }
            if (!TextUtils.isEmpty(this.X)) {
                jSONObject.put("x_c", new JSONArray(this.X));
            }
            if (!TextUtils.isEmpty(this.Y)) {
                jSONObject.put("o_r", this.Y);
            }
            jSONObject.put("channel_from", this.Z);
            return jSONObject;
        } catch (Exception e) {
            e.printStackTrace();
            return jSONObject;
        }
    }

    public static c a(String str) {
        c cVar = new c();
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("key")) {
                    cVar.a = jSONObject.optString("key", "");
                }
                if (jSONObject.has("requestid")) {
                    cVar.b = jSONObject.optString("requestid", "");
                }
                if (jSONObject.has("unitid")) {
                    cVar.c = jSONObject.optString("unitid", "");
                }
                if (jSONObject.has("psid")) {
                    cVar.d = jSONObject.optString("psid", "");
                }
                if (jSONObject.has("sessionid")) {
                    cVar.e = jSONObject.optString("sessionid", "");
                }
                if (jSONObject.has("groupid")) {
                    cVar.f = jSONObject.optString("groupid", "");
                }
                if (jSONObject.has("unitgroupid")) {
                    cVar.g = jSONObject.optString("unitgroupid", "");
                }
                if (jSONObject.has("timestamp")) {
                    cVar.h = jSONObject.optString("timestamp", "");
                }
                if (jSONObject.has(e.a.D)) {
                    cVar.i = jSONObject.optString(e.a.D, "");
                }
                if (jSONObject.has("refresh")) {
                    cVar.j = jSONObject.optString("refresh", "");
                }
                if (jSONObject.has("is_s")) {
                    cVar.V = jSONObject.optInt("is_s", 0);
                }
                if (jSONObject.has("traffic_group_id")) {
                    cVar.m = jSONObject.optString("traffic_group_id", "");
                }
                if (jSONObject.has("msg")) {
                    cVar.n = jSONObject.optString("msg", "");
                }
                if (jSONObject.has("msg1")) {
                    cVar.o = jSONObject.optString("msg1", "");
                }
                if (jSONObject.has("msg2")) {
                    cVar.p = jSONObject.optString("msg2", "");
                }
                if (jSONObject.has("msg3")) {
                    cVar.q = jSONObject.optString("msg3", "");
                }
                if (jSONObject.has("msg4")) {
                    cVar.r = jSONObject.optString("msg4", "");
                }
                if (jSONObject.has("msg5")) {
                    cVar.s = jSONObject.optString("msg5", "");
                }
                if (jSONObject.has("msg6")) {
                    cVar.t = jSONObject.optString("msg6", "");
                }
                if (jSONObject.has("msg7")) {
                    cVar.u = jSONObject.optString("msg7", "");
                }
                if (jSONObject.has("msg8")) {
                    cVar.v = jSONObject.optString("msg8", "");
                }
                if (jSONObject.has("msg9")) {
                    cVar.w = jSONObject.optString("msg9", "");
                }
                if (jSONObject.has("msg10")) {
                    cVar.x = jSONObject.optString("msg10", "");
                }
                if (jSONObject.has("msg11")) {
                    cVar.y = jSONObject.optString("msg11", "");
                }
                if (jSONObject.has("msg12")) {
                    cVar.z = jSONObject.optString("msg12", "");
                }
                if (jSONObject.has("msg13")) {
                    cVar.A = jSONObject.optString("msg13", "");
                }
                if (jSONObject.has("msg14")) {
                    cVar.B = jSONObject.optString("msg14", "");
                }
                if (jSONObject.has("msg15")) {
                    cVar.C = jSONObject.optString("msg15", "");
                }
                if (jSONObject.has(n0.o.mnm)) {
                    cVar.P = jSONObject.optString(n0.o.mnm, "");
                }
                if (jSONObject.has("cp_pl_id")) {
                    cVar.Q = jSONObject.optString("cp_pl_id", "");
                }
                if (jSONObject.has("p_c")) {
                    cVar.R = jSONObject.optJSONObject("p_c");
                }
                if (jSONObject.has(com.smartdigimkt.w7.a.p0)) {
                    cVar.W = jSONObject.optJSONObject(com.smartdigimkt.w7.a.p0);
                }
                cVar.S = jSONObject.optString("real_p", "");
                cVar.T = jSONObject.optInt("real_g", -1);
                cVar.U = jSONObject.optInt("real_t", -1);
                if (jSONObject.has("x_c")) {
                    cVar.X = jSONObject.optString("x_c");
                    return cVar;
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return cVar;
    }
}
