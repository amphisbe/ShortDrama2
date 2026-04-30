package com.smartdigimkt.o7;

import com.smartdigimkt.sdk.api.SDMDebuggerConfig;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class a {
    private static volatile a c;
    private final String a = a.class.getSimpleName();
    private SDMDebuggerConfig b;

    public static a a() {
        if (c == null) {
            synchronized (a.class) {
                try {
                    if (c == null) {
                        c = new a();
                    }
                } finally {
                }
            }
        }
        return c;
    }

    private a() {
    }

    public void a(SDMDebuggerConfig sDMDebuggerConfig) {
        this.b = sDMDebuggerConfig;
    }

    public void a(JSONObject jSONObject) {
        SDMDebuggerConfig sDMDebuggerConfig;
        if (jSONObject == null || (sDMDebuggerConfig = this.b) == null) {
            return;
        }
        sDMDebuggerConfig.fillRequestParam(jSONObject);
    }
}
