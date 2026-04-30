package com.google.android.exoplayer2.transformer;

import IlILI.C1194ILl;
import IlILI.C1195il;
import IlILI.L11I;
import IlILI.Ll1;
import IlILI.llL1ii;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.google.android.exoplayer2.DefaultLoadControl;
import com.google.android.exoplayer2.DeviceInfo;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.IillIi;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.Renderer;
import com.google.android.exoplayer2.RenderersFactory;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.TracksInfo;
import com.google.android.exoplayer2.audio.AudioAttributes;
import com.google.android.exoplayer2.audio.AudioRendererEventListener;
import com.google.android.exoplayer2.extractor.DefaultExtractorsFactory;
import com.google.android.exoplayer2.li;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.MetadataOutput;
import com.google.android.exoplayer2.source.DefaultMediaSourceFactory;
import com.google.android.exoplayer2.source.MediaSourceFactory;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.text.TextOutput;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import com.google.android.exoplayer2.trackselection.TrackSelectionArray;
import com.google.android.exoplayer2.trackselection.TrackSelectionParameters;
import com.google.android.exoplayer2.transformer.FrameworkMuxer;
import com.google.android.exoplayer2.transformer.Muxer;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Clock;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.video.VideoRendererEventListener;
import com.google.android.exoplayer2.video.VideoSize;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@RequiresApi(18)
public final class TranscodingTransformer {
    public static final int PROGRESS_STATE_AVAILABLE = 1;
    public static final int PROGRESS_STATE_NO_TRANSFORMATION = 4;
    public static final int PROGRESS_STATE_UNAVAILABLE = 2;
    public static final int PROGRESS_STATE_WAITING_FOR_AVAILABILITY = 0;
    private final Clock clock;
    private final Context context;
    private Listener listener;
    private final Looper looper;
    private final MediaSourceFactory mediaSourceFactory;
    private final Muxer.Factory muxerFactory;

    @Nullable
    private com.google.android.exoplayer2.transformer.IL1Iii muxerWrapper;

    @Nullable
    private ExoPlayer player;
    private int progressState;
    private final C1195il transformation;

    public static final class Builder {

        @Nullable
        private String audioMimeType;
        private Clock clock;
        private Context context;
        private boolean flattenForSlowMotion;
        private Listener listener;
        private Looper looper;
        private MediaSourceFactory mediaSourceFactory;
        private Muxer.Factory muxerFactory;
        private String outputMimeType;
        private boolean removeAudio;
        private boolean removeVideo;

        @Nullable
        private String videoMimeType;

        public class IL1Iii implements Listener {
            @Override // com.google.android.exoplayer2.transformer.TranscodingTransformer.Listener
            public /* synthetic */ void onTransformationCompleted(MediaItem mediaItem) {
                L11I.IL1Iii(this, mediaItem);
            }

            @Override // com.google.android.exoplayer2.transformer.TranscodingTransformer.Listener
            public /* synthetic */ void onTransformationError(MediaItem mediaItem, Exception exc) {
                L11I.ILil(this, mediaItem, exc);
            }

            public IL1Iii(Builder builder) {
            }
        }

        public Builder() {
            this.muxerFactory = new FrameworkMuxer.Factory();
            this.outputMimeType = "video/mp4";
            this.listener = new IL1Iii(this);
            this.looper = Util.getCurrentOrMainLooper();
            this.clock = Clock.DEFAULT;
        }

        private void checkSampleMimeType(String str) {
            boolean zSupportsSampleMimeType = this.muxerFactory.supportsSampleMimeType(str, this.outputMimeType);
            String str2 = this.outputMimeType;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 54 + String.valueOf(str2).length());
            sb.append("Unsupported sample MIME type ");
            sb.append(str);
            sb.append(" for container MIME type ");
            sb.append(str2);
            Assertions.checkState(zSupportsSampleMimeType, sb.toString());
        }

        public TranscodingTransformer build() {
            Assertions.checkStateNotNull(this.context);
            if (this.mediaSourceFactory == null) {
                DefaultExtractorsFactory defaultExtractorsFactory = new DefaultExtractorsFactory();
                if (this.flattenForSlowMotion) {
                    defaultExtractorsFactory.setMp4ExtractorFlags(4);
                }
                this.mediaSourceFactory = new DefaultMediaSourceFactory(this.context, defaultExtractorsFactory);
            }
            boolean zSupportsOutputMimeType = this.muxerFactory.supportsOutputMimeType(this.outputMimeType);
            String strValueOf = String.valueOf(this.outputMimeType);
            Assertions.checkState(zSupportsOutputMimeType, strValueOf.length() != 0 ? "Unsupported output MIME type: ".concat(strValueOf) : new String("Unsupported output MIME type: "));
            String str = this.audioMimeType;
            if (str != null) {
                checkSampleMimeType(str);
            }
            String str2 = this.videoMimeType;
            if (str2 != null) {
                checkSampleMimeType(str2);
            }
            return new TranscodingTransformer(this.context, this.mediaSourceFactory, this.muxerFactory, new C1195il(this.removeAudio, this.removeVideo, this.flattenForSlowMotion, this.outputMimeType, this.audioMimeType, this.videoMimeType), this.listener, this.looper, this.clock);
        }

        public Builder setAudioMimeType(String str) {
            this.audioMimeType = str;
            return this;
        }

        @VisibleForTesting
        public Builder setClock(Clock clock) {
            this.clock = clock;
            return this;
        }

        public Builder setFlattenForSlowMotion(boolean z) {
            this.flattenForSlowMotion = z;
            return this;
        }

        public Builder setListener(Listener listener) {
            this.listener = listener;
            return this;
        }

        public Builder setLooper(Looper looper) {
            this.looper = looper;
            return this;
        }

        public Builder setMediaSourceFactory(MediaSourceFactory mediaSourceFactory) {
            this.mediaSourceFactory = mediaSourceFactory;
            return this;
        }

        @VisibleForTesting
        public Builder setMuxerFactory(Muxer.Factory factory) {
            this.muxerFactory = factory;
            return this;
        }

        public Builder setOutputMimeType(String str) {
            this.outputMimeType = str;
            return this;
        }

        public Builder setRemoveAudio(boolean z) {
            this.removeAudio = z;
            return this;
        }

        public Builder setRemoveVideo(boolean z) {
            this.removeVideo = z;
            return this;
        }

        public Builder setVideoMimeType(String str) {
            this.videoMimeType = str;
            return this;
        }

        public Builder setContext(Context context) {
            this.context = context.getApplicationContext();
            return this;
        }

        private Builder(TranscodingTransformer transcodingTransformer) {
            this.context = transcodingTransformer.context;
            this.mediaSourceFactory = transcodingTransformer.mediaSourceFactory;
            this.muxerFactory = transcodingTransformer.muxerFactory;
            this.removeAudio = transcodingTransformer.transformation.f21752IL1Iii;
            this.removeVideo = transcodingTransformer.transformation.f21753ILil;
            this.flattenForSlowMotion = transcodingTransformer.transformation.f21751I1I;
            this.outputMimeType = transcodingTransformer.transformation.f578IL;
            this.audioMimeType = transcodingTransformer.transformation.f21754Ilil;
            this.videoMimeType = transcodingTransformer.transformation.f579lLi1LL;
            this.listener = transcodingTransformer.listener;
            this.looper = transcodingTransformer.looper;
            this.clock = transcodingTransformer.clock;
        }
    }

    public static final class I1I implements RenderersFactory {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final C1194ILl f26240I1I = new C1194ILl();

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Context f26241IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final com.google.android.exoplayer2.transformer.IL1Iii f26242ILil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final C1195il f6011IL;

        @Override // com.google.android.exoplayer2.RenderersFactory
        public Renderer[] createRenderers(Handler handler, VideoRendererEventListener videoRendererEventListener, AudioRendererEventListener audioRendererEventListener, TextOutput textOutput, MetadataOutput metadataOutput) {
            C1195il c1195il = this.f6011IL;
            boolean z = c1195il.f21752IL1Iii;
            char c = 1;
            Renderer[] rendererArr = new Renderer[(z || c1195il.f21753ILil) ? 1 : 2];
            if (z) {
                c = 0;
            } else {
                rendererArr[0] = new Ll1(this.f26242ILil, this.f26240I1I, c1195il);
            }
            if (!this.f6011IL.f21753ILil) {
                rendererArr[c] = new llL1ii(this.f26241IL1Iii, this.f26242ILil, this.f26240I1I, this.f6011IL);
            }
            return rendererArr;
        }

        public I1I(Context context, com.google.android.exoplayer2.transformer.IL1Iii iL1Iii, C1195il c1195il) {
            this.f26241IL1Iii = context;
            this.f26242ILil = iL1Iii;
            this.f6011IL = c1195il;
        }
    }

    public final class ILil implements Player.Listener {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final MediaItem f6013ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final com.google.android.exoplayer2.transformer.IL1Iii f6014;

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onAudioAttributesChanged(AudioAttributes audioAttributes) {
            IillIi.IL1Iii(this, audioAttributes);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onAudioSessionIdChanged(int i) {
            IillIi.ILil(this, i);
        }

        @Override // com.google.android.exoplayer2.Player.Listener, com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onAvailableCommandsChanged(Player.Commands commands) {
            IillIi.I1I(this, commands);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onCues(List list) {
            IillIi.m5503IL(this, list);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onDeviceInfoChanged(DeviceInfo deviceInfo) {
            IillIi.Ilil(this, deviceInfo);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onDeviceVolumeChanged(int i, boolean z) {
            IillIi.m5514lLi1LL(this, i, z);
        }

        @Override // com.google.android.exoplayer2.Player.Listener, com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onEvents(Player player, Player.Events events) {
            IillIi.m5509iILLL1(this, player, events);
        }

        @Override // com.google.android.exoplayer2.Player.Listener, com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onIsLoadingChanged(boolean z) {
            IillIi.m5504IiL(this, z);
        }

        @Override // com.google.android.exoplayer2.Player.Listener, com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onIsPlayingChanged(boolean z) {
            IillIi.m5507L11I(this, z);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onLoadingChanged(boolean z) {
            li.Ilil(this, z);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onMaxSeekToPreviousPositionChanged(long j) {
            li.m4977lLi1LL(this, j);
        }

        @Override // com.google.android.exoplayer2.Player.Listener, com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onMediaItemTransition(MediaItem mediaItem, int i) {
            IillIi.m5515il(this, mediaItem, i);
        }

        @Override // com.google.android.exoplayer2.Player.Listener, com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onMediaMetadataChanged(MediaMetadata mediaMetadata) {
            IillIi.ILL(this, mediaMetadata);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onMetadata(Metadata metadata) {
            IillIi.m5506Ll1(this, metadata);
        }

        @Override // com.google.android.exoplayer2.Player.Listener, com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onPlayWhenReadyChanged(boolean z, int i) {
            IillIi.m5510lIiI(this, z, i);
        }

        @Override // com.google.android.exoplayer2.Player.Listener, com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {
            IillIi.m5502ILl(this, playbackParameters);
        }

        @Override // com.google.android.exoplayer2.Player.Listener, com.google.android.exoplayer2.Player.EventListener
        public void onPlaybackStateChanged(int i) {
            if (i == 4) {
                IL1Iii(null);
            }
        }

        @Override // com.google.android.exoplayer2.Player.Listener, com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onPlaybackSuppressionReasonChanged(int i) {
            IillIi.LlLI1(this, i);
        }

        @Override // com.google.android.exoplayer2.Player.Listener, com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onPlayerErrorChanged(PlaybackException playbackException) {
            IillIi.m5512lIlii(this, playbackException);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onPlayerStateChanged(boolean z, int i) {
            li.Lil(this, z, i);
        }

        @Override // com.google.android.exoplayer2.Player.Listener, com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onPlaylistMetadataChanged(MediaMetadata mediaMetadata) {
            IillIi.iIi1(this, mediaMetadata);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onPositionDiscontinuity(int i) {
            li.m4976llL1ii(this, i);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onRenderedFirstFrame() {
            IillIi.I11li1(this);
        }

        @Override // com.google.android.exoplayer2.Player.Listener, com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onRepeatModeChanged(int i) {
            IillIi.m5516lL(this, i);
        }

        @Override // com.google.android.exoplayer2.Player.Listener, com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onSeekBackIncrementChanged(long j) {
            IillIi.I11L(this, j);
        }

        @Override // com.google.android.exoplayer2.Player.Listener, com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onSeekForwardIncrementChanged(long j) {
            IillIi.llliI(this, j);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onSeekProcessed() {
            li.m4979lL(this);
        }

        @Override // com.google.android.exoplayer2.Player.Listener, com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onShuffleModeEnabledChanged(boolean z) {
            IillIi.m5517l(this, z);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onSkipSilenceEnabledChanged(boolean z) {
            IillIi.m55191(this, z);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onSurfaceSizeChanged(int i, int i2) {
            IillIi.m5508LlLLL(this, i, i2);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onTrackSelectionParametersChanged(TrackSelectionParameters trackSelectionParameters) {
            li.m4980l(this, trackSelectionParameters);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onTracksChanged(TrackGroupArray trackGroupArray, TrackSelectionArray trackSelectionArray) {
            li.m49811(this, trackGroupArray, trackSelectionArray);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onVideoSizeChanged(VideoSize videoSize) {
            IillIi.m5505L111(this, videoSize);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onVolumeChanged(float f) {
            IillIi.m5518LLlI1(this, f);
        }

        public ILil(MediaItem mediaItem, com.google.android.exoplayer2.transformer.IL1Iii iL1Iii) {
            this.f6013ill = mediaItem;
            this.f6014 = iL1Iii;
        }

        public final void IL1Iii(Exception exc) {
            try {
                TranscodingTransformer.this.releaseResources(false);
            } catch (IllegalStateException e) {
                if (exc == null) {
                    exc = e;
                }
            }
            if (exc == null) {
                TranscodingTransformer.this.listener.onTransformationCompleted(this.f6013ill);
            } else {
                TranscodingTransformer.this.listener.onTransformationError(this.f6013ill, exc);
            }
        }

        @Override // com.google.android.exoplayer2.Player.Listener, com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onPositionDiscontinuity(Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i) {
            IillIi.iIlLiL(this, positionInfo, positionInfo2, i);
        }

        @Override // com.google.android.exoplayer2.Player.Listener, com.google.android.exoplayer2.Player.EventListener
        public void onTimelineChanged(Timeline timeline, int i) {
            if (TranscodingTransformer.this.progressState != 0) {
                return;
            }
            Timeline.Window window = new Timeline.Window();
            timeline.getWindow(0, window);
            if (window.isPlaceholder) {
                return;
            }
            long j = window.durationUs;
            TranscodingTransformer.this.progressState = (j <= 0 || j == -9223372036854775807L) ? 2 : 1;
            ((ExoPlayer) Assertions.checkNotNull(TranscodingTransformer.this.player)).play();
        }

        @Override // com.google.android.exoplayer2.Player.Listener, com.google.android.exoplayer2.Player.EventListener
        public void onTracksInfoChanged(TracksInfo tracksInfo) {
            if (this.f6014.m5387IL() == 0) {
                IL1Iii(new IllegalStateException("The output does not contain any tracks. Check that at least one of the input sample formats is supported."));
            }
        }

        @Override // com.google.android.exoplayer2.Player.Listener, com.google.android.exoplayer2.Player.EventListener
        public void onPlayerError(PlaybackException playbackException) {
            IL1Iii(playbackException);
        }
    }

    public interface Listener {
        void onTransformationCompleted(MediaItem mediaItem);

        void onTransformationError(MediaItem mediaItem, Exception exc);
    }

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface ProgressState {
    }

    public void cancel() {
        releaseResources(true);
    }

    public void startTransformation(MediaItem mediaItem, String str) throws IOException {
        startTransformation(mediaItem, this.muxerFactory.create(str, this.transformation.f578IL));
    }

    private TranscodingTransformer(Context context, MediaSourceFactory mediaSourceFactory, Muxer.Factory factory, C1195il c1195il, Listener listener, Looper looper, Clock clock) {
        Assertions.checkState((c1195il.f21752IL1Iii && c1195il.f21753ILil) ? false : true, "Audio and video cannot both be removed.");
        this.context = context;
        this.mediaSourceFactory = mediaSourceFactory;
        this.muxerFactory = factory;
        this.transformation = c1195il;
        this.listener = listener;
        this.looper = looper;
        this.clock = clock;
        this.progressState = 4;
    }

    public Builder buildUpon() {
        return new Builder();
    }

    public Looper getApplicationLooper() {
        return this.looper;
    }

    @RequiresApi(26)
    public void startTransformation(MediaItem mediaItem, ParcelFileDescriptor parcelFileDescriptor) throws IOException {
        startTransformation(mediaItem, this.muxerFactory.create(parcelFileDescriptor, this.transformation.f578IL));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void releaseResources(boolean z) {
        verifyApplicationThread();
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            exoPlayer.release();
            this.player = null;
        }
        com.google.android.exoplayer2.transformer.IL1Iii iL1Iii = this.muxerWrapper;
        if (iL1Iii != null) {
            iL1Iii.m5390lLi1LL(z);
            this.muxerWrapper = null;
        }
        this.progressState = 4;
    }

    private void verifyApplicationThread() {
        if (Looper.myLooper() == this.looper) {
        } else {
            throw new IllegalStateException("Transcoding Transformer is accessed on the wrong thread.");
        }
    }

    public int getProgress(ProgressHolder progressHolder) {
        verifyApplicationThread();
        if (this.progressState == 1) {
            Player player = (Player) Assertions.checkNotNull(this.player);
            progressHolder.progress = Math.min((int) ((player.getCurrentPosition() * 100) / player.getDuration()), 99);
        }
        return this.progressState;
    }

    public void setListener(Listener listener) {
        verifyApplicationThread();
        this.listener = listener;
    }

    private void startTransformation(MediaItem mediaItem, Muxer muxer) {
        verifyApplicationThread();
        if (this.player == null) {
            com.google.android.exoplayer2.transformer.IL1Iii iL1Iii = new com.google.android.exoplayer2.transformer.IL1Iii(muxer, this.muxerFactory, this.transformation.f578IL);
            this.muxerWrapper = iL1Iii;
            DefaultTrackSelector defaultTrackSelector = new DefaultTrackSelector(this.context);
            defaultTrackSelector.setParameters(new DefaultTrackSelector.ParametersBuilder(this.context).setForceHighestSupportedBitrate(true).build());
            DefaultLoadControl defaultLoadControlBuild = new DefaultLoadControl.Builder().setBufferDurationsMs(50000, 50000, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, 500).build();
            Context context = this.context;
            ExoPlayer exoPlayerBuild = new ExoPlayer.Builder(context, new I1I(context, iL1Iii, this.transformation)).setMediaSourceFactory(this.mediaSourceFactory).setTrackSelector(defaultTrackSelector).setLoadControl(defaultLoadControlBuild).setLooper(this.looper).setClock(this.clock).build();
            this.player = exoPlayerBuild;
            exoPlayerBuild.setMediaItem(mediaItem);
            this.player.addListener((Player.Listener) new ILil(mediaItem, iL1Iii));
            this.player.prepare();
            this.progressState = 0;
            return;
        }
        throw new IllegalStateException("There is already a transformation in progress.");
    }
}
