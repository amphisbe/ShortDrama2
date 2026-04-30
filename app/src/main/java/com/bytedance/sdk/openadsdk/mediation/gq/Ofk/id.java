package com.bytedance.sdk.openadsdk.mediation.gq.Ofk;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class id {
    private long Czi;
    private int LQ;
    private long Ofk;
    private long ax;
    private long cHk;
    private final long gb = SystemClock.elapsedRealtime();
    private int gq;
    private long id;
    private long jK;
    private long pFY;

    public void gb() {
        this.pFY = SystemClock.elapsedRealtime();
    }

    public long ax() {
        return this.pFY;
    }

    public void gb(int i) {
        this.gq = i;
    }

    public void gb(String str) {
        this.LQ = str.getBytes().length;
    }

    public void gq() {
        this.jK = SystemClock.elapsedRealtime();
    }

    public long jK() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.gb;
        long j2 = jElapsedRealtime - j;
        long j3 = this.pFY;
        this.Czi = j3 - j;
        long j4 = this.ax;
        this.Ofk = j4 - j3;
        long j5 = this.jK;
        this.id = j5 - j4;
        this.cHk = jElapsedRealtime - j5;
        return j2;
    }

    public void pFY() {
        this.ax = SystemClock.elapsedRealtime();
    }

    public void gb(@NonNull Map<String, Object> map) {
        try {
            map.put("client_start_time", Long.valueOf(this.Czi));
            map.put("network_time", Long.valueOf(this.Ofk));
            map.put("server_time", Integer.valueOf(this.gq));
            map.put("client_end_time", Long.valueOf(this.id));
            map.put("switch_thread_time", Long.valueOf(this.cHk));
            map.put("size", Integer.valueOf(this.LQ));
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.jK("ServerBiddingDurationModel", "add extra info error", th);
        }
    }

    public void gb(@NonNull JSONObject jSONObject) {
        try {
            jSONObject.put("client_start_time", this.Czi);
            jSONObject.put("network_time", this.Ofk);
            jSONObject.put("server_time", this.gq);
            jSONObject.put("client_end_time", this.id);
            jSONObject.put("switch_thread_time", this.cHk);
            jSONObject.put("size", this.LQ);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.jK("ServerBiddingDurationModel", "add extra info error", th);
        }
    }
}
