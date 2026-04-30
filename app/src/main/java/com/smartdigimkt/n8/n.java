package com.smartdigimkt.n8;

import android.text.TextUtils;
import com.facebook.internal.ServerProtocol;
import com.smartdigimkt.m6.a;
import com.smartdigimkt.sdk.api.SDMSDK;
import java.util.concurrent.Executor;
import org.apache.commons.io.IOUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class n {
    private static final String a = "sdm";
    private static final String b = "sdm_sdk";
    private static final int c = 0;
    private static final int d = 1;
    private static final int e = 2;
    private static final Executor f = com.smartdigimkt.l7.b.a().c();

    public class a implements Runnable {
        final /* synthetic */ String X;
        final /* synthetic */ String Y;
        final /* synthetic */ String Z;
        final /* synthetic */ com.smartdigimkt.l8.f e0;
        final /* synthetic */ com.smartdigimkt.y6.a f0;

        public a(String str, String str2, String str3, com.smartdigimkt.l8.f fVar, com.smartdigimkt.y6.a aVar) {
            this.X = str;
            this.Y = str2;
            this.Z = str3;
            this.e0 = fVar;
            this.f0 = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("action", a.r.z);
                jSONObject.put("result", this.X);
                jSONObject.put(com.smartdigimkt.f3.b.v, this.Y);
                jSONObject.put("adtype", this.Z);
                jSONObject.put("adsourceId", this.e0.h());
                jSONObject.put("networkFirmId", this.e0.t0());
                jSONObject.put("content", this.e0.L());
                jSONObject.put("msg", this.e0.Z());
                n.a("sdm_sdk", jSONObject.toString(), TextUtils.equals(a.r.o, this.X));
            } catch (Throwable unused) {
            }
        }
    }

    public class b implements Runnable {
        final /* synthetic */ String X;
        final /* synthetic */ String Y;
        final /* synthetic */ String Z;
        final /* synthetic */ String e0;

        public b(String str, String str2, String str3, String str4) {
            this.X = str;
            this.Y = str2;
            this.Z = str3;
            this.e0 = str4;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("action", a.r.A);
                jSONObject.put("result", this.X);
                jSONObject.put(com.smartdigimkt.f3.b.v, this.Y);
                jSONObject.put("adtype", this.Z);
                jSONObject.put("errorMsg", this.e0);
                n.a("sdm_sdk", jSONObject.toString(), TextUtils.equals(a.r.o, this.X));
            } catch (Throwable unused) {
            }
        }
    }

    public class c implements Runnable {
        final /* synthetic */ String X;
        final /* synthetic */ String Y;
        final /* synthetic */ String Z;
        final /* synthetic */ String e0;
        final /* synthetic */ String f0;

        public c(String str, String str2, String str3, String str4, String str5) {
            this.X = str;
            this.Y = str2;
            this.Z = str3;
            this.e0 = str4;
            this.f0 = str5;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(com.smartdigimkt.f3.b.v, this.X);
                jSONObject.put("adtype", this.Y);
                jSONObject.put(com.safedk.android.analytics.brandsafety.m.O, this.Z);
                jSONObject.put("result", this.e0);
                jSONObject.put("reason", this.f0);
                com.smartdigimkt.m6.b.p().C();
                jSONObject.toString();
            } catch (Throwable unused) {
            }
        }
    }

    public class d implements Runnable {
        final /* synthetic */ com.smartdigimkt.a7.a X;
        final /* synthetic */ String Y;
        final /* synthetic */ String Z;
        final /* synthetic */ String e0;

        public d(com.smartdigimkt.a7.a aVar, String str, String str2, String str3) {
            this.X = aVar;
            this.Y = str;
            this.Z = str2;
            this.e0 = str3;
        }

        @Override // java.lang.Runnable
        public void run() {
            JSONObject jSONObject = new JSONObject();
            try {
                if (this.X == null) {
                    jSONObject.put("action", this.Y);
                    jSONObject.put("result", this.Z);
                    jSONObject.put("isHB", 1);
                    jSONObject.put("msg", this.e0);
                } else {
                    if (TextUtils.equals(this.Y, "click") && this.X.g0()) {
                        return;
                    }
                    int iW = this.X.W();
                    jSONObject.put(com.smartdigimkt.f3.b.v, this.X.Y());
                    jSONObject.put("adType", this.X.b());
                    jSONObject.put("action", this.Y);
                    jSONObject.put("result", this.Z);
                    jSONObject.put("adSourceId", this.X.d0());
                    jSONObject.put("networkFirmId", iW);
                    jSONObject.put("networkName", this.X.v());
                    jSONObject.put("networkVersion", this.X.X());
                    jSONObject.put("networkUnit", this.X.V());
                    jSONObject.put("isHB", 1);
                    jSONObject.put("msg", this.e0);
                }
            } catch (Throwable unused) {
            }
            n.b(ServerProtocol.DIALOG_PARAM_SDK_VERSION, jSONObject.toString());
        }
    }

    public static void a(String str, String str2, String str3, com.smartdigimkt.l8.f fVar, com.smartdigimkt.y6.a aVar) {
        Executor executor;
        if (!SDMSDK.getInstance().isNetworkLogDebug() || (executor = f) == null) {
            return;
        }
        executor.execute(new a(str, str2, str3, fVar, aVar));
    }

    public static void b(String str, String str2) {
        if (SDMSDK.getInstance().isNetworkLogDebug()) {
            a("sdm_" + str, str2, false);
        }
    }

    public static void a(String str, String str2, String str3, String str4) {
        Executor executor;
        if (!SDMSDK.getInstance().isNetworkLogDebug() || (executor = f) == null) {
            return;
        }
        executor.execute(new b(str, str2, str3, str4));
    }

    public static void b(String str, String str2, String str3, String str4, String str5) {
        String str6;
        if (SDMSDK.getInstance().isNetworkLogDebug()) {
            str2.getClass();
            switch (str2) {
                case "0":
                    str6 = "native";
                    break;
                case "1":
                    str6 = "reward";
                    break;
                case "2":
                    str6 = "banner";
                    break;
                case "3":
                    str6 = a.r.r;
                    break;
                case "4":
                    str6 = "splash";
                    break;
                default:
                    str6 = "";
                    break;
            }
            a(str, str6, str3, str4, str5, false);
        }
    }

    public static void a(String str, String str2, boolean z) {
        if (z) {
            a(str, str2, 1);
        } else {
            a(str, str2, 0);
        }
    }

    public static void a(String str, String str2, int i) {
        String property = System.getProperty("line.separator");
        try {
            if (str2.startsWith("{")) {
                str2 = new JSONObject(str2).toString(4);
            } else if (str2.startsWith("[")) {
                str2 = new JSONArray(str2).toString(4);
            }
        } catch (JSONException unused) {
        }
        String str3 = "╔═══════════════════════════════════════════════════════════════════════════════════════";
        for (String str4 : str2.split(property)) {
            str3 = (str3 + IOUtils.LINE_SEPARATOR_UNIX) + "║ " + str4;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str3);
        sb.append("\n╚═══════════════════════════════════════════════════════════════════════════════════════");
        com.smartdigimkt.m6.b.p().C();
    }

    public static void a(String str, String str2, String str3, String str4, String str5) {
        a(str, str2, str3, str4, str5, false);
    }

    public static void a(String str, String str2, String str3, String str4, String str5, boolean z) {
        Executor executor;
        if (!SDMSDK.getInstance().isNetworkLogDebug() || (executor = f) == null) {
            return;
        }
        executor.execute(new c(str, str2, str3, str4, str5));
    }

    public static void a(String str, String str2) {
        SDMSDK.getInstance().isNetworkLogDebug();
    }

    public static void a(com.smartdigimkt.a7.a aVar, String str, String str2, String str3) {
        Executor executor;
        if (!SDMSDK.getInstance().isNetworkLogDebug() || (executor = f) == null) {
            return;
        }
        executor.execute(new d(aVar, str, str2, str3));
    }
}
