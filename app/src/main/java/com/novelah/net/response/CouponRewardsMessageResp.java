package com.novelah.net.response;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J;\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\rR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\rR\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000b\"\u0004\b\u0015\u0010\r¨\u0006\""}, d2 = {"Lcom/novelah/net/response/CouponRewardsMessageResp;", "", "discount", "", "overTime", "gold", "couponName", "couponId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDiscount", "()Ljava/lang/String;", "setDiscount", "(Ljava/lang/String;)V", "getOverTime", "setOverTime", "getGold", "setGold", "getCouponName", "setCouponName", "getCouponId", "setCouponId", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CouponRewardsMessageResp {
    private String couponId;
    private String couponName;
    private String discount;
    private String gold;
    private String overTime;

    public static /* synthetic */ CouponRewardsMessageResp copy$default(CouponRewardsMessageResp couponRewardsMessageResp, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = couponRewardsMessageResp.discount;
        }
        if ((i & 2) != 0) {
            str2 = couponRewardsMessageResp.overTime;
        }
        if ((i & 4) != 0) {
            str3 = couponRewardsMessageResp.gold;
        }
        if ((i & 8) != 0) {
            str4 = couponRewardsMessageResp.couponName;
        }
        if ((i & 16) != 0) {
            str5 = couponRewardsMessageResp.couponId;
        }
        String str6 = str5;
        String str7 = str3;
        return couponRewardsMessageResp.copy(str, str2, str7, str4, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDiscount() {
        return this.discount;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOverTime() {
        return this.overTime;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getGold() {
        return this.gold;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCouponName() {
        return this.couponName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCouponId() {
        return this.couponId;
    }

    public final CouponRewardsMessageResp copy(String discount, String overTime, String gold, String couponName, String couponId) {
        Intrinsics.checkNotNullParameter(discount, "discount");
        Intrinsics.checkNotNullParameter(overTime, "overTime");
        Intrinsics.checkNotNullParameter(gold, "gold");
        Intrinsics.checkNotNullParameter(couponName, "couponName");
        Intrinsics.checkNotNullParameter(couponId, "couponId");
        return new CouponRewardsMessageResp(discount, overTime, gold, couponName, couponId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CouponRewardsMessageResp)) {
            return false;
        }
        CouponRewardsMessageResp couponRewardsMessageResp = (CouponRewardsMessageResp) other;
        return Intrinsics.areEqual(this.discount, couponRewardsMessageResp.discount) && Intrinsics.areEqual(this.overTime, couponRewardsMessageResp.overTime) && Intrinsics.areEqual(this.gold, couponRewardsMessageResp.gold) && Intrinsics.areEqual(this.couponName, couponRewardsMessageResp.couponName) && Intrinsics.areEqual(this.couponId, couponRewardsMessageResp.couponId);
    }

    public int hashCode() {
        return (((((((this.discount.hashCode() * 31) + this.overTime.hashCode()) * 31) + this.gold.hashCode()) * 31) + this.couponName.hashCode()) * 31) + this.couponId.hashCode();
    }

    public String toString() {
        return "CouponRewardsMessageResp(discount=" + this.discount + ", overTime=" + this.overTime + ", gold=" + this.gold + ", couponName=" + this.couponName + ", couponId=" + this.couponId + ")";
    }

    public CouponRewardsMessageResp(String discount, String overTime, String gold, String couponName, String couponId) {
        Intrinsics.checkNotNullParameter(discount, "discount");
        Intrinsics.checkNotNullParameter(overTime, "overTime");
        Intrinsics.checkNotNullParameter(gold, "gold");
        Intrinsics.checkNotNullParameter(couponName, "couponName");
        Intrinsics.checkNotNullParameter(couponId, "couponId");
        this.discount = discount;
        this.overTime = overTime;
        this.gold = gold;
        this.couponName = couponName;
        this.couponId = couponId;
    }

    public final String getCouponId() {
        return this.couponId;
    }

    public final String getCouponName() {
        return this.couponName;
    }

    public final String getDiscount() {
        return this.discount;
    }

    public final String getGold() {
        return this.gold;
    }

    public final String getOverTime() {
        return this.overTime;
    }

    public final void setCouponId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.couponId = str;
    }

    public final void setCouponName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.couponName = str;
    }

    public final void setDiscount(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.discount = str;
    }

    public final void setGold(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.gold = str;
    }

    public final void setOverTime(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.overTime = str;
    }
}
