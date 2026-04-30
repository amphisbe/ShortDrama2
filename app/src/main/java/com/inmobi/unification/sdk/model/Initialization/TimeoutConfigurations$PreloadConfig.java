package com.inmobi.unification.sdk.model.Initialization;

import androidx.annotation.Keep;
import com.inmobi.media.C2331ne;
import com.safedk.android.analytics.brandsafety.m;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Keep
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0006J\r\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\u0006J\r\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\u0006J\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\r\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0016\u0010\u000f\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u0016\u0010\u0010\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u000eR\u0016\u0010\u0011\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u000e¨\u0006\u0012"}, d2 = {"com/inmobi/unification/sdk/model/Initialization/TimeoutConfigurations$PreloadConfig", "", "<init>", "()V", "Lcom/inmobi/unification/sdk/model/Initialization/TimeoutConfigurations$AdPreloadConfig;", "getBanner", "()Lcom/inmobi/unification/sdk/model/Initialization/TimeoutConfigurations$AdPreloadConfig;", "getInterstitial", "getNative", "getAudio", "", "isValid", "()Z", "banner", "Lcom/inmobi/unification/sdk/model/Initialization/TimeoutConfigurations$AdPreloadConfig;", m.w, "native", "audio", "media_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class TimeoutConfigurations$PreloadConfig {

    @NotNull
    private TimeoutConfigurations$AdPreloadConfig audio;

    @NotNull
    private TimeoutConfigurations$AdPreloadConfig banner;

    @NotNull
    private TimeoutConfigurations$AdPreloadConfig int;

    @NotNull
    private TimeoutConfigurations$AdPreloadConfig native;

    @NotNull
    public final TimeoutConfigurations$AdPreloadConfig getAudio() {
        return this.audio;
    }

    @NotNull
    public final TimeoutConfigurations$AdPreloadConfig getBanner() {
        return this.banner;
    }

    @NotNull
    /* JADX INFO: renamed from: getInterstitial, reason: from getter */
    public final TimeoutConfigurations$AdPreloadConfig getInt() {
        return this.int;
    }

    @NotNull
    public final TimeoutConfigurations$AdPreloadConfig getNative() {
        return this.native;
    }

    public final boolean isValid() {
        return this.banner.isValid() && this.int.isValid() && this.native.isValid() && this.audio.isValid();
    }

    public TimeoutConfigurations$PreloadConfig() {
        C2331ne.Companion.getClass();
        this.banner = new TimeoutConfigurations$AdPreloadConfig(C2331ne.defaultPreloadBannerPreloadTimeout, C2331ne.defaultPreloadBannerMuttTimeout, C2331ne.defaultPreloadBannerLoadTimeout, C2331ne.defaultPreloadBannerRetryInterval, C2331ne.defaultPreloadBannerMaxRetries);
        this.int = new TimeoutConfigurations$AdPreloadConfig(C2331ne.defaultPreloadIntPreloadTimeout, C2331ne.defaultPreloadIntMuttTimeout, C2331ne.defaultPreloadIntloadTimeout, C2331ne.defaultPreloadIntRetryInterval, C2331ne.defaultPreloadIntMaxRetries);
        this.native = new TimeoutConfigurations$AdPreloadConfig(C2331ne.defaultPreloadNativePreloadTimeout, C2331ne.defaultPreloadNativeMuttTimeout, C2331ne.defaultPreloadNativeloadTimeout, C2331ne.defaultPreloadNativeRetryInterval, C2331ne.defaultPreloadNativeMaxRetries);
        this.audio = new TimeoutConfigurations$AdPreloadConfig(C2331ne.defaultPreloadAudioPreloadTimeout, C2331ne.defaultPreloadAudioMuttTimeout, C2331ne.defaultPreloadAudioloadTimeout, C2331ne.defaultPreloadAudioRetryInterval, C2331ne.defaultPreloadAudioMaxRetries);
    }
}
