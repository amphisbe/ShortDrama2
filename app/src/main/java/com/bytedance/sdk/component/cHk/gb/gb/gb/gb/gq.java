package com.bytedance.sdk.component.cHk.gb.gb.gb.gb;

import android.content.Context;
import com.bytedance.sdk.component.cHk.gb.Ofk;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class gq extends gb {
    @Override // com.bytedance.sdk.component.cHk.gb.gb.gb.gb.gb
    public byte ax() {
        return (byte) 1;
    }

    @Override // com.bytedance.sdk.component.cHk.gb.gb.gb.gb.gb
    public byte gq() {
        return (byte) 0;
    }

    public static String ax(String str) {
        return "CREATE TABLE IF NOT EXISTS " + str + " (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0 , encrypt INTEGER default 0)";
    }

    public gq(Context context, com.bytedance.sdk.component.cHk.gb.gq.pFY.gb gbVar) {
        super(context, gbVar);
    }

    @Override // com.bytedance.sdk.component.cHk.gb.gb.gb.gb.ax
    public long cHk() {
        return com.bytedance.sdk.component.cHk.gb.Czi.gb.pFY();
    }

    @Override // com.bytedance.sdk.component.cHk.gb.gb.gb.gb.gb, com.bytedance.sdk.component.cHk.gb.gb.gb.gb.ax
    public String pFY() {
        com.bytedance.sdk.component.cHk.gb.gb.jK jKVarGq = Ofk.Czi().gq();
        if (jKVarGq != null) {
            return jKVarGq.gb();
        }
        return null;
    }
}
