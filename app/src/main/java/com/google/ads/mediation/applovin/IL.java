package com.google.ads.mediation.applovin;

import android.content.Context;
import com.applovin.mediation.BuildConfig;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkConfiguration;
import com.applovin.sdk.AppLovinSdkInitializationConfiguration;

/* JADX INFO: renamed from: com.google.ads.mediation.applovin.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class IL {

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static IL f25166ILil;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final L11I f25167IL1Iii = new L11I();

    /* JADX INFO: renamed from: com.google.ads.mediation.applovin.I丨L$IL1Iii */
    public class IL1Iii implements AppLovinSdk.SdkInitializationListener {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ ILil f25168IL1Iii;

        public IL1Iii(ILil iLil) {
            this.f25168IL1Iii = iLil;
        }

        @Override // com.applovin.sdk.AppLovinSdk.SdkInitializationListener
        public void onSdkInitialized(AppLovinSdkConfiguration appLovinSdkConfiguration) {
            this.f25168IL1Iii.onInitializeSuccess();
        }
    }

    /* JADX INFO: renamed from: com.google.ads.mediation.applovin.I丨L$ILil */
    public interface ILil {
        void onInitializeSuccess();
    }

    public static IL IL1Iii() {
        if (f25166ILil == null) {
            f25166ILil = new IL();
        }
        return f25166ILil;
    }

    public AppLovinSdk I1I(Context context) {
        return this.f25167IL1Iii.IL1Iii(context);
    }

    public void ILil(Context context, String str, ILil iLil) {
        this.f25167IL1Iii.IL1Iii(context).initialize(AppLovinSdkInitializationConfiguration.builder(str).setMediationProvider("admob").setPluginVersion(BuildConfig.ADAPTER_VERSION).build(), new IL1Iii(iLil));
    }
}
