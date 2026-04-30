package com.google.android.exoplayer2;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.extractor.DefaultExtractorsFactory;
import com.google.android.exoplayer2.source.DefaultMediaSourceFactory;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.MediaSourceFactory;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.DefaultAllocator;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Clock;
import com.google.android.exoplayer2.util.HandlerWrapper;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class MetadataRetriever {

    public static final class ILil {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final HandlerWrapper f25383I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final MediaSourceFactory f25384IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final HandlerThread f25385ILil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final com.google.common.util.concurrent.LL1IL f5115IL;

        public final class IL1Iii implements Handler.Callback {

            /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
            public MediaPeriod f5116L11;

            /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
            public final C0366IL1Iii f5118ill = new C0366IL1Iii();

            /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
            public MediaSource f5119;

            /* JADX INFO: renamed from: com.google.android.exoplayer2.MetadataRetriever$ILil$IL1Iii$IL1Iii, reason: collision with other inner class name */
            public final class C0366IL1Iii implements MediaSource.MediaSourceCaller {

                /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
                public boolean f5120L11;

                /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
                public final C0367IL1Iii f5122ill = new C0367IL1Iii();

                /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
                public final Allocator f5123 = new DefaultAllocator(true, 65536);

                /* JADX INFO: renamed from: com.google.android.exoplayer2.MetadataRetriever$ILil$IL1Iii$IL1Iii$IL1Iii, reason: collision with other inner class name */
                public final class C0367IL1Iii implements MediaPeriod.Callback {
                    public C0367IL1Iii() {
                    }

                    @Override // com.google.android.exoplayer2.source.SequenceableLoader.Callback
                    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
                    public void onContinueLoadingRequested(MediaPeriod mediaPeriod) {
                        ILil.this.f25383I1I.obtainMessage(2).sendToTarget();
                    }

                    @Override // com.google.android.exoplayer2.source.MediaPeriod.Callback
                    public void onPrepared(MediaPeriod mediaPeriod) {
                        ILil.this.f5115IL.set(mediaPeriod.getTrackGroups());
                        ILil.this.f25383I1I.obtainMessage(3).sendToTarget();
                    }
                }

                public C0366IL1Iii() {
                }

                @Override // com.google.android.exoplayer2.source.MediaSource.MediaSourceCaller
                public void onSourceInfoRefreshed(MediaSource mediaSource, Timeline timeline) {
                    if (this.f5120L11) {
                        return;
                    }
                    this.f5120L11 = true;
                    IL1Iii.this.f5116L11 = mediaSource.createPeriod(new MediaSource.MediaPeriodId(timeline.getUidOfPeriod(0)), this.f5123, 0L);
                    IL1Iii.this.f5116L11.prepare(this.f5122ill, 0L);
                }
            }

            public IL1Iii() {
            }

            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                int i = message.what;
                if (i == 0) {
                    MediaSource mediaSourceCreateMediaSource = ILil.this.f25384IL1Iii.createMediaSource((MediaItem) message.obj);
                    this.f5119 = mediaSourceCreateMediaSource;
                    mediaSourceCreateMediaSource.prepareSource(this.f5118ill, null);
                    ILil.this.f25383I1I.sendEmptyMessage(1);
                    return true;
                }
                if (i == 1) {
                    try {
                        MediaPeriod mediaPeriod = this.f5116L11;
                        if (mediaPeriod == null) {
                            ((MediaSource) Assertions.checkNotNull(this.f5119)).maybeThrowSourceInfoRefreshError();
                        } else {
                            mediaPeriod.maybeThrowPrepareError();
                        }
                        ILil.this.f25383I1I.sendEmptyMessageDelayed(1, 100);
                    } catch (Exception e) {
                        ILil.this.f5115IL.setException(e);
                        ILil.this.f25383I1I.obtainMessage(3).sendToTarget();
                    }
                    return true;
                }
                if (i == 2) {
                    ((MediaPeriod) Assertions.checkNotNull(this.f5116L11)).continueLoading(0L);
                    return true;
                }
                if (i != 3) {
                    return false;
                }
                if (this.f5116L11 != null) {
                    ((MediaSource) Assertions.checkNotNull(this.f5119)).releasePeriod(this.f5116L11);
                }
                ((MediaSource) Assertions.checkNotNull(this.f5119)).releaseSource(this.f5118ill);
                ILil.this.f25383I1I.removeCallbacksAndMessages(null);
                ILil.this.f25385ILil.quit();
                return true;
            }
        }

        public com.google.common.util.concurrent.lL Ilil(MediaItem mediaItem) {
            this.f25383I1I.obtainMessage(0, mediaItem).sendToTarget();
            return this.f5115IL;
        }

        public ILil(MediaSourceFactory mediaSourceFactory, Clock clock) {
            this.f25384IL1Iii = mediaSourceFactory;
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:MetadataRetriever");
            this.f25385ILil = handlerThread;
            handlerThread.start();
            this.f25383I1I = clock.createHandler(handlerThread.getLooper(), new IL1Iii());
            this.f5115IL = com.google.common.util.concurrent.LL1IL.m6407ILl();
        }
    }

    public static com.google.common.util.concurrent.lL retrieveMetadata(Context context, MediaItem mediaItem) {
        return retrieveMetadata(context, mediaItem, Clock.DEFAULT);
    }

    public static com.google.common.util.concurrent.lL retrieveMetadata(MediaSourceFactory mediaSourceFactory, MediaItem mediaItem) {
        return retrieveMetadata(mediaSourceFactory, mediaItem, Clock.DEFAULT);
    }

    private MetadataRetriever() {
    }

    @VisibleForTesting
    public static com.google.common.util.concurrent.lL retrieveMetadata(Context context, MediaItem mediaItem, Clock clock) {
        return retrieveMetadata(new DefaultMediaSourceFactory(context, new DefaultExtractorsFactory().setMp4ExtractorFlags(6)), mediaItem, clock);
    }

    private static com.google.common.util.concurrent.lL retrieveMetadata(MediaSourceFactory mediaSourceFactory, MediaItem mediaItem, Clock clock) {
        return new ILil(mediaSourceFactory, clock).Ilil(mediaItem);
    }
}
