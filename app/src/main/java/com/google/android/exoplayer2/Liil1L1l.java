package com.google.android.exoplayer2;

import com.google.android.exoplayer2.source.ClippingMediaPeriod;
import com.google.android.exoplayer2.source.EmptySampleStream;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.trackselection.TrackSelector;
import com.google.android.exoplayer2.trackselection.TrackSelectorResult;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class Liil1L1l {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final SampleStream[] f25359I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final MediaPeriod f25360IL1Iii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public final MediaSourceList f25361ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Object f25362ILil;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public TrackSelectorResult f5091ILl;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public boolean f25363Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean f5092IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final boolean[] f5093IiL;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public long f25364Lil;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public Liil1L1l f5094Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final RendererCapabilities[] f5095L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public boolean f5096iILLL1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public TrackGroupArray f5097lIiI;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public i1I1I1l f5098lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final TrackSelector f5099il;

    public final void I1I(SampleStream[] sampleStreamArr) {
        int i = 0;
        while (true) {
            RendererCapabilities[] rendererCapabilitiesArr = this.f5095L11I;
            if (i >= rendererCapabilitiesArr.length) {
                return;
            }
            if (rendererCapabilitiesArr[i].getTrackType() == -2 && this.f5091ILl.isRendererEnabled(i)) {
                sampleStreamArr[i] = new EmptySampleStream();
            }
            i++;
        }
    }

    public long ILil(TrackSelectorResult trackSelectorResult, long j, boolean z, boolean[] zArr) {
        int i = 0;
        while (true) {
            boolean z2 = true;
            if (i >= trackSelectorResult.length) {
                break;
            }
            boolean[] zArr2 = this.f5093IiL;
            if (z || !trackSelectorResult.isEquivalent(this.f5091ILl, i)) {
                z2 = false;
            }
            zArr2[i] = z2;
            i++;
        }
        m4679iILLL1(this.f25359I1I);
        m4683lLi1LL();
        this.f5091ILl = trackSelectorResult;
        m4675IiL();
        long jSelectTracks = this.f25360IL1Iii.selectTracks(trackSelectorResult.selections, this.f5093IiL, this.f25359I1I, zArr, j);
        I1I(this.f25359I1I);
        this.f25363Ilil = false;
        int i2 = 0;
        while (true) {
            SampleStream[] sampleStreamArr = this.f25359I1I;
            if (i2 >= sampleStreamArr.length) {
                return jSelectTracks;
            }
            if (sampleStreamArr[i2] != null) {
                Assertions.checkState(trackSelectorResult.isRendererEnabled(i2));
                if (this.f5095L11I[i2].getTrackType() != -2) {
                    this.f25363Ilil = true;
                }
            } else {
                Assertions.checkState(trackSelectorResult.selections[i2] == null);
            }
            i2++;
        }
    }

    public void LlLI1(float f, Timeline timeline) throws ExoPlaybackException {
        this.f5092IL = true;
        this.f5097lIiI = this.f25360IL1Iii.getTrackGroups();
        TrackSelectorResult trackSelectorResultM4685lL = m4685lL(f, timeline);
        i1I1I1l i1i1i1l = this.f5098lLi1LL;
        long jMax = i1i1i1l.f25805ILil;
        long j = i1i1i1l.f25806Ilil;
        if (j != -9223372036854775807L && jMax >= j) {
            jMax = Math.max(0L, j - 1);
        }
        long jIL1Iii = IL1Iii(trackSelectorResultM4685lL, jMax, false);
        long j2 = this.f25364Lil;
        i1I1I1l i1i1i1l2 = this.f5098lLi1LL;
        this.f25364Lil = j2 + (i1i1i1l2.f25805ILil - jIL1Iii);
        this.f5098lLi1LL = i1i1i1l2.ILil(jIL1Iii);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m4679iILLL1(SampleStream[] sampleStreamArr) {
        int i = 0;
        while (true) {
            RendererCapabilities[] rendererCapabilitiesArr = this.f5095L11I;
            if (i >= rendererCapabilitiesArr.length) {
                return;
            }
            if (rendererCapabilitiesArr[i].getTrackType() == -2) {
                sampleStreamArr[i] = null;
            }
            i++;
        }
    }

    public static void I11li1(MediaSourceList mediaSourceList, MediaPeriod mediaPeriod) {
        try {
            if (mediaPeriod instanceof ClippingMediaPeriod) {
                mediaSourceList.m4702l(((ClippingMediaPeriod) mediaPeriod).mediaPeriod);
            } else {
                mediaSourceList.m4702l(mediaPeriod);
            }
        } catch (RuntimeException e) {
            Log.e("MediaPeriodHolder", "Period release failed.", e);
        }
    }

    public void I11L(Liil1L1l liil1L1l) {
        if (liil1L1l == this.f5094Ll1) {
            return;
        }
        m4683lLi1LL();
        this.f5094Ll1 = liil1L1l;
        m4675IiL();
    }

    public long IL1Iii(TrackSelectorResult trackSelectorResult, long j, boolean z) {
        return ILil(trackSelectorResult, j, z, new boolean[this.f5095L11I.length]);
    }

    public long ILL() {
        if (this.f5092IL) {
            return this.f25360IL1Iii.getNextLoadPositionUs();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public TrackGroupArray m4673ILl() {
        return this.f5097lIiI;
    }

    public TrackSelectorResult Lil() {
        return this.f5091ILl;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public long m4676Ll1() {
        return this.f25364Lil;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public long m4677L11I() {
        if (!this.f5092IL) {
            return this.f5098lLi1LL.f25805ILil;
        }
        long bufferedPositionUs = this.f25363Ilil ? this.f25360IL1Iii.getBufferedPositionUs() : Long.MIN_VALUE;
        return bufferedPositionUs == Long.MIN_VALUE ? this.f5098lLi1LL.f25806Ilil : bufferedPositionUs;
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public void m4678LlLLL() {
        MediaPeriod mediaPeriod = this.f25360IL1Iii;
        if (mediaPeriod instanceof ClippingMediaPeriod) {
            long j = this.f5098lLi1LL.f5415IL;
            if (j == -9223372036854775807L) {
                j = Long.MIN_VALUE;
            }
            ((ClippingMediaPeriod) mediaPeriod).updateClipping(0L, j);
        }
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public long m4680lIiI() {
        return this.f5098lLi1LL.f25805ILil + this.f25364Lil;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final boolean m4681lIlii() {
        return this.f5094Ll1 == null;
    }

    public void llliI(long j) {
        this.f25364Lil = j;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public boolean m4682llL1ii() {
        if (this.f5092IL) {
            return !this.f25363Ilil || this.f25360IL1Iii.getBufferedPositionUs() == Long.MIN_VALUE;
        }
        return false;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public Liil1L1l m4684il() {
        return this.f5094Ll1;
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public TrackSelectorResult m4685lL(float f, Timeline timeline) throws ExoPlaybackException {
        TrackSelectorResult trackSelectorResultSelectTracks = this.f5099il.selectTracks(this.f5095L11I, m4673ILl(), this.f5098lLi1LL.f25804IL1Iii, timeline);
        for (ExoTrackSelection exoTrackSelection : trackSelectorResultSelectTracks.selections) {
            if (exoTrackSelection != null) {
                exoTrackSelection.onPlaybackSpeed(f);
            }
        }
        return trackSelectorResultSelectTracks;
    }

    public Liil1L1l(RendererCapabilities[] rendererCapabilitiesArr, long j, TrackSelector trackSelector, Allocator allocator, MediaSourceList mediaSourceList, i1I1I1l i1i1i1l, TrackSelectorResult trackSelectorResult) {
        this.f5095L11I = rendererCapabilitiesArr;
        this.f25364Lil = j;
        this.f5099il = trackSelector;
        this.f25361ILL = mediaSourceList;
        MediaSource.MediaPeriodId mediaPeriodId = i1i1i1l.f25804IL1Iii;
        this.f25362ILil = mediaPeriodId.periodUid;
        this.f5098lLi1LL = i1i1i1l;
        this.f5097lIiI = TrackGroupArray.EMPTY;
        this.f5091ILl = trackSelectorResult;
        this.f25359I1I = new SampleStream[rendererCapabilitiesArr.length];
        this.f5093IiL = new boolean[rendererCapabilitiesArr.length];
        this.f25360IL1Iii = Ilil(mediaPeriodId, mediaSourceList, allocator, i1i1i1l.f25805ILil, i1i1i1l.f5415IL);
    }

    public static MediaPeriod Ilil(MediaSource.MediaPeriodId mediaPeriodId, MediaSourceList mediaSourceList, Allocator allocator, long j, long j2) {
        MediaPeriod mediaPeriodM4692IiL = mediaSourceList.m4692IiL(mediaPeriodId, allocator, j);
        if (j2 != -9223372036854775807L) {
            return new ClippingMediaPeriod(mediaPeriodM4692IiL, true, 0L, j2);
        }
        return mediaPeriodM4692IiL;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m4674IL(long j) {
        Assertions.checkState(m4681lIlii());
        this.f25360IL1Iii.continueLoading(m4686l(j));
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final void m4675IiL() {
        if (m4681lIlii()) {
            int i = 0;
            while (true) {
                TrackSelectorResult trackSelectorResult = this.f5091ILl;
                if (i < trackSelectorResult.length) {
                    boolean zIsRendererEnabled = trackSelectorResult.isRendererEnabled(i);
                    ExoTrackSelection exoTrackSelection = this.f5091ILl.selections[i];
                    if (zIsRendererEnabled && exoTrackSelection != null) {
                        exoTrackSelection.enable();
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public void iIi1(long j) {
        Assertions.checkState(m4681lIlii());
        if (this.f5092IL) {
            this.f25360IL1Iii.reevaluateBuffer(m4686l(j));
        }
    }

    public void iIlLiL() {
        m4683lLi1LL();
        I11li1(this.f25361ILL, this.f25360IL1Iii);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m4683lLi1LL() {
        if (m4681lIlii()) {
            int i = 0;
            while (true) {
                TrackSelectorResult trackSelectorResult = this.f5091ILl;
                if (i < trackSelectorResult.length) {
                    boolean zIsRendererEnabled = trackSelectorResult.isRendererEnabled(i);
                    ExoTrackSelection exoTrackSelection = this.f5091ILl.selections[i];
                    if (zIsRendererEnabled && exoTrackSelection != null) {
                        exoTrackSelection.disable();
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public long m4686l(long j) {
        return j - m4676Ll1();
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public long m46871(long j) {
        return j + m4676Ll1();
    }
}
