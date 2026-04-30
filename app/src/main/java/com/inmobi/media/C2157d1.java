package com.inmobi.media;

import java.util.concurrent.ScheduledExecutorService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.d1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class C2157d1 extends T5 {
    public final int g;
    public final String h;

    public C2157d1(String str, int i, String trace) {
        Intrinsics.checkNotNullParameter(trace, "trace");
        StringBuilder sb = new StringBuilder("reason - ");
        sb.append(i);
        sb.append(" description - ");
        sb.append(str == null ? "ApplicationExit" : str);
        String message = sb.toString();
        ScheduledExecutorService scheduledExecutorService = Ie.a;
        Intrinsics.checkNotNullParameter("AppExitEvent", "name");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(trace, "trace");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", "AppExitEvent");
            jSONObject.put("message", message);
            jSONObject.put("stack", trace);
        } catch (JSONException e) {
            e.toString();
        }
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        super("AppExitReasonReporting", "AppExitReasonEvent", string);
        this.g = i;
        this.h = trace;
    }
}
