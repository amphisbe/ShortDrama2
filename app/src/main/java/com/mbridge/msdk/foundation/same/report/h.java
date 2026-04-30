package com.mbridge.msdk.foundation.same.report;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.l0;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.out.Campaign;
import java.net.URLEncoder;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class h {
    public static final String b = "h";
    private final Context a;

    public h(Context context, int i) {
        this.a = context;
    }

    public void a(String str, com.mbridge.msdk.foundation.entity.e eVar, String str2) {
        JSONObject jSONObjectA = com.mbridge.msdk.foundation.entity.e.a(eVar);
        if (jSONObjectA != null) {
            com.mbridge.msdk.foundation.same.report.metrics.d.b().a(jSONObjectA);
        }
    }

    public void b(String str, String str2, String str3, String str4, String str5, boolean z) {
        try {
            if (TextUtils.isEmpty(str5)) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            if (z) {
                jSONObject.put("hb", 1);
            }
            jSONObject.put("key", URLEncoder.encode("2000066", com.smartdigimkt.b0.a.R1));
            jSONObject.put("rid", URLEncoder.encode(str, com.smartdigimkt.b0.a.R1));
            jSONObject.put("rid_n", URLEncoder.encode(str2, com.smartdigimkt.b0.a.R1));
            jSONObject.put("cid", URLEncoder.encode(str3, com.smartdigimkt.b0.a.R1));
            jSONObject.put("unit_id", URLEncoder.encode(str4, com.smartdigimkt.b0.a.R1));
            jSONObject.put("err_method", str5);
            com.mbridge.msdk.foundation.same.report.metrics.d.b().a(jSONObject);
        } catch (Exception e) {
            p0.b(b, e.getMessage());
        }
    }

    public h(Context context) {
        this.a = context.getApplicationContext();
    }

    public void a(int i, int i2, String str, String str2, String str3) {
        i.a(this.a, i, i2, str, str2, str3);
    }

    public void a(String str, String str2, String str3, String str4, String str5, boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            if (z) {
                jSONObject.put("hb", 1);
            }
            jSONObject.put("key", URLEncoder.encode("2000065", com.smartdigimkt.b0.a.R1));
            jSONObject.put("rid", URLEncoder.encode(str, com.smartdigimkt.b0.a.R1));
            jSONObject.put("rid_n", URLEncoder.encode(str2, com.smartdigimkt.b0.a.R1));
            jSONObject.put("cid", URLEncoder.encode(str3, com.smartdigimkt.b0.a.R1));
            jSONObject.put("unit_id", URLEncoder.encode(str4, com.smartdigimkt.b0.a.R1));
            jSONObject.put("click_url", URLEncoder.encode(str5, com.smartdigimkt.b0.a.R1));
            com.mbridge.msdk.foundation.same.report.metrics.d.b().a(jSONObject);
        } catch (Exception e) {
            p0.b(b, e.getMessage());
        }
    }

    public void a(String str, String str2, String str3, String str4, String str5) {
        try {
            int iS = l0.s(this.a);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("key", URLEncoder.encode("2000071", com.smartdigimkt.b0.a.R1));
            jSONObject.put("rid", URLEncoder.encode(str, com.smartdigimkt.b0.a.R1));
            jSONObject.put("rid_n", URLEncoder.encode(str2, com.smartdigimkt.b0.a.R1));
            jSONObject.put("cid", URLEncoder.encode(str3, com.smartdigimkt.b0.a.R1));
            jSONObject.put("unit_id", URLEncoder.encode(str4, com.smartdigimkt.b0.a.R1));
            jSONObject.put("reason", URLEncoder.encode(str5, com.smartdigimkt.b0.a.R1));
            jSONObject.put("network_type", URLEncoder.encode(String.valueOf(iS), com.smartdigimkt.b0.a.R1));
            jSONObject.put("result", URLEncoder.encode("0", com.smartdigimkt.b0.a.R1));
            com.mbridge.msdk.foundation.same.report.metrics.d.b().a(jSONObject);
        } catch (Exception e) {
            p0.b(b, e.getMessage());
        }
    }

    public void a() {
        try {
            if (j.a()) {
                String strB = com.mbridge.msdk.foundation.controller.c.m().b();
                com.mbridge.msdk.setting.g gVarD = com.mbridge.msdk.setting.h.b().d(strB);
                if (gVarD == null) {
                    gVarD = com.mbridge.msdk.setting.h.b().a();
                }
                String strD = com.mbridge.msdk.foundation.tools.f.d();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("key", "2000053");
                jSONObject.put("Appid", strB);
                jSONObject.put("uptips2", gVarD.r0());
                jSONObject.put("info_status", com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().g());
                jSONObject.put(com.smartdigimkt.o1.b.L1, gVarD.F());
                if (!TextUtils.isEmpty(strD)) {
                    jSONObject.put("gaid", strD);
                }
                jSONObject.put(com.smartdigimkt.o1.b.x3, gVarD.E0());
                jSONObject.put("GDPR_consent", com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().e());
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a(jSONObject);
                j.c();
            }
        } catch (Throwable th) {
            p0.b(b, th.getMessage());
        }
    }

    public void a(int i, String str) {
        com.mbridge.msdk.foundation.same.report.metrics.d.b().a(j.a((Campaign) null, i, "request"));
    }

    public void a(String str, String str2, String str3) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("click_type", "1");
            jSONObject.put("cid", str);
            jSONObject.put("unit_id", str2);
            jSONObject.put("key", "2000027");
            jSONObject.put("http_url", str3);
            com.mbridge.msdk.foundation.same.report.metrics.d.b().a(jSONObject);
        } catch (Exception e) {
            p0.b(b, e.getMessage());
        }
    }
}
