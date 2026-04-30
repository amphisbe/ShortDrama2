package com.bytedance.sdk.openadsdk.mediation.adapter;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public interface PAGMAdLoadCallback<PAGMediationAdT> {
    void onFailure(@NonNull PAGMErrorModel pAGMErrorModel);

    void onSuccess(PAGMediationAdT pagmediationadt);
}
