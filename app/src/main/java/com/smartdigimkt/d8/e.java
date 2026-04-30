package com.smartdigimkt.d8;

import com.safedk.android.analytics.brandsafety.m;
import com.smartdigimkt.i7.h;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class e extends c {
    private final String i = getClass().getSimpleName();
    List<com.smartdigimkt.a7.b> j;
    boolean k;

    @Override // com.smartdigimkt.d8.c
    public int a() {
        return 8;
    }

    @Override // com.smartdigimkt.d8.c
    public int d() {
        return 3;
    }

    @Override // com.smartdigimkt.d8.c
    public int f() {
        return 6;
    }

    @Override // com.smartdigimkt.d8.c
    public void a(String str, String str2, String str3, int i) {
        if (this.k) {
            return;
        }
        String str4 = str3 + ":" + i;
        List<com.smartdigimkt.a7.b> list = this.j;
        com.smartdigimkt.i7.d.a("tk", str, str2, str4, (String) null, String.valueOf(list != null ? list.size() : 0), String.valueOf(1));
        h.a().a(3, "", "", a(true), com.smartdigimkt.a7.d.a(1000));
    }

    @Override // com.smartdigimkt.d8.c
    public byte[] c() {
        List<com.smartdigimkt.a7.b> list = this.j;
        return (list == null || list.size() <= 0) ? new byte[0] : a(a(false));
    }

    @Override // com.smartdigimkt.d8.c
    public boolean h() {
        return this.k;
    }

    public e(List<com.smartdigimkt.a7.b> list) {
        this.j = list;
    }

    private String a(boolean z) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObjectB = super.b();
        JSONObject jSONObjectE = super.e();
        try {
            jSONObjectB.put("app_id", com.smartdigimkt.m6.b.p().f());
            jSONObjectB.put("tcp_tk_da_type", this.a);
            jSONObjectB.put("tcp_rate", this.b);
            Iterator<String> itKeys = jSONObjectE.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObjectB.put(next, jSONObjectE.opt(next));
            }
        } catch (JSONException unused) {
        }
        String strB = com.smartdigimkt.n8.b.b(jSONObjectB.toString());
        JSONArray jSONArray = new JSONArray();
        List<com.smartdigimkt.a7.b> list = this.j;
        if (list != null) {
            Iterator<com.smartdigimkt.a7.b> it = list.iterator();
            while (it.hasNext()) {
                JSONObject jSONObjectA = it.next().a();
                if (z && jSONObjectA != null) {
                    try {
                        jSONObjectA.put("ofl", 1);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
                jSONArray.put(jSONObjectA);
            }
        }
        String strB2 = com.smartdigimkt.n8.b.b(jSONArray.toString());
        String strA = com.smartdigimkt.n8.e.a(com.smartdigimkt.m6.b.p().g() + "api_ver" + m.ae + "1.0&common" + m.ae + strB + "&data" + m.ae + strB2);
        try {
            jSONObject.put("common", strB);
            jSONObject.put("data", strB2);
            jSONObject.put("api_ver", "1.0");
            jSONObject.put("sign", strA);
        } catch (Exception unused2) {
        }
        return jSONObject.toString();
    }
}
