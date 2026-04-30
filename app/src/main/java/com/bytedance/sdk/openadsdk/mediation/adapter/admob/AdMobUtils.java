package com.bytedance.sdk.openadsdk.mediation.adapter.admob;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdConfiguration;
import com.bytedance.sdk.openadsdk.mediation.adapter.admob.AdMobExtras;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerSize;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerUtils;
import com.bytedance.sdk.openadsdk.mediation.adapter.util.PAGMLog;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.common.util.DeviceProperties;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class AdMobUtils {
    public static final int ERROR_ADN_INTERNAL_THROWABLE = 104;
    public static final int ERROR_AD_SHOW_FAIL = 102;
    public static final int ERROR_BANNER_SIZE_INVALID = 103;
    public static final int ERROR_INVALID_SERVER_PARAMETERS = 101;
    public static final String KEY_AD_UNIT_ID = "adn_slot_id";
    public static final String TAG = "admob_in_pangle";
    public static String requestAgent = "pangleglobal";
    private static int sChildDirected = -1;

    public static PAGMBannerUtils.PAGMBannerCollection getBannerSizeCollections(Context context) {
        ArrayList arrayList = new ArrayList();
        if (DeviceProperties.isTablet(context)) {
            arrayList.add(new PAGMBannerSize(468, 60));
            arrayList.add(new PAGMBannerSize(728, 90));
        } else {
            arrayList.add(new PAGMBannerSize(Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE, 50));
            arrayList.add(new PAGMBannerSize(Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE, 100));
            arrayList.add(new PAGMBannerSize(300, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION));
        }
        return new PAGMBannerUtils.PAGMBannerCollection(arrayList, true);
    }

    public static AdRequest createAdRequest(@NonNull PAGMAdConfiguration pAGMAdConfiguration) {
        setRequestConfig(pAGMAdConfiguration);
        AdRequest.Builder builder = new AdRequest.Builder();
        builder.setRequestAgent(requestAgent);
        Bundle bundle = new Bundle();
        if (pAGMAdConfiguration.getDoNotSell() != -1) {
            bundle.putInt("rdp", pAGMAdConfiguration.getDoNotSell());
        }
        PAGMLog.d(TAG, "getPAConsent:", Integer.valueOf(pAGMAdConfiguration.getPAConsent()));
        if (pAGMAdConfiguration.getGdprConsent() == 0 || pAGMAdConfiguration.getPAConsent() == 0) {
            bundle.putString("npa", "1");
        }
        builder.addNetworkExtrasBundle(AdMobAdapter.class, bundle);
        return builder.build();
    }

    public static int getMuteAudioStatus(@NonNull PAGMAdConfiguration pAGMAdConfiguration) {
        Bundle mediationExtras = pAGMAdConfiguration.getMediationExtras();
        int muteStatus = pAGMAdConfiguration.getMuteStatus();
        if (muteStatus == -1 && mediationExtras != null && mediationExtras.containsKey(AdMobExtras.Keys.GLOBAL_MUTE)) {
            muteStatus = mediationExtras.getInt(AdMobExtras.Keys.GLOBAL_MUTE);
        }
        PAGMLog.e(TAG, "admob muteStatus is : ", Integer.valueOf(muteStatus));
        return muteStatus;
    }

    private static void setRequestConfig(@NonNull PAGMAdConfiguration pAGMAdConfiguration) {
        boolean z;
        Bundle mediationExtras = pAGMAdConfiguration.getMediationExtras();
        RequestConfiguration.Builder builder = MobileAds.getRequestConfiguration().toBuilder();
        boolean z2 = true;
        if (mediationExtras.containsKey(AdMobExtras.Keys.TEST_DEVICE_IDS)) {
            List<String> testDeviceIds = MobileAds.getRequestConfiguration().getTestDeviceIds();
            ArrayList<String> stringArrayList = mediationExtras.getStringArrayList(AdMobExtras.Keys.TEST_DEVICE_IDS);
            if (stringArrayList != null) {
                testDeviceIds.addAll(stringArrayList);
            }
            builder.setTestDeviceIds(testDeviceIds);
            z = true;
        } else {
            z = false;
        }
        if (sChildDirected != pAGMAdConfiguration.getChildDirected()) {
            sChildDirected = pAGMAdConfiguration.getChildDirected();
            int childDirected = pAGMAdConfiguration.getChildDirected();
            if (childDirected != 0) {
                if (childDirected != 1) {
                    builder.setTagForChildDirectedTreatment(-1).build();
                } else {
                    builder.setTagForChildDirectedTreatment(1).build();
                }
            } else {
                builder.setTagForChildDirectedTreatment(0).build();
            }
        } else {
            z2 = z;
        }
        if (z2) {
            MobileAds.setRequestConfiguration(builder.build());
        }
    }
}
