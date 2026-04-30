package com.tapjoy.internal;

import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class r0 {
    public final String a;
    public final Long b;

    public r0(JSONObject jSONObject) {
        this.a = null;
        this.b = null;
        this.a = jSONObject.optString("url");
        this.b = Long.valueOf(jSONObject.optLong("ttl"));
    }
}
