package com.lzx.starrysky;

import android.app.Activity;
import android.app.Application;
import com.lzx.starrysky.cache.ICache;
import com.lzx.starrysky.control.PlayerControl;
import com.lzx.starrysky.notification.NotificationConfig;
import com.lzx.starrysky.notification.NotificationManager;
import com.lzx.starrysky.playback.ExoPlayback;
import com.lzx.starrysky.playback.Playback;
import com.lzx.starrysky.service.MusicServiceBinder;
import com.smartdigimkt.q0.b;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 .2\u00020\u0001:\u0001.B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0003J\u000e\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\nJ\u000e\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\fJ\u000e\u0010\u001f\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\u0003J\u000e\u0010!\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020\u0013J\u000e\u0010#\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010$\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010%\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0003J\u000e\u0010&\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0016J\u0006\u0010)\u001a\u00020\u0018J\u000e\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010'\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/lzx/starrysky/StarrySkyPlayer;", "", "userGlobalConfig", "", "<init>", "(Z)V", "isOpenNotification", "notificationType", "", "notificationConfig", "Lcom/lzx/starrysky/notification/NotificationConfig;", "notificationFactory", "Lcom/lzx/starrysky/notification/NotificationManager$NotificationFactory;", "isOpenCache", "cacheDestFileDir", "", "cacheMaxBytes", "", "playerCache", "Lcom/lzx/starrysky/cache/ICache;", "isAutoManagerFocus", "playback", "Lcom/lzx/starrysky/playback/Playback;", "playerControl", "Lcom/lzx/starrysky/control/PlayerControl;", "setNotificationSwitch", "setNotificationType", "setNotificationConfig", b.i0, "setNotificationFactory", "factory", "setOpenCache", "open", "setCache", b.O, "setCacheDestFileDir", "setCacheMaxBytes", "setAutoManagerFocus", "setPlayback", "binder", "Lcom/lzx/starrysky/service/MusicServiceBinder;", "with", "release", "", "activity", "Landroid/app/Activity;", "Companion", "starrysky_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStarrySkyPlayer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StarrySkyPlayer.kt\ncom/lzx/starrysky/StarrySkyPlayer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,180:1\n1#2:181\n*E\n"})
public final class StarrySkyPlayer {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private MusicServiceBinder binder;

    @NotNull
    private String cacheDestFileDir;
    private long cacheMaxBytes;
    private boolean isAutoManagerFocus;
    private boolean isOpenCache;
    private boolean isOpenNotification;

    @Nullable
    private NotificationConfig notificationConfig;

    @Nullable
    private NotificationManager.NotificationFactory notificationFactory;
    private int notificationType;

    @Nullable
    private Playback playback;

    @Nullable
    private ICache playerCache;

    @Nullable
    private PlayerControl playerControl;
    private boolean userGlobalConfig;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/lzx/starrysky/StarrySkyPlayer$Companion;", "", "<init>", "()V", "create", "Lcom/lzx/starrysky/StarrySkyPlayer;", "userGlobalConfig", "", "starrysky_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ StarrySkyPlayer create$default(Companion companion, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = true;
            }
            return companion.create(z);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final StarrySkyPlayer create() {
            return create$default(this, false, 1, null);
        }

        private Companion() {
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final StarrySkyPlayer create(boolean userGlobalConfig) {
            return new StarrySkyPlayer(userGlobalConfig);
        }
    }

    public StarrySkyPlayer() {
        this(false, 1, null);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final StarrySkyPlayer create() {
        return INSTANCE.create();
    }

    public StarrySkyPlayer(boolean z) {
        this.userGlobalConfig = z;
        this.notificationType = 1;
        this.cacheDestFileDir = "";
        this.cacheMaxBytes = 536870912L;
        this.isAutoManagerFocus = true;
        Application globalContext$starrysky_release = StarrySkyInstall.INSTANCE.getGlobalContext$starrysky_release();
        this.playback = globalContext$starrysky_release != null ? new ExoPlayback(globalContext$starrysky_release, this.playerCache, this.isAutoManagerFocus) : null;
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final StarrySkyPlayer create(boolean z) {
        return INSTANCE.create(z);
    }

    public final void release(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        with().removeProgressListener(activity.toString());
        with().resetVariable(activity);
    }

    @NotNull
    public final StarrySkyPlayer setAutoManagerFocus(boolean isAutoManagerFocus) {
        if (this.userGlobalConfig) {
            this.isAutoManagerFocus = StarrySkyInstall.INSTANCE.isAutoManagerFocus$starrysky_release();
            return this;
        }
        this.isAutoManagerFocus = isAutoManagerFocus;
        return this;
    }

    @NotNull
    public final StarrySkyPlayer setCache(@NotNull ICache cache) {
        Intrinsics.checkNotNullParameter(cache, "cache");
        if (this.userGlobalConfig) {
            this.playerCache = StarrySkyInstall.INSTANCE.getPlayerCache$starrysky_release();
            return this;
        }
        this.playerCache = cache;
        return this;
    }

    @NotNull
    public final StarrySkyPlayer setCacheDestFileDir(@NotNull String cacheDestFileDir) {
        Intrinsics.checkNotNullParameter(cacheDestFileDir, "cacheDestFileDir");
        if (this.userGlobalConfig) {
            this.cacheDestFileDir = StarrySkyInstall.INSTANCE.getCacheDestFileDir$starrysky_release();
            return this;
        }
        this.cacheDestFileDir = cacheDestFileDir;
        return this;
    }

    @NotNull
    public final StarrySkyPlayer setCacheMaxBytes(long cacheMaxBytes) {
        if (this.userGlobalConfig) {
            this.cacheMaxBytes = StarrySkyInstall.INSTANCE.getCacheMaxBytes$starrysky_release();
            return this;
        }
        this.cacheMaxBytes = cacheMaxBytes;
        return this;
    }

    @NotNull
    public final StarrySkyPlayer setNotificationConfig(@NotNull NotificationConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (this.userGlobalConfig) {
            this.notificationConfig = StarrySkyInstall.INSTANCE.getNotificationConfig$starrysky_release();
            return this;
        }
        this.notificationConfig = config;
        return this;
    }

    @NotNull
    public final StarrySkyPlayer setNotificationFactory(@NotNull NotificationManager.NotificationFactory factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        if (this.userGlobalConfig) {
            this.notificationFactory = StarrySkyInstall.INSTANCE.getNotificationFactory$starrysky_release();
            return this;
        }
        this.notificationFactory = factory;
        return this;
    }

    @NotNull
    public final StarrySkyPlayer setNotificationSwitch(boolean isOpenNotification) {
        if (this.userGlobalConfig) {
            this.isOpenNotification = StarrySkyInstall.INSTANCE.isOpenNotification$starrysky_release();
            return this;
        }
        this.isOpenNotification = isOpenNotification;
        return this;
    }

    @NotNull
    public final StarrySkyPlayer setNotificationType(int notificationType) {
        if (this.userGlobalConfig) {
            this.notificationType = StarrySkyInstall.INSTANCE.getNotificationType$starrysky_release();
            return this;
        }
        this.notificationType = notificationType;
        return this;
    }

    @NotNull
    public final StarrySkyPlayer setOpenCache(boolean open) {
        if (this.userGlobalConfig) {
            this.isOpenCache = StarrySkyInstall.INSTANCE.isOpenCache$starrysky_release();
            return this;
        }
        this.isOpenCache = open;
        return this;
    }

    @NotNull
    public final StarrySkyPlayer setPlayback(@NotNull Playback playback) {
        Intrinsics.checkNotNullParameter(playback, "playback");
        this.playback = playback;
        return this;
    }

    @NotNull
    public final PlayerControl with() {
        if (this.playerControl == null) {
            StarrySkyInstall starrySkyInstall = StarrySkyInstall.INSTANCE;
            Application globalContext$starrysky_release = starrySkyInstall.getGlobalContext$starrysky_release();
            Intrinsics.checkNotNull(globalContext$starrysky_release);
            MusicServiceBinder musicServiceBinder = new MusicServiceBinder(globalContext$starrysky_release);
            this.binder = musicServiceBinder;
            musicServiceBinder.setPlayerCache(this.playerCache, this.cacheDestFileDir, this.cacheMaxBytes);
            MusicServiceBinder musicServiceBinder2 = this.binder;
            if (musicServiceBinder2 != null) {
                musicServiceBinder2.setAutoManagerFocus(this.isAutoManagerFocus);
            }
            MusicServiceBinder musicServiceBinder3 = this.binder;
            if (musicServiceBinder3 != null) {
                musicServiceBinder3.initPlaybackManager(this.playback);
            }
            this.playerControl = new PlayerControl(starrySkyInstall.getInterceptors$starrysky_release(), starrySkyInstall.getGlobalPlaybackStageListener$starrysky_release(), this.binder);
        }
        PlayerControl playerControl = this.playerControl;
        Intrinsics.checkNotNull(playerControl);
        return playerControl;
    }

    public /* synthetic */ StarrySkyPlayer(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? true : z);
    }
}
