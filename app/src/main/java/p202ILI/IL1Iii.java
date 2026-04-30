package p202ILI;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.google.ads.mediation.mintegral.MintegralFactory;
import com.google.ads.mediation.mintegral.MintegralMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationAppOpenAdConfiguration;
import com.mbridge.msdk.MBridgeConstans;
import org.json.JSONException;
import org.json.JSONObject;
import p111iil1.I1I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class IL1Iii extends iIlL1.IL1Iii {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public String f19243IIiI;

    public void IL1Iii() {
        Bundle serverParameters = this.f15246ill.getServerParameters();
        String string = serverParameters.getString("ad_unit_id");
        String string2 = serverParameters.getString("placement_id");
        String bidResponse = this.f15246ill.getBidResponse();
        this.f19243IIiI = bidResponse;
        AdError adErrorM10518iILLL1 = I1I.m10518iILLL1(string, string2, bidResponse);
        if (adErrorM10518iILLL1 != null) {
            this.f15247.onFailure(adErrorM10518iILLL1);
            return;
        }
        this.f15245LlIl = MintegralFactory.createSplashAdWrapper();
        String watermark = this.f15246ill.getWatermark();
        if (!TextUtils.isEmpty(watermark)) {
            ILil(watermark);
        }
        this.f15245LlIl.createAd(string2, string);
        this.f15245LlIl.setSplashLoadListener(this);
        this.f15245LlIl.setSplashShowListener(this);
        this.f15245LlIl.preLoadByToken(this.f19243IIiI);
    }

    public final void ILil(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(MBridgeConstans.EXTRA_KEY_WM, str);
            this.f15245LlIl.setExtraInfo(jSONObject);
        } catch (JSONException unused) {
            String str2 = MintegralMediationAdapter.TAG;
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationAppOpenAd
    public void showAd(Context context) {
        Activity activity = (Activity) context;
        if (this.f15245LlIl != null) {
            RelativeLayout relativeLayout = new RelativeLayout(activity);
            ((ViewGroup) activity.getWindow().getDecorView().findViewById(R.id.content)).addView(relativeLayout);
            this.f15245LlIl.show(relativeLayout, this.f19243IIiI);
        }
    }

    public IL1Iii(MediationAppOpenAdConfiguration mediationAppOpenAdConfiguration, MediationAdLoadCallback mediationAdLoadCallback) {
        super(mediationAppOpenAdConfiguration, mediationAdLoadCallback);
    }
}
