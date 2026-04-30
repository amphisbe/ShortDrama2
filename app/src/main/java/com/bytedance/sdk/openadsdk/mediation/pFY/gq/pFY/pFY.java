package com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY;

import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.mediation.Is.kf;
import com.bytedance.sdk.openadsdk.mediation.pFY.cHk;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class pFY {
    private int Czi;
    private int LQ;
    private boolean Ofk;
    private boolean ax;
    private String cHk;
    protected Map<String, Object> gb;
    private float gq;
    private String id;
    private boolean jK;
    protected Map<String, String> pFY;

    public static abstract class gb {
        protected boolean Czi;
        protected String Ofk;
        protected boolean ax;
        protected boolean gb;
        protected Map<String, String> id;
        protected String jK;
        protected float pFY;
        protected Map<String, Object> gq = new HashMap();
        protected int cHk = 0;
    }

    public void gb(String str) {
        this.LQ = kf.gb(str);
    }

    public boolean Czi() {
        return this.ax;
    }

    public com.bytedance.sdk.openadsdk.mediation.pFY.jK Db() {
        com.bytedance.sdk.openadsdk.mediation.pFY.jK jKVar = new com.bytedance.sdk.openadsdk.mediation.pFY.jK();
        if (LQ() != null && LQ().size() > 0) {
            jKVar.gb().putAll(LQ());
        }
        return jKVar;
    }

    public String Is() {
        return this.cHk;
    }

    @Nullable
    public Map<String, Object> LQ() {
        return this.gb;
    }

    public float Ofk() {
        return this.gq;
    }

    public int Rct() {
        return this.Czi;
    }

    public String cHk() {
        return this.id;
    }

    public com.bytedance.sdk.openadsdk.mediation.pFY.cHk gb(boolean z) {
        cHk.gb gbVar = new cHk.gb();
        gbVar.gb(Czi());
        gbVar.gb(Ofk());
        gbVar.pFY(id());
        return gbVar.gb();
    }

    public boolean id() {
        return this.jK;
    }

    public boolean jK() {
        return this.Ofk;
    }

    @Nullable
    public Map<String, String> pn() {
        return this.pFY;
    }

    public pFY(gb gbVar) {
        this.ax = gbVar.gb;
        float f = gbVar.pFY;
        if (f > 1.0f) {
            gbVar.pFY = 1.0f;
        } else if (f < 0.0f) {
            gbVar.pFY = 0.0f;
        }
        this.gq = gbVar.pFY;
        this.jK = gbVar.ax;
        this.gb = gbVar.gq;
        this.cHk = gbVar.jK;
        this.Czi = gbVar.cHk;
        this.Ofk = gbVar.Czi;
        this.id = gbVar.Ofk;
        this.pFY = gbVar.id;
    }
}
