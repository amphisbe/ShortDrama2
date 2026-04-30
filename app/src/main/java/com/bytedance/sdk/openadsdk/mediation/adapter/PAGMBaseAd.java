package com.bytedance.sdk.openadsdk.mediation.adapter;

import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class PAGMBaseAd {
    private JSONObject ax;
    private double gb;
    private String pFY;

    public enum AdIsReadyStatus {
        ADN_NO_READY_API,
        AD_IS_READY,
        AD_IS_NOT_READY
    }

    public String getReqId() {
        return null;
    }

    public boolean isAdnPreload() {
        return false;
    }

    public JSONObject getAdnEventExtra() {
        return this.ax;
    }

    public double getClientBiddingCpm() {
        return this.gb;
    }

    public Map<String, Object> getMediaExtraInfo() {
        return new HashMap();
    }

    public String getSubAdnName() {
        return this.pFY;
    }

    public AdIsReadyStatus isReadyStatus() {
        return AdIsReadyStatus.ADN_NO_READY_API;
    }

    public void setAdnEventExtra(JSONObject jSONObject) {
        this.ax = jSONObject;
    }

    public void setClientBiddingCpm(double d) {
        this.gb = d;
    }

    public void setCpm(double d) {
        this.gb = d;
    }

    public void setSubAdnName(String str) {
        this.pFY = str;
    }
}
