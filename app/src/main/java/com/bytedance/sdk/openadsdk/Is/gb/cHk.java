package com.bytedance.sdk.openadsdk.Is.gb;

import com.bytedance.sdk.component.gb.ZMn;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.nU;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class cHk extends com.bytedance.sdk.component.gb.jK<JSONObject, JSONObject> {
    private final WeakReference<nU> gb;

    public static void gb(ZMn zMn, nU nUVar) {
        zMn.gb("interactiveFinish", new cHk(nUVar));
    }

    public cHk(nU nUVar) {
        this.gb = new WeakReference<>(nUVar);
    }

    @Override // com.bytedance.sdk.component.gb.jK
    public JSONObject gb(JSONObject jSONObject, com.bytedance.sdk.component.gb.cHk chk) throws Exception {
        JSONObject jSONObject2 = new JSONObject();
        WeakReference<nU> weakReference = this.gb;
        if (weakReference != null && weakReference.get() != null) {
            nU nUVar = this.gb.get();
            bwT bwtGq = nUVar.gq();
            try {
                boolean z = true;
                int i = 0;
                if (jSONObject.optInt("finish", 1) != 1) {
                    z = false;
                }
                int iOptInt = jSONObject.optInt("reduce_duration", -1);
                int iRU = bwtGq != null ? bwtGq.RU() : 0;
                if (iOptInt >= 0 && iRU >= 0) {
                    iOptInt = Math.min(iOptInt, iRU);
                } else if (iOptInt < 0) {
                    iOptInt = iRU >= 0 ? iRU : 0;
                }
                if (z) {
                    nUVar.ax(iOptInt);
                } else {
                    i = -1;
                }
                jSONObject2.put("code", i);
                jSONObject2.put("reduce_duration", iOptInt);
                return jSONObject2;
            } catch (JSONException e) {
                CJb.ax("InteractiveFinishMethod", e.getMessage());
            }
        }
        return jSONObject2;
    }
}
