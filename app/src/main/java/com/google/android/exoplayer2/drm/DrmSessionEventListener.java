package com.google.android.exoplayer2.drm;

import android.os.Handler;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public interface DrmSessionEventListener {

    public static class EventDispatcher {
        private final CopyOnWriteArrayList<IL1Iii> listenerAndHandlers;

        @Nullable
        public final MediaSource.MediaPeriodId mediaPeriodId;
        public final int windowIndex;

        public EventDispatcher() {
            this(new CopyOnWriteArrayList(), 0, null);
        }

        public static final class IL1Iii {

            /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
            public Handler f25641IL1Iii;

            /* JADX INFO: renamed from: ILil, reason: collision with root package name */
            public DrmSessionEventListener f25642ILil;

            public IL1Iii(Handler handler, DrmSessionEventListener drmSessionEventListener) {
                this.f25641IL1Iii = handler;
                this.f25642ILil = drmSessionEventListener;
            }
        }

        private EventDispatcher(CopyOnWriteArrayList<IL1Iii> copyOnWriteArrayList, int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId) {
            this.listenerAndHandlers = copyOnWriteArrayList;
            this.windowIndex = i;
            this.mediaPeriodId = mediaPeriodId;
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public static /* synthetic */ void m4891IL(EventDispatcher eventDispatcher, DrmSessionEventListener drmSessionEventListener, int i) {
            drmSessionEventListener.onDrmSessionAcquired(eventDispatcher.windowIndex, eventDispatcher.mediaPeriodId);
            drmSessionEventListener.onDrmSessionAcquired(eventDispatcher.windowIndex, eventDispatcher.mediaPeriodId, i);
        }

        public void drmKeysLoaded() {
            for (IL1Iii iL1Iii : this.listenerAndHandlers) {
                final DrmSessionEventListener drmSessionEventListener = iL1Iii.f25642ILil;
                Util.postOrRun(iL1Iii.f25641IL1Iii, new Runnable() { // from class: com.google.android.exoplayer2.drm.LlLI1
                    @Override // java.lang.Runnable
                    public final void run() {
                        DrmSessionEventListener.EventDispatcher eventDispatcher = this.f5269ill;
                        drmSessionEventListener.onDrmKeysLoaded(eventDispatcher.windowIndex, eventDispatcher.mediaPeriodId);
                    }
                });
            }
        }

        public void drmKeysRemoved() {
            for (IL1Iii iL1Iii : this.listenerAndHandlers) {
                final DrmSessionEventListener drmSessionEventListener = iL1Iii.f25642ILil;
                Util.postOrRun(iL1Iii.f25641IL1Iii, new Runnable() { // from class: com.google.android.exoplayer2.drm.lIi丨I
                    @Override // java.lang.Runnable
                    public final void run() {
                        DrmSessionEventListener.EventDispatcher eventDispatcher = this.f5273ill;
                        drmSessionEventListener.onDrmKeysRemoved(eventDispatcher.windowIndex, eventDispatcher.mediaPeriodId);
                    }
                });
            }
        }

        public void drmKeysRestored() {
            for (IL1Iii iL1Iii : this.listenerAndHandlers) {
                final DrmSessionEventListener drmSessionEventListener = iL1Iii.f25642ILil;
                Util.postOrRun(iL1Iii.f25641IL1Iii, new Runnable() { // from class: com.google.android.exoplayer2.drm.IL丨丨l
                    @Override // java.lang.Runnable
                    public final void run() {
                        DrmSessionEventListener.EventDispatcher eventDispatcher = this.f5262ill;
                        drmSessionEventListener.onDrmKeysRestored(eventDispatcher.windowIndex, eventDispatcher.mediaPeriodId);
                    }
                });
            }
        }

        public void drmSessionAcquired(final int i) {
            for (IL1Iii iL1Iii : this.listenerAndHandlers) {
                final DrmSessionEventListener drmSessionEventListener = iL1Iii.f25642ILil;
                Util.postOrRun(iL1Iii.f25641IL1Iii, new Runnable() { // from class: com.google.android.exoplayer2.drm.lI丨lii
                    @Override // java.lang.Runnable
                    public final void run() {
                        DrmSessionEventListener.EventDispatcher.m4891IL(this.f5276ill, drmSessionEventListener, i);
                    }
                });
            }
        }

        public void drmSessionManagerError(final Exception exc) {
            for (IL1Iii iL1Iii : this.listenerAndHandlers) {
                final DrmSessionEventListener drmSessionEventListener = iL1Iii.f25642ILil;
                Util.postOrRun(iL1Iii.f25641IL1Iii, new Runnable() { // from class: com.google.android.exoplayer2.drm.Lil
                    @Override // java.lang.Runnable
                    public final void run() {
                        DrmSessionEventListener.EventDispatcher eventDispatcher = this.f5267ill;
                        drmSessionEventListener.onDrmSessionManagerError(eventDispatcher.windowIndex, eventDispatcher.mediaPeriodId, exc);
                    }
                });
            }
        }

        public void drmSessionReleased() {
            for (IL1Iii iL1Iii : this.listenerAndHandlers) {
                final DrmSessionEventListener drmSessionEventListener = iL1Iii.f25642ILil;
                Util.postOrRun(iL1Iii.f25641IL1Iii, new Runnable() { // from class: com.google.android.exoplayer2.drm.ll丨L1ii
                    @Override // java.lang.Runnable
                    public final void run() {
                        DrmSessionEventListener.EventDispatcher eventDispatcher = this.f5278ill;
                        drmSessionEventListener.onDrmSessionReleased(eventDispatcher.windowIndex, eventDispatcher.mediaPeriodId);
                    }
                });
            }
        }

        public void removeEventListener(DrmSessionEventListener drmSessionEventListener) {
            for (IL1Iii iL1Iii : this.listenerAndHandlers) {
                if (iL1Iii.f25642ILil == drmSessionEventListener) {
                    this.listenerAndHandlers.remove(iL1Iii);
                }
            }
        }

        @CheckResult
        public EventDispatcher withParameters(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId) {
            return new EventDispatcher(this.listenerAndHandlers, i, mediaPeriodId);
        }

        public void addEventListener(Handler handler, DrmSessionEventListener drmSessionEventListener) {
            Assertions.checkNotNull(handler);
            Assertions.checkNotNull(drmSessionEventListener);
            this.listenerAndHandlers.add(new IL1Iii(handler, drmSessionEventListener));
        }
    }

    void onDrmKeysLoaded(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId);

    void onDrmKeysRemoved(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId);

    void onDrmKeysRestored(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId);

    @Deprecated
    void onDrmSessionAcquired(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId);

    void onDrmSessionAcquired(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId, int i2);

    void onDrmSessionManagerError(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId, Exception exc);

    void onDrmSessionReleased(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId);
}
