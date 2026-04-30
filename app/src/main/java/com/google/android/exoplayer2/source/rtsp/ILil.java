package com.google.android.exoplayer2.source.rtsp;

import android.net.Uri;
import android.os.Handler;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.SampleQueue;
import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.rtsp.ILil;
import com.google.android.exoplayer2.source.rtsp.RtpDataChannel;
import com.google.android.exoplayer2.source.rtsp.RtpDataLoadable;
import com.google.android.exoplayer2.source.rtsp.RtspClient;
import com.google.android.exoplayer2.source.rtsp.RtspMediaSource;
import com.google.android.exoplayer2.source.rtsp.RtspMessageChannel;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.net.BindException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import p142iLl.iIi1;
import p142iLl.lIlii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class ILil implements MediaPeriod {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public MediaPeriod.Callback f5750I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final List f5751IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public ImmutableList f5752ILLIi;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public boolean f5753I;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final C0372ILil f5754L11;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public boolean f5755LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final I1I f26028LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final RtspClient f5756LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public boolean f5757LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public long f26029i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public boolean f26030iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final RtpDataChannel.Factory f5758iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public RtspMediaSource.RtspPlaybackException f26031iIilII1;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public boolean f5759iILilI;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public int f5760iiIIi11;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public long f5761ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final Allocator f5762ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final List f5763lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public IOException f5764li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final Handler f5765 = Util.createHandlerForCurrentLooper();

    public interface I1I {
        void IL1Iii(lIlii lilii);
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.source.rtsp.ILil$ILil, reason: collision with other inner class name */
    public final class C0372ILil implements ExtractorOutput, Loader.Callback, SampleQueue.UpstreamFormatChangedListener, RtspClient.SessionInfoListener, RtspClient.PlaybackEventListener {
        public C0372ILil() {
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.Callback
        /* JADX INFO: renamed from: I1I, reason: merged with bridge method [inline-methods] */
        public void onLoadCanceled(RtpDataLoadable rtpDataLoadable, long j, long j2, boolean z) {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.exoplayer2.source.rtsp.RtspClient.SessionInfoListener
        public void onSessionTimelineUpdated(lIlii lilii, ImmutableList immutableList) {
            for (int i = 0; i < immutableList.size(); i++) {
                com.google.android.exoplayer2.source.rtsp.I1I i1i = (com.google.android.exoplayer2.source.rtsp.I1I) immutableList.get(i);
                ILil iLil = ILil.this;
                lLi1LL lli1ll = iLil.new lLi1LL(i1i, i, iLil.f5758iI1iI);
                ILil.this.f5751IIiI.add(lli1ll);
                lli1ll.m5205L11I();
            }
            ILil.this.f26028LLL.IL1Iii(lilii);
        }

        @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
        public void seekMap(SeekMap seekMap) {
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.Callback
        /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
        public Loader.LoadErrorAction onLoadError(RtpDataLoadable rtpDataLoadable, long j, long j2, IOException iOException, int i) {
            if (!ILil.this.f5757LlLiLL) {
                ILil.this.f5764li11 = iOException;
            } else if (!(iOException.getCause() instanceof BindException)) {
                ILil.this.f26031iIilII1 = new RtspMediaSource.RtspPlaybackException(rtpDataLoadable.f26051ILil.f26024ILil.toString(), iOException);
            } else if (ILil.IL1Iii(ILil.this) < 3) {
                return Loader.RETRY;
            }
            return Loader.DONT_RETRY;
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.Callback
        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void onLoadCompleted(RtpDataLoadable rtpDataLoadable, long j, long j2) {
            if (ILil.this.getBufferedPositionUs() == 0) {
                if (ILil.this.f5759iILilI) {
                    return;
                }
                ILil.this.m5198();
                ILil.this.f5759iILilI = true;
                return;
            }
            for (int i = 0; i < ILil.this.f5751IIiI.size(); i++) {
                lLi1LL lli1ll = (lLi1LL) ILil.this.f5751IIiI.get(i);
                if (lli1ll.f26036IL1Iii.f26034ILil == rtpDataLoadable) {
                    lli1ll.I1I();
                    return;
                }
            }
        }

        @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
        public void endTracks() {
            Handler handler = ILil.this.f5765;
            final ILil iLil = ILil.this;
            handler.post(new Runnable() { // from class: i丨丨Ll.L丨1丨1丨I
                @Override // java.lang.Runnable
                public final void run() {
                    iLil.m5188lIII();
                }
            });
        }

        @Override // com.google.android.exoplayer2.source.rtsp.RtspClient.PlaybackEventListener
        public void onPlaybackError(RtspMediaSource.RtspPlaybackException rtspPlaybackException) {
            ILil.this.f26031iIilII1 = rtspPlaybackException;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.exoplayer2.source.rtsp.RtspClient.PlaybackEventListener
        public void onPlaybackStarted(long j, ImmutableList immutableList) {
            ArrayList arrayList = new ArrayList(immutableList.size());
            for (int i = 0; i < immutableList.size(); i++) {
                arrayList.add((String) Assertions.checkNotNull(((iIi1) immutableList.get(i)).f30886I1I.getPath()));
            }
            for (int i2 = 0; i2 < ILil.this.f5763lliiI1.size(); i2++) {
                IL il2 = (IL) ILil.this.f5763lliiI1.get(i2);
                if (!arrayList.contains(il2.I1I().getPath())) {
                    ILil iLil = ILil.this;
                    String strValueOf = String.valueOf(il2.I1I());
                    StringBuilder sb = new StringBuilder(strValueOf.length() + 40);
                    sb.append("Server did not provide timing for track ");
                    sb.append(strValueOf);
                    iLil.f26031iIilII1 = new RtspMediaSource.RtspPlaybackException(sb.toString());
                    return;
                }
            }
            for (int i3 = 0; i3 < immutableList.size(); i3++) {
                iIi1 iii1 = (iIi1) immutableList.get(i3);
                RtpDataLoadable rtpDataLoadableLlliI = ILil.this.llliI(iii1.f30886I1I);
                if (rtpDataLoadableLlliI != null) {
                    rtpDataLoadableLlliI.Ilil(iii1.f30887IL1Iii);
                    rtpDataLoadableLlliI.m5208IL(iii1.f30888ILil);
                    if (ILil.this.m5195LlLLL()) {
                        rtpDataLoadableLlliI.I1I(j, iii1.f30887IL1Iii);
                    }
                }
            }
            if (ILil.this.m5195LlLLL()) {
                ILil.this.f5761ili11 = -9223372036854775807L;
            }
        }

        @Override // com.google.android.exoplayer2.source.rtsp.RtspClient.PlaybackEventListener
        public void onRtspSetupCompleted() {
            ILil.this.f5756LlIl.i1(0L);
        }

        @Override // com.google.android.exoplayer2.source.rtsp.RtspClient.SessionInfoListener
        public void onSessionTimelineRequestFailed(String str, Throwable th) {
            ILil.this.f5764li11 = th == null ? new IOException(str) : new IOException(str, th);
        }

        @Override // com.google.android.exoplayer2.source.SampleQueue.UpstreamFormatChangedListener
        public void onUpstreamFormatChanged(Format format) {
            Handler handler = ILil.this.f5765;
            final ILil iLil = ILil.this;
            handler.post(new Runnable() { // from class: i丨丨Ll.丨il
                @Override // java.lang.Runnable
                public final void run() {
                    iLil.m5188lIII();
                }
            });
        }

        @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
        public TrackOutput track(int i, int i2) {
            return ((lLi1LL) Assertions.checkNotNull((lLi1LL) ILil.this.f5751IIiI.get(i))).f26035I1I;
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.source.rtsp.ILil$I丨L, reason: invalid class name */
    public final class IL {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public String f26032I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final com.google.android.exoplayer2.source.rtsp.I1I f26033IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final RtpDataLoadable f26034ILil;

        public IL(com.google.android.exoplayer2.source.rtsp.I1I i1i, int i, RtpDataChannel.Factory factory) {
            this.f26033IL1Iii = i1i;
            this.f26034ILil = new RtpDataLoadable(i, i1i, new RtpDataLoadable.EventListener() { // from class: i丨丨Ll.ILL
                @Override // com.google.android.exoplayer2.source.rtsp.RtpDataLoadable.EventListener
                public final void onTransportReady(String str, RtpDataChannel rtpDataChannel) {
                    ILil.IL.IL1Iii(this.f30877IL1Iii, str, rtpDataChannel);
                }
            }, ILil.this.f5754L11, factory);
        }

        public static /* synthetic */ void IL1Iii(IL il2, String str, RtpDataChannel rtpDataChannel) {
            il2.f26032I1I = str;
            RtspMessageChannel.InterleavedBinaryDataListener interleavedBinaryDataListener = rtpDataChannel.getInterleavedBinaryDataListener();
            if (interleavedBinaryDataListener != null) {
                ILil.this.f5756LlIl.m5232lliiI1(rtpDataChannel.getLocalPort(), interleavedBinaryDataListener);
                ILil.this.f5759iILilI = true;
            }
            ILil.this.LL1IL();
        }

        public Uri I1I() {
            return this.f26034ILil.f26051ILil.f26024ILil;
        }

        public boolean Ilil() {
            return this.f26032I1I != null;
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public String m5202IL() {
            Assertions.checkStateNotNull(this.f26032I1I);
            return this.f26032I1I;
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.source.rtsp.ILil$iI丨LLL1, reason: invalid class name */
    public final class iILLL1 implements SampleStream {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final int f5768ill;

        @Override // com.google.android.exoplayer2.source.SampleStream
        public int skipData(long j) {
            return 0;
        }

        public iILLL1(int i) {
            this.f5768ill = i;
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        public boolean isReady() {
            return ILil.this.m52001(this.f5768ill);
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        public void maybeThrowError() throws RtspMediaSource.RtspPlaybackException {
            if (ILil.this.f26031iIilII1 != null) {
                throw ILil.this.f26031iIilII1;
            }
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        public int readData(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i) {
            return ILil.this.m5194L111(this.f5768ill, formatHolder, decoderInputBuffer, i);
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.source.rtsp.ILil$l丨Li1LL, reason: invalid class name */
    public final class lLi1LL {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final SampleQueue f26035I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final IL f26036IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final Loader f26037ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public boolean f26038Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public boolean f5770IL;

        public lLi1LL(com.google.android.exoplayer2.source.rtsp.I1I i1i, int i, RtpDataChannel.Factory factory) {
            this.f26036IL1Iii = ILil.this.new IL(i1i, i, factory);
            StringBuilder sb = new StringBuilder(55);
            sb.append("ExoPlayer:RtspMediaPeriod:RtspLoaderWrapper ");
            sb.append(i);
            this.f26037ILil = new Loader(sb.toString());
            SampleQueue sampleQueueCreateWithoutDrm = SampleQueue.createWithoutDrm(ILil.this.f5762ill);
            this.f26035I1I = sampleQueueCreateWithoutDrm;
            sampleQueueCreateWithoutDrm.setUpstreamFormatChangeListener(ILil.this.f5754L11);
        }

        public void I1I() {
            if (this.f5770IL) {
                return;
            }
            this.f26036IL1Iii.f26034ILil.cancelLoad();
            this.f5770IL = true;
            ILil.this.m5196l1IIi1();
        }

        public boolean Ilil() {
            return this.f26035I1I.isReady(this.f5770IL);
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public long m5203IL() {
            return this.f26035I1I.getLargestQueuedTimestampUs();
        }

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public void m5204IiL(long j) {
            if (this.f5770IL) {
                return;
            }
            this.f26036IL1Iii.f26034ILil.ILil();
            this.f26035I1I.reset();
            this.f26035I1I.setStartTimeUs(j);
        }

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public void m5205L11I() {
            this.f26037ILil.startLoading(this.f26036IL1Iii.f26034ILil, ILil.this.f5754L11, 0);
        }

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public void m5206iILLL1() {
            if (this.f26038Ilil) {
                return;
            }
            this.f26037ILil.release();
            this.f26035I1I.release();
            this.f26038Ilil = true;
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public int m5207lLi1LL(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i) {
            return this.f26035I1I.read(formatHolder, decoderInputBuffer, i, this.f5770IL);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ImmutableList I11L(ImmutableList immutableList) {
        ImmutableList.IL1Iii iL1Iii = new ImmutableList.IL1Iii();
        for (int i = 0; i < immutableList.size(); i++) {
            iL1Iii.IL1Iii(new TrackGroup((Format) Assertions.checkNotNull(((lLi1LL) immutableList.get(i)).f26035I1I.getUpstreamFormat())));
        }
        return iL1Iii.Ilil();
    }

    public final void LL1IL() {
        boolean zIlil = true;
        for (int i = 0; i < this.f5763lliiI1.size(); i++) {
            zIlil &= ((IL) this.f5763lliiI1.get(i)).Ilil();
        }
        if (zIlil && this.f5753I) {
            this.f5756LlIl.m5233li11(this.f5763lliiI1);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long getAdjustedSeekPositionUs(long j, SeekParameters seekParameters) {
        return j;
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public final void m5196l1IIi1() {
        this.f5755LIl = true;
        for (int i = 0; i < this.f5751IIiI.size(); i++) {
            this.f5755LIl &= ((lLi1LL) this.f5751IIiI.get(i)).f5770IL;
        }
    }

    public final boolean llI(long j) {
        for (int i = 0; i < this.f5751IIiI.size(); i++) {
            if (!((lLi1LL) this.f5751IIiI.get(i)).f26035I1I.seekTo(j, false)) {
                return false;
            }
        }
        return true;
    }

    public final RtpDataLoadable llliI(Uri uri) {
        for (int i = 0; i < this.f5751IIiI.size(); i++) {
            if (!((lLi1LL) this.f5751IIiI.get(i)).f5770IL) {
                IL il2 = ((lLi1LL) this.f5751IIiI.get(i)).f26036IL1Iii;
                if (il2.I1I().equals(uri)) {
                    return il2.f26034ILil;
                }
            }
        }
        return null;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long readDiscontinuity() {
        return -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public void reevaluateBuffer(long j) {
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long selectTracks(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j) {
        for (int i = 0; i < exoTrackSelectionArr.length; i++) {
            if (sampleStreamArr[i] != null && (exoTrackSelectionArr[i] == null || !zArr[i])) {
                sampleStreamArr[i] = null;
            }
        }
        this.f5763lliiI1.clear();
        for (int i2 = 0; i2 < exoTrackSelectionArr.length; i2++) {
            ExoTrackSelection exoTrackSelection = exoTrackSelectionArr[i2];
            if (exoTrackSelection != null) {
                TrackGroup trackGroup = exoTrackSelection.getTrackGroup();
                int iIndexOf = ((ImmutableList) Assertions.checkNotNull(this.f5752ILLIi)).indexOf(trackGroup);
                this.f5763lliiI1.add(((lLi1LL) Assertions.checkNotNull((lLi1LL) this.f5751IIiI.get(iIndexOf))).f26036IL1Iii);
                if (this.f5752ILLIi.contains(trackGroup) && sampleStreamArr[i2] == null) {
                    sampleStreamArr[i2] = new iILLL1(iIndexOf);
                    zArr2[i2] = true;
                }
            }
        }
        for (int i3 = 0; i3 < this.f5751IIiI.size(); i3++) {
            lLi1LL lli1ll = (lLi1LL) this.f5751IIiI.get(i3);
            if (!this.f5763lliiI1.contains(lli1ll.f26036IL1Iii)) {
                lli1ll.I1I();
            }
        }
        this.f5753I = true;
        LL1IL();
        return j;
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public void m5199LLlI1() {
        for (int i = 0; i < this.f5751IIiI.size(); i++) {
            ((lLi1LL) this.f5751IIiI.get(i)).m5206iILLL1();
        }
        Util.closeQuietly(this.f5756LlIl);
        this.f26030iI = true;
    }

    public static /* synthetic */ int IL1Iii(ILil iLil) {
        int i = iLil.f5760iiIIi11;
        iLil.f5760iiIIi11 = i + 1;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public void m5188lIII() {
        if (this.f26030iI || this.f5757LlLiLL) {
            return;
        }
        for (int i = 0; i < this.f5751IIiI.size(); i++) {
            if (((lLi1LL) this.f5751IIiI.get(i)).f26035I1I.getUpstreamFormat() == null) {
                return;
            }
        }
        this.f5757LlLiLL = true;
        this.f5752ILLIi = I11L(ImmutableList.copyOf((Collection) this.f5751IIiI));
        ((MediaPeriod.Callback) Assertions.checkNotNull(this.f5750I1L11L)).onPrepared(this);
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public int m5194L111(int i, FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i2) {
        return ((lLi1LL) this.f5751IIiI.get(i)).m5207lLi1LL(formatHolder, decoderInputBuffer, i2);
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public final boolean m5195LlLLL() {
        return this.f5761ili11 != -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public long getBufferedPositionUs() {
        if (this.f5755LIl || this.f5751IIiI.isEmpty()) {
            return Long.MIN_VALUE;
        }
        if (m5195LlLLL()) {
            return this.f5761ili11;
        }
        boolean z = true;
        long jMin = Long.MAX_VALUE;
        for (int i = 0; i < this.f5751IIiI.size(); i++) {
            lLi1LL lli1ll = (lLi1LL) this.f5751IIiI.get(i);
            if (!lli1ll.f5770IL) {
                jMin = Math.min(jMin, lli1ll.m5203IL());
                z = false;
            }
        }
        return (z || jMin == Long.MIN_VALUE) ? this.f26029i1 : jMin;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public TrackGroupArray getTrackGroups() {
        Assertions.checkState(this.f5757LlLiLL);
        return new TrackGroupArray((TrackGroup[]) ((ImmutableList) Assertions.checkNotNull(this.f5752ILLIi)).toArray(new TrackGroup[0]));
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public boolean isLoading() {
        return !this.f5755LIl;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public void maybeThrowPrepareError() throws IOException {
        IOException iOException = this.f5764li11;
        if (iOException != null) {
            throw iOException;
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public void prepare(MediaPeriod.Callback callback, long j) {
        this.f5750I1L11L = callback;
        try {
            this.f5756LlIl.iIilII1();
        } catch (IOException e) {
            this.f5764li11 = e;
            Util.closeQuietly(this.f5756LlIl);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public final void m5198() {
        this.f5756LlIl.LLL();
        RtpDataChannel.Factory factoryCreateFallbackDataChannelFactory = this.f5758iI1iI.createFallbackDataChannelFactory();
        if (factoryCreateFallbackDataChannelFactory == null) {
            this.f26031iIilII1 = new RtspMediaSource.RtspPlaybackException("No fallback data channel factory for TCP retry");
            return;
        }
        ArrayList arrayList = new ArrayList(this.f5751IIiI.size());
        ArrayList arrayList2 = new ArrayList(this.f5763lliiI1.size());
        for (int i = 0; i < this.f5751IIiI.size(); i++) {
            lLi1LL lli1ll = (lLi1LL) this.f5751IIiI.get(i);
            if (lli1ll.f5770IL) {
                arrayList.add(lli1ll);
            } else {
                lLi1LL lli1ll2 = new lLi1LL(lli1ll.f26036IL1Iii.f26033IL1Iii, i, factoryCreateFallbackDataChannelFactory);
                arrayList.add(lli1ll2);
                lli1ll2.m5205L11I();
                if (this.f5763lliiI1.contains(lli1ll.f26036IL1Iii)) {
                    arrayList2.add(lli1ll2.f26036IL1Iii);
                }
            }
        }
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) this.f5751IIiI);
        this.f5751IIiI.clear();
        this.f5751IIiI.addAll(arrayList);
        this.f5763lliiI1.clear();
        this.f5763lliiI1.addAll(arrayList2);
        for (int i2 = 0; i2 < immutableListCopyOf.size(); i2++) {
            ((lLi1LL) immutableListCopyOf.get(i2)).I1I();
        }
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public boolean m52001(int i) {
        return ((lLi1LL) this.f5751IIiI.get(i)).Ilil();
    }

    public ILil(Allocator allocator, RtpDataChannel.Factory factory, Uri uri, I1I i1i, String str, boolean z) {
        this.f5762ill = allocator;
        this.f5758iI1iI = factory;
        this.f26028LLL = i1i;
        C0372ILil c0372ILil = new C0372ILil();
        this.f5754L11 = c0372ILil;
        this.f5756LlIl = new RtspClient(c0372ILil, c0372ILil, str, uri, z);
        this.f5751IIiI = new ArrayList();
        this.f5763lliiI1 = new ArrayList();
        this.f5761ili11 = -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public boolean continueLoading(long j) {
        return isLoading();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public void discardBuffer(long j, boolean z) {
        if (!m5195LlLLL()) {
            for (int i = 0; i < this.f5751IIiI.size(); i++) {
                lLi1LL lli1ll = (lLi1LL) this.f5751IIiI.get(i);
                if (!lli1ll.f5770IL) {
                    lli1ll.f26035I1I.discardTo(j, z, true);
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public long getNextLoadPositionUs() {
        return getBufferedPositionUs();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long seekToUs(long j) {
        if (m5195LlLLL()) {
            return this.f5761ili11;
        }
        if (!llI(j)) {
            this.f26029i1 = j;
            this.f5761ili11 = j;
            this.f5756LlIl.m5229I1L11L(j);
            for (int i = 0; i < this.f5751IIiI.size(); i++) {
                ((lLi1LL) this.f5751IIiI.get(i)).m5204IiL(j);
            }
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public ImmutableList getStreamKeys(List list) {
        return ImmutableList.of();
    }
}
