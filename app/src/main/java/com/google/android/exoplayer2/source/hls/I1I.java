package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import androidx.media3.exoplayer.hls.HlsMediaChunk;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.DefaultExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.Id3Decoder;
import com.google.android.exoplayer2.metadata.id3.PrivFrame;
import com.google.android.exoplayer2.source.chunk.MediaChunk;
import com.google.android.exoplayer2.source.hls.HlsChunkSource;
import com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSourceUtil;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import com.google.android.exoplayer2.util.UriUtil;
import com.google.common.collect.ImmutableList;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.math.BigInteger;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class I1I extends MediaChunk {

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public static final AtomicInteger f5697lIII = new AtomicInteger();

    /* JADX INFO: renamed from: I11L, reason: collision with root package name */
    public volatile boolean f25997I11L;

    /* JADX INFO: renamed from: I11li1, reason: collision with root package name */
    public int f25998I11li1;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final Uri f25999I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final int f26000IL1Iii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public final TimestampAdjuster f26001ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final int f26002ILil;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final DrmInitData f5698ILl;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final int f26003Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final boolean f5699IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final HlsMediaChunkExtractor f5700IiL;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public final Id3Decoder f26004Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public final ParsableByteArray f26005LlLI1;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final HlsExtractorFactory f5701Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final boolean f5702L11I;

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public boolean f5703LlLLL;

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public HlsMediaChunkExtractor f26006iIi1;

    /* JADX INFO: renamed from: iIlLiL, reason: collision with root package name */
    public HlsSampleStreamWrapper f26007iIlLiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final DataSpec f5704iILLL1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final List f5705lIiI;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final boolean f5706lIlii;

    /* JADX INFO: renamed from: llliI, reason: collision with root package name */
    public boolean f26008llliI;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final boolean f5707llL1ii;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final DataSource f5708lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final boolean f5709il;

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public boolean f5710lL;

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public ImmutableList f5711l;

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public boolean f57121;

    public I1I(HlsExtractorFactory hlsExtractorFactory, DataSource dataSource, DataSpec dataSpec, Format format, boolean z, DataSource dataSource2, DataSpec dataSpec2, boolean z2, Uri uri, List list, int i, Object obj, long j, long j2, long j3, int i2, boolean z3, int i3, boolean z4, boolean z5, TimestampAdjuster timestampAdjuster, DrmInitData drmInitData, HlsMediaChunkExtractor hlsMediaChunkExtractor, Id3Decoder id3Decoder, ParsableByteArray parsableByteArray, boolean z6) {
        super(dataSource, dataSpec, format, i, obj, j, j2, j3);
        this.f5707llL1ii = z;
        this.f26003Ilil = i2;
        this.f5703LlLLL = z3;
        this.f26002ILil = i3;
        this.f5704iILLL1 = dataSpec2;
        this.f5708lLi1LL = dataSource2;
        this.f5710lL = dataSpec2 != null;
        this.f5706lIlii = z2;
        this.f25999I1I = uri;
        this.f5702L11I = z5;
        this.f26001ILL = timestampAdjuster;
        this.f5709il = z4;
        this.f5701Ll1 = hlsExtractorFactory;
        this.f5705lIiI = list;
        this.f5698ILl = drmInitData;
        this.f5700IiL = hlsMediaChunkExtractor;
        this.f26004Lil = id3Decoder;
        this.f26005LlLI1 = parsableByteArray;
        this.f5699IL = z6;
        this.f5711l = ImmutableList.of();
        this.f26000IL1Iii = f5697lIII.getAndIncrement();
    }

    public static I1I ILil(HlsExtractorFactory hlsExtractorFactory, DataSource dataSource, Format format, long j, HlsMediaPlaylist hlsMediaPlaylist, HlsChunkSource.IL il2, Uri uri, List list, int i, Object obj, boolean z, TimestampAdjusterProvider timestampAdjusterProvider, I1I i1i, byte[] bArr, byte[] bArr2, boolean z2) {
        boolean z3;
        DataSource dataSourceIL1Iii;
        DataSpec dataSpec;
        boolean z4;
        Uri uri2;
        Id3Decoder id3Decoder;
        ParsableByteArray parsableByteArray;
        HlsMediaChunkExtractor hlsMediaChunkExtractor;
        HlsMediaPlaylist.SegmentBase segmentBase = il2.f25968IL1Iii;
        DataSpec dataSpecBuild = new DataSpec.Builder().setUri(UriUtil.resolveToUri(hlsMediaPlaylist.baseUri, segmentBase.url)).setPosition(segmentBase.byteRangeOffset).setLength(segmentBase.byteRangeLength).setFlags(il2.f5663IL ? 8 : 0).build();
        boolean z5 = bArr != null;
        DataSource dataSourceIL1Iii2 = IL1Iii(dataSource, bArr, z5 ? m5158IL((String) Assertions.checkNotNull(segmentBase.encryptionIV)) : null);
        HlsMediaPlaylist.Segment segment = segmentBase.initializationSegment;
        if (segment != null) {
            boolean z6 = bArr2 != null;
            byte[] bArrM5158IL = z6 ? m5158IL((String) Assertions.checkNotNull(segment.encryptionIV)) : null;
            z3 = true;
            DataSpec dataSpec2 = new DataSpec(UriUtil.resolveToUri(hlsMediaPlaylist.baseUri, segment.url), segment.byteRangeOffset, segment.byteRangeLength);
            dataSourceIL1Iii = IL1Iii(dataSource, bArr2, bArrM5158IL);
            z4 = z6;
            dataSpec = dataSpec2;
        } else {
            z3 = true;
            dataSourceIL1Iii = null;
            dataSpec = null;
            z4 = false;
        }
        long j2 = j + segmentBase.relativeStartTimeUs;
        long j3 = j2 + segmentBase.durationUs;
        int i2 = hlsMediaPlaylist.discontinuitySequence + segmentBase.relativeDiscontinuitySequence;
        if (i1i != null) {
            DataSpec dataSpec3 = i1i.f5704iILLL1;
            boolean z7 = (dataSpec == dataSpec3 || (dataSpec != null && dataSpec3 != null && dataSpec.uri.equals(dataSpec3.uri) && dataSpec.position == i1i.f5704iILLL1.position)) ? z3 : false;
            uri2 = uri;
            boolean z8 = (uri2.equals(i1i.f25999I1I) && i1i.f26008llliI) ? z3 : false;
            id3Decoder = i1i.f26004Lil;
            parsableByteArray = i1i.f26005LlLI1;
            hlsMediaChunkExtractor = (z7 && z8 && !i1i.f57121 && i1i.f26002ILil == i2) ? i1i.f26006iIi1 : null;
        } else {
            uri2 = uri;
            id3Decoder = new Id3Decoder();
            parsableByteArray = new ParsableByteArray(10);
            hlsMediaChunkExtractor = null;
        }
        return new I1I(hlsExtractorFactory, dataSourceIL1Iii2, dataSpecBuild, format, z5, dataSourceIL1Iii, dataSpec, z4, uri2, list, i, obj, j2, j3, il2.f25969ILil, il2.f25967I1I, !il2.f5663IL, i2, segmentBase.hasGapTag, z, timestampAdjusterProvider.getAdjuster(i2), segmentBase.drmInitData, hlsMediaChunkExtractor, id3Decoder, parsableByteArray, z2);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static boolean m5157ILl(I1I i1i, Uri uri, HlsMediaPlaylist hlsMediaPlaylist, HlsChunkSource.IL il2, long j) {
        if (i1i == null) {
            return false;
        }
        if (uri.equals(i1i.f25999I1I) && i1i.f26008llliI) {
            return false;
        }
        return !m5159iILLL1(il2, hlsMediaPlaylist) || j + il2.f25968IL1Iii.relativeStartTimeUs < i1i.endTimeUs;
    }

    public final void I1I(DataSource dataSource, DataSpec dataSpec, boolean z) {
        DataSpec dataSpecSubrange;
        long position;
        long j;
        if (z) {
            z = this.f25998I11li1 != 0;
            dataSpecSubrange = dataSpec;
        } else {
            dataSpecSubrange = dataSpec.subrange(this.f25998I11li1);
        }
        try {
            DefaultExtractorInput defaultExtractorInputM5161Ll1 = m5161Ll1(dataSource, dataSpecSubrange);
            if (z) {
                defaultExtractorInputM5161Ll1.skipFully(this.f25998I11li1);
            }
            while (!this.f25997I11L && this.f26006iIi1.read(defaultExtractorInputM5161Ll1)) {
                try {
                    try {
                    } catch (EOFException e) {
                        if ((this.trackFormat.roleFlags & 16384) == 0) {
                            throw e;
                        }
                        this.f26006iIi1.onTruncatedSegmentParsed();
                        position = defaultExtractorInputM5161Ll1.getPosition();
                        j = dataSpec.position;
                    }
                } catch (Throwable th) {
                    this.f25998I11li1 = (int) (defaultExtractorInputM5161Ll1.getPosition() - dataSpec.position);
                    throw th;
                }
            }
            position = defaultExtractorInputM5161Ll1.getPosition();
            j = dataSpec.position;
            this.f25998I11li1 = (int) (position - j);
        } finally {
            DataSourceUtil.closeQuietly(dataSource);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Loadable
    public void cancelLoad() {
        this.f25997I11L = true;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public void m5163lIiI() {
        this.f5703LlLLL = true;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m5164lLi1LL() {
        this.f57121 = true;
    }

    public static DataSource IL1Iii(DataSource dataSource, byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            return dataSource;
        }
        Assertions.checkNotNull(bArr2);
        return new IL1Iii(dataSource, bArr, bArr2);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static boolean m5159iILLL1(HlsChunkSource.IL il2, HlsMediaPlaylist hlsMediaPlaylist) {
        HlsMediaPlaylist.SegmentBase segmentBase = il2.f25968IL1Iii;
        if (!(segmentBase instanceof HlsMediaPlaylist.Part)) {
            return hlsMediaPlaylist.hasIndependentSegments;
        }
        if (((HlsMediaPlaylist.Part) segmentBase).isIndependent) {
            return true;
        }
        return il2.f25967I1I == 0 && hlsMediaPlaylist.hasIndependentSegments;
    }

    public void Ilil(HlsSampleStreamWrapper hlsSampleStreamWrapper, ImmutableList immutableList) {
        this.f26007iIlLiL = hlsSampleStreamWrapper;
        this.f5711l = immutableList;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public boolean m5160IiL() {
        return this.f5703LlLLL;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final void m5162L11I() throws InterruptedIOException {
        try {
            this.f26001ILL.sharedInitializeOrWait(this.f5702L11I, this.startTimeUs);
            I1I(this.dataSource, this.dataSpec, this.f5707llL1ii);
        } catch (InterruptedException unused) {
            throw new InterruptedIOException();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getFirstSampleIndex(int i) {
        Assertions.checkState(!this.f5699IL);
        if (i >= this.f5711l.size()) {
            return 0;
        }
        return ((Integer) this.f5711l.get(i)).intValue();
    }

    @Override // com.google.android.exoplayer2.source.chunk.MediaChunk
    public boolean isLoadCompleted() {
        return this.f26008llliI;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Loadable
    public void load() throws InterruptedIOException {
        HlsMediaChunkExtractor hlsMediaChunkExtractor;
        Assertions.checkNotNull(this.f26007iIlLiL);
        if (this.f26006iIi1 == null && (hlsMediaChunkExtractor = this.f5700IiL) != null && hlsMediaChunkExtractor.isReusable()) {
            this.f26006iIi1 = this.f5700IiL;
            this.f5710lL = false;
        }
        m5165il();
        if (this.f25997I11L) {
            return;
        }
        if (!this.f5709il) {
            m5162L11I();
        }
        this.f26008llliI = !this.f25997I11L;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final void m5165il() {
        if (this.f5710lL) {
            Assertions.checkNotNull(this.f5708lLi1LL);
            Assertions.checkNotNull(this.f5704iILLL1);
            I1I(this.f5708lLi1LL, this.f5704iILLL1, this.f5706lIlii);
            this.f25998I11li1 = 0;
            this.f5710lL = false;
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static byte[] m5158IL(String str) {
        int length;
        if (p016IiL.I1I.Ilil(str).startsWith("0x")) {
            str = str.substring(2);
        }
        byte[] byteArray = new BigInteger(str, 16).toByteArray();
        byte[] bArr = new byte[16];
        if (byteArray.length > 16) {
            length = byteArray.length - 16;
        } else {
            length = 0;
        }
        System.arraycopy(byteArray, length, bArr, (16 - byteArray.length) + length, byteArray.length - length);
        return bArr;
    }

    public final long ILL(ExtractorInput extractorInput) throws Throwable {
        extractorInput.resetPeekPosition();
        try {
            this.f26005LlLI1.reset(10);
            extractorInput.peekFully(this.f26005LlLI1.getData(), 0, 10);
        } catch (EOFException unused) {
        }
        if (this.f26005LlLI1.readUnsignedInt24() != 4801587) {
            return -9223372036854775807L;
        }
        this.f26005LlLI1.skipBytes(3);
        int synchSafeInt = this.f26005LlLI1.readSynchSafeInt();
        int i = synchSafeInt + 10;
        if (i > this.f26005LlLI1.capacity()) {
            byte[] data = this.f26005LlLI1.getData();
            this.f26005LlLI1.reset(i);
            System.arraycopy(data, 0, this.f26005LlLI1.getData(), 0, 10);
        }
        extractorInput.peekFully(this.f26005LlLI1.getData(), 10, synchSafeInt);
        Metadata metadataDecode = this.f26004Lil.decode(this.f26005LlLI1.getData(), synchSafeInt);
        if (metadataDecode == null) {
            return -9223372036854775807L;
        }
        int length = metadataDecode.length();
        for (int i2 = 0; i2 < length; i2++) {
            Metadata.Entry entry = metadataDecode.get(i2);
            if (entry instanceof PrivFrame) {
                PrivFrame privFrame = (PrivFrame) entry;
                if (HlsMediaChunk.PRIV_TIMESTAMP_FRAME_OWNER.equals(privFrame.owner)) {
                    System.arraycopy(privFrame.privateData, 0, this.f26005LlLI1.getData(), 0, 8);
                    this.f26005LlLI1.setPosition(0);
                    this.f26005LlLI1.setLimit(8);
                    return this.f26005LlLI1.readLong() & 8589934591L;
                }
            }
        }
        return -9223372036854775807L;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final DefaultExtractorInput m5161Ll1(DataSource dataSource, DataSpec dataSpec) throws Throwable {
        HlsMediaChunkExtractor hlsMediaChunkExtractorCreateExtractor;
        long jAdjustTsTimestamp;
        DefaultExtractorInput defaultExtractorInput = new DefaultExtractorInput(dataSource, dataSpec.position, dataSource.open(dataSpec));
        if (this.f26006iIi1 == null) {
            long jILL = ILL(defaultExtractorInput);
            defaultExtractorInput.resetPeekPosition();
            HlsMediaChunkExtractor hlsMediaChunkExtractor = this.f5700IiL;
            if (hlsMediaChunkExtractor != null) {
                hlsMediaChunkExtractorCreateExtractor = hlsMediaChunkExtractor.recreate();
            } else {
                hlsMediaChunkExtractorCreateExtractor = this.f5701Ll1.createExtractor(dataSpec.uri, this.trackFormat, this.f5705lIiI, this.f26001ILL, dataSource.getResponseHeaders(), defaultExtractorInput);
            }
            this.f26006iIi1 = hlsMediaChunkExtractorCreateExtractor;
            if (hlsMediaChunkExtractorCreateExtractor.isPackedAudioExtractor()) {
                HlsSampleStreamWrapper hlsSampleStreamWrapper = this.f26007iIlLiL;
                if (jILL != -9223372036854775807L) {
                    jAdjustTsTimestamp = this.f26001ILL.adjustTsTimestamp(jILL);
                } else {
                    jAdjustTsTimestamp = this.startTimeUs;
                }
                hlsSampleStreamWrapper.LLL(jAdjustTsTimestamp);
            } else {
                this.f26007iIlLiL.LLL(0L);
            }
            this.f26007iIlLiL.m5153LLlI1();
            this.f26006iIi1.init(this.f26007iIlLiL);
        }
        this.f26007iIlLiL.m5136LlIl(this.f5698ILl);
        return defaultExtractorInput;
    }
}
