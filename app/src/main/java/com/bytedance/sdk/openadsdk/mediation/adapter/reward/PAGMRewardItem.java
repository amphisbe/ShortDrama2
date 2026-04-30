package com.bytedance.sdk.openadsdk.mediation.adapter.reward;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class PAGMRewardItem {
    private int gb;
    private String pFY;

    public int getRewardAmount() {
        return this.gb;
    }

    public String getRewardName() {
        return this.pFY;
    }

    public PAGMRewardItem(int i, String str) {
        this.gb = i;
        this.pFY = str;
    }
}
