package com.novelah.page.task.net;

import com.google.gson.I1I;
import java.io.Serializable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class ConfirmOptinListResponse implements Serializable {
    public String defaultPhone;
    public String isOptIn;
    public String linkUrl;
    public String mobileRegionCode;
    public String whatsappUrl;

    public static ConfirmOptinListResponse getclazz(String str) {
        if (str == null) {
            return null;
        }
        try {
            return (ConfirmOptinListResponse) new I1I().m6853Ll1(str, ConfirmOptinListResponse.class);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
