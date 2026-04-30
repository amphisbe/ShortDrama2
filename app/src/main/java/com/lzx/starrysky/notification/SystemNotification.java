package com.lzx.starrysky.notification;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.media.session.MediaSessionCompat;
import androidx.core.app.NotificationCompat;
import androidx.media.app.NotificationCompat;
import com.facebook.bolts.AppLinks;
import com.lzx.starrysky.R$drawable;
import com.lzx.starrysky.R$string;
import com.lzx.starrysky.SongInfo;
import com.lzx.starrysky.StarrySky;
import com.lzx.starrysky.manager.PlaybackStage;
import com.lzx.starrysky.notification.NotificationConfig;
import com.lzx.starrysky.notification.imageloader.ImageLoader;
import com.lzx.starrysky.notification.imageloader.ImageLoaderCallBack;
import com.lzx.starrysky.notification.utils.NotificationUtils;
import com.lzx.starrysky.playback.Playback;
import com.lzx.starrysky.service.MusicService;
import com.lzx.starrysky.service.MusicServiceBinder;
import com.lzx.starrysky.utils.CommExtKt;
import com.smartdigimkt.q0.b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ*\u0010$\u001a\u00020%2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\u001fH\u0016J\u0012\u0010&\u001a\u00020%2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\u0012\u0010'\u001a\u00020%2\b\u0010(\u001a\u0004\u0018\u00010)H\u0002J\u0012\u0010*\u001a\u00020%2\b\u0010(\u001a\u0004\u0018\u00010)H\u0002J\u001c\u0010+\u001a\u00020%2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010,\u001a\u0004\u0018\u00010-H\u0016J\u001a\u0010.\u001a\u00020%2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010/\u001a\u00020%H\u0016J\n\u00100\u001a\u0004\u0018\u000101H\u0002J\u0010\u00102\u001a\u00020%2\u0006\u00103\u001a\u000204H\u0002J\u0018\u00105\u001a\u00020%2\u0006\u00106\u001a\u00020\u00162\u0006\u00107\u001a\u000204H\u0002J\u0010\u00108\u001a\u0002092\u0006\u00107\u001a\u000204H\u0002J\u001c\u0010:\u001a\u00020%2\b\u0010;\u001a\u0004\u0018\u00010\u00162\b\u0010<\u001a\u0004\u0018\u00010=H\u0016J\f\u0010>\u001a\u00020\u0010*\u00020\u0016H\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006?"}, d2 = {"Lcom/lzx/starrysky/notification/SystemNotification;", "Landroid/content/BroadcastReceiver;", "Lcom/lzx/starrysky/notification/INotification;", AdminPermission.CONTEXT, "Landroid/content/Context;", b.i0, "Lcom/lzx/starrysky/notification/NotificationConfig;", "<init>", "(Landroid/content/Context;Lcom/lzx/starrysky/notification/NotificationConfig;)V", "getContext", "()Landroid/content/Context;", "getConfig", "()Lcom/lzx/starrysky/notification/NotificationConfig;", "setConfig", "(Lcom/lzx/starrysky/notification/NotificationConfig;)V", "mPlayIntent", "Landroid/app/PendingIntent;", "mPauseIntent", "mStopIntent", "mNextIntent", "mPreviousIntent", "playbackState", "", "songInfo", "Lcom/lzx/starrysky/SongInfo;", "mediaSession", "Landroid/support/v4/media/session/MediaSessionCompat$Token;", "mNotificationManager", "Landroid/app/NotificationManager;", "packageName", "mStarted", "", "lastClickTime", "", "hasNextSong", "hasPreSong", "onPlaybackStateChanged", "", "setSessionToken", "pauseMusic", "player", "Lcom/lzx/starrysky/playback/Playback;", "restoreMusic", "onReceive", "intent", "Landroid/content/Intent;", "startNotification", "stopNotification", "createNotification", "Landroid/app/Notification;", "setNotificationPlaybackState", "builder", "Landroidx/core/app/NotificationCompat$Builder;", "fetchBitmapFromURLAsync", "fetchArtUrl", "notificationBuilder", "addActions", "", "onCommand", "command", AppLinks.KEY_NAME_EXTRAS, "Landroid/os/Bundle;", "getPendingIntent", "starrysky_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SystemNotification extends BroadcastReceiver implements INotification {

    @NotNull
    private NotificationConfig config;

    @NotNull
    private final Context context;
    private boolean hasNextSong;
    private boolean hasPreSong;
    private long lastClickTime;

    @Nullable
    private PendingIntent mNextIntent;

    @Nullable
    private final android.app.NotificationManager mNotificationManager;

    @Nullable
    private PendingIntent mPauseIntent;

    @Nullable
    private PendingIntent mPlayIntent;

    @Nullable
    private PendingIntent mPreviousIntent;
    private boolean mStarted;

    @Nullable
    private PendingIntent mStopIntent;

    @Nullable
    private MediaSessionCompat.Token mediaSession;

    @NotNull
    private final String packageName;

    @NotNull
    private String playbackState;

    @Nullable
    private SongInfo songInfo;

    public /* synthetic */ SystemNotification(Context context, NotificationConfig notificationConfig, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? new NotificationConfig.Builder().build() : notificationConfig);
    }

    @Override // com.lzx.starrysky.notification.INotification
    public void onCommand(@Nullable String command, @Nullable Bundle extras) {
    }

    private final int addActions(NotificationCompat.Builder notificationBuilder) {
        int i;
        String string;
        int pauseDrawableRes;
        PendingIntent pendingIntent;
        String skipNextTitle;
        String string2;
        if (this.hasPreSong) {
            int skipPreviousDrawableRes = this.config.getSkipPreviousDrawableRes() != -1 ? this.config.getSkipPreviousDrawableRes() : R$drawable.ic_skip_previous_white_24dp;
            if (this.config.getSkipPreviousTitle().length() > 0) {
                string2 = this.config.getSkipPreviousTitle();
            } else {
                string2 = this.context.getString(R$string.label_previous);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            }
            notificationBuilder.addAction(skipPreviousDrawableRes, string2, this.mPreviousIntent);
            i = 1;
        } else {
            i = 0;
        }
        if (Intrinsics.areEqual(this.playbackState, PlaybackStage.PLAYING) || Intrinsics.areEqual(this.playbackState, PlaybackStage.BUFFERING)) {
            if (this.config.getLabelPlay().length() > 0) {
                string = this.config.getLabelPlay();
            } else {
                string = this.context.getString(R$string.label_pause);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            pauseDrawableRes = this.config.getPauseDrawableRes() != -1 ? this.config.getPauseDrawableRes() : R$drawable.ic_pause_white_24dp;
            pendingIntent = this.mPauseIntent;
        } else {
            if (this.config.getLabelPause().length() > 0) {
                string = this.config.getLabelPause();
            } else {
                string = this.context.getString(R$string.label_play);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            pauseDrawableRes = this.config.getPlayDrawableRes() != -1 ? this.config.getPlayDrawableRes() : R$drawable.ic_play_arrow_white_24dp;
            pendingIntent = this.mPlayIntent;
        }
        notificationBuilder.addAction(new NotificationCompat.Action(pauseDrawableRes, string, pendingIntent));
        if (this.hasNextSong) {
            int skipNextDrawableRes = this.config.getSkipNextDrawableRes() != -1 ? this.config.getSkipNextDrawableRes() : R$drawable.ic_skip_next_white_24dp;
            if (this.config.getSkipNextTitle().length() > 0) {
                skipNextTitle = this.config.getSkipNextTitle();
            } else {
                String string3 = this.context.getString(R$string.label_next);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                skipNextTitle = string3;
            }
            notificationBuilder.addAction(skipNextDrawableRes, skipNextTitle, this.mNextIntent);
        }
        return i;
    }

    private final Notification createNotification() {
        String songCover;
        Class<?> targetClass;
        SongInfo songInfo = this.songInfo;
        if (songInfo == null) {
            return null;
        }
        Bitmap coverBitmap = songInfo != null ? songInfo.getCoverBitmap() : null;
        if (coverBitmap == null) {
            SongInfo songInfo2 = this.songInfo;
            songCover = songInfo2 != null ? songInfo2.getSongCover() : null;
            if (songCover == null || songCover.length() == 0) {
                coverBitmap = BitmapFactory.decodeResource(this.context.getResources(), R$drawable.default_art);
            }
        } else {
            songCover = null;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationUtils notificationUtils = NotificationUtils.INSTANCE;
            Context context = this.context;
            android.app.NotificationManager notificationManager = this.mNotificationManager;
            Intrinsics.checkNotNull(notificationManager);
            notificationUtils.createNotificationChannel(context, notificationManager);
        }
        NotificationCompat.Builder builder = new NotificationCompat.Builder(this.context, "com.lzx.starrysky.MUSIC_CHANNEL_ID");
        NotificationCompat.Builder onlyAlertOnce = builder.setStyle(new NotificationCompat.MediaStyle().setShowActionsInCompactView(addActions(builder)).setShowCancelButton(true).setCancelButtonIntent(this.mStopIntent).setMediaSession(this.mediaSession)).setDeleteIntent(this.mStopIntent).setColorized(true).setSmallIcon(this.config.getSmallIconRes() != -1 ? this.config.getSmallIconRes() : R$drawable.ic_notification).setVisibility(1).setOnlyAlertOnce(true);
        SongInfo songInfo3 = this.songInfo;
        NotificationCompat.Builder contentTitle = onlyAlertOnce.setContentTitle(songInfo3 != null ? songInfo3.getSongName() : null);
        SongInfo songInfo4 = this.songInfo;
        contentTitle.setContentText(songInfo4 != null ? songInfo4.getArtist() : null).setLargeIcon(coverBitmap);
        String targetClass2 = this.config.getTargetClass();
        if (targetClass2 != null && targetClass2.length() != 0 && (targetClass = CommExtKt.getTargetClass(this.config.getTargetClass())) != null) {
            NotificationUtils notificationUtils2 = NotificationUtils.INSTANCE;
            Context context2 = this.context;
            NotificationConfig notificationConfig = this.config;
            builder.setContentIntent(notificationUtils2.createContentIntent(context2, notificationConfig, this.songInfo, notificationConfig.getTargetClassBundle(), targetClass));
        }
        setNotificationPlaybackState(builder);
        if (songCover != null && songCover.length() != 0) {
            fetchBitmapFromURLAsync(songCover, builder);
        }
        return builder.build();
    }

    private final void fetchBitmapFromURLAsync(String fetchArtUrl, final NotificationCompat.Builder notificationBuilder) {
        ImageLoader imageLoader$starrysky_release = StarrySky.INSTANCE.getImageLoader$starrysky_release();
        if (imageLoader$starrysky_release != null) {
            imageLoader$starrysky_release.load(fetchArtUrl, new ImageLoaderCallBack() { // from class: com.lzx.starrysky.notification.SystemNotification.fetchBitmapFromURLAsync.1
                @Override // com.lzx.starrysky.notification.imageloader.ImageLoaderCallBack
                public void onBitmapFailed(Drawable errorDrawable) {
                }

                @Override // com.lzx.starrysky.notification.imageloader.ImageLoaderCallBack
                public void onBitmapLoaded(Bitmap bitmap) {
                    if (bitmap == null) {
                        return;
                    }
                    notificationBuilder.setLargeIcon(bitmap);
                    android.app.NotificationManager notificationManager = this.mNotificationManager;
                    if (notificationManager != null) {
                        notificationManager.notify(412, notificationBuilder.build());
                    }
                }
            });
        }
    }

    private final PendingIntent getPendingIntent(String str) {
        return CommExtKt.getPendingIntent(this.context, 100, str);
    }

    private final void pauseMusic(Playback player) {
        if (player == null || !player.isPlaying()) {
            return;
        }
        player.pause();
    }

    private final void restoreMusic(Playback player) {
        SongInfo currSongInfo;
        if (player == null || (currSongInfo = player.getCurrSongInfo()) == null) {
            return;
        }
        player.play(currSongInfo, true);
    }

    private final void setNotificationPlaybackState(NotificationCompat.Builder builder) {
        if (this.mStarted) {
            builder.setOngoing(Intrinsics.areEqual(this.playbackState, PlaybackStage.PLAYING));
            return;
        }
        Context context = this.context;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.lzx.starrysky.service.MusicService");
        ((MusicService) context).stopForeground(true);
    }

    @NotNull
    public final NotificationConfig getConfig() {
        return this.config;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @Override // com.lzx.starrysky.notification.INotification
    public void onPlaybackStateChanged(@Nullable SongInfo songInfo, @NotNull String playbackState, boolean hasNextSong, boolean hasPreSong) {
        android.app.NotificationManager notificationManager;
        Intrinsics.checkNotNullParameter(playbackState, "playbackState");
        this.hasNextSong = hasNextSong;
        this.hasPreSong = hasPreSong;
        this.playbackState = playbackState;
        this.songInfo = songInfo;
        if (Intrinsics.areEqual(playbackState, PlaybackStage.IDLE)) {
            stopNotification();
            return;
        }
        Notification notificationCreateNotification = createNotification();
        if (notificationCreateNotification == null || Intrinsics.areEqual(playbackState, PlaybackStage.BUFFERING) || (notificationManager = this.mNotificationManager) == null) {
            return;
        }
        notificationManager.notify(412, notificationCreateNotification);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.content.BroadcastReceiver
    public void onReceive(@Nullable Context context, @Nullable Intent intent) {
        String action;
        if (intent == null || (action = intent.getAction()) == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.lastClickTime <= 1000) {
            return;
        }
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.lzx.starrysky.service.MusicService");
        MusicServiceBinder binder = ((MusicService) context).getBinder();
        Playback player = binder != null ? binder.getPlayer() : null;
        switch (action.hashCode()) {
            case -2019003894:
                if (action.equals("com.lzx.starrysky.next") && player != null) {
                    player.skipToNext();
                }
                break;
            case -2018938293:
                if (action.equals("com.lzx.starrysky.play")) {
                    restoreMusic(player);
                }
                break;
            case -2018932406:
                if (action.equals("com.lzx.starrysky.prev") && player != null) {
                    player.skipToPrevious();
                }
                break;
            case 1837113791:
                if (action.equals("com.lzx.starrysky.pause")) {
                    pauseMusic(player);
                }
                break;
        }
        this.lastClickTime = jCurrentTimeMillis;
    }

    public final void setConfig(@NotNull NotificationConfig notificationConfig) {
        Intrinsics.checkNotNullParameter(notificationConfig, "<set-?>");
        this.config = notificationConfig;
    }

    @Override // com.lzx.starrysky.notification.INotification
    public void setSessionToken(@Nullable MediaSessionCompat.Token mediaSession) {
        this.mediaSession = mediaSession;
    }

    @Override // com.lzx.starrysky.notification.INotification
    public void startNotification(@Nullable SongInfo songInfo, @NotNull String playbackState) throws Throwable {
        Notification notificationCreateNotification;
        Intrinsics.checkNotNullParameter(playbackState, "playbackState");
        this.playbackState = playbackState;
        SongInfo songInfo2 = this.songInfo;
        if (!Intrinsics.areEqual(songInfo2 != null ? songInfo2.getSongId() : null, songInfo != null ? songInfo.getSongId() : null)) {
            this.songInfo = songInfo;
            createNotification();
        }
        if (this.mStarted || (notificationCreateNotification = createNotification()) == null) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.lzx.starrysky.next");
        intentFilter.addAction("com.lzx.starrysky.pause");
        intentFilter.addAction("com.lzx.starrysky.play");
        intentFilter.addAction("com.lzx.starrysky.prev");
        if (Build.VERSION.SDK_INT >= 26) {
            this.context.registerReceiver(this, intentFilter, 4);
        } else {
            this.context.registerReceiver(this, intentFilter);
        }
        Context context = this.context;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.lzx.starrysky.service.MusicService");
        ((MusicService) context).customStartForeground(412, notificationCreateNotification);
        this.mStarted = true;
    }

    @Override // com.lzx.starrysky.notification.INotification
    public void stopNotification() {
        if (this.mStarted) {
            this.mStarted = false;
            try {
                android.app.NotificationManager notificationManager = this.mNotificationManager;
                if (notificationManager != null) {
                    notificationManager.cancel(412);
                }
                this.context.unregisterReceiver(this);
            } catch (IllegalArgumentException e) {
                e.printStackTrace();
            }
            Context context = this.context;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.lzx.starrysky.service.MusicService");
            ((MusicService) context).stopForeground(true);
        }
    }

    public SystemNotification(@NotNull Context context, @NotNull NotificationConfig config) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        this.context = context;
        this.config = config;
        this.playbackState = PlaybackStage.IDLE;
        Object systemService = context.getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        android.app.NotificationManager notificationManager = (android.app.NotificationManager) systemService;
        this.mNotificationManager = notificationManager;
        this.packageName = context.getApplicationContext().getPackageName();
        PendingIntent stopIntent = this.config.getStopIntent();
        this.mStopIntent = stopIntent == null ? getPendingIntent("com.lzx.starrysky.stop") : stopIntent;
        PendingIntent nextIntent = this.config.getNextIntent();
        this.mNextIntent = nextIntent == null ? getPendingIntent("com.lzx.starrysky.next") : nextIntent;
        PendingIntent preIntent = this.config.getPreIntent();
        this.mPreviousIntent = preIntent == null ? getPendingIntent("com.lzx.starrysky.prev") : preIntent;
        PendingIntent playIntent = this.config.getPlayIntent();
        this.mPlayIntent = playIntent == null ? getPendingIntent("com.lzx.starrysky.play") : playIntent;
        PendingIntent pauseIntent = this.config.getPauseIntent();
        this.mPauseIntent = pauseIntent == null ? getPendingIntent("com.lzx.starrysky.pause") : pauseIntent;
        notificationManager.cancelAll();
    }
}
