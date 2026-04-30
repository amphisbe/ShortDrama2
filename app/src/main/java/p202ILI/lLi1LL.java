package p202ILI;

import android.content.Context;
import com.google.ads.mediation.mintegral.MintegralMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.out.MBBidRewardVideoHandler;
import iIlL1.iILLL1;
import org.json.JSONException;
import org.json.JSONObject;
import p111iil1.I1I;

/* JADX INFO: renamed from: 丨ILI.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class lLi1LL extends iILLL1 {

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public MBBidRewardVideoHandler f19245LlIl;

    public void IL1Iii() {
        String string = this.f15258ill.getServerParameters().getString("ad_unit_id");
        String string2 = this.f15258ill.getServerParameters().getString("placement_id");
        String bidResponse = this.f15258ill.getBidResponse();
        AdError adErrorM10518iILLL1 = I1I.m10518iILLL1(string, string2, bidResponse);
        if (adErrorM10518iILLL1 != null) {
            this.f15259.onFailure(adErrorM10518iILLL1);
            return;
        }
        this.f19245LlIl = new MBBidRewardVideoHandler(this.f15258ill.getContext(), string2, string);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(MBridgeConstans.EXTRA_KEY_WM, this.f15258ill.getWatermark());
            this.f19245LlIl.setExtraInfo(jSONObject);
        } catch (JSONException unused) {
            String str = MintegralMediationAdapter.TAG;
        }
        this.f19245LlIl.setRewardVideoListener(this);
        this.f19245LlIl.loadFromBid(bidResponse);
    }

    @Override // com.google.android.gms.ads.mediation.MediationRewardedAd
    public void showAd(Context context) {
        this.f19245LlIl.playVideoMute(I1I.Ilil(this.f15258ill.getMediationExtras()) ? 1 : 2);
        this.f19245LlIl.showFromBid();
    }

    public lLi1LL(MediationRewardedAdConfiguration mediationRewardedAdConfiguration, MediationAdLoadCallback mediationAdLoadCallback) {
        super(mediationRewardedAdConfiguration, mediationAdLoadCallback);
    }
}
