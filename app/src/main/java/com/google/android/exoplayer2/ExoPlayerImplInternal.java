package com.google.android.exoplayer2;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import androidx.media3.exoplayer.MediaPeriodQueue;
import com.google.android.exoplayer2.DefaultMediaClock;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.MediaSourceList;
import com.google.android.exoplayer2.PlayerMessage;
import com.google.android.exoplayer2.Renderer;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.analytics.AnalyticsCollector;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.BehindLiveWindowException;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.source.ShuffleOrder;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.text.TextRenderer;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.trackselection.TrackSelector;
import com.google.android.exoplayer2.trackselection.TrackSelectorResult;
import com.google.android.exoplayer2.upstream.BandwidthMeter;
import com.google.android.exoplayer2.upstream.DataSourceException;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Clock;
import com.google.android.exoplayer2.util.HandlerWrapper;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.TraceUtil;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.AbstractC2021liIi;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public final class ExoPlayerImplInternal implements Handler.Callback, MediaPeriod.Callback, TrackSelector.InvalidationListener, MediaSourceList.MediaSourceListInfoRefreshListener, DefaultMediaClock.PlaybackParametersListener, PlayerMessage.Sender {

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public final LivePlaybackSpeedControl f25292I1;

    /* JADX INFO: renamed from: I1IILIIL, reason: collision with root package name */
    public boolean f25293I1IILIIL;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final HandlerThread f5008I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TrackSelectorResult f5009IIiI;

    /* JADX INFO: renamed from: ILI1Ll, reason: collision with root package name */
    public int f25294ILI1Ll;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final Looper f5010ILLIi;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public final PlaybackInfoUpdateListener f5011I;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final RendererCapabilities[] f5012L11;

    /* JADX INFO: renamed from: L1iI1, reason: collision with root package name */
    public SeekParameters f25295L1iI1;

    /* JADX INFO: renamed from: LI11, reason: collision with root package name */
    public int f25296LI11;

    /* JADX INFO: renamed from: LII, reason: collision with root package name */
    public long f25297LII;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public final DefaultMediaClock f5013LIl;

    /* JADX INFO: renamed from: LL, reason: collision with root package name */
    public boolean f25298LL;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final BandwidthMeter f25299LLL;

    /* JADX INFO: renamed from: LiL1, reason: collision with root package name */
    public boolean f25300LiL1;

    /* JADX INFO: renamed from: Liil1L1l, reason: collision with root package name */
    public boolean f25301Liil1L1l;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final TrackSelector f5014LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public final Clock f5015LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final long f25302i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public final ArrayList f25303iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final HandlerWrapper f5016iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final Timeline.Period f25304iIilII1;

    /* JADX INFO: renamed from: iIl1il丨, reason: contains not printable characters */
    public boolean f5017iIl1il;

    /* JADX INFO: renamed from: iI丨1LI, reason: contains not printable characters */
    public int f5018iI1LI;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public final MediaSourceList f5019iILilI;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public final C1 f5020iiIIi11;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final boolean f5021ili11;

    /* JADX INFO: renamed from: ill1LI1l, reason: collision with root package name */
    public boolean f25305ill1LI1l;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final Renderer[] f5022ill;

    /* JADX INFO: renamed from: i丨1I1I1l, reason: contains not printable characters */
    public boolean f5023i1I1I1l;

    /* JADX INFO: renamed from: i丨ILiiLl, reason: contains not printable characters */
    public long f5024iILiiLl;

    /* JADX INFO: renamed from: l1Lll, reason: collision with root package name */
    public PlaybackInfoUpdate f25306l1Lll;

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public boolean f5025lIIiIlL;

    /* JADX INFO: renamed from: lL, reason: collision with root package name */
    public LII f25307lL;

    /* JADX INFO: renamed from: l丨, reason: contains not printable characters */
    public boolean f5026l;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final LoadControl f5027lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final Timeline.Window f5028li11;

    /* JADX INFO: renamed from: 丨1, reason: contains not printable characters */
    public iILLL1 f50291;

    /* JADX INFO: renamed from: 丨1丨iIl, reason: contains not printable characters */
    public ExoPlaybackException f50301iIl;

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public final long f5031i11i;

    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public boolean f5032i11LL;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final Set f5033;

    public class IL1Iii implements Renderer.WakeupListener {
        public IL1Iii() {
        }

        @Override // com.google.android.exoplayer2.Renderer.WakeupListener
        public void onSleep(long j) {
            if (j >= 2000) {
                ExoPlayerImplInternal.this.f25298LL = true;
            }
        }

        @Override // com.google.android.exoplayer2.Renderer.WakeupListener
        public void onWakeup() {
            ExoPlayerImplInternal.this.f5016iI1iI.sendEmptyMessage(2);
        }
    }

    public static final class ILil {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final int f25312I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final List f25313IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final ShuffleOrder f25314ILil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final long f5035IL;

        public /* synthetic */ ILil(List list, ShuffleOrder shuffleOrder, int i, long j, IL1Iii iL1Iii) {
            this(list, shuffleOrder, i, j);
        }

        public ILil(List list, ShuffleOrder shuffleOrder, int i, long j) {
            this.f25313IL1Iii = list;
            this.f25314ILil = shuffleOrder;
            this.f25312I1I = i;
            this.f5035IL = j;
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.ExoPlayerImplInternal$I丨L, reason: invalid class name */
    public static final class IL implements Comparable {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public long f5036L11;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public Object f5037LlIl;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final PlayerMessage f5038ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public int f5039;

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public int compareTo(IL il2) {
            Object obj = this.f5037LlIl;
            if ((obj == null) != (il2.f5037LlIl == null)) {
                return obj != null ? -1 : 1;
            }
            if (obj == null) {
                return 0;
            }
            int i = this.f5039 - il2.f5039;
            return i != 0 ? i : Util.compareLong(this.f5036L11, il2.f5036L11);
        }

        public void ILil(int i, long j, Object obj) {
            this.f5039 = i;
            this.f5036L11 = j;
            this.f5037LlIl = obj;
        }

        public IL(PlayerMessage playerMessage) {
            this.f5038ill = playerMessage;
        }
    }

    public static final class PlaybackInfoUpdate {
        public int discontinuityReason;
        private boolean hasPendingChange;
        public boolean hasPlayWhenReadyChangeReason;
        public int operationAcks;
        public int playWhenReadyChangeReason;
        public LII playbackInfo;
        public boolean positionDiscontinuity;

        public void setPlayWhenReadyChangeReason(int i) {
            this.hasPendingChange = true;
            this.hasPlayWhenReadyChangeReason = true;
            this.playWhenReadyChangeReason = i;
        }

        public void incrementPendingOperationAcks(int i) {
            this.hasPendingChange |= i > 0;
            this.operationAcks += i;
        }

        public void setPlaybackInfo(LII lii) {
            this.hasPendingChange |= this.playbackInfo != lii;
            this.playbackInfo = lii;
        }

        public void setPositionDiscontinuity(int i) {
            if (this.positionDiscontinuity && this.discontinuityReason != 5) {
                Assertions.checkArgument(i == 5);
                return;
            }
            this.hasPendingChange = true;
            this.positionDiscontinuity = true;
            this.discontinuityReason = i;
        }

        public PlaybackInfoUpdate(LII lii) {
            this.playbackInfo = lii;
        }
    }

    public interface PlaybackInfoUpdateListener {
        void onPlaybackInfoUpdate(PlaybackInfoUpdate playbackInfoUpdate);
    }

    public ExoPlayerImplInternal(Renderer[] rendererArr, TrackSelector trackSelector, TrackSelectorResult trackSelectorResult, LoadControl loadControl, BandwidthMeter bandwidthMeter, int i, boolean z, AnalyticsCollector analyticsCollector, SeekParameters seekParameters, LivePlaybackSpeedControl livePlaybackSpeedControl, long j, boolean z2, Looper looper, Clock clock, PlaybackInfoUpdateListener playbackInfoUpdateListener) {
        this.f5011I = playbackInfoUpdateListener;
        this.f5022ill = rendererArr;
        this.f5014LlIl = trackSelector;
        this.f5009IIiI = trackSelectorResult;
        this.f5027lliiI1 = loadControl;
        this.f25299LLL = bandwidthMeter;
        this.f25296LI11 = i;
        this.f25300LiL1 = z;
        this.f25295L1iI1 = seekParameters;
        this.f25292I1 = livePlaybackSpeedControl;
        this.f5031i11i = j;
        this.f25297LII = j;
        this.f25305ill1LI1l = z2;
        this.f5015LlLiLL = clock;
        this.f25302i1 = loadControl.getBackBufferDurationUs();
        this.f5021ili11 = loadControl.retainBackBufferFromKeyframe();
        LII liiILL = LII.ILL(trackSelectorResult);
        this.f25307lL = liiILL;
        this.f25306l1Lll = new PlaybackInfoUpdate(liiILL);
        this.f5012L11 = new RendererCapabilities[rendererArr.length];
        for (int i2 = 0; i2 < rendererArr.length; i2++) {
            rendererArr[i2].setIndex(i2);
            this.f5012L11[i2] = rendererArr[i2].getCapabilities();
        }
        this.f5013LIl = new DefaultMediaClock(this, clock);
        this.f25303iI = new ArrayList();
        this.f5033 = AbstractC2021liIi.m6226L11I();
        this.f5028li11 = new Timeline.Window();
        this.f25304iIilII1 = new Timeline.Period();
        trackSelector.init(this, bandwidthMeter);
        this.f5026l = true;
        Handler handler = new Handler(looper);
        this.f5020iiIIi11 = new C1(analyticsCollector, handler);
        this.f5019iILilI = new MediaSourceList(this, analyticsCollector, handler);
        HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
        this.f5008I1L11L = handlerThread;
        handlerThread.start();
        Looper looper2 = handlerThread.getLooper();
        this.f5010ILLIi = looper2;
        this.f5016iI1iI = clock.createHandler(looper2, this);
    }

    public static Format[] iIi1(ExoTrackSelection exoTrackSelection) {
        int length = exoTrackSelection != null ? exoTrackSelection.length() : 0;
        Format[] formatArr = new Format[length];
        for (int i = 0; i < length; i++) {
            formatArr[i] = exoTrackSelection.getFormat(i);
        }
        return formatArr;
    }

    public final void IL1() throws ExoPlaybackException {
        this.f5032i11LL = false;
        this.f5013LIl.Ilil();
        for (Renderer renderer : this.f5022ill) {
            if (m4557IIi(renderer)) {
                renderer.start();
            }
        }
    }

    public final void LIiiILi(boolean z, boolean z2) {
        l1Lll(z || !this.f25301Liil1L1l, false, true, false);
        this.f25306l1Lll.incrementPendingOperationAcks(z2 ? 1 : 0);
        this.f5027lliiI1.onStopped();
        m4575LL(1);
    }

    public final void LLL() throws ExoPlaybackException {
        boolean z = false;
        while (m4609IL1iLI()) {
            if (z) {
                m4570L11();
            }
            Liil1L1l liil1L1lLlLI1 = this.f5020iiIIi11.LlLI1();
            Liil1L1l liil1L1lILil = this.f5020iiIIi11.ILil();
            i1I1I1l i1i1i1l = liil1L1lILil.f5098lLi1LL;
            MediaSource.MediaPeriodId mediaPeriodId = i1i1i1l.f25804IL1Iii;
            long j = i1i1i1l.f25805ILil;
            LII liiLlI = llI(mediaPeriodId, j, i1i1i1l.f25803I1I, j, true, 0);
            this.f25307lL = liiLlI;
            Timeline timeline = liiLlI.f25346IL1Iii;
            m4626l1L(timeline, liil1L1lILil.f5098lLi1LL.f25804IL1Iii, timeline, liil1L1lLlLI1.f5098lLi1LL.f25804IL1Iii, -9223372036854775807L);
            I1IILIIL();
            Lli();
            z = true;
        }
    }

    public final synchronized void Li(p016IiL.lL lLVar, long j) {
        long jElapsedRealtime = this.f5015LlLiLL.elapsedRealtime() + j;
        boolean z = false;
        while (!((Boolean) lLVar.get()).booleanValue() && j > 0) {
            try {
                this.f5015LlLiLL.onThreadBlocked();
                wait(j);
            } catch (InterruptedException unused) {
                z = true;
            }
            j = jElapsedRealtime - this.f5015LlLiLL.elapsedRealtime();
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m4588iILLL1() throws ExoPlaybackException {
        m4587iI1LI(true);
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public final void m4589iILilI() {
        l1Lll(true, false, true, false);
        this.f5027lliiI1.onReleased();
        m4575LL(1);
        this.f5008I1L11L.quit();
        synchronized (this) {
            this.f25293I1IILIIL = true;
            notifyAll();
        }
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public synchronized boolean m4591iiIIi11() {
        if (!this.f25293I1IILIIL && this.f5008I1L11L.isAlive()) {
            this.f5016iI1iI.sendEmptyMessage(7);
            Li(new p016IiL.lL() { // from class: com.google.android.exoplayer2.l1Lll
                @Override // p016IiL.lL
                public final Object get() {
                    return Boolean.valueOf(this.f5420ill.f25293I1IILIIL);
                }
            }, this.f5031i11i);
            return this.f25293I1IILIIL;
        }
        return true;
    }

    public synchronized boolean li(boolean z) {
        if (!this.f25293I1IILIIL && this.f5008I1L11L.isAlive()) {
            if (z) {
                this.f5016iI1iI.obtainMessage(13, 1, 0).sendToTarget();
                return true;
            }
            final AtomicBoolean atomicBoolean = new AtomicBoolean();
            this.f5016iI1iI.obtainMessage(13, 0, 0, atomicBoolean).sendToTarget();
            Li(new p016IiL.lL() { // from class: com.google.android.exoplayer2.lL
                @Override // p016IiL.lL
                public final Object get() {
                    return Boolean.valueOf(atomicBoolean.get());
                }
            }, this.f25297LII);
            return atomicBoolean.get();
        }
        return true;
    }

    @Override // com.google.android.exoplayer2.PlayerMessage.Sender
    public synchronized void sendMessage(PlayerMessage playerMessage) {
        if (!this.f25293I1IILIIL && this.f5008I1L11L.isAlive()) {
            this.f5016iI1iI.obtainMessage(14, playerMessage).sendToTarget();
            return;
        }
        Log.w("ExoPlayerImplInternal", "Ignoring messages sent after release.");
        playerMessage.markAsProcessed(false);
    }

    public static class I1I {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final int f25308I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final int f25309IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final int f25310ILil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final ShuffleOrder f5034IL;

        public I1I(int i, int i2, int i3, ShuffleOrder shuffleOrder) {
            this.f25309IL1Iii = i;
            this.f25310ILil = i2;
            this.f25308I1I = i3;
            this.f5034IL = shuffleOrder;
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.ExoPlayerImplInternal$iI丨LLL1, reason: invalid class name */
    public static final class iILLL1 {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final long f25315I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Timeline f25316IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final int f25317ILil;

        public iILLL1(Timeline timeline, int i, long j) {
            this.f25316IL1Iii = timeline;
            this.f25317ILil = i;
            this.f25315I1I = j;
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.ExoPlayerImplInternal$l丨Li1LL, reason: invalid class name */
    public static final class lLi1LL {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final long f25318I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final MediaSource.MediaPeriodId f25319IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final long f25320ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public final boolean f25321Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final boolean f5040IL;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public final boolean f5041lLi1LL;

        public lLi1LL(MediaSource.MediaPeriodId mediaPeriodId, long j, long j2, boolean z, boolean z2, boolean z3) {
            this.f25319IL1Iii = mediaPeriodId;
            this.f25320ILil = j;
            this.f25318I1I = j2;
            this.f5040IL = z;
            this.f25321Ilil = z2;
            this.f5041lLi1LL = z3;
        }
    }

    public static lLi1LL LI11(Timeline timeline, LII lii, iILLL1 iilll1, C1 c1, int i, boolean z, Timeline.Window window, Timeline.Period period) {
        long j;
        long jLongValue;
        int firstWindowIndex;
        boolean z2;
        boolean z3;
        boolean z4;
        int firstWindowIndex2;
        boolean z5;
        Timeline timeline2;
        Timeline.Period period2;
        long j2;
        int i2;
        boolean z6;
        boolean z7;
        boolean z8;
        if (timeline.isEmpty()) {
            return new lLi1LL(LII.m4666Ll1(), 0L, -9223372036854775807L, false, true, false);
        }
        MediaSource.MediaPeriodId mediaPeriodId = lii.f25348ILil;
        Object obj = mediaPeriodId.periodUid;
        boolean zM4559ill = m4559ill(lii, period);
        long j3 = (lii.f25348ILil.isAd() || zM4559ill) ? lii.f25345I1I : lii.f25352iIi1;
        boolean z9 = false;
        if (iilll1 != null) {
            Pair pairLiL1 = LiL1(timeline, iilll1, true, i, z, window, period);
            if (pairLiL1 == null) {
                firstWindowIndex = timeline.getFirstWindowIndex(z);
                jLongValue = j3;
                j = -9223372036854775807L;
                z6 = false;
                z7 = false;
                z8 = true;
            } else {
                if (iilll1.f25315I1I == -9223372036854775807L) {
                    firstWindowIndex = timeline.getPeriodByUid(pairLiL1.first, period).windowIndex;
                    jLongValue = j3;
                    z6 = false;
                } else {
                    obj = pairLiL1.first;
                    jLongValue = ((Long) pairLiL1.second).longValue();
                    firstWindowIndex = -1;
                    z6 = true;
                }
                j = -9223372036854775807L;
                z7 = lii.f25349Ilil == 4;
                z8 = false;
            }
            z4 = z6;
            z2 = z7;
            z3 = z8;
        } else {
            j = -9223372036854775807L;
            if (lii.f25346IL1Iii.isEmpty()) {
                firstWindowIndex = timeline.getFirstWindowIndex(z);
            } else if (timeline.getIndexOfPeriod(obj) == -1) {
                Object objLiil1L1l = Liil1L1l(window, period, i, z, obj, lii.f25346IL1Iii, timeline);
                if (objLiil1L1l == null) {
                    firstWindowIndex2 = timeline.getFirstWindowIndex(z);
                    z5 = true;
                } else {
                    firstWindowIndex2 = timeline.getPeriodByUid(objLiil1L1l, period).windowIndex;
                    z5 = false;
                }
                firstWindowIndex = firstWindowIndex2;
                obj = obj;
                jLongValue = j3;
                z3 = z5;
                z2 = false;
                z4 = false;
            } else if (j3 == -9223372036854775807L) {
                firstWindowIndex = timeline.getPeriodByUid(obj, period).windowIndex;
                obj = obj;
            } else if (zM4559ill) {
                lii.f25346IL1Iii.getPeriodByUid(mediaPeriodId.periodUid, period);
                if (lii.f25346IL1Iii.getWindow(period.windowIndex, window).firstPeriodIndex == lii.f25346IL1Iii.getIndexOfPeriod(mediaPeriodId.periodUid)) {
                    Pair<Object, Long> periodPosition = timeline.getPeriodPosition(window, period, timeline.getPeriodByUid(obj, period).windowIndex, period.getPositionInWindowUs() + j3);
                    obj = periodPosition.first;
                    jLongValue = ((Long) periodPosition.second).longValue();
                } else {
                    obj = obj;
                    jLongValue = j3;
                }
                firstWindowIndex = -1;
                z2 = false;
                z3 = false;
                z4 = true;
            } else {
                obj = obj;
                jLongValue = j3;
                firstWindowIndex = -1;
                z2 = false;
                z3 = false;
                z4 = false;
            }
            jLongValue = j3;
            z2 = false;
            z3 = false;
            z4 = false;
        }
        if (firstWindowIndex != -1) {
            timeline2 = timeline;
            Pair<Object, Long> periodPosition2 = timeline2.getPeriodPosition(window, period, firstWindowIndex, -9223372036854775807L);
            period2 = period;
            obj = periodPosition2.first;
            jLongValue = ((Long) periodPosition2.second).longValue();
            j2 = j;
        } else {
            timeline2 = timeline;
            period2 = period;
            j2 = jLongValue;
        }
        MediaSource.MediaPeriodId mediaPeriodIdM55011 = c1.m55011(timeline2, obj, jLongValue);
        boolean z10 = mediaPeriodIdM55011.nextAdGroupIndex == -1 || ((i2 = mediaPeriodId.nextAdGroupIndex) != -1 && mediaPeriodIdM55011.adGroupIndex >= i2);
        boolean zEquals = mediaPeriodId.periodUid.equals(obj);
        boolean z11 = zEquals && !mediaPeriodId.isAd() && !mediaPeriodIdM55011.isAd() && z10;
        timeline2.getPeriodByUid(obj, period2);
        if (zEquals && !zM4559ill && j3 == j2 && ((mediaPeriodIdM55011.isAd() && period2.isServerSideInsertedAdGroup(mediaPeriodIdM55011.adGroupIndex)) || (mediaPeriodId.isAd() && period2.isServerSideInsertedAdGroup(mediaPeriodId.adGroupIndex)))) {
            z9 = true;
        }
        if (z11 || z9) {
            mediaPeriodIdM55011 = mediaPeriodId;
        }
        if (mediaPeriodIdM55011.isAd()) {
            if (mediaPeriodIdM55011.equals(mediaPeriodId)) {
                jLongValue = lii.f25352iIi1;
            } else {
                timeline2.getPeriodByUid(mediaPeriodIdM55011.periodUid, period2);
                jLongValue = mediaPeriodIdM55011.adIndexInAdGroup == period2.getFirstAdIndexToPlay(mediaPeriodIdM55011.adGroupIndex) ? period2.getAdResumePositionUs() : 0L;
            }
        }
        return new lLi1LL(mediaPeriodIdM55011, jLongValue, j2, z2, z3, z4);
    }

    public static Pair LiL1(Timeline timeline, iILLL1 iilll1, boolean z, int i, boolean z2, Timeline.Window window, Timeline.Period period) {
        Pair<Object, Long> periodPosition;
        Timeline timeline2;
        Object objLiil1L1l;
        Timeline timeline3 = iilll1.f25316IL1Iii;
        if (timeline.isEmpty()) {
            return null;
        }
        boolean zIsEmpty = timeline3.isEmpty();
        Timeline timeline4 = timeline3;
        if (zIsEmpty) {
            timeline4 = timeline;
        }
        try {
            periodPosition = timeline4.getPeriodPosition(window, period, iilll1.f25317ILil, iilll1.f25315I1I);
            timeline2 = timeline4;
        } catch (IndexOutOfBoundsException unused) {
        }
        if (timeline.equals(timeline2)) {
            return periodPosition;
        }
        if (timeline.getIndexOfPeriod(periodPosition.first) != -1) {
            return (timeline2.getPeriodByUid(periodPosition.first, period).isPlaceholder && timeline2.getWindow(period.windowIndex, window).firstPeriodIndex == timeline2.getIndexOfPeriod(periodPosition.first)) ? timeline.getPeriodPosition(window, period, timeline.getPeriodByUid(periodPosition.first, period).windowIndex, iilll1.f25315I1I) : periodPosition;
        }
        if (z && (objLiil1L1l = Liil1L1l(window, period, i, z2, periodPosition.first, timeline2, timeline)) != null) {
            return timeline.getPeriodPosition(window, period, timeline.getPeriodByUid(objLiil1L1l, period).windowIndex, -9223372036854775807L);
        }
        return null;
    }

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public static boolean m4559ill(LII lii, Timeline.Period period) {
        MediaSource.MediaPeriodId mediaPeriodId = lii.f25348ILil;
        Timeline timeline = lii.f25346IL1Iii;
        return timeline.isEmpty() || timeline.getPeriodByUid(mediaPeriodId.periodUid, period).isPlaceholder;
    }

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public static void m4560lIIiIlL(Timeline timeline, IL il2, Timeline.Window window, Timeline.Period period) {
        int i = timeline.getWindow(timeline.getPeriodByUid(il2.f5037LlIl, period).windowIndex, window).lastPeriodIndex;
        Object obj = timeline.getPeriod(i, period, true).uid;
        long j = period.durationUs;
        il2.ILil(i, j != -9223372036854775807L ? j - 1 : Long.MAX_VALUE, obj);
    }

    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public static boolean m4561i11LL(IL il2, Timeline timeline, Timeline timeline2, int i, boolean z, Timeline.Window window, Timeline.Period period) {
        Object obj = il2.f5037LlIl;
        if (obj == null) {
            Pair pairLiL1 = LiL1(timeline, new iILLL1(il2.f5038ill.getTimeline(), il2.f5038ill.getMediaItemIndex(), il2.f5038ill.getPositionMs() == Long.MIN_VALUE ? -9223372036854775807L : Util.msToUs(il2.f5038ill.getPositionMs())), false, i, z, window, period);
            if (pairLiL1 == null) {
                return false;
            }
            il2.ILil(timeline.getIndexOfPeriod(pairLiL1.first), ((Long) pairLiL1.second).longValue(), pairLiL1.first);
            if (il2.f5038ill.getPositionMs() == Long.MIN_VALUE) {
                m4560lIIiIlL(timeline, il2, window, period);
            }
            return true;
        }
        int indexOfPeriod = timeline.getIndexOfPeriod(obj);
        if (indexOfPeriod == -1) {
            return false;
        }
        if (il2.f5038ill.getPositionMs() == Long.MIN_VALUE) {
            m4560lIIiIlL(timeline, il2, window, period);
            return true;
        }
        il2.f5039 = indexOfPeriod;
        timeline2.getPeriodByUid(il2.f5037LlIl, period);
        if (period.isPlaceholder && timeline2.getWindow(period.windowIndex, window).firstPeriodIndex == timeline2.getIndexOfPeriod(il2.f5037LlIl)) {
            Pair<Object, Long> periodPosition = timeline.getPeriodPosition(window, period, timeline.getPeriodByUid(il2.f5037LlIl, period).windowIndex, il2.f5036L11 + period.getPositionInWindowUs());
            il2.ILil(timeline.getIndexOfPeriod(periodPosition.first), ((Long) periodPosition.second).longValue(), periodPosition.first);
        }
        return true;
    }

    public final void I1(int i, int i2, ShuffleOrder shuffleOrder) throws Throwable {
        this.f25306l1Lll.incrementPendingOperationAcks(1);
        LL1IL(this.f5019iILilI.m47031(i, i2, shuffleOrder), false);
    }

    /* JADX INFO: renamed from: I11II丨i, reason: contains not printable characters */
    public final void m4562I11IIi(ShuffleOrder shuffleOrder) throws Throwable {
        this.f25306l1Lll.incrementPendingOperationAcks(1);
        LL1IL(this.f5019iILilI.LL1IL(shuffleOrder), false);
    }

    public Looper I11L() {
        return this.f5010ILLIi;
    }

    public final long I11li1() {
        Liil1L1l liil1L1lM5494llL1ii = this.f5020iiIIi11.m5494llL1ii();
        if (liil1L1lM5494llL1ii == null) {
            return 0L;
        }
        long jM4676Ll1 = liil1L1lM5494llL1ii.m4676Ll1();
        if (!liil1L1lM5494llL1ii.f5092IL) {
            return jM4676Ll1;
        }
        int i = 0;
        while (true) {
            Renderer[] rendererArr = this.f5022ill;
            if (i >= rendererArr.length) {
                return jM4676Ll1;
            }
            if (m4557IIi(rendererArr[i]) && this.f5022ill[i].getStream() == liil1L1lM5494llL1ii.f25359I1I[i]) {
                long readingPositionUs = this.f5022ill[i].getReadingPositionUs();
                if (readingPositionUs == Long.MIN_VALUE) {
                    return Long.MIN_VALUE;
                }
                jM4676Ll1 = Math.max(readingPositionUs, jM4676Ll1);
            }
            i++;
        }
    }

    public final void I1IILIIL() {
        Liil1L1l liil1L1lLlLI1 = this.f5020iiIIi11.LlLI1();
        this.f5025lIIiIlL = liil1L1lLlLI1 != null && liil1L1lLlLI1.f5098lLi1LL.f5416IiL && this.f25305ill1LI1l;
    }

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final void m4563I1L11L() throws ExoPlaybackException {
        Liil1L1l liil1L1lM5494llL1ii = this.f5020iiIIi11.m5494llL1ii();
        if (liil1L1lM5494llL1ii == null || this.f5020iiIIi11.LlLI1() == liil1L1lM5494llL1ii || liil1L1lM5494llL1ii.f5096iILLL1 || !L1iI1()) {
            return;
        }
        m4580Ll1();
    }

    public void IIi1II(int i) {
        this.f5016iI1iI.obtainMessage(11, i, 0).sendToTarget();
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x0079, code lost:
    
        r3 = null;
     */
    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m4564IIiI(long r9, long r11) {
        /*
            Method dump skipped, instruction units count: 253
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.ExoPlayerImplInternal.m4564IIiI(long, long):void");
    }

    /* JADX INFO: renamed from: IL11L丨, reason: contains not printable characters */
    public final void m4565IL11L(SeekParameters seekParameters) {
        this.f25295L1iI1 = seekParameters;
    }

    public final void ILL(int i, boolean z) throws ExoPlaybackException {
        Renderer renderer = this.f5022ill[i];
        if (m4557IIi(renderer)) {
            return;
        }
        Liil1L1l liil1L1lM5494llL1ii = this.f5020iiIIi11.m5494llL1ii();
        boolean z2 = liil1L1lM5494llL1ii == this.f5020iiIIi11.LlLI1();
        TrackSelectorResult trackSelectorResultLil = liil1L1lM5494llL1ii.Lil();
        RendererConfiguration rendererConfiguration = trackSelectorResultLil.rendererConfigurations[i];
        Format[] formatArrIIi1 = iIi1(trackSelectorResultLil.selections[i]);
        boolean z3 = lI11lLL() && this.f25307lL.f25349Ilil == 3;
        boolean z4 = !z && z3;
        this.f5018iI1LI++;
        this.f5033.add(renderer);
        renderer.enable(rendererConfiguration, formatArrIIi1, liil1L1lM5494llL1ii.f25359I1I[i], this.f5024iILiiLl, z4, z2, liil1L1lM5494llL1ii.m4680lIiI(), liil1L1lM5494llL1ii.m4676Ll1());
        renderer.handleMessage(11, new IL1Iii());
        this.f5013LIl.ILil(renderer);
        if (z3) {
            renderer.start();
        }
    }

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final void m4566ILLIi() throws Throwable {
        LL1IL(this.f5019iILilI.m4694L11I(), true);
    }

    public final void Ilil(ILil iLil, int i) throws Throwable {
        this.f25306l1Lll.incrementPendingOperationAcks(1);
        MediaSourceList mediaSourceList = this.f5019iILilI;
        if (i == -1) {
            i = mediaSourceList.m4698llL1ii();
        }
        LL1IL(mediaSourceList.m4699lLi1LL(i, iLil.f25313IL1Iii, iLil.f25314ILil), false);
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public final void m4568I() {
        this.f25306l1Lll.incrementPendingOperationAcks(1);
        l1Lll(false, false, false, true);
        this.f5027lliiI1.onPrepared();
        m4575LL(this.f25307lL.f25346IL1Iii.isEmpty() ? 4 : 2);
        this.f5019iILilI.m4701lL(this.f25299LLL.getTransferListener());
        this.f5016iI1iI.sendEmptyMessage(2);
    }

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final void m4570L11() {
        this.f25306l1Lll.setPlaybackInfo(this.f25307lL);
        if (this.f25306l1Lll.hasPendingChange) {
            this.f5011I.onPlaybackInfoUpdate(this.f25306l1Lll);
            this.f25306l1Lll = new PlaybackInfoUpdate(this.f25307lL);
        }
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final void m4571L111(MediaPeriod mediaPeriod) throws ExoPlaybackException {
        if (this.f5020iiIIi11.m5497lL(mediaPeriod)) {
            Liil1L1l liil1L1lM5496il = this.f5020iiIIi11.m5496il();
            liil1L1lM5496il.LlLI1(this.f5013LIl.getPlaybackParameters().speed, this.f25307lL.f25346IL1Iii);
            m4574LLil(liil1L1lM5496il.m4673ILl(), liil1L1lM5496il.Lil());
            if (liil1L1lM5496il == this.f5020iiIIi11.LlLI1()) {
                ill1LI1l(liil1L1lM5496il.f5098lLi1LL.f25805ILil);
                m4580Ll1();
                LII lii = this.f25307lL;
                MediaSource.MediaPeriodId mediaPeriodId = lii.f25348ILil;
                long j = liil1L1lM5496il.f5098lLi1LL.f25805ILil;
                this.f25307lL = llI(mediaPeriodId, j, lii.f25345I1I, j, false, 5);
            }
            m4628();
        }
    }

    public final boolean L1iI1() throws ExoPlaybackException {
        Liil1L1l liil1L1lM5494llL1ii = this.f5020iiIIi11.m5494llL1ii();
        TrackSelectorResult trackSelectorResultLil = liil1L1lM5494llL1ii.Lil();
        int i = 0;
        boolean z = false;
        while (true) {
            Renderer[] rendererArr = this.f5022ill;
            if (i >= rendererArr.length) {
                return !z;
            }
            Renderer renderer = rendererArr[i];
            if (m4557IIi(renderer)) {
                boolean z2 = renderer.getStream() != liil1L1lM5494llL1ii.f25359I1I[i];
                if (!trackSelectorResultLil.isRendererEnabled(i) || z2) {
                    if (!renderer.isCurrentStreamFinal()) {
                        renderer.replaceStream(iIi1(trackSelectorResultLil.selections[i]), liil1L1lM5494llL1ii.f25359I1I[i], liil1L1lM5494llL1ii.m4680lIiI(), liil1L1lM5494llL1ii.m4676Ll1());
                    } else if (renderer.isEnded()) {
                        m4582L11I(renderer);
                    } else {
                        z = true;
                    }
                }
            }
            i++;
        }
    }

    public void L1ii1(boolean z) {
        this.f5016iI1iI.obtainMessage(12, z ? 1 : 0, 0).sendToTarget();
    }

    public void L1li1(SeekParameters seekParameters) {
        this.f5016iI1iI.obtainMessage(5, seekParameters).sendToTarget();
    }

    public final void LIlLi(long j) {
        for (Renderer renderer : this.f5022ill) {
            if (renderer.getStream() != null) {
                lI1I1(renderer, j);
            }
        }
    }

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public final void m4572LIl() {
        for (Liil1L1l liil1L1lLlLI1 = this.f5020iiIIi11.LlLI1(); liil1L1lLlLI1 != null; liil1L1lLlLI1 = liil1L1lLlLI1.m4684il()) {
            for (ExoTrackSelection exoTrackSelection : liil1L1lLlLI1.Lil().selections) {
                if (exoTrackSelection != null) {
                    exoTrackSelection.onRebuffer();
                }
            }
        }
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public final boolean m4573LIll() {
        Liil1L1l liil1L1lLlLI1 = this.f5020iiIIi11.LlLI1();
        long j = liil1L1lLlLI1.f5098lLi1LL.f25806Ilil;
        if (liil1L1lLlLI1.f5092IL) {
            return j == -9223372036854775807L || this.f25307lL.f25352iIi1 < j || !lI11lLL();
        }
        return false;
    }

    public final void LL(long j, long j2) {
        this.f5016iI1iI.removeMessages(2);
        this.f5016iI1iI.sendEmptyMessageAtTime(2, j + j2);
    }

    public final void LL1IL(Timeline timeline, boolean z) throws Throwable {
        int i;
        MediaSource.MediaPeriodId mediaPeriodId;
        long j;
        Timeline timeline2;
        long j2;
        boolean z2;
        Timeline timeline3;
        long j3;
        int i2;
        Timeline timeline4;
        lLi1LL lli1llLI11 = LI11(timeline, this.f25307lL, this.f50291, this.f5020iiIIi11, this.f25296LI11, this.f25300LiL1, this.f5028li11, this.f25304iIilII1);
        MediaSource.MediaPeriodId mediaPeriodId2 = lli1llLI11.f25319IL1Iii;
        long j4 = lli1llLI11.f25318I1I;
        boolean z3 = lli1llLI11.f5040IL;
        long jM4596iILiiLl = lli1llLI11.f25320ILil;
        int i3 = 1;
        boolean z4 = (this.f25307lL.f25348ILil.equals(mediaPeriodId2) && jM4596iILiiLl == this.f25307lL.f25352iIi1) ? false : true;
        Timeline timeline5 = null;
        try {
            if (lli1llLI11.f25321Ilil) {
                if (this.f25307lL.f25349Ilil != 1) {
                    m4575LL(4);
                }
                l1Lll(false, false, false, true);
            }
            try {
                if (z4) {
                    timeline3 = timeline;
                    i3 = -1;
                    i = 4;
                    if (!timeline3.isEmpty()) {
                        for (Liil1L1l liil1L1lLlLI1 = this.f5020iiIIi11.LlLI1(); liil1L1lLlLI1 != null; liil1L1lLlLI1 = liil1L1lLlLI1.m4684il()) {
                            if (liil1L1lLlLI1.f5098lLi1LL.f25804IL1Iii.equals(mediaPeriodId2)) {
                                liil1L1lLlLI1.f5098lLi1LL = this.f5020iiIIi11.m5493lIlii(timeline3, liil1L1lLlLI1.f5098lLi1LL);
                                liil1L1lLlLI1.m4678LlLLL();
                            }
                        }
                        jM4596iILiiLl = m4596iILiiLl(mediaPeriodId2, jM4596iILiiLl, z3);
                    }
                } else {
                    try {
                        try {
                            i = 4;
                            try {
                                i3 = -1;
                            } catch (Throwable th) {
                                th = th;
                                timeline5 = timeline;
                                i3 = -1;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            timeline5 = timeline;
                            i3 = -1;
                            i = 4;
                        }
                        try {
                            timeline3 = timeline;
                            if (!this.f5020iiIIi11.m5500LLlI1(timeline, this.f5024iILiiLl, I11li1())) {
                                m4587iI1LI(false);
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            timeline5 = timeline;
                            mediaPeriodId = mediaPeriodId2;
                            j = j4;
                            timeline2 = timeline5;
                            LII lii = this.f25307lL;
                            Timeline timeline6 = lii.f25346IL1Iii;
                            MediaSource.MediaPeriodId mediaPeriodId3 = lii.f25348ILil;
                            Timeline timeline7 = timeline2;
                            m4626l1L(timeline7, mediaPeriodId, timeline6, mediaPeriodId3, lli1llLI11.f5041lLi1LL ? jM4596iILiiLl : -9223372036854775807L);
                            if (z4 || j != this.f25307lL.f25345I1I) {
                                LII lii2 = this.f25307lL;
                                Object obj = lii2.f25348ILil.periodUid;
                                Timeline timeline8 = lii2.f25346IL1Iii;
                                if (!z4 || !z || timeline8.isEmpty() || timeline8.getPeriodByUid(obj, this.f25304iIilII1).isPlaceholder) {
                                    j2 = j;
                                    z2 = false;
                                } else {
                                    j2 = j;
                                    z2 = true;
                                }
                                this.f25307lL = llI(mediaPeriodId, jM4596iILiiLl, j2, this.f25307lL.f5079IL, z2, timeline7.getIndexOfPeriod(obj) == i3 ? i : 3);
                            }
                            I1IILIIL();
                            m4586iIl1il(timeline7, this.f25307lL.f25346IL1Iii);
                            this.f25307lL = this.f25307lL.m4672il(timeline7);
                            if (!timeline7.isEmpty()) {
                                this.f50291 = null;
                            }
                            m4600lIII(false);
                            throw th;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        timeline5 = timeline;
                        i3 = -1;
                        i = 4;
                    }
                }
                LII lii3 = this.f25307lL;
                m4626l1L(timeline3, mediaPeriodId2, lii3.f25346IL1Iii, lii3.f25348ILil, lli1llLI11.f5041lLi1LL ? jM4596iILiiLl : -9223372036854775807L);
                if (z4 || j4 != this.f25307lL.f25345I1I) {
                    LII lii4 = this.f25307lL;
                    Object obj2 = lii4.f25348ILil.periodUid;
                    Timeline timeline9 = lii4.f25346IL1Iii;
                    boolean z5 = z4 && z && !timeline9.isEmpty() && !timeline9.getPeriodByUid(obj2, this.f25304iIilII1).isPlaceholder;
                    long j5 = this.f25307lL.f5079IL;
                    if (timeline3.getIndexOfPeriod(obj2) == i3) {
                        j3 = j4;
                        i2 = i;
                    } else {
                        j3 = j4;
                        i2 = 3;
                    }
                    timeline4 = timeline3;
                    this.f25307lL = llI(mediaPeriodId2, jM4596iILiiLl, j3, j5, z5, i2);
                } else {
                    timeline4 = timeline3;
                }
                I1IILIIL();
                m4586iIl1il(timeline4, this.f25307lL.f25346IL1Iii);
                this.f25307lL = this.f25307lL.m4672il(timeline4);
                if (!timeline4.isEmpty()) {
                    this.f50291 = null;
                }
                m4600lIII(false);
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (Throwable th6) {
            th = th6;
            i3 = -1;
            i = 4;
            mediaPeriodId = mediaPeriodId2;
            j = j4;
            timeline2 = timeline;
        }
    }

    /* JADX INFO: renamed from: LLi丨l, reason: contains not printable characters */
    public final void m4574LLil(TrackGroupArray trackGroupArray, TrackSelectorResult trackSelectorResult) {
        this.f5027lliiI1.onTracksSelected(this.f5022ill, trackGroupArray, trackSelectorResult.selections);
    }

    /* JADX INFO: renamed from: LL丨, reason: contains not printable characters */
    public final void m4575LL(int i) {
        LII lii = this.f25307lL;
        if (lii.f25349Ilil != i) {
            this.f25307lL = lii.m4668IiL(i);
        }
    }

    public final void Li1l(boolean z) throws ExoPlaybackException {
        this.f25300LiL1 = z;
        if (!this.f5020iiIIi11.llI(this.f25307lL.f25346IL1Iii, z)) {
            m4587iI1LI(true);
        }
        m4600lIII(false);
    }

    /* JADX INFO: renamed from: Li1丨IL1, reason: contains not printable characters */
    public void m4576Li1IL1(PlaybackParameters playbackParameters) {
        this.f5016iI1iI.obtainMessage(4, playbackParameters).sendToTarget();
    }

    public void Lil(long j) {
        this.f25297LII = j;
    }

    public void Ll1() {
        this.f5016iI1iI.obtainMessage(6).sendToTarget();
    }

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final boolean m4577LlIl(long j, long j2) {
        if (this.f5023i1I1I1l && this.f25298LL) {
            return false;
        }
        LL(j, j2);
        return true;
    }

    public void LlLI1(boolean z) {
        this.f5016iI1iI.obtainMessage(24, z ? 1 : 0, 0).sendToTarget();
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public void m4578LlLiLL() {
        this.f5016iI1iI.obtainMessage(0).sendToTarget();
    }

    public final void Lli() throws ExoPlaybackException {
        Liil1L1l liil1L1lLlLI1 = this.f5020iiIIi11.LlLI1();
        if (liil1L1lLlLI1 == null) {
            return;
        }
        long discontinuity = liil1L1lLlLI1.f5092IL ? liil1L1lLlLI1.f25360IL1Iii.readDiscontinuity() : -9223372036854775807L;
        if (discontinuity != -9223372036854775807L) {
            ill1LI1l(discontinuity);
            if (discontinuity != this.f25307lL.f25352iIi1) {
                LII lii = this.f25307lL;
                long j = discontinuity;
                this.f25307lL = llI(lii.f25348ILil, j, lii.f25345I1I, j, true, 5);
            }
        } else {
            long jM4543iILLL1 = this.f5013LIl.m4543iILLL1(liil1L1lLlLI1 != this.f5020iiIIi11.m5494llL1ii());
            this.f5024iILiiLl = jM4543iILLL1;
            long jM4686l = liil1L1lLlLI1.m4686l(jM4543iILLL1);
            m4564IIiI(this.f25307lL.f25352iIi1, jM4686l);
            this.f25307lL.f25352iIi1 = jM4686l;
        }
        this.f25307lL.f5086llL1ii = this.f5020iiIIi11.m5496il().m4677L11I();
        this.f25307lL.f5085lIlii = llliI();
        LII lii2 = this.f25307lL;
        if (lii2.f5081Ll1 && lii2.f25349Ilil == 3 && m4579LllI11(lii2.f25346IL1Iii, lii2.f25348ILil) && this.f25307lL.f5078ILl.speed == 1.0f) {
            float adjustedPlaybackSpeed = this.f25292I1.getAdjustedPlaybackSpeed(m4601lIlii(), llliI());
            if (this.f5013LIl.getPlaybackParameters().speed != adjustedPlaybackSpeed) {
                this.f5013LIl.setPlaybackParameters(this.f25307lL.f5078ILl.withSpeed(adjustedPlaybackSpeed));
                m4625LLlI1(this.f25307lL.f5078ILl, this.f5013LIl.getPlaybackParameters().speed, false, false);
            }
        }
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final void m4580Ll1() throws ExoPlaybackException {
        m4599lIiI(new boolean[this.f5022ill.length]);
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public final boolean m4581L1l() {
        Liil1L1l liil1L1lM5494llL1ii = this.f5020iiIIi11.m5494llL1ii();
        if (!liil1L1lM5494llL1ii.f5092IL) {
            return false;
        }
        int i = 0;
        while (true) {
            Renderer[] rendererArr = this.f5022ill;
            if (i >= rendererArr.length) {
                return true;
            }
            Renderer renderer = rendererArr[i];
            SampleStream sampleStream = liil1L1lM5494llL1ii.f25359I1I[i];
            if (renderer.getStream() != sampleStream || (sampleStream != null && !renderer.hasReadStreamToEnd() && !m4598l1IIi1(renderer, liil1L1lM5494llL1ii))) {
                break;
            }
            i++;
        }
        return false;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) throws Throwable {
        int i;
        Liil1L1l liil1L1lM5494llL1ii;
        try {
            switch (message.what) {
                case 0:
                    m4568I();
                    break;
                case 1:
                    m4619ili(message.arg1 != 0, message.arg2, true, 1);
                    break;
                case 2:
                    m4618il();
                    break;
                case 3:
                    m46071((iILLL1) message.obj);
                    break;
                case 4:
                    m4594iliiL((PlaybackParameters) message.obj);
                    break;
                case 5:
                    m4565IL11L((SeekParameters) message.obj);
                    break;
                case 6:
                    LIiiILi(false, true);
                    break;
                case 7:
                    m4589iILilI();
                    return true;
                case 8:
                    m4571L111((MediaPeriod) message.obj);
                    break;
                case 9:
                    m46271((MediaPeriod) message.obj);
                    break;
                case 10:
                    lL();
                    break;
                case 11:
                    m4614i(message.arg1);
                    break;
                case 12:
                    Li1l(message.arg1 != 0);
                    break;
                case 13:
                    m4612IillIi(message.arg1 != 0, (AtomicBoolean) message.obj);
                    break;
                case 14:
                    m4603l((PlayerMessage) message.obj);
                    break;
                case 15:
                    LII((PlayerMessage) message.obj);
                    break;
                case 16:
                    m4624((PlaybackParameters) message.obj, false);
                    break;
                case 17:
                    m4592iil1((ILil) message.obj);
                    break;
                case 18:
                    Ilil((ILil) message.obj, message.arg1);
                    break;
                case 19:
                    m4606li11((I1I) message.obj);
                    break;
                case 20:
                    I1(message.arg1, message.arg2, (ShuffleOrder) message.obj);
                    break;
                case 21:
                    m4562I11IIi((ShuffleOrder) message.obj);
                    break;
                case 22:
                    m4566ILLIi();
                    break;
                case 23:
                    m4584iI1L1Ll(message.arg1 != 0);
                    break;
                case 24:
                    m4610ILI(message.arg1 == 1);
                    break;
                case 25:
                    m4588iILLL1();
                    break;
                default:
                    return false;
            }
        } catch (ExoPlaybackException e) {
            e = e;
            if (e.type == 1 && (liil1L1lM5494llL1ii = this.f5020iiIIi11.m5494llL1ii()) != null) {
                e = e.copyWithMediaPeriodId(liil1L1lM5494llL1ii.f5098lLi1LL.f25804IL1Iii);
            }
            if (e.isRecoverable && this.f50301iIl == null) {
                Log.w("ExoPlayerImplInternal", "Recoverable renderer error", e);
                this.f50301iIl = e;
                HandlerWrapper handlerWrapper = this.f5016iI1iI;
                handlerWrapper.sendMessageAtFrontOfQueue(handlerWrapper.obtainMessage(25, e));
            } else {
                ExoPlaybackException exoPlaybackException = this.f50301iIl;
                if (exoPlaybackException != null) {
                    exoPlaybackException.addSuppressed(e);
                    e = this.f50301iIl;
                }
                Log.e("ExoPlayerImplInternal", "Playback error", e);
                LIiiILi(true, false);
                this.f25307lL = this.f25307lL.m4671lLi1LL(e);
            }
        } catch (ParserException e2) {
            int i2 = e2.dataType;
            if (i2 == 1) {
                i = e2.contentIsMalformed ? 3001 : 3003;
            } else {
                if (i2 == 4) {
                    i = e2.contentIsMalformed ? 3002 : 3004;
                }
                m4583LlLLL(e2, i);
            }
            i = i;
            m4583LlLLL(e2, i);
        } catch (DrmSession.DrmSessionException e3) {
            m4583LlLLL(e3, e3.errorCode);
        } catch (BehindLiveWindowException e4) {
            m4583LlLLL(e4, 1002);
        } catch (DataSourceException e5) {
            m4583LlLLL(e5, e5.reason);
        } catch (IOException e6) {
            m4583LlLLL(e6, 2000);
        } catch (RuntimeException e7) {
            ExoPlaybackException exoPlaybackExceptionCreateForUnexpected = ExoPlaybackException.createForUnexpected(e7, ((e7 instanceof IllegalStateException) || (e7 instanceof IllegalArgumentException)) ? 1004 : 1000);
            Log.e("ExoPlayerImplInternal", "Playback error", exoPlaybackExceptionCreateForUnexpected);
            LIiiILi(true, false);
            this.f25307lL = this.f25307lL.m4671lLi1LL(exoPlaybackExceptionCreateForUnexpected);
        }
        m4570L11();
        return true;
    }

    public final void i1() {
        for (Liil1L1l liil1L1lLlLI1 = this.f5020iiIIi11.LlLI1(); liil1L1lLlLI1 != null; liil1L1lLlLI1 = liil1L1lLlLI1.m4684il()) {
            for (ExoTrackSelection exoTrackSelection : liil1L1lLlLI1.Lil().selections) {
                if (exoTrackSelection != null) {
                    exoTrackSelection.onDiscontinuity();
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader.Callback
    /* JADX INFO: renamed from: iI, reason: merged with bridge method [inline-methods] */
    public void onContinueLoadingRequested(MediaPeriod mediaPeriod) {
        this.f5016iI1iI.obtainMessage(9, mediaPeriod).sendToTarget();
    }

    /* JADX INFO: renamed from: iI1L1丨Ll, reason: contains not printable characters */
    public final void m4584iI1L1Ll(boolean z) throws ExoPlaybackException {
        this.f25305ill1LI1l = z;
        I1IILIIL();
        if (!this.f5025lIIiIlL || this.f5020iiIIi11.m5494llL1ii() == this.f5020iiIIi11.LlLI1()) {
            return;
        }
        m4587iI1LI(true);
        m4600lIII(false);
    }

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final void m4585iI1iI() {
        Liil1L1l liil1L1lM5494llL1ii = this.f5020iiIIi11.m5494llL1ii();
        if (liil1L1lM5494llL1ii == null) {
            return;
        }
        int i = 0;
        if (liil1L1lM5494llL1ii.m4684il() != null && !this.f5025lIIiIlL) {
            if (m4581L1l()) {
                if (liil1L1lM5494llL1ii.m4684il().f5092IL || this.f5024iILiiLl >= liil1L1lM5494llL1ii.m4684il().m4680lIiI()) {
                    TrackSelectorResult trackSelectorResultLil = liil1L1lM5494llL1ii.Lil();
                    Liil1L1l liil1L1lI1I = this.f5020iiIIi11.I1I();
                    TrackSelectorResult trackSelectorResultLil2 = liil1L1lI1I.Lil();
                    if (liil1L1lI1I.f5092IL && liil1L1lI1I.f25360IL1Iii.readDiscontinuity() != -9223372036854775807L) {
                        LIlLi(liil1L1lI1I.m4680lIiI());
                        return;
                    }
                    for (int i2 = 0; i2 < this.f5022ill.length; i2++) {
                        boolean zIsRendererEnabled = trackSelectorResultLil.isRendererEnabled(i2);
                        boolean zIsRendererEnabled2 = trackSelectorResultLil2.isRendererEnabled(i2);
                        if (zIsRendererEnabled && !this.f5022ill[i2].isCurrentStreamFinal()) {
                            boolean z = this.f5012L11[i2].getTrackType() == -2;
                            RendererConfiguration rendererConfiguration = trackSelectorResultLil.rendererConfigurations[i2];
                            RendererConfiguration rendererConfiguration2 = trackSelectorResultLil2.rendererConfigurations[i2];
                            if (!zIsRendererEnabled2 || !rendererConfiguration2.equals(rendererConfiguration) || z) {
                                lI1I1(this.f5022ill[i2], liil1L1lI1I.m4680lIiI());
                            }
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (!liil1L1lM5494llL1ii.f5098lLi1LL.f5417L11I && !this.f5025lIIiIlL) {
            return;
        }
        while (true) {
            Renderer[] rendererArr = this.f5022ill;
            if (i >= rendererArr.length) {
                return;
            }
            Renderer renderer = rendererArr[i];
            SampleStream sampleStream = liil1L1lM5494llL1ii.f25359I1I[i];
            if (sampleStream != null && renderer.getStream() == sampleStream && renderer.hasReadStreamToEnd()) {
                long j = liil1L1lM5494llL1ii.f5098lLi1LL.f25806Ilil;
                lI1I1(renderer, (j == -9223372036854775807L || j == Long.MIN_VALUE) ? -9223372036854775807L : liil1L1lM5494llL1ii.m4676Ll1() + liil1L1lM5494llL1ii.f5098lLi1LL.f25806Ilil);
            }
            i++;
        }
    }

    public void iIilII1(int i, int i2, int i3, ShuffleOrder shuffleOrder) {
        this.f5016iI1iI.obtainMessage(19, new I1I(i, i2, i3, shuffleOrder)).sendToTarget();
    }

    public void iIlL1(List list, int i, long j, ShuffleOrder shuffleOrder) {
        this.f5016iI1iI.obtainMessage(17, new ILil(list, shuffleOrder, i, j, null)).sendToTarget();
    }

    public final long iIlLiL(Timeline timeline, Object obj, long j) {
        timeline.getWindow(timeline.getPeriodByUid(obj, this.f25304iIilII1).windowIndex, this.f5028li11);
        Timeline.Window window = this.f5028li11;
        if (window.windowStartTimeMs != -9223372036854775807L && window.isLive()) {
            Timeline.Window window2 = this.f5028li11;
            if (window2.isDynamic) {
                return Util.msToUs(window2.getCurrentUnixTimeMs() - this.f5028li11.windowStartTimeMs) - (j + this.f25304iIilII1.getPositionInWindowUs());
            }
        }
        return -9223372036854775807L;
    }

    /* JADX INFO: renamed from: iI丨1LI, reason: contains not printable characters */
    public final void m4587iI1LI(boolean z) throws ExoPlaybackException {
        MediaSource.MediaPeriodId mediaPeriodId = this.f5020iiIIi11.LlLI1().f5098lLi1LL.f25804IL1Iii;
        long jILI1Ll = ILI1Ll(mediaPeriodId, this.f25307lL.f25352iIi1, true, false);
        if (jILI1Ll != this.f25307lL.f25352iIi1) {
            LII lii = this.f25307lL;
            this.f25307lL = llI(mediaPeriodId, jILI1Ll, lii.f25345I1I, lii.f5079IL, z, 5);
        }
    }

    /* JADX INFO: renamed from: iLiLI丨, reason: contains not printable characters */
    public void m4590iLiLI(boolean z, int i) {
        this.f5016iI1iI.obtainMessage(1, z ? 1 : 0, i).sendToTarget();
    }

    /* JADX INFO: renamed from: iil1丨, reason: contains not printable characters */
    public final void m4592iil1(ILil iLil) throws Throwable {
        this.f25306l1Lll.incrementPendingOperationAcks(1);
        if (iLil.f25312I1I != -1) {
            this.f50291 = new iILLL1(new iIlL1(iLil.f25313IL1Iii, iLil.f25314ILil), iLil.f25312I1I, iLil.f5035IL);
        }
        LL1IL(this.f5019iILilI.m4697lIII(iLil.f25313IL1Iii, iLil.f25314ILil), false);
    }

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final void m4593ili11(boolean z) {
        for (Liil1L1l liil1L1lLlLI1 = this.f5020iiIIi11.LlLI1(); liil1L1lLlLI1 != null; liil1L1lLlLI1 = liil1L1lLlLI1.m4684il()) {
            for (ExoTrackSelection exoTrackSelection : liil1L1lLlLI1.Lil().selections) {
                if (exoTrackSelection != null) {
                    exoTrackSelection.onPlayWhenReadyChanged(z);
                }
            }
        }
    }

    public final void ill1LI1l(long j) throws ExoPlaybackException {
        Liil1L1l liil1L1lLlLI1 = this.f5020iiIIi11.LlLI1();
        long jM46871 = liil1L1lLlLI1 == null ? j + MediaPeriodQueue.INITIAL_RENDERER_POSITION_OFFSET_US : liil1L1lLlLI1.m46871(j);
        this.f5024iILiiLl = jM46871;
        this.f5013LIl.I1I(jM46871);
        for (Renderer renderer : this.f5022ill) {
            if (m4557IIi(renderer)) {
                renderer.resetPosition(this.f5024iILiiLl);
            }
        }
        i1();
    }

    /* JADX INFO: renamed from: il丨iiL丨, reason: contains not printable characters */
    public final void m4594iliiL(PlaybackParameters playbackParameters) throws ExoPlaybackException {
        this.f5013LIl.setPlaybackParameters(playbackParameters);
        m4624(this.f5013LIl.getPlaybackParameters(), true);
    }

    /* JADX INFO: renamed from: i丨1I1I1l, reason: contains not printable characters */
    public void m4595i1I1I1l(Timeline timeline, int i, long j) {
        this.f5016iI1iI.obtainMessage(3, new iILLL1(timeline, i, j)).sendToTarget();
    }

    /* JADX INFO: renamed from: i丨ILiiLl, reason: contains not printable characters */
    public final long m4596iILiiLl(MediaSource.MediaPeriodId mediaPeriodId, long j, boolean z) {
        return ILI1Ll(mediaPeriodId, j, this.f5020iiIIi11.LlLI1() != this.f5020iiIIi11.m5494llL1ii(), z);
    }

    /* JADX INFO: renamed from: i丨LI, reason: contains not printable characters */
    public final boolean m4597iLI(boolean z) {
        if (this.f5018iI1LI == 0) {
            return m4573LIll();
        }
        if (!z) {
            return false;
        }
        LII lii = this.f25307lL;
        if (!lii.f5083iILLL1) {
            return true;
        }
        long targetLiveOffsetUs = m4579LllI11(lii.f25346IL1Iii, this.f5020iiIIi11.LlLI1().f5098lLi1LL.f25804IL1Iii) ? this.f25292I1.getTargetLiveOffsetUs() : -9223372036854775807L;
        Liil1L1l liil1L1lM5496il = this.f5020iiIIi11.m5496il();
        return (liil1L1lM5496il.m4682llL1ii() && liil1L1lM5496il.f5098lLi1LL.f5417L11I) || (liil1L1lM5496il.f5098lLi1LL.f25804IL1Iii.isAd() && !liil1L1lM5496il.f5092IL) || this.f5027lliiI1.shouldStartPlayback(llliI(), this.f5013LIl.getPlaybackParameters().speed, this.f5032i11LL, targetLiveOffsetUs);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00a3 A[PHI: r4 r5 r7
  0x00a3: PHI (r4v3 com.google.android.exoplayer2.source.MediaSource$MediaPeriodId) = 
  (r4v2 com.google.android.exoplayer2.source.MediaSource$MediaPeriodId)
  (r4v8 com.google.android.exoplayer2.source.MediaSource$MediaPeriodId)
 binds: [B:30:0x0078, B:32:0x009d] A[DONT_GENERATE, DONT_INLINE]
  0x00a3: PHI (r5v2 long) = (r5v1 long), (r5v5 long) binds: [B:30:0x0078, B:32:0x009d] A[DONT_GENERATE, DONT_INLINE]
  0x00a3: PHI (r7v3 long) = (r7v2 long), (r7v5 long) binds: [B:30:0x0078, B:32:0x009d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void l1Lll(boolean r30, boolean r31, boolean r32, boolean r33) {
        /*
            Method dump skipped, instruction units count: 259
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.ExoPlayerImplInternal.l1Lll(boolean, boolean, boolean, boolean):void");
    }

    public final boolean lI11lLL() {
        LII lii = this.f25307lL;
        return lii.f5081Ll1 && lii.f5084lIiI == 0;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final void m4599lIiI(boolean[] zArr) throws ExoPlaybackException {
        Liil1L1l liil1L1lM5494llL1ii = this.f5020iiIIi11.m5494llL1ii();
        TrackSelectorResult trackSelectorResultLil = liil1L1lM5494llL1ii.Lil();
        for (int i = 0; i < this.f5022ill.length; i++) {
            if (!trackSelectorResultLil.isRendererEnabled(i) && this.f5033.remove(this.f5022ill[i])) {
                this.f5022ill[i].reset();
            }
        }
        for (int i2 = 0; i2 < this.f5022ill.length; i2++) {
            if (trackSelectorResultLil.isRendererEnabled(i2)) {
                ILL(i2, zArr[i2]);
            }
        }
        liil1L1lM5494llL1ii.f5096iILLL1 = true;
    }

    public final void lIlIl() {
        this.f5013LIl.m4544lLi1LL();
        for (Renderer renderer : this.f5022ill) {
            if (m4557IIi(renderer)) {
                m4567ILl(renderer);
            }
        }
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public final void m4600lIII(boolean z) {
        Liil1L1l liil1L1lM5496il = this.f5020iiIIi11.m5496il();
        MediaSource.MediaPeriodId mediaPeriodId = liil1L1lM5496il == null ? this.f25307lL.f25348ILil : liil1L1lM5496il.f5098lLi1LL.f25804IL1Iii;
        boolean zEquals = this.f25307lL.f25347ILL.equals(mediaPeriodId);
        if (!zEquals) {
            this.f25307lL = this.f25307lL.ILil(mediaPeriodId);
        }
        LII lii = this.f25307lL;
        lii.f5086llL1ii = liil1L1lM5496il == null ? lii.f25352iIi1 : liil1L1lM5496il.m4677L11I();
        this.f25307lL.f5085lIlii = llliI();
        if ((!zEquals || z) && liil1L1lM5496il != null && liil1L1lM5496il.f5092IL) {
            m4574LLil(liil1L1lM5496il.m4673ILl(), liil1L1lM5496il.Lil());
        }
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final long m4601lIlii() {
        LII lii = this.f25307lL;
        return iIlLiL(lii.f25346IL1Iii, lii.f25348ILil.periodUid, lii.f25352iIi1);
    }

    public final void lL() throws ExoPlaybackException {
        int i;
        float f = this.f5013LIl.getPlaybackParameters().speed;
        Liil1L1l liil1L1lM5494llL1ii = this.f5020iiIIi11.m5494llL1ii();
        boolean z = true;
        for (Liil1L1l liil1L1lLlLI1 = this.f5020iiIIi11.LlLI1(); liil1L1lLlLI1 != null && liil1L1lLlLI1.f5092IL; liil1L1lLlLI1 = liil1L1lLlLI1.m4684il()) {
            TrackSelectorResult trackSelectorResultM4685lL = liil1L1lLlLI1.m4685lL(f, this.f25307lL.f25346IL1Iii);
            if (!trackSelectorResultM4685lL.isEquivalent(liil1L1lLlLI1.Lil())) {
                if (z) {
                    Liil1L1l liil1L1lLlLI12 = this.f5020iiIIi11.LlLI1();
                    boolean zM5498l = this.f5020iiIIi11.m5498l(liil1L1lLlLI12);
                    boolean[] zArr = new boolean[this.f5022ill.length];
                    long jILil = liil1L1lLlLI12.ILil(trackSelectorResultM4685lL, this.f25307lL.f25352iIi1, zM5498l, zArr);
                    LII lii = this.f25307lL;
                    boolean z2 = (lii.f25349Ilil == 4 || jILil == lii.f25352iIi1) ? false : true;
                    LII lii2 = this.f25307lL;
                    i = 4;
                    this.f25307lL = llI(lii2.f25348ILil, jILil, lii2.f25345I1I, lii2.f5079IL, z2, 5);
                    if (z2) {
                        ill1LI1l(jILil);
                    }
                    boolean[] zArr2 = new boolean[this.f5022ill.length];
                    int i2 = 0;
                    while (true) {
                        Renderer[] rendererArr = this.f5022ill;
                        if (i2 >= rendererArr.length) {
                            break;
                        }
                        Renderer renderer = rendererArr[i2];
                        boolean zM4557IIi = m4557IIi(renderer);
                        zArr2[i2] = zM4557IIi;
                        SampleStream sampleStream = liil1L1lLlLI12.f25359I1I[i2];
                        if (zM4557IIi) {
                            if (sampleStream != renderer.getStream()) {
                                m4582L11I(renderer);
                            } else if (zArr[i2]) {
                                renderer.resetPosition(this.f5024iILiiLl);
                            }
                        }
                        i2++;
                    }
                    m4599lIiI(zArr2);
                } else {
                    i = 4;
                    this.f5020iiIIi11.m5498l(liil1L1lLlLI1);
                    if (liil1L1lLlLI1.f5092IL) {
                        liil1L1lLlLI1.IL1Iii(trackSelectorResultM4685lL, Math.max(liil1L1lLlLI1.f5098lLi1LL.f25805ILil, liil1L1lLlLI1.m4686l(this.f5024iILiiLl)), false);
                    }
                }
                m4600lIII(true);
                if (this.f25307lL.f25349Ilil != i) {
                    m4628();
                    Lli();
                    this.f5016iI1iI.sendEmptyMessage(2);
                    return;
                }
                return;
            }
            if (liil1L1lLlLI1 == liil1L1lM5494llL1ii) {
                z = false;
            }
        }
    }

    public void lLIL1(boolean z) {
        this.f5016iI1iI.obtainMessage(23, z ? 1 : 0, 0).sendToTarget();
    }

    public final LII llI(MediaSource.MediaPeriodId mediaPeriodId, long j, long j2, long j3, boolean z, int i) {
        List list;
        TrackGroupArray trackGroupArray;
        TrackSelectorResult trackSelectorResult;
        this.f5026l = (!this.f5026l && j == this.f25307lL.f25352iIi1 && mediaPeriodId.equals(this.f25307lL.f25348ILil)) ? false : true;
        I1IILIIL();
        LII lii = this.f25307lL;
        TrackGroupArray trackGroupArray2 = lii.f5080IiL;
        TrackSelectorResult trackSelectorResult2 = lii.f5082L11I;
        List listOf = lii.f5088il;
        if (this.f5019iILilI.iIi1()) {
            Liil1L1l liil1L1lLlLI1 = this.f5020iiIIi11.LlLI1();
            TrackGroupArray trackGroupArrayM4673ILl = liil1L1lLlLI1 == null ? TrackGroupArray.EMPTY : liil1L1lLlLI1.m4673ILl();
            TrackSelectorResult trackSelectorResultLil = liil1L1lLlLI1 == null ? this.f5009IIiI : liil1L1lLlLI1.Lil();
            ImmutableList immutableListM4602llL1ii = m4602llL1ii(trackSelectorResultLil.selections);
            if (liil1L1lLlLI1 != null) {
                i1I1I1l i1i1i1l = liil1L1lLlLI1.f5098lLi1LL;
                if (i1i1i1l.f25803I1I != j2) {
                    liil1L1lLlLI1.f5098lLi1LL = i1i1i1l.IL1Iii(j2);
                }
            }
            trackGroupArray = trackGroupArrayM4673ILl;
            trackSelectorResult = trackSelectorResultLil;
            list = immutableListM4602llL1ii;
        } else {
            if (!mediaPeriodId.equals(this.f25307lL.f25348ILil)) {
                trackGroupArray2 = TrackGroupArray.EMPTY;
                trackSelectorResult2 = this.f5009IIiI;
                listOf = ImmutableList.of();
            }
            list = listOf;
            trackGroupArray = trackGroupArray2;
            trackSelectorResult = trackSelectorResult2;
        }
        if (z) {
            this.f25306l1Lll.setPositionDiscontinuity(i);
        }
        return this.f25307lL.I1I(mediaPeriodId, j, j2, j3, llliI(), trackGroupArray, trackSelectorResult, list);
    }

    public final long llliI() {
        return m4623l(this.f25307lL.f5086llL1ii);
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final ImmutableList m4602llL1ii(ExoTrackSelection[] exoTrackSelectionArr) {
        ImmutableList.IL1Iii iL1Iii = new ImmutableList.IL1Iii();
        boolean z = false;
        for (ExoTrackSelection exoTrackSelection : exoTrackSelectionArr) {
            if (exoTrackSelection != null) {
                Metadata metadata = exoTrackSelection.getFormat(0).metadata;
                if (metadata == null) {
                    iL1Iii.IL1Iii(new Metadata(new Metadata.Entry[0]));
                } else {
                    iL1Iii.IL1Iii(metadata);
                    z = true;
                }
            }
        }
        return z ? iL1Iii.Ilil() : ImmutableList.of();
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m4604lLi1LL(int i, List list, ShuffleOrder shuffleOrder) {
        this.f5016iI1iI.obtainMessage(18, i, 0, new ILil(list, shuffleOrder, -1, -9223372036854775807L, null)).sendToTarget();
    }

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final void m4605lliiI1() throws ExoPlaybackException {
        i1I1I1l i1i1i1lLil;
        this.f5020iiIIi11.llliI(this.f5024iILiiLl);
        if (this.f5020iiIIi11.LL1IL() && (i1i1i1lLil = this.f5020iiIIi11.Lil(this.f5024iILiiLl, this.f25307lL)) != null) {
            Liil1L1l liil1L1lM5490iILLL1 = this.f5020iiIIi11.m5490iILLL1(this.f5012L11, this.f5014LlIl, this.f5027lliiI1.getAllocator(), this.f5019iILilI, i1i1i1lLil, this.f5009IIiI);
            liil1L1lM5490iILLL1.f25360IL1Iii.prepare(this, i1i1i1lLil.f25805ILil);
            if (this.f5020iiIIi11.LlLI1() == liil1L1lM5490iILLL1) {
                ill1LI1l(i1i1i1lLil.f25805ILil);
            }
            m4600lIII(false);
        }
        if (!this.f5017iIl1il) {
            m4628();
        } else {
            this.f5017iIl1il = m4617iILLl();
            m4616iIIi1();
        }
    }

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final void m4606li11(I1I i1i) throws Throwable {
        this.f25306l1Lll.incrementPendingOperationAcks(1);
        LL1IL(this.f5019iILilI.I11li1(i1i.f25309IL1Iii, i1i.f25310ILil, i1i.f25308I1I, i1i.f5034IL), false);
    }

    @Override // com.google.android.exoplayer2.DefaultMediaClock.PlaybackParametersListener
    public void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {
        this.f5016iI1iI.obtainMessage(16, playbackParameters).sendToTarget();
    }

    @Override // com.google.android.exoplayer2.MediaSourceList.MediaSourceListInfoRefreshListener
    public void onPlaylistUpdateRequested() {
        this.f5016iI1iI.sendEmptyMessage(22);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod.Callback
    public void onPrepared(MediaPeriod mediaPeriod) {
        this.f5016iI1iI.obtainMessage(8, mediaPeriod).sendToTarget();
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelector.InvalidationListener
    public void onTrackSelectionsInvalidated() {
        this.f5016iI1iI.sendEmptyMessage(10);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:(8:(12:95|38|(1:46)(1:44)|47|48|92|49|(1:56)|57|58|59|60)(1:66)|97|78|79|35|80|59|60)|90|67|(1:69)(1:70)|71|72|(1:74)|75|99|76|77) */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x014d, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x014e, code lost:
    
        r2 = r4;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a1 A[Catch: all -> 0x00a4, TryCatch #2 {all -> 0x00a4, blocks: (B:22:0x0097, B:24:0x00a1, B:30:0x00ad, B:32:0x00b3, B:33:0x00b6, B:36:0x00be, B:40:0x00d0, B:44:0x00d8), top: B:94:0x0097 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00aa  */
    /* JADX INFO: renamed from: 丨1, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m46071(com.google.android.exoplayer2.ExoPlayerImplInternal.iILLL1 r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 347
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.ExoPlayerImplInternal.m46071(com.google.android.exoplayer2.ExoPlayerImplInternal$iI丨LLL1):void");
    }

    /* JADX INFO: renamed from: 丨ILI, reason: contains not printable characters */
    public final void m4610ILI(boolean z) {
        if (z == this.f5023i1I1I1l) {
            return;
        }
        this.f5023i1I1I1l = z;
        LII lii = this.f25307lL;
        int i = lii.f25349Ilil;
        if (z || i == 4 || i == 1) {
            this.f25307lL = lii.m4667IL(z);
        } else {
            this.f5016iI1iI.sendEmptyMessage(2);
        }
    }

    /* JADX INFO: renamed from: 丨IiIi, reason: contains not printable characters */
    public final void m4611IiIi(float f) {
        for (Liil1L1l liil1L1lLlLI1 = this.f5020iiIIi11.LlLI1(); liil1L1lLlLI1 != null; liil1L1lLlLI1 = liil1L1lLlLI1.m4684il()) {
            for (ExoTrackSelection exoTrackSelection : liil1L1lLlLI1.Lil().selections) {
                if (exoTrackSelection != null) {
                    exoTrackSelection.onPlaybackSpeed(f);
                }
            }
        }
    }

    /* JADX INFO: renamed from: 丨IillIi, reason: contains not printable characters */
    public final void m4612IillIi(boolean z, AtomicBoolean atomicBoolean) {
        if (this.f25301Liil1L1l != z) {
            this.f25301Liil1L1l = z;
            if (!z) {
                for (Renderer renderer : this.f5022ill) {
                    if (!m4557IIi(renderer) && this.f5033.remove(renderer)) {
                        renderer.reset();
                    }
                }
            }
        }
        if (atomicBoolean != null) {
            synchronized (this) {
                atomicBoolean.set(true);
                notifyAll();
            }
        }
    }

    /* JADX INFO: renamed from: 丨IlL1ll1, reason: contains not printable characters */
    public final void m4613IlL1ll1() throws ExoPlaybackException {
        if (this.f25307lL.f25346IL1Iii.isEmpty() || !this.f5019iILilI.iIi1()) {
            return;
        }
        m4605lliiI1();
        m4585iI1iI();
        m4563I1L11L();
        LLL();
    }

    /* JADX INFO: renamed from: 丨i, reason: contains not printable characters */
    public final void m4614i(int i) throws ExoPlaybackException {
        this.f25296LI11 = i;
        if (!this.f5020iiIIi11.m5499(this.f25307lL.f25346IL1Iii, i)) {
            m4587iI1LI(true);
        }
        m4600lIII(false);
    }

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public void m4615i11i(int i, int i2, ShuffleOrder shuffleOrder) {
        this.f5016iI1iI.obtainMessage(20, i, i2, shuffleOrder).sendToTarget();
    }

    /* JADX INFO: renamed from: 丨iI丨Ii丨1, reason: contains not printable characters */
    public final void m4616iIIi1() {
        Liil1L1l liil1L1lM5496il = this.f5020iiIIi11.m5496il();
        boolean z = this.f5017iIl1il || (liil1L1lM5496il != null && liil1L1lM5496il.f25360IL1Iii.isLoading());
        LII lii = this.f25307lL;
        if (z != lii.f5083iILLL1) {
            this.f25307lL = lii.IL1Iii(z);
        }
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public final boolean m4617iILLl() {
        Liil1L1l liil1L1lM5496il = this.f5020iiIIi11.m5496il();
        return (liil1L1lM5496il == null || liil1L1lM5496il.ILL() == Long.MIN_VALUE) ? false : true;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final void m4618il() throws ExoPlaybackException, IOException {
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        boolean zM4577LlIl;
        boolean z4;
        long jUptimeMillis = this.f5015LlLiLL.uptimeMillis();
        m4613IlL1ll1();
        int i2 = this.f25307lL.f25349Ilil;
        boolean z5 = true;
        if (i2 == 1 || i2 == 4) {
            this.f5016iI1iI.removeMessages(2);
            return;
        }
        Liil1L1l liil1L1lLlLI1 = this.f5020iiIIi11.LlLI1();
        if (liil1L1lLlLI1 == null) {
            LL(jUptimeMillis, 10L);
            return;
        }
        TraceUtil.beginSection("doSomeWork");
        Lli();
        if (liil1L1lLlLI1.f5092IL) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() * 1000;
            liil1L1lLlLI1.f25360IL1Iii.discardBuffer(this.f25307lL.f25352iIi1 - this.f25302i1, this.f5021ili11);
            z2 = true;
            z3 = true;
            int i3 = 0;
            while (true) {
                Renderer[] rendererArr = this.f5022ill;
                if (i3 >= rendererArr.length) {
                    break;
                }
                Renderer renderer = rendererArr[i3];
                if (m4557IIi(renderer)) {
                    z4 = z5;
                    renderer.render(this.f5024iILiiLl, jElapsedRealtime);
                    z2 = (z2 && renderer.isEnded()) ? z4 : false;
                    boolean z6 = liil1L1lLlLI1.f25359I1I[i3] != renderer.getStream() ? z4 : false;
                    boolean z7 = (z6 || ((z6 || !renderer.hasReadStreamToEnd()) ? false : z4) || renderer.isReady() || renderer.isEnded()) ? z4 : false;
                    z3 = (z3 && z7) ? z4 : false;
                    if (!z7) {
                        renderer.maybeThrowStreamError();
                    }
                } else {
                    z4 = z5;
                }
                i3++;
                z5 = z4;
            }
            z = z5;
        } else {
            z = true;
            liil1L1lLlLI1.f25360IL1Iii.maybeThrowPrepareError();
            z2 = true;
            z3 = true;
        }
        long j = liil1L1lLlLI1.f5098lLi1LL.f25806Ilil;
        boolean z8 = (z2 && liil1L1lLlLI1.f5092IL && (j == -9223372036854775807L || j <= this.f25307lL.f25352iIi1)) ? z : false;
        if (z8 && this.f5025lIIiIlL) {
            this.f5025lIIiIlL = false;
            m4619ili(false, this.f25307lL.f5084lIiI, false, 5);
        }
        if (z8 && liil1L1lLlLI1.f5098lLi1LL.f5417L11I) {
            m4575LL(4);
            lIlIl();
        } else if (this.f25307lL.f25349Ilil == 2 && m4597iLI(z3)) {
            m4575LL(3);
            this.f50301iIl = null;
            if (lI11lLL()) {
                IL1();
            }
        } else if (this.f25307lL.f25349Ilil == 3 && (this.f5018iI1LI != 0 ? !z3 : !m4573LIll())) {
            this.f5032i11LL = lI11lLL();
            m4575LL(2);
            if (this.f5032i11LL) {
                m4572LIl();
                this.f25292I1.notifyRebuffer();
            }
            lIlIl();
        }
        if (this.f25307lL.f25349Ilil == 2) {
            int i4 = 0;
            while (true) {
                Renderer[] rendererArr2 = this.f5022ill;
                if (i4 >= rendererArr2.length) {
                    break;
                }
                if (m4557IIi(rendererArr2[i4]) && this.f5022ill[i4].getStream() == liil1L1lLlLI1.f25359I1I[i4]) {
                    this.f5022ill[i4].maybeThrowStreamError();
                }
                i4++;
            }
            LII lii = this.f25307lL;
            if (!lii.f5083iILLL1 && lii.f5085lIlii < 500000 && m4617iILLl()) {
                throw new IllegalStateException("Playback stuck buffering and not loading");
            }
        }
        boolean z9 = this.f5023i1I1I1l;
        LII lii2 = this.f25307lL;
        if (z9 != lii2.f25350Lil) {
            this.f25307lL = lii2.m4667IL(z9);
        }
        if ((lI11lLL() && this.f25307lL.f25349Ilil == 3) || (i = this.f25307lL.f25349Ilil) == 2) {
            zM4577LlIl = m4577LlIl(jUptimeMillis, 10L) ^ z;
        } else {
            if (this.f5018iI1LI == 0 || i == 4) {
                this.f5016iI1iI.removeMessages(2);
            } else {
                LL(jUptimeMillis, 1000L);
            }
            zM4577LlIl = false;
        }
        LII lii3 = this.f25307lL;
        if (lii3.f25351LlLI1 != zM4577LlIl) {
            this.f25307lL = lii3.m4669L11I(zM4577LlIl);
        }
        this.f25298LL = false;
        TraceUtil.endSection();
    }

    /* JADX INFO: renamed from: 丨ili丨, reason: contains not printable characters */
    public final void m4619ili(boolean z, int i, boolean z2, int i2) throws ExoPlaybackException {
        this.f25306l1Lll.incrementPendingOperationAcks(z2 ? 1 : 0);
        this.f25306l1Lll.setPlayWhenReadyChangeReason(i2);
        this.f25307lL = this.f25307lL.Ilil(z, i);
        this.f5032i11LL = false;
        m4593ili11(z);
        if (!lI11lLL()) {
            lIlIl();
            Lli();
            return;
        }
        int i3 = this.f25307lL.f25349Ilil;
        if (i3 == 3) {
            IL1();
            this.f5016iI1iI.sendEmptyMessage(2);
        } else if (i3 == 2) {
            this.f5016iI1iI.sendEmptyMessage(2);
        }
    }

    /* JADX INFO: renamed from: 丨ll丨I11I, reason: contains not printable characters */
    public void m4622llI11I(ShuffleOrder shuffleOrder) {
        this.f5016iI1iI.obtainMessage(21, shuffleOrder).sendToTarget();
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public final long m4623l(long j) {
        Liil1L1l liil1L1lM5496il = this.f5020iiIIi11.m5496il();
        if (liil1L1lM5496il == null) {
            return 0L;
        }
        return Math.max(0L, j - liil1L1lM5496il.m4686l(this.f5024iILiiLl));
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public final void m4624(PlaybackParameters playbackParameters, boolean z) throws ExoPlaybackException {
        m4625LLlI1(playbackParameters, playbackParameters.speed, true, z);
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public final void m4625LLlI1(PlaybackParameters playbackParameters, float f, boolean z, boolean z2) throws ExoPlaybackException {
        if (z) {
            if (z2) {
                this.f25306l1Lll.incrementPendingOperationAcks(1);
            }
            this.f25307lL = this.f25307lL.m4670iILLL1(playbackParameters);
        }
        m4611IiIi(playbackParameters.speed);
        for (Renderer renderer : this.f5022ill) {
            if (renderer != null) {
                renderer.setPlaybackSpeed(f, playbackParameters.speed);
            }
        }
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public final void m46271(MediaPeriod mediaPeriod) {
        if (this.f5020iiIIi11.m5497lL(mediaPeriod)) {
            this.f5020iiIIi11.llliI(this.f5024iILiiLl);
            m4628();
        }
    }

    public static /* synthetic */ void ILil(ExoPlayerImplInternal exoPlayerImplInternal, PlayerMessage playerMessage) {
        exoPlayerImplInternal.getClass();
        try {
            exoPlayerImplInternal.m4569IiL(playerMessage);
        } catch (ExoPlaybackException e) {
            Log.e("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e);
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public static boolean m4557IIi(Renderer renderer) {
        if (renderer.getState() != 0) {
            return true;
        }
        return false;
    }

    public static Object Liil1L1l(Timeline.Window window, Timeline.Period period, int i, boolean z, Object obj, Timeline timeline, Timeline timeline2) {
        int indexOfPeriod = timeline.getIndexOfPeriod(obj);
        int periodCount = timeline.getPeriodCount();
        int i2 = 0;
        int nextPeriodIndex = indexOfPeriod;
        int indexOfPeriod2 = -1;
        while (i2 < periodCount && indexOfPeriod2 == -1) {
            Timeline.Window window2 = window;
            Timeline.Period period2 = period;
            int i3 = i;
            boolean z2 = z;
            Timeline timeline3 = timeline;
            nextPeriodIndex = timeline3.getNextPeriodIndex(nextPeriodIndex, period2, window2, i3, z2);
            if (nextPeriodIndex == -1) {
                break;
            }
            indexOfPeriod2 = timeline2.getIndexOfPeriod(timeline3.getUidOfPeriod(nextPeriodIndex));
            i2++;
            timeline = timeline3;
            period = period2;
            window = window2;
            i = i3;
            z = z2;
        }
        if (indexOfPeriod2 == -1) {
            return null;
        }
        return timeline2.getUidOfPeriod(indexOfPeriod2);
    }

    public final long ILI1Ll(MediaSource.MediaPeriodId mediaPeriodId, long j, boolean z, boolean z2) throws ExoPlaybackException {
        lIlIl();
        this.f5032i11LL = false;
        if (z2 || this.f25307lL.f25349Ilil == 3) {
            m4575LL(2);
        }
        Liil1L1l liil1L1lLlLI1 = this.f5020iiIIi11.LlLI1();
        Liil1L1l liil1L1lM4684il = liil1L1lLlLI1;
        while (liil1L1lM4684il != null && !mediaPeriodId.equals(liil1L1lM4684il.f5098lLi1LL.f25804IL1Iii)) {
            liil1L1lM4684il = liil1L1lM4684il.m4684il();
        }
        if (z || liil1L1lLlLI1 != liil1L1lM4684il || (liil1L1lM4684il != null && liil1L1lM4684il.m46871(j) < 0)) {
            for (Renderer renderer : this.f5022ill) {
                m4582L11I(renderer);
            }
            if (liil1L1lM4684il != null) {
                while (this.f5020iiIIi11.LlLI1() != liil1L1lM4684il) {
                    this.f5020iiIIi11.ILil();
                }
                this.f5020iiIIi11.m5498l(liil1L1lM4684il);
                liil1L1lM4684il.llliI(MediaPeriodQueue.INITIAL_RENDERER_POSITION_OFFSET_US);
                m4580Ll1();
            }
        }
        if (liil1L1lM4684il != null) {
            this.f5020iiIIi11.m5498l(liil1L1lM4684il);
            if (!liil1L1lM4684il.f5092IL) {
                liil1L1lM4684il.f5098lLi1LL = liil1L1lM4684il.f5098lLi1LL.ILil(j);
            } else if (liil1L1lM4684il.f25363Ilil) {
                j = liil1L1lM4684il.f25360IL1Iii.seekToUs(j);
                liil1L1lM4684il.f25360IL1Iii.discardBuffer(j - this.f25302i1, this.f5021ili11);
            }
            ill1LI1l(j);
            m4628();
        } else {
            this.f5020iiIIi11.m5495lLi1LL();
            ill1LI1l(j);
        }
        m4600lIII(false);
        this.f5016iI1iI.sendEmptyMessage(2);
        return j;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final void m4567ILl(Renderer renderer) {
        if (renderer.getState() == 2) {
            renderer.stop();
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final void m4569IiL(PlayerMessage playerMessage) {
        if (playerMessage.isCanceled()) {
            return;
        }
        try {
            playerMessage.getTarget().handleMessage(playerMessage.getType(), playerMessage.getPayload());
        } finally {
            playerMessage.markAsProcessed(true);
        }
    }

    public final void LII(final PlayerMessage playerMessage) {
        Looper looper = playerMessage.getLooper();
        if (!looper.getThread().isAlive()) {
            Log.w("TAG", "Trying to send message on a dead thread.");
            playerMessage.markAsProcessed(false);
        } else {
            this.f5015LlLiLL.createHandler(looper, null).post(new Runnable() { // from class: com.google.android.exoplayer2.I1IILIIL
                @Override // java.lang.Runnable
                public final void run() {
                    ExoPlayerImplInternal.ILil(this.f5047ill, playerMessage);
                }
            });
        }
    }

    /* JADX INFO: renamed from: Lll丨I11, reason: contains not printable characters */
    public final boolean m4579LllI11(Timeline timeline, MediaSource.MediaPeriodId mediaPeriodId) {
        if (!mediaPeriodId.isAd() && !timeline.isEmpty()) {
            timeline.getWindow(timeline.getPeriodByUid(mediaPeriodId.periodUid, this.f25304iIilII1).windowIndex, this.f5028li11);
            if (this.f5028li11.isLive()) {
                Timeline.Window window = this.f5028li11;
                if (window.isDynamic && window.windowStartTimeMs != -9223372036854775807L) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final void m4582L11I(Renderer renderer) {
        if (!m4557IIi(renderer)) {
            return;
        }
        this.f5013LIl.IL1Iii(renderer);
        m4567ILl(renderer);
        renderer.disable();
        this.f5018iI1LI--;
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public final void m4583LlLLL(IOException iOException, int i) {
        ExoPlaybackException exoPlaybackExceptionCreateForSource = ExoPlaybackException.createForSource(iOException, i);
        Liil1L1l liil1L1lLlLI1 = this.f5020iiIIi11.LlLI1();
        if (liil1L1lLlLI1 != null) {
            exoPlaybackExceptionCreateForSource = exoPlaybackExceptionCreateForSource.copyWithMediaPeriodId(liil1L1lLlLI1.f5098lLi1LL.f25804IL1Iii);
        }
        Log.e("ExoPlayerImplInternal", "Playback error", exoPlaybackExceptionCreateForSource);
        LIiiILi(false, false);
        this.f25307lL = this.f25307lL.m4671lLi1LL(exoPlaybackExceptionCreateForSource);
    }

    /* JADX INFO: renamed from: iIl1il丨, reason: contains not printable characters */
    public final void m4586iIl1il(Timeline timeline, Timeline timeline2) {
        if (timeline.isEmpty() && timeline2.isEmpty()) {
            return;
        }
        int size = this.f25303iI.size() - 1;
        while (size >= 0) {
            Timeline timeline3 = timeline;
            Timeline timeline4 = timeline2;
            if (!m4561i11LL((IL) this.f25303iI.get(size), timeline3, timeline4, this.f25296LI11, this.f25300LiL1, this.f5028li11, this.f25304iIilII1)) {
                ((IL) this.f25303iI.get(size)).f5038ill.markAsProcessed(false);
                this.f25303iI.remove(size);
            }
            size--;
            timeline = timeline3;
            timeline2 = timeline4;
        }
        Collections.sort(this.f25303iI);
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public final boolean m4598l1IIi1(Renderer renderer, Liil1L1l liil1L1l) {
        Liil1L1l liil1L1lM4684il = liil1L1l.m4684il();
        if (liil1L1l.f5098lLi1LL.f5419lLi1LL && liil1L1lM4684il.f5092IL) {
            if ((renderer instanceof TextRenderer) || renderer.getReadingPositionUs() >= liil1L1lM4684il.m4680lIiI()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void lI1I1(Renderer renderer, long j) {
        renderer.setCurrentStreamFinal();
        if (renderer instanceof TextRenderer) {
            ((TextRenderer) renderer).setFinalStreamEndPositionUs(j);
        }
    }

    /* JADX INFO: renamed from: l丨, reason: contains not printable characters */
    public final void m4603l(PlayerMessage playerMessage) {
        if (playerMessage.getPositionMs() == -9223372036854775807L) {
            m46081iIl(playerMessage);
            return;
        }
        if (this.f25307lL.f25346IL1Iii.isEmpty()) {
            this.f25303iI.add(new IL(playerMessage));
            return;
        }
        IL il2 = new IL(playerMessage);
        Timeline timeline = this.f25307lL.f25346IL1Iii;
        if (m4561i11LL(il2, timeline, timeline, this.f25296LI11, this.f25300LiL1, this.f5028li11, this.f25304iIilII1)) {
            this.f25303iI.add(il2);
            Collections.sort(this.f25303iI);
        } else {
            playerMessage.markAsProcessed(false);
        }
    }

    /* JADX INFO: renamed from: 丨1丨iIl, reason: contains not printable characters */
    public final void m46081iIl(PlayerMessage playerMessage) {
        if (playerMessage.getLooper() == this.f5010ILLIi) {
            m4569IiL(playerMessage);
            int i = this.f25307lL.f25349Ilil;
            if (i != 3 && i != 2) {
                return;
            }
            this.f5016iI1iI.sendEmptyMessage(2);
            return;
        }
        this.f5016iI1iI.obtainMessage(15, playerMessage).sendToTarget();
    }

    /* JADX INFO: renamed from: 丨IL1i丨LI, reason: contains not printable characters */
    public final boolean m4609IL1iLI() {
        Liil1L1l liil1L1lLlLI1;
        Liil1L1l liil1L1lM4684il;
        if (!lI11lLL() || this.f5025lIIiIlL || (liil1L1lLlLI1 = this.f5020iiIIi11.LlLI1()) == null || (liil1L1lM4684il = liil1L1lLlLI1.m4684il()) == null || this.f5024iILiiLl < liil1L1lM4684il.m4680lIiI() || !liil1L1lM4684il.f5096iILLL1) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public final Pair m4620lL(Timeline timeline) {
        long adResumePositionUs = 0;
        if (timeline.isEmpty()) {
            return Pair.create(LII.m4666Ll1(), 0L);
        }
        Pair<Object, Long> periodPosition = timeline.getPeriodPosition(this.f5028li11, this.f25304iIilII1, timeline.getFirstWindowIndex(this.f25300LiL1), -9223372036854775807L);
        MediaSource.MediaPeriodId mediaPeriodIdM55011 = this.f5020iiIIi11.m55011(timeline, periodPosition.first, 0L);
        long jLongValue = ((Long) periodPosition.second).longValue();
        if (mediaPeriodIdM55011.isAd()) {
            timeline.getPeriodByUid(mediaPeriodIdM55011.periodUid, this.f25304iIilII1);
            if (mediaPeriodIdM55011.adIndexInAdGroup == this.f25304iIilII1.getFirstAdIndexToPlay(mediaPeriodIdM55011.adGroupIndex)) {
                adResumePositionUs = this.f25304iIilII1.getAdResumePositionUs();
            }
            jLongValue = adResumePositionUs;
        }
        return Pair.create(mediaPeriodIdM55011, Long.valueOf(jLongValue));
    }

    /* JADX INFO: renamed from: 丨li1Ii1i, reason: contains not printable characters */
    public final boolean m4621li1Ii1i() {
        long jM4686l;
        if (!m4617iILLl()) {
            return false;
        }
        Liil1L1l liil1L1lM5496il = this.f5020iiIIi11.m5496il();
        long jM4623l = m4623l(liil1L1lM5496il.ILL());
        if (liil1L1lM5496il == this.f5020iiIIi11.LlLI1()) {
            jM4686l = liil1L1lM5496il.m4686l(this.f5024iILiiLl);
        } else {
            jM4686l = liil1L1lM5496il.m4686l(this.f5024iILiiLl) - liil1L1lM5496il.f5098lLi1LL.f25805ILil;
        }
        return this.f5027lliiI1.shouldContinueLoading(jM4686l, jM4623l, this.f5013LIl.getPlaybackParameters().speed);
    }

    /* JADX INFO: renamed from: 丨丨l丨1L, reason: contains not printable characters */
    public final void m4626l1L(Timeline timeline, MediaSource.MediaPeriodId mediaPeriodId, Timeline timeline2, MediaSource.MediaPeriodId mediaPeriodId2, long j) {
        Object obj;
        if (!timeline.isEmpty() && m4579LllI11(timeline, mediaPeriodId)) {
            timeline.getWindow(timeline.getPeriodByUid(mediaPeriodId.periodUid, this.f25304iIilII1).windowIndex, this.f5028li11);
            this.f25292I1.setLiveConfiguration((MediaItem.LiveConfiguration) Util.castNonNull(this.f5028li11.liveConfiguration));
            if (j != -9223372036854775807L) {
                this.f25292I1.setTargetLiveOffsetOverrideUs(iIlLiL(timeline, mediaPeriodId.periodUid, j));
                return;
            }
            Object obj2 = this.f5028li11.uid;
            if (!timeline2.isEmpty()) {
                obj = timeline2.getWindow(timeline2.getPeriodByUid(mediaPeriodId2.periodUid, this.f25304iIilII1).windowIndex, this.f5028li11).uid;
            } else {
                obj = null;
            }
            if (!Util.areEqual(obj, obj2)) {
                this.f25292I1.setTargetLiveOffsetOverrideUs(-9223372036854775807L);
                return;
            }
            return;
        }
        float f = this.f5013LIl.getPlaybackParameters().speed;
        PlaybackParameters playbackParameters = this.f25307lL.f5078ILl;
        if (f != playbackParameters.speed) {
            this.f5013LIl.setPlaybackParameters(playbackParameters);
        }
    }

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final void m4628() {
        boolean zM4621li1Ii1i = m4621li1Ii1i();
        this.f5017iIl1il = zM4621li1Ii1i;
        if (zM4621li1Ii1i) {
            this.f5020iiIIi11.m5496il().m4674IL(this.f5024iILiiLl);
        }
        m4616iIIi1();
    }
}
