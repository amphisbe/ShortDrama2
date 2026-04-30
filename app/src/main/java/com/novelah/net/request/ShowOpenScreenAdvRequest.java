package com.novelah.net.request;

import com.example.mvvm.baseNet.BaseRequest;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class ShowOpenScreenAdvRequest extends BaseRequest {
    private String popid;
    private long poprate;

    public ShowOpenScreenAdvRequest(String str, long j) {
        super("showOpenScreenAdv", "2.0");
        this.popid = str;
        this.poprate = j;
    }
}
