package com.novelah.page.task.net;

import com.example.mvvm.baseNet.BaseRequest;
import com.example.mvvm.utils.Lil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class ClosePopupOperateRequest extends BaseRequest {
    private String popid;
    private String targetMethod;
    private String token;

    public ClosePopupOperateRequest(String str) {
        super("appToUserCenter", "1.0");
        this.token = Lil.ILil();
        this.targetMethod = "closePopupOperate";
        this.popid = str;
    }
}
