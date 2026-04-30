package com.novelah.net.response;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/novelah/net/response/ReceiveEarnPointRewardResp;", "", "mulRewardGold", "", "mulRemainNum", "<init>", "(II)V", "getMulRewardGold", "()I", "setMulRewardGold", "(I)V", "getMulRemainNum", "setMulRemainNum", "component1", "component2", "copy", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ReceiveEarnPointRewardResp {
    private int mulRemainNum;
    private int mulRewardGold;

    public static /* synthetic */ ReceiveEarnPointRewardResp copy$default(ReceiveEarnPointRewardResp receiveEarnPointRewardResp, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = receiveEarnPointRewardResp.mulRewardGold;
        }
        if ((i3 & 2) != 0) {
            i2 = receiveEarnPointRewardResp.mulRemainNum;
        }
        return receiveEarnPointRewardResp.copy(i, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getMulRewardGold() {
        return this.mulRewardGold;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getMulRemainNum() {
        return this.mulRemainNum;
    }

    @NotNull
    public final ReceiveEarnPointRewardResp copy(int mulRewardGold, int mulRemainNum) {
        return new ReceiveEarnPointRewardResp(mulRewardGold, mulRemainNum);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReceiveEarnPointRewardResp)) {
            return false;
        }
        ReceiveEarnPointRewardResp receiveEarnPointRewardResp = (ReceiveEarnPointRewardResp) other;
        return this.mulRewardGold == receiveEarnPointRewardResp.mulRewardGold && this.mulRemainNum == receiveEarnPointRewardResp.mulRemainNum;
    }

    public int hashCode() {
        return (this.mulRewardGold * 31) + this.mulRemainNum;
    }

    @NotNull
    public String toString() {
        return "ReceiveEarnPointRewardResp(mulRewardGold=" + this.mulRewardGold + ", mulRemainNum=" + this.mulRemainNum + ")";
    }

    public final int getMulRemainNum() {
        return this.mulRemainNum;
    }

    public final int getMulRewardGold() {
        return this.mulRewardGold;
    }

    public final void setMulRemainNum(int i) {
        this.mulRemainNum = i;
    }

    public final void setMulRewardGold(int i) {
        this.mulRewardGold = i;
    }

    public ReceiveEarnPointRewardResp(int i, int i2) {
        this.mulRewardGold = i;
        this.mulRemainNum = i2;
    }
}
