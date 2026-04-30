package com.novelah.page.read.dialog;

import com.example.mvvm.baseNet.BaseRequest;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class BuyCardClassInfoRequest extends BaseRequest {
    public String cardClassId;

    public BuyCardClassInfoRequest(String str) {
        super("buyCardClassInfo", "1.0");
        this.cardClassId = str;
    }
}
