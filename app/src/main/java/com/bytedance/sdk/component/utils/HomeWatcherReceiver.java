package com.bytedance.sdk.component.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class HomeWatcherReceiver extends BroadcastReceiver {
    private gb gb;

    public interface gb {
        void gb();

        void pFY();
    }

    public void gb(gb gbVar) {
        this.gb = gbVar;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        try {
            String action = intent.getAction();
            "onReceive: action: ".concat(String.valueOf(action));
            if ("android.intent.action.CLOSE_SYSTEM_DIALOGS".equals(action)) {
                String stringExtra = intent.getStringExtra("reason");
                "reason: ".concat(String.valueOf(stringExtra));
                if ("homekey".equals(stringExtra)) {
                    gb gbVar = this.gb;
                    if (gbVar != null) {
                        gbVar.gb();
                        return;
                    }
                    return;
                }
                if (!"recentapps".equals(stringExtra)) {
                    "assist".equals(stringExtra);
                    return;
                }
                gb gbVar2 = this.gb;
                if (gbVar2 != null) {
                    gbVar2.pFY();
                }
            }
        } catch (Throwable unused) {
        }
    }
}
