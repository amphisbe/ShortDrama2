package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import android.os.SystemClock;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.BehindLiveWindowException;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.chunk.BaseMediaChunkIterator;
import com.google.android.exoplayer2.source.chunk.Chunk;
import com.google.android.exoplayer2.source.chunk.DataChunk;
import com.google.android.exoplayer2.source.chunk.MediaChunkIterator;
import com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker;
import com.google.android.exoplayer2.trackselection.BaseTrackSelection;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.UriUtil;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.LllL;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p280LllL.L11I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class HlsChunkSource {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final DataSource f25955I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final HlsExtractorFactory f25956IL1Iii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public boolean f25957ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final DataSource f25958ILil;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public Uri f5652ILl;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final Uri[] f25959Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final TimestampAdjusterProvider f5653IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final TrackGroup f5654IiL;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public boolean f25960Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public ExoTrackSelection f25961LlLI1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final List f5656L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final HlsPlaylistTracker f5657iILLL1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public IOException f5658lIiI;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public boolean f5659lIlii;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final Format[] f5661lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final com.google.android.exoplayer2.source.hls.ILil f5662il = new com.google.android.exoplayer2.source.hls.ILil(4);

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public byte[] f5655Ll1 = Util.EMPTY_BYTE_ARRAY;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public long f5660llL1ii = -9223372036854775807L;

    public static final class I1I extends BaseTrackSelection {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public int f25962IL1Iii;

        @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
        public Object getSelectionData() {
            return null;
        }

        @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
        public int getSelectionReason() {
            return 0;
        }

        @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
        public int getSelectedIndex() {
            return this.f25962IL1Iii;
        }

        public I1I(TrackGroup trackGroup, int[] iArr) {
            super(trackGroup, iArr);
            this.f25962IL1Iii = indexOf(trackGroup.getFormat(iArr[0]));
        }

        @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
        public void updateSelectedTrack(long j, long j2, long j3, List list, MediaChunkIterator[] mediaChunkIteratorArr) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (!isBlacklisted(this.f25962IL1Iii, jElapsedRealtime)) {
                return;
            }
            for (int i = this.length - 1; i >= 0; i--) {
                if (!isBlacklisted(i, jElapsedRealtime)) {
                    this.f25962IL1Iii = i;
                    return;
                }
            }
            throw new IllegalStateException();
        }
    }

    public static final class IL1Iii extends DataChunk {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public byte[] f25963IL1Iii;

        public IL1Iii(DataSource dataSource, DataSpec dataSpec, Format format, int i, Object obj, byte[] bArr) {
            super(dataSource, dataSpec, 3, format, i, obj, bArr);
        }

        public byte[] IL1Iii() {
            return this.f25963IL1Iii;
        }

        @Override // com.google.android.exoplayer2.source.chunk.DataChunk
        public void consume(byte[] bArr, int i) {
            this.f25963IL1Iii = Arrays.copyOf(bArr, i);
        }
    }

    public final Chunk ILL(Uri uri, int i) {
        if (uri == null) {
            return null;
        }
        byte[] bArrI1I = this.f5662il.I1I(uri);
        if (bArrI1I != null) {
            this.f5662il.ILil(uri, bArrI1I);
            return null;
        }
        return new IL1Iii(this.f25955I1I, new DataSpec.Builder().setUri(uri).setFlags(1).build(), this.f5661lLi1LL[i], this.f25961LlLI1.getSelectionReason(), this.f25961LlLI1.getSelectionData(), this.f5655Ll1);
    }

    public final Pair Ilil(com.google.android.exoplayer2.source.hls.I1I i1i, boolean z, HlsMediaPlaylist hlsMediaPlaylist, long j, long j2) {
        if (i1i != null && !z) {
            if (!i1i.isLoadCompleted()) {
                return new Pair(Long.valueOf(i1i.chunkIndex), Integer.valueOf(i1i.f26003Ilil));
            }
            Long lValueOf = Long.valueOf(i1i.f26003Ilil == -1 ? i1i.getNextChunkIndex() : i1i.chunkIndex);
            int i = i1i.f26003Ilil;
            return new Pair(lValueOf, Integer.valueOf(i != -1 ? i + 1 : -1));
        }
        long j3 = hlsMediaPlaylist.durationUs + j;
        if (i1i != null && !this.f25960Lil) {
            j2 = i1i.startTimeUs;
        }
        if (!hlsMediaPlaylist.hasEndTag && j2 >= j3) {
            return new Pair(Long.valueOf(hlsMediaPlaylist.mediaSequence + ((long) hlsMediaPlaylist.segments.size())), -1);
        }
        long j4 = j2 - j;
        int i2 = 0;
        int iBinarySearchFloor = Util.binarySearchFloor((List<? extends Comparable<? super Long>>) hlsMediaPlaylist.segments, Long.valueOf(j4), true, !this.f5657iILLL1.isLive() || i1i == null);
        long j5 = ((long) iBinarySearchFloor) + hlsMediaPlaylist.mediaSequence;
        if (iBinarySearchFloor >= 0) {
            HlsMediaPlaylist.Segment segment = hlsMediaPlaylist.segments.get(iBinarySearchFloor);
            List<HlsMediaPlaylist.Part> list = j4 < segment.relativeStartTimeUs + segment.durationUs ? segment.parts : hlsMediaPlaylist.trailingParts;
            while (true) {
                if (i2 >= list.size()) {
                    break;
                }
                HlsMediaPlaylist.Part part = list.get(i2);
                if (j4 >= part.relativeStartTimeUs + part.durationUs) {
                    i2++;
                } else if (part.isIndependent) {
                    j5 += list == hlsMediaPlaylist.trailingParts ? 1L : 0L;
                    i = i2;
                }
            }
        }
        return new Pair(Long.valueOf(j5), Integer.valueOf(i));
    }

    public boolean LlLI1(Uri uri, long j) {
        int iIndexOf;
        int i = 0;
        while (true) {
            Uri[] uriArr = this.f25959Ilil;
            if (i >= uriArr.length) {
                i = -1;
                break;
            }
            if (uriArr[i].equals(uri)) {
                break;
            }
            i++;
        }
        if (i == -1 || (iIndexOf = this.f25961LlLI1.indexOf(i)) == -1) {
            return true;
        }
        this.f5659lIlii |= uri.equals(this.f5652ILl);
        return j == -9223372036854775807L || (this.f25961LlLI1.blacklist(iIndexOf, j) && this.f5657iILLL1.excludeMediaPlaylist(uri, j));
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public void m5120llL1ii() {
        this.f5658lIiI = null;
    }

    public static final class HlsChunkHolder {

        @Nullable
        public Chunk chunk;
        public boolean endOfStream;

        @Nullable
        public Uri playlistUrl;

        public void clear() {
            this.chunk = null;
            this.endOfStream = false;
            this.playlistUrl = null;
        }

        public HlsChunkHolder() {
            clear();
        }
    }

    public static final class ILil extends BaseMediaChunkIterator {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final String f25964I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final List f25965IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final long f25966ILil;

        public ILil(String str, long j, List list) {
            super(0L, list.size() - 1);
            this.f25964I1I = str;
            this.f25966ILil = j;
            this.f25965IL1Iii = list;
        }

        @Override // com.google.android.exoplayer2.source.chunk.MediaChunkIterator
        public long getChunkEndTimeUs() {
            checkInBounds();
            HlsMediaPlaylist.SegmentBase segmentBase = (HlsMediaPlaylist.SegmentBase) this.f25965IL1Iii.get((int) getCurrentIndex());
            return this.f25966ILil + segmentBase.relativeStartTimeUs + segmentBase.durationUs;
        }

        @Override // com.google.android.exoplayer2.source.chunk.MediaChunkIterator
        public long getChunkStartTimeUs() {
            checkInBounds();
            return this.f25966ILil + ((HlsMediaPlaylist.SegmentBase) this.f25965IL1Iii.get((int) getCurrentIndex())).relativeStartTimeUs;
        }

        @Override // com.google.android.exoplayer2.source.chunk.MediaChunkIterator
        public DataSpec getDataSpec() {
            checkInBounds();
            HlsMediaPlaylist.SegmentBase segmentBase = (HlsMediaPlaylist.SegmentBase) this.f25965IL1Iii.get((int) getCurrentIndex());
            return new DataSpec(UriUtil.resolveToUri(this.f25964I1I, segmentBase.url), segmentBase.byteRangeOffset, segmentBase.byteRangeLength);
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.source.hls.HlsChunkSource$I丨L, reason: invalid class name */
    public static final class IL {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final int f25967I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final HlsMediaPlaylist.SegmentBase f25968IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final long f25969ILil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final boolean f5663IL;

        public IL(HlsMediaPlaylist.SegmentBase segmentBase, long j, int i) {
            boolean z;
            this.f25968IL1Iii = segmentBase;
            this.f25969ILil = j;
            this.f25967I1I = i;
            if ((segmentBase instanceof HlsMediaPlaylist.Part) && ((HlsMediaPlaylist.Part) segmentBase).isPreload) {
                z = true;
            } else {
                z = false;
            }
            this.f5663IL = z;
        }
    }

    public static Uri I1I(HlsMediaPlaylist hlsMediaPlaylist, HlsMediaPlaylist.SegmentBase segmentBase) {
        String str;
        if (segmentBase == null || (str = segmentBase.fullSegmentEncryptionKeyUri) == null) {
            return null;
        }
        return UriUtil.resolveToUri(hlsMediaPlaylist.baseUri, str);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static List m5111IiL(HlsMediaPlaylist hlsMediaPlaylist, long j, int i) {
        int i2 = (int) (j - hlsMediaPlaylist.mediaSequence);
        if (i2 < 0 || hlsMediaPlaylist.segments.size() < i2) {
            return ImmutableList.of();
        }
        ArrayList arrayList = new ArrayList();
        if (i2 < hlsMediaPlaylist.segments.size()) {
            if (i != -1) {
                HlsMediaPlaylist.Segment segment = hlsMediaPlaylist.segments.get(i2);
                if (i == 0) {
                    arrayList.add(segment);
                } else if (i < segment.parts.size()) {
                    List<HlsMediaPlaylist.Part> list = segment.parts;
                    arrayList.addAll(list.subList(i, list.size()));
                }
                i2++;
            }
            List<HlsMediaPlaylist.Segment> list2 = hlsMediaPlaylist.segments;
            arrayList.addAll(list2.subList(i2, list2.size()));
            i = 0;
        }
        if (hlsMediaPlaylist.partTargetDurationUs != -9223372036854775807L) {
            int i3 = i != -1 ? i : 0;
            if (i3 < hlsMediaPlaylist.trailingParts.size()) {
                List<HlsMediaPlaylist.Part> list3 = hlsMediaPlaylist.trailingParts;
                arrayList.addAll(list3.subList(i3, list3.size()));
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static IL m5112lLi1LL(HlsMediaPlaylist hlsMediaPlaylist, long j, int i) {
        int i2 = (int) (j - hlsMediaPlaylist.mediaSequence);
        if (i2 == hlsMediaPlaylist.segments.size()) {
            if (i == -1) {
                i = 0;
            }
            if (i < hlsMediaPlaylist.trailingParts.size()) {
                return new IL(hlsMediaPlaylist.trailingParts.get(i), j, i);
            }
            return null;
        }
        HlsMediaPlaylist.Segment segment = hlsMediaPlaylist.segments.get(i2);
        if (i == -1) {
            return new IL(segment, j, -1);
        }
        if (i < segment.parts.size()) {
            return new IL(segment.parts.get(i), j, i);
        }
        int i3 = i2 + 1;
        if (i3 < hlsMediaPlaylist.segments.size()) {
            return new IL(hlsMediaPlaylist.segments.get(i3), j + 1, -1);
        }
        if (hlsMediaPlaylist.trailingParts.isEmpty()) {
            return null;
        }
        return new IL(hlsMediaPlaylist.trailingParts.get(0), j + 1, 0);
    }

    public boolean I11li1(long j, Chunk chunk, List list) {
        if (this.f5658lIiI != null) {
            return false;
        }
        return this.f25961LlLI1.shouldCancelChunkLoad(j, chunk, list);
    }

    public MediaChunkIterator[] IL1Iii(com.google.android.exoplayer2.source.hls.I1I i1i, long j) {
        int iIndexOf = i1i == null ? -1 : this.f5654IiL.indexOf(i1i.trackFormat);
        int length = this.f25961LlLI1.length();
        MediaChunkIterator[] mediaChunkIteratorArr = new MediaChunkIterator[length];
        for (int i = 0; i < length; i++) {
            int indexInTrackGroup = this.f25961LlLI1.getIndexInTrackGroup(i);
            Uri uri = this.f25959Ilil[indexInTrackGroup];
            if (this.f5657iILLL1.isSnapshotValid(uri)) {
                HlsMediaPlaylist playlistSnapshot = this.f5657iILLL1.getPlaylistSnapshot(uri, false);
                Assertions.checkNotNull(playlistSnapshot);
                long initialStartTimeUs = playlistSnapshot.startTimeUs - this.f5657iILLL1.getInitialStartTimeUs();
                Pair pairIlil = Ilil(i1i, indexInTrackGroup != iIndexOf, playlistSnapshot, initialStartTimeUs, j);
                mediaChunkIteratorArr[i] = new ILil(playlistSnapshot.baseUri, initialStartTimeUs, m5111IiL(playlistSnapshot, ((Long) pairIlil.first).longValue(), ((Integer) pairIlil.second).intValue()));
            } else {
                mediaChunkIteratorArr[i] = MediaChunkIterator.EMPTY;
            }
        }
        return mediaChunkIteratorArr;
    }

    public int ILil(com.google.android.exoplayer2.source.hls.I1I i1i) {
        if (i1i.f26003Ilil == -1) {
            return 1;
        }
        HlsMediaPlaylist hlsMediaPlaylist = (HlsMediaPlaylist) Assertions.checkNotNull(this.f5657iILLL1.getPlaylistSnapshot(this.f25959Ilil[this.f5654IiL.indexOf(i1i.trackFormat)], false));
        int i = (int) (i1i.chunkIndex - hlsMediaPlaylist.mediaSequence);
        if (i < 0) {
            return 1;
        }
        List<HlsMediaPlaylist.Part> list = i < hlsMediaPlaylist.segments.size() ? hlsMediaPlaylist.segments.get(i).parts : hlsMediaPlaylist.trailingParts;
        if (i1i.f26003Ilil >= list.size()) {
            return 2;
        }
        HlsMediaPlaylist.Part part = list.get(i1i.f26003Ilil);
        if (part.isPreload) {
            return 0;
        }
        return Util.areEqual(Uri.parse(UriUtil.resolve(hlsMediaPlaylist.baseUri, part.url)), i1i.dataSpec.uri) ? 1 : 2;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public boolean m5113ILl(Uri uri) {
        return Util.contains(this.f25959Ilil, uri);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m5114IL(long j, long j2, List list, boolean z, HlsChunkHolder hlsChunkHolder) {
        int i;
        com.google.android.exoplayer2.source.hls.I1I i1i = list.isEmpty() ? null : (com.google.android.exoplayer2.source.hls.I1I) LllL.m6323iILLL1(list);
        int iIndexOf = i1i == null ? -1 : this.f5654IiL.indexOf(i1i.trackFormat);
        long jMax = j2 - j;
        long jM5119lIlii = m5119lIlii(j);
        if (i1i != null && !this.f25960Lil) {
            long durationUs = i1i.getDurationUs();
            jMax = Math.max(0L, jMax - durationUs);
            if (jM5119lIlii != -9223372036854775807L) {
                jM5119lIlii = Math.max(0L, jM5119lIlii - durationUs);
            }
        }
        this.f25961LlLI1.updateSelectedTrack(j, jMax, jM5119lIlii, list, IL1Iii(i1i, j2));
        int selectedIndexInTrackGroup = this.f25961LlLI1.getSelectedIndexInTrackGroup();
        boolean z2 = iIndexOf != selectedIndexInTrackGroup;
        Uri uri = this.f25959Ilil[selectedIndexInTrackGroup];
        if (!this.f5657iILLL1.isSnapshotValid(uri)) {
            hlsChunkHolder.playlistUrl = uri;
            this.f5659lIlii &= uri.equals(this.f5652ILl);
            this.f5652ILl = uri;
            return;
        }
        HlsMediaPlaylist playlistSnapshot = this.f5657iILLL1.getPlaylistSnapshot(uri, true);
        Assertions.checkNotNull(playlistSnapshot);
        this.f25960Lil = playlistSnapshot.hasIndependentSegments;
        m5122lL(playlistSnapshot);
        long initialStartTimeUs = playlistSnapshot.startTimeUs - this.f5657iILLL1.getInitialStartTimeUs();
        Pair pairIlil = Ilil(i1i, z2, playlistSnapshot, initialStartTimeUs, j2);
        long jLongValue = ((Long) pairIlil.first).longValue();
        int iIntValue = ((Integer) pairIlil.second).intValue();
        int i2 = iIndexOf;
        if (jLongValue >= playlistSnapshot.mediaSequence || i1i == null || !z2) {
            i = selectedIndexInTrackGroup;
        } else {
            uri = this.f25959Ilil[i2];
            playlistSnapshot = this.f5657iILLL1.getPlaylistSnapshot(uri, true);
            Assertions.checkNotNull(playlistSnapshot);
            initialStartTimeUs = playlistSnapshot.startTimeUs - this.f5657iILLL1.getInitialStartTimeUs();
            Pair pairIlil2 = Ilil(i1i, false, playlistSnapshot, initialStartTimeUs, j2);
            jLongValue = ((Long) pairIlil2.first).longValue();
            iIntValue = ((Integer) pairIlil2.second).intValue();
            i = i2;
        }
        Uri uri2 = uri;
        HlsMediaPlaylist hlsMediaPlaylist = playlistSnapshot;
        if (jLongValue < hlsMediaPlaylist.mediaSequence) {
            this.f5658lIiI = new BehindLiveWindowException();
            return;
        }
        IL ilM5112lLi1LL = m5112lLi1LL(hlsMediaPlaylist, jLongValue, iIntValue);
        if (ilM5112lLi1LL == null) {
            if (!hlsMediaPlaylist.hasEndTag) {
                hlsChunkHolder.playlistUrl = uri2;
                this.f5659lIlii &= uri2.equals(this.f5652ILl);
                this.f5652ILl = uri2;
                return;
            } else {
                if (z || hlsMediaPlaylist.segments.isEmpty()) {
                    hlsChunkHolder.endOfStream = true;
                    return;
                }
                ilM5112lLi1LL = new IL((HlsMediaPlaylist.SegmentBase) LllL.m6323iILLL1(hlsMediaPlaylist.segments), (hlsMediaPlaylist.mediaSequence + ((long) hlsMediaPlaylist.segments.size())) - 1, -1);
            }
        }
        this.f5659lIlii = false;
        this.f5652ILl = null;
        Uri uriI1I = I1I(hlsMediaPlaylist, ilM5112lLi1LL.f25968IL1Iii.initializationSegment);
        Chunk chunkILL = ILL(uriI1I, i);
        hlsChunkHolder.chunk = chunkILL;
        if (chunkILL != null) {
            return;
        }
        Uri uriI1I2 = I1I(hlsMediaPlaylist, ilM5112lLi1LL.f25968IL1Iii);
        Chunk chunkILL2 = ILL(uriI1I2, i);
        hlsChunkHolder.chunk = chunkILL2;
        if (chunkILL2 != null) {
            return;
        }
        long j3 = initialStartTimeUs;
        boolean zM5157ILl = com.google.android.exoplayer2.source.hls.I1I.m5157ILl(i1i, uri2, hlsMediaPlaylist, ilM5112lLi1LL, j3);
        if (zM5157ILl && ilM5112lLi1LL.f5663IL) {
            return;
        }
        hlsChunkHolder.chunk = com.google.android.exoplayer2.source.hls.I1I.ILil(this.f25956IL1Iii, this.f25958ILil, this.f5661lLi1LL[i], j3, hlsMediaPlaylist, ilM5112lLi1LL, uri2, this.f5656L11I, this.f25961LlLI1.getSelectionReason(), this.f25961LlLI1.getSelectionData(), this.f25957ILL, this.f5653IL, i1i, this.f5662il.IL1Iii(uriI1I2), this.f5662il.IL1Iii(uriI1I), zM5157ILl);
    }

    public void Lil(Chunk chunk) {
        if (chunk instanceof IL1Iii) {
            IL1Iii iL1Iii = (IL1Iii) chunk;
            this.f5655Ll1 = iL1Iii.getDataHolder();
            this.f5662il.ILil(iL1Iii.dataSpec.uri, (byte[]) Assertions.checkNotNull(iL1Iii.IL1Iii()));
        }
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public boolean m5115Ll1(Chunk chunk, long j) {
        ExoTrackSelection exoTrackSelection = this.f25961LlLI1;
        return exoTrackSelection.blacklist(exoTrackSelection.indexOf(this.f5654IiL.indexOf(chunk.trackFormat)), j);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public TrackGroup m5116L11I() {
        return this.f5654IiL;
    }

    public void iIi1(boolean z) {
        this.f25957ILL = z;
    }

    public void iIlLiL(ExoTrackSelection exoTrackSelection) {
        this.f25961LlLI1 = exoTrackSelection;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int m5117iILLL1(long j, List list) {
        return (this.f5658lIiI != null || this.f25961LlLI1.length() < 2) ? list.size() : this.f25961LlLI1.evaluateQueueSize(j, list);
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public void m5118lIiI() throws IOException {
        IOException iOException = this.f5658lIiI;
        if (iOException != null) {
            throw iOException;
        }
        Uri uri = this.f5652ILl;
        if (uri == null || !this.f5659lIlii) {
            return;
        }
        this.f5657iILLL1.maybeThrowPlaylistRefreshError(uri);
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final long m5119lIlii(long j) {
        long j2 = this.f5660llL1ii;
        if (j2 != -9223372036854775807L) {
            return j2 - j;
        }
        return -9223372036854775807L;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public ExoTrackSelection m5121il() {
        return this.f25961LlLI1;
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public final void m5122lL(HlsMediaPlaylist hlsMediaPlaylist) {
        this.f5660llL1ii = hlsMediaPlaylist.hasEndTag ? -9223372036854775807L : hlsMediaPlaylist.getEndTimeUs() - this.f5657iILLL1.getInitialStartTimeUs();
    }

    public HlsChunkSource(HlsExtractorFactory hlsExtractorFactory, HlsPlaylistTracker hlsPlaylistTracker, Uri[] uriArr, Format[] formatArr, HlsDataSourceFactory hlsDataSourceFactory, TransferListener transferListener, TimestampAdjusterProvider timestampAdjusterProvider, List list) {
        this.f25956IL1Iii = hlsExtractorFactory;
        this.f5657iILLL1 = hlsPlaylistTracker;
        this.f25959Ilil = uriArr;
        this.f5661lLi1LL = formatArr;
        this.f5653IL = timestampAdjusterProvider;
        this.f5656L11I = list;
        DataSource dataSourceCreateDataSource = hlsDataSourceFactory.createDataSource(1);
        this.f25958ILil = dataSourceCreateDataSource;
        if (transferListener != null) {
            dataSourceCreateDataSource.addTransferListener(transferListener);
        }
        this.f25955I1I = hlsDataSourceFactory.createDataSource(3);
        this.f5654IiL = new TrackGroup(formatArr);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < uriArr.length; i++) {
            if ((formatArr[i].roleFlags & 16384) == 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        this.f25961LlLI1 = new I1I(this.f5654IiL, L11I.LlLI1(arrayList));
    }
}
