package com.novelah.net.response;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J3\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000b\"\u0004\b\u0015\u0010\r¨\u0006 "}, d2 = {"Lcom/novelah/net/response/MulRewardConfigReceiveResp;", "", "mulRewardGold", "", "mulRewardGoldFormat", "", "actionId", "mulRemainNum", "<init>", "(ILjava/lang/String;Ljava/lang/String;I)V", "getMulRewardGold", "()I", "setMulRewardGold", "(I)V", "getMulRewardGoldFormat", "()Ljava/lang/String;", "setMulRewardGoldFormat", "(Ljava/lang/String;)V", "getActionId", "setActionId", "getMulRemainNum", "setMulRemainNum", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MulRewardConfigReceiveResp {

    @Nullable
    private String actionId;
    private int mulRemainNum;
    private int mulRewardGold;

    @NotNull
    private String mulRewardGoldFormat;

    public static /* synthetic */ MulRewardConfigReceiveResp copy$default(MulRewardConfigReceiveResp mulRewardConfigReceiveResp, int i, String str, String str2, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = mulRewardConfigReceiveResp.mulRewardGold;
        }
        if ((i3 & 2) != 0) {
            str = mulRewardConfigReceiveResp.mulRewardGoldFormat;
        }
        if ((i3 & 4) != 0) {
            str2 = mulRewardConfigReceiveResp.actionId;
        }
        if ((i3 & 8) != 0) {
            i2 = mulRewardConfigReceiveResp.mulRemainNum;
        }
        return mulRewardConfigReceiveResp.copy(i, str, str2, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getMulRewardGold() {
        return this.mulRewardGold;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMulRewardGoldFormat() {
        return this.mulRewardGoldFormat;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getActionId() {
        return this.actionId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getMulRemainNum() {
        return this.mulRemainNum;
    }

    @NotNull
    public final MulRewardConfigReceiveResp copy(int mulRewardGold, @NotNull String mulRewardGoldFormat, @Nullable String actionId, int mulRemainNum) {
        Intrinsics.checkNotNullParameter(mulRewardGoldFormat, "mulRewardGoldFormat");
        return new MulRewardConfigReceiveResp(mulRewardGold, mulRewardGoldFormat, actionId, mulRemainNum);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MulRewardConfigReceiveResp)) {
            return false;
        }
        MulRewardConfigReceiveResp mulRewardConfigReceiveResp = (MulRewardConfigReceiveResp) other;
        return this.mulRewardGold == mulRewardConfigReceiveResp.mulRewardGold && Intrinsics.areEqual(this.mulRewardGoldFormat, mulRewardConfigReceiveResp.mulRewardGoldFormat) && Intrinsics.areEqual(this.actionId, mulRewardConfigReceiveResp.actionId) && this.mulRemainNum == mulRewardConfigReceiveResp.mulRemainNum;
    }

    public int hashCode() {
        int iHashCode = ((this.mulRewardGold * 31) + this.mulRewardGoldFormat.hashCode()) * 31;
        String str = this.actionId;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.mulRemainNum;
    }

    @NotNull
    public String toString() {
        return "MulRewardConfigReceiveResp(mulRewardGold=" + this.mulRewardGold + ", mulRewardGoldFormat=" + this.mulRewardGoldFormat + ", actionId=" + this.actionId + ", mulRemainNum=" + this.mulRemainNum + ")";
    }

    public MulRewardConfigReceiveResp(int i, @NotNull String mulRewardGoldFormat, @Nullable String str, int i2) {
        Intrinsics.checkNotNullParameter(mulRewardGoldFormat, "mulRewardGoldFormat");
        this.mulRewardGold = i;
        this.mulRewardGoldFormat = mulRewardGoldFormat;
        this.actionId = str;
        this.mulRemainNum = i2;
    }

    @Nullable
    public final String getActionId() {
        return this.actionId;
    }

    public final int getMulRemainNum() {
        return this.mulRemainNum;
    }

    public final int getMulRewardGold() {
        return this.mulRewardGold;
    }

    @NotNull
    public final String getMulRewardGoldFormat() {
        return this.mulRewardGoldFormat;
    }

    public final void setActionId(@Nullable String str) {
        this.actionId = str;
    }

    public final void setMulRemainNum(int i) {
        this.mulRemainNum = i;
    }

    public final void setMulRewardGold(int i) {
        this.mulRewardGold = i;
    }

    public final void setMulRewardGoldFormat(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mulRewardGoldFormat = str;
    }
}
