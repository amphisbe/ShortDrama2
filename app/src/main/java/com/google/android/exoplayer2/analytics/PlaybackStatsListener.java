package com.google.android.exoplayer2.analytics;

import android.os.SystemClock;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.TracksInfo;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.analytics.PlaybackSessionManager;
import com.google.android.exoplayer2.analytics.PlaybackStats;
import com.google.android.exoplayer2.audio.AudioAttributes;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.decoder.DecoderReuseEvaluation;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.MediaLoadData;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.TrackSelectionArray;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.video.VideoSize;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class PlaybackStatsListener implements AnalyticsListener, PlaybackSessionManager.Listener {

    @Nullable
    private Format audioFormat;
    private long bandwidthBytes;
    private long bandwidthTimeMs;

    @Nullable
    private final Callback callback;
    private long discontinuityFromPositionMs;

    @Nullable
    private String discontinuityFromSession;
    private int discontinuityReason;
    private int droppedFrames;
    private PlaybackStats finishedPlaybackStats;
    private final boolean keepHistory;

    @Nullable
    private Exception nonFatalException;
    private final Timeline.Period period;
    private final Map<String, IL1Iii> playbackStatsTrackers;
    private final PlaybackSessionManager sessionManager;
    private final Map<String, AnalyticsListener.EventTime> sessionStartEventTimes;

    @Nullable
    private Format videoFormat;
    private VideoSize videoSize;

    public interface Callback {
        void onPlaybackStatsReady(AnalyticsListener.EventTime eventTime, PlaybackStats playbackStats);
    }

    public static final class IL1Iii {

        /* JADX INFO: renamed from: I11L, reason: collision with root package name */
        public long f25467I11L;

        /* JADX INFO: renamed from: I11li1, reason: collision with root package name */
        public long f25468I11li1;

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final List f25469I1I;

        /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
        public Format f5144IIiI;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final boolean f25470IL1Iii;

        /* JADX INFO: renamed from: ILL, reason: collision with root package name */
        public boolean f25471ILL;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final long[] f25472ILil = new long[16];

        /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
        public int f5145ILl;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public final List f25473Ilil;

        /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
        public boolean f5146IIi;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final List f5147IL;

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public final List f5148IiL;

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public long f5149L11;

        /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
        public long f5150L111;

        /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
        public boolean f5151LIll;

        /* JADX INFO: renamed from: LL1IL, reason: collision with root package name */
        public long f25474LL1IL;

        /* JADX INFO: renamed from: LLL, reason: collision with root package name */
        public long f25475LLL;

        /* JADX INFO: renamed from: Lil, reason: collision with root package name */
        public int f25476Lil;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public Format f5152LlIl;

        /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
        public int f25477LlLI1;

        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
        public boolean f5153Ll1;

        /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
        public long f5154L1l;

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public final boolean f5155L11I;

        /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
        public long f5156LlLLL;

        /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
        public float f5157iI1iI;

        /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
        public int f25478iIi1;

        /* JADX INFO: renamed from: iIlLiL, reason: collision with root package name */
        public long f25479iIlLiL;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public final List f5158iILLL1;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public boolean f5159ill;

        /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
        public int f5160l1IIi1;

        /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
        public boolean f5161lIiI;

        /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
        public long f5162lIII;

        /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
        public long f5163lIlii;

        /* JADX INFO: renamed from: llI, reason: collision with root package name */
        public int f25480llI;

        /* JADX INFO: renamed from: llliI, reason: collision with root package name */
        public long f25481llliI;

        /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
        public int f5164llL1ii;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public final List f5165lLi1LL;

        /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
        public long f5166lliiI1;

        /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
        public boolean f5167iILLl;

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public long f5168il;

        /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
        public long f5169lL;

        /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
        public long f5170l;

        /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
        public int f5171;

        /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
        public long f5172LLlI1;

        /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
        public long f51731;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public boolean f5174;

        public static boolean I1I(int i, int i2) {
            return ((i != 1 && i != 2 && i != 14) || i2 == 1 || i2 == 2 || i2 == 14 || i2 == 3 || i2 == 4 || i2 == 9 || i2 == 11) ? false : true;
        }

        public static boolean Ilil(int i) {
            return i == 3 || i == 4 || i == 9;
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public static boolean m4771IL(int i) {
            return i == 4 || i == 7;
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public static boolean m4772lLi1LL(int i) {
            return i == 6 || i == 7 || i == 10;
        }

        public final void ILL(long j, long j2) {
            if (this.f25470IL1Iii) {
                if (this.f5160l1IIi1 != 3) {
                    if (j2 == -9223372036854775807L) {
                        return;
                    }
                    if (!this.f5147IL.isEmpty()) {
                        List list = this.f5147IL;
                        long j3 = ((long[]) list.get(list.size() - 1))[1];
                        if (j3 != j2) {
                            this.f5147IL.add(new long[]{j, j3});
                        }
                    }
                }
                if (j2 != -9223372036854775807L) {
                    this.f5147IL.add(new long[]{j, j2});
                } else {
                    if (this.f5147IL.isEmpty()) {
                        return;
                    }
                    this.f5147IL.add(ILil(j));
                }
            }
        }

        public void Lil() {
            this.f5146IIi = true;
        }

        public void LlLI1() {
            this.f5151LIll = true;
            this.f5167iILLl = false;
        }

        public PlaybackStats IL1Iii(boolean z) {
            long[] jArr;
            List list;
            long[] jArr2 = this.f25472ILil;
            List list2 = this.f5147IL;
            if (z) {
                jArr = jArr2;
                list = list2;
            } else {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                long[] jArrCopyOf = Arrays.copyOf(this.f25472ILil, 16);
                long jMax = Math.max(0L, jElapsedRealtime - this.f5154L1l);
                int i = this.f5160l1IIi1;
                jArrCopyOf[i] = jArrCopyOf[i] + jMax;
                m4781il(jElapsedRealtime);
                m4774IiL(jElapsedRealtime);
                m4777iILLL1(jElapsedRealtime);
                ArrayList arrayList = new ArrayList(this.f5147IL);
                if (this.f25470IL1Iii && this.f5160l1IIi1 == 3) {
                    arrayList.add(ILil(jElapsedRealtime));
                }
                jArr = jArrCopyOf;
                list = arrayList;
            }
            int i2 = (this.f5161lIiI || !this.f25471ILL) ? 1 : 0;
            long j = i2 != 0 ? -9223372036854775807L : jArr[2];
            int i3 = jArr[1] > 0 ? 1 : 0;
            List arrayList2 = z ? this.f25473Ilil : new ArrayList(this.f25473Ilil);
            List arrayList3 = z ? this.f5165lLi1LL : new ArrayList(this.f5165lLi1LL);
            List arrayList4 = z ? this.f25469I1I : new ArrayList(this.f25469I1I);
            long j2 = this.f5168il;
            boolean z2 = this.f5146IIi;
            int i4 = !this.f25471ILL ? 1 : 0;
            boolean z3 = this.f5153Ll1;
            int i5 = i2 ^ 1;
            int i6 = this.f5145ILl;
            int i7 = this.f25476Lil;
            int i8 = this.f25477LlLI1;
            int i9 = this.f5164llL1ii;
            long j3 = this.f5163lIlii;
            boolean z4 = this.f5155L11I;
            long j4 = this.f5169lL;
            long j5 = this.f25467I11L;
            long j6 = this.f25481llliI;
            long j7 = this.f5170l;
            long j8 = this.f51731;
            long j9 = this.f5156LlLLL;
            int i10 = this.f25478iIi1;
            int i11 = i10 == -1 ? 0 : 1;
            long j10 = this.f25479iIlLiL;
            int i12 = j10 == -1 ? 0 : 1;
            long j11 = this.f25468I11li1;
            int i13 = j11 == -1 ? 0 : 1;
            long j12 = this.f5162lIII;
            long j13 = this.f25474LL1IL;
            long j14 = this.f5150L111;
            long j15 = this.f5172LLlI1;
            int i14 = this.f5171;
            return new PlaybackStats(1, jArr, arrayList4, list, j2, z2 ? 1 : 0, i4, z3 ? 1 : 0, i3, j, i5, i6, i7, i8, i9, j3, z4 ? 1 : 0, arrayList2, arrayList3, j4, j5, j6, j7, j8, j9, i11, i12, i10, j10, i13, j11, j12, j13, j14, j15, i14 > 0 ? 1 : 0, i14, this.f25480llI, this.f5158iILLL1, this.f5148IiL);
        }

        public final long[] ILil(long j) {
            List list = this.f5147IL;
            return new long[]{j, ((long[]) list.get(list.size() - 1))[1] + ((long) ((j - r0[0]) * this.f5157iI1iI))};
        }

        /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
        public void m4773ILl(AnalyticsListener.EventTime eventTime, boolean z, long j) {
            int i = 11;
            if (this.f5160l1IIi1 != 11 && !z) {
                i = 15;
            }
            ILL(eventTime.realtimeMs, j);
            m4774IiL(eventTime.realtimeMs);
            m4777iILLL1(eventTime.realtimeMs);
            m4779lIlii(i, eventTime);
        }

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public final void m4774IiL(long j) {
            Format format;
            if (this.f5160l1IIi1 == 3 && (format = this.f5152LlIl) != null) {
                long j2 = (long) ((j - this.f5166lliiI1) * this.f5157iI1iI);
                int i = format.height;
                if (i != -1) {
                    this.f5169lL += j2;
                    this.f25467I11L += ((long) i) * j2;
                }
                int i2 = format.bitrate;
                if (i2 != -1) {
                    this.f25481llliI += j2;
                    this.f5170l += j2 * ((long) i2);
                }
            }
            this.f5166lliiI1 = j;
        }

        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
        public final void m4775Ll1(AnalyticsListener.EventTime eventTime, Format format) {
            int i;
            int i2;
            if (Util.areEqual(this.f5152LlIl, format)) {
                return;
            }
            m4774IiL(eventTime.realtimeMs);
            if (format != null) {
                if (this.f25478iIi1 == -1 && (i2 = format.height) != -1) {
                    this.f25478iIi1 = i2;
                }
                if (this.f25479iIlLiL == -1 && (i = format.bitrate) != -1) {
                    this.f25479iIlLiL = i;
                }
            }
            this.f5152LlIl = format;
            if (this.f25470IL1Iii) {
                this.f25473Ilil.add(new PlaybackStats.EventTimeAndFormat(eventTime, format));
            }
        }

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public final void m4776L11I(AnalyticsListener.EventTime eventTime, Format format) {
            int i;
            if (Util.areEqual(this.f5144IIiI, format)) {
                return;
            }
            m4777iILLL1(eventTime.realtimeMs);
            if (format != null && this.f25468I11li1 == -1 && (i = format.bitrate) != -1) {
                this.f25468I11li1 = i;
            }
            this.f5144IIiI = format;
            if (this.f25470IL1Iii) {
                this.f5165lLi1LL.add(new PlaybackStats.EventTimeAndFormat(eventTime, format));
            }
        }

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public final void m4777iILLL1(long j) {
            Format format;
            int i;
            if (this.f5160l1IIi1 == 3 && (format = this.f5144IIiI) != null && (i = format.bitrate) != -1) {
                long j2 = (long) ((j - this.f25475LLL) * this.f5157iI1iI);
                this.f51731 += j2;
                this.f5156LlLLL += j2 * ((long) i);
            }
            this.f25475LLL = j;
        }

        /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
        public void m4778lIiI(Player player, AnalyticsListener.EventTime eventTime, boolean z, long j, boolean z2, int i, boolean z3, boolean z4, PlaybackException playbackException, Exception exc, long j2, long j3, Format format, Format format2, VideoSize videoSize) {
            if (j != -9223372036854775807L) {
                ILL(eventTime.realtimeMs, j);
                this.f5167iILLl = true;
            }
            if (player.getPlaybackState() != 2) {
                this.f5167iILLl = false;
            }
            int playbackState = player.getPlaybackState();
            if (playbackState == 1 || playbackState == 4 || z2) {
                this.f5151LIll = false;
            }
            if (playbackException != null) {
                this.f5159ill = true;
                this.f5171++;
                if (this.f25470IL1Iii) {
                    this.f5158iILLL1.add(new PlaybackStats.EventTimeAndException(eventTime, playbackException));
                }
            } else if (player.getPlayerError() == null) {
                this.f5159ill = false;
            }
            if (this.f5146IIi && !this.f5151LIll) {
                TracksInfo currentTracksInfo = player.getCurrentTracksInfo();
                if (!currentTracksInfo.isTypeSelected(2)) {
                    m4775Ll1(eventTime, null);
                }
                if (!currentTracksInfo.isTypeSelected(1)) {
                    m4776L11I(eventTime, null);
                }
            }
            if (format != null) {
                m4775Ll1(eventTime, format);
            }
            if (format2 != null) {
                m4776L11I(eventTime, format2);
            }
            Format format3 = this.f5152LlIl;
            if (format3 != null && format3.height == -1 && videoSize != null) {
                m4775Ll1(eventTime, format3.buildUpon().setWidth(videoSize.width).setHeight(videoSize.height).build());
            }
            if (z4) {
                this.f5174 = true;
            }
            if (z3) {
                this.f5172LLlI1++;
            }
            this.f5150L111 += (long) i;
            this.f5162lIII += j2;
            this.f25474LL1IL += j3;
            if (exc != null) {
                this.f25480llI++;
                if (this.f25470IL1Iii) {
                    this.f5148IiL.add(new PlaybackStats.EventTimeAndException(eventTime, exc));
                }
            }
            int iM4780llL1ii = m4780llL1ii(player);
            float f = player.getPlaybackParameters().speed;
            if (this.f5160l1IIi1 != iM4780llL1ii || this.f5157iI1iI != f) {
                ILL(eventTime.realtimeMs, z ? eventTime.eventPlaybackPositionMs : -9223372036854775807L);
                m4774IiL(eventTime.realtimeMs);
                m4777iILLL1(eventTime.realtimeMs);
            }
            this.f5157iI1iI = f;
            if (this.f5160l1IIi1 != iM4780llL1ii) {
                m4779lIlii(iM4780llL1ii, eventTime);
            }
        }

        /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
        public final void m4779lIlii(int i, AnalyticsListener.EventTime eventTime) {
            Assertions.checkArgument(eventTime.realtimeMs >= this.f5154L1l);
            long j = eventTime.realtimeMs;
            long j2 = j - this.f5154L1l;
            long[] jArr = this.f25472ILil;
            int i2 = this.f5160l1IIi1;
            jArr[i2] = jArr[i2] + j2;
            if (this.f5168il == -9223372036854775807L) {
                this.f5168il = j;
            }
            this.f5161lIiI |= I1I(i2, i);
            this.f25471ILL |= Ilil(i);
            this.f5153Ll1 |= i == 11;
            if (!m4771IL(this.f5160l1IIi1) && m4771IL(i)) {
                this.f5145ILl++;
            }
            if (i == 5) {
                this.f25477LlLI1++;
            }
            if (!m4772lLi1LL(this.f5160l1IIi1) && m4772lLi1LL(i)) {
                this.f5164llL1ii++;
                this.f5149L11 = eventTime.realtimeMs;
            }
            if (m4772lLi1LL(this.f5160l1IIi1) && this.f5160l1IIi1 != 7 && i == 7) {
                this.f25476Lil++;
            }
            m4781il(eventTime.realtimeMs);
            this.f5160l1IIi1 = i;
            this.f5154L1l = eventTime.realtimeMs;
            if (this.f25470IL1Iii) {
                this.f25469I1I.add(new PlaybackStats.EventTimeAndPlaybackState(eventTime, i));
            }
        }

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public final void m4781il(long j) {
            if (m4772lLi1LL(this.f5160l1IIi1)) {
                long j2 = j - this.f5149L11;
                long j3 = this.f5163lIlii;
                if (j3 == -9223372036854775807L || j2 > j3) {
                    this.f5163lIlii = j2;
                }
            }
        }

        public IL1Iii(boolean z, AnalyticsListener.EventTime eventTime) {
            List arrayList;
            List arrayList2;
            List arrayList3;
            List arrayList4;
            List arrayList5;
            List arrayList6;
            this.f25470IL1Iii = z;
            if (z) {
                arrayList = new ArrayList();
            } else {
                arrayList = Collections.EMPTY_LIST;
            }
            this.f25469I1I = arrayList;
            if (z) {
                arrayList2 = new ArrayList();
            } else {
                arrayList2 = Collections.EMPTY_LIST;
            }
            this.f5147IL = arrayList2;
            if (z) {
                arrayList3 = new ArrayList();
            } else {
                arrayList3 = Collections.EMPTY_LIST;
            }
            this.f25473Ilil = arrayList3;
            if (z) {
                arrayList4 = new ArrayList();
            } else {
                arrayList4 = Collections.EMPTY_LIST;
            }
            this.f5165lLi1LL = arrayList4;
            if (z) {
                arrayList5 = new ArrayList();
            } else {
                arrayList5 = Collections.EMPTY_LIST;
            }
            this.f5158iILLL1 = arrayList5;
            if (z) {
                arrayList6 = new ArrayList();
            } else {
                arrayList6 = Collections.EMPTY_LIST;
            }
            this.f5148IiL = arrayList6;
            boolean z2 = false;
            this.f5160l1IIi1 = 0;
            this.f5154L1l = eventTime.realtimeMs;
            this.f5168il = -9223372036854775807L;
            this.f5163lIlii = -9223372036854775807L;
            MediaSource.MediaPeriodId mediaPeriodId = eventTime.mediaPeriodId;
            if (mediaPeriodId != null && mediaPeriodId.isAd()) {
                z2 = true;
            }
            this.f5155L11I = z2;
            this.f25468I11li1 = -1L;
            this.f25479iIlLiL = -1L;
            this.f25478iIi1 = -1;
            this.f5157iI1iI = 1.0f;
        }

        /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
        public final int m4780llL1ii(Player player) {
            int playbackState = player.getPlaybackState();
            if (this.f5167iILLl && this.f5146IIi) {
                return 5;
            }
            if (this.f5159ill) {
                return 13;
            }
            if (!this.f5146IIi) {
                return this.f5174 ? 1 : 0;
            }
            if (this.f5151LIll) {
                return 14;
            }
            if (playbackState == 4) {
                return 11;
            }
            if (playbackState == 2) {
                int i = this.f5160l1IIi1;
                if (i == 0 || i == 1 || i == 2 || i == 14) {
                    return 2;
                }
                if (!player.getPlayWhenReady()) {
                    return 7;
                }
                if (player.getPlaybackSuppressionReason() != 0) {
                    return 10;
                }
                return 6;
            }
            if (playbackState == 3) {
                if (!player.getPlayWhenReady()) {
                    return 4;
                }
                if (player.getPlaybackSuppressionReason() == 0) {
                    return 3;
                }
                return 9;
            }
            if (playbackState == 1 && this.f5160l1IIi1 != 0) {
                return 12;
            }
            return this.f5160l1IIi1;
        }
    }

    private void maybeAddSessions(AnalyticsListener.Events events) {
        for (int i = 0; i < events.size(); i++) {
            int i2 = events.get(i);
            AnalyticsListener.EventTime eventTime = events.getEventTime(i2);
            if (i2 == 0) {
                this.sessionManager.updateSessionsWithTimelineChange(eventTime);
            } else if (i2 == 11) {
                this.sessionManager.updateSessionsWithDiscontinuity(eventTime, this.discontinuityReason);
            } else {
                this.sessionManager.updateSessions(eventTime);
            }
        }
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onAudioAttributesChanged(AnalyticsListener.EventTime eventTime, AudioAttributes audioAttributes) {
        iIl1il.IL1Iii(this, eventTime, audioAttributes);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onAudioCodecError(AnalyticsListener.EventTime eventTime, Exception exc) {
        iIl1il.ILil(this, eventTime, exc);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onAudioDecoderInitialized(AnalyticsListener.EventTime eventTime, String str, long j) {
        iIl1il.I1I(this, eventTime, str, j);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onAudioDecoderReleased(AnalyticsListener.EventTime eventTime, String str) {
        iIl1il.Ilil(this, eventTime, str);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onAudioDisabled(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
        iIl1il.m4815lLi1LL(this, eventTime, decoderCounters);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onAudioEnabled(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
        iIl1il.m4803iILLL1(this, eventTime, decoderCounters);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onAudioInputFormatChanged(AnalyticsListener.EventTime eventTime, Format format) {
        iIl1il.m4789IiL(this, eventTime, format);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onAudioPositionAdvancing(AnalyticsListener.EventTime eventTime, long j) {
        iIl1il.m4822il(this, eventTime, j);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onAudioSessionIdChanged(AnalyticsListener.EventTime eventTime, int i) {
        iIl1il.ILL(this, eventTime, i);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onAudioSinkError(AnalyticsListener.EventTime eventTime, Exception exc) {
        iIl1il.m4796Ll1(this, eventTime, exc);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onAudioUnderrun(AnalyticsListener.EventTime eventTime, int i, long j, long j2) {
        iIl1il.m4811lIiI(this, eventTime, i, j, j2);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onAvailableCommandsChanged(AnalyticsListener.EventTime eventTime, Player.Commands commands) {
        iIl1il.m4785ILl(this, eventTime, commands);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onBandwidthEstimate(AnalyticsListener.EventTime eventTime, int i, long j, long j2) {
        this.bandwidthTimeMs = i;
        this.bandwidthBytes = j;
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onDecoderDisabled(AnalyticsListener.EventTime eventTime, int i, DecoderCounters decoderCounters) {
        iIl1il.LlLI1(this, eventTime, i, decoderCounters);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onDecoderEnabled(AnalyticsListener.EventTime eventTime, int i, DecoderCounters decoderCounters) {
        iIl1il.m4814llL1ii(this, eventTime, i, decoderCounters);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onDecoderInitialized(AnalyticsListener.EventTime eventTime, int i, String str, long j) {
        iIl1il.m4813lIlii(this, eventTime, i, str, j);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onDecoderInputFormatChanged(AnalyticsListener.EventTime eventTime, int i, Format format) {
        iIl1il.iIi1(this, eventTime, i, format);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onDrmKeysLoaded(AnalyticsListener.EventTime eventTime) {
        iIl1il.I11li1(this, eventTime);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onDrmKeysRemoved(AnalyticsListener.EventTime eventTime) {
        iIl1il.m4823lL(this, eventTime);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onDrmKeysRestored(AnalyticsListener.EventTime eventTime) {
        iIl1il.I11L(this, eventTime);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onDrmSessionAcquired(AnalyticsListener.EventTime eventTime) {
        iIl1il.llliI(this, eventTime);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onDrmSessionReleased(AnalyticsListener.EventTime eventTime) {
        iIl1il.m4799LlLLL(this, eventTime);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onIsLoadingChanged(AnalyticsListener.EventTime eventTime, boolean z) {
        iIl1il.m4791L111(this, eventTime, z);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onIsPlayingChanged(AnalyticsListener.EventTime eventTime, boolean z) {
        iIl1il.m4826LLlI1(this, eventTime, z);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onLoadCanceled(AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
        iIl1il.m4825(this, eventTime, loadEventInfo, mediaLoadData);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onLoadCompleted(AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
        iIl1il.llI(this, eventTime, loadEventInfo, mediaLoadData);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onLoadStarted(AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
        iIl1il.m4797L1l(this, eventTime, loadEventInfo, mediaLoadData);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onLoadingChanged(AnalyticsListener.EventTime eventTime, boolean z) {
        iIl1il.m4821iILLl(this, eventTime, z);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onMaxSeekToPreviousPositionChanged(AnalyticsListener.EventTime eventTime, long j) {
        iIl1il.m4787IIi(this, eventTime, j);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onMediaItemTransition(AnalyticsListener.EventTime eventTime, MediaItem mediaItem, int i) {
        iIl1il.m4793LIll(this, eventTime, mediaItem, i);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onMediaMetadataChanged(AnalyticsListener.EventTime eventTime, MediaMetadata mediaMetadata) {
        iIl1il.m4807ill(this, eventTime, mediaMetadata);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onMetadata(AnalyticsListener.EventTime eventTime, Metadata metadata) {
        iIl1il.m4828(this, eventTime, metadata);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onPlayWhenReadyChanged(AnalyticsListener.EventTime eventTime, boolean z, int i) {
        iIl1il.m4790L11(this, eventTime, z, i);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onPlaybackParametersChanged(AnalyticsListener.EventTime eventTime, PlaybackParameters playbackParameters) {
        iIl1il.m4794LlIl(this, eventTime, playbackParameters);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onPlaybackStateChanged(AnalyticsListener.EventTime eventTime, int i) {
        iIl1il.m4783IIiI(this, eventTime, i);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onPlaybackSuppressionReasonChanged(AnalyticsListener.EventTime eventTime, int i) {
        iIl1il.m4816lliiI1(this, eventTime, i);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onPlayerError(AnalyticsListener.EventTime eventTime, PlaybackException playbackException) {
        iIl1il.LLL(this, eventTime, playbackException);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onPlayerReleased(AnalyticsListener.EventTime eventTime) {
        iIl1il.m4800iI1iI(this, eventTime);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onPlayerStateChanged(AnalyticsListener.EventTime eventTime, boolean z, int i) {
        iIl1il.m4782I1L11L(this, eventTime, z, i);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onPlaylistMetadataChanged(AnalyticsListener.EventTime eventTime, MediaMetadata mediaMetadata) {
        iIl1il.m4784ILLIi(this, eventTime, mediaMetadata);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onPositionDiscontinuity(AnalyticsListener.EventTime eventTime, int i) {
        iIl1il.m4817li11(this, eventTime, i);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onRenderedFirstFrame(AnalyticsListener.EventTime eventTime, Object obj, long j) {
        iIl1il.i1(this, eventTime, obj, j);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onRepeatModeChanged(AnalyticsListener.EventTime eventTime, int i) {
        iIl1il.m4806ili11(this, eventTime, i);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onSeekBackIncrementChanged(AnalyticsListener.EventTime eventTime, long j) {
        iIl1il.m4792LIl(this, eventTime, j);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onSeekForwardIncrementChanged(AnalyticsListener.EventTime eventTime, long j) {
        iIl1il.iI(this, eventTime, j);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onSeekProcessed(AnalyticsListener.EventTime eventTime) {
        iIl1il.m4795LlLiLL(this, eventTime);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onSeekStarted(AnalyticsListener.EventTime eventTime) {
        iIl1il.m4786I(this, eventTime);
    }

    @Override // com.google.android.exoplayer2.analytics.PlaybackSessionManager.Listener
    public void onSessionFinished(AnalyticsListener.EventTime eventTime, String str, boolean z) {
        IL1Iii iL1Iii = (IL1Iii) Assertions.checkNotNull(this.playbackStatsTrackers.remove(str));
        AnalyticsListener.EventTime eventTime2 = (AnalyticsListener.EventTime) Assertions.checkNotNull(this.sessionStartEventTimes.remove(str));
        iL1Iii.m4773ILl(eventTime, z, str.equals(this.discontinuityFromSession) ? this.discontinuityFromPositionMs : -9223372036854775807L);
        PlaybackStats playbackStatsIL1Iii = iL1Iii.IL1Iii(true);
        this.finishedPlaybackStats = PlaybackStats.merge(this.finishedPlaybackStats, playbackStatsIL1Iii);
        Callback callback = this.callback;
        if (callback != null) {
            callback.onPlaybackStatsReady(eventTime2, playbackStatsIL1Iii);
        }
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onShuffleModeChanged(AnalyticsListener.EventTime eventTime, boolean z) {
        iIl1il.m4805iiIIi11(this, eventTime, z);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onSkipSilenceEnabledChanged(AnalyticsListener.EventTime eventTime, boolean z) {
        iIl1il.m4804iILilI(this, eventTime, z);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onSurfaceSizeChanged(AnalyticsListener.EventTime eventTime, int i, int i2) {
        iIl1il.I1(this, eventTime, i, i2);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onTimelineChanged(AnalyticsListener.EventTime eventTime, int i) {
        iIl1il.m4819i11i(this, eventTime, i);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onTracksChanged(AnalyticsListener.EventTime eventTime, TrackGroupArray trackGroupArray, TrackSelectionArray trackSelectionArray) {
        iIl1il.L1iI1(this, eventTime, trackGroupArray, trackSelectionArray);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onTracksInfoChanged(AnalyticsListener.EventTime eventTime, TracksInfo tracksInfo) {
        iIl1il.lL(this, eventTime, tracksInfo);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onUpstreamDiscarded(AnalyticsListener.EventTime eventTime, MediaLoadData mediaLoadData) {
        iIl1il.l1Lll(this, eventTime, mediaLoadData);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onVideoCodecError(AnalyticsListener.EventTime eventTime, Exception exc) {
        iIl1il.I1IILIIL(this, eventTime, exc);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onVideoDecoderInitialized(AnalyticsListener.EventTime eventTime, String str, long j) {
        iIl1il.ill1LI1l(this, eventTime, str, j);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onVideoDecoderReleased(AnalyticsListener.EventTime eventTime, String str) {
        iIl1il.m4820i11LL(this, eventTime, str);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onVideoDisabled(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
        iIl1il.m4801iIl1il(this, eventTime, decoderCounters);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onVideoEnabled(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
        iIl1il.LI11(this, eventTime, decoderCounters);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onVideoFrameProcessingOffset(AnalyticsListener.EventTime eventTime, long j, int i) {
        iIl1il.LiL1(this, eventTime, j, i);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onVideoInputFormatChanged(AnalyticsListener.EventTime eventTime, Format format) {
        iIl1il.Liil1L1l(this, eventTime, format);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onVideoSizeChanged(AnalyticsListener.EventTime eventTime, int i, int i2, int i3, float f) {
        iIl1il.m4808i1I1I1l(this, eventTime, i, i2, i3, f);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onVolumeChanged(AnalyticsListener.EventTime eventTime, float f) {
        iIl1il.m48181(this, eventTime, f);
    }

    private Pair<AnalyticsListener.EventTime, Boolean> findBestEventTime(AnalyticsListener.Events events, String str) {
        MediaSource.MediaPeriodId mediaPeriodId;
        AnalyticsListener.EventTime eventTime = null;
        boolean zBelongsToSession = false;
        for (int i = 0; i < events.size(); i++) {
            AnalyticsListener.EventTime eventTime2 = events.getEventTime(events.get(i));
            boolean zBelongsToSession2 = this.sessionManager.belongsToSession(eventTime2, str);
            if (eventTime == null || ((zBelongsToSession2 && !zBelongsToSession) || (zBelongsToSession2 == zBelongsToSession && eventTime2.realtimeMs > eventTime.realtimeMs))) {
                eventTime = eventTime2;
                zBelongsToSession = zBelongsToSession2;
            }
        }
        Assertions.checkNotNull(eventTime);
        if (!zBelongsToSession && (mediaPeriodId = eventTime.mediaPeriodId) != null && mediaPeriodId.isAd()) {
            long adGroupTimeUs = eventTime.timeline.getPeriodByUid(eventTime.mediaPeriodId.periodUid, this.period).getAdGroupTimeUs(eventTime.mediaPeriodId.adGroupIndex);
            if (adGroupTimeUs == Long.MIN_VALUE) {
                adGroupTimeUs = this.period.durationUs;
            }
            long positionInWindowUs = adGroupTimeUs + this.period.getPositionInWindowUs();
            long j = eventTime.realtimeMs;
            Timeline timeline = eventTime.timeline;
            int i2 = eventTime.windowIndex;
            MediaSource.MediaPeriodId mediaPeriodId2 = eventTime.mediaPeriodId;
            AnalyticsListener.EventTime eventTime3 = new AnalyticsListener.EventTime(j, timeline, i2, new MediaSource.MediaPeriodId(mediaPeriodId2.periodUid, mediaPeriodId2.windowSequenceNumber, mediaPeriodId2.adGroupIndex), Util.usToMs(positionInWindowUs), eventTime.timeline, eventTime.currentWindowIndex, eventTime.currentMediaPeriodId, eventTime.currentPlaybackPositionMs, eventTime.totalBufferedDurationMs);
            zBelongsToSession = this.sessionManager.belongsToSession(eventTime3, str);
            eventTime = eventTime3;
        }
        return Pair.create(eventTime, Boolean.valueOf(zBelongsToSession));
    }

    public PlaybackStats getCombinedPlaybackStats() {
        int i = 1;
        PlaybackStats[] playbackStatsArr = new PlaybackStats[this.playbackStatsTrackers.size() + 1];
        playbackStatsArr[0] = this.finishedPlaybackStats;
        Iterator<IL1Iii> it = this.playbackStatsTrackers.values().iterator();
        while (it.hasNext()) {
            playbackStatsArr[i] = it.next().IL1Iii(false);
            i++;
        }
        return PlaybackStats.merge(playbackStatsArr);
    }

    @Nullable
    public PlaybackStats getPlaybackStats() {
        String activeSessionId = this.sessionManager.getActiveSessionId();
        IL1Iii iL1Iii = activeSessionId == null ? null : this.playbackStatsTrackers.get(activeSessionId);
        if (iL1Iii == null) {
            return null;
        }
        return iL1Iii.IL1Iii(false);
    }

    @Override // com.google.android.exoplayer2.analytics.PlaybackSessionManager.Listener
    public void onAdPlaybackStarted(AnalyticsListener.EventTime eventTime, String str, String str2) {
        ((IL1Iii) Assertions.checkNotNull(this.playbackStatsTrackers.get(str))).LlLI1();
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onAudioDecoderInitialized(AnalyticsListener.EventTime eventTime, String str, long j, long j2) {
        iIl1il.m4788IL(this, eventTime, str, j, j2);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onAudioInputFormatChanged(AnalyticsListener.EventTime eventTime, Format format, DecoderReuseEvaluation decoderReuseEvaluation) {
        iIl1il.m4798L11I(this, eventTime, format, decoderReuseEvaluation);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onDownstreamFormatChanged(AnalyticsListener.EventTime eventTime, MediaLoadData mediaLoadData) {
        int i = mediaLoadData.trackType;
        if (i == 2 || i == 0) {
            this.videoFormat = mediaLoadData.trackFormat;
        } else if (i == 1) {
            this.audioFormat = mediaLoadData.trackFormat;
        }
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onDrmSessionAcquired(AnalyticsListener.EventTime eventTime, int i) {
        iIl1il.m4824l(this, eventTime, i);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onDrmSessionManagerError(AnalyticsListener.EventTime eventTime, Exception exc) {
        this.nonFatalException = exc;
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onDroppedVideoFrames(AnalyticsListener.EventTime eventTime, int i, long j) {
        this.droppedFrames = i;
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onEvents(Player player, AnalyticsListener.Events events) {
        if (events.size() == 0) {
            return;
        }
        maybeAddSessions(events);
        Iterator<String> it = this.playbackStatsTrackers.keySet().iterator();
        while (it.hasNext()) {
            String next = it.next();
            Pair<AnalyticsListener.EventTime, Boolean> pairFindBestEventTime = findBestEventTime(events, next);
            IL1Iii iL1Iii = this.playbackStatsTrackers.get(next);
            boolean zHasEvent = hasEvent(events, next, 11);
            boolean zHasEvent2 = hasEvent(events, next, 1023);
            boolean zHasEvent3 = hasEvent(events, next, 1012);
            boolean zHasEvent4 = hasEvent(events, next, 1000);
            boolean zHasEvent5 = hasEvent(events, next, 10);
            boolean z = hasEvent(events, next, 1003) || hasEvent(events, next, 1032);
            boolean zHasEvent6 = hasEvent(events, next, 1006);
            boolean zHasEvent7 = hasEvent(events, next, 1004);
            boolean zHasEvent8 = hasEvent(events, next, 1028);
            Iterator<String> it2 = it;
            iL1Iii.m4778lIiI(player, (AnalyticsListener.EventTime) pairFindBestEventTime.first, ((Boolean) pairFindBestEventTime.second).booleanValue(), next.equals(this.discontinuityFromSession) ? this.discontinuityFromPositionMs : -9223372036854775807L, zHasEvent, zHasEvent2 ? this.droppedFrames : 0, zHasEvent3, zHasEvent4, zHasEvent5 ? player.getPlayerError() : null, z ? this.nonFatalException : null, zHasEvent6 ? this.bandwidthTimeMs : 0L, zHasEvent6 ? this.bandwidthBytes : 0L, zHasEvent7 ? this.videoFormat : null, zHasEvent7 ? this.audioFormat : null, zHasEvent8 ? this.videoSize : null);
            it = it2;
        }
        this.videoFormat = null;
        this.audioFormat = null;
        this.discontinuityFromSession = null;
        if (events.contains(AnalyticsListener.EVENT_PLAYER_RELEASED)) {
            this.sessionManager.finishAllSessions(events.getEventTime(AnalyticsListener.EVENT_PLAYER_RELEASED));
        }
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onLoadError(AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, IOException iOException, boolean z) {
        this.nonFatalException = iOException;
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onPositionDiscontinuity(AnalyticsListener.EventTime eventTime, Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i) {
        if (this.discontinuityFromSession == null) {
            this.discontinuityFromSession = this.sessionManager.getActiveSessionId();
            this.discontinuityFromPositionMs = positionInfo.positionMs;
        }
        this.discontinuityReason = i;
    }

    @Override // com.google.android.exoplayer2.analytics.PlaybackSessionManager.Listener
    public void onSessionActive(AnalyticsListener.EventTime eventTime, String str) {
        ((IL1Iii) Assertions.checkNotNull(this.playbackStatsTrackers.get(str))).Lil();
    }

    @Override // com.google.android.exoplayer2.analytics.PlaybackSessionManager.Listener
    public void onSessionCreated(AnalyticsListener.EventTime eventTime, String str) {
        this.playbackStatsTrackers.put(str, new IL1Iii(this.keepHistory, eventTime));
        this.sessionStartEventTimes.put(str, eventTime);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onVideoDecoderInitialized(AnalyticsListener.EventTime eventTime, String str, long j, long j2) {
        iIl1il.m4810lIIiIlL(this, eventTime, str, j, j2);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public /* synthetic */ void onVideoInputFormatChanged(AnalyticsListener.EventTime eventTime, Format format, DecoderReuseEvaluation decoderReuseEvaluation) {
        iIl1il.LL(this, eventTime, format, decoderReuseEvaluation);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onVideoSizeChanged(AnalyticsListener.EventTime eventTime, VideoSize videoSize) {
        this.videoSize = videoSize;
    }

    public PlaybackStatsListener(boolean z, @Nullable Callback callback) {
        this.callback = callback;
        this.keepHistory = z;
        DefaultPlaybackSessionManager defaultPlaybackSessionManager = new DefaultPlaybackSessionManager();
        this.sessionManager = defaultPlaybackSessionManager;
        this.playbackStatsTrackers = new HashMap();
        this.sessionStartEventTimes = new HashMap();
        this.finishedPlaybackStats = PlaybackStats.EMPTY;
        this.period = new Timeline.Period();
        this.videoSize = VideoSize.UNKNOWN;
        defaultPlaybackSessionManager.setListener(this);
    }

    private boolean hasEvent(AnalyticsListener.Events events, String str, int i) {
        if (events.contains(i) && this.sessionManager.belongsToSession(events.getEventTime(i), str)) {
            return true;
        }
        return false;
    }
}
