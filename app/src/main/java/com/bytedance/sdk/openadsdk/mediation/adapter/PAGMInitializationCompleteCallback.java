package com.bytedance.sdk.openadsdk.mediation.adapter;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public interface PAGMInitializationCompleteCallback {
    void onInitializationFailed(@NonNull PAGMErrorModel pAGMErrorModel);

    void onInitializationSucceeded();
}
