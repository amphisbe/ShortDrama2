package com.bytedance.sdk.openadsdk.api.reward;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class PAGRewardItem {
    private final int gb;
    private final String pFY;

    public int getRewardAmount() {
        return this.gb;
    }

    public String getRewardName() {
        return this.pFY;
    }

    public PAGRewardItem(int i, String str) {
        this.gb = i;
        this.pFY = str;
    }
}
