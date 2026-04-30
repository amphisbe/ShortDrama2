package com.smartdigimkt.l3;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;
import androidx.media3.common.audio.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class a {
    public static final String c = "a";
    private AudioManager a;
    private AudioFocusRequest b;

    public void a(Context context) {
        this.a = (AudioManager) context.getSystemService("audio");
        if (Build.VERSION.SDK_INT >= 26) {
            this.b = lLi1LL.IL1Iii(2).setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(3).build()).setAcceptsDelayedFocusGain(false).build();
        }
    }

    public boolean b() {
        return (Build.VERSION.SDK_INT >= 26 ? this.a.requestAudioFocus(this.b) : this.a.requestAudioFocus(null, 3, 2)) == 1;
    }

    public void a() {
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                this.a.abandonAudioFocusRequest(this.b);
            } else {
                this.a.abandonAudioFocus(null);
            }
        } catch (Exception unused) {
        }
    }
}
