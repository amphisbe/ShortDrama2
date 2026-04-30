package com.bytedance.sdk.openadsdk.component.reward;

import android.os.SystemClock;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.utils.iwK;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class Is {
    private long ax;
    private boolean cHk;
    private final gb gb;
    private long gq;
    private boolean jK;
    private long pFY;

    public interface gb {
        void gb();
    }

    public static void gb(bwT bwt, boolean z, final int i) {
        com.bytedance.sdk.openadsdk.gq.ax.gb(System.currentTimeMillis(), bwt, iwK.gb(bwt), z ? "reward_callback" : "reward_fail_callback", new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.component.reward.Is.1
            @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
            public JSONObject gb() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("reason", i);
                    jSONObject2.put("pag_json_data", jSONObject3);
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                } catch (Exception unused) {
                }
                return jSONObject;
            }
        });
    }

    public void ax() {
        this.jK = true;
    }

    public void gb(long j) {
        if (j <= this.pFY) {
            return;
        }
        this.pFY = j;
    }

    public void gq() {
        if (this.gb != null) {
            long jElapsedRealtime = (this.gq + (this.ax > 0 ? SystemClock.elapsedRealtime() - this.ax : 0L)) / 1000;
            if (this.jK) {
                return;
            }
            if (this.cHk || jElapsedRealtime >= this.pFY) {
                this.gb.gb();
            }
        }
    }

    public void pFY() {
        if (this.jK) {
            return;
        }
        this.ax = SystemClock.elapsedRealtime();
    }

    public Is(gb gbVar) {
        this.jK = true;
        this.gb = gbVar;
        int iGb = com.bytedance.sdk.openadsdk.eo.gb.gb("reward_callback_fallback", 0);
        if (iGb != 0) {
            this.jK = false;
            if (iGb == 2) {
                this.cHk = true;
            }
        }
    }

    public void gb() {
        if (!this.jK && this.ax > 0) {
            this.gq += SystemClock.elapsedRealtime() - this.ax;
            this.ax = 0L;
        }
    }
}
