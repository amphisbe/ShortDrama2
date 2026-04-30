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
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat;
import com.facebook.bolts.AppLinks;
import com.lzx.starrysky.R$drawable;
import com.lzx.starrysky.SongInfo;
import com.lzx.starrysky.StarrySky;
import com.lzx.starrysky.manager.PlaybackStage;
import com.lzx.starrysky.notification.NotificationConfig;
import com.lzx.starrysky.notification.imageloader.ImageLoader;
import com.lzx.starrysky.notification.imageloader.ImageLoaderCallBack;
import com.lzx.starrysky.notification.utils.NotificationColorUtils;
import com.lzx.starrysky.notification.utils.NotificationUtils;
import com.lzx.starrysky.playback.Playback;
import com.lzx.starrysky.service.MusicService;
import com.lzx.starrysky.service.MusicServiceBinder;
import com.lzx.starrysky.utils.CommExtKt;
import com.lzx.starrysky.utils.TimerTaskManager;
import com.smartdigimkt.q0.b;
import com.smartdigimkt.v0.k;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 ^2\u00020\u00012\u00020\u0002:\u0001^B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ*\u00100\u001a\u0002012\b\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u00102\u001a\u00020\u001e2\u0006\u0010,\u001a\u00020%2\u0006\u0010-\u001a\u00020%H\u0016J\u0012\u00103\u001a\u0002012\b\u00104\u001a\u0004\u0018\u000105H\u0016J\u0012\u00106\u001a\u0002012\b\u00107\u001a\u0004\u0018\u000108H\u0002J\u0012\u00109\u001a\u0002012\b\u00107\u001a\u0004\u0018\u000108H\u0002J\u001c\u0010:\u001a\u0002012\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010;\u001a\u0004\u0018\u00010<H\u0016J\n\u0010=\u001a\u0004\u0018\u00010'H\u0002J\u0010\u0010>\u001a\u0002012\u0006\u0010?\u001a\u00020@H\u0002J\u0010\u0010A\u001a\u00020\u00102\u0006\u0010B\u001a\u00020%H\u0002J$\u0010C\u001a\u0002012\b\u0010D\u001a\u0004\u0018\u00010'2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010E\u001a\u00020FH\u0002J\u001a\u0010G\u001a\u0002012\u0006\u0010H\u001a\u00020\u001e2\b\u0010D\u001a\u0004\u0018\u00010'H\u0002J\u0018\u0010I\u001a\u0002012\u0006\u0010J\u001a\u00020%2\u0006\u0010K\u001a\u00020%H\u0002J\u0018\u0010L\u001a\u0002012\u0006\u0010J\u001a\u00020%2\u0006\u0010K\u001a\u00020%H\u0002J\u001a\u0010M\u001a\u0002012\b\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010N\u001a\u000201H\u0016J\u001c\u0010O\u001a\u0002012\b\u0010P\u001a\u0004\u0018\u00010\u001e2\b\u0010Q\u001a\u0004\u0018\u00010RH\u0016J\u0010\u0010S\u001a\u0002012\u0006\u0010T\u001a\u00020%H\u0002J\u0010\u0010U\u001a\u0002012\u0006\u0010V\u001a\u00020%H\u0002J\f\u0010W\u001a\u00020\u0013*\u00020\u001eH\u0002J\f\u0010X\u001a\u00020F*\u00020\u001eH\u0002J\f\u0010Y\u001a\u00020F*\u00020\u001eH\u0002J\f\u0010Z\u001a\u00020F*\u00020\u001eH\u0002J\u001c\u0010[\u001a\u00020F*\u00020%2\u0006\u0010\\\u001a\u00020\u001e2\u0006\u0010]\u001a\u00020\u001eH\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020+X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020%X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020%X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010.\u001a\u0004\u0018\u00010/X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006_"}, d2 = {"Lcom/lzx/starrysky/notification/CustomNotification;", "Landroid/content/BroadcastReceiver;", "Lcom/lzx/starrysky/notification/INotification;", AdminPermission.CONTEXT, "Landroid/content/Context;", b.i0, "Lcom/lzx/starrysky/notification/NotificationConfig;", "<init>", "(Landroid/content/Context;Lcom/lzx/starrysky/notification/NotificationConfig;)V", "getContext", "()Landroid/content/Context;", "getConfig", "()Lcom/lzx/starrysky/notification/NotificationConfig;", "setConfig", "(Lcom/lzx/starrysky/notification/NotificationConfig;)V", "remoteView", "Landroid/widget/RemoteViews;", "bigRemoteView", "playOrPauseIntent", "Landroid/app/PendingIntent;", "playIntent", "pauseIntent", "stopIntent", "nextIntent", "previousIntent", "favoriteIntent", "lyricsIntent", "downloadIntent", "closeIntent", "playbackState", "", "songInfo", "Lcom/lzx/starrysky/SongInfo;", "notificationManager", "Landroid/app/NotificationManager;", "packageName", "mStarted", "", "mNotification", "Landroid/app/Notification;", "colorUtils", "Lcom/lzx/starrysky/notification/utils/NotificationColorUtils;", "lastClickTime", "", "hasNextSong", "hasPreSong", "timerTaskManager", "Lcom/lzx/starrysky/utils/TimerTaskManager;", "onPlaybackStateChanged", "", "state", "setSessionToken", "mediaSession", "Landroid/support/v4/media/session/MediaSessionCompat$Token;", "pauseMusic", "player", "Lcom/lzx/starrysky/playback/Playback;", "restoreMusic", "onReceive", "intent", "Landroid/content/Intent;", "createNotification", "setNotificationPlaybackState", "builder", "Landroidx/core/app/NotificationCompat$Builder;", "createRemoteViews", "isBigRemoteViews", "updateRemoteViewUI", "notification", "smallIcon", "", "fetchBitmapFromURLAsync", "fetchArtUrl", "disableNextBtn", "disable", "isDark", "disablePreviousBtn", "startNotification", "stopNotification", "onCommand", "command", AppLinks.KEY_NAME_EXTRAS, "Landroid/os/Bundle;", "updateFavoriteUI", "isFavorite", "updateLyricsUI", "isChecked", "getPendingIntent", "getResId", "getResLayout", "getResDrawable", "getResDrawableByDark", "a", "b", "Companion", "starrysky_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CustomNotification extends BroadcastReceiver implements INotification {

    @NotNull
    public static final String ACTION_UPDATE_FAVORITE = "ACTION_UPDATE_FAVORITE";

    @NotNull
    public static final String ACTION_UPDATE_LYRICS = "ACTION_UPDATE_LYRICS";

    @Nullable
    private RemoteViews bigRemoteView;

    @NotNull
    private PendingIntent closeIntent;

    @NotNull
    private final NotificationColorUtils colorUtils;

    @NotNull
    private NotificationConfig config;

    @NotNull
    private final Context context;

    @NotNull
    private PendingIntent downloadIntent;

    @NotNull
    private PendingIntent favoriteIntent;
    private boolean hasNextSong;
    private boolean hasPreSong;
    private long lastClickTime;

    @NotNull
    private PendingIntent lyricsIntent;

    @Nullable
    private Notification mNotification;
    private boolean mStarted;

    @NotNull
    private PendingIntent nextIntent;

    @Nullable
    private final android.app.NotificationManager notificationManager;

    @NotNull
    private final String packageName;

    @NotNull
    private PendingIntent pauseIntent;

    @NotNull
    private PendingIntent playIntent;

    @NotNull
    private PendingIntent playOrPauseIntent;

    @NotNull
    private String playbackState;

    @NotNull
    private PendingIntent previousIntent;

    @Nullable
    private RemoteViews remoteView;

    @Nullable
    private SongInfo songInfo;

    @NotNull
    private PendingIntent stopIntent;

    @Nullable
    private TimerTaskManager timerTaskManager;

    public /* synthetic */ CustomNotification(Context context, NotificationConfig notificationConfig, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? new NotificationConfig.Builder().build() : notificationConfig);
    }

    @Override // com.lzx.starrysky.notification.INotification
    public void setSessionToken(@Nullable MediaSessionCompat.Token mediaSession) {
    }

    private final Notification createNotification() {
        if (this.songInfo == null) {
            return null;
        }
        int smallIconRes = this.config.getSmallIconRes() != -1 ? this.config.getSmallIconRes() : R$drawable.ic_notification;
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            NotificationUtils notificationUtils = NotificationUtils.INSTANCE;
            Context context = this.context;
            android.app.NotificationManager notificationManager = this.notificationManager;
            Intrinsics.checkNotNull(notificationManager);
            notificationUtils.createNotificationChannel(context, notificationManager);
        }
        NotificationCompat.Builder builder = new NotificationCompat.Builder(this.context, "com.lzx.starrysky.MUSIC_CHANNEL_ID");
        NotificationCompat.Builder visibility = builder.setOnlyAlertOnce(true).setSmallIcon(smallIconRes).setVisibility(1);
        SongInfo songInfo = this.songInfo;
        NotificationCompat.Builder contentTitle = visibility.setContentTitle(songInfo != null ? songInfo.getSongName() : null);
        SongInfo songInfo2 = this.songInfo;
        contentTitle.setContentText(songInfo2 != null ? songInfo2.getArtist() : null);
        Class<?> targetClass = CommExtKt.getTargetClass(this.config.getTargetClass());
        if (targetClass != null) {
            NotificationUtils notificationUtils2 = NotificationUtils.INSTANCE;
            Context context2 = this.context;
            NotificationConfig notificationConfig = this.config;
            builder.setContentIntent(notificationUtils2.createContentIntent(context2, notificationConfig, this.songInfo, notificationConfig.getTargetClassBundle(), targetClass));
        }
        this.remoteView = createRemoteViews(false);
        this.bigRemoteView = createRemoteViews(true);
        if (i >= 24) {
            builder.setCustomContentView(this.remoteView);
            builder.setCustomBigContentView(this.bigRemoteView);
        }
        setNotificationPlaybackState(builder);
        Notification notificationBuild = builder.build();
        this.mNotification = notificationBuild;
        if (notificationBuild != null) {
            notificationBuild.contentView = this.remoteView;
        }
        if (notificationBuild != null) {
            notificationBuild.bigContentView = this.bigRemoteView;
        }
        updateRemoteViewUI(notificationBuild, this.songInfo, smallIconRes);
        return this.mNotification;
    }

    private final RemoteViews createRemoteViews(boolean isBigRemoteViews) {
        RemoteViews remoteViews = isBigRemoteViews ? new RemoteViews(this.packageName, getResLayout("view_notify_big_play")) : new RemoteViews(this.packageName, getResLayout("view_notify_play"));
        remoteViews.setOnClickPendingIntent(getResId("img_notifyPlay"), this.playIntent);
        remoteViews.setOnClickPendingIntent(getResId("img_notifyPause"), this.pauseIntent);
        remoteViews.setOnClickPendingIntent(getResId("img_notifyStop"), this.stopIntent);
        remoteViews.setOnClickPendingIntent(getResId("img_notifyFavorite"), this.favoriteIntent);
        remoteViews.setOnClickPendingIntent(getResId("img_notifyLyrics"), this.lyricsIntent);
        remoteViews.setOnClickPendingIntent(getResId("img_notifyDownload"), this.downloadIntent);
        remoteViews.setOnClickPendingIntent(getResId("img_notifyNext"), this.nextIntent);
        remoteViews.setOnClickPendingIntent(getResId("img_notifyPre"), this.previousIntent);
        remoteViews.setOnClickPendingIntent(getResId("img_notifyClose"), this.closeIntent);
        remoteViews.setOnClickPendingIntent(getResId("img_notifyPlayOrPause"), this.playOrPauseIntent);
        return remoteViews;
    }

    private final void disableNextBtn(boolean disable, boolean isDark) {
        int resDrawableByDark = disable ? getResDrawableByDark(isDark, "notify_btn_dark_next_pressed", "notify_btn_light_next_pressed") : getResDrawableByDark(isDark, "notify_btn_dark_next_selector", "notify_btn_light_next_selector");
        RemoteViews remoteViews = this.remoteView;
        if (remoteViews != null) {
            remoteViews.setImageViewResource(getResId("img_notifyNext"), resDrawableByDark);
        }
        RemoteViews remoteViews2 = this.bigRemoteView;
        if (remoteViews2 != null) {
            remoteViews2.setImageViewResource(getResId("img_notifyNext"), resDrawableByDark);
        }
    }

    private final void disablePreviousBtn(boolean disable, boolean isDark) {
        int resDrawableByDark = disable ? getResDrawableByDark(isDark, "notify_btn_dark_prev_pressed", "notify_btn_light_prev_pressed") : getResDrawableByDark(isDark, "notify_btn_dark_prev_selector", "notify_btn_light_prev_selector");
        RemoteViews remoteViews = this.remoteView;
        if (remoteViews != null) {
            remoteViews.setImageViewResource(getResId("img_notifyPre"), resDrawableByDark);
        }
        RemoteViews remoteViews2 = this.bigRemoteView;
        if (remoteViews2 != null) {
            remoteViews2.setImageViewResource(getResId("img_notifyPre"), resDrawableByDark);
        }
    }

    private final void fetchBitmapFromURLAsync(String fetchArtUrl, final Notification notification) {
        ImageLoader imageLoader$starrysky_release = StarrySky.INSTANCE.getImageLoader$starrysky_release();
        if (imageLoader$starrysky_release != null) {
            imageLoader$starrysky_release.load(fetchArtUrl, new ImageLoaderCallBack() { // from class: com.lzx.starrysky.notification.CustomNotification.fetchBitmapFromURLAsync.1
                @Override // com.lzx.starrysky.notification.imageloader.ImageLoaderCallBack
                public void onBitmapFailed(Drawable errorDrawable) {
                }

                @Override // com.lzx.starrysky.notification.imageloader.ImageLoaderCallBack
                public void onBitmapLoaded(Bitmap bitmap) {
                    android.app.NotificationManager notificationManager;
                    if (bitmap != null) {
                        CustomNotification customNotification = CustomNotification.this;
                        Notification notification2 = notification;
                        RemoteViews remoteViews = customNotification.remoteView;
                        if (remoteViews != null) {
                            remoteViews.setImageViewBitmap(customNotification.getResId("img_notifyIcon"), bitmap);
                        }
                        RemoteViews remoteViews2 = customNotification.bigRemoteView;
                        if (remoteViews2 != null) {
                            remoteViews2.setImageViewBitmap(customNotification.getResId("img_notifyIcon"), bitmap);
                        }
                        if (customNotification.mNotification == null || (notificationManager = customNotification.notificationManager) == null) {
                            return;
                        }
                        notificationManager.notify(412, notification2);
                    }
                }
            });
        }
    }

    private final PendingIntent getPendingIntent(String str) {
        return CommExtKt.getPendingIntent(this.context, 100, str);
    }

    private final int getResDrawable(String str) {
        return CommExtKt.getResourceId(this.context, str, k.d);
    }

    private final int getResDrawableByDark(boolean z, String str, String str2) {
        return z ? getResDrawable(str) : getResDrawable(str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getResId(String str) {
        return CommExtKt.getResourceId(this.context, str, "id");
    }

    private final int getResLayout(String str) {
        return CommExtKt.getResourceId(this.context, str, "layout");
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
        if (!this.mStarted) {
            Context context = this.context;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.lzx.starrysky.service.MusicService");
            ((MusicService) context).stopForeground(true);
        }
        builder.setOngoing(Intrinsics.areEqual(this.playbackState, PlaybackStage.PLAYING));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startNotification$lambda$3(CustomNotification customNotification) {
        Context context = customNotification.context;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.lzx.starrysky.service.MusicService");
        MusicServiceBinder binder = ((MusicService) context).getBinder();
        Playback player = binder != null ? binder.getPlayer() : null;
        int iOrDef$default = (int) CommExtKt.orDef$default(player != null ? Long.valueOf(player.currentStreamPosition()) : null, 0L, 1, (Object) null);
        int iOrDef$default2 = (int) CommExtKt.orDef$default(player != null ? Long.valueOf(player.duration()) : null, 0L, 1, (Object) null);
        Notification notification = customNotification.mNotification;
        if (notification != null) {
            RemoteViews remoteViews = customNotification.bigRemoteView;
            if (remoteViews != null) {
                remoteViews.setProgressBar(customNotification.getResId("pro_notifyProgressBar"), iOrDef$default2, iOrDef$default, false);
            }
            RemoteViews remoteViews2 = customNotification.bigRemoteView;
            if (remoteViews2 != null) {
                remoteViews2.setTextViewText(customNotification.getResId("pro_notifyCurrProText"), CommExtKt.formatTime(iOrDef$default));
            }
            RemoteViews remoteViews3 = customNotification.bigRemoteView;
            if (remoteViews3 != null) {
                remoteViews3.setTextViewText(customNotification.getResId("pro_notifyTotalProText"), CommExtKt.formatTime(iOrDef$default2));
            }
            android.app.NotificationManager notificationManager = customNotification.notificationManager;
            if (notificationManager != null) {
                notificationManager.notify(412, notification);
            }
        }
    }

    private final void updateFavoriteUI(boolean isFavorite) {
        android.app.NotificationManager notificationManager;
        Notification notification = this.mNotification;
        if (notification == null) {
            return;
        }
        NotificationColorUtils notificationColorUtils = this.colorUtils;
        Context context = this.context;
        Intrinsics.checkNotNull(notification);
        boolean zIsDarkNotificationBar = notificationColorUtils.isDarkNotificationBar(context, notification);
        if (isFavorite) {
            RemoteViews remoteViews = this.bigRemoteView;
            if (remoteViews != null) {
                remoteViews.setImageViewResource(getResId("img_notifyFavorite"), getResDrawable("notify_btn_favorite_checked"));
            }
        } else {
            RemoteViews remoteViews2 = this.bigRemoteView;
            if (remoteViews2 != null) {
                remoteViews2.setImageViewResource(getResId("img_notifyFavorite"), getResDrawableByDark(zIsDarkNotificationBar, "notify_btn_dark_favorite_normal", "notify_btn_light_favorite_normal"));
            }
        }
        Notification notification2 = this.mNotification;
        if (notification2 == null || (notificationManager = this.notificationManager) == null) {
            return;
        }
        notificationManager.notify(412, notification2);
    }

    private final void updateLyricsUI(boolean isChecked) {
        android.app.NotificationManager notificationManager;
        Notification notification = this.mNotification;
        if (notification == null) {
            return;
        }
        NotificationColorUtils notificationColorUtils = this.colorUtils;
        Context context = this.context;
        Intrinsics.checkNotNull(notification);
        boolean zIsDarkNotificationBar = notificationColorUtils.isDarkNotificationBar(context, notification);
        if (isChecked) {
            RemoteViews remoteViews = this.bigRemoteView;
            if (remoteViews != null) {
                remoteViews.setImageViewResource(getResId("img_notifyLyrics"), getResDrawable("notify_btn_lyrics_checked"));
            }
        } else {
            RemoteViews remoteViews2 = this.bigRemoteView;
            if (remoteViews2 != null) {
                remoteViews2.setImageViewResource(getResId("img_notifyLyrics"), getResDrawableByDark(zIsDarkNotificationBar, "notify_btn_dark_lyrics_normal", "notify_btn_light_lyrics_normal"));
            }
        }
        Notification notification2 = this.mNotification;
        if (notification2 == null || (notificationManager = this.notificationManager) == null) {
            return;
        }
        notificationManager.notify(412, notification2);
    }

    private final void updateRemoteViewUI(Notification notification, SongInfo songInfo, int smallIcon) {
        String artist;
        Bitmap bitmap;
        String str;
        Bitmap bitmapDecodeResource;
        String songCover;
        String songName;
        boolean zIsDarkNotificationBar = this.colorUtils.isDarkNotificationBar(this.context, notification);
        Bitmap coverBitmap = songInfo != null ? songInfo.getCoverBitmap() : null;
        String str2 = "";
        if (songInfo == null || (artist = songInfo.getArtist()) == null) {
            artist = "";
        }
        if (songInfo != null && (songName = songInfo.getSongName()) != null) {
            str2 = songName;
        }
        RemoteViews remoteViews = this.remoteView;
        if (remoteViews != null) {
            remoteViews.setTextViewText(getResId("txt_notifySongName"), str2);
        }
        RemoteViews remoteViews2 = this.remoteView;
        if (remoteViews2 != null) {
            remoteViews2.setTextViewText(getResId("txt_notifyArtistName"), artist);
        }
        if (Intrinsics.areEqual(this.playbackState, PlaybackStage.PLAYING) || Intrinsics.areEqual(this.playbackState, PlaybackStage.BUFFERING)) {
            bitmap = coverBitmap;
            str = "notify_btn_light_pause_selector";
            String str3 = zIsDarkNotificationBar ? "notify_btn_dark_pause_selector" : str;
            RemoteViews remoteViews3 = this.remoteView;
            if (remoteViews3 != null) {
                remoteViews3.setImageViewResource(getResId("img_notifyPlayOrPause"), getResDrawable(str3));
            }
        } else {
            String str4 = zIsDarkNotificationBar ? "notify_btn_dark_play_selector" : "notify_btn_light_play_selector";
            bitmap = coverBitmap;
            RemoteViews remoteViews4 = this.remoteView;
            str = "notify_btn_light_pause_selector";
            if (remoteViews4 != null) {
                remoteViews4.setImageViewResource(getResId("img_notifyPlayOrPause"), getResDrawable(str4));
            }
        }
        RemoteViews remoteViews5 = this.bigRemoteView;
        if (remoteViews5 != null) {
            remoteViews5.setTextViewText(getResId("txt_notifySongName"), str2);
        }
        RemoteViews remoteViews6 = this.bigRemoteView;
        if (remoteViews6 != null) {
            remoteViews6.setTextViewText(getResId("txt_notifyArtistName"), artist);
        }
        if (Intrinsics.areEqual(this.playbackState, PlaybackStage.PLAYING) || Intrinsics.areEqual(this.playbackState, PlaybackStage.BUFFERING)) {
            String str5 = zIsDarkNotificationBar ? "notify_btn_dark_pause_selector" : str;
            RemoteViews remoteViews7 = this.bigRemoteView;
            if (remoteViews7 != null) {
                remoteViews7.setImageViewResource(getResId("img_notifyPlayOrPause"), getResDrawable(str5));
            }
        } else {
            String str6 = zIsDarkNotificationBar ? "notify_btn_dark_play_selector" : "notify_btn_light_play_selector";
            RemoteViews remoteViews8 = this.bigRemoteView;
            if (remoteViews8 != null) {
                remoteViews8.setImageViewResource(getResId("img_notifyPlayOrPause"), getResDrawable(str6));
            }
        }
        RemoteViews remoteViews9 = this.bigRemoteView;
        if (remoteViews9 != null) {
            remoteViews9.setImageViewResource(getResId("img_notifyFavorite"), getResDrawableByDark(zIsDarkNotificationBar, "notify_btn_dark_favorite_normal", "notify_btn_light_favorite_normal"));
        }
        RemoteViews remoteViews10 = this.bigRemoteView;
        if (remoteViews10 != null) {
            remoteViews10.setImageViewResource(getResId("img_notifyLyrics"), getResDrawableByDark(zIsDarkNotificationBar, "notify_btn_dark_lyrics_normal", "notify_btn_light_lyrics_normal"));
        }
        RemoteViews remoteViews11 = this.bigRemoteView;
        if (remoteViews11 != null) {
            remoteViews11.setImageViewResource(getResId("img_notifyDownload"), getResDrawableByDark(zIsDarkNotificationBar, "notify_btn_dark_download_normal", "notify_btn_light_download_normal"));
        }
        disableNextBtn(this.hasNextSong, zIsDarkNotificationBar);
        disablePreviousBtn(this.hasPreSong, zIsDarkNotificationBar);
        if (bitmap == null) {
            songCover = songInfo != null ? songInfo.getSongCover() : null;
            bitmapDecodeResource = (songCover == null || songCover.length() == 0) ? BitmapFactory.decodeResource(this.context.getResources(), R$drawable.default_art) : bitmap;
        } else {
            bitmapDecodeResource = bitmap;
            songCover = null;
        }
        if (bitmapDecodeResource != null) {
            RemoteViews remoteViews12 = this.remoteView;
            if (remoteViews12 != null) {
                remoteViews12.setImageViewBitmap(getResId("img_notifyIcon"), bitmapDecodeResource);
            }
            RemoteViews remoteViews13 = this.bigRemoteView;
            if (remoteViews13 != null) {
                remoteViews13.setImageViewBitmap(getResId("img_notifyIcon"), bitmapDecodeResource);
            }
        }
        android.app.NotificationManager notificationManager = this.notificationManager;
        if (notificationManager != null) {
            notificationManager.notify(412, notification);
        }
        if (songCover == null || songCover.length() == 0) {
            return;
        }
        fetchBitmapFromURLAsync(songCover, notification);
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
    public void onCommand(@Nullable String command, @Nullable Bundle extras) {
        if (Intrinsics.areEqual(command, ACTION_UPDATE_FAVORITE)) {
            updateFavoriteUI(CommExtKt.orDef$default(extras != null ? Boolean.valueOf(extras.getBoolean("isFavorite")) : null, false, 1, (Object) null));
        } else if (Intrinsics.areEqual(command, ACTION_UPDATE_LYRICS)) {
            updateLyricsUI(CommExtKt.orDef$default(extras != null ? Boolean.valueOf(extras.getBoolean("isChecked")) : null, false, 1, (Object) null));
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004c  */
    @Override // com.lzx.starrysky.notification.INotification
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onPlaybackStateChanged(@org.jetbrains.annotations.Nullable com.lzx.starrysky.SongInfo r4, @org.jetbrains.annotations.NotNull java.lang.String r5, boolean r6, boolean r7) {
        /*
            r3 = this;
            java.lang.String r0 = "state"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r3.hasNextSong = r6
            r3.hasPreSong = r7
            r3.playbackState = r5
            r3.songInfo = r4
            int r4 = r5.hashCode()
            java.lang.String r6 = "IDLE"
            java.lang.String r7 = "pro_notifyProgressBar"
            switch(r4) {
                case 2242516: goto L45;
                case 66247144: goto L3c;
                case 75902422: goto L33;
                case 224418830: goto L19;
                default: goto L18;
            }
        L18:
            goto L59
        L19:
            java.lang.String r4 = "PLAYING"
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L59
            int r4 = r3.getResId(r7)
            if (r4 == 0) goto L59
            com.lzx.starrysky.utils.TimerTaskManager r4 = r3.timerTaskManager
            if (r4 == 0) goto L59
            r7 = 1
            r0 = 0
            r1 = 0
            com.lzx.starrysky.utils.TimerTaskManager.startToUpdateProgress$default(r4, r1, r7, r0)
            goto L59
        L33:
            java.lang.String r4 = "PAUSE"
            boolean r4 = r5.equals(r4)
            if (r4 != 0) goto L4c
            goto L59
        L3c:
            java.lang.String r4 = "ERROR"
            boolean r4 = r5.equals(r4)
            if (r4 != 0) goto L4c
            goto L59
        L45:
            boolean r4 = r5.equals(r6)
            if (r4 != 0) goto L4c
            goto L59
        L4c:
            int r4 = r3.getResId(r7)
            if (r4 == 0) goto L59
            com.lzx.starrysky.utils.TimerTaskManager r4 = r3.timerTaskManager
            if (r4 == 0) goto L59
            r4.stopToUpdateProgress()
        L59:
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r6)
            if (r4 == 0) goto L63
            r3.stopNotification()
            return
        L63:
            android.app.Notification r4 = r3.createNotification()
            if (r4 == 0) goto L7a
            java.lang.String r6 = "BUFFERING"
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r6)
            if (r5 != 0) goto L7a
            android.app.NotificationManager r5 = r3.notificationManager
            if (r5 == 0) goto L7a
            r6 = 412(0x19c, float:5.77E-43)
            r5.notify(r6, r4)
        L7a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lzx.starrysky.notification.CustomNotification.onPlaybackStateChanged(com.lzx.starrysky.SongInfo, java.lang.String, boolean, boolean):void");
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
            case -1822587890:
                if (action.equals("com.lzx.starrysky.play_or_pause")) {
                    if (!Intrinsics.areEqual(this.playbackState, PlaybackStage.PLAYING)) {
                        restoreMusic(player);
                    } else {
                        pauseMusic(player);
                    }
                }
                break;
            case 1825429953:
                if (action.equals("com.lzx.starrysky.close")) {
                    stopNotification();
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
    public void startNotification(@Nullable SongInfo songInfo, @NotNull String playbackState) throws Throwable {
        TimerTaskManager timerTaskManager;
        TimerTaskManager timerTaskManager2;
        Notification notificationCreateNotification;
        Intrinsics.checkNotNullParameter(playbackState, "playbackState");
        this.playbackState = playbackState;
        SongInfo songInfo2 = this.songInfo;
        if (!Intrinsics.areEqual(songInfo2 != null ? songInfo2.getSongId() : null, songInfo != null ? songInfo.getSongId() : null)) {
            this.songInfo = songInfo;
            createNotification();
        }
        if (!this.mStarted && (notificationCreateNotification = createNotification()) != null) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("com.lzx.starrysky.next");
            intentFilter.addAction("com.lzx.starrysky.pause");
            intentFilter.addAction("com.lzx.starrysky.play");
            intentFilter.addAction("com.lzx.starrysky.prev");
            intentFilter.addAction("com.lzx.starrysky.play_or_pause");
            intentFilter.addAction("com.lzx.starrysky.close");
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
        if (this.timerTaskManager == null && getResId("pro_notifyProgressBar") != 0) {
            TimerTaskManager timerTaskManager3 = new TimerTaskManager();
            this.timerTaskManager = timerTaskManager3;
            timerTaskManager3.setUpdateProgressTask(new Runnable() { // from class: com.lzx.starrysky.notification.IL1Iii
                @Override // java.lang.Runnable
                public final void run() {
                    CustomNotification.startNotification$lambda$3(this.f8376ill);
                }
            });
        }
        Context context2 = this.context;
        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type com.lzx.starrysky.service.MusicService");
        MusicServiceBinder binder = ((MusicService) context2).getBinder();
        Playback player = binder != null ? binder.getPlayer() : null;
        if (player == null || !player.isPlaying() || (timerTaskManager = this.timerTaskManager) == null || timerTaskManager.getIsRunning() || getResId("pro_notifyProgressBar") == 0 || (timerTaskManager2 = this.timerTaskManager) == null) {
            return;
        }
        TimerTaskManager.startToUpdateProgress$default(timerTaskManager2, 0L, 1, null);
    }

    @Override // com.lzx.starrysky.notification.INotification
    public void stopNotification() {
        if (this.mStarted) {
            this.mStarted = false;
            try {
                android.app.NotificationManager notificationManager = this.notificationManager;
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
        if (getResId("pro_notifyProgressBar") != 0) {
            TimerTaskManager timerTaskManager = this.timerTaskManager;
            if (timerTaskManager != null) {
                timerTaskManager.removeUpdateProgressTask();
            }
            this.timerTaskManager = null;
        }
    }

    public CustomNotification(@NotNull Context context, @NotNull NotificationConfig config) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        this.context = context;
        this.config = config;
        this.playbackState = PlaybackStage.IDLE;
        Object systemService = context.getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        android.app.NotificationManager notificationManager = (android.app.NotificationManager) systemService;
        this.notificationManager = notificationManager;
        this.packageName = context.getApplicationContext().getPackageName();
        this.colorUtils = new NotificationColorUtils();
        PendingIntent playOrPauseIntent = this.config.getPlayOrPauseIntent();
        this.playOrPauseIntent = playOrPauseIntent == null ? getPendingIntent("com.lzx.starrysky.play_or_pause") : playOrPauseIntent;
        PendingIntent playIntent = this.config.getPlayIntent();
        this.playIntent = playIntent == null ? getPendingIntent("com.lzx.starrysky.play") : playIntent;
        PendingIntent pauseIntent = this.config.getPauseIntent();
        this.pauseIntent = pauseIntent == null ? getPendingIntent("com.lzx.starrysky.pause") : pauseIntent;
        PendingIntent stopIntent = this.config.getStopIntent();
        this.stopIntent = stopIntent == null ? getPendingIntent("com.lzx.starrysky.stop") : stopIntent;
        PendingIntent nextIntent = this.config.getNextIntent();
        this.nextIntent = nextIntent == null ? getPendingIntent("com.lzx.starrysky.next") : nextIntent;
        PendingIntent preIntent = this.config.getPreIntent();
        this.previousIntent = preIntent == null ? getPendingIntent("com.lzx.starrysky.prev") : preIntent;
        PendingIntent favoriteIntent = this.config.getFavoriteIntent();
        this.favoriteIntent = favoriteIntent == null ? getPendingIntent("com.lzx.starrysky.favorite") : favoriteIntent;
        PendingIntent lyricsIntent = this.config.getLyricsIntent();
        this.lyricsIntent = lyricsIntent == null ? getPendingIntent("com.lzx.starrysky.lyrics") : lyricsIntent;
        PendingIntent downloadIntent = this.config.getDownloadIntent();
        this.downloadIntent = downloadIntent == null ? getPendingIntent("com.lzx.starrysky.download") : downloadIntent;
        PendingIntent closeIntent = this.config.getCloseIntent();
        this.closeIntent = closeIntent == null ? getPendingIntent("com.lzx.starrysky.close") : closeIntent;
        notificationManager.cancelAll();
    }
}
