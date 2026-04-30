package com.google.android.exoplayer2.source.smoothstreaming;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import com.google.android.exoplayer2.drm.DrmSessionManager;
import com.google.android.exoplayer2.offline.StreamKey;
import com.google.android.exoplayer2.source.CompositeSequenceableLoaderFactory;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.source.SequenceableLoader;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.chunk.ChunkSampleStream;
import com.google.android.exoplayer2.source.smoothstreaming.SsChunkSource;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifest;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.LoaderErrorThrower;
import com.google.android.exoplayer2.upstream.TransferListener;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class IL1Iii implements MediaPeriod, SequenceableLoader.Callback {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final TrackGroupArray f5826I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final DrmSessionEventListener.EventDispatcher f5827IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final CompositeSequenceableLoaderFactory f5828ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final LoaderErrorThrower f5829L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final MediaSourceEventListener.EventDispatcher f26092LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final DrmSessionManager f5830LlIl;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public ChunkSampleStream[] f26093i1;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final Allocator f5831iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public SsManifest f26094iIilII1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public SequenceableLoader f5832ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final SsChunkSource.Factory f5833ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final LoadErrorHandlingPolicy f5834lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public MediaPeriod.Callback f5835li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final TransferListener f5836;

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long readDiscontinuity() {
        return -9223372036854775807L;
    }

    private static ChunkSampleStream[] I1I(int i) {
        return new ChunkSampleStream[i];
    }

    public static TrackGroupArray ILil(SsManifest ssManifest, DrmSessionManager drmSessionManager) {
        TrackGroup[] trackGroupArr = new TrackGroup[ssManifest.streamElements.length];
        int i = 0;
        while (true) {
            SsManifest.StreamElement[] streamElementArr = ssManifest.streamElements;
            if (i >= streamElementArr.length) {
                return new TrackGroupArray(trackGroupArr);
            }
            Format[] formatArr = streamElementArr[i].formats;
            Format[] formatArr2 = new Format[formatArr.length];
            for (int i2 = 0; i2 < formatArr.length; i2++) {
                Format format = formatArr[i2];
                formatArr2[i2] = format.copyWithCryptoType(drmSessionManager.getCryptoType(format));
            }
            trackGroupArr[i] = new TrackGroup(formatArr2);
            i++;
        }
    }

    public final ChunkSampleStream IL1Iii(ExoTrackSelection exoTrackSelection, long j) {
        int iIndexOf = this.f5826I1L11L.indexOf(exoTrackSelection.getTrackGroup());
        return new ChunkSampleStream(this.f26094iIilII1.streamElements[iIndexOf].type, null, null, this.f5833ill.createChunkSource(this.f5829L11, this.f26094iIilII1, iIndexOf, exoTrackSelection, this.f5836), this, this.f5831iI1iI, j, this.f5830LlIl, this.f5827IIiI, this.f5834lliiI1, this.f26092LLL);
    }

    public void Ilil() {
        for (ChunkSampleStream chunkSampleStream : this.f26093i1) {
            chunkSampleStream.release();
        }
        this.f5835li11 = null;
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader.Callback
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void onContinueLoadingRequested(ChunkSampleStream chunkSampleStream) {
        this.f5835li11.onContinueLoadingRequested(this);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public boolean continueLoading(long j) {
        return this.f5832ili11.continueLoading(j);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public void discardBuffer(long j, boolean z) {
        for (ChunkSampleStream chunkSampleStream : this.f26093i1) {
            chunkSampleStream.discardBuffer(j, z);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long getAdjustedSeekPositionUs(long j, SeekParameters seekParameters) {
        for (ChunkSampleStream chunkSampleStream : this.f26093i1) {
            if (chunkSampleStream.primaryTrackType == 2) {
                return chunkSampleStream.getAdjustedSeekPositionUs(j, seekParameters);
            }
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public long getBufferedPositionUs() {
        return this.f5832ili11.getBufferedPositionUs();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public long getNextLoadPositionUs() {
        return this.f5832ili11.getNextLoadPositionUs();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public List getStreamKeys(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            ExoTrackSelection exoTrackSelection = (ExoTrackSelection) list.get(i);
            int iIndexOf = this.f5826I1L11L.indexOf(exoTrackSelection.getTrackGroup());
            for (int i2 = 0; i2 < exoTrackSelection.length(); i2++) {
                arrayList.add(new StreamKey(iIndexOf, exoTrackSelection.getIndexInTrackGroup(i2)));
            }
        }
        return arrayList;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public TrackGroupArray getTrackGroups() {
        return this.f5826I1L11L;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public boolean isLoading() {
        return this.f5832ili11.isLoading();
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m5263lLi1LL(SsManifest ssManifest) {
        this.f26094iIilII1 = ssManifest;
        for (ChunkSampleStream chunkSampleStream : this.f26093i1) {
            ((SsChunkSource) chunkSampleStream.getChunkSource()).updateManifest(ssManifest);
        }
        this.f5835li11.onContinueLoadingRequested(this);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public void maybeThrowPrepareError() throws IOException {
        this.f5829L11.maybeThrowError();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public void prepare(MediaPeriod.Callback callback, long j) {
        this.f5835li11 = callback;
        callback.onPrepared(this);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public void reevaluateBuffer(long j) {
        this.f5832ili11.reevaluateBuffer(j);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long seekToUs(long j) throws Throwable {
        for (ChunkSampleStream chunkSampleStream : this.f26093i1) {
            chunkSampleStream.seekToUs(j);
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long selectTracks(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j) {
        ExoTrackSelection exoTrackSelection;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < exoTrackSelectionArr.length; i++) {
            SampleStream sampleStream = sampleStreamArr[i];
            if (sampleStream != null) {
                ChunkSampleStream chunkSampleStream = (ChunkSampleStream) sampleStream;
                if (exoTrackSelectionArr[i] == null || !zArr[i]) {
                    chunkSampleStream.release();
                    sampleStreamArr[i] = null;
                } else {
                    ((SsChunkSource) chunkSampleStream.getChunkSource()).updateTrackSelection(exoTrackSelectionArr[i]);
                    arrayList.add(chunkSampleStream);
                }
            }
            if (sampleStreamArr[i] == null && (exoTrackSelection = exoTrackSelectionArr[i]) != null) {
                ChunkSampleStream chunkSampleStreamIL1Iii = IL1Iii(exoTrackSelection, j);
                arrayList.add(chunkSampleStreamIL1Iii);
                sampleStreamArr[i] = chunkSampleStreamIL1Iii;
                zArr2[i] = true;
            }
        }
        ChunkSampleStream[] chunkSampleStreamArrI1I = I1I(arrayList.size());
        this.f26093i1 = chunkSampleStreamArrI1I;
        arrayList.toArray(chunkSampleStreamArrI1I);
        this.f5832ili11 = this.f5828ILLIi.createCompositeSequenceableLoader(this.f26093i1);
        return j;
    }

    public IL1Iii(SsManifest ssManifest, SsChunkSource.Factory factory, TransferListener transferListener, CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory, DrmSessionManager drmSessionManager, DrmSessionEventListener.EventDispatcher eventDispatcher, LoadErrorHandlingPolicy loadErrorHandlingPolicy, MediaSourceEventListener.EventDispatcher eventDispatcher2, LoaderErrorThrower loaderErrorThrower, Allocator allocator) {
        this.f26094iIilII1 = ssManifest;
        this.f5833ill = factory;
        this.f5836 = transferListener;
        this.f5829L11 = loaderErrorThrower;
        this.f5830LlIl = drmSessionManager;
        this.f5827IIiI = eventDispatcher;
        this.f5834lliiI1 = loadErrorHandlingPolicy;
        this.f26092LLL = eventDispatcher2;
        this.f5831iI1iI = allocator;
        this.f5828ILLIi = compositeSequenceableLoaderFactory;
        this.f5826I1L11L = ILil(ssManifest, drmSessionManager);
        ChunkSampleStream[] chunkSampleStreamArrI1I = I1I(0);
        this.f26093i1 = chunkSampleStreamArrI1I;
        this.f5832ili11 = compositeSequenceableLoaderFactory.createCompositeSequenceableLoader(chunkSampleStreamArrI1I);
    }
}
