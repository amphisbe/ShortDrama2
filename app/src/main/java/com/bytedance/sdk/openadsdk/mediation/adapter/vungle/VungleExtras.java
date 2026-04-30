package com.bytedance.sdk.openadsdk.mediation.adapter.vungle;

import android.os.Bundle;
import com.vungle.ads.NativeAd;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class VungleExtras {

    public static class Builder {
        private final Bundle bundle = new Bundle();

        public Bundle build() {
            return this.bundle;
        }

        public Builder setAdOptionsPosition(@NativeAd.AdOptionsPosition int i) {
            this.bundle.putInt(Keys.KEY_AD_OPTIONS_POSITION, i);
            return this;
        }
    }

    public static class Keys {
        public static final String KEY_AD_OPTIONS_POSITION = "ad_options_position";
        public static final String KEY_DISABLE_FEED_MANAGEMENT = "disable_feed_management";
        public static final String KEY_MUTE_AUDIO = "vungle_mute_audio";
    }
}
