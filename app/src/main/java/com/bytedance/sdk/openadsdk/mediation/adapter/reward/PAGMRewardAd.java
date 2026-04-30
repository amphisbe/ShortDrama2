package com.bytedance.sdk.openadsdk.mediation.adapter.reward;

import android.app.Activity;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMBaseAd;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class PAGMRewardAd extends PAGMBaseAd {

    @Nullable
    public PAGMRewardAdCallback pagmRewardAdCallback;

    public abstract void showAd(Activity activity, Map<String, Object> map);
}
