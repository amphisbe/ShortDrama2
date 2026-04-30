package com.thinkup.core.common.inner.mixad.n;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.thinkup.core.api.BaseAd;
import com.thinkup.core.api.TUNativeAdCustomRender;
import com.thinkup.core.api.TUNativeAdInfo;
import com.thinkup.core.api.TUNetworkConfirmInfo;
import com.thinkup.core.common.inner.mixad.n.o.o;
import com.thinkup.core.common.inner.oo.m;
import com.thinkup.core.common.inner.oo.oo;
import com.thinkup.core.common.inner.ui.BaseATActivity;
import com.thinkup.core.common.inner.ui.BaseMediaTUView;
import com.thinkup.core.common.inner.ui.CloseShadeView;
import com.thinkup.core.common.inner.ui.thirdparty.ThirdPartyBannerTUView;
import com.thinkup.core.common.inner.ui.thirdparty.ThirdPartyNativeTemplateView;
import com.thinkup.core.common.inner.ui.thirdparty.ThirdPartySplashTUView;
import com.thinkup.core.common.mn.oo.o.o;
import com.thinkup.core.common.mn.oo.o.on;
import com.thinkup.core.common.n.m0;
import com.thinkup.core.common.n.mn;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.oon;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.o00;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class m implements com.thinkup.core.common.mn.oo.o.o {
    private static final String o = "m";
    private com.thinkup.core.common.inner.mixad.n.o.o m;

    /* JADX INFO: renamed from: com.thinkup.core.common.inner.mixad.n.m$2, reason: invalid class name */
    public class AnonymousClass2 extends com.thinkup.core.common.inner.oo.n {
        final /* synthetic */ com.thinkup.core.common.mn.oo.o.m o;

        public AnonymousClass2(com.thinkup.core.common.mn.oo.o.m mVar) {
            this.o = mVar;
        }

        @Override // com.thinkup.core.common.inner.oo.n, com.thinkup.core.common.inner.oo.o
        public final void m() {
            com.thinkup.core.common.mn.oo.o.m mVar = this.o;
            if (mVar != null) {
                mVar.onClose();
            }
        }

        @Override // com.thinkup.core.common.inner.oo.n, com.thinkup.core.common.inner.oo.o
        public final void o(com.thinkup.core.common.inner.m.o oVar) {
            com.thinkup.core.common.mn.oo.o.m mVar = this.o;
            if (mVar != null) {
                if (oVar != null) {
                    mVar.onVideoError(oVar.o(), oVar.m());
                } else {
                    mVar.onVideoError("", "");
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.thinkup.core.common.inner.mixad.n.m$3, reason: invalid class name */
    public class AnonymousClass3 extends m0 {
        final /* synthetic */ com.thinkup.core.common.mn.oo.o.m m;
        final /* synthetic */ ThirdPartySplashTUView n;
        final /* synthetic */ boolean[] o;

        @Override // com.thinkup.core.common.n.m0, com.thinkup.core.common.n.nm
        public final void onAdVideoStart() {
        }

        public AnonymousClass3(boolean[] zArr, com.thinkup.core.common.mn.oo.o.m mVar, ThirdPartySplashTUView thirdPartySplashTUView) {
            this.o = zArr;
            this.m = mVar;
            this.n = thirdPartySplashTUView;
        }

        @Override // com.thinkup.core.common.n.m0, com.thinkup.core.common.n.nm
        public final void onAdClicked(View view) {
            if (this.m != null) {
                CloseShadeView closeShadeView = this.n.getCloseShadeView();
                if (closeShadeView != null) {
                    String unused = m.o;
                    closeShadeView.isTouch();
                    if (closeShadeView.isTouch()) {
                        com.thinkup.core.common.mn.oo.o.m mVar = this.m;
                        if (mVar instanceof com.thinkup.core.common.mn.oo.o) {
                            ((com.thinkup.core.common.mn.oo.o) mVar).setClickType(com.thinkup.core.common.inner.mixad.om.m.m0);
                        }
                    }
                    closeShadeView.setVisibility(8);
                }
                this.m.onAdClicked(null);
            }
        }

        @Override // com.thinkup.core.common.n.m0, com.thinkup.core.common.n.nm
        public final void onAdImpressed() {
            boolean[] zArr = this.o;
            if (zArr[0]) {
                return;
            }
            zArr[0] = true;
            com.thinkup.core.common.mn.oo.o.m mVar = this.m;
            if (mVar != null) {
                mVar.onAdImpressed();
            }
        }

        @Override // com.thinkup.core.common.n.m0, com.thinkup.core.common.n.nm
        public final void onDeeplinkCallback(boolean z) {
            com.thinkup.core.common.mn.oo.o.m mVar = this.m;
            if (mVar != null) {
                mVar.onDeeplinkCallback(z);
            }
        }

        @Override // com.thinkup.core.common.n.m0, com.thinkup.core.common.n.nm
        public final void onDownloadConfirmCallback(Context context, View view, TUNetworkConfirmInfo tUNetworkConfirmInfo) {
            com.thinkup.core.common.mn.oo.o.m mVar = this.m;
            if (mVar != null) {
                mVar.onDownloadConfirmCallback(context, view, tUNetworkConfirmInfo);
            }
        }
    }

    /* JADX INFO: renamed from: com.thinkup.core.common.inner.mixad.n.m$4, reason: invalid class name */
    public class AnonymousClass4 extends com.thinkup.core.common.inner.oo.n {
        final /* synthetic */ com.thinkup.core.common.mn.oo.o.m o;

        public AnonymousClass4(com.thinkup.core.common.mn.oo.o.m mVar) {
            this.o = mVar;
        }

        @Override // com.thinkup.core.common.inner.oo.n, com.thinkup.core.common.inner.oo.o
        public final void m() {
            com.thinkup.core.common.mn.oo.o.m mVar = this.o;
            if (mVar != null) {
                mVar.onClose();
            }
        }
    }

    /* JADX INFO: renamed from: com.thinkup.core.common.inner.mixad.n.m$5, reason: invalid class name */
    public class AnonymousClass5 extends m0 {
        final /* synthetic */ com.thinkup.core.common.mn.oo.o.m m;
        final /* synthetic */ ThirdPartyBannerTUView n;
        final /* synthetic */ boolean[] o;

        public AnonymousClass5(boolean[] zArr, com.thinkup.core.common.mn.oo.o.m mVar, ThirdPartyBannerTUView thirdPartyBannerTUView) {
            this.o = zArr;
            this.m = mVar;
            this.n = thirdPartyBannerTUView;
        }

        @Override // com.thinkup.core.common.n.m0, com.thinkup.core.common.n.nm
        public final void onAdClicked(View view) {
            com.thinkup.core.common.mn.oo.o.m mVar = this.m;
            if (mVar != null) {
                if (mVar instanceof com.thinkup.core.common.mn.oo.o) {
                    ((com.thinkup.core.common.mn.oo.o) mVar).setClickedArea(this.n.getClickedArea());
                }
                this.m.onAdClicked(null);
            }
        }

        @Override // com.thinkup.core.common.n.m0, com.thinkup.core.common.n.nm
        public final void onAdImpressed() {
            boolean[] zArr = this.o;
            if (zArr[0]) {
                return;
            }
            zArr[0] = true;
            com.thinkup.core.common.mn.oo.o.m mVar = this.m;
            if (mVar != null) {
                mVar.onAdImpressed();
            }
        }

        @Override // com.thinkup.core.common.n.m0, com.thinkup.core.common.n.nm
        public final void onDeeplinkCallback(boolean z) {
            com.thinkup.core.common.mn.oo.o.m mVar = this.m;
            if (mVar != null) {
                mVar.onDeeplinkCallback(z);
            }
        }

        @Override // com.thinkup.core.common.n.m0, com.thinkup.core.common.n.nm
        public final void onDownloadConfirmCallback(Context context, View view, TUNetworkConfirmInfo tUNetworkConfirmInfo) {
            com.thinkup.core.common.mn.oo.o.m mVar = this.m;
            if (mVar != null) {
                mVar.onDownloadConfirmCallback(context, view, tUNetworkConfirmInfo);
            }
        }

        @Override // com.thinkup.core.common.n.m0, com.thinkup.core.common.n.nm
        public final void onAdDislikeButtonClick() {
            super.onAdDislikeButtonClick();
            com.thinkup.core.common.mn.oo.o.m mVar = this.m;
            if (mVar != null) {
                mVar.onClose();
            }
        }
    }

    /* JADX INFO: renamed from: com.thinkup.core.common.inner.mixad.n.m$6, reason: invalid class name */
    public class AnonymousClass6 implements BaseMediaTUView.o {
        final /* synthetic */ com.thinkup.core.common.mn.oo.o.m o;

        public AnonymousClass6(com.thinkup.core.common.mn.oo.o.m mVar) {
            this.o = mVar;
        }

        @Override // com.thinkup.core.common.inner.ui.BaseMediaTUView.o
        public final void o() {
            com.thinkup.core.common.mn.oo.o.m mVar = this.o;
            if (mVar != null) {
                mVar.onAdDislikeButtonClick();
            }
        }
    }

    public m(com.thinkup.core.common.inner.mixad.n.o.o oVar) {
        this.m = oVar;
    }

    private static TUNativeAdInfo o(TUNativeAdCustomRender tUNativeAdCustomRender, BaseAd baseAd) {
        n nVar = new n(baseAd);
        nVar.o(new o(baseAd));
        nVar.o(tUNativeAdCustomRender);
        return nVar;
    }

    private com.thinkup.core.common.mn.oo.o.n m(com.thinkup.core.common.inner.mixad.n.o.o oVar, BaseAd baseAd, Context context, oom oomVar, ooo<?> oooVar) {
        if (oVar == null) {
            return null;
        }
        ThirdPartyNativeTemplateView thirdPartyNativeTemplateView = new ThirdPartyNativeTemplateView(context, oooVar, oomVar, true, new AnonymousClass6(oVar.m0()), baseAd);
        thirdPartyNativeTemplateView.init(oVar.mn(), oVar.n0(), oomVar.oo0.mon());
        int mediaViewWidth = thirdPartyNativeTemplateView.getMediaViewWidth();
        int mediaViewHeight = thirdPartyNativeTemplateView.getMediaViewHeight();
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -2);
        if (mediaViewWidth > 0) {
            layoutParams.width = mediaViewWidth;
        }
        if (mediaViewHeight > 0) {
            layoutParams.height = mediaViewHeight;
        }
        thirdPartyNativeTemplateView.setLayoutParams(layoutParams);
        return thirdPartyNativeTemplateView;
    }

    public m(com.thinkup.core.common.mn.o0.o oVar) {
        if (oVar == null) {
            return;
        }
        BaseAd baseAdM = oVar.m();
        if (baseAdM instanceof com.thinkup.core.common.mn.on.o0) {
            Context contextO = oVar.o();
            TUNativeAdCustomRender tUNativeAdCustomRenderN = oVar.n();
            com.thinkup.core.common.mn.on.o0 o0Var = (com.thinkup.core.common.mn.on.o0) baseAdM;
            com.thinkup.core.common.inner.mixad.oo.o oVar2 = new com.thinkup.core.common.inner.mixad.oo.o(o0Var);
            com.thinkup.core.common.inner.mixad.oo.m mVar = new com.thinkup.core.common.inner.mixad.oo.m(o0Var, oVar.on(), oVar.oo());
            o.C0927o c0927oO = new o.C0927o().o(contextO);
            n nVar = new n(baseAdM);
            nVar.o(new o(baseAdM));
            nVar.o(tUNativeAdCustomRenderN);
            this.m = c0927oO.o(nVar).o(oVar2).o(mVar).m(oVar.m0()).o(oVar.o0()).m(oVar.mm()).n(oVar.mn()).o();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x014e  */
    @Override // com.thinkup.core.common.mn.oo.o.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.thinkup.core.common.mn.oo.o.n o() {
        /*
            Method dump skipped, instruction units count: 644
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.inner.mixad.n.m.o():com.thinkup.core.common.mn.oo.o.n");
    }

    @Override // com.thinkup.core.common.mn.oo.o.o
    public final void o(Activity activity, com.thinkup.core.basead.m.o oVar, o.InterfaceC0935o interfaceC0935o) {
        com.thinkup.core.common.inner.mixad.n.o.o oVar2;
        View mediationViewFromNativeAd;
        if (activity == null || oVar == null || (oVar2 = this.m) == null) {
            return;
        }
        oVar.n = oVar2.n();
        oVar.m0 = this.m.m();
        final String str = oVar.o0;
        final com.thinkup.core.common.mn.oo.o.m mVarM0 = this.m.m0();
        com.thinkup.core.common.inner.oo.m.o().o(str, new m.AbstractC0929m() { // from class: com.thinkup.core.common.inner.mixad.n.m.1
            @Override // com.thinkup.core.common.inner.oo.m.AbstractC0929m
            public final void m() {
                com.thinkup.core.common.mn.oo.o.m mVar = mVarM0;
                if (mVar != null) {
                    mVar.onAdVideoEnd();
                }
            }

            @Override // com.thinkup.core.common.inner.oo.m.AbstractC0929m
            public final void n() {
            }

            @Override // com.thinkup.core.common.inner.oo.m.AbstractC0929m
            public final void o(oo ooVar) {
                com.thinkup.core.common.mn.oo.o.m mVar = mVarM0;
                if (mVar != null) {
                    mVar.onAdImpressed();
                }
            }

            @Override // com.thinkup.core.common.inner.oo.m.AbstractC0929m
            public final void m(oo ooVar) {
                com.thinkup.core.common.mn.oo.o.m mVar = mVarM0;
                if ((mVar instanceof com.thinkup.core.common.mn.oo.o) && ooVar != null) {
                    ((com.thinkup.core.common.mn.oo.o) mVar).setClickedArea(ooVar.m);
                    ((com.thinkup.core.common.mn.oo.o) mVarM0).setClickType(ooVar.o);
                }
                com.thinkup.core.common.mn.oo.o.m mVar2 = mVarM0;
                if (mVar2 != null) {
                    mVar2.onAdClicked(null);
                }
            }

            @Override // com.thinkup.core.common.inner.oo.m.AbstractC0929m
            public final void o(com.thinkup.core.common.inner.m.o oVar3) {
                com.thinkup.core.common.mn.oo.o.m mVar = mVarM0;
                if (mVar != null) {
                    if (oVar3 != null) {
                        mVar.onVideoError(oVar3.o(), oVar3.m());
                    } else {
                        mVar.onVideoError("", "");
                    }
                }
            }

            @Override // com.thinkup.core.common.inner.oo.m.AbstractC0929m
            public final void o0() {
                com.thinkup.core.common.inner.oo.m.o().m(str);
                com.thinkup.core.common.mn.oo.o.m mVar = mVarM0;
                if (mVar != null) {
                    mVar.onClose();
                }
            }

            @Override // com.thinkup.core.common.inner.oo.m.AbstractC0929m
            public final void o() {
                com.thinkup.core.common.mn.oo.o.m mVar = mVarM0;
                if (mVar != null) {
                    mVar.onAdVideoStart();
                }
            }

            @Override // com.thinkup.core.common.inner.oo.m.AbstractC0929m
            public final void o(boolean z) {
                com.thinkup.core.common.mn.oo.o.m mVar = mVarM0;
                if (mVar != null) {
                    mVar.onDeeplinkCallback(z);
                }
            }
        });
        com.thinkup.core.common.inner.mixad.o.o().o(str, interfaceC0935o);
        com.thinkup.core.common.inner.mixad.o.o().o(str, this.m);
        com.thinkup.core.common.inner.mixad.n.o.o oVar3 = this.m;
        if (oVar3 != null) {
            oon oonVar = oVar3.m().oo0;
            if ((oonVar instanceof com.thinkup.core.common.inner.mixad.oo.n) && !((com.thinkup.core.common.inner.mixad.oo.n) oonVar).nmm()) {
                TUNativeAdInfo tUNativeAdInfoO = oVar3.o();
                if (tUNativeAdInfoO instanceof on) {
                    on onVar = (on) tUNativeAdInfoO;
                    BaseAd baseAdO = onVar.o();
                    TUNativeAdCustomRender tUNativeAdCustomRenderO0 = onVar.o0();
                    if (tUNativeAdCustomRenderO0 != null && (mediationViewFromNativeAd = tUNativeAdCustomRenderO0.getMediationViewFromNativeAd(tUNativeAdInfoO, mn.o(baseAdO, onVar.m()))) != null) {
                        oVar3.o(mediationViewFromNativeAd);
                        oVar.mm = true;
                    }
                }
            }
        }
        BaseATActivity.o(activity, oVar);
    }

    private static int o(Context context, String str) {
        str.getClass();
        switch (str) {
            case "2":
                return o00.o(context, 50.0f);
            case "3":
            case "4":
                return o00.o(context, 148.0f);
            default:
                return 0;
        }
    }

    private com.thinkup.core.common.mn.oo.o.n o(com.thinkup.core.common.inner.mixad.n.o.o oVar, BaseAd baseAd, Context context, oom oomVar, ooo oooVar, com.thinkup.core.common.mn.o oVar2) {
        if (oVar == null) {
            return null;
        }
        com.thinkup.core.common.mn.oo.o.m mVarM0 = oVar.m0();
        ThirdPartySplashTUView thirdPartySplashTUView = new ThirdPartySplashTUView(context, oomVar, oooVar, new AnonymousClass2(mVarM0), "", baseAd, oVar2);
        baseAd.setNativeEventListener(new AnonymousClass3(new boolean[]{false}, mVarM0, thirdPartySplashTUView));
        thirdPartySplashTUView.setDontCountDown(oVar.on());
        return thirdPartySplashTUView;
    }

    private com.thinkup.core.common.mn.oo.o.n o(com.thinkup.core.common.inner.mixad.n.o.o oVar, BaseAd baseAd, Context context, oom oomVar, ooo<?> oooVar) {
        if (oVar == null) {
            return null;
        }
        com.thinkup.core.common.mn.oo.o.m mVarM0 = oVar.m0();
        ThirdPartyBannerTUView thirdPartyBannerTUView = new ThirdPartyBannerTUView(context, baseAd, oomVar, oooVar, new AnonymousClass4(mVarM0));
        baseAd.setNativeEventListener(new AnonymousClass5(new boolean[]{false}, mVarM0, thirdPartyBannerTUView));
        return thirdPartyBannerTUView;
    }

    private static boolean o(com.thinkup.core.common.inner.mixad.n.o.o oVar) {
        View mediationViewFromNativeAd;
        if (oVar == null) {
            return false;
        }
        oon oonVar = oVar.m().oo0;
        if ((oonVar instanceof com.thinkup.core.common.inner.mixad.oo.n) && !((com.thinkup.core.common.inner.mixad.oo.n) oonVar).nmm()) {
            TUNativeAdInfo tUNativeAdInfoO = oVar.o();
            if (tUNativeAdInfoO instanceof on) {
                on onVar = (on) tUNativeAdInfoO;
                BaseAd baseAdO = onVar.o();
                TUNativeAdCustomRender tUNativeAdCustomRenderO0 = onVar.o0();
                if (tUNativeAdCustomRenderO0 != null && (mediationViewFromNativeAd = tUNativeAdCustomRenderO0.getMediationViewFromNativeAd(tUNativeAdInfoO, mn.o(baseAdO, onVar.m()))) != null) {
                    oVar.o(mediationViewFromNativeAd);
                    return true;
                }
            }
        }
        return false;
    }
}
