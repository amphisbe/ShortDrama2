package com.bytedance.sdk.openadsdk.mediation.adapter.rtb;

import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMErrorModel;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public interface PAGMRtbCallback {
    void onFailure(@NonNull PAGMErrorModel pAGMErrorModel);

    void onSuccess(String str);
}
