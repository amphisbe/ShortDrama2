package com.google.android.exoplayer2.source.ads;

import android.os.Handler;
import android.util.Pair;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import com.google.android.exoplayer2.drm.Ll1;
import com.google.android.exoplayer2.source.BaseMediaSource;
import com.google.android.exoplayer2.source.EmptySampleStream;
import com.google.android.exoplayer2.source.ForwardingTimeline;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.MediaLoadData;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.ads.AdPlaybackState;
import com.google.android.exoplayer2.source.ads.ServerSideInsertedAdsMediaSource;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.Lii1ii;
import com.google.common.collect.LllL;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class ServerSideInsertedAdsMediaSource extends BaseMediaSource implements MediaSource.MediaSourceCaller, MediaSourceEventListener, DrmSessionEventListener {

    @Nullable
    private Timeline contentTimeline;

    @Nullable
    private IL lastUsedMediaPeriod;
    private final MediaSource mediaSource;

    @Nullable
    @GuardedBy("this")
    private Handler playbackHandler;
    private final Lii1ii mediaPeriods = ArrayListMultimap.create();
    private AdPlaybackState adPlaybackState = AdPlaybackState.NONE;
    private final MediaSourceEventListener.EventDispatcher mediaSourceEventDispatcherWithoutId = createEventDispatcher(null);
    private final DrmSessionEventListener.EventDispatcher drmEventDispatcherWithoutId = createDrmEventDispatcher(null);

    public static final class IL1Iii implements MediaPeriod {

        /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
        public MediaPeriod.Callback f5588IIiI;

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final MediaSourceEventListener.EventDispatcher f5589L11;

        /* JADX INFO: renamed from: LLL, reason: collision with root package name */
        public boolean[] f25927LLL = new boolean[0];

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public final DrmSessionEventListener.EventDispatcher f5590LlIl;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final IL f5591ill;

        /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
        public long f5592lliiI1;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final MediaSource.MediaPeriodId f5593;

        @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
        public boolean continueLoading(long j) {
            return this.f5591ill.Ilil(this, j);
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod
        public void discardBuffer(long j, boolean z) {
            this.f5591ill.m5092lLi1LL(this, j, z);
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod
        public long getAdjustedSeekPositionUs(long j, SeekParameters seekParameters) {
            return this.f5591ill.m5080IiL(this, j, seekParameters);
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
        public long getBufferedPositionUs() {
            return this.f5591ill.m5084L11I(this);
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
        public long getNextLoadPositionUs() {
            return this.f5591ill.m5082Ll1(this);
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod
        public List getStreamKeys(List list) {
            return this.f5591ill.m5088lIiI(list);
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod
        public TrackGroupArray getTrackGroups() {
            return this.f5591ill.Lil();
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
        public boolean isLoading() {
            return this.f5591ill.LlLI1(this);
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod
        public void maybeThrowPrepareError() throws IOException {
            this.f5591ill.I11li1();
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod
        public void prepare(MediaPeriod.Callback callback, long j) {
            this.f5588IIiI = callback;
            this.f5591ill.m50981(this, j);
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod
        public long readDiscontinuity() {
            return this.f5591ill.m5089lIII(this);
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
        public void reevaluateBuffer(long j) {
            this.f5591ill.LL1IL(this, j);
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod
        public long seekToUs(long j) {
            return this.f5591ill.m5096(this, j);
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod
        public long selectTracks(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j) {
            if (this.f25927LLL.length == 0) {
                this.f25927LLL = new boolean[sampleStreamArr.length];
            }
            return this.f5591ill.llI(this, exoTrackSelectionArr, zArr, sampleStreamArr, zArr2, j);
        }

        public IL1Iii(IL il2, MediaSource.MediaPeriodId mediaPeriodId, MediaSourceEventListener.EventDispatcher eventDispatcher, DrmSessionEventListener.EventDispatcher eventDispatcher2) {
            this.f5591ill = il2;
            this.f5593 = mediaPeriodId;
            this.f5589L11 = eventDispatcher;
            this.f5590LlIl = eventDispatcher2;
        }
    }

    public static final class ILil implements SampleStream {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final IL1Iii f5594ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final int f5595;

        @Override // com.google.android.exoplayer2.source.SampleStream
        public boolean isReady() {
            return this.f5594ill.f5591ill.m5091llL1ii(this.f5595);
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        public void maybeThrowError() throws IOException {
            this.f5594ill.f5591ill.iIlLiL(this.f5595);
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        public int readData(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i) {
            IL1Iii iL1Iii = this.f5594ill;
            return iL1Iii.f5591ill.m5085LlLLL(iL1Iii, this.f5595, formatHolder, decoderInputBuffer, i);
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        public int skipData(long j) {
            IL1Iii iL1Iii = this.f5594ill;
            return iL1Iii.f5591ill.m5087l1IIi1(iL1Iii, this.f5595, j);
        }

        public ILil(IL1Iii iL1Iii, int i) {
            this.f5594ill = iL1Iii;
            this.f5595 = i;
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.source.ads.ServerSideInsertedAdsMediaSource$I丨L, reason: invalid class name */
    public static final class IL implements MediaPeriod.Callback {

        /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
        public IL1Iii f5597IIiI;

        /* JADX INFO: renamed from: LLL, reason: collision with root package name */
        public boolean f25928LLL;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public AdPlaybackState f5600LlIl;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final MediaPeriod f5602ill;

        /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
        public boolean f5603lliiI1;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final List f5604 = new ArrayList();

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final Map f5599L11 = new HashMap();

        /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
        public ExoTrackSelection[] f5601iI1iI = new ExoTrackSelection[0];

        /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
        public SampleStream[] f5596I1L11L = new SampleStream[0];

        /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
        public MediaLoadData[] f5598ILLIi = new MediaLoadData[0];

        @Override // com.google.android.exoplayer2.source.MediaPeriod.Callback
        public void onPrepared(MediaPeriod mediaPeriod) {
            this.f25928LLL = true;
            for (int i = 0; i < this.f5604.size(); i++) {
                IL1Iii iL1Iii = (IL1Iii) this.f5604.get(i);
                MediaPeriod.Callback callback = iL1Iii.f5588IIiI;
                if (callback != null) {
                    callback.onPrepared(iL1Iii);
                }
            }
        }

        public void I11li1() throws IOException {
            this.f5602ill.maybeThrowPrepareError();
        }

        public void I1I(IL1Iii iL1Iii) {
            this.f5604.add(iL1Iii);
        }

        public final long ILL(IL1Iii iL1Iii, long j) {
            if (j == Long.MIN_VALUE) {
                return Long.MIN_VALUE;
            }
            long mediaPeriodPositionUs = ServerSideInsertedAdsUtil.getMediaPeriodPositionUs(j, iL1Iii.f5593, this.f5600LlIl);
            if (mediaPeriodPositionUs >= ServerSideInsertedAdsMediaSource.getMediaPeriodEndPositionUs(iL1Iii, this.f5600LlIl)) {
                return Long.MIN_VALUE;
            }
            return mediaPeriodPositionUs;
        }

        /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
        public final long m5078ILl(IL1Iii iL1Iii, long j) {
            long j2 = iL1Iii.f5592lliiI1;
            return j < j2 ? ServerSideInsertedAdsUtil.getStreamPositionUs(j2, iL1Iii.f5593, this.f5600LlIl) - (iL1Iii.f5592lliiI1 - j) : ServerSideInsertedAdsUtil.getStreamPositionUs(j, iL1Iii.f5593, this.f5600LlIl);
        }

        public boolean Ilil(IL1Iii iL1Iii, long j) {
            IL1Iii iL1Iii2 = this.f5597IIiI;
            if (iL1Iii2 != null && !iL1Iii.equals(iL1Iii2)) {
                for (Pair pair : this.f5599L11.values()) {
                    iL1Iii2.f5589L11.loadCompleted((LoadEventInfo) pair.first, ServerSideInsertedAdsMediaSource.correctMediaLoadData(iL1Iii2, (MediaLoadData) pair.second, this.f5600LlIl));
                    iL1Iii.f5589L11.loadStarted((LoadEventInfo) pair.first, ServerSideInsertedAdsMediaSource.correctMediaLoadData(iL1Iii, (MediaLoadData) pair.second, this.f5600LlIl));
                }
            }
            this.f5597IIiI = iL1Iii;
            return this.f5602ill.continueLoading(m5078ILl(iL1Iii, j));
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public boolean m5079IL(MediaSource.MediaPeriodId mediaPeriodId, long j) {
            IL1Iii iL1Iii = (IL1Iii) LllL.m6323iILLL1(this.f5604);
            return ServerSideInsertedAdsUtil.getStreamPositionUs(j, mediaPeriodId, this.f5600LlIl) == ServerSideInsertedAdsUtil.getStreamPositionUs(ServerSideInsertedAdsMediaSource.getMediaPeriodEndPositionUs(iL1Iii, this.f5600LlIl), iL1Iii.f5593, this.f5600LlIl);
        }

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public long m5080IiL(IL1Iii iL1Iii, long j, SeekParameters seekParameters) {
            return ServerSideInsertedAdsUtil.getMediaPeriodPositionUs(this.f5602ill.getAdjustedSeekPositionUs(ServerSideInsertedAdsUtil.getStreamPositionUs(j, iL1Iii.f5593, this.f5600LlIl), seekParameters), iL1Iii.f5593, this.f5600LlIl);
        }

        /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
        public void m5081L111(MediaSource mediaSource) {
            mediaSource.releasePeriod(this.f5602ill);
        }

        public void LL1IL(IL1Iii iL1Iii, long j) {
            this.f5602ill.reevaluateBuffer(m5078ILl(iL1Iii, j));
        }

        public TrackGroupArray Lil() {
            return this.f5602ill.getTrackGroups();
        }

        public boolean LlLI1(IL1Iii iL1Iii) {
            return iL1Iii.equals(this.f5597IIiI) && this.f5602ill.isLoading();
        }

        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
        public long m5082Ll1(IL1Iii iL1Iii) {
            return ILL(iL1Iii, this.f5602ill.getNextLoadPositionUs());
        }

        /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
        public void m5083L1l(AdPlaybackState adPlaybackState) {
            this.f5600LlIl = adPlaybackState;
        }

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public long m5084L11I(IL1Iii iL1Iii) {
            return ILL(iL1Iii, this.f5602ill.getBufferedPositionUs());
        }

        /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
        public int m5085LlLLL(IL1Iii iL1Iii, int i, FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i2) {
            int data = ((SampleStream) Util.castNonNull(this.f5596I1L11L[i])).readData(formatHolder, decoderInputBuffer, i2 | 5);
            long jILL = ILL(iL1Iii, decoderInputBuffer.timeUs);
            if ((data == -4 && jILL == Long.MIN_VALUE) || (data == -3 && m5084L11I(iL1Iii) == Long.MIN_VALUE && !decoderInputBuffer.waitingForKeys)) {
                iIi1(iL1Iii, i);
                decoderInputBuffer.clear();
                decoderInputBuffer.addFlag(4);
                return -4;
            }
            if (data == -4) {
                iIi1(iL1Iii, i);
                ((SampleStream) Util.castNonNull(this.f5596I1L11L[i])).readData(formatHolder, decoderInputBuffer, i2);
                decoderInputBuffer.timeUs = jILL;
            }
            return data;
        }

        public final void iIi1(IL1Iii iL1Iii, int i) {
            MediaLoadData mediaLoadData;
            boolean[] zArr = iL1Iii.f25927LLL;
            if (zArr[i] || (mediaLoadData = this.f5598ILLIi[i]) == null) {
                return;
            }
            zArr[i] = true;
            iL1Iii.f5589L11.downstreamFormatChanged(ServerSideInsertedAdsMediaSource.correctMediaLoadData(iL1Iii, mediaLoadData, this.f5600LlIl));
        }

        public void iIlLiL(int i) throws IOException {
            ((SampleStream) Util.castNonNull(this.f5596I1L11L[i])).maybeThrowError();
        }

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public final int m5086iILLL1(MediaLoadData mediaLoadData) {
            String str;
            if (mediaLoadData.trackFormat == null) {
                return -1;
            }
            int i = 0;
            loop0: while (true) {
                ExoTrackSelection[] exoTrackSelectionArr = this.f5601iI1iI;
                if (i >= exoTrackSelectionArr.length) {
                    return -1;
                }
                ExoTrackSelection exoTrackSelection = exoTrackSelectionArr[i];
                if (exoTrackSelection != null) {
                    TrackGroup trackGroup = exoTrackSelection.getTrackGroup();
                    boolean z = mediaLoadData.trackType == 0 && trackGroup.equals(Lil().get(0));
                    for (int i2 = 0; i2 < trackGroup.length; i2++) {
                        Format format = trackGroup.getFormat(i2);
                        if (format.equals(mediaLoadData.trackFormat) || (z && (str = format.id) != null && str.equals(mediaLoadData.trackFormat.id))) {
                            break loop0;
                        }
                    }
                }
                i++;
            }
            return i;
        }

        /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
        public int m5087l1IIi1(IL1Iii iL1Iii, int i, long j) {
            return ((SampleStream) Util.castNonNull(this.f5596I1L11L[i])).skipData(ServerSideInsertedAdsUtil.getStreamPositionUs(j, iL1Iii.f5593, this.f5600LlIl));
        }

        /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
        public List m5088lIiI(List list) {
            return this.f5602ill.getStreamKeys(list);
        }

        /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
        public long m5089lIII(IL1Iii iL1Iii) {
            if (!iL1Iii.equals(this.f5604.get(0))) {
                return -9223372036854775807L;
            }
            long discontinuity = this.f5602ill.readDiscontinuity();
            if (discontinuity == -9223372036854775807L) {
                return -9223372036854775807L;
            }
            return ServerSideInsertedAdsUtil.getMediaPeriodPositionUs(discontinuity, iL1Iii.f5593, this.f5600LlIl);
        }

        /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
        public boolean m5090lIlii() {
            return this.f5604.isEmpty();
        }

        public long llI(IL1Iii iL1Iii, ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j) {
            iL1Iii.f5592lliiI1 = j;
            if (!iL1Iii.equals(this.f5604.get(0))) {
                for (int i = 0; i < exoTrackSelectionArr.length; i++) {
                    ExoTrackSelection exoTrackSelection = exoTrackSelectionArr[i];
                    boolean z = true;
                    if (exoTrackSelection != null) {
                        if (zArr[i] && sampleStreamArr[i] != null) {
                            z = false;
                        }
                        zArr2[i] = z;
                        if (z) {
                            sampleStreamArr[i] = Util.areEqual(this.f5601iI1iI[i], exoTrackSelection) ? new ILil(iL1Iii, i) : new EmptySampleStream();
                        }
                    } else {
                        sampleStreamArr[i] = null;
                        zArr2[i] = true;
                    }
                }
                return j;
            }
            this.f5601iI1iI = (ExoTrackSelection[]) Arrays.copyOf(exoTrackSelectionArr, exoTrackSelectionArr.length);
            long streamPositionUs = ServerSideInsertedAdsUtil.getStreamPositionUs(j, iL1Iii.f5593, this.f5600LlIl);
            SampleStream[] sampleStreamArr2 = this.f5596I1L11L;
            SampleStream[] sampleStreamArr3 = sampleStreamArr2.length == 0 ? new SampleStream[exoTrackSelectionArr.length] : (SampleStream[]) Arrays.copyOf(sampleStreamArr2, sampleStreamArr2.length);
            long jSelectTracks = this.f5602ill.selectTracks(exoTrackSelectionArr, zArr, sampleStreamArr3, zArr2, streamPositionUs);
            this.f5596I1L11L = (SampleStream[]) Arrays.copyOf(sampleStreamArr3, sampleStreamArr3.length);
            this.f5598ILLIi = (MediaLoadData[]) Arrays.copyOf(this.f5598ILLIi, sampleStreamArr3.length);
            for (int i2 = 0; i2 < sampleStreamArr3.length; i2++) {
                if (sampleStreamArr3[i2] == null) {
                    sampleStreamArr[i2] = null;
                    this.f5598ILLIi[i2] = null;
                } else if (sampleStreamArr[i2] == null || zArr2[i2]) {
                    sampleStreamArr[i2] = new ILil(iL1Iii, i2);
                    this.f5598ILLIi[i2] = null;
                }
            }
            return ServerSideInsertedAdsUtil.getMediaPeriodPositionUs(jSelectTracks, iL1Iii.f5593, this.f5600LlIl);
        }

        public void llliI(LoadEventInfo loadEventInfo) {
            this.f5599L11.remove(Long.valueOf(loadEventInfo.loadTaskId));
        }

        /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
        public boolean m5091llL1ii(int i) {
            return ((SampleStream) Util.castNonNull(this.f5596I1L11L[i])).isReady();
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public void m5092lLi1LL(IL1Iii iL1Iii, long j, boolean z) {
            this.f5602ill.discardBuffer(ServerSideInsertedAdsUtil.getStreamPositionUs(j, iL1Iii.f5593, this.f5600LlIl), z);
        }

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public IL1Iii m5093il(MediaLoadData mediaLoadData) {
            if (mediaLoadData == null || mediaLoadData.mediaStartTimeMs == -9223372036854775807L) {
                return null;
            }
            for (int i = 0; i < this.f5604.size(); i++) {
                IL1Iii iL1Iii = (IL1Iii) this.f5604.get(i);
                long mediaPeriodPositionUs = ServerSideInsertedAdsUtil.getMediaPeriodPositionUs(Util.msToUs(mediaLoadData.mediaStartTimeMs), iL1Iii.f5593, this.f5600LlIl);
                long mediaPeriodEndPositionUs = ServerSideInsertedAdsMediaSource.getMediaPeriodEndPositionUs(iL1Iii, this.f5600LlIl);
                if (mediaPeriodPositionUs >= 0 && mediaPeriodPositionUs < mediaPeriodEndPositionUs) {
                    return iL1Iii;
                }
            }
            return null;
        }

        @Override // com.google.android.exoplayer2.source.SequenceableLoader.Callback
        /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void onContinueLoadingRequested(MediaPeriod mediaPeriod) {
            IL1Iii iL1Iii = this.f5597IIiI;
            if (iL1Iii == null) {
                return;
            }
            ((MediaPeriod.Callback) Assertions.checkNotNull(iL1Iii.f5588IIiI)).onContinueLoadingRequested(this.f5597IIiI);
        }

        /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
        public void m5095l(LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
            this.f5599L11.put(Long.valueOf(loadEventInfo.loadTaskId), Pair.create(loadEventInfo, mediaLoadData));
        }

        /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
        public long m5096(IL1Iii iL1Iii, long j) {
            return ServerSideInsertedAdsUtil.getMediaPeriodPositionUs(this.f5602ill.seekToUs(ServerSideInsertedAdsUtil.getStreamPositionUs(j, iL1Iii.f5593, this.f5600LlIl)), iL1Iii.f5593, this.f5600LlIl);
        }

        /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
        public void m5097LLlI1(IL1Iii iL1Iii) {
            if (iL1Iii.equals(this.f5597IIiI)) {
                this.f5597IIiI = null;
                this.f5599L11.clear();
            }
            this.f5604.remove(iL1Iii);
        }

        /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
        public void m50981(IL1Iii iL1Iii, long j) {
            iL1Iii.f5592lliiI1 = j;
            if (this.f5603lliiI1) {
                if (this.f25928LLL) {
                    ((MediaPeriod.Callback) Assertions.checkNotNull(iL1Iii.f5588IIiI)).onPrepared(iL1Iii);
                }
            } else {
                this.f5603lliiI1 = true;
                this.f5602ill.prepare(this, ServerSideInsertedAdsUtil.getStreamPositionUs(j, iL1Iii.f5593, this.f5600LlIl));
            }
        }

        public IL(MediaPeriod mediaPeriod, AdPlaybackState adPlaybackState) {
            this.f5602ill = mediaPeriod;
            this.f5600LlIl = adPlaybackState;
        }

        public void I11L(IL1Iii iL1Iii, MediaLoadData mediaLoadData) {
            int iM5086iILLL1 = m5086iILLL1(mediaLoadData);
            if (iM5086iILLL1 != -1) {
                this.f5598ILLIi[iM5086iILLL1] = mediaLoadData;
                iL1Iii.f25927LLL[iM5086iILLL1] = true;
            }
        }
    }

    @Nullable
    private IL1Iii getMediaPeriodForEvent(@Nullable MediaSource.MediaPeriodId mediaPeriodId, @Nullable MediaLoadData mediaLoadData, boolean z) {
        if (mediaPeriodId == null) {
            return null;
        }
        List<Object> list = this.mediaPeriods.get((Object) Long.valueOf(mediaPeriodId.windowSequenceNumber));
        if (list.isEmpty()) {
            return null;
        }
        if (z) {
            IL il2 = (IL) LllL.m6323iILLL1(list);
            return il2.f5597IIiI != null ? il2.f5597IIiI : (IL1Iii) LllL.m6323iILLL1(il2.f5604);
        }
        for (int i = 0; i < list.size(); i++) {
            IL1Iii iL1IiiM5093il = ((IL) list.get(i)).m5093il(mediaLoadData);
            if (iL1IiiM5093il != null) {
                return iL1IiiM5093il;
            }
        }
        return (IL1Iii) ((IL) list.get(0)).f5604.get(0);
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    public void onDownstreamFormatChanged(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId, MediaLoadData mediaLoadData) {
        IL1Iii mediaPeriodForEvent = getMediaPeriodForEvent(mediaPeriodId, mediaLoadData, false);
        if (mediaPeriodForEvent == null) {
            this.mediaSourceEventDispatcherWithoutId.downstreamFormatChanged(mediaLoadData);
        } else {
            mediaPeriodForEvent.f5591ill.I11L(mediaPeriodForEvent, mediaLoadData);
            mediaPeriodForEvent.f5589L11.downstreamFormatChanged(correctMediaLoadData(mediaPeriodForEvent, mediaLoadData, this.adPlaybackState));
        }
    }

    @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
    public void onDrmKeysLoaded(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId) {
        IL1Iii mediaPeriodForEvent = getMediaPeriodForEvent(mediaPeriodId, null, false);
        if (mediaPeriodForEvent == null) {
            this.drmEventDispatcherWithoutId.drmKeysLoaded();
        } else {
            mediaPeriodForEvent.f5590LlIl.drmKeysLoaded();
        }
    }

    @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
    public void onDrmKeysRemoved(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId) {
        IL1Iii mediaPeriodForEvent = getMediaPeriodForEvent(mediaPeriodId, null, false);
        if (mediaPeriodForEvent == null) {
            this.drmEventDispatcherWithoutId.drmKeysRemoved();
        } else {
            mediaPeriodForEvent.f5590LlIl.drmKeysRemoved();
        }
    }

    @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
    public void onDrmKeysRestored(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId) {
        IL1Iii mediaPeriodForEvent = getMediaPeriodForEvent(mediaPeriodId, null, false);
        if (mediaPeriodForEvent == null) {
            this.drmEventDispatcherWithoutId.drmKeysRestored();
        } else {
            mediaPeriodForEvent.f5590LlIl.drmKeysRestored();
        }
    }

    @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
    public /* synthetic */ void onDrmSessionAcquired(int i, MediaSource.MediaPeriodId mediaPeriodId) {
        Ll1.m4895IL(this, i, mediaPeriodId);
    }

    @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
    public void onDrmSessionManagerError(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId, Exception exc) {
        IL1Iii mediaPeriodForEvent = getMediaPeriodForEvent(mediaPeriodId, null, false);
        if (mediaPeriodForEvent == null) {
            this.drmEventDispatcherWithoutId.drmSessionManagerError(exc);
        } else {
            mediaPeriodForEvent.f5590LlIl.drmSessionManagerError(exc);
        }
    }

    @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
    public void onDrmSessionReleased(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId) {
        IL1Iii mediaPeriodForEvent = getMediaPeriodForEvent(mediaPeriodId, null, false);
        if (mediaPeriodForEvent == null) {
            this.drmEventDispatcherWithoutId.drmSessionReleased();
        } else {
            mediaPeriodForEvent.f5590LlIl.drmSessionReleased();
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    public void onLoadCanceled(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
        IL1Iii mediaPeriodForEvent = getMediaPeriodForEvent(mediaPeriodId, mediaLoadData, true);
        if (mediaPeriodForEvent == null) {
            this.mediaSourceEventDispatcherWithoutId.loadCanceled(loadEventInfo, mediaLoadData);
        } else {
            mediaPeriodForEvent.f5591ill.llliI(loadEventInfo);
            mediaPeriodForEvent.f5589L11.loadCanceled(loadEventInfo, correctMediaLoadData(mediaPeriodForEvent, mediaLoadData, this.adPlaybackState));
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    public void onLoadCompleted(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
        IL1Iii mediaPeriodForEvent = getMediaPeriodForEvent(mediaPeriodId, mediaLoadData, true);
        if (mediaPeriodForEvent == null) {
            this.mediaSourceEventDispatcherWithoutId.loadCompleted(loadEventInfo, mediaLoadData);
        } else {
            mediaPeriodForEvent.f5591ill.llliI(loadEventInfo);
            mediaPeriodForEvent.f5589L11.loadCompleted(loadEventInfo, correctMediaLoadData(mediaPeriodForEvent, mediaLoadData, this.adPlaybackState));
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    public void onLoadError(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, IOException iOException, boolean z) {
        IL1Iii mediaPeriodForEvent = getMediaPeriodForEvent(mediaPeriodId, mediaLoadData, true);
        if (mediaPeriodForEvent == null) {
            this.mediaSourceEventDispatcherWithoutId.loadError(loadEventInfo, mediaLoadData, iOException, z);
            return;
        }
        if (z) {
            mediaPeriodForEvent.f5591ill.llliI(loadEventInfo);
        }
        mediaPeriodForEvent.f5589L11.loadError(loadEventInfo, correctMediaLoadData(mediaPeriodForEvent, mediaLoadData, this.adPlaybackState), iOException, z);
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    public void onLoadStarted(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
        IL1Iii mediaPeriodForEvent = getMediaPeriodForEvent(mediaPeriodId, mediaLoadData, true);
        if (mediaPeriodForEvent == null) {
            this.mediaSourceEventDispatcherWithoutId.loadStarted(loadEventInfo, mediaLoadData);
        } else {
            mediaPeriodForEvent.f5591ill.m5095l(loadEventInfo, mediaLoadData);
            mediaPeriodForEvent.f5589L11.loadStarted(loadEventInfo, correctMediaLoadData(mediaPeriodForEvent, mediaLoadData, this.adPlaybackState));
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    public void onUpstreamDiscarded(int i, MediaSource.MediaPeriodId mediaPeriodId, MediaLoadData mediaLoadData) {
        IL1Iii mediaPeriodForEvent = getMediaPeriodForEvent(mediaPeriodId, mediaLoadData, false);
        if (mediaPeriodForEvent == null) {
            this.mediaSourceEventDispatcherWithoutId.upstreamDiscarded(mediaLoadData);
        } else {
            mediaPeriodForEvent.f5589L11.upstreamDiscarded(correctMediaLoadData(mediaPeriodForEvent, mediaLoadData, this.adPlaybackState));
        }
    }

    public static final class I1I extends ForwardingTimeline {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final AdPlaybackState f5587ill;

        public I1I(Timeline timeline, AdPlaybackState adPlaybackState) {
            boolean z;
            super(timeline);
            if (timeline.getPeriodCount() == 1) {
                z = true;
            } else {
                z = false;
            }
            Assertions.checkState(z);
            Assertions.checkState(timeline.getWindowCount() == 1);
            this.f5587ill = adPlaybackState;
        }

        @Override // com.google.android.exoplayer2.source.ForwardingTimeline, com.google.android.exoplayer2.Timeline
        public Timeline.Period getPeriod(int i, Timeline.Period period, boolean z) {
            long mediaPeriodPositionUsForContent;
            super.getPeriod(i, period, z);
            long j = period.durationUs;
            if (j == -9223372036854775807L) {
                mediaPeriodPositionUsForContent = this.f5587ill.contentDurationUs;
            } else {
                mediaPeriodPositionUsForContent = ServerSideInsertedAdsUtil.getMediaPeriodPositionUsForContent(j, -1, this.f5587ill);
            }
            long j2 = mediaPeriodPositionUsForContent;
            period.set(period.id, period.uid, period.windowIndex, j2, -ServerSideInsertedAdsUtil.getMediaPeriodPositionUsForContent(-period.getPositionInWindowUs(), -1, this.f5587ill), this.f5587ill, period.isPlaceholder);
            return period;
        }

        @Override // com.google.android.exoplayer2.source.ForwardingTimeline, com.google.android.exoplayer2.Timeline
        public Timeline.Window getWindow(int i, Timeline.Window window, long j) {
            super.getWindow(i, window, j);
            long mediaPeriodPositionUsForContent = ServerSideInsertedAdsUtil.getMediaPeriodPositionUsForContent(window.positionInFirstPeriodUs, -1, this.f5587ill);
            long j2 = window.durationUs;
            if (j2 == -9223372036854775807L) {
                long j3 = this.f5587ill.contentDurationUs;
                if (j3 != -9223372036854775807L) {
                    window.durationUs = j3 - mediaPeriodPositionUsForContent;
                }
            } else {
                window.durationUs = ServerSideInsertedAdsUtil.getMediaPeriodPositionUsForContent(window.positionInFirstPeriodUs + j2, -1, this.f5587ill) - mediaPeriodPositionUsForContent;
            }
            window.positionInFirstPeriodUs = mediaPeriodPositionUsForContent;
            return window;
        }
    }

    public static /* synthetic */ void IL1Iii(ServerSideInsertedAdsMediaSource serverSideInsertedAdsMediaSource, AdPlaybackState adPlaybackState) {
        Iterator<Object> it = serverSideInsertedAdsMediaSource.mediaPeriods.values().iterator();
        while (it.hasNext()) {
            ((IL) it.next()).m5083L1l(adPlaybackState);
        }
        IL il2 = serverSideInsertedAdsMediaSource.lastUsedMediaPeriod;
        if (il2 != null) {
            il2.m5083L1l(adPlaybackState);
        }
        serverSideInsertedAdsMediaSource.adPlaybackState = adPlaybackState;
        if (serverSideInsertedAdsMediaSource.contentTimeline != null) {
            serverSideInsertedAdsMediaSource.refreshSourceInfo(new I1I(serverSideInsertedAdsMediaSource.contentTimeline, adPlaybackState));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static MediaLoadData correctMediaLoadData(IL1Iii iL1Iii, MediaLoadData mediaLoadData, AdPlaybackState adPlaybackState) {
        return new MediaLoadData(mediaLoadData.dataType, mediaLoadData.trackType, mediaLoadData.trackFormat, mediaLoadData.trackSelectionReason, mediaLoadData.trackSelectionData, correctMediaLoadDataPositionMs(mediaLoadData.mediaStartTimeMs, iL1Iii, adPlaybackState), correctMediaLoadDataPositionMs(mediaLoadData.mediaEndTimeMs, iL1Iii, adPlaybackState));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long getMediaPeriodEndPositionUs(IL1Iii iL1Iii, AdPlaybackState adPlaybackState) {
        MediaSource.MediaPeriodId mediaPeriodId = iL1Iii.f5593;
        if (mediaPeriodId.isAd()) {
            AdPlaybackState.AdGroup adGroup = adPlaybackState.getAdGroup(mediaPeriodId.adGroupIndex);
            if (adGroup.count == -1) {
                return 0L;
            }
            return adGroup.durationsUs[mediaPeriodId.adIndexInAdGroup];
        }
        int i = mediaPeriodId.nextAdGroupIndex;
        if (i == -1) {
            return Long.MAX_VALUE;
        }
        long j = adPlaybackState.getAdGroup(i).timeUs;
        if (j == Long.MIN_VALUE) {
            return Long.MAX_VALUE;
        }
        return j;
    }

    private void releaseLastUsedMediaPeriod() {
        IL il2 = this.lastUsedMediaPeriod;
        if (il2 != null) {
            il2.m5081L111(this.mediaSource);
            this.lastUsedMediaPeriod = null;
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public MediaPeriod createPeriod(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j) {
        IL il2 = this.lastUsedMediaPeriod;
        if (il2 != null) {
            this.lastUsedMediaPeriod = null;
            this.mediaPeriods.put(Long.valueOf(mediaPeriodId.windowSequenceNumber), il2);
        } else {
            il2 = (IL) LllL.m6320IiL(this.mediaPeriods.get((Object) Long.valueOf(mediaPeriodId.windowSequenceNumber)), null);
            if (il2 == null || !il2.m5079IL(mediaPeriodId, j)) {
                il2 = new IL(this.mediaSource.createPeriod(new MediaSource.MediaPeriodId(mediaPeriodId.periodUid, mediaPeriodId.windowSequenceNumber), allocator, ServerSideInsertedAdsUtil.getStreamPositionUs(j, mediaPeriodId, this.adPlaybackState)), this.adPlaybackState);
                this.mediaPeriods.put(Long.valueOf(mediaPeriodId.windowSequenceNumber), il2);
            }
        }
        IL1Iii iL1Iii = new IL1Iii(il2, mediaPeriodId, createEventDispatcher(mediaPeriodId), createDrmEventDispatcher(mediaPeriodId));
        il2.I1I(iL1Iii);
        return iL1Iii;
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    public void enableInternal() {
        this.mediaSource.enable(this);
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public MediaItem getMediaItem() {
        return this.mediaSource.getMediaItem();
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public void maybeThrowSourceInfoRefreshError() throws IOException {
        this.mediaSource.maybeThrowSourceInfoRefreshError();
    }

    @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
    public void onDrmSessionAcquired(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId, int i2) {
        IL1Iii mediaPeriodForEvent = getMediaPeriodForEvent(mediaPeriodId, null, true);
        if (mediaPeriodForEvent == null) {
            this.drmEventDispatcherWithoutId.drmSessionAcquired(i2);
        } else {
            mediaPeriodForEvent.f5590LlIl.drmSessionAcquired(i2);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaSource.MediaSourceCaller
    public void onSourceInfoRefreshed(MediaSource mediaSource, Timeline timeline) {
        this.contentTimeline = timeline;
        if (AdPlaybackState.NONE.equals(this.adPlaybackState)) {
            return;
        }
        refreshSourceInfo(new I1I(timeline, this.adPlaybackState));
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public void releasePeriod(MediaPeriod mediaPeriod) {
        IL1Iii iL1Iii = (IL1Iii) mediaPeriod;
        iL1Iii.f5591ill.m5097LLlI1(iL1Iii);
        if (iL1Iii.f5591ill.m5090lIlii()) {
            this.mediaPeriods.remove(Long.valueOf(iL1Iii.f5593.windowSequenceNumber), iL1Iii.f5591ill);
            if (this.mediaPeriods.isEmpty()) {
                this.lastUsedMediaPeriod = iL1Iii.f5591ill;
            } else {
                iL1Iii.f5591ill.m5081L111(this.mediaSource);
            }
        }
    }

    public void setAdPlaybackState(final AdPlaybackState adPlaybackState) {
        Assertions.checkArgument(adPlaybackState.adGroupCount >= this.adPlaybackState.adGroupCount);
        for (int i = adPlaybackState.removedAdGroupCount; i < adPlaybackState.adGroupCount; i++) {
            AdPlaybackState.AdGroup adGroup = adPlaybackState.getAdGroup(i);
            Assertions.checkArgument(adGroup.isServerSideInserted);
            if (i < this.adPlaybackState.adGroupCount) {
                Assertions.checkArgument(ServerSideInsertedAdsUtil.getAdCountInGroup(adPlaybackState, i) >= ServerSideInsertedAdsUtil.getAdCountInGroup(this.adPlaybackState, i));
            }
            if (adGroup.timeUs == Long.MIN_VALUE) {
                Assertions.checkArgument(ServerSideInsertedAdsUtil.getAdCountInGroup(adPlaybackState, i) == 0);
            }
        }
        synchronized (this) {
            try {
                Handler handler = this.playbackHandler;
                if (handler == null) {
                    this.adPlaybackState = adPlaybackState;
                } else {
                    handler.post(new Runnable() { // from class: i丨1lL1l.丨il
                        @Override // java.lang.Runnable
                        public final void run() {
                            ServerSideInsertedAdsMediaSource.IL1Iii(this.f16054ill, adPlaybackState);
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public ServerSideInsertedAdsMediaSource(MediaSource mediaSource) {
        this.mediaSource = mediaSource;
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    public void disableInternal() {
        releaseLastUsedMediaPeriod();
        this.mediaSource.disable(this);
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    public void prepareSourceInternal(@Nullable TransferListener transferListener) {
        Handler handlerCreateHandlerForCurrentLooper = Util.createHandlerForCurrentLooper();
        synchronized (this) {
            this.playbackHandler = handlerCreateHandlerForCurrentLooper;
        }
        this.mediaSource.addEventListener(handlerCreateHandlerForCurrentLooper, this);
        this.mediaSource.addDrmEventListener(handlerCreateHandlerForCurrentLooper, this);
        this.mediaSource.prepareSource(this, transferListener);
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    public void releaseSourceInternal() {
        releaseLastUsedMediaPeriod();
        this.contentTimeline = null;
        synchronized (this) {
            this.playbackHandler = null;
        }
        this.mediaSource.releaseSource(this);
        this.mediaSource.removeEventListener(this);
        this.mediaSource.removeDrmEventListener(this);
    }

    private static long correctMediaLoadDataPositionMs(long j, IL1Iii iL1Iii, AdPlaybackState adPlaybackState) {
        long mediaPeriodPositionUsForContent;
        if (j == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        long jMsToUs = Util.msToUs(j);
        MediaSource.MediaPeriodId mediaPeriodId = iL1Iii.f5593;
        if (mediaPeriodId.isAd()) {
            mediaPeriodPositionUsForContent = ServerSideInsertedAdsUtil.getMediaPeriodPositionUsForAd(jMsToUs, mediaPeriodId.adGroupIndex, mediaPeriodId.adIndexInAdGroup, adPlaybackState);
        } else {
            mediaPeriodPositionUsForContent = ServerSideInsertedAdsUtil.getMediaPeriodPositionUsForContent(jMsToUs, -1, adPlaybackState);
        }
        return Util.usToMs(mediaPeriodPositionUsForContent);
    }
}
