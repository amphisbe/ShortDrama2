package com.bytedance.sdk.openadsdk.mediation.adapter.applovin;

import android.os.Bundle;
import com.applovin.mediation.AppLovinExtras;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class AppLovinExtras {

    public static class Builder {
        private int muteAudioStatus;

        public Bundle build() {
            Bundle bundle = new Bundle(1);
            bundle.putInt(AppLovinExtras.Keys.MUTE_AUDIO, this.muteAudioStatus);
            return bundle;
        }

        public Builder setMuteAudio(boolean z) {
            this.muteAudioStatus = z ? 1 : 0;
            return this;
        }
    }

    public static class Keys {
        static final String MUTE_AUDIO = "mute_audio";
    }
}
