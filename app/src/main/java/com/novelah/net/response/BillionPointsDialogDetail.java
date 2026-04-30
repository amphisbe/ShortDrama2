package com.novelah.net.response;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0007HÆ\u0003JE\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0007HÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\u0003HÖ\u0001J\t\u0010'\u001a\u00020\u0007HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\r\"\u0004\b\u0019\u0010\u000fR\u001a\u0010\t\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0015\"\u0004\b\u001b\u0010\u0017¨\u0006("}, d2 = {"Lcom/novelah/net/response/BillionPointsDialogDetail;", "", "dialogType", "", "periodNo", "investPoint", "investPointFormat", "", "receivePoint", "receivePointFormat", "<init>", "(IIILjava/lang/String;ILjava/lang/String;)V", "getDialogType", "()I", "setDialogType", "(I)V", "getPeriodNo", "setPeriodNo", "getInvestPoint", "setInvestPoint", "getInvestPointFormat", "()Ljava/lang/String;", "setInvestPointFormat", "(Ljava/lang/String;)V", "getReceivePoint", "setReceivePoint", "getReceivePointFormat", "setReceivePointFormat", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BillionPointsDialogDetail {
    private int dialogType;
    private int investPoint;

    @NotNull
    private String investPointFormat;
    private int periodNo;
    private int receivePoint;

    @NotNull
    private String receivePointFormat;

    public static /* synthetic */ BillionPointsDialogDetail copy$default(BillionPointsDialogDetail billionPointsDialogDetail, int i, int i2, int i3, String str, int i4, String str2, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = billionPointsDialogDetail.dialogType;
        }
        if ((i5 & 2) != 0) {
            i2 = billionPointsDialogDetail.periodNo;
        }
        if ((i5 & 4) != 0) {
            i3 = billionPointsDialogDetail.investPoint;
        }
        if ((i5 & 8) != 0) {
            str = billionPointsDialogDetail.investPointFormat;
        }
        if ((i5 & 16) != 0) {
            i4 = billionPointsDialogDetail.receivePoint;
        }
        if ((i5 & 32) != 0) {
            str2 = billionPointsDialogDetail.receivePointFormat;
        }
        int i6 = i4;
        String str3 = str2;
        return billionPointsDialogDetail.copy(i, i2, i3, str, i6, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getDialogType() {
        return this.dialogType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getPeriodNo() {
        return this.periodNo;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getInvestPoint() {
        return this.investPoint;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getInvestPointFormat() {
        return this.investPointFormat;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getReceivePoint() {
        return this.receivePoint;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getReceivePointFormat() {
        return this.receivePointFormat;
    }

    @NotNull
    public final BillionPointsDialogDetail copy(int dialogType, int periodNo, int investPoint, @NotNull String investPointFormat, int receivePoint, @NotNull String receivePointFormat) {
        Intrinsics.checkNotNullParameter(investPointFormat, "investPointFormat");
        Intrinsics.checkNotNullParameter(receivePointFormat, "receivePointFormat");
        return new BillionPointsDialogDetail(dialogType, periodNo, investPoint, investPointFormat, receivePoint, receivePointFormat);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BillionPointsDialogDetail)) {
            return false;
        }
        BillionPointsDialogDetail billionPointsDialogDetail = (BillionPointsDialogDetail) other;
        return this.dialogType == billionPointsDialogDetail.dialogType && this.periodNo == billionPointsDialogDetail.periodNo && this.investPoint == billionPointsDialogDetail.investPoint && Intrinsics.areEqual(this.investPointFormat, billionPointsDialogDetail.investPointFormat) && this.receivePoint == billionPointsDialogDetail.receivePoint && Intrinsics.areEqual(this.receivePointFormat, billionPointsDialogDetail.receivePointFormat);
    }

    public int hashCode() {
        return (((((((((this.dialogType * 31) + this.periodNo) * 31) + this.investPoint) * 31) + this.investPointFormat.hashCode()) * 31) + this.receivePoint) * 31) + this.receivePointFormat.hashCode();
    }

    @NotNull
    public String toString() {
        return "BillionPointsDialogDetail(dialogType=" + this.dialogType + ", periodNo=" + this.periodNo + ", investPoint=" + this.investPoint + ", investPointFormat=" + this.investPointFormat + ", receivePoint=" + this.receivePoint + ", receivePointFormat=" + this.receivePointFormat + ")";
    }

    public BillionPointsDialogDetail(int i, int i2, int i3, @NotNull String investPointFormat, int i4, @NotNull String receivePointFormat) {
        Intrinsics.checkNotNullParameter(investPointFormat, "investPointFormat");
        Intrinsics.checkNotNullParameter(receivePointFormat, "receivePointFormat");
        this.dialogType = i;
        this.periodNo = i2;
        this.investPoint = i3;
        this.investPointFormat = investPointFormat;
        this.receivePoint = i4;
        this.receivePointFormat = receivePointFormat;
    }

    public final int getDialogType() {
        return this.dialogType;
    }

    public final int getInvestPoint() {
        return this.investPoint;
    }

    @NotNull
    public final String getInvestPointFormat() {
        return this.investPointFormat;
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

    public final void setDialogType(int i) {
        this.dialogType = i;
    }

    public final void setInvestPoint(int i) {
        this.investPoint = i;
    }

    public final void setInvestPointFormat(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.investPointFormat = str;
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
