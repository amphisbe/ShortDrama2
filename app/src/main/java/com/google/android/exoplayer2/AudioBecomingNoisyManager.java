package com.google.android.exoplayer2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class AudioBecomingNoisyManager {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public boolean f25285I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Context f25286IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final IL1Iii f25287ILil;

    public interface EventListener {
        void onAudioBecomingNoisy();
    }

    public final class IL1Iii extends BroadcastReceiver implements Runnable {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final EventListener f4993ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final Handler f4994;

        public IL1Iii(Handler handler, EventListener eventListener) {
            this.f4994 = handler;
            this.f4993ill = eventListener;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                this.f4994.post(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AudioBecomingNoisyManager.this.f25285I1I) {
                this.f4993ill.onAudioBecomingNoisy();
            }
        }
    }

    public void ILil(boolean z) {
        if (z && !this.f25285I1I) {
            this.f25286IL1Iii.registerReceiver(this.f25287ILil, new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
            this.f25285I1I = true;
        } else {
            if (z || !this.f25285I1I) {
                return;
            }
            this.f25286IL1Iii.unregisterReceiver(this.f25287ILil);
            this.f25285I1I = false;
        }
    }

    public AudioBecomingNoisyManager(Context context, Handler handler, EventListener eventListener) {
        this.f25286IL1Iii = context.getApplicationContext();
        this.f25287ILil = new IL1Iii(handler, eventListener);
    }
}
