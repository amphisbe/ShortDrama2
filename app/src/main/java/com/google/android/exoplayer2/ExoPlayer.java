package com.google.android.exoplayer2;

import android.content.Context;
import android.os.Looper;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.DefaultLivePlaybackSpeedControl;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.PlayerMessage;
import com.google.android.exoplayer2.analytics.AnalyticsCollector;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.audio.AudioAttributes;
import com.google.android.exoplayer2.audio.AuxEffectInfo;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.extractor.DefaultExtractorsFactory;
import com.google.android.exoplayer2.source.DefaultMediaSourceFactory;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.MediaSourceFactory;
import com.google.android.exoplayer2.source.ShuffleOrder;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import com.google.android.exoplayer2.trackselection.TrackSelector;
import com.google.android.exoplayer2.upstream.BandwidthMeter;
import com.google.android.exoplayer2.upstream.DefaultBandwidthMeter;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Clock;
import com.google.android.exoplayer2.util.PriorityTaskManager;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.video.VideoFrameMetadataListener;
import com.google.android.exoplayer2.video.VideoSize;
import com.google.android.exoplayer2.video.spherical.CameraMotionListener;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public interface ExoPlayer extends Player {
    public static final long DEFAULT_DETACH_SURFACE_TIMEOUT_MS = 2000;
    public static final long DEFAULT_RELEASE_TIMEOUT_MS = 500;

    @Deprecated
    public interface AudioComponent {
        @Deprecated
        void clearAuxEffectInfo();

        @Deprecated
        AudioAttributes getAudioAttributes();

        @Deprecated
        int getAudioSessionId();

        @Deprecated
        boolean getSkipSilenceEnabled();

        @Deprecated
        float getVolume();

        @Deprecated
        void setAudioAttributes(AudioAttributes audioAttributes, boolean z);

        @Deprecated
        void setAudioSessionId(int i);

        @Deprecated
        void setAuxEffectInfo(AuxEffectInfo auxEffectInfo);

        @Deprecated
        void setSkipSilenceEnabled(boolean z);

        @Deprecated
        void setVolume(float f);
    }

    public interface AudioOffloadListener {
        void onExperimentalOffloadSchedulingEnabledChanged(boolean z);

        void onExperimentalSleepingForOffloadChanged(boolean z);
    }

    public static final class Builder {
        p016IiL.lL analyticsCollectorSupplier;
        AudioAttributes audioAttributes;
        p016IiL.lL bandwidthMeterSupplier;
        boolean buildCalled;
        Clock clock;
        final Context context;
        long detachSurfaceTimeoutMs;
        long foregroundModeTimeoutMs;
        boolean handleAudioBecomingNoisy;
        boolean handleAudioFocus;
        LivePlaybackSpeedControl livePlaybackSpeedControl;
        p016IiL.lL loadControlSupplier;
        Looper looper;
        p016IiL.lL mediaSourceFactorySupplier;
        boolean pauseAtEndOfMediaItems;

        @Nullable
        PriorityTaskManager priorityTaskManager;
        long releaseTimeoutMs;
        p016IiL.lL renderersFactorySupplier;
        long seekBackIncrementMs;
        long seekForwardIncrementMs;
        SeekParameters seekParameters;
        boolean skipSilenceEnabled;
        p016IiL.lL trackSelectorSupplier;
        boolean useLazyPreparation;
        int videoChangeFrameRateStrategy;
        int videoScalingMode;
        int wakeMode;

        public Builder(final Context context) {
            this(context, new p016IiL.lL() { // from class: com.google.android.exoplayer2.I11li1
                @Override // p016IiL.lL
                public final Object get() {
                    return ExoPlayer.Builder.I1I(context);
                }
            }, new p016IiL.lL() { // from class: com.google.android.exoplayer2.丨丨丨1丨
                @Override // p016IiL.lL
                public final Object get() {
                    return ExoPlayer.Builder.m4555il(context);
                }
            });
        }

        public static /* synthetic */ AnalyticsCollector I11L(AnalyticsCollector analyticsCollector) {
            return analyticsCollector;
        }

        public static /* synthetic */ RenderersFactory I11li1(RenderersFactory renderersFactory) {
            return renderersFactory;
        }

        public static /* synthetic */ LoadControl IL1Iii(LoadControl loadControl) {
            return loadControl;
        }

        public static /* synthetic */ AnalyticsCollector ILL(AnalyticsCollector analyticsCollector) {
            return analyticsCollector;
        }

        public static /* synthetic */ TrackSelector ILil(TrackSelector trackSelector) {
            return trackSelector;
        }

        /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
        public static /* synthetic */ MediaSourceFactory m4545ILl(MediaSourceFactory mediaSourceFactory) {
            return mediaSourceFactory;
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public static /* synthetic */ MediaSourceFactory m4546IL(MediaSourceFactory mediaSourceFactory) {
            return mediaSourceFactory;
        }

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public static /* synthetic */ RenderersFactory m4547IiL(RenderersFactory renderersFactory) {
            return renderersFactory;
        }

        public static /* synthetic */ TrackSelector Lil(TrackSelector trackSelector) {
            return trackSelector;
        }

        public static /* synthetic */ MediaSourceFactory LlLI1(MediaSourceFactory mediaSourceFactory) {
            return mediaSourceFactory;
        }

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public static /* synthetic */ BandwidthMeter m4549L11I(BandwidthMeter bandwidthMeter) {
            return bandwidthMeter;
        }

        public static /* synthetic */ BandwidthMeter iIi1(BandwidthMeter bandwidthMeter) {
            return bandwidthMeter;
        }

        public static /* synthetic */ LoadControl iIlLiL(LoadControl loadControl) {
            return loadControl;
        }

        /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
        public static /* synthetic */ RenderersFactory m4552lIlii(RenderersFactory renderersFactory) {
            return renderersFactory;
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public static /* synthetic */ RenderersFactory m4554lLi1LL(RenderersFactory renderersFactory) {
            return renderersFactory;
        }

        /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
        public static /* synthetic */ MediaSourceFactory m4556lL(MediaSourceFactory mediaSourceFactory) {
            return mediaSourceFactory;
        }

        public Builder(final Context context, final RenderersFactory renderersFactory) {
            this(context, new p016IiL.lL() { // from class: com.google.android.exoplayer2.ll丨L1ii
                @Override // p016IiL.lL
                public final Object get() {
                    return ExoPlayer.Builder.m4547IiL(renderersFactory);
                }
            }, new p016IiL.lL() { // from class: com.google.android.exoplayer2.lI丨lii
                @Override // p016IiL.lL
                public final Object get() {
                    return ExoPlayer.Builder.Ilil(context);
                }
            });
        }

        public static /* synthetic */ RenderersFactory I1I(Context context) {
            return new DefaultRenderersFactory(context);
        }

        public static /* synthetic */ MediaSourceFactory Ilil(Context context) {
            return new DefaultMediaSourceFactory(context, new DefaultExtractorsFactory());
        }

        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
        public static /* synthetic */ RenderersFactory m4548Ll1(Context context) {
            return new DefaultRenderersFactory(context);
        }

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public static /* synthetic */ AnalyticsCollector m4550iILLL1(Builder builder) {
            return new AnalyticsCollector((Clock) Assertions.checkNotNull(builder.clock));
        }

        /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
        public static /* synthetic */ TrackSelector m4553llL1ii(Context context) {
            return new DefaultTrackSelector(context);
        }

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public static /* synthetic */ MediaSourceFactory m4555il(Context context) {
            return new DefaultMediaSourceFactory(context, new DefaultExtractorsFactory());
        }

        public SimpleExoPlayer buildSimpleExoPlayer() {
            Assertions.checkState(!this.buildCalled);
            this.buildCalled = true;
            return new SimpleExoPlayer(this);
        }

        public Builder experimentalSetForegroundModeTimeoutMs(long j) {
            Assertions.checkState(!this.buildCalled);
            this.foregroundModeTimeoutMs = j;
            return this;
        }

        public Builder setAnalyticsCollector(final AnalyticsCollector analyticsCollector) {
            Assertions.checkState(!this.buildCalled);
            this.analyticsCollectorSupplier = new p016IiL.lL() { // from class: com.google.android.exoplayer2.llliI
                @Override // p016IiL.lL
                public final Object get() {
                    return ExoPlayer.Builder.ILL(analyticsCollector);
                }
            };
            return this;
        }

        public Builder setAudioAttributes(AudioAttributes audioAttributes, boolean z) {
            Assertions.checkState(!this.buildCalled);
            this.audioAttributes = audioAttributes;
            this.handleAudioFocus = z;
            return this;
        }

        public Builder setBandwidthMeter(final BandwidthMeter bandwidthMeter) {
            Assertions.checkState(!this.buildCalled);
            this.bandwidthMeterSupplier = new p016IiL.lL() { // from class: com.google.android.exoplayer2.丨丨LLlI1
                @Override // p016IiL.lL
                public final Object get() {
                    return ExoPlayer.Builder.m4549L11I(bandwidthMeter);
                }
            };
            return this;
        }

        @VisibleForTesting
        public Builder setClock(Clock clock) {
            Assertions.checkState(!this.buildCalled);
            this.clock = clock;
            return this;
        }

        public Builder setDetachSurfaceTimeoutMs(long j) {
            Assertions.checkState(!this.buildCalled);
            this.detachSurfaceTimeoutMs = j;
            return this;
        }

        public Builder setHandleAudioBecomingNoisy(boolean z) {
            Assertions.checkState(!this.buildCalled);
            this.handleAudioBecomingNoisy = z;
            return this;
        }

        public Builder setLivePlaybackSpeedControl(LivePlaybackSpeedControl livePlaybackSpeedControl) {
            Assertions.checkState(!this.buildCalled);
            this.livePlaybackSpeedControl = livePlaybackSpeedControl;
            return this;
        }

        public Builder setLoadControl(final LoadControl loadControl) {
            Assertions.checkState(!this.buildCalled);
            this.loadControlSupplier = new p016IiL.lL() { // from class: com.google.android.exoplayer2.丨il
                @Override // p016IiL.lL
                public final Object get() {
                    return ExoPlayer.Builder.iIlLiL(loadControl);
                }
            };
            return this;
        }

        public Builder setLooper(Looper looper) {
            Assertions.checkState(!this.buildCalled);
            this.looper = looper;
            return this;
        }

        public Builder setMediaSourceFactory(final MediaSourceFactory mediaSourceFactory) {
            Assertions.checkState(!this.buildCalled);
            this.mediaSourceFactorySupplier = new p016IiL.lL() { // from class: com.google.android.exoplayer2.I11L
                @Override // p016IiL.lL
                public final Object get() {
                    return ExoPlayer.Builder.m4556lL(mediaSourceFactory);
                }
            };
            return this;
        }

        public Builder setPauseAtEndOfMediaItems(boolean z) {
            Assertions.checkState(!this.buildCalled);
            this.pauseAtEndOfMediaItems = z;
            return this;
        }

        public Builder setPriorityTaskManager(@Nullable PriorityTaskManager priorityTaskManager) {
            Assertions.checkState(!this.buildCalled);
            this.priorityTaskManager = priorityTaskManager;
            return this;
        }

        public Builder setReleaseTimeoutMs(long j) {
            Assertions.checkState(!this.buildCalled);
            this.releaseTimeoutMs = j;
            return this;
        }

        public Builder setRenderersFactory(final RenderersFactory renderersFactory) {
            Assertions.checkState(!this.buildCalled);
            this.renderersFactorySupplier = new p016IiL.lL() { // from class: com.google.android.exoplayer2.丨l丨
                @Override // p016IiL.lL
                public final Object get() {
                    return ExoPlayer.Builder.m4554lLi1LL(renderersFactory);
                }
            };
            return this;
        }

        public Builder setSeekBackIncrementMs(@IntRange(from = 1) long j) {
            Assertions.checkArgument(j > 0);
            Assertions.checkState(!this.buildCalled);
            this.seekBackIncrementMs = j;
            return this;
        }

        public Builder setSeekForwardIncrementMs(@IntRange(from = 1) long j) {
            Assertions.checkArgument(j > 0);
            Assertions.checkState(!this.buildCalled);
            this.seekForwardIncrementMs = j;
            return this;
        }

        public Builder setSeekParameters(SeekParameters seekParameters) {
            Assertions.checkState(!this.buildCalled);
            this.seekParameters = seekParameters;
            return this;
        }

        public Builder setSkipSilenceEnabled(boolean z) {
            Assertions.checkState(!this.buildCalled);
            this.skipSilenceEnabled = z;
            return this;
        }

        public Builder setTrackSelector(final TrackSelector trackSelector) {
            Assertions.checkState(!this.buildCalled);
            this.trackSelectorSupplier = new p016IiL.lL() { // from class: com.google.android.exoplayer2.LlLI1
                @Override // p016IiL.lL
                public final Object get() {
                    return ExoPlayer.Builder.ILil(trackSelector);
                }
            };
            return this;
        }

        public Builder setUseLazyPreparation(boolean z) {
            Assertions.checkState(!this.buildCalled);
            this.useLazyPreparation = z;
            return this;
        }

        public Builder setVideoChangeFrameRateStrategy(int i) {
            Assertions.checkState(!this.buildCalled);
            this.videoChangeFrameRateStrategy = i;
            return this;
        }

        public Builder setVideoScalingMode(int i) {
            Assertions.checkState(!this.buildCalled);
            this.videoScalingMode = i;
            return this;
        }

        public Builder setWakeMode(int i) {
            Assertions.checkState(!this.buildCalled);
            this.wakeMode = i;
            return this;
        }

        public Builder(final Context context, final MediaSourceFactory mediaSourceFactory) {
            this(context, new p016IiL.lL() { // from class: com.google.android.exoplayer2.L丨lLLL
                @Override // p016IiL.lL
                public final Object get() {
                    return ExoPlayer.Builder.m4548Ll1(context);
                }
            }, new p016IiL.lL() { // from class: com.google.android.exoplayer2.lI丨II
                @Override // p016IiL.lL
                public final Object get() {
                    return ExoPlayer.Builder.m4545ILl(mediaSourceFactory);
                }
            });
        }

        public ExoPlayer build() {
            return buildSimpleExoPlayer();
        }

        public Builder(Context context, final RenderersFactory renderersFactory, final MediaSourceFactory mediaSourceFactory) {
            this(context, new p016IiL.lL() { // from class: com.google.android.exoplayer2.LL1IL
                @Override // p016IiL.lL
                public final Object get() {
                    return ExoPlayer.Builder.I11li1(renderersFactory);
                }
            }, new p016IiL.lL() { // from class: com.google.android.exoplayer2.L11丨丨丨1
                @Override // p016IiL.lL
                public final Object get() {
                    return ExoPlayer.Builder.m4546IL(mediaSourceFactory);
                }
            });
        }

        public Builder(Context context, final RenderersFactory renderersFactory, final MediaSourceFactory mediaSourceFactory, final TrackSelector trackSelector, final LoadControl loadControl, final BandwidthMeter bandwidthMeter, final AnalyticsCollector analyticsCollector) {
            this(context, new p016IiL.lL() { // from class: com.google.android.exoplayer2.丨丨
                @Override // p016IiL.lL
                public final Object get() {
                    return ExoPlayer.Builder.m4552lIlii(renderersFactory);
                }
            }, new p016IiL.lL() { // from class: com.google.android.exoplayer2.llI
                @Override // p016IiL.lL
                public final Object get() {
                    return ExoPlayer.Builder.LlLI1(mediaSourceFactory);
                }
            }, new p016IiL.lL() { // from class: com.google.android.exoplayer2.ILL
                @Override // p016IiL.lL
                public final Object get() {
                    return ExoPlayer.Builder.Lil(trackSelector);
                }
            }, new p016IiL.lL() { // from class: com.google.android.exoplayer2.Ll丨1
                @Override // p016IiL.lL
                public final Object get() {
                    return ExoPlayer.Builder.IL1Iii(loadControl);
                }
            }, new p016IiL.lL() { // from class: com.google.android.exoplayer2.lIi丨I
                @Override // p016IiL.lL
                public final Object get() {
                    return ExoPlayer.Builder.iIi1(bandwidthMeter);
                }
            }, new p016IiL.lL() { // from class: com.google.android.exoplayer2.IL丨丨l
                @Override // p016IiL.lL
                public final Object get() {
                    return ExoPlayer.Builder.I11L(analyticsCollector);
                }
            });
        }

        private Builder(final Context context, p016IiL.lL lLVar, p016IiL.lL lLVar2) {
            this(context, lLVar, lLVar2, new p016IiL.lL() { // from class: com.google.android.exoplayer2.iIi1
                @Override // p016IiL.lL
                public final Object get() {
                    return ExoPlayer.Builder.m4553llL1ii(context);
                }
            }, new p016IiL.lL() { // from class: com.google.android.exoplayer2.iIlLiL
                @Override // p016IiL.lL
                public final Object get() {
                    return new DefaultLoadControl();
                }
            }, new p016IiL.lL() { // from class: com.google.android.exoplayer2.丨lL
                @Override // p016IiL.lL
                public final Object get() {
                    return DefaultBandwidthMeter.getSingletonInstance(context);
                }
            }, (p016IiL.lL) null);
        }

        private Builder(Context context, p016IiL.lL lLVar, p016IiL.lL lLVar2, p016IiL.lL lLVar3, p016IiL.lL lLVar4, p016IiL.lL lLVar5, @Nullable p016IiL.lL lLVar6) {
            this.context = context;
            this.renderersFactorySupplier = lLVar;
            this.mediaSourceFactorySupplier = lLVar2;
            this.trackSelectorSupplier = lLVar3;
            this.loadControlSupplier = lLVar4;
            this.bandwidthMeterSupplier = lLVar5;
            this.analyticsCollectorSupplier = lLVar6 == null ? new p016IiL.lL() { // from class: com.google.android.exoplayer2.Lil
                @Override // p016IiL.lL
                public final Object get() {
                    return ExoPlayer.Builder.m4550iILLL1(this.f5100ill);
                }
            } : lLVar6;
            this.looper = Util.getCurrentOrMainLooper();
            this.audioAttributes = AudioAttributes.DEFAULT;
            this.wakeMode = 0;
            this.videoScalingMode = 1;
            this.videoChangeFrameRateStrategy = 0;
            this.useLazyPreparation = true;
            this.seekParameters = SeekParameters.DEFAULT;
            this.seekBackIncrementMs = 5000L;
            this.seekForwardIncrementMs = 15000L;
            this.livePlaybackSpeedControl = new DefaultLivePlaybackSpeedControl.Builder().build();
            this.clock = Clock.DEFAULT;
            this.releaseTimeoutMs = 500L;
            this.detachSurfaceTimeoutMs = 2000L;
        }
    }

    @Deprecated
    public interface DeviceComponent {
        @Deprecated
        void decreaseDeviceVolume();

        @Deprecated
        DeviceInfo getDeviceInfo();

        @Deprecated
        int getDeviceVolume();

        @Deprecated
        void increaseDeviceVolume();

        @Deprecated
        boolean isDeviceMuted();

        @Deprecated
        void setDeviceMuted(boolean z);

        @Deprecated
        void setDeviceVolume(int i);
    }

    @Deprecated
    public interface TextComponent {
        @Deprecated
        List<Cue> getCurrentCues();
    }

    @Deprecated
    public interface VideoComponent {
        @Deprecated
        void clearCameraMotionListener(CameraMotionListener cameraMotionListener);

        @Deprecated
        void clearVideoFrameMetadataListener(VideoFrameMetadataListener videoFrameMetadataListener);

        @Deprecated
        void clearVideoSurface();

        @Deprecated
        void clearVideoSurface(@Nullable Surface surface);

        @Deprecated
        void clearVideoSurfaceHolder(@Nullable SurfaceHolder surfaceHolder);

        @Deprecated
        void clearVideoSurfaceView(@Nullable SurfaceView surfaceView);

        @Deprecated
        void clearVideoTextureView(@Nullable TextureView textureView);

        @Deprecated
        int getVideoChangeFrameRateStrategy();

        @Deprecated
        int getVideoScalingMode();

        @Deprecated
        VideoSize getVideoSize();

        @Deprecated
        void setCameraMotionListener(CameraMotionListener cameraMotionListener);

        @Deprecated
        void setVideoChangeFrameRateStrategy(int i);

        @Deprecated
        void setVideoFrameMetadataListener(VideoFrameMetadataListener videoFrameMetadataListener);

        @Deprecated
        void setVideoScalingMode(int i);

        @Deprecated
        void setVideoSurface(@Nullable Surface surface);

        @Deprecated
        void setVideoSurfaceHolder(@Nullable SurfaceHolder surfaceHolder);

        @Deprecated
        void setVideoSurfaceView(@Nullable SurfaceView surfaceView);

        @Deprecated
        void setVideoTextureView(@Nullable TextureView textureView);
    }

    void addAnalyticsListener(AnalyticsListener analyticsListener);

    void addAudioOffloadListener(AudioOffloadListener audioOffloadListener);

    @Deprecated
    void addListener(Player.EventListener eventListener);

    void addMediaSource(int i, MediaSource mediaSource);

    void addMediaSource(MediaSource mediaSource);

    void addMediaSources(int i, List<MediaSource> list);

    void addMediaSources(List<MediaSource> list);

    void clearAuxEffectInfo();

    void clearCameraMotionListener(CameraMotionListener cameraMotionListener);

    void clearVideoFrameMetadataListener(VideoFrameMetadataListener videoFrameMetadataListener);

    PlayerMessage createMessage(PlayerMessage.Target target);

    boolean experimentalIsSleepingForOffload();

    void experimentalSetOffloadSchedulingEnabled(boolean z);

    AnalyticsCollector getAnalyticsCollector();

    @Nullable
    @Deprecated
    AudioComponent getAudioComponent();

    @Nullable
    DecoderCounters getAudioDecoderCounters();

    @Nullable
    Format getAudioFormat();

    int getAudioSessionId();

    Clock getClock();

    @Nullable
    @Deprecated
    DeviceComponent getDeviceComponent();

    boolean getPauseAtEndOfMediaItems();

    Looper getPlaybackLooper();

    @Override // com.google.android.exoplayer2.Player
    @Nullable
    ExoPlaybackException getPlayerError();

    @Override // com.google.android.exoplayer2.Player
    @Nullable
    /* bridge */ /* synthetic */ PlaybackException getPlayerError();

    int getRendererCount();

    int getRendererType(int i);

    SeekParameters getSeekParameters();

    boolean getSkipSilenceEnabled();

    @Nullable
    @Deprecated
    TextComponent getTextComponent();

    @Nullable
    TrackSelector getTrackSelector();

    int getVideoChangeFrameRateStrategy();

    @Nullable
    @Deprecated
    VideoComponent getVideoComponent();

    @Nullable
    DecoderCounters getVideoDecoderCounters();

    @Nullable
    Format getVideoFormat();

    int getVideoScalingMode();

    @Deprecated
    void prepare(MediaSource mediaSource);

    @Deprecated
    void prepare(MediaSource mediaSource, boolean z, boolean z2);

    void removeAnalyticsListener(AnalyticsListener analyticsListener);

    void removeAudioOffloadListener(AudioOffloadListener audioOffloadListener);

    @Deprecated
    void removeListener(Player.EventListener eventListener);

    @Deprecated
    void retry();

    void setAudioAttributes(AudioAttributes audioAttributes, boolean z);

    void setAudioSessionId(int i);

    void setAuxEffectInfo(AuxEffectInfo auxEffectInfo);

    void setCameraMotionListener(CameraMotionListener cameraMotionListener);

    void setForegroundMode(boolean z);

    void setHandleAudioBecomingNoisy(boolean z);

    @Deprecated
    void setHandleWakeLock(boolean z);

    void setMediaSource(MediaSource mediaSource);

    void setMediaSource(MediaSource mediaSource, long j);

    void setMediaSource(MediaSource mediaSource, boolean z);

    void setMediaSources(List<MediaSource> list);

    void setMediaSources(List<MediaSource> list, int i, long j);

    void setMediaSources(List<MediaSource> list, boolean z);

    void setPauseAtEndOfMediaItems(boolean z);

    void setPriorityTaskManager(@Nullable PriorityTaskManager priorityTaskManager);

    void setSeekParameters(@Nullable SeekParameters seekParameters);

    void setShuffleOrder(ShuffleOrder shuffleOrder);

    void setSkipSilenceEnabled(boolean z);

    @Deprecated
    void setThrowsWhenUsingWrongThread(boolean z);

    void setVideoChangeFrameRateStrategy(int i);

    void setVideoFrameMetadataListener(VideoFrameMetadataListener videoFrameMetadataListener);

    void setVideoScalingMode(int i);

    void setWakeMode(int i);
}
