package com.smartdigimkt.sdk.api.format.myoffer;

import android.content.Context;
import android.view.ViewGroup;
import com.smartdigimkt.f5.j;
import com.smartdigimkt.h5.g;
import com.smartdigimkt.q8.l;
import com.smartdigimkt.q8.m;
import com.smartdigimkt.sdk.api.AdError;
import com.smartdigimkt.sdk.api.SDMAdRequest;
import com.smartdigimkt.sdk.api.format.SDMSplashListener;
import com.smartdigimkt.v3.h;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class SDMMyOfferSplashAd extends m {
    private volatile boolean isLoading;
    protected Context mContext;
    private SDMSplashListener mDevListener;
    protected long mFetchAdTimeout;
    protected String mPlacementId;
    private l mSdmAdLoadManager;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SDMMyOfferSplashAd.this.mDevListener != null) {
                SDMMyOfferSplashAd.this.mDevListener.onAdLoadFail(com.smartdigimkt.v7.b.a("10004"));
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SDMMyOfferSplashAd.this.mDevListener != null) {
                SDMMyOfferSplashAd.this.mDevListener.onAdLoaded(false);
            }
        }
    }

    public class c implements Runnable {
        final /* synthetic */ SDMAdRequest val$adRequest;

        public class a extends com.smartdigimkt.q8.b<com.smartdigimkt.h5.c> {

            /* JADX INFO: renamed from: com.smartdigimkt.sdk.api.format.myoffer.SDMMyOfferSplashAd$c$a$a, reason: collision with other inner class name */
            public class RunnableC0865a implements Runnable {
                final /* synthetic */ boolean val$isTimeout;

                public RunnableC0865a(boolean z) {
                    this.val$isTimeout = z;
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (SDMMyOfferSplashAd.this.mDevListener != null) {
                        SDMMyOfferSplashAd.this.mDevListener.onAdLoaded(this.val$isTimeout);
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
                    if (SDMMyOfferSplashAd.this.mDevListener != null) {
                        SDMMyOfferSplashAd.this.mDevListener.onAdLoadFail(this.val$adError);
                    }
                }
            }

            /* JADX INFO: renamed from: com.smartdigimkt.sdk.api.format.myoffer.SDMMyOfferSplashAd$c$a$c, reason: collision with other inner class name */
            public class RunnableC0866c implements Runnable {
                public RunnableC0866c() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (SDMMyOfferSplashAd.this.mDevListener != null) {
                        SDMMyOfferSplashAd.this.mDevListener.onAdLoadTimeout();
                    }
                }
            }

            public a() {
            }

            @Override // com.smartdigimkt.q8.b
            public void onAdLoadFail(String str, AdError adError) {
                if (adError != null) {
                    adError.getErrorInfo();
                }
                synchronized (((m) SDMMyOfferSplashAd.this).mLock) {
                    SDMMyOfferSplashAd.this.isLoading = false;
                }
                com.smartdigimkt.l7.b.a().e(new b(adError));
            }

            @Override // com.smartdigimkt.q8.b
            public void onAdLoaded(String str, boolean z, com.smartdigimkt.h5.c cVar) {
                synchronized (((m) SDMMyOfferSplashAd.this).mLock) {
                    SDMMyOfferSplashAd.this.isLoading = false;
                    ((m) SDMMyOfferSplashAd.this).mCacheAd = cVar;
                }
                com.smartdigimkt.l7.b.a().e(new RunnableC0865a(z));
            }

            @Override // com.smartdigimkt.q8.b
            public void onTimeout(String str) {
                com.smartdigimkt.l7.b.a().e(new RunnableC0866c());
            }
        }

        public c(SDMAdRequest sDMAdRequest) {
            this.val$adRequest = sDMAdRequest;
        }

        @Override // java.lang.Runnable
        public void run() {
            long j = SDMMyOfferSplashAd.this.mFetchAdTimeout;
            if (j <= 0) {
                j = 10000;
            }
            a aVar = new a();
            aVar.startCountDown(j);
            SDMMyOfferSplashAd.this.mSdmAdLoadManager.a(SDMMyOfferSplashAd.this.mContext, aVar, this.val$adRequest);
        }
    }

    public class d implements com.smartdigimkt.f5.a {
        final /* synthetic */ WeakReference val$finalCacheSplash;

        public d(WeakReference weakReference) {
            this.val$finalCacheSplash = weakReference;
        }

        @Override // com.smartdigimkt.f5.a
        public void onAdClick(j jVar) {
            if (SDMMyOfferSplashAd.this.mDevListener != null) {
                SDMMyOfferSplashAd.this.mDevListener.onAdClick();
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x002d  */
        @Override // com.smartdigimkt.f5.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void onAdClosed() {
            /*
                r3 = this;
                java.lang.ref.WeakReference r0 = r3.val$finalCacheSplash
                if (r0 == 0) goto L30
                java.lang.Object r0 = r0.get()
                com.smartdigimkt.h5.g r0 = (com.smartdigimkt.h5.g) r0
                if (r0 == 0) goto L30
                java.util.Map r0 = r0.d()
                if (r0 == 0) goto L30
                java.lang.String r1 = "close_scene"
                r2 = 1
                int r0 = com.smartdigimkt.n8.h.a(r0, r1, r2)     // Catch: java.lang.Throwable -> L30
                r1 = 3
                r2 = 2
                if (r0 == r2) goto L31
                if (r0 == r1) goto L2d
                r1 = 5
                if (r0 == r1) goto L2d
                r1 = 6
                if (r0 == r1) goto L2b
                r1 = 10
                if (r0 == r1) goto L2d
                r1 = r2
                goto L31
            L2b:
                r1 = 4
                goto L31
            L2d:
                r1 = 99
                goto L31
            L30:
                r1 = 0
            L31:
                com.smartdigimkt.sdk.api.format.myoffer.SDMMyOfferSplashAd r0 = com.smartdigimkt.sdk.api.format.myoffer.SDMMyOfferSplashAd.this
                com.smartdigimkt.sdk.api.format.SDMSplashListener r0 = com.smartdigimkt.sdk.api.format.myoffer.SDMMyOfferSplashAd.access$000(r0)
                if (r0 == 0) goto L47
                com.smartdigimkt.sdk.api.format.myoffer.SDMMyOfferSplashAd r0 = com.smartdigimkt.sdk.api.format.myoffer.SDMMyOfferSplashAd.this
                com.smartdigimkt.sdk.api.format.SDMSplashListener r0 = com.smartdigimkt.sdk.api.format.myoffer.SDMMyOfferSplashAd.access$000(r0)
                com.smartdigimkt.sdk.api.format.SDMSplashAdExtraInfo r2 = new com.smartdigimkt.sdk.api.format.SDMSplashAdExtraInfo
                r2.<init>(r1)
                r0.onAdClose(r2)
            L47:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.sdk.api.format.myoffer.SDMMyOfferSplashAd.d.onAdClosed():void");
        }

        @Override // com.smartdigimkt.f5.a
        public void onAdShow(j jVar) {
            if (SDMMyOfferSplashAd.this.mDevListener != null) {
                SDMMyOfferSplashAd.this.mDevListener.onAdShow();
            }
        }

        @Override // com.smartdigimkt.f5.a
        public void onDeeplinkCallback(boolean z) {
            if (SDMMyOfferSplashAd.this.mDevListener != null) {
                SDMMyOfferSplashAd.this.mDevListener.onDeeplinkCallback(z);
            }
        }

        @Override // com.smartdigimkt.f5.a
        public void onShowFailed(h hVar) {
            String strB = hVar != null ? hVar.b() : "";
            if (SDMMyOfferSplashAd.this.mDevListener != null) {
                SDMMyOfferSplashAd.this.mDevListener.onAdShowFail(com.smartdigimkt.v7.b.a(com.smartdigimkt.v7.b.l, strB));
            }
        }
    }

    public SDMMyOfferSplashAd(Context context, String str) {
        this(context, str, 0L);
    }

    @Override // com.smartdigimkt.q8.m
    public int getFormat() {
        return 4;
    }

    public void load() {
        load(null);
    }

    public SDMMyOfferSplashAd(Context context, String str, long j) {
        this.isLoading = false;
        this.mPlacementId = str;
        this.mFetchAdTimeout = j;
        if (context != null) {
            this.mContext = context.getApplicationContext();
        }
        this.mSdmAdLoadManager = new l(4, str);
    }

    public Map<String, Object> getExtraInfoMap() {
        com.smartdigimkt.h5.c cVar = this.mCacheAd;
        if (cVar != null) {
            return com.smartdigimkt.m3.c.a(cVar);
        }
        return null;
    }

    @Override // com.smartdigimkt.q8.m
    public String getPlacementId() {
        return this.mPlacementId;
    }

    public boolean isSupportCustomSkipView() {
        com.smartdigimkt.h5.c cVar = this.mCacheAd;
        return cVar != null && (cVar instanceof g);
    }

    public void load(SDMAdRequest sDMAdRequest) {
        synchronized (this.mLock) {
            try {
                if (this.isLoading) {
                    com.smartdigimkt.l7.b.a().e(new a());
                } else if (checkReady()) {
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

    public void show(ViewGroup viewGroup) {
        if (checkReady()) {
            notifyShow();
            if (this.mCacheAd instanceof g) {
                ((g) this.mCacheAd).a(new d(new WeakReference((g) this.mCacheAd)));
                ((g) this.mCacheAd).a(viewGroup);
                return;
            }
            SDMSplashListener sDMSplashListener = this.mDevListener;
            if (sDMSplashListener != null) {
                sDMSplashListener.onAdShowFail(com.smartdigimkt.v7.b.a(com.smartdigimkt.v7.b.l, "show fail by " + this.mCacheAd));
                return;
            }
            return;
        }
        SDMSplashListener sDMSplashListener2 = this.mDevListener;
        if (sDMSplashListener2 != null) {
            sDMSplashListener2.onAdShowFail(com.smartdigimkt.v7.b.a(com.smartdigimkt.v7.b.l, "show fail without ad cache"));
        }
    }
}
