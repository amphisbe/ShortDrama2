package com.lzx.starrysky.notification;

import android.os.Bundle;
import android.support.v4.media.session.MediaSessionCompat;
import com.facebook.bolts.AppLinks;
import com.lzx.starrysky.SongInfo;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014J\u001a\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\u0003H&J\u001c\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\fH&J*\u0010\r\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH&J\u0012\u0010\u0011\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H&¨\u0006\u0015"}, d2 = {"Lcom/lzx/starrysky/notification/INotification;", "", "startNotification", "", "songInfo", "Lcom/lzx/starrysky/SongInfo;", "playbackState", "", "stopNotification", "onCommand", "command", AppLinks.KEY_NAME_EXTRAS, "Landroid/os/Bundle;", "onPlaybackStateChanged", "hasNextSong", "", "hasPreSong", "setSessionToken", "mediaSession", "Landroid/support/v4/media/session/MediaSessionCompat$Token;", "Companion", "starrysky_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface INotification {

    @NotNull
    public static final String ACTION_CLOSE = "com.lzx.starrysky.close";

    @NotNull
    public static final String ACTION_DOWNLOAD = "com.lzx.starrysky.download";

    @NotNull
    public static final String ACTION_FAVORITE = "com.lzx.starrysky.favorite";

    @NotNull
    public static final String ACTION_INTENT_CLICK = "com.lzx.starrysky.EXTRY_NOTIFICATION_TO_MAINACTIVITY";

    @NotNull
    public static final String ACTION_LYRICS = "com.lzx.starrysky.lyrics";

    @NotNull
    public static final String ACTION_NEXT = "com.lzx.starrysky.next";

    @NotNull
    public static final String ACTION_PAUSE = "com.lzx.starrysky.pause";

    @NotNull
    public static final String ACTION_PLAY = "com.lzx.starrysky.play";

    @NotNull
    public static final String ACTION_PLAY_OR_PAUSE = "com.lzx.starrysky.play_or_pause";

    @NotNull
    public static final String ACTION_PREV = "com.lzx.starrysky.prev";

    @NotNull
    public static final String ACTION_STOP = "com.lzx.starrysky.stop";

    @NotNull
    public static final String CHANNEL_ID = "com.lzx.starrysky.MUSIC_CHANNEL_ID";
    public static final int CUSTOM_NOTIFICATION = 2;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @NotNull
    public static final String DRAWABLE_NOTIFY_BTN_DARK_DOWNLOAD = "notify_btn_dark_download_normal";

    @NotNull
    public static final String DRAWABLE_NOTIFY_BTN_DARK_FAVORITE = "notify_btn_dark_favorite_normal";

    @NotNull
    public static final String DRAWABLE_NOTIFY_BTN_DARK_LYRICS = "notify_btn_dark_lyrics_normal";

    @NotNull
    public static final String DRAWABLE_NOTIFY_BTN_DARK_NEXT_PRESSED = "notify_btn_dark_next_pressed";

    @NotNull
    public static final String DRAWABLE_NOTIFY_BTN_DARK_NEXT_SELECTOR = "notify_btn_dark_next_selector";

    @NotNull
    public static final String DRAWABLE_NOTIFY_BTN_DARK_PAUSE_SELECTOR = "notify_btn_dark_pause_selector";

    @NotNull
    public static final String DRAWABLE_NOTIFY_BTN_DARK_PLAY_SELECTOR = "notify_btn_dark_play_selector";

    @NotNull
    public static final String DRAWABLE_NOTIFY_BTN_DARK_PREV_PRESSED = "notify_btn_dark_prev_pressed";

    @NotNull
    public static final String DRAWABLE_NOTIFY_BTN_DARK_PREV_SELECTOR = "notify_btn_dark_prev_selector";

    @NotNull
    public static final String DRAWABLE_NOTIFY_BTN_FAVORITE = "notify_btn_favorite_checked";

    @NotNull
    public static final String DRAWABLE_NOTIFY_BTN_LIGHT_DOWNLOAD = "notify_btn_light_download_normal";

    @NotNull
    public static final String DRAWABLE_NOTIFY_BTN_LIGHT_FAVORITE = "notify_btn_light_favorite_normal";

    @NotNull
    public static final String DRAWABLE_NOTIFY_BTN_LIGHT_LYRICS = "notify_btn_light_lyrics_normal";

    @NotNull
    public static final String DRAWABLE_NOTIFY_BTN_LIGHT_NEXT_PRESSED = "notify_btn_light_next_pressed";

    @NotNull
    public static final String DRAWABLE_NOTIFY_BTN_LIGHT_NEXT_SELECTOR = "notify_btn_light_next_selector";

    @NotNull
    public static final String DRAWABLE_NOTIFY_BTN_LIGHT_PAUSE_SELECTOR = "notify_btn_light_pause_selector";

    @NotNull
    public static final String DRAWABLE_NOTIFY_BTN_LIGHT_PLAY_SELECTOR = "notify_btn_light_play_selector";

    @NotNull
    public static final String DRAWABLE_NOTIFY_BTN_LIGHT_PREV_PRESSED = "notify_btn_light_prev_pressed";

    @NotNull
    public static final String DRAWABLE_NOTIFY_BTN_LIGHT_PREV_SELECTOR = "notify_btn_light_prev_selector";

    @NotNull
    public static final String DRAWABLE_NOTIFY_BTN_LYRICS = "notify_btn_lyrics_checked";

    @NotNull
    public static final String ID_CURR_PRO_TEXT = "pro_notifyCurrProText";

    @NotNull
    public static final String ID_IMG_NOTIFY_CLOSE = "img_notifyClose";

    @NotNull
    public static final String ID_IMG_NOTIFY_DOWNLOAD = "img_notifyDownload";

    @NotNull
    public static final String ID_IMG_NOTIFY_FAVORITE = "img_notifyFavorite";

    @NotNull
    public static final String ID_IMG_NOTIFY_ICON = "img_notifyIcon";

    @NotNull
    public static final String ID_IMG_NOTIFY_LYRICS = "img_notifyLyrics";

    @NotNull
    public static final String ID_IMG_NOTIFY_NEXT = "img_notifyNext";

    @NotNull
    public static final String ID_IMG_NOTIFY_PAUSE = "img_notifyPause";

    @NotNull
    public static final String ID_IMG_NOTIFY_PLAY = "img_notifyPlay";

    @NotNull
    public static final String ID_IMG_NOTIFY_PLAY_OR_PAUSE = "img_notifyPlayOrPause";

    @NotNull
    public static final String ID_IMG_NOTIFY_PRE = "img_notifyPre";

    @NotNull
    public static final String ID_IMG_NOTIFY_STOP = "img_notifyStop";

    @NotNull
    public static final String ID_PROGRESSBAR = "pro_notifyProgressBar";

    @NotNull
    public static final String ID_TOTAL_PRO_TEXT = "pro_notifyTotalProText";

    @NotNull
    public static final String ID_TXT_NOTIFY_ARTISTNAME = "txt_notifyArtistName";

    @NotNull
    public static final String ID_TXT_NOTIFY_SONGNAME = "txt_notifySongName";

    @NotNull
    public static final String LAYOUT_NOTIFY_BIG_PLAY = "view_notify_big_play";

    @NotNull
    public static final String LAYOUT_NOTIFY_PLAY = "view_notify_play";
    public static final int NOTIFICATION_ID = 412;
    public static final int REQUEST_CODE = 100;
    public static final int SYSTEM_NOTIFICATION = 1;
    public static final int TIME_INTERVAL = 1000;

    void onCommand(@Nullable String command, @Nullable Bundle extras);

    void onPlaybackStateChanged(@Nullable SongInfo songInfo, @NotNull String playbackState, boolean hasNextSong, boolean hasPreSong);

    void setSessionToken(@Nullable MediaSessionCompat.Token mediaSession);

    void startNotification(@Nullable SongInfo songInfo, @NotNull String playbackState);

    void stopNotification();

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b3\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006="}, d2 = {"Lcom/lzx/starrysky/notification/INotification$Companion;", "", "<init>", "()V", "SYSTEM_NOTIFICATION", "", "CUSTOM_NOTIFICATION", "NOTIFICATION_ID", "REQUEST_CODE", "ACTION_PLAY_OR_PAUSE", "", "ACTION_PAUSE", "ACTION_PLAY", "ACTION_PREV", "ACTION_NEXT", "ACTION_STOP", "ACTION_CLOSE", "ACTION_FAVORITE", "ACTION_LYRICS", "ACTION_DOWNLOAD", "ACTION_INTENT_CLICK", "CHANNEL_ID", "LAYOUT_NOTIFY_PLAY", "LAYOUT_NOTIFY_BIG_PLAY", "ID_IMG_NOTIFY_PLAY", "ID_IMG_NOTIFY_PAUSE", "ID_IMG_NOTIFY_STOP", "ID_IMG_NOTIFY_FAVORITE", "ID_IMG_NOTIFY_LYRICS", "ID_IMG_NOTIFY_DOWNLOAD", "ID_IMG_NOTIFY_PLAY_OR_PAUSE", "ID_IMG_NOTIFY_NEXT", "ID_IMG_NOTIFY_PRE", "ID_IMG_NOTIFY_CLOSE", "ID_IMG_NOTIFY_ICON", "ID_TXT_NOTIFY_SONGNAME", "ID_TXT_NOTIFY_ARTISTNAME", "ID_PROGRESSBAR", "ID_CURR_PRO_TEXT", "ID_TOTAL_PRO_TEXT", "DRAWABLE_NOTIFY_BTN_FAVORITE", "DRAWABLE_NOTIFY_BTN_LYRICS", "DRAWABLE_NOTIFY_BTN_LIGHT_PLAY_SELECTOR", "DRAWABLE_NOTIFY_BTN_LIGHT_PAUSE_SELECTOR", "DRAWABLE_NOTIFY_BTN_LIGHT_FAVORITE", "DRAWABLE_NOTIFY_BTN_LIGHT_LYRICS", "DRAWABLE_NOTIFY_BTN_LIGHT_DOWNLOAD", "DRAWABLE_NOTIFY_BTN_LIGHT_NEXT_PRESSED", "DRAWABLE_NOTIFY_BTN_LIGHT_NEXT_SELECTOR", "DRAWABLE_NOTIFY_BTN_LIGHT_PREV_PRESSED", "DRAWABLE_NOTIFY_BTN_LIGHT_PREV_SELECTOR", "DRAWABLE_NOTIFY_BTN_DARK_PLAY_SELECTOR", "DRAWABLE_NOTIFY_BTN_DARK_PAUSE_SELECTOR", "DRAWABLE_NOTIFY_BTN_DARK_FAVORITE", "DRAWABLE_NOTIFY_BTN_DARK_LYRICS", "DRAWABLE_NOTIFY_BTN_DARK_DOWNLOAD", "DRAWABLE_NOTIFY_BTN_DARK_NEXT_PRESSED", "DRAWABLE_NOTIFY_BTN_DARK_NEXT_SELECTOR", "DRAWABLE_NOTIFY_BTN_DARK_PREV_PRESSED", "DRAWABLE_NOTIFY_BTN_DARK_PREV_SELECTOR", "TIME_INTERVAL", "starrysky_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public static final String ACTION_CLOSE = "com.lzx.starrysky.close";

        @NotNull
        public static final String ACTION_DOWNLOAD = "com.lzx.starrysky.download";

        @NotNull
        public static final String ACTION_FAVORITE = "com.lzx.starrysky.favorite";

        @NotNull
        public static final String ACTION_INTENT_CLICK = "com.lzx.starrysky.EXTRY_NOTIFICATION_TO_MAINACTIVITY";

        @NotNull
        public static final String ACTION_LYRICS = "com.lzx.starrysky.lyrics";

        @NotNull
        public static final String ACTION_NEXT = "com.lzx.starrysky.next";

        @NotNull
        public static final String ACTION_PAUSE = "com.lzx.starrysky.pause";

        @NotNull
        public static final String ACTION_PLAY = "com.lzx.starrysky.play";

        @NotNull
        public static final String ACTION_PLAY_OR_PAUSE = "com.lzx.starrysky.play_or_pause";

        @NotNull
        public static final String ACTION_PREV = "com.lzx.starrysky.prev";

        @NotNull
        public static final String ACTION_STOP = "com.lzx.starrysky.stop";

        @NotNull
        public static final String CHANNEL_ID = "com.lzx.starrysky.MUSIC_CHANNEL_ID";
        public static final int CUSTOM_NOTIFICATION = 2;

        @NotNull
        public static final String DRAWABLE_NOTIFY_BTN_DARK_DOWNLOAD = "notify_btn_dark_download_normal";

        @NotNull
        public static final String DRAWABLE_NOTIFY_BTN_DARK_FAVORITE = "notify_btn_dark_favorite_normal";

        @NotNull
        public static final String DRAWABLE_NOTIFY_BTN_DARK_LYRICS = "notify_btn_dark_lyrics_normal";

        @NotNull
        public static final String DRAWABLE_NOTIFY_BTN_DARK_NEXT_PRESSED = "notify_btn_dark_next_pressed";

        @NotNull
        public static final String DRAWABLE_NOTIFY_BTN_DARK_NEXT_SELECTOR = "notify_btn_dark_next_selector";

        @NotNull
        public static final String DRAWABLE_NOTIFY_BTN_DARK_PAUSE_SELECTOR = "notify_btn_dark_pause_selector";

        @NotNull
        public static final String DRAWABLE_NOTIFY_BTN_DARK_PLAY_SELECTOR = "notify_btn_dark_play_selector";

        @NotNull
        public static final String DRAWABLE_NOTIFY_BTN_DARK_PREV_PRESSED = "notify_btn_dark_prev_pressed";

        @NotNull
        public static final String DRAWABLE_NOTIFY_BTN_DARK_PREV_SELECTOR = "notify_btn_dark_prev_selector";

        @NotNull
        public static final String DRAWABLE_NOTIFY_BTN_FAVORITE = "notify_btn_favorite_checked";

        @NotNull
        public static final String DRAWABLE_NOTIFY_BTN_LIGHT_DOWNLOAD = "notify_btn_light_download_normal";

        @NotNull
        public static final String DRAWABLE_NOTIFY_BTN_LIGHT_FAVORITE = "notify_btn_light_favorite_normal";

        @NotNull
        public static final String DRAWABLE_NOTIFY_BTN_LIGHT_LYRICS = "notify_btn_light_lyrics_normal";

        @NotNull
        public static final String DRAWABLE_NOTIFY_BTN_LIGHT_NEXT_PRESSED = "notify_btn_light_next_pressed";

        @NotNull
        public static final String DRAWABLE_NOTIFY_BTN_LIGHT_NEXT_SELECTOR = "notify_btn_light_next_selector";

        @NotNull
        public static final String DRAWABLE_NOTIFY_BTN_LIGHT_PAUSE_SELECTOR = "notify_btn_light_pause_selector";

        @NotNull
        public static final String DRAWABLE_NOTIFY_BTN_LIGHT_PLAY_SELECTOR = "notify_btn_light_play_selector";

        @NotNull
        public static final String DRAWABLE_NOTIFY_BTN_LIGHT_PREV_PRESSED = "notify_btn_light_prev_pressed";

        @NotNull
        public static final String DRAWABLE_NOTIFY_BTN_LIGHT_PREV_SELECTOR = "notify_btn_light_prev_selector";

        @NotNull
        public static final String DRAWABLE_NOTIFY_BTN_LYRICS = "notify_btn_lyrics_checked";

        @NotNull
        public static final String ID_CURR_PRO_TEXT = "pro_notifyCurrProText";

        @NotNull
        public static final String ID_IMG_NOTIFY_CLOSE = "img_notifyClose";

        @NotNull
        public static final String ID_IMG_NOTIFY_DOWNLOAD = "img_notifyDownload";

        @NotNull
        public static final String ID_IMG_NOTIFY_FAVORITE = "img_notifyFavorite";

        @NotNull
        public static final String ID_IMG_NOTIFY_ICON = "img_notifyIcon";

        @NotNull
        public static final String ID_IMG_NOTIFY_LYRICS = "img_notifyLyrics";

        @NotNull
        public static final String ID_IMG_NOTIFY_NEXT = "img_notifyNext";

        @NotNull
        public static final String ID_IMG_NOTIFY_PAUSE = "img_notifyPause";

        @NotNull
        public static final String ID_IMG_NOTIFY_PLAY = "img_notifyPlay";

        @NotNull
        public static final String ID_IMG_NOTIFY_PLAY_OR_PAUSE = "img_notifyPlayOrPause";

        @NotNull
        public static final String ID_IMG_NOTIFY_PRE = "img_notifyPre";

        @NotNull
        public static final String ID_IMG_NOTIFY_STOP = "img_notifyStop";

        @NotNull
        public static final String ID_PROGRESSBAR = "pro_notifyProgressBar";

        @NotNull
        public static final String ID_TOTAL_PRO_TEXT = "pro_notifyTotalProText";

        @NotNull
        public static final String ID_TXT_NOTIFY_ARTISTNAME = "txt_notifyArtistName";

        @NotNull
        public static final String ID_TXT_NOTIFY_SONGNAME = "txt_notifySongName";

        @NotNull
        public static final String LAYOUT_NOTIFY_BIG_PLAY = "view_notify_big_play";

        @NotNull
        public static final String LAYOUT_NOTIFY_PLAY = "view_notify_play";
        public static final int NOTIFICATION_ID = 412;
        public static final int REQUEST_CODE = 100;
        public static final int SYSTEM_NOTIFICATION = 1;
        public static final int TIME_INTERVAL = 1000;

        private Companion() {
        }
    }
}
