package com.lzx.starrysky.playback;

import android.content.Context;
import android.net.Uri;
import com.facebook.share.internal.ShareConstants;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.SimpleExoPlayer;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.TracksInfo;
import com.google.android.exoplayer2.audio.AudioAttributes;
import com.google.android.exoplayer2.extractor.DefaultExtractorsFactory;
import com.google.android.exoplayer2.li;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.ProgressiveMediaSource;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.dash.DashMediaSource;
import com.google.android.exoplayer2.source.hls.HlsMediaSource;
import com.google.android.exoplayer2.source.rtsp.RtspMediaSource;
import com.google.android.exoplayer2.source.smoothstreaming.SsMediaSource;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import com.google.android.exoplayer2.trackselection.TrackSelectionArray;
import com.google.android.exoplayer2.trackselection.TrackSelectionParameters;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DefaultDataSource;
import com.google.android.exoplayer2.upstream.DefaultHttpDataSource;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.upstream.cache.CacheDataSource;
import com.google.android.exoplayer2.util.Util;
import com.lzx.starrysky.SongInfo;
import com.lzx.starrysky.StarrySky;
import com.lzx.starrysky.cache.ExoCache;
import com.lzx.starrysky.cache.ICache;
import com.lzx.starrysky.playback.FocusManager;
import com.lzx.starrysky.playback.Playback;
import com.lzx.starrysky.utils.CommExtKt;
import com.novelah.net.request.CardOverTurnRequest;
import com.smartdigimkt.expressad.advanced.js.NativeAdvancedJsUtils;
import com.smartdigimkt.q0.b;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 Z2\u00020\u00012\u00020\u0002:\u0002Z[B!\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010&\u001a\u00020'H\u0016J\b\u0010(\u001a\u00020\bH\u0016J\b\u0010)\u001a\u00020*H\u0016J\b\u0010+\u001a\u00020*H\u0016J\b\u0010,\u001a\u00020*H\u0016J\u0010\u00103\u001a\u0002042\u0006\u00105\u001a\u000206H\u0016J\b\u00107\u001a\u000206H\u0016J\n\u00108\u001a\u0004\u0018\u00010\u0018H\u0016J\b\u00109\u001a\u00020'H\u0016J\b\u0010:\u001a\u00020\bH\u0002J\u0018\u0010;\u001a\u0002042\u0006\u0010<\u001a\u00020\u00182\u0006\u0010=\u001a\u00020\bH\u0016J\f\u0010>\u001a\u00020\b*\u00020.H\u0002J\u0010\u0010?\u001a\u00020\u00122\u0006\u0010@\u001a\u00020.H\u0002J\b\u0010A\u001a\u000204H\u0002J\u0012\u0010B\u001a\u0004\u0018\u00010\u000e2\u0006\u0010C\u001a\u00020'H\u0002J\f\u0010D\u001a\u00020\b*\u00020'H\u0002J\u001e\u0010E\u001a\u0004\u0018\u00010F2\b\u0010G\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0005\u001a\u0004\u0018\u00010HH\u0002J\b\u0010I\u001a\u000204H\u0016J\b\u0010J\u001a\u000204H\u0016J\u0010\u0010K\u001a\u0002042\u0006\u0010L\u001a\u00020*H\u0016J\u0010\u0010M\u001a\u0002042\u0006\u0010N\u001a\u000206H\u0016J\u0010\u0010O\u001a\u0002042\u0006\u0010N\u001a\u000206H\u0016J\u0018\u0010P\u001a\u0002042\u0006\u0010Q\u001a\u00020\b2\u0006\u0010R\u001a\u000206H\u0016J\b\u0010S\u001a\u000206H\u0016J\b\u0010T\u001a\u000204H\u0016J\b\u0010U\u001a\u000204H\u0016J\u0012\u0010V\u001a\u0002042\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\u0010\u0010W\u001a\u0002042\u0006\u0010X\u001a\u00020YH\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u001f\u0010\u001b\u001a\u00060\u001cR\u00020\u00008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001d\u0010\u001eR\u000e\u0010!\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010-\u001a\u00020.X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102¨\u0006\\"}, d2 = {"Lcom/lzx/starrysky/playback/ExoPlayback;", "Lcom/lzx/starrysky/playback/Playback;", "Lcom/lzx/starrysky/playback/FocusManager$OnFocusStateChangeListener;", AdminPermission.CONTEXT, "Landroid/content/Context;", b.O, "Lcom/lzx/starrysky/cache/ICache;", "isAutoManagerFocus", "", "<init>", "(Landroid/content/Context;Lcom/lzx/starrysky/cache/ICache;Z)V", "getContext", "()Landroid/content/Context;", "dataSourceFactory", "Lcom/google/android/exoplayer2/upstream/DataSource$Factory;", "player", "Lcom/google/android/exoplayer2/SimpleExoPlayer;", "mediaSource", "Lcom/google/android/exoplayer2/source/MediaSource;", "trackSelector", "Lcom/google/android/exoplayer2/trackselection/DefaultTrackSelector;", "trackSelectorParameters", "Lcom/google/android/exoplayer2/trackselection/DefaultTrackSelector$Parameters;", "currSongInfo", "Lcom/lzx/starrysky/SongInfo;", "callback", "Lcom/lzx/starrysky/playback/Playback$Callback;", "eventListener", "Lcom/lzx/starrysky/playback/ExoPlayback$ExoPlayerEventListener;", "getEventListener", "()Lcom/lzx/starrysky/playback/ExoPlayback$ExoPlayerEventListener;", "eventListener$delegate", "Lkotlin/Lazy;", "sourceTypeErrorInfo", "Lcom/lzx/starrysky/playback/SourceTypeErrorInfo;", "focusManager", "Lcom/lzx/starrysky/playback/FocusManager;", "hasError", "playbackState", "", "isPlaying", "currentStreamPosition", "", "bufferedPosition", "duration", "currentMediaId", "", "getCurrentMediaId", "()Ljava/lang/String;", "setCurrentMediaId", "(Ljava/lang/String;)V", NativeAdvancedJsUtils.i, "", "audioVolume", "", "getVolume", "getCurrPlayInfo", "getAudioSessionId", "getPlayWhenReady", "play", "songInfo", "isPlayWhenReady", "hasMediaSource", "createMediaSource", ShareConstants.FEED_SOURCE_PARAM, "createExoPlayer", "buildDataSourceFactory", "type", "isStreamingType", "buildCacheDataSource", "Lcom/google/android/exoplayer2/upstream/cache/CacheDataSource$Factory;", "upstreamFactory", "Lcom/google/android/exoplayer2/upstream/cache/Cache;", "stop", "pause", "seekTo", b.b0, "onFastForward", "speed", "onRewind", "onDerailleur", TTEDPEventConstants.EDP_EVENT_PROPERTY_REFER, CardOverTurnRequest.MULTIPLE, "getPlaybackSpeed", "skipToNext", "skipToPrevious", "setCallback", "focusStateChange", "info", "Lcom/lzx/starrysky/playback/FocusInfo;", "Companion", "ExoPlayerEventListener", "starrysky_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExoPlayback.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExoPlayback.kt\ncom/lzx/starrysky/playback/ExoPlayback\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,481:1\n1#2:482\n*E\n"})
public final class ExoPlayback implements Playback, FocusManager.OnFocusStateChangeListener {
    public static final int TYPE_FLAC = 500;
    public static final int TYPE_RTMP = 400;

    @Nullable
    private final ICache cache;

    @Nullable
    private Playback.Callback callback;

    @NotNull
    private final Context context;

    @Nullable
    private SongInfo currSongInfo;

    @NotNull
    private String currentMediaId;

    @Nullable
    private DataSource.Factory dataSourceFactory;

    /* JADX INFO: renamed from: eventListener$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy eventListener;

    @NotNull
    private FocusManager focusManager;
    private boolean hasError;
    private final boolean isAutoManagerFocus;

    @Nullable
    private MediaSource mediaSource;

    @Nullable
    private SimpleExoPlayer player;

    @NotNull
    private SourceTypeErrorInfo sourceTypeErrorInfo;

    @Nullable
    private DefaultTrackSelector trackSelector;

    @Nullable
    private DefaultTrackSelector.Parameters trackSelectorParameters;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\r"}, d2 = {"Lcom/lzx/starrysky/playback/ExoPlayback$ExoPlayerEventListener;", "Lcom/google/android/exoplayer2/Player$EventListener;", "<init>", "(Lcom/lzx/starrysky/playback/ExoPlayback;)V", "onPlayerStateChanged", "", "playWhenReady", "", "playbackState", "", "onPlayerError", "error", "Lcom/google/android/exoplayer2/PlaybackException;", "starrysky_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class ExoPlayerEventListener implements Player.EventListener {
        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onAvailableCommandsChanged(Player.Commands commands) {
            li.IL1Iii(this, commands);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onEvents(Player player, Player.Events events) {
            li.ILil(this, player, events);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onIsLoadingChanged(boolean z) {
            li.I1I(this, z);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onIsPlayingChanged(boolean z) {
            li.m4968IL(this, z);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onLoadingChanged(boolean z) {
            li.Ilil(this, z);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onMaxSeekToPreviousPositionChanged(long j) {
            li.m4977lLi1LL(this, j);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onMediaItemTransition(MediaItem mediaItem, int i) {
            li.m4973iILLL1(this, mediaItem, i);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onMediaMetadataChanged(MediaMetadata mediaMetadata) {
            li.m4969IiL(this, mediaMetadata);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onPlayWhenReadyChanged(boolean z, int i) {
            li.m4971L11I(this, z, i);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {
            li.m4978il(this, playbackParameters);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onPlaybackStateChanged(int i) {
            li.ILL(this, i);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onPlaybackSuppressionReasonChanged(int i) {
            li.m4970Ll1(this, i);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onPlayerErrorChanged(PlaybackException playbackException) {
            li.m4967ILl(this, playbackException);
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0009  */
        @Override // com.google.android.exoplayer2.Player.EventListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void onPlayerStateChanged(boolean r6, int r7) {
            /*
                r5 = this;
                r0 = 3
                r1 = 1
                if (r7 == r1) goto L1d
                r2 = 2
                if (r7 == r2) goto L26
                if (r7 == r0) goto Lb
            L9:
                r2 = r1
                goto L26
            Lb:
                com.lzx.starrysky.playback.ExoPlayback r2 = com.lzx.starrysky.playback.ExoPlayback.this
                com.google.android.exoplayer2.SimpleExoPlayer r2 = com.lzx.starrysky.playback.ExoPlayback.access$getPlayer$p(r2)
                if (r2 == 0) goto L1b
                boolean r2 = r2.getPlayWhenReady()
                if (r2 != r1) goto L1b
                r2 = r0
                goto L26
            L1b:
                r2 = 4
                goto L26
            L1d:
                com.lzx.starrysky.playback.ExoPlayback r2 = com.lzx.starrysky.playback.ExoPlayback.this
                boolean r2 = com.lzx.starrysky.playback.ExoPlayback.access$getHasError$p(r2)
                if (r2 == 0) goto L9
                r2 = 6
            L26:
                com.lzx.starrysky.playback.ExoPlayback r3 = com.lzx.starrysky.playback.ExoPlayback.this
                boolean r3 = com.lzx.starrysky.playback.ExoPlayback.access$getHasError$p(r3)
                if (r3 != 0) goto L3f
                com.lzx.starrysky.playback.ExoPlayback r3 = com.lzx.starrysky.playback.ExoPlayback.this
                com.lzx.starrysky.playback.Playback$Callback r3 = com.lzx.starrysky.playback.ExoPlayback.access$getCallback$p(r3)
                if (r3 == 0) goto L3f
                com.lzx.starrysky.playback.ExoPlayback r4 = com.lzx.starrysky.playback.ExoPlayback.this
                com.lzx.starrysky.SongInfo r4 = com.lzx.starrysky.playback.ExoPlayback.access$getCurrSongInfo$p(r4)
                r3.onPlayerStateChanged(r4, r6, r2)
            L3f:
                if (r7 != r0) goto L4a
                com.lzx.starrysky.playback.ExoPlayback r6 = com.lzx.starrysky.playback.ExoPlayback.this
                com.lzx.starrysky.playback.SourceTypeErrorInfo r6 = com.lzx.starrysky.playback.ExoPlayback.access$getSourceTypeErrorInfo$p(r6)
                r6.clear()
            L4a:
                if (r7 != r1) goto L53
                com.lzx.starrysky.playback.ExoPlayback r6 = com.lzx.starrysky.playback.ExoPlayback.this
                java.lang.String r7 = ""
                r6.setCurrentMediaId(r7)
            L53:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.lzx.starrysky.playback.ExoPlayback.ExoPlayerEventListener.onPlayerStateChanged(boolean, int):void");
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onPlaylistMetadataChanged(MediaMetadata mediaMetadata) {
            li.LlLI1(this, mediaMetadata);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onPositionDiscontinuity(int i) {
            li.m4976llL1ii(this, i);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onRepeatModeChanged(int i) {
            li.iIi1(this, i);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onSeekBackIncrementChanged(long j) {
            li.iIlLiL(this, j);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onSeekForwardIncrementChanged(long j) {
            li.I11li1(this, j);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onSeekProcessed() {
            li.m4979lL(this);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onShuffleModeEnabledChanged(boolean z) {
            li.I11L(this, z);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onTimelineChanged(Timeline timeline, int i) {
            li.llliI(this, timeline, i);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onTrackSelectionParametersChanged(TrackSelectionParameters trackSelectionParameters) {
            li.m4980l(this, trackSelectionParameters);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onTracksChanged(TrackGroupArray trackGroupArray, TrackSelectionArray trackSelectionArray) {
            li.m49811(this, trackGroupArray, trackSelectionArray);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onTracksInfoChanged(TracksInfo tracksInfo) {
            li.m4972LlLLL(this, tracksInfo);
        }

        public ExoPlayerEventListener() {
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public void onPlayerError(@NotNull PlaybackException error) {
            String strValueOf;
            Intrinsics.checkNotNullParameter(error, "error");
            error.printStackTrace();
            ExoPlayback.this.hasError = true;
            if (!(error instanceof ExoPlaybackException)) {
                Playback.Callback callback = ExoPlayback.this.callback;
                if (callback != null) {
                    callback.onPlaybackError(ExoPlayback.this.currSongInfo, "ExoPlayer error " + error);
                    return;
                }
                return;
            }
            ExoPlaybackException exoPlaybackException = (ExoPlaybackException) error;
            int i = exoPlaybackException.type;
            if (i == 0) {
                strValueOf = String.valueOf(exoPlaybackException.getSourceException().getMessage());
            } else if (i == 1) {
                strValueOf = String.valueOf(exoPlaybackException.getRendererException().getMessage());
            } else if (i != 2) {
                strValueOf = "Unknown: " + error;
            } else {
                strValueOf = String.valueOf(exoPlaybackException.getUnexpectedException().getMessage());
            }
            if (exoPlaybackException.type == 0) {
                ExoPlayback.this.sourceTypeErrorInfo.setHappenSourceError(true);
                ExoPlayback.this.sourceTypeErrorInfo.setSeekToPositionWhenError(ExoPlayback.this.sourceTypeErrorInfo.getSeekToPosition());
                ExoPlayback.this.sourceTypeErrorInfo.setCurrPositionWhenError(ExoPlayback.this.currentStreamPosition());
            }
            Playback.Callback callback2 = ExoPlayback.this.callback;
            if (callback2 != null) {
                callback2.onPlaybackError(ExoPlayback.this.currSongInfo, "ExoPlayer error " + strValueOf);
            }
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onPositionDiscontinuity(Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i) {
            li.m4975lIlii(this, positionInfo, positionInfo2, i);
        }
    }

    private final synchronized CacheDataSource.Factory buildCacheDataSource(DataSource.Factory upstreamFactory, Cache cache) {
        return cache != null ? new CacheDataSource.Factory().setCache(cache).setUpstreamDataSourceFactory(upstreamFactory).setFlags(2) : null;
    }

    private final synchronized DataSource.Factory buildDataSourceFactory(int type) {
        DefaultHttpDataSource.Factory allowCrossProtocolRedirects;
        ICache iCache;
        try {
            String userAgent = Util.getUserAgent(this.context, "StarrySky");
            Intrinsics.checkNotNullExpressionValue(userAgent, "getUserAgent(...)");
            allowCrossProtocolRedirects = new DefaultHttpDataSource.Factory().setUserAgent(userAgent).setDefaultRequestProperties(MapsKt.mapOf(TuplesKt.to("Referer", "https://*.finovel.net"))).setConnectTimeoutMs(8000).setReadTimeoutMs(8000).setAllowCrossProtocolRedirects(true);
            Intrinsics.checkNotNullExpressionValue(allowCrossProtocolRedirects, "setAllowCrossProtocolRedirects(...)");
            iCache = this.cache;
        } catch (Throwable th) {
            throw th;
        }
        return (iCache == null || !iCache.isOpenCache() || !(this.cache instanceof ExoCache) || isStreamingType(type)) ? new DefaultDataSource.Factory(this.context, allowCrossProtocolRedirects) : buildCacheDataSource(new DefaultDataSource.Factory(this.context, allowCrossProtocolRedirects), ((ExoCache) this.cache).getDownloadCache());
    }

    private final synchronized void createExoPlayer() {
        SimpleExoPlayer simpleExoPlayer;
        try {
            if (this.player == null) {
                DefaultRenderersFactory extensionRendererMode = new DefaultRenderersFactory(this.context).setExtensionRendererMode(2);
                Intrinsics.checkNotNullExpressionValue(extensionRendererMode, "setExtensionRendererMode(...)");
                this.trackSelectorParameters = new DefaultTrackSelector.ParametersBuilder(this.context).build();
                DefaultTrackSelector defaultTrackSelector = new DefaultTrackSelector(this.context);
                this.trackSelector = defaultTrackSelector;
                DefaultTrackSelector.Parameters parameters = this.trackSelectorParameters;
                Intrinsics.checkNotNull(parameters, "null cannot be cast to non-null type com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters");
                defaultTrackSelector.setParameters(parameters);
                SimpleExoPlayer.Builder builder = new SimpleExoPlayer.Builder(this.context, extensionRendererMode);
                DefaultTrackSelector defaultTrackSelector2 = this.trackSelector;
                Intrinsics.checkNotNull(defaultTrackSelector2);
                SimpleExoPlayer simpleExoPlayerBuild = builder.setTrackSelector(defaultTrackSelector2).build();
                this.player = simpleExoPlayerBuild;
                if (simpleExoPlayerBuild != null) {
                    simpleExoPlayerBuild.addListener(getEventListener());
                }
                SimpleExoPlayer simpleExoPlayer2 = this.player;
                if (simpleExoPlayer2 != null) {
                    simpleExoPlayer2.setAudioAttributes(AudioAttributes.DEFAULT, this.isAutoManagerFocus);
                }
                if (!this.isAutoManagerFocus && (simpleExoPlayer = this.player) != null) {
                    this.focusManager.updateAudioFocus(getPlayWhenReady(), simpleExoPlayer.getPlaybackState());
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private final synchronized MediaSource createMediaSource(String source) {
        ProgressiveMediaSource progressiveMediaSourceCreateMediaSource;
        try {
            Uri uri = Uri.parse(source);
            int iInferContentType = CommExtKt.isRTMP(source) ? 400 : CommExtKt.isFLAC(source) ? 500 : Util.inferContentType(uri, null);
            DataSource.Factory factoryBuildDataSourceFactory = buildDataSourceFactory(iInferContentType);
            this.dataSourceFactory = factoryBuildDataSourceFactory;
            if (iInferContentType == 0) {
                if (!hasMediaSource("source.dash.DashMediaSource")) {
                    throw new IllegalStateException("has not DashMediaSource");
                }
                DataSource.Factory factory = this.dataSourceFactory;
                Intrinsics.checkNotNull(factory);
                DashMediaSource dashMediaSourceCreateMediaSource = new DashMediaSource.Factory(factory).createMediaSource(MediaItem.fromUri(uri));
                Intrinsics.checkNotNullExpressionValue(dashMediaSourceCreateMediaSource, "createMediaSource(...)");
                return dashMediaSourceCreateMediaSource;
            }
            if (iInferContentType == 1) {
                if (!hasMediaSource("source.smoothstreaming.SsMediaSource")) {
                    throw new IllegalStateException("has not SsMediaSource");
                }
                DataSource.Factory factory2 = this.dataSourceFactory;
                Intrinsics.checkNotNull(factory2);
                SsMediaSource ssMediaSourceCreateMediaSource = new SsMediaSource.Factory(factory2).createMediaSource(MediaItem.fromUri(uri));
                Intrinsics.checkNotNullExpressionValue(ssMediaSourceCreateMediaSource, "createMediaSource(...)");
                return ssMediaSourceCreateMediaSource;
            }
            if (iInferContentType == 2) {
                if (!hasMediaSource("source.hls.HlsMediaSource")) {
                    throw new IllegalStateException("has not HlsMediaSource");
                }
                DataSource.Factory factory3 = this.dataSourceFactory;
                Intrinsics.checkNotNull(factory3);
                HlsMediaSource hlsMediaSourceCreateMediaSource = new HlsMediaSource.Factory(factory3).createMediaSource(MediaItem.fromUri(uri));
                Intrinsics.checkNotNullExpressionValue(hlsMediaSourceCreateMediaSource, "createMediaSource(...)");
                return hlsMediaSourceCreateMediaSource;
            }
            if (iInferContentType == 3) {
                if (!hasMediaSource("source.rtsp.RtspMediaSource")) {
                    throw new IllegalStateException("has not RtspMediaSource");
                }
                RtspMediaSource rtspMediaSourceCreateMediaSource = new RtspMediaSource.Factory().createMediaSource(MediaItem.fromUri(uri));
                Intrinsics.checkNotNullExpressionValue(rtspMediaSourceCreateMediaSource, "createMediaSource(...)");
                return rtspMediaSourceCreateMediaSource;
            }
            if (iInferContentType == 4) {
                Intrinsics.checkNotNull(factoryBuildDataSourceFactory);
                progressiveMediaSourceCreateMediaSource = new ProgressiveMediaSource.Factory(factoryBuildDataSourceFactory).createMediaSource(MediaItem.fromUri(uri));
                Intrinsics.checkNotNull(progressiveMediaSourceCreateMediaSource);
            } else {
                if (iInferContentType != 500) {
                    throw new IllegalStateException("Unsupported type: " + iInferContentType);
                }
                DefaultExtractorsFactory defaultExtractorsFactory = new DefaultExtractorsFactory();
                DataSource.Factory factory4 = this.dataSourceFactory;
                Intrinsics.checkNotNull(factory4);
                progressiveMediaSourceCreateMediaSource = new ProgressiveMediaSource.Factory(factory4, defaultExtractorsFactory).createMediaSource(MediaItem.fromUri(uri));
                Intrinsics.checkNotNull(progressiveMediaSourceCreateMediaSource);
            }
            return progressiveMediaSourceCreateMediaSource;
        } catch (Throwable th) {
            throw th;
        }
    }

    private final boolean isStreamingType(int i) {
        return i == 400 || i == 0 || i == 1 || i == 2;
    }

    @Override // com.lzx.starrysky.playback.Playback
    public void setVolume(float audioVolume) {
        if (audioVolume < 0.0f) {
            audioVolume = 0.0f;
        }
        if (audioVolume > 1.0f) {
            audioVolume = 1.0f;
        }
        SimpleExoPlayer simpleExoPlayer = this.player;
        if (simpleExoPlayer != null) {
            simpleExoPlayer.setVolume(audioVolume);
        }
    }

    public ExoPlayback(@NotNull Context context, @Nullable ICache iCache, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.cache = iCache;
        this.isAutoManagerFocus = z;
        this.eventListener = LazyKt.lazy(new Function0() { // from class: com.lzx.starrysky.playback.IL1Iii
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ExoPlayback.eventListener_delegate$lambda$0(this.f8379ill);
            }
        });
        this.sourceTypeErrorInfo = new SourceTypeErrorInfo();
        FocusManager focusManager = new FocusManager(context);
        this.focusManager = focusManager;
        focusManager.setListener(this);
        this.currentMediaId = "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExoPlayerEventListener eventListener_delegate$lambda$0(ExoPlayback exoPlayback) {
        return exoPlayback.new ExoPlayerEventListener();
    }

    private final ExoPlayerEventListener getEventListener() {
        return (ExoPlayerEventListener) this.eventListener.getValue();
    }

    private final boolean getPlayWhenReady() {
        SimpleExoPlayer simpleExoPlayer = this.player;
        if (simpleExoPlayer != null) {
            return simpleExoPlayer.getPlayWhenReady();
        }
        return false;
    }

    private final boolean hasMediaSource(String str) {
        Object objM11159constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            Class.forName("com.google.android.exoplayer2." + str);
            objM11159constructorimpl = Result.m11159constructorimpl(Boolean.TRUE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM11159constructorimpl = Result.m11159constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM11162exceptionOrNullimpl = Result.m11162exceptionOrNullimpl(objM11159constructorimpl);
        if (thM11162exceptionOrNullimpl != null) {
            thM11162exceptionOrNullimpl.printStackTrace();
        }
        if (Result.m11162exceptionOrNullimpl(objM11159constructorimpl) != null) {
            objM11159constructorimpl = Boolean.FALSE;
        }
        return ((Boolean) objM11159constructorimpl).booleanValue();
    }

    @Override // com.lzx.starrysky.playback.Playback
    public long bufferedPosition() {
        SimpleExoPlayer simpleExoPlayer = this.player;
        return CommExtKt.orDef$default(simpleExoPlayer != null ? Long.valueOf(simpleExoPlayer.getBufferedPosition()) : null, 0L, 1, (Object) null);
    }

    @Override // com.lzx.starrysky.playback.Playback
    public long currentStreamPosition() {
        SimpleExoPlayer simpleExoPlayer = this.player;
        return CommExtKt.orDef$default(simpleExoPlayer != null ? Long.valueOf(simpleExoPlayer.getCurrentPosition()) : null, 0L, 1, (Object) null);
    }

    @Override // com.lzx.starrysky.playback.Playback
    public long duration() {
        SimpleExoPlayer simpleExoPlayer = this.player;
        if (CommExtKt.orDef$default(simpleExoPlayer != null ? Long.valueOf(simpleExoPlayer.getDuration()) : null, 0L, 1, (Object) null) <= 0) {
            return 0L;
        }
        SimpleExoPlayer simpleExoPlayer2 = this.player;
        return CommExtKt.orDef$default(simpleExoPlayer2 != null ? Long.valueOf(simpleExoPlayer2.getDuration()) : null, 0L, 1, (Object) null);
    }

    @Override // com.lzx.starrysky.playback.FocusManager.OnFocusStateChangeListener
    public void focusStateChange(@NotNull FocusInfo info) {
        Playback.Callback callback;
        Intrinsics.checkNotNullParameter(info, "info");
        if (this.isAutoManagerFocus || (callback = this.callback) == null) {
            return;
        }
        callback.onFocusStateChange(new FocusInfo(this.currSongInfo, info.getAudioFocusState(), info.getPlayerCommand(), info.getVolume()));
    }

    @Override // com.lzx.starrysky.playback.Playback
    public int getAudioSessionId() {
        SimpleExoPlayer simpleExoPlayer = this.player;
        if (simpleExoPlayer != null) {
            return simpleExoPlayer.getAudioSessionId();
        }
        return 0;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @Override // com.lzx.starrysky.playback.Playback
    @Nullable
    /* JADX INFO: renamed from: getCurrPlayInfo, reason: from getter */
    public SongInfo getCurrSongInfo() {
        return this.currSongInfo;
    }

    @Override // com.lzx.starrysky.playback.Playback
    @NotNull
    public String getCurrentMediaId() {
        return this.currentMediaId;
    }

    @Override // com.lzx.starrysky.playback.Playback
    public float getPlaybackSpeed() {
        PlaybackParameters playbackParameters;
        SimpleExoPlayer simpleExoPlayer = this.player;
        if (simpleExoPlayer == null || (playbackParameters = simpleExoPlayer.getPlaybackParameters()) == null) {
            return 1.0f;
        }
        return playbackParameters.speed;
    }

    @Override // com.lzx.starrysky.playback.Playback
    public float getVolume() {
        SimpleExoPlayer simpleExoPlayer = this.player;
        if (simpleExoPlayer != null) {
            return simpleExoPlayer.getVolume();
        }
        return -1.0f;
    }

    @Override // com.lzx.starrysky.playback.Playback
    public boolean isPlaying() {
        SimpleExoPlayer simpleExoPlayer = this.player;
        return simpleExoPlayer != null && simpleExoPlayer.getPlayWhenReady();
    }

    @Override // com.lzx.starrysky.playback.Playback
    public void onDerailleur(boolean refer, float multiple) {
        SimpleExoPlayer simpleExoPlayer = this.player;
        if (simpleExoPlayer != null) {
            float f = simpleExoPlayer.getPlaybackParameters().speed;
            float f2 = simpleExoPlayer.getPlaybackParameters().pitch;
            if (refer) {
                multiple *= f;
            }
            if (multiple > 0.0f) {
                simpleExoPlayer.setPlaybackParameters(new PlaybackParameters(multiple, f2));
            }
        }
    }

    @Override // com.lzx.starrysky.playback.Playback
    public void onFastForward(float speed) {
        SimpleExoPlayer simpleExoPlayer = this.player;
        if (simpleExoPlayer != null) {
            simpleExoPlayer.setPlaybackParameters(new PlaybackParameters(simpleExoPlayer.getPlaybackParameters().speed + speed, simpleExoPlayer.getPlaybackParameters().pitch));
        }
    }

    @Override // com.lzx.starrysky.playback.Playback
    public void onRewind(float speed) {
        SimpleExoPlayer simpleExoPlayer = this.player;
        if (simpleExoPlayer != null) {
            float f = simpleExoPlayer.getPlaybackParameters().speed;
            float f2 = simpleExoPlayer.getPlaybackParameters().pitch;
            float f3 = f - speed;
            if (f3 <= 0.0f) {
                f3 = 0.0f;
            }
            simpleExoPlayer.setPlaybackParameters(new PlaybackParameters(f3, f2));
        }
    }

    @Override // com.lzx.starrysky.playback.Playback
    public void pause() {
        SimpleExoPlayer simpleExoPlayer;
        SimpleExoPlayer simpleExoPlayer2 = this.player;
        if (simpleExoPlayer2 != null) {
            simpleExoPlayer2.setPlayWhenReady(false);
        }
        if (this.isAutoManagerFocus || (simpleExoPlayer = this.player) == null) {
            return;
        }
        this.focusManager.updateAudioFocus(getPlayWhenReady(), simpleExoPlayer.getPlaybackState());
    }

    @Override // com.lzx.starrysky.playback.Playback
    public void play(@NotNull SongInfo songInfo, boolean isPlayWhenReady) {
        SimpleExoPlayer simpleExoPlayer;
        Intrinsics.checkNotNullParameter(songInfo, "songInfo");
        String songId = songInfo.getSongId();
        if (songId.length() == 0) {
            return;
        }
        this.currSongInfo = songInfo;
        boolean zAreEqual = Intrinsics.areEqual(songId, getCurrentMediaId());
        boolean z = !zAreEqual;
        if (!zAreEqual) {
            setCurrentMediaId(songId);
        }
        StarrySky starrySky = StarrySky.INSTANCE;
        starrySky.log$starrysky_release("title = " + songInfo.getSongName() + " \n音频是否有改变 = " + z + " \n是否立即播放 = " + isPlayWhenReady + " \nurl = " + songInfo.getSongUrl());
        String songUrl = songInfo.getSongUrl();
        if (songUrl.length() == 0) {
            Playback.Callback callback = this.callback;
            if (callback != null) {
                callback.onPlaybackError(this.currSongInfo, "播放 url 为空");
                return;
            }
            return;
        }
        String strReplace = new Regex(" ").replace(songUrl, "%20");
        ICache iCache = this.cache;
        String proxyUrl = iCache != null ? iCache.getProxyUrl(strReplace, songInfo) : null;
        if (proxyUrl != null && proxyUrl.length() != 0) {
            strReplace = proxyUrl;
        }
        MediaSource mediaSourceCreateMediaSource = createMediaSource(strReplace);
        this.mediaSource = mediaSourceCreateMediaSource;
        if (mediaSourceCreateMediaSource == null) {
            return;
        }
        if (!zAreEqual || this.player == null) {
            createExoPlayer();
            SimpleExoPlayer simpleExoPlayer2 = this.player;
            if (simpleExoPlayer2 != null) {
                MediaSource mediaSource = this.mediaSource;
                Intrinsics.checkNotNull(mediaSource);
                simpleExoPlayer2.setMediaSource(mediaSource);
            }
            SimpleExoPlayer simpleExoPlayer3 = this.player;
            if (simpleExoPlayer3 != null) {
                simpleExoPlayer3.prepare();
            }
            if (!this.isAutoManagerFocus) {
                this.focusManager.updateAudioFocus(getPlayWhenReady(), 2);
            }
        }
        if (this.sourceTypeErrorInfo.getHappenSourceError() && zAreEqual) {
            SimpleExoPlayer simpleExoPlayer4 = this.player;
            if (simpleExoPlayer4 != null) {
                MediaSource mediaSource2 = this.mediaSource;
                Intrinsics.checkNotNull(mediaSource2);
                simpleExoPlayer4.setMediaSource(mediaSource2);
            }
            SimpleExoPlayer simpleExoPlayer5 = this.player;
            if (simpleExoPlayer5 != null) {
                simpleExoPlayer5.prepare();
            }
            if (!this.isAutoManagerFocus) {
                this.focusManager.updateAudioFocus(getPlayWhenReady(), 2);
            }
            if (this.sourceTypeErrorInfo.getCurrPositionWhenError() != 0) {
                if (this.sourceTypeErrorInfo.getSeekToPositionWhenError() != 0) {
                    SimpleExoPlayer simpleExoPlayer6 = this.player;
                    if (simpleExoPlayer6 != null) {
                        simpleExoPlayer6.seekTo(this.sourceTypeErrorInfo.getSeekToPositionWhenError());
                    }
                } else {
                    SimpleExoPlayer simpleExoPlayer7 = this.player;
                    if (simpleExoPlayer7 != null) {
                        simpleExoPlayer7.seekTo(this.sourceTypeErrorInfo.getCurrPositionWhenError());
                    }
                }
            }
        }
        starrySky.log$starrysky_release("isPlayWhenReady = " + isPlayWhenReady);
        starrySky.log$starrysky_release("---------------------------------------");
        if (isPlayWhenReady) {
            SimpleExoPlayer simpleExoPlayer8 = this.player;
            if (simpleExoPlayer8 != null) {
                simpleExoPlayer8.setPlayWhenReady(true);
            }
            this.hasError = false;
            if (this.isAutoManagerFocus || (simpleExoPlayer = this.player) == null) {
                return;
            }
            this.focusManager.updateAudioFocus(getPlayWhenReady(), simpleExoPlayer.getPlaybackState());
        }
    }

    @Override // com.lzx.starrysky.playback.Playback
    public int playbackState() {
        SimpleExoPlayer simpleExoPlayer = this.player;
        if (simpleExoPlayer == null) {
            return 1;
        }
        Integer numValueOf = simpleExoPlayer != null ? Integer.valueOf(simpleExoPlayer.getPlaybackState()) : null;
        if (numValueOf != null && numValueOf.intValue() == 1) {
            return 1;
        }
        if (numValueOf != null && numValueOf.intValue() == 2) {
            return 2;
        }
        if (numValueOf == null || numValueOf.intValue() != 3) {
            return 1;
        }
        SimpleExoPlayer simpleExoPlayer2 = this.player;
        return (simpleExoPlayer2 == null || !simpleExoPlayer2.getPlayWhenReady()) ? 4 : 3;
    }

    @Override // com.lzx.starrysky.playback.Playback
    public void seekTo(long position) {
        SimpleExoPlayer simpleExoPlayer = this.player;
        if (simpleExoPlayer != null) {
            simpleExoPlayer.seekTo(position);
        }
        this.sourceTypeErrorInfo.setSeekToPosition(position);
        if (this.sourceTypeErrorInfo.getHappenSourceError()) {
            this.sourceTypeErrorInfo.setSeekToPositionWhenError(position);
        }
    }

    @Override // com.lzx.starrysky.playback.Playback
    public void setCallback(@Nullable Playback.Callback callback) {
        this.callback = callback;
    }

    @Override // com.lzx.starrysky.playback.Playback
    public void setCurrentMediaId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.currentMediaId = str;
    }

    @Override // com.lzx.starrysky.playback.Playback
    public void skipToNext() {
        Playback.Callback callback = this.callback;
        if (callback != null) {
            callback.skipToNext();
        }
    }

    @Override // com.lzx.starrysky.playback.Playback
    public void skipToPrevious() {
        Playback.Callback callback = this.callback;
        if (callback != null) {
            callback.skipToPrevious();
        }
    }

    @Override // com.lzx.starrysky.playback.Playback
    public void stop() {
        SimpleExoPlayer simpleExoPlayer = this.player;
        if (simpleExoPlayer != null) {
            simpleExoPlayer.stop(true);
        }
        SimpleExoPlayer simpleExoPlayer2 = this.player;
        if (simpleExoPlayer2 != null) {
            simpleExoPlayer2.release();
        }
        SimpleExoPlayer simpleExoPlayer3 = this.player;
        if (simpleExoPlayer3 != null) {
            simpleExoPlayer3.removeListener(getEventListener());
        }
        this.player = null;
        if (this.isAutoManagerFocus) {
            return;
        }
        this.focusManager.release();
    }
}
