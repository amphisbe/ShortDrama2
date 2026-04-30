package com.novelah.page.read.entity;

import com.example.mvvm.baseNet.BaseRequest;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class SaveReadRewardReq extends BaseRequest {
    public long chapterId;
    public long novelId;
    public int playletEpisodesId;
    public int playletId;
    public String rewardType;
    public int taskId;

    public SaveReadRewardReq(long j, long j2, int i) {
        super("saveReadReward", "1.0");
        this.novelId = j;
        this.chapterId = j2;
        this.taskId = i;
    }

    public SaveReadRewardReq(int i, int i2, String str, int i3) {
        super("saveReadReward", "1.0");
        this.playletId = i;
        this.playletEpisodesId = i2;
        this.rewardType = str;
        this.taskId = i3;
    }
}
