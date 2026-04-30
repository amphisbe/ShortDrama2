package com.thinkup.banner.api;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.thinkup.banner.o.n;
import com.thinkup.banner.o.o0;
import com.thinkup.banner.unitgroup.api.CustomBannerAdapter;
import com.thinkup.core.api.AdError;
import com.thinkup.core.api.ErrorCode;
import com.thinkup.core.api.TUAdInfo;
import com.thinkup.core.api.TUAdMultipleLoadedListener;
import com.thinkup.core.api.TUAdRequest;
import com.thinkup.core.api.TUAdRevenueListener;
import com.thinkup.core.api.TUAdSourceStatusListener;
import com.thinkup.core.api.TUAdStatusInfo;
import com.thinkup.core.api.TUBaseAdAdapter;
import com.thinkup.core.api.TUCustomContentResult;
import com.thinkup.core.api.TUEventInterface;
import com.thinkup.core.api.TUNativeAdCustomRender;
import com.thinkup.core.api.TUNetworkConfirmInfo;
import com.thinkup.core.api.TURequestingInfo;
import com.thinkup.core.api.TUShowConfig;
import com.thinkup.core.basead.adx.api.TUAdxBidFloorInfo;
import com.thinkup.core.basead.adx.api.TUAdxSetting;
import com.thinkup.core.common.n.mn;
import com.thinkup.core.common.n.mo;
import com.thinkup.core.common.n.o0m;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.on.ono;
import com.thinkup.core.common.oo0.m0;
import com.thinkup.core.common.ooo;
import com.thinkup.core.common.ooo.m.m;
import com.thinkup.core.common.ooo.m0m;
import com.thinkup.core.common.ooo.nn;
import com.thinkup.core.common.ooo.o.om;
import com.thinkup.core.common.ooo.omn;
import com.thinkup.core.oo.n0;
import com.thinkup.core.oo.nm;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class TUBannerView extends FrameLayout implements n {
    private final String TAG;
    com.thinkup.core.common.n.o adLoadListener;
    public TUAdMultipleLoadedListener adMultipleLoadedListener;
    private TUAdxBidFloorInfo adxBidFloorInfo;
    private boolean canRenderBanner;
    boolean hasTouchWindow;
    com.thinkup.core.common.ooo.o.n impressionTracker;
    boolean isShowCall;
    private com.thinkup.banner.o.o mAdLoadManager;
    private TUAdRequest mAdRequest;
    com.thinkup.core.common.n.n mAdSourceEventListener;
    private com.thinkup.banner.m.o mBannerRefreshTimer;
    CustomBannerAdapter mCustomBannerAd;
    TUAdSourceStatusListener mDeveloperStatusListener;
    TUEventInterface mDownloadListener;
    private o0 mInnerBannerListener;
    boolean mIsRefresh;
    private com.thinkup.core.common.mn.oo.o.n mLastShowBannerView;
    private TUBannerListener mListener;
    private TUAdMultipleLoadedListener mMultipleLoadedListener;
    private String mPlacementId;
    private TUAdRevenueListener mRevenueListener;
    private String mScenario;
    private String mShowCustomExt;
    Map<String, Object> mTKExtraMap;
    private TUCustomContentResult mTUCustomContentResult;
    private TUNativeAdCustomRender nativeAdCustomRender;
    om.m visibilityChecker;

    public static class o {
        static final int AD_LOADED = 0;
        static final int AUTO_REFRESH = 1;
        static final int ON_ATTACH_TO_WINDOW = 2;
        static final int ON_VISIBILITY_CHANGED = 3;
        static final int ON_WINDOW_FOCUS_CHANGED = 4;

        private o() {
        }
    }

    public TUBannerView(Context context) {
        super(context);
        this.TAG = TUBannerView.class.getSimpleName();
        this.mScenario = "";
        this.mShowCustomExt = "";
        this.hasTouchWindow = false;
        this.mIsRefresh = false;
        this.mInnerBannerListener = new o0() { // from class: com.thinkup.banner.api.TUBannerView.1
            @Override // com.thinkup.banner.o.o0
            public void onBannerClicked(final CustomBannerAdapter customBannerAdapter) {
                o0n.m().m(new Runnable() { // from class: com.thinkup.banner.api.TUBannerView.1.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (TUBannerView.this.mListener != null) {
                            TUBannerView.this.mListener.onBannerClicked(mn.o(customBannerAdapter));
                        }
                    }
                });
            }

            @Override // com.thinkup.banner.o.o0
            public void onBannerClose(final CustomBannerAdapter customBannerAdapter) {
                o0n.m().m(new Runnable() { // from class: com.thinkup.banner.api.TUBannerView.1.3
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (TUBannerView.this.mListener != null) {
                            TUBannerView.this.mListener.onBannerClose(mn.o(customBannerAdapter));
                        }
                    }
                });
                if (!TUAdxSetting.getInstance().isAdxNetworkMode(TUBannerView.this.mPlacementId)) {
                    TUBannerView.this.canRenderBanner = true;
                    TUBannerView tUBannerView = TUBannerView.this;
                    tUBannerView.loadAd(1, tUBannerView.mAdRequest);
                }
            }

            @Override // com.thinkup.banner.o.o0
            public void onBannerShow(final CustomBannerAdapter customBannerAdapter, final boolean z) {
                o0n.m().m(new Runnable() { // from class: com.thinkup.banner.api.TUBannerView.1.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        mn mnVarO = mn.o(customBannerAdapter);
                        if (TUBannerView.this.mRevenueListener != null) {
                            TUBannerView.this.mRevenueListener.onAdRevenuePaid(mnVarO);
                        }
                        if (TUBannerView.this.mListener != null) {
                            if (customBannerAdapter == null || !z) {
                                TUBannerView.this.mListener.onBannerShow(mnVarO);
                            } else {
                                TUBannerView.this.mListener.onBannerAutoRefreshed(mnVarO);
                            }
                        }
                    }
                });
            }

            @Override // com.thinkup.banner.o.o0
            public void onDeeplinkCallback(final CustomBannerAdapter customBannerAdapter, final boolean z) {
                o0n.m().m(new Runnable() { // from class: com.thinkup.banner.api.TUBannerView.1.4
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (TUBannerView.this.mListener == null || !(TUBannerView.this.mListener instanceof TUBannerExListener)) {
                            return;
                        }
                        ((TUBannerExListener) TUBannerView.this.mListener).onDeeplinkCallback(TUBannerView.this.mIsRefresh, mn.o(customBannerAdapter), z);
                    }
                });
            }

            @Override // com.thinkup.banner.o.o0
            public void onDownloadConfirm(final Context context2, final CustomBannerAdapter customBannerAdapter, final TUNetworkConfirmInfo tUNetworkConfirmInfo) {
                o0n.m().m(new Runnable() { // from class: com.thinkup.banner.api.TUBannerView.1.5
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (TUBannerView.this.mListener == null || !(TUBannerView.this.mListener instanceof TUBannerExListener)) {
                            return;
                        }
                        ((TUBannerExListener) TUBannerView.this.mListener).onDownloadConfirm(context2, mn.o(customBannerAdapter), tUNetworkConfirmInfo);
                    }
                });
            }
        };
        this.adLoadListener = new com.thinkup.core.common.n.o() { // from class: com.thinkup.banner.api.TUBannerView.2
            @Override // com.thinkup.core.common.n.o
            public void onAdLoaded() {
                TUBannerView.this.isShowCall = true;
                o0n.m().m(new Runnable() { // from class: com.thinkup.banner.api.TUBannerView.2.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            o0n.m();
                        } catch (Throwable unused) {
                        }
                        if (TUBannerView.this.mListener != null) {
                            TUBannerView tUBannerView = TUBannerView.this;
                            if (!tUBannerView.mIsRefresh) {
                                tUBannerView.mListener.onBannerLoaded();
                            }
                        }
                        TUBannerView.this.controlShow(0);
                    }
                });
            }

            @Override // com.thinkup.core.common.n.o
            public void onAdLoadFail(final AdError adError) {
                o0n.m().m(new Runnable() { // from class: com.thinkup.banner.api.TUBannerView.2.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (TUBannerView.this.mListener == null || !TUBannerView.this.canRenderBanner) {
                            return;
                        }
                        TUBannerView tUBannerView = TUBannerView.this;
                        if (tUBannerView.mIsRefresh) {
                            tUBannerView.mListener.onBannerAutoRefreshFail(adError);
                        } else {
                            tUBannerView.mListener.onBannerFailed(adError);
                        }
                    }
                });
                if (TUBannerView.this.mAdLoadManager != null && TUBannerView.this.isInView() && !TUBannerView.this.mBannerRefreshTimer.o()) {
                    String unused = TUBannerView.this.TAG;
                    TUBannerView.this.mBannerRefreshTimer.m();
                }
            }
        };
        this.adMultipleLoadedListener = new TUAdMultipleLoadedListener() { // from class: com.thinkup.banner.api.TUBannerView.3
            @Override // com.thinkup.core.api.TUAdMultipleLoadedListener
            public void onAdMultipleLoaded(final TURequestingInfo tURequestingInfo) {
                o0n.m().m(new Runnable() { // from class: com.thinkup.banner.api.TUBannerView.3.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (TUBannerView.this.mMultipleLoadedListener != null) {
                            TUBannerView.this.mMultipleLoadedListener.onAdMultipleLoaded(tURequestingInfo);
                        }
                    }
                });
            }
        };
        this.mBannerRefreshTimer = new com.thinkup.banner.m.o(this);
    }

    public static void entryAdScenario(String str, String str2) {
        entryAdScenario(str, str2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void renderBannerView(com.thinkup.core.common.on.o r13, boolean r14) {
        /*
            Method dump skipped, instruction units count: 385
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.banner.api.TUBannerView.renderBannerView(com.thinkup.core.common.on.o, boolean):void");
    }

    public void loadAd() {
        loadAd(null);
    }

    @Override // com.thinkup.banner.o.n
    public void timeUpRefreshView() {
        this.isShowCall = true;
        this.canRenderBanner = true;
        if (isShowToReload()) {
            controlShow(1);
        } else {
            loadAd(1, this.mAdRequest);
        }
    }

    private boolean checkVisibilityPercent() {
        if (this.visibilityChecker == null) {
            this.visibilityChecker = new om.m(1);
        }
        if (getParent() != null) {
            return this.visibilityChecker.o((View) getParent(), this, 80, 0);
        }
        return false;
    }

    public static void entryAdScenario(String str, String str2, Map<String, Object> map) {
        o0n.m().o(str, str2, "2", map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.thinkup.core.common.on.o getBannerCache(boolean z) {
        ono cacheCheckInfo = getCacheCheckInfo(this.mTKExtraMap);
        com.thinkup.banner.o.o oVar = this.mAdLoadManager;
        if (oVar != null) {
            return oVar.o(getContext(), z, cacheCheckInfo);
        }
        return null;
    }

    private ono getCacheCheckInfo(Map<String, Object> map) {
        ono onoVar = new ono();
        onoVar.o(map);
        onoVar.o(this.mAdRequest);
        return onoVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isInView() {
        if (this.hasTouchWindow && isShown()) {
            return this.mCustomBannerAd == null || checkVisibilityPercent();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isRefreshOpen() {
        n0 n0VarO;
        return (TextUtils.isEmpty(this.mPlacementId) || (n0VarO = nm.o(getContext().getApplicationContext()).o(this.mPlacementId)) == null || n0VarO.o00o() != 1) ? false : true;
    }

    private boolean isShowToReload() {
        n0 n0VarO;
        if (TextUtils.isEmpty(this.mPlacementId) || (n0VarO = nm.o(getContext().getApplicationContext()).o(this.mPlacementId)) == null) {
            return false;
        }
        int iM0 = n0VarO.m0();
        return -1 == iM0 || 1 == iM0;
    }

    private void registerDelayShow(View view, final Context context, final com.thinkup.core.common.on.o oVar, CustomBannerAdapter customBannerAdapter, final boolean z) {
        if (view == null) {
            view = this;
        }
        com.thinkup.core.common.ooo.o.n nVar = this.impressionTracker;
        if (nVar != null) {
            nVar.o(view, new com.thinkup.core.common.ooo.o.o() { // from class: com.thinkup.banner.api.TUBannerView.4
                @Override // com.thinkup.core.common.ooo.o.o, com.thinkup.core.common.ooo.o.m
                public final int getImpressionMinPercentageViewed() {
                    return 50;
                }

                @Override // com.thinkup.core.common.ooo.o.o, com.thinkup.core.common.ooo.o.m
                public final int getImpressionMinTimeViewed() {
                    return 0;
                }

                @Override // com.thinkup.core.common.ooo.o.o, com.thinkup.core.common.ooo.o.m
                public final void recordImpression(View view2) {
                    TUBannerView.this.notifyBannerShow(context, oVar, z);
                }
            });
        }
    }

    public List<TUAdInfo> checkValidAdCaches() {
        com.thinkup.banner.o.o oVar = this.mAdLoadManager;
        if (oVar != null) {
            return oVar.o(getContext());
        }
        return null;
    }

    public void controlShow(int i) {
        if (this.mAdLoadManager == null) {
            return;
        }
        final boolean z = this.mIsRefresh;
        m.o().m(new Runnable() { // from class: com.thinkup.banner.api.TUBannerView.5
            /* JADX WARN: Removed duplicated region for block: B:31:0x0083  */
            /* JADX WARN: Removed duplicated region for block: B:33:0x0086 A[Catch: all -> 0x003b, TryCatch #0 {all -> 0x003b, blocks: (B:4:0x0007, B:6:0x000f, B:8:0x0019, B:10:0x0021, B:33:0x0086, B:35:0x008e, B:37:0x009d, B:13:0x003d, B:15:0x0043, B:19:0x004b, B:20:0x0051, B:22:0x0059, B:24:0x0061, B:26:0x006d, B:28:0x007c, B:36:0x0098), top: B:41:0x0007 }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void run() {
                /*
                    r5 = this;
                    com.thinkup.banner.api.TUBannerView r0 = com.thinkup.banner.api.TUBannerView.this
                    com.thinkup.banner.o.o r0 = com.thinkup.banner.api.TUBannerView.access$700(r0)
                    monitor-enter(r0)
                    com.thinkup.banner.api.TUBannerView r1 = com.thinkup.banner.api.TUBannerView.this     // Catch: java.lang.Throwable -> L3b
                    boolean r1 = com.thinkup.banner.api.TUBannerView.access$300(r1)     // Catch: java.lang.Throwable -> L3b
                    if (r1 == 0) goto L98
                    com.thinkup.banner.api.TUBannerView r1 = com.thinkup.banner.api.TUBannerView.this     // Catch: java.lang.Throwable -> L3b
                    r2 = 1
                    com.thinkup.core.common.on.o r1 = com.thinkup.banner.api.TUBannerView.access$600(r1, r2)     // Catch: java.lang.Throwable -> L3b
                    r3 = 0
                    if (r1 == 0) goto L51
                    com.thinkup.banner.api.TUBannerView r4 = com.thinkup.banner.api.TUBannerView.this     // Catch: java.lang.Throwable -> L3b
                    boolean r4 = com.thinkup.banner.api.TUBannerView.access$800(r4)     // Catch: java.lang.Throwable -> L3b
                    if (r4 == 0) goto L3d
                    int r4 = r1.n()     // Catch: java.lang.Throwable -> L3b
                    int r4 = r4 + r2
                    r1.o(r4)     // Catch: java.lang.Throwable -> L3b
                    com.thinkup.banner.api.TUBannerView r2 = com.thinkup.banner.api.TUBannerView.this     // Catch: java.lang.Throwable -> L3b
                    com.thinkup.banner.api.TUBannerView.access$302(r2, r3)     // Catch: java.lang.Throwable -> L3b
                    com.thinkup.core.common.n.o0n r2 = com.thinkup.core.common.n.o0n.m()     // Catch: java.lang.Throwable -> L3b
                    com.thinkup.banner.api.TUBannerView$5$1 r4 = new com.thinkup.banner.api.TUBannerView$5$1     // Catch: java.lang.Throwable -> L3b
                    r4.<init>()     // Catch: java.lang.Throwable -> L3b
                    r2.m(r4)     // Catch: java.lang.Throwable -> L3b
                    goto L83
                L3b:
                    r1 = move-exception
                    goto L9f
                L3d:
                    com.thinkup.banner.api.TUBannerView r1 = com.thinkup.banner.api.TUBannerView.this     // Catch: java.lang.Throwable -> L3b
                    boolean r4 = r1.hasTouchWindow     // Catch: java.lang.Throwable -> L3b
                    if (r4 == 0) goto L4a
                    boolean r1 = r1.isShown()     // Catch: java.lang.Throwable -> L3b
                    if (r1 == 0) goto L4a
                    goto L4b
                L4a:
                    r2 = r3
                L4b:
                    com.thinkup.banner.api.TUBannerView r1 = com.thinkup.banner.api.TUBannerView.this     // Catch: java.lang.Throwable -> L3b
                    com.thinkup.banner.api.TUBannerView.access$1000(r1)     // Catch: java.lang.Throwable -> L3b
                    goto L84
                L51:
                    com.thinkup.banner.api.TUBannerView r1 = com.thinkup.banner.api.TUBannerView.this     // Catch: java.lang.Throwable -> L3b
                    boolean r1 = com.thinkup.banner.api.TUBannerView.access$1400(r1)     // Catch: java.lang.Throwable -> L3b
                    if (r1 == 0) goto L83
                    com.thinkup.banner.api.TUBannerView r1 = com.thinkup.banner.api.TUBannerView.this     // Catch: java.lang.Throwable -> L3b
                    com.thinkup.banner.o.o r1 = com.thinkup.banner.api.TUBannerView.access$700(r1)     // Catch: java.lang.Throwable -> L3b
                    if (r1 == 0) goto L83
                    com.thinkup.banner.api.TUBannerView r1 = com.thinkup.banner.api.TUBannerView.this     // Catch: java.lang.Throwable -> L3b
                    com.thinkup.banner.o.o r1 = com.thinkup.banner.api.TUBannerView.access$700(r1)     // Catch: java.lang.Throwable -> L3b
                    boolean r1 = r1.m()     // Catch: java.lang.Throwable -> L3b
                    if (r1 != 0) goto L83
                    com.thinkup.banner.api.TUBannerView r1 = com.thinkup.banner.api.TUBannerView.this     // Catch: java.lang.Throwable -> L3b
                    com.thinkup.core.api.TUAdRequest r4 = com.thinkup.banner.api.TUBannerView.access$400(r1)     // Catch: java.lang.Throwable -> L3b
                    com.thinkup.banner.api.TUBannerView.access$500(r1, r2, r4)     // Catch: java.lang.Throwable -> L3b
                    com.thinkup.banner.api.TUBannerView r1 = com.thinkup.banner.api.TUBannerView.this     // Catch: java.lang.Throwable -> L3b
                    boolean r4 = r1.hasTouchWindow     // Catch: java.lang.Throwable -> L3b
                    if (r4 == 0) goto L83
                    boolean r1 = r1.isShown()     // Catch: java.lang.Throwable -> L3b
                    if (r1 == 0) goto L83
                    goto L84
                L83:
                    r2 = r3
                L84:
                    if (r2 == 0) goto L9d
                    com.thinkup.banner.api.TUBannerView r1 = com.thinkup.banner.api.TUBannerView.this     // Catch: java.lang.Throwable -> L3b
                    com.thinkup.banner.m.o r1 = com.thinkup.banner.api.TUBannerView.access$900(r1)     // Catch: java.lang.Throwable -> L3b
                    if (r1 == 0) goto L9d
                    com.thinkup.banner.api.TUBannerView r1 = com.thinkup.banner.api.TUBannerView.this     // Catch: java.lang.Throwable -> L3b
                    com.thinkup.banner.m.o r1 = com.thinkup.banner.api.TUBannerView.access$900(r1)     // Catch: java.lang.Throwable -> L3b
                    r1.m()     // Catch: java.lang.Throwable -> L3b
                    goto L9d
                L98:
                    com.thinkup.banner.api.TUBannerView r1 = com.thinkup.banner.api.TUBannerView.this     // Catch: java.lang.Throwable -> L3b
                    com.thinkup.banner.api.TUBannerView.access$1000(r1)     // Catch: java.lang.Throwable -> L3b
                L9d:
                    monitor-exit(r0)     // Catch: java.lang.Throwable -> L3b
                    return
                L9f:
                    monitor-exit(r0)
                    throw r1
                */
                throw new UnsupportedOperationException("Method not decompiled: com.thinkup.banner.api.TUBannerView.AnonymousClass5.run():void");
            }
        }, 2);
    }

    public void loadAd(TUAdRequest tUAdRequest) {
        loadAd(0, tUAdRequest);
    }

    public void setAdDownloadListener(TUEventInterface tUEventInterface) {
        o0m o0mVarN;
        this.mDownloadListener = tUEventInterface;
        if (this.mCustomBannerAd == null || (o0mVarN = o0n.m().n()) == null) {
            return;
        }
        CustomBannerAdapter customBannerAdapter = this.mCustomBannerAd;
        customBannerAdapter.setAdDownloadListener(o0mVarN.createDataFetchListener(customBannerAdapter, null, this.mDownloadListener));
    }

    public void setAdMultipleLoadedListener(TUAdMultipleLoadedListener tUAdMultipleLoadedListener) {
        this.mMultipleLoadedListener = tUAdMultipleLoadedListener;
    }

    public void setAdRevenueListener(TUAdRevenueListener tUAdRevenueListener) {
        this.mRevenueListener = tUAdRevenueListener;
    }

    public void setAdSourceStatusListener(TUAdSourceStatusListener tUAdSourceStatusListener) {
        if (this.mAdSourceEventListener == null) {
            this.mAdSourceEventListener = new com.thinkup.core.common.n.n();
        }
        this.mDeveloperStatusListener = tUAdSourceStatusListener;
        this.mAdSourceEventListener.setAdSourceStatusListener(tUAdSourceStatusListener);
    }

    @Deprecated
    public void setAdxBidFloorInfo(TUAdxBidFloorInfo tUAdxBidFloorInfo) {
        this.adxBidFloorInfo = tUAdxBidFloorInfo;
    }

    public void setBannerAdListener(TUBannerListener tUBannerListener) {
        this.mListener = tUBannerListener;
    }

    public void setLocalExtra(Map<String, Object> map) {
        if (TextUtils.isEmpty(this.mPlacementId)) {
            return;
        }
        ooo.o().o(this.mPlacementId, map);
    }

    public void setNativeAdCustomRender(TUNativeAdCustomRender tUNativeAdCustomRender) {
        this.nativeAdCustomRender = tUNativeAdCustomRender;
    }

    public void setShowConfig(TUShowConfig tUShowConfig) {
        if (tUShowConfig != null) {
            this.mScenario = tUShowConfig.getScenarioId();
            this.mShowCustomExt = tUShowConfig.getShowCustomExt();
            this.mTUCustomContentResult = tUShowConfig.getTUCustomContentResult();
        }
    }

    public void setTKExtra(Map<String, Object> map) {
        if (this.mTKExtraMap == null) {
            this.mTKExtraMap = new ConcurrentHashMap();
        }
        this.mTKExtraMap.clear();
        this.mTKExtraMap.putAll(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadAd(int i, TUAdRequest tUAdRequest) {
        omn.o(this.mPlacementId, mo.o0m.o00, mo.o0m.omo, mo.o0m.nn, "", true);
        if (this.adxBidFloorInfo != null) {
            if (tUAdRequest == null) {
                tUAdRequest = new TUAdRequest.Builder().setTUAdxBidFloorInfo(this.adxBidFloorInfo).build();
            } else if (tUAdRequest.getTUAdxBidFloorInfo() == null) {
                tUAdRequest.setAdxBidFloorInfo(this.adxBidFloorInfo);
            }
        }
        TUAdRequest tUAdRequest2 = tUAdRequest;
        this.mAdRequest = tUAdRequest2;
        this.mIsRefresh = i == 1;
        if (i == 0) {
            this.canRenderBanner = true;
        }
        com.thinkup.banner.o.o oVar = this.mAdLoadManager;
        if (oVar != null) {
            oVar.o(getContext(), i, this.adLoadListener, this.mAdSourceEventListener, this.adMultipleLoadedListener, this.mTKExtraMap, tUAdRequest2);
            return;
        }
        com.thinkup.core.common.n.o oVar2 = this.adLoadListener;
        if (oVar2 != null) {
            oVar2.onAdLoadFail(ErrorCode.getErrorCode(ErrorCode.exception, "", "placementId maybe is null"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyBannerImpression(final Context context, final TUBaseAdAdapter tUBaseAdAdapter, final boolean z) {
        final com.thinkup.core.common.on.n0 trackingInfo = tUBaseAdAdapter.getTrackingInfo();
        m.o().m(new Runnable() { // from class: com.thinkup.banner.api.TUBannerView.7
            @Override // java.lang.Runnable
            public void run() {
                com.thinkup.core.common.ooo.n.o().o(tUBaseAdAdapter);
                trackingInfo.o(tUBaseAdAdapter.getInternalNetworkInfoMap());
                omn.o(trackingInfo, mo.o0m.n, mo.o0m.no, "");
                m0m.m(trackingInfo, tUBaseAdAdapter);
                com.thinkup.core.common.oo0.n.o(context).o(4, trackingInfo, tUBaseAdAdapter.getUnitGroupInfo());
                o0n.m().m(new Runnable() { // from class: com.thinkup.banner.api.TUBannerView.7.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (TUBannerView.this.mListener != null) {
                            mn mnVarO = mn.o(tUBaseAdAdapter);
                            if (mnVarO != null && mnVarO.getNetworkFirmId() == -1) {
                                m0.o("Banner", tUBaseAdAdapter, null);
                            }
                            if (TUBannerView.this.mRevenueListener != null) {
                                TUBannerView.this.mRevenueListener.onAdRevenuePaid(mnVarO);
                            }
                            AnonymousClass7 anonymousClass7 = AnonymousClass7.this;
                            if (z) {
                                TUBannerView.this.mListener.onBannerAutoRefreshed(mnVarO);
                            } else {
                                TUBannerView.this.mListener.onBannerShow(mnVarO);
                            }
                        }
                    }
                });
            }
        }, 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyBannerShow(final Context context, final com.thinkup.core.common.on.o oVar, final boolean z) {
        final TUBaseAdAdapter tUBaseAdAdapterOo = oVar.oo();
        final com.thinkup.core.common.on.n0 trackingInfo = tUBaseAdAdapterOo.getTrackingInfo();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        m.o().m(new Runnable() { // from class: com.thinkup.banner.api.TUBannerView.6
            @Override // java.lang.Runnable
            public final void run() {
                if (trackingInfo != null) {
                    m0m.o(TUBannerView.this.getContext(), trackingInfo);
                    com.thinkup.core.common.o.o().o(context.getApplicationContext(), oVar);
                    com.thinkup.core.common.oo0.n.o(context).o(13, trackingInfo, tUBaseAdAdapterOo.getUnitGroupInfo(), jCurrentTimeMillis);
                    if (tUBaseAdAdapterOo.supportImpressionCallback()) {
                        return;
                    }
                    TUBannerView.this.notifyBannerImpression(context, tUBaseAdAdapterOo, z);
                }
            }
        }, 2);
    }

    public TUAdStatusInfo checkAdStatus() {
        if (o0n.m().on() != null && !TextUtils.isEmpty(o0n.m().o00()) && !TextUtils.isEmpty(o0n.m().o0o())) {
            com.thinkup.banner.o.o oVar = this.mAdLoadManager;
            if (oVar == null) {
                return new TUAdStatusInfo(false, false, null);
            }
            TUAdStatusInfo tUAdStatusInfoO = oVar.o(getContext(), this.mTKExtraMap);
            omn.m(this.mPlacementId, mo.o0m.o00, mo.o0m.ono, tUAdStatusInfoO.toString(), "");
            return tUAdStatusInfoO;
        }
        return new TUAdStatusInfo(false, false, null);
    }

    public void destroy() {
        removeAllViews();
        CustomBannerAdapter customBannerAdapter = this.mCustomBannerAd;
        if (customBannerAdapter != null) {
            customBannerAdapter.internalDestory();
        }
        com.thinkup.banner.m.o oVar = this.mBannerRefreshTimer;
        if (oVar != null) {
            oVar.n();
        }
        com.thinkup.core.common.ooo.o.n nVar = this.impressionTracker;
        if (nVar != null) {
            nVar.o();
        }
        if (this.mAdLoadManager != null) {
            com.thinkup.banner.o.o.o(this.mPlacementId);
        }
        com.thinkup.core.common.mn.oo.o.n nVar2 = this.mLastShowBannerView;
        if (nVar2 instanceof com.thinkup.core.common.mn.oo.o.o0) {
            ((com.thinkup.core.common.mn.oo.o.o0) nVar2).destroyNativeAd();
            this.mLastShowBannerView = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.hasTouchWindow = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.hasTouchWindow = false;
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (i == 0) {
            controlShow(3);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            controlShow(4);
        }
    }

    public void setPlacementId(String str) {
        this.mAdLoadManager = com.thinkup.banner.o.o.o(getContext(), str);
        this.mPlacementId = str;
        this.mBannerRefreshTimer.o(str);
        if (this.impressionTracker == null) {
            getContext();
            this.impressionTracker = new com.thinkup.core.common.ooo.o.n();
        }
    }

    @Deprecated
    public void setScenario(String str) {
        setShowConfig(nn.oo(str));
    }

    public TUBannerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.TAG = TUBannerView.class.getSimpleName();
        this.mScenario = "";
        this.mShowCustomExt = "";
        this.hasTouchWindow = false;
        this.mIsRefresh = false;
        this.mInnerBannerListener = new o0() { // from class: com.thinkup.banner.api.TUBannerView.1
            @Override // com.thinkup.banner.o.o0
            public void onBannerClicked(final CustomBannerAdapter customBannerAdapter) {
                o0n.m().m(new Runnable() { // from class: com.thinkup.banner.api.TUBannerView.1.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (TUBannerView.this.mListener != null) {
                            TUBannerView.this.mListener.onBannerClicked(mn.o(customBannerAdapter));
                        }
                    }
                });
            }

            @Override // com.thinkup.banner.o.o0
            public void onBannerClose(final CustomBannerAdapter customBannerAdapter) {
                o0n.m().m(new Runnable() { // from class: com.thinkup.banner.api.TUBannerView.1.3
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (TUBannerView.this.mListener != null) {
                            TUBannerView.this.mListener.onBannerClose(mn.o(customBannerAdapter));
                        }
                    }
                });
                if (!TUAdxSetting.getInstance().isAdxNetworkMode(TUBannerView.this.mPlacementId)) {
                    TUBannerView.this.canRenderBanner = true;
                    TUBannerView tUBannerView = TUBannerView.this;
                    tUBannerView.loadAd(1, tUBannerView.mAdRequest);
                }
            }

            @Override // com.thinkup.banner.o.o0
            public void onBannerShow(final CustomBannerAdapter customBannerAdapter, final boolean z) {
                o0n.m().m(new Runnable() { // from class: com.thinkup.banner.api.TUBannerView.1.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        mn mnVarO = mn.o(customBannerAdapter);
                        if (TUBannerView.this.mRevenueListener != null) {
                            TUBannerView.this.mRevenueListener.onAdRevenuePaid(mnVarO);
                        }
                        if (TUBannerView.this.mListener != null) {
                            if (customBannerAdapter == null || !z) {
                                TUBannerView.this.mListener.onBannerShow(mnVarO);
                            } else {
                                TUBannerView.this.mListener.onBannerAutoRefreshed(mnVarO);
                            }
                        }
                    }
                });
            }

            @Override // com.thinkup.banner.o.o0
            public void onDeeplinkCallback(final CustomBannerAdapter customBannerAdapter, final boolean z) {
                o0n.m().m(new Runnable() { // from class: com.thinkup.banner.api.TUBannerView.1.4
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (TUBannerView.this.mListener == null || !(TUBannerView.this.mListener instanceof TUBannerExListener)) {
                            return;
                        }
                        ((TUBannerExListener) TUBannerView.this.mListener).onDeeplinkCallback(TUBannerView.this.mIsRefresh, mn.o(customBannerAdapter), z);
                    }
                });
            }

            @Override // com.thinkup.banner.o.o0
            public void onDownloadConfirm(final Context context2, final CustomBannerAdapter customBannerAdapter, final TUNetworkConfirmInfo tUNetworkConfirmInfo) {
                o0n.m().m(new Runnable() { // from class: com.thinkup.banner.api.TUBannerView.1.5
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (TUBannerView.this.mListener == null || !(TUBannerView.this.mListener instanceof TUBannerExListener)) {
                            return;
                        }
                        ((TUBannerExListener) TUBannerView.this.mListener).onDownloadConfirm(context2, mn.o(customBannerAdapter), tUNetworkConfirmInfo);
                    }
                });
            }
        };
        this.adLoadListener = new com.thinkup.core.common.n.o() { // from class: com.thinkup.banner.api.TUBannerView.2
            @Override // com.thinkup.core.common.n.o
            public void onAdLoaded() {
                TUBannerView.this.isShowCall = true;
                o0n.m().m(new Runnable() { // from class: com.thinkup.banner.api.TUBannerView.2.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            o0n.m();
                        } catch (Throwable unused) {
                        }
                        if (TUBannerView.this.mListener != null) {
                            TUBannerView tUBannerView = TUBannerView.this;
                            if (!tUBannerView.mIsRefresh) {
                                tUBannerView.mListener.onBannerLoaded();
                            }
                        }
                        TUBannerView.this.controlShow(0);
                    }
                });
            }

            @Override // com.thinkup.core.common.n.o
            public void onAdLoadFail(final AdError adError) {
                o0n.m().m(new Runnable() { // from class: com.thinkup.banner.api.TUBannerView.2.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (TUBannerView.this.mListener == null || !TUBannerView.this.canRenderBanner) {
                            return;
                        }
                        TUBannerView tUBannerView = TUBannerView.this;
                        if (tUBannerView.mIsRefresh) {
                            tUBannerView.mListener.onBannerAutoRefreshFail(adError);
                        } else {
                            tUBannerView.mListener.onBannerFailed(adError);
                        }
                    }
                });
                if (TUBannerView.this.mAdLoadManager != null && TUBannerView.this.isInView() && !TUBannerView.this.mBannerRefreshTimer.o()) {
                    String unused = TUBannerView.this.TAG;
                    TUBannerView.this.mBannerRefreshTimer.m();
                }
            }
        };
        this.adMultipleLoadedListener = new TUAdMultipleLoadedListener() { // from class: com.thinkup.banner.api.TUBannerView.3
            @Override // com.thinkup.core.api.TUAdMultipleLoadedListener
            public void onAdMultipleLoaded(final TURequestingInfo tURequestingInfo) {
                o0n.m().m(new Runnable() { // from class: com.thinkup.banner.api.TUBannerView.3.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (TUBannerView.this.mMultipleLoadedListener != null) {
                            TUBannerView.this.mMultipleLoadedListener.onAdMultipleLoaded(tURequestingInfo);
                        }
                    }
                });
            }
        };
        this.mBannerRefreshTimer = new com.thinkup.banner.m.o(this);
    }

    public TUBannerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.TAG = TUBannerView.class.getSimpleName();
        this.mScenario = "";
        this.mShowCustomExt = "";
        this.hasTouchWindow = false;
        this.mIsRefresh = false;
        this.mInnerBannerListener = new o0() { // from class: com.thinkup.banner.api.TUBannerView.1
            @Override // com.thinkup.banner.o.o0
            public void onBannerClicked(final CustomBannerAdapter customBannerAdapter) {
                o0n.m().m(new Runnable() { // from class: com.thinkup.banner.api.TUBannerView.1.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (TUBannerView.this.mListener != null) {
                            TUBannerView.this.mListener.onBannerClicked(mn.o(customBannerAdapter));
                        }
                    }
                });
            }

            @Override // com.thinkup.banner.o.o0
            public void onBannerClose(final CustomBannerAdapter customBannerAdapter) {
                o0n.m().m(new Runnable() { // from class: com.thinkup.banner.api.TUBannerView.1.3
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (TUBannerView.this.mListener != null) {
                            TUBannerView.this.mListener.onBannerClose(mn.o(customBannerAdapter));
                        }
                    }
                });
                if (!TUAdxSetting.getInstance().isAdxNetworkMode(TUBannerView.this.mPlacementId)) {
                    TUBannerView.this.canRenderBanner = true;
                    TUBannerView tUBannerView = TUBannerView.this;
                    tUBannerView.loadAd(1, tUBannerView.mAdRequest);
                }
            }

            @Override // com.thinkup.banner.o.o0
            public void onBannerShow(final CustomBannerAdapter customBannerAdapter, final boolean z) {
                o0n.m().m(new Runnable() { // from class: com.thinkup.banner.api.TUBannerView.1.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        mn mnVarO = mn.o(customBannerAdapter);
                        if (TUBannerView.this.mRevenueListener != null) {
                            TUBannerView.this.mRevenueListener.onAdRevenuePaid(mnVarO);
                        }
                        if (TUBannerView.this.mListener != null) {
                            if (customBannerAdapter == null || !z) {
                                TUBannerView.this.mListener.onBannerShow(mnVarO);
                            } else {
                                TUBannerView.this.mListener.onBannerAutoRefreshed(mnVarO);
                            }
                        }
                    }
                });
            }

            @Override // com.thinkup.banner.o.o0
            public void onDeeplinkCallback(final CustomBannerAdapter customBannerAdapter, final boolean z) {
                o0n.m().m(new Runnable() { // from class: com.thinkup.banner.api.TUBannerView.1.4
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (TUBannerView.this.mListener == null || !(TUBannerView.this.mListener instanceof TUBannerExListener)) {
                            return;
                        }
                        ((TUBannerExListener) TUBannerView.this.mListener).onDeeplinkCallback(TUBannerView.this.mIsRefresh, mn.o(customBannerAdapter), z);
                    }
                });
            }

            @Override // com.thinkup.banner.o.o0
            public void onDownloadConfirm(final Context context2, final CustomBannerAdapter customBannerAdapter, final TUNetworkConfirmInfo tUNetworkConfirmInfo) {
                o0n.m().m(new Runnable() { // from class: com.thinkup.banner.api.TUBannerView.1.5
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (TUBannerView.this.mListener == null || !(TUBannerView.this.mListener instanceof TUBannerExListener)) {
                            return;
                        }
                        ((TUBannerExListener) TUBannerView.this.mListener).onDownloadConfirm(context2, mn.o(customBannerAdapter), tUNetworkConfirmInfo);
                    }
                });
            }
        };
        this.adLoadListener = new com.thinkup.core.common.n.o() { // from class: com.thinkup.banner.api.TUBannerView.2
            @Override // com.thinkup.core.common.n.o
            public void onAdLoaded() {
                TUBannerView.this.isShowCall = true;
                o0n.m().m(new Runnable() { // from class: com.thinkup.banner.api.TUBannerView.2.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            o0n.m();
                        } catch (Throwable unused) {
                        }
                        if (TUBannerView.this.mListener != null) {
                            TUBannerView tUBannerView = TUBannerView.this;
                            if (!tUBannerView.mIsRefresh) {
                                tUBannerView.mListener.onBannerLoaded();
                            }
                        }
                        TUBannerView.this.controlShow(0);
                    }
                });
            }

            @Override // com.thinkup.core.common.n.o
            public void onAdLoadFail(final AdError adError) {
                o0n.m().m(new Runnable() { // from class: com.thinkup.banner.api.TUBannerView.2.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (TUBannerView.this.mListener == null || !TUBannerView.this.canRenderBanner) {
                            return;
                        }
                        TUBannerView tUBannerView = TUBannerView.this;
                        if (tUBannerView.mIsRefresh) {
                            tUBannerView.mListener.onBannerAutoRefreshFail(adError);
                        } else {
                            tUBannerView.mListener.onBannerFailed(adError);
                        }
                    }
                });
                if (TUBannerView.this.mAdLoadManager != null && TUBannerView.this.isInView() && !TUBannerView.this.mBannerRefreshTimer.o()) {
                    String unused = TUBannerView.this.TAG;
                    TUBannerView.this.mBannerRefreshTimer.m();
                }
            }
        };
        this.adMultipleLoadedListener = new TUAdMultipleLoadedListener() { // from class: com.thinkup.banner.api.TUBannerView.3
            @Override // com.thinkup.core.api.TUAdMultipleLoadedListener
            public void onAdMultipleLoaded(final TURequestingInfo tURequestingInfo) {
                o0n.m().m(new Runnable() { // from class: com.thinkup.banner.api.TUBannerView.3.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (TUBannerView.this.mMultipleLoadedListener != null) {
                            TUBannerView.this.mMultipleLoadedListener.onAdMultipleLoaded(tURequestingInfo);
                        }
                    }
                });
            }
        };
        this.mBannerRefreshTimer = new com.thinkup.banner.m.o(this);
    }
}
