package lLIL1;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.google.ads.mediation.mintegral.MintegralFactory;
import com.google.ads.mediation.mintegral.MintegralSplashAdWrapper;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationAppOpenAdConfiguration;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class IL1Iii extends iIlL1.IL1Iii {
    public void IL1Iii() {
        Bundle serverParameters = this.f15246ill.getServerParameters();
        String string = serverParameters.getString("ad_unit_id");
        String string2 = serverParameters.getString("placement_id");
        AdError adErrorM10519lLi1LL = p111iil1.I1I.m10519lLi1LL(string, string2);
        if (adErrorM10519lLi1LL != null) {
            this.f15247.onFailure(adErrorM10519lLi1LL);
            return;
        }
        MintegralSplashAdWrapper mintegralSplashAdWrapperCreateSplashAdWrapper = MintegralFactory.createSplashAdWrapper();
        this.f15245LlIl = mintegralSplashAdWrapperCreateSplashAdWrapper;
        mintegralSplashAdWrapperCreateSplashAdWrapper.createAd(string2, string);
        this.f15245LlIl.setSplashLoadListener(this);
        this.f15245LlIl.setSplashShowListener(this);
        this.f15245LlIl.preLoad();
    }

    @Override // com.google.android.gms.ads.mediation.MediationAppOpenAd
    public void showAd(Context context) {
        Activity activity = (Activity) context;
        if (this.f15245LlIl != null) {
            RelativeLayout relativeLayout = new RelativeLayout(activity);
            ((ViewGroup) activity.getWindow().getDecorView().findViewById(R.id.content)).addView(relativeLayout);
            this.f15245LlIl.show(relativeLayout);
        }
    }

    public IL1Iii(MediationAppOpenAdConfiguration mediationAppOpenAdConfiguration, MediationAdLoadCallback mediationAdLoadCallback) {
        super(mediationAppOpenAdConfiguration, mediationAdLoadCallback);
    }
}
