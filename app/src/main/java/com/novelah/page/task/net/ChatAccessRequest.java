package com.novelah.page.task.net;

import com.example.mvvm.baseNet.BaseRequest;
import com.example.mvvm.utils.Lil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class ChatAccessRequest extends BaseRequest {
    private String chatType;
    private String showPosition;
    private String targetMethod;
    private String token;

    public ChatAccessRequest(String str, String str2) {
        super("appToUserCenter", "1.0");
        this.token = Lil.ILil();
        this.targetMethod = "chatAccess";
        this.showPosition = str;
        this.chatType = str2;
    }
}
