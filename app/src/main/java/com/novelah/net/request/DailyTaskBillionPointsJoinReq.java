package com.novelah.net.request;

import com.example.mvvm.baseNet.BaseRequest;
import kotlin.Metadata;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000b¨\u0006\u0010"}, d2 = {"Lcom/novelah/net/request/DailyTaskBillionPointsJoinReq;", "Lcom/example/mvvm/baseNet/BaseRequest;", "taskId", "", "periodId", "investPoint", "<init>", "(III)V", "getTaskId", "()I", "setTaskId", "(I)V", "getPeriodId", "setPeriodId", "getInvestPoint", "setInvestPoint", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DailyTaskBillionPointsJoinReq extends BaseRequest {
    private int investPoint;
    private int periodId;
    private int taskId;

    public DailyTaskBillionPointsJoinReq(int i, int i2, int i3) {
        super("dailyTaskBillionPointsJoin", "1.0");
        this.taskId = i;
        this.periodId = i2;
        this.investPoint = i3;
    }

    public final int getInvestPoint() {
        return this.investPoint;
    }

    public final int getPeriodId() {
        return this.periodId;
    }

    public final int getTaskId() {
        return this.taskId;
    }

    public final void setInvestPoint(int i) {
        this.investPoint = i;
    }

    public final void setPeriodId(int i) {
        this.periodId = i;
    }

    public final void setTaskId(int i) {
        this.taskId = i;
    }
}
