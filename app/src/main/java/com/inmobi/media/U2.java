package com.inmobi.media;

import com.inmobi.commons.core.configs.Config;
import com.inmobi.commons.core.configs.RootConfig;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class U2 extends N9 {
    public final int A;
    public final String B;
    public final boolean C;
    public final Map y;
    public final int z;

    @Override // com.inmobi.media.N9
    public final void f() {
        String string;
        this.u = false;
        super.f();
        HashMap map = this.k;
        if (map != null) {
            Q2 q2 = new Q2();
            try {
                JSONArray jSONArray = new JSONArray();
                for (Map.Entry entry : this.y.entrySet()) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("n", entry.getKey());
                    jSONObject.put("t", q2.a((String) entry.getKey(), ((Config) entry.getValue()).getAccountId$media_release()));
                    jSONArray.put(jSONObject);
                }
                string = jSONArray.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            } catch (JSONException unused) {
                string = "";
            }
        }
        HashMap map2 = this.k;
        if (map2 != null) {
        }
        if (this.C) {
            this.i.put("rip", "true");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U2(Map requestedConfigMap, C2442ue uidMap, String url, int i, int i2, boolean z, String accountId, boolean z2) {
        super("POST", (requestedConfigMap.get("root") != null || StringsKt.trim((CharSequence) url).toString().length() == 0) ? RootConfig.DEFAULT_FALLBACK_URL : url, uidMap, z, (InterfaceC2513z5) null, "application/x-www-form-urlencoded", 64);
        Intrinsics.checkNotNullParameter(requestedConfigMap, "requestedConfigMap");
        Intrinsics.checkNotNullParameter(uidMap, "uidMap");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(accountId, "accountId");
        this.y = requestedConfigMap;
        this.z = i;
        this.A = i2;
        this.B = accountId;
        this.C = z2;
    }
}
