package com.novelah.page.task.net;

import com.example.mvvm.baseNet.BaseRequest;
import com.example.mvvm.utils.Lil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class ReceiveShiWanMultipleBoxRequest extends BaseRequest {
    private String id;
    private String token;

    public ReceiveShiWanMultipleBoxRequest(String str) {
        super("userReceiveShiWanMultipleBox", "1.0");
        this.token = Lil.ILil();
        this.id = str;
    }
}
