package com.bytedance.sdk.openadsdk.gq.gb;

import com.smartdigimkt.m6.a;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class pFY {
    public int gq;
    public AtomicInteger gb = new AtomicInteger(0);
    public AtomicInteger pFY = new AtomicInteger(0);
    public AtomicLong ax = new AtomicLong(0);
    public AtomicInteger jK = new AtomicInteger(0);
    public Map<Integer, Integer> cHk = new HashMap();
    public AtomicBoolean Czi = new AtomicBoolean(false);

    public JSONObject gb() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("success", this.gb.get());
            jSONObject.put(a.r.o, this.pFY.get());
            jSONObject.put("type", this.gq);
            jSONObject.put("duration", this.ax.get() / ((long) this.gb.get()));
            JSONObject jSONObject2 = new JSONObject();
            if (this.cHk.size() > 0) {
                for (Map.Entry<Integer, Integer> entry : this.cHk.entrySet()) {
                    jSONObject2.put(String.valueOf(entry.getKey()), entry.getValue());
                }
            }
            jSONObject.put("fail_error_code", jSONObject2);
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    public JSONObject pFY() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("success", this.gb.get());
            jSONObject.put(a.r.o, this.pFY.get());
            jSONObject.put("type", this.gq);
            jSONObject.put("time", this.jK.get());
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    public pFY(int i) {
        this.gq = i;
    }
}
