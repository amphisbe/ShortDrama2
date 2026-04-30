package com.google.android.exoplayer2;

import android.os.Handler;
import com.google.android.exoplayer2.analytics.AnalyticsCollector;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import com.google.android.exoplayer2.drm.Ll1;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.MaskingMediaPeriod;
import com.google.android.exoplayer2.source.MaskingMediaSource;
import com.google.android.exoplayer2.source.MediaLoadData;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.source.ShuffleOrder;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class MediaSourceList {

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public TransferListener f25373ILL;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final MediaSourceEventListener.EventDispatcher f25375Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final MediaSourceListInfoRefreshListener f5104IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final Set f5105IiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final HashMap f5107iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final DrmSessionEventListener.EventDispatcher f5108lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public boolean f5109il;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public ShuffleOrder f5106L11I = new ShuffleOrder.DefaultShuffleOrder(0);

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final IdentityHashMap f25374ILil = new IdentityHashMap();

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final Map f25371I1I = new HashMap();

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final List f25372IL1Iii = new ArrayList();

    public static final class I1I implements iILiiLl {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final MaskingMediaSource f25377IL1Iii;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public boolean f25379Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public int f5110IL;

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final List f25376I1I = new ArrayList();

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final Object f25378ILil = new Object();

        public void IL1Iii(int i) {
            this.f5110IL = i;
            this.f25379Ilil = false;
            this.f25376I1I.clear();
        }

        @Override // com.google.android.exoplayer2.iILiiLl
        public Timeline getTimeline() {
            return this.f25377IL1Iii.getTimeline();
        }

        @Override // com.google.android.exoplayer2.iILiiLl
        public Object getUid() {
            return this.f25378ILil;
        }

        public I1I(MediaSource mediaSource, boolean z) {
            this.f25377IL1Iii = new MaskingMediaSource(mediaSource, z);
        }
    }

    public final class IL1Iii implements MediaSourceEventListener, DrmSessionEventListener {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public DrmSessionEventListener.EventDispatcher f5111L11;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final I1I f5113ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public MediaSourceEventListener.EventDispatcher f5114;

        @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
        public /* synthetic */ void onDrmSessionAcquired(int i, MediaSource.MediaPeriodId mediaPeriodId) {
            Ll1.m4895IL(this, i, mediaPeriodId);
        }

        public IL1Iii(I1I i1i) {
            this.f5114 = MediaSourceList.this.f25375Ilil;
            this.f5111L11 = MediaSourceList.this.f5108lLi1LL;
            this.f5113ill = i1i;
        }

        public final boolean IL1Iii(int i, MediaSource.MediaPeriodId mediaPeriodId) {
            MediaSource.MediaPeriodId mediaPeriodIdM4688ILl;
            if (mediaPeriodId != null) {
                mediaPeriodIdM4688ILl = MediaSourceList.m4688ILl(this.f5113ill, mediaPeriodId);
                if (mediaPeriodIdM4688ILl == null) {
                    return false;
                }
            } else {
                mediaPeriodIdM4688ILl = null;
            }
            int iM4691lIlii = MediaSourceList.m4691lIlii(this.f5113ill, i);
            MediaSourceEventListener.EventDispatcher eventDispatcher = this.f5114;
            if (eventDispatcher.windowIndex != iM4691lIlii || !Util.areEqual(eventDispatcher.mediaPeriodId, mediaPeriodIdM4688ILl)) {
                this.f5114 = MediaSourceList.this.f25375Ilil.withParameters(iM4691lIlii, mediaPeriodIdM4688ILl, 0L);
            }
            DrmSessionEventListener.EventDispatcher eventDispatcher2 = this.f5111L11;
            if (eventDispatcher2.windowIndex == iM4691lIlii && Util.areEqual(eventDispatcher2.mediaPeriodId, mediaPeriodIdM4688ILl)) {
                return true;
            }
            this.f5111L11 = MediaSourceList.this.f5108lLi1LL.withParameters(iM4691lIlii, mediaPeriodIdM4688ILl);
            return true;
        }

        @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
        public void onDrmSessionAcquired(int i, MediaSource.MediaPeriodId mediaPeriodId, int i2) {
            if (IL1Iii(i, mediaPeriodId)) {
                this.f5111L11.drmSessionAcquired(i2);
            }
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
        public void onDownstreamFormatChanged(int i, MediaSource.MediaPeriodId mediaPeriodId, MediaLoadData mediaLoadData) {
            if (IL1Iii(i, mediaPeriodId)) {
                this.f5114.downstreamFormatChanged(mediaLoadData);
            }
        }

        @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
        public void onDrmKeysLoaded(int i, MediaSource.MediaPeriodId mediaPeriodId) {
            if (IL1Iii(i, mediaPeriodId)) {
                this.f5111L11.drmKeysLoaded();
            }
        }

        @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
        public void onDrmKeysRemoved(int i, MediaSource.MediaPeriodId mediaPeriodId) {
            if (IL1Iii(i, mediaPeriodId)) {
                this.f5111L11.drmKeysRemoved();
            }
        }

        @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
        public void onDrmKeysRestored(int i, MediaSource.MediaPeriodId mediaPeriodId) {
            if (IL1Iii(i, mediaPeriodId)) {
                this.f5111L11.drmKeysRestored();
            }
        }

        @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
        public void onDrmSessionManagerError(int i, MediaSource.MediaPeriodId mediaPeriodId, Exception exc) {
            if (IL1Iii(i, mediaPeriodId)) {
                this.f5111L11.drmSessionManagerError(exc);
            }
        }

        @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
        public void onDrmSessionReleased(int i, MediaSource.MediaPeriodId mediaPeriodId) {
            if (IL1Iii(i, mediaPeriodId)) {
                this.f5111L11.drmSessionReleased();
            }
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
        public void onLoadCanceled(int i, MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
            if (IL1Iii(i, mediaPeriodId)) {
                this.f5114.loadCanceled(loadEventInfo, mediaLoadData);
            }
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
        public void onLoadCompleted(int i, MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
            if (IL1Iii(i, mediaPeriodId)) {
                this.f5114.loadCompleted(loadEventInfo, mediaLoadData);
            }
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
        public void onLoadError(int i, MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, IOException iOException, boolean z) {
            if (IL1Iii(i, mediaPeriodId)) {
                this.f5114.loadError(loadEventInfo, mediaLoadData, iOException, z);
            }
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
        public void onLoadStarted(int i, MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
            if (IL1Iii(i, mediaPeriodId)) {
                this.f5114.loadStarted(loadEventInfo, mediaLoadData);
            }
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
        public void onUpstreamDiscarded(int i, MediaSource.MediaPeriodId mediaPeriodId, MediaLoadData mediaLoadData) {
            if (IL1Iii(i, mediaPeriodId)) {
                this.f5114.upstreamDiscarded(mediaLoadData);
            }
        }
    }

    public interface MediaSourceListInfoRefreshListener {
        void onPlaylistUpdateRequested();
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static MediaSource.MediaPeriodId m4688ILl(I1I i1i, MediaSource.MediaPeriodId mediaPeriodId) {
        for (int i = 0; i < i1i.f25376I1I.size(); i++) {
            if (((MediaSource.MediaPeriodId) i1i.f25376I1I.get(i)).windowSequenceNumber == mediaPeriodId.windowSequenceNumber) {
                return mediaPeriodId.copyWithPeriodUid(LlLI1(i1i, mediaPeriodId.periodUid));
            }
        }
        return null;
    }

    public Timeline I11li1(int i, int i2, int i3, ShuffleOrder shuffleOrder) {
        Assertions.checkArgument(i >= 0 && i <= i2 && i2 <= m4698llL1ii() && i3 >= 0);
        this.f5106L11I = shuffleOrder;
        if (i == i2 || i == i3) {
            return m4694L11I();
        }
        int iMin = Math.min(i, i3);
        int iMax = Math.max(((i2 - i) + i3) - 1, i2 - 1);
        int windowCount = ((I1I) this.f25372IL1Iii.get(iMin)).f5110IL;
        Util.moveItems(this.f25372IL1Iii, i, i2, i3);
        while (iMin <= iMax) {
            I1I i1i = (I1I) this.f25372IL1Iii.get(iMin);
            i1i.f5110IL = windowCount;
            windowCount += i1i.f25377IL1Iii.getTimeline().getWindowCount();
            iMin++;
        }
        return m4694L11I();
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public final void m4695LlLLL(int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            I1I i1i = (I1I) this.f25372IL1Iii.remove(i3);
            this.f25371I1I.remove(i1i.f25378ILil);
            m4696iILLL1(i3, -i1i.f25377IL1Iii.getTimeline().getWindowCount());
            i1i.f25379Ilil = true;
            if (this.f5109il) {
                iIlLiL(i1i);
            }
        }
    }

    public static final class ILil {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final IL1Iii f25380I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final MediaSource f25381IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final MediaSource.MediaSourceCaller f25382ILil;

        public ILil(MediaSource mediaSource, MediaSource.MediaSourceCaller mediaSourceCaller, IL1Iii iL1Iii) {
            this.f25381IL1Iii = mediaSource;
            this.f25382ILil = mediaSourceCaller;
            this.f25380I1I = iL1Iii;
        }
    }

    public static Object LlLI1(I1I i1i, Object obj) {
        return AbstractConcatenatedTimeline.getConcatenatedUid(i1i.f25378ILil, obj);
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static int m4691lIlii(I1I i1i, int i) {
        return i + i1i.f5110IL;
    }

    public final void I11L(I1I i1i) {
        MaskingMediaSource maskingMediaSource = i1i.f25377IL1Iii;
        MediaSource.MediaSourceCaller mediaSourceCaller = new MediaSource.MediaSourceCaller() { // from class: com.google.android.exoplayer2.ILI1Ll
            @Override // com.google.android.exoplayer2.source.MediaSource.MediaSourceCaller
            public final void onSourceInfoRefreshed(MediaSource mediaSource, Timeline timeline) {
                this.f5049ill.f5104IL.onPlaylistUpdateRequested();
            }
        };
        IL1Iii iL1Iii = new IL1Iii(i1i);
        this.f5107iILLL1.put(i1i, new ILil(maskingMediaSource, mediaSourceCaller, iL1Iii));
        maskingMediaSource.addEventListener(Util.createHandlerForCurrentOrMainLooper(), iL1Iii);
        maskingMediaSource.addDrmEventListener(Util.createHandlerForCurrentOrMainLooper(), iL1Iii);
        maskingMediaSource.prepareSource(mediaSourceCaller, this.f25373ILL);
    }

    public final void ILL() {
        Iterator it = this.f5105IiL.iterator();
        while (it.hasNext()) {
            I1I i1i = (I1I) it.next();
            if (i1i.f25376I1I.isEmpty()) {
                m4700il(i1i);
                it.remove();
            }
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public MediaPeriod m4692IiL(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j) {
        Object objLil = Lil(mediaPeriodId.periodUid);
        MediaSource.MediaPeriodId mediaPeriodIdCopyWithPeriodUid = mediaPeriodId.copyWithPeriodUid(m4690lIiI(mediaPeriodId.periodUid));
        I1I i1i = (I1I) Assertions.checkNotNull((I1I) this.f25371I1I.get(objLil));
        m4693Ll1(i1i);
        i1i.f25376I1I.add(mediaPeriodIdCopyWithPeriodUid);
        MaskingMediaPeriod maskingMediaPeriodCreatePeriod = i1i.f25377IL1Iii.createPeriod(mediaPeriodIdCopyWithPeriodUid, allocator, j);
        this.f25374ILil.put(maskingMediaPeriodCreatePeriod, i1i);
        ILL();
        return maskingMediaPeriodCreatePeriod;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final void m4693Ll1(I1I i1i) {
        this.f5105IiL.add(i1i);
        ILil iLil = (ILil) this.f5107iILLL1.get(i1i);
        if (iLil != null) {
            iLil.f25381IL1Iii.enable(iLil.f25382ILil);
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public Timeline m4694L11I() {
        if (this.f25372IL1Iii.isEmpty()) {
            return Timeline.EMPTY;
        }
        int windowCount = 0;
        for (int i = 0; i < this.f25372IL1Iii.size(); i++) {
            I1I i1i = (I1I) this.f25372IL1Iii.get(i);
            i1i.f5110IL = windowCount;
            windowCount += i1i.f25377IL1Iii.getTimeline().getWindowCount();
        }
        return new iIlL1(this.f25372IL1Iii, this.f5106L11I);
    }

    public boolean iIi1() {
        return this.f5109il;
    }

    public final void iIlLiL(I1I i1i) {
        if (i1i.f25379Ilil && i1i.f25376I1I.isEmpty()) {
            ILil iLil = (ILil) Assertions.checkNotNull((ILil) this.f5107iILLL1.remove(i1i));
            iLil.f25381IL1Iii.releaseSource(iLil.f25382ILil);
            iLil.f25381IL1Iii.removeEventListener(iLil.f25380I1I);
            iLil.f25381IL1Iii.removeDrmEventListener(iLil.f25380I1I);
            this.f5105IiL.remove(i1i);
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m4696iILLL1(int i, int i2) {
        while (i < this.f25372IL1Iii.size()) {
            ((I1I) this.f25372IL1Iii.get(i)).f5110IL += i2;
            i++;
        }
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public Timeline m4697lIII(List list, ShuffleOrder shuffleOrder) {
        m4695LlLLL(0, this.f25372IL1Iii.size());
        return m4699lLi1LL(this.f25372IL1Iii.size(), list, shuffleOrder);
    }

    public void llliI() {
        for (ILil iLil : this.f5107iILLL1.values()) {
            try {
                iLil.f25381IL1Iii.releaseSource(iLil.f25382ILil);
            } catch (RuntimeException e) {
                Log.e("MediaSourceList", "Failed to release child source.", e);
            }
            iLil.f25381IL1Iii.removeEventListener(iLil.f25380I1I);
            iLil.f25381IL1Iii.removeDrmEventListener(iLil.f25380I1I);
        }
        this.f5107iILLL1.clear();
        this.f5105IiL.clear();
        this.f5109il = false;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public int m4698llL1ii() {
        return this.f25372IL1Iii.size();
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final void m4700il(I1I i1i) {
        ILil iLil = (ILil) this.f5107iILLL1.get(i1i);
        if (iLil != null) {
            iLil.f25381IL1Iii.disable(iLil.f25382ILil);
        }
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public void m4701lL(TransferListener transferListener) {
        Assertions.checkState(!this.f5109il);
        this.f25373ILL = transferListener;
        for (int i = 0; i < this.f25372IL1Iii.size(); i++) {
            I1I i1i = (I1I) this.f25372IL1Iii.get(i);
            I11L(i1i);
            this.f5105IiL.add(i1i);
        }
        this.f5109il = true;
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public void m4702l(MediaPeriod mediaPeriod) {
        I1I i1i = (I1I) Assertions.checkNotNull((I1I) this.f25374ILil.remove(mediaPeriod));
        i1i.f25377IL1Iii.releasePeriod(mediaPeriod);
        i1i.f25376I1I.remove(((MaskingMediaPeriod) mediaPeriod).id);
        if (!this.f25374ILil.isEmpty()) {
            ILL();
        }
        iIlLiL(i1i);
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public Timeline m47031(int i, int i2, ShuffleOrder shuffleOrder) {
        Assertions.checkArgument(i >= 0 && i <= i2 && i2 <= m4698llL1ii());
        this.f5106L11I = shuffleOrder;
        m4695LlLLL(i, i2);
        return m4694L11I();
    }

    public MediaSourceList(MediaSourceListInfoRefreshListener mediaSourceListInfoRefreshListener, AnalyticsCollector analyticsCollector, Handler handler) {
        this.f5104IL = mediaSourceListInfoRefreshListener;
        MediaSourceEventListener.EventDispatcher eventDispatcher = new MediaSourceEventListener.EventDispatcher();
        this.f25375Ilil = eventDispatcher;
        DrmSessionEventListener.EventDispatcher eventDispatcher2 = new DrmSessionEventListener.EventDispatcher();
        this.f5108lLi1LL = eventDispatcher2;
        this.f5107iILLL1 = new HashMap();
        this.f5105IiL = new HashSet();
        if (analyticsCollector != null) {
            eventDispatcher.addEventListener(handler, analyticsCollector);
            eventDispatcher2.addEventListener(handler, analyticsCollector);
        }
    }

    public static Object Lil(Object obj) {
        return AbstractConcatenatedTimeline.getChildTimelineUidFromConcatenatedUid(obj);
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static Object m4690lIiI(Object obj) {
        return AbstractConcatenatedTimeline.getChildPeriodUidFromConcatenatedUid(obj);
    }

    public Timeline LL1IL(ShuffleOrder shuffleOrder) {
        int iM4698llL1ii = m4698llL1ii();
        if (shuffleOrder.getLength() != iM4698llL1ii) {
            shuffleOrder = shuffleOrder.cloneAndClear().cloneAndInsert(0, iM4698llL1ii);
        }
        this.f5106L11I = shuffleOrder;
        return m4694L11I();
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public Timeline m4699lLi1LL(int i, List list, ShuffleOrder shuffleOrder) {
        if (!list.isEmpty()) {
            this.f5106L11I = shuffleOrder;
            for (int i2 = i; i2 < list.size() + i; i2++) {
                I1I i1i = (I1I) list.get(i2 - i);
                if (i2 > 0) {
                    I1I i1i2 = (I1I) this.f25372IL1Iii.get(i2 - 1);
                    i1i.IL1Iii(i1i2.f5110IL + i1i2.f25377IL1Iii.getTimeline().getWindowCount());
                } else {
                    i1i.IL1Iii(0);
                }
                m4696iILLL1(i2, i1i.f25377IL1Iii.getTimeline().getWindowCount());
                this.f25372IL1Iii.add(i2, i1i);
                this.f25371I1I.put(i1i.f25378ILil, i1i);
                if (this.f5109il) {
                    I11L(i1i);
                    if (this.f25374ILil.isEmpty()) {
                        this.f5105IiL.add(i1i);
                    } else {
                        m4700il(i1i);
                    }
                }
            }
        }
        return m4694L11I();
    }
}
