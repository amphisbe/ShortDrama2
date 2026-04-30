package p202ILI;

import android.content.Context;
import com.google.ads.mediation.mintegral.MintegralBidNewInterstitialAdWrapper;
import com.google.ads.mediation.mintegral.MintegralFactory;
import com.google.ads.mediation.mintegral.MintegralMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAdConfiguration;
import com.mbridge.msdk.MBridgeConstans;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class I1I extends iIlL1.I1I {

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public MintegralBidNewInterstitialAdWrapper f19242LlIl;

    public void IL1Iii() {
        String string = this.f15242ill.getServerParameters().getString("ad_unit_id");
        String string2 = this.f15242ill.getServerParameters().getString("placement_id");
        String bidResponse = this.f15242ill.getBidResponse();
        AdError adErrorM10518iILLL1 = p111iil1.I1I.m10518iILLL1(string, string2, bidResponse);
        if (adErrorM10518iILLL1 != null) {
            this.f15243.onFailure(adErrorM10518iILLL1);
            return;
        }
        MintegralBidNewInterstitialAdWrapper mintegralBidNewInterstitialAdWrapperCreateBidInterstitialHandler = MintegralFactory.createBidInterstitialHandler();
        this.f19242LlIl = mintegralBidNewInterstitialAdWrapperCreateBidInterstitialHandler;
        mintegralBidNewInterstitialAdWrapperCreateBidInterstitialHandler.createAd(this.f15242ill.getContext(), string2, string);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(MBridgeConstans.EXTRA_KEY_WM, this.f15242ill.getWatermark());
            this.f19242LlIl.setExtraInfo(jSONObject);
        } catch (JSONException unused) {
            String str = MintegralMediationAdapter.TAG;
        }
        this.f19242LlIl.setInterstitialVideoListener(this);
        this.f19242LlIl.loadFromBid(bidResponse);
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAd
    public void showAd(Context context) {
        this.f19242LlIl.playVideoMute(p111iil1.I1I.Ilil(this.f15242ill.getMediationExtras()) ? 1 : 2);
        this.f19242LlIl.showFromBid();
    }

    public I1I(MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration, MediationAdLoadCallback mediationAdLoadCallback) {
        super(mediationInterstitialAdConfiguration, mediationAdLoadCallback);
    }
}
