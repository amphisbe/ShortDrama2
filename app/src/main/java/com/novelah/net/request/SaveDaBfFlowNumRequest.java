package com.novelah.net.request;

import com.example.mvvm.baseNet.BaseRequest;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class SaveDaBfFlowNumRequest extends BaseRequest {
    private String adSource;
    private String adsNum;
    private String code;
    private String returnFlag;
    private String returnMsg;

    public SaveDaBfFlowNumRequest(String str, String str2, String str3, String str4) {
        super("saveDaBfFlowNum", "2.0");
        this.code = str;
        this.adsNum = str2;
        this.returnFlag = str3;
        this.returnMsg = str4;
    }

    public SaveDaBfFlowNumRequest(String str, String str2, String str3, String str4, String str5) {
        super("saveDaBfFlowNum", "2.0");
        this.code = str;
        this.adsNum = str2;
        this.returnFlag = str3;
        this.returnMsg = str4;
        this.adSource = str5;
    }
}
