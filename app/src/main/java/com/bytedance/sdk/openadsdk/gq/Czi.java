package com.bytedance.sdk.openadsdk.gq;

import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class Czi {
    private long ax;
    private long gb;
    private long gq;
    private long jK;
    private long pFY;

    public void gb(long j) {
        if (this.gb <= 0) {
            this.gb = j;
        }
    }

    public void pFY(long j) {
        if (this.pFY <= 0) {
            this.pFY = j;
        }
    }

    public void ax(long j) {
        if (this.ax <= 0) {
            this.ax = j;
        }
    }

    public void gq(long j) {
        if (this.gq <= 0) {
            this.gq = j;
        }
    }

    public void jK(long j) {
        if (this.jK <= 0) {
            this.jK = j;
        }
    }

    public boolean gb() {
        return this.gb > 0;
    }

    public JSONObject pFY() {
        return gb((JSONObject) null);
    }

    public void gb(long j, float f) {
        if (f > 0.0f) {
            gb(j);
        }
        double d = f;
        if (d >= 0.25d) {
            gb(j);
            pFY(j);
        }
        if (d >= 0.5d) {
            gb(j);
            pFY(j);
            ax(j);
        }
        if (d >= 0.75d) {
            gb(j);
            pFY(j);
            ax(j);
            gq(j);
        }
        if (f >= 1.0f) {
            gb(j);
            pFY(j);
            ax(j);
            gq(j);
            jK(j);
        }
    }

    public JSONObject gb(JSONObject jSONObject) {
        if (jSONObject == null) {
            try {
                jSONObject = new JSONObject();
            } catch (Exception unused) {
            }
        }
        long j = this.gb;
        if (j > 0) {
            jSONObject.put("show_start", j);
            long j2 = this.pFY;
            if (j2 > 0) {
                jSONObject.put("show_firstQuartile", j2);
                long j3 = this.ax;
                if (j3 > 0) {
                    jSONObject.put("show_mid", j3);
                    long j4 = this.gq;
                    if (j4 > 0) {
                        jSONObject.put("show_thirdQuartile", j4);
                        long j5 = this.jK;
                        if (j5 > 0) {
                            jSONObject.put("show_full", j5);
                        }
                    }
                }
            }
        }
        return jSONObject;
    }
}
