package lLIL1;

import android.widget.FrameLayout;
import com.google.ads.mediation.mintegral.MintegralMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationBannerAdConfiguration;
import com.mbridge.msdk.out.BannerSize;
import com.mbridge.msdk.out.MBBannerView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class ILil extends iIlL1.ILil {
    public void ILil() {
        BannerSize bannerSizeIL1Iii = iIlL1.ILil.IL1Iii(this.f15250ill.getAdSize(), this.f15250ill.getContext(), false);
        if (bannerSizeIL1Iii == null) {
            AdError adErrorIL1Iii = p111iil1.IL1Iii.IL1Iii(102, String.format("The requested banner size: %s is not supported by Mintegral SDK.", this.f15250ill.getAdSize()));
            String str = MintegralMediationAdapter.TAG;
            adErrorIL1Iii.toString();
            this.f15251.onFailure(adErrorIL1Iii);
            return;
        }
        String string = this.f15250ill.getServerParameters().getString("ad_unit_id");
        String string2 = this.f15250ill.getServerParameters().getString("placement_id");
        AdError adErrorM10519lLi1LL = p111iil1.I1I.m10519lLi1LL(string, string2);
        if (adErrorM10519lLi1LL != null) {
            this.f15251.onFailure(adErrorM10519lLi1LL);
            return;
        }
        MBBannerView mBBannerView = new MBBannerView(this.f15250ill.getContext());
        this.f15248L11 = mBBannerView;
        mBBannerView.init(bannerSizeIL1Iii, string2, string);
        this.f15248L11.setLayoutParams(new FrameLayout.LayoutParams(p111iil1.I1I.ILil(this.f15250ill.getContext(), bannerSizeIL1Iii.getWidth()), p111iil1.I1I.ILil(this.f15250ill.getContext(), bannerSizeIL1Iii.getHeight())));
        this.f15248L11.setBannerAdListener(this);
        this.f15248L11.load();
    }

    public ILil(MediationBannerAdConfiguration mediationBannerAdConfiguration, MediationAdLoadCallback mediationAdLoadCallback) {
        super(mediationBannerAdConfiguration, mediationAdLoadCallback);
    }
}
