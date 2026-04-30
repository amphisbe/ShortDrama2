package com.bytedance.sdk.openadsdk.mediation.gq.Czi;

import android.text.TextUtils;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class id extends gq {
    private String Czi;
    private long Ofk;
    private long cHk;

    public id(String str, String str2, String str3, String str4, int i, String str5, String str6) {
        super(str, str2, str3, str4, i);
        this.Ofk = 0L;
        this.cHk = 0L;
        try {
            this.cHk = Long.parseLong(str5);
        } catch (Exception unused) {
        }
        this.Czi = str6;
    }

    public long Db() {
        return this.Ofk;
    }

    public long Is() {
        return this.cHk;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.gq.Czi.gq
    public boolean Ofk() {
        return (TextUtils.isEmpty(this.Czi) || this.cHk == 0) ? false : true;
    }

    public String Rct() {
        return this.Czi;
    }

    public void gb(long j) {
        this.Ofk = j;
    }

    public boolean pn() {
        return this.Ofk != 0;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.gq.Czi.gq
    public String toString() {
        return "BaseIntervalBean{waterfallId='" + this.gb + "', showRulesVersion='" + this.ax + "', timingMode=" + this.jK + AbstractJsonLexerKt.END_OBJ + "IntervalPacingBean{pacing=" + this.cHk + ", pacingRuleId='" + this.Czi + "', effectiveTime=" + this.Ofk + AbstractJsonLexerKt.END_OBJ;
    }

    public id(String str, String str2, String str3, String str4, int i, String str5, String str6, String str7) {
        this(str, str2, str3, str4, i, str5, str6);
        this.Ofk = 0L;
        try {
            this.Ofk = Long.parseLong(str7);
        } catch (Exception unused) {
        }
    }
}
