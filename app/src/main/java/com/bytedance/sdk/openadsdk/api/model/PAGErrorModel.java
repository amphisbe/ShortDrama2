package com.bytedance.sdk.openadsdk.api.model;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class PAGErrorModel {
    private final int gb;
    private final String pFY;

    public int getErrorCode() {
        return this.gb;
    }

    public String getErrorMessage() {
        return this.pFY;
    }

    public PAGErrorModel(int i, String str) {
        this.gb = i;
        this.pFY = str;
    }
}
