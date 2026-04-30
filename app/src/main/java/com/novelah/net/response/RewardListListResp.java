package com.novelah.net.response;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J1\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\fR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/novelah/net/response/RewardListListResp;", "", "rewardGold", "", "state", "curPartTotalGold", "rewardId", "<init>", "(IIII)V", "getRewardGold", "()I", "setRewardGold", "(I)V", "getState", "setState", "getCurPartTotalGold", "setCurPartTotalGold", "getRewardId", "setRewardId", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RewardListListResp {
    private int curPartTotalGold;
    private int rewardGold;
    private int rewardId;
    private int state;

    public static /* synthetic */ RewardListListResp copy$default(RewardListListResp rewardListListResp, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = rewardListListResp.rewardGold;
        }
        if ((i5 & 2) != 0) {
            i2 = rewardListListResp.state;
        }
        if ((i5 & 4) != 0) {
            i3 = rewardListListResp.curPartTotalGold;
        }
        if ((i5 & 8) != 0) {
            i4 = rewardListListResp.rewardId;
        }
        return rewardListListResp.copy(i, i2, i3, i4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getRewardGold() {
        return this.rewardGold;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getCurPartTotalGold() {
        return this.curPartTotalGold;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getRewardId() {
        return this.rewardId;
    }

    public final RewardListListResp copy(int rewardGold, int state, int curPartTotalGold, int rewardId) {
        return new RewardListListResp(rewardGold, state, curPartTotalGold, rewardId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RewardListListResp)) {
            return false;
        }
        RewardListListResp rewardListListResp = (RewardListListResp) other;
        return this.rewardGold == rewardListListResp.rewardGold && this.state == rewardListListResp.state && this.curPartTotalGold == rewardListListResp.curPartTotalGold && this.rewardId == rewardListListResp.rewardId;
    }

    public int hashCode() {
        return (((((this.rewardGold * 31) + this.state) * 31) + this.curPartTotalGold) * 31) + this.rewardId;
    }

    public String toString() {
        return "RewardListListResp(rewardGold=" + this.rewardGold + ", state=" + this.state + ", curPartTotalGold=" + this.curPartTotalGold + ", rewardId=" + this.rewardId + ")";
    }

    public final int getCurPartTotalGold() {
        return this.curPartTotalGold;
    }

    public final int getRewardGold() {
        return this.rewardGold;
    }

    public final int getRewardId() {
        return this.rewardId;
    }

    public final int getState() {
        return this.state;
    }

    public final void setCurPartTotalGold(int i) {
        this.curPartTotalGold = i;
    }

    public final void setRewardGold(int i) {
        this.rewardGold = i;
    }

    public final void setRewardId(int i) {
        this.rewardId = i;
    }

    public final void setState(int i) {
        this.state = i;
    }

    public RewardListListResp(int i, int i2, int i3, int i4) {
        this.rewardGold = i;
        this.state = i2;
        this.curPartTotalGold = i3;
        this.rewardId = i4;
    }
}
