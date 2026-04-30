package com.novelah.net.request;

import com.example.mvvm.baseNet.BaseRequest;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class SignInListRequest extends BaseRequest {
    private String position;

    public SignInListRequest(String str) {
        super("SignInList", "1.0");
    }

    public SignInListRequest() {
        super("SignInList", "1.0");
        this.position = "taskCenter";
    }
}
