package com.novelah.net.request;

import com.example.mvvm.baseNet.BaseRequest;
import com.facebook.appevents.internal.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u000eR\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\f\"\u0004\b\u0018\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/novelah/net/request/SubscribeCouponsReq;", "Lcom/example/mvvm/baseNet/BaseRequest;", "paymentPlatformProductCode", "", "comeFrom", Constants.GP_IAP_BASE_PLAN_ID, "offerId", "formattedPrice", Constants.GP_IAP_SUBSCRIPTION_OFFER_DETAILS, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPaymentPlatformProductCode", "()Ljava/lang/String;", "setPaymentPlatformProductCode", "(Ljava/lang/String;)V", "getComeFrom", "setComeFrom", "getBasePlanId", "setBasePlanId", "getOfferId", "setOfferId", "getFormattedPrice", "setFormattedPrice", "getSubscriptionOfferDetails", "setSubscriptionOfferDetails", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SubscribeCouponsReq extends BaseRequest {

    @Nullable
    private String basePlanId;

    @Nullable
    private String comeFrom;

    @Nullable
    private String formattedPrice;

    @Nullable
    private String offerId;

    @NotNull
    private String paymentPlatformProductCode;

    @Nullable
    private String subscriptionOfferDetails;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubscribeCouponsReq(@NotNull String paymentPlatformProductCode, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
        super("subscribeCoupons", "1.0");
        Intrinsics.checkNotNullParameter(paymentPlatformProductCode, "paymentPlatformProductCode");
        this.paymentPlatformProductCode = paymentPlatformProductCode;
        this.comeFrom = str;
        this.basePlanId = str2;
        this.offerId = str3;
        this.formattedPrice = str4;
        this.subscriptionOfferDetails = str5;
    }

    @Nullable
    public final String getBasePlanId() {
        return this.basePlanId;
    }

    @Nullable
    public final String getComeFrom() {
        return this.comeFrom;
    }

    @Nullable
    public final String getFormattedPrice() {
        return this.formattedPrice;
    }

    @Nullable
    public final String getOfferId() {
        return this.offerId;
    }

    @NotNull
    public final String getPaymentPlatformProductCode() {
        return this.paymentPlatformProductCode;
    }

    @Nullable
    public final String getSubscriptionOfferDetails() {
        return this.subscriptionOfferDetails;
    }

    public final void setBasePlanId(@Nullable String str) {
        this.basePlanId = str;
    }

    public final void setComeFrom(@Nullable String str) {
        this.comeFrom = str;
    }

    public final void setFormattedPrice(@Nullable String str) {
        this.formattedPrice = str;
    }

    public final void setOfferId(@Nullable String str) {
        this.offerId = str;
    }

    public final void setPaymentPlatformProductCode(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.paymentPlatformProductCode = str;
    }

    public final void setSubscriptionOfferDetails(@Nullable String str) {
        this.subscriptionOfferDetails = str;
    }
}
