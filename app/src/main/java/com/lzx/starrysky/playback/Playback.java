package com.lzx.starrysky.playback;

import androidx.mediarouter.media.MediaRouteProviderProtocol;
import com.lzx.starrysky.SongInfo;
import com.novelah.net.request.CardOverTurnRequest;
import com.smartdigimkt.expressad.advanced.js.NativeAdvancedJsUtils;
import com.smartdigimkt.q0.b;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000 +2\u00020\u0001:\u0002+,J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\u0007H&J\b\u0010\t\u001a\u00020\u0007H&J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H&J\b\u0010\u0014\u001a\u00020\u0013H&J\n\u0010\u0015\u001a\u0004\u0018\u00010\u0016H&J\b\u0010\u0017\u001a\u00020\u0003H&J\b\u0010\u0018\u001a\u00020\u0011H&J\u0018\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u0005H&J\b\u0010\u001c\u001a\u00020\u0011H&J\u0010\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u0007H&J\u0010\u0010\u001f\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u0013H&J\u0010\u0010!\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u0013H&J\u0018\u0010\"\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u0013H&J\b\u0010%\u001a\u00020\u0013H&J\b\u0010&\u001a\u00020\u0011H&J\b\u0010'\u001a\u00020\u0011H&J\u0012\u0010(\u001a\u00020\u00112\b\u0010)\u001a\u0004\u0018\u00010*H&R\u0018\u0010\n\u001a\u00020\u000bX¦\u000e¢\u0006\f\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006-"}, d2 = {"Lcom/lzx/starrysky/playback/Playback;", "", "playbackState", "", "isPlaying", "", "currentStreamPosition", "", "bufferedPosition", "duration", "currentMediaId", "", "getCurrentMediaId", "()Ljava/lang/String;", "setCurrentMediaId", "(Ljava/lang/String;)V", NativeAdvancedJsUtils.i, "", MediaRouteProviderProtocol.CLIENT_DATA_VOLUME, "", "getVolume", "getCurrPlayInfo", "Lcom/lzx/starrysky/SongInfo;", "getAudioSessionId", "stop", "play", "songInfo", "isPlayWhenReady", "pause", "seekTo", b.b0, "onFastForward", "speed", "onRewind", "onDerailleur", TTEDPEventConstants.EDP_EVENT_PROPERTY_REFER, CardOverTurnRequest.MULTIPLE, "getPlaybackSpeed", "skipToNext", "skipToPrevious", "setCallback", "callback", "Lcom/lzx/starrysky/playback/Playback$Callback;", "Companion", "Callback", "starrysky_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface Playback {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final int STATE_BUFFERING = 2;
    public static final int STATE_ERROR = 6;
    public static final int STATE_IDLE = 1;
    public static final int STATE_PAUSED = 4;
    public static final int STATE_PLAYING = 3;

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J\u001a\u0010\n\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\fH&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH&J\b\u0010\u0010\u001a\u00020\u0003H&J\b\u0010\u0011\u001a\u00020\u0003H&¨\u0006\u0012"}, d2 = {"Lcom/lzx/starrysky/playback/Playback$Callback;", "", "onPlayerStateChanged", "", "songInfo", "Lcom/lzx/starrysky/SongInfo;", "playWhenReady", "", "playbackState", "", "onPlaybackError", "error", "", "onFocusStateChange", "info", "Lcom/lzx/starrysky/playback/FocusInfo;", "skipToNext", "skipToPrevious", "starrysky_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Callback {
        void onFocusStateChange(@NotNull FocusInfo info);

        void onPlaybackError(@Nullable SongInfo songInfo, @NotNull String error);

        void onPlayerStateChanged(@Nullable SongInfo songInfo, boolean playWhenReady, int playbackState);

        void skipToNext();

        void skipToPrevious();
    }

    long bufferedPosition();

    long currentStreamPosition();

    long duration();

    int getAudioSessionId();

    @Nullable
    SongInfo getCurrPlayInfo();

    @NotNull
    String getCurrentMediaId();

    float getPlaybackSpeed();

    float getVolume();

    boolean isPlaying();

    void onDerailleur(boolean refer, float multiple);

    void onFastForward(float speed);

    void onRewind(float speed);

    void pause();

    void play(@NotNull SongInfo songInfo, boolean isPlayWhenReady);

    int playbackState();

    void seekTo(long position);

    void setCallback(@Nullable Callback callback);

    void setCurrentMediaId(@NotNull String str);

    void setVolume(float volume);

    void skipToNext();

    void skipToPrevious();

    void stop();

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/lzx/starrysky/playback/Playback$Companion;", "", "<init>", "()V", "STATE_IDLE", "", "STATE_BUFFERING", "STATE_PLAYING", "STATE_PAUSED", "STATE_ERROR", "starrysky_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int STATE_BUFFERING = 2;
        public static final int STATE_ERROR = 6;
        public static final int STATE_IDLE = 1;
        public static final int STATE_PAUSED = 4;
        public static final int STATE_PLAYING = 3;

        private Companion() {
        }
    }
}
