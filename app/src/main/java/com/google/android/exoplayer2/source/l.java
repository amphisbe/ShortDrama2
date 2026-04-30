package com.google.android.exoplayer2.source;

import android.net.Uri;
import android.os.Handler;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import com.google.android.exoplayer2.drm.DrmSessionManager;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.IcyDataSource;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.source.SampleQueue;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.DataReader;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSourceUtil;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.upstream.StatsDataSource;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ConditionVariable;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.exoplayer2.source.丨l丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class l implements MediaPeriod, ExtractorOutput, Loader.Callback, Loader.ReleaseCallback, SampleQueue.UpstreamFormatChangedListener {

    /* JADX INFO: renamed from: ILI1Ll, reason: collision with root package name */
    public static final Map f26106ILI1Ll = LlLI1();

    /* JADX INFO: renamed from: l丨, reason: contains not printable characters */
    public static final Format f5858l = new Format.Builder().setId("icy").setSampleMimeType("application/x-icy").build();

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public boolean f26107I1;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final String f5859I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final MediaSourceEventListener.EventDispatcher f5860IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final long f5861ILLIi;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public IcyHeaders f5862I;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final DrmSessionManager f5863L11;

    /* JADX INFO: renamed from: L1iI1, reason: collision with root package name */
    public boolean f26109L1iI1;

    /* JADX INFO: renamed from: LI11, reason: collision with root package name */
    public int f26110LI11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final ILil f26112LLL;

    /* JADX INFO: renamed from: Liil1L1l, reason: collision with root package name */
    public long f26114Liil1L1l;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final LoadErrorHandlingPolicy f5865LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public MediaPeriod.Callback f5866LlLiLL;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final Allocator f5867iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final ProgressiveMediaExtractor f26117iIilII1;

    /* JADX INFO: renamed from: iIl1il丨, reason: contains not printable characters */
    public boolean f5868iIl1il;

    /* JADX INFO: renamed from: iI丨1LI, reason: contains not printable characters */
    public int f5869iI1LI;

    /* JADX INFO: renamed from: ill1LI1l, reason: collision with root package name */
    public boolean f26118ill1LI1l;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final Uri f5873ill;

    /* JADX INFO: renamed from: i丨1I1I1l, reason: contains not printable characters */
    public boolean f5874i1I1I1l;

    /* JADX INFO: renamed from: i丨ILiiLl, reason: contains not printable characters */
    public boolean f5875iILiiLl;

    /* JADX INFO: renamed from: l1Lll, reason: collision with root package name */
    public SeekMap f26119l1Lll;

    /* JADX INFO: renamed from: lL, reason: collision with root package name */
    public lLi1LL f26120lL;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final DrmSessionEventListener.EventDispatcher f5877lliiI1;

    /* JADX INFO: renamed from: 丨1, reason: contains not printable characters */
    public boolean f58791;

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public boolean f5880i11i;

    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public boolean f5881i11LL;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final DataSource f5882;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final Loader f5878li11 = new Loader("ProgressiveMediaPeriod");

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final ConditionVariable f26115i1 = new ConditionVariable();

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final Runnable f5872ili11 = new Runnable() { // from class: com.google.android.exoplayer2.source.丨lL
        @Override // java.lang.Runnable
        public final void run() {
            this.f5857ill.m5297lL();
        }
    };

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public final Runnable f5864LIl = new Runnable() { // from class: com.google.android.exoplayer2.source.I11L
        @Override // java.lang.Runnable
        public final void run() {
            l.ILil(this.f5531ill);
        }
    };

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public final Handler f26116iI = Util.createHandlerForCurrentLooper();

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public IL[] f5870iILilI = new IL[0];

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public SampleQueue[] f5871iiIIi11 = new SampleQueue[0];

    /* JADX INFO: renamed from: LL, reason: collision with root package name */
    public long f26111LL = -9223372036854775807L;

    /* JADX INFO: renamed from: LiL1, reason: collision with root package name */
    public long f26113LiL1 = -1;

    /* JADX INFO: renamed from: I1IILIIL, reason: collision with root package name */
    public long f26108I1IILIIL = -9223372036854775807L;

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public int f5876lIIiIlL = 1;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.source.丨l丨$I1I */
    public final class I1I implements SampleStream {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final int f5883ill;

        public I1I(int i) {
            this.f5883ill = i;
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        public boolean isReady() {
            return l.this.I11li1(this.f5883ill);
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        public void maybeThrowError() throws IOException {
            l.this.m53011(this.f5883ill);
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        public int readData(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i) {
            return l.this.m5300LLlI1(this.f5883ill, formatHolder, decoderInputBuffer, i);
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        public int skipData(long j) {
            return l.this.m5289L1l(this.f5883ill, j);
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.source.丨l丨$IL1Iii */
    public final class IL1Iii implements Loader.Loadable, IcyDataSource.Listener {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final StatsDataSource f26121I1I;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final Uri f26124ILil;

        /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
        public boolean f5885ILl;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public final ExtractorOutput f26125Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final ProgressiveMediaExtractor f5886IL;

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public volatile boolean f5887IiL;

        /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
        public TrackOutput f5891lIiI;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public final ConditionVariable f5892lLi1LL;

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public long f5893il;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public final PositionHolder f5890iILLL1 = new PositionHolder();

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public boolean f5889L11I = true;

        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
        public long f5888Ll1 = -1;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final long f26122IL1Iii = LoadEventInfo.getNewId();

        /* JADX INFO: renamed from: ILL, reason: collision with root package name */
        public DataSpec f26123ILL = m5305iILLL1(0);

        @Override // com.google.android.exoplayer2.upstream.Loader.Loadable
        public void cancelLoad() {
            this.f5887IiL = true;
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.Loadable
        public void load() {
            int i = 0;
            while (i == 0 && !this.f5887IiL) {
                try {
                    long j = this.f5890iILLL1.position;
                    DataSpec dataSpecM5305iILLL1 = m5305iILLL1(j);
                    this.f26123ILL = dataSpecM5305iILLL1;
                    long jOpen = this.f26121I1I.open(dataSpecM5305iILLL1);
                    this.f5888Ll1 = jOpen;
                    if (jOpen != -1) {
                        this.f5888Ll1 = jOpen + j;
                    }
                    l.this.f5862I = IcyHeaders.parse(this.f26121I1I.getResponseHeaders());
                    DataReader icyDataSource = this.f26121I1I;
                    if (l.this.f5862I != null && l.this.f5862I.metadataInterval != -1) {
                        icyDataSource = new IcyDataSource(this.f26121I1I, l.this.f5862I.metadataInterval, this);
                        TrackOutput trackOutputIIi1 = l.this.iIi1();
                        this.f5891lIiI = trackOutputIIi1;
                        trackOutputIIi1.format(l.f5858l);
                    }
                    this.f5886IL.init(icyDataSource, this.f26124ILil, this.f26121I1I.getResponseHeaders(), j, this.f5888Ll1, this.f26125Ilil);
                    if (l.this.f5862I != null) {
                        this.f5886IL.disableSeekingOnMp3Streams();
                    }
                    if (this.f5889L11I) {
                        this.f5886IL.seek(j, this.f5893il);
                        this.f5889L11I = false;
                    }
                    while (i == 0 && !this.f5887IiL) {
                        try {
                            this.f5892lLi1LL.block();
                            i = this.f5886IL.read(this.f5890iILLL1);
                            long currentInputPosition = this.f5886IL.getCurrentInputPosition();
                            if (currentInputPosition > l.this.f5861ILLIi + j) {
                                this.f5892lLi1LL.close();
                                l.this.f26116iI.post(l.this.f5864LIl);
                                j = currentInputPosition;
                            }
                        } catch (InterruptedException unused) {
                            throw new InterruptedIOException();
                        }
                    }
                    if (i == 1) {
                        i = 0;
                    } else if (this.f5886IL.getCurrentInputPosition() != -1) {
                        this.f5890iILLL1.position = this.f5886IL.getCurrentInputPosition();
                    }
                    DataSourceUtil.closeQuietly(this.f26121I1I);
                } catch (Throwable th) {
                    if (i != 1 && this.f5886IL.getCurrentInputPosition() != -1) {
                        this.f5890iILLL1.position = this.f5886IL.getCurrentInputPosition();
                    }
                    DataSourceUtil.closeQuietly(this.f26121I1I);
                    throw th;
                }
            }
        }

        public IL1Iii(Uri uri, DataSource dataSource, ProgressiveMediaExtractor progressiveMediaExtractor, ExtractorOutput extractorOutput, ConditionVariable conditionVariable) {
            this.f26124ILil = uri;
            this.f26121I1I = new StatsDataSource(dataSource);
            this.f5886IL = progressiveMediaExtractor;
            this.f26125Ilil = extractorOutput;
            this.f5892lLi1LL = conditionVariable;
        }

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public final void m5304IiL(long j, long j2) {
            this.f5890iILLL1.position = j;
            this.f5893il = j2;
            this.f5889L11I = true;
            this.f5885ILl = false;
        }

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public final DataSpec m5305iILLL1(long j) {
            return new DataSpec.Builder().setUri(this.f26124ILil).setPosition(j).setKey(l.this.f5859I1L11L).setFlags(6).setHttpRequestHeaders(l.f26106ILI1Ll).build();
        }

        @Override // com.google.android.exoplayer2.source.IcyDataSource.Listener
        public void onIcyMetadata(ParsableByteArray parsableByteArray) {
            long jMax = !this.f5885ILl ? this.f5893il : Math.max(l.this.m5294lIlii(), this.f5893il);
            int iBytesLeft = parsableByteArray.bytesLeft();
            TrackOutput trackOutput = (TrackOutput) Assertions.checkNotNull(this.f5891lIiI);
            trackOutput.sampleData(parsableByteArray, iBytesLeft);
            trackOutput.sampleMetadata(jMax, 1, iBytesLeft, 0, null);
            this.f5885ILl = true;
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.source.丨l丨$ILil */
    public interface ILil {
        void onSourceInfoRefreshed(long j, boolean z, boolean z2);
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.source.丨l丨$I丨L, reason: invalid class name */
    public static final class IL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final int f26127IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final boolean f26128ILil;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && IL.class == obj.getClass()) {
                IL il2 = (IL) obj;
                if (this.f26127IL1Iii == il2.f26127IL1Iii && this.f26128ILil == il2.f26128ILil) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (this.f26127IL1Iii * 31) + (this.f26128ILil ? 1 : 0);
        }

        public IL(int i, boolean z) {
            this.f26127IL1Iii = i;
            this.f26128ILil = z;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
    public void endTracks() {
        this.f26107I1 = true;
        this.f26116iI.post(this.f5872ili11);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public /* synthetic */ List getStreamKeys(List list) {
        return ILL.IL1Iii(this, list);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public void reevaluateBuffer(long j) {
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public final void m5297lL() {
        if (this.f5875iILiiLl || this.f5880i11i || !this.f26107I1 || this.f26119l1Lll == null) {
            return;
        }
        for (SampleQueue sampleQueue : this.f5871iiIIi11) {
            if (sampleQueue.getUpstreamFormat() == null) {
                return;
            }
        }
        this.f26115i1.close();
        int length = this.f5871iiIIi11.length;
        TrackGroup[] trackGroupArr = new TrackGroup[length];
        boolean[] zArr = new boolean[length];
        for (int i = 0; i < length; i++) {
            Format formatBuild = (Format) Assertions.checkNotNull(this.f5871iiIIi11[i].getUpstreamFormat());
            String str = formatBuild.sampleMimeType;
            boolean zIsAudio = MimeTypes.isAudio(str);
            boolean z = zIsAudio || MimeTypes.isVideo(str);
            zArr[i] = z;
            this.f26109L1iI1 = z | this.f26109L1iI1;
            IcyHeaders icyHeaders = this.f5862I;
            if (icyHeaders != null) {
                if (zIsAudio || this.f5870iILilI[i].f26128ILil) {
                    Metadata metadata = formatBuild.metadata;
                    formatBuild = formatBuild.buildUpon().setMetadata(metadata == null ? new Metadata(icyHeaders) : metadata.copyWithAppendedEntries(icyHeaders)).build();
                }
                if (zIsAudio && formatBuild.averageBitrate == -1 && formatBuild.peakBitrate == -1 && icyHeaders.bitrate != -1) {
                    formatBuild = formatBuild.buildUpon().setAverageBitrate(icyHeaders.bitrate).build();
                }
            }
            trackGroupArr[i] = new TrackGroup(formatBuild.copyWithCryptoType(this.f5863L11.getCryptoType(formatBuild)));
        }
        this.f26120lL = new lLi1LL(new TrackGroupArray(trackGroupArr), zArr);
        this.f5880i11i = true;
        ((MediaPeriod.Callback) Assertions.checkNotNull(this.f5866LlLiLL)).onPrepared(this);
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.source.丨l丨$l丨Li1LL, reason: invalid class name */
    public static final class lLi1LL {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final boolean[] f26129I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final TrackGroupArray f26130IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final boolean[] f26131ILil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final boolean[] f5894IL;

        public lLi1LL(TrackGroupArray trackGroupArray, boolean[] zArr) {
            this.f26130IL1Iii = trackGroupArray;
            this.f26131ILil = zArr;
            int i = trackGroupArray.length;
            this.f26129I1I = new boolean[i];
            this.f5894IL = new boolean[i];
        }
    }

    public static /* synthetic */ void ILil(l lVar) {
        if (lVar.f5875iILiiLl) {
            return;
        }
        ((MediaPeriod.Callback) Assertions.checkNotNull(lVar.f5866LlLiLL)).onContinueLoadingRequested(lVar);
    }

    public static Map LlLI1() {
        HashMap map = new HashMap();
        map.put("Icy-MetaData", "1");
        return Collections.unmodifiableMap(map);
    }

    private boolean iIlLiL() {
        return this.f26111LL != -9223372036854775807L;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final boolean m5286ILl(IL1Iii iL1Iii, int i) {
        SeekMap seekMap;
        if (this.f26113LiL1 != -1 || ((seekMap = this.f26119l1Lll) != null && seekMap.getDurationUs() != -9223372036854775807L)) {
            this.f5869iI1LI = i;
            return true;
        }
        if (this.f5880i11i && !m5287IIi()) {
            this.f5874i1I1I1l = true;
            return false;
        }
        this.f5868iIl1il = this.f5880i11i;
        this.f26114Liil1L1l = 0L;
        this.f5869iI1LI = 0;
        for (SampleQueue sampleQueue : this.f5871iiIIi11) {
            sampleQueue.reset();
        }
        iL1Iii.m5304IiL(0L, 0L);
        return true;
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public final boolean m5287IIi() {
        return this.f5868iIl1il || iIlLiL();
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final TrackOutput m5288L111(IL il2) {
        int length = this.f5871iiIIi11.length;
        for (int i = 0; i < length; i++) {
            if (il2.equals(this.f5870iILilI[i])) {
                return this.f5871iiIIi11[i];
            }
        }
        SampleQueue sampleQueueCreateWithDrm = SampleQueue.createWithDrm(this.f5867iI1iI, this.f26116iI.getLooper(), this.f5863L11, this.f5877lliiI1);
        sampleQueueCreateWithDrm.setUpstreamFormatChangeListener(this);
        int i2 = length + 1;
        IL[] ilArr = (IL[]) Arrays.copyOf(this.f5870iILilI, i2);
        ilArr[length] = il2;
        this.f5870iILilI = (IL[]) Util.castNonNullTypeArray(ilArr);
        SampleQueue[] sampleQueueArr = (SampleQueue[]) Arrays.copyOf(this.f5871iiIIi11, i2);
        sampleQueueArr[length] = sampleQueueCreateWithDrm;
        this.f5871iiIIi11 = (SampleQueue[]) Util.castNonNullTypeArray(sampleQueueArr);
        return sampleQueueCreateWithDrm;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Callback
    /* JADX INFO: renamed from: LL1IL, reason: merged with bridge method [inline-methods] */
    public Loader.LoadErrorAction onLoadError(IL1Iii iL1Iii, long j, long j2, IOException iOException, int i) {
        IL1Iii iL1Iii2;
        Loader.LoadErrorAction loadErrorActionCreateRetryAction;
        Lil(iL1Iii);
        StatsDataSource statsDataSource = iL1Iii.f26121I1I;
        LoadEventInfo loadEventInfo = new LoadEventInfo(iL1Iii.f26122IL1Iii, iL1Iii.f26123ILL, statsDataSource.getLastOpenedUri(), statsDataSource.getLastResponseHeaders(), j, j2, statsDataSource.getBytesRead());
        long retryDelayMsFor = this.f5865LlIl.getRetryDelayMsFor(new LoadErrorHandlingPolicy.LoadErrorInfo(loadEventInfo, new MediaLoadData(1, -1, null, 0, null, Util.usToMs(iL1Iii.f5893il), Util.usToMs(this.f26108I1IILIIL)), iOException, i));
        if (retryDelayMsFor == -9223372036854775807L) {
            loadErrorActionCreateRetryAction = Loader.DONT_RETRY_FATAL;
            iL1Iii2 = iL1Iii;
        } else {
            int iM5295llL1ii = m5295llL1ii();
            iL1Iii2 = iL1Iii;
            loadErrorActionCreateRetryAction = m5286ILl(iL1Iii2, iM5295llL1ii) ? Loader.createRetryAction(iM5295llL1ii > this.f5869iI1LI, retryDelayMsFor) : Loader.DONT_RETRY;
        }
        boolean zIsRetry = loadErrorActionCreateRetryAction.isRetry();
        this.f5860IIiI.loadError(loadEventInfo, 1, -1, null, 0, null, iL1Iii2.f5893il, this.f26108I1IILIIL, iOException, !zIsRetry);
        if (!zIsRetry) {
            this.f5865LlIl.onLoadTaskConcluded(iL1Iii2.f26122IL1Iii);
        }
        return loadErrorActionCreateRetryAction;
    }

    public final void Lil(IL1Iii iL1Iii) {
        if (this.f26113LiL1 == -1) {
            this.f26113LiL1 = iL1Iii.f5888Ll1;
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public boolean continueLoading(long j) {
        if (this.f58791 || this.f5878li11.hasFatalError() || this.f5874i1I1I1l) {
            return false;
        }
        if (this.f5880i11i && this.f26110LI11 == 0) {
            return false;
        }
        boolean zOpen = this.f26115i1.open();
        if (this.f5878li11.isLoading()) {
            return zOpen;
        }
        m5296iILLl();
        return true;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public long getNextLoadPositionUs() {
        if (this.f26110LI11 == 0) {
            return Long.MIN_VALUE;
        }
        return getBufferedPositionUs();
    }

    public TrackOutput iIi1() {
        return m5288L111(new IL(0, true));
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public boolean isLoading() {
        return this.f5878li11.isLoading() && this.f26115i1.isOpen();
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public final void m5291l1IIi1(SeekMap seekMap) {
        this.f26119l1Lll = this.f5862I == null ? seekMap : new SeekMap.Unseekable(-9223372036854775807L);
        this.f26108I1IILIIL = seekMap.getDurationUs();
        boolean z = this.f26113LiL1 == -1 && seekMap.getDurationUs() == -9223372036854775807L;
        this.f26118ill1LI1l = z;
        this.f5876lIIiIlL = z ? 7 : 1;
        this.f26112LLL.onSourceInfoRefreshed(this.f26108I1IILIIL, seekMap.isSeekable(), this.f26118ill1LI1l);
        if (this.f5880i11i) {
            return;
        }
        m5297lL();
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final void m5292lIiI() {
        Assertions.checkState(this.f5880i11i);
        Assertions.checkNotNull(this.f26120lL);
        Assertions.checkNotNull(this.f26119l1Lll);
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Callback
    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void onLoadCompleted(IL1Iii iL1Iii, long j, long j2) {
        SeekMap seekMap;
        if (this.f26108I1IILIIL == -9223372036854775807L && (seekMap = this.f26119l1Lll) != null) {
            boolean zIsSeekable = seekMap.isSeekable();
            long jM5294lIlii = m5294lIlii();
            long j3 = jM5294lIlii == Long.MIN_VALUE ? 0L : jM5294lIlii + 10000;
            this.f26108I1IILIIL = j3;
            this.f26112LLL.onSourceInfoRefreshed(j3, zIsSeekable, this.f26118ill1LI1l);
        }
        StatsDataSource statsDataSource = iL1Iii.f26121I1I;
        LoadEventInfo loadEventInfo = new LoadEventInfo(iL1Iii.f26122IL1Iii, iL1Iii.f26123ILL, statsDataSource.getLastOpenedUri(), statsDataSource.getLastResponseHeaders(), j, j2, statsDataSource.getBytesRead());
        this.f5865LlIl.onLoadTaskConcluded(iL1Iii.f26122IL1Iii);
        this.f5860IIiI.loadCompleted(loadEventInfo, 1, -1, null, 0, null, iL1Iii.f5893il, this.f26108I1IILIIL);
        Lil(iL1Iii);
        this.f58791 = true;
        ((MediaPeriod.Callback) Assertions.checkNotNull(this.f5866LlLiLL)).onContinueLoadingRequested(this);
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final long m5294lIlii() {
        long jMax = Long.MIN_VALUE;
        for (SampleQueue sampleQueue : this.f5871iiIIi11) {
            jMax = Math.max(jMax, sampleQueue.getLargestQueuedTimestampUs());
        }
        return jMax;
    }

    public final boolean llI(boolean[] zArr, long j) {
        int length = this.f5871iiIIi11.length;
        for (int i = 0; i < length; i++) {
            if (!this.f5871iiIIi11[i].seekTo(j, false) && (zArr[i] || !this.f26109L1iI1)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final int m5295llL1ii() {
        int writeIndex = 0;
        for (SampleQueue sampleQueue : this.f5871iiIIi11) {
            writeIndex += sampleQueue.getWriteIndex();
        }
        return writeIndex;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.ReleaseCallback
    public void onLoaderReleased() {
        for (SampleQueue sampleQueue : this.f5871iiIIi11) {
            sampleQueue.release();
        }
        this.f26117iIilII1.release();
    }

    @Override // com.google.android.exoplayer2.source.SampleQueue.UpstreamFormatChangedListener
    public void onUpstreamFormatChanged(Format format) {
        this.f26116iI.post(this.f5872ili11);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public void prepare(MediaPeriod.Callback callback, long j) {
        this.f5866LlLiLL = callback;
        this.f26115i1.open();
        m5296iILLl();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long readDiscontinuity() {
        if (!this.f5868iIl1il) {
            return -9223372036854775807L;
        }
        if (!this.f58791 && m5295llL1ii() <= this.f5869iI1LI) {
            return -9223372036854775807L;
        }
        this.f5868iIl1il = false;
        return this.f26114Liil1L1l;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
    public void seekMap(final SeekMap seekMap) {
        this.f26116iI.post(new Runnable() { // from class: com.google.android.exoplayer2.source.llliI
            @Override // java.lang.Runnable
            public final void run() {
                this.f5741ill.m5291l1IIi1(seekMap);
            }
        });
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
    public TrackOutput track(int i, int i2) {
        return m5288L111(new IL(i, false));
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public final void m5296iILLl() {
        IL1Iii iL1Iii = new IL1Iii(this.f5873ill, this.f5882, this.f26117iIilII1, this, this.f26115i1);
        if (this.f5880i11i) {
            Assertions.checkState(iIlLiL());
            long j = this.f26108I1IILIIL;
            if (j != -9223372036854775807L && this.f26111LL > j) {
                this.f58791 = true;
                this.f26111LL = -9223372036854775807L;
                return;
            }
            iL1Iii.m5304IiL(((SeekMap) Assertions.checkNotNull(this.f26119l1Lll)).getSeekPoints(this.f26111LL).first.position, this.f26111LL);
            for (SampleQueue sampleQueue : this.f5871iiIIi11) {
                sampleQueue.setStartTimeUs(this.f26111LL);
            }
            this.f26111LL = -9223372036854775807L;
        }
        this.f5869iI1LI = m5295llL1ii();
        this.f5860IIiI.loadStarted(new LoadEventInfo(iL1Iii.f26122IL1Iii, iL1Iii.f26123ILL, this.f5878li11.startLoading(iL1Iii, this, this.f5865LlIl.getMinimumLoadableRetryCount(this.f5876lIIiIlL))), 1, -1, null, 0, null, iL1Iii.f5893il, this.f26108I1IILIIL);
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public void m5298l() throws IOException {
        this.f5878li11.maybeThrowError(this.f5865LlIl.getMinimumLoadableRetryCount(this.f5876lIIiIlL));
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public void m5299() {
        if (this.f5880i11i) {
            for (SampleQueue sampleQueue : this.f5871iiIIi11) {
                sampleQueue.preRelease();
            }
        }
        this.f5878li11.release(this);
        this.f26116iI.removeCallbacksAndMessages(null);
        this.f5866LlLiLL = null;
        this.f5875iILiiLl = true;
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public void m53011(int i) throws IOException {
        this.f5871iiIIi11[i].maybeThrowError();
        m5298l();
    }

    public l(Uri uri, DataSource dataSource, ProgressiveMediaExtractor progressiveMediaExtractor, DrmSessionManager drmSessionManager, DrmSessionEventListener.EventDispatcher eventDispatcher, LoadErrorHandlingPolicy loadErrorHandlingPolicy, MediaSourceEventListener.EventDispatcher eventDispatcher2, ILil iLil, Allocator allocator, String str, int i) {
        this.f5873ill = uri;
        this.f5882 = dataSource;
        this.f5863L11 = drmSessionManager;
        this.f5877lliiI1 = eventDispatcher;
        this.f5865LlIl = loadErrorHandlingPolicy;
        this.f5860IIiI = eventDispatcher2;
        this.f26112LLL = iLil;
        this.f5867iI1iI = allocator;
        this.f5859I1L11L = str;
        this.f5861ILLIi = i;
        this.f26117iIilII1 = progressiveMediaExtractor;
    }

    public final void I11L(int i) {
        m5292lIiI();
        lLi1LL lli1ll = this.f26120lL;
        boolean[] zArr = lli1ll.f5894IL;
        if (!zArr[i]) {
            Format format = lli1ll.f26130IL1Iii.get(i).getFormat(0);
            this.f5860IIiI.downstreamFormatChanged(MimeTypes.getTrackType(format.sampleMimeType), format, 0, null, this.f26114Liil1L1l);
            zArr[i] = true;
        }
    }

    public boolean I11li1(int i) {
        if (!m5287IIi() && this.f5871iiIIi11[i].isReady(this.f58791)) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public int m5289L1l(int i, long j) throws Throwable {
        if (m5287IIi()) {
            return 0;
        }
        I11L(i);
        SampleQueue sampleQueue = this.f5871iiIIi11[i];
        int skipCount = sampleQueue.getSkipCount(j, this.f58791);
        sampleQueue.skip(skipCount);
        if (skipCount == 0) {
            llliI(i);
        }
        return skipCount;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Callback
    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void onLoadCanceled(IL1Iii iL1Iii, long j, long j2, boolean z) {
        StatsDataSource statsDataSource = iL1Iii.f26121I1I;
        LoadEventInfo loadEventInfo = new LoadEventInfo(iL1Iii.f26122IL1Iii, iL1Iii.f26123ILL, statsDataSource.getLastOpenedUri(), statsDataSource.getLastResponseHeaders(), j, j2, statsDataSource.getBytesRead());
        this.f5865LlIl.onLoadTaskConcluded(iL1Iii.f26122IL1Iii);
        this.f5860IIiI.loadCanceled(loadEventInfo, 1, -1, null, 0, null, iL1Iii.f5893il, this.f26108I1IILIIL);
        if (!z) {
            Lil(iL1Iii);
            for (SampleQueue sampleQueue : this.f5871iiIIi11) {
                sampleQueue.reset();
            }
            if (this.f26110LI11 > 0) {
                ((MediaPeriod.Callback) Assertions.checkNotNull(this.f5866LlLiLL)).onContinueLoadingRequested(this);
            }
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public void discardBuffer(long j, boolean z) {
        m5292lIiI();
        if (!iIlLiL()) {
            boolean[] zArr = this.f26120lL.f26129I1I;
            int length = this.f5871iiIIi11.length;
            for (int i = 0; i < length; i++) {
                this.f5871iiIIi11[i].discardTo(j, z, zArr[i]);
            }
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long getAdjustedSeekPositionUs(long j, SeekParameters seekParameters) {
        m5292lIiI();
        if (!this.f26119l1Lll.isSeekable()) {
            return 0L;
        }
        SeekMap.SeekPoints seekPoints = this.f26119l1Lll.getSeekPoints(j);
        return seekParameters.resolveSeekPositionUs(j, seekPoints.first.timeUs, seekPoints.second.timeUs);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public long getBufferedPositionUs() {
        long jM5294lIlii;
        m5292lIiI();
        boolean[] zArr = this.f26120lL.f26131ILil;
        if (this.f58791) {
            return Long.MIN_VALUE;
        }
        if (iIlLiL()) {
            return this.f26111LL;
        }
        if (this.f26109L1iI1) {
            int length = this.f5871iiIIi11.length;
            jM5294lIlii = Long.MAX_VALUE;
            for (int i = 0; i < length; i++) {
                if (zArr[i] && !this.f5871iiIIi11[i].isLastSampleQueued()) {
                    jM5294lIlii = Math.min(jM5294lIlii, this.f5871iiIIi11[i].getLargestQueuedTimestampUs());
                }
            }
        } else {
            jM5294lIlii = Long.MAX_VALUE;
        }
        if (jM5294lIlii == Long.MAX_VALUE) {
            jM5294lIlii = m5294lIlii();
        }
        if (jM5294lIlii == Long.MIN_VALUE) {
            return this.f26114Liil1L1l;
        }
        return jM5294lIlii;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public TrackGroupArray getTrackGroups() {
        m5292lIiI();
        return this.f26120lL.f26130IL1Iii;
    }

    public final void llliI(int i) {
        m5292lIiI();
        boolean[] zArr = this.f26120lL.f26131ILil;
        if (this.f5874i1I1I1l && zArr[i]) {
            if (!this.f5871iiIIi11[i].isReady(false)) {
                this.f26111LL = 0L;
                this.f5874i1I1I1l = false;
                this.f5868iIl1il = true;
                this.f26114Liil1L1l = 0L;
                this.f5869iI1LI = 0;
                for (SampleQueue sampleQueue : this.f5871iiIIi11) {
                    sampleQueue.reset();
                }
                ((MediaPeriod.Callback) Assertions.checkNotNull(this.f5866LlLiLL)).onContinueLoadingRequested(this);
            }
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public void maybeThrowPrepareError() throws IOException {
        m5298l();
        if (this.f58791 && !this.f5880i11i) {
            throw ParserException.createForMalformedContainer("Loading finished before preparation is complete.", null);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long seekToUs(long j) {
        m5292lIiI();
        boolean[] zArr = this.f26120lL.f26131ILil;
        if (!this.f26119l1Lll.isSeekable()) {
            j = 0;
        }
        int i = 0;
        this.f5868iIl1il = false;
        this.f26114Liil1L1l = j;
        if (iIlLiL()) {
            this.f26111LL = j;
            return j;
        }
        if (this.f5876lIIiIlL == 7 || !llI(zArr, j)) {
            this.f5874i1I1I1l = false;
            this.f26111LL = j;
            this.f58791 = false;
            if (this.f5878li11.isLoading()) {
                SampleQueue[] sampleQueueArr = this.f5871iiIIi11;
                int length = sampleQueueArr.length;
                while (i < length) {
                    sampleQueueArr[i].discardToEnd();
                    i++;
                }
                this.f5878li11.cancelLoading();
                return j;
            }
            this.f5878li11.clearFatalError();
            SampleQueue[] sampleQueueArr2 = this.f5871iiIIi11;
            int length2 = sampleQueueArr2.length;
            while (i < length2) {
                sampleQueueArr2[i].reset();
                i++;
            }
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long selectTracks(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j) {
        boolean z;
        ExoTrackSelection exoTrackSelection;
        boolean z2;
        boolean z3;
        m5292lIiI();
        lLi1LL lli1ll = this.f26120lL;
        TrackGroupArray trackGroupArray = lli1ll.f26130IL1Iii;
        boolean[] zArr3 = lli1ll.f26129I1I;
        int i = this.f26110LI11;
        int i2 = 0;
        for (int i3 = 0; i3 < exoTrackSelectionArr.length; i3++) {
            SampleStream sampleStream = sampleStreamArr[i3];
            if (sampleStream != null && (exoTrackSelectionArr[i3] == null || !zArr[i3])) {
                int i4 = ((I1I) sampleStream).f5883ill;
                Assertions.checkState(zArr3[i4]);
                this.f26110LI11--;
                zArr3[i4] = false;
                sampleStreamArr[i3] = null;
            }
        }
        if (!this.f5881i11LL ? j != 0 : i == 0) {
            z = true;
        } else {
            z = false;
        }
        for (int i5 = 0; i5 < exoTrackSelectionArr.length; i5++) {
            if (sampleStreamArr[i5] == null && (exoTrackSelection = exoTrackSelectionArr[i5]) != null) {
                if (exoTrackSelection.length() == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                Assertions.checkState(z2);
                if (exoTrackSelection.getIndexInTrackGroup(0) == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                Assertions.checkState(z3);
                int iIndexOf = trackGroupArray.indexOf(exoTrackSelection.getTrackGroup());
                Assertions.checkState(!zArr3[iIndexOf]);
                this.f26110LI11++;
                zArr3[iIndexOf] = true;
                sampleStreamArr[i5] = new I1I(iIndexOf);
                zArr2[i5] = true;
                if (!z) {
                    SampleQueue sampleQueue = this.f5871iiIIi11[iIndexOf];
                    if (!sampleQueue.seekTo(j, true) && sampleQueue.getReadIndex() != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
            }
        }
        if (this.f26110LI11 == 0) {
            this.f5874i1I1I1l = false;
            this.f5868iIl1il = false;
            if (this.f5878li11.isLoading()) {
                SampleQueue[] sampleQueueArr = this.f5871iiIIi11;
                int length = sampleQueueArr.length;
                while (i2 < length) {
                    sampleQueueArr[i2].discardToEnd();
                    i2++;
                }
                this.f5878li11.cancelLoading();
            } else {
                SampleQueue[] sampleQueueArr2 = this.f5871iiIIi11;
                int length2 = sampleQueueArr2.length;
                while (i2 < length2) {
                    sampleQueueArr2[i2].reset();
                    i2++;
                }
            }
        } else if (z) {
            j = seekToUs(j);
            while (i2 < sampleStreamArr.length) {
                if (sampleStreamArr[i2] != null) {
                    zArr2[i2] = true;
                }
                i2++;
            }
        }
        this.f5881i11LL = true;
        return j;
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public int m5300LLlI1(int i, FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i2) {
        if (m5287IIi()) {
            return -3;
        }
        I11L(i);
        int i3 = this.f5871iiIIi11[i].read(formatHolder, decoderInputBuffer, i2, this.f58791);
        if (i3 == -3) {
            llliI(i);
        }
        return i3;
    }
}
