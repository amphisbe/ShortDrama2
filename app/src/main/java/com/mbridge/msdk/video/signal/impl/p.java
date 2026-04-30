package com.mbridge.msdk.video.signal.impl;

import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.mbridge.msdk.foundation.tools.s;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class p extends g {
    public void a(JSONObject jSONObject) {
        try {
            jSONObject.put(DeviceRequestsHelper.DEVICE_INFO_DEVICE, new s(com.mbridge.msdk.foundation.controller.c.m().d()).a());
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }
}
