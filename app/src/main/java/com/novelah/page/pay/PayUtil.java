package com.novelah.page.pay;

import com.android.billingclient.api.ProductDetails;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0010\u0010\b\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0010\u0010\t\u001a\u00020\n2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\u000b"}, d2 = {"Lcom/novelah/page/pay/PayUtil;", "", "<init>", "()V", "getFormattedPrice", "", "productDetails", "Lcom/android/billingclient/api/ProductDetails;", "getPriceCurrencyCode", "getPriceAmountMicros", "", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PayUtil {

    @NotNull
    public static final PayUtil INSTANCE = new PayUtil();

    @NotNull
    public final String getFormattedPrice(@Nullable ProductDetails productDetails) {
        if (productDetails == null) {
            return "";
        }
        if (Intrinsics.areEqual(productDetails.getProductType(), "inapp")) {
            if (productDetails.getOneTimePurchaseOfferDetails() == null) {
                return "";
            }
            ProductDetails.OneTimePurchaseOfferDetails oneTimePurchaseOfferDetails = productDetails.getOneTimePurchaseOfferDetails();
            Intrinsics.checkNotNull(oneTimePurchaseOfferDetails);
            return oneTimePurchaseOfferDetails.getFormattedPrice();
        }
        if (productDetails.getSubscriptionOfferDetails() == null) {
            return "";
        }
        List<ProductDetails.SubscriptionOfferDetails> subscriptionOfferDetails = productDetails.getSubscriptionOfferDetails();
        Intrinsics.checkNotNull(subscriptionOfferDetails);
        if (subscriptionOfferDetails.size() <= 0) {
            return "";
        }
        List<ProductDetails.SubscriptionOfferDetails> subscriptionOfferDetails2 = productDetails.getSubscriptionOfferDetails();
        Intrinsics.checkNotNull(subscriptionOfferDetails2);
        if (subscriptionOfferDetails2.get(0) == null) {
            return "";
        }
        List<ProductDetails.SubscriptionOfferDetails> subscriptionOfferDetails3 = productDetails.getSubscriptionOfferDetails();
        Intrinsics.checkNotNull(subscriptionOfferDetails3);
        if (subscriptionOfferDetails3.get(0).getPricingPhases() == null) {
            return "";
        }
        List<ProductDetails.SubscriptionOfferDetails> subscriptionOfferDetails4 = productDetails.getSubscriptionOfferDetails();
        Intrinsics.checkNotNull(subscriptionOfferDetails4);
        if (subscriptionOfferDetails4.get(0).getPricingPhases().getPricingPhaseList().size() <= 0) {
            return "";
        }
        List<ProductDetails.SubscriptionOfferDetails> subscriptionOfferDetails5 = productDetails.getSubscriptionOfferDetails();
        Intrinsics.checkNotNull(subscriptionOfferDetails5);
        if (subscriptionOfferDetails5.get(0).getPricingPhases().getPricingPhaseList().get(0).getFormattedPrice() == null) {
            return "";
        }
        List<ProductDetails.SubscriptionOfferDetails> subscriptionOfferDetails6 = productDetails.getSubscriptionOfferDetails();
        Intrinsics.checkNotNull(subscriptionOfferDetails6);
        return subscriptionOfferDetails6.get(0).getPricingPhases().getPricingPhaseList().get(0).getFormattedPrice();
    }

    public final double getPriceAmountMicros(@Nullable ProductDetails productDetails) {
        long priceAmountMicros;
        if (productDetails == null) {
            return 0.0d;
        }
        if (Intrinsics.areEqual(productDetails.getProductType(), "inapp")) {
            if (productDetails.getOneTimePurchaseOfferDetails() == null) {
                return 0.0d;
            }
            ProductDetails.OneTimePurchaseOfferDetails oneTimePurchaseOfferDetails = productDetails.getOneTimePurchaseOfferDetails();
            Intrinsics.checkNotNull(oneTimePurchaseOfferDetails);
            priceAmountMicros = oneTimePurchaseOfferDetails.getPriceAmountMicros();
        } else {
            if (productDetails.getSubscriptionOfferDetails() == null) {
                return 0.0d;
            }
            List<ProductDetails.SubscriptionOfferDetails> subscriptionOfferDetails = productDetails.getSubscriptionOfferDetails();
            Intrinsics.checkNotNull(subscriptionOfferDetails);
            if (subscriptionOfferDetails.size() <= 0) {
                return 0.0d;
            }
            List<ProductDetails.SubscriptionOfferDetails> subscriptionOfferDetails2 = productDetails.getSubscriptionOfferDetails();
            Intrinsics.checkNotNull(subscriptionOfferDetails2);
            if (subscriptionOfferDetails2.get(0) == null) {
                return 0.0d;
            }
            List<ProductDetails.SubscriptionOfferDetails> subscriptionOfferDetails3 = productDetails.getSubscriptionOfferDetails();
            Intrinsics.checkNotNull(subscriptionOfferDetails3);
            if (subscriptionOfferDetails3.get(0).getPricingPhases() == null) {
                return 0.0d;
            }
            List<ProductDetails.SubscriptionOfferDetails> subscriptionOfferDetails4 = productDetails.getSubscriptionOfferDetails();
            Intrinsics.checkNotNull(subscriptionOfferDetails4);
            if (subscriptionOfferDetails4.get(0).getPricingPhases().getPricingPhaseList().size() <= 0) {
                return 0.0d;
            }
            List<ProductDetails.SubscriptionOfferDetails> subscriptionOfferDetails5 = productDetails.getSubscriptionOfferDetails();
            Intrinsics.checkNotNull(subscriptionOfferDetails5);
            subscriptionOfferDetails5.get(0).getPricingPhases().getPricingPhaseList().get(0).getPriceAmountMicros();
            List<ProductDetails.SubscriptionOfferDetails> subscriptionOfferDetails6 = productDetails.getSubscriptionOfferDetails();
            Intrinsics.checkNotNull(subscriptionOfferDetails6);
            priceAmountMicros = subscriptionOfferDetails6.get(0).getPricingPhases().getPricingPhaseList().get(0).getPriceAmountMicros();
        }
        return priceAmountMicros / 1000000.0d;
    }

    @NotNull
    public final String getPriceCurrencyCode(@Nullable ProductDetails productDetails) {
        if (productDetails == null) {
            return "";
        }
        if (Intrinsics.areEqual(productDetails.getProductType(), "inapp")) {
            if (productDetails.getOneTimePurchaseOfferDetails() == null) {
                return "";
            }
            ProductDetails.OneTimePurchaseOfferDetails oneTimePurchaseOfferDetails = productDetails.getOneTimePurchaseOfferDetails();
            Intrinsics.checkNotNull(oneTimePurchaseOfferDetails);
            return oneTimePurchaseOfferDetails.getPriceCurrencyCode();
        }
        if (productDetails.getSubscriptionOfferDetails() == null) {
            return "";
        }
        List<ProductDetails.SubscriptionOfferDetails> subscriptionOfferDetails = productDetails.getSubscriptionOfferDetails();
        Intrinsics.checkNotNull(subscriptionOfferDetails);
        if (subscriptionOfferDetails.size() <= 0) {
            return "";
        }
        List<ProductDetails.SubscriptionOfferDetails> subscriptionOfferDetails2 = productDetails.getSubscriptionOfferDetails();
        Intrinsics.checkNotNull(subscriptionOfferDetails2);
        if (subscriptionOfferDetails2.get(0) == null) {
            return "";
        }
        List<ProductDetails.SubscriptionOfferDetails> subscriptionOfferDetails3 = productDetails.getSubscriptionOfferDetails();
        Intrinsics.checkNotNull(subscriptionOfferDetails3);
        if (subscriptionOfferDetails3.get(0).getPricingPhases() == null) {
            return "";
        }
        List<ProductDetails.SubscriptionOfferDetails> subscriptionOfferDetails4 = productDetails.getSubscriptionOfferDetails();
        Intrinsics.checkNotNull(subscriptionOfferDetails4);
        if (subscriptionOfferDetails4.get(0).getPricingPhases().getPricingPhaseList().size() <= 0) {
            return "";
        }
        List<ProductDetails.SubscriptionOfferDetails> subscriptionOfferDetails5 = productDetails.getSubscriptionOfferDetails();
        Intrinsics.checkNotNull(subscriptionOfferDetails5);
        if (subscriptionOfferDetails5.get(0).getPricingPhases().getPricingPhaseList().get(0).getPriceCurrencyCode() == null) {
            return "";
        }
        List<ProductDetails.SubscriptionOfferDetails> subscriptionOfferDetails6 = productDetails.getSubscriptionOfferDetails();
        Intrinsics.checkNotNull(subscriptionOfferDetails6);
        return subscriptionOfferDetails6.get(0).getPricingPhases().getPricingPhaseList().get(0).getPriceCurrencyCode();
    }

    private PayUtil() {
    }
}
