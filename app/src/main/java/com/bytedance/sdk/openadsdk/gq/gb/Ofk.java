package com.bytedance.sdk.openadsdk.gq.gb;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class Ofk implements com.bytedance.sdk.component.cHk.gb.gb.jK {
    public static final Ofk gb = new Ofk();
    private volatile SQLiteDatabase pFY;

    @Override // com.bytedance.sdk.component.cHk.gb.gb.jK
    public String cHk() {
        return null;
    }

    @Override // com.bytedance.sdk.component.cHk.gb.gb.jK
    public SQLiteDatabase gb(Context context) {
        if (this.pFY == null) {
            synchronized (this) {
                try {
                    if (this.pFY == null) {
                        this.pFY = com.bytedance.sdk.openadsdk.core.jK.gb(context).gb().gb();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.pFY;
    }

    @Override // com.bytedance.sdk.component.cHk.gb.gb.jK
    public String ax() {
        return "adevent_applog";
    }

    @Override // com.bytedance.sdk.component.cHk.gb.gb.jK
    public String gq() {
        return "logstats";
    }

    @Override // com.bytedance.sdk.component.cHk.gb.gb.jK
    public String jK() {
        return "logstatsbatch";
    }

    @Override // com.bytedance.sdk.component.cHk.gb.gb.jK
    public String pFY() {
        return "adevent";
    }

    @Override // com.bytedance.sdk.component.cHk.gb.gb.jK
    public String gb() {
        return "loghighpriority";
    }
}
