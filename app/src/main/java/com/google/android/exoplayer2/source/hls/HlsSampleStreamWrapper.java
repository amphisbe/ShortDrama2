package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseIntArray;
import androidx.media3.exoplayer.hls.HlsMediaChunk;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import com.google.android.exoplayer2.drm.DrmSessionManager;
import com.google.android.exoplayer2.extractor.DummyTrackOutput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.IL;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import com.google.android.exoplayer2.metadata.emsg.EventMessageDecoder;
import com.google.android.exoplayer2.metadata.id3.PrivFrame;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.MediaLoadData;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.source.SampleQueue;
import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.source.SequenceableLoader;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.chunk.Chunk;
import com.google.android.exoplayer2.source.hls.HlsChunkSource;
import com.google.android.exoplayer2.trackselection.TrackSelectionUtil;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.DataReader;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.LllL;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class HlsSampleStreamWrapper implements Loader.Callback, Loader.ReleaseCallback, SequenceableLoader, ExtractorOutput, SampleQueue.UpstreamFormatChangedListener {

    /* JADX INFO: renamed from: lLIL1, reason: collision with root package name */
    public static final Set f25970lLIL1 = Collections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public I1I[] f25971I1;

    /* JADX INFO: renamed from: I1IILIIL, reason: collision with root package name */
    public int f25972I1IILIIL;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final Format f5665IIiI;

    /* JADX INFO: renamed from: ILI1Ll, reason: collision with root package name */
    public boolean[] f25973ILI1Ll;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final MediaSourceEventListener.EventDispatcher f5666ILLIi;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public final ArrayList f5667I;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final HlsChunkSource f5668L11;

    /* JADX INFO: renamed from: L1iI1, reason: collision with root package name */
    public Set f25974L1iI1;

    /* JADX INFO: renamed from: LI11, reason: collision with root package name */
    public Format f25975LI11;

    /* JADX INFO: renamed from: LII, reason: collision with root package name */
    public long f25976LII;

    /* JADX INFO: renamed from: LIlLi, reason: collision with root package name */
    public boolean f25977LIlLi;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public final Runnable f5669LIl;

    /* JADX INFO: renamed from: LL, reason: collision with root package name */
    public TrackGroupArray f25978LL;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final DrmSessionEventListener.EventDispatcher f25979LLL;

    /* JADX INFO: renamed from: LiL1, reason: collision with root package name */
    public Format f25980LiL1;

    /* JADX INFO: renamed from: Liil1L1l, reason: collision with root package name */
    public boolean f25981Liil1L1l;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final Allocator f5670LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public final Handler f5671LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final ArrayList f25982i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public final Runnable f25983iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final LoadErrorHandlingPolicy f5672iI1iI;

    /* JADX INFO: renamed from: iIl1il丨, reason: contains not printable characters */
    public int f5673iIl1il;

    /* JADX INFO: renamed from: iIlL1, reason: collision with root package name */
    public DrmInitData f25985iIlL1;

    /* JADX INFO: renamed from: iI丨1LI, reason: contains not printable characters */
    public int[] f5674iI1LI;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public Chunk f5675iILilI;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public final Map f5676iiIIi11;

    /* JADX INFO: renamed from: iil1丨, reason: contains not printable characters */
    public long f5677iil1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final List f5678ili11;

    /* JADX INFO: renamed from: ill1LI1l, reason: collision with root package name */
    public int f25986ill1LI1l;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final int f5679ill;

    /* JADX INFO: renamed from: i丨1I1I1l, reason: contains not printable characters */
    public Set f5680i1I1I1l;

    /* JADX INFO: renamed from: i丨ILiiLl, reason: contains not printable characters */
    public boolean f5681iILiiLl;

    /* JADX INFO: renamed from: l1Lll, reason: collision with root package name */
    public TrackOutput f25987l1Lll;

    /* JADX INFO: renamed from: lI1I1, reason: collision with root package name */
    public boolean f25988lI1I1;

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public boolean f5682lIIiIlL;

    /* JADX INFO: renamed from: lL, reason: collision with root package name */
    public SparseIntArray f25989lL;

    /* JADX INFO: renamed from: li, reason: collision with root package name */
    public boolean f25990li;

    /* JADX INFO: renamed from: l丨, reason: contains not printable characters */
    public boolean[] f5683l;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final DrmSessionManager f5684lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final int f5685li11;

    /* JADX INFO: renamed from: 丨1, reason: contains not printable characters */
    public int f56861;

    /* JADX INFO: renamed from: 丨1丨iIl, reason: contains not printable characters */
    public long f56871iIl;

    /* JADX INFO: renamed from: 丨ILI, reason: contains not printable characters */
    public com.google.android.exoplayer2.source.hls.I1I f5688ILI;

    /* JADX INFO: renamed from: 丨IillIi, reason: contains not printable characters */
    public boolean f5689IillIi;

    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public boolean f5691i11LL;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final Callback f5692;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final Loader f5664I1L11L = new Loader("Loader:HlsSampleStreamWrapper");

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final HlsChunkSource.HlsChunkHolder f25984iIilII1 = new HlsChunkSource.HlsChunkHolder();

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public int[] f5690i11i = new int[0];

    public interface Callback extends SequenceableLoader.Callback<HlsSampleStreamWrapper> {
        void onPlaylistRefreshRequired(Uri uri);

        void onPrepared();
    }

    public static final class I1I extends SampleQueue {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Map f25991IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public DrmInitData f25992ILil;

        public final Metadata ILil(Metadata metadata) {
            if (metadata == null) {
                return null;
            }
            int length = metadata.length();
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    i2 = -1;
                    break;
                }
                Metadata.Entry entry = metadata.get(i2);
                if ((entry instanceof PrivFrame) && HlsMediaChunk.PRIV_TIMESTAMP_FRAME_OWNER.equals(((PrivFrame) entry).owner)) {
                    break;
                }
                i2++;
            }
            if (i2 == -1) {
                return metadata;
            }
            if (length == 1) {
                return null;
            }
            Metadata.Entry[] entryArr = new Metadata.Entry[length - 1];
            while (i < length) {
                if (i != i2) {
                    entryArr[i < i2 ? i : i - 1] = metadata.get(i);
                }
                i++;
            }
            return new Metadata(entryArr);
        }

        public I1I(Allocator allocator, Looper looper, DrmSessionManager drmSessionManager, DrmSessionEventListener.EventDispatcher eventDispatcher, Map map) {
            super(allocator, looper, drmSessionManager, eventDispatcher);
            this.f25991IL1Iii = map;
        }

        public void I1I(DrmInitData drmInitData) {
            this.f25992ILil = drmInitData;
            invalidateUpstreamFormatAdjustment();
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public void m5156IL(com.google.android.exoplayer2.source.hls.I1I i1i) {
            sourceId(i1i.f26000IL1Iii);
        }

        @Override // com.google.android.exoplayer2.source.SampleQueue
        public Format getAdjustedUpstreamFormat(Format format) {
            DrmInitData drmInitData;
            DrmInitData drmInitData2 = this.f25992ILil;
            if (drmInitData2 == null) {
                drmInitData2 = format.drmInitData;
            }
            if (drmInitData2 != null && (drmInitData = (DrmInitData) this.f25991IL1Iii.get(drmInitData2.schemeType)) != null) {
                drmInitData2 = drmInitData;
            }
            Metadata metadataILil = ILil(format.metadata);
            if (drmInitData2 != format.drmInitData || metadataILil != format.metadata) {
                format = format.buildUpon().setDrmInitData(drmInitData2).setMetadata(metadataILil).build();
            }
            return super.getAdjustedUpstreamFormat(format);
        }

        @Override // com.google.android.exoplayer2.source.SampleQueue, com.google.android.exoplayer2.extractor.TrackOutput
        public void sampleMetadata(long j, int i, int i2, int i3, TrackOutput.CryptoData cryptoData) {
            super.sampleMetadata(j, i, i2, i3, cryptoData);
        }
    }

    public static class ILil implements TrackOutput {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final Format f25993I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final EventMessageDecoder f25994IL1Iii = new EventMessageDecoder();

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final TrackOutput f25995ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public byte[] f25996Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public Format f5695IL;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public int f5696lLi1LL;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public static final Format f5694iILLL1 = new Format.Builder().setSampleMimeType("application/id3").build();

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public static final Format f5693IiL = new Format.Builder().setSampleMimeType("application/x-emsg").build();

        @Override // com.google.android.exoplayer2.extractor.TrackOutput
        public /* synthetic */ int sampleData(DataReader dataReader, int i, boolean z) {
            return IL.IL1Iii(this, dataReader, i, z);
        }

        public final ParsableByteArray I1I(int i, int i2) {
            int i3 = this.f5696lLi1LL - i2;
            ParsableByteArray parsableByteArray = new ParsableByteArray(Arrays.copyOfRange(this.f25996Ilil, i3 - i, i3));
            byte[] bArr = this.f25996Ilil;
            System.arraycopy(bArr, i3, bArr, 0, i2);
            this.f5696lLi1LL = i2;
            return parsableByteArray;
        }

        public final void ILil(int i) {
            byte[] bArr = this.f25996Ilil;
            if (bArr.length < i) {
                this.f25996Ilil = Arrays.copyOf(bArr, i + (i / 2));
            }
        }

        @Override // com.google.android.exoplayer2.extractor.TrackOutput
        public void format(Format format) {
            this.f5695IL = format;
            this.f25995ILil.format(this.f25993I1I);
        }

        @Override // com.google.android.exoplayer2.extractor.TrackOutput
        public /* synthetic */ void sampleData(ParsableByteArray parsableByteArray, int i) {
            IL.ILil(this, parsableByteArray, i);
        }

        @Override // com.google.android.exoplayer2.extractor.TrackOutput
        public void sampleMetadata(long j, int i, int i2, int i3, TrackOutput.CryptoData cryptoData) {
            Assertions.checkNotNull(this.f5695IL);
            ParsableByteArray parsableByteArrayI1I = I1I(i2, i3);
            if (!Util.areEqual(this.f5695IL.sampleMimeType, this.f25993I1I.sampleMimeType)) {
                if (!"application/x-emsg".equals(this.f5695IL.sampleMimeType)) {
                    String strValueOf = String.valueOf(this.f5695IL.sampleMimeType);
                    Log.w("EmsgUnwrappingTrackOutput", strValueOf.length() != 0 ? "Ignoring sample for unsupported format: ".concat(strValueOf) : new String("Ignoring sample for unsupported format: "));
                    return;
                } else {
                    EventMessage eventMessageDecode = this.f25994IL1Iii.decode(parsableByteArrayI1I);
                    if (!IL1Iii(eventMessageDecode)) {
                        Log.w("EmsgUnwrappingTrackOutput", String.format("Ignoring EMSG. Expected it to contain wrapped %s but actual wrapped format: %s", this.f25993I1I.sampleMimeType, eventMessageDecode.getWrappedMetadataFormat()));
                        return;
                    }
                    parsableByteArrayI1I = new ParsableByteArray((byte[]) Assertions.checkNotNull(eventMessageDecode.getWrappedMetadataBytes()));
                }
            }
            int iBytesLeft = parsableByteArrayI1I.bytesLeft();
            this.f25995ILil.sampleData(parsableByteArrayI1I, iBytesLeft);
            this.f25995ILil.sampleMetadata(j, i, iBytesLeft, i3, cryptoData);
        }

        public ILil(TrackOutput trackOutput, int i) {
            this.f25995ILil = trackOutput;
            if (i != 1) {
                if (i == 3) {
                    this.f25993I1I = f5693IiL;
                } else {
                    StringBuilder sb = new StringBuilder(33);
                    sb.append("Unknown metadataType: ");
                    sb.append(i);
                    throw new IllegalArgumentException(sb.toString());
                }
            } else {
                this.f25993I1I = f5694iILLL1;
            }
            this.f25996Ilil = new byte[0];
            this.f5696lLi1LL = 0;
        }

        public final boolean IL1Iii(EventMessage eventMessage) {
            Format wrappedMetadataFormat = eventMessage.getWrappedMetadataFormat();
            if (wrappedMetadataFormat != null && Util.areEqual(this.f25993I1I.sampleMimeType, wrappedMetadataFormat.sampleMimeType)) {
                return true;
            }
            return false;
        }

        @Override // com.google.android.exoplayer2.extractor.TrackOutput
        public int sampleData(DataReader dataReader, int i, boolean z, int i2) throws IOException {
            ILil(this.f5696lLi1LL + i);
            int i3 = dataReader.read(this.f25996Ilil, this.f5696lLi1LL, i);
            if (i3 != -1) {
                this.f5696lLi1LL += i3;
                return i3;
            }
            if (z) {
                return -1;
            }
            throw new EOFException();
        }

        @Override // com.google.android.exoplayer2.extractor.TrackOutput
        public void sampleData(ParsableByteArray parsableByteArray, int i, int i2) {
            ILil(this.f5696lLi1LL + i);
            parsableByteArray.readBytes(this.f25996Ilil, this.f5696lLi1LL, i);
            this.f5696lLi1LL += i;
        }
    }

    public static int iIi1(int i) {
        if (i == 1) {
            return 2;
        }
        if (i != 2) {
            return i != 3 ? 0 : 1;
        }
        return 3;
    }

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final void m5128IIiI() {
        this.f5691i11LL = true;
    }

    public final void Ilil() {
        Format format;
        int length = this.f25971I1.length;
        int i = -2;
        int i2 = -1;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                break;
            }
            String str = ((Format) Assertions.checkStateNotNull(this.f25971I1[i3].getUpstreamFormat())).sampleMimeType;
            int i4 = MimeTypes.isVideo(str) ? 2 : MimeTypes.isAudio(str) ? 1 : MimeTypes.isText(str) ? 3 : -2;
            if (iIi1(i4) > iIi1(i)) {
                i2 = i3;
                i = i4;
            } else if (i4 == i && i2 != -1) {
                i2 = -1;
            }
            i3++;
        }
        TrackGroup trackGroupM5116L11I = this.f5668L11.m5116L11I();
        int i5 = trackGroupM5116L11I.length;
        this.f56861 = -1;
        this.f5674iI1LI = new int[length];
        for (int i6 = 0; i6 < length; i6++) {
            this.f5674iI1LI[i6] = i6;
        }
        TrackGroup[] trackGroupArr = new TrackGroup[length];
        for (int i7 = 0; i7 < length; i7++) {
            Format format2 = (Format) Assertions.checkStateNotNull(this.f25971I1[i7].getUpstreamFormat());
            if (i7 == i2) {
                Format[] formatArr = new Format[i5];
                for (int i8 = 0; i8 < i5; i8++) {
                    Format format3 = trackGroupM5116L11I.getFormat(i8);
                    if (i == 1 && (format = this.f5665IIiI) != null) {
                        format3 = format3.withManifestFormatInfo(format);
                    }
                    formatArr[i8] = i5 == 1 ? format2.withManifestFormatInfo(format3) : ILL(format3, format2, true);
                }
                trackGroupArr[i7] = new TrackGroup(formatArr);
                this.f56861 = i7;
            } else {
                trackGroupArr[i7] = new TrackGroup(ILL((i == 2 && MimeTypes.isAudio(format2.sampleMimeType)) ? this.f5665IIiI : null, format2, false));
            }
        }
        this.f25978LL = m5151il(trackGroupArr);
        Assertions.checkState(this.f5680i1I1I1l == null);
        this.f5680i1I1I1l = Collections.EMPTY_SET;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Callback
    /* JADX INFO: renamed from: LL1IL, reason: merged with bridge method [inline-methods] */
    public void onLoadCompleted(Chunk chunk, long j, long j2) {
        this.f5675iILilI = null;
        this.f5668L11.Lil(chunk);
        LoadEventInfo loadEventInfo = new LoadEventInfo(chunk.loadTaskId, chunk.dataSpec, chunk.getUri(), chunk.getResponseHeaders(), j, j2, chunk.bytesLoaded());
        this.f5672iI1iI.onLoadTaskConcluded(chunk.loadTaskId);
        this.f5666ILLIi.loadCompleted(loadEventInfo, chunk.type, this.f5679ill, chunk.trackFormat, chunk.trackSelectionReason, chunk.trackSelectionData, chunk.startTimeUs, chunk.endTimeUs);
        if (this.f5691i11LL) {
            this.f5692.onContinueLoadingRequested(this);
        } else {
            continueLoading(this.f56871iIl);
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
    public void endTracks() {
        this.f5689IillIi = true;
        this.f5671LlLiLL.post(this.f25983iI);
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public final void m5143l1IIi1() {
        this.f5682lIIiIlL = true;
        m5126l();
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Callback
    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void onLoadCanceled(Chunk chunk, long j, long j2, boolean z) {
        this.f5675iILilI = null;
        LoadEventInfo loadEventInfo = new LoadEventInfo(chunk.loadTaskId, chunk.dataSpec, chunk.getUri(), chunk.getResponseHeaders(), j, j2, chunk.bytesLoaded());
        this.f5672iI1iI.onLoadTaskConcluded(chunk.loadTaskId);
        this.f5666ILLIi.loadCanceled(loadEventInfo, chunk.type, this.f5679ill, chunk.trackFormat, chunk.trackSelectionReason, chunk.trackSelectionData, chunk.startTimeUs, chunk.endTimeUs);
        if (z) {
            return;
        }
        if (m5125lL() || this.f5673iIl1il == 0) {
            m5135LIll();
        }
        if (this.f5673iIl1il > 0) {
            this.f5692.onContinueLoadingRequested(this);
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final boolean m5148lLi1LL(int i) {
        for (int i2 = i; i2 < this.f25982i1.size(); i2++) {
            if (((com.google.android.exoplayer2.source.hls.I1I) this.f25982i1.get(i2)).f5699IL) {
                return false;
            }
        }
        com.google.android.exoplayer2.source.hls.I1I i1i = (com.google.android.exoplayer2.source.hls.I1I) this.f25982i1.get(i);
        for (int i3 = 0; i3 < this.f25971I1.length; i3++) {
            if (this.f25971I1[i3].getReadIndex() > i1i.getFirstSampleIndex(i3)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
    public void seekMap(SeekMap seekMap) {
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final TrackGroupArray m5151il(TrackGroup[] trackGroupArr) {
        for (int i = 0; i < trackGroupArr.length; i++) {
            TrackGroup trackGroup = trackGroupArr[i];
            Format[] formatArr = new Format[trackGroup.length];
            for (int i2 = 0; i2 < trackGroup.length; i2++) {
                Format format = trackGroup.getFormat(i2);
                formatArr[i2] = format.copyWithCryptoType(this.f5684lliiI1.getCryptoType(format));
            }
            trackGroupArr[i] = new TrackGroup(formatArr);
        }
        return new TrackGroupArray(trackGroupArr);
    }

    public static boolean I11li1(Chunk chunk) {
        return chunk instanceof com.google.android.exoplayer2.source.hls.I1I;
    }

    public static Format ILL(Format format, Format format2, boolean z) {
        String codecsCorrespondingToMimeType;
        String mediaMimeType;
        if (format == null) {
            return format2;
        }
        int trackType = MimeTypes.getTrackType(format2.sampleMimeType);
        if (Util.getCodecCountOfType(format.codecs, trackType) == 1) {
            codecsCorrespondingToMimeType = Util.getCodecsOfType(format.codecs, trackType);
            mediaMimeType = MimeTypes.getMediaMimeType(codecsCorrespondingToMimeType);
        } else {
            codecsCorrespondingToMimeType = MimeTypes.getCodecsCorrespondingToMimeType(format.codecs, format2.sampleMimeType);
            mediaMimeType = format2.sampleMimeType;
        }
        Format.Builder codecs = format2.buildUpon().setId(format.id).setLabel(format.label).setLanguage(format.language).setSelectionFlags(format.selectionFlags).setRoleFlags(format.roleFlags).setAverageBitrate(z ? format.averageBitrate : -1).setPeakBitrate(z ? format.peakBitrate : -1).setCodecs(codecsCorrespondingToMimeType);
        if (trackType == 2) {
            codecs.setWidth(format.width).setHeight(format.height).setFrameRate(format.frameRate);
        }
        if (mediaMimeType != null) {
            codecs.setSampleMimeType(mediaMimeType);
        }
        int i = format.channelCount;
        if (i != -1 && trackType == 1) {
            codecs.setChannelCount(i);
        }
        Metadata metadataCopyWithAppendedEntriesFrom = format.metadata;
        if (metadataCopyWithAppendedEntriesFrom != null) {
            Metadata metadata = format2.metadata;
            if (metadata != null) {
                metadataCopyWithAppendedEntriesFrom = metadata.copyWithAppendedEntriesFrom(metadataCopyWithAppendedEntriesFrom);
            }
            codecs.setMetadata(metadataCopyWithAppendedEntriesFrom);
        }
        return codecs.build();
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static DummyTrackOutput m5123IiL(int i, int i2) {
        StringBuilder sb = new StringBuilder(54);
        sb.append("Unmapped track with id ");
        sb.append(i);
        sb.append(" of type ");
        sb.append(i2);
        Log.w("HlsSampleStreamWrapper", sb.toString());
        return new DummyTrackOutput();
    }

    public static boolean Lil(Format format, Format format2) {
        String str = format.sampleMimeType;
        String str2 = format2.sampleMimeType;
        int trackType = MimeTypes.getTrackType(str);
        if (trackType != 3) {
            return trackType == MimeTypes.getTrackType(str2);
        }
        if (Util.areEqual(str, str2)) {
            return !("application/cea-608".equals(str) || "application/cea-708".equals(str)) || format.accessibilityChannel == format2.accessibilityChannel;
        }
        return false;
    }

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    private boolean m5124ill(long j) {
        int length = this.f25971I1.length;
        for (int i = 0; i < length; i++) {
            if (!this.f25971I1[i].seekTo(j, false) && (this.f5683l[i] || !this.f5681iILiiLl)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    private boolean m5125lL() {
        return this.f25976LII != -9223372036854775807L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public void m5126l() {
        if (!this.f25981Liil1L1l && this.f5674iI1LI == null && this.f5682lIIiIlL) {
            for (I1I i1i : this.f25971I1) {
                if (i1i.getUpstreamFormat() == null) {
                    return;
                }
            }
            if (this.f25978LL != null) {
                llliI();
                return;
            }
            Ilil();
            m5128IIiI();
            this.f5692.onPrepared();
        }
    }

    public final void I1I() {
        Assertions.checkState(this.f5691i11LL);
        Assertions.checkNotNull(this.f25978LL);
        Assertions.checkNotNull(this.f5680i1I1I1l);
    }

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final void m5129ILLIi(SampleStream[] sampleStreamArr) {
        this.f5667I.clear();
        for (SampleStream sampleStream : sampleStreamArr) {
            if (sampleStream != null) {
                this.f5667I.add((lLi1LL) sampleStream);
            }
        }
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final boolean m5130ILl(com.google.android.exoplayer2.source.hls.I1I i1i) {
        int i = i1i.f26000IL1Iii;
        int length = this.f25971I1.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (this.f25973ILI1Ll[i2] && this.f25971I1[i2].peekSourceId() == i) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public void m5131IIi() {
        if (this.f5691i11LL) {
            for (I1I i1i : this.f25971I1) {
                i1i.preRelease();
            }
        }
        this.f5664I1L11L.release(this);
        this.f5671LlLiLL.removeCallbacksAndMessages(null);
        this.f25981Liil1L1l = true;
        this.f5667I.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0118  */
    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m5133L11(com.google.android.exoplayer2.trackselection.ExoTrackSelection[] r14, boolean[] r15, com.google.android.exoplayer2.source.SampleStream[] r16, boolean[] r17, long r18, boolean r20) {
        /*
            Method dump skipped, instruction units count: 301
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper.m5133L11(com.google.android.exoplayer2.trackselection.ExoTrackSelection[], boolean[], com.google.android.exoplayer2.source.SampleStream[], boolean[], long, boolean):boolean");
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Callback
    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Loader.LoadErrorAction onLoadError(Chunk chunk, long j, long j2, IOException iOException, int i) {
        Loader.LoadErrorAction loadErrorActionCreateRetryAction;
        int i2;
        boolean zI11li1 = I11li1(chunk);
        if (zI11li1 && !((com.google.android.exoplayer2.source.hls.I1I) chunk).m5160IiL() && (iOException instanceof HttpDataSource.InvalidResponseCodeException) && ((i2 = ((HttpDataSource.InvalidResponseCodeException) iOException).responseCode) == 410 || i2 == 404)) {
            return Loader.RETRY;
        }
        long jBytesLoaded = chunk.bytesLoaded();
        LoadEventInfo loadEventInfo = new LoadEventInfo(chunk.loadTaskId, chunk.dataSpec, chunk.getUri(), chunk.getResponseHeaders(), j, j2, jBytesLoaded);
        LoadErrorHandlingPolicy.LoadErrorInfo loadErrorInfo = new LoadErrorHandlingPolicy.LoadErrorInfo(loadEventInfo, new MediaLoadData(chunk.type, this.f5679ill, chunk.trackFormat, chunk.trackSelectionReason, chunk.trackSelectionData, Util.usToMs(chunk.startTimeUs), Util.usToMs(chunk.endTimeUs)), iOException, i);
        LoadErrorHandlingPolicy.FallbackSelection fallbackSelectionFor = this.f5672iI1iI.getFallbackSelectionFor(TrackSelectionUtil.createFallbackOptions(this.f5668L11.m5121il()), loadErrorInfo);
        boolean zM5115Ll1 = (fallbackSelectionFor == null || fallbackSelectionFor.type != 2) ? false : this.f5668L11.m5115Ll1(chunk, fallbackSelectionFor.exclusionDurationMs);
        if (zM5115Ll1) {
            if (zI11li1 && jBytesLoaded == 0) {
                ArrayList arrayList = this.f25982i1;
                Assertions.checkState(((com.google.android.exoplayer2.source.hls.I1I) arrayList.remove(arrayList.size() - 1)) == chunk);
                if (this.f25982i1.isEmpty()) {
                    this.f25976LII = this.f56871iIl;
                } else {
                    ((com.google.android.exoplayer2.source.hls.I1I) LllL.m6323iILLL1(this.f25982i1)).m5164lLi1LL();
                }
            }
            loadErrorActionCreateRetryAction = Loader.DONT_RETRY;
        } else {
            long retryDelayMsFor = this.f5672iI1iI.getRetryDelayMsFor(loadErrorInfo);
            loadErrorActionCreateRetryAction = retryDelayMsFor != -9223372036854775807L ? Loader.createRetryAction(false, retryDelayMsFor) : Loader.DONT_RETRY_FATAL;
        }
        Loader.LoadErrorAction loadErrorAction = loadErrorActionCreateRetryAction;
        boolean zIsRetry = loadErrorAction.isRetry();
        this.f5666ILLIi.loadError(loadEventInfo, chunk.type, this.f5679ill, chunk.trackFormat, chunk.trackSelectionReason, chunk.trackSelectionData, chunk.startTimeUs, chunk.endTimeUs, iOException, !zIsRetry);
        if (!zIsRetry) {
            this.f5675iILilI = null;
            this.f5672iI1iI.onLoadTaskConcluded(chunk.loadTaskId);
        }
        if (zM5115Ll1) {
            if (!this.f5691i11LL) {
                continueLoading(this.f56871iIl);
                return loadErrorAction;
            }
            this.f5692.onContinueLoadingRequested(this);
        }
        return loadErrorAction;
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public final void m5135LIll() {
        for (I1I i1i : this.f25971I1) {
            i1i.reset(this.f25977LIlLi);
        }
        this.f25977LIlLi = false;
    }

    public void LLL(long j) {
        if (this.f5677iil1 != j) {
            this.f5677iil1 = j;
            for (I1I i1i : this.f25971I1) {
                i1i.setSampleOffsetUs(j);
            }
        }
    }

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public void m5136LlIl(DrmInitData drmInitData) {
        if (Util.areEqual(this.f25985iIlL1, drmInitData)) {
            return;
        }
        this.f25985iIlL1 = drmInitData;
        int i = 0;
        while (true) {
            I1I[] i1iArr = this.f25971I1;
            if (i >= i1iArr.length) {
                return;
            }
            if (this.f5683l[i]) {
                i1iArr[i].I1I(drmInitData);
            }
            i++;
        }
    }

    public final com.google.android.exoplayer2.source.hls.I1I LlLI1() {
        return (com.google.android.exoplayer2.source.hls.I1I) this.f25982i1.get(r0.size() - 1);
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final void m5137Ll1(int i) {
        Assertions.checkState(!this.f5664I1L11L.isLoading());
        while (true) {
            if (i >= this.f25982i1.size()) {
                i = -1;
                break;
            } else if (m5148lLi1LL(i)) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            return;
        }
        long j = LlLI1().endTimeUs;
        com.google.android.exoplayer2.source.hls.I1I i1iM5144lIiI = m5144lIiI(i);
        if (this.f25982i1.isEmpty()) {
            this.f25976LII = this.f56871iIl;
        } else {
            ((com.google.android.exoplayer2.source.hls.I1I) LllL.m6323iILLL1(this.f25982i1)).m5164lLi1LL();
        }
        this.f25990li = false;
        this.f5666ILLIi.upstreamDiscarded(this.f25972I1IILIIL, i1iM5144lIiI.startTimeUs, j);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final SampleQueue m5139L11I(int i, int i2) {
        int length = this.f25971I1.length;
        boolean z = true;
        if (i2 != 1 && i2 != 2) {
            z = false;
        }
        I1I i1i = new I1I(this.f5670LlIl, this.f5671LlLiLL.getLooper(), this.f5684lliiI1, this.f25979LLL, this.f5676iiIIi11);
        i1i.setStartTimeUs(this.f56871iIl);
        if (z) {
            i1i.I1I(this.f25985iIlL1);
        }
        i1i.setSampleOffsetUs(this.f5677iil1);
        com.google.android.exoplayer2.source.hls.I1I i1i2 = this.f5688ILI;
        if (i1i2 != null) {
            i1i.m5156IL(i1i2);
        }
        i1i.setUpstreamFormatChangeListener(this);
        int i3 = length + 1;
        int[] iArrCopyOf = Arrays.copyOf(this.f5690i11i, i3);
        this.f5690i11i = iArrCopyOf;
        iArrCopyOf[length] = i;
        this.f25971I1 = (I1I[]) Util.nullSafeArrayAppend(this.f25971I1, i1i);
        boolean[] zArrCopyOf = Arrays.copyOf(this.f5683l, i3);
        this.f5683l = zArrCopyOf;
        zArrCopyOf[length] = z;
        this.f5681iILiiLl |= z;
        this.f25974L1iI1.add(Integer.valueOf(i2));
        this.f25989lL.append(i2, length);
        if (iIi1(i2) > iIi1(this.f25972I1IILIIL)) {
            this.f25986ill1LI1l = length;
            this.f25972I1IILIIL = i2;
        }
        this.f25973ILI1Ll = Arrays.copyOf(this.f25973ILI1Ll, i3);
        return i1i;
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    public boolean continueLoading(long j) {
        List list;
        long jMax;
        if (this.f25990li || this.f5664I1L11L.isLoading() || this.f5664I1L11L.hasFatalError()) {
            return false;
        }
        if (m5125lL()) {
            list = Collections.EMPTY_LIST;
            jMax = this.f25976LII;
            for (I1I i1i : this.f25971I1) {
                i1i.setStartTimeUs(this.f25976LII);
            }
        } else {
            list = this.f5678ili11;
            com.google.android.exoplayer2.source.hls.I1I i1iLlLI1 = LlLI1();
            jMax = i1iLlLI1.isLoadCompleted() ? i1iLlLI1.endTimeUs : Math.max(this.f56871iIl, i1iLlLI1.startTimeUs);
        }
        List list2 = list;
        long j2 = jMax;
        this.f25984iIilII1.clear();
        this.f5668L11.m5114IL(j, j2, list2, this.f5691i11LL || !list2.isEmpty(), this.f25984iIilII1);
        HlsChunkSource.HlsChunkHolder hlsChunkHolder = this.f25984iIilII1;
        boolean z = hlsChunkHolder.endOfStream;
        Chunk chunk = hlsChunkHolder.chunk;
        Uri uri = hlsChunkHolder.playlistUrl;
        if (z) {
            this.f25976LII = -9223372036854775807L;
            this.f25990li = true;
            return true;
        }
        if (chunk == null) {
            if (uri != null) {
                this.f5692.onPlaylistRefreshRequired(uri);
            }
            return false;
        }
        if (I11li1(chunk)) {
            iIlLiL((com.google.android.exoplayer2.source.hls.I1I) chunk);
        }
        this.f5675iILilI = chunk;
        this.f5666ILLIi.loadStarted(new LoadEventInfo(chunk.loadTaskId, chunk.dataSpec, this.f5664I1L11L.startLoading(chunk, this, this.f5672iI1iI.getMinimumLoadableRetryCount(chunk.type))), chunk.type, this.f5679ill, chunk.trackFormat, chunk.trackSelectionReason, chunk.trackSelectionData, chunk.startTimeUs, chunk.endTimeUs);
        return true;
    }

    public void discardBuffer(long j, boolean z) {
        if (!this.f5682lIIiIlL || m5125lL()) {
            return;
        }
        int length = this.f25971I1.length;
        for (int i = 0; i < length; i++) {
            this.f25971I1[i].discardTo(j, z, this.f25973ILI1Ll[i]);
        }
    }

    /*  JADX ERROR: NullPointerException in pass: LoopRegionVisitor
        java.lang.NullPointerException
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:506)
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:509)
        */
    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    public long getBufferedPositionUs() {
        /*
            r7 = this;
            boolean r0 = r7.f25990li
            if (r0 == 0) goto L7
            r0 = -9223372036854775808
            return r0
        L7:
            boolean r0 = r7.m5125lL()
            if (r0 == 0) goto L10
            long r0 = r7.f25976LII
            return r0
        L10:
            long r0 = r7.f56871iIl
            com.google.android.exoplayer2.source.hls.I1I r2 = r7.LlLI1()
            boolean r3 = r2.isLoadCompleted()
            if (r3 == 0) goto L1d
            goto L36
        L1d:
            java.util.ArrayList r2 = r7.f25982i1
            int r2 = r2.size()
            r3 = 1
            if (r2 <= r3) goto L35
            java.util.ArrayList r2 = r7.f25982i1
            int r3 = r2.size()
            int r3 = r3 + (-2)
            java.lang.Object r2 = r2.get(r3)
            com.google.android.exoplayer2.source.hls.I1I r2 = (com.google.android.exoplayer2.source.hls.I1I) r2
            goto L36
        L35:
            r2 = 0
        L36:
            if (r2 == 0) goto L3e
            long r2 = r2.endTimeUs
            long r0 = java.lang.Math.max(r0, r2)
        L3e:
            boolean r2 = r7.f5682lIIiIlL
            if (r2 == 0) goto L55
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper$I1I[] r2 = r7.f25971I1
            int r3 = r2.length
            r4 = 0
        L46:
            if (r4 >= r3) goto L55
            r5 = r2[r4]
            long r5 = r5.getLargestQueuedTimestampUs()
            long r0 = java.lang.Math.max(r0, r5)
            int r4 = r4 + 1
            goto L46
        L55:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper.getBufferedPositionUs():long");
    }

    public final void iIlLiL(com.google.android.exoplayer2.source.hls.I1I i1i) {
        this.f5688ILI = i1i;
        this.f25975LI11 = i1i.trackFormat;
        this.f25976LII = -9223372036854775807L;
        this.f25982i1.add(i1i);
        ImmutableList.IL1Iii iL1IiiBuilder = ImmutableList.builder();
        for (I1I i1i2 : this.f25971I1) {
            iL1IiiBuilder.IL1Iii(Integer.valueOf(i1i2.getWriteIndex()));
        }
        i1i.Ilil(this, iL1IiiBuilder.Ilil());
        for (I1I i1i3 : this.f25971I1) {
            i1i3.m5156IL(i1i);
            if (i1i.f5699IL) {
                i1i3.splice();
            }
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m5142iILLL1() {
        if (this.f5691i11LL) {
            return;
        }
        continueLoading(this.f56871iIl);
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    public boolean isLoading() {
        return this.f5664I1L11L.isLoading();
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final com.google.android.exoplayer2.source.hls.I1I m5144lIiI(int i) {
        com.google.android.exoplayer2.source.hls.I1I i1i = (com.google.android.exoplayer2.source.hls.I1I) this.f25982i1.get(i);
        ArrayList arrayList = this.f25982i1;
        Util.removeRange(arrayList, i, arrayList.size());
        for (int i2 = 0; i2 < this.f25971I1.length; i2++) {
            this.f25971I1[i2].discardUpstreamSamples(i1i.getFirstSampleIndex(i2));
        }
        return i1i;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public int m5146lIlii() {
        return this.f56861;
    }

    public void llI() {
        if (this.f25982i1.isEmpty()) {
            return;
        }
        com.google.android.exoplayer2.source.hls.I1I i1i = (com.google.android.exoplayer2.source.hls.I1I) LllL.m6323iILLL1(this.f25982i1);
        int iILil = this.f5668L11.ILil(i1i);
        if (iILil == 1) {
            i1i.m5163lIiI();
        } else if (iILil == 2 && !this.f25990li && this.f5664I1L11L.isLoading()) {
            this.f5664I1L11L.cancelLoading();
        }
    }

    public final void llliI() {
        int i = this.f25978LL.length;
        int[] iArr = new int[i];
        this.f5674iI1LI = iArr;
        Arrays.fill(iArr, -1);
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = 0;
            while (true) {
                I1I[] i1iArr = this.f25971I1;
                if (i3 >= i1iArr.length) {
                    break;
                }
                if (Lil((Format) Assertions.checkStateNotNull(i1iArr[i3].getUpstreamFormat()), this.f25978LL.get(i2).getFormat(0))) {
                    this.f5674iI1LI[i2] = i3;
                    break;
                }
                i3++;
            }
        }
        Iterator it = this.f5667I.iterator();
        while (it.hasNext()) {
            ((lLi1LL) it.next()).IL1Iii();
        }
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final TrackOutput m5147llL1ii(int i, int i2) {
        Assertions.checkArgument(f25970lLIL1.contains(Integer.valueOf(i2)));
        int i3 = this.f25989lL.get(i2, -1);
        if (i3 == -1) {
            return null;
        }
        if (this.f25974L1iI1.add(Integer.valueOf(i2))) {
            this.f5690i11i[i3] = i;
        }
        return this.f5690i11i[i3] == i ? this.f25971I1[i3] : m5123IiL(i, i2);
    }

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public void m5149lliiI1(boolean z) {
        this.f5668L11.iIi1(z);
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.ReleaseCallback
    public void onLoaderReleased() {
        for (I1I i1i : this.f25971I1) {
            i1i.release();
        }
    }

    @Override // com.google.android.exoplayer2.source.SampleQueue.UpstreamFormatChangedListener
    public void onUpstreamFormatChanged(Format format) {
        this.f5671LlLiLL.post(this.f5669LIl);
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    public void reevaluateBuffer(long j) {
        if (this.f5664I1L11L.hasFatalError() || m5125lL()) {
            return;
        }
        if (this.f5664I1L11L.isLoading()) {
            Assertions.checkNotNull(this.f5675iILilI);
            if (this.f5668L11.I11li1(j, this.f5675iILilI, this.f5678ili11)) {
                this.f5664I1L11L.cancelLoading();
                return;
            }
            return;
        }
        int size = this.f5678ili11.size();
        while (size > 0 && this.f5668L11.ILil((com.google.android.exoplayer2.source.hls.I1I) this.f5678ili11.get(size - 1)) == 2) {
            size--;
        }
        if (size < this.f5678ili11.size()) {
            m5137Ll1(size);
        }
        int iM5117iILLL1 = this.f5668L11.m5117iILLL1(j, this.f5678ili11);
        if (iM5117iILLL1 < this.f25982i1.size()) {
            m5137Ll1(iM5117iILLL1);
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
    public TrackOutput track(int i, int i2) {
        TrackOutput trackOutputM5139L11I;
        if (!f25970lLIL1.contains(Integer.valueOf(i2))) {
            int i3 = 0;
            while (true) {
                TrackOutput[] trackOutputArr = this.f25971I1;
                if (i3 >= trackOutputArr.length) {
                    trackOutputM5139L11I = null;
                    break;
                }
                if (this.f5690i11i[i3] == i) {
                    trackOutputM5139L11I = trackOutputArr[i3];
                    break;
                }
                i3++;
            }
        } else {
            trackOutputM5139L11I = m5147llL1ii(i, i2);
        }
        if (trackOutputM5139L11I == null) {
            if (this.f5689IillIi) {
                return m5123IiL(i, i2);
            }
            trackOutputM5139L11I = m5139L11I(i, i2);
        }
        if (i2 != 5) {
            return trackOutputM5139L11I;
        }
        if (this.f25987l1Lll == null) {
            this.f25987l1Lll = new ILil(trackOutputM5139L11I, this.f5685li11);
        }
        return this.f25987l1Lll;
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public boolean m5152(Uri uri, LoadErrorHandlingPolicy.LoadErrorInfo loadErrorInfo, boolean z) {
        LoadErrorHandlingPolicy.FallbackSelection fallbackSelectionFor;
        if (!this.f5668L11.m5113ILl(uri)) {
            return true;
        }
        long j = (z || (fallbackSelectionFor = this.f5672iI1iI.getFallbackSelectionFor(TrackSelectionUtil.createFallbackOptions(this.f5668L11.m5121il()), loadErrorInfo)) == null || fallbackSelectionFor.type != 2) ? -9223372036854775807L : fallbackSelectionFor.exclusionDurationMs;
        return this.f5668L11.LlLI1(uri, j) && j != -9223372036854775807L;
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public void m5153LLlI1() {
        this.f25974L1iI1.clear();
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public void m51541() {
        this.f5664I1L11L.maybeThrowError();
        this.f5668L11.m5118lIiI();
    }

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public boolean m5155(long j, boolean z) {
        this.f56871iIl = j;
        if (m5125lL()) {
            this.f25976LII = j;
            return true;
        }
        if (this.f5682lIIiIlL && !z && m5124ill(j)) {
            return false;
        }
        this.f25976LII = j;
        this.f25990li = false;
        this.f25982i1.clear();
        if (this.f5664I1L11L.isLoading()) {
            if (this.f5682lIIiIlL) {
                for (I1I i1i : this.f25971I1) {
                    i1i.discardToEnd();
                }
            }
            this.f5664I1L11L.cancelLoading();
        } else {
            this.f5664I1L11L.clearFatalError();
            m5135LIll();
        }
        return true;
    }

    public HlsSampleStreamWrapper(int i, Callback callback, HlsChunkSource hlsChunkSource, Map map, Allocator allocator, long j, Format format, DrmSessionManager drmSessionManager, DrmSessionEventListener.EventDispatcher eventDispatcher, LoadErrorHandlingPolicy loadErrorHandlingPolicy, MediaSourceEventListener.EventDispatcher eventDispatcher2, int i2) {
        this.f5679ill = i;
        this.f5692 = callback;
        this.f5668L11 = hlsChunkSource;
        this.f5676iiIIi11 = map;
        this.f5670LlIl = allocator;
        this.f5665IIiI = format;
        this.f5684lliiI1 = drmSessionManager;
        this.f25979LLL = eventDispatcher;
        this.f5672iI1iI = loadErrorHandlingPolicy;
        this.f5666ILLIi = eventDispatcher2;
        this.f5685li11 = i2;
        Set set = f25970lLIL1;
        this.f25974L1iI1 = new HashSet(set.size());
        this.f25989lL = new SparseIntArray(set.size());
        this.f25971I1 = new I1I[0];
        this.f5683l = new boolean[0];
        this.f25973ILI1Ll = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.f25982i1 = arrayList;
        this.f5678ili11 = Collections.unmodifiableList(arrayList);
        this.f5667I = new ArrayList();
        this.f5669LIl = new Runnable() { // from class: com.google.android.exoplayer2.source.hls.iI丨LLL1
            @Override // java.lang.Runnable
            public final void run() {
                this.f5717ill.m5126l();
            }
        };
        this.f25983iI = new Runnable() { // from class: com.google.android.exoplayer2.source.hls.I丨iL
            @Override // java.lang.Runnable
            public final void run() {
                this.f5715ill.m5143l1IIi1();
            }
        };
        this.f5671LlLiLL = Util.createHandlerForCurrentLooper();
        this.f56871iIl = j;
        this.f25976LII = j;
    }

    public boolean I11L(int i) {
        if (!m5125lL() && this.f25971I1[i].isReady(this.f25990li)) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public void m5127I1L11L(int i) {
        I1I();
        Assertions.checkNotNull(this.f5674iI1LI);
        int i2 = this.f5674iI1LI[i];
        Assertions.checkState(this.f25973ILI1Ll[i2]);
        this.f25973ILI1Ll[i2] = false;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int m5132IL(int i) {
        I1I();
        Assertions.checkNotNull(this.f5674iI1LI);
        int i2 = this.f5674iI1LI[i];
        if (i2 == -1) {
            if (!this.f5680i1I1I1l.contains(this.f25978LL.get(i))) {
                return -2;
            }
            return -3;
        }
        boolean[] zArr = this.f25973ILI1Ll;
        if (zArr[i2]) {
            return -2;
        }
        zArr[i2] = true;
        return i2;
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public void m5138L1l(TrackGroup[] trackGroupArr, int i, int... iArr) {
        this.f25978LL = m5151il(trackGroupArr);
        this.f5680i1I1I1l = new HashSet();
        for (int i2 : iArr) {
            this.f5680i1I1I1l.add(this.f25978LL.get(i2));
        }
        this.f56861 = i;
        Handler handler = this.f5671LlLiLL;
        final Callback callback = this.f5692;
        Objects.requireNonNull(callback);
        handler.post(new Runnable() { // from class: com.google.android.exoplayer2.source.hls.L丨1丨1丨I
            @Override // java.lang.Runnable
            public final void run() {
                callback.onPrepared();
            }
        });
        m5128IIiI();
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public void m5140LlLLL(int i) {
        m51541();
        this.f25971I1[i].maybeThrowError();
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    public long getNextLoadPositionUs() {
        if (m5125lL()) {
            return this.f25976LII;
        }
        if (this.f25990li) {
            return Long.MIN_VALUE;
        }
        return LlLI1().endTimeUs;
    }

    public TrackGroupArray getTrackGroups() {
        I1I();
        return this.f25978LL;
    }

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public int m5141iI1iI(int i, long j) throws Throwable {
        if (m5125lL()) {
            return 0;
        }
        I1I i1i = this.f25971I1[i];
        int skipCount = i1i.getSkipCount(j, this.f25990li);
        com.google.android.exoplayer2.source.hls.I1I i1i2 = (com.google.android.exoplayer2.source.hls.I1I) LllL.m6320IiL(this.f25982i1, null);
        if (i1i2 != null && !i1i2.m5160IiL()) {
            skipCount = Math.min(skipCount, i1i2.getFirstSampleIndex(i) - i1i.getReadIndex());
        }
        i1i.skip(skipCount);
        return skipCount;
    }

    public void maybeThrowPrepareError() throws ParserException {
        m51541();
        if (this.f25990li && !this.f5691i11LL) {
            throw ParserException.createForMalformedContainer("Loading finished before preparation is complete.", null);
        }
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public int m5150iILLl(int i, FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i2) {
        Format format;
        if (m5125lL()) {
            return -3;
        }
        int i3 = 0;
        if (!this.f25982i1.isEmpty()) {
            int i4 = 0;
            while (i4 < this.f25982i1.size() - 1 && m5130ILl((com.google.android.exoplayer2.source.hls.I1I) this.f25982i1.get(i4))) {
                i4++;
            }
            Util.removeRange(this.f25982i1, 0, i4);
            com.google.android.exoplayer2.source.hls.I1I i1i = (com.google.android.exoplayer2.source.hls.I1I) this.f25982i1.get(0);
            Format format2 = i1i.trackFormat;
            if (!format2.equals(this.f25980LiL1)) {
                this.f5666ILLIi.downstreamFormatChanged(this.f5679ill, format2, i1i.trackSelectionReason, i1i.trackSelectionData, i1i.startTimeUs);
            }
            this.f25980LiL1 = format2;
        }
        if (!this.f25982i1.isEmpty() && !((com.google.android.exoplayer2.source.hls.I1I) this.f25982i1.get(0)).m5160IiL()) {
            return -3;
        }
        int i5 = this.f25971I1[i].read(formatHolder, decoderInputBuffer, i2, this.f25990li);
        if (i5 == -5) {
            Format formatWithManifestFormatInfo = (Format) Assertions.checkNotNull(formatHolder.format);
            if (i == this.f25986ill1LI1l) {
                int iPeekSourceId = this.f25971I1[i].peekSourceId();
                while (i3 < this.f25982i1.size() && ((com.google.android.exoplayer2.source.hls.I1I) this.f25982i1.get(i3)).f26000IL1Iii != iPeekSourceId) {
                    i3++;
                }
                if (i3 < this.f25982i1.size()) {
                    format = ((com.google.android.exoplayer2.source.hls.I1I) this.f25982i1.get(i3)).trackFormat;
                } else {
                    format = (Format) Assertions.checkNotNull(this.f25975LI11);
                }
                formatWithManifestFormatInfo = formatWithManifestFormatInfo.withManifestFormatInfo(format);
            }
            formatHolder.format = formatWithManifestFormatInfo;
        }
        return i5;
    }
}
