package com.google.android.exoplayer2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Handler;
import androidx.mediarouter.media.SystemMediaRouteProvider;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class StreamVolumeManager {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final Listener f25386I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Context f25387IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Handler f25388ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public ILil f25389Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final AudioManager f5130IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public boolean f5131IiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int f5132iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public int f5133lLi1LL;

    public final class ILil extends BroadcastReceiver {
        public ILil() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Handler handler = StreamVolumeManager.this.f25388ILil;
            final StreamVolumeManager streamVolumeManager = StreamVolumeManager.this;
            handler.post(new Runnable() { // from class: com.google.android.exoplayer2.丨ili丨
                @Override // java.lang.Runnable
                public final void run() {
                    streamVolumeManager.Lil();
                }
            });
        }
    }

    public interface Listener {
        void onStreamTypeChanged(int i);

        void onStreamVolumeChanged(int i, boolean z);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static boolean m4706lLi1LL(AudioManager audioManager, int i) {
        return Util.SDK_INT >= 23 ? audioManager.isStreamMute(i) : m4705IiL(audioManager, i) == 0;
    }

    public void I1I() {
        if (this.f5132iILLL1 <= Ilil()) {
            return;
        }
        this.f5130IL.adjustStreamVolume(this.f5133lLi1LL, -1, 1);
        Lil();
    }

    public void ILL() {
        ILil iLil = this.f25389Ilil;
        if (iLil != null) {
            try {
                this.f25387IL1Iii.unregisterReceiver(iLil);
            } catch (RuntimeException e) {
                Log.w("StreamVolumeManager", "Error unregistering stream volume receiver", e);
            }
            this.f25389Ilil = null;
        }
    }

    public int Ilil() {
        if (Util.SDK_INT >= 28) {
            return this.f5130IL.getStreamMinVolume(this.f5133lLi1LL);
        }
        return 0;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int m4708IL() {
        return this.f5130IL.getStreamMaxVolume(this.f5133lLi1LL);
    }

    public final void Lil() {
        int iM4705IiL = m4705IiL(this.f5130IL, this.f5133lLi1LL);
        boolean zM4706lLi1LL = m4706lLi1LL(this.f5130IL, this.f5133lLi1LL);
        if (this.f5132iILLL1 == iM4705IiL && this.f5131IiL == zM4706lLi1LL) {
            return;
        }
        this.f5132iILLL1 = iM4705IiL;
        this.f5131IiL = zM4706lLi1LL;
        this.f25386I1I.onStreamVolumeChanged(iM4705IiL, zM4706lLi1LL);
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public void m4709Ll1(boolean z) {
        if (Util.SDK_INT >= 23) {
            this.f5130IL.adjustStreamVolume(this.f5133lLi1LL, z ? -100 : 100, 1);
        } else {
            this.f5130IL.setStreamMute(this.f5133lLi1LL, z);
        }
        Lil();
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m4710L11I() {
        if (this.f5132iILLL1 >= m4708IL()) {
            return;
        }
        this.f5130IL.adjustStreamVolume(this.f5133lLi1LL, 1, 1);
        Lil();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int m4711iILLL1() {
        return this.f5132iILLL1;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public void m4712lIiI(int i) {
        if (this.f5133lLi1LL == i) {
            return;
        }
        this.f5133lLi1LL = i;
        Lil();
        this.f25386I1I.onStreamTypeChanged(i);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public boolean m4713il() {
        return this.f5131IiL;
    }

    public StreamVolumeManager(Context context, Handler handler, Listener listener) {
        Context applicationContext = context.getApplicationContext();
        this.f25387IL1Iii = applicationContext;
        this.f25388ILil = handler;
        this.f25386I1I = listener;
        AudioManager audioManager = (AudioManager) Assertions.checkStateNotNull((AudioManager) applicationContext.getSystemService("audio"));
        this.f5130IL = audioManager;
        this.f5133lLi1LL = 3;
        this.f5132iILLL1 = m4705IiL(audioManager, 3);
        this.f5131IiL = m4706lLi1LL(audioManager, this.f5133lLi1LL);
        ILil iLil = new ILil();
        try {
            applicationContext.registerReceiver(iLil, new IntentFilter(SystemMediaRouteProvider.LegacyImpl.VolumeChangeReceiver.VOLUME_CHANGED_ACTION));
            this.f25389Ilil = iLil;
        } catch (RuntimeException e) {
            Log.w("StreamVolumeManager", "Error registering stream volume receiver", e);
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static int m4705IiL(AudioManager audioManager, int i) {
        try {
            return audioManager.getStreamVolume(i);
        } catch (RuntimeException e) {
            StringBuilder sb = new StringBuilder(60);
            sb.append("Could not retrieve stream volume for stream type ");
            sb.append(i);
            Log.w("StreamVolumeManager", sb.toString(), e);
            return audioManager.getStreamMaxVolume(i);
        }
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public void m4707ILl(int i) {
        if (i >= Ilil() && i <= m4708IL()) {
            this.f5130IL.setStreamVolume(this.f5133lLi1LL, i, 1);
            Lil();
        }
    }
}
