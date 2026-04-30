package com.google.android.gms.internal.p086firebaseauthapi;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class zzc extends ContextCompat {
    @Nullable
    @Deprecated
    public static Intent zza(Context context, @Nullable BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        int i;
        if (zza.zza()) {
            if (zza.zza()) {
                i = 2;
            } else {
                i = 0;
            }
            return context.registerReceiver(broadcastReceiver, intentFilter, i);
        }
        return context.registerReceiver(broadcastReceiver, intentFilter);
    }
}
