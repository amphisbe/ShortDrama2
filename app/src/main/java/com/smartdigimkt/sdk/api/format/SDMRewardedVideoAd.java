package com.smartdigimkt.sdk.api.format;

import android.app.Activity;
import android.content.Context;
import com.smartdigimkt.f5.f;
import com.smartdigimkt.m6.a;
import com.smartdigimkt.q8.i;
import com.smartdigimkt.q8.j;
import com.smartdigimkt.q8.k;
import com.smartdigimkt.sdk.api.AdError;
import com.smartdigimkt.sdk.api.SDMAdRequest;
import com.smartdigimkt.v3.h;
import com.smartdigimkt.y4.g;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class SDMRewardedVideoAd extends j implements SDMAdHandler {
    protected Context mContext;
    private SDMRewardVideoListener mDevListener;
    protected String mPlacementId;
    private final i mSdmAdLoadManager;
    private volatile boolean isLoading = false;
    private final k mLoadListener = new a();

    public class a implements k<com.smartdigimkt.y4.c> {

        /* JADX INFO: renamed from: com.smartdigimkt.sdk.api.format.SDMRewardedVideoAd$a$a, reason: collision with other inner class name */
        public class RunnableC0857a implements Runnable {
            public RunnableC0857a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (SDMRewardedVideoAd.this.mDevListener != null) {
                    SDMRewardedVideoAd.this.mDevListener.onAdLoaded();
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
                if (SDMRewardedVideoAd.this.mDevListener != null) {
                    SDMRewardedVideoAd.this.mDevListener.onAdLoadFail(this.val$adError);
                }
            }
        }

        public a() {
        }

        @Override // com.smartdigimkt.q8.k
        public void onAdLoadFail(AdError adError) {
            SDMRewardedVideoAd.this.printAdStatusLog(a.r.b, a.r.o, adError != null ? adError.getErrorInfo() : "", adError);
            synchronized (((j) SDMRewardedVideoAd.this).mLock) {
                SDMRewardedVideoAd.this.isLoading = false;
            }
            com.smartdigimkt.l7.b.a().e(new b(adError));
        }

        @Override // com.smartdigimkt.q8.k
        public void onAdLoaded(com.smartdigimkt.y4.c cVar) {
            synchronized (((j) SDMRewardedVideoAd.this).mLock) {
                SDMRewardedVideoAd.this.isLoading = false;
                ((j) SDMRewardedVideoAd.this).mCacheAd = cVar;
            }
            SDMRewardedVideoAd.this.printAdStatusLog(a.r.b, "success", "");
            com.smartdigimkt.l7.b.a().e(new RunnableC0857a());
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SDMRewardedVideoAd.this.mDevListener != null) {
                SDMRewardedVideoAd.this.mDevListener.onAdLoadFail(com.smartdigimkt.v7.b.a("10004"));
            }
        }
    }

    public class c implements f {
        @Override // com.smartdigimkt.f5.e
        public void onVideoAdPlayStart() {
        }

        public c() {
        }

        @Override // com.smartdigimkt.f5.a
        public void onAdClick(com.smartdigimkt.f5.j jVar) {
            SDMRewardedVideoAd.this.printAdStatusLog("click", "success", "");
            if (SDMRewardedVideoAd.this.mDevListener != null) {
                SDMRewardedVideoAd.this.mDevListener.onAdClick();
            }
        }

        @Override // com.smartdigimkt.f5.a
        public void onAdClosed() {
            SDMRewardedVideoAd.this.printAdStatusLog("close", "success", "");
            if (SDMRewardedVideoAd.this.mDevListener != null) {
                SDMRewardedVideoAd.this.mDevListener.onAdClose();
            }
        }

        @Override // com.smartdigimkt.f5.a
        public void onAdShow(com.smartdigimkt.f5.j jVar) {
            SDMRewardedVideoAd.this.printAdStatusLog("impression", "success", "");
            SDMRewardedVideoAd.this.printAdStatusLog(a.r.f, "success", "");
            if (SDMRewardedVideoAd.this.mDevListener != null) {
                SDMRewardedVideoAd.this.mDevListener.onAdPlayStart();
            }
        }

        @Override // com.smartdigimkt.f5.a
        public void onDeeplinkCallback(boolean z) {
            SDMRewardedVideoAd.this.printAdStatusLog(a.r.j, z ? "success" : a.r.o, "");
            if (SDMRewardedVideoAd.this.mDevListener != null) {
                SDMRewardedVideoAd.this.mDevListener.onDeeplinkCallback(z);
            }
        }

        @Override // com.smartdigimkt.f5.e
        public void onRewarded() {
            SDMRewardedVideoAd.this.printAdStatusLog("rewarded", "success", "");
            if (SDMRewardedVideoAd.this.mDevListener != null) {
                SDMRewardedVideoAd.this.mDevListener.onAdReward();
            }
        }

        @Override // com.smartdigimkt.f5.a
        public void onShowFailed(h hVar) {
            String strB = hVar != null ? hVar.b() : "";
            SDMRewardedVideoAd.this.printAdStatusLog(a.r.l, a.r.o, hVar != null ? hVar.c() : "", new com.smartdigimkt.v7.a(hVar != null ? hVar.a() : "", strB));
            if (SDMRewardedVideoAd.this.mDevListener != null) {
                SDMRewardedVideoAd.this.mDevListener.onAdPlayFailed(com.smartdigimkt.v7.b.a(com.smartdigimkt.v7.b.l, strB));
            }
        }

        @Override // com.smartdigimkt.f5.e
        public void onVideoAdPlayEnd() {
            SDMRewardedVideoAd.this.printAdStatusLog(a.r.g, "success", "");
            if (SDMRewardedVideoAd.this.mDevListener != null) {
                SDMRewardedVideoAd.this.mDevListener.onAdPlayEnd();
            }
        }
    }

    @Override // com.smartdigimkt.q8.j
    public int getFormat() {
        return 1;
    }

    public void load() {
        load(null);
    }

    public void show(Activity activity) {
        if (!checkReady(false)) {
            SDMRewardVideoListener sDMRewardVideoListener = this.mDevListener;
            if (sDMRewardVideoListener != null) {
                sDMRewardVideoListener.onAdPlayFailed(com.smartdigimkt.v7.b.a(com.smartdigimkt.v7.b.l, "show fail without ad cache"));
                return;
            }
            return;
        }
        notifyShow();
        com.smartdigimkt.y4.c cVar = this.mCacheAd;
        if (cVar instanceof g) {
            cVar.a(new c());
            printApiLog("show", "start", "");
            ((g) this.mCacheAd).a(activity);
            return;
        }
        SDMRewardVideoListener sDMRewardVideoListener2 = this.mDevListener;
        if (sDMRewardVideoListener2 != null) {
            sDMRewardVideoListener2.onAdPlayFailed(com.smartdigimkt.v7.b.a(com.smartdigimkt.v7.b.l, "show fail by " + this.mCacheAd));
        }
    }

    @Override // com.smartdigimkt.q8.j
    public String getPlacementId() {
        return this.mPlacementId;
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMAdHandler
    public SDMAd getSDMAd() {
        com.smartdigimkt.y4.c cVar = this.mCacheAd;
        if (cVar != null) {
            return com.smartdigimkt.q8.g.a(cVar);
        }
        return null;
    }

    public void load(SDMAdRequest sDMAdRequest) {
        synchronized (this.mLock) {
            try {
                if (this.isLoading) {
                    com.smartdigimkt.l7.b.a().e(new b());
                } else if (checkReady(false)) {
                    this.mLoadListener.onAdLoaded(this.mCacheAd);
                } else {
                    this.isLoading = true;
                    this.mSdmAdLoadManager.a(this.mContext, this.mLoadListener, sDMAdRequest);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void setListener(SDMRewardVideoListener sDMRewardVideoListener) {
        this.mDevListener = sDMRewardVideoListener;
    }

    public SDMRewardedVideoAd(Context context, String str) {
        this.mPlacementId = str;
        if (context != null) {
            this.mContext = context.getApplicationContext();
        }
        this.mSdmAdLoadManager = new i(1, str);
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
