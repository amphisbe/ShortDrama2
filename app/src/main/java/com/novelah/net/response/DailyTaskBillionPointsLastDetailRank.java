package com.novelah.net.response;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.internal.AnalyticsEvents;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b*\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0005HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003Jc\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001J\u0013\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00102\u001a\u00020\u0005HÖ\u0001J\t\u00103\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0010\"\u0004\b\u001a\u0010\u0012R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0010\"\u0004\b\u001c\u0010\u0012R\u001a\u0010\t\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0014\"\u0004\b\u001e\u0010\u0016R\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0010\"\u0004\b \u0010\u0012R\u001a\u0010\u000b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0014\"\u0004\b\"\u0010\u0016R\u001a\u0010\f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0010\"\u0004\b$\u0010\u0012¨\u00064"}, d2 = {"Lcom/novelah/net/response/DailyTaskBillionPointsLastDetailRank;", "", "periodsRewardPointsFormat", "", "userId", "", "rankNo", "nickName", AnalyticsEvents.PARAMETER_SHARE_DIALOG_CONTENT_PHOTO, "investPoint", "investPointFormat", "receivePoint", "receivePointFormat", "<init>", "(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)V", "getPeriodsRewardPointsFormat", "()Ljava/lang/String;", "setPeriodsRewardPointsFormat", "(Ljava/lang/String;)V", "getUserId", "()I", "setUserId", "(I)V", "getRankNo", "setRankNo", "getNickName", "setNickName", "getPhoto", "setPhoto", "getInvestPoint", "setInvestPoint", "getInvestPointFormat", "setInvestPointFormat", "getReceivePoint", "setReceivePoint", "getReceivePointFormat", "setReceivePointFormat", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DailyTaskBillionPointsLastDetailRank {
    private int investPoint;

    @NotNull
    private String investPointFormat;

    @NotNull
    private String nickName;

    @NotNull
    private String periodsRewardPointsFormat;

    @NotNull
    private String photo;
    private int rankNo;
    private int receivePoint;

    @NotNull
    private String receivePointFormat;
    private int userId;

    public static /* synthetic */ DailyTaskBillionPointsLastDetailRank copy$default(DailyTaskBillionPointsLastDetailRank dailyTaskBillionPointsLastDetailRank, String str, int i, int i2, String str2, String str3, int i3, String str4, int i4, String str5, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            str = dailyTaskBillionPointsLastDetailRank.periodsRewardPointsFormat;
        }
        if ((i5 & 2) != 0) {
            i = dailyTaskBillionPointsLastDetailRank.userId;
        }
        if ((i5 & 4) != 0) {
            i2 = dailyTaskBillionPointsLastDetailRank.rankNo;
        }
        if ((i5 & 8) != 0) {
            str2 = dailyTaskBillionPointsLastDetailRank.nickName;
        }
        if ((i5 & 16) != 0) {
            str3 = dailyTaskBillionPointsLastDetailRank.photo;
        }
        if ((i5 & 32) != 0) {
            i3 = dailyTaskBillionPointsLastDetailRank.investPoint;
        }
        if ((i5 & 64) != 0) {
            str4 = dailyTaskBillionPointsLastDetailRank.investPointFormat;
        }
        if ((i5 & 128) != 0) {
            i4 = dailyTaskBillionPointsLastDetailRank.receivePoint;
        }
        if ((i5 & 256) != 0) {
            str5 = dailyTaskBillionPointsLastDetailRank.receivePointFormat;
        }
        int i6 = i4;
        String str6 = str5;
        int i7 = i3;
        String str7 = str4;
        String str8 = str3;
        int i8 = i2;
        return dailyTaskBillionPointsLastDetailRank.copy(str, i, i8, str2, str8, i7, str7, i6, str6);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPeriodsRewardPointsFormat() {
        return this.periodsRewardPointsFormat;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getRankNo() {
        return this.rankNo;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getNickName() {
        return this.nickName;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPhoto() {
        return this.photo;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getInvestPoint() {
        return this.investPoint;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getInvestPointFormat() {
        return this.investPointFormat;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getReceivePoint() {
        return this.receivePoint;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getReceivePointFormat() {
        return this.receivePointFormat;
    }

    @NotNull
    public final DailyTaskBillionPointsLastDetailRank copy(@NotNull String periodsRewardPointsFormat, int userId, int rankNo, @NotNull String nickName, @NotNull String photo, int investPoint, @NotNull String investPointFormat, int receivePoint, @NotNull String receivePointFormat) {
        Intrinsics.checkNotNullParameter(periodsRewardPointsFormat, "periodsRewardPointsFormat");
        Intrinsics.checkNotNullParameter(nickName, "nickName");
        Intrinsics.checkNotNullParameter(photo, "photo");
        Intrinsics.checkNotNullParameter(investPointFormat, "investPointFormat");
        Intrinsics.checkNotNullParameter(receivePointFormat, "receivePointFormat");
        return new DailyTaskBillionPointsLastDetailRank(periodsRewardPointsFormat, userId, rankNo, nickName, photo, investPoint, investPointFormat, receivePoint, receivePointFormat);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DailyTaskBillionPointsLastDetailRank)) {
            return false;
        }
        DailyTaskBillionPointsLastDetailRank dailyTaskBillionPointsLastDetailRank = (DailyTaskBillionPointsLastDetailRank) other;
        return Intrinsics.areEqual(this.periodsRewardPointsFormat, dailyTaskBillionPointsLastDetailRank.periodsRewardPointsFormat) && this.userId == dailyTaskBillionPointsLastDetailRank.userId && this.rankNo == dailyTaskBillionPointsLastDetailRank.rankNo && Intrinsics.areEqual(this.nickName, dailyTaskBillionPointsLastDetailRank.nickName) && Intrinsics.areEqual(this.photo, dailyTaskBillionPointsLastDetailRank.photo) && this.investPoint == dailyTaskBillionPointsLastDetailRank.investPoint && Intrinsics.areEqual(this.investPointFormat, dailyTaskBillionPointsLastDetailRank.investPointFormat) && this.receivePoint == dailyTaskBillionPointsLastDetailRank.receivePoint && Intrinsics.areEqual(this.receivePointFormat, dailyTaskBillionPointsLastDetailRank.receivePointFormat);
    }

    public int hashCode() {
        return (((((((((((((((this.periodsRewardPointsFormat.hashCode() * 31) + this.userId) * 31) + this.rankNo) * 31) + this.nickName.hashCode()) * 31) + this.photo.hashCode()) * 31) + this.investPoint) * 31) + this.investPointFormat.hashCode()) * 31) + this.receivePoint) * 31) + this.receivePointFormat.hashCode();
    }

    @NotNull
    public String toString() {
        return "DailyTaskBillionPointsLastDetailRank(periodsRewardPointsFormat=" + this.periodsRewardPointsFormat + ", userId=" + this.userId + ", rankNo=" + this.rankNo + ", nickName=" + this.nickName + ", photo=" + this.photo + ", investPoint=" + this.investPoint + ", investPointFormat=" + this.investPointFormat + ", receivePoint=" + this.receivePoint + ", receivePointFormat=" + this.receivePointFormat + ")";
    }

    public DailyTaskBillionPointsLastDetailRank(@NotNull String periodsRewardPointsFormat, int i, int i2, @NotNull String nickName, @NotNull String photo, int i3, @NotNull String investPointFormat, int i4, @NotNull String receivePointFormat) {
        Intrinsics.checkNotNullParameter(periodsRewardPointsFormat, "periodsRewardPointsFormat");
        Intrinsics.checkNotNullParameter(nickName, "nickName");
        Intrinsics.checkNotNullParameter(photo, "photo");
        Intrinsics.checkNotNullParameter(investPointFormat, "investPointFormat");
        Intrinsics.checkNotNullParameter(receivePointFormat, "receivePointFormat");
        this.periodsRewardPointsFormat = periodsRewardPointsFormat;
        this.userId = i;
        this.rankNo = i2;
        this.nickName = nickName;
        this.photo = photo;
        this.investPoint = i3;
        this.investPointFormat = investPointFormat;
        this.receivePoint = i4;
        this.receivePointFormat = receivePointFormat;
    }

    public final int getInvestPoint() {
        return this.investPoint;
    }

    @NotNull
    public final String getInvestPointFormat() {
        return this.investPointFormat;
    }

    @NotNull
    public final String getNickName() {
        return this.nickName;
    }

    @NotNull
    public final String getPeriodsRewardPointsFormat() {
        return this.periodsRewardPointsFormat;
    }

    @NotNull
    public final String getPhoto() {
        return this.photo;
    }

    public final int getRankNo() {
        return this.rankNo;
    }

    public final int getReceivePoint() {
        return this.receivePoint;
    }

    @NotNull
    public final String getReceivePointFormat() {
        return this.receivePointFormat;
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

    public final void setNickName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.nickName = str;
    }

    public final void setPeriodsRewardPointsFormat(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.periodsRewardPointsFormat = str;
    }

    public final void setPhoto(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.photo = str;
    }

    public final void setRankNo(int i) {
        this.rankNo = i;
    }

    public final void setReceivePoint(int i) {
        this.receivePoint = i;
    }

    public final void setReceivePointFormat(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.receivePointFormat = str;
    }

    public final void setUserId(int i) {
        this.userId = i;
    }
}
