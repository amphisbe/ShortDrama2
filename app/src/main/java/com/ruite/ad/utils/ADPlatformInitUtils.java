package com.ruite.ad.utils;

import android.content.Context;
import android.text.TextUtils;
import com.applovin.sdk.AppLovinMediationProvider;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkConfiguration;
import com.applovin.sdk.AppLovinSdkInitializationConfiguration;
import com.applovin.sdk.AppLovinSdkSettings;
import com.bytedance.sdk.openadsdk.api.PAGMInitSuccessModel;
import com.bytedance.sdk.openadsdk.api.init.PAGMConfig;
import com.bytedance.sdk.openadsdk.api.init.PAGMSdk;
import com.bytedance.sdk.openadsdk.api.model.PAGErrorModel;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.ads.initialization.InitializationStatus;
import com.google.android.gms.ads.initialization.OnInitializationCompleteListener;
import com.google.android.gms.common.util.CollectionUtils;
import com.ruite.ad.ADManage;
import com.ruite.ad.AdListPositionResponse;
import com.ruite.ad.SpConstant;
import com.ruite.ad.utils.ADPlatformInitUtils;
import com.ruite.easyad.R;
import com.thinkup.core.api.TUSDK;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class ADPlatformInitUtils {
    private static boolean isAdMobInit;
    private static boolean isApplovinInit;
    private static boolean isPangleInit;
    private List<AdListPositionResponse> adListPositionResponseList;

    public class IL1Iii implements AppLovinSdk.SdkInitializationListener {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ SdkInitListener f29214IL1Iii;

        @Override // com.applovin.sdk.AppLovinSdk.SdkInitializationListener
        public void onSdkInitialized(AppLovinSdkConfiguration appLovinSdkConfiguration) {
            ADPlatformInitUtils.isApplovinInit = true;
            SdkInitListener sdkInitListener = this.f29214IL1Iii;
            if (sdkInitListener != null) {
                sdkInitListener.onSdkInitialized();
            }
        }

        public IL1Iii(SdkInitListener sdkInitListener) {
            this.f29214IL1Iii = sdkInitListener;
        }
    }

    public class ILil implements PAGMSdk.PAGMInitCallback {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ SdkInitListener f29215IL1Iii;

        @Override // com.bytedance.sdk.openadsdk.api.init.PAGMSdk.PAGMInitCallback
        public void fail(PAGErrorModel pAGErrorModel) {
        }

        @Override // com.bytedance.sdk.openadsdk.api.init.PAGMSdk.PAGMInitCallback
        public void success(PAGMInitSuccessModel pAGMInitSuccessModel) {
            ADPlatformInitUtils.isPangleInit = true;
            SdkInitListener sdkInitListener = this.f29215IL1Iii;
            if (sdkInitListener != null) {
                sdkInitListener.onSdkInitialized();
            }
        }

        public ILil(SdkInitListener sdkInitListener) {
            this.f29215IL1Iii = sdkInitListener;
        }
    }

    public interface SdkInitListener {
        void onSdkInitialized();
    }

    public static /* synthetic */ void ILil(SdkInitListener sdkInitListener, InitializationStatus initializationStatus) {
        isAdMobInit = true;
        if (sdkInitListener != null) {
            sdkInitListener.onSdkInitialized();
        }
    }

    public static /* synthetic */ void IL1Iii(boolean z, Context context, final SdkInitListener sdkInitListener) {
        if (isAdMobInit) {
            if (sdkInitListener != null) {
                sdkInitListener.onSdkInitialized();
            }
        } else {
            if (z) {
                MobileAds.setRequestConfiguration(new RequestConfiguration.Builder().setTestDeviceIds(Arrays.asList("debf74dc-3a0e-4b87-a034-7b6ec8d047b9")).build());
            }
            MobileAds.initialize(context.getApplicationContext(), new OnInitializationCompleteListener() { // from class: LL丨il1iI.ILil
                @Override // com.google.android.gms.ads.initialization.OnInitializationCompleteListener
                public final void onInitializationComplete(InitializationStatus initializationStatus) {
                    ADPlatformInitUtils.ILil(sdkInitListener, initializationStatus);
                }
            });
        }
    }

    public static void initAdMob(final Context context, final boolean z, final SdkInitListener sdkInitListener) {
        new Thread(new Runnable() { // from class: LL丨il1iI.IL1Iii
            @Override // java.lang.Runnable
            public final void run() {
                ADPlatformInitUtils.IL1Iii(z, context, sdkInitListener);
            }
        }).start();
    }

    public static void initApplovin(Context context, String str, boolean z, SdkInitListener sdkInitListener) {
        if (isApplovinInit) {
            if (sdkInitListener != null) {
                sdkInitListener.onSdkInitialized();
            }
        } else {
            AppLovinSdkSettings settings = AppLovinSdk.getInstance(context.getApplicationContext()).getSettings();
            if (!TextUtils.isEmpty(ADManage.getInstance().getUserID())) {
                settings.setUserIdentifier(ADManage.getInstance().getUserID());
            }
            settings.getTermsAndPrivacyPolicyFlowSettings().setShowTermsAndPrivacyPolicyAlertInGdpr(true);
            AppLovinSdk.getInstance(context.getApplicationContext()).initialize(AppLovinSdkInitializationConfiguration.builder(str).setMediationProvider(AppLovinMediationProvider.MAX).build(), new IL1Iii(sdkInitListener));
        }
    }

    public static void initPangle(Context context, SdkInitListener sdkInitListener) {
        if (!isPangleInit) {
            PAGMSdk.init(context, new PAGMConfig.Builder().appId("8796279").appIcon(R.drawable.icon).debugLog(false).build(), new ILil(sdkInitListener));
        } else if (sdkInitListener != null) {
            sdkInitListener.onSdkInitialized();
        }
    }

    public void loadAd(String str) {
        if (CollectionUtils.isEmpty(this.adListPositionResponseList)) {
            return;
        }
        for (AdListPositionResponse adListPositionResponse : this.adListPositionResponseList) {
        }
    }

    public void loadAdConfig() {
        if (CollectionUtils.isEmpty(this.adListPositionResponseList)) {
            return;
        }
        this.adListPositionResponseList = AdListPositionResponse.getclazz2(SPUtils.getString(SpConstant.ADLISTPOSITION, ""));
    }

    public static void initTopOn(Context context, String str, String str2) {
        TUSDK.init(context.getApplicationContext(), str, str2);
    }
}
