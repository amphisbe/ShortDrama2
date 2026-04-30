package com.bytedance.sdk.openadsdk.mediation.adapter;

import android.content.Context;
import android.os.Bundle;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class PAGMInitConfiguration {
    private final boolean Czi;
    private final int Ofk;
    private final Bundle ax;
    private final int cHk;
    private final Context gb;
    private final int gq;
    private final int jK;
    private final Bundle pFY;

    public int getChildDirected() {
        return this.cHk;
    }

    public Context getContext() {
        return this.gb;
    }

    public int getDoNotSell() {
        return this.jK;
    }

    public int getGdprConsent() {
        return this.gq;
    }

    public Bundle getMediationExtras() {
        return this.ax;
    }

    public int getPaConsent() {
        return this.Ofk;
    }

    public Bundle getServerParameters() {
        return this.pFY;
    }

    public boolean isDebug() {
        return this.Czi;
    }

    public PAGMInitConfiguration(Context context, Bundle bundle, Bundle bundle2, int i, int i2, int i3, int i4, boolean z) {
        this.gb = context;
        this.pFY = bundle;
        this.ax = bundle2;
        this.gq = i;
        this.jK = i2;
        this.cHk = i3;
        this.Ofk = i4;
        this.Czi = z;
    }
}
