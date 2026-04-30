package com.bytedance.sdk.openadsdk.mediation.gq.Czi;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class gb {
    private long ax;
    private String gb;
    private String pFY;

    public long gb() {
        return this.ax;
    }

    public String toString() {
        return "AdnLoadFailShowBean{slotId='" + this.gb + "', adnName='" + this.pFY + "', effectiveTime=" + this.ax + AbstractJsonLexerKt.END_OBJ;
    }

    public gb(String str, String str2, long j) {
        this.gb = str2;
        this.pFY = str;
        this.ax = j;
    }
}
