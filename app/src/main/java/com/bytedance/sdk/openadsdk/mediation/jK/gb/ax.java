package com.bytedance.sdk.openadsdk.mediation.jK.gb;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.mediation.Ofk.Ofk;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class ax implements gq {
    private long Czi;
    private String Is;
    private byte LQ;
    private String Ofk;
    private byte ax;
    private long cHk;
    protected JSONObject gb;
    private byte gq;
    private String id;
    private long jK;
    private Ofk pFY;

    public ax(String str, Ofk ofk) {
        this.id = str;
        this.pFY = ofk;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.jK.gb.gq
    public synchronized JSONObject ax() {
        Ofk ofk;
        try {
            if (this.gb == null && (ofk = this.pFY) != null) {
                this.gb = ofk.gb(pFY());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.gb;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.jK.gb.gq
    public Ofk gb() {
        return this.pFY;
    }

    public String pFY() {
        return this.Is;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.jK.gb.gq
    public byte Czi() {
        return this.ax;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.jK.gb.gq
    public byte Is() {
        return this.gq;
    }

    public String LQ() {
        return this.Ofk;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.jK.gb.gq
    public long Ofk() {
        return this.jK;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.jK.gb.gq
    public String Rct() {
        if (TextUtils.isEmpty(this.id)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("localId", this.id);
            jSONObject.put("event", ax());
            jSONObject.put("genTime", LQ());
            jSONObject.put("priority", (int) this.gq);
            jSONObject.put("type", (int) this.ax);
            jSONObject.put("channel", 1);
        } catch (Throwable unused) {
        }
        return jSONObject.toString();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.jK.gb.gq
    public String cHk() {
        return this.id;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.jK.gb.gq
    public void gb(byte b) {
        this.ax = b;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.jK.gb.gq
    public boolean gq() {
        Ofk ofk;
        if (this.gb != null || (ofk = this.pFY) == null) {
            return false;
        }
        return ofk.ax();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.jK.gb.gq
    public long id() {
        return this.cHk;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.jK.gb.gq
    public byte jK() {
        return this.LQ;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.jK.gb.gq
    public void pFY(long j) {
        this.cHk = j;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.jK.gb.gq
    public void gb(long j) {
        this.jK = j;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.jK.gb.gq
    public void pFY(byte b) {
        this.gq = b;
    }

    private ax() {
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.jK.gb.gq
    public void ax(long j) {
        this.Czi = j;
    }
}
