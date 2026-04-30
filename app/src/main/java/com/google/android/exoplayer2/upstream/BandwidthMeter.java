package com.google.android.exoplayer2.upstream;

import android.os.Handler;
import com.google.android.exoplayer2.util.Assertions;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public interface BandwidthMeter {

    public interface EventListener {

        public static final class EventDispatcher {
            private final CopyOnWriteArrayList<IL1Iii> listeners = new CopyOnWriteArrayList<>();

            public static final class IL1Iii {

                /* JADX INFO: renamed from: I1I, reason: collision with root package name */
                public boolean f26297I1I;

                /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
                public final Handler f26298IL1Iii;

                /* JADX INFO: renamed from: ILil, reason: collision with root package name */
                public final EventListener f26299ILil;

                /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
                public void m5448IL() {
                    this.f26297I1I = true;
                }

                public IL1Iii(Handler handler, EventListener eventListener) {
                    this.f26298IL1Iii = handler;
                    this.f26299ILil = eventListener;
                }
            }

            public void bandwidthSample(int i, long j, long j2) {
                final int i2;
                final long j3;
                final long j4;
                for (final IL1Iii iL1Iii : this.listeners) {
                    if (iL1Iii.f26297I1I) {
                        i2 = i;
                        j3 = j;
                        j4 = j2;
                    } else {
                        i2 = i;
                        j3 = j;
                        j4 = j2;
                        iL1Iii.f26298IL1Iii.post(new Runnable() { // from class: i1iL1.ILil
                            @Override // java.lang.Runnable
                            public final void run() {
                                iL1Iii.f26299ILil.onBandwidthSample(i2, j3, j4);
                            }
                        });
                    }
                    i = i2;
                    j = j3;
                    j2 = j4;
                }
            }

            public void removeListener(EventListener eventListener) {
                for (IL1Iii iL1Iii : this.listeners) {
                    if (iL1Iii.f26299ILil == eventListener) {
                        iL1Iii.m5448IL();
                        this.listeners.remove(iL1Iii);
                    }
                }
            }

            public void addListener(Handler handler, EventListener eventListener) {
                Assertions.checkNotNull(handler);
                Assertions.checkNotNull(eventListener);
                removeListener(eventListener);
                this.listeners.add(new IL1Iii(handler, eventListener));
            }
        }

        void onBandwidthSample(int i, long j, long j2);
    }

    void addEventListener(Handler handler, EventListener eventListener);

    long getBitrateEstimate();

    long getTimeToFirstByteEstimateUs();

    TransferListener getTransferListener();

    void removeEventListener(EventListener eventListener);
}
