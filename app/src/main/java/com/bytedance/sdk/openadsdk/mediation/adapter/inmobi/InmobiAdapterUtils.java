package com.bytedance.sdk.openadsdk.mediation.adapter.inmobi;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdConfiguration;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMBaseAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMConst;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMErrorModel;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerSize;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerUtils;
import com.bytedance.sdk.openadsdk.mediation.adapter.util.PAGMLog;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.sdk.InMobiSdk;
import com.smartdigimkt.sdk.basead.ui.BaseATView;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class InmobiAdapterUtils {
    public static final int ERROR_ADN_INIT_ERROR = 100;
    public static final int ERROR_ADN_INTERNAL_THROWABLE = 108;
    public static final int ERROR_AD_REWARD_FAILED = 301;
    public static final int ERROR_AD_SHOW_FAILED = 300;
    public static final int ERROR_EMPTY_NATIVE_MEDIA_VIEW = 106;
    public static final int ERROR_INVALID_AD_SLOT_ID = 104;
    public static final int ERROR_INVALID_APP_ID = 102;
    public static final int ERROR_INVALID_APP_KEY = 103;
    public static final int ERROR_INVALID_BANNER_SIZE = 105;
    public static final int ERROR_INVALID_CONTEXT = 101;
    public static final int ERROR_INVALID_NATIVE_AD = 107;
    public static final String KEY_ACCOUNT_ID = "app_id";
    public static final String KEY_AD_PLACEMENT_ID = "adn_slot_id";
    public static final String KEY_SUB_AD_TYPE = "sub_ad_type";
    public static final String TAG = "inmobi_in_pangle";

    public static JSONObject getConsentObject(int i) {
        JSONObject jSONObject = new JSONObject();
        try {
            if (i == -1) {
                jSONObject.put("gdpr", 0);
                return jSONObject;
            }
            jSONObject.put("gdpr", 1);
            jSONObject.put(InMobiSdk.IM_GDPR_CONSENT_AVAILABLE, i == 1);
            return jSONObject;
        } catch (JSONException e) {
            PAGMLog.e(TAG, "getConsentObject", e.getMessage());
            return jSONObject;
        }
    }

    public static PAGMErrorModel getInmobiAdnError(@NonNull InMobiAdRequestStatus inMobiAdRequestStatus) {
        int i;
        switch (AnonymousClass1.$SwitchMap$com$inmobi$ads$InMobiAdRequestStatus$StatusCode[inMobiAdRequestStatus.getStatusCode().ordinal()]) {
            case 1:
                i = 201;
                break;
            case 2:
                i = 202;
                break;
            case 3:
                i = 203;
                break;
            case 4:
                i = 204;
                break;
            case 5:
                i = 205;
                break;
            case 6:
                i = 206;
                break;
            case 7:
                i = 207;
                break;
            case 8:
                i = 208;
                break;
            case 9:
                i = 209;
                break;
            case 10:
                i = 210;
                break;
            case 11:
                i = BaseATView.g.J;
                break;
            case 12:
                i = 212;
                break;
            case 13:
                i = Sdk.SDKError.Reason.INVALID_ADUNIT_BID_PAYLOAD_VALUE;
                break;
            case 14:
                i = Sdk.SDKError.Reason.INVALID_GZIP_BID_PAYLOAD_VALUE;
                break;
            case 15:
                i = Sdk.SDKError.Reason.AD_RESPONSE_EMPTY_VALUE;
                break;
            case 16:
                i = Sdk.SDKError.Reason.AD_RESPONSE_INVALID_TEMPLATE_TYPE_VALUE;
                break;
            case 17:
                i = Sdk.SDKError.Reason.AD_RESPONSE_TIMED_OUT_VALUE;
                break;
            case 18:
                i = Sdk.SDKError.Reason.MRAID_JS_DOES_NOT_EXIST_VALUE;
                break;
            case 19:
                i = Sdk.SDKError.Reason.MRAID_JS_COPY_FAILED_VALUE;
                break;
            case 20:
                i = Sdk.SDKError.Reason.AD_RESPONSE_RETRY_AFTER_VALUE;
                break;
            case 21:
                i = Sdk.SDKError.Reason.AD_LOAD_FAIL_RETRY_AFTER_VALUE;
                break;
            default:
                i = 200;
                break;
        }
        return new PAGMErrorModel(i, inMobiAdRequestStatus.getMessage());
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.mediation.adapter.inmobi.InmobiAdapterUtils$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$inmobi$ads$InMobiAdRequestStatus$StatusCode;

        static {
            int[] iArr = new int[InMobiAdRequestStatus.StatusCode.values().length];
            $SwitchMap$com$inmobi$ads$InMobiAdRequestStatus$StatusCode = iArr;
            try {
                iArr[InMobiAdRequestStatus.StatusCode.NO_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$inmobi$ads$InMobiAdRequestStatus$StatusCode[InMobiAdRequestStatus.StatusCode.NETWORK_UNREACHABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$inmobi$ads$InMobiAdRequestStatus$StatusCode[InMobiAdRequestStatus.StatusCode.NO_FILL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$inmobi$ads$InMobiAdRequestStatus$StatusCode[InMobiAdRequestStatus.StatusCode.REQUEST_INVALID.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$inmobi$ads$InMobiAdRequestStatus$StatusCode[InMobiAdRequestStatus.StatusCode.REQUEST_PENDING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$inmobi$ads$InMobiAdRequestStatus$StatusCode[InMobiAdRequestStatus.StatusCode.REQUEST_TIMED_OUT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$inmobi$ads$InMobiAdRequestStatus$StatusCode[InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$inmobi$ads$InMobiAdRequestStatus$StatusCode[InMobiAdRequestStatus.StatusCode.SERVER_ERROR.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$inmobi$ads$InMobiAdRequestStatus$StatusCode[InMobiAdRequestStatus.StatusCode.AD_ACTIVE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$inmobi$ads$InMobiAdRequestStatus$StatusCode[InMobiAdRequestStatus.StatusCode.EARLY_REFRESH_REQUEST.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$inmobi$ads$InMobiAdRequestStatus$StatusCode[InMobiAdRequestStatus.StatusCode.AD_NO_LONGER_AVAILABLE.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$inmobi$ads$InMobiAdRequestStatus$StatusCode[InMobiAdRequestStatus.StatusCode.MISSING_REQUIRED_DEPENDENCIES.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$inmobi$ads$InMobiAdRequestStatus$StatusCode[InMobiAdRequestStatus.StatusCode.REPETITIVE_LOAD.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$com$inmobi$ads$InMobiAdRequestStatus$StatusCode[InMobiAdRequestStatus.StatusCode.GDPR_COMPLIANCE_ENFORCED.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$com$inmobi$ads$InMobiAdRequestStatus$StatusCode[InMobiAdRequestStatus.StatusCode.GET_SIGNALS_CALLED_WHILE_LOADING.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$com$inmobi$ads$InMobiAdRequestStatus$StatusCode[InMobiAdRequestStatus.StatusCode.LOAD_WITH_RESPONSE_CALLED_WHILE_LOADING.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$com$inmobi$ads$InMobiAdRequestStatus$StatusCode[InMobiAdRequestStatus.StatusCode.INVALID_RESPONSE_IN_LOAD.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                $SwitchMap$com$inmobi$ads$InMobiAdRequestStatus$StatusCode[InMobiAdRequestStatus.StatusCode.MONETIZATION_DISABLED.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                $SwitchMap$com$inmobi$ads$InMobiAdRequestStatus$StatusCode[InMobiAdRequestStatus.StatusCode.CALLED_FROM_WRONG_THREAD.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                $SwitchMap$com$inmobi$ads$InMobiAdRequestStatus$StatusCode[InMobiAdRequestStatus.StatusCode.CONFIGURATION_ERROR.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                $SwitchMap$com$inmobi$ads$InMobiAdRequestStatus$StatusCode[InMobiAdRequestStatus.StatusCode.LOW_MEMORY.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
        }
    }

    public static PAGMBannerUtils.PAGMBannerCollection getBannerSizeCollections() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new PAGMBannerSize(Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE, 50));
        arrayList.add(new PAGMBannerSize(300, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION));
        return new PAGMBannerUtils.PAGMBannerCollection(arrayList, false);
    }

    public static long getPlacementId(Bundle bundle) {
        String string = bundle.getString("adn_slot_id");
        if (TextUtils.isEmpty(string)) {
            return 0L;
        }
        try {
            return Long.parseLong(string);
        } catch (NumberFormatException unused) {
            PAGMLog.e(TAG, "placement id cannot be casted to a Long type");
            return 0L;
        }
    }

    public static PAGMErrorModel getAdapterError(int i) {
        String str;
        switch (i) {
            case 101:
                str = "context might be null";
                break;
            case 102:
                str = "invalid app id";
                break;
            case 103:
                str = "invalid app key";
                break;
            case 104:
                str = "invalid ad slot id";
                break;
            case 105:
                str = "invalid banner size";
                break;
            case 106:
                str = "mediaView is empty";
                break;
            case 107:
                str = "the returned ads have diverged";
                break;
            default:
                str = "Inmobi Adapter error Code: ";
                break;
        }
        return new PAGMErrorModel(i, str);
    }

    public static PAGMErrorModel getInmobiAdnError(int i) {
        String str;
        if (i == 300) {
            str = "Inmobi ad failed to show";
        } else if (i != 301) {
            str = "Inmobi Adn error Code: ";
        } else {
            str = "Inmobi reward ad failed to earn rewards";
        }
        return new PAGMErrorModel(i, str);
    }

    public static void setCpmAfterAdLoaded(PAGMBaseAd pAGMBaseAd, PAGMAdConfiguration pAGMAdConfiguration, AdMetaInfo adMetaInfo) {
        if (pAGMAdConfiguration.getServerParameters().getInt(PAGMConst.KEY_MEDIATION_REQ_TYPE, -1) == 1 && adMetaInfo != null) {
            pAGMBaseAd.setClientBiddingCpm(adMetaInfo.getBid());
        }
    }

    public static void updatePrivacyStatus(int i, int i2, int i3) {
        boolean z;
        boolean z2 = false;
        PAGMLog.d(TAG, "gdpr you set is: ", Integer.valueOf(i), ", coppa you set is: ", Integer.valueOf(i3));
        InMobiSdk.updateGDPRConsent(getConsentObject(i));
        PAGMLog.d(TAG, "Inmobi API updateGDPRConsent", "(", getConsentObject(i), ")");
        if (i3 != -1) {
            if (i3 == 1) {
                z = true;
            } else {
                z = false;
            }
            PAGMLog.d(TAG, "Inmobi API setIsAgeRestricted", "(", Boolean.valueOf(z), ")");
            if (i3 == 1) {
                z2 = true;
            }
            InMobiSdk.setIsAgeRestricted(z2);
        }
    }
}
