package com.bytedance.sdk.openadsdk.api.factory;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class SDKTypeConfig {
    private static ISDKTypeFactory gb;

    public static ISDKTypeFactory getSdkTypeFactory() {
        return gb;
    }

    public static void setSdkTypeFactory(ISDKTypeFactory iSDKTypeFactory) {
        gb = iSDKTypeFactory;
    }
}
