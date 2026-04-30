package com.novelah.net.request;

import com.example.mvvm.baseNet.BaseRequest;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class SaveAndroidRunEnvironmentRequest extends BaseRequest {
    private String checkIsNotRealPhone;
    private String checkPipes;
    private String isEmulator;
    private String isFeatures;
    private String isVpnUsed;
    private String isWifiProxy;
    private String notHasLightSensorManager;
    private String protectorState;
    private String protectorTag;
    private String userid;

    public SaveAndroidRunEnvironmentRequest(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        super("saveAndroidRunEnvironment", "1.0");
        this.userid = str;
        this.isEmulator = str2;
        this.notHasLightSensorManager = str3;
        this.isFeatures = str4;
        this.checkIsNotRealPhone = str5;
        this.checkPipes = str6;
        this.isVpnUsed = str7;
        this.isWifiProxy = str8;
        this.protectorState = str9;
        this.protectorTag = str10;
    }
}
