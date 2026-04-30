package com.lzx.starrysky;

import android.app.Activity;
import com.lzx.starrysky.cache.ICache;
import com.lzx.starrysky.control.PlayerControl;
import com.lzx.starrysky.control.VoiceEffect;
import com.lzx.starrysky.intercept.StarrySkyInterceptor;
import com.lzx.starrysky.notification.imageloader.ImageLoader;
import com.lzx.starrysky.playback.SoundPoolPlayback;
import com.lzx.starrysky.service.MusicServiceBinder;
import com.lzx.starrysky.utils.StarrySkyConstant;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b0\u0007H\u0007J\b\u0010\u000b\u001a\u00020\fH\u0007J\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\nH\u0000¢\u0006\u0002\b\u000fJ\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011J\u000e\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0007J\b\u0010\u0013\u001a\u00020\u0005H\u0007J\n\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0007J\u0010\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0018H\u0007J\b\u0010\u0019\u001a\u00020\fH\u0007J\b\u0010\u001a\u001a\u00020\fH\u0007J\u0010\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001dH\u0007J\b\u0010\u001e\u001a\u00020\u0018H\u0007J\b\u0010\u001f\u001a\u00020\u001dH\u0007J\n\u0010 \u001a\u0004\u0018\u00010!H\u0007J\b\u0010\"\u001a\u00020#H\u0007J\u000e\u0010$\u001a\u00020\f2\u0006\u0010%\u001a\u00020\u001dJ\u0006\u0010&\u001a\u00020\u001dJ\u000e\u0010'\u001a\u00020\f2\u0006\u0010(\u001a\u00020\u001dJ\u000f\u0010)\u001a\u0004\u0018\u00010*H\u0000¢\u0006\u0002\b+J\n\u0010,\u001a\u0004\u0018\u00010-H\u0002J\b\u0010.\u001a\u00020\fH\u0007R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/lzx/starrysky/StarrySky;", "", "<init>", "()V", "playerControl", "Lcom/lzx/starrysky/control/PlayerControl;", "interceptors", "", "Lkotlin/Pair;", "Lcom/lzx/starrysky/intercept/StarrySkyInterceptor;", "", "clearInterceptor", "", "log", "msg", "log$starrysky_release", "getStackTopActivity", "Landroid/app/Activity;", "getActivityStack", "with", "soundPool", "Lcom/lzx/starrysky/playback/SoundPoolPlayback;", "changeNotification", "notificationType", "", "closeNotification", "openNotification", "setIsOpenNotification", "open", "", "getNotificationType", "isOpenCache", "getPlayerCache", "Lcom/lzx/starrysky/cache/ICache;", "effect", "Lcom/lzx/starrysky/control/VoiceEffect;", "effectSwitch", "isOpen", "getEffectSwitch", "saveEffectConfig", "save", "getImageLoader", "Lcom/lzx/starrysky/notification/imageloader/ImageLoader;", "getImageLoader$starrysky_release", "getBinder", "Lcom/lzx/starrysky/service/MusicServiceBinder;", "release", "starrysky_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StarrySky {

    @NotNull
    public static final StarrySky INSTANCE = new StarrySky();

    @Nullable
    private static PlayerControl playerControl;

    @JvmStatic
    public static final void changeNotification(int notificationType) {
        MusicServiceBinder binder = INSTANCE.getBinder();
        if (binder != null) {
            binder.changeNotification(notificationType);
        }
    }

    @JvmStatic
    public static final void clearInterceptor() {
        StarrySkyInstall.INSTANCE.getInterceptors$starrysky_release().clear();
    }

    @JvmStatic
    public static final void closeNotification() {
        MusicServiceBinder binder = INSTANCE.getBinder();
        if (binder != null) {
            binder.stopNotification();
        }
    }

    @JvmStatic
    @NotNull
    public static final VoiceEffect effect() {
        return StarrySkyInstall.INSTANCE.getVoiceEffect$starrysky_release();
    }

    private final MusicServiceBinder getBinder() {
        return StarrySkyInstall.INSTANCE.getBinder$starrysky_release();
    }

    @JvmStatic
    public static final int getNotificationType() {
        MusicServiceBinder binder = INSTANCE.getBinder();
        if (binder != null) {
            return binder.getNotificationType();
        }
        return 1;
    }

    @JvmStatic
    @Nullable
    public static final ICache getPlayerCache() {
        MusicServiceBinder binder = INSTANCE.getBinder();
        if (binder != null) {
            return binder.getPlayerCache();
        }
        return null;
    }

    @JvmStatic
    @NotNull
    public static final List<Pair<StarrySkyInterceptor, String>> interceptors() {
        return StarrySkyInstall.INSTANCE.getInterceptors$starrysky_release();
    }

    @JvmStatic
    public static final boolean isOpenCache() {
        return StarrySkyConstant.INSTANCE.getKEY_CACHE_SWITCH();
    }

    @JvmStatic
    public static final void openNotification() {
        MusicServiceBinder binder = INSTANCE.getBinder();
        if (binder != null) {
            binder.openNotification();
        }
    }

    @JvmStatic
    public static final void setIsOpenNotification(boolean open) {
        MusicServiceBinder binder = INSTANCE.getBinder();
        if (binder != null) {
            binder.setIsOpenNotification(open);
        }
    }

    @JvmStatic
    @Nullable
    public static final SoundPoolPlayback soundPool() {
        MusicServiceBinder binder = INSTANCE.getBinder();
        if (binder != null) {
            return binder.getSoundPool();
        }
        return null;
    }

    @JvmStatic
    @NotNull
    public static final PlayerControl with() {
        if (playerControl == null) {
            StarrySkyInstall starrySkyInstall = StarrySkyInstall.INSTANCE;
            playerControl = new PlayerControl(starrySkyInstall.getInterceptors$starrysky_release(), starrySkyInstall.getGlobalPlaybackStageListener$starrysky_release(), INSTANCE.getBinder());
        }
        PlayerControl playerControl2 = playerControl;
        Intrinsics.checkNotNull(playerControl2);
        return playerControl2;
    }

    public final void effectSwitch(boolean isOpen) {
        StarrySkyConstant.INSTANCE.setKeyEffectSwitch(isOpen);
        if (isOpen) {
            effect().attachAudioEffect(with().getAudioSessionId());
        }
    }

    @NotNull
    public final List<Activity> getActivityStack() {
        return StarrySkyInstall.INSTANCE.getAppLifecycleCallback$starrysky_release().getActivityStack();
    }

    public final boolean getEffectSwitch() {
        return StarrySkyConstant.INSTANCE.getKeyEffectSwitch();
    }

    @Nullable
    public final ImageLoader getImageLoader$starrysky_release() {
        return StarrySkyInstall.INSTANCE.getImageLoader$starrysky_release();
    }

    @Nullable
    public final Activity getStackTopActivity() {
        return StarrySkyInstall.INSTANCE.getAppLifecycleCallback$starrysky_release().getStackTopActivity();
    }

    public final void log$starrysky_release(@NotNull String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StarrySkyInstall.INSTANCE.isDebug$starrysky_release();
    }

    public final void saveEffectConfig(boolean save) {
        StarrySkyConstant.INSTANCE.setKeySaveEffectConfig(save);
    }

    private StarrySky() {
    }

    @JvmStatic
    public static final void release() {
        StarrySkyInstall.release();
        PlayerControl playerControl2 = playerControl;
        if (playerControl2 != null) {
            playerControl2.release();
        }
        playerControl = null;
    }
}
