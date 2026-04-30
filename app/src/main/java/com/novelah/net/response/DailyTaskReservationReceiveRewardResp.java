package com.novelah.net.response;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J'\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0007HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u001f"}, d2 = {"Lcom/novelah/net/response/DailyTaskReservationReceiveRewardResp;", "", "mulRewardConfig", "Lcom/novelah/net/response/MulRewardConfigReceiveResp;", "gold", "", "goldFormat", "", "<init>", "(Lcom/novelah/net/response/MulRewardConfigReceiveResp;ILjava/lang/String;)V", "getMulRewardConfig", "()Lcom/novelah/net/response/MulRewardConfigReceiveResp;", "setMulRewardConfig", "(Lcom/novelah/net/response/MulRewardConfigReceiveResp;)V", "getGold", "()I", "setGold", "(I)V", "getGoldFormat", "()Ljava/lang/String;", "setGoldFormat", "(Ljava/lang/String;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DailyTaskReservationReceiveRewardResp {
    private int gold;

    @NotNull
    private String goldFormat;

    @NotNull
    private MulRewardConfigReceiveResp mulRewardConfig;

    public static /* synthetic */ DailyTaskReservationReceiveRewardResp copy$default(DailyTaskReservationReceiveRewardResp dailyTaskReservationReceiveRewardResp, MulRewardConfigReceiveResp mulRewardConfigReceiveResp, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            mulRewardConfigReceiveResp = dailyTaskReservationReceiveRewardResp.mulRewardConfig;
        }
        if ((i2 & 2) != 0) {
            i = dailyTaskReservationReceiveRewardResp.gold;
        }
        if ((i2 & 4) != 0) {
            str = dailyTaskReservationReceiveRewardResp.goldFormat;
        }
        return dailyTaskReservationReceiveRewardResp.copy(mulRewardConfigReceiveResp, i, str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MulRewardConfigReceiveResp getMulRewardConfig() {
        return this.mulRewardConfig;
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
    public final DailyTaskReservationReceiveRewardResp copy(@NotNull MulRewardConfigReceiveResp mulRewardConfig, int gold, @NotNull String goldFormat) {
        Intrinsics.checkNotNullParameter(mulRewardConfig, "mulRewardConfig");
        Intrinsics.checkNotNullParameter(goldFormat, "goldFormat");
        return new DailyTaskReservationReceiveRewardResp(mulRewardConfig, gold, goldFormat);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DailyTaskReservationReceiveRewardResp)) {
            return false;
        }
        DailyTaskReservationReceiveRewardResp dailyTaskReservationReceiveRewardResp = (DailyTaskReservationReceiveRewardResp) other;
        return Intrinsics.areEqual(this.mulRewardConfig, dailyTaskReservationReceiveRewardResp.mulRewardConfig) && this.gold == dailyTaskReservationReceiveRewardResp.gold && Intrinsics.areEqual(this.goldFormat, dailyTaskReservationReceiveRewardResp.goldFormat);
    }

    public int hashCode() {
        return (((this.mulRewardConfig.hashCode() * 31) + this.gold) * 31) + this.goldFormat.hashCode();
    }

    @NotNull
    public String toString() {
        return "DailyTaskReservationReceiveRewardResp(mulRewardConfig=" + this.mulRewardConfig + ", gold=" + this.gold + ", goldFormat=" + this.goldFormat + ")";
    }

    public DailyTaskReservationReceiveRewardResp(@NotNull MulRewardConfigReceiveResp mulRewardConfig, int i, @NotNull String goldFormat) {
        Intrinsics.checkNotNullParameter(mulRewardConfig, "mulRewardConfig");
        Intrinsics.checkNotNullParameter(goldFormat, "goldFormat");
        this.mulRewardConfig = mulRewardConfig;
        this.gold = i;
        this.goldFormat = goldFormat;
    }

    public final int getGold() {
        return this.gold;
    }

    @NotNull
    public final String getGoldFormat() {
        return this.goldFormat;
    }

    @NotNull
    public final MulRewardConfigReceiveResp getMulRewardConfig() {
        return this.mulRewardConfig;
    }

    public final void setGold(int i) {
        this.gold = i;
    }

    public final void setGoldFormat(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.goldFormat = str;
    }

    public final void setMulRewardConfig(@NotNull MulRewardConfigReceiveResp mulRewardConfigReceiveResp) {
        Intrinsics.checkNotNullParameter(mulRewardConfigReceiveResp, "<set-?>");
        this.mulRewardConfig = mulRewardConfigReceiveResp;
    }
}
