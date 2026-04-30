package com.bytedance.sdk.openadsdk.Is.gb;

import com.bytedance.sdk.component.gb.ZMn;
import com.bytedance.sdk.component.gb.gq;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.nU;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class Is extends com.bytedance.sdk.component.gb.gq<JSONObject, JSONObject> {
    private long ax;
    private WeakReference<nU> gb;
    private HashSet<Integer> gq = new HashSet<>();
    private bwT pFY;

    public Is(nU nUVar, bwT bwt) {
        this.gb = new WeakReference<>(nUVar);
        this.pFY = bwt;
    }

    public static void gb(ZMn zMn, final nU nUVar, final bwT bwt) {
        zMn.gb("requestDelayCallback", new gq.pFY() { // from class: com.bytedance.sdk.openadsdk.Is.gb.Is.1
            @Override // com.bytedance.sdk.component.gb.gq.pFY
            public com.bytedance.sdk.component.gb.gq gb() {
                return new Is(nUVar, bwt);
            }
        });
    }

    @Override // com.bytedance.sdk.component.gb.gq
    public void gb(JSONObject jSONObject, com.bytedance.sdk.component.gb.cHk chk) throws Exception {
        nU nUVar = this.gb.get();
        if (nUVar != null && jSONObject != null) {
            nUVar.gb(new com.bytedance.sdk.openadsdk.Rct.pFY() { // from class: com.bytedance.sdk.openadsdk.Is.gb.Is.2
                @Override // com.bytedance.sdk.openadsdk.Rct.pFY
                public void gb(int i) {
                    Is.this.gq.add(Integer.valueOf(i));
                    if (Is.this.gq.size() >= Is.this.ax) {
                        try {
                            Is.this.gb(new JSONObject());
                            Is.this.gq.clear();
                        } catch (Exception e) {
                            e.getMessage();
                        }
                    }
                }
            });
            if (jSONObject.optInt("delay", -1) < 0) {
                return;
            }
            this.ax = r2 / 1000;
            return;
        }
        ax();
    }
}
