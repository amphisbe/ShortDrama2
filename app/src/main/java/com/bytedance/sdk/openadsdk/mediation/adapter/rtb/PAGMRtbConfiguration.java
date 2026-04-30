package com.bytedance.sdk.openadsdk.mediation.adapter.rtb;

import android.content.Context;
import android.os.Bundle;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class PAGMRtbConfiguration {
    private final Bundle ax;
    private final Context gb;
    private final Bundle pFY;

    public Context getContext() {
        return this.gb;
    }

    public Bundle getMediationExtras() {
        return this.ax;
    }

    public Bundle getServerParameters() {
        return this.pFY;
    }

    public PAGMRtbConfiguration(Context context, Bundle bundle, Bundle bundle2) {
        this.gb = context;
        this.pFY = bundle;
        this.ax = bundle2;
    }
}
