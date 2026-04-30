package com.bytedance.sdk.openadsdk.mediation.adapter.banner;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdConfiguration;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class PAGMBannerAdConfiguration extends PAGMAdConfiguration {
    private final PAGMBannerSize gb;

    public PAGMBannerAdConfiguration(Context context, Activity activity, String str, Bundle bundle, Bundle bundle2, int i, int i2, int i3, int i4, PAGMBannerSize pAGMBannerSize, int i5) {
        super(context, activity, str, bundle, bundle2, i, i2, i3, i4, i5);
        this.gb = pAGMBannerSize;
    }

    public PAGMBannerSize getPagBannerSize() {
        return this.gb;
    }
}
