package com.google.android.exoplayer2;

import android.content.Context;
import android.os.PowerManager;
import com.google.android.exoplayer2.util.Log;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class Li1l {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public boolean f25356I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final PowerManager f25357IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public PowerManager.WakeLock f25358ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean f5090IL;

    public final void I1I() {
        PowerManager.WakeLock wakeLock = this.f25358ILil;
        if (wakeLock == null) {
            return;
        }
        if (this.f25356I1I && this.f5090IL) {
            wakeLock.acquire();
        } else {
            wakeLock.release();
        }
    }

    public void IL1Iii(boolean z) {
        if (z && this.f25358ILil == null) {
            PowerManager powerManager = this.f25357IL1Iii;
            if (powerManager == null) {
                Log.w("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
                return;
            } else {
                PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, "ExoPlayer:WakeLockManager");
                this.f25358ILil = wakeLockNewWakeLock;
                wakeLockNewWakeLock.setReferenceCounted(false);
            }
        }
        this.f25356I1I = z;
        I1I();
    }

    public void ILil(boolean z) {
        this.f5090IL = z;
        I1I();
    }

    public Li1l(Context context) {
        this.f25357IL1Iii = (PowerManager) context.getApplicationContext().getSystemService("power");
    }
}
