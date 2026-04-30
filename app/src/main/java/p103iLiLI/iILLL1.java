package p103iLiLI;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardItem;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedRequest;
import com.google.ads.mediation.pangle.IL1Iii;
import com.google.ads.mediation.pangle.PangleMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAd;
import com.google.android.gms.ads.mediation.MediationRewardedAdCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;
import p089iI1L1Ll.I1I;
import p089iI1L1Ll.IL;

/* JADX INFO: renamed from: iLiLI丨.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class iILLL1 implements MediationRewardedAd {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final p089iI1L1Ll.ILil f15448IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final com.google.ads.mediation.pangle.IL1Iii f15449L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public PAGRewardedAd f30129LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final IL f15450LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final MediationRewardedAdConfiguration f15451ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public MediationRewardedAdCallback f15452lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final MediationAdLoadCallback f15453;

    /* JADX INFO: renamed from: iLiLI丨.iI丨LLL1$IL1Iii */
    public class IL1Iii implements IL1Iii.InterfaceC0360IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ String f30131IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ String f30132ILil;

        /* JADX INFO: renamed from: iLiLI丨.iI丨LLL1$IL1Iii$IL1Iii, reason: collision with other inner class name */
        public class C1052IL1Iii implements PAGRewardedAdLoadListener {
            public C1052IL1Iii() {
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
            /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
            public void onAdLoaded(PAGRewardedAd pAGRewardedAd) {
                iILLL1 iilll1 = iILLL1.this;
                iilll1.f15452lliiI1 = (MediationRewardedAdCallback) iilll1.f15453.onSuccess(iILLL1.this);
                iILLL1.this.f30129LLL = pAGRewardedAd;
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.cHk
            public void onError(int i, String str) {
                AdError adErrorI1I = p089iI1L1Ll.IL1Iii.I1I(i, str);
                String str2 = PangleMediationAdapter.TAG;
                adErrorI1I.toString();
                iILLL1.this.f15453.onFailure(adErrorI1I);
            }
        }

        public IL1Iii(String str, String str2) {
            this.f30131IL1Iii = str;
            this.f30132ILil = str2;
        }

        @Override // com.google.ads.mediation.pangle.IL1Iii.InterfaceC0360IL1Iii
        public void onInitializeError(AdError adError) {
            String str = PangleMediationAdapter.TAG;
            adError.toString();
            iILLL1.this.f15453.onFailure(adError);
        }

        @Override // com.google.ads.mediation.pangle.IL1Iii.InterfaceC0360IL1Iii
        public void onInitializeSuccess() {
            PAGRewardedRequest pAGRewardedRequestM10075lLi1LL = iILLL1.this.f15448IIiI.m10075lLi1LL();
            pAGRewardedRequestM10075lLi1LL.setAdString(this.f30131IL1Iii);
            I1I.IL1Iii(pAGRewardedRequestM10075lLi1LL, this.f30131IL1Iii, iILLL1.this.f15451ill);
            iILLL1.this.f15450LlIl.m10080L11I(this.f30132ILil, pAGRewardedRequestM10075lLi1LL, new C1052IL1Iii());
        }
    }

    /* JADX INFO: renamed from: iLiLI丨.iI丨LLL1$ILil */
    public class ILil implements PAGRewardedAdInteractionListener {
        public ILil() {
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
        public void onAdClicked() {
            if (iILLL1.this.f15452lliiI1 != null) {
                iILLL1.this.f15452lliiI1.reportAdClicked();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
        public void onAdDismissed() {
            if (iILLL1.this.f15452lliiI1 != null) {
                iILLL1.this.f15452lliiI1.onAdClosed();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
        public void onAdShowed() {
            if (iILLL1.this.f15452lliiI1 != null) {
                iILLL1.this.f15452lliiI1.onAdOpened();
                iILLL1.this.f15452lliiI1.reportAdImpression();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionListener
        public void onUserEarnedReward(PAGRewardItem pAGRewardItem) {
            if (iILLL1.this.f15452lliiI1 != null) {
                iILLL1.this.f15452lliiI1.onUserEarnedReward();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionListener
        public void onUserEarnedRewardFail(int i, String str) {
            AdError adErrorI1I = p089iI1L1Ll.IL1Iii.I1I(i, String.format("Failed to reward user: %s", str));
            String str2 = PangleMediationAdapter.TAG;
            adErrorI1I.toString();
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public void m10284IiL() {
        Bundle serverParameters = this.f15451ill.getServerParameters();
        String string = serverParameters.getString("placementid");
        if (TextUtils.isEmpty(string)) {
            AdError adErrorIL1Iii = p089iI1L1Ll.IL1Iii.IL1Iii(101, "Failed to load rewarded ad from Pangle. Missing or invalid Placement ID.");
            String str = PangleMediationAdapter.TAG;
            adErrorIL1Iii.toString();
            this.f15453.onFailure(adErrorIL1Iii);
            return;
        }
        String bidResponse = this.f15451ill.getBidResponse();
        this.f15449L11.ILil(this.f15451ill.getContext(), serverParameters.getString("appid"), new IL1Iii(bidResponse, string));
    }

    @Override // com.google.android.gms.ads.mediation.MediationRewardedAd
    public void showAd(Context context) {
        this.f30129LLL.setAdInteractionListener(new ILil());
        if (context instanceof Activity) {
            this.f30129LLL.show((Activity) context);
        } else {
            this.f30129LLL.show(null);
        }
    }

    public iILLL1(MediationRewardedAdConfiguration mediationRewardedAdConfiguration, MediationAdLoadCallback mediationAdLoadCallback, com.google.ads.mediation.pangle.IL1Iii iL1Iii, IL il2, p089iI1L1Ll.ILil iLil) {
        this.f15451ill = mediationRewardedAdConfiguration;
        this.f15453 = mediationAdLoadCallback;
        this.f15449L11 = iL1Iii;
        this.f15450LlIl = il2;
        this.f15448IIiI = iLil;
    }
}
