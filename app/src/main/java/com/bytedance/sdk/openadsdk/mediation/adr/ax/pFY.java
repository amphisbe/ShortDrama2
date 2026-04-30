package com.bytedance.sdk.openadsdk.mediation.adr.ax;

import android.text.TextUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class pFY {
    public String gb = "";
    public String pFY = "";

    public boolean gb() {
        return (TextUtils.isEmpty(this.gb) || TextUtils.isEmpty(this.pFY)) ? false : true;
    }

    public pFY gb(String str) {
        this.gb = str;
        return this;
    }

    public pFY pFY(String str) {
        this.pFY = str;
        return this;
    }
}
