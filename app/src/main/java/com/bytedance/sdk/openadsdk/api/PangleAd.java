package com.bytedance.sdk.openadsdk.api;

import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.api.model.PAGRevenueInfo;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public interface PangleAd {
    Object getExtraInfo(String str);

    Map<String, Object> getMediaExtraInfo();

    @Nullable
    PAGRevenueInfo getPAGRevenueInfo();

    boolean isReady();
}
