package com.luck.picture.lib.service;

import LIIiL.lIiI;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import androidx.browser.trusted.IiL;
import androidx.core.app.NotificationCompat;
import androidx.media3.common.util.LlLI1;
import com.luck.picture.lib.R$drawable;
import com.luck.picture.lib.R$string;
import p026I1L.IL;
import p026I1L.iILLL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class ForegroundService extends Service {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public static final String f7996ill = "com.luck.picture.lib." + ForegroundService.class.getName();

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public static boolean f7997 = false;

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onDestroy() {
        f7997 = false;
        stopForeground(true);
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        f7997 = true;
        return super.onStartCommand(intent, i, i2);
    }

    public static void I1I(Context context, boolean z) {
        try {
            if (f7997 || !z) {
                return;
            }
            Intent intent = new Intent(context, (Class<?>) ForegroundService.class);
            if (lIiI.m1925IL()) {
                context.startForegroundService(intent);
            } else {
                context.startService(intent);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static void m7290IL(Context context) {
        try {
            if (f7997) {
                context.stopService(new Intent(context, (Class<?>) ForegroundService.class));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final Notification IL1Iii() {
        int i;
        int i2;
        if (lIiI.IL1Iii()) {
            i = 4;
        } else {
            i = 0;
        }
        if (lIiI.m1925IL()) {
            LlLI1.IL1Iii();
            NotificationChannel notificationChannelIL1Iii = IiL.IL1Iii(f7996ill, "com.luck.picture.lib", i);
            notificationChannelIL1Iii.setLightColor(-16776961);
            notificationChannelIL1Iii.canBypassDnd();
            notificationChannelIL1Iii.setBypassDnd(true);
            notificationChannelIL1Iii.setLockscreenVisibility(0);
            ((NotificationManager) getSystemService("notification")).createNotificationChannel(notificationChannelIL1Iii);
        }
        if (iILLL1.I1I().m1103IL().f21862IL1Iii == IL.ILil()) {
            i2 = R$string.ps_use_sound;
        } else {
            i2 = R$string.ps_use_camera;
        }
        return new NotificationCompat.Builder(this, f7996ill).setSmallIcon(R$drawable.ps_ic_trans_1px).setContentTitle(ILil()).setContentText(getString(i2)).setOngoing(true).build();
    }

    public final String ILil() {
        try {
            return getPackageManager().getPackageInfo(getPackageName(), 0).applicationInfo.loadLabel(getPackageManager()).toString();
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        startForeground(1, IL1Iii());
    }
}
