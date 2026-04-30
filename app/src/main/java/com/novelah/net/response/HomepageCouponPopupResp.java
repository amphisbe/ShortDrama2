package com.novelah.net.response;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003JE\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u000eR\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\f\"\u0004\b\u0018\u0010\u000e¨\u0006&"}, d2 = {"Lcom/novelah/net/response/HomepageCouponPopupResp;", "", "couponName", "", "overTime", "discount", "couponId", "balanceDiamonds", "type", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCouponName", "()Ljava/lang/String;", "setCouponName", "(Ljava/lang/String;)V", "getOverTime", "setOverTime", "getDiscount", "setDiscount", "getCouponId", "setCouponId", "getBalanceDiamonds", "setBalanceDiamonds", "getType", "setType", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class HomepageCouponPopupResp {

    @NotNull
    private String balanceDiamonds;

    @NotNull
    private String couponId;

    @NotNull
    private String couponName;

    @NotNull
    private String discount;

    @NotNull
    private String overTime;

    @NotNull
    private String type;

    public static /* synthetic */ HomepageCouponPopupResp copy$default(HomepageCouponPopupResp homepageCouponPopupResp, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = homepageCouponPopupResp.couponName;
        }
        if ((i & 2) != 0) {
            str2 = homepageCouponPopupResp.overTime;
        }
        if ((i & 4) != 0) {
            str3 = homepageCouponPopupResp.discount;
        }
        if ((i & 8) != 0) {
            str4 = homepageCouponPopupResp.couponId;
        }
        if ((i & 16) != 0) {
            str5 = homepageCouponPopupResp.balanceDiamonds;
        }
        if ((i & 32) != 0) {
            str6 = homepageCouponPopupResp.type;
        }
        String str7 = str5;
        String str8 = str6;
        return homepageCouponPopupResp.copy(str, str2, str3, str4, str7, str8);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCouponName() {
        return this.couponName;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOverTime() {
        return this.overTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDiscount() {
        return this.discount;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCouponId() {
        return this.couponId;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getBalanceDiamonds() {
        return this.balanceDiamonds;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    public final HomepageCouponPopupResp copy(@NotNull String couponName, @NotNull String overTime, @NotNull String discount, @NotNull String couponId, @NotNull String balanceDiamonds, @NotNull String type) {
        Intrinsics.checkNotNullParameter(couponName, "couponName");
        Intrinsics.checkNotNullParameter(overTime, "overTime");
        Intrinsics.checkNotNullParameter(discount, "discount");
        Intrinsics.checkNotNullParameter(couponId, "couponId");
        Intrinsics.checkNotNullParameter(balanceDiamonds, "balanceDiamonds");
        Intrinsics.checkNotNullParameter(type, "type");
        return new HomepageCouponPopupResp(couponName, overTime, discount, couponId, balanceDiamonds, type);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HomepageCouponPopupResp)) {
            return false;
        }
        HomepageCouponPopupResp homepageCouponPopupResp = (HomepageCouponPopupResp) other;
        return Intrinsics.areEqual(this.couponName, homepageCouponPopupResp.couponName) && Intrinsics.areEqual(this.overTime, homepageCouponPopupResp.overTime) && Intrinsics.areEqual(this.discount, homepageCouponPopupResp.discount) && Intrinsics.areEqual(this.couponId, homepageCouponPopupResp.couponId) && Intrinsics.areEqual(this.balanceDiamonds, homepageCouponPopupResp.balanceDiamonds) && Intrinsics.areEqual(this.type, homepageCouponPopupResp.type);
    }

    public int hashCode() {
        return (((((((((this.couponName.hashCode() * 31) + this.overTime.hashCode()) * 31) + this.discount.hashCode()) * 31) + this.couponId.hashCode()) * 31) + this.balanceDiamonds.hashCode()) * 31) + this.type.hashCode();
    }

    @NotNull
    public String toString() {
        return "HomepageCouponPopupResp(couponName=" + this.couponName + ", overTime=" + this.overTime + ", discount=" + this.discount + ", couponId=" + this.couponId + ", balanceDiamonds=" + this.balanceDiamonds + ", type=" + this.type + ")";
    }

    public HomepageCouponPopupResp(@NotNull String couponName, @NotNull String overTime, @NotNull String discount, @NotNull String couponId, @NotNull String balanceDiamonds, @NotNull String type) {
        Intrinsics.checkNotNullParameter(couponName, "couponName");
        Intrinsics.checkNotNullParameter(overTime, "overTime");
        Intrinsics.checkNotNullParameter(discount, "discount");
        Intrinsics.checkNotNullParameter(couponId, "couponId");
        Intrinsics.checkNotNullParameter(balanceDiamonds, "balanceDiamonds");
        Intrinsics.checkNotNullParameter(type, "type");
        this.couponName = couponName;
        this.overTime = overTime;
        this.discount = discount;
        this.couponId = couponId;
        this.balanceDiamonds = balanceDiamonds;
        this.type = type;
    }

    @NotNull
    public final String getBalanceDiamonds() {
        return this.balanceDiamonds;
    }

    @NotNull
    public final String getCouponId() {
        return this.couponId;
    }

    @NotNull
    public final String getCouponName() {
        return this.couponName;
    }

    @NotNull
    public final String getDiscount() {
        return this.discount;
    }

    @NotNull
    public final String getOverTime() {
        return this.overTime;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public final void setBalanceDiamonds(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.balanceDiamonds = str;
    }

    public final void setCouponId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.couponId = str;
    }

    public final void setCouponName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.couponName = str;
    }

    public final void setDiscount(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.discount = str;
    }

    public final void setOverTime(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.overTime = str;
    }

    public final void setType(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.type = str;
    }
}
