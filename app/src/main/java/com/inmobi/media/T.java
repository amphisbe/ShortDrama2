package com.inmobi.media;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class T extends N9 {
    public String A;
    public String B;
    public String C;
    public Map D;
    public final Z y;
    public final X9 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T(String str, C2442ue c2442ue, String str2, Z adPlacement, X9 x9, InterfaceC2513z5 interfaceC2513z5, boolean z) {
        super("POST", str, c2442ue, false, interfaceC2513z5, "application/x-www-form-urlencoded", z);
        Intrinsics.checkNotNullParameter(adPlacement, "adPlacement");
        this.y = adPlacement;
        this.z = x9;
        this.A = "json";
        this.m = Uc.b();
        HashMap map = this.k;
        if (map != null) {
            map.putAll(U3.c());
            String str3 = C2174e1.b;
            if (str3 != null) {
            }
            map.put("client-request-id", adPlacement.d());
            if (str2 != null) {
                map.put("u-appcache", str2);
            }
            map.put("sdk-flavor", "row");
        }
    }

    public static JSONObject a(String adType) throws JSONException {
        Intrinsics.checkNotNullParameter(adType, "adType");
        if (Intrinsics.areEqual(adType, "banner")) {
            return C2449v5.c.a();
        }
        if (!Intrinsics.areEqual("audio", adType)) {
            return new JSONObject();
        }
        C2385r5 c2385r5 = C2385r5.c;
        JSONObject jSONObject = new JSONObject();
        long j = c2385r5.a / 1000;
        if (j != 0) {
            jSONObject.put("a-lastAudioPlayedTs", String.valueOf(j));
        }
        int i = c2385r5.b;
        if (i > 0) {
            jSONObject.put("a-audioFreq", String.valueOf(i));
        }
        Context contextD = Uc.d();
        if (contextD != null) {
            ConcurrentHashMap concurrentHashMap = C6.b;
            C6 c6A = B6.a(contextD, "audio_pref_file");
            Intrinsics.checkNotNullParameter("user_mute_count", "key");
            int i2 = c6A.a.getInt("user_mute_count", -1);
            if (i2 > 0) {
                jSONObject.put("a-umc", String.valueOf(i2));
            }
        }
        return jSONObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01dd  */
    @Override // com.inmobi.media.N9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f() {
        /*
            Method dump skipped, instruction units count: 1004
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.T.f():void");
    }
}
