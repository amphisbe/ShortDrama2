package com.google.android.exoplayer2;

import android.content.Context;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;
import androidx.media3.common.audio.lLi1LL;
import com.google.android.exoplayer2.audio.AudioAttributes;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class AudioFocusManager {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public PlayerControl f25288I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final AudioManager f25289IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final IL1Iii f25290ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public AudioAttributes f4995IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public AudioFocusRequest f4996IiL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public boolean f4997L11I;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public int f4999lLi1LL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public float f4998iILLL1 = 1.0f;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public int f25291Ilil = 0;

    public class IL1Iii implements AudioManager.OnAudioFocusChangeListener {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Handler f5000ill;

        public IL1Iii(Handler handler) {
            this.f5000ill = handler;
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(final int i) {
            this.f5000ill.post(new Runnable() { // from class: com.google.android.exoplayer2.I丨L
                @Override // java.lang.Runnable
                public final void run() {
                    AudioFocusManager.this.m4533IiL(i);
                }
            });
        }
    }

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface PlayerCommand {
    }

    public interface PlayerControl {
        void executePlayerCommand(int i);

        void setVolumeMultiplier(float f);
    }

    public static int Ilil(AudioAttributes audioAttributes) {
        if (audioAttributes == null) {
            return 0;
        }
        int i = audioAttributes.usage;
        switch (i) {
            case 0:
                Log.w("AudioFocusManager", "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
                return 1;
            case 1:
            case 14:
                return 1;
            case 2:
            case 4:
                return 2;
            case 3:
                return 0;
            case 11:
                if (audioAttributes.contentType == 1) {
                    return 2;
                }
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 12:
            case 13:
                return 3;
            case 15:
            default:
                StringBuilder sb = new StringBuilder(37);
                sb.append("Unidentified audio usage: ");
                sb.append(i);
                Log.w("AudioFocusManager", sb.toString());
                return 0;
            case 16:
                return Util.SDK_INT >= 19 ? 4 : 2;
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final void m4533IiL(int i) {
        if (i == -3 || i == -2) {
            if (i != -2 && !m4538llL1ii()) {
                m4532ILl(3);
                return;
            } else {
                m4539lLi1LL(0);
                m4532ILl(2);
                return;
            }
        }
        if (i == -1) {
            m4539lLi1LL(-1);
            ILil();
        } else if (i == 1) {
            m4532ILl(1);
            m4539lLi1LL(1);
        } else {
            StringBuilder sb = new StringBuilder(38);
            sb.append("Unknown focus change type: ");
            sb.append(i);
            Log.w("AudioFocusManager", sb.toString());
        }
    }

    public final boolean Lil(int i) {
        return i == 1 || this.f4999lLi1LL != 1;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m4535L11I() {
        this.f25288I1I = null;
        ILil();
    }

    public final void I1I() {
        AudioFocusRequest audioFocusRequest = this.f4996IiL;
        if (audioFocusRequest != null) {
            this.f25289IL1Iii.abandonAudioFocusRequest(audioFocusRequest);
        }
    }

    public final void IL1Iii() {
        this.f25289IL1Iii.abandonAudioFocus(this.f25290ILil);
    }

    public final int ILL() {
        return this.f25289IL1Iii.requestAudioFocus(this.f25290ILil, Util.getStreamTypeForAudioUsage(((AudioAttributes) Assertions.checkNotNull(this.f4995IL)).usage), this.f4999lLi1LL);
    }

    public final void ILil() {
        if (this.f25291Ilil == 0) {
            return;
        }
        if (Util.SDK_INT >= 26) {
            I1I();
        } else {
            IL1Iii();
        }
        m4532ILl(0);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final void m4532ILl(int i) {
        if (this.f25291Ilil == i) {
            return;
        }
        this.f25291Ilil = i;
        float f = i == 3 ? 0.2f : 1.0f;
        if (this.f4998iILLL1 == f) {
            return;
        }
        this.f4998iILLL1 = f;
        PlayerControl playerControl = this.f25288I1I;
        if (playerControl != null) {
            playerControl.setVolumeMultiplier(f);
        }
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final int m4534Ll1() {
        AudioFocusRequest.Builder builderIL1Iii;
        AudioFocusRequest audioFocusRequest = this.f4996IiL;
        if (audioFocusRequest == null || this.f4997L11I) {
            if (audioFocusRequest == null) {
                I1I.IL1Iii();
                builderIL1Iii = lLi1LL.IL1Iii(this.f4999lLi1LL);
            } else {
                I1I.IL1Iii();
                builderIL1Iii = ILil.IL1Iii(this.f4996IiL);
            }
            this.f4996IiL = builderIL1Iii.setAudioAttributes(((AudioAttributes) Assertions.checkNotNull(this.f4995IL)).getAudioAttributesV21()).setWillPauseWhenDucked(m4538llL1ii()).setOnAudioFocusChangeListener(this.f25290ILil).build();
            this.f4997L11I = false;
        }
        return this.f25289IL1Iii.requestAudioFocus(this.f4996IiL);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public float m4536iILLL1() {
        return this.f4998iILLL1;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public void m4537lIiI(AudioAttributes audioAttributes) {
        if (Util.areEqual(this.f4995IL, audioAttributes)) {
            return;
        }
        this.f4995IL = audioAttributes;
        int iIlil = Ilil(audioAttributes);
        this.f4999lLi1LL = iIlil;
        boolean z = true;
        if (iIlil != 1 && iIlil != 0) {
            z = false;
        }
        Assertions.checkArgument(z, "Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.");
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final boolean m4538llL1ii() {
        AudioAttributes audioAttributes = this.f4995IL;
        return audioAttributes != null && audioAttributes.contentType == 1;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m4539lLi1LL(int i) {
        PlayerControl playerControl = this.f25288I1I;
        if (playerControl != null) {
            playerControl.executePlayerCommand(i);
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final int m4540il() {
        if (this.f25291Ilil == 1) {
            return 1;
        }
        if ((Util.SDK_INT >= 26 ? m4534Ll1() : ILL()) == 1) {
            m4532ILl(1);
            return 1;
        }
        m4532ILl(0);
        return -1;
    }

    public AudioFocusManager(Context context, Handler handler, PlayerControl playerControl) {
        this.f25289IL1Iii = (AudioManager) Assertions.checkNotNull((AudioManager) context.getApplicationContext().getSystemService("audio"));
        this.f25288I1I = playerControl;
        this.f25290ILil = new IL1Iii(handler);
    }

    public int LlLI1(boolean z, int i) {
        if (Lil(i)) {
            ILil();
            if (!z) {
                return -1;
            }
            return 1;
        }
        if (!z) {
            return -1;
        }
        return m4540il();
    }
}
