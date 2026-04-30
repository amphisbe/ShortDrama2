package com.inmobi.media;

import android.content.Context;
import android.media.AudioManager;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class J3 extends Lambda implements Function0 {
    public static final J3 a = new J3();

    public J3() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object systemService;
        int streamVolume;
        Context contextD = Uc.d();
        AudioManager audioManager = null;
        if (contextD != null) {
            systemService = contextD.getSystemService("audio");
        } else {
            systemService = null;
        }
        if (systemService instanceof AudioManager) {
            audioManager = (AudioManager) systemService;
        }
        if (audioManager != null) {
            streamVolume = audioManager.getStreamVolume(3);
        } else {
            streamVolume = 15;
        }
        return Integer.valueOf(streamVolume);
    }
}
