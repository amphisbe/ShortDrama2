package com.lzx.starrysky.control;

import android.app.Activity;
import android.content.Context;
import android.database.Cursor;
import android.provider.MediaStore;
import androidx.lifecycle.MutableLiveData;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.lzx.starrysky.GlobalPlaybackStageListener;
import com.lzx.starrysky.OnPlayProgressListener;
import com.lzx.starrysky.OnPlayerEventListener;
import com.lzx.starrysky.SongInfo;
import com.lzx.starrysky.StarrySky;
import com.lzx.starrysky.control.PlayerControl;
import com.lzx.starrysky.intercept.InterceptorThread;
import com.lzx.starrysky.intercept.StarrySkyInterceptor;
import com.lzx.starrysky.manager.PlaybackManager;
import com.lzx.starrysky.manager.PlaybackStage;
import com.lzx.starrysky.playback.FocusInfo;
import com.lzx.starrysky.playback.Playback;
import com.lzx.starrysky.queue.MediaSourceProvider;
import com.lzx.starrysky.service.MusicServiceBinder;
import com.lzx.starrysky.utils.CommExtKt;
import com.lzx.starrysky.utils.StarrySkyConstant;
import com.lzx.starrysky.utils.TimerTaskManager;
import com.novelah.net.request.CardOverTurnRequest;
import com.smartdigimkt.expressad.advanced.js.NativeAdvancedJsUtils;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B5\u0012\u0018\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00040\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u000e\u0010\"\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u001bJ\u000e\u0010#\u001a\u00020\u00002\u0006\u0010$\u001a\u00020\u001bJ\u0010\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0006J\u000e\u0010(\u001a\u00020&2\u0006\u0010)\u001a\u00020\u0006J\u0010\u0010*\u001a\u00020&2\b\u0010+\u001a\u0004\u0018\u00010,J\u001c\u0010-\u001a\u00020&2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020,0\u00032\u0006\u0010/\u001a\u000200J\u0006\u00101\u001a\u00020&J\u0012\u00102\u001a\u00020&2\b\u00103\u001a\u0004\u0018\u00010,H\u0002J\u0018\u00104\u001a\u00020\u00002\u0006\u00105\u001a\u00020\u00052\b\b\u0002\u00106\u001a\u00020\u0006J\u0006\u00107\u001a\u00020&J\u0006\u00108\u001a\u00020&J\u0006\u00109\u001a\u00020&J\u0006\u0010:\u001a\u00020&J\u000e\u0010;\u001a\u00020&2\u0006\u0010'\u001a\u00020\u0006J\u000e\u0010<\u001a\u00020&2\u0006\u0010=\u001a\u00020\u0006J\u000e\u0010>\u001a\u00020&2\u0006\u0010+\u001a\u00020,J\u0006\u0010?\u001a\u00020&J\u0006\u0010@\u001a\u00020&J\u000e\u0010A\u001a\u00020&2\u0006\u0010B\u001a\u00020CJ\u000e\u0010D\u001a\u00020&2\u0006\u0010B\u001a\u00020CJ\u0016\u0010E\u001a\u00020&2\u0006\u0010F\u001a\u00020\u001b2\u0006\u0010G\u001a\u00020CJ\u0018\u0010H\u001a\u00020&2\u0006\u0010I\u001a\u00020J2\b\b\u0002\u0010K\u001a\u00020\u001bJ\u0016\u0010L\u001a\u00020&2\u0006\u0010M\u001a\u0002002\u0006\u0010N\u001a\u00020\u001bJ\u0006\u0010O\u001a\u00020PJ\f\u0010Q\u001a\b\u0012\u0004\u0012\u00020,0\u0003J\u0014\u0010R\u001a\u00020&2\f\u0010S\u001a\b\u0012\u0004\u0012\u00020,0\u0003J\u0014\u0010T\u001a\u00020&2\f\u0010U\u001a\b\u0012\u0004\u0012\u00020,0\u0003J\u000e\u0010V\u001a\u00020&2\u0006\u0010+\u001a\u00020,J\u0016\u0010V\u001a\u00020&2\u0006\u0010/\u001a\u0002002\u0006\u0010+\u001a\u00020,J\u0010\u0010W\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0006J\u0006\u0010X\u001a\u00020&J\u0006\u0010Y\u001a\u00020&J\u0006\u0010Z\u001a\u00020&J\b\u0010[\u001a\u0004\u0018\u00010,J\u0006\u0010\\\u001a\u00020\u0006J\u0006\u0010]\u001a\u00020\u0006J\u0006\u0010^\u001a\u000200J\u0006\u0010_\u001a\u00020JJ\u0006\u0010`\u001a\u00020JJ\u0006\u0010a\u001a\u00020\u001bJ\u0006\u0010b\u001a\u00020\u001bJ\u0006\u0010c\u001a\u00020CJ\u0006\u0010d\u001a\u00020\u001bJ\u0006\u0010e\u001a\u00020\u001bJ\u0006\u0010f\u001a\u00020\u001bJ\u0006\u0010g\u001a\u00020\u001bJ\u0010\u0010h\u001a\u00020\u001b2\b\u0010'\u001a\u0004\u0018\u00010\u0006J\u0010\u0010i\u001a\u00020\u001b2\b\u0010'\u001a\u0004\u0018\u00010\u0006J\u0010\u0010j\u001a\u00020\u001b2\b\u0010'\u001a\u0004\u0018\u00010\u0006J\u0010\u0010k\u001a\u00020\u001b2\b\u0010'\u001a\u0004\u0018\u00010\u0006J\u0010\u0010l\u001a\u00020\u001b2\b\u0010'\u001a\u0004\u0018\u00010\u0006J\u000e\u0010m\u001a\u00020&2\u0006\u0010n\u001a\u00020CJ\u0006\u0010o\u001a\u00020CJ\u0006\u0010p\u001a\u00020JJ\u0006\u0010q\u001a\u000200J\u0014\u0010r\u001a\b\u0012\u0004\u0012\u00020,0s2\u0006\u0010t\u001a\u00020uJ\u000e\u0010v\u001a\u00020&2\u0006\u0010w\u001a\u00020\u001bJ\u001e\u0010x\u001a\u00020&2\u0006\u0010y\u001a\u00020J2\u0006\u0010z\u001a\u00020\u001b2\u0006\u0010{\u001a\u00020\u001bJ\u0018\u0010|\u001a\u00020&2\b\u0010}\u001a\u0004\u0018\u00010\u00142\u0006\u0010~\u001a\u00020\u0006J\u000e\u0010\u007f\u001a\u00020&2\u0006\u0010~\u001a\u00020\u0006J\u0007\u0010\u0080\u0001\u001a\u00020&J\r\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eJ\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u000eJ\u001b\u0010\u0082\u0001\u001a\u00020&2\u0006\u0010}\u001a\u00020\u00172\n\b\u0002\u0010~\u001a\u0004\u0018\u00010\u0006J\u000f\u0010\u0083\u0001\u001a\u00020&2\u0006\u0010~\u001a\u00020\u0006J\u0010\u0010\u0084\u0001\u001a\u00020&2\u0007\u0010\u0085\u0001\u001a\u00020\u0011J\u000f\u0010\u0086\u0001\u001a\u00020&2\u0006\u0010+\u001a\u00020\u000fJ\u0013\u0010\u0087\u0001\u001a\u00020&2\n\u0010\u0088\u0001\u001a\u0005\u0018\u00010\u0089\u0001J\u0007\u0010\u008a\u0001\u001a\u00020&R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0012\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00140\u0013j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0014`\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0016\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00170\u0013j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0017`\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u001e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u008b\u0001"}, d2 = {"Lcom/lzx/starrysky/control/PlayerControl;", "", "appInterceptors", "", "Lkotlin/Pair;", "Lcom/lzx/starrysky/intercept/StarrySkyInterceptor;", "", "globalPlaybackStageListener", "Lcom/lzx/starrysky/GlobalPlaybackStageListener;", "binder", "Lcom/lzx/starrysky/service/MusicServiceBinder;", "<init>", "(Ljava/util/List;Lcom/lzx/starrysky/GlobalPlaybackStageListener;Lcom/lzx/starrysky/service/MusicServiceBinder;)V", "focusChangeState", "Landroidx/lifecycle/MutableLiveData;", "Lcom/lzx/starrysky/playback/FocusInfo;", "playbackState", "Lcom/lzx/starrysky/manager/PlaybackStage;", "playerEventListener", "Ljava/util/HashMap;", "Lcom/lzx/starrysky/OnPlayerEventListener;", "Lkotlin/collections/HashMap;", "progressListener", "Lcom/lzx/starrysky/OnPlayProgressListener;", "timerTaskManager", "Lcom/lzx/starrysky/utils/TimerTaskManager;", "isRunningTimeTask", "", "provider", "Lcom/lzx/starrysky/queue/MediaSourceProvider;", "interceptors", "isSkipMediaQueue", "playbackManager", "Lcom/lzx/starrysky/manager/PlaybackManager;", "skipMediaQueue", "setWithOutCallback", "withOutCallback", "playMusicById", "", "songId", "playMusicByUrl", "url", "playMusicByInfo", "info", "Lcom/lzx/starrysky/SongInfo;", "playMusic", "mediaList", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "", "replayCurrMusic", "playMusicImpl", "songInfo", "addInterceptor", "interceptor", "thread", "pauseMusic", "restoreMusic", "stopMusic", "prepare", "prepareById", "prepareByUrl", "songUrl", "prepareByInfo", "skipToNext", "skipToPrevious", "fastForward", "speed", "", "rewind", "onDerailleur", TTEDPEventConstants.EDP_EVENT_PROPERTY_REFER, CardOverTurnRequest.MULTIPLE, "seekTo", "pos", "", "isPlayWhenPaused", "setRepeatMode", "repeatMode", "isLoop", "getRepeatMode", "Lcom/lzx/starrysky/control/RepeatMode;", "getPlayList", "updatePlayList", "songInfos", "addPlayList", "infos", "addSongInfo", "removeSongInfo", "clearPlayList", "updateShuffleSongList", "updateCurrIndex", "getNowPlayingSongInfo", "getNowPlayingSongId", "getNowPlayingSongUrl", "getNowPlayingIndex", "getBufferedPosition", "getPlayingPosition", "isSkipToNextEnabled", "isSkipToPreviousEnabled", "getPlaybackSpeed", "isPlaying", "isPaused", "isIdle", "isBuffering", "isCurrMusicIsPlayingMusic", "isCurrMusicIsPlaying", "isCurrMusicIsPaused", "isCurrMusicIsIdea", "isCurrMusicIsBuffering", NativeAdvancedJsUtils.i, "audioVolume", "getVolume", "getDuration", "getAudioSessionId", "querySongInfoInLocal", "", AdminPermission.CONTEXT, "Landroid/content/Context;", "cacheSwitch", "switch", "stopByTimedOff", "time", "isPause", "isFinishCurrSong", "addPlayerEventListener", "listener", ViewHierarchyConstants.TAG_KEY, "removePlayerEventListener", "clearPlayerEventListener", "focusStateChange", "setOnPlayProgressListener", "removeProgressListener", "onPlaybackStateUpdated", "playbackStage", "onFocusStateChange", "resetVariable", "activity", "Landroid/app/Activity;", "release", "starrysky_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPlayerControl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayerControl.kt\ncom/lzx/starrysky/control/PlayerControl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 CommExt.kt\ncom/lzx/starrysky/utils/CommExtKt\n+ 5 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,626:1\n2632#2,3:627\n1#3:630\n44#4:631\n50#4:632\n59#4:633\n216#5,2:634\n216#5,2:636\n*S KotlinDebug\n*F\n+ 1 PlayerControl.kt\ncom/lzx/starrysky/control/PlayerControl\n*L\n152#1:627,3\n492#1:631\n493#1:632\n494#1:633\n607#1:634,2\n57#1:636,2\n*E\n"})
public final class PlayerControl {

    @Nullable
    private final MusicServiceBinder binder;

    @NotNull
    private final MutableLiveData<FocusInfo> focusChangeState;

    @Nullable
    private final GlobalPlaybackStageListener globalPlaybackStageListener;

    @NotNull
    private final List<Pair<StarrySkyInterceptor, String>> interceptors;
    private boolean isRunningTimeTask;
    private boolean isSkipMediaQueue;

    @NotNull
    private final PlaybackManager playbackManager;

    @NotNull
    private final MutableLiveData<PlaybackStage> playbackState;

    @NotNull
    private final HashMap<String, OnPlayerEventListener> playerEventListener;

    @NotNull
    private final HashMap<String, OnPlayProgressListener> progressListener;

    @NotNull
    private final MediaSourceProvider provider;

    @Nullable
    private TimerTaskManager timerTaskManager;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$1(PlayerControl playerControl) {
        playerControl.isRunningTimeTask = true;
        long playingPosition = playerControl.getPlayingPosition();
        long duration = playerControl.getDuration();
        Iterator<Map.Entry<String, OnPlayProgressListener>> it = playerControl.progressListener.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().onPlayProgress(playingPosition, duration);
        }
    }

    public final void addSongInfo(@NotNull SongInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        this.provider.addSongInfo(info);
    }

    public final void fastForward(float speed) {
        if (speed <= 0.0f) {
            throw new IllegalStateException("speed 必须大于0");
        }
        this.playbackManager.onFastForward(speed);
    }

    public final boolean isCurrMusicIsPlayingMusic(@Nullable String songId) {
        SongInfo nowPlayingSongInfo;
        return (songId == null || songId.length() == 0 || (nowPlayingSongInfo = getNowPlayingSongInfo()) == null || !Intrinsics.areEqual(songId, nowPlayingSongInfo.getSongId())) ? false : true;
    }

    public PlayerControl(@NotNull List<Pair<StarrySkyInterceptor, String>> appInterceptors, @Nullable GlobalPlaybackStageListener globalPlaybackStageListener, @Nullable MusicServiceBinder musicServiceBinder) {
        Intrinsics.checkNotNullParameter(appInterceptors, "appInterceptors");
        this.globalPlaybackStageListener = globalPlaybackStageListener;
        this.binder = musicServiceBinder;
        this.focusChangeState = new MutableLiveData<>();
        this.playbackState = new MutableLiveData<>();
        this.playerEventListener = new HashMap<>();
        this.progressListener = new HashMap<>();
        MediaSourceProvider mediaSourceProvider = new MediaSourceProvider();
        this.provider = mediaSourceProvider;
        this.interceptors = new ArrayList();
        this.playbackManager = new PlaybackManager(mediaSourceProvider, appInterceptors, this, musicServiceBinder);
        TimerTaskManager timerTaskManager = new TimerTaskManager();
        this.timerTaskManager = timerTaskManager;
        timerTaskManager.setUpdateProgressTask(new Runnable() { // from class: I丨ll丨.IL1Iii
            @Override // java.lang.Runnable
            public final void run() {
                PlayerControl._init_$lambda$1(this.f926ill);
            }
        });
    }

    public static /* synthetic */ PlayerControl addInterceptor$default(PlayerControl playerControl, StarrySkyInterceptor starrySkyInterceptor, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = InterceptorThread.UI;
        }
        return playerControl.addInterceptor(starrySkyInterceptor, str);
    }

    private final void playMusicImpl(SongInfo songInfo) {
        if (songInfo == null) {
            return;
        }
        this.playbackManager.attachInterceptors(this.interceptors).onPlayMusicImpl(songInfo, true);
        this.interceptors.clear();
        this.isSkipMediaQueue = false;
    }

    public static /* synthetic */ void seekTo$default(PlayerControl playerControl, long j, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        playerControl.seekTo(j, z);
    }

    public static /* synthetic */ void setOnPlayProgressListener$default(PlayerControl playerControl, OnPlayProgressListener onPlayProgressListener, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            Activity stackTopActivity = StarrySky.INSTANCE.getStackTopActivity();
            str = stackTopActivity != null ? stackTopActivity.toString() : null;
        }
        playerControl.setOnPlayProgressListener(onPlayProgressListener, str);
    }

    @NotNull
    public final PlayerControl addInterceptor(@NotNull StarrySkyInterceptor interceptor, @NotNull String thread) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        Intrinsics.checkNotNullParameter(thread, "thread");
        List<Pair<StarrySkyInterceptor, String>> list = this.interceptors;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((StarrySkyInterceptor) ((Pair) it.next()).getFirst()).getTag(), interceptor.getTag())) {
                    return this;
                }
            }
        }
        this.interceptors.add(new Pair<>(interceptor, thread));
        return this;
    }

    public final void addPlayList(@NotNull List<SongInfo> infos) {
        Intrinsics.checkNotNullParameter(infos, "infos");
        this.provider.addSongInfos(infos);
    }

    public final void addPlayerEventListener(@Nullable OnPlayerEventListener listener, @NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (listener == null || this.playerEventListener.containsKey(tag)) {
            return;
        }
        this.playerEventListener.put(tag, listener);
    }

    public final void addSongInfo(int index, @NotNull SongInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        this.provider.addSongInfo(index, info);
    }

    public final void cacheSwitch(boolean z) {
        StarrySkyConstant.INSTANCE.setKEY_CACHE_SWITCH(z);
    }

    public final void clearPlayList() {
        this.provider.clearSongInfos();
    }

    public final void clearPlayerEventListener() {
        this.playerEventListener.clear();
    }

    @NotNull
    public final MutableLiveData<FocusInfo> focusStateChange() {
        return this.focusChangeState;
    }

    public final int getAudioSessionId() {
        Playback playbackPlayer = this.playbackManager.player();
        return CommExtKt.orDef$default(playbackPlayer != null ? Integer.valueOf(playbackPlayer.getAudioSessionId()) : null, 0, 1, (Object) null);
    }

    public final long getBufferedPosition() {
        Playback playbackPlayer = this.playbackManager.player();
        return CommExtKt.orDef$default(playbackPlayer != null ? Long.valueOf(playbackPlayer.bufferedPosition()) : null, 0L, 1, (Object) null);
    }

    public final long getDuration() {
        Playback playbackPlayer = this.playbackManager.player();
        return CommExtKt.orDef$default(playbackPlayer != null ? Long.valueOf(playbackPlayer.duration()) : null, 0L, 1, (Object) null);
    }

    @Nullable
    public final SongInfo getNowPlayingSongInfo() {
        Playback playbackPlayer = this.playbackManager.player();
        if (playbackPlayer != null) {
            return playbackPlayer.getCurrPlayInfo();
        }
        return null;
    }

    @NotNull
    public final List<SongInfo> getPlayList() {
        return this.provider.getSongList();
    }

    public final float getPlaybackSpeed() {
        Playback playbackPlayer = this.playbackManager.player();
        return CommExtKt.orDef$default(playbackPlayer != null ? Float.valueOf(playbackPlayer.getPlaybackSpeed()) : null, 0.0f, 1, (Object) null);
    }

    public final long getPlayingPosition() {
        Playback playbackPlayer = this.playbackManager.player();
        return CommExtKt.orDef$default(playbackPlayer != null ? Long.valueOf(playbackPlayer.currentStreamPosition()) : null, 0L, 1, (Object) null);
    }

    @NotNull
    public final RepeatMode getRepeatMode() {
        return RepeatMode.INSTANCE.getWith();
    }

    public final float getVolume() {
        Playback playbackPlayer = this.playbackManager.player();
        return CommExtKt.orDef$default(playbackPlayer != null ? Float.valueOf(playbackPlayer.getVolume()) : null, 0.0f, 1, (Object) null);
    }

    public final boolean isBuffering() {
        PlaybackStage value = this.playbackState.getValue();
        return Intrinsics.areEqual(value != null ? value.getStage() : null, PlaybackStage.BUFFERING);
    }

    public final boolean isIdle() {
        PlaybackStage value = this.playbackState.getValue();
        return Intrinsics.areEqual(value != null ? value.getStage() : null, PlaybackStage.IDLE);
    }

    public final boolean isPaused() {
        PlaybackStage value = this.playbackState.getValue();
        return Intrinsics.areEqual(value != null ? value.getStage() : null, PlaybackStage.PAUSE);
    }

    public final boolean isPlaying() {
        PlaybackStage value = this.playbackState.getValue();
        return Intrinsics.areEqual(value != null ? value.getStage() : null, PlaybackStage.PLAYING);
    }

    public final boolean isSkipToNextEnabled() {
        return this.playbackManager.isSkipToNextEnabled();
    }

    public final boolean isSkipToPreviousEnabled() {
        return this.playbackManager.isSkipToPreviousEnabled();
    }

    public final void onDerailleur(boolean refer, float multiple) {
        this.playbackManager.onDerailleur(refer, multiple);
    }

    public final void onFocusStateChange(@NotNull FocusInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        this.focusChangeState.postValue(info);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onPlaybackStateUpdated(@org.jetbrains.annotations.NotNull com.lzx.starrysky.manager.PlaybackStage r6) {
        /*
            r5 = this;
            java.lang.String r0 = "playbackStage"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = r6.getStage()
            int r1 = r0.hashCode()
            switch(r1) {
                case 2242516: goto L4c;
                case 66247144: goto L43;
                case 75902422: goto L3a;
                case 224418830: goto L11;
                default: goto L10;
            }
        L10:
            goto L5f
        L11:
            java.lang.String r1 = "PLAYING"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L5f
            com.lzx.starrysky.utils.TimerTaskManager r0 = r5.timerTaskManager
            if (r0 == 0) goto L24
            r1 = 1
            r2 = 0
            r3 = 0
            com.lzx.starrysky.utils.TimerTaskManager.startToUpdateProgress$default(r0, r3, r1, r2)
        L24:
            com.lzx.starrysky.utils.StarrySkyConstant r0 = com.lzx.starrysky.utils.StarrySkyConstant.INSTANCE
            boolean r0 = r0.getKeyEffectSwitch()
            if (r0 == 0) goto L5f
            com.lzx.starrysky.StarrySkyInstall r0 = com.lzx.starrysky.StarrySkyInstall.INSTANCE
            com.lzx.starrysky.control.VoiceEffect r0 = r0.getVoiceEffect$starrysky_release()
            int r1 = r5.getAudioSessionId()
            r0.attachAudioEffect(r1)
            goto L5f
        L3a:
            java.lang.String r1 = "PAUSE"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L55
            goto L5f
        L43:
            java.lang.String r1 = "ERROR"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L55
            goto L5f
        L4c:
            java.lang.String r1 = "IDLE"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L55
            goto L5f
        L55:
            com.lzx.starrysky.utils.TimerTaskManager r0 = r5.timerTaskManager
            if (r0 == 0) goto L5c
            r0.stopToUpdateProgress()
        L5c:
            r0 = 0
            r5.isRunningTimeTask = r0
        L5f:
            com.lzx.starrysky.GlobalPlaybackStageListener r0 = r5.globalPlaybackStageListener
            if (r0 == 0) goto L66
            r0.onPlaybackStageChange(r6)
        L66:
            androidx.lifecycle.MutableLiveData<com.lzx.starrysky.manager.PlaybackStage> r0 = r5.playbackState
            r0.setValue(r6)
            java.util.HashMap<java.lang.String, com.lzx.starrysky.OnPlayerEventListener> r0 = r5.playerEventListener
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L75:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L8b
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r1 = r1.getValue()
            com.lzx.starrysky.OnPlayerEventListener r1 = (com.lzx.starrysky.OnPlayerEventListener) r1
            r1.onPlaybackStageChange(r6)
            goto L75
        L8b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lzx.starrysky.control.PlayerControl.onPlaybackStateUpdated(com.lzx.starrysky.manager.PlaybackStage):void");
    }

    public final void pauseMusic() {
        this.playbackManager.onPause();
    }

    public final void playMusic(@NotNull List<SongInfo> mediaList, int index) {
        Intrinsics.checkNotNullParameter(mediaList, "mediaList");
        if (mediaList.isEmpty()) {
            throw new IllegalStateException("播放列表不能为空");
        }
        if (!CommExtKt.isIndexPlayable(index, mediaList)) {
            throw new IllegalStateException("请检查下标合法性");
        }
        if (!this.isSkipMediaQueue) {
            updatePlayList(mediaList);
        }
        playMusicImpl((SongInfo) CollectionsKt.getOrNull(mediaList, index));
    }

    public final void playMusicById(@Nullable String songId) {
        if (songId == null) {
            return;
        }
        if (this.isSkipMediaQueue) {
            throw new IllegalStateException("skipMediaQueue 模式下不能使用该方法");
        }
        if (this.provider.hasSongInfo(songId)) {
            playMusicImpl(this.provider.getSongInfoById(songId));
        }
    }

    public final void playMusicByInfo(@Nullable SongInfo info) {
        if (info == null) {
            return;
        }
        if (!this.isSkipMediaQueue) {
            this.provider.addSongInfo(info);
        }
        playMusicImpl(info);
    }

    public final void playMusicByUrl(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        SongInfo songInfoCreate = SongInfo.INSTANCE.create(url);
        if (!this.isSkipMediaQueue) {
            this.provider.addSongInfo(songInfoCreate);
        }
        playMusicImpl(songInfoCreate);
    }

    @NotNull
    public final MutableLiveData<PlaybackStage> playbackState() {
        return this.playbackState;
    }

    public final void prepare() {
        if (this.isSkipMediaQueue) {
            throw new IllegalStateException("skipMediaQueue 模式下不能使用该方法");
        }
        this.playbackManager.onPrepare();
    }

    public final void prepareById(@NotNull String songId) {
        Intrinsics.checkNotNullParameter(songId, "songId");
        if (this.isSkipMediaQueue) {
            throw new IllegalStateException("skipMediaQueue 模式下不能使用该方法");
        }
        this.playbackManager.onPrepareById(songId);
    }

    public final void prepareByInfo(@NotNull SongInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        this.playbackManager.onPrepareByInfo(info);
    }

    public final void prepareByUrl(@NotNull String songUrl) {
        Intrinsics.checkNotNullParameter(songUrl, "songUrl");
        this.playbackManager.onPrepareByUrl(songUrl);
    }

    @NotNull
    public final List<SongInfo> querySongInfoInLocal(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = context.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, null, null, null, "is_music");
        if (cursorQuery == null) {
            return arrayList;
        }
        while (cursorQuery.moveToNext()) {
            SongInfo songInfo = new SongInfo(null, null, null, null, null, 0L, false, null, 255, null);
            String string = cursorQuery.getString(cursorQuery.getColumnIndex("_data"));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            songInfo.setSongUrl(string);
            String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("title"));
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            songInfo.setSongName(string2);
            songInfo.setDuration(cursorQuery.getLong(cursorQuery.getColumnIndex("duration")));
            songInfo.setSongId(CommExtKt.md5(songInfo.getSongUrl().length() > 0 ? songInfo.getSongUrl() : String.valueOf(System.currentTimeMillis())));
            arrayList.add(songInfo);
        }
        cursorQuery.close();
        return arrayList;
    }

    public final void release() {
        TimerTaskManager timerTaskManager = this.timerTaskManager;
        if (timerTaskManager != null) {
            timerTaskManager.stopToUpdateProgress();
        }
        this.isRunningTimeTask = false;
        this.timerTaskManager = null;
    }

    public final void removePlayerEventListener(@NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.playerEventListener.remove(tag);
    }

    public final void removeProgressListener(@NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.progressListener.remove(tag);
    }

    public final void removeSongInfo(@Nullable String songId) {
        if (this.isSkipMediaQueue) {
            throw new IllegalStateException("skipMediaQueue 模式下不能使用该方法");
        }
        if (songId != null) {
            this.playbackManager.removeSongInfo(songId);
        }
    }

    public final void replayCurrMusic() {
        this.playbackManager.replayCurrMusic();
    }

    public final void resetVariable(@Nullable Activity activity) {
        this.interceptors.clear();
        this.playbackManager.resetVariable$starrysky_release(activity);
    }

    public final void restoreMusic() {
        this.playbackManager.onRestoreMusic();
    }

    public final void rewind(float speed) {
        this.playbackManager.onRewind(speed);
    }

    public final void seekTo(long pos, boolean isPlayWhenPaused) {
        this.playbackManager.onSeekTo(pos, isPlayWhenPaused);
    }

    public final void setOnPlayProgressListener(@NotNull OnPlayProgressListener listener, @Nullable String tag) {
        TimerTaskManager timerTaskManager;
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (tag != null) {
            this.progressListener.put(tag, listener);
        }
        if (this.isRunningTimeTask || !isPlaying() || (timerTaskManager = this.timerTaskManager) == null) {
            return;
        }
        TimerTaskManager.startToUpdateProgress$default(timerTaskManager, 0L, 1, null);
    }

    public final void setRepeatMode(int repeatMode, boolean isLoop) {
        if (this.isSkipMediaQueue && repeatMode != 200) {
            throw new IllegalStateException("isSkipMediaQueue 模式下只能设置单曲模式");
        }
        RepeatMode.INSTANCE.saveRepeatMode(repeatMode, isLoop);
        this.playbackManager.setRepeatMode(repeatMode, isLoop);
    }

    public final void setVolume(float audioVolume) {
        if (audioVolume > 1.0f && audioVolume < 100.0f) {
            audioVolume /= 100.0f;
        }
        Playback playbackPlayer = this.playbackManager.player();
        if (playbackPlayer != null) {
            playbackPlayer.setVolume(audioVolume);
        }
    }

    @NotNull
    public final PlayerControl setWithOutCallback(boolean withOutCallback) {
        this.playbackManager.attachWithOutCallback(withOutCallback);
        return this;
    }

    @NotNull
    public final PlayerControl skipMediaQueue(boolean isSkipMediaQueue) {
        this.isSkipMediaQueue = isSkipMediaQueue;
        this.playbackManager.attachSkipMediaQueue(isSkipMediaQueue);
        return this;
    }

    public final void skipToNext() {
        this.playbackManager.onSkipToNext();
    }

    public final void skipToPrevious() {
        this.playbackManager.onSkipToPrevious();
    }

    public final void stopByTimedOff(long time, boolean isPause, boolean isFinishCurrSong) {
        if (time <= 0) {
            return;
        }
        if (this.isSkipMediaQueue) {
            throw new IllegalStateException("skipMediaQueue 模式下不能使用该方法");
        }
        this.playbackManager.onStopByTimedOff(time, isPause, isFinishCurrSong);
    }

    public final void stopMusic() {
        this.playbackManager.onStop();
    }

    public final void updateCurrIndex() {
        this.playbackManager.updateCurrIndex();
    }

    public final void updatePlayList(@NotNull List<SongInfo> songInfos) {
        Intrinsics.checkNotNullParameter(songInfos, "songInfos");
        this.provider.setSongList(songInfos);
    }

    public final void updateShuffleSongList() {
        this.provider.updateShuffleSongList();
    }

    public final int getNowPlayingIndex() {
        return MediaSourceProvider.getIndexById$default(this.provider, getNowPlayingSongId(), false, 2, null);
    }

    @NotNull
    public final String getNowPlayingSongId() {
        String songId;
        SongInfo nowPlayingSongInfo = getNowPlayingSongInfo();
        if (nowPlayingSongInfo != null) {
            songId = nowPlayingSongInfo.getSongId();
        } else {
            songId = null;
        }
        if (songId == null) {
            return "";
        }
        return songId;
    }

    @NotNull
    public final String getNowPlayingSongUrl() {
        String songUrl;
        SongInfo nowPlayingSongInfo = getNowPlayingSongInfo();
        if (nowPlayingSongInfo != null) {
            songUrl = nowPlayingSongInfo.getSongUrl();
        } else {
            songUrl = null;
        }
        if (songUrl == null) {
            return "";
        }
        return songUrl;
    }

    public final boolean isCurrMusicIsBuffering(@Nullable String songId) {
        if (isCurrMusicIsPlayingMusic(songId) && isBuffering()) {
            return true;
        }
        return false;
    }

    public final boolean isCurrMusicIsIdea(@Nullable String songId) {
        if (isCurrMusicIsPlayingMusic(songId) && isIdle()) {
            return true;
        }
        return false;
    }

    public final boolean isCurrMusicIsPaused(@Nullable String songId) {
        if (isCurrMusicIsPlayingMusic(songId) && isPaused()) {
            return true;
        }
        return false;
    }

    public final boolean isCurrMusicIsPlaying(@Nullable String songId) {
        if (isCurrMusicIsPlayingMusic(songId) && isPlaying()) {
            return true;
        }
        return false;
    }
}
