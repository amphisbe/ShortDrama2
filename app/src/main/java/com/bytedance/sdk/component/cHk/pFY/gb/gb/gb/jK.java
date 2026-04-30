package com.bytedance.sdk.component.cHk.pFY.gb.gb.gb;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class jK implements com.bytedance.sdk.component.cHk.pFY.gb.gb.jK {
    public static final jK gb = new jK();
    private volatile SQLiteDatabase pFY;

    @Override // com.bytedance.sdk.component.cHk.pFY.gb.gb.jK
    public String ax() {
        return null;
    }

    @Override // com.bytedance.sdk.component.cHk.pFY.gb.gb.jK
    public String cHk() {
        return null;
    }

    @Override // com.bytedance.sdk.component.cHk.pFY.gb.gb.jK
    public SQLiteDatabase gb(Context context) {
        if (this.pFY == null) {
            synchronized (this) {
                try {
                    if (this.pFY == null) {
                        this.pFY = new gq(context).getWritableDatabase();
                        com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gb("---------------DB CREATE  SUCCESS------------");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.pFY;
    }

    @Override // com.bytedance.sdk.component.cHk.pFY.gb.gb.jK
    public String gq() {
        return "logstats";
    }

    @Override // com.bytedance.sdk.component.cHk.pFY.gb.gb.jK
    public String jK() {
        return "logstatsbatch";
    }

    @Override // com.bytedance.sdk.component.cHk.pFY.gb.gb.jK
    public String pFY() {
        return "adevent";
    }

    @Override // com.bytedance.sdk.component.cHk.pFY.gb.gb.jK
    public String gb() {
        return "loghighpriority";
    }
}
