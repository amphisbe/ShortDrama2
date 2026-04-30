package com.bytedance.sdk.openadsdk.mediation.Ofk;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class jK {
    public final String ax;
    public final boolean gb;
    public final boolean gq;
    public final int pFY;

    public String toString() {
        return "AdEventUploadResult{mSuccess=" + this.gb + ", mStatusCode=" + this.pFY + ", mMsg='" + this.ax + "', mIsDataError=" + this.gq + AbstractJsonLexerKt.END_OBJ;
    }

    public jK(boolean z, int i, String str, boolean z2) {
        this.gb = z;
        this.pFY = i;
        this.ax = str;
        this.gq = z2;
    }
}
