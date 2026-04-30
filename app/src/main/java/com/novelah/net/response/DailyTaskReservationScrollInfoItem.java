package com.novelah.net.response;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.internal.AnalyticsEvents;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J1\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\rR\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000b\"\u0004\b\u0015\u0010\r¨\u0006 "}, d2 = {"Lcom/novelah/net/response/DailyTaskReservationScrollInfoItem;", "", "nickName", "", "gold", "", "goldFormat", AnalyticsEvents.PARAMETER_SHARE_DIALOG_CONTENT_PHOTO, "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getNickName", "()Ljava/lang/String;", "setNickName", "(Ljava/lang/String;)V", "getGold", "()I", "setGold", "(I)V", "getGoldFormat", "setGoldFormat", "getPhoto", "setPhoto", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DailyTaskReservationScrollInfoItem {
    private int gold;

    @NotNull
    private String goldFormat;

    @NotNull
    private String nickName;

    @NotNull
    private String photo;

    public static /* synthetic */ DailyTaskReservationScrollInfoItem copy$default(DailyTaskReservationScrollInfoItem dailyTaskReservationScrollInfoItem, String str, int i, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = dailyTaskReservationScrollInfoItem.nickName;
        }
        if ((i2 & 2) != 0) {
            i = dailyTaskReservationScrollInfoItem.gold;
        }
        if ((i2 & 4) != 0) {
            str2 = dailyTaskReservationScrollInfoItem.goldFormat;
        }
        if ((i2 & 8) != 0) {
            str3 = dailyTaskReservationScrollInfoItem.photo;
        }
        return dailyTaskReservationScrollInfoItem.copy(str, i, str2, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getNickName() {
        return this.nickName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getGold() {
        return this.gold;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getGoldFormat() {
        return this.goldFormat;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPhoto() {
        return this.photo;
    }

    @NotNull
    public final DailyTaskReservationScrollInfoItem copy(@NotNull String nickName, int gold, @NotNull String goldFormat, @NotNull String photo) {
        Intrinsics.checkNotNullParameter(nickName, "nickName");
        Intrinsics.checkNotNullParameter(goldFormat, "goldFormat");
        Intrinsics.checkNotNullParameter(photo, "photo");
        return new DailyTaskReservationScrollInfoItem(nickName, gold, goldFormat, photo);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DailyTaskReservationScrollInfoItem)) {
            return false;
        }
        DailyTaskReservationScrollInfoItem dailyTaskReservationScrollInfoItem = (DailyTaskReservationScrollInfoItem) other;
        return Intrinsics.areEqual(this.nickName, dailyTaskReservationScrollInfoItem.nickName) && this.gold == dailyTaskReservationScrollInfoItem.gold && Intrinsics.areEqual(this.goldFormat, dailyTaskReservationScrollInfoItem.goldFormat) && Intrinsics.areEqual(this.photo, dailyTaskReservationScrollInfoItem.photo);
    }

    public int hashCode() {
        return (((((this.nickName.hashCode() * 31) + this.gold) * 31) + this.goldFormat.hashCode()) * 31) + this.photo.hashCode();
    }

    @NotNull
    public String toString() {
        return "DailyTaskReservationScrollInfoItem(nickName=" + this.nickName + ", gold=" + this.gold + ", goldFormat=" + this.goldFormat + ", photo=" + this.photo + ")";
    }

    public DailyTaskReservationScrollInfoItem(@NotNull String nickName, int i, @NotNull String goldFormat, @NotNull String photo) {
        Intrinsics.checkNotNullParameter(nickName, "nickName");
        Intrinsics.checkNotNullParameter(goldFormat, "goldFormat");
        Intrinsics.checkNotNullParameter(photo, "photo");
        this.nickName = nickName;
        this.gold = i;
        this.goldFormat = goldFormat;
        this.photo = photo;
    }

    public final int getGold() {
        return this.gold;
    }

    @NotNull
    public final String getGoldFormat() {
        return this.goldFormat;
    }

    @NotNull
    public final String getNickName() {
        return this.nickName;
    }

    @NotNull
    public final String getPhoto() {
        return this.photo;
    }

    public final void setGold(int i) {
        this.gold = i;
    }

    public final void setGoldFormat(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.goldFormat = str;
    }

    public final void setNickName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.nickName = str;
    }

    public final void setPhoto(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.photo = str;
    }
}
