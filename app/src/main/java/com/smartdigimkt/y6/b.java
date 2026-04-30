package com.smartdigimkt.y6;

import android.text.TextUtils;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import com.smartdigimkt.sdk.api.SDMAdConst;
import com.smartdigimkt.sdk.api.format.SDMLossInfo;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class b extends a {
    public SDMLossInfo A;
    public String B;
    public String C;
    public String D;
    public double E;
    public double F;
    public double G;
    public String H;
    private String I;
    public double J;
    public JSONObject K;
    public String L;
    public int M;
    private boolean N;
    public String O;
    public int P;
    public String Q;
    public int R;
    public String S;
    public int T;
    public String U;
    public JSONObject V;
    private final String o;
    public int p;
    public String q;
    public String r;
    public int s;
    public long t;
    public long u;
    public String v;
    public String w;
    private boolean x;
    public boolean y;
    public boolean z;

    public b(boolean z, double d, String str, String str2, String str3, String str4, String str5) {
        super(z, d, str, str2, str3, str4, str5, SDMAdConst.CURRENCY.USD);
        this.o = getClass().getSimpleName() + ":";
        this.J = 0.0d;
        this.P = -1;
        this.Q = "";
        this.R = 0;
    }

    public static b a(JSONObject jSONObject) {
        try {
            b bVar = new b(jSONObject.optInt("is_success") == 1, jSONObject.has("price") ? jSONObject.optDouble("price", 0.0d) : 0.0d, jSONObject.optString("bid_id"), jSONObject.optString("nurl"), jSONObject.optString("lurl"), jSONObject.optString("burl"), jSONObject.optString("err_msg"));
            bVar.q = jSONObject.optString(BidResponsed.KEY_CUR);
            bVar.r = jSONObject.optString("unit_id");
            bVar.s = jSONObject.optInt("nw_firm_id");
            bVar.p = jSONObject.optInt("err_code");
            bVar.t = jSONObject.optLong("expire");
            bVar.u = jSONObject.optLong("out_data_time");
            bVar.x = jSONObject.optBoolean("is_send_winurl");
            bVar.B = jSONObject.optString("offer_data");
            bVar.v = jSONObject.optString("tp_bid_id");
            bVar.C = jSONObject.optString("burl_win");
            bVar.D = jSONObject.optString("ad_source_id");
            bVar.E = jSONObject.optDouble("cur_rate", 0.0d);
            bVar.F = jSONObject.optDouble("ecpm_api", 0.0d);
            bVar.G = jSONObject.optDouble("cny_ecpm_api", 0.0d);
            bVar.H = jSONObject.optString("precision");
            bVar.w = jSONObject.optString("req_url", "");
            bVar.k = jSONObject.optInt("bd_type", 1);
            double dOptDouble = jSONObject.optDouble("s_pty", bVar.c);
            bVar.d = dOptDouble;
            bVar.b = jSONObject.optDouble("origin_price", dOptDouble);
            bVar.n = jSONObject.optDouble("cny_price", 0.0d);
            int i = bVar.s;
            if (i == 1) {
                double d = bVar.F;
                if (d > 0.0d) {
                    bVar.c = d;
                    bVar.d = d;
                }
                double d2 = bVar.G;
                if (d2 > 0.0d) {
                    bVar.n = d2;
                }
            }
            if (i == 66) {
                bVar.J = jSONObject.optDouble("a_r", 0.0d);
            }
            Object objOpt = jSONObject.opt("request_id");
            if (objOpt != null) {
                bVar.I = objOpt.toString();
            }
            bVar.K = jSONObject.optJSONObject("adx_ctrl");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("e_key_data");
            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() > 0) {
                bVar.c(jSONObjectOptJSONObject.optString("e_c"));
                bVar.e(jSONObjectOptJSONObject.optString("cny_e_c"));
                bVar.b(jSONObjectOptJSONObject.optInt("id"));
            }
            byte b = -1;
            bVar.P = jSONObject.optInt("adx_mtg_mix_type", -1);
            String strOptString = jSONObject.optString("deal_type", "");
            bVar.Q = strOptString;
            int iHashCode = strOptString.hashCode();
            if (iHashCode != 0) {
                if (iHashCode != 2545) {
                    if (iHashCode != 2548) {
                        if (iHashCode == 79054 && strOptString.equals("PDB")) {
                            b = 0;
                        }
                    } else if (strOptString.equals("PD")) {
                        b = 1;
                    }
                } else if (strOptString.equals("PA")) {
                    b = 2;
                }
            } else if (strOptString.equals("")) {
                b = 3;
            }
            if (b == 0) {
                bVar.R = 3;
            } else if (b == 1) {
                bVar.R = 2;
            } else if (b != 2) {
                bVar.R = 0;
            } else {
                bVar.R = 1;
            }
            bVar.S = jSONObject.optString("deal_id", "");
            bVar.T = jSONObject.optInt("deal_pri", 0);
            bVar.a(jSONObject.optString("origin_request_id", ""));
            bVar.U = jSONObject.optString("x_c", "");
            bVar.V = jSONObject.optJSONObject("offer_data");
            return bVar;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static b b(String str) {
        try {
            return a(new JSONObject(str));
        } catch (Throwable unused) {
            return null;
        }
    }

    public void b(int i) {
        this.M = i;
    }

    public void c(String str) {
        this.L = str;
    }

    public void d(String str) {
        this.I = str;
    }

    public void e(String str) {
        this.O = str;
    }

    public double l() {
        return this.J;
    }

    public String m() {
        return this.L;
    }

    public int n() {
        return this.M;
    }

    public String o() {
        return this.S;
    }

    public int p() {
        return this.T;
    }

    public int q() {
        return this.R;
    }

    public String r() {
        return this.Q;
    }

    public String s() {
        return this.I;
    }

    public String t() {
        return this.O;
    }

    public String u() {
        return this.U;
    }

    public boolean v() {
        return this.N;
    }

    public boolean w() {
        return this.u < System.currentTimeMillis();
    }

    public boolean x() {
        return this.R != 0;
    }

    public String y() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("bid_id", this.e);
            jSONObject.put(BidResponsed.KEY_CUR, this.q);
            jSONObject.put("origin_price", this.b);
            jSONObject.put("price", this.c);
            jSONObject.put("nurl", this.g);
            jSONObject.put("lurl", this.h);
            jSONObject.put("unit_id", this.r);
            jSONObject.put("nw_firm_id", this.s);
            jSONObject.put("is_success", this.a ? 1 : 0);
            jSONObject.put("err_code", this.p);
            jSONObject.put("err_msg", this.f);
            jSONObject.put("expire", this.t);
            jSONObject.put("out_data_time", this.u);
            jSONObject.put("is_send_winurl", this.x);
            jSONObject.put("tp_bid_id", this.v);
            jSONObject.put("burl", this.i);
            jSONObject.put("ad_source_id", this.D);
            jSONObject.put("cur_rate", this.E);
            jSONObject.put("ecpm_api", this.F);
            jSONObject.put("cny_ecpm_api", this.G);
            jSONObject.put("precision", this.H);
            jSONObject.put("req_url", this.w);
            jSONObject.put("bd_type", this.k);
            jSONObject.put("s_pty", this.d);
            jSONObject.put("cny_price", this.n);
            jSONObject.put("request_id", this.I);
            jSONObject.put("a_r", this.J);
            Object obj = this.K;
            if (obj != null) {
                jSONObject.put("adx_ctrl", obj);
            }
            if (!TextUtils.isEmpty(this.L)) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("e_c", this.L);
                jSONObject2.put("id", this.M);
                if (!TextUtils.isEmpty(this.O)) {
                    jSONObject2.put("cny_e_c", this.O);
                }
                jSONObject.put("e_key_data", jSONObject2);
            }
            jSONObject.put("adx_mtg_mix_type", this.P);
            jSONObject.put("deal_type", this.Q);
            jSONObject.put("deal_id", this.S);
            jSONObject.put("deal_pri", this.T);
            jSONObject.put("origin_request_id", e());
            jSONObject.put("x_c", this.U);
        } catch (Throwable unused) {
        }
        return jSONObject.toString();
    }

    public b(boolean z, double d, double d2, String str, String str2, String str3, String str4, String str5) {
        super(z, d2, str, str2, str3, str4, str5, SDMAdConst.CURRENCY.USD);
        this.o = getClass().getSimpleName() + ":";
        this.J = 0.0d;
        this.P = -1;
        this.Q = "";
        this.R = 0;
        this.d = d;
    }

    public synchronized boolean a(boolean z, SDMLossInfo sDMLossInfo) {
        try {
            if (this.x) {
                return true;
            }
            this.x = true;
            if (z) {
                this.y = true;
            } else {
                this.z = true;
                this.A = sDMLossInfo;
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    public void a(boolean z) {
        this.N = z;
    }

    public int a(int i) {
        int i2 = this.P;
        if (i2 < 0 || i != 4) {
            return -1;
        }
        return i2 == 5 ? 3 : 4;
    }
}
