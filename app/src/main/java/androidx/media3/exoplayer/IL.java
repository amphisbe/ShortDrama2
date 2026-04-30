package androidx.media3.exoplayer;

import android.media.AudioManager;

/* JADX INFO: renamed from: androidx.media3.exoplayer.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final /* synthetic */ class IL implements AudioManager.OnAudioFocusChangeListener {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final /* synthetic */ AudioFocusManager f2769ill;

    public /* synthetic */ IL(AudioFocusManager audioFocusManager) {
        this.f2769ill = audioFocusManager;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
        this.f2769ill.handlePlatformAudioFocusChange(i);
    }
}
