package com.novelah.net.response;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b!\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\nHÆ\u0003J\t\u0010)\u001a\u00020\nHÆ\u0003JY\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020\nHÖ\u0001J\t\u0010/\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000f\"\u0004\b\u0017\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u000f\"\u0004\b\u0019\u0010\u0011R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u000f\"\u0004\b\u001b\u0010\u0011R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010\u000b\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u001d\"\u0004\b!\u0010\u001f¨\u00060"}, d2 = {"Lcom/novelah/net/response/PointsRatioResp;", "", "monetaryUnit", "", "balanceGold", "balanceGoldStr", "todayGold", "todayGoldStr", "amount", "readMinutesNovel", "", "readMinutesPlaylet", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;II)V", "getMonetaryUnit", "()Ljava/lang/String;", "setMonetaryUnit", "(Ljava/lang/String;)V", "getBalanceGold", "setBalanceGold", "getBalanceGoldStr", "setBalanceGoldStr", "getTodayGold", "setTodayGold", "getTodayGoldStr", "setTodayGoldStr", "getAmount", "setAmount", "getReadMinutesNovel", "()I", "setReadMinutesNovel", "(I)V", "getReadMinutesPlaylet", "setReadMinutesPlaylet", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PointsRatioResp {

    @NotNull
    private String amount;

    @NotNull
    private String balanceGold;

    @NotNull
    private String balanceGoldStr;

    @NotNull
    private String monetaryUnit;
    private int readMinutesNovel;
    private int readMinutesPlaylet;

    @NotNull
    private String todayGold;

    @NotNull
    private String todayGoldStr;

    public static /* synthetic */ PointsRatioResp copy$default(PointsRatioResp pointsRatioResp, String str, String str2, String str3, String str4, String str5, String str6, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = pointsRatioResp.monetaryUnit;
        }
        if ((i3 & 2) != 0) {
            str2 = pointsRatioResp.balanceGold;
        }
        if ((i3 & 4) != 0) {
            str3 = pointsRatioResp.balanceGoldStr;
        }
        if ((i3 & 8) != 0) {
            str4 = pointsRatioResp.todayGold;
        }
        if ((i3 & 16) != 0) {
            str5 = pointsRatioResp.todayGoldStr;
        }
        if ((i3 & 32) != 0) {
            str6 = pointsRatioResp.amount;
        }
        if ((i3 & 64) != 0) {
            i = pointsRatioResp.readMinutesNovel;
        }
        if ((i3 & 128) != 0) {
            i2 = pointsRatioResp.readMinutesPlaylet;
        }
        int i4 = i;
        int i5 = i2;
        String str7 = str5;
        String str8 = str6;
        return pointsRatioResp.copy(str, str2, str3, str4, str7, str8, i4, i5);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMonetaryUnit() {
        return this.monetaryUnit;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBalanceGold() {
        return this.balanceGold;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBalanceGoldStr() {
        return this.balanceGoldStr;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTodayGold() {
        return this.todayGold;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTodayGoldStr() {
        return this.todayGoldStr;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getReadMinutesNovel() {
        return this.readMinutesNovel;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getReadMinutesPlaylet() {
        return this.readMinutesPlaylet;
    }

    @NotNull
    public final PointsRatioResp copy(@NotNull String monetaryUnit, @NotNull String balanceGold, @NotNull String balanceGoldStr, @NotNull String todayGold, @NotNull String todayGoldStr, @NotNull String amount, int readMinutesNovel, int readMinutesPlaylet) {
        Intrinsics.checkNotNullParameter(monetaryUnit, "monetaryUnit");
        Intrinsics.checkNotNullParameter(balanceGold, "balanceGold");
        Intrinsics.checkNotNullParameter(balanceGoldStr, "balanceGoldStr");
        Intrinsics.checkNotNullParameter(todayGold, "todayGold");
        Intrinsics.checkNotNullParameter(todayGoldStr, "todayGoldStr");
        Intrinsics.checkNotNullParameter(amount, "amount");
        return new PointsRatioResp(monetaryUnit, balanceGold, balanceGoldStr, todayGold, todayGoldStr, amount, readMinutesNovel, readMinutesPlaylet);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PointsRatioResp)) {
            return false;
        }
        PointsRatioResp pointsRatioResp = (PointsRatioResp) other;
        return Intrinsics.areEqual(this.monetaryUnit, pointsRatioResp.monetaryUnit) && Intrinsics.areEqual(this.balanceGold, pointsRatioResp.balanceGold) && Intrinsics.areEqual(this.balanceGoldStr, pointsRatioResp.balanceGoldStr) && Intrinsics.areEqual(this.todayGold, pointsRatioResp.todayGold) && Intrinsics.areEqual(this.todayGoldStr, pointsRatioResp.todayGoldStr) && Intrinsics.areEqual(this.amount, pointsRatioResp.amount) && this.readMinutesNovel == pointsRatioResp.readMinutesNovel && this.readMinutesPlaylet == pointsRatioResp.readMinutesPlaylet;
    }

    public int hashCode() {
        return (((((((((((((this.monetaryUnit.hashCode() * 31) + this.balanceGold.hashCode()) * 31) + this.balanceGoldStr.hashCode()) * 31) + this.todayGold.hashCode()) * 31) + this.todayGoldStr.hashCode()) * 31) + this.amount.hashCode()) * 31) + this.readMinutesNovel) * 31) + this.readMinutesPlaylet;
    }

    @NotNull
    public String toString() {
        return "PointsRatioResp(monetaryUnit=" + this.monetaryUnit + ", balanceGold=" + this.balanceGold + ", balanceGoldStr=" + this.balanceGoldStr + ", todayGold=" + this.todayGold + ", todayGoldStr=" + this.todayGoldStr + ", amount=" + this.amount + ", readMinutesNovel=" + this.readMinutesNovel + ", readMinutesPlaylet=" + this.readMinutesPlaylet + ")";
    }

    public PointsRatioResp(@NotNull String monetaryUnit, @NotNull String balanceGold, @NotNull String balanceGoldStr, @NotNull String todayGold, @NotNull String todayGoldStr, @NotNull String amount, int i, int i2) {
        Intrinsics.checkNotNullParameter(monetaryUnit, "monetaryUnit");
        Intrinsics.checkNotNullParameter(balanceGold, "balanceGold");
        Intrinsics.checkNotNullParameter(balanceGoldStr, "balanceGoldStr");
        Intrinsics.checkNotNullParameter(todayGold, "todayGold");
        Intrinsics.checkNotNullParameter(todayGoldStr, "todayGoldStr");
        Intrinsics.checkNotNullParameter(amount, "amount");
        this.monetaryUnit = monetaryUnit;
        this.balanceGold = balanceGold;
        this.balanceGoldStr = balanceGoldStr;
        this.todayGold = todayGold;
        this.todayGoldStr = todayGoldStr;
        this.amount = amount;
        this.readMinutesNovel = i;
        this.readMinutesPlaylet = i2;
    }

    @NotNull
    public final String getAmount() {
        return this.amount;
    }

    @NotNull
    public final String getBalanceGold() {
        return this.balanceGold;
    }

    @NotNull
    public final String getBalanceGoldStr() {
        return this.balanceGoldStr;
    }

    @NotNull
    public final String getMonetaryUnit() {
        return this.monetaryUnit;
    }

    public final int getReadMinutesNovel() {
        return this.readMinutesNovel;
    }

    public final int getReadMinutesPlaylet() {
        return this.readMinutesPlaylet;
    }

    @NotNull
    public final String getTodayGold() {
        return this.todayGold;
    }

    @NotNull
    public final String getTodayGoldStr() {
        return this.todayGoldStr;
    }

    public final void setAmount(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.amount = str;
    }

    public final void setBalanceGold(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.balanceGold = str;
    }

    public final void setBalanceGoldStr(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.balanceGoldStr = str;
    }

    public final void setMonetaryUnit(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.monetaryUnit = str;
    }

    public final void setReadMinutesNovel(int i) {
        this.readMinutesNovel = i;
    }

    public final void setReadMinutesPlaylet(int i) {
        this.readMinutesPlaylet = i;
    }

    public final void setTodayGold(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.todayGold = str;
    }

    public final void setTodayGoldStr(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.todayGoldStr = str;
    }
}
