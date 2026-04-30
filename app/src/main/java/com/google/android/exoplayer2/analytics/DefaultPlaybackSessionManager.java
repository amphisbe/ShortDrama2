package com.google.android.exoplayer2.analytics;

import android.util.Base64;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.analytics.PlaybackSessionManager;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class DefaultPlaybackSessionManager implements PlaybackSessionManager {
    public static final p016IiL.lL DEFAULT_SESSION_ID_GENERATOR = new p016IiL.lL() { // from class: com.google.android.exoplayer2.analytics.LI11
        @Override // p016IiL.lL
        public final Object get() {
            return DefaultPlaybackSessionManager.generateDefaultSessionId();
        }
    };
    private static final Random RANDOM = new Random();
    private static final int SESSION_ID_LENGTH = 12;

    @Nullable
    private String currentSessionId;
    private Timeline currentTimeline;
    private PlaybackSessionManager.Listener listener;
    private final Timeline.Period period;
    private final p016IiL.lL sessionIdGenerator;
    private final HashMap<String, IL1Iii> sessions;
    private final Timeline.Window window;

    public final class IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public long f25395I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final String f25396IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public int f25397ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public boolean f25398Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public MediaSource.MediaPeriodId f5136IL;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public boolean f5138lLi1LL;

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public boolean m4768L11I(int i, MediaSource.MediaPeriodId mediaPeriodId) {
            if (mediaPeriodId == null) {
                return i == this.f25397ILil;
            }
            MediaSource.MediaPeriodId mediaPeriodId2 = this.f5136IL;
            return mediaPeriodId2 == null ? !mediaPeriodId.isAd() && mediaPeriodId.windowSequenceNumber == this.f25395I1I : mediaPeriodId.windowSequenceNumber == mediaPeriodId2.windowSequenceNumber && mediaPeriodId.adGroupIndex == mediaPeriodId2.adGroupIndex && mediaPeriodId.adIndexInAdGroup == mediaPeriodId2.adIndexInAdGroup;
        }

        public IL1Iii(String str, int i, MediaSource.MediaPeriodId mediaPeriodId) {
            this.f25396IL1Iii = str;
            this.f25397ILil = i;
            this.f25395I1I = mediaPeriodId == null ? -1L : mediaPeriodId.windowSequenceNumber;
            if (mediaPeriodId == null || !mediaPeriodId.isAd()) {
                return;
            }
            this.f5136IL = mediaPeriodId;
        }

        public void ILL(int i, MediaSource.MediaPeriodId mediaPeriodId) {
            if (this.f25395I1I == -1 && i == this.f25397ILil && mediaPeriodId != null) {
                this.f25395I1I = mediaPeriodId.windowSequenceNumber;
            }
        }

        /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
        public boolean m4769lIiI(Timeline timeline, Timeline timeline2) {
            int iM4767Ll1 = m4767Ll1(timeline, timeline2, this.f25397ILil);
            this.f25397ILil = iM4767Ll1;
            if (iM4767Ll1 == -1) {
                return false;
            }
            MediaSource.MediaPeriodId mediaPeriodId = this.f5136IL;
            return mediaPeriodId == null || timeline2.getIndexOfPeriod(mediaPeriodId.periodUid) != -1;
        }

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public boolean m4770il(AnalyticsListener.EventTime eventTime) {
            long j = this.f25395I1I;
            if (j == -1) {
                return false;
            }
            MediaSource.MediaPeriodId mediaPeriodId = eventTime.mediaPeriodId;
            if (mediaPeriodId == null) {
                return this.f25397ILil != eventTime.windowIndex;
            }
            if (mediaPeriodId.windowSequenceNumber > j) {
                return true;
            }
            if (this.f5136IL == null) {
                return false;
            }
            int indexOfPeriod = eventTime.timeline.getIndexOfPeriod(mediaPeriodId.periodUid);
            int indexOfPeriod2 = eventTime.timeline.getIndexOfPeriod(this.f5136IL.periodUid);
            MediaSource.MediaPeriodId mediaPeriodId2 = eventTime.mediaPeriodId;
            if (mediaPeriodId2.windowSequenceNumber < this.f5136IL.windowSequenceNumber || indexOfPeriod < indexOfPeriod2) {
                return false;
            }
            if (indexOfPeriod > indexOfPeriod2) {
                return true;
            }
            if (!mediaPeriodId2.isAd()) {
                int i = eventTime.mediaPeriodId.nextAdGroupIndex;
                return i == -1 || i > this.f5136IL.adGroupIndex;
            }
            MediaSource.MediaPeriodId mediaPeriodId3 = eventTime.mediaPeriodId;
            int i2 = mediaPeriodId3.adGroupIndex;
            int i3 = mediaPeriodId3.adIndexInAdGroup;
            MediaSource.MediaPeriodId mediaPeriodId4 = this.f5136IL;
            int i4 = mediaPeriodId4.adGroupIndex;
            return i2 > i4 || (i2 == i4 && i3 > mediaPeriodId4.adIndexInAdGroup);
        }

        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
        public final int m4767Ll1(Timeline timeline, Timeline timeline2, int i) {
            if (i >= timeline.getWindowCount()) {
                if (i >= timeline2.getWindowCount()) {
                    return -1;
                }
                return i;
            }
            timeline.getWindow(i, DefaultPlaybackSessionManager.this.window);
            for (int i2 = DefaultPlaybackSessionManager.this.window.firstPeriodIndex; i2 <= DefaultPlaybackSessionManager.this.window.lastPeriodIndex; i2++) {
                int indexOfPeriod = timeline2.getIndexOfPeriod(timeline.getUidOfPeriod(i2));
                if (indexOfPeriod != -1) {
                    return timeline2.getPeriod(indexOfPeriod, DefaultPlaybackSessionManager.this.period).windowIndex;
                }
            }
            return -1;
        }
    }

    public DefaultPlaybackSessionManager() {
        this(DEFAULT_SESSION_ID_GENERATOR);
    }

    @Override // com.google.android.exoplayer2.analytics.PlaybackSessionManager
    public synchronized boolean belongsToSession(AnalyticsListener.EventTime eventTime, String str) {
        IL1Iii iL1Iii = this.sessions.get(str);
        if (iL1Iii == null) {
            return false;
        }
        iL1Iii.ILL(eventTime.windowIndex, eventTime.mediaPeriodId);
        return iL1Iii.m4768L11I(eventTime.windowIndex, eventTime.mediaPeriodId);
    }

    @Override // com.google.android.exoplayer2.analytics.PlaybackSessionManager
    public synchronized void finishAllSessions(AnalyticsListener.EventTime eventTime) {
        PlaybackSessionManager.Listener listener;
        this.currentSessionId = null;
        Iterator<IL1Iii> it = this.sessions.values().iterator();
        while (it.hasNext()) {
            IL1Iii next = it.next();
            it.remove();
            if (next.f25398Ilil && (listener = this.listener) != null) {
                listener.onSessionFinished(eventTime, next.f25396IL1Iii, false);
            }
        }
    }

    @Override // com.google.android.exoplayer2.analytics.PlaybackSessionManager
    @Nullable
    public synchronized String getActiveSessionId() {
        return this.currentSessionId;
    }

    @Override // com.google.android.exoplayer2.analytics.PlaybackSessionManager
    public synchronized String getSessionForMediaPeriodId(Timeline timeline, MediaSource.MediaPeriodId mediaPeriodId) {
        return getOrAddSession(timeline.getPeriodByUid(mediaPeriodId.periodUid, this.period).windowIndex, mediaPeriodId).f25396IL1Iii;
    }

    @Override // com.google.android.exoplayer2.analytics.PlaybackSessionManager
    public synchronized void updateSessionsWithDiscontinuity(AnalyticsListener.EventTime eventTime, int i) {
        try {
            Assertions.checkNotNull(this.listener);
            boolean z = i == 0;
            Iterator<IL1Iii> it = this.sessions.values().iterator();
            while (it.hasNext()) {
                IL1Iii next = it.next();
                if (next.m4770il(eventTime)) {
                    it.remove();
                    if (next.f25398Ilil) {
                        boolean zEquals = next.f25396IL1Iii.equals(this.currentSessionId);
                        boolean z2 = z && zEquals && next.f5138lLi1LL;
                        if (zEquals) {
                            this.currentSessionId = null;
                        }
                        this.listener.onSessionFinished(eventTime, next.f25396IL1Iii, z2);
                    }
                }
            }
            updateCurrentSession(eventTime);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.exoplayer2.analytics.PlaybackSessionManager
    public synchronized void updateSessionsWithTimelineChange(AnalyticsListener.EventTime eventTime) {
        try {
            Assertions.checkNotNull(this.listener);
            Timeline timeline = this.currentTimeline;
            this.currentTimeline = eventTime.timeline;
            Iterator<IL1Iii> it = this.sessions.values().iterator();
            while (it.hasNext()) {
                IL1Iii next = it.next();
                if (!next.m4769lIiI(timeline, this.currentTimeline)) {
                    it.remove();
                    if (next.f25398Ilil) {
                        if (next.f25396IL1Iii.equals(this.currentSessionId)) {
                            this.currentSessionId = null;
                        }
                        this.listener.onSessionFinished(eventTime, next.f25396IL1Iii, false);
                    }
                }
            }
            updateCurrentSession(eventTime);
        } catch (Throwable th) {
            throw th;
        }
    }

    public DefaultPlaybackSessionManager(p016IiL.lL lLVar) {
        this.sessionIdGenerator = lLVar;
        this.window = new Timeline.Window();
        this.period = new Timeline.Period();
        this.sessions = new HashMap<>();
        this.currentTimeline = Timeline.EMPTY;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String generateDefaultSessionId() {
        byte[] bArr = new byte[12];
        RANDOM.nextBytes(bArr);
        return Base64.encodeToString(bArr, 10);
    }

    private IL1Iii getOrAddSession(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId) {
        IL1Iii iL1Iii = null;
        long j = Long.MAX_VALUE;
        for (IL1Iii iL1Iii2 : this.sessions.values()) {
            iL1Iii2.ILL(i, mediaPeriodId);
            if (iL1Iii2.m4768L11I(i, mediaPeriodId)) {
                long j2 = iL1Iii2.f25395I1I;
                if (j2 == -1 || j2 < j) {
                    iL1Iii = iL1Iii2;
                    j = j2;
                } else if (j2 == j && ((IL1Iii) Util.castNonNull(iL1Iii)).f5136IL != null && iL1Iii2.f5136IL != null) {
                    iL1Iii = iL1Iii2;
                }
            }
        }
        if (iL1Iii != null) {
            return iL1Iii;
        }
        String str = (String) this.sessionIdGenerator.get();
        IL1Iii iL1Iii3 = new IL1Iii(str, i, mediaPeriodId);
        this.sessions.put(str, iL1Iii3);
        return iL1Iii3;
    }

    private void updateCurrentSession(AnalyticsListener.EventTime eventTime) {
        if (eventTime.timeline.isEmpty()) {
            this.currentSessionId = null;
            return;
        }
        IL1Iii iL1Iii = this.sessions.get(this.currentSessionId);
        IL1Iii orAddSession = getOrAddSession(eventTime.windowIndex, eventTime.mediaPeriodId);
        this.currentSessionId = orAddSession.f25396IL1Iii;
        updateSessions(eventTime);
        MediaSource.MediaPeriodId mediaPeriodId = eventTime.mediaPeriodId;
        if (mediaPeriodId == null || !mediaPeriodId.isAd()) {
            return;
        }
        if (iL1Iii != null && iL1Iii.f25395I1I == eventTime.mediaPeriodId.windowSequenceNumber && iL1Iii.f5136IL != null && iL1Iii.f5136IL.adGroupIndex == eventTime.mediaPeriodId.adGroupIndex && iL1Iii.f5136IL.adIndexInAdGroup == eventTime.mediaPeriodId.adIndexInAdGroup) {
            return;
        }
        MediaSource.MediaPeriodId mediaPeriodId2 = eventTime.mediaPeriodId;
        this.listener.onAdPlaybackStarted(eventTime, getOrAddSession(eventTime.windowIndex, new MediaSource.MediaPeriodId(mediaPeriodId2.periodUid, mediaPeriodId2.windowSequenceNumber)).f25396IL1Iii, orAddSession.f25396IL1Iii);
    }

    @Override // com.google.android.exoplayer2.analytics.PlaybackSessionManager
    public void setListener(PlaybackSessionManager.Listener listener) {
        this.listener = listener;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0044, code lost:
    
        if (r22.mediaPeriodId.windowSequenceNumber < r2.f25395I1I) goto L21;
     */
    @Override // com.google.android.exoplayer2.analytics.PlaybackSessionManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void updateSessions(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r22) {
        /*
            Method dump skipped, instruction units count: 263
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager.updateSessions(com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime):void");
    }
}
