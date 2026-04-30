package com.novelah.net.request;

import com.example.mvvm.baseNet.BaseRequest;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class SaveAdDataRequest extends BaseRequest {
    private String advertising;

    public SaveAdDataRequest(String str) {
        super("saveAdvertisingValue", "1.0");
        this.advertising = str;
    }
}
