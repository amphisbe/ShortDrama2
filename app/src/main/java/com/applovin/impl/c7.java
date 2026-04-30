package com.applovin.impl;

import com.applovin.impl.sdk.l;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.Collections;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class c7 {
    private final com.applovin.impl.sdk.k a;
    private boolean b;
    private List c;

    public void a(String str) {
        if (StringUtils.isValidString(str)) {
            a(Collections.singletonList(str));
        } else {
            a((List) null);
        }
    }

    private void e() {
        com.applovin.impl.sdk.j jVarU = this.a.u();
        if (this.b) {
            jVarU.b(this.c);
        } else {
            jVarU.a(this.c);
        }
    }

    public List b() {
        return this.c;
    }

    public boolean c() {
        return this.b;
    }

    public boolean d() {
        List list = this.c;
        return (list == null || list.isEmpty()) ? false : true;
    }

    public c7(com.applovin.impl.sdk.k kVar) {
        boolean z;
        this.a = kVar;
        x4 x4Var = x4.H;
        if (!((Boolean) kVar.a(x4Var, Boolean.FALSE)).booleanValue() && !y.a(com.applovin.impl.sdk.k.o()).a("applovin.sdk.is_test_environment") && !AppLovinSdkUtils.isEmulator() && !kVar.B().R()) {
            z = false;
        } else {
            z = true;
        }
        this.b = z;
        kVar.c(x4Var);
    }

    public void a(List list) {
        if (list == null && this.c == null) {
            return;
        }
        if (list == null || !list.equals(this.c)) {
            this.c = list;
            e();
        }
    }

    public void a() {
        this.a.b(x4.H, Boolean.TRUE);
    }

    public void a(JSONObject jSONObject) {
        if (this.b) {
            return;
        }
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, "test_mode_idfas", new JSONArray());
        com.applovin.impl.sdk.l lVarB = this.a.B();
        boolean zR = lVarB.R();
        String strA = lVarB.f().a();
        l.b bVarF = lVarB.F();
        this.b = zR || JsonUtils.containsCaseInsensitiveString(strA, jSONArray) || JsonUtils.containsCaseInsensitiveString(bVarF != null ? bVarF.a : null, jSONArray);
    }
}
