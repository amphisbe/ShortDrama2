package io.adjoe.sdk.internal;

import android.app.Service;
import android.content.ComponentName;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.os.Binder;
import android.os.Build;
import android.os.IBinder;
import androidx.annotation.RestrictTo;
import androidx.core.content.ContextCompat;
import io.adjoe.sdk.Playtime;
import p034Il.iIlL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class DeviceStatusService extends Service {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public DeviceStatusTracker f15903ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public IL1Iii f15904;

    public static class IL1Iii extends Binder {
    }

    public static class ILil implements ServiceConnection {
        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            iIlL1.ILil("Adjoe Service Connected");
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            iIlL1.m1227Ll1(Playtime.TAG, "Adjoe Service Disconnected");
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.f15904;
    }

    @Override // android.app.Service
    public final void onCreate() {
        this.f15904 = new IL1Iii();
        try {
            IntentFilter intentFilter = new IntentFilter();
            int i = Build.VERSION.SDK_INT;
            intentFilter.addAction("android.intent.action.DREAMING_STARTED");
            intentFilter.addAction("android.intent.action.DREAMING_STOPPED");
            if (i >= 26) {
                intentFilter.addAction("android.intent.action.USER_PRESENT");
            }
            if (intentFilter.countActions() > 0) {
                this.f15903ill = new DeviceStatusTracker();
                ContextCompat.registerReceiver(getApplicationContext(), this.f15903ill, intentFilter, 4);
                iIlL1.m1228L11I(Playtime.TAG, "Registered DeviceStatusTracker Intent Receiver");
            }
        } catch (Exception e) {
            iIlL1.m1230lLi1LL("Pokemon", e);
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        try {
            llI.f30634ILil.IL1Iii(getApplicationContext()).m10916lLi1LL("o", Boolean.FALSE);
            DeviceStatusTracker deviceStatusTracker = this.f15903ill;
            if (deviceStatusTracker != null) {
                unregisterReceiver(deviceStatusTracker);
            }
        } catch (Exception e) {
            iIlL1.m1230lLi1LL("Pokemon", e);
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        super.onStartCommand(intent, i, i2);
        return 1;
    }
}
