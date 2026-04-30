package com.tapjoy.internal;

import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class o0 {
    public final String a;

    public o0(JSONObject jSONObject) {
        this.a = null;
        jSONObject.optString("currency_id");
        this.a = jSONObject.optString("currency_type");
    }
}
