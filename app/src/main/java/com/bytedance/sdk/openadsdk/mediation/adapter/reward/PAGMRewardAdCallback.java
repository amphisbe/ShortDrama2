package com.bytedance.sdk.openadsdk.mediation.adapter.reward;

import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMErrorModel;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public interface PAGMRewardAdCallback extends PAGMAdCallback {
    void onUserEarnedReward(@NonNull PAGMRewardItem pAGMRewardItem);

    void onUserEarnedRewardFail(@NonNull PAGMErrorModel pAGMErrorModel);
}
