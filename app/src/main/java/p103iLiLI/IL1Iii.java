package p103iLiLI;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdLoadListener;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenRequest;
import com.google.ads.mediation.pangle.IL1Iii;
import com.google.ads.mediation.pangle.PangleMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationAppOpenAd;
import com.google.android.gms.ads.mediation.MediationAppOpenAdCallback;
import com.google.android.gms.ads.mediation.MediationAppOpenAdConfiguration;
import p089iI1L1Ll.I1I;
import p089iI1L1Ll.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class IL1Iii implements MediationAppOpenAd {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final p089iI1L1Ll.ILil f15422IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final com.google.ads.mediation.pangle.IL1Iii f15423L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public PAGAppOpenAd f30114LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final IL f15424LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final MediationAppOpenAdConfiguration f15425ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public MediationAppOpenAdCallback f15426lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final MediationAdLoadCallback f15427;

    /* JADX INFO: renamed from: iLiLI丨.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public class C1047IL1Iii implements IL1Iii.InterfaceC0360IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ String f30116IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ String f30117ILil;

        /* JADX INFO: renamed from: iLiLI丨.IL1Iii$IL1Iii$IL1Iii, reason: collision with other inner class name */
        public class C1048IL1Iii implements PAGAppOpenAdLoadListener {
            public C1048IL1Iii() {
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
            /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
            public void onAdLoaded(PAGAppOpenAd pAGAppOpenAd) {
                IL1Iii iL1Iii = IL1Iii.this;
                iL1Iii.f15426lliiI1 = (MediationAppOpenAdCallback) iL1Iii.f15427.onSuccess(IL1Iii.this);
                IL1Iii.this.f30114LLL = pAGAppOpenAd;
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.cHk
            public void onError(int i, String str) {
                AdError adErrorI1I = p089iI1L1Ll.IL1Iii.I1I(i, str);
                String str2 = PangleMediationAdapter.TAG;
                adErrorI1I.toString();
                IL1Iii.this.f15427.onFailure(adErrorI1I);
            }
        }

        public C1047IL1Iii(String str, String str2) {
            this.f30116IL1Iii = str;
            this.f30117ILil = str2;
        }

        @Override // com.google.ads.mediation.pangle.IL1Iii.InterfaceC0360IL1Iii
        public void onInitializeError(AdError adError) {
            String str = PangleMediationAdapter.TAG;
            adError.toString();
            IL1Iii.this.f15427.onFailure(adError);
        }

        @Override // com.google.ads.mediation.pangle.IL1Iii.InterfaceC0360IL1Iii
        public void onInitializeSuccess() {
            PAGAppOpenRequest pAGAppOpenRequestILil = IL1Iii.this.f15422IIiI.ILil();
            pAGAppOpenRequestILil.setAdString(this.f30116IL1Iii);
            I1I.IL1Iii(pAGAppOpenRequestILil, this.f30116IL1Iii, IL1Iii.this.f15425ill);
            IL1Iii.this.f15424LlIl.Ilil(this.f30117ILil, pAGAppOpenRequestILil, new C1048IL1Iii());
        }
    }

    public class ILil implements PAGAppOpenAdInteractionListener {
        public ILil() {
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
        public void onAdClicked() {
            if (IL1Iii.this.f15426lliiI1 != null) {
                IL1Iii.this.f15426lliiI1.reportAdClicked();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
        public void onAdDismissed() {
            if (IL1Iii.this.f15426lliiI1 != null) {
                IL1Iii.this.f15426lliiI1.onAdClosed();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
        public void onAdShowed() {
            if (IL1Iii.this.f15426lliiI1 != null) {
                IL1Iii.this.f15426lliiI1.onAdOpened();
                IL1Iii.this.f15426lliiI1.reportAdImpression();
            }
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public void m10271IiL() {
        Bundle serverParameters = this.f15425ill.getServerParameters();
        String string = serverParameters.getString("placementid");
        if (TextUtils.isEmpty(string)) {
            AdError adErrorIL1Iii = p089iI1L1Ll.IL1Iii.IL1Iii(101, "Failed to load app open ad from Pangle. Missing or invalid Placement ID.");
            String str = PangleMediationAdapter.TAG;
            adErrorIL1Iii.toString();
            this.f15427.onFailure(adErrorIL1Iii);
            return;
        }
        String bidResponse = this.f15425ill.getBidResponse();
        this.f15423L11.ILil(this.f15425ill.getContext(), serverParameters.getString("appid"), new C1047IL1Iii(bidResponse, string));
    }

    @Override // com.google.android.gms.ads.mediation.MediationAppOpenAd
    public void showAd(Context context) {
        this.f30114LLL.setAdInteractionListener(new ILil());
        if (context instanceof Activity) {
            this.f30114LLL.show((Activity) context);
        } else {
            this.f30114LLL.show(null);
        }
    }

    public IL1Iii(MediationAppOpenAdConfiguration mediationAppOpenAdConfiguration, MediationAdLoadCallback mediationAdLoadCallback, com.google.ads.mediation.pangle.IL1Iii iL1Iii, IL il2, p089iI1L1Ll.ILil iLil) {
        this.f15425ill = mediationAppOpenAdConfiguration;
        this.f15427 = mediationAdLoadCallback;
        this.f15423L11 = iL1Iii;
        this.f15424LlIl = il2;
        this.f15422IIiI = iLil;
    }
}
