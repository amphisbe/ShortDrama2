package com.bytedance.sdk.openadsdk.mediation.adapter;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class PAGMErrorModel {
    private final int gb;
    private final String pFY;

    public int getErrorCode() {
        return this.gb;
    }

    public String getErrorMessage() {
        return this.pFY;
    }

    public PAGMErrorModel(int i, String str) {
        this.gb = i;
        this.pFY = str;
    }
}
