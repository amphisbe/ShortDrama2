package com.bumptech.glide.manager;

import android.content.Context;
import android.util.Log;
import androidx.core.content.ContextCompat;
import com.bumptech.glide.manager.ILil;

/* JADX INFO: renamed from: com.bumptech.glide.manager.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class lLi1LL implements I1I {
    @Override // com.bumptech.glide.manager.I1I
    public ILil IL1Iii(Context context, ILil.IL1Iii iL1Iii) {
        boolean z = ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_NETWORK_STATE") == 0;
        Log.isLoggable("ConnectivityMonitor", 3);
        return z ? new IL(context, iL1Iii) : new C1842ILl();
    }
}
