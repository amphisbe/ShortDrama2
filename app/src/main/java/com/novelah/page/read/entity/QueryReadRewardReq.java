package com.novelah.page.read.entity;

import com.example.mvvm.baseNet.BaseRequest;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class QueryReadRewardReq extends BaseRequest {
    private String rewardType;

    public QueryReadRewardReq(String str) {
        super("queryReadReward", "1.0");
        this.rewardType = str;
    }
}
