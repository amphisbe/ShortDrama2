package p202ILI;

import android.widget.FrameLayout;
import com.google.ads.mediation.mintegral.MintegralFactory;
import com.google.ads.mediation.mintegral.MintegralMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationBannerAdConfiguration;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.out.BannerSize;
import com.mbridge.msdk.out.MBBannerView;
import org.json.JSONException;
import org.json.JSONObject;
import p111iil1.I1I;
import p111iil1.IL1Iii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class ILil extends iIlL1.ILil {
    public void ILil() {
        BannerSize bannerSizeIL1Iii = iIlL1.ILil.IL1Iii(this.f15250ill.getAdSize(), this.f15250ill.getContext(), true);
        if (bannerSizeIL1Iii == null) {
            AdError adErrorIL1Iii = IL1Iii.IL1Iii(102, String.format("The requested banner size: %s is not supported by Mintegral SDK.", this.f15250ill.getAdSize()));
            String str = MintegralMediationAdapter.TAG;
            adErrorIL1Iii.toString();
            this.f15251.onFailure(adErrorIL1Iii);
            return;
        }
        String string = this.f15250ill.getServerParameters().getString("ad_unit_id");
        String string2 = this.f15250ill.getServerParameters().getString("placement_id");
        String bidResponse = this.f15250ill.getBidResponse();
        AdError adErrorM10518iILLL1 = I1I.m10518iILLL1(string, string2, bidResponse);
        if (adErrorM10518iILLL1 != null) {
            this.f15251.onFailure(adErrorM10518iILLL1);
            return;
        }
        MBBannerView mBBannerViewCreateMBBannerView = MintegralFactory.createMBBannerView(this.f15250ill.getContext());
        this.f15248L11 = mBBannerViewCreateMBBannerView;
        mBBannerViewCreateMBBannerView.init(bannerSizeIL1Iii, string2, string);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(MBridgeConstans.EXTRA_KEY_WM, this.f15250ill.getWatermark());
            this.f15248L11.setExtraInfo(jSONObject);
        } catch (JSONException unused) {
            String str2 = MintegralMediationAdapter.TAG;
        }
        this.f15248L11.setLayoutParams(new FrameLayout.LayoutParams(I1I.ILil(this.f15250ill.getContext(), bannerSizeIL1Iii.getWidth()), I1I.ILil(this.f15250ill.getContext(), bannerSizeIL1Iii.getHeight())));
        this.f15248L11.setBannerAdListener(this);
        this.f15248L11.loadFromBid(bidResponse);
    }

    public ILil(MediationBannerAdConfiguration mediationBannerAdConfiguration, MediationAdLoadCallback mediationAdLoadCallback) {
        super(mediationBannerAdConfiguration, mediationAdLoadCallback);
    }
}
