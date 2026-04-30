package com.thinkup.core.api;

import android.content.Context;
import com.thinkup.core.oo.m;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public interface IOdHandler {
    boolean checkDebuggerDevice(Context context, String str);

    String fillCDataParam(String str);

    void fillRequestData(JSONObject jSONObject, m mVar, int i);

    void fillTestDeviceData(JSONObject jSONObject, m mVar);

    String getUniqueId(Context context);

    void initDeviceInfo(Context context);
}
