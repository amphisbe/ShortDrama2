package com.novelah.util;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.MediaPlayer;
import android.os.Vibrator;

/* JADX INFO: renamed from: com.novelah.util.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class lLi1LL {

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public MediaPlayer f28901Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public Context f13101IL;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public Vibrator f13102lLi1LL;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final float f28899IL1Iii = 1.0f;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public boolean f28900ILil = true;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public boolean f28898I1I = true;

    public static lLi1LL IL1Iii(Context context, int i) {
        return new lLi1LL(context, i);
    }

    public void I1I() {
        if (this.f28900ILil) {
            this.f28901Ilil.start();
        }
        if (this.f28898I1I) {
            this.f13102lLi1LL.vibrate(300L);
        }
    }

    public final void ILil(int i) {
        MediaPlayer mediaPlayer = this.f28901Ilil;
        if (mediaPlayer != null) {
            mediaPlayer.reset();
            this.f28901Ilil.release();
            this.f28901Ilil = null;
        }
        this.f28901Ilil = new MediaPlayer();
        AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = this.f13101IL.getResources().openRawResourceFd(i);
        try {
            this.f28901Ilil.reset();
            this.f28901Ilil.setDataSource(assetFileDescriptorOpenRawResourceFd.getFileDescriptor(), assetFileDescriptorOpenRawResourceFd.getStartOffset(), assetFileDescriptorOpenRawResourceFd.getDeclaredLength());
            this.f28901Ilil.setAudioStreamType(3);
            this.f28901Ilil.setVolume(1.0f, 1.0f);
            this.f28901Ilil.prepare();
            this.f28901Ilil.setLooping(false);
            assetFileDescriptorOpenRawResourceFd.close();
        } catch (Exception unused) {
        }
        this.f13102lLi1LL = (Vibrator) this.f13101IL.getSystemService("vibrator");
    }

    public lLi1LL(Context context, int i) {
        this.f13101IL = context;
        ILil(i);
    }
}
