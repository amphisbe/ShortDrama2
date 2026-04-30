package tv.danmaku.ijk.media.exo2;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.DeviceInfo;
import androidx.media3.common.Format;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Metadata;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Player;
import androidx.media3.common.Timeline;
import androidx.media3.common.TrackSelectionParameters;
import androidx.media3.common.Tracks;
import androidx.media3.common.VideoSize;
import androidx.media3.common.llliI;
import androidx.media3.common.text.CueGroup;
import androidx.media3.exoplayer.DecoderCounters;
import androidx.media3.exoplayer.DecoderReuseEvaluation;
import androidx.media3.exoplayer.DefaultLoadControl;
import androidx.media3.exoplayer.DefaultRenderersFactory;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.LoadControl;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.source.LoadEventInfo;
import androidx.media3.exoplayer.source.MediaLoadData;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.trackselection.DefaultTrackSelector;
import androidx.media3.exoplayer.trackselection.MappingTrackSelector;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p087i1ii.IL;
import tv.danmaku.ijk.media.exo2.demo.EventLogger;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class IjkExo2MediaPlayer extends ilililIi.IL1Iii implements Player.Listener, AnalyticsListener {

    /* JADX INFO: renamed from: Liil1L1l, reason: collision with root package name */
    public static int f32936Liil1L1l = 2702;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public ExoPlayer f19069I1L11L;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public EventLogger f19070ILLIi;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public PlaybackParameters f19071I;

    /* JADX INFO: renamed from: LI11, reason: collision with root package name */
    public Tracks f32940LI11;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public String f19072LIl;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public MappingTrackSelector f32942i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public Surface f32943iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public Context f19074iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public MediaSource f32944iIilII1;

    /* JADX INFO: renamed from: iIl1il丨, reason: contains not printable characters */
    public String f19075iIl1il;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public int f19076iILilI;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public int f19077iiIIi11;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public LoadControl f19078ili11;

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public IL f19079lIIiIlL;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public DefaultRenderersFactory f19080li11;

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public boolean f19081i11i;

    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public File f19082i11LL;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public Map f19073LlLiLL = new HashMap();

    /* JADX INFO: renamed from: L1iI1, reason: collision with root package name */
    public boolean f32939L1iI1 = true;

    /* JADX INFO: renamed from: lL, reason: collision with root package name */
    public boolean f32947lL = false;

    /* JADX INFO: renamed from: l1Lll, reason: collision with root package name */
    public boolean f32946l1Lll = false;

    /* JADX INFO: renamed from: I1IILIIL, reason: collision with root package name */
    public boolean f32938I1IILIIL = false;

    /* JADX INFO: renamed from: ill1LI1l, reason: collision with root package name */
    public boolean f32945ill1LI1l = false;

    /* JADX INFO: renamed from: LiL1, reason: collision with root package name */
    public int f32941LiL1 = 0;

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public int f32937I1 = 1;

    public class IL1Iii implements Runnable {
        public IL1Iii() {
        }

        @Override // java.lang.Runnable
        public void run() {
            IjkExo2MediaPlayer ijkExo2MediaPlayer = IjkExo2MediaPlayer.this;
            if (ijkExo2MediaPlayer.f32942i1 == null) {
                ijkExo2MediaPlayer.f32942i1 = new DefaultTrackSelector(IjkExo2MediaPlayer.this.f19074iI1iI);
            }
            IjkExo2MediaPlayer.this.f19070ILLIi = new EventLogger(IjkExo2MediaPlayer.this.f32942i1);
            IjkExo2MediaPlayer ijkExo2MediaPlayer2 = IjkExo2MediaPlayer.this;
            if (ijkExo2MediaPlayer2.f19080li11 == null) {
                ijkExo2MediaPlayer2.f19080li11 = new DefaultRenderersFactory(ijkExo2MediaPlayer2.f19074iI1iI);
                IjkExo2MediaPlayer.this.f19080li11.setExtensionRendererMode(2);
            }
            IjkExo2MediaPlayer ijkExo2MediaPlayer3 = IjkExo2MediaPlayer.this;
            if (ijkExo2MediaPlayer3.f19078ili11 == null) {
                ijkExo2MediaPlayer3.f19078ili11 = new DefaultLoadControl();
            }
            IjkExo2MediaPlayer ijkExo2MediaPlayer4 = IjkExo2MediaPlayer.this;
            ijkExo2MediaPlayer4.f19069I1L11L = new ExoPlayer.Builder(ijkExo2MediaPlayer4.f19074iI1iI, ijkExo2MediaPlayer4.f19080li11).setLooper(Looper.myLooper()).setTrackSelector(IjkExo2MediaPlayer.this.f32942i1).setLoadControl(IjkExo2MediaPlayer.this.f19078ili11).build();
            IjkExo2MediaPlayer ijkExo2MediaPlayer5 = IjkExo2MediaPlayer.this;
            ijkExo2MediaPlayer5.f19069I1L11L.addListener(ijkExo2MediaPlayer5);
            IjkExo2MediaPlayer ijkExo2MediaPlayer6 = IjkExo2MediaPlayer.this;
            ijkExo2MediaPlayer6.f19069I1L11L.addAnalyticsListener(ijkExo2MediaPlayer6);
            IjkExo2MediaPlayer ijkExo2MediaPlayer7 = IjkExo2MediaPlayer.this;
            ijkExo2MediaPlayer7.f19069I1L11L.addListener(ijkExo2MediaPlayer7.f19070ILLIi);
            IjkExo2MediaPlayer ijkExo2MediaPlayer8 = IjkExo2MediaPlayer.this;
            PlaybackParameters playbackParameters = ijkExo2MediaPlayer8.f19071I;
            if (playbackParameters != null) {
                ijkExo2MediaPlayer8.f19069I1L11L.setPlaybackParameters(playbackParameters);
            }
            IjkExo2MediaPlayer ijkExo2MediaPlayer9 = IjkExo2MediaPlayer.this;
            if (ijkExo2MediaPlayer9.f32946l1Lll) {
                ijkExo2MediaPlayer9.f19069I1L11L.setRepeatMode(2);
            }
            IjkExo2MediaPlayer ijkExo2MediaPlayer10 = IjkExo2MediaPlayer.this;
            Surface surface = ijkExo2MediaPlayer10.f32943iI;
            if (surface != null) {
                ijkExo2MediaPlayer10.f19069I1L11L.setVideoSurface(surface);
            }
            IjkExo2MediaPlayer ijkExo2MediaPlayer11 = IjkExo2MediaPlayer.this;
            ijkExo2MediaPlayer11.f19069I1L11L.setMediaSource(ijkExo2MediaPlayer11.f32944iIilII1);
            IjkExo2MediaPlayer.this.f19069I1L11L.prepare();
            IjkExo2MediaPlayer.this.f19069I1L11L.setPlayWhenReady(false);
        }
    }

    @Override // ilililIi.ILil
    public void IL1Iii(boolean z) {
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public int m15543Ll1() {
        return 1;
    }

    public void iIi1(int i) {
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public int m15546lIiI() {
        return 1;
    }

    @Override // androidx.media3.common.Player.Listener
    public /* synthetic */ void onAudioAttributesChanged(AudioAttributes audioAttributes) {
        llliI.IL1Iii(this, audioAttributes);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public /* synthetic */ void onAudioCodecError(AnalyticsListener.EventTime eventTime, Exception exc) {
        androidx.media3.exoplayer.analytics.IL1Iii.ILil(this, eventTime, exc);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public /* synthetic */ void onAudioDecoderInitialized(AnalyticsListener.EventTime eventTime, String str, long j) {
        androidx.media3.exoplayer.analytics.IL1Iii.I1I(this, eventTime, str, j);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public /* synthetic */ void onAudioDecoderReleased(AnalyticsListener.EventTime eventTime, String str) {
        androidx.media3.exoplayer.analytics.IL1Iii.Ilil(this, eventTime, str);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public void onAudioDisabled(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
        this.f32941LiL1 = 0;
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public /* synthetic */ void onAudioEnabled(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
        androidx.media3.exoplayer.analytics.IL1Iii.m3197iILLL1(this, eventTime, decoderCounters);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public /* synthetic */ void onAudioInputFormatChanged(AnalyticsListener.EventTime eventTime, Format format, DecoderReuseEvaluation decoderReuseEvaluation) {
        androidx.media3.exoplayer.analytics.IL1Iii.m3183IiL(this, eventTime, format, decoderReuseEvaluation);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public /* synthetic */ void onAudioPositionAdvancing(AnalyticsListener.EventTime eventTime, long j) {
        androidx.media3.exoplayer.analytics.IL1Iii.m3192L11I(this, eventTime, j);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* synthetic */ void onAudioSessionIdChanged(int i) {
        llliI.ILil(this, i);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public /* synthetic */ void onAudioSinkError(AnalyticsListener.EventTime eventTime, Exception exc) {
        androidx.media3.exoplayer.analytics.IL1Iii.ILL(this, eventTime, exc);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public /* synthetic */ void onAudioTrackInitialized(AnalyticsListener.EventTime eventTime, AudioSink.AudioTrackConfig audioTrackConfig) {
        androidx.media3.exoplayer.analytics.IL1Iii.m3190Ll1(this, eventTime, audioTrackConfig);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public /* synthetic */ void onAudioTrackReleased(AnalyticsListener.EventTime eventTime, AudioSink.AudioTrackConfig audioTrackConfig) {
        androidx.media3.exoplayer.analytics.IL1Iii.m3206lIiI(this, eventTime, audioTrackConfig);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public void onAudioUnderrun(AnalyticsListener.EventTime eventTime, int i, long j, long j2) {
    }

    @Override // androidx.media3.common.Player.Listener
    public /* synthetic */ void onAvailableCommandsChanged(Player.Commands commands) {
        llliI.I1I(this, commands);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public void onBandwidthEstimate(AnalyticsListener.EventTime eventTime, int i, long j, long j2) {
    }

    @Override // androidx.media3.common.Player.Listener
    public /* synthetic */ void onCues(CueGroup cueGroup) {
        llliI.m3051IL(this, cueGroup);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* synthetic */ void onDeviceInfoChanged(DeviceInfo deviceInfo) {
        llliI.m3064lLi1LL(this, deviceInfo);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* synthetic */ void onDeviceVolumeChanged(int i, boolean z) {
        llliI.m3058iILLL1(this, i, z);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public /* synthetic */ void onDownstreamFormatChanged(AnalyticsListener.EventTime eventTime, MediaLoadData mediaLoadData) {
        androidx.media3.exoplayer.analytics.IL1Iii.I11li1(this, eventTime, mediaLoadData);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public void onDrmKeysLoaded(AnalyticsListener.EventTime eventTime) {
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public void onDrmKeysRemoved(AnalyticsListener.EventTime eventTime) {
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public void onDrmKeysRestored(AnalyticsListener.EventTime eventTime) {
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public /* synthetic */ void onDrmSessionAcquired(AnalyticsListener.EventTime eventTime) {
        androidx.media3.exoplayer.analytics.IL1Iii.m3219l(this, eventTime);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public void onDrmSessionManagerError(AnalyticsListener.EventTime eventTime, Exception exc) {
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public /* synthetic */ void onDrmSessionReleased(AnalyticsListener.EventTime eventTime) {
        androidx.media3.exoplayer.analytics.IL1Iii.m3207lIII(this, eventTime);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public void onDroppedVideoFrames(AnalyticsListener.EventTime eventTime, int i, long j) {
    }

    @Override // androidx.media3.common.Player.Listener
    public /* synthetic */ void onEvents(Player player, Player.Events events) {
        llliI.m3052IiL(this, player, events);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public void onIsLoadingChanged(AnalyticsListener.EventTime eventTime, boolean z) {
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public /* synthetic */ void onIsPlayingChanged(AnalyticsListener.EventTime eventTime, boolean z) {
        androidx.media3.exoplayer.analytics.IL1Iii.m3220(this, eventTime, z);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public /* synthetic */ void onLoadCanceled(AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
        androidx.media3.exoplayer.analytics.IL1Iii.llI(this, eventTime, loadEventInfo, mediaLoadData);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public /* synthetic */ void onLoadCompleted(AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
        androidx.media3.exoplayer.analytics.IL1Iii.m3204l1IIi1(this, eventTime, loadEventInfo, mediaLoadData);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public /* synthetic */ void onLoadError(AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, IOException iOException, boolean z) {
        androidx.media3.exoplayer.analytics.IL1Iii.m3191L1l(this, eventTime, loadEventInfo, mediaLoadData, iOException, z);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public /* synthetic */ void onLoadStarted(AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
        androidx.media3.exoplayer.analytics.IL1Iii.m3216iILLl(this, eventTime, loadEventInfo, mediaLoadData);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public /* synthetic */ void onLoadingChanged(AnalyticsListener.EventTime eventTime, boolean z) {
        androidx.media3.exoplayer.analytics.IL1Iii.m3187LIll(this, eventTime, z);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* synthetic */ void onMaxSeekToPreviousPositionChanged(long j) {
        llliI.m3054Ll1(this, j);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* synthetic */ void onMediaItemTransition(MediaItem mediaItem, int i) {
        llliI.m3060lIiI(this, mediaItem, i);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* synthetic */ void onMediaMetadataChanged(MediaMetadata mediaMetadata) {
        llliI.m3049ILl(this, mediaMetadata);
    }

    public void onMetadata(Metadata metadata) {
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public void onPlayWhenReadyChanged(AnalyticsListener.EventTime eventTime, boolean z, int i) {
    }

    @Override // androidx.media3.common.Player.Listener
    public void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public /* synthetic */ void onPlaybackStateChanged(AnalyticsListener.EventTime eventTime, int i) {
        androidx.media3.exoplayer.analytics.IL1Iii.LLL(this, eventTime, i);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* synthetic */ void onPlaybackSuppressionReasonChanged(int i) {
        llliI.iIi1(this, i);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public /* synthetic */ void onPlayerError(AnalyticsListener.EventTime eventTime, PlaybackException playbackException) {
        androidx.media3.exoplayer.analytics.IL1Iii.m3176I1L11L(this, eventTime, playbackException);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* synthetic */ void onPlayerErrorChanged(PlaybackException playbackException) {
        llliI.I11li1(this, playbackException);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public /* synthetic */ void onPlayerReleased(AnalyticsListener.EventTime eventTime) {
        androidx.media3.exoplayer.analytics.IL1Iii.m3212li11(this, eventTime);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public /* synthetic */ void onPlayerStateChanged(AnalyticsListener.EventTime eventTime, boolean z, int i) {
        androidx.media3.exoplayer.analytics.IL1Iii.iIilII1(this, eventTime, z, i);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* synthetic */ void onPlaylistMetadataChanged(MediaMetadata mediaMetadata) {
        llliI.I11L(this, mediaMetadata);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* synthetic */ void onPositionDiscontinuity(int i) {
        llliI.llliI(this, i);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* synthetic */ void onRenderedFirstFrame() {
        llliI.m30711(this);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public /* synthetic */ void onRendererReadyChanged(AnalyticsListener.EventTime eventTime, int i, int i2, boolean z) {
        androidx.media3.exoplayer.analytics.IL1Iii.m3189LlLiLL(this, eventTime, i, i2, z);
    }

    @Override // androidx.media3.common.Player.Listener
    public void onRepeatModeChanged(int i) {
    }

    @Override // androidx.media3.common.Player.Listener
    public /* synthetic */ void onSeekBackIncrementChanged(long j) {
        llliI.m3061lIII(this, j);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* synthetic */ void onSeekForwardIncrementChanged(long j) {
        llliI.LL1IL(this, j);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public /* synthetic */ void onSeekStarted(AnalyticsListener.EventTime eventTime) {
        androidx.media3.exoplayer.analytics.IL1Iii.I1(this, eventTime);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public void onShuffleModeChanged(AnalyticsListener.EventTime eventTime, boolean z) {
    }

    @Override // androidx.media3.common.Player.Listener
    public void onShuffleModeEnabledChanged(boolean z) {
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public /* synthetic */ void onSkipSilenceEnabledChanged(AnalyticsListener.EventTime eventTime, boolean z) {
        androidx.media3.exoplayer.analytics.IL1Iii.L1iI1(this, eventTime, z);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* synthetic */ void onSurfaceSizeChanged(int i, int i2) {
        llliI.m3069(this, i, i2);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* synthetic */ void onTimelineChanged(Timeline timeline, int i) {
        llliI.llI(this, timeline, i);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* synthetic */ void onTrackSelectionParametersChanged(TrackSelectionParameters trackSelectionParameters) {
        llliI.m3059l1IIi1(this, trackSelectionParameters);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public /* synthetic */ void onTracksChanged(AnalyticsListener.EventTime eventTime, Tracks tracks) {
        androidx.media3.exoplayer.analytics.IL1Iii.ill1LI1l(this, eventTime, tracks);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public /* synthetic */ void onUpstreamDiscarded(AnalyticsListener.EventTime eventTime, MediaLoadData mediaLoadData) {
        androidx.media3.exoplayer.analytics.IL1Iii.m3205lIIiIlL(this, eventTime, mediaLoadData);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public /* synthetic */ void onVideoCodecError(AnalyticsListener.EventTime eventTime, Exception exc) {
        androidx.media3.exoplayer.analytics.IL1Iii.m3215i11LL(this, eventTime, exc);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public /* synthetic */ void onVideoDecoderInitialized(AnalyticsListener.EventTime eventTime, String str, long j) {
        androidx.media3.exoplayer.analytics.IL1Iii.m3195iIl1il(this, eventTime, str, j);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public /* synthetic */ void onVideoDecoderReleased(AnalyticsListener.EventTime eventTime, String str) {
        androidx.media3.exoplayer.analytics.IL1Iii.LiL1(this, eventTime, str);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public /* synthetic */ void onVideoDisabled(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
        androidx.media3.exoplayer.analytics.IL1Iii.Liil1L1l(this, eventTime, decoderCounters);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public /* synthetic */ void onVideoEnabled(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
        androidx.media3.exoplayer.analytics.IL1Iii.LL(this, eventTime, decoderCounters);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public /* synthetic */ void onVideoFrameProcessingOffset(AnalyticsListener.EventTime eventTime, long j, int i) {
        androidx.media3.exoplayer.analytics.IL1Iii.m3202i1I1I1l(this, eventTime, j, i);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public /* synthetic */ void onVideoInputFormatChanged(AnalyticsListener.EventTime eventTime, Format format, DecoderReuseEvaluation decoderReuseEvaluation) {
        androidx.media3.exoplayer.analytics.IL1Iii.m3196iI1LI(this, eventTime, format, decoderReuseEvaluation);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* synthetic */ void onVideoSizeChanged(VideoSize videoSize) {
        llliI.m3065iILLl(this, videoSize);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* synthetic */ void onVolumeChanged(float f) {
        llliI.m3050IIi(this, f);
    }

    public void I11L(Context context, Uri uri, Map map) {
        if (map != null) {
            this.f19073LlLiLL.clear();
            this.f19073LlLiLL.putAll(map);
        }
        m15551lL(context, uri);
    }

    public void I11li1(File file) {
        this.f19082i11LL = file;
    }

    public long ILL() {
        ExoPlayer exoPlayer = this.f19069I1L11L;
        if (exoPlayer == null) {
            return 0L;
        }
        return exoPlayer.getDuration();
    }

    @Override // ilililIi.ILil
    public void ILil() {
        if (this.f19069I1L11L != null) {
            throw new IllegalStateException("can't prepare a prepared player");
        }
        LlLI1();
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public boolean m15541ILl() {
        ExoPlayer exoPlayer = this.f19069I1L11L;
        if (exoPlayer == null) {
            return false;
        }
        int playbackState = exoPlayer.getPlaybackState();
        if (playbackState == 2 || playbackState == 3) {
            return this.f19069I1L11L.getPlayWhenReady();
        }
        return false;
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public void m15542L111() {
        ExoPlayer exoPlayer = this.f19069I1L11L;
        if (exoPlayer == null) {
            return;
        }
        exoPlayer.setPlayWhenReady(true);
    }

    public void LL1IL(float f, float f2) {
        ExoPlayer exoPlayer = this.f19069I1L11L;
        if (exoPlayer != null) {
            exoPlayer.setVolume((f + f2) / 2.0f);
        }
    }

    public void Lil() {
        ExoPlayer exoPlayer = this.f19069I1L11L;
        if (exoPlayer == null) {
            return;
        }
        exoPlayer.setPlayWhenReady(false);
    }

    public void LlLI1() {
        new Handler(Looper.myLooper()).post(new IL1Iii());
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public int m15544L11I() {
        ExoPlayer exoPlayer = this.f19069I1L11L;
        if (exoPlayer == null) {
            return 0;
        }
        return exoPlayer.getBufferedPercentage();
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public void m15545LlLLL(float f, float f2) {
        PlaybackParameters playbackParameters = new PlaybackParameters(f, f2);
        this.f19071I = playbackParameters;
        ExoPlayer exoPlayer = this.f19069I1L11L;
        if (exoPlayer != null) {
            exoPlayer.setPlaybackParameters(playbackParameters);
        }
    }

    @Override // ilililIi.ILil
    public int getVideoHeight() {
        return this.f19076iILilI;
    }

    @Override // ilililIi.ILil
    public int getVideoWidth() {
        return this.f19077iiIIi11;
    }

    public void iIlLiL(boolean z) {
        this.f32945ill1LI1l = z;
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public void m15547lIII(Surface surface) {
        this.f32943iI = surface;
        if (this.f19069I1L11L != null) {
            if (surface != null && !surface.isValid()) {
                this.f32943iI = null;
            }
            this.f19069I1L11L.setVideoSurface(surface);
        }
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public void m15548lIlii(long j) {
        ExoPlayer exoPlayer = this.f19069I1L11L;
        if (exoPlayer == null) {
            return;
        }
        exoPlayer.seekTo(j);
    }

    public void llliI(boolean z) {
        this.f32946l1Lll = z;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public void m15549llL1ii() {
        ExoPlayer exoPlayer = this.f19069I1L11L;
        if (exoPlayer != null) {
            exoPlayer.release();
            this.f19069I1L11L = null;
        }
        IL il2 = this.f19079lIIiIlL;
        if (il2 != null) {
            il2.m9993il();
        }
        this.f32943iI = null;
        this.f19072LIl = null;
        this.f32940LI11 = null;
        this.f19077iiIIi11 = 0;
        this.f19076iILilI = 0;
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public /* synthetic */ void onAudioAttributesChanged(AnalyticsListener.EventTime eventTime, AudioAttributes audioAttributes) {
        androidx.media3.exoplayer.analytics.IL1Iii.IL1Iii(this, eventTime, audioAttributes);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public /* synthetic */ void onAudioDecoderInitialized(AnalyticsListener.EventTime eventTime, String str, long j, long j2) {
        androidx.media3.exoplayer.analytics.IL1Iii.m3182IL(this, eventTime, str, j, j2);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public /* synthetic */ void onAudioSessionIdChanged(AnalyticsListener.EventTime eventTime, int i) {
        androidx.media3.exoplayer.analytics.IL1Iii.m3217il(this, eventTime, i);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public /* synthetic */ void onAvailableCommandsChanged(AnalyticsListener.EventTime eventTime, Player.Commands commands) {
        androidx.media3.exoplayer.analytics.IL1Iii.Lil(this, eventTime, commands);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public /* synthetic */ void onCues(AnalyticsListener.EventTime eventTime, CueGroup cueGroup) {
        androidx.media3.exoplayer.analytics.IL1Iii.m3209llL1ii(this, eventTime, cueGroup);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public /* synthetic */ void onDeviceInfoChanged(AnalyticsListener.EventTime eventTime, DeviceInfo deviceInfo) {
        androidx.media3.exoplayer.analytics.IL1Iii.iIi1(this, eventTime, deviceInfo);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public /* synthetic */ void onDeviceVolumeChanged(AnalyticsListener.EventTime eventTime, int i, boolean z) {
        androidx.media3.exoplayer.analytics.IL1Iii.iIlLiL(this, eventTime, i, z);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public /* synthetic */ void onDrmSessionAcquired(AnalyticsListener.EventTime eventTime, int i) {
        androidx.media3.exoplayer.analytics.IL1Iii.m32221(this, eventTime, i);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public /* synthetic */ void onEvents(Player player, AnalyticsListener.Events events) {
        androidx.media3.exoplayer.analytics.IL1Iii.m3185L111(this, player, events);
    }

    @Override // androidx.media3.common.Player.Listener
    public void onIsLoadingChanged(boolean z) {
    }

    @Override // androidx.media3.common.Player.Listener
    public /* synthetic */ void onIsPlayingChanged(boolean z) {
        llliI.m3066il(this, z);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public /* synthetic */ void onLoadStarted(AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, int i) {
        androidx.media3.exoplayer.analytics.IL1Iii.m3181IIi(this, eventTime, loadEventInfo, mediaLoadData, i);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* synthetic */ void onLoadingChanged(boolean z) {
        llliI.ILL(this, z);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public /* synthetic */ void onMaxSeekToPreviousPositionChanged(AnalyticsListener.EventTime eventTime, long j) {
        androidx.media3.exoplayer.analytics.IL1Iii.m3201ill(this, eventTime, j);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public /* synthetic */ void onMediaItemTransition(AnalyticsListener.EventTime eventTime, MediaItem mediaItem, int i) {
        androidx.media3.exoplayer.analytics.IL1Iii.m3223(this, eventTime, mediaItem, i);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public /* synthetic */ void onMediaMetadataChanged(AnalyticsListener.EventTime eventTime, MediaMetadata mediaMetadata) {
        androidx.media3.exoplayer.analytics.IL1Iii.m3184L11(this, eventTime, mediaMetadata);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public void onMetadata(AnalyticsListener.EventTime eventTime, Metadata metadata) {
    }

    @Override // androidx.media3.common.Player.Listener
    public void onPlayWhenReadyChanged(boolean z, int i) {
        if (this.f19081i11i != z || this.f32937I1 != i) {
            ExoPlayer exoPlayer = this.f19069I1L11L;
            int bufferedPercentage = exoPlayer != null ? exoPlayer.getBufferedPercentage() : 0;
            if (this.f32947lL && (i == 3 || i == 4)) {
                Ilil(TypedValues.TransitionType.TYPE_TO, bufferedPercentage);
                this.f32947lL = false;
            }
            if (this.f32939L1iI1 && i == 3) {
                m10701lLi1LL();
                this.f32939L1iI1 = false;
            }
            if (i == 2) {
                Ilil(TypedValues.TransitionType.TYPE_FROM, bufferedPercentage);
                this.f32947lL = true;
            } else if (i == 4) {
                I1I();
            }
        }
        this.f19081i11i = z;
        this.f32937I1 = i;
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public void onPlaybackParametersChanged(AnalyticsListener.EventTime eventTime, PlaybackParameters playbackParameters) {
    }

    @Override // androidx.media3.common.Player.Listener
    public void onPlaybackStateChanged(int i) {
        onPlayWhenReadyChanged(this.f19081i11i, i);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public /* synthetic */ void onPlaybackSuppressionReasonChanged(AnalyticsListener.EventTime eventTime, int i) {
        androidx.media3.exoplayer.analytics.IL1Iii.m3194iI1iI(this, eventTime, i);
    }

    @Override // androidx.media3.common.Player.Listener
    public void onPlayerError(PlaybackException playbackException) {
        m10698IL(playbackException.errorCode, 1);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public /* synthetic */ void onPlayerErrorChanged(AnalyticsListener.EventTime eventTime, PlaybackException playbackException) {
        androidx.media3.exoplayer.analytics.IL1Iii.m3178ILLIi(this, eventTime, playbackException);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* synthetic */ void onPlayerStateChanged(boolean z, int i) {
        llliI.m3067lL(this, z, i);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public /* synthetic */ void onPlaylistMetadataChanged(AnalyticsListener.EventTime eventTime, MediaMetadata mediaMetadata) {
        androidx.media3.exoplayer.analytics.IL1Iii.i1(this, eventTime, mediaMetadata);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public /* synthetic */ void onPositionDiscontinuity(AnalyticsListener.EventTime eventTime, int i) {
        androidx.media3.exoplayer.analytics.IL1Iii.m3200ili11(this, eventTime, i);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public void onRenderedFirstFrame(AnalyticsListener.EventTime eventTime, Object obj, long j) {
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public void onRepeatModeChanged(AnalyticsListener.EventTime eventTime, int i) {
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public /* synthetic */ void onSeekBackIncrementChanged(AnalyticsListener.EventTime eventTime, long j) {
        androidx.media3.exoplayer.analytics.IL1Iii.m3199iiIIi11(this, eventTime, j);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public /* synthetic */ void onSeekForwardIncrementChanged(AnalyticsListener.EventTime eventTime, long j) {
        androidx.media3.exoplayer.analytics.IL1Iii.m3198iILilI(this, eventTime, j);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* synthetic */ void onSkipSilenceEnabledChanged(boolean z) {
        llliI.m3070LLlI1(this, z);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public /* synthetic */ void onSurfaceSizeChanged(AnalyticsListener.EventTime eventTime, int i, int i2) {
        androidx.media3.exoplayer.analytics.IL1Iii.lL(this, eventTime, i, i2);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public void onTimelineChanged(AnalyticsListener.EventTime eventTime, int i) {
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public /* synthetic */ void onTrackSelectionParametersChanged(AnalyticsListener.EventTime eventTime, TrackSelectionParameters trackSelectionParameters) {
        androidx.media3.exoplayer.analytics.IL1Iii.I1IILIIL(this, eventTime, trackSelectionParameters);
    }

    @Override // androidx.media3.common.Player.Listener
    public void onTracksChanged(Tracks tracks) {
        this.f32940LI11 = tracks;
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public /* synthetic */ void onVideoDecoderInitialized(AnalyticsListener.EventTime eventTime, String str, long j, long j2) {
        androidx.media3.exoplayer.analytics.IL1Iii.LI11(this, eventTime, str, j, j2);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public /* synthetic */ void onVideoSizeChanged(AnalyticsListener.EventTime eventTime, int i, int i2, int i3, float f) {
        androidx.media3.exoplayer.analytics.IL1Iii.m32131(this, eventTime, i, i2, i3, f);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public /* synthetic */ void onVolumeChanged(AnalyticsListener.EventTime eventTime, float f) {
        androidx.media3.exoplayer.analytics.IL1Iii.ILI1Ll(this, eventTime, f);
    }

    public void release() {
        if (this.f19069I1L11L != null) {
            m15549llL1ii();
            this.f19070ILLIi = null;
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public long m15550il() {
        ExoPlayer exoPlayer = this.f19069I1L11L;
        if (exoPlayer == null) {
            return 0L;
        }
        return exoPlayer.getCurrentPosition();
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public void m15552l(String str) {
        this.f19075iIl1il = str;
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public void m15553LLlI1() {
        ExoPlayer exoPlayer = this.f19069I1L11L;
        if (exoPlayer == null) {
            return;
        }
        exoPlayer.release();
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public void m155541(boolean z) {
        this.f32938I1IILIIL = z;
    }

    public IjkExo2MediaPlayer(Context context) {
        this.f19074iI1iI = context.getApplicationContext();
        this.f19079lIIiIlL = IL.m9989L11I(context, this.f19073LlLiLL);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public /* synthetic */ void onCues(AnalyticsListener.EventTime eventTime, List list) {
        androidx.media3.exoplayer.analytics.IL1Iii.m3208lIlii(this, eventTime, list);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public /* synthetic */ void onPositionDiscontinuity(AnalyticsListener.EventTime eventTime, Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i) {
        androidx.media3.exoplayer.analytics.IL1Iii.m3186LIl(this, eventTime, positionInfo, positionInfo2, i);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public void onVideoSizeChanged(AnalyticsListener.EventTime eventTime, VideoSize videoSize) {
        int i = videoSize.width;
        float f = videoSize.pixelWidthHeightRatio;
        this.f19077iiIIi11 = (int) (i * f);
        int i2 = videoSize.height;
        this.f19076iILilI = i2;
        m10699IiL((int) (i * f), i2, 1, 1);
        int i3 = videoSize.unappliedRotationDegrees;
        if (i3 > 0) {
            Ilil(10001, i3);
        }
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public void m15551lL(Context context, Uri uri) {
        String string = uri.toString();
        this.f19072LIl = string;
        this.f32944iIilII1 = this.f19079lIIiIlL.m9992lLi1LL(string, this.f32938I1IILIIL, this.f32945ill1LI1l, this.f32946l1Lll, this.f19082i11LL, this.f19075iIl1il);
    }

    public void onCues(List list) {
    }

    @Override // androidx.media3.common.Player.Listener
    public void onPositionDiscontinuity(Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i) {
        Ilil(f32936Liil1L1l, i);
        if (i == 1) {
            m10700iILLL1();
        }
    }
}
