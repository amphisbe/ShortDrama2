package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSourceUtil;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.upstream.StatsDataSource;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.exoplayer2.source.丨丨LLlI1, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public final class C1915LLlI1 implements MediaPeriod, Loader.Callback {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final MediaSourceEventListener.EventDispatcher f5896IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final Format f5897ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final TransferListener f5898L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final LoadErrorHandlingPolicy f5899LlIl;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public byte[] f26136i1;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final long f5900iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public boolean f26137iIilII1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public int f5901ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final DataSpec f5902ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TrackGroupArray f5903lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final boolean f5904li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final DataSource.Factory f5905;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final ArrayList f26135LLL = new ArrayList();

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final Loader f5895I1L11L = new Loader("SingleSampleMediaPeriod");

    /* JADX INFO: renamed from: com.google.android.exoplayer2.source.丨丨LLlI1$I1I */
    public static final class I1I implements Loader.Loadable {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final StatsDataSource f26138I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final long f26139IL1Iii = LoadEventInfo.getNewId();

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final DataSpec f26140ILil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public byte[] f5906IL;

        @Override // com.google.android.exoplayer2.upstream.Loader.Loadable
        public void cancelLoad() {
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.Loadable
        public void load() {
            this.f26138I1I.resetBytesRead();
            try {
                this.f26138I1I.open(this.f26140ILil);
                int i = 0;
                while (i != -1) {
                    int bytesRead = (int) this.f26138I1I.getBytesRead();
                    byte[] bArr = this.f5906IL;
                    if (bArr == null) {
                        this.f5906IL = new byte[1024];
                    } else if (bytesRead == bArr.length) {
                        this.f5906IL = Arrays.copyOf(bArr, bArr.length * 2);
                    }
                    StatsDataSource statsDataSource = this.f26138I1I;
                    byte[] bArr2 = this.f5906IL;
                    i = statsDataSource.read(bArr2, bytesRead, bArr2.length - bytesRead);
                }
                DataSourceUtil.closeQuietly(this.f26138I1I);
            } catch (Throwable th) {
                DataSourceUtil.closeQuietly(this.f26138I1I);
                throw th;
            }
        }

        public I1I(DataSpec dataSpec, DataSource dataSource) {
            this.f26140ILil = dataSpec;
            this.f26138I1I = new StatsDataSource(dataSource);
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.source.丨丨LLlI1$ILil */
    public final class ILil implements SampleStream {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public int f5908ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public boolean f5909;

        public ILil() {
        }

        public final void IL1Iii() {
            if (this.f5909) {
                return;
            }
            C1915LLlI1.this.f5896IIiI.downstreamFormatChanged(MimeTypes.getTrackType(C1915LLlI1.this.f5897ILLIi.sampleMimeType), C1915LLlI1.this.f5897ILLIi, 0, null, 0L);
            this.f5909 = true;
        }

        public void ILil() {
            if (this.f5908ill == 2) {
                this.f5908ill = 1;
            }
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        public boolean isReady() {
            return C1915LLlI1.this.f26137iIilII1;
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        public void maybeThrowError() throws IOException {
            C1915LLlI1 c1915LLlI1 = C1915LLlI1.this;
            if (c1915LLlI1.f5904li11) {
                return;
            }
            c1915LLlI1.f5895I1L11L.maybeThrowError();
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        public int readData(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i) {
            IL1Iii();
            C1915LLlI1 c1915LLlI1 = C1915LLlI1.this;
            boolean z = c1915LLlI1.f26137iIilII1;
            if (z && c1915LLlI1.f26136i1 == null) {
                this.f5908ill = 2;
            }
            int i2 = this.f5908ill;
            if (i2 == 2) {
                decoderInputBuffer.addFlag(4);
                return -4;
            }
            if ((i & 2) == 0 && i2 != 0) {
                if (!z) {
                    return -3;
                }
                Assertions.checkNotNull(c1915LLlI1.f26136i1);
                decoderInputBuffer.addFlag(1);
                decoderInputBuffer.timeUs = 0L;
                if ((i & 4) == 0) {
                    decoderInputBuffer.ensureSpaceForWrite(C1915LLlI1.this.f5901ili11);
                    ByteBuffer byteBuffer = decoderInputBuffer.data;
                    C1915LLlI1 c1915LLlI12 = C1915LLlI1.this;
                    byteBuffer.put(c1915LLlI12.f26136i1, 0, c1915LLlI12.f5901ili11);
                }
                if ((i & 1) == 0) {
                    this.f5908ill = 2;
                }
                return -4;
            }
            formatHolder.format = c1915LLlI1.f5897ILLIi;
            this.f5908ill = 1;
            return -5;
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        public int skipData(long j) {
            IL1Iii();
            if (j > 0 && this.f5908ill != 2) {
                this.f5908ill = 2;
                return 1;
            }
            return 0;
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public void discardBuffer(long j, boolean z) {
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long getAdjustedSeekPositionUs(long j, SeekParameters seekParameters) {
        return j;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public /* synthetic */ List getStreamKeys(List list) {
        return ILL.IL1Iii(this, list);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public void maybeThrowPrepareError() {
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long readDiscontinuity() {
        return -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public void reevaluateBuffer(long j) {
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long seekToUs(long j) {
        for (int i = 0; i < this.f26135LLL.size(); i++) {
            ((ILil) this.f26135LLL.get(i)).ILil();
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long selectTracks(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j) {
        for (int i = 0; i < exoTrackSelectionArr.length; i++) {
            SampleStream sampleStream = sampleStreamArr[i];
            if (sampleStream != null && (exoTrackSelectionArr[i] == null || !zArr[i])) {
                this.f26135LLL.remove(sampleStream);
                sampleStreamArr[i] = null;
            }
            if (sampleStreamArr[i] == null && exoTrackSelectionArr[i] != null) {
                ILil iLil = new ILil();
                this.f26135LLL.add(iLil);
                sampleStreamArr[i] = iLil;
                zArr2[i] = true;
            }
        }
        return j;
    }

    public void Ilil() {
        this.f5895I1L11L.release();
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Callback
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Loader.LoadErrorAction onLoadError(I1I i1i, long j, long j2, IOException iOException, int i) {
        Loader.LoadErrorAction loadErrorActionCreateRetryAction;
        StatsDataSource statsDataSource = i1i.f26138I1I;
        LoadEventInfo loadEventInfo = new LoadEventInfo(i1i.f26139IL1Iii, i1i.f26140ILil, statsDataSource.getLastOpenedUri(), statsDataSource.getLastResponseHeaders(), j, j2, statsDataSource.getBytesRead());
        long retryDelayMsFor = this.f5899LlIl.getRetryDelayMsFor(new LoadErrorHandlingPolicy.LoadErrorInfo(loadEventInfo, new MediaLoadData(1, -1, this.f5897ILLIi, 0, null, 0L, Util.usToMs(this.f5900iI1iI)), iOException, i));
        boolean z = retryDelayMsFor == -9223372036854775807L || i >= this.f5899LlIl.getMinimumLoadableRetryCount(1);
        if (this.f5904li11 && z) {
            Log.w("SingleSampleMediaPeriod", "Loading failed, treating as end-of-stream.", iOException);
            this.f26137iIilII1 = true;
            loadErrorActionCreateRetryAction = Loader.DONT_RETRY;
        } else {
            loadErrorActionCreateRetryAction = retryDelayMsFor != -9223372036854775807L ? Loader.createRetryAction(false, retryDelayMsFor) : Loader.DONT_RETRY_FATAL;
        }
        Loader.LoadErrorAction loadErrorAction = loadErrorActionCreateRetryAction;
        boolean zIsRetry = loadErrorAction.isRetry();
        this.f5896IIiI.loadError(loadEventInfo, 1, -1, this.f5897ILLIi, 0, null, 0L, this.f5900iI1iI, iOException, !zIsRetry);
        if (!zIsRetry) {
            this.f5899LlIl.onLoadTaskConcluded(i1i.f26139IL1Iii);
        }
        return loadErrorAction;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public boolean continueLoading(long j) {
        if (this.f26137iIilII1 || this.f5895I1L11L.isLoading() || this.f5895I1L11L.hasFatalError()) {
            return false;
        }
        DataSource dataSourceCreateDataSource = this.f5905.createDataSource();
        TransferListener transferListener = this.f5898L11;
        if (transferListener != null) {
            dataSourceCreateDataSource.addTransferListener(transferListener);
        }
        I1I i1i = new I1I(this.f5902ill, dataSourceCreateDataSource);
        this.f5896IIiI.loadStarted(new LoadEventInfo(i1i.f26139IL1Iii, this.f5902ill, this.f5895I1L11L.startLoading(i1i, this, this.f5899LlIl.getMinimumLoadableRetryCount(1))), 1, -1, this.f5897ILLIi, 0, null, 0L, this.f5900iI1iI);
        return true;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public long getBufferedPositionUs() {
        return this.f26137iIilII1 ? Long.MIN_VALUE : 0L;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public long getNextLoadPositionUs() {
        return (this.f26137iIilII1 || this.f5895I1L11L.isLoading()) ? Long.MIN_VALUE : 0L;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public TrackGroupArray getTrackGroups() {
        return this.f5903lliiI1;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public boolean isLoading() {
        return this.f5895I1L11L.isLoading();
    }

    public C1915LLlI1(DataSpec dataSpec, DataSource.Factory factory, TransferListener transferListener, Format format, long j, LoadErrorHandlingPolicy loadErrorHandlingPolicy, MediaSourceEventListener.EventDispatcher eventDispatcher, boolean z) {
        this.f5902ill = dataSpec;
        this.f5905 = factory;
        this.f5898L11 = transferListener;
        this.f5897ILLIi = format;
        this.f5900iI1iI = j;
        this.f5899LlIl = loadErrorHandlingPolicy;
        this.f5896IIiI = eventDispatcher;
        this.f5904li11 = z;
        this.f5903lliiI1 = new TrackGroupArray(new TrackGroup(format));
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Callback
    /* JADX INFO: renamed from: I1I, reason: merged with bridge method [inline-methods] */
    public void onLoadCompleted(I1I i1i, long j, long j2) {
        this.f5901ili11 = (int) i1i.f26138I1I.getBytesRead();
        this.f26136i1 = (byte[]) Assertions.checkNotNull(i1i.f5906IL);
        this.f26137iIilII1 = true;
        StatsDataSource statsDataSource = i1i.f26138I1I;
        LoadEventInfo loadEventInfo = new LoadEventInfo(i1i.f26139IL1Iii, i1i.f26140ILil, statsDataSource.getLastOpenedUri(), statsDataSource.getLastResponseHeaders(), j, j2, this.f5901ili11);
        this.f5899LlIl.onLoadTaskConcluded(i1i.f26139IL1Iii);
        this.f5896IIiI.loadCompleted(loadEventInfo, 1, -1, this.f5897ILLIi, 0, null, 0L, this.f5900iI1iI);
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Callback
    /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
    public void onLoadCanceled(I1I i1i, long j, long j2, boolean z) {
        StatsDataSource statsDataSource = i1i.f26138I1I;
        LoadEventInfo loadEventInfo = new LoadEventInfo(i1i.f26139IL1Iii, i1i.f26140ILil, statsDataSource.getLastOpenedUri(), statsDataSource.getLastResponseHeaders(), j, j2, statsDataSource.getBytesRead());
        this.f5899LlIl.onLoadTaskConcluded(i1i.f26139IL1Iii);
        this.f5896IIiI.loadCanceled(loadEventInfo, 1, -1, null, 0, null, 0L, this.f5900iI1iI);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public void prepare(MediaPeriod.Callback callback, long j) {
        callback.onPrepared(this);
    }
}
