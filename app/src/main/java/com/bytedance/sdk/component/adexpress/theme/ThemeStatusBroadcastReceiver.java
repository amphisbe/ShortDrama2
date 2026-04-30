package com.bytedance.sdk.component.adexpress.theme;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class ThemeStatusBroadcastReceiver extends BroadcastReceiver {
    private WeakReference<gb> gb;

    public void gb(gb gbVar) {
        this.gb = new WeakReference<>(gbVar);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        int intExtra = intent.getIntExtra("theme_status_change", 0);
        WeakReference<gb> weakReference = this.gb;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.gb.get().onThemeChanged(intExtra);
    }
}
