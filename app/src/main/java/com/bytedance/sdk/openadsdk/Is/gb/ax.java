package com.bytedance.sdk.openadsdk.Is.gb;

import androidx.annotation.NonNull;
import com.bytedance.sdk.component.gb.ZMn;
import com.bytedance.sdk.component.gb.gq;
import com.bytedance.sdk.openadsdk.core.nU;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class ax extends com.bytedance.sdk.component.gb.gq<JSONObject, JSONObject> {
    private final WeakReference<nU> gb;

    public static void gb(ZMn zMn, final nU nUVar) {
        zMn.gb("newClickEvent", new gq.pFY() { // from class: com.bytedance.sdk.openadsdk.Is.gb.ax.1
            @Override // com.bytedance.sdk.component.gb.gq.pFY
            public com.bytedance.sdk.component.gb.gq gb() {
                return new ax(nUVar);
            }
        });
    }

    public ax(nU nUVar) {
        this.gb = new WeakReference<>(nUVar);
    }

    @Override // com.bytedance.sdk.component.gb.gq
    public void gb(@NonNull JSONObject jSONObject, @NonNull com.bytedance.sdk.component.gb.cHk chk) throws Exception {
        nU nUVar = this.gb.get();
        if (nUVar == null) {
            ax();
        } else {
            nUVar.jK(jSONObject);
        }
    }
}
