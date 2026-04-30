package com.bytedance.sdk.openadsdk.Is.gb;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.gb.ZMn;
import com.bytedance.sdk.openadsdk.core.nU;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class id extends com.bytedance.sdk.component.gb.jK<JSONObject, JSONObject> {
    private final nU gb;

    public static void gb(ZMn zMn, nU nUVar) {
        zMn.gb("overlayRenderFinish", new id(nUVar));
    }

    public id(nU nUVar) {
        this.gb = nUVar;
    }

    @Override // com.bytedance.sdk.component.gb.jK
    @Nullable
    public JSONObject gb(@NonNull JSONObject jSONObject, @NonNull com.bytedance.sdk.component.gb.cHk chk) throws Exception {
        this.gb.Db();
        return null;
    }
}
