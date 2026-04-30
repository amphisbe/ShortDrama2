package com.android.billingclient.api;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.facebook.appevents.internal.Constants;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class ProductDetails {
    private final String zza;
    private final JSONObject zzb;
    private final String zzc;
    private final String zzd;
    private final String zze;
    private final String zzf;
    private final String zzg;
    private final String zzh;

    @Nullable
    private final String zzi;

    @Nullable
    private final List zzj;

    @Nullable
    private final List zzk;

    public static final class OneTimePurchaseOfferDetails {
        private final String zza;
        private final long zzb;
        private final String zzc;

        @Nullable
        private final String zzd;

        @Nullable
        private final String zze;

        @Nullable
        private final String zzf;
        private final List zzg;

        @Nullable
        private final Long zzh;

        @Nullable
        private final DiscountDisplayInfo zzi;

        @Nullable
        private final ValidTimeWindow zzj;

        @Nullable
        private final LimitedQuantityInfo zzk;

        @Nullable
        private final String zzl;

        @Nullable
        private final RentalDetails zzm;

        @Nullable
        private final zzcs zzn;

        @zzl
        public static final class DiscountDisplayInfo {

            @Nullable
            private final Integer zza;

            @Nullable
            private final DiscountAmount zzb;

            @Nullable
            @zzl
            public DiscountAmount getDiscountAmount() {
                return this.zzb;
            }

            @Nullable
            @zzl
            public Integer getPercentageDiscount() {
                return this.zza;
            }

            @zzl
            public static final class DiscountAmount {
                private final String zza;
                private final long zzb;
                private final String zzc;

                @NonNull
                public String getDiscountAmountCurrencyCode() {
                    return this.zzc;
                }

                public long getDiscountAmountMicros() {
                    return this.zzb;
                }

                @NonNull
                public String getFormattedDiscountAmount() {
                    return this.zza;
                }

                public DiscountAmount(JSONObject jSONObject) {
                    this.zza = jSONObject.optString("formattedDiscountAmount");
                    this.zzb = jSONObject.optLong("discountAmountMicros");
                    this.zzc = jSONObject.optString("discountAmountCurrencyCode");
                }
            }

            public DiscountDisplayInfo(JSONObject jSONObject) throws JSONException {
                Integer numValueOf;
                if (jSONObject.has("percentageDiscount")) {
                    numValueOf = Integer.valueOf(jSONObject.optInt("percentageDiscount"));
                } else {
                    numValueOf = null;
                }
                this.zza = numValueOf;
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("discountAmount");
                this.zzb = jSONObjectOptJSONObject != null ? new DiscountAmount(jSONObjectOptJSONObject) : null;
            }
        }

        @Nullable
        @zzl
        public DiscountDisplayInfo getDiscountDisplayInfo() {
            return this.zzi;
        }

        @NonNull
        public String getFormattedPrice() {
            return this.zza;
        }

        @Nullable
        @zzl
        public Long getFullPriceMicros() {
            return this.zzh;
        }

        @Nullable
        @zzl
        public LimitedQuantityInfo getLimitedQuantityInfo() {
            return this.zzk;
        }

        @Nullable
        @zzm
        @zzl
        public String getOfferId() {
            return this.zze;
        }

        @Nullable
        @zzl
        public List<String> getOfferTags() {
            return this.zzg;
        }

        @Nullable
        @zzm
        @zzl
        public String getOfferToken() {
            return this.zzd;
        }

        public long getPriceAmountMicros() {
            return this.zzb;
        }

        @NonNull
        public String getPriceCurrencyCode() {
            return this.zzc;
        }

        @Nullable
        @zzm
        public String getPurchaseOptionId() {
            return this.zzf;
        }

        @Nullable
        @zzm
        public RentalDetails getRentalDetails() {
            return this.zzm;
        }

        @Nullable
        @zzl
        public ValidTimeWindow getValidTimeWindow() {
            return this.zzj;
        }

        @Nullable
        public final zzcs zza() {
            return this.zzn;
        }

        @Nullable
        public final String zzb() {
            return this.zzl;
        }

        @zzl
        public static final class LimitedQuantityInfo {
            private final int zza;
            private final int zzb;

            @zzl
            public int getMaximumQuantity() {
                return this.zza;
            }

            @zzl
            public int getRemainingQuantity() {
                return this.zzb;
            }

            public LimitedQuantityInfo(JSONObject jSONObject) throws JSONException {
                this.zza = jSONObject.getInt("maximumQuantity");
                this.zzb = jSONObject.getInt("remainingQuantity");
            }
        }

        @zzm
        public static final class RentalDetails {

            @Nullable
            private final String rentalExpirationPeriod;
            private final String rentalPeriod;

            @Nullable
            @zzm
            public String getRentalExpirationPeriod() {
                return this.rentalExpirationPeriod;
            }

            @NonNull
            @zzm
            public String getRentalPeriod() {
                return this.rentalPeriod;
            }

            public RentalDetails(JSONObject jSONObject) throws JSONException {
                this.rentalPeriod = jSONObject.getString("rentalPeriod");
                String strOptString = jSONObject.optString("rentalExpirationPeriod");
                this.rentalExpirationPeriod = true == strOptString.isEmpty() ? null : strOptString;
            }
        }

        @zzl
        public static final class ValidTimeWindow {

            @Nullable
            private final Long zza;

            @Nullable
            private final Long zzb;

            @Nullable
            @zzl
            public Long getEndTimeMillis() {
                return this.zzb;
            }

            @Nullable
            @zzl
            public Long getStartTimeMillis() {
                return this.zza;
            }

            public ValidTimeWindow(JSONObject jSONObject) throws JSONException {
                Long lValueOf;
                if (jSONObject.has("startTimeMillis")) {
                    lValueOf = Long.valueOf(jSONObject.optLong("startTimeMillis"));
                } else {
                    lValueOf = null;
                }
                this.zza = lValueOf;
                this.zzb = jSONObject.has("endTimeMillis") ? Long.valueOf(jSONObject.optLong("endTimeMillis")) : null;
            }
        }

        public OneTimePurchaseOfferDetails(JSONObject jSONObject) throws JSONException {
            Long lValueOf;
            DiscountDisplayInfo discountDisplayInfo;
            ValidTimeWindow validTimeWindow;
            LimitedQuantityInfo limitedQuantityInfo;
            RentalDetails rentalDetails;
            this.zza = jSONObject.optString("formattedPrice");
            this.zzb = jSONObject.optLong(Constants.GP_IAP_PRICE_AMOUNT_MICROS_V5V7);
            this.zzc = jSONObject.optString(Constants.GP_IAP_PRICE_CURRENCY_CODE_V5V7);
            String strOptString = jSONObject.optString("offerIdToken");
            this.zzd = true == strOptString.isEmpty() ? null : strOptString;
            String strOptString2 = jSONObject.optString("offerId");
            this.zze = true == strOptString2.isEmpty() ? null : strOptString2;
            String strOptString3 = jSONObject.optString("purchaseOptionId");
            this.zzf = true == strOptString3.isEmpty() ? null : strOptString3;
            jSONObject.optInt("offerType");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("offerTags");
            this.zzg = new ArrayList();
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    this.zzg.add(jSONArrayOptJSONArray.getString(i));
                }
            }
            if (jSONObject.has("fullPriceMicros")) {
                lValueOf = Long.valueOf(jSONObject.optLong("fullPriceMicros"));
            } else {
                lValueOf = null;
            }
            this.zzh = lValueOf;
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("discountDisplayInfo");
            if (jSONObjectOptJSONObject == null) {
                discountDisplayInfo = null;
            } else {
                discountDisplayInfo = new DiscountDisplayInfo(jSONObjectOptJSONObject);
            }
            this.zzi = discountDisplayInfo;
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("validTimeWindow");
            if (jSONObjectOptJSONObject2 == null) {
                validTimeWindow = null;
            } else {
                validTimeWindow = new ValidTimeWindow(jSONObjectOptJSONObject2);
            }
            this.zzj = validTimeWindow;
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("limitedQuantityInfo");
            if (jSONObjectOptJSONObject3 == null) {
                limitedQuantityInfo = null;
            } else {
                limitedQuantityInfo = new LimitedQuantityInfo(jSONObjectOptJSONObject3);
            }
            this.zzk = limitedQuantityInfo;
            this.zzl = jSONObject.optString("serializedDocid");
            JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("preorderDetails");
            if (jSONObjectOptJSONObject4 != null) {
                jSONObjectOptJSONObject4.getLong("preorderReleaseTimeMillis");
                jSONObjectOptJSONObject4.getLong("preorderPresaleEndTimeMillis");
            }
            JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("rentalDetails");
            if (jSONObjectOptJSONObject5 == null) {
                rentalDetails = null;
            } else {
                rentalDetails = new RentalDetails(jSONObjectOptJSONObject5);
            }
            this.zzm = rentalDetails;
            JSONObject jSONObjectOptJSONObject6 = jSONObject.optJSONObject("autoPayDetails");
            this.zzn = jSONObjectOptJSONObject6 != null ? new zzcs(jSONObjectOptJSONObject6) : null;
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray(Constants.GP_IAP_SUBSCRIPTION_PRICING_PHASES);
            if (jSONArrayOptJSONArray2 == null) {
                return;
            }
            new PricingPhases(jSONArrayOptJSONArray2);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface RecurrenceMode {
        public static final int FINITE_RECURRING = 2;
        public static final int INFINITE_RECURRING = 1;
        public static final int NON_RECURRING = 3;
    }

    @NonNull
    public String getDescription() {
        return this.zzg;
    }

    @NonNull
    public String getName() {
        return this.zzf;
    }

    @Nullable
    @zzm
    @zzl
    public List<OneTimePurchaseOfferDetails> getOneTimePurchaseOfferDetailsList() {
        return this.zzk;
    }

    @NonNull
    public String getProductId() {
        return this.zzc;
    }

    @NonNull
    public String getProductType() {
        return this.zzd;
    }

    @Nullable
    public List<SubscriptionOfferDetails> getSubscriptionOfferDetails() {
        return this.zzj;
    }

    @NonNull
    public String getTitle() {
        return this.zze;
    }

    public final String zzb() {
        return this.zzh;
    }

    @Nullable
    public String zzc() {
        return this.zzi;
    }

    @Nullable
    public final List zzd() {
        return this.zzk;
    }

    @zzj
    public static final class InstallmentPlanDetails {
        private final int commitmentPaymentsCount;
        private final int subsequentCommitmentPaymentsCount;

        @zzj
        public int getInstallmentPlanCommitmentPaymentsCount() {
            return this.commitmentPaymentsCount;
        }

        @zzj
        public int getSubsequentInstallmentPlanCommitmentPaymentsCount() {
            return this.subsequentCommitmentPaymentsCount;
        }

        public InstallmentPlanDetails(JSONObject jSONObject) throws JSONException {
            this.commitmentPaymentsCount = jSONObject.getInt("commitmentPaymentsCount");
            this.subsequentCommitmentPaymentsCount = jSONObject.optInt("subsequentCommitmentPaymentsCount");
        }
    }

    public static final class PricingPhase {
        private final String zza;
        private final long zzb;
        private final String zzc;
        private final String zzd;
        private final int zze;
        private final int zzf;

        public int getBillingCycleCount() {
            return this.zze;
        }

        @NonNull
        public String getBillingPeriod() {
            return this.zzd;
        }

        @NonNull
        public String getFormattedPrice() {
            return this.zza;
        }

        public long getPriceAmountMicros() {
            return this.zzb;
        }

        @NonNull
        public String getPriceCurrencyCode() {
            return this.zzc;
        }

        public int getRecurrenceMode() {
            return this.zzf;
        }

        public PricingPhase(JSONObject jSONObject) {
            this.zzd = jSONObject.optString(Constants.GP_IAP_BILLING_PERIOD);
            this.zzc = jSONObject.optString(Constants.GP_IAP_PRICE_CURRENCY_CODE_V5V7);
            this.zza = jSONObject.optString("formattedPrice");
            this.zzb = jSONObject.optLong(Constants.GP_IAP_PRICE_AMOUNT_MICROS_V5V7);
            this.zzf = jSONObject.optInt(Constants.GP_IAP_RECURRENCE_MODE);
            this.zze = jSONObject.optInt("billingCycleCount");
        }
    }

    public static class PricingPhases {
        private final List zza;

        @NonNull
        public List<PricingPhase> getPricingPhaseList() {
            return this.zza;
        }

        public PricingPhases(JSONArray jSONArray) {
            ArrayList arrayList = new ArrayList();
            if (jSONArray != null) {
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null) {
                        arrayList.add(new PricingPhase(jSONObjectOptJSONObject));
                    }
                }
            }
            this.zza = arrayList;
        }
    }

    public static final class SubscriptionOfferDetails {
        private final String zza;

        @Nullable
        private final String zzb;
        private final String zzc;
        private final PricingPhases zzd;
        private final List zze;

        @Nullable
        private final InstallmentPlanDetails zzf;

        @NonNull
        public String getBasePlanId() {
            return this.zza;
        }

        @Nullable
        @zzj
        public InstallmentPlanDetails getInstallmentPlanDetails() {
            return this.zzf;
        }

        @Nullable
        public String getOfferId() {
            return this.zzb;
        }

        @NonNull
        public List<String> getOfferTags() {
            return this.zze;
        }

        @NonNull
        public String getOfferToken() {
            return this.zzc;
        }

        @NonNull
        public PricingPhases getPricingPhases() {
            return this.zzd;
        }

        public SubscriptionOfferDetails(JSONObject jSONObject) throws JSONException {
            this.zza = jSONObject.optString(Constants.GP_IAP_BASE_PLAN_ID);
            String strOptString = jSONObject.optString("offerId");
            this.zzb = true == strOptString.isEmpty() ? null : strOptString;
            this.zzc = jSONObject.getString("offerIdToken");
            this.zzd = new PricingPhases(jSONObject.getJSONArray(Constants.GP_IAP_SUBSCRIPTION_PRICING_PHASES));
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("installmentPlanDetails");
            this.zzf = jSONObjectOptJSONObject != null ? new InstallmentPlanDetails(jSONObjectOptJSONObject) : null;
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("transitionPlanDetails");
            if (jSONObjectOptJSONObject2 != null) {
                jSONObjectOptJSONObject2.getString("productId");
                jSONObjectOptJSONObject2.optString("title");
                jSONObjectOptJSONObject2.optString("name");
                jSONObjectOptJSONObject2.optString("description");
                jSONObjectOptJSONObject2.optString(Constants.GP_IAP_BASE_PLAN_ID);
                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("pricingPhase");
                if (jSONObjectOptJSONObject3 != null) {
                    new PricingPhase(jSONObjectOptJSONObject3);
                }
            }
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("offerTags");
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    arrayList.add(jSONArrayOptJSONArray.getString(i));
                }
            }
            this.zze = arrayList;
        }
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ProductDetails) {
            return TextUtils.equals(this.zza, ((ProductDetails) obj).zza);
        }
        return false;
    }

    @Nullable
    public OneTimePurchaseOfferDetails getOneTimePurchaseOfferDetails() {
        List list = this.zzk;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return (OneTimePurchaseOfferDetails) list.get(0);
    }

    public int hashCode() {
        return this.zza.hashCode();
    }

    @NonNull
    public String toString() {
        List list = this.zzj;
        return "ProductDetails{jsonString='" + this.zza + "', parsedJson=" + this.zzb.toString() + ", productId='" + this.zzc + "', productType='" + this.zzd + "', title='" + this.zze + "', productDetailsToken='" + this.zzh + "', subscriptionOfferDetails=" + String.valueOf(list) + "}";
    }

    @NonNull
    public final String zza() {
        return this.zzb.optString("packageName");
    }

    public ProductDetails(String str) throws JSONException {
        ArrayList arrayList;
        this.zza = str;
        JSONObject jSONObject = new JSONObject(str);
        this.zzb = jSONObject;
        String strOptString = jSONObject.optString("productId");
        this.zzc = strOptString;
        String strOptString2 = jSONObject.optString("type");
        this.zzd = strOptString2;
        if (!TextUtils.isEmpty(strOptString)) {
            if (!TextUtils.isEmpty(strOptString2)) {
                this.zze = jSONObject.optString("title");
                this.zzf = jSONObject.optString("name");
                this.zzg = jSONObject.optString("description");
                jSONObject.optString("packageDisplayName");
                jSONObject.optString("iconUrl");
                this.zzh = jSONObject.optString("skuDetailsToken");
                this.zzi = jSONObject.optString("serializedDocid");
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(Constants.GP_IAP_SUBSCRIPTION_OFFER_DETAILS);
                if (jSONArrayOptJSONArray != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        arrayList2.add(new SubscriptionOfferDetails(jSONArrayOptJSONArray.getJSONObject(i)));
                    }
                    this.zzj = arrayList2;
                } else {
                    if (!strOptString2.equals("subs") && !strOptString2.equals("play_pass_subs")) {
                        arrayList = null;
                    } else {
                        arrayList = new ArrayList();
                    }
                    this.zzj = arrayList;
                }
                JSONObject jSONObjectOptJSONObject = this.zzb.optJSONObject(Constants.GP_IAP_ONE_TIME_PURCHASE_OFFER_DETAILS);
                JSONArray jSONArrayOptJSONArray2 = this.zzb.optJSONArray("oneTimePurchaseOfferDetailsList");
                ArrayList arrayList3 = new ArrayList();
                if (jSONArrayOptJSONArray2 != null) {
                    for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                        arrayList3.add(new OneTimePurchaseOfferDetails(jSONArrayOptJSONArray2.getJSONObject(i2)));
                    }
                    this.zzk = arrayList3;
                    return;
                }
                if (jSONObjectOptJSONObject != null) {
                    arrayList3.add(new OneTimePurchaseOfferDetails(jSONObjectOptJSONObject));
                    this.zzk = arrayList3;
                    return;
                } else {
                    this.zzk = null;
                    return;
                }
            }
            throw new IllegalArgumentException("Product type cannot be empty.");
        }
        throw new IllegalArgumentException("Product id cannot be empty.");
    }
}
