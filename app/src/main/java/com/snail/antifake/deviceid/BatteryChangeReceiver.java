package com.snail.antifake.deviceid;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.applovin.sdk.AppLovinEventTypes;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class BatteryChangeReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public boolean f29332IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int f29333ILil;

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        int intExtra = intent.getIntExtra("status", 0);
        this.f29333ILil = intent.getIntExtra(AppLovinEventTypes.USER_COMPLETED_LEVEL, 0);
        if (intExtra != 1 && intExtra != 2) {
            if (intExtra == 3 || intExtra == 4) {
                this.f29332IL1Iii = false;
                return;
            } else if (intExtra != 5) {
                return;
            }
        }
        this.f29332IL1Iii = true;
    }
}
