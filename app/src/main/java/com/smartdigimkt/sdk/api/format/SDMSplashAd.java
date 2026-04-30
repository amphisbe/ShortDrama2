package com.smartdigimkt.sdk.api.format;

import android.content.Context;
import android.view.ViewGroup;
import com.smartdigimkt.m6.a;
import com.smartdigimkt.q8.g;
import com.smartdigimkt.q8.i;
import com.smartdigimkt.q8.j;
import com.smartdigimkt.sdk.api.AdError;
import com.smartdigimkt.sdk.api.SDMAdRequest;
import com.smartdigimkt.v3.h;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class SDMSplashAd extends j implements SDMAdHandler {
    private volatile boolean isLoading;
    protected Context mContext;
    private SDMSplashListener mDevListener;
    protected long mFetchAdTimeout;
    protected String mPlacementId;
    private i mSdmAdLoadManager;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SDMSplashAd.this.mDevListener != null) {
                SDMSplashAd.this.mDevListener.onAdLoadFail(com.smartdigimkt.v7.b.a("10004"));
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SDMSplashAd.this.mDevListener != null) {
                SDMSplashAd.this.mDevListener.onAdLoaded(false);
            }
        }
    }

    public class c implements Runnable {
        final /* synthetic */ SDMAdRequest val$adRequest;

        public class a extends com.smartdigimkt.q8.b<com.smartdigimkt.y4.c> {

            /* JADX INFO: renamed from: com.smartdigimkt.sdk.api.format.SDMSplashAd$c$a$a, reason: collision with other inner class name */
            public class RunnableC0858a implements Runnable {
                final /* synthetic */ boolean val$isTimeout;

                public RunnableC0858a(boolean z) {
                    this.val$isTimeout = z;
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (SDMSplashAd.this.mDevListener != null) {
                        SDMSplashAd.this.mDevListener.onAdLoaded(this.val$isTimeout);
                    }
                }
            }

            public class b implements Runnable {
                final /* synthetic */ AdError val$adError;

                public b(AdError adError) {
                    this.val$adError = adError;
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (SDMSplashAd.this.mDevListener != null) {
                        SDMSplashAd.this.mDevListener.onAdLoadFail(this.val$adError);
                    }
                }
            }

            /* JADX INFO: renamed from: com.smartdigimkt.sdk.api.format.SDMSplashAd$c$a$c, reason: collision with other inner class name */
            public class RunnableC0859c implements Runnable {
                public RunnableC0859c() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (SDMSplashAd.this.mDevListener != null) {
                        SDMSplashAd.this.mDevListener.onAdLoadTimeout();
                    }
                }
            }

            public a() {
            }

            @Override // com.smartdigimkt.q8.b
            public void onAdLoadFail(String str, AdError adError) {
                SDMSplashAd.this.printAdStatusLog(a.r.b, a.r.o, adError != null ? adError.getErrorInfo() : "", adError);
                synchronized (((j) SDMSplashAd.this).mLock) {
                    SDMSplashAd.this.isLoading = false;
                }
                com.smartdigimkt.l7.b.a().e(new b(adError));
            }

            @Override // com.smartdigimkt.q8.b
            public void onAdLoaded(String str, boolean z, com.smartdigimkt.y4.c cVar) {
                synchronized (((j) SDMSplashAd.this).mLock) {
                    SDMSplashAd.this.isLoading = false;
                    ((j) SDMSplashAd.this).mCacheAd = cVar;
                }
                SDMSplashAd.this.printAdStatusLog(a.r.b, "success", "");
                com.smartdigimkt.l7.b.a().e(new RunnableC0858a(z));
            }

            @Override // com.smartdigimkt.q8.b
            public void onTimeout(String str) {
                SDMSplashAd.this.printAdStatusLog(a.r.b, "timeout", "");
                com.smartdigimkt.l7.b.a().e(new RunnableC0859c());
            }
        }

        public c(SDMAdRequest sDMAdRequest) {
            this.val$adRequest = sDMAdRequest;
        }

        @Override // java.lang.Runnable
        public void run() {
            long j = SDMSplashAd.this.mFetchAdTimeout;
            if (j <= 0) {
                j = 10000;
            }
            a aVar = new a();
            aVar.startCountDown(j);
            SDMSplashAd.this.mSdmAdLoadManager.a(SDMSplashAd.this.mContext, aVar, this.val$adRequest);
        }
    }

    public class d implements com.smartdigimkt.f5.a {
        final /* synthetic */ WeakReference val$finalCacheSplash;

        public d(WeakReference weakReference) {
            this.val$finalCacheSplash = weakReference;
        }

        @Override // com.smartdigimkt.f5.a
        public void onAdClick(com.smartdigimkt.f5.j jVar) {
            SDMSplashAd.this.printAdStatusLog("click", "success", "");
            if (SDMSplashAd.this.mDevListener != null) {
                SDMSplashAd.this.mDevListener.onAdClick();
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x0038  */
        @Override // com.smartdigimkt.f5.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void onAdClosed() {
            /*
                r4 = this;
                com.smartdigimkt.sdk.api.format.SDMSplashAd r0 = com.smartdigimkt.sdk.api.format.SDMSplashAd.this
                java.lang.String r1 = "success"
                java.lang.String r2 = ""
                java.lang.String r3 = "close"
                com.smartdigimkt.sdk.api.format.SDMSplashAd.access$1100(r0, r3, r1, r2)
                java.lang.ref.WeakReference r0 = r4.val$finalCacheSplash
                if (r0 == 0) goto L3b
                java.lang.Object r0 = r0.get()
                com.smartdigimkt.y4.h r0 = (com.smartdigimkt.y4.h) r0
                if (r0 == 0) goto L3b
                java.util.Map r0 = r0.e()
                if (r0 == 0) goto L3b
                java.lang.String r1 = "close_scene"
                r2 = 1
                int r0 = com.smartdigimkt.n8.h.a(r0, r1, r2)     // Catch: java.lang.Throwable -> L3b
                r1 = 3
                r2 = 2
                if (r0 == r2) goto L3c
                if (r0 == r1) goto L38
                r1 = 5
                if (r0 == r1) goto L38
                r1 = 6
                if (r0 == r1) goto L36
                r1 = 10
                if (r0 == r1) goto L38
                r1 = r2
                goto L3c
            L36:
                r1 = 4
                goto L3c
            L38:
                r1 = 99
                goto L3c
            L3b:
                r1 = 0
            L3c:
                com.smartdigimkt.sdk.api.format.SDMSplashAd r0 = com.smartdigimkt.sdk.api.format.SDMSplashAd.this
                com.smartdigimkt.sdk.api.format.SDMSplashListener r0 = com.smartdigimkt.sdk.api.format.SDMSplashAd.access$000(r0)
                if (r0 == 0) goto L52
                com.smartdigimkt.sdk.api.format.SDMSplashAd r0 = com.smartdigimkt.sdk.api.format.SDMSplashAd.this
                com.smartdigimkt.sdk.api.format.SDMSplashListener r0 = com.smartdigimkt.sdk.api.format.SDMSplashAd.access$000(r0)
                com.smartdigimkt.sdk.api.format.SDMSplashAdExtraInfo r2 = new com.smartdigimkt.sdk.api.format.SDMSplashAdExtraInfo
                r2.<init>(r1)
                r0.onAdClose(r2)
            L52:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.sdk.api.format.SDMSplashAd.d.onAdClosed():void");
        }

        @Override // com.smartdigimkt.f5.a
        public void onAdShow(com.smartdigimkt.f5.j jVar) {
            SDMSplashAd.this.printAdStatusLog("impression", "success", "");
            if (SDMSplashAd.this.mDevListener != null) {
                SDMSplashAd.this.mDevListener.onAdShow();
            }
        }

        @Override // com.smartdigimkt.f5.a
        public void onDeeplinkCallback(boolean z) {
            SDMSplashAd.this.printAdStatusLog(a.r.j, z ? "success" : a.r.o, "");
            if (SDMSplashAd.this.mDevListener != null) {
                SDMSplashAd.this.mDevListener.onDeeplinkCallback(z);
            }
        }

        @Override // com.smartdigimkt.f5.a
        public void onShowFailed(h hVar) {
            String strB = hVar != null ? hVar.b() : "";
            SDMSplashAd.this.printAdStatusLog(a.r.l, a.r.o, hVar != null ? hVar.c() : "", new com.smartdigimkt.v7.a(hVar != null ? hVar.a() : "", strB));
            if (SDMSplashAd.this.mDevListener != null) {
                SDMSplashAd.this.mDevListener.onAdShowFail(com.smartdigimkt.v7.b.a(com.smartdigimkt.v7.b.l, strB));
            }
        }
    }

    public SDMSplashAd(Context context, String str) {
        this(context, str, 0L);
    }

    @Override // com.smartdigimkt.q8.j
    public int getFormat() {
        return 4;
    }

    public void load() {
        load(null);
    }

    public void show(ViewGroup viewGroup) {
        if (!checkReady(false)) {
            SDMSplashListener sDMSplashListener = this.mDevListener;
            if (sDMSplashListener != null) {
                sDMSplashListener.onAdShowFail(com.smartdigimkt.v7.b.a(com.smartdigimkt.v7.b.l, "show fail without ad cache"));
                return;
            }
            return;
        }
        notifyShow();
        if (this.mCacheAd instanceof com.smartdigimkt.y4.h) {
            this.mCacheAd.a(new d(new WeakReference((com.smartdigimkt.y4.h) this.mCacheAd)));
            printApiLog("show", "start", "");
            ((com.smartdigimkt.y4.h) this.mCacheAd).a(viewGroup);
            return;
        }
        SDMSplashListener sDMSplashListener2 = this.mDevListener;
        if (sDMSplashListener2 != null) {
            sDMSplashListener2.onAdShowFail(com.smartdigimkt.v7.b.a(com.smartdigimkt.v7.b.l, "show fail by " + this.mCacheAd));
        }
    }

    public SDMSplashAd(Context context, String str, long j) {
        this.isLoading = false;
        this.mPlacementId = str;
        this.mFetchAdTimeout = j;
        if (context != null) {
            this.mContext = context.getApplicationContext();
        }
        this.mSdmAdLoadManager = new i(4, str);
    }

    @Override // com.smartdigimkt.q8.j
    public String getPlacementId() {
        return this.mPlacementId;
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMAdHandler
    public SDMAd getSDMAd() {
        com.smartdigimkt.y4.c cVar = this.mCacheAd;
        if (cVar != null) {
            return g.a(cVar);
        }
        return null;
    }

    public boolean isSupportCustomSkipView() {
        com.smartdigimkt.y4.c cVar = this.mCacheAd;
        if (cVar == null || !(cVar instanceof com.smartdigimkt.y4.h)) {
            return false;
        }
        return ((com.smartdigimkt.y4.h) cVar).p();
    }

    public void load(SDMAdRequest sDMAdRequest) {
        synchronized (this.mLock) {
            try {
                if (this.isLoading) {
                    com.smartdigimkt.l7.b.a().e(new a());
                } else if (checkReady(false)) {
                    com.smartdigimkt.l7.b.a().e(new b());
                } else {
                    this.isLoading = true;
                    com.smartdigimkt.l7.b.a().g(new c(sDMAdRequest));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void setListener(SDMSplashListener sDMSplashListener) {
        this.mDevListener = sDMSplashListener;
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMAdHandler
    public void notifyLoss(SDMLossInfo sDMLossInfo) {
        sendLoss(sDMLossInfo);
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMAdHandler
    public void notifyWin(SDMWinInfo sDMWinInfo) {
        sendWin(sDMWinInfo);
    }
}
