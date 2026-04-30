package com.novelah.net.request;

import com.example.mvvm.baseNet.BaseRequest;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class FBCheckRequest extends BaseRequest {
    private String mobile;
    private String returnCode;
    private String smsContent;
    private String smsStatus;
    private String smsType;

    public FBCheckRequest(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        super("saveFirebaseVCodeRecord", "2.0");
        this.mobile = str;
        this.smsContent = str3;
        this.smsType = str4;
        this.smsStatus = str5;
        this.returnCode = str6;
    }
}
