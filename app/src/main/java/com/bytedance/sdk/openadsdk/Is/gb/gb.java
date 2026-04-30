package com.bytedance.sdk.openadsdk.Is.gb;

import androidx.annotation.NonNull;
import com.bytedance.sdk.component.gb.ZMn;
import com.bytedance.sdk.component.gb.gq;
import com.bytedance.sdk.openadsdk.core.nU;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class gb extends com.bytedance.sdk.component.gb.gq<JSONObject, JSONObject> {
    private final WeakReference<nU> gb;

    public gb(nU nUVar) {
        this.gb = new WeakReference<>(nUVar);
    }

    public static void gb(ZMn zMn, final nU nUVar) {
        zMn.gb("getNetworkData", new gq.pFY() { // from class: com.bytedance.sdk.openadsdk.Is.gb.gb.1
            @Override // com.bytedance.sdk.component.gb.gq.pFY
            public com.bytedance.sdk.component.gb.gq gb() {
                return new gb(nUVar);
            }
        });
    }

    @Override // com.bytedance.sdk.component.gb.gq
    public void gb(@NonNull JSONObject jSONObject, @NonNull com.bytedance.sdk.component.gb.cHk chk) throws Exception {
        nU nUVar = this.gb.get();
        if (nUVar == null) {
            ax();
        } else {
            nUVar.gb(jSONObject, new com.bytedance.sdk.openadsdk.Rct.gq() { // from class: com.bytedance.sdk.openadsdk.Is.gb.gb.2
                @Override // com.bytedance.sdk.openadsdk.Rct.gq
                public void gb(boolean z, com.bytedance.sdk.openadsdk.core.model.gb gbVar) {
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        if (!z) {
                            gb.this.gb(jSONObject2);
                        } else {
                            jSONObject2.put("creatives", nU.gb(gbVar));
                            gb.this.gb(jSONObject2);
                        }
                    } catch (Throwable unused) {
                    }
                }
            });
        }
    }
}
