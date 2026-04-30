package com.novelah.net.response;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\bHÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\bHÆ\u0003JO\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\bHÆ\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020\u0003HÖ\u0001J\t\u0010+\u001a\u00020\bHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0016\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u000e\"\u0004\b\u001c\u0010\u0010R\u001a\u0010\n\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0018\"\u0004\b\u001e\u0010\u001a¨\u0006,"}, d2 = {"Lcom/novelah/net/response/DailyTaskBillionPointsHistoryJoinList;", "", "periodId", "", "periodNo", "joinStatus", "investPoint", "investPointFormat", "", "receivePoint", "receivePointFormat", "<init>", "(IIIILjava/lang/String;ILjava/lang/String;)V", "getPeriodId", "()I", "setPeriodId", "(I)V", "getPeriodNo", "setPeriodNo", "getJoinStatus", "setJoinStatus", "getInvestPoint", "setInvestPoint", "getInvestPointFormat", "()Ljava/lang/String;", "setInvestPointFormat", "(Ljava/lang/String;)V", "getReceivePoint", "setReceivePoint", "getReceivePointFormat", "setReceivePointFormat", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DailyTaskBillionPointsHistoryJoinList {
    private int investPoint;

    @NotNull
    private String investPointFormat;
    private int joinStatus;
    private int periodId;
    private int periodNo;
    private int receivePoint;

    @NotNull
    private String receivePointFormat;

    public static /* synthetic */ DailyTaskBillionPointsHistoryJoinList copy$default(DailyTaskBillionPointsHistoryJoinList dailyTaskBillionPointsHistoryJoinList, int i, int i2, int i3, int i4, String str, int i5, String str2, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i = dailyTaskBillionPointsHistoryJoinList.periodId;
        }
        if ((i6 & 2) != 0) {
            i2 = dailyTaskBillionPointsHistoryJoinList.periodNo;
        }
        if ((i6 & 4) != 0) {
            i3 = dailyTaskBillionPointsHistoryJoinList.joinStatus;
        }
        if ((i6 & 8) != 0) {
            i4 = dailyTaskBillionPointsHistoryJoinList.investPoint;
        }
        if ((i6 & 16) != 0) {
            str = dailyTaskBillionPointsHistoryJoinList.investPointFormat;
        }
        if ((i6 & 32) != 0) {
            i5 = dailyTaskBillionPointsHistoryJoinList.receivePoint;
        }
        if ((i6 & 64) != 0) {
            str2 = dailyTaskBillionPointsHistoryJoinList.receivePointFormat;
        }
        int i7 = i5;
        String str3 = str2;
        String str4 = str;
        int i8 = i3;
        return dailyTaskBillionPointsHistoryJoinList.copy(i, i2, i8, i4, str4, i7, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getPeriodId() {
        return this.periodId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getPeriodNo() {
        return this.periodNo;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getJoinStatus() {
        return this.joinStatus;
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
    public final DailyTaskBillionPointsHistoryJoinList copy(int periodId, int periodNo, int joinStatus, int investPoint, @NotNull String investPointFormat, int receivePoint, @NotNull String receivePointFormat) {
        Intrinsics.checkNotNullParameter(investPointFormat, "investPointFormat");
        Intrinsics.checkNotNullParameter(receivePointFormat, "receivePointFormat");
        return new DailyTaskBillionPointsHistoryJoinList(periodId, periodNo, joinStatus, investPoint, investPointFormat, receivePoint, receivePointFormat);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DailyTaskBillionPointsHistoryJoinList)) {
            return false;
        }
        DailyTaskBillionPointsHistoryJoinList dailyTaskBillionPointsHistoryJoinList = (DailyTaskBillionPointsHistoryJoinList) other;
        return this.periodId == dailyTaskBillionPointsHistoryJoinList.periodId && this.periodNo == dailyTaskBillionPointsHistoryJoinList.periodNo && this.joinStatus == dailyTaskBillionPointsHistoryJoinList.joinStatus && this.investPoint == dailyTaskBillionPointsHistoryJoinList.investPoint && Intrinsics.areEqual(this.investPointFormat, dailyTaskBillionPointsHistoryJoinList.investPointFormat) && this.receivePoint == dailyTaskBillionPointsHistoryJoinList.receivePoint && Intrinsics.areEqual(this.receivePointFormat, dailyTaskBillionPointsHistoryJoinList.receivePointFormat);
    }

    public int hashCode() {
        return (((((((((((this.periodId * 31) + this.periodNo) * 31) + this.joinStatus) * 31) + this.investPoint) * 31) + this.investPointFormat.hashCode()) * 31) + this.receivePoint) * 31) + this.receivePointFormat.hashCode();
    }

    @NotNull
    public String toString() {
        return "DailyTaskBillionPointsHistoryJoinList(periodId=" + this.periodId + ", periodNo=" + this.periodNo + ", joinStatus=" + this.joinStatus + ", investPoint=" + this.investPoint + ", investPointFormat=" + this.investPointFormat + ", receivePoint=" + this.receivePoint + ", receivePointFormat=" + this.receivePointFormat + ")";
    }

    public DailyTaskBillionPointsHistoryJoinList(int i, int i2, int i3, int i4, @NotNull String investPointFormat, int i5, @NotNull String receivePointFormat) {
        Intrinsics.checkNotNullParameter(investPointFormat, "investPointFormat");
        Intrinsics.checkNotNullParameter(receivePointFormat, "receivePointFormat");
        this.periodId = i;
        this.periodNo = i2;
        this.joinStatus = i3;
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

    public final int getJoinStatus() {
        return this.joinStatus;
    }

    public final int getPeriodId() {
        return this.periodId;
    }

    public final int getPeriodNo() {
        return this.periodNo;
    }

    public final int getReceivePoint() {
        return this.receivePoint;
    }

    @NotNull
    public final String getReceivePointFormat() {
        return this.receivePointFormat;
    }

    public final void setInvestPoint(int i) {
        this.investPoint = i;
    }

    public final void setInvestPointFormat(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.investPointFormat = str;
    }

    public final void setJoinStatus(int i) {
        this.joinStatus = i;
    }

    public final void setPeriodId(int i) {
        this.periodId = i;
    }

    public final void setPeriodNo(int i) {
        this.periodNo = i;
    }

    public final void setReceivePoint(int i) {
        this.receivePoint = i;
    }

    public final void setReceivePointFormat(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.receivePointFormat = str;
    }
}
