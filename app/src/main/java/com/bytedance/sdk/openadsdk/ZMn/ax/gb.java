package com.bytedance.sdk.openadsdk.ZMn.ax;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class gb {
    private final SharedPreferences gb;

    public long gb() {
        return this.gb.getLong("last_upload_time", 0L);
    }

    public void gb(long j) {
        SharedPreferences.Editor editorEdit = this.gb.edit();
        editorEdit.putLong("last_upload_time", j);
        editorEdit.apply();
    }

    public gb(Context context) {
        this.gb = context.getSharedPreferences("pag_monitor_record", 0);
    }
}
