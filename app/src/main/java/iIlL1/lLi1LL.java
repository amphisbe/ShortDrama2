package iIlL1;

import com.google.ads.mediation.mintegral.MintegralMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdCallback;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.NativeAdWithCodeListener;
import java.util.List;

/* JADX INFO: renamed from: iIlL1.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class lLi1LL extends NativeAdWithCodeListener {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public IL f15260L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public MediationAdLoadCallback f15261ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public MediationNativeAdCallback f15262;

    @Override // com.mbridge.msdk.out.NativeListener.NativeAdListener
    public void onAdFramesLoaded(List list) {
    }

    @Override // com.mbridge.msdk.out.NativeListener.NativeAdListener
    public void onAdClick(Campaign campaign) {
        MediationNativeAdCallback mediationNativeAdCallback = this.f15262;
        if (mediationNativeAdCallback != null) {
            mediationNativeAdCallback.reportAdClicked();
            this.f15262.onAdLeftApplication();
        }
    }

    @Override // com.mbridge.msdk.out.NativeListener.NativeAdListener
    public void onAdLoaded(List list, int i) {
        if (list != null && list.size() != 0) {
            this.f15260L11.IL1Iii((Campaign) list.get(0));
            this.f15262 = (MediationNativeAdCallback) this.f15261ill.onSuccess(this.f15260L11);
        } else {
            AdError adErrorIL1Iii = p111iil1.IL1Iii.IL1Iii(104, "Mintegral SDK failed to return a native ad.");
            String str = MintegralMediationAdapter.TAG;
            adErrorIL1Iii.toString();
            this.f15261ill.onFailure(adErrorIL1Iii);
        }
    }

    @Override // com.mbridge.msdk.out.NativeListener.NativeAdListener
    public void onLoggingImpression(int i) {
        MediationNativeAdCallback mediationNativeAdCallback = this.f15262;
        if (mediationNativeAdCallback != null) {
            mediationNativeAdCallback.reportAdImpression();
        }
    }

    public lLi1LL(IL il2) {
        this.f15260L11 = il2;
        this.f15261ill = il2.f15252L11;
    }

    @Override // com.mbridge.msdk.out.NativeAdWithCodeListener
    public void onAdLoadErrorWithCode(int i, String str) {
        AdError adErrorILil = p111iil1.IL1Iii.ILil(i, str);
        String str2 = MintegralMediationAdapter.TAG;
        adErrorILil.toString();
        this.f15261ill.onFailure(adErrorILil);
    }
}
