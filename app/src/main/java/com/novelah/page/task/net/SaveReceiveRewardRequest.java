package com.novelah.page.task.net;

import com.example.mvvm.baseNet.BaseRequest;
import com.example.mvvm.utils.Lil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class SaveReceiveRewardRequest extends BaseRequest {
    private String rewardId;
    private String targetMethod;
    private String token;

    public SaveReceiveRewardRequest(String str) {
        super("appToTaskCenter", "1.0");
        this.token = Lil.ILil();
        this.targetMethod = "SaveReceiveReward";
        this.rewardId = str;
    }
}
