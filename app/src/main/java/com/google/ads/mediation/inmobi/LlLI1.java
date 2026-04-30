package com.google.ads.mediation.inmobi;

import android.content.Context;
import com.inmobi.sdk.InMobiSdk;
import com.inmobi.sdk.SdkInitializationListener;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class LlLI1 {
    public void I1I(Context context, String str, JSONObject jSONObject, SdkInitializationListener sdkInitializationListener) {
        InMobiSdk.init(context, str, jSONObject, sdkInitializationListener);
    }

    public String IL1Iii(Map map, String str) {
        return InMobiSdk.getToken(map, str);
    }

    public String ILil() {
        return InMobiSdk.getVersion();
    }

    public void Ilil(Boolean bool) {
        InMobiSdk.setIsAgeRestricted(bool.booleanValue());
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean m4505IL() {
        return InMobiSdk.isSDKInitialized();
    }
}
