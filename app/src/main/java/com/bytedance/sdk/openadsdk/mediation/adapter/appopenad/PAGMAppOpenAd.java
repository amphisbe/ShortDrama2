package com.bytedance.sdk.openadsdk.mediation.adapter.appopenad;

import android.app.Activity;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMBaseAd;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class PAGMAppOpenAd extends PAGMBaseAd {

    @Nullable
    public PAGMAppOpenAdCallback pagmAppOpenAdCallback;

    public abstract void showAd(Activity activity, Map<String, Object> map);
}
