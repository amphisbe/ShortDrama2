package com.google.android.gms.internal.cast;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class zzdx extends ContextCompat {
    @Nullable
    @Deprecated
    public static Intent zza(Context context, @Nullable BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        int i;
        if (zzdw.zza()) {
            if (true != zzdw.zza()) {
                i = 0;
            } else {
                i = 2;
            }
            return context.registerReceiver(broadcastReceiver, intentFilter, i);
        }
        return context.registerReceiver(broadcastReceiver, intentFilter);
    }
}
