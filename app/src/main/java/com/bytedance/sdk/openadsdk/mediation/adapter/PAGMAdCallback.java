package com.bytedance.sdk.openadsdk.mediation.adapter;

import androidx.annotation.NonNull;
import java.util.HashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public interface PAGMAdCallback {
    void onAdClicked();

    void onAdDismissed();

    void onAdReturnRevenue(HashMap<String, String> map);

    void onAdShowFailed(@NonNull PAGMErrorModel pAGMErrorModel);

    void onAdShowed();
}
