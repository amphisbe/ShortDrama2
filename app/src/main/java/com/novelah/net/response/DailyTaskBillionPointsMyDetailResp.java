package com.novelah.net.response;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\bHÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\bHÆ\u0003JO\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\bHÆ\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020\u0003HÖ\u0001J\t\u0010+\u001a\u00020\bHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0016\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u000e\"\u0004\b\u001c\u0010\u0010R\u001a\u0010\n\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0018\"\u0004\b\u001e\u0010\u001a¨\u0006,"}, d2 = {"Lcom/novelah/net/response/DailyTaskBillionPointsMyDetailResp;", "", "userId", "", "joinCount", "successCount", "investPoint", "investPointFormat", "", "receivePoint", "receivePointFormat", "<init>", "(IIIILjava/lang/String;ILjava/lang/String;)V", "getUserId", "()I", "setUserId", "(I)V", "getJoinCount", "setJoinCount", "getSuccessCount", "setSuccessCount", "getInvestPoint", "setInvestPoint", "getInvestPointFormat", "()Ljava/lang/String;", "setInvestPointFormat", "(Ljava/lang/String;)V", "getReceivePoint", "setReceivePoint", "getReceivePointFormat", "setReceivePointFormat", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DailyTaskBillionPointsMyDetailResp {
    private int investPoint;

    @NotNull
    private String investPointFormat;
    private int joinCount;
    private int receivePoint;

    @NotNull
    private String receivePointFormat;
    private int successCount;
    private int userId;

    public static /* synthetic */ DailyTaskBillionPointsMyDetailResp copy$default(DailyTaskBillionPointsMyDetailResp dailyTaskBillionPointsMyDetailResp, int i, int i2, int i3, int i4, String str, int i5, String str2, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i = dailyTaskBillionPointsMyDetailResp.userId;
        }
        if ((i6 & 2) != 0) {
            i2 = dailyTaskBillionPointsMyDetailResp.joinCount;
        }
        if ((i6 & 4) != 0) {
            i3 = dailyTaskBillionPointsMyDetailResp.successCount;
        }
        if ((i6 & 8) != 0) {
            i4 = dailyTaskBillionPointsMyDetailResp.investPoint;
        }
        if ((i6 & 16) != 0) {
            str = dailyTaskBillionPointsMyDetailResp.investPointFormat;
        }
        if ((i6 & 32) != 0) {
            i5 = dailyTaskBillionPointsMyDetailResp.receivePoint;
        }
        if ((i6 & 64) != 0) {
            str2 = dailyTaskBillionPointsMyDetailResp.receivePointFormat;
        }
        int i7 = i5;
        String str3 = str2;
        String str4 = str;
        int i8 = i3;
        return dailyTaskBillionPointsMyDetailResp.copy(i, i2, i8, i4, str4, i7, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getJoinCount() {
        return this.joinCount;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getSuccessCount() {
        return this.successCount;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getInvestPoint() {
        return this.investPoint;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getInvestPointFormat() {
        return this.investPointFormat;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getReceivePoint() {
        return this.receivePoint;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getReceivePointFormat() {
        return this.receivePointFormat;
    }

    @NotNull
    public final DailyTaskBillionPointsMyDetailResp copy(int userId, int joinCount, int successCount, int investPoint, @NotNull String investPointFormat, int receivePoint, @NotNull String receivePointFormat) {
        Intrinsics.checkNotNullParameter(investPointFormat, "investPointFormat");
        Intrinsics.checkNotNullParameter(receivePointFormat, "receivePointFormat");
        return new DailyTaskBillionPointsMyDetailResp(userId, joinCount, successCount, investPoint, investPointFormat, receivePoint, receivePointFormat);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DailyTaskBillionPointsMyDetailResp)) {
            return false;
        }
        DailyTaskBillionPointsMyDetailResp dailyTaskBillionPointsMyDetailResp = (DailyTaskBillionPointsMyDetailResp) other;
        return this.userId == dailyTaskBillionPointsMyDetailResp.userId && this.joinCount == dailyTaskBillionPointsMyDetailResp.joinCount && this.successCount == dailyTaskBillionPointsMyDetailResp.successCount && this.investPoint == dailyTaskBillionPointsMyDetailResp.investPoint && Intrinsics.areEqual(this.investPointFormat, dailyTaskBillionPointsMyDetailResp.investPointFormat) && this.receivePoint == dailyTaskBillionPointsMyDetailResp.receivePoint && Intrinsics.areEqual(this.receivePointFormat, dailyTaskBillionPointsMyDetailResp.receivePointFormat);
    }

    public int hashCode() {
        return (((((((((((this.userId * 31) + this.joinCount) * 31) + this.successCount) * 31) + this.investPoint) * 31) + this.investPointFormat.hashCode()) * 31) + this.receivePoint) * 31) + this.receivePointFormat.hashCode();
    }

    @NotNull
    public String toString() {
        return "DailyTaskBillionPointsMyDetailResp(userId=" + this.userId + ", joinCount=" + this.joinCount + ", successCount=" + this.successCount + ", investPoint=" + this.investPoint + ", investPointFormat=" + this.investPointFormat + ", receivePoint=" + this.receivePoint + ", receivePointFormat=" + this.receivePointFormat + ")";
    }

    public DailyTaskBillionPointsMyDetailResp(int i, int i2, int i3, int i4, @NotNull String investPointFormat, int i5, @NotNull String receivePointFormat) {
        Intrinsics.checkNotNullParameter(investPointFormat, "investPointFormat");
        Intrinsics.checkNotNullParameter(receivePointFormat, "receivePointFormat");
        this.userId = i;
        this.joinCount = i2;
        this.successCount = i3;
        this.investPoint = i4;
        this.investPointFormat = investPointFormat;
        this.receivePoint = i5;
        this.receivePointFormat = receivePointFormat;
    }

    public final int getInvestPoint() {
        return this.investPoint;
    }

    @NotNull
    public final String getInvestPointFormat() {
        return this.investPointFormat;
    }

    public final int getJoinCount() {
        return this.joinCount;
    }

    public final int getReceivePoint() {
        return this.receivePoint;
    }

    @NotNull
    public final String getReceivePointFormat() {
        return this.receivePointFormat;
    }

    public final int getSuccessCount() {
        return this.successCount;
    }

    public final int getUserId() {
        return this.userId;
    }

    public final void setInvestPoint(int i) {
        this.investPoint = i;
    }

    public final void setInvestPointFormat(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.investPointFormat = str;
    }

    public final void setJoinCount(int i) {
        this.joinCount = i;
    }

    public final void setReceivePoint(int i) {
        this.receivePoint = i;
    }

    public final void setReceivePointFormat(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.receivePointFormat = str;
    }

    public final void setSuccessCount(int i) {
        this.successCount = i;
    }

    public final void setUserId(int i) {
        this.userId = i;
    }
}
