package com.lzx.starrysky.manager;

import android.app.Activity;
import android.app.Application;
import com.lzx.starrysky.SongInfo;
import com.lzx.starrysky.StarrySky;
import com.lzx.starrysky.StarrySkyInstall;
import com.lzx.starrysky.control.PlayerControl;
import com.lzx.starrysky.control.RepeatMode;
import com.lzx.starrysky.control.RepeatModeKt;
import com.lzx.starrysky.intercept.InterceptCallback;
import com.lzx.starrysky.intercept.InterceptorService;
import com.lzx.starrysky.intercept.StarrySkyInterceptor;
import com.lzx.starrysky.playback.FocusInfo;
import com.lzx.starrysky.playback.Playback;
import com.lzx.starrysky.queue.MediaQueueManager;
import com.lzx.starrysky.queue.MediaSourceProvider;
import com.lzx.starrysky.service.MusicServiceBinder;
import com.lzx.starrysky.utils.CommExtKt;
import com.novelah.net.request.CardOverTurnRequest;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0018\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010 \u001a\u0004\u0018\u00010!J \u0010\"\u001a\u00020\u00002\u0018\u0010#\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00060\u0005J\u000e\u0010$\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001aJ\u000e\u0010%\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u001aJ\u0017\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)H\u0000¢\u0006\u0002\b*J\u0018\u0010+\u001a\u00020'2\b\u0010,\u001a\u0004\u0018\u00010\u00182\u0006\u0010-\u001a\u00020\u001aJ\u0006\u0010.\u001a\u00020'J\u0006\u0010/\u001a\u00020'J\u0006\u00100\u001a\u00020'J\u0006\u00101\u001a\u00020'J\b\u00102\u001a\u00020'H\u0016J\b\u00103\u001a\u00020'H\u0016J\u0006\u00104\u001a\u00020'J\u000e\u00105\u001a\u00020'2\u0006\u00106\u001a\u00020\bJ\u000e\u00107\u001a\u00020'2\u0006\u00108\u001a\u00020\bJ\u000e\u00109\u001a\u00020'2\u0006\u0010:\u001a\u00020\u0018J\u000e\u0010;\u001a\u00020'2\u0006\u0010<\u001a\u00020=J\u000e\u0010>\u001a\u00020'2\u0006\u0010<\u001a\u00020=J\u0016\u0010?\u001a\u00020'2\u0006\u0010@\u001a\u00020\u001a2\u0006\u0010A\u001a\u00020=J\u0018\u0010B\u001a\u00020'2\u0006\u0010C\u001a\u00020D2\b\b\u0002\u0010E\u001a\u00020\u001aJ\u0006\u0010F\u001a\u00020'J\u0016\u0010G\u001a\u00020'2\u0006\u0010H\u001a\u00020I2\u0006\u0010J\u001a\u00020\u001aJ\u0006\u0010K\u001a\u00020\u001aJ\u0006\u0010L\u001a\u00020\u001aJ\u000e\u0010M\u001a\u00020'2\u0006\u00106\u001a\u00020\bJ\u0018\u0010N\u001a\u00020'2\u0006\u00106\u001a\u00020\b2\u0006\u0010O\u001a\u00020\u001aH\u0002J\u0006\u0010P\u001a\u00020'J\u001e\u0010Q\u001a\u00020'2\u0006\u0010R\u001a\u00020D2\u0006\u0010S\u001a\u00020\u001a2\u0006\u0010T\u001a\u00020\u001aJ\u0006\u0010U\u001a\u00020'J\"\u0010V\u001a\u00020'2\b\u0010,\u001a\u0004\u0018\u00010\u00182\u0006\u0010W\u001a\u00020\u001a2\u0006\u0010X\u001a\u00020IH\u0016J\b\u0010Y\u001a\u00020'H\u0002J\u001a\u0010Z\u001a\u00020'2\b\u0010,\u001a\u0004\u0018\u00010\u00182\u0006\u0010[\u001a\u00020\bH\u0016J\u0010\u0010\\\u001a\u00020'2\u0006\u0010:\u001a\u00020]H\u0016J$\u0010^\u001a\u00020'2\b\u0010_\u001a\u0004\u0018\u00010\u00182\b\u0010`\u001a\u0004\u0018\u00010\b2\u0006\u0010a\u001a\u00020IH\u0002R \u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001b\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u000e\u0010\u001f\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006b"}, d2 = {"Lcom/lzx/starrysky/manager/PlaybackManager;", "Lcom/lzx/starrysky/playback/Playback$Callback;", "provider", "Lcom/lzx/starrysky/queue/MediaSourceProvider;", "appInterceptors", "", "Lkotlin/Pair;", "Lcom/lzx/starrysky/intercept/StarrySkyInterceptor;", "", "playerControl", "Lcom/lzx/starrysky/control/PlayerControl;", "binder", "Lcom/lzx/starrysky/service/MusicServiceBinder;", "<init>", "(Lcom/lzx/starrysky/queue/MediaSourceProvider;Ljava/util/List;Lcom/lzx/starrysky/control/PlayerControl;Lcom/lzx/starrysky/service/MusicServiceBinder;)V", "interceptorService", "Lcom/lzx/starrysky/intercept/InterceptorService;", "mediaQueue", "Lcom/lzx/starrysky/queue/MediaQueueManager;", "getMediaQueue", "()Lcom/lzx/starrysky/queue/MediaQueueManager;", "sessionManager", "Lcom/lzx/starrysky/manager/MediaSessionManager;", "lastSongInfo", "Lcom/lzx/starrysky/SongInfo;", "isActionStop", "", "isSkipMediaQueue", "()Z", "setSkipMediaQueue", "(Z)V", "withOutCallback", "player", "Lcom/lzx/starrysky/playback/Playback;", "attachInterceptors", "interceptors", "attachSkipMediaQueue", "attachWithOutCallback", "resetVariable", "", "activity", "Landroid/app/Activity;", "resetVariable$starrysky_release", "onPlayMusicImpl", "songInfo", "isPlayWhenReady", "onPause", "onStop", "onSkipToNext", "onSkipToPrevious", "skipToNext", "skipToPrevious", "onPrepare", "onPrepareById", "songId", "onPrepareByUrl", "songUrl", "onPrepareByInfo", "info", "onFastForward", "speed", "", "onRewind", "onDerailleur", TTEDPEventConstants.EDP_EVENT_PROPERTY_REFER, CardOverTurnRequest.MULTIPLE, "onSeekTo", "pos", "", "isPlayWhenPaused", "onRestoreMusic", "setRepeatMode", "repeatMode", "", "loop", "isSkipToNextEnabled", "isSkipToPreviousEnabled", "removeSongInfo", "deleteAndUpdateInfo", "isPlayNextSong", "updateCurrIndex", "onStopByTimedOff", "time", "isPause", "finishCurrSong", "replayCurrMusic", "onPlayerStateChanged", "playWhenReady", "playbackState", "onPlaybackCompletion", "onPlaybackError", "error", "onFocusStateChange", "Lcom/lzx/starrysky/playback/FocusInfo;", "updatePlaybackState", "currPlayInfo", "errorMsg", "state", "starrysky_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPlaybackManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlaybackManager.kt\ncom/lzx/starrysky/manager/PlaybackManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,457:1\n774#2:458\n865#2,2:459\n774#2:462\n865#2,2:463\n1#3:461\n*S KotlinDebug\n*F\n+ 1 PlaybackManager.kt\ncom/lzx/starrysky/manager/PlaybackManager\n*L\n180#1:458\n180#1:459,2\n194#1:462\n194#1:463,2\n*E\n"})
public final class PlaybackManager implements Playback.Callback {

    @NotNull
    private final List<Pair<StarrySkyInterceptor, String>> appInterceptors;

    @Nullable
    private final MusicServiceBinder binder;

    @NotNull
    private final InterceptorService interceptorService;
    private boolean isActionStop;
    private boolean isSkipMediaQueue;

    @Nullable
    private SongInfo lastSongInfo;

    @NotNull
    private final MediaQueueManager mediaQueue;

    @NotNull
    private final PlayerControl playerControl;

    @NotNull
    private MediaSessionManager sessionManager;
    private boolean withOutCallback;

    public final void onStop() {
        this.isActionStop = true;
        Playback playbackPlayer = player();
        if (playbackPlayer != null) {
            playbackPlayer.stop();
        }
        this.lastSongInfo = null;
    }

    public final void resetVariable$starrysky_release(@Nullable Activity activity) {
        this.isSkipMediaQueue = false;
        this.withOutCallback = false;
        this.interceptorService.attachInterceptors(this.appInterceptors);
    }

    public PlaybackManager(@NotNull MediaSourceProvider provider, @NotNull List<Pair<StarrySkyInterceptor, String>> appInterceptors, @NotNull PlayerControl playerControl, @Nullable MusicServiceBinder musicServiceBinder) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(appInterceptors, "appInterceptors");
        Intrinsics.checkNotNullParameter(playerControl, "playerControl");
        this.appInterceptors = appInterceptors;
        this.playerControl = playerControl;
        this.binder = musicServiceBinder;
        this.interceptorService = new InterceptorService();
        this.mediaQueue = new MediaQueueManager(provider);
        Application globalContext$starrysky_release = StarrySkyInstall.INSTANCE.getGlobalContext$starrysky_release();
        Intrinsics.checkNotNull(globalContext$starrysky_release);
        this.sessionManager = new MediaSessionManager(globalContext$starrysky_release, this);
        Playback playbackPlayer = player();
        if (playbackPlayer != null) {
            playbackPlayer.setCallback(this);
        }
        if (musicServiceBinder != null) {
            musicServiceBinder.setSessionToken(this.sessionManager.getMediaSession());
        }
    }

    private final void deleteAndUpdateInfo(String songId, boolean isPlayNextSong) {
        SongInfo currentSongInfo = this.mediaQueue.getCurrentSongInfo(!RepeatModeKt.isModeShuffle(RepeatMode.INSTANCE.getWith().getRepeatMode()));
        this.mediaQueue.getProvider().deleteSongInfoById(songId);
        this.mediaQueue.getProvider().updateShuffleSongList();
        this.mediaQueue.updateIndexByPlayingInfo(currentSongInfo);
        if (this.mediaQueue.getProvider().getSourceSize() == 0) {
            onStop();
        } else if (isPlayNextSong) {
            onPlayMusicImpl(currentSongInfo, true);
        }
    }

    private final void onPlaybackCompletion() {
        RepeatMode with = RepeatMode.INSTANCE.getWith();
        int repeatMode = with.getRepeatMode();
        if (repeatMode == 100) {
            if (with.isLoop()) {
                Playback playbackPlayer = player();
                if (playbackPlayer != null) {
                    playbackPlayer.setCurrentMediaId("");
                }
                if (this.isSkipMediaQueue) {
                    return;
                }
                onSkipToNext();
                return;
            }
            if (!this.mediaQueue.currSongIsLastSong()) {
                if (this.isSkipMediaQueue) {
                    return;
                }
                onSkipToNext();
                return;
            } else {
                Playback playbackPlayer2 = player();
                if (playbackPlayer2 != null) {
                    playbackPlayer2.setCurrentMediaId("");
                    return;
                }
                return;
            }
        }
        if (repeatMode == 200) {
            Playback playbackPlayer3 = player();
            if (playbackPlayer3 != null) {
                playbackPlayer3.setCurrentMediaId("");
            }
            if (with.isLoop()) {
                onRestoreMusic();
                return;
            }
            return;
        }
        if (repeatMode == 300) {
            Playback playbackPlayer4 = player();
            if (playbackPlayer4 != null) {
                playbackPlayer4.setCurrentMediaId("");
            }
            if (this.isSkipMediaQueue) {
                return;
            }
            onSkipToNext();
            return;
        }
        if (repeatMode != 400) {
            return;
        }
        if (with.isLoop()) {
            Playback playbackPlayer5 = player();
            if (playbackPlayer5 != null) {
                playbackPlayer5.setCurrentMediaId("");
            }
            if (this.isSkipMediaQueue) {
                return;
            }
            onSkipToPrevious();
            return;
        }
        if (!this.mediaQueue.currSongIsFirstSong()) {
            if (this.isSkipMediaQueue) {
                return;
            }
            onSkipToPrevious();
        } else {
            Playback playbackPlayer6 = player();
            if (playbackPlayer6 != null) {
                playbackPlayer6.setCurrentMediaId("");
            }
        }
    }

    public static /* synthetic */ void onSeekTo$default(PlaybackManager playbackManager, long j, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        playbackManager.onSeekTo(j, z);
    }

    @NotNull
    public final PlaybackManager attachInterceptors(@NotNull List<Pair<StarrySkyInterceptor, String>> interceptors) {
        Intrinsics.checkNotNullParameter(interceptors, "interceptors");
        ArrayList arrayList = new ArrayList();
        CollectionsKt.addAll(arrayList, interceptors);
        CollectionsKt.addAll(arrayList, this.appInterceptors);
        this.interceptorService.attachInterceptors(arrayList);
        return this;
    }

    @NotNull
    public final PlaybackManager attachSkipMediaQueue(boolean isSkipMediaQueue) {
        this.isSkipMediaQueue = isSkipMediaQueue;
        return this;
    }

    @NotNull
    public final PlaybackManager attachWithOutCallback(boolean withOutCallback) {
        this.withOutCallback = withOutCallback;
        return this;
    }

    @NotNull
    public final MediaQueueManager getMediaQueue() {
        return this.mediaQueue;
    }

    /* JADX INFO: renamed from: isSkipMediaQueue, reason: from getter */
    public final boolean getIsSkipMediaQueue() {
        return this.isSkipMediaQueue;
    }

    public final boolean isSkipToNextEnabled() {
        if (this.isSkipMediaQueue) {
            return false;
        }
        RepeatMode with = RepeatMode.INSTANCE.getWith();
        return ((with.getRepeatMode() == 100 || with.getRepeatMode() == 200 || with.getRepeatMode() == 400) && !with.isLoop() && this.mediaQueue.currSongIsLastSong()) ? false : true;
    }

    public final boolean isSkipToPreviousEnabled() {
        if (this.isSkipMediaQueue) {
            return false;
        }
        RepeatMode with = RepeatMode.INSTANCE.getWith();
        return ((with.getRepeatMode() == 100 || with.getRepeatMode() == 200 || with.getRepeatMode() == 400) && !with.isLoop() && this.mediaQueue.currSongIsFirstSong()) ? false : true;
    }

    @Override // com.lzx.starrysky.playback.Playback.Callback
    public void onFocusStateChange(@NotNull FocusInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        this.playerControl.onFocusStateChange(info);
    }

    public final void onPlayMusicImpl(@Nullable final SongInfo songInfo, final boolean isPlayWhenReady) {
        if (songInfo == null) {
            return;
        }
        this.isActionStop = false;
        if (this.isSkipMediaQueue) {
            Playback playbackPlayer = player();
            if (playbackPlayer != null) {
                playbackPlayer.setCurrentMediaId("");
            }
        } else {
            this.mediaQueue.updateIndexBySongId(songInfo.getSongId());
        }
        this.interceptorService.handlerInterceptor(songInfo, new InterceptCallback() { // from class: com.lzx.starrysky.manager.PlaybackManager.onPlayMusicImpl.1
            @Override // com.lzx.starrysky.intercept.InterceptCallback
            public void onInterrupt(String msg) {
                PlaybackManager playbackManager = PlaybackManager.this;
                SongInfo songInfo2 = songInfo;
                if (msg == null) {
                    msg = "";
                }
                playbackManager.onPlaybackError(songInfo2, msg);
            }

            @Override // com.lzx.starrysky.intercept.InterceptCallback
            public void onNext(SongInfo songInfo2) {
                if (songInfo2 == null || songInfo2.getSongId().length() == 0 || songInfo2.getSongUrl().length() == 0) {
                    throw new IllegalStateException("songId 或 songUrl 不能为空");
                }
                PlaybackManager.this.getMediaQueue().updateMusicArt(songInfo2);
                Playback playbackPlayer2 = PlaybackManager.this.player();
                if (playbackPlayer2 != null) {
                    playbackPlayer2.play(songInfo2, isPlayWhenReady);
                }
            }
        });
    }

    @Override // com.lzx.starrysky.playback.Playback.Callback
    public void onPlaybackError(@Nullable SongInfo songInfo, @NotNull String error) {
        Intrinsics.checkNotNullParameter(error, "error");
        updatePlaybackState(songInfo, error, 6);
    }

    @Override // com.lzx.starrysky.playback.Playback.Callback
    public void onPlayerStateChanged(@Nullable SongInfo songInfo, boolean playWhenReady, int playbackState) {
        SongInfo songInfo2 = this.lastSongInfo;
        if (!Intrinsics.areEqual(songInfo2 != null ? songInfo2.getSongId() : null, songInfo != null ? songInfo.getSongId() : null) && !this.isActionStop) {
            PlaybackStage playbackStage = new PlaybackStage();
            playbackStage.setLastSongInfo(this.lastSongInfo);
            playbackStage.setSongInfo(songInfo);
            playbackStage.setStage(PlaybackStage.SWITCH);
            if (!this.withOutCallback && this.lastSongInfo != null) {
                this.playerControl.onPlaybackStateUpdated(playbackStage);
            }
            this.lastSongInfo = songInfo;
        }
        updatePlaybackState(songInfo, null, playbackState);
        if (playbackState != 1 || this.isActionStop) {
            return;
        }
        onPlaybackCompletion();
    }

    public final void onPrepare() {
        onPlayMusicImpl(this.mediaQueue.getCurrentSongInfo(true), false);
    }

    public final void onPrepareById(@NotNull String songId) {
        Intrinsics.checkNotNullParameter(songId, "songId");
        List<SongInfo> currSongList = this.mediaQueue.getCurrSongList();
        ArrayList arrayList = new ArrayList();
        for (Object obj : currSongList) {
            if (Intrinsics.areEqual(((SongInfo) obj).getSongId(), songId)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.size() > 1) {
            throw new IllegalStateException("存在两条相同的音频信息");
        }
        onPlayMusicImpl((SongInfo) CollectionsKt.firstOrNull((List) arrayList), false);
    }

    public final void onPrepareByInfo(@NotNull SongInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        if (this.isSkipMediaQueue) {
            onPlayMusicImpl(info, false);
        } else {
            onPrepareById(info.getSongId());
        }
    }

    public final void onPrepareByUrl(@NotNull String songUrl) {
        Intrinsics.checkNotNullParameter(songUrl, "songUrl");
        if (this.isSkipMediaQueue) {
            onPlayMusicImpl(new SongInfo(CommExtKt.md5(songUrl), songUrl, null, null, null, 0L, false, null, 252, null), false);
            return;
        }
        List<SongInfo> currSongList = this.mediaQueue.getCurrSongList();
        ArrayList arrayList = new ArrayList();
        for (Object obj : currSongList) {
            if (Intrinsics.areEqual(((SongInfo) obj).getSongUrl(), songUrl)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.size() > 1) {
            throw new IllegalStateException("存在两条相同的音频信息");
        }
        onPlayMusicImpl((SongInfo) CollectionsKt.firstOrNull((List) arrayList), false);
    }

    public final void onSkipToNext() {
        if (this.isSkipMediaQueue) {
            throw new IllegalStateException("skipMediaQueue 模式下不能使用该方法");
        }
        if (this.mediaQueue.skipQueuePosition(1)) {
            onPlayMusicImpl(this.mediaQueue.getCurrentSongInfo(false), true);
        }
    }

    public final void onSkipToPrevious() {
        if (this.isSkipMediaQueue) {
            throw new IllegalStateException("skipMediaQueue 模式下不能使用该方法");
        }
        if (this.mediaQueue.skipQueuePosition(-1)) {
            onPlayMusicImpl(this.mediaQueue.getCurrentSongInfo(false), true);
        }
    }

    public final void onStopByTimedOff(long time, boolean isPause, boolean finishCurrSong) {
        MusicServiceBinder musicServiceBinder = this.binder;
        if (musicServiceBinder != null) {
            musicServiceBinder.onStopByTimedOff(time, isPause, finishCurrSong);
        }
    }

    @Nullable
    public final Playback player() {
        MusicServiceBinder musicServiceBinder = this.binder;
        if (musicServiceBinder != null) {
            return musicServiceBinder.getPlayer();
        }
        return null;
    }

    public final void removeSongInfo(@NotNull String songId) {
        SongInfo currPlayInfo;
        Intrinsics.checkNotNullParameter(songId, "songId");
        Playback playbackPlayer = player();
        boolean zAreEqual = Intrinsics.areEqual(songId, (playbackPlayer == null || (currPlayInfo = playbackPlayer.getCurrPlayInfo()) == null) ? null : currPlayInfo.getSongId());
        Playback playbackPlayer2 = player();
        boolean z = playbackPlayer2 != null && playbackPlayer2.playbackState() == 3 && zAreEqual;
        Playback playbackPlayer3 = player();
        boolean z2 = playbackPlayer3 != null && playbackPlayer3.playbackState() == 4 && zAreEqual;
        if (!z && !z2) {
            deleteAndUpdateInfo(songId, false);
        } else if (this.mediaQueue.skipQueuePosition(1)) {
            deleteAndUpdateInfo(songId, true);
        }
    }

    public final void setRepeatMode(int repeatMode, boolean loop) {
        if (repeatMode == 300) {
            this.mediaQueue.getProvider().updateShuffleSongList();
            return;
        }
        MediaQueueManager mediaQueueManager = this.mediaQueue;
        Playback playbackPlayer = player();
        mediaQueueManager.updateIndexByPlayingInfo(playbackPlayer != null ? playbackPlayer.getCurrPlayInfo() : null);
    }

    public final void setSkipMediaQueue(boolean z) {
        this.isSkipMediaQueue = z;
    }

    @Override // com.lzx.starrysky.playback.Playback.Callback
    public void skipToNext() {
        if (this.isSkipMediaQueue) {
            return;
        }
        onSkipToNext();
    }

    @Override // com.lzx.starrysky.playback.Playback.Callback
    public void skipToPrevious() {
        if (this.isSkipMediaQueue) {
            return;
        }
        onSkipToPrevious();
    }

    private final void updatePlaybackState(SongInfo currPlayInfo, String errorMsg, int state) {
        MusicServiceBinder musicServiceBinder;
        String strChangePlaybackState = PlaybackStageKt.changePlaybackState(state);
        MusicServiceBinder musicServiceBinder2 = this.binder;
        if (musicServiceBinder2 != null) {
            musicServiceBinder2.onChangedNotificationState(currPlayInfo, strChangePlaybackState, isSkipToNextEnabled(), isSkipToPreviousEnabled());
        }
        if ((Intrinsics.areEqual(strChangePlaybackState, PlaybackStage.BUFFERING) || Intrinsics.areEqual(strChangePlaybackState, PlaybackStage.PAUSE)) && (musicServiceBinder = this.binder) != null) {
            musicServiceBinder.startNotification(currPlayInfo, strChangePlaybackState);
        }
        StarrySky.INSTANCE.log$starrysky_release("PlaybackStage = " + strChangePlaybackState);
        PlaybackStage playbackStage = new PlaybackStage();
        playbackStage.setErrorMsg(errorMsg);
        playbackStage.setSongInfo(currPlayInfo);
        playbackStage.setStage(strChangePlaybackState);
        playbackStage.setStop(this.isActionStop);
        this.sessionManager.updateMetaData(currPlayInfo);
        if (!this.withOutCallback) {
            this.playerControl.onPlaybackStateUpdated(playbackStage);
        }
    }

    public final void onDerailleur(boolean refer, float multiple) {
        Playback playbackPlayer = player();
        if (playbackPlayer != null) {
            playbackPlayer.onDerailleur(refer, multiple);
        }
    }

    public final void onFastForward(float speed) {
        Playback playbackPlayer = player();
        if (playbackPlayer != null) {
            playbackPlayer.onFastForward(speed);
        }
    }

    public final void onPause() {
        Playback playbackPlayer;
        Playback playbackPlayer2 = player();
        if (playbackPlayer2 != null && playbackPlayer2.isPlaying() && (playbackPlayer = player()) != null) {
            playbackPlayer.pause();
        }
    }

    public final void onRestoreMusic() {
        SongInfo currPlayInfo;
        Playback playbackPlayer;
        Playback playbackPlayer2 = player();
        if (playbackPlayer2 != null && (currPlayInfo = playbackPlayer2.getCurrPlayInfo()) != null && (playbackPlayer = player()) != null) {
            playbackPlayer.play(currPlayInfo, true);
        }
    }

    public final void onRewind(float speed) {
        Playback playbackPlayer = player();
        if (playbackPlayer != null) {
            playbackPlayer.onRewind(speed);
        }
    }

    public final void onSeekTo(long pos, boolean isPlayWhenPaused) {
        Playback playbackPlayer;
        Playback playbackPlayer2 = player();
        if (playbackPlayer2 != null) {
            playbackPlayer2.seekTo(pos);
        }
        if (isPlayWhenPaused && (playbackPlayer = player()) != null && playbackPlayer.playbackState() == 4) {
            onRestoreMusic();
        }
    }

    public final void replayCurrMusic() {
        SongInfo currPlayInfo;
        Playback playbackPlayer = player();
        if (playbackPlayer != null && (currPlayInfo = playbackPlayer.getCurrPlayInfo()) != null) {
            Playback playbackPlayer2 = player();
            if (playbackPlayer2 != null) {
                playbackPlayer2.setCurrentMediaId("");
            }
            Playback playbackPlayer3 = player();
            if (playbackPlayer3 != null) {
                playbackPlayer3.play(currPlayInfo, true);
            }
        }
    }

    public final void updateCurrIndex() {
        SongInfo currPlayInfo;
        Playback playbackPlayer = player();
        if (playbackPlayer != null && (currPlayInfo = playbackPlayer.getCurrPlayInfo()) != null) {
            this.mediaQueue.updateIndexByPlayingInfo(currPlayInfo);
        }
    }
}
