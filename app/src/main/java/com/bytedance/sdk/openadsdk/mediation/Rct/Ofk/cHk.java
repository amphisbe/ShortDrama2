package com.bytedance.sdk.openadsdk.mediation.Rct.Ofk;

import com.bytedance.sdk.openadsdk.api.PAGMUserInfoForSegment;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class cHk {
    public static int ax = 2;
    public static int cHk = 5;
    public static int gb = 0;
    public static int gq = 3;
    public static int jK = 4;
    public static int pFY = 1;
    private String Czi;
    private com.bytedance.sdk.openadsdk.mediation.pFY.gb LQ;
    private String Ofk;
    private int id = 0;

    public String gb() {
        return this.Czi;
    }

    public cHk(String str) {
        this.Czi = "0.0.0.0";
        this.Ofk = "0.0.0.0";
        PAGMAdapter pAGMAdapterGb = com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.ax.gb().gb(str);
        pAGMAdapterGb = pAGMAdapterGb == null ? com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.ax.gb().pFY(str) : pAGMAdapterGb;
        if (pAGMAdapterGb == null) {
            return;
        }
        try {
            this.Czi = pAGMAdapterGb.getSDKVersionInfo();
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.pFY(PAGMUserInfoForSegment.TAG, "getSDKVersionInfo error", th);
        }
        try {
            this.Ofk = pAGMAdapterGb.getAdapterVersion();
        } catch (Throwable th2) {
            com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.pFY(PAGMUserInfoForSegment.TAG, "getAdapterVersion error", th2);
        }
    }

    public int ax() {
        return this.id;
    }

    public void gb(int i) {
        this.id = i;
    }

    public com.bytedance.sdk.openadsdk.mediation.pFY.gb gq() {
        return this.LQ;
    }

    public String pFY() {
        return this.Ofk;
    }

    public void gb(int i, com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar) {
        this.id = i;
        this.LQ = gbVar;
    }
}
