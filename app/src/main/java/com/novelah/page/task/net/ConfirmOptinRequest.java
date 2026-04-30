package com.novelah.page.task.net;

import com.example.mvvm.baseNet.BaseRequest;
import com.example.mvvm.utils.Lil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class ConfirmOptinRequest extends BaseRequest {
    private String targetMethod;
    private String token;

    public ConfirmOptinRequest() {
        super("appToUserCenter", "1.0");
        this.token = Lil.ILil();
        this.targetMethod = "confirmOptin";
    }
}
