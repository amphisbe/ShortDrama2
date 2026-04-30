package com.bytedance.sdk.openadsdk.utils;

import android.content.Intent;
import android.content.IntentFilter;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.applovin.sdk.AppLovinEventTypes;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class Czi {
    private static long ax = 0;
    static int gb = -1;
    static float pFY;

    private static void gb(Intent intent) {
        if (intent.getIntExtra("status", -1) == 2) {
            gb = 1;
        } else {
            gb = 0;
        }
        pFY = (intent.getIntExtra(AppLovinEventTypes.USER_COMPLETED_LEVEL, -1) * 100) / intent.getIntExtra("scale", -1);
    }

    public static class gb {
        public final int gb;
        public final float pFY;

        public gb(int i, float f) {
            this.gb = i;
            this.pFY = f;
        }
    }

    @NonNull
    public static gb gb() {
        if (ax == 0 || SystemClock.elapsedRealtime() - ax > 60000) {
            Intent intentRegisterReceiver = com.bytedance.sdk.openadsdk.core.ZMn.gb().registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            "obtainCurrentState: registerReceiver result is ".concat(String.valueOf(intentRegisterReceiver));
            if (intentRegisterReceiver != null) {
                gb(intentRegisterReceiver);
                ax = SystemClock.elapsedRealtime();
            }
        }
        return new gb(gb, pFY);
    }
}
