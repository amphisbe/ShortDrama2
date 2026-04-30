package com.google.android.exoplayer2.source.ads;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.source.CompositeMediaSource;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.MaskingMediaPeriod;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.MediaSourceFactory;
import com.google.android.exoplayer2.source.ads.AdPlaybackState;
import com.google.android.exoplayer2.source.ads.AdsLoader;
import com.google.android.exoplayer2.source.ads.AdsMediaSource;
import com.google.android.exoplayer2.ui.AdViewProvider;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class AdsMediaSource extends CompositeMediaSource<MediaSource.MediaPeriodId> {
    private static final MediaSource.MediaPeriodId CHILD_SOURCE_MEDIA_PERIOD_ID = new MediaSource.MediaPeriodId(new Object());
    private final MediaSourceFactory adMediaSourceFactory;

    @Nullable
    private AdPlaybackState adPlaybackState;
    private final DataSpec adTagDataSpec;
    private final AdViewProvider adViewProvider;
    private final Object adsId;
    private final AdsLoader adsLoader;

    @Nullable
    private I1I componentListener;
    private final MediaSource contentMediaSource;

    @Nullable
    private Timeline contentTimeline;
    private final Handler mainHandler = new Handler(Looper.getMainLooper());
    private final Timeline.Period period = new Timeline.Period();
    private IL1Iii[][] adMediaSourceHolders = new IL1Iii[0][];

    public static final class AdLoadException extends IOException {
        public static final int TYPE_AD = 0;
        public static final int TYPE_AD_GROUP = 1;
        public static final int TYPE_ALL_ADS = 2;
        public static final int TYPE_UNEXPECTED = 3;
        public final int type;

        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface Type {
        }

        public static AdLoadException createForAd(Exception exc) {
            return new AdLoadException(0, exc);
        }

        public static AdLoadException createForAdGroup(Exception exc, int i) {
            StringBuilder sb = new StringBuilder(35);
            sb.append("Failed to load ad group ");
            sb.append(i);
            return new AdLoadException(1, new IOException(sb.toString(), exc));
        }

        public static AdLoadException createForAllAds(Exception exc) {
            return new AdLoadException(2, exc);
        }

        public static AdLoadException createForUnexpected(RuntimeException runtimeException) {
            return new AdLoadException(3, runtimeException);
        }

        public RuntimeException getRuntimeExceptionForUnexpected() {
            Assertions.checkState(this.type == 3);
            return (RuntimeException) Assertions.checkNotNull(getCause());
        }

        private AdLoadException(int i, Exception exc) {
            super(exc);
            this.type = i;
        }
    }

    public final class I1I implements AdsLoader.EventListener {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Handler f25919IL1Iii = Util.createHandlerForCurrentLooper();

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public volatile boolean f25920ILil;

        public void ILil() {
            this.f25920ILil = true;
            this.f25919IL1Iii.removeCallbacksAndMessages(null);
        }

        @Override // com.google.android.exoplayer2.source.ads.AdsLoader.EventListener
        public /* synthetic */ void onAdClicked() {
            p130i1lL1l.I1I.IL1Iii(this);
        }

        @Override // com.google.android.exoplayer2.source.ads.AdsLoader.EventListener
        public /* synthetic */ void onAdTapped() {
            p130i1lL1l.I1I.m10980IL(this);
        }

        public I1I() {
        }

        public static /* synthetic */ void IL1Iii(I1I i1i, AdPlaybackState adPlaybackState) {
            if (i1i.f25920ILil) {
                return;
            }
            AdsMediaSource.this.onAdPlaybackState(adPlaybackState);
        }

        @Override // com.google.android.exoplayer2.source.ads.AdsLoader.EventListener
        public void onAdLoadError(AdLoadException adLoadException, DataSpec dataSpec) {
            if (this.f25920ILil) {
                return;
            }
            AdsMediaSource.this.createEventDispatcher(null).loadError(new LoadEventInfo(LoadEventInfo.getNewId(), dataSpec, SystemClock.elapsedRealtime()), 6, (IOException) adLoadException, true);
        }

        @Override // com.google.android.exoplayer2.source.ads.AdsLoader.EventListener
        public void onAdPlaybackState(final AdPlaybackState adPlaybackState) {
            if (this.f25920ILil) {
                return;
            }
            this.f25919IL1Iii.post(new Runnable() { // from class: i丨1lL1l.L丨1丨1丨I
                @Override // java.lang.Runnable
                public final void run() {
                    AdsMediaSource.I1I.IL1Iii(this.f16047ill, adPlaybackState);
                }
            });
        }
    }

    public final class IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public Uri f25921I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final MediaSource.MediaPeriodId f25922IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final List f25923ILil = new ArrayList();

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public Timeline f25924Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public MediaSource f5585IL;

        public IL1Iii(MediaSource.MediaPeriodId mediaPeriodId) {
            this.f25922IL1Iii = mediaPeriodId;
        }

        public MediaPeriod IL1Iii(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j) {
            MaskingMediaPeriod maskingMediaPeriod = new MaskingMediaPeriod(mediaPeriodId, allocator, j);
            this.f25923ILil.add(maskingMediaPeriod);
            MediaSource mediaSource = this.f5585IL;
            if (mediaSource != null) {
                maskingMediaPeriod.setMediaSource(mediaSource);
                maskingMediaPeriod.setPrepareListener(AdsMediaSource.this.new ILil((Uri) Assertions.checkNotNull(this.f25921I1I)));
            }
            Timeline timeline = this.f25924Ilil;
            if (timeline != null) {
                maskingMediaPeriod.createPeriod(new MediaSource.MediaPeriodId(timeline.getUidOfPeriod(0), mediaPeriodId.windowSequenceNumber));
            }
            return maskingMediaPeriod;
        }

        public long ILil() {
            Timeline timeline = this.f25924Ilil;
            if (timeline == null) {
                return -9223372036854775807L;
            }
            return timeline.getPeriod(0, AdsMediaSource.this.period).getDurationUs();
        }

        public void Ilil(MediaSource mediaSource, Uri uri) {
            this.f5585IL = mediaSource;
            this.f25921I1I = uri;
            for (int i = 0; i < this.f25923ILil.size(); i++) {
                MaskingMediaPeriod maskingMediaPeriod = (MaskingMediaPeriod) this.f25923ILil.get(i);
                maskingMediaPeriod.setMediaSource(mediaSource);
                maskingMediaPeriod.setPrepareListener(AdsMediaSource.this.new ILil(uri));
            }
            AdsMediaSource.this.prepareChildSource(this.f25922IL1Iii, mediaSource);
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public boolean m5074IL() {
            return this.f5585IL != null;
        }

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public void m5075IiL(MaskingMediaPeriod maskingMediaPeriod) {
            this.f25923ILil.remove(maskingMediaPeriod);
            maskingMediaPeriod.releasePeriod();
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public boolean m5077lLi1LL() {
            return this.f25923ILil.isEmpty();
        }

        public void I1I(Timeline timeline) {
            boolean z = true;
            if (timeline.getPeriodCount() != 1) {
                z = false;
            }
            Assertions.checkArgument(z);
            if (this.f25924Ilil == null) {
                Object uidOfPeriod = timeline.getUidOfPeriod(0);
                for (int i = 0; i < this.f25923ILil.size(); i++) {
                    MaskingMediaPeriod maskingMediaPeriod = (MaskingMediaPeriod) this.f25923ILil.get(i);
                    maskingMediaPeriod.createPeriod(new MediaSource.MediaPeriodId(uidOfPeriod, maskingMediaPeriod.id.windowSequenceNumber));
                }
            }
            this.f25924Ilil = timeline;
        }

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public void m5076iILLL1() {
            if (m5074IL()) {
                AdsMediaSource.this.releaseChildSource(this.f25922IL1Iii);
            }
        }
    }

    public final class ILil implements MaskingMediaPeriod.PrepareListener {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Uri f25925IL1Iii;

        public ILil(Uri uri) {
            this.f25925IL1Iii = uri;
        }

        @Override // com.google.android.exoplayer2.source.MaskingMediaPeriod.PrepareListener
        public void onPrepareComplete(final MediaSource.MediaPeriodId mediaPeriodId) {
            AdsMediaSource.this.mainHandler.post(new Runnable() { // from class: i丨1lL1l.I丨iL
                @Override // java.lang.Runnable
                public final void run() {
                    AdsMediaSource.ILil iLil = this.f16045ill;
                    MediaSource.MediaPeriodId mediaPeriodId2 = mediaPeriodId;
                    AdsMediaSource.this.adsLoader.handlePrepareComplete(AdsMediaSource.this, mediaPeriodId2.adGroupIndex, mediaPeriodId2.adIndexInAdGroup);
                }
            });
        }

        @Override // com.google.android.exoplayer2.source.MaskingMediaPeriod.PrepareListener
        public void onPrepareError(final MediaSource.MediaPeriodId mediaPeriodId, final IOException iOException) {
            AdsMediaSource.this.createEventDispatcher(mediaPeriodId).loadError(new LoadEventInfo(LoadEventInfo.getNewId(), new DataSpec(this.f25925IL1Iii), SystemClock.elapsedRealtime()), 6, (IOException) AdLoadException.createForAd(iOException), true);
            AdsMediaSource.this.mainHandler.post(new Runnable() { // from class: i丨1lL1l.iI丨LLL1
                @Override // java.lang.Runnable
                public final void run() {
                    AdsMediaSource.ILil iLil = this.f16050ill;
                    MediaSource.MediaPeriodId mediaPeriodId2 = mediaPeriodId;
                    AdsMediaSource.this.adsLoader.handlePrepareError(AdsMediaSource.this, mediaPeriodId2.adGroupIndex, mediaPeriodId2.adIndexInAdGroup, iOException);
                }
            });
        }
    }

    private long[][] getAdDurationsUs() {
        long[][] jArr = new long[this.adMediaSourceHolders.length][];
        int i = 0;
        while (true) {
            IL1Iii[][] iL1IiiArr = this.adMediaSourceHolders;
            if (i >= iL1IiiArr.length) {
                return jArr;
            }
            jArr[i] = new long[iL1IiiArr[i].length];
            int i2 = 0;
            while (true) {
                IL1Iii[] iL1IiiArr2 = this.adMediaSourceHolders[i];
                if (i2 < iL1IiiArr2.length) {
                    IL1Iii iL1Iii = iL1IiiArr2[i2];
                    jArr[i][i2] = iL1Iii == null ? -9223372036854775807L : iL1Iii.ILil();
                    i2++;
                }
            }
            i++;
        }
    }

    private void maybeUpdateAdMediaSources() {
        Uri uri;
        AdPlaybackState adPlaybackState = this.adPlaybackState;
        if (adPlaybackState == null) {
            return;
        }
        for (int i = 0; i < this.adMediaSourceHolders.length; i++) {
            int i2 = 0;
            while (true) {
                IL1Iii[] iL1IiiArr = this.adMediaSourceHolders[i];
                if (i2 < iL1IiiArr.length) {
                    IL1Iii iL1Iii = iL1IiiArr[i2];
                    AdPlaybackState.AdGroup adGroup = adPlaybackState.getAdGroup(i);
                    if (iL1Iii != null && !iL1Iii.m5074IL()) {
                        Uri[] uriArr = adGroup.uris;
                        if (i2 < uriArr.length && (uri = uriArr[i2]) != null) {
                            MediaItem.Builder uri2 = new MediaItem.Builder().setUri(uri);
                            MediaItem.LocalConfiguration localConfiguration = this.contentMediaSource.getMediaItem().localConfiguration;
                            if (localConfiguration != null) {
                                uri2.setDrmConfiguration(localConfiguration.drmConfiguration);
                            }
                            iL1Iii.Ilil(this.adMediaSourceFactory.createMediaSource(uri2.build()), uri);
                        }
                    }
                    i2++;
                }
            }
        }
    }

    private void maybeUpdateSourceInfo() {
        Timeline timeline = this.contentTimeline;
        AdPlaybackState adPlaybackState = this.adPlaybackState;
        if (adPlaybackState == null || timeline == null) {
            return;
        }
        if (adPlaybackState.adGroupCount == 0) {
            refreshSourceInfo(timeline);
        } else {
            this.adPlaybackState = adPlaybackState.withAdDurationsUs(getAdDurationsUs());
            refreshSourceInfo(new SinglePeriodAdTimeline(timeline, this.adPlaybackState));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onAdPlaybackState(AdPlaybackState adPlaybackState) {
        AdPlaybackState adPlaybackState2 = this.adPlaybackState;
        if (adPlaybackState2 == null) {
            IL1Iii[][] iL1IiiArr = new IL1Iii[adPlaybackState.adGroupCount][];
            this.adMediaSourceHolders = iL1IiiArr;
            Arrays.fill(iL1IiiArr, new IL1Iii[0]);
        } else {
            Assertions.checkState(adPlaybackState.adGroupCount == adPlaybackState2.adGroupCount);
        }
        this.adPlaybackState = adPlaybackState;
        maybeUpdateAdMediaSources();
        maybeUpdateSourceInfo();
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public MediaPeriod createPeriod(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j) {
        if (((AdPlaybackState) Assertions.checkNotNull(this.adPlaybackState)).adGroupCount <= 0 || !mediaPeriodId.isAd()) {
            MaskingMediaPeriod maskingMediaPeriod = new MaskingMediaPeriod(mediaPeriodId, allocator, j);
            maskingMediaPeriod.setMediaSource(this.contentMediaSource);
            maskingMediaPeriod.createPeriod(mediaPeriodId);
            return maskingMediaPeriod;
        }
        int i = mediaPeriodId.adGroupIndex;
        int i2 = mediaPeriodId.adIndexInAdGroup;
        IL1Iii[][] iL1IiiArr = this.adMediaSourceHolders;
        IL1Iii[] iL1IiiArr2 = iL1IiiArr[i];
        if (iL1IiiArr2.length <= i2) {
            iL1IiiArr[i] = (IL1Iii[]) Arrays.copyOf(iL1IiiArr2, i2 + 1);
        }
        IL1Iii iL1Iii = this.adMediaSourceHolders[i][i2];
        if (iL1Iii == null) {
            iL1Iii = new IL1Iii(mediaPeriodId);
            this.adMediaSourceHolders[i][i2] = iL1Iii;
            maybeUpdateAdMediaSources();
        }
        return iL1Iii.IL1Iii(mediaPeriodId, allocator, j);
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public MediaItem getMediaItem() {
        return this.contentMediaSource.getMediaItem();
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource
    public MediaSource.MediaPeriodId getMediaPeriodIdForChildMediaPeriodId(MediaSource.MediaPeriodId mediaPeriodId, MediaSource.MediaPeriodId mediaPeriodId2) {
        return mediaPeriodId.isAd() ? mediaPeriodId : mediaPeriodId2;
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource
    public void onChildSourceInfoRefreshed(MediaSource.MediaPeriodId mediaPeriodId, MediaSource mediaSource, Timeline timeline) {
        if (mediaPeriodId.isAd()) {
            ((IL1Iii) Assertions.checkNotNull(this.adMediaSourceHolders[mediaPeriodId.adGroupIndex][mediaPeriodId.adIndexInAdGroup])).I1I(timeline);
        } else {
            Assertions.checkArgument(timeline.getPeriodCount() == 1);
            this.contentTimeline = timeline;
        }
        maybeUpdateSourceInfo();
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public void releasePeriod(MediaPeriod mediaPeriod) {
        MaskingMediaPeriod maskingMediaPeriod = (MaskingMediaPeriod) mediaPeriod;
        MediaSource.MediaPeriodId mediaPeriodId = maskingMediaPeriod.id;
        if (!mediaPeriodId.isAd()) {
            maskingMediaPeriod.releasePeriod();
            return;
        }
        IL1Iii iL1Iii = (IL1Iii) Assertions.checkNotNull(this.adMediaSourceHolders[mediaPeriodId.adGroupIndex][mediaPeriodId.adIndexInAdGroup]);
        iL1Iii.m5075IiL(maskingMediaPeriod);
        if (iL1Iii.m5077lLi1LL()) {
            iL1Iii.m5076iILLL1();
            this.adMediaSourceHolders[mediaPeriodId.adGroupIndex][mediaPeriodId.adIndexInAdGroup] = null;
        }
    }

    public AdsMediaSource(MediaSource mediaSource, DataSpec dataSpec, Object obj, MediaSourceFactory mediaSourceFactory, AdsLoader adsLoader, AdViewProvider adViewProvider) {
        this.contentMediaSource = mediaSource;
        this.adMediaSourceFactory = mediaSourceFactory;
        this.adsLoader = adsLoader;
        this.adViewProvider = adViewProvider;
        this.adTagDataSpec = dataSpec;
        this.adsId = obj;
        adsLoader.setSupportedContentTypes(mediaSourceFactory.getSupportedTypes());
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.BaseMediaSource
    public void prepareSourceInternal(@Nullable TransferListener transferListener) {
        super.prepareSourceInternal(transferListener);
        final I1I i1i = new I1I();
        this.componentListener = i1i;
        prepareChildSource(CHILD_SOURCE_MEDIA_PERIOD_ID, this.contentMediaSource);
        this.mainHandler.post(new Runnable() { // from class: i丨1lL1l.I丨L
            @Override // java.lang.Runnable
            public final void run() {
                AdsMediaSource adsMediaSource = this.f16043ill;
                adsMediaSource.adsLoader.start(adsMediaSource, adsMediaSource.adTagDataSpec, adsMediaSource.adsId, adsMediaSource.adViewProvider, i1i);
            }
        });
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.BaseMediaSource
    public void releaseSourceInternal() {
        super.releaseSourceInternal();
        final I1I i1i = (I1I) Assertions.checkNotNull(this.componentListener);
        this.componentListener = null;
        i1i.ILil();
        this.contentTimeline = null;
        this.adPlaybackState = null;
        this.adMediaSourceHolders = new IL1Iii[0][];
        this.mainHandler.post(new Runnable() { // from class: i丨1lL1l.l丨Li1LL
            @Override // java.lang.Runnable
            public final void run() {
                AdsMediaSource adsMediaSource = this.f16052ill;
                adsMediaSource.adsLoader.stop(adsMediaSource, i1i);
            }
        });
    }
}
