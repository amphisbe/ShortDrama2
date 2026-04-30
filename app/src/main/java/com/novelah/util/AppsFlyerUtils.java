package com.novelah.util;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import com.android.billingclient.api.ProductDetails;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0016\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0012J\u0016\u0010\u0013\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0015J\u0010\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u001c\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00070\u00182\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u000e\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u0007J\u000e\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u0012J\u000e\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020 J\u0010\u0010!\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u001f\u001a\u00020 R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\""}, d2 = {"Lcom/novelah/util/AppsFlyerUtils;", "", "<init>", "()V", "Inited", "", "LOG_TAG", "", "getLOG_TAG", "()Ljava/lang/String;", "setLOG_TAG", "(Ljava/lang/String;)V", "initAppsFlyer", "", AdminPermission.CONTEXT, "Landroid/content/Context;", "logAdRevenue", "adValue", "Lorg/json/JSONObject;", "sendPurchase", "productDetails", "Lcom/android/billingclient/api/ProductDetails;", "isSubscription", "extractPriceAndCurrency", "Lkotlin/Pair;", "", "setCustomerUserId", "userId", "deliveryAttribution", "deepLinkObj", "clipboardHasContent", "activity", "Landroid/app/Activity;", "getClipboardContent", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppsFlyerUtils {
    private static boolean Inited;

    @NotNull
    public static final AppsFlyerUtils INSTANCE = new AppsFlyerUtils();

    @NotNull
    private static String LOG_TAG = "AppsFlyerUtils";

    public final void deliveryAttribution(@NotNull JSONObject deepLinkObj) {
        Intrinsics.checkNotNullParameter(deepLinkObj, "deepLinkObj");
    }

    public final void initAppsFlyer(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void logAdRevenue(@NotNull Context context, @NotNull JSONObject adValue) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adValue, "adValue");
    }

    public final void sendPurchase(@NotNull Context context, @NotNull ProductDetails productDetails) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(productDetails, "productDetails");
    }

    public final void setCustomerUserId(@NotNull String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
    }

    public final boolean clipboardHasContent(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Object systemService = activity.getSystemService("clipboard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        return ((ClipboardManager) systemService).hasPrimaryClip();
    }

    @Nullable
    public final String getClipboardContent(@NotNull Activity activity) {
        String string;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Object systemService = activity.getSystemService("clipboard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ClipboardManager clipboardManager = (ClipboardManager) systemService;
        ClipData primaryClip = clipboardManager.getPrimaryClip();
        if (primaryClip != null && primaryClip.getItemCount() > 0) {
            CharSequence text = primaryClip.getItemAt(0).getText();
            if (text == null || (string = text.toString()) == null) {
                string = "";
            }
            if (new Regex("^(storymorph|storymorph2a)://[a-zA-Z0-9.-]+.*").matches(string)) {
                clipboardManager.setPrimaryClip(ClipData.newPlainText("", ""));
                return string;
            }
        }
        return null;
    }

    @NotNull
    public final String getLOG_TAG() {
        return LOG_TAG;
    }

    public final void setLOG_TAG(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        LOG_TAG = str;
    }

    private AppsFlyerUtils() {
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
