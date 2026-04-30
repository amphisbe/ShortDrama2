package com.bytedance.sdk.component.cHk.pFY.gb.gb.gb.gb;

import android.content.Context;
import com.bytedance.sdk.component.cHk.pFY.gb.Ofk;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class cHk extends Czi {
    @Override // com.bytedance.sdk.component.cHk.pFY.gb.gb.gb.gb.Czi
    public byte ax() {
        return (byte) 3;
    }

    @Override // com.bytedance.sdk.component.cHk.pFY.gb.gb.gb.gb.Czi
    public byte gb() {
        return (byte) 1;
    }

    public static String gb(String str) {
        return "CREATE TABLE IF NOT EXISTS " + str + " (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0 , encrypt INTEGER default 0)";
    }

    public cHk(Context context, com.bytedance.sdk.component.cHk.pFY.gb.gq.pFY.gb gbVar) {
        super(context, gbVar);
    }

    @Override // com.bytedance.sdk.component.cHk.pFY.gb.gb.gb.gb.Czi, com.bytedance.sdk.component.cHk.pFY.gb.gb.gb.gb.ax
    public String pFY() {
        return Ofk.Czi().gq().jK();
    }
}
