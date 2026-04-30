package com.smartdigimkt.k8;

import android.content.Context;
import android.text.TextUtils;
import com.smartdigimkt.n8.p;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class f {
    private static final String c = "PlaceStrategySaver";
    private final Context a;
    private final ConcurrentHashMap<String, com.smartdigimkt.l8.e> b = new ConcurrentHashMap<>();

    public class a implements Runnable {
        final /* synthetic */ JSONObject X;
        final /* synthetic */ String Y;

        public a(JSONObject jSONObject, String str) {
            this.X = jSONObject;
            this.Y = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            JSONObject jSONObject = this.X;
            p.b(f.this.a, "sdm_sdk", f.this.a(this.Y, false), jSONObject == null ? "" : jSONObject.toString());
        }
    }

    public void b(String str, String str2, int i) {
        String str3 = str + str2;
        this.b.remove(str3);
        p.a(this.a, "sdm_sdk", a(str3, false));
    }

    public f(Context context) {
        this.a = context;
    }

    public void a(String str, String str2, com.smartdigimkt.l8.e eVar, JSONObject jSONObject, int i) {
        if (this.a == null || eVar == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        String str3 = str + str2;
        this.b.put(str3, eVar);
        boolean zA0 = eVar.a0();
        boolean zV = eVar.V();
        if (!zA0 || jSONObject == null || zV) {
            return;
        }
        com.smartdigimkt.l7.b.a().g(new a(jSONObject, str3));
    }

    public com.smartdigimkt.l8.e a(String str, String str2) {
        return a(str, str2, 0);
    }

    public com.smartdigimkt.l8.e a(String str, String str2, int i) {
        String str3 = str + str2;
        ConcurrentHashMap<String, com.smartdigimkt.l8.e> concurrentHashMap = this.b;
        com.smartdigimkt.l8.e eVar = concurrentHashMap.get(str3);
        if (eVar != null) {
            return eVar;
        }
        String strA = p.a(this.a, "sdm_sdk", a(str3, false), "");
        if (TextUtils.isEmpty(strA)) {
            return null;
        }
        try {
            com.smartdigimkt.l8.e eVarB = com.smartdigimkt.l8.e.b(str2, new JSONObject(strA));
            concurrentHashMap.put(str3, eVarB);
            return eVarB;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(String str, boolean z) {
        return str + "_" + (z ? "PL_SY_COLD_START" : "PL_SY");
    }
}
