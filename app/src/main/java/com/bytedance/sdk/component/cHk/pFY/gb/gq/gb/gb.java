package com.bytedance.sdk.component.cHk.pFY.gb.gq.gb;

import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class gb implements com.bytedance.sdk.component.cHk.pFY.gb.gq.gb {
    private long Czi;
    private String Is;
    private byte LQ;
    private String Ofk;
    private int Rct;
    private byte ax;
    private long cHk;
    protected JSONObject gb;
    private byte gq;
    private String id;
    private long jK;
    private pFY pFY;

    public gb(String str, JSONObject jSONObject) {
        this.id = str;
        this.gb = jSONObject;
    }

    @Override // com.bytedance.sdk.component.cHk.pFY.gb.gq.gb
    public synchronized JSONObject Czi() {
        pFY pfy;
        try {
            if (this.gb == null && (pfy = this.pFY) != null) {
                this.gb = pfy.gb(Is());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.gb;
    }

    @Override // com.bytedance.sdk.component.cHk.pFY.gb.gq.gb
    public String ax() {
        return this.id;
    }

    @Override // com.bytedance.sdk.component.cHk.pFY.gb.gq.gb
    public pFY gb() {
        return this.pFY;
    }

    @Override // com.bytedance.sdk.component.cHk.pFY.gb.gq.gb
    public byte pFY() {
        return this.LQ;
    }

    public String Is() {
        return this.Is;
    }

    @Override // com.bytedance.sdk.component.cHk.pFY.gb.gq.gb
    public int LQ() {
        return this.Rct;
    }

    @Override // com.bytedance.sdk.component.cHk.pFY.gb.gq.gb
    public long Ofk() {
        return this.jK;
    }

    public String Rct() {
        return this.Ofk;
    }

    @Override // com.bytedance.sdk.component.cHk.pFY.gb.gq.gb
    public void ax(long j) {
        this.Czi = j;
    }

    @Override // com.bytedance.sdk.component.cHk.pFY.gb.gq.gb
    public String cHk() {
        if (TextUtils.isEmpty(this.id)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("localId", this.id);
            jSONObject.put("event", Czi());
            jSONObject.put("genTime", Rct());
            jSONObject.put("priority", (int) this.gq);
            jSONObject.put("type", (int) this.ax);
            jSONObject.put("channel", this.Rct);
        } catch (Throwable unused) {
        }
        return jSONObject.toString();
    }

    public void gb(byte b) {
        this.ax = b;
    }

    @Override // com.bytedance.sdk.component.cHk.pFY.gb.gq.gb
    public byte gq() {
        return this.ax;
    }

    @Override // com.bytedance.sdk.component.cHk.pFY.gb.gq.gb
    public long id() {
        return this.cHk;
    }

    @Override // com.bytedance.sdk.component.cHk.pFY.gb.gq.gb
    public byte jK() {
        return this.gq;
    }

    @Override // com.bytedance.sdk.component.cHk.pFY.gb.gq.gb
    public void pFY(long j) {
        this.cHk = j;
    }

    @Override // com.bytedance.sdk.component.cHk.pFY.gb.gq.gb
    public void gb(long j) {
        this.jK = j;
    }

    public void pFY(byte b) {
        this.gq = b;
    }

    private gb() {
    }

    public void gb(int i) {
        this.Rct = i;
    }
}
