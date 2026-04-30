package com.applovin.impl;

import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.facebook.internal.AnalyticsEvents;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class r6 extends s6 {
    private final z2 g;

    @Override // com.applovin.impl.o6
    public void a(JSONObject jSONObject) {
        JsonUtils.putString(jSONObject, "ad_unit_id", this.g.getAdUnitId());
        JsonUtils.putString(jSONObject, "placement", this.g.getPlacement());
        JsonUtils.putString(jSONObject, "custom_data", this.g.e());
        JsonUtils.putString(jSONObject, "ad_format", this.g.getFormat().getLabel());
        String strM0 = this.g.m0();
        if (!StringUtils.isValidString(strM0)) {
            strM0 = "NO_MCODE";
        }
        JsonUtils.putString(jSONObject, "mcode", strM0);
        String strC = this.g.C();
        if (!StringUtils.isValidString(strC)) {
            strC = "NO_BCODE";
        }
        JsonUtils.putString(jSONObject, "bcode", strC);
    }

    public r6(z2 z2Var, com.applovin.impl.sdk.k kVar) {
        super("TaskValidateMaxReward", kVar);
        this.g = z2Var;
    }

    @Override // com.applovin.impl.o6
    public String f() {
        return "2.0/mvr";
    }

    @Override // com.applovin.impl.s6
    public boolean h() {
        return this.g.q0();
    }

    @Override // com.applovin.impl.s6
    public void a(l4 l4Var) {
        this.g.a(l4Var);
    }

    @Override // com.applovin.impl.o6
    public void a(int i) {
        String str;
        super.a(i);
        if (i >= 400 && i < 500) {
            str = "rejected";
        } else {
            str = "network_timeout";
        }
        this.g.a(l4.a(str));
        this.a.P().a(c2.h0, this.g, CollectionUtils.hashMap(AnalyticsEvents.PARAMETER_SHARE_ERROR_MESSAGE, str));
    }
}
