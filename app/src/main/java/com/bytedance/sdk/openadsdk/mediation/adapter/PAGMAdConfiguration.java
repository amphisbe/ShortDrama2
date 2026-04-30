package com.bytedance.sdk.openadsdk.mediation.adapter;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class PAGMAdConfiguration {
    private final int Czi;
    private final int LQ;
    private final int Ofk;
    private final String ax;
    private final int cHk;
    private final Context gb;
    private final Bundle gq;
    private final int id;
    private final Bundle jK;
    private final Activity pFY;

    public Activity getActivity() {
        return this.pFY;
    }

    public String getBidResponse() {
        return this.ax;
    }

    public int getChildDirected() {
        return this.Ofk;
    }

    public Context getContext() {
        return this.gb;
    }

    public int getDoNotSell() {
        return this.Czi;
    }

    public int getGdprConsent() {
        return this.cHk;
    }

    public Bundle getMediationExtras() {
        return this.jK;
    }

    public int getMuteStatus() {
        return this.id;
    }

    public int getPAConsent() {
        return this.LQ;
    }

    public Bundle getServerParameters() {
        return this.gq;
    }

    public PAGMAdConfiguration(Context context, Activity activity, String str, Bundle bundle, Bundle bundle2, int i, int i2, int i3, int i4, int i5) {
        this.gb = context;
        this.pFY = activity;
        this.ax = str;
        this.gq = bundle;
        this.jK = bundle2;
        this.cHk = i;
        this.Czi = i2;
        this.Ofk = i3;
        this.LQ = i4;
        this.id = i5;
    }
}
