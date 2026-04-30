package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class Wb implements InterfaceC2429u1 {
    public final /* synthetic */ GestureDetectorOnGestureListenerC2185ec a;

    @Override // com.inmobi.media.InterfaceC2429u1
    public final void a(C2268k assetBatch, byte b) {
        Intrinsics.checkNotNullParameter(assetBatch, "assetBatch");
        if (assetBatch.c == null || assetBatch.g.size() <= 0) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("url", ((C2252j) assetBatch.g.get(0)).b);
            jSONObject.put("reason", (int) ((C2252j) assetBatch.g.get(0)).l);
        } catch (JSONException unused) {
        }
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String str = "sendSaveContentResult(\"saveContent_" + assetBatch.f + "\", 'failed', \"" + StringsKt.replace$default(string, "\"", "\\\"", false, 4, (Object) null) + "\");";
        InterfaceC2513z5 interfaceC2513z5 = this.a.i;
        if (interfaceC2513z5 != null) {
            String str2 = GestureDetectorOnGestureListenerC2185ec.a1;
            ((A5) interfaceC2513z5).b(str2, I6.a(str2, "access$getTAG$cp(...)", "Failure injection ", str));
        }
        this.a.a(assetBatch.c, str);
    }

    public Wb(GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec) {
        this.a = gestureDetectorOnGestureListenerC2185ec;
    }

    @Override // com.inmobi.media.InterfaceC2429u1
    public final void a(C2268k assetBatch) {
        Intrinsics.checkNotNullParameter(assetBatch, "assetBatch");
        if (assetBatch.c == null || assetBatch.g.size() <= 0) {
            return;
        }
        String str = "sendSaveContentResult(\"saveContent_" + assetBatch.f + "\", 'success', \"" + ((C2252j) assetBatch.g.get(0)).j + "\");";
        InterfaceC2513z5 interfaceC2513z5 = this.a.i;
        if (interfaceC2513z5 != null) {
            String str2 = GestureDetectorOnGestureListenerC2185ec.a1;
            ((A5) interfaceC2513z5).a(str2, I6.a(str2, "access$getTAG$cp(...)", "Success injection ", str));
        }
        this.a.a(assetBatch.c, str);
    }
}
