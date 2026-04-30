package com.bytedance.sdk.openadsdk.mediation.jK.gb.gb;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.bytedance.sdk.component.cHk.pFY.gb.gb.jK;
import com.bytedance.sdk.openadsdk.mediation.Ofk.gb.Czi;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class gb implements jK {
    public static final gb gb = new gb();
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
                        this.pFY = Czi.gb(context).gb().gb();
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
        return null;
    }

    @Override // com.bytedance.sdk.component.cHk.pFY.gb.gb.jK
    public String jK() {
        return null;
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
