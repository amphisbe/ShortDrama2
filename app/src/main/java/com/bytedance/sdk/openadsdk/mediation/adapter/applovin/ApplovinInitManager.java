package com.bytedance.sdk.openadsdk.mediation.adapter.applovin;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import com.applovin.mediation.MaxSegmentCollection;
import com.applovin.sdk.AppLovinMediationProvider;
import com.applovin.sdk.AppLovinPrivacySettings;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkConfiguration;
import com.applovin.sdk.AppLovinSdkInitializationConfiguration;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMInitConfiguration;
import com.bytedance.sdk.openadsdk.mediation.adapter.util.PAGMLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class ApplovinInitManager {
    public static final int INITIALIZED = 2;
    public static final int INITIALIZING = 1;
    public static final int UNINITIALIZED = 0;
    private static final ApplovinInitManager mManagerInstance = new ApplovinInitManager();
    private final AtomicInteger initializationStatus = new AtomicInteger(0);
    private ArrayList<OnInitializeSuccessListener> initializerListeners = new ArrayList<>();
    private ArrayList<String> panglemAdPlacement;

    public interface OnInitializeSuccessListener {
        void onInitializeSuccess();
    }

    public void initSdk(String str, Context context, final OnInitializeSuccessListener onInitializeSuccessListener) {
        ArrayList<String> arrayList;
        if (this.initializationStatus.get() == 2) {
            onInitializeSuccessListener.onInitializeSuccess();
            PAGMLog.e("ApplovinInitManager", "max initialize success in addInitCallback()");
            return;
        }
        if (this.initializationStatus.get() == 1) {
            synchronized (ApplovinInitManager.class) {
                this.initializerListeners.add(onInitializeSuccessListener);
            }
            return;
        }
        this.initializationStatus.set(1);
        PAGMLog.e("ApplovinInitManager", "Start initialization");
        AppLovinSdkInitializationConfiguration.Builder mediationProvider = AppLovinSdkInitializationConfiguration.builder(str, context).setMediationProvider(AppLovinMediationProvider.MAX);
        if (AppLovinUtils.isOpenAdUnitIds() && (arrayList = this.panglemAdPlacement) != null && !arrayList.isEmpty()) {
            mediationProvider.setAdUnitIds(this.panglemAdPlacement);
        }
        MaxSegmentCollection segment = AppLovinUtils.getSegment();
        if (segment != null) {
            mediationProvider.setSegmentCollection(segment);
        }
        AppLovinSdk.getInstance(context).initialize(mediationProvider.build(), new AppLovinSdk.SdkInitializationListener() { // from class: com.bytedance.sdk.openadsdk.mediation.adapter.applovin.ApplovinInitManager.1
            @Override // com.applovin.sdk.AppLovinSdk.SdkInitializationListener
            public void onSdkInitialized(AppLovinSdkConfiguration appLovinSdkConfiguration) {
                ApplovinInitManager.this.initializationStatus.set(2);
                onInitializeSuccessListener.onInitializeSuccess();
                PAGMLog.e("ApplovinInitManager", "applovin initialize success");
                synchronized (ApplovinInitManager.class) {
                    try {
                        if (!ApplovinInitManager.this.initializerListeners.isEmpty()) {
                            Iterator it = ApplovinInitManager.this.initializerListeners.iterator();
                            while (it.hasNext()) {
                                ((OnInitializeSuccessListener) it.next()).onInitializeSuccess();
                            }
                            ApplovinInitManager.this.initializerListeners = null;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        });
    }

    public static ApplovinInitManager getInstance() {
        return mManagerInstance;
    }

    public void privacySetting(@NonNull PAGMInitConfiguration pAGMInitConfiguration) {
        Bundle mediationExtras = pAGMInitConfiguration.getMediationExtras();
        if (mediationExtras != null) {
            this.panglemAdPlacement = mediationExtras.getStringArrayList("panglem_ad_placement");
        }
        int gdprConsent = pAGMInitConfiguration.getGdprConsent();
        if (gdprConsent == 1) {
            AppLovinPrivacySettings.setHasUserConsent(true, pAGMInitConfiguration.getContext());
        } else if (gdprConsent == 0) {
            AppLovinPrivacySettings.setHasUserConsent(false, pAGMInitConfiguration.getContext());
        }
        int doNotSell = pAGMInitConfiguration.getDoNotSell();
        if (doNotSell == 0) {
            AppLovinPrivacySettings.setDoNotSell(true, pAGMInitConfiguration.getContext());
        } else if (doNotSell == 1) {
            AppLovinPrivacySettings.setDoNotSell(false, pAGMInitConfiguration.getContext());
        }
        AppLovinUtils.setPAConsent(pAGMInitConfiguration.getPaConsent(), pAGMInitConfiguration.getContext());
    }
}
