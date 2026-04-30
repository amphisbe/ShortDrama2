package com.google.android.exoplayer2;

import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.TrackSelectorResult;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class LII {

    /* JADX INFO: renamed from: iIlLiL, reason: collision with root package name */
    public static final MediaSource.MediaPeriodId f25344iIlLiL = new MediaSource.MediaPeriodId(new Object());

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final long f25345I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Timeline f25346IL1Iii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public final MediaSource.MediaPeriodId f25347ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final MediaSource.MediaPeriodId f25348ILil;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final PlaybackParameters f5078ILl;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final int f25349Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final long f5079IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final TrackGroupArray f5080IiL;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public final boolean f25350Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public final boolean f25351LlLI1;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final boolean f5081Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final TrackSelectorResult f5082L11I;

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public volatile long f25352iIi1;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final boolean f5083iILLL1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final int f5084lIiI;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public volatile long f5085lIlii;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public volatile long f5086llL1ii;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final ExoPlaybackException f5087lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final List f5088il;

    public static LII ILL(TrackSelectorResult trackSelectorResult) {
        Timeline timeline = Timeline.EMPTY;
        MediaSource.MediaPeriodId mediaPeriodId = f25344iIlLiL;
        return new LII(timeline, mediaPeriodId, -9223372036854775807L, 0L, 1, null, false, TrackGroupArray.EMPTY, trackSelectorResult, ImmutableList.of(), mediaPeriodId, false, 0, PlaybackParameters.DEFAULT, 0L, 0L, 0L, false, false);
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static MediaSource.MediaPeriodId m4666Ll1() {
        return f25344iIlLiL;
    }

    public LII I1I(MediaSource.MediaPeriodId mediaPeriodId, long j, long j2, long j3, long j4, TrackGroupArray trackGroupArray, TrackSelectorResult trackSelectorResult, List list) {
        return new LII(this.f25346IL1Iii, mediaPeriodId, j2, j3, this.f25349Ilil, this.f5087lLi1LL, this.f5083iILLL1, trackGroupArray, trackSelectorResult, list, this.f25347ILL, this.f5081Ll1, this.f5084lIiI, this.f5078ILl, this.f5086llL1ii, j4, j, this.f25350Lil, this.f25351LlLI1);
    }

    public LII IL1Iii(boolean z) {
        return new LII(this.f25346IL1Iii, this.f25348ILil, this.f25345I1I, this.f5079IL, this.f25349Ilil, this.f5087lLi1LL, z, this.f5080IiL, this.f5082L11I, this.f5088il, this.f25347ILL, this.f5081Ll1, this.f5084lIiI, this.f5078ILl, this.f5086llL1ii, this.f5085lIlii, this.f25352iIi1, this.f25350Lil, this.f25351LlLI1);
    }

    public LII ILil(MediaSource.MediaPeriodId mediaPeriodId) {
        return new LII(this.f25346IL1Iii, this.f25348ILil, this.f25345I1I, this.f5079IL, this.f25349Ilil, this.f5087lLi1LL, this.f5083iILLL1, this.f5080IiL, this.f5082L11I, this.f5088il, mediaPeriodId, this.f5081Ll1, this.f5084lIiI, this.f5078ILl, this.f5086llL1ii, this.f5085lIlii, this.f25352iIi1, this.f25350Lil, this.f25351LlLI1);
    }

    public LII Ilil(boolean z, int i) {
        return new LII(this.f25346IL1Iii, this.f25348ILil, this.f25345I1I, this.f5079IL, this.f25349Ilil, this.f5087lLi1LL, this.f5083iILLL1, this.f5080IiL, this.f5082L11I, this.f5088il, this.f25347ILL, z, i, this.f5078ILl, this.f5086llL1ii, this.f5085lIlii, this.f25352iIi1, this.f25350Lil, this.f25351LlLI1);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public LII m4667IL(boolean z) {
        return new LII(this.f25346IL1Iii, this.f25348ILil, this.f25345I1I, this.f5079IL, this.f25349Ilil, this.f5087lLi1LL, this.f5083iILLL1, this.f5080IiL, this.f5082L11I, this.f5088il, this.f25347ILL, this.f5081Ll1, this.f5084lIiI, this.f5078ILl, this.f5086llL1ii, this.f5085lIlii, this.f25352iIi1, z, this.f25351LlLI1);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public LII m4668IiL(int i) {
        return new LII(this.f25346IL1Iii, this.f25348ILil, this.f25345I1I, this.f5079IL, i, this.f5087lLi1LL, this.f5083iILLL1, this.f5080IiL, this.f5082L11I, this.f5088il, this.f25347ILL, this.f5081Ll1, this.f5084lIiI, this.f5078ILl, this.f5086llL1ii, this.f5085lIlii, this.f25352iIi1, this.f25350Lil, this.f25351LlLI1);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public LII m4669L11I(boolean z) {
        return new LII(this.f25346IL1Iii, this.f25348ILil, this.f25345I1I, this.f5079IL, this.f25349Ilil, this.f5087lLi1LL, this.f5083iILLL1, this.f5080IiL, this.f5082L11I, this.f5088il, this.f25347ILL, this.f5081Ll1, this.f5084lIiI, this.f5078ILl, this.f5086llL1ii, this.f5085lIlii, this.f25352iIi1, this.f25350Lil, z);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public LII m4670iILLL1(PlaybackParameters playbackParameters) {
        return new LII(this.f25346IL1Iii, this.f25348ILil, this.f25345I1I, this.f5079IL, this.f25349Ilil, this.f5087lLi1LL, this.f5083iILLL1, this.f5080IiL, this.f5082L11I, this.f5088il, this.f25347ILL, this.f5081Ll1, this.f5084lIiI, playbackParameters, this.f5086llL1ii, this.f5085lIlii, this.f25352iIi1, this.f25350Lil, this.f25351LlLI1);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public LII m4671lLi1LL(ExoPlaybackException exoPlaybackException) {
        return new LII(this.f25346IL1Iii, this.f25348ILil, this.f25345I1I, this.f5079IL, this.f25349Ilil, exoPlaybackException, this.f5083iILLL1, this.f5080IiL, this.f5082L11I, this.f5088il, this.f25347ILL, this.f5081Ll1, this.f5084lIiI, this.f5078ILl, this.f5086llL1ii, this.f5085lIlii, this.f25352iIi1, this.f25350Lil, this.f25351LlLI1);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public LII m4672il(Timeline timeline) {
        return new LII(timeline, this.f25348ILil, this.f25345I1I, this.f5079IL, this.f25349Ilil, this.f5087lLi1LL, this.f5083iILLL1, this.f5080IiL, this.f5082L11I, this.f5088il, this.f25347ILL, this.f5081Ll1, this.f5084lIiI, this.f5078ILl, this.f5086llL1ii, this.f5085lIlii, this.f25352iIi1, this.f25350Lil, this.f25351LlLI1);
    }

    public LII(Timeline timeline, MediaSource.MediaPeriodId mediaPeriodId, long j, long j2, int i, ExoPlaybackException exoPlaybackException, boolean z, TrackGroupArray trackGroupArray, TrackSelectorResult trackSelectorResult, List list, MediaSource.MediaPeriodId mediaPeriodId2, boolean z2, int i2, PlaybackParameters playbackParameters, long j3, long j4, long j5, boolean z3, boolean z4) {
        this.f25346IL1Iii = timeline;
        this.f25348ILil = mediaPeriodId;
        this.f25345I1I = j;
        this.f5079IL = j2;
        this.f25349Ilil = i;
        this.f5087lLi1LL = exoPlaybackException;
        this.f5083iILLL1 = z;
        this.f5080IiL = trackGroupArray;
        this.f5082L11I = trackSelectorResult;
        this.f5088il = list;
        this.f25347ILL = mediaPeriodId2;
        this.f5081Ll1 = z2;
        this.f5084lIiI = i2;
        this.f5078ILl = playbackParameters;
        this.f5086llL1ii = j3;
        this.f5085lIlii = j4;
        this.f25352iIi1 = j5;
        this.f25350Lil = z3;
        this.f25351LlLI1 = z4;
    }
}
