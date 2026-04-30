package com.google.android.exoplayer2;

import android.os.Handler;
import android.util.Pair;
import androidx.media3.exoplayer.MediaPeriodQueue;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.analytics.AnalyticsCollector;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.trackselection.TrackSelector;
import com.google.android.exoplayer2.trackselection.TrackSelectorResult;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.util.Assertions;
import com.google.common.collect.ImmutableList;

/* JADX INFO: renamed from: com.google.android.exoplayer2.丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class C1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final AnalyticsCollector f26354I1I;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public int f26356ILL;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public long f26358Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final Handler f6277IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public Liil1L1l f6278IiL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public Object f6279Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public Liil1L1l f6280L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public boolean f6281iILLL1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public long f6282lIiI;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public int f6283lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public Liil1L1l f6284il;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Timeline.Period f26355IL1Iii = new Timeline.Period();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Timeline.Window f26357ILil = new Timeline.Window();

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final boolean m5485IL(long j, long j2) {
        return j == -9223372036854775807L || j == j2;
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public boolean m5498l(Liil1L1l liil1L1l) {
        boolean z = false;
        Assertions.checkState(liil1L1l != null);
        if (liil1L1l.equals(this.f6284il)) {
            return false;
        }
        this.f6284il = liil1L1l;
        while (liil1L1l.m4684il() != null) {
            liil1L1l = liil1L1l.m4684il();
            if (liil1L1l == this.f6280L11I) {
                this.f6280L11I = this.f6278IiL;
                z = true;
            }
            liil1L1l.iIlLiL();
            this.f26356ILL--;
        }
        this.f6284il.I11L(null);
        I11L();
        return z;
    }

    public final void I11L() {
        if (this.f26354I1I != null) {
            final ImmutableList.IL1Iii iL1IiiBuilder = ImmutableList.builder();
            for (Liil1L1l liil1L1lM4684il = this.f6278IiL; liil1L1lM4684il != null; liil1L1lM4684il = liil1L1lM4684il.m4684il()) {
                iL1IiiBuilder.IL1Iii(liil1L1lM4684il.f5098lLi1LL.f25804IL1Iii);
            }
            Liil1L1l liil1L1l = this.f6280L11I;
            final MediaSource.MediaPeriodId mediaPeriodId = liil1L1l == null ? null : liil1L1l.f5098lLi1LL.f25804IL1Iii;
            this.f6277IL.post(new Runnable() { // from class: com.google.android.exoplayer2.iI丨1LI
                @Override // java.lang.Runnable
                public final void run() {
                    this.f5413ill.f26354I1I.updateMediaPeriodQueueInfo(iL1IiiBuilder.Ilil(), mediaPeriodId);
                }
            });
        }
    }

    public Liil1L1l I1I() {
        Liil1L1l liil1L1l = this.f6280L11I;
        Assertions.checkState((liil1L1l == null || liil1L1l.m4684il() == null) ? false : true);
        this.f6280L11I = this.f6280L11I.m4684il();
        I11L();
        return this.f6280L11I;
    }

    public final i1I1I1l ILL(Timeline timeline, MediaSource.MediaPeriodId mediaPeriodId, long j, long j2) {
        timeline.getPeriodByUid(mediaPeriodId.periodUid, this.f26355IL1Iii);
        return mediaPeriodId.isAd() ? m5488Ll1(timeline, mediaPeriodId.periodUid, mediaPeriodId.adGroupIndex, mediaPeriodId.adIndexInAdGroup, j, mediaPeriodId.windowSequenceNumber) : m5491lIiI(timeline, mediaPeriodId.periodUid, j2, j, mediaPeriodId.windowSequenceNumber);
    }

    public Liil1L1l ILil() {
        Liil1L1l liil1L1l = this.f6278IiL;
        if (liil1L1l == null) {
            return null;
        }
        if (liil1L1l == this.f6280L11I) {
            this.f6280L11I = liil1L1l.m4684il();
        }
        this.f6278IiL.iIlLiL();
        int i = this.f26356ILL - 1;
        this.f26356ILL = i;
        if (i == 0) {
            this.f6284il = null;
            Liil1L1l liil1L1l2 = this.f6278IiL;
            this.f6279Ll1 = liil1L1l2.f25362ILil;
            this.f6282lIiI = liil1L1l2.f5098lLi1LL.f25804IL1Iii.windowSequenceNumber;
        }
        this.f6278IiL = this.f6278IiL.m4684il();
        I11L();
        return this.f6278IiL;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final long m5484ILl(Timeline timeline, Object obj, int i) {
        timeline.getPeriodByUid(obj, this.f26355IL1Iii);
        long adGroupTimeUs = this.f26355IL1Iii.getAdGroupTimeUs(i);
        return adGroupTimeUs == Long.MIN_VALUE ? this.f26355IL1Iii.durationUs : adGroupTimeUs + this.f26355IL1Iii.getContentResumeOffsetUs(i);
    }

    public final boolean Ilil(i1I1I1l i1i1i1l, i1I1I1l i1i1i1l2) {
        return i1i1i1l.f25805ILil == i1i1i1l2.f25805ILil && i1i1i1l.f25804IL1Iii.equals(i1i1i1l2.f25804IL1Iii);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final i1I1I1l m5486IiL(LII lii) {
        return ILL(lii.f25346IL1Iii, lii.f25348ILil, lii.f25345I1I, lii.f25352iIi1);
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final boolean m5487L111(Timeline timeline) {
        Timeline timeline2;
        Liil1L1l liil1L1lM4684il = this.f6278IiL;
        if (liil1L1lM4684il == null) {
            return true;
        }
        int indexOfPeriod = timeline.getIndexOfPeriod(liil1L1lM4684il.f25362ILil);
        while (true) {
            timeline2 = timeline;
            indexOfPeriod = timeline2.getNextPeriodIndex(indexOfPeriod, this.f26355IL1Iii, this.f26357ILil, this.f6283lLi1LL, this.f6281iILLL1);
            while (liil1L1lM4684il.m4684il() != null && !liil1L1lM4684il.f5098lLi1LL.f5418iILLL1) {
                liil1L1lM4684il = liil1L1lM4684il.m4684il();
            }
            Liil1L1l liil1L1lM4684il2 = liil1L1lM4684il.m4684il();
            if (indexOfPeriod == -1 || liil1L1lM4684il2 == null || timeline2.getIndexOfPeriod(liil1L1lM4684il2.f25362ILil) != indexOfPeriod) {
                break;
            }
            liil1L1lM4684il = liil1L1lM4684il2;
            timeline = timeline2;
        }
        boolean zM5498l = m5498l(liil1L1lM4684il);
        liil1L1lM4684il.f5098lLi1LL = m5493lIlii(timeline2, liil1L1lM4684il.f5098lLi1LL);
        return !zM5498l;
    }

    public boolean LL1IL() {
        Liil1L1l liil1L1l = this.f6284il;
        if (liil1L1l != null) {
            return !liil1L1l.f5098lLi1LL.f5417L11I && liil1L1l.m4682llL1ii() && this.f6284il.f5098lLi1LL.f25806Ilil != -9223372036854775807L && this.f26356ILL < 100;
        }
        return true;
    }

    public i1I1I1l Lil(long j, LII lii) {
        Liil1L1l liil1L1l = this.f6284il;
        return liil1L1l == null ? m5486IiL(lii) : m5489L11I(lii.f25346IL1Iii, liil1L1l, j);
    }

    public Liil1L1l LlLI1() {
        return this.f6278IiL;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final i1I1I1l m5488Ll1(Timeline timeline, Object obj, int i, int i2, long j, long j2) {
        MediaSource.MediaPeriodId mediaPeriodId = new MediaSource.MediaPeriodId(obj, i, i2, j2);
        long adDurationUs = timeline.getPeriodByUid(mediaPeriodId.periodUid, this.f26355IL1Iii).getAdDurationUs(mediaPeriodId.adGroupIndex, mediaPeriodId.adIndexInAdGroup);
        long adResumePositionUs = i2 == this.f26355IL1Iii.getFirstAdIndexToPlay(i) ? this.f26355IL1Iii.getAdResumePositionUs() : 0L;
        boolean zIsServerSideInsertedAdGroup = this.f26355IL1Iii.isServerSideInsertedAdGroup(mediaPeriodId.adGroupIndex);
        if (adDurationUs != -9223372036854775807L && adResumePositionUs >= adDurationUs) {
            adResumePositionUs = Math.max(0L, adDurationUs - 1);
        }
        return new i1I1I1l(mediaPeriodId, adResumePositionUs, j, -9223372036854775807L, adDurationUs, zIsServerSideInsertedAdGroup, false, false, false);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final i1I1I1l m5489L11I(Timeline timeline, Liil1L1l liil1L1l, long j) {
        C1 c1;
        Timeline timeline2;
        Object obj;
        long j2;
        long j3;
        i1I1I1l i1i1i1l = liil1L1l.f5098lLi1LL;
        long jM4676Ll1 = (liil1L1l.m4676Ll1() + i1i1i1l.f25806Ilil) - j;
        long j4 = -9223372036854775807L;
        if (i1i1i1l.f5418iILLL1) {
            int nextPeriodIndex = timeline.getNextPeriodIndex(timeline.getIndexOfPeriod(i1i1i1l.f25804IL1Iii.periodUid), this.f26355IL1Iii, this.f26357ILil, this.f6283lLi1LL, this.f6281iILLL1);
            if (nextPeriodIndex == -1) {
                return null;
            }
            int i = timeline.getPeriod(nextPeriodIndex, this.f26355IL1Iii, true).windowIndex;
            Object obj2 = this.f26355IL1Iii.uid;
            long j5 = i1i1i1l.f25804IL1Iii.windowSequenceNumber;
            if (timeline.getWindow(i, this.f26357ILil).firstPeriodIndex == nextPeriodIndex) {
                Pair<Object, Long> periodPosition = timeline.getPeriodPosition(this.f26357ILil, this.f26355IL1Iii, i, -9223372036854775807L, Math.max(0L, jM4676Ll1));
                if (periodPosition == null) {
                    return null;
                }
                Object obj3 = periodPosition.first;
                long jLongValue = ((Long) periodPosition.second).longValue();
                Liil1L1l liil1L1lM4684il = liil1L1l.m4684il();
                if (liil1L1lM4684il == null || !liil1L1lM4684il.f25362ILil.equals(obj3)) {
                    j3 = this.f26358Ilil;
                    this.f26358Ilil = 1 + j3;
                } else {
                    j3 = liil1L1lM4684il.f5098lLi1LL.f25804IL1Iii.windowSequenceNumber;
                }
                j5 = j3;
                obj = obj3;
                j2 = jLongValue;
            } else {
                obj = obj2;
                j2 = 0;
                j4 = 0;
            }
            return ILL(timeline, m5483LlLLL(timeline, obj, j2, j5, this.f26355IL1Iii), j4, j2);
        }
        MediaSource.MediaPeriodId mediaPeriodId = i1i1i1l.f25804IL1Iii;
        timeline.getPeriodByUid(mediaPeriodId.periodUid, this.f26355IL1Iii);
        if (!mediaPeriodId.isAd()) {
            int firstAdIndexToPlay = this.f26355IL1Iii.getFirstAdIndexToPlay(mediaPeriodId.nextAdGroupIndex);
            if (firstAdIndexToPlay != this.f26355IL1Iii.getAdCountInAdGroup(mediaPeriodId.nextAdGroupIndex)) {
                return m5488Ll1(timeline, mediaPeriodId.periodUid, mediaPeriodId.nextAdGroupIndex, firstAdIndexToPlay, i1i1i1l.f25806Ilil, mediaPeriodId.windowSequenceNumber);
            }
            return m5491lIiI(timeline, mediaPeriodId.periodUid, m5484ILl(timeline, mediaPeriodId.periodUid, mediaPeriodId.nextAdGroupIndex), i1i1i1l.f25806Ilil, mediaPeriodId.windowSequenceNumber);
        }
        int i2 = mediaPeriodId.adGroupIndex;
        int adCountInAdGroup = this.f26355IL1Iii.getAdCountInAdGroup(i2);
        if (adCountInAdGroup == -1) {
            return null;
        }
        int nextAdIndexToPlay = this.f26355IL1Iii.getNextAdIndexToPlay(i2, mediaPeriodId.adIndexInAdGroup);
        if (nextAdIndexToPlay < adCountInAdGroup) {
            return m5488Ll1(timeline, mediaPeriodId.periodUid, i2, nextAdIndexToPlay, i1i1i1l.f25803I1I, mediaPeriodId.windowSequenceNumber);
        }
        long jLongValue2 = i1i1i1l.f25803I1I;
        if (jLongValue2 == -9223372036854775807L) {
            Timeline.Window window = this.f26357ILil;
            Timeline.Period period = this.f26355IL1Iii;
            int i3 = period.windowIndex;
            long jMax = Math.max(0L, jM4676Ll1);
            c1 = this;
            timeline2 = timeline;
            Pair<Object, Long> periodPosition2 = timeline2.getPeriodPosition(window, period, i3, -9223372036854775807L, jMax);
            if (periodPosition2 == null) {
                return null;
            }
            jLongValue2 = ((Long) periodPosition2.second).longValue();
        } else {
            c1 = this;
            timeline2 = timeline;
        }
        return c1.m5491lIiI(timeline2, mediaPeriodId.periodUid, Math.max(c1.m5484ILl(timeline2, mediaPeriodId.periodUid, mediaPeriodId.adGroupIndex), jLongValue2), i1i1i1l.f25803I1I, mediaPeriodId.windowSequenceNumber);
    }

    public final boolean iIlLiL(Timeline timeline, MediaSource.MediaPeriodId mediaPeriodId, boolean z) {
        int indexOfPeriod = timeline.getIndexOfPeriod(mediaPeriodId.periodUid);
        return !timeline.getWindow(timeline.getPeriod(indexOfPeriod, this.f26355IL1Iii).windowIndex, this.f26357ILil).isDynamic && timeline.isLastPeriod(indexOfPeriod, this.f26355IL1Iii, this.f26357ILil, this.f6283lLi1LL, this.f6281iILLL1) && z;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public Liil1L1l m5490iILLL1(RendererCapabilities[] rendererCapabilitiesArr, TrackSelector trackSelector, Allocator allocator, MediaSourceList mediaSourceList, i1I1I1l i1i1i1l, TrackSelectorResult trackSelectorResult) {
        i1I1I1l i1i1i1l2;
        long jM4676Ll1;
        Liil1L1l liil1L1l = this.f6284il;
        if (liil1L1l == null) {
            jM4676Ll1 = MediaPeriodQueue.INITIAL_RENDERER_POSITION_OFFSET_US;
            i1i1i1l2 = i1i1i1l;
        } else {
            i1i1i1l2 = i1i1i1l;
            jM4676Ll1 = (liil1L1l.m4676Ll1() + this.f6284il.f5098lLi1LL.f25806Ilil) - i1i1i1l2.f25805ILil;
        }
        Liil1L1l liil1L1l2 = new Liil1L1l(rendererCapabilitiesArr, jM4676Ll1, trackSelector, allocator, mediaSourceList, i1i1i1l2, trackSelectorResult);
        Liil1L1l liil1L1l3 = this.f6284il;
        if (liil1L1l3 != null) {
            liil1L1l3.I11L(liil1L1l2);
        } else {
            this.f6278IiL = liil1L1l2;
            this.f6280L11I = liil1L1l2;
        }
        this.f6279Ll1 = null;
        this.f6284il = liil1L1l2;
        this.f26356ILL++;
        I11L();
        return liil1L1l2;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final i1I1I1l m5491lIiI(Timeline timeline, Object obj, long j, long j2, long j3) {
        long jMax = j;
        timeline.getPeriodByUid(obj, this.f26355IL1Iii);
        int adGroupIndexAfterPositionUs = this.f26355IL1Iii.getAdGroupIndexAfterPositionUs(jMax);
        MediaSource.MediaPeriodId mediaPeriodId = new MediaSource.MediaPeriodId(obj, j3, adGroupIndexAfterPositionUs);
        boolean zIIi1 = iIi1(mediaPeriodId);
        boolean zI11li1 = I11li1(timeline, mediaPeriodId);
        boolean zIIlLiL = iIlLiL(timeline, mediaPeriodId, zIIi1);
        boolean z = adGroupIndexAfterPositionUs != -1 && this.f26355IL1Iii.isServerSideInsertedAdGroup(adGroupIndexAfterPositionUs);
        long adGroupTimeUs = adGroupIndexAfterPositionUs != -1 ? this.f26355IL1Iii.getAdGroupTimeUs(adGroupIndexAfterPositionUs) : -9223372036854775807L;
        long j4 = (adGroupTimeUs == -9223372036854775807L || adGroupTimeUs == Long.MIN_VALUE) ? this.f26355IL1Iii.durationUs : adGroupTimeUs;
        if (j4 != -9223372036854775807L && jMax >= j4) {
            jMax = Math.max(0L, j4 - 1);
        }
        return new i1I1I1l(mediaPeriodId, jMax, j2, adGroupTimeUs, j4, z, zIIi1, zI11li1, zIIlLiL);
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public final long m5492lIII(Timeline timeline, Object obj) {
        int indexOfPeriod;
        int i = timeline.getPeriodByUid(obj, this.f26355IL1Iii).windowIndex;
        Object obj2 = this.f6279Ll1;
        if (obj2 != null && (indexOfPeriod = timeline.getIndexOfPeriod(obj2)) != -1 && timeline.getPeriod(indexOfPeriod, this.f26355IL1Iii).windowIndex == i) {
            return this.f6282lIiI;
        }
        for (Liil1L1l liil1L1lM4684il = this.f6278IiL; liil1L1lM4684il != null; liil1L1lM4684il = liil1L1lM4684il.m4684il()) {
            if (liil1L1lM4684il.f25362ILil.equals(obj)) {
                return liil1L1lM4684il.f5098lLi1LL.f25804IL1Iii.windowSequenceNumber;
            }
        }
        for (Liil1L1l liil1L1lM4684il2 = this.f6278IiL; liil1L1lM4684il2 != null; liil1L1lM4684il2 = liil1L1lM4684il2.m4684il()) {
            int indexOfPeriod2 = timeline.getIndexOfPeriod(liil1L1lM4684il2.f25362ILil);
            if (indexOfPeriod2 != -1 && timeline.getPeriod(indexOfPeriod2, this.f26355IL1Iii).windowIndex == i) {
                return liil1L1lM4684il2.f5098lLi1LL.f25804IL1Iii.windowSequenceNumber;
            }
        }
        long j = this.f26358Ilil;
        this.f26358Ilil = 1 + j;
        if (this.f6278IiL == null) {
            this.f6279Ll1 = obj;
            this.f6282lIiI = j;
        }
        return j;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006a  */
    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.google.android.exoplayer2.i1I1I1l m5493lIlii(com.google.android.exoplayer2.Timeline r16, com.google.android.exoplayer2.i1I1I1l r17) {
        /*
            r15 = this;
            r1 = r16
            r2 = r17
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r3 = r2.f25804IL1Iii
            boolean r12 = r15.iIi1(r3)
            boolean r13 = r15.I11li1(r1, r3)
            boolean r14 = r15.iIlLiL(r1, r3, r12)
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r4 = r2.f25804IL1Iii
            java.lang.Object r4 = r4.periodUid
            com.google.android.exoplayer2.Timeline$Period r5 = r15.f26355IL1Iii
            r1.getPeriodByUid(r4, r5)
            boolean r1 = r3.isAd()
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r6 = -1
            if (r1 != 0) goto L33
            int r1 = r3.nextAdGroupIndex
            if (r1 != r6) goto L2c
            goto L33
        L2c:
            com.google.android.exoplayer2.Timeline$Period r7 = r15.f26355IL1Iii
            long r7 = r7.getAdGroupTimeUs(r1)
            goto L34
        L33:
            r7 = r4
        L34:
            boolean r1 = r3.isAd()
            if (r1 == 0) goto L46
            com.google.android.exoplayer2.Timeline$Period r1 = r15.f26355IL1Iii
            int r4 = r3.adGroupIndex
            int r5 = r3.adIndexInAdGroup
            long r4 = r1.getAdDurationUs(r4, r5)
        L44:
            r9 = r4
            goto L5a
        L46:
            int r1 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r1 == 0) goto L53
            r4 = -9223372036854775808
            int r1 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r1 != 0) goto L51
            goto L53
        L51:
            r9 = r7
            goto L5a
        L53:
            com.google.android.exoplayer2.Timeline$Period r1 = r15.f26355IL1Iii
            long r4 = r1.getDurationUs()
            goto L44
        L5a:
            boolean r1 = r3.isAd()
            if (r1 == 0) goto L6a
            com.google.android.exoplayer2.Timeline$Period r1 = r15.f26355IL1Iii
            int r4 = r3.adGroupIndex
            boolean r1 = r1.isServerSideInsertedAdGroup(r4)
        L68:
            r11 = r1
            goto L7a
        L6a:
            int r1 = r3.nextAdGroupIndex
            if (r1 == r6) goto L78
            com.google.android.exoplayer2.Timeline$Period r4 = r15.f26355IL1Iii
            boolean r1 = r4.isServerSideInsertedAdGroup(r1)
            if (r1 == 0) goto L78
            r1 = 1
            goto L68
        L78:
            r1 = 0
            goto L68
        L7a:
            com.google.android.exoplayer2.i丨1I1I1l r1 = new com.google.android.exoplayer2.i丨1I1I1l
            r5 = r3
            long r3 = r2.f25805ILil
            r16 = r1
            long r0 = r2.f25803I1I
            r2 = r5
            r5 = r0
            r1 = r16
            r1.<init>(r2, r3, r5, r7, r9, r11, r12, r13, r14)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.C1.m5493lIlii(com.google.android.exoplayer2.Timeline, com.google.android.exoplayer2.i丨1I1I1l):com.google.android.exoplayer2.i丨1I1I1l");
    }

    public boolean llI(Timeline timeline, boolean z) {
        this.f6281iILLL1 = z;
        return m5487L111(timeline);
    }

    public void llliI(long j) {
        Liil1L1l liil1L1l = this.f6284il;
        if (liil1L1l != null) {
            liil1L1l.iIi1(j);
        }
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public Liil1L1l m5494llL1ii() {
        return this.f6280L11I;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m5495lLi1LL() {
        if (this.f26356ILL == 0) {
            return;
        }
        Liil1L1l liil1L1lM4684il = (Liil1L1l) Assertions.checkStateNotNull(this.f6278IiL);
        this.f6279Ll1 = liil1L1lM4684il.f25362ILil;
        this.f6282lIiI = liil1L1lM4684il.f5098lLi1LL.f25804IL1Iii.windowSequenceNumber;
        while (liil1L1lM4684il != null) {
            liil1L1lM4684il.iIlLiL();
            liil1L1lM4684il = liil1L1lM4684il.m4684il();
        }
        this.f6278IiL = null;
        this.f6284il = null;
        this.f6280L11I = null;
        this.f26356ILL = 0;
        I11L();
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public Liil1L1l m5496il() {
        return this.f6284il;
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public boolean m5497lL(MediaPeriod mediaPeriod) {
        Liil1L1l liil1L1l = this.f6284il;
        return liil1L1l != null && liil1L1l.f25360IL1Iii == mediaPeriod;
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public boolean m5499(Timeline timeline, int i) {
        this.f6283lLi1LL = i;
        return m5487L111(timeline);
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public boolean m5500LLlI1(Timeline timeline, long j, long j2) {
        i1I1I1l i1i1i1lM5493lIlii;
        Liil1L1l liil1L1lM4684il = this.f6278IiL;
        Liil1L1l liil1L1l = null;
        while (liil1L1lM4684il != null) {
            i1I1I1l i1i1i1l = liil1L1lM4684il.f5098lLi1LL;
            if (liil1L1l == null) {
                i1i1i1lM5493lIlii = m5493lIlii(timeline, i1i1i1l);
            } else {
                i1I1I1l i1i1i1lM5489L11I = m5489L11I(timeline, liil1L1l, j);
                if (i1i1i1lM5489L11I == null) {
                    return !m5498l(liil1L1l);
                }
                if (!Ilil(i1i1i1l, i1i1i1lM5489L11I)) {
                    return !m5498l(liil1L1l);
                }
                i1i1i1lM5493lIlii = i1i1i1lM5489L11I;
            }
            liil1L1lM4684il.f5098lLi1LL = i1i1i1lM5493lIlii.IL1Iii(i1i1i1l.f25803I1I);
            if (!m5485IL(i1i1i1l.f25806Ilil, i1i1i1lM5493lIlii.f25806Ilil)) {
                liil1L1lM4684il.m4678LlLLL();
                long j3 = i1i1i1lM5493lIlii.f25806Ilil;
                return (m5498l(liil1L1lM4684il) || (liil1L1lM4684il == this.f6280L11I && !liil1L1lM4684il.f5098lLi1LL.f5419lLi1LL && ((j2 > Long.MIN_VALUE ? 1 : (j2 == Long.MIN_VALUE ? 0 : -1)) == 0 || (j2 > ((j3 > (-9223372036854775807L) ? 1 : (j3 == (-9223372036854775807L) ? 0 : -1)) == 0 ? Long.MAX_VALUE : liil1L1lM4684il.m46871(j3)) ? 1 : (j2 == ((j3 > (-9223372036854775807L) ? 1 : (j3 == (-9223372036854775807L) ? 0 : -1)) == 0 ? Long.MAX_VALUE : liil1L1lM4684il.m46871(j3)) ? 0 : -1)) >= 0))) ? false : true;
            }
            liil1L1l = liil1L1lM4684il;
            liil1L1lM4684il = liil1L1lM4684il.m4684il();
        }
        return true;
    }

    public C1(AnalyticsCollector analyticsCollector, Handler handler) {
        this.f26354I1I = analyticsCollector;
        this.f6277IL = handler;
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public static MediaSource.MediaPeriodId m5483LlLLL(Timeline timeline, Object obj, long j, long j2, Timeline.Period period) {
        timeline.getPeriodByUid(obj, period);
        int adGroupIndexForPositionUs = period.getAdGroupIndexForPositionUs(j);
        if (adGroupIndexForPositionUs == -1) {
            return new MediaSource.MediaPeriodId(obj, j2, period.getAdGroupIndexAfterPositionUs(j));
        }
        return new MediaSource.MediaPeriodId(obj, adGroupIndexForPositionUs, period.getFirstAdIndexToPlay(adGroupIndexForPositionUs), j2);
    }

    public final boolean I11li1(Timeline timeline, MediaSource.MediaPeriodId mediaPeriodId) {
        if (!iIi1(mediaPeriodId)) {
            return false;
        }
        int i = timeline.getPeriodByUid(mediaPeriodId.periodUid, this.f26355IL1Iii).windowIndex;
        if (timeline.getWindow(i, this.f26357ILil).lastPeriodIndex != timeline.getIndexOfPeriod(mediaPeriodId.periodUid)) {
            return false;
        }
        return true;
    }

    public final boolean iIi1(MediaSource.MediaPeriodId mediaPeriodId) {
        if (!mediaPeriodId.isAd() && mediaPeriodId.nextAdGroupIndex == -1) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public MediaSource.MediaPeriodId m55011(Timeline timeline, Object obj, long j) {
        return m5483LlLLL(timeline, obj, j, m5492lIII(timeline, obj), this.f26355IL1Iii);
    }
}
