package com.novelah.net.request;

import com.example.mvvm.baseNet.BaseRequest;
import kotlin.Metadata;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\r"}, d2 = {"Lcom/novelah/net/request/DailyTaskReservationReceiveRewardReq;", "Lcom/example/mvvm/baseNet/BaseRequest;", "taskId", "", "rewardId", "<init>", "(II)V", "getTaskId", "()I", "setTaskId", "(I)V", "getRewardId", "setRewardId", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DailyTaskReservationReceiveRewardReq extends BaseRequest {
    private int rewardId;
    private int taskId;

    public DailyTaskReservationReceiveRewardReq(int i, int i2) {
        super("dailyTaskReservationReceiveReward", "1.0");
        this.taskId = i;
        this.rewardId = i2;
    }

    public final int getRewardId() {
        return this.rewardId;
    }

    public final int getTaskId() {
        return this.taskId;
    }

    public final void setRewardId(int i) {
        this.rewardId = i;
    }

    public final void setTaskId(int i) {
        this.taskId = i;
    }
}
