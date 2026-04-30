package com.smartdigimkt.c8;

import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class o extends d {
    private List<com.smartdigimkt.a7.b> d;
    private com.smartdigimkt.a7.b e;
    private final int g;
    boolean f = false;
    private final String b = com.smartdigimkt.m6.b.p().f();
    private final String c = com.smartdigimkt.m6.b.p().g();

    public void a(boolean z) {
        this.f = z;
    }

    @Override // com.smartdigimkt.c8.d
    public int e() {
        return 6;
    }

    @Override // com.smartdigimkt.c8.d
    public int l() {
        return 1;
    }

    public void a(JSONObject jSONObject) {
        if (!this.f || jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("ofl", 1);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    @Override // com.smartdigimkt.c8.d
    public String k() {
        JSONObject jSONObject = new JSONObject();
        String strB = com.smartdigimkt.n8.b.b(d().toString());
        JSONArray jSONArray = new JSONArray();
        List<com.smartdigimkt.a7.b> list = this.d;
        if (list != null) {
            Iterator<com.smartdigimkt.a7.b> it = list.iterator();
            while (it.hasNext()) {
                JSONObject jSONObjectA = it.next().a();
                a(jSONObjectA);
                jSONArray.put(jSONObjectA);
            }
        } else {
            com.smartdigimkt.a7.b bVar = this.e;
            if (bVar != null) {
                JSONObject jSONObjectA2 = bVar.a();
                a(jSONObjectA2);
                jSONArray.put(jSONObjectA2);
            }
        }
        String strB2 = com.smartdigimkt.n8.b.b(jSONArray.toString());
        String strA = com.smartdigimkt.n8.e.a(this.c + "api_ver" + com.safedk.android.analytics.brandsafety.m.ae + "1.0&common" + com.safedk.android.analytics.brandsafety.m.ae + strB + "&data" + com.safedk.android.analytics.brandsafety.m.ae + strB2);
        try {
            jSONObject.put("common", strB);
            jSONObject.put("data", strB2);
            jSONObject.put("api_ver", "1.0");
            jSONObject.put("sign", strA);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return jSONObject.toString();
    }

    @Override // com.smartdigimkt.c8.d
    public String m() {
        com.smartdigimkt.a7.b bVar = this.e;
        return bVar != null ? bVar.b.M() : com.smartdigimkt.w7.d.h();
    }

    public o(int i, List<com.smartdigimkt.a7.b> list) {
        this.g = i;
        this.d = list;
    }

    @Override // com.smartdigimkt.c8.d
    public JSONObject d() {
        JSONObject jSONObjectD = super.d();
        JSONObject jSONObjectI = super.i();
        try {
            jSONObjectD.put("app_id", this.b);
            jSONObjectD.put("tcp_tk_da_type", this.g);
            Iterator<String> itKeys = jSONObjectI.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObjectD.put(next, jSONObjectI.opt(next));
            }
        } catch (Throwable unused) {
        }
        return jSONObjectD;
    }

    @Override // com.smartdigimkt.c8.d
    public byte[] j() {
        return a(k());
    }
}
