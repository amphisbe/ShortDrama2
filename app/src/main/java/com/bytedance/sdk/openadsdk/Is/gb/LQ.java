package com.bytedance.sdk.openadsdk.Is.gb;

import com.bytedance.sdk.component.gb.ZMn;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class LQ extends com.bytedance.sdk.component.gb.jK<JSONObject, JSONObject> {
    private WeakReference<com.bytedance.sdk.component.id.cHk> gb;

    public static void gb(ZMn zMn, com.bytedance.sdk.component.id.cHk chk) {
        zMn.gb("preventTouchEvent", new LQ(chk));
    }

    public LQ(com.bytedance.sdk.component.id.cHk chk) {
        this.gb = new WeakReference<>(chk);
    }

    @Override // com.bytedance.sdk.component.gb.jK
    public JSONObject gb(JSONObject jSONObject, com.bytedance.sdk.component.gb.cHk chk) throws Exception {
        JSONObject jSONObject2 = new JSONObject();
        try {
            boolean zOptBoolean = jSONObject.optBoolean("isPrevent", false);
            com.bytedance.sdk.component.id.cHk chk2 = this.gb.get();
            if (chk2 != null) {
                chk2.setIsPreventTouchEvent(zOptBoolean);
                jSONObject2.put("success", true);
                return jSONObject2;
            }
            jSONObject2.put("success", false);
            return jSONObject2;
        } catch (Throwable unused) {
            jSONObject2.put("success", false);
            return jSONObject2;
        }
    }
}
