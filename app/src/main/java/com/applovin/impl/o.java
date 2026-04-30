package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAdFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class o {
    private final String a;
    private final String b;
    private final h8 c;
    private final List d;
    private final List e;
    private boolean f = false;

    public List a() {
        return this.d;
    }

    private h8 a(JSONObject jSONObject) {
        return new h8(JsonUtils.getJSONObject(jSONObject, "targeting"));
    }

    public String b() {
        return this.b;
    }

    public String c() {
        return this.a;
    }

    public h8 d() {
        return this.c;
    }

    public List e() {
        return this.e;
    }

    public boolean f() {
        return this.f;
    }

    public o(JSONObject jSONObject, Map map, MaxAdFormat maxAdFormat, com.applovin.impl.sdk.k kVar) {
        this.a = JsonUtils.getString(jSONObject, "name", "");
        this.b = JsonUtils.getString(jSONObject, "experiment", null);
        this.c = a(jSONObject);
        this.d = a("bidders", jSONObject, map, maxAdFormat, kVar);
        this.e = a("waterfall", jSONObject, map, maxAdFormat, kVar);
    }

    private List a(String str, JSONObject jSONObject, Map map, MaxAdFormat maxAdFormat, com.applovin.impl.sdk.k kVar) {
        b3 b3Var;
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, str, new JSONArray());
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONArray, i, (JSONObject) null);
            if (jSONObject2 != null && (b3Var = (b3) map.get(JsonUtils.getString(jSONObject2, "adapter_class", ""))) != null) {
                if (b3Var.D()) {
                    this.f = true;
                }
                arrayList.add(new f8(jSONObject2, maxAdFormat, b3Var, kVar));
            }
        }
        return arrayList;
    }
}
