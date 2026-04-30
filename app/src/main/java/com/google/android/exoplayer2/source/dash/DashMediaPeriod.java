package com.google.android.exoplayer2.source.dash;

import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseIntArray;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import com.google.android.exoplayer2.drm.DrmSessionManager;
import com.google.android.exoplayer2.offline.StreamKey;
import com.google.android.exoplayer2.source.CompositeSequenceableLoaderFactory;
import com.google.android.exoplayer2.source.EmptySampleStream;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.source.SequenceableLoader;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.chunk.ChunkSampleStream;
import com.google.android.exoplayer2.source.dash.DashChunkSource;
import com.google.android.exoplayer2.source.dash.PlayerEmsgHandler;
import com.google.android.exoplayer2.source.dash.manifest.AdaptationSet;
import com.google.android.exoplayer2.source.dash.manifest.DashManifest;
import com.google.android.exoplayer2.source.dash.manifest.Descriptor;
import com.google.android.exoplayer2.source.dash.manifest.EventStream;
import com.google.android.exoplayer2.source.dash.manifest.Period;
import com.google.android.exoplayer2.source.dash.manifest.Representation;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.LoaderErrorThrower;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p280LllL.L11I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class DashMediaPeriod implements MediaPeriod, SequenceableLoader.Callback, ChunkSampleStream.ReleaseCallback {

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public DashManifest f25935I1;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final Allocator f5609I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final LoadErrorHandlingPolicy f5610IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final TrackGroupArray f5611ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final TransferListener f5613L11;

    /* JADX INFO: renamed from: L1iI1, reason: collision with root package name */
    public List f25936L1iI1;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public final MediaSourceEventListener.EventDispatcher f5614LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final long f25937LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final DrmSessionManager f5615LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public MediaPeriod.Callback f5616LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final PlayerEmsgHandler f25938i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public final DrmSessionEventListener.EventDispatcher f25939iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final LoaderErrorThrower f5617iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final CompositeSequenceableLoaderFactory f25940iIilII1;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public SequenceableLoader f5618iILilI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final int f5621ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final BaseUrlExclusionList f5622lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final TrackGroupInfo[] f5623li11;

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public int f5624i11i;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final DashChunkSource.Factory f5625;

    /* JADX INFO: renamed from: lL, reason: collision with root package name */
    public static final Pattern f25934lL = Pattern.compile("CC([1-4])=(.+)");

    /* JADX INFO: renamed from: l1Lll, reason: collision with root package name */
    public static final Pattern f25933l1Lll = Pattern.compile("([1-4])=lang:(\\w+)(,.+)?");

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public ChunkSampleStream[] f5612I = m5099ILl(0);

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public lLi1LL[] f5619iiIIi11 = new lLi1LL[0];

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final IdentityHashMap f5620ili11 = new IdentityHashMap();

    public static final class TrackGroupInfo {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final int f25941I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final int[] f25942IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final int f25943ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public final int f25944Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final int f5626IL;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public final int f5627iILLL1;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public final int f5628lLi1LL;

        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface TrackGroupCategory {
        }

        public static TrackGroupInfo I1I(int i) {
            return new TrackGroupInfo(5, 2, new int[0], -1, -1, -1, i);
        }

        public static TrackGroupInfo IL1Iii(int[] iArr, int i) {
            return new TrackGroupInfo(3, 1, iArr, i, -1, -1, -1);
        }

        public static TrackGroupInfo ILil(int[] iArr, int i) {
            return new TrackGroupInfo(5, 1, iArr, i, -1, -1, -1);
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public static TrackGroupInfo m5110IL(int i, int[] iArr, int i2, int i3, int i4) {
            return new TrackGroupInfo(i, 0, iArr, i2, i3, i4, -1);
        }

        public TrackGroupInfo(int i, int i2, int[] iArr, int i3, int i4, int i5, int i6) {
            this.f25943ILil = i;
            this.f25942IL1Iii = iArr;
            this.f25941I1I = i2;
            this.f25944Ilil = i3;
            this.f5628lLi1LL = i4;
            this.f5627iILLL1 = i5;
            this.f5626IL = i6;
        }
    }

    public static void IL1Iii(List list, TrackGroup[] trackGroupArr, TrackGroupInfo[] trackGroupInfoArr, int i) {
        int i2 = 0;
        while (i2 < list.size()) {
            trackGroupArr[i] = new TrackGroup(new Format.Builder().setId(((EventStream) list.get(i2)).id()).setSampleMimeType("application/x-emsg").build());
            trackGroupInfoArr[i] = TrackGroupInfo.I1I(i2);
            i2++;
            i++;
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static Format[] m5101IiL(List list, int[] iArr) {
        for (int i : iArr) {
            AdaptationSet adaptationSet = (AdaptationSet) list.get(i);
            List<Descriptor> list2 = ((AdaptationSet) list.get(i)).accessibilityDescriptors;
            for (int i2 = 0; i2 < list2.size(); i2++) {
                Descriptor descriptor = list2.get(i2);
                if ("urn:scte:dash:cc:cea-608:2015".equals(descriptor.schemeIdUri)) {
                    Format.Builder sampleMimeType = new Format.Builder().setSampleMimeType("application/cea-608");
                    int i3 = adaptationSet.id;
                    StringBuilder sb = new StringBuilder(18);
                    sb.append(i3);
                    sb.append(":cea608");
                    return LlLI1(descriptor, f25934lL, sampleMimeType.setId(sb.toString()).build());
                }
                if ("urn:scte:dash:cc:cea-708:2015".equals(descriptor.schemeIdUri)) {
                    Format.Builder sampleMimeType2 = new Format.Builder().setSampleMimeType("application/cea-708");
                    int i4 = adaptationSet.id;
                    StringBuilder sb2 = new StringBuilder(18);
                    sb2.append(i4);
                    sb2.append(":cea708");
                    return LlLI1(descriptor, f25933l1Lll, sampleMimeType2.setId(sb2.toString()).build());
                }
            }
        }
        return new Format[0];
    }

    public static Format[] LlLI1(Descriptor descriptor, Pattern pattern, Format format) {
        String str = descriptor.value;
        if (str == null) {
            return new Format[]{format};
        }
        String[] strArrSplit = Util.split(str, ";");
        Format[] formatArr = new Format[strArrSplit.length];
        for (int i = 0; i < strArrSplit.length; i++) {
            Matcher matcher = pattern.matcher(strArrSplit[i]);
            if (!matcher.matches()) {
                return new Format[]{format};
            }
            int i2 = Integer.parseInt(matcher.group(1));
            Format.Builder builderBuildUpon = format.buildUpon();
            String str2 = format.id;
            StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 12);
            sb.append(str2);
            sb.append(":");
            sb.append(i2);
            formatArr[i] = builderBuildUpon.setId(sb.toString()).setAccessibilityChannel(i2).setLanguage(matcher.group(2)).build();
        }
        return formatArr;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static boolean m5102Ll1(List list, int[] iArr) {
        for (int i : iArr) {
            List<Representation> list2 = ((AdaptationSet) list.get(i)).representations;
            for (int i2 = 0; i2 < list2.size(); i2++) {
                if (!list2.get(i2).inbandEventStreams.isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static int m5105lIiI(int i, List list, int[][] iArr, boolean[] zArr, Format[][] formatArr) {
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            if (m5102Ll1(list, iArr[i3])) {
                zArr[i3] = true;
                i2++;
            }
            Format[] formatArrM5101IiL = m5101IiL(list, iArr[i3]);
            formatArr[i3] = formatArrM5101IiL;
            if (formatArrM5101IiL.length != 0) {
                i2++;
            }
        }
        return i2;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static Descriptor m5106lLi1LL(List list, String str) {
        for (int i = 0; i < list.size(); i++) {
            Descriptor descriptor = (Descriptor) list.get(i);
            if (str.equals(descriptor.schemeIdUri)) {
                return descriptor;
            }
        }
        return null;
    }

    public final int[] ILL(ExoTrackSelection[] exoTrackSelectionArr) {
        int[] iArr = new int[exoTrackSelectionArr.length];
        for (int i = 0; i < exoTrackSelectionArr.length; i++) {
            ExoTrackSelection exoTrackSelection = exoTrackSelectionArr[i];
            if (exoTrackSelection != null) {
                iArr[i] = this.f5611ILLIi.indexOf(exoTrackSelection.getTrackGroup());
            } else {
                iArr[i] = -1;
            }
        }
        return iArr;
    }

    public final void iIi1(ExoTrackSelection[] exoTrackSelectionArr, SampleStream[] sampleStreamArr, int[] iArr) {
        boolean z;
        for (int i = 0; i < exoTrackSelectionArr.length; i++) {
            SampleStream sampleStream = sampleStreamArr[i];
            if ((sampleStream instanceof EmptySampleStream) || (sampleStream instanceof ChunkSampleStream.EmbeddedSampleStream)) {
                int iM5109il = m5109il(i, iArr);
                if (iM5109il == -1) {
                    z = sampleStreamArr[i] instanceof EmptySampleStream;
                } else {
                    SampleStream sampleStream2 = sampleStreamArr[i];
                    z = (sampleStream2 instanceof ChunkSampleStream.EmbeddedSampleStream) && ((ChunkSampleStream.EmbeddedSampleStream) sampleStream2).parent == sampleStreamArr[iM5109il];
                }
                if (!z) {
                    SampleStream sampleStream3 = sampleStreamArr[i];
                    if (sampleStream3 instanceof ChunkSampleStream.EmbeddedSampleStream) {
                        ((ChunkSampleStream.EmbeddedSampleStream) sampleStream3).release();
                    }
                    sampleStreamArr[i] = null;
                }
            }
        }
    }

    public final void iIlLiL(ExoTrackSelection[] exoTrackSelectionArr, SampleStream[] sampleStreamArr, boolean[] zArr, long j, int[] iArr) {
        for (int i = 0; i < exoTrackSelectionArr.length; i++) {
            ExoTrackSelection exoTrackSelection = exoTrackSelectionArr[i];
            if (exoTrackSelection != null) {
                SampleStream sampleStream = sampleStreamArr[i];
                if (sampleStream == null) {
                    zArr[i] = true;
                    TrackGroupInfo trackGroupInfo = this.f5623li11[iArr[i]];
                    int i2 = trackGroupInfo.f25941I1I;
                    if (i2 == 0) {
                        sampleStreamArr[i] = I1I(trackGroupInfo, exoTrackSelection, j);
                    } else if (i2 == 2) {
                        sampleStreamArr[i] = new lLi1LL((EventStream) this.f25936L1iI1.get(trackGroupInfo.f5626IL), exoTrackSelection.getTrackGroup().getFormat(0), this.f25935I1.dynamic);
                    }
                } else if (sampleStream instanceof ChunkSampleStream) {
                    ((DashChunkSource) ((ChunkSampleStream) sampleStream).getChunkSource()).updateTrackSelection(exoTrackSelection);
                }
            }
        }
        for (int i3 = 0; i3 < exoTrackSelectionArr.length; i3++) {
            if (sampleStreamArr[i3] == null && exoTrackSelectionArr[i3] != null) {
                TrackGroupInfo trackGroupInfo2 = this.f5623li11[iArr[i3]];
                if (trackGroupInfo2.f25941I1I == 1) {
                    int iM5109il = m5109il(i3, iArr);
                    if (iM5109il == -1) {
                        sampleStreamArr[i3] = new EmptySampleStream();
                    } else {
                        sampleStreamArr[i3] = ((ChunkSampleStream) sampleStreamArr[iM5109il]).selectEmbeddedTrack(j, trackGroupInfo2.f25943ILil);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final void m5107lIlii(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr) {
        for (int i = 0; i < exoTrackSelectionArr.length; i++) {
            if (exoTrackSelectionArr[i] == null || !zArr[i]) {
                SampleStream sampleStream = sampleStreamArr[i];
                if (sampleStream instanceof ChunkSampleStream) {
                    ((ChunkSampleStream) sampleStream).release(this);
                } else if (sampleStream instanceof ChunkSampleStream.EmbeddedSampleStream) {
                    ((ChunkSampleStream.EmbeddedSampleStream) sampleStream).release();
                }
                sampleStreamArr[i] = null;
            }
        }
    }

    @Override // com.google.android.exoplayer2.source.chunk.ChunkSampleStream.ReleaseCallback
    public synchronized void onSampleStreamReleased(ChunkSampleStream chunkSampleStream) {
        PlayerEmsgHandler.PlayerTrackEmsgHandler playerTrackEmsgHandler = (PlayerEmsgHandler.PlayerTrackEmsgHandler) this.f5620ili11.remove(chunkSampleStream);
        if (playerTrackEmsgHandler != null) {
            playerTrackEmsgHandler.release();
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long readDiscontinuity() {
        return -9223372036854775807L;
    }

    public DashMediaPeriod(int i, DashManifest dashManifest, BaseUrlExclusionList baseUrlExclusionList, int i2, DashChunkSource.Factory factory, TransferListener transferListener, DrmSessionManager drmSessionManager, DrmSessionEventListener.EventDispatcher eventDispatcher, LoadErrorHandlingPolicy loadErrorHandlingPolicy, MediaSourceEventListener.EventDispatcher eventDispatcher2, long j, LoaderErrorThrower loaderErrorThrower, Allocator allocator, CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory, PlayerEmsgHandler.PlayerEmsgCallback playerEmsgCallback) {
        this.f5621ill = i;
        this.f25935I1 = dashManifest;
        this.f5622lliiI1 = baseUrlExclusionList;
        this.f5624i11i = i2;
        this.f5625 = factory;
        this.f5613L11 = transferListener;
        this.f5615LlIl = drmSessionManager;
        this.f25939iI = eventDispatcher;
        this.f5610IIiI = loadErrorHandlingPolicy;
        this.f5614LIl = eventDispatcher2;
        this.f25937LLL = j;
        this.f5617iI1iI = loaderErrorThrower;
        this.f5609I1L11L = allocator;
        this.f25940iIilII1 = compositeSequenceableLoaderFactory;
        this.f25938i1 = new PlayerEmsgHandler(dashManifest, playerEmsgCallback, allocator);
        this.f5618iILilI = compositeSequenceableLoaderFactory.createCompositeSequenceableLoader(this.f5612I);
        Period period = dashManifest.getPeriod(i2);
        List<EventStream> list = period.eventStreams;
        this.f25936L1iI1 = list;
        Pair pairM5100IL = m5100IL(drmSessionManager, period.adaptationSets, list);
        this.f5611ILLIi = (TrackGroupArray) pairM5100IL.first;
        this.f5623li11 = (TrackGroupInfo[]) pairM5100IL.second;
    }

    public static int ILil(DrmSessionManager drmSessionManager, List list, int[][] iArr, int i, boolean[] zArr, Format[][] formatArr, TrackGroup[] trackGroupArr, TrackGroupInfo[] trackGroupInfoArr) {
        int i2;
        int i3;
        int i4 = 0;
        int i5 = 0;
        while (i4 < i) {
            int[] iArr2 = iArr[i4];
            ArrayList arrayList = new ArrayList();
            for (int i6 : iArr2) {
                arrayList.addAll(((AdaptationSet) list.get(i6)).representations);
            }
            int size = arrayList.size();
            Format[] formatArr2 = new Format[size];
            for (int i7 = 0; i7 < size; i7++) {
                Format format = ((Representation) arrayList.get(i7)).format;
                formatArr2[i7] = format.copyWithCryptoType(drmSessionManager.getCryptoType(format));
            }
            AdaptationSet adaptationSet = (AdaptationSet) list.get(iArr2[0]);
            int i8 = i5 + 1;
            if (zArr[i4]) {
                i2 = i5 + 2;
            } else {
                i2 = i8;
                i8 = -1;
            }
            if (formatArr[i4].length != 0) {
                i3 = i2 + 1;
            } else {
                i3 = i2;
                i2 = -1;
            }
            trackGroupArr[i5] = new TrackGroup(formatArr2);
            trackGroupInfoArr[i5] = TrackGroupInfo.m5110IL(adaptationSet.type, iArr2, i5, i8, i2);
            if (i8 != -1) {
                Format.Builder builder = new Format.Builder();
                int i9 = adaptationSet.id;
                StringBuilder sb = new StringBuilder(16);
                sb.append(i9);
                sb.append(":emsg");
                trackGroupArr[i8] = new TrackGroup(builder.setId(sb.toString()).setSampleMimeType("application/x-emsg").build());
                trackGroupInfoArr[i8] = TrackGroupInfo.ILil(iArr2, i5);
            }
            if (i2 != -1) {
                trackGroupArr[i2] = new TrackGroup(formatArr[i4]);
                trackGroupInfoArr[i2] = TrackGroupInfo.IL1Iii(iArr2, i5);
            }
            i4++;
            i5 = i3;
        }
        return i5;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static ChunkSampleStream[] m5099ILl(int i) {
        return new ChunkSampleStream[i];
    }

    public static Descriptor Ilil(List list) {
        return m5106lLi1LL(list, "urn:mpeg:dash:adaptation-set-switching:2016");
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static Descriptor m5104iILLL1(List list) {
        return m5106lLi1LL(list, "http://dashif.org/guidelines/trickmode");
    }

    public void I11li1(DashManifest dashManifest, int i) {
        this.f25935I1 = dashManifest;
        this.f5624i11i = i;
        this.f25938i1.updateManifest(dashManifest);
        ChunkSampleStream[] chunkSampleStreamArr = this.f5612I;
        if (chunkSampleStreamArr != null) {
            for (ChunkSampleStream chunkSampleStream : chunkSampleStreamArr) {
                ((DashChunkSource) chunkSampleStream.getChunkSource()).updateManifest(dashManifest, i);
            }
            this.f5616LlLiLL.onContinueLoadingRequested(this);
        }
        this.f25936L1iI1 = dashManifest.getPeriod(i).eventStreams;
        for (lLi1LL lli1ll : this.f5619iiIIi11) {
            Iterator it = this.f25936L1iI1.iterator();
            while (true) {
                if (it.hasNext()) {
                    EventStream eventStream = (EventStream) it.next();
                    if (eventStream.id().equals(lli1ll.IL1Iii())) {
                        lli1ll.I1I(eventStream, dashManifest.dynamic && i == dashManifest.getPeriodCount() - 1);
                    }
                }
            }
        }
    }

    public final ChunkSampleStream I1I(TrackGroupInfo trackGroupInfo, ExoTrackSelection exoTrackSelection, long j) {
        int i;
        TrackGroup trackGroup;
        TrackGroup trackGroup2;
        int i2;
        int i3 = trackGroupInfo.f5628lLi1LL;
        boolean z = i3 != -1;
        PlayerEmsgHandler.PlayerTrackEmsgHandler playerTrackEmsgHandlerNewPlayerTrackEmsgHandler = null;
        if (z) {
            trackGroup = this.f5611ILLIi.get(i3);
            i = 1;
        } else {
            i = 0;
            trackGroup = null;
        }
        int i4 = trackGroupInfo.f5627iILLL1;
        boolean z2 = i4 != -1;
        if (z2) {
            trackGroup2 = this.f5611ILLIi.get(i4);
            i += trackGroup2.length;
        } else {
            trackGroup2 = null;
        }
        Format[] formatArr = new Format[i];
        int[] iArr = new int[i];
        if (z) {
            formatArr[0] = trackGroup.getFormat(0);
            iArr[0] = 5;
            i2 = 1;
        } else {
            i2 = 0;
        }
        ArrayList arrayList = new ArrayList();
        if (z2) {
            for (int i5 = 0; i5 < trackGroup2.length; i5++) {
                Format format = trackGroup2.getFormat(i5);
                formatArr[i2] = format;
                iArr[i2] = 3;
                arrayList.add(format);
                i2++;
            }
        }
        if (this.f25935I1.dynamic && z) {
            playerTrackEmsgHandlerNewPlayerTrackEmsgHandler = this.f25938i1.newPlayerTrackEmsgHandler();
        }
        PlayerEmsgHandler.PlayerTrackEmsgHandler playerTrackEmsgHandler = playerTrackEmsgHandlerNewPlayerTrackEmsgHandler;
        ChunkSampleStream chunkSampleStream = new ChunkSampleStream(trackGroupInfo.f25943ILil, iArr, formatArr, this.f5625.createDashChunkSource(this.f5617iI1iI, this.f25935I1, this.f5622lliiI1, this.f5624i11i, trackGroupInfo.f25942IL1Iii, exoTrackSelection, trackGroupInfo.f25943ILil, this.f25937LLL, z, arrayList, playerTrackEmsgHandler, this.f5613L11), this, this.f5609I1L11L, j, this.f5615LlIl, this.f25939iI, this.f5610IIiI, this.f5614LIl);
        synchronized (this) {
            this.f5620ili11.put(chunkSampleStream, playerTrackEmsgHandler);
        }
        return chunkSampleStream;
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader.Callback
    /* JADX INFO: renamed from: Lil, reason: merged with bridge method [inline-methods] */
    public void onContinueLoadingRequested(ChunkSampleStream chunkSampleStream) {
        this.f5616LlLiLL.onContinueLoadingRequested(this);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public boolean continueLoading(long j) {
        return this.f5618iILilI.continueLoading(j);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public void discardBuffer(long j, boolean z) {
        for (ChunkSampleStream chunkSampleStream : this.f5612I) {
            chunkSampleStream.discardBuffer(j, z);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long getAdjustedSeekPositionUs(long j, SeekParameters seekParameters) {
        for (ChunkSampleStream chunkSampleStream : this.f5612I) {
            if (chunkSampleStream.primaryTrackType == 2) {
                return chunkSampleStream.getAdjustedSeekPositionUs(j, seekParameters);
            }
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public long getBufferedPositionUs() {
        return this.f5618iILilI.getBufferedPositionUs();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public long getNextLoadPositionUs() {
        return this.f5618iILilI.getNextLoadPositionUs();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public List getStreamKeys(List list) {
        List<AdaptationSet> list2 = this.f25935I1.getPeriod(this.f5624i11i).adaptationSets;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ExoTrackSelection exoTrackSelection = (ExoTrackSelection) it.next();
            TrackGroupInfo trackGroupInfo = this.f5623li11[this.f5611ILLIi.indexOf(exoTrackSelection.getTrackGroup())];
            if (trackGroupInfo.f25941I1I == 0) {
                int[] iArr = trackGroupInfo.f25942IL1Iii;
                int length = exoTrackSelection.length();
                int[] iArr2 = new int[length];
                for (int i = 0; i < exoTrackSelection.length(); i++) {
                    iArr2[i] = exoTrackSelection.getIndexInTrackGroup(i);
                }
                Arrays.sort(iArr2);
                int size = list2.get(iArr[0]).representations.size();
                int i2 = 0;
                int i3 = 0;
                for (int i4 = 0; i4 < length; i4++) {
                    int i5 = iArr2[i4];
                    while (true) {
                        int i6 = i3 + size;
                        if (i5 >= i6) {
                            i2++;
                            size = list2.get(iArr[i2]).representations.size();
                            i3 = i6;
                        }
                    }
                    arrayList.add(new StreamKey(this.f5624i11i, iArr[i2], i5 - i3));
                }
            }
        }
        return arrayList;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public TrackGroupArray getTrackGroups() {
        return this.f5611ILLIi;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public boolean isLoading() {
        return this.f5618iILilI.isLoading();
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public void m5108llL1ii() {
        this.f25938i1.release();
        for (ChunkSampleStream chunkSampleStream : this.f5612I) {
            chunkSampleStream.release(this);
        }
        this.f5616LlLiLL = null;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public void maybeThrowPrepareError() throws IOException {
        this.f5617iI1iI.maybeThrowError();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public void prepare(MediaPeriod.Callback callback, long j) {
        this.f5616LlLiLL = callback;
        callback.onPrepared(this);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public void reevaluateBuffer(long j) {
        this.f5618iILilI.reevaluateBuffer(j);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long seekToUs(long j) throws Throwable {
        for (ChunkSampleStream chunkSampleStream : this.f5612I) {
            chunkSampleStream.seekToUs(j);
        }
        for (lLi1LL lli1ll : this.f5619iiIIi11) {
            lli1ll.ILil(j);
        }
        return j;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final int m5109il(int i, int[] iArr) {
        int i2 = iArr[i];
        if (i2 == -1) {
            return -1;
        }
        int i3 = this.f5623li11[i2].f25944Ilil;
        for (int i4 = 0; i4 < iArr.length; i4++) {
            int i5 = iArr[i4];
            if (i5 == i3 && this.f5623li11[i5].f25941I1I == 0) {
                return i4;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static Pair m5100IL(DrmSessionManager drmSessionManager, List list, List list2) {
        int[][] iArrM5103L11I = m5103L11I(list);
        int length = iArrM5103L11I.length;
        boolean[] zArr = new boolean[length];
        Format[][] formatArr = new Format[length][];
        int iM5105lIiI = m5105lIiI(length, list, iArrM5103L11I, zArr, formatArr) + length + list2.size();
        TrackGroup[] trackGroupArr = new TrackGroup[iM5105lIiI];
        TrackGroupInfo[] trackGroupInfoArr = new TrackGroupInfo[iM5105lIiI];
        IL1Iii(list2, trackGroupArr, trackGroupInfoArr, ILil(drmSessionManager, list, iArrM5103L11I, length, zArr, formatArr, trackGroupArr, trackGroupInfoArr));
        return Pair.create(new TrackGroupArray(trackGroupArr), trackGroupInfoArr);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static int[][] m5103L11I(List list) {
        int iMin;
        Descriptor descriptorIlil;
        int size = list.size();
        SparseIntArray sparseIntArray = new SparseIntArray(size);
        ArrayList arrayList = new ArrayList(size);
        SparseArray sparseArray = new SparseArray(size);
        for (int i = 0; i < size; i++) {
            sparseIntArray.put(((AdaptationSet) list.get(i)).id, i);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(i));
            arrayList.add(arrayList2);
            sparseArray.put(i, arrayList2);
        }
        for (int i2 = 0; i2 < size; i2++) {
            AdaptationSet adaptationSet = (AdaptationSet) list.get(i2);
            Descriptor descriptorM5104iILLL1 = m5104iILLL1(adaptationSet.essentialProperties);
            if (descriptorM5104iILLL1 == null) {
                descriptorM5104iILLL1 = m5104iILLL1(adaptationSet.supplementalProperties);
            }
            if (descriptorM5104iILLL1 == null || (iMin = sparseIntArray.get(Integer.parseInt(descriptorM5104iILLL1.value), -1)) == -1) {
                iMin = i2;
            }
            if (iMin == i2 && (descriptorIlil = Ilil(adaptationSet.supplementalProperties)) != null) {
                for (String str : Util.split(descriptorIlil.value, ",")) {
                    int i3 = sparseIntArray.get(Integer.parseInt(str), -1);
                    if (i3 != -1) {
                        iMin = Math.min(iMin, i3);
                    }
                }
            }
            if (iMin != i2) {
                List list2 = (List) sparseArray.get(i2);
                List list3 = (List) sparseArray.get(iMin);
                list3.addAll(list2);
                sparseArray.put(i2, list3);
                arrayList.remove(list2);
            }
        }
        int size2 = arrayList.size();
        int[][] iArr = new int[size2][];
        for (int i4 = 0; i4 < size2; i4++) {
            int[] iArrLlLI1 = L11I.LlLI1((Collection) arrayList.get(i4));
            iArr[i4] = iArrLlLI1;
            Arrays.sort(iArrLlLI1);
        }
        return iArr;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long selectTracks(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j) {
        int[] iArrILL = ILL(exoTrackSelectionArr);
        m5107lIlii(exoTrackSelectionArr, zArr, sampleStreamArr);
        iIi1(exoTrackSelectionArr, sampleStreamArr, iArrILL);
        iIlLiL(exoTrackSelectionArr, sampleStreamArr, zArr2, j, iArrILL);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (SampleStream sampleStream : sampleStreamArr) {
            if (sampleStream instanceof ChunkSampleStream) {
                arrayList.add((ChunkSampleStream) sampleStream);
            } else if (sampleStream instanceof lLi1LL) {
                arrayList2.add((lLi1LL) sampleStream);
            }
        }
        ChunkSampleStream[] chunkSampleStreamArrM5099ILl = m5099ILl(arrayList.size());
        this.f5612I = chunkSampleStreamArrM5099ILl;
        arrayList.toArray(chunkSampleStreamArrM5099ILl);
        lLi1LL[] lli1llArr = new lLi1LL[arrayList2.size()];
        this.f5619iiIIi11 = lli1llArr;
        arrayList2.toArray(lli1llArr);
        this.f5618iILilI = this.f25940iIilII1.createCompositeSequenceableLoader(this.f5612I);
        return j;
    }
}
