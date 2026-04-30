package com.novelah.net.response;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.internal.AnalyticsEvents;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J1\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000b\"\u0004\b\u0015\u0010\r¨\u0006 "}, d2 = {"Lcom/novelah/net/response/DailyTaskBillionPointsScrollInfo;", "", "nickName", "", AnalyticsEvents.PARAMETER_SHARE_DIALOG_CONTENT_PHOTO, "investPoint", "", "investPointFormat", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "getNickName", "()Ljava/lang/String;", "setNickName", "(Ljava/lang/String;)V", "getPhoto", "setPhoto", "getInvestPoint", "()I", "setInvestPoint", "(I)V", "getInvestPointFormat", "setInvestPointFormat", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DailyTaskBillionPointsScrollInfo {
    private int investPoint;
    private String investPointFormat;
    private String nickName;
    private String photo;

    public static /* synthetic */ DailyTaskBillionPointsScrollInfo copy$default(DailyTaskBillionPointsScrollInfo dailyTaskBillionPointsScrollInfo, String str, String str2, int i, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = dailyTaskBillionPointsScrollInfo.nickName;
        }
        if ((i2 & 2) != 0) {
            str2 = dailyTaskBillionPointsScrollInfo.photo;
        }
        if ((i2 & 4) != 0) {
            i = dailyTaskBillionPointsScrollInfo.investPoint;
        }
        if ((i2 & 8) != 0) {
            str3 = dailyTaskBillionPointsScrollInfo.investPointFormat;
        }
        return dailyTaskBillionPointsScrollInfo.copy(str, str2, i, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getNickName() {
        return this.nickName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPhoto() {
        return this.photo;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getInvestPoint() {
        return this.investPoint;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getInvestPointFormat() {
        return this.investPointFormat;
    }

    public final DailyTaskBillionPointsScrollInfo copy(String nickName, String photo, int investPoint, String investPointFormat) {
        Intrinsics.checkNotNullParameter(nickName, "nickName");
        Intrinsics.checkNotNullParameter(photo, "photo");
        Intrinsics.checkNotNullParameter(investPointFormat, "investPointFormat");
        return new DailyTaskBillionPointsScrollInfo(nickName, photo, investPoint, investPointFormat);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DailyTaskBillionPointsScrollInfo)) {
            return false;
        }
        DailyTaskBillionPointsScrollInfo dailyTaskBillionPointsScrollInfo = (DailyTaskBillionPointsScrollInfo) other;
        return Intrinsics.areEqual(this.nickName, dailyTaskBillionPointsScrollInfo.nickName) && Intrinsics.areEqual(this.photo, dailyTaskBillionPointsScrollInfo.photo) && this.investPoint == dailyTaskBillionPointsScrollInfo.investPoint && Intrinsics.areEqual(this.investPointFormat, dailyTaskBillionPointsScrollInfo.investPointFormat);
    }

    public int hashCode() {
        return (((((this.nickName.hashCode() * 31) + this.photo.hashCode()) * 31) + this.investPoint) * 31) + this.investPointFormat.hashCode();
    }

    public String toString() {
        return "DailyTaskBillionPointsScrollInfo(nickName=" + this.nickName + ", photo=" + this.photo + ", investPoint=" + this.investPoint + ", investPointFormat=" + this.investPointFormat + ")";
    }

    public DailyTaskBillionPointsScrollInfo(String nickName, String photo, int i, String investPointFormat) {
        Intrinsics.checkNotNullParameter(nickName, "nickName");
        Intrinsics.checkNotNullParameter(photo, "photo");
        Intrinsics.checkNotNullParameter(investPointFormat, "investPointFormat");
        this.nickName = nickName;
        this.photo = photo;
        this.investPoint = i;
        this.investPointFormat = investPointFormat;
    }

    public final int getInvestPoint() {
        return this.investPoint;
    }

    public final String getInvestPointFormat() {
        return this.investPointFormat;
    }

    public final String getNickName() {
        return this.nickName;
    }

    public final String getPhoto() {
        return this.photo;
    }

    public final void setInvestPoint(int i) {
        this.investPoint = i;
    }

    public final void setInvestPointFormat(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.investPointFormat = str;
    }

    public final void setNickName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.nickName = str;
    }

    public final void setPhoto(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.photo = str;
    }
}
