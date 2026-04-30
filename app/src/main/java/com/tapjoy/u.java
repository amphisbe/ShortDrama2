package com.tapjoy;

import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class u {
    public final /* synthetic */ TJAdUnitJSBridge a;

    public u(TJAdUnitJSBridge tJAdUnitJSBridge) {
        this.a = tJAdUnitJSBridge;
    }

    @com.tapjoy.internal.a0
    public void execute(String str, JSONObject jSONObject) {
        TapjoyLog.d("ExternalEventHandler -- name=" + str + "; data=" + jSONObject.toString());
        this.a.invokeJSAdunitMethod(str, jSONObject);
    }
}
