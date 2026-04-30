package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class Yb implements Ha {
    public final /* synthetic */ GestureDetectorOnGestureListenerC2185ec a;

    public Yb(GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec) {
        this.a = gestureDetectorOnGestureListenerC2185ec;
    }

    public final void a(String id, int i, String str, long j, int i2) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullExpressionValue(GestureDetectorOnGestureListenerC2185ec.a1, "access$getTAG$cp(...)");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", i);
        if (str != null) {
            jSONObject.put("msg", str);
        }
        jSONObject.put("retryCount", i2);
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.a.c("window.imraidview.broadcastEvent('onPingComplete', '" + id + "', " + j + ", '" + string + "');");
    }
}
