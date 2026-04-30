package com.novelah.net.response;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b>\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001Bw\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0005\u0012\u0006\u0010\u0011\u001a\u00020\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0005HÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0005HÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0005HÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u0005HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\t\u0010@\u001a\u00020\u0005HÆ\u0003J\t\u0010A\u001a\u00020\u0003HÆ\u0003J\u0095\u0001\u0010B\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u0003HÆ\u0001J\u0013\u0010C\u001a\u00020D2\b\u0010E\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010F\u001a\u00020\u0003HÖ\u0001J\t\u0010G\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0015\"\u0004\b\u001d\u0010\u0017R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0015\"\u0004\b\u001f\u0010\u0017R\u001a\u0010\b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0019\"\u0004\b!\u0010\u001bR\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0015\"\u0004\b#\u0010\u0017R\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0019\"\u0004\b%\u0010\u001bR\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0015\"\u0004\b'\u0010\u0017R\u001a\u0010\f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0019\"\u0004\b)\u0010\u001bR\u001a\u0010\r\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0015\"\u0004\b+\u0010\u0017R\u001a\u0010\u000e\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0015\"\u0004\b-\u0010\u0017R\u001a\u0010\u000f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0015\"\u0004\b/\u0010\u0017R\u001a\u0010\u0010\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u0019\"\u0004\b1\u0010\u001bR\u001a\u0010\u0011\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0015\"\u0004\b3\u0010\u0017¨\u0006H"}, d2 = {"Lcom/novelah/net/response/BillionPointsUserDetail;", "", "taskStatus", "", "bottomContent", "", "watchedVideoCount", "investPoint", "investPointFormat", "expectMinReceivePoint", "expectMinReceivePointFormat", "expectMaxReceivePoint", "expectMaxReceivePointFormat", "clockInStatus", "joinStatus", "receivePoint", "receivePointFormat", "clockInCount", "<init>", "(ILjava/lang/String;IILjava/lang/String;ILjava/lang/String;ILjava/lang/String;IIILjava/lang/String;I)V", "getTaskStatus", "()I", "setTaskStatus", "(I)V", "getBottomContent", "()Ljava/lang/String;", "setBottomContent", "(Ljava/lang/String;)V", "getWatchedVideoCount", "setWatchedVideoCount", "getInvestPoint", "setInvestPoint", "getInvestPointFormat", "setInvestPointFormat", "getExpectMinReceivePoint", "setExpectMinReceivePoint", "getExpectMinReceivePointFormat", "setExpectMinReceivePointFormat", "getExpectMaxReceivePoint", "setExpectMaxReceivePoint", "getExpectMaxReceivePointFormat", "setExpectMaxReceivePointFormat", "getClockInStatus", "setClockInStatus", "getJoinStatus", "setJoinStatus", "getReceivePoint", "setReceivePoint", "getReceivePointFormat", "setReceivePointFormat", "getClockInCount", "setClockInCount", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BillionPointsUserDetail {

    @NotNull
    private String bottomContent;
    private int clockInCount;
    private int clockInStatus;
    private int expectMaxReceivePoint;

    @NotNull
    private String expectMaxReceivePointFormat;
    private int expectMinReceivePoint;

    @NotNull
    private String expectMinReceivePointFormat;
    private int investPoint;

    @NotNull
    private String investPointFormat;
    private int joinStatus;
    private int receivePoint;

    @NotNull
    private String receivePointFormat;
    private int taskStatus;
    private int watchedVideoCount;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getTaskStatus() {
        return this.taskStatus;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getClockInStatus() {
        return this.clockInStatus;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getJoinStatus() {
        return this.joinStatus;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final int getReceivePoint() {
        return this.receivePoint;
    }

    @NotNull
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getReceivePointFormat() {
        return this.receivePointFormat;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final int getClockInCount() {
        return this.clockInCount;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBottomContent() {
        return this.bottomContent;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getWatchedVideoCount() {
        return this.watchedVideoCount;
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
    public final int getExpectMinReceivePoint() {
        return this.expectMinReceivePoint;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getExpectMinReceivePointFormat() {
        return this.expectMinReceivePointFormat;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getExpectMaxReceivePoint() {
        return this.expectMaxReceivePoint;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getExpectMaxReceivePointFormat() {
        return this.expectMaxReceivePointFormat;
    }

    @NotNull
    public final BillionPointsUserDetail copy(int taskStatus, @NotNull String bottomContent, int watchedVideoCount, int investPoint, @NotNull String investPointFormat, int expectMinReceivePoint, @NotNull String expectMinReceivePointFormat, int expectMaxReceivePoint, @NotNull String expectMaxReceivePointFormat, int clockInStatus, int joinStatus, int receivePoint, @NotNull String receivePointFormat, int clockInCount) {
        Intrinsics.checkNotNullParameter(bottomContent, "bottomContent");
        Intrinsics.checkNotNullParameter(investPointFormat, "investPointFormat");
        Intrinsics.checkNotNullParameter(expectMinReceivePointFormat, "expectMinReceivePointFormat");
        Intrinsics.checkNotNullParameter(expectMaxReceivePointFormat, "expectMaxReceivePointFormat");
        Intrinsics.checkNotNullParameter(receivePointFormat, "receivePointFormat");
        return new BillionPointsUserDetail(taskStatus, bottomContent, watchedVideoCount, investPoint, investPointFormat, expectMinReceivePoint, expectMinReceivePointFormat, expectMaxReceivePoint, expectMaxReceivePointFormat, clockInStatus, joinStatus, receivePoint, receivePointFormat, clockInCount);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BillionPointsUserDetail)) {
            return false;
        }
        BillionPointsUserDetail billionPointsUserDetail = (BillionPointsUserDetail) other;
        return this.taskStatus == billionPointsUserDetail.taskStatus && Intrinsics.areEqual(this.bottomContent, billionPointsUserDetail.bottomContent) && this.watchedVideoCount == billionPointsUserDetail.watchedVideoCount && this.investPoint == billionPointsUserDetail.investPoint && Intrinsics.areEqual(this.investPointFormat, billionPointsUserDetail.investPointFormat) && this.expectMinReceivePoint == billionPointsUserDetail.expectMinReceivePoint && Intrinsics.areEqual(this.expectMinReceivePointFormat, billionPointsUserDetail.expectMinReceivePointFormat) && this.expectMaxReceivePoint == billionPointsUserDetail.expectMaxReceivePoint && Intrinsics.areEqual(this.expectMaxReceivePointFormat, billionPointsUserDetail.expectMaxReceivePointFormat) && this.clockInStatus == billionPointsUserDetail.clockInStatus && this.joinStatus == billionPointsUserDetail.joinStatus && this.receivePoint == billionPointsUserDetail.receivePoint && Intrinsics.areEqual(this.receivePointFormat, billionPointsUserDetail.receivePointFormat) && this.clockInCount == billionPointsUserDetail.clockInCount;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((this.taskStatus * 31) + this.bottomContent.hashCode()) * 31) + this.watchedVideoCount) * 31) + this.investPoint) * 31) + this.investPointFormat.hashCode()) * 31) + this.expectMinReceivePoint) * 31) + this.expectMinReceivePointFormat.hashCode()) * 31) + this.expectMaxReceivePoint) * 31) + this.expectMaxReceivePointFormat.hashCode()) * 31) + this.clockInStatus) * 31) + this.joinStatus) * 31) + this.receivePoint) * 31) + this.receivePointFormat.hashCode()) * 31) + this.clockInCount;
    }

    @NotNull
    public String toString() {
        return "BillionPointsUserDetail(taskStatus=" + this.taskStatus + ", bottomContent=" + this.bottomContent + ", watchedVideoCount=" + this.watchedVideoCount + ", investPoint=" + this.investPoint + ", investPointFormat=" + this.investPointFormat + ", expectMinReceivePoint=" + this.expectMinReceivePoint + ", expectMinReceivePointFormat=" + this.expectMinReceivePointFormat + ", expectMaxReceivePoint=" + this.expectMaxReceivePoint + ", expectMaxReceivePointFormat=" + this.expectMaxReceivePointFormat + ", clockInStatus=" + this.clockInStatus + ", joinStatus=" + this.joinStatus + ", receivePoint=" + this.receivePoint + ", receivePointFormat=" + this.receivePointFormat + ", clockInCount=" + this.clockInCount + ")";
    }

    public BillionPointsUserDetail(int i, @NotNull String bottomContent, int i2, int i3, @NotNull String investPointFormat, int i4, @NotNull String expectMinReceivePointFormat, int i5, @NotNull String expectMaxReceivePointFormat, int i6, int i7, int i8, @NotNull String receivePointFormat, int i9) {
        Intrinsics.checkNotNullParameter(bottomContent, "bottomContent");
        Intrinsics.checkNotNullParameter(investPointFormat, "investPointFormat");
        Intrinsics.checkNotNullParameter(expectMinReceivePointFormat, "expectMinReceivePointFormat");
        Intrinsics.checkNotNullParameter(expectMaxReceivePointFormat, "expectMaxReceivePointFormat");
        Intrinsics.checkNotNullParameter(receivePointFormat, "receivePointFormat");
        this.taskStatus = i;
        this.bottomContent = bottomContent;
        this.watchedVideoCount = i2;
        this.investPoint = i3;
        this.investPointFormat = investPointFormat;
        this.expectMinReceivePoint = i4;
        this.expectMinReceivePointFormat = expectMinReceivePointFormat;
        this.expectMaxReceivePoint = i5;
        this.expectMaxReceivePointFormat = expectMaxReceivePointFormat;
        this.clockInStatus = i6;
        this.joinStatus = i7;
        this.receivePoint = i8;
        this.receivePointFormat = receivePointFormat;
        this.clockInCount = i9;
    }

    @NotNull
    public final String getBottomContent() {
        return this.bottomContent;
    }

    public final int getClockInCount() {
        return this.clockInCount;
    }

    public final int getClockInStatus() {
        return this.clockInStatus;
    }

    public final int getExpectMaxReceivePoint() {
        return this.expectMaxReceivePoint;
    }

    @NotNull
    public final String getExpectMaxReceivePointFormat() {
        return this.expectMaxReceivePointFormat;
    }

    public final int getExpectMinReceivePoint() {
        return this.expectMinReceivePoint;
    }

    @NotNull
    public final String getExpectMinReceivePointFormat() {
        return this.expectMinReceivePointFormat;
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

    public final int getReceivePoint() {
        return this.receivePoint;
    }

    @NotNull
    public final String getReceivePointFormat() {
        return this.receivePointFormat;
    }

    public final int getTaskStatus() {
        return this.taskStatus;
    }

    public final int getWatchedVideoCount() {
        return this.watchedVideoCount;
    }

    public final void setBottomContent(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.bottomContent = str;
    }

    public final void setClockInCount(int i) {
        this.clockInCount = i;
    }

    public final void setClockInStatus(int i) {
        this.clockInStatus = i;
    }

    public final void setExpectMaxReceivePoint(int i) {
        this.expectMaxReceivePoint = i;
    }

    public final void setExpectMaxReceivePointFormat(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.expectMaxReceivePointFormat = str;
    }

    public final void setExpectMinReceivePoint(int i) {
        this.expectMinReceivePoint = i;
    }

    public final void setExpectMinReceivePointFormat(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.expectMinReceivePointFormat = str;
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

    public final void setReceivePoint(int i) {
        this.receivePoint = i;
    }

    public final void setReceivePointFormat(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.receivePointFormat = str;
    }

    public final void setTaskStatus(int i) {
        this.taskStatus = i;
    }

    public final void setWatchedVideoCount(int i) {
        this.watchedVideoCount = i;
    }
}
