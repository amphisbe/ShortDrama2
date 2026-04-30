package p103iLiLI;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdLoadListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerRequest;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;
import com.google.ads.mediation.pangle.IL1Iii;
import com.google.ads.mediation.pangle.PangleMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationBannerAd;
import com.google.android.gms.ads.mediation.MediationBannerAdCallback;
import com.google.android.gms.ads.mediation.MediationBannerAdConfiguration;
import p089iI1L1Ll.I1I;
import p089iI1L1Ll.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class ILil implements MediationBannerAd, PAGBannerAdInteractionListener {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final p089iI1L1Ll.ILil f15430IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final com.google.ads.mediation.pangle.IL1Iii f15431L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public FrameLayout f30118LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final IL f15432LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final MediationBannerAdConfiguration f15433ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public MediationBannerAdCallback f15434lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final MediationAdLoadCallback f15435;

    public class IL1Iii implements IL1Iii.InterfaceC0360IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ String f30119I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ Context f30120IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ String f30121ILil;

        /* JADX INFO: renamed from: iLiLI丨.ILil$IL1Iii$IL1Iii, reason: collision with other inner class name */
        public class C1049IL1Iii implements PAGBannerAdLoadListener {
            public C1049IL1Iii() {
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
            /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
            public void onAdLoaded(PAGBannerAd pAGBannerAd) {
                pAGBannerAd.setAdInteractionListener(ILil.this);
                ILil.this.f30118LLL.addView(pAGBannerAd.getBannerView());
                ILil iLil = ILil.this;
                iLil.f15434lliiI1 = (MediationBannerAdCallback) iLil.f15435.onSuccess(ILil.this);
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.cHk
            public void onError(int i, String str) {
                AdError adErrorI1I = p089iI1L1Ll.IL1Iii.I1I(i, str);
                String str2 = PangleMediationAdapter.TAG;
                adErrorI1I.toString();
                ILil.this.f15435.onFailure(adErrorI1I);
            }
        }

        public IL1Iii(Context context, String str, String str2) {
            this.f30120IL1Iii = context;
            this.f30121ILil = str;
            this.f30119I1I = str2;
        }

        @Override // com.google.ads.mediation.pangle.IL1Iii.InterfaceC0360IL1Iii
        public void onInitializeError(AdError adError) {
            String str = PangleMediationAdapter.TAG;
            adError.toString();
            ILil.this.f15435.onFailure(adError);
        }

        @Override // com.google.ads.mediation.pangle.IL1Iii.InterfaceC0360IL1Iii
        public void onInitializeSuccess() {
            PAGBannerSize pAGBannerSizeM10273lLi1LL = ILil.m10273lLi1LL(this.f30120IL1Iii, ILil.this.f15433ill.getAdSize());
            if (pAGBannerSizeM10273lLi1LL == null) {
                AdError adErrorIL1Iii = p089iI1L1Ll.IL1Iii.IL1Iii(102, "Failed to request banner ad from Pangle. Invalid banner size.");
                String str = PangleMediationAdapter.TAG;
                adErrorIL1Iii.toString();
                ILil.this.f15435.onFailure(adErrorIL1Iii);
                return;
            }
            ILil.this.f30118LLL = new FrameLayout(this.f30120IL1Iii);
            PAGBannerRequest pAGBannerRequestI1I = ILil.this.f15430IIiI.I1I(pAGBannerSizeM10273lLi1LL);
            pAGBannerRequestI1I.setAdString(this.f30121ILil);
            I1I.IL1Iii(pAGBannerRequestI1I, this.f30121ILil, ILil.this.f15433ill);
            ILil.this.f15432LlIl.m10082lLi1LL(this.f30119I1I, pAGBannerRequestI1I, new C1049IL1Iii());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
    public void onAdDismissed() {
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static PAGBannerSize m10273lLi1LL(Context context, AdSize adSize) {
        if (adSize == null) {
            return null;
        }
        int width = adSize.getWidth();
        PAGBannerSize pAGBannerSize = PAGBannerSize.BANNER_W_320_H_50;
        if (width == pAGBannerSize.getWidth() && adSize.getHeight() == pAGBannerSize.getHeight()) {
            return pAGBannerSize;
        }
        int width2 = adSize.getWidth();
        PAGBannerSize pAGBannerSize2 = PAGBannerSize.BANNER_W_300_H_250;
        if (width2 == pAGBannerSize2.getWidth() && adSize.getHeight() == pAGBannerSize2.getHeight()) {
            return pAGBannerSize2;
        }
        int width3 = adSize.getWidth();
        PAGBannerSize pAGBannerSize3 = PAGBannerSize.BANNER_W_728_H_90;
        if (width3 == pAGBannerSize3.getWidth() && adSize.getHeight() == pAGBannerSize3.getHeight()) {
            return pAGBannerSize3;
        }
        PAGBannerSize currentOrientationAnchoredAdaptiveBannerAdSize = PAGBannerSize.getCurrentOrientationAnchoredAdaptiveBannerAdSize(context, adSize.getWidth());
        return (adSize.getWidth() == currentOrientationAnchoredAdaptiveBannerAdSize.getWidth() && adSize.getHeight() == currentOrientationAnchoredAdaptiveBannerAdSize.getHeight()) ? currentOrientationAnchoredAdaptiveBannerAdSize : PAGBannerSize.getInlineAdaptiveBannerAdSize(adSize.getWidth(), adSize.getHeight());
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAd
    public View getView() {
        return this.f30118LLL;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m10274iILLL1() {
        Bundle serverParameters = this.f15433ill.getServerParameters();
        String string = serverParameters.getString("placementid");
        if (TextUtils.isEmpty(string)) {
            AdError adErrorIL1Iii = p089iI1L1Ll.IL1Iii.IL1Iii(101, "Failed to load banner ad from Pangle. Missing or invalid Placement ID.");
            String str = PangleMediationAdapter.TAG;
            adErrorIL1Iii.toString();
            this.f15435.onFailure(adErrorIL1Iii);
            return;
        }
        String bidResponse = this.f15433ill.getBidResponse();
        Context context = this.f15433ill.getContext();
        this.f15431L11.ILil(context, serverParameters.getString("appid"), new IL1Iii(context, bidResponse, string));
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
    public void onAdClicked() {
        MediationBannerAdCallback mediationBannerAdCallback = this.f15434lliiI1;
        if (mediationBannerAdCallback != null) {
            mediationBannerAdCallback.reportAdClicked();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
    public void onAdShowed() {
        MediationBannerAdCallback mediationBannerAdCallback = this.f15434lliiI1;
        if (mediationBannerAdCallback != null) {
            mediationBannerAdCallback.reportAdImpression();
        }
    }

    public ILil(MediationBannerAdConfiguration mediationBannerAdConfiguration, MediationAdLoadCallback mediationAdLoadCallback, com.google.ads.mediation.pangle.IL1Iii iL1Iii, IL il2, p089iI1L1Ll.ILil iLil) {
        this.f15433ill = mediationBannerAdConfiguration;
        this.f15435 = mediationAdLoadCallback;
        this.f15431L11 = iL1Iii;
        this.f15432LlIl = il2;
        this.f15430IIiI = iLil;
    }
}
