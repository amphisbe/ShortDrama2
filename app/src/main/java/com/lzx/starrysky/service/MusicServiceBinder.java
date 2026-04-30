package com.lzx.starrysky.service;

import android.content.Context;
import android.os.Binder;
import android.support.v4.media.session.MediaSessionCompat;
import com.lzx.starrysky.SongInfo;
import com.lzx.starrysky.cache.ExoCache;
import com.lzx.starrysky.cache.ICache;
import com.lzx.starrysky.manager.PlaybackStage;
import com.lzx.starrysky.manager.PlaybackStageKt;
import com.lzx.starrysky.notification.INotification;
import com.lzx.starrysky.notification.NotificationConfig;
import com.lzx.starrysky.notification.NotificationManager;
import com.lzx.starrysky.playback.ExoPlayback;
import com.lzx.starrysky.playback.Playback;
import com.lzx.starrysky.playback.SoundPoolPlayback;
import com.smartdigimkt.q0.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J*\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010!\u001a\u0004\u0018\u00010\"J\u000e\u0010.\u001a\u00020,2\u0006\u0010/\u001a\u00020\u0013J\b\u00100\u001a\u00020,H\u0002J\u000e\u00101\u001a\u00020,2\u0006\u0010\u0014\u001a\u00020\u0015J\u0006\u00102\u001a\u00020\u0015J(\u00103\u001a\u00020,2\b\u00104\u001a\u0004\u0018\u0001052\u0006\u00106\u001a\u00020&2\u0006\u00107\u001a\u00020\u00132\u0006\u00108\u001a\u00020\u0013J\u0006\u0010-\u001a\u00020,J\u0018\u00109\u001a\u00020,2\b\u0010:\u001a\u0004\u0018\u0001052\u0006\u0010;\u001a\u00020&J\u0006\u0010<\u001a\u00020,J\u0010\u0010=\u001a\u00020,2\b\u0010>\u001a\u0004\u0018\u00010?J \u0010@\u001a\u00020,2\b\u0010A\u001a\u0004\u0018\u00010$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(J\u000e\u0010B\u001a\u00020,2\u0006\u0010)\u001a\u00020\u0013J\u0010\u0010C\u001a\u00020,2\b\u0010D\u001a\u0004\u0018\u00010\u0007J\b\u0010E\u001a\u0004\u0018\u00010$J\u001e\u0010F\u001a\u00020,2\u0006\u0010G\u001a\u00020(2\u0006\u0010H\u001a\u00020\u00132\u0006\u0010I\u001a\u00020\u0013J\u0006\u0010*\u001a\u00020\u0013J\u000e\u0010J\u001a\u00020,2\u0006\u0010K\u001a\u00020\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u000e\u0010 \u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006L"}, d2 = {"Lcom/lzx/starrysky/service/MusicServiceBinder;", "Landroid/os/Binder;", AdminPermission.CONTEXT, "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "player", "Lcom/lzx/starrysky/playback/Playback;", "getPlayer", "()Lcom/lzx/starrysky/playback/Playback;", "setPlayer", "(Lcom/lzx/starrysky/playback/Playback;)V", "soundPool", "Lcom/lzx/starrysky/playback/SoundPoolPlayback;", "getSoundPool", "()Lcom/lzx/starrysky/playback/SoundPoolPlayback;", "setSoundPool", "(Lcom/lzx/starrysky/playback/SoundPoolPlayback;)V", "isOpenNotification", "", "notificationType", "", "notificationConfig", "Lcom/lzx/starrysky/notification/NotificationConfig;", "notificationManager", "Lcom/lzx/starrysky/notification/NotificationManager;", "notification", "Lcom/lzx/starrysky/notification/INotification;", "getNotification", "()Lcom/lzx/starrysky/notification/INotification;", "setNotification", "(Lcom/lzx/starrysky/notification/INotification;)V", "isShowNotification", "notificationFactory", "Lcom/lzx/starrysky/notification/NotificationManager$NotificationFactory;", "playerCache", "Lcom/lzx/starrysky/cache/ICache;", "cacheDestFileDir", "", "cacheMaxBytes", "", "isAutoManagerFocus", "isStartForegroundByWorkManager", "setNotificationConfig", "", "openNotification", "setIsOpenNotification", "open", "createNotification", "changeNotification", "getNotificationType", "onChangedNotificationState", "songInfo", "Lcom/lzx/starrysky/SongInfo;", "playbackState", "hasNextSong", "hasPreSong", "startNotification", "currPlayInfo", "state", "stopNotification", "setSessionToken", "mediaSession", "Landroid/support/v4/media/session/MediaSessionCompat$Token;", "setPlayerCache", b.O, "setAutoManagerFocus", "initPlaybackManager", "playback", "getPlayerCache", "onStopByTimedOff", "time", "pause", "finishCurrSong", "startForegroundByWorkManager", "value", "starrysky_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MusicServiceBinder extends Binder {

    @NotNull
    private String cacheDestFileDir;
    private long cacheMaxBytes;

    @NotNull
    private final Context context;
    private boolean isAutoManagerFocus;
    private boolean isOpenNotification;
    private boolean isShowNotification;
    private boolean isStartForegroundByWorkManager;

    @Nullable
    private INotification notification;

    @Nullable
    private NotificationConfig notificationConfig;

    @Nullable
    private NotificationManager.NotificationFactory notificationFactory;

    @NotNull
    private NotificationManager notificationManager;
    private int notificationType;

    @Nullable
    private Playback player;

    @Nullable
    private ICache playerCache;

    @Nullable
    private SoundPoolPlayback soundPool;

    public MusicServiceBinder(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.notificationType = 1;
        this.notificationManager = new NotificationManager();
        this.cacheDestFileDir = "";
        this.cacheMaxBytes = 536870912L;
        this.isAutoManagerFocus = true;
    }

    private final void createNotification() {
        INotification iNotificationBuild;
        if (this.notificationType == 1) {
            iNotificationBuild = this.notificationManager.getSystemNotification(this.context, this.notificationConfig);
        } else {
            NotificationManager.NotificationFactory notificationFactory = this.notificationFactory;
            iNotificationBuild = notificationFactory != null ? notificationFactory != null ? notificationFactory.build(this.context, this.notificationConfig) : null : this.notificationManager.getCustomNotification(this.context, this.notificationConfig);
        }
        this.notification = iNotificationBuild;
    }

    public final void changeNotification(int notificationType) {
        INotification iNotification;
        if (this.isOpenNotification && this.notificationType != notificationType) {
            INotification iNotification2 = this.notification;
            if (iNotification2 != null) {
                iNotification2.stopNotification();
            }
            createNotification();
            this.notificationType = notificationType;
            Playback playback = this.player;
            if (playback == null || (iNotification = this.notification) == null) {
                return;
            }
            iNotification.startNotification(playback.getCurrSongInfo(), PlaybackStageKt.changePlaybackState(playback.playbackState()));
        }
    }

    @Nullable
    public final INotification getNotification() {
        return this.notification;
    }

    public final int getNotificationType() {
        return this.notificationType;
    }

    @Nullable
    public final Playback getPlayer() {
        return this.player;
    }

    @Nullable
    public final ICache getPlayerCache() {
        return this.playerCache;
    }

    @Nullable
    public final SoundPoolPlayback getSoundPool() {
        return this.soundPool;
    }

    public final void initPlaybackManager(@Nullable Playback playback) {
        if (this.playerCache == null) {
            this.playerCache = new ExoCache(this.context, this.cacheDestFileDir, this.cacheMaxBytes);
        }
        if (playback == null) {
            playback = new ExoPlayback(this.context, this.playerCache, this.isAutoManagerFocus);
        }
        this.player = playback;
        this.soundPool = new SoundPoolPlayback(this.context);
    }

    /* JADX INFO: renamed from: isStartForegroundByWorkManager, reason: from getter */
    public final boolean getIsStartForegroundByWorkManager() {
        return this.isStartForegroundByWorkManager;
    }

    public final void onChangedNotificationState(@Nullable SongInfo songInfo, @NotNull String playbackState, boolean hasNextSong, boolean hasPreSong) {
        Intrinsics.checkNotNullParameter(playbackState, "playbackState");
        if (this.isOpenNotification) {
            INotification iNotification = this.notification;
            if (iNotification != null) {
                iNotification.onPlaybackStateChanged(songInfo, playbackState, hasNextSong, hasPreSong);
            }
            this.isShowNotification = true;
        }
    }

    public final void onStopByTimedOff(long time, boolean pause, boolean finishCurrSong) {
        Context context = this.context;
        if (context instanceof MusicService) {
            ((MusicService) context).onStopByTimedOffImpl(time, pause, finishCurrSong);
        }
    }

    public final void openNotification() {
        String strChangePlaybackState;
        Playback playback = this.player;
        SongInfo currPlayInfo = playback != null ? playback.getCurrSongInfo() : null;
        Playback playback2 = this.player;
        if (playback2 == null || (strChangePlaybackState = PlaybackStageKt.changePlaybackState(playback2.playbackState())) == null) {
            strChangePlaybackState = PlaybackStage.IDLE;
        }
        startNotification(currPlayInfo, strChangePlaybackState);
    }

    public final void setAutoManagerFocus(boolean isAutoManagerFocus) {
        this.isAutoManagerFocus = isAutoManagerFocus;
    }

    public final void setIsOpenNotification(boolean open) {
        this.isOpenNotification = open;
    }

    public final void setNotification(@Nullable INotification iNotification) {
        this.notification = iNotification;
    }

    public final void setNotificationConfig(boolean openNotification, int notificationType, @Nullable NotificationConfig notificationConfig, @Nullable NotificationManager.NotificationFactory notificationFactory) {
        this.isOpenNotification = openNotification;
        this.notificationType = notificationType;
        this.notificationConfig = notificationConfig;
        this.notificationFactory = notificationFactory;
        if (openNotification) {
            createNotification();
        }
    }

    public final void setPlayer(@Nullable Playback playback) {
        this.player = playback;
    }

    public final void setPlayerCache(@Nullable ICache cache, @NotNull String cacheDestFileDir, long cacheMaxBytes) {
        Intrinsics.checkNotNullParameter(cacheDestFileDir, "cacheDestFileDir");
        this.playerCache = cache;
        this.cacheDestFileDir = cacheDestFileDir;
        this.cacheMaxBytes = cacheMaxBytes;
    }

    public final void setSessionToken(@Nullable MediaSessionCompat.Token mediaSession) {
        INotification iNotification;
        if (!this.isOpenNotification || (iNotification = this.notification) == null) {
            return;
        }
        iNotification.setSessionToken(mediaSession);
    }

    public final void setSoundPool(@Nullable SoundPoolPlayback soundPoolPlayback) {
        this.soundPool = soundPoolPlayback;
    }

    public final void startForegroundByWorkManager(boolean value) {
        this.isStartForegroundByWorkManager = value;
    }

    public final void startNotification(@Nullable SongInfo currPlayInfo, @NotNull String state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (this.isOpenNotification) {
            INotification iNotification = this.notification;
            if (iNotification != null) {
                iNotification.startNotification(currPlayInfo, state);
            }
            this.isShowNotification = true;
        }
        if (Intrinsics.areEqual(state, PlaybackStage.IDLE)) {
            WifiLockHelper.INSTANCE.release();
        } else {
            WifiLockHelper.INSTANCE.acquire(this.context);
        }
    }

    public final void stopNotification() {
        if (this.isOpenNotification) {
            INotification iNotification = this.notification;
            if (iNotification != null) {
                iNotification.stopNotification();
            }
            this.isShowNotification = false;
        }
    }
}
