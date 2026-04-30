package com.novelah.net.response;

import java.io.Serializable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class GetUserCorrectionRewardConfigResp implements Serializable {
    private int correctionRewardLimit;
    private int correctionRewardValue;
    private String correctionRightRewardRange;
    private int isCorrectionReward;
    private int isCorrectionRightReward;
    private int isVoteReward;
    private int isVoteRightReward;
    private int voteRewardValue;
    private String voteRightRewardRange;

    public int getCorrectionRewardLimit() {
        return this.correctionRewardLimit;
    }

    public int getCorrectionRewardValue() {
        return this.correctionRewardValue;
    }

    public String getCorrectionRightRewardRange() {
        return this.correctionRightRewardRange;
    }

    public int getIsCorrectionReward() {
        return this.isCorrectionReward;
    }

    public int getIsCorrectionRightReward() {
        return this.isCorrectionRightReward;
    }

    public int getIsVoteReward() {
        return this.isVoteReward;
    }

    public int getIsVoteRightReward() {
        return this.isVoteRightReward;
    }

    public int getVoteRewardValue() {
        return this.voteRewardValue;
    }

    public String getVoteRightRewardRange() {
        return this.voteRightRewardRange;
    }

    public void setCorrectionRewardLimit(int i) {
        this.correctionRewardLimit = i;
    }

    public void setCorrectionRewardValue(int i) {
        this.correctionRewardValue = i;
    }

    public void setCorrectionRightRewardRange(String str) {
        this.correctionRightRewardRange = str;
    }

    public void setIsCorrectionReward(int i) {
        this.isCorrectionReward = i;
    }

    public void setIsCorrectionRightReward(int i) {
        this.isCorrectionRightReward = i;
    }

    public void setIsVoteReward(int i) {
        this.isVoteReward = i;
    }

    public void setIsVoteRightReward(int i) {
        this.isVoteRightReward = i;
    }

    public void setVoteRewardValue(int i) {
        this.voteRewardValue = i;
    }

    public void setVoteRightRewardRange(String str) {
        this.voteRightRewardRange = str;
    }
}
