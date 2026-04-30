package com.google.android.exoplayer2.source;

import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.AbstractConcatenatedTimeline;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.ShuffleOrder;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class ConcatenatingMediaSource extends CompositeMediaSource<lLi1LL> {
    private static final MediaItem EMPTY_MEDIA_ITEM = new MediaItem.Builder().setUri(Uri.EMPTY).build();
    private static final int MSG_ADD = 0;
    private static final int MSG_MOVE = 2;
    private static final int MSG_ON_COMPLETION = 5;
    private static final int MSG_REMOVE = 1;
    private static final int MSG_SET_SHUFFLE_ORDER = 3;
    private static final int MSG_UPDATE_TIMELINE = 4;
    private final Set<lLi1LL> enabledMediaSourceHolders;
    private final boolean isAtomic;
    private final IdentityHashMap<MediaPeriod, lLi1LL> mediaSourceByMediaPeriod;
    private final Map<Object, lLi1LL> mediaSourceByUid;
    private final List<lLi1LL> mediaSourceHolders;

    @GuardedBy("this")
    private final List<lLi1LL> mediaSourcesPublic;
    private Set<IL> nextTimelineUpdateOnCompletionActions;

    @GuardedBy("this")
    private final Set<IL> pendingOnCompletionActions;

    @Nullable
    @GuardedBy("this")
    private Handler playbackThreadHandler;
    private ShuffleOrder shuffleOrder;
    private boolean timelineUpdateScheduled;
    private final boolean useLazyPreparation;

    public static final class I1I extends BaseMediaSource {
        public I1I() {
        }

        @Override // com.google.android.exoplayer2.source.MediaSource
        public void maybeThrowSourceInfoRefreshError() {
        }

        @Override // com.google.android.exoplayer2.source.BaseMediaSource
        public void prepareSourceInternal(TransferListener transferListener) {
        }

        @Override // com.google.android.exoplayer2.source.MediaSource
        public void releasePeriod(MediaPeriod mediaPeriod) {
        }

        @Override // com.google.android.exoplayer2.source.BaseMediaSource
        public void releaseSourceInternal() {
        }

        @Override // com.google.android.exoplayer2.source.MediaSource
        public MediaPeriod createPeriod(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.android.exoplayer2.source.MediaSource
        public MediaItem getMediaItem() {
            return ConcatenatingMediaSource.EMPTY_MEDIA_ITEM;
        }
    }

    public static final class ILil extends AbstractConcatenatedTimeline {

        /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
        public final Timeline[] f5517IIiI;

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final int[] f5518L11;

        /* JADX INFO: renamed from: LLL, reason: collision with root package name */
        public final HashMap f25880LLL;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public final int[] f5519LlIl;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final int f5520ill;

        /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
        public final Object[] f5521lliiI1;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final int f5522;

        @Override // com.google.android.exoplayer2.AbstractConcatenatedTimeline
        public int getChildIndexByChildUid(Object obj) {
            Integer num = (Integer) this.f25880LLL.get(obj);
            if (num == null) {
                return -1;
            }
            return num.intValue();
        }

        @Override // com.google.android.exoplayer2.AbstractConcatenatedTimeline
        public int getChildIndexByPeriodIndex(int i) {
            return Util.binarySearchFloor(this.f5518L11, i + 1, false, false);
        }

        @Override // com.google.android.exoplayer2.AbstractConcatenatedTimeline
        public int getChildIndexByWindowIndex(int i) {
            return Util.binarySearchFloor(this.f5519LlIl, i + 1, false, false);
        }

        @Override // com.google.android.exoplayer2.AbstractConcatenatedTimeline
        public Object getChildUidByChildIndex(int i) {
            return this.f5521lliiI1[i];
        }

        @Override // com.google.android.exoplayer2.AbstractConcatenatedTimeline
        public int getFirstPeriodIndexByChildIndex(int i) {
            return this.f5518L11[i];
        }

        @Override // com.google.android.exoplayer2.AbstractConcatenatedTimeline
        public int getFirstWindowIndexByChildIndex(int i) {
            return this.f5519LlIl[i];
        }

        @Override // com.google.android.exoplayer2.Timeline
        public int getPeriodCount() {
            return this.f5522;
        }

        @Override // com.google.android.exoplayer2.AbstractConcatenatedTimeline
        public Timeline getTimelineByChildIndex(int i) {
            return this.f5517IIiI[i];
        }

        @Override // com.google.android.exoplayer2.Timeline
        public int getWindowCount() {
            return this.f5520ill;
        }

        public ILil(Collection collection, ShuffleOrder shuffleOrder, boolean z) {
            super(z, shuffleOrder);
            int size = collection.size();
            this.f5518L11 = new int[size];
            this.f5519LlIl = new int[size];
            this.f5517IIiI = new Timeline[size];
            this.f5521lliiI1 = new Object[size];
            this.f25880LLL = new HashMap();
            Iterator it = collection.iterator();
            int windowCount = 0;
            int periodCount = 0;
            int i = 0;
            while (it.hasNext()) {
                lLi1LL lli1ll = (lLi1LL) it.next();
                this.f5517IIiI[i] = lli1ll.f25887IL1Iii.getTimeline();
                this.f5519LlIl[i] = windowCount;
                this.f5518L11[i] = periodCount;
                windowCount += this.f5517IIiI[i].getWindowCount();
                periodCount += this.f5517IIiI[i].getPeriodCount();
                Object[] objArr = this.f5521lliiI1;
                Object obj = lli1ll.f25888ILil;
                objArr[i] = obj;
                this.f25880LLL.put(obj, Integer.valueOf(i));
                i++;
            }
            this.f5520ill = windowCount;
            this.f5522 = periodCount;
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.source.ConcatenatingMediaSource$I丨L, reason: invalid class name */
    public static final class IL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Handler f25881IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final Runnable f25882ILil;

        public void IL1Iii() {
            this.f25881IL1Iii.post(this.f25882ILil);
        }

        public IL(Handler handler, Runnable runnable) {
            this.f25881IL1Iii = handler;
            this.f25882ILil = runnable;
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.source.ConcatenatingMediaSource$l丨Li1LL, reason: invalid class name */
    public static final class lLi1LL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final MaskingMediaSource f25887IL1Iii;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public int f25889Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public int f5523IL;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public boolean f5524lLi1LL;

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final List f25886I1I = new ArrayList();

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final Object f25888ILil = new Object();

        public void IL1Iii(int i, int i2) {
            this.f5523IL = i;
            this.f25889Ilil = i2;
            this.f5524lLi1LL = false;
            this.f25886I1I.clear();
        }

        public lLi1LL(MediaSource mediaSource, boolean z) {
            this.f25887IL1Iii = new MaskingMediaSource(mediaSource, z);
        }
    }

    public ConcatenatingMediaSource(MediaSource... mediaSourceArr) {
        this(false, mediaSourceArr);
    }

    @GuardedBy("this")
    private void addPublicMediaSources(int i, Collection<MediaSource> collection, @Nullable Handler handler, @Nullable Runnable runnable) {
        Assertions.checkArgument((handler == null) == (runnable == null));
        Handler handler2 = this.playbackThreadHandler;
        Iterator<MediaSource> it = collection.iterator();
        while (it.hasNext()) {
            Assertions.checkNotNull(it.next());
        }
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator<MediaSource> it2 = collection.iterator();
        while (it2.hasNext()) {
            arrayList.add(new lLi1LL(it2.next(), this.useLazyPreparation));
        }
        this.mediaSourcesPublic.addAll(i, arrayList);
        if (handler2 != null && !collection.isEmpty()) {
            handler2.obtainMessage(0, new iILLL1(i, arrayList, createOnCompletionAction(handler, runnable))).sendToTarget();
        } else {
            if (runnable == null || handler == null) {
                return;
            }
            handler.post(runnable);
        }
    }

    private synchronized void dispatchOnCompletionActions(Set<IL> set) {
        try {
            Iterator<IL> it = set.iterator();
            while (it.hasNext()) {
                it.next().IL1Iii();
            }
            this.pendingOnCompletionActions.removeAll(set);
        } catch (Throwable th) {
            throw th;
        }
    }

    @GuardedBy("this")
    private void movePublicMediaSource(int i, int i2, @Nullable Handler handler, @Nullable Runnable runnable) {
        Assertions.checkArgument((handler == null) == (runnable == null));
        Handler handler2 = this.playbackThreadHandler;
        List<lLi1LL> list = this.mediaSourcesPublic;
        list.add(i2, list.remove(i));
        if (handler2 != null) {
            handler2.obtainMessage(2, new iILLL1(i, Integer.valueOf(i2), createOnCompletionAction(handler, runnable))).sendToTarget();
        } else {
            if (runnable == null || handler == null) {
                return;
            }
            handler.post(runnable);
        }
    }

    @GuardedBy("this")
    private void removePublicMediaSources(int i, int i2, @Nullable Handler handler, @Nullable Runnable runnable) {
        Assertions.checkArgument((handler == null) == (runnable == null));
        Handler handler2 = this.playbackThreadHandler;
        Util.removeRange(this.mediaSourcesPublic, i, i2);
        if (handler2 != null) {
            handler2.obtainMessage(1, new iILLL1(i, Integer.valueOf(i2), createOnCompletionAction(handler, runnable))).sendToTarget();
        } else {
            if (runnable == null || handler == null) {
                return;
            }
            handler.post(runnable);
        }
    }

    private void scheduleTimelineUpdate() {
        scheduleTimelineUpdate(null);
    }

    @GuardedBy("this")
    private void setPublicShuffleOrder(ShuffleOrder shuffleOrder, @Nullable Handler handler, @Nullable Runnable runnable) {
        Assertions.checkArgument((handler == null) == (runnable == null));
        Handler handler2 = this.playbackThreadHandler;
        if (handler2 != null) {
            int size = getSize();
            if (shuffleOrder.getLength() != size) {
                shuffleOrder = shuffleOrder.cloneAndClear().cloneAndInsert(0, size);
            }
            handler2.obtainMessage(3, new iILLL1(0, shuffleOrder, createOnCompletionAction(handler, runnable))).sendToTarget();
            return;
        }
        if (shuffleOrder.getLength() > 0) {
            shuffleOrder = shuffleOrder.cloneAndClear();
        }
        this.shuffleOrder = shuffleOrder;
        if (runnable == null || handler == null) {
            return;
        }
        handler.post(runnable);
    }

    private void updateTimelineAndScheduleOnCompletionActions() {
        this.timelineUpdateScheduled = false;
        Set<IL> set = this.nextTimelineUpdateOnCompletionActions;
        this.nextTimelineUpdateOnCompletionActions = new HashSet();
        refreshSourceInfo(new ILil(this.mediaSourceHolders, this.shuffleOrder, this.isAtomic));
        getPlaybackThreadHandlerOnPlaybackThread().obtainMessage(5, set).sendToTarget();
    }

    public synchronized void addMediaSource(MediaSource mediaSource) {
        addMediaSource(this.mediaSourcesPublic.size(), mediaSource);
    }

    public synchronized void addMediaSources(Collection<MediaSource> collection) {
        addPublicMediaSources(this.mediaSourcesPublic.size(), collection, null, null);
    }

    public synchronized void clear() {
        removeMediaSourceRange(0, getSize());
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.BaseMediaSource
    public void enableInternal() {
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource, com.google.android.exoplayer2.source.MediaSource
    public synchronized Timeline getInitialTimeline() {
        try {
        } catch (Throwable th) {
            throw th;
        }
        return new ILil(this.mediaSourcesPublic, this.shuffleOrder.getLength() != this.mediaSourcesPublic.size() ? this.shuffleOrder.cloneAndClear().cloneAndInsert(0, this.mediaSourcesPublic.size()) : this.shuffleOrder, this.isAtomic);
    }

    public synchronized MediaSource getMediaSource(int i) {
        return this.mediaSourcesPublic.get(i).f25887IL1Iii;
    }

    public synchronized int getSize() {
        return this.mediaSourcesPublic.size();
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource, com.google.android.exoplayer2.source.MediaSource
    public boolean isSingleWindow() {
        return false;
    }

    public synchronized void moveMediaSource(int i, int i2) {
        movePublicMediaSource(i, i2, null, null);
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.BaseMediaSource
    public synchronized void prepareSourceInternal(@Nullable TransferListener transferListener) {
        try {
            super.prepareSourceInternal(transferListener);
            this.playbackThreadHandler = new Handler(new Handler.Callback() { // from class: com.google.android.exoplayer2.source.ILil
                @Override // android.os.Handler.Callback
                public final boolean handleMessage(Message message) {
                    return this.f5546ill.handleMessage(message);
                }
            });
            if (this.mediaSourcesPublic.isEmpty()) {
                updateTimelineAndScheduleOnCompletionActions();
            } else {
                this.shuffleOrder = this.shuffleOrder.cloneAndInsert(0, this.mediaSourcesPublic.size());
                addMediaSourcesInternal(0, this.mediaSourcesPublic);
                scheduleTimelineUpdate();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.BaseMediaSource
    public synchronized void releaseSourceInternal() {
        try {
            super.releaseSourceInternal();
            this.mediaSourceHolders.clear();
            this.enabledMediaSourceHolders.clear();
            this.mediaSourceByUid.clear();
            this.shuffleOrder = this.shuffleOrder.cloneAndClear();
            Handler handler = this.playbackThreadHandler;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
                this.playbackThreadHandler = null;
            }
            this.timelineUpdateScheduled = false;
            this.nextTimelineUpdateOnCompletionActions.clear();
            dispatchOnCompletionActions(this.pendingOnCompletionActions);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized MediaSource removeMediaSource(int i) {
        MediaSource mediaSource;
        mediaSource = getMediaSource(i);
        removePublicMediaSources(i, i + 1, null, null);
        return mediaSource;
    }

    public synchronized void removeMediaSourceRange(int i, int i2) {
        removePublicMediaSources(i, i2, null, null);
    }

    public synchronized void setShuffleOrder(ShuffleOrder shuffleOrder) {
        setPublicShuffleOrder(shuffleOrder, null, null);
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.source.ConcatenatingMediaSource$iI丨LLL1, reason: invalid class name */
    public static final class iILLL1 {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final IL f25883I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final int f25884IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final Object f25885ILil;

        public iILLL1(int i, Object obj, IL il2) {
            this.f25884IL1Iii = i;
            this.f25885ILil = obj;
            this.f25883I1I = il2;
        }
    }

    public ConcatenatingMediaSource(boolean z, MediaSource... mediaSourceArr) {
        this(z, new ShuffleOrder.DefaultShuffleOrder(0), mediaSourceArr);
    }

    private void addMediaSourceInternal(int i, lLi1LL lli1ll) {
        if (i > 0) {
            lLi1LL lli1ll2 = this.mediaSourceHolders.get(i - 1);
            lli1ll.IL1Iii(i, lli1ll2.f25889Ilil + lli1ll2.f25887IL1Iii.getTimeline().getWindowCount());
        } else {
            lli1ll.IL1Iii(i, 0);
        }
        correctOffsets(i, 1, lli1ll.f25887IL1Iii.getTimeline().getWindowCount());
        this.mediaSourceHolders.add(i, lli1ll);
        this.mediaSourceByUid.put(lli1ll.f25888ILil, lli1ll);
        prepareChildSource(lli1ll, lli1ll.f25887IL1Iii);
        if (isEnabled() && this.mediaSourceByMediaPeriod.isEmpty()) {
            this.enabledMediaSourceHolders.add(lli1ll);
        } else {
            disableChildSource(lli1ll);
        }
    }

    private void correctOffsets(int i, int i2, int i3) {
        while (i < this.mediaSourceHolders.size()) {
            lLi1LL lli1ll = this.mediaSourceHolders.get(i);
            lli1ll.f5523IL += i2;
            lli1ll.f25889Ilil += i3;
            i++;
        }
    }

    @Nullable
    @GuardedBy("this")
    private IL createOnCompletionAction(@Nullable Handler handler, @Nullable Runnable runnable) {
        if (handler == null || runnable == null) {
            return null;
        }
        IL il2 = new IL(handler, runnable);
        this.pendingOnCompletionActions.add(il2);
        return il2;
    }

    private void disableUnusedMediaSources() {
        Iterator<lLi1LL> it = this.enabledMediaSourceHolders.iterator();
        while (it.hasNext()) {
            lLi1LL next = it.next();
            if (next.f25886I1I.isEmpty()) {
                disableChildSource(next);
                it.remove();
            }
        }
    }

    private void enableMediaSource(lLi1LL lli1ll) {
        this.enabledMediaSourceHolders.add(lli1ll);
        enableChildSource(lli1ll);
    }

    private static Object getPeriodUid(lLi1LL lli1ll, Object obj) {
        return AbstractConcatenatedTimeline.getConcatenatedUid(lli1ll.f25888ILil, obj);
    }

    private Handler getPlaybackThreadHandlerOnPlaybackThread() {
        return (Handler) Assertions.checkNotNull(this.playbackThreadHandler);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 0) {
            iILLL1 iilll1 = (iILLL1) Util.castNonNull(message.obj);
            this.shuffleOrder = this.shuffleOrder.cloneAndInsert(iilll1.f25884IL1Iii, ((Collection) iilll1.f25885ILil).size());
            addMediaSourcesInternal(iilll1.f25884IL1Iii, (Collection) iilll1.f25885ILil);
            scheduleTimelineUpdate(iilll1.f25883I1I);
        } else if (i == 1) {
            iILLL1 iilll12 = (iILLL1) Util.castNonNull(message.obj);
            int i2 = iilll12.f25884IL1Iii;
            int iIntValue = ((Integer) iilll12.f25885ILil).intValue();
            if (i2 == 0 && iIntValue == this.shuffleOrder.getLength()) {
                this.shuffleOrder = this.shuffleOrder.cloneAndClear();
            } else {
                this.shuffleOrder = this.shuffleOrder.cloneAndRemove(i2, iIntValue);
            }
            for (int i3 = iIntValue - 1; i3 >= i2; i3--) {
                removeMediaSourceInternal(i3);
            }
            scheduleTimelineUpdate(iilll12.f25883I1I);
        } else if (i == 2) {
            iILLL1 iilll13 = (iILLL1) Util.castNonNull(message.obj);
            ShuffleOrder shuffleOrder = this.shuffleOrder;
            int i4 = iilll13.f25884IL1Iii;
            ShuffleOrder shuffleOrderCloneAndRemove = shuffleOrder.cloneAndRemove(i4, i4 + 1);
            this.shuffleOrder = shuffleOrderCloneAndRemove;
            this.shuffleOrder = shuffleOrderCloneAndRemove.cloneAndInsert(((Integer) iilll13.f25885ILil).intValue(), 1);
            moveMediaSourceInternal(iilll13.f25884IL1Iii, ((Integer) iilll13.f25885ILil).intValue());
            scheduleTimelineUpdate(iilll13.f25883I1I);
        } else if (i == 3) {
            iILLL1 iilll14 = (iILLL1) Util.castNonNull(message.obj);
            this.shuffleOrder = (ShuffleOrder) iilll14.f25885ILil;
            scheduleTimelineUpdate(iilll14.f25883I1I);
        } else if (i == 4) {
            updateTimelineAndScheduleOnCompletionActions();
        } else {
            if (i != 5) {
                throw new IllegalStateException();
            }
            dispatchOnCompletionActions((Set) Util.castNonNull(message.obj));
        }
        return true;
    }

    private void maybeReleaseChildSource(lLi1LL lli1ll) {
        if (lli1ll.f5524lLi1LL && lli1ll.f25886I1I.isEmpty()) {
            this.enabledMediaSourceHolders.remove(lli1ll);
            releaseChildSource(lli1ll);
        }
    }

    private void removeMediaSourceInternal(int i) {
        lLi1LL lli1llRemove = this.mediaSourceHolders.remove(i);
        this.mediaSourceByUid.remove(lli1llRemove.f25888ILil);
        correctOffsets(i, -1, -lli1llRemove.f25887IL1Iii.getTimeline().getWindowCount());
        lli1llRemove.f5524lLi1LL = true;
        maybeReleaseChildSource(lli1llRemove);
    }

    private void scheduleTimelineUpdate(@Nullable IL il2) {
        if (!this.timelineUpdateScheduled) {
            getPlaybackThreadHandlerOnPlaybackThread().obtainMessage(4).sendToTarget();
            this.timelineUpdateScheduled = true;
        }
        if (il2 != null) {
            this.nextTimelineUpdateOnCompletionActions.add(il2);
        }
    }

    private void updateMediaSourceInternal(lLi1LL lli1ll, Timeline timeline) {
        if (lli1ll.f5523IL + 1 < this.mediaSourceHolders.size()) {
            int windowCount = timeline.getWindowCount() - (this.mediaSourceHolders.get(lli1ll.f5523IL + 1).f25889Ilil - lli1ll.f25889Ilil);
            if (windowCount != 0) {
                correctOffsets(lli1ll.f5523IL + 1, 0, windowCount);
            }
        }
        scheduleTimelineUpdate();
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public MediaPeriod createPeriod(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j) {
        Object mediaSourceHolderUid = getMediaSourceHolderUid(mediaPeriodId.periodUid);
        MediaSource.MediaPeriodId mediaPeriodIdCopyWithPeriodUid = mediaPeriodId.copyWithPeriodUid(getChildPeriodUid(mediaPeriodId.periodUid));
        lLi1LL lli1ll = this.mediaSourceByUid.get(mediaSourceHolderUid);
        if (lli1ll == null) {
            lli1ll = new lLi1LL(new I1I(), this.useLazyPreparation);
            lli1ll.f5524lLi1LL = true;
            prepareChildSource(lli1ll, lli1ll.f25887IL1Iii);
        }
        enableMediaSource(lli1ll);
        lli1ll.f25886I1I.add(mediaPeriodIdCopyWithPeriodUid);
        MaskingMediaPeriod maskingMediaPeriodCreatePeriod = lli1ll.f25887IL1Iii.createPeriod(mediaPeriodIdCopyWithPeriodUid, allocator, j);
        this.mediaSourceByMediaPeriod.put(maskingMediaPeriodCreatePeriod, lli1ll);
        disableUnusedMediaSources();
        return maskingMediaPeriodCreatePeriod;
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public MediaItem getMediaItem() {
        return EMPTY_MEDIA_ITEM;
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource
    @Nullable
    public MediaSource.MediaPeriodId getMediaPeriodIdForChildMediaPeriodId(lLi1LL lli1ll, MediaSource.MediaPeriodId mediaPeriodId) {
        for (int i = 0; i < lli1ll.f25886I1I.size(); i++) {
            if (((MediaSource.MediaPeriodId) lli1ll.f25886I1I.get(i)).windowSequenceNumber == mediaPeriodId.windowSequenceNumber) {
                return mediaPeriodId.copyWithPeriodUid(getPeriodUid(lli1ll, mediaPeriodId.periodUid));
            }
        }
        return null;
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource
    public int getWindowIndexForChildWindowIndex(lLi1LL lli1ll, int i) {
        return i + lli1ll.f25889Ilil;
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource
    public void onChildSourceInfoRefreshed(lLi1LL lli1ll, MediaSource mediaSource, Timeline timeline) {
        updateMediaSourceInternal(lli1ll, timeline);
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public void releasePeriod(MediaPeriod mediaPeriod) {
        lLi1LL lli1ll = (lLi1LL) Assertions.checkNotNull(this.mediaSourceByMediaPeriod.remove(mediaPeriod));
        lli1ll.f25887IL1Iii.releasePeriod(mediaPeriod);
        lli1ll.f25886I1I.remove(((MaskingMediaPeriod) mediaPeriod).id);
        if (!this.mediaSourceByMediaPeriod.isEmpty()) {
            disableUnusedMediaSources();
        }
        maybeReleaseChildSource(lli1ll);
    }

    public ConcatenatingMediaSource(boolean z, ShuffleOrder shuffleOrder, MediaSource... mediaSourceArr) {
        this(z, false, shuffleOrder, mediaSourceArr);
    }

    private void addMediaSourcesInternal(int i, Collection<lLi1LL> collection) {
        Iterator<lLi1LL> it = collection.iterator();
        while (it.hasNext()) {
            addMediaSourceInternal(i, it.next());
            i++;
        }
    }

    private static Object getChildPeriodUid(Object obj) {
        return AbstractConcatenatedTimeline.getChildPeriodUidFromConcatenatedUid(obj);
    }

    private static Object getMediaSourceHolderUid(Object obj) {
        return AbstractConcatenatedTimeline.getChildTimelineUidFromConcatenatedUid(obj);
    }

    private void moveMediaSourceInternal(int i, int i2) {
        int iMin = Math.min(i, i2);
        int iMax = Math.max(i, i2);
        int windowCount = this.mediaSourceHolders.get(iMin).f25889Ilil;
        List<lLi1LL> list = this.mediaSourceHolders;
        list.add(i2, list.remove(i));
        while (iMin <= iMax) {
            lLi1LL lli1ll = this.mediaSourceHolders.get(iMin);
            lli1ll.f5523IL = iMin;
            lli1ll.f25889Ilil = windowCount;
            windowCount += lli1ll.f25887IL1Iii.getTimeline().getWindowCount();
            iMin++;
        }
    }

    public synchronized void addMediaSource(MediaSource mediaSource, Handler handler, Runnable runnable) {
        addMediaSource(this.mediaSourcesPublic.size(), mediaSource, handler, runnable);
    }

    public synchronized void clear(Handler handler, Runnable runnable) {
        removeMediaSourceRange(0, getSize(), handler, runnable);
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.BaseMediaSource
    public void disableInternal() {
        super.disableInternal();
        this.enabledMediaSourceHolders.clear();
    }

    public synchronized void moveMediaSource(int i, int i2, Handler handler, Runnable runnable) {
        movePublicMediaSource(i, i2, handler, runnable);
    }

    public synchronized void removeMediaSourceRange(int i, int i2, Handler handler, Runnable runnable) {
        removePublicMediaSources(i, i2, handler, runnable);
    }

    public synchronized void setShuffleOrder(ShuffleOrder shuffleOrder, Handler handler, Runnable runnable) {
        setPublicShuffleOrder(shuffleOrder, handler, runnable);
    }

    public ConcatenatingMediaSource(boolean z, boolean z2, ShuffleOrder shuffleOrder, MediaSource... mediaSourceArr) {
        for (MediaSource mediaSource : mediaSourceArr) {
            Assertions.checkNotNull(mediaSource);
        }
        this.shuffleOrder = shuffleOrder.getLength() > 0 ? shuffleOrder.cloneAndClear() : shuffleOrder;
        this.mediaSourceByMediaPeriod = new IdentityHashMap<>();
        this.mediaSourceByUid = new HashMap();
        this.mediaSourcesPublic = new ArrayList();
        this.mediaSourceHolders = new ArrayList();
        this.nextTimelineUpdateOnCompletionActions = new HashSet();
        this.pendingOnCompletionActions = new HashSet();
        this.enabledMediaSourceHolders = new HashSet();
        this.isAtomic = z;
        this.useLazyPreparation = z2;
        addMediaSources(Arrays.asList(mediaSourceArr));
    }

    public synchronized MediaSource removeMediaSource(int i, Handler handler, Runnable runnable) {
        MediaSource mediaSource;
        mediaSource = getMediaSource(i);
        removePublicMediaSources(i, i + 1, handler, runnable);
        return mediaSource;
    }

    public synchronized void addMediaSource(int i, MediaSource mediaSource) {
        addPublicMediaSources(i, Collections.singletonList(mediaSource), null, null);
    }

    public synchronized void addMediaSources(Collection<MediaSource> collection, Handler handler, Runnable runnable) {
        addPublicMediaSources(this.mediaSourcesPublic.size(), collection, handler, runnable);
    }

    public synchronized void addMediaSources(int i, Collection<MediaSource> collection) {
        addPublicMediaSources(i, collection, null, null);
    }

    public synchronized void addMediaSource(int i, MediaSource mediaSource, Handler handler, Runnable runnable) {
        addPublicMediaSources(i, Collections.singletonList(mediaSource), handler, runnable);
    }

    public synchronized void addMediaSources(int i, Collection<MediaSource> collection, Handler handler, Runnable runnable) {
        addPublicMediaSources(i, collection, handler, runnable);
    }
}
