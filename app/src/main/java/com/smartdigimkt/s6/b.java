package com.smartdigimkt.s6;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class b {
    private static volatile b b;
    Context a;

    public static b a(Context context) {
        if (b == null) {
            synchronized (b.class) {
                try {
                    if (b == null) {
                        b = new b(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return b;
    }

    private b(Context context) {
        this.a = context;
    }

    public void a(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        try {
            try {
                LocalBroadcastManager.getInstance(this.a).registerReceiver(broadcastReceiver, intentFilter);
            } catch (Throwable unused) {
                LocalBroadcastManager.getInstance(this.a).registerReceiver(broadcastReceiver, intentFilter);
            }
        } catch (Throwable unused2) {
        }
    }

    public void a(BroadcastReceiver broadcastReceiver) {
        try {
            try {
                LocalBroadcastManager.getInstance(this.a).unregisterReceiver(broadcastReceiver);
            } catch (Throwable unused) {
                LocalBroadcastManager.getInstance(this.a).unregisterReceiver(broadcastReceiver);
            }
        } catch (Throwable unused2) {
        }
    }

    public void a(Intent intent) {
        try {
            try {
                LocalBroadcastManager.getInstance(this.a).sendBroadcast(intent);
            } catch (Throwable unused) {
                LocalBroadcastManager.getInstance(this.a).sendBroadcast(intent);
            }
        } catch (Throwable unused2) {
        }
    }
}
