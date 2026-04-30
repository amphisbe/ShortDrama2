package com.novelah.util;

import android.content.Context;
import android.os.Bundle;
import com.android.billingclient.api.ProductDetails;
import com.applovin.mediation.MaxAd;
import com.applovin.sdk.AppLovinSdk;
import com.bytedance.sdk.openadsdk.api.model.PAGAdEcpmInfo;
import com.bytedance.sdk.openadsdk.api.model.PAGRevenueInfo;
import com.example.mvvm.tools.LogUtil;
import com.example.mvvm.utils.AppUtils;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.AdapterResponseInfo;
import com.google.android.gms.ads.ResponseInfo;
import com.smartdigimkt.b0.a;
import com.tiktok.TikTokBusinessSdk;
import com.tiktok.appevents.base.TTAdRevenueEvent;
import com.tiktok.appevents.contents.TTContentParams;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import com.tiktok.appevents.contents.TTPurchaseEvent;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0010\u0010\f\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\u000eJ\u0016\u0010\u000f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0011J(\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0007J\u0016\u0010\u0019\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u001bJ\u0012\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0007H\u0002J\u0010\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u001c\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u00070!2\u0006\u0010\u001a\u001a\u00020\u001bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/novelah/util/TiktokUtil;", "", "<init>", "()V", "Inited", "", "LOG_TAG", "", "initTiktok", "", AdminPermission.CONTEXT, "Landroid/content/Context;", "logPangleAdRevenue", "pagRevenueInfo", "Lcom/bytedance/sdk/openadsdk/api/model/PAGRevenueInfo;", "logMaxAdRevenue", "maxAd", "Lcom/applovin/mediation/MaxAd;", "logAdmobAdRevenue", "adUnitId", "responseInfo", "Lcom/google/android/gms/ads/ResponseInfo;", "adValue", "Lcom/google/android/gms/ads/AdValue;", "adFormat", "sendPurchase", "productDetails", "Lcom/android/billingclient/api/ProductDetails;", "toTTCurrency", "Lcom/tiktok/appevents/contents/TTContentsEventConstants$Currency;", "code", "isSubscription", "extractPriceAndCurrency", "Lkotlin/Pair;", "", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TiktokUtil {

    @NotNull
    public static final TiktokUtil INSTANCE = new TiktokUtil();
    private static boolean Inited = false;

    @NotNull
    private static final String LOG_TAG = "TiktokUtil";

    public final void sendPurchase(@NotNull Context context, @NotNull ProductDetails productDetails) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(productDetails, "productDetails");
        if (Inited) {
            try {
                Pair<Double, String> pairExtractPriceAndCurrency = extractPriceAndCurrency(productDetails);
                double dDoubleValue = pairExtractPriceAndCurrency.component1().doubleValue();
                String strComponent2 = pairExtractPriceAndCurrency.component2();
                if (dDoubleValue <= 0.0d) {
                    LogUtil.INSTANCE.d(LOG_TAG, "Price is 0. Skip sending purchase event.");
                    return;
                }
                String name = productDetails.getName();
                if (name == null) {
                    name = "unknown_product";
                }
                String description = productDetails.getDescription();
                if (description == null) {
                    description = name;
                }
                String productId = productDetails.getProductId();
                Intrinsics.checkNotNullExpressionValue(productId, "getProductId(...)");
                String str = isSubscription(productDetails) ? "subscription" : "inapp";
                TikTokBusinessSdk.trackTTEvent(TTPurchaseEvent.newBuilder().setDescription(description).setCurrency(toTTCurrency(strComponent2)).setValue(dDoubleValue).setContents(TTContentParams.newBuilder().setContentId(productId).setContentCategory(str).setBrand("GooglePlay").setPrice((float) dDoubleValue).setQuantity(1).setContentName(name).build()).setContentType(str).build());
            } catch (Exception e) {
                LogUtil.INSTANCE.e(LOG_TAG, "Exception when sending purchase event: " + e.getLocalizedMessage());
            }
        }
    }

    private final TTContentsEventConstants.Currency toTTCurrency(String code) {
        if (code == null || StringsKt.isBlank(code)) {
            return TTContentsEventConstants.Currency.USD;
        }
        try {
            String upperCase = code.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            return TTContentsEventConstants.Currency.valueOf(upperCase);
        } catch (Exception unused) {
            LogUtil.INSTANCE.e("TT_IAP", "Unsupported currency: " + code + ", fallback to USD");
            return TTContentsEventConstants.Currency.USD;
        }
    }

    public final void initTiktok(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        TikTokBusinessSdk.TTConfig tTAppId = new TikTokBusinessSdk.TTConfig(context.getApplicationContext()).setAppId(AppUtils.INSTANCE.appPackageName(context)).setTTAppId("7566928885816754183");
        TikTokBusinessSdk.identify(com.example.mvvm.utils.IL1Iii.I1I(context), null, null, null);
        TikTokBusinessSdk.initializeSdk(tTAppId, new TikTokBusinessSdk.TTInitCallback() { // from class: com.novelah.util.TiktokUtil.initTiktok.1
            @Override // com.tiktok.TikTokBusinessSdk.TTInitCallback
            public void fail(int code, String msg) {
                TiktokUtil.Inited = false;
            }

            @Override // com.tiktok.TikTokBusinessSdk.TTInitCallback
            public void success() {
                TiktokUtil.Inited = true;
            }
        });
        TikTokBusinessSdk.startTrack();
    }

    public final void logAdmobAdRevenue(@NotNull String adUnitId, @Nullable ResponseInfo responseInfo, @NotNull AdValue adValue, @NotNull String adFormat) {
        String adSourceInstanceId;
        String adSourceName;
        String adSourceId;
        String adSourceInstanceName;
        String str;
        String string;
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(adValue, "adValue");
        Intrinsics.checkNotNullParameter(adFormat, "adFormat");
        if (Inited) {
            AdapterResponseInfo loadedAdapterResponseInfo = responseInfo != null ? responseInfo.getLoadedAdapterResponseInfo() : null;
            Bundle responseExtras = responseInfo != null ? responseInfo.getResponseExtras() : null;
            JSONObject jSONObject = new JSONObject();
            long valueMicros = adValue.getValueMicros();
            String currencyCode = adValue.getCurrencyCode();
            Intrinsics.checkNotNullExpressionValue(currencyCode, "getCurrencyCode(...)");
            int precisionType = adValue.getPrecisionType();
            String string2 = "";
            if (loadedAdapterResponseInfo != null) {
                adSourceName = loadedAdapterResponseInfo.getAdSourceName();
                adSourceId = loadedAdapterResponseInfo.getAdSourceId();
                adSourceInstanceName = loadedAdapterResponseInfo.getAdSourceInstanceName();
                adSourceInstanceId = loadedAdapterResponseInfo.getAdSourceInstanceId();
            } else {
                adSourceInstanceId = "";
                adSourceName = adSourceInstanceId;
                adSourceId = adSourceName;
                adSourceInstanceName = adSourceId;
            }
            if (responseExtras != null) {
                string2 = responseExtras.getString("mediation_group_name");
                String string3 = responseExtras.getString("mediation_ab_test_name");
                string = responseExtras.getString("mediation_ab_test_variant");
                str = string3;
            } else {
                str = "";
                string = str;
            }
            try {
                jSONObject.put("event_id", UUID.randomUUID().toString());
                jSONObject.put("value", valueMicros);
                jSONObject.put("currency_code", currencyCode);
                jSONObject.put("precision", precisionType);
                jSONObject.put("ad_unit_id", adUnitId);
                jSONObject.put("ad_source_name", adSourceName);
                jSONObject.put("ad_source_id", adSourceId);
                jSONObject.put("ad_source_instance_name", adSourceInstanceName);
                jSONObject.put("ad_source_instance_id", adSourceInstanceId);
                jSONObject.put("mediation_group_name", string2);
                jSONObject.put("mediation_ab_test_name", str);
                jSONObject.put("mediation_ab_test_variant", string);
                jSONObject.put("device_ad_mediation_platform", "admob_sdk");
                jSONObject.put("ad_format", adFormat);
            } catch (JSONException unused) {
            }
            TikTokBusinessSdk.trackTTEvent(TTAdRevenueEvent.newBuilder(jSONObject).build());
        }
    }

    public final void logMaxAdRevenue(@NotNull Context context, @NotNull MaxAd maxAd) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(maxAd, "maxAd");
        if (Inited) {
            double revenue = maxAd.getRevenue();
            String countryCode = AppLovinSdk.getInstance(context).getConfiguration().getCountryCode();
            String networkName = maxAd.getNetworkName();
            String adUnitId = maxAd.getAdUnitId();
            String string = maxAd.getFormat().toString();
            String placement = maxAd.getPlacement();
            String networkPlacement = maxAd.getNetworkPlacement();
            try {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("event_id", UUID.randomUUID().toString());
                    jSONObject.put("revenue", revenue);
                    jSONObject.put(a.H1, countryCode);
                    jSONObject.put("network_name", networkName);
                    jSONObject.put("ad_unit_id", adUnitId);
                    jSONObject.put("ad_format", string);
                    jSONObject.put("placement", placement);
                    jSONObject.put("network_placement", networkPlacement);
                    jSONObject.put("device_ad_mediation_platform", "applovin_max_sdk");
                } catch (JSONException unused) {
                }
                TikTokBusinessSdk.trackTTEvent(TTAdRevenueEvent.newBuilder(jSONObject).build());
            } catch (Exception unused2) {
            }
        }
    }

    public final void logPangleAdRevenue(@Nullable PAGRevenueInfo pagRevenueInfo) {
        PAGAdEcpmInfo showEcpm;
        if (!Inited || pagRevenueInfo == null || (showEcpm = pagRevenueInfo.getShowEcpm()) == null) {
            return;
        }
        try {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            String revenue = showEcpm.getRevenue();
            String currency = showEcpm.getCurrency();
            String adnName = showEcpm.getAdnName();
            String adUnit = showEcpm.getAdUnit();
            String country = showEcpm.getCountry();
            String adFormat = showEcpm.getAdFormat();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("event_id", string);
            jSONObject.put("revenue", revenue);
            jSONObject.put("currency_code", currency);
            jSONObject.put("network_name", adnName);
            jSONObject.put("ad_unit_id", adUnit);
            jSONObject.put(a.H1, country);
            jSONObject.put("ad_format", adFormat);
            jSONObject.put("device_ad_mediation_platform", "pangle_sdk");
            if (TikTokBusinessSdk.isInitialized()) {
                TikTokBusinessSdk.trackTTEvent(TTAdRevenueEvent.newBuilder(jSONObject).build());
            }
        } catch (Exception e) {
            LogUtil.INSTANCE.e("PangleRevenue", "Callback failed: " + e.getMessage());
        }
    }

    private TiktokUtil() {
    }

    private final Pair<Double, String> extractPriceAndCurrency(ProductDetails productDetails) {
        ProductDetails.SubscriptionOfferDetails subscriptionOfferDetails;
        ProductDetails.PricingPhases pricingPhases;
        List<ProductDetails.PricingPhase> pricingPhaseList;
        ProductDetails.PricingPhase pricingPhase;
        List<ProductDetails.SubscriptionOfferDetails> subscriptionOfferDetails2 = productDetails.getSubscriptionOfferDetails();
        if (subscriptionOfferDetails2 != null && (subscriptionOfferDetails = (ProductDetails.SubscriptionOfferDetails) CollectionsKt.firstOrNull((List) subscriptionOfferDetails2)) != null && (pricingPhases = subscriptionOfferDetails.getPricingPhases()) != null && (pricingPhaseList = pricingPhases.getPricingPhaseList()) != null && (pricingPhase = (ProductDetails.PricingPhase) CollectionsKt.firstOrNull((List) pricingPhaseList)) != null) {
            return new Pair<>(Double.valueOf(pricingPhase.getPriceAmountMicros() / 1000000.0d), pricingPhase.getPriceCurrencyCode());
        }
        ProductDetails.OneTimePurchaseOfferDetails oneTimePurchaseOfferDetails = productDetails.getOneTimePurchaseOfferDetails();
        if (oneTimePurchaseOfferDetails != null) {
            return new Pair<>(Double.valueOf(oneTimePurchaseOfferDetails.getPriceAmountMicros() / 1000000.0d), oneTimePurchaseOfferDetails.getPriceCurrencyCode());
        }
        return new Pair<>(Double.valueOf(0.0d), "USD");
    }

    private final boolean isSubscription(ProductDetails productDetails) {
        if (productDetails.getSubscriptionOfferDetails() != null) {
            return true;
        }
        return false;
    }
}
