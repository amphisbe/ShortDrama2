package com.lzx.starrysky.manager;

import android.content.Context;
import android.os.Handler;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import com.lzx.starrysky.SongInfo;
import com.lzx.starrysky.playback.Playback;
import com.lzx.starrysky.utils.CommExtKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 \u001c2\u00020\u0001:\u0002\u001c\u001dB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u000e\u001a\u00020\u000fH\u0002J\b\u0010\u0010\u001a\u00020\u0011H\u0002J\u0010\u0010\u0012\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014J\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016J\u0006\u0010\u0017\u001a\u00020\u0018J\b\u0010\u0019\u001a\u00020\u001aH\u0002J\u0006\u0010\u001b\u001a\u00020\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/lzx/starrysky/manager/MediaSessionManager;", "", AdminPermission.CONTEXT, "Landroid/content/Context;", "playbackManager", "Lcom/lzx/starrysky/manager/PlaybackManager;", "<init>", "(Landroid/content/Context;Lcom/lzx/starrysky/manager/PlaybackManager;)V", "getContext", "()Landroid/content/Context;", "mediaSession", "Landroid/support/v4/media/session/MediaSessionCompat;", "handler", "Landroid/os/Handler;", "updatePlaybackState", "", "getCurrentPosition", "", "updateMetaData", "songInfo", "Lcom/lzx/starrysky/SongInfo;", "getMediaSession", "Landroid/support/v4/media/session/MediaSessionCompat$Token;", "isPlaying", "", "getMusicCount", "", "release", "Companion", "MediaSessionCallback", "starrysky_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MediaSessionManager {
    private static final long MEDIA_SESSION_ACTIONS = 823;

    @NotNull
    private final Context context;

    @Nullable
    private final Handler handler;

    @Nullable
    private MediaSessionCompat mediaSession;

    @NotNull
    private final PlaybackManager playbackManager;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\tH\u0016J\b\u0010\u000b\u001a\u00020\tH\u0016J\b\u0010\f\u001a\u00020\tH\u0016J\b\u0010\r\u001a\u00020\tH\u0016J\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/lzx/starrysky/manager/MediaSessionManager$MediaSessionCallback;", "Landroid/support/v4/media/session/MediaSessionCompat$Callback;", "playbackManager", "Lcom/lzx/starrysky/manager/PlaybackManager;", "<init>", "(Lcom/lzx/starrysky/manager/PlaybackManager;)V", "getPlaybackManager", "()Lcom/lzx/starrysky/manager/PlaybackManager;", "onPlay", "", "onPause", "onSkipToNext", "onSkipToPrevious", "onStop", "onSeekTo", "pos", "", "starrysky_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class MediaSessionCallback extends MediaSessionCompat.Callback {

        @NotNull
        private final PlaybackManager playbackManager;

        public MediaSessionCallback(@NotNull PlaybackManager playbackManager) {
            Intrinsics.checkNotNullParameter(playbackManager, "playbackManager");
            this.playbackManager = playbackManager;
        }

        @NotNull
        public final PlaybackManager getPlaybackManager() {
            return this.playbackManager;
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.Callback
        public void onPause() {
            super.onPause();
            this.playbackManager.onPause();
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.Callback
        public void onPlay() {
            super.onPlay();
            this.playbackManager.onRestoreMusic();
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.Callback
        public void onSeekTo(long pos) {
            super.onSeekTo(pos);
            this.playbackManager.onSeekTo(pos, true);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.Callback
        public void onSkipToNext() {
            super.onSkipToNext();
            this.playbackManager.skipToNext();
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.Callback
        public void onSkipToPrevious() {
            super.onSkipToPrevious();
            this.playbackManager.skipToPrevious();
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.Callback
        public void onStop() {
            super.onStop();
            this.playbackManager.onStop();
        }
    }

    public MediaSessionManager(@NotNull Context context, @NotNull PlaybackManager playbackManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(playbackManager, "playbackManager");
        this.context = context;
        this.playbackManager = playbackManager;
        MediaSessionCompat mediaSessionCompat = new MediaSessionCompat(context, "MediaSessionManager");
        this.mediaSession = mediaSessionCompat;
        mediaSessionCompat.setFlags(3);
        MediaSessionCompat mediaSessionCompat2 = this.mediaSession;
        if (mediaSessionCompat2 != null) {
            mediaSessionCompat2.setCallback(new MediaSessionCallback(playbackManager), this.handler);
        }
        MediaSessionCompat mediaSessionCompat3 = this.mediaSession;
        if (mediaSessionCompat3 != null) {
            mediaSessionCompat3.setActive(true);
        }
    }

    private final long getCurrentPosition() {
        Playback playbackPlayer = this.playbackManager.player();
        return CommExtKt.orDef$default(playbackPlayer != null ? Long.valueOf(playbackPlayer.currentStreamPosition()) : null, 0L, 1, (Object) null);
    }

    private final int getMusicCount() {
        return this.playbackManager.getMediaQueue().getCurrSongList().size();
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @Nullable
    public final MediaSessionCompat.Token getMediaSession() {
        MediaSessionCompat mediaSessionCompat = this.mediaSession;
        if (mediaSessionCompat != null) {
            return mediaSessionCompat.getSessionToken();
        }
        return null;
    }

    public final boolean isPlaying() {
        Playback playbackPlayer = this.playbackManager.player();
        return CommExtKt.orDef$default(playbackPlayer != null ? Boolean.valueOf(playbackPlayer.isPlaying()) : null, false, 1, (Object) null);
    }

    public final void release() {
        MediaSessionCompat mediaSessionCompat = this.mediaSession;
        if (mediaSessionCompat != null) {
            mediaSessionCompat.setCallback(null);
        }
        MediaSessionCompat mediaSessionCompat2 = this.mediaSession;
        if (mediaSessionCompat2 != null) {
            mediaSessionCompat2.setActive(false);
        }
        MediaSessionCompat mediaSessionCompat3 = this.mediaSession;
        if (mediaSessionCompat3 != null) {
            mediaSessionCompat3.release();
        }
    }

    public final void updateMetaData(@Nullable SongInfo songInfo) {
        if (songInfo == null) {
            MediaSessionCompat mediaSessionCompat = this.mediaSession;
            if (mediaSessionCompat != null) {
                mediaSessionCompat.setMetadata(null);
                return;
            }
            return;
        }
        MediaMetadataCompat.Builder builderPutString = new MediaMetadataCompat.Builder().putString("android.media.metadata.TITLE", songInfo.getSongName()).putString("android.media.metadata.ARTIST", songInfo.getArtist()).putString("android.media.metadata.ALBUM", songInfo.getSongName()).putString("android.media.metadata.ALBUM_ARTIST", songInfo.getArtist());
        if (songInfo.getCoverBitmap() != null) {
            builderPutString.putBitmap("android.media.metadata.ALBUM_ART", songInfo.getCoverBitmap());
        }
        builderPutString.putLong("android.media.metadata.NUM_TRACKS", this.playbackManager.getIsSkipMediaQueue() ? 1L : getMusicCount());
        MediaSessionCompat mediaSessionCompat2 = this.mediaSession;
        if (mediaSessionCompat2 != null) {
            mediaSessionCompat2.setMetadata(builderPutString.build());
        }
        updatePlaybackState();
    }

    private final void updatePlaybackState() {
        int i;
        if (isPlaying()) {
            i = 3;
        } else {
            i = 2;
        }
        MediaSessionCompat mediaSessionCompat = this.mediaSession;
        if (mediaSessionCompat != null) {
            mediaSessionCompat.setPlaybackState(new PlaybackStateCompat.Builder().setActions(MEDIA_SESSION_ACTIONS).setState(i, getCurrentPosition(), 1.0f).build());
        }
    }
}
