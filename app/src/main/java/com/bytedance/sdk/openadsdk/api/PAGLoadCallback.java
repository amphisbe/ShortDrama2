package com.bytedance.sdk.openadsdk.api;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.api.model.PAGErrorModel;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public interface PAGLoadCallback<Ad> {
    @MainThread
    void onAdLoaded(Ad ad);

    @MainThread
    void onError(@NonNull PAGErrorModel pAGErrorModel);
}
