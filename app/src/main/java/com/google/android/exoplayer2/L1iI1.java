package com.google.android.exoplayer2;

import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.ExoPlayerImplInternal;
import com.google.android.exoplayer2.MediaSourceList;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.PlayerMessage;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.analytics.AnalyticsCollector;
import com.google.android.exoplayer2.audio.AudioAttributes;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.MediaSourceFactory;
import com.google.android.exoplayer2.source.ShuffleOrder;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.trackselection.TrackSelectionArray;
import com.google.android.exoplayer2.trackselection.TrackSelectionParameters;
import com.google.android.exoplayer2.trackselection.TrackSelector;
import com.google.android.exoplayer2.trackselection.TrackSelectorResult;
import com.google.android.exoplayer2.upstream.BandwidthMeter;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Clock;
import com.google.android.exoplayer2.util.FlagSet;
import com.google.android.exoplayer2.util.HandlerWrapper;
import com.google.android.exoplayer2.util.ListenerSet;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.video.VideoSize;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public final class L1iI1 extends BasePlayer {

    /* JADX INFO: renamed from: I11L, reason: collision with root package name */
    public int f25328I11L;

    /* JADX INFO: renamed from: I11li1, reason: collision with root package name */
    public boolean f25329I11li1;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final Renderer[] f25330I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final TrackSelectorResult f25331IL1Iii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public final List f25332ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Player.Commands f25333ILil;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final AnalyticsCollector f5055ILl;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final HandlerWrapper f25334Ilil;

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public long f5056IIi;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final TrackSelector f5057IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final ListenerSet f5058IiL;

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public Player.Commands f5059L111;

    /* JADX INFO: renamed from: LL1IL, reason: collision with root package name */
    public boolean f25335LL1IL;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public final Looper f25336Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public final BandwidthMeter f25337LlLI1;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final boolean f5060Ll1;

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public int f5061L1l;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final CopyOnWriteArraySet f5062L11I;

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public SeekParameters f5063LlLLL;

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public final Clock f25338iIi1;

    /* JADX INFO: renamed from: iIlLiL, reason: collision with root package name */
    public int f25339iIlLiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final ExoPlayerImplInternal f5064iILLL1;

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public LII f5065l1IIi1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final MediaSourceFactory f5066lIiI;

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public ShuffleOrder f5067lIII;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final long f5068lIlii;

    /* JADX INFO: renamed from: llI, reason: collision with root package name */
    public MediaMetadata f25340llI;

    /* JADX INFO: renamed from: llliI, reason: collision with root package name */
    public boolean f25341llliI;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final long f5069llL1ii;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final ExoPlayerImplInternal.PlaybackInfoUpdateListener f5070lLi1LL;

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public int f5071iILLl;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final Timeline.Period f5072il;

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public int f5073lL;

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public int f5074l;

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public MediaMetadata f5075;

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public MediaMetadata f5076LLlI1;

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public boolean f50771;

    public static final class IL1Iii implements iILiiLl {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Object f25342IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public Timeline f25343ILil;

        @Override // com.google.android.exoplayer2.iILiiLl
        public Timeline getTimeline() {
            return this.f25343ILil;
        }

        @Override // com.google.android.exoplayer2.iILiiLl
        public Object getUid() {
            return this.f25342IL1Iii;
        }

        public IL1Iii(Object obj, Timeline timeline) {
            this.f25342IL1Iii = obj;
            this.f25343ILil = timeline;
        }
    }

    public L1iI1(Renderer[] rendererArr, TrackSelector trackSelector, MediaSourceFactory mediaSourceFactory, LoadControl loadControl, BandwidthMeter bandwidthMeter, AnalyticsCollector analyticsCollector, boolean z, SeekParameters seekParameters, long j, long j2, LivePlaybackSpeedControl livePlaybackSpeedControl, long j3, boolean z2, Clock clock, Looper looper, Player player, Player.Commands commands) {
        String hexString = Integer.toHexString(System.identityHashCode(this));
        String str = Util.DEVICE_DEBUG_INFO;
        StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + 30 + String.valueOf(str).length());
        sb.append("Init ");
        sb.append(hexString);
        sb.append(" [");
        sb.append(ExoPlayerLibraryInfo.VERSION_SLASHY);
        sb.append("] [");
        sb.append(str);
        sb.append("]");
        Log.i("ExoPlayerImpl", sb.toString());
        Assertions.checkState(rendererArr.length > 0);
        this.f25330I1I = (Renderer[]) Assertions.checkNotNull(rendererArr);
        this.f5057IL = (TrackSelector) Assertions.checkNotNull(trackSelector);
        this.f5066lIiI = mediaSourceFactory;
        this.f25337LlLI1 = bandwidthMeter;
        this.f5055ILl = analyticsCollector;
        this.f5060Ll1 = z;
        this.f5063LlLLL = seekParameters;
        this.f5069llL1ii = j;
        this.f5068lIlii = j2;
        this.f25335LL1IL = z2;
        this.f25336Lil = looper;
        this.f25338iIi1 = clock;
        this.f25339iIlLiL = 0;
        final Player player2 = player != null ? player : this;
        this.f5058IiL = new ListenerSet(looper, clock, new ListenerSet.IterationFinishedEvent() { // from class: com.google.android.exoplayer2.iI1i丨I
            @Override // com.google.android.exoplayer2.util.ListenerSet.IterationFinishedEvent
            public final void invoke(Object obj, FlagSet flagSet) {
                ((Player.EventListener) obj).onEvents(player2, new Player.Events(flagSet));
            }
        });
        this.f5062L11I = new CopyOnWriteArraySet();
        this.f25332ILL = new ArrayList();
        this.f5067lIII = new ShuffleOrder.DefaultShuffleOrder(0);
        TrackSelectorResult trackSelectorResult = new TrackSelectorResult(new RendererConfiguration[rendererArr.length], new ExoTrackSelection[rendererArr.length], TracksInfo.EMPTY, null);
        this.f25331IL1Iii = trackSelectorResult;
        this.f5072il = new Timeline.Period();
        Player.Commands commandsBuild = new Player.Commands.Builder().addAll(1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 20, 30).addIf(29, trackSelector.isSetParametersSupported()).addAll(commands).build();
        this.f25333ILil = commandsBuild;
        this.f5059L111 = new Player.Commands.Builder().addAll(commandsBuild).add(4).add(10).build();
        MediaMetadata mediaMetadata = MediaMetadata.EMPTY;
        this.f5076LLlI1 = mediaMetadata;
        this.f5075 = mediaMetadata;
        this.f25340llI = mediaMetadata;
        this.f5061L1l = -1;
        this.f25334Ilil = clock.createHandler(looper, null);
        ExoPlayerImplInternal.PlaybackInfoUpdateListener playbackInfoUpdateListener = new ExoPlayerImplInternal.PlaybackInfoUpdateListener() { // from class: com.google.android.exoplayer2.I1L丨11L
            @Override // com.google.android.exoplayer2.ExoPlayerImplInternal.PlaybackInfoUpdateListener
            public final void onPlaybackInfoUpdate(ExoPlayerImplInternal.PlaybackInfoUpdate playbackInfoUpdate) {
                L1iI1 l1iI1 = this.f25322IL1Iii;
                l1iI1.f25334Ilil.post(new Runnable() { // from class: com.google.android.exoplayer2.iIilII1
                    @Override // java.lang.Runnable
                    public final void run() {
                        l1iI1.m4649L11(playbackInfoUpdate);
                    }
                });
            }
        };
        this.f5070lLi1LL = playbackInfoUpdateListener;
        this.f5065l1IIi1 = LII.ILL(trackSelectorResult);
        if (analyticsCollector != null) {
            analyticsCollector.setPlayer(player2, looper);
            addListener(analyticsCollector);
            bandwidthMeter.addEventListener(new Handler(looper), analyticsCollector);
        }
        this.f5064iILLL1 = new ExoPlayerImplInternal(rendererArr, trackSelector, trackSelectorResult, loadControl, bandwidthMeter, this.f25339iIlLiL, this.f25329I11li1, analyticsCollector, seekParameters, livePlaybackSpeedControl, j3, z2, looper, clock, playbackInfoUpdateListener);
    }

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final LII m4645I1L11L(int i, int i2) {
        Assertions.checkArgument(i >= 0 && i2 >= i && i2 <= this.f25332ILL.size());
        int currentMediaItemIndex = getCurrentMediaItemIndex();
        Timeline currentTimeline = getCurrentTimeline();
        int size = this.f25332ILL.size();
        this.f5073lL++;
        m4647ILLIi(i, i2);
        Timeline timelineLL1IL = LL1IL();
        LII liiM4646IIiI = m4646IIiI(this.f5065l1IIi1, timelineLL1IL, m4662iILLl(currentTimeline, timelineLL1IL));
        int i3 = liiM4646IIiI.f25349Ilil;
        if (i3 != 1 && i3 != 4 && i < i2 && i2 == size && currentMediaItemIndex >= liiM4646IIiI.f25346IL1Iii.getWindowCount()) {
            liiM4646IIiI = liiM4646IIiI.m4668IiL(4);
        }
        this.f5064iILLL1.m4615i11i(i, i2, this.f5067lIII);
        return liiM4646IIiI;
    }

    public void addMediaSource(MediaSource mediaSource) {
        addMediaSources(Collections.singletonList(mediaSource));
    }

    public void addMediaSources(List list) {
        addMediaSources(this.f25332ILL.size(), list);
    }

    @Override // com.google.android.exoplayer2.Player
    public void clearVideoSurface() {
    }

    @Override // com.google.android.exoplayer2.Player
    public void clearVideoSurfaceHolder(SurfaceHolder surfaceHolder) {
    }

    @Override // com.google.android.exoplayer2.Player
    public void clearVideoSurfaceView(SurfaceView surfaceView) {
    }

    @Override // com.google.android.exoplayer2.Player
    public void clearVideoTextureView(TextureView textureView) {
    }

    @Override // com.google.android.exoplayer2.Player
    public void decreaseDeviceVolume() {
    }

    @Override // com.google.android.exoplayer2.Player
    public int getDeviceVolume() {
        return 0;
    }

    @Override // com.google.android.exoplayer2.Player
    public long getMaxSeekToPreviousPosition() {
        return 3000L;
    }

    @Override // com.google.android.exoplayer2.Player
    public float getVolume() {
        return 1.0f;
    }

    public void i1(boolean z, ExoPlaybackException exoPlaybackException) {
        LII liiILil;
        if (z) {
            liiILil = m4645I1L11L(0, this.f25332ILL.size()).m4671lLi1LL(null);
        } else {
            LII lii = this.f5065l1IIi1;
            liiILil = lii.ILil(lii.f25348ILil);
            liiILil.f5086llL1ii = liiILil.f25352iIi1;
            liiILil.f5085lIlii = 0L;
        }
        LII liiM4668IiL = liiILil.m4668IiL(1);
        if (exoPlaybackException != null) {
            liiM4668IiL = liiM4668IiL.m4671lLi1LL(exoPlaybackException);
        }
        LII lii2 = liiM4668IiL;
        this.f5073lL++;
        this.f5064iILLL1.Ll1();
        m4651LIl(lii2, 0, 1, false, lii2.f25346IL1Iii.isEmpty() && !this.f5065l1IIi1.f25346IL1Iii.isEmpty(), 4, m4658l1IIi1(lii2), -1);
    }

    @Override // com.google.android.exoplayer2.Player
    public void increaseDeviceVolume() {
    }

    @Override // com.google.android.exoplayer2.Player
    public boolean isDeviceMuted() {
        return false;
    }

    @Override // com.google.android.exoplayer2.Player
    public void moveMediaItems(int i, int i2, int i3) {
        Assertions.checkArgument(i >= 0 && i <= i2 && i2 <= this.f25332ILL.size() && i3 >= 0);
        Timeline currentTimeline = getCurrentTimeline();
        this.f5073lL++;
        int iMin = Math.min(i3, this.f25332ILL.size() - (i2 - i));
        Util.moveItems(this.f25332ILL, i, i2, iMin);
        Timeline timelineLL1IL = LL1IL();
        LII liiM4646IIiI = m4646IIiI(this.f5065l1IIi1, timelineLL1IL, m4662iILLl(currentTimeline, timelineLL1IL));
        this.f5064iILLL1.iIilII1(i, i2, iMin, this.f5067lIII);
        m4651LIl(liiM4646IIiI, 0, 1, false, false, 5, -9223372036854775807L, -1);
    }

    @Override // com.google.android.exoplayer2.Player
    public void setDeviceMuted(boolean z) {
    }

    @Override // com.google.android.exoplayer2.Player
    public void setDeviceVolume(int i) {
    }

    @Override // com.google.android.exoplayer2.Player
    public void setMediaItems(List list, boolean z) {
        setMediaSources(m4650L111(list), z);
    }

    public void setMediaSource(MediaSource mediaSource) {
        setMediaSources(Collections.singletonList(mediaSource));
    }

    public void setMediaSources(List list) {
        setMediaSources(list, true);
    }

    @Override // com.google.android.exoplayer2.Player
    public void setPlayWhenReady(boolean z) {
        iIilII1(z, 0, 1);
    }

    @Override // com.google.android.exoplayer2.Player
    public void setVideoSurface(Surface surface) {
    }

    @Override // com.google.android.exoplayer2.Player
    public void setVideoSurfaceHolder(SurfaceHolder surfaceHolder) {
    }

    @Override // com.google.android.exoplayer2.Player
    public void setVideoSurfaceView(SurfaceView surfaceView) {
    }

    @Override // com.google.android.exoplayer2.Player
    public void setVideoTextureView(TextureView textureView) {
    }

    @Override // com.google.android.exoplayer2.Player
    public void setVolume(float f) {
    }

    @Override // com.google.android.exoplayer2.Player
    public void stop() {
        stop(false);
    }

    static {
        ExoPlayerLibraryInfo.registerModule("goog.exo.exoplayer");
    }

    public static /* synthetic */ void Ilil(LII lii, Player.EventListener eventListener) {
        eventListener.onLoadingChanged(lii.f5083iILLL1);
        eventListener.onIsLoadingChanged(lii.f5083iILLL1);
    }

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public static boolean m4633LlIl(LII lii) {
        return lii.f25349Ilil == 3 && lii.f5081Ll1 && lii.f5084lIiI == 0;
    }

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public static long m4644(LII lii) {
        Timeline.Window window = new Timeline.Window();
        Timeline.Period period = new Timeline.Period();
        lii.f25346IL1Iii.getPeriodByUid(lii.f25348ILil.periodUid, period);
        return lii.f25345I1I == -9223372036854775807L ? lii.f25346IL1Iii.getWindow(period.windowIndex, window).getDefaultPositionUs() : period.getPositionInWindowUs() + lii.f25345I1I;
    }

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final LII m4646IIiI(LII lii, Timeline timeline, Pair pair) {
        Assertions.checkArgument(timeline.isEmpty() || pair != null);
        Timeline timeline2 = lii.f25346IL1Iii;
        LII liiM4672il = lii.m4672il(timeline);
        if (timeline.isEmpty()) {
            MediaSource.MediaPeriodId mediaPeriodIdM4666Ll1 = LII.m4666Ll1();
            long jMsToUs = Util.msToUs(this.f5056IIi);
            LII liiILil = liiM4672il.I1I(mediaPeriodIdM4666Ll1, jMsToUs, jMsToUs, jMsToUs, 0L, TrackGroupArray.EMPTY, this.f25331IL1Iii, ImmutableList.of()).ILil(mediaPeriodIdM4666Ll1);
            liiILil.f5086llL1ii = liiILil.f25352iIi1;
            return liiILil;
        }
        Object obj = liiM4672il.f25348ILil.periodUid;
        boolean zEquals = obj.equals(((Pair) Util.castNonNull(pair)).first);
        MediaSource.MediaPeriodId mediaPeriodId = !zEquals ? new MediaSource.MediaPeriodId(pair.first) : liiM4672il.f25348ILil;
        long jLongValue = ((Long) pair.second).longValue();
        long jMsToUs2 = Util.msToUs(getContentPosition());
        if (!timeline2.isEmpty()) {
            jMsToUs2 -= timeline2.getPeriodByUid(obj, this.f5072il).getPositionInWindowUs();
        }
        if (!zEquals || jLongValue < jMsToUs2) {
            MediaSource.MediaPeriodId mediaPeriodId2 = mediaPeriodId;
            Assertions.checkState(!mediaPeriodId2.isAd());
            LII liiILil2 = liiM4672il.I1I(mediaPeriodId2, jLongValue, jLongValue, jLongValue, 0L, !zEquals ? TrackGroupArray.EMPTY : liiM4672il.f5080IiL, !zEquals ? this.f25331IL1Iii : liiM4672il.f5082L11I, !zEquals ? ImmutableList.of() : liiM4672il.f5088il).ILil(mediaPeriodId2);
            liiILil2.f5086llL1ii = jLongValue;
            return liiILil2;
        }
        if (jLongValue != jMsToUs2) {
            MediaSource.MediaPeriodId mediaPeriodId3 = mediaPeriodId;
            Assertions.checkState(!mediaPeriodId3.isAd());
            long jMax = Math.max(0L, liiM4672il.f5085lIlii - (jLongValue - jMsToUs2));
            long j = liiM4672il.f5086llL1ii;
            if (liiM4672il.f25347ILL.equals(liiM4672il.f25348ILil)) {
                j = jLongValue + jMax;
            }
            LII liiI1I = liiM4672il.I1I(mediaPeriodId3, jLongValue, jLongValue, jLongValue, jMax, liiM4672il.f5080IiL, liiM4672il.f5082L11I, liiM4672il.f5088il);
            liiI1I.f5086llL1ii = j;
            return liiI1I;
        }
        int indexOfPeriod = timeline.getIndexOfPeriod(liiM4672il.f25347ILL.periodUid);
        if (indexOfPeriod != -1 && timeline.getPeriod(indexOfPeriod, this.f5072il).windowIndex == timeline.getPeriodByUid(mediaPeriodId.periodUid, this.f5072il).windowIndex) {
            return liiM4672il;
        }
        timeline.getPeriodByUid(mediaPeriodId.periodUid, this.f5072il);
        long adDurationUs = mediaPeriodId.isAd() ? this.f5072il.getAdDurationUs(mediaPeriodId.adGroupIndex, mediaPeriodId.adIndexInAdGroup) : this.f5072il.durationUs;
        MediaSource.MediaPeriodId mediaPeriodId4 = mediaPeriodId;
        LII liiILil3 = liiM4672il.I1I(mediaPeriodId4, liiM4672il.f25352iIi1, liiM4672il.f25352iIi1, liiM4672il.f5079IL, adDurationUs - liiM4672il.f25352iIi1, liiM4672il.f5080IiL, liiM4672il.f5082L11I, liiM4672il.f5088il).ILil(mediaPeriodId4);
        liiILil3.f5086llL1ii = adDurationUs;
        return liiILil3;
    }

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final void m4647ILLIi(int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            this.f25332ILL.remove(i3);
        }
        this.f5067lIII = this.f5067lIII.cloneAndRemove(i, i2);
    }

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final void m4649L11(ExoPlayerImplInternal.PlaybackInfoUpdate playbackInfoUpdate) {
        long jLLL;
        int i = this.f5073lL - playbackInfoUpdate.operationAcks;
        this.f5073lL = i;
        boolean z = true;
        if (playbackInfoUpdate.positionDiscontinuity) {
            this.f25328I11L = playbackInfoUpdate.discontinuityReason;
            this.f25341llliI = true;
        }
        if (playbackInfoUpdate.hasPlayWhenReadyChangeReason) {
            this.f5074l = playbackInfoUpdate.playWhenReadyChangeReason;
        }
        if (i == 0) {
            Timeline timeline = playbackInfoUpdate.playbackInfo.f25346IL1Iii;
            if (!this.f5065l1IIi1.f25346IL1Iii.isEmpty() && timeline.isEmpty()) {
                this.f5061L1l = -1;
                this.f5056IIi = 0L;
                this.f5071iILLl = 0;
            }
            if (!timeline.isEmpty()) {
                List listILil = ((iIlL1) timeline).ILil();
                Assertions.checkState(listILil.size() == this.f25332ILL.size());
                for (int i2 = 0; i2 < listILil.size(); i2++) {
                    ((IL1Iii) this.f25332ILL.get(i2)).f25343ILil = (Timeline) listILil.get(i2);
                }
            }
            long j = -9223372036854775807L;
            if (this.f25341llliI) {
                if (playbackInfoUpdate.playbackInfo.f25348ILil.equals(this.f5065l1IIi1.f25348ILil) && playbackInfoUpdate.playbackInfo.f5079IL == this.f5065l1IIi1.f25352iIi1) {
                    z = false;
                }
                if (z) {
                    if (timeline.isEmpty() || playbackInfoUpdate.playbackInfo.f25348ILil.isAd()) {
                        jLLL = playbackInfoUpdate.playbackInfo.f5079IL;
                    } else {
                        LII lii = playbackInfoUpdate.playbackInfo;
                        jLLL = LLL(timeline, lii.f25348ILil, lii.f5079IL);
                    }
                    j = jLLL;
                }
            } else {
                z = false;
            }
            long j2 = j;
            this.f25341llliI = false;
            m4651LIl(playbackInfoUpdate.playbackInfo, 1, this.f5074l, false, z, this.f25328I11L, j2, -1);
        }
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final List m4650L111(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            arrayList.add(this.f5066lIiI.createMediaSource((MediaItem) list.get(i)));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public final void m4651LIl(final LII lii, final int i, final int i2, boolean z, boolean z2, final int i3, long j, int i4) {
        LII lii2 = this.f5065l1IIi1;
        this.f5065l1IIi1 = lii;
        Pair pairM4664LLlI1 = m4664LLlI1(lii, lii2, z2, i3, !lii2.f25346IL1Iii.equals(lii.f25346IL1Iii));
        boolean zBooleanValue = ((Boolean) pairM4664LLlI1.first).booleanValue();
        final int iIntValue = ((Integer) pairM4664LLlI1.second).intValue();
        MediaMetadata mediaMetadataM4659lIII = this.f5076LLlI1;
        final MediaItem mediaItem = null;
        if (zBooleanValue) {
            if (!lii.f25346IL1Iii.isEmpty()) {
                mediaItem = lii.f25346IL1Iii.getWindow(lii.f25346IL1Iii.getPeriodByUid(lii.f25348ILil.periodUid, this.f5072il).windowIndex, this.window).mediaItem;
            }
            this.f25340llI = MediaMetadata.EMPTY;
        }
        if (zBooleanValue || !lii2.f5088il.equals(lii.f5088il)) {
            this.f25340llI = this.f25340llI.buildUpon().populateFromMetadata(lii.f5088il).build();
            mediaMetadataM4659lIII = m4659lIII();
        }
        boolean zEquals = mediaMetadataM4659lIII.equals(this.f5076LLlI1);
        this.f5076LLlI1 = mediaMetadataM4659lIII;
        if (!lii2.f25346IL1Iii.equals(lii.f25346IL1Iii)) {
            this.f5058IiL.queueEvent(0, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.LI丨l
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    Player.EventListener eventListener = (Player.EventListener) obj;
                    eventListener.onTimelineChanged(lii.f25346IL1Iii, i);
                }
            });
        }
        if (z2) {
            final Player.PositionInfo positionInfoM4657ill = m4657ill(i3, lii2, i4);
            final Player.PositionInfo positionInfoM4652LIll = m4652LIll(j);
            this.f5058IiL.queueEvent(11, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.L丨1l
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    L1iI1.m4642lL(i3, positionInfoM4657ill, positionInfoM4652LIll, (Player.EventListener) obj);
                }
            });
        }
        if (zBooleanValue) {
            this.f5058IiL.queueEvent(1, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.丨iI丨丨LLl
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.EventListener) obj).onMediaItemTransition(mediaItem, iIntValue);
                }
            });
        }
        if (lii2.f5087lLi1LL != lii.f5087lLi1LL) {
            this.f5058IiL.queueEvent(10, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.I丨Ii
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.EventListener) obj).onPlayerErrorChanged(lii.f5087lLi1LL);
                }
            });
            if (lii.f5087lLi1LL != null) {
                this.f5058IiL.queueEvent(10, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.LI丨丨l丨l
                    @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                    public final void invoke(Object obj) {
                        ((Player.EventListener) obj).onPlayerError(lii.f5087lLi1LL);
                    }
                });
            }
        }
        TrackSelectorResult trackSelectorResult = lii2.f5082L11I;
        TrackSelectorResult trackSelectorResult2 = lii.f5082L11I;
        if (trackSelectorResult != trackSelectorResult2) {
            this.f5057IL.onSelectionActivated(trackSelectorResult2.info);
            final TrackSelectionArray trackSelectionArray = new TrackSelectionArray(lii.f5082L11I.selections);
            this.f5058IiL.queueEvent(2, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.il丨l丨
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    Player.EventListener eventListener = (Player.EventListener) obj;
                    eventListener.onTracksChanged(lii.f5080IiL, trackSelectionArray);
                }
            });
            this.f5058IiL.queueEvent(2, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.丨丨丨丨
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.EventListener) obj).onTracksInfoChanged(lii.f5082L11I.tracksInfo);
                }
            });
        }
        if (!zEquals) {
            final MediaMetadata mediaMetadata = this.f5076LLlI1;
            this.f5058IiL.queueEvent(14, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.L11丨
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.EventListener) obj).onMediaMetadataChanged(mediaMetadata);
                }
            });
        }
        if (lii2.f5083iILLL1 != lii.f5083iILLL1) {
            this.f5058IiL.queueEvent(3, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.LlIl丨
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    L1iI1.Ilil(lii, (Player.EventListener) obj);
                }
            });
        }
        if (lii2.f25349Ilil != lii.f25349Ilil || lii2.f5081Ll1 != lii.f5081Ll1) {
            this.f5058IiL.queueEvent(-1, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.IIi丨丨I
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    LII lii3 = lii;
                    ((Player.EventListener) obj).onPlayerStateChanged(lii3.f5081Ll1, lii3.f25349Ilil);
                }
            });
        }
        if (lii2.f25349Ilil != lii.f25349Ilil) {
            this.f5058IiL.queueEvent(4, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.iI
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.EventListener) obj).onPlaybackStateChanged(lii.f25349Ilil);
                }
            });
        }
        if (lii2.f5081Ll1 != lii.f5081Ll1) {
            this.f5058IiL.queueEvent(5, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.LlLiL丨L丨
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    Player.EventListener eventListener = (Player.EventListener) obj;
                    eventListener.onPlayWhenReadyChanged(lii.f5081Ll1, i2);
                }
            });
        }
        if (lii2.f5084lIiI != lii.f5084lIiI) {
            this.f5058IiL.queueEvent(6, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.I丨
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.EventListener) obj).onPlaybackSuppressionReasonChanged(lii.f5084lIiI);
                }
            });
        }
        if (m4633LlIl(lii2) != m4633LlIl(lii)) {
            this.f5058IiL.queueEvent(7, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.iiIIi丨11
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.EventListener) obj).onIsPlayingChanged(L1iI1.m4633LlIl(lii));
                }
            });
        }
        if (!lii2.f5078ILl.equals(lii.f5078ILl)) {
            this.f5058IiL.queueEvent(12, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.iI丨Li丨lI
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.EventListener) obj).onPlaybackParametersChanged(lii.f5078ILl);
                }
            });
        }
        if (z) {
            this.f5058IiL.queueEvent(-1, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.丨i1丨1i
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.EventListener) obj).onSeekProcessed();
                }
            });
        }
        m4656ili11();
        this.f5058IiL.flushEvents();
        if (lii2.f25350Lil != lii.f25350Lil) {
            Iterator it = this.f5062L11I.iterator();
            while (it.hasNext()) {
                ((ExoPlayer.AudioOffloadListener) it.next()).onExperimentalOffloadSchedulingEnabledChanged(lii.f25350Lil);
            }
        }
        if (lii2.f25351LlLI1 != lii.f25351LlLI1) {
            Iterator it2 = this.f5062L11I.iterator();
            while (it2.hasNext()) {
                ((ExoPlayer.AudioOffloadListener) it2.next()).onExperimentalSleepingForOffloadChanged(lii.f25351LlLI1);
            }
        }
    }

    public final Timeline LL1IL() {
        return new iIlL1(this.f25332ILL, this.f5067lIII);
    }

    public final long LLL(Timeline timeline, MediaSource.MediaPeriodId mediaPeriodId, long j) {
        timeline.getPeriodByUid(mediaPeriodId.periodUid, this.f5072il);
        return j + this.f5072il.getPositionInWindowUs();
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public final int m4653L1l() {
        if (this.f5065l1IIi1.f25346IL1Iii.isEmpty()) {
            return this.f5061L1l;
        }
        LII lii = this.f5065l1IIi1;
        return lii.f25346IL1Iii.getPeriodByUid(lii.f25348ILil.periodUid, this.f5072il).windowIndex;
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public final List m4654LlLLL(int i, List list) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            MediaSourceList.I1I i1i = new MediaSourceList.I1I((MediaSource) list.get(i2), this.f5060Ll1);
            arrayList.add(i1i);
            this.f25332ILL.add(i2 + i, new IL1Iii(i1i.f25378ILil, i1i.f25377IL1Iii.getTimeline()));
        }
        this.f5067lIII = this.f5067lIII.cloneAndInsert(i, arrayList.size());
        return arrayList;
    }

    public void addAudioOffloadListener(ExoPlayer.AudioOffloadListener audioOffloadListener) {
        this.f5062L11I.add(audioOffloadListener);
    }

    @Override // com.google.android.exoplayer2.Player
    public void addMediaItems(int i, List list) {
        addMediaSources(Math.min(i, this.f25332ILL.size()), m4650L111(list));
    }

    public void addMediaSource(int i, MediaSource mediaSource) {
        addMediaSources(i, Collections.singletonList(mediaSource));
    }

    public void addMediaSources(int i, List list) {
        Assertions.checkArgument(i >= 0);
        Timeline currentTimeline = getCurrentTimeline();
        this.f5073lL++;
        List listM4654LlLLL = m4654LlLLL(i, list);
        Timeline timelineLL1IL = LL1IL();
        LII liiM4646IIiI = m4646IIiI(this.f5065l1IIi1, timelineLL1IL, m4662iILLl(currentTimeline, timelineLL1IL));
        this.f5064iILLL1.m4604lLi1LL(i, listM4654LlLLL, this.f5067lIII);
        m4651LIl(liiM4646IIiI, 0, 1, false, false, 5, -9223372036854775807L, -1);
    }

    @Override // com.google.android.exoplayer2.Player
    public void clearVideoSurface(Surface surface) {
    }

    public PlayerMessage createMessage(PlayerMessage.Target target) {
        return new PlayerMessage(this.f5064iILLL1, target, this.f5065l1IIi1.f25346IL1Iii, getCurrentMediaItemIndex(), this.f25338iIi1, this.f5064iILLL1.I11L());
    }

    public boolean experimentalIsSleepingForOffload() {
        return this.f5065l1IIi1.f25351LlLI1;
    }

    public void experimentalSetOffloadSchedulingEnabled(boolean z) {
        this.f5064iILLL1.LlLI1(z);
    }

    @Override // com.google.android.exoplayer2.Player
    public Looper getApplicationLooper() {
        return this.f25336Lil;
    }

    @Override // com.google.android.exoplayer2.Player
    public AudioAttributes getAudioAttributes() {
        return AudioAttributes.DEFAULT;
    }

    @Override // com.google.android.exoplayer2.Player
    public Player.Commands getAvailableCommands() {
        return this.f5059L111;
    }

    public Clock getClock() {
        return this.f25338iIi1;
    }

    @Override // com.google.android.exoplayer2.Player
    public long getContentBufferedPosition() {
        if (this.f5065l1IIi1.f25346IL1Iii.isEmpty()) {
            return this.f5056IIi;
        }
        LII lii = this.f5065l1IIi1;
        if (lii.f25347ILL.windowSequenceNumber != lii.f25348ILil.windowSequenceNumber) {
            return lii.f25346IL1Iii.getWindow(getCurrentMediaItemIndex(), this.window).getDurationMs();
        }
        long j = lii.f5086llL1ii;
        if (this.f5065l1IIi1.f25347ILL.isAd()) {
            LII lii2 = this.f5065l1IIi1;
            Timeline.Period periodByUid = lii2.f25346IL1Iii.getPeriodByUid(lii2.f25347ILL.periodUid, this.f5072il);
            long adGroupTimeUs = periodByUid.getAdGroupTimeUs(this.f5065l1IIi1.f25347ILL.adGroupIndex);
            j = adGroupTimeUs == Long.MIN_VALUE ? periodByUid.durationUs : adGroupTimeUs;
        }
        LII lii3 = this.f5065l1IIi1;
        return Util.usToMs(LLL(lii3.f25346IL1Iii, lii3.f25347ILL, j));
    }

    @Override // com.google.android.exoplayer2.Player
    public int getCurrentPeriodIndex() {
        if (this.f5065l1IIi1.f25346IL1Iii.isEmpty()) {
            return this.f5071iILLl;
        }
        LII lii = this.f5065l1IIi1;
        return lii.f25346IL1Iii.getIndexOfPeriod(lii.f25348ILil.periodUid);
    }

    @Override // com.google.android.exoplayer2.Player
    public long getCurrentPosition() {
        return Util.usToMs(m4658l1IIi1(this.f5065l1IIi1));
    }

    @Override // com.google.android.exoplayer2.Player
    public Timeline getCurrentTimeline() {
        return this.f5065l1IIi1.f25346IL1Iii;
    }

    @Override // com.google.android.exoplayer2.Player
    public TrackGroupArray getCurrentTrackGroups() {
        return this.f5065l1IIi1.f5080IiL;
    }

    @Override // com.google.android.exoplayer2.Player
    public TrackSelectionArray getCurrentTrackSelections() {
        return new TrackSelectionArray(this.f5065l1IIi1.f5082L11I.selections);
    }

    @Override // com.google.android.exoplayer2.Player
    public TracksInfo getCurrentTracksInfo() {
        return this.f5065l1IIi1.f5082L11I.tracksInfo;
    }

    @Override // com.google.android.exoplayer2.Player
    public DeviceInfo getDeviceInfo() {
        return DeviceInfo.UNKNOWN;
    }

    @Override // com.google.android.exoplayer2.Player
    public MediaMetadata getMediaMetadata() {
        return this.f5076LLlI1;
    }

    public boolean getPauseAtEndOfMediaItems() {
        return this.f25335LL1IL;
    }

    @Override // com.google.android.exoplayer2.Player
    public boolean getPlayWhenReady() {
        return this.f5065l1IIi1.f5081Ll1;
    }

    public Looper getPlaybackLooper() {
        return this.f5064iILLL1.I11L();
    }

    @Override // com.google.android.exoplayer2.Player
    public PlaybackParameters getPlaybackParameters() {
        return this.f5065l1IIi1.f5078ILl;
    }

    @Override // com.google.android.exoplayer2.Player
    public int getPlaybackState() {
        return this.f5065l1IIi1.f25349Ilil;
    }

    @Override // com.google.android.exoplayer2.Player
    public int getPlaybackSuppressionReason() {
        return this.f5065l1IIi1.f5084lIiI;
    }

    @Override // com.google.android.exoplayer2.Player
    public ExoPlaybackException getPlayerError() {
        return this.f5065l1IIi1.f5087lLi1LL;
    }

    @Override // com.google.android.exoplayer2.Player
    public MediaMetadata getPlaylistMetadata() {
        return this.f5075;
    }

    public int getRendererCount() {
        return this.f25330I1I.length;
    }

    public int getRendererType(int i) {
        return this.f25330I1I[i].getTrackType();
    }

    @Override // com.google.android.exoplayer2.Player
    public int getRepeatMode() {
        return this.f25339iIlLiL;
    }

    @Override // com.google.android.exoplayer2.Player
    public long getSeekBackIncrement() {
        return this.f5069llL1ii;
    }

    @Override // com.google.android.exoplayer2.Player
    public long getSeekForwardIncrement() {
        return this.f5068lIlii;
    }

    public SeekParameters getSeekParameters() {
        return this.f5063LlLLL;
    }

    @Override // com.google.android.exoplayer2.Player
    public boolean getShuffleModeEnabled() {
        return this.f25329I11li1;
    }

    @Override // com.google.android.exoplayer2.Player
    public long getTotalBufferedDuration() {
        return Util.usToMs(this.f5065l1IIi1.f5085lIlii);
    }

    @Override // com.google.android.exoplayer2.Player
    public TrackSelectionParameters getTrackSelectionParameters() {
        return this.f5057IL.getParameters();
    }

    public TrackSelector getTrackSelector() {
        return this.f5057IL;
    }

    @Override // com.google.android.exoplayer2.Player
    public VideoSize getVideoSize() {
        return VideoSize.UNKNOWN;
    }

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public void m4655iI1iI(Player.EventListener eventListener) {
        this.f5058IiL.remove(eventListener);
    }

    public void iIilII1(boolean z, int i, int i2) {
        LII lii = this.f5065l1IIi1;
        if (lii.f5081Ll1 == z && lii.f5084lIiI == i) {
            return;
        }
        this.f5073lL++;
        LII liiIlil = lii.Ilil(z, i);
        this.f5064iILLL1.m4590iLiLI(z, i);
        m4651LIl(liiIlil, 0, i2, false, false, 5, -9223372036854775807L, -1);
    }

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final void m4656ili11() {
        Player.Commands commands = this.f5059L111;
        Player.Commands availableCommands = getAvailableCommands(this.f25333ILil);
        this.f5059L111 = availableCommands;
        if (availableCommands.equals(commands)) {
            return;
        }
        this.f5058IiL.queueEvent(13, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.i1
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((Player.EventListener) obj).onAvailableCommandsChanged(this.f25794IL1Iii.f5059L111);
            }
        });
    }

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final Player.PositionInfo m4657ill(int i, LII lii, int i2) {
        int i3;
        Object obj;
        MediaItem mediaItem;
        Object obj2;
        int i4;
        long jM4644;
        long jM46442;
        Timeline.Period period = new Timeline.Period();
        if (lii.f25346IL1Iii.isEmpty()) {
            i3 = i2;
            obj = null;
            mediaItem = null;
            obj2 = null;
            i4 = -1;
        } else {
            Object obj3 = lii.f25348ILil.periodUid;
            lii.f25346IL1Iii.getPeriodByUid(obj3, period);
            int i5 = period.windowIndex;
            int indexOfPeriod = lii.f25346IL1Iii.getIndexOfPeriod(obj3);
            Object obj4 = lii.f25346IL1Iii.getWindow(i5, this.window).uid;
            mediaItem = this.window.mediaItem;
            obj2 = obj3;
            i4 = indexOfPeriod;
            obj = obj4;
            i3 = i5;
        }
        if (i == 0) {
            jM4644 = period.positionInWindowUs + period.durationUs;
            if (lii.f25348ILil.isAd()) {
                MediaSource.MediaPeriodId mediaPeriodId = lii.f25348ILil;
                jM4644 = period.getAdDurationUs(mediaPeriodId.adGroupIndex, mediaPeriodId.adIndexInAdGroup);
                jM46442 = m4644(lii);
            } else {
                if (lii.f25348ILil.nextAdGroupIndex != -1 && this.f5065l1IIi1.f25348ILil.isAd()) {
                    jM4644 = m4644(this.f5065l1IIi1);
                }
                jM46442 = jM4644;
            }
        } else if (lii.f25348ILil.isAd()) {
            jM4644 = lii.f25352iIi1;
            jM46442 = m4644(lii);
        } else {
            jM4644 = period.positionInWindowUs + lii.f25352iIi1;
            jM46442 = jM4644;
        }
        long jUsToMs = Util.usToMs(jM4644);
        long jUsToMs2 = Util.usToMs(jM46442);
        MediaSource.MediaPeriodId mediaPeriodId2 = lii.f25348ILil;
        return new Player.PositionInfo(obj, i3, mediaItem, obj2, i4, jUsToMs, jUsToMs2, mediaPeriodId2.adGroupIndex, mediaPeriodId2.adIndexInAdGroup);
    }

    @Override // com.google.android.exoplayer2.Player
    public boolean isLoading() {
        return this.f5065l1IIi1.f5083iILLL1;
    }

    @Override // com.google.android.exoplayer2.Player
    public boolean isPlayingAd() {
        return this.f5065l1IIi1.f25348ILil.isAd();
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public final long m4658l1IIi1(LII lii) {
        return lii.f25346IL1Iii.isEmpty() ? Util.msToUs(this.f5056IIi) : lii.f25348ILil.isAd() ? lii.f25352iIi1 : LLL(lii.f25346IL1Iii, lii.f25348ILil, lii.f25352iIi1);
    }

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public void m4660lliiI1(Metadata metadata) {
        this.f25340llI = this.f25340llI.buildUpon().populateFromMetadata(metadata).build();
        MediaMetadata mediaMetadataM4659lIII = m4659lIII();
        if (mediaMetadataM4659lIII.equals(this.f5076LLlI1)) {
            return;
        }
        this.f5076LLlI1 = mediaMetadataM4659lIII;
        this.f5058IiL.sendEvent(14, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.l丨丨i11
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((Player.EventListener) obj).onMediaMetadataChanged(this.f25809IL1Iii.f5076LLlI1);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a3  */
    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m4661li11(java.util.List r15, int r16, long r17, boolean r19) {
        /*
            r14 = this;
            r1 = r16
            int r2 = r14.m4653L1l()
            long r3 = r14.getCurrentPosition()
            int r5 = r14.f5073lL
            r6 = 1
            int r5 = r5 + r6
            r14.f5073lL = r5
            java.util.List r5 = r14.f25332ILL
            boolean r5 = r5.isEmpty()
            r7 = 0
            if (r5 != 0) goto L22
            java.util.List r5 = r14.f25332ILL
            int r5 = r5.size()
            r14.m4647ILLIi(r7, r5)
        L22:
            java.util.List r9 = r14.m4654LlLLL(r7, r15)
            com.google.android.exoplayer2.Timeline r5 = r14.LL1IL()
            boolean r8 = r5.isEmpty()
            if (r8 != 0) goto L36
            int r8 = r5.getWindowCount()
            if (r1 >= r8) goto L39
        L36:
            r10 = r17
            goto L41
        L39:
            com.google.android.exoplayer2.IllegalSeekPositionException r2 = new com.google.android.exoplayer2.IllegalSeekPositionException
            r10 = r17
            r2.<init>(r5, r1, r10)
            throw r2
        L41:
            r8 = -1
            if (r19 == 0) goto L51
            boolean r1 = r14.f25329I11li1
            int r1 = r5.getFirstWindowIndex(r1)
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        L4f:
            r10 = r1
            goto L58
        L51:
            if (r1 != r8) goto L56
            r10 = r2
            r2 = r3
            goto L58
        L56:
            r2 = r10
            goto L4f
        L58:
            com.google.android.exoplayer2.LII r1 = r14.f5065l1IIi1
            android.util.Pair r4 = r14.m4648IIi(r5, r10, r2)
            com.google.android.exoplayer2.LII r1 = r14.m4646IIiI(r1, r5, r4)
            int r4 = r1.f25349Ilil
            if (r10 == r8) goto L78
            if (r4 == r6) goto L78
            boolean r4 = r5.isEmpty()
            if (r4 != 0) goto L77
            int r4 = r5.getWindowCount()
            if (r10 < r4) goto L75
            goto L77
        L75:
            r4 = 2
            goto L78
        L77:
            r4 = 4
        L78:
            com.google.android.exoplayer2.LII r1 = r1.m4668IiL(r4)
            com.google.android.exoplayer2.ExoPlayerImplInternal r8 = r14.f5064iILLL1
            long r11 = com.google.android.exoplayer2.util.Util.msToUs(r2)
            com.google.android.exoplayer2.source.ShuffleOrder r13 = r14.f5067lIII
            r8.iIlL1(r9, r10, r11, r13)
            com.google.android.exoplayer2.LII r2 = r14.f5065l1IIi1
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r2 = r2.f25348ILil
            java.lang.Object r2 = r2.periodUid
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r3 = r1.f25348ILil
            java.lang.Object r3 = r3.periodUid
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto La3
            com.google.android.exoplayer2.LII r2 = r14.f5065l1IIi1
            com.google.android.exoplayer2.Timeline r2 = r2.f25346IL1Iii
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto La3
            r5 = r6
            goto La4
        La3:
            r5 = r7
        La4:
            long r7 = r14.m4658l1IIi1(r1)
            r9 = -1
            r2 = 0
            r3 = 1
            r4 = 0
            r6 = 4
            r0 = r14
            r0.m4651LIl(r1, r2, r3, r4, r5, r6, r7, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.L1iI1.m4661li11(java.util.List, int, long, boolean):void");
    }

    @Override // com.google.android.exoplayer2.Player
    public void prepare() {
        LII lii = this.f5065l1IIi1;
        if (lii.f25349Ilil != 1) {
            return;
        }
        LII liiM4671lLi1LL = lii.m4671lLi1LL(null);
        LII liiM4668IiL = liiM4671lLi1LL.m4668IiL(liiM4671lLi1LL.f25346IL1Iii.isEmpty() ? 4 : 2);
        this.f5073lL++;
        this.f5064iILLL1.m4578LlLiLL();
        m4651LIl(liiM4668IiL, 1, 1, false, false, 5, -9223372036854775807L, -1);
    }

    public void removeAudioOffloadListener(ExoPlayer.AudioOffloadListener audioOffloadListener) {
        this.f5062L11I.remove(audioOffloadListener);
    }

    @Override // com.google.android.exoplayer2.Player
    public void removeMediaItems(int i, int i2) {
        LII liiM4645I1L11L = m4645I1L11L(i, Math.min(i2, this.f25332ILL.size()));
        m4651LIl(liiM4645I1L11L, 0, 1, false, !liiM4645I1L11L.f25348ILil.periodUid.equals(this.f5065l1IIi1.f25348ILil.periodUid), 4, m4658l1IIi1(liiM4645I1L11L), -1);
    }

    @Override // com.google.android.exoplayer2.Player
    public void seekTo(int i, long j) {
        Timeline timeline = this.f5065l1IIi1.f25346IL1Iii;
        if (i < 0 || (!timeline.isEmpty() && i >= timeline.getWindowCount())) {
            throw new IllegalSeekPositionException(timeline, i, j);
        }
        this.f5073lL++;
        if (isPlayingAd()) {
            Log.w("ExoPlayerImpl", "seekTo ignored because an ad is playing");
            ExoPlayerImplInternal.PlaybackInfoUpdate playbackInfoUpdate = new ExoPlayerImplInternal.PlaybackInfoUpdate(this.f5065l1IIi1);
            playbackInfoUpdate.incrementPendingOperationAcks(1);
            this.f5070lLi1LL.onPlaybackInfoUpdate(playbackInfoUpdate);
            return;
        }
        int i2 = getPlaybackState() != 1 ? 2 : 1;
        int currentMediaItemIndex = getCurrentMediaItemIndex();
        LII liiM4646IIiI = m4646IIiI(this.f5065l1IIi1.m4668IiL(i2), timeline, m4648IIi(timeline, i, j));
        this.f5064iILLL1.m4595i1I1I1l(timeline, i, Util.msToUs(j));
        m4651LIl(liiM4646IIiI, 0, 1, true, true, 1, m4658l1IIi1(liiM4646IIiI), currentMediaItemIndex);
    }

    public void setForegroundMode(boolean z) {
        if (this.f50771 != z) {
            this.f50771 = z;
            if (this.f5064iILLL1.li(z)) {
                return;
            }
            i1(false, ExoPlaybackException.createForUnexpected(new ExoTimeoutException(2), 1003));
        }
    }

    @Override // com.google.android.exoplayer2.Player
    public void setMediaItems(List list, int i, long j) {
        setMediaSources(m4650L111(list), i, j);
    }

    public void setMediaSource(MediaSource mediaSource, long j) {
        setMediaSources(Collections.singletonList(mediaSource), 0, j);
    }

    public void setMediaSources(List list, boolean z) {
        m4661li11(list, -1, -9223372036854775807L, z);
    }

    public void setPauseAtEndOfMediaItems(boolean z) {
        if (this.f25335LL1IL == z) {
            return;
        }
        this.f25335LL1IL = z;
        this.f5064iILLL1.lLIL1(z);
    }

    @Override // com.google.android.exoplayer2.Player
    public void setPlaybackParameters(PlaybackParameters playbackParameters) {
        if (playbackParameters == null) {
            playbackParameters = PlaybackParameters.DEFAULT;
        }
        if (this.f5065l1IIi1.f5078ILl.equals(playbackParameters)) {
            return;
        }
        LII liiM4670iILLL1 = this.f5065l1IIi1.m4670iILLL1(playbackParameters);
        this.f5073lL++;
        this.f5064iILLL1.m4576Li1IL1(playbackParameters);
        m4651LIl(liiM4670iILLL1, 0, 1, false, false, 5, -9223372036854775807L, -1);
    }

    @Override // com.google.android.exoplayer2.Player
    public void setRepeatMode(final int i) {
        if (this.f25339iIlLiL != i) {
            this.f25339iIlLiL = i;
            this.f5064iILLL1.IIi1II(i);
            this.f5058IiL.queueEvent(8, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.ILL丨Ii
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.EventListener) obj).onRepeatModeChanged(i);
                }
            });
            m4656ili11();
            this.f5058IiL.flushEvents();
        }
    }

    public void setSeekParameters(SeekParameters seekParameters) {
        if (seekParameters == null) {
            seekParameters = SeekParameters.DEFAULT;
        }
        if (this.f5063LlLLL.equals(seekParameters)) {
            return;
        }
        this.f5063LlLLL = seekParameters;
        this.f5064iILLL1.L1li1(seekParameters);
    }

    @Override // com.google.android.exoplayer2.Player
    public void setShuffleModeEnabled(final boolean z) {
        if (this.f25329I11li1 != z) {
            this.f25329I11li1 = z;
            this.f5064iILLL1.L1ii1(z);
            this.f5058IiL.queueEvent(9, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.l1IIi1丨
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.EventListener) obj).onShuffleModeEnabledChanged(z);
                }
            });
            m4656ili11();
            this.f5058IiL.flushEvents();
        }
    }

    @Override // com.google.android.exoplayer2.Player
    public void setTrackSelectionParameters(final TrackSelectionParameters trackSelectionParameters) {
        if (!this.f5057IL.isSetParametersSupported() || trackSelectionParameters.equals(this.f5057IL.getParameters())) {
            return;
        }
        this.f5057IL.setParameters(trackSelectionParameters);
        this.f5058IiL.queueEvent(19, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.ili丨11
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((Player.EventListener) obj).onTrackSelectionParametersChanged(trackSelectionParameters);
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player
    public void stop(boolean z) {
        i1(z, null);
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public void m4663(long j) {
        this.f5064iILLL1.Lil(j);
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public final Pair m4664LLlI1(LII lii, LII lii2, boolean z, int i, boolean z2) {
        Timeline timeline = lii2.f25346IL1Iii;
        Timeline timeline2 = lii.f25346IL1Iii;
        if (timeline2.isEmpty() && timeline.isEmpty()) {
            return new Pair(Boolean.FALSE, -1);
        }
        int i2 = 3;
        if (timeline2.isEmpty() != timeline.isEmpty()) {
            return new Pair(Boolean.TRUE, 3);
        }
        if (timeline.getWindow(timeline.getPeriodByUid(lii2.f25348ILil.periodUid, this.f5072il).windowIndex, this.window).uid.equals(timeline2.getWindow(timeline2.getPeriodByUid(lii.f25348ILil.periodUid, this.f5072il).windowIndex, this.window).uid)) {
            return (z && i == 0 && lii2.f25348ILil.windowSequenceNumber < lii.f25348ILil.windowSequenceNumber) ? new Pair(Boolean.TRUE, 0) : new Pair(Boolean.FALSE, -1);
        }
        if (z && i == 0) {
            i2 = 1;
        } else if (z && i == 1) {
            i2 = 2;
        } else if (!z2) {
            throw new IllegalStateException();
        }
        return new Pair(Boolean.TRUE, Integer.valueOf(i2));
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public void m46651(Player.EventListener eventListener) {
        this.f5058IiL.add(eventListener);
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public static /* synthetic */ void m4642lL(int i, Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, Player.EventListener eventListener) {
        eventListener.onPositionDiscontinuity(i);
        eventListener.onPositionDiscontinuity(positionInfo, positionInfo2, i);
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public final Pair m4648IIi(Timeline timeline, int i, long j) {
        if (timeline.isEmpty()) {
            this.f5061L1l = i;
            if (j == -9223372036854775807L) {
                j = 0;
            }
            this.f5056IIi = j;
            this.f5071iILLl = 0;
            return null;
        }
        if (i == -1 || i >= timeline.getWindowCount()) {
            i = timeline.getFirstWindowIndex(this.f25329I11li1);
            j = timeline.getWindow(i, this.window).getDefaultPositionMs();
        }
        return timeline.getPeriodPosition(this.window, this.f5072il, i, Util.msToUs(j));
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public final Player.PositionInfo m4652LIll(long j) {
        Object obj;
        int indexOfPeriod;
        MediaItem mediaItem;
        Object obj2;
        long jUsToMs;
        int currentMediaItemIndex = getCurrentMediaItemIndex();
        if (!this.f5065l1IIi1.f25346IL1Iii.isEmpty()) {
            LII lii = this.f5065l1IIi1;
            Object obj3 = lii.f25348ILil.periodUid;
            lii.f25346IL1Iii.getPeriodByUid(obj3, this.f5072il);
            indexOfPeriod = this.f5065l1IIi1.f25346IL1Iii.getIndexOfPeriod(obj3);
            obj2 = obj3;
            obj = this.f5065l1IIi1.f25346IL1Iii.getWindow(currentMediaItemIndex, this.window).uid;
            mediaItem = this.window.mediaItem;
        } else {
            obj = null;
            indexOfPeriod = -1;
            mediaItem = null;
            obj2 = null;
        }
        int i = indexOfPeriod;
        long jUsToMs2 = Util.usToMs(j);
        if (this.f5065l1IIi1.f25348ILil.isAd()) {
            jUsToMs = Util.usToMs(m4644(this.f5065l1IIi1));
        } else {
            jUsToMs = jUsToMs2;
        }
        MediaSource.MediaPeriodId mediaPeriodId = this.f5065l1IIi1.f25348ILil;
        return new Player.PositionInfo(obj, currentMediaItemIndex, mediaItem, obj2, i, jUsToMs2, jUsToMs, mediaPeriodId.adGroupIndex, mediaPeriodId.adIndexInAdGroup);
    }

    @Override // com.google.android.exoplayer2.Player
    public void addListener(Player.Listener listener) {
        m46651(listener);
    }

    @Override // com.google.android.exoplayer2.Player
    public long getBufferedPosition() {
        if (isPlayingAd()) {
            LII lii = this.f5065l1IIi1;
            if (lii.f25347ILL.equals(lii.f25348ILil)) {
                return Util.usToMs(this.f5065l1IIi1.f5086llL1ii);
            }
            return getDuration();
        }
        return getContentBufferedPosition();
    }

    @Override // com.google.android.exoplayer2.Player
    public long getContentPosition() {
        if (isPlayingAd()) {
            LII lii = this.f5065l1IIi1;
            lii.f25346IL1Iii.getPeriodByUid(lii.f25348ILil.periodUid, this.f5072il);
            LII lii2 = this.f5065l1IIi1;
            if (lii2.f25345I1I == -9223372036854775807L) {
                return lii2.f25346IL1Iii.getWindow(getCurrentMediaItemIndex(), this.window).getDefaultPositionMs();
            }
            return this.f5072il.getPositionInWindowMs() + Util.usToMs(this.f5065l1IIi1.f25345I1I);
        }
        return getCurrentPosition();
    }

    @Override // com.google.android.exoplayer2.Player
    public int getCurrentAdGroupIndex() {
        if (isPlayingAd()) {
            return this.f5065l1IIi1.f25348ILil.adGroupIndex;
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.Player
    public int getCurrentAdIndexInAdGroup() {
        if (isPlayingAd()) {
            return this.f5065l1IIi1.f25348ILil.adIndexInAdGroup;
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.Player
    public int getCurrentMediaItemIndex() {
        int iM4653L1l = m4653L1l();
        if (iM4653L1l == -1) {
            return 0;
        }
        return iM4653L1l;
    }

    @Override // com.google.android.exoplayer2.Player
    public long getDuration() {
        if (isPlayingAd()) {
            LII lii = this.f5065l1IIi1;
            MediaSource.MediaPeriodId mediaPeriodId = lii.f25348ILil;
            lii.f25346IL1Iii.getPeriodByUid(mediaPeriodId.periodUid, this.f5072il);
            return Util.usToMs(this.f5072il.getAdDurationUs(mediaPeriodId.adGroupIndex, mediaPeriodId.adIndexInAdGroup));
        }
        return getContentDuration();
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public final MediaMetadata m4659lIII() {
        MediaItem currentMediaItem = getCurrentMediaItem();
        if (currentMediaItem == null) {
            return this.f25340llI;
        }
        return this.f25340llI.buildUpon().populate(currentMediaItem.mediaMetadata).build();
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: llI, reason: merged with bridge method [inline-methods] */
    public ImmutableList getCurrentCues() {
        return ImmutableList.of();
    }

    @Override // com.google.android.exoplayer2.Player
    public void release() {
        String hexString = Integer.toHexString(System.identityHashCode(this));
        String str = Util.DEVICE_DEBUG_INFO;
        String strRegisteredModules = ExoPlayerLibraryInfo.registeredModules();
        StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + 36 + String.valueOf(str).length() + String.valueOf(strRegisteredModules).length());
        sb.append("Release ");
        sb.append(hexString);
        sb.append(" [");
        sb.append(ExoPlayerLibraryInfo.VERSION_SLASHY);
        sb.append("] [");
        sb.append(str);
        sb.append("] [");
        sb.append(strRegisteredModules);
        sb.append("]");
        Log.i("ExoPlayerImpl", sb.toString());
        if (!this.f5064iILLL1.m4591iiIIi11()) {
            this.f5058IiL.sendEvent(10, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.LLL
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.EventListener) obj).onPlayerError(ExoPlaybackException.createForUnexpected(new ExoTimeoutException(1), 1003));
                }
            });
        }
        this.f5058IiL.release();
        this.f25334Ilil.removeCallbacksAndMessages(null);
        AnalyticsCollector analyticsCollector = this.f5055ILl;
        if (analyticsCollector != null) {
            this.f25337LlLI1.removeEventListener(analyticsCollector);
        }
        LII liiM4668IiL = this.f5065l1IIi1.m4668IiL(1);
        this.f5065l1IIi1 = liiM4668IiL;
        LII liiILil = liiM4668IiL.ILil(liiM4668IiL.f25348ILil);
        this.f5065l1IIi1 = liiILil;
        liiILil.f5086llL1ii = liiILil.f25352iIi1;
        this.f5065l1IIi1.f5085lIlii = 0L;
    }

    @Override // com.google.android.exoplayer2.Player
    public void removeListener(Player.Listener listener) {
        m4655iI1iI(listener);
    }

    public void setMediaSources(List list, int i, long j) {
        m4661li11(list, i, j, false);
    }

    @Override // com.google.android.exoplayer2.Player
    public void setPlaylistMetadata(MediaMetadata mediaMetadata) {
        Assertions.checkNotNull(mediaMetadata);
        if (mediaMetadata.equals(this.f5075)) {
            return;
        }
        this.f5075 = mediaMetadata;
        this.f5058IiL.sendEvent(15, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.l丨liiI1
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((Player.EventListener) obj).onPlaylistMetadataChanged(this.f25808IL1Iii.f5075);
            }
        });
    }

    public void setShuffleOrder(ShuffleOrder shuffleOrder) {
        Timeline timelineLL1IL = LL1IL();
        LII liiM4646IIiI = m4646IIiI(this.f5065l1IIi1, timelineLL1IL, m4648IIi(timelineLL1IL, getCurrentMediaItemIndex(), getCurrentPosition()));
        this.f5073lL++;
        this.f5067lIII = shuffleOrder;
        this.f5064iILLL1.m4622llI11I(shuffleOrder);
        m4651LIl(liiM4646IIiI, 0, 1, false, false, 5, -9223372036854775807L, -1);
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public final Pair m4662iILLl(Timeline timeline, Timeline timeline2) {
        boolean z;
        long contentPosition = getContentPosition();
        int iM4653L1l = -1;
        if (!timeline.isEmpty() && !timeline2.isEmpty()) {
            Pair<Object, Long> periodPosition = timeline.getPeriodPosition(this.window, this.f5072il, getCurrentMediaItemIndex(), Util.msToUs(contentPosition));
            Object obj = ((Pair) Util.castNonNull(periodPosition)).first;
            if (timeline2.getIndexOfPeriod(obj) != -1) {
                return periodPosition;
            }
            Object objLiil1L1l = ExoPlayerImplInternal.Liil1L1l(this.window, this.f5072il, this.f25339iIlLiL, this.f25329I11li1, obj, timeline, timeline2);
            if (objLiil1L1l != null) {
                timeline2.getPeriodByUid(objLiil1L1l, this.f5072il);
                int i = this.f5072il.windowIndex;
                return m4648IIi(timeline2, i, timeline2.getWindow(i, this.window).getDefaultPositionMs());
            }
            return m4648IIi(timeline2, -1, -9223372036854775807L);
        }
        if (!timeline.isEmpty() && timeline2.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            iM4653L1l = m4653L1l();
        }
        if (z) {
            contentPosition = -9223372036854775807L;
        }
        return m4648IIi(timeline2, iM4653L1l, contentPosition);
    }

    public void setMediaSource(MediaSource mediaSource, boolean z) {
        setMediaSources(Collections.singletonList(mediaSource), z);
    }
}
