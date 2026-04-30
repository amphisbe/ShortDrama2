package com.smartdigimkt.w2;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.smartdigimkt.p0.b;
import com.smartdigimkt.v0.n;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class a extends com.smartdigimkt.p0.a {
    public a(Context context) {
        super(context);
    }

    @Override // com.smartdigimkt.p0.a
    public void a(String str, b bVar) {
        super.a(str, bVar);
        bVar.a("platform", "1");
        bVar.a(com.smartdigimkt.b0.a.h1, Build.VERSION.RELEASE);
        bVar.a("package_name", n.i(this.a));
        bVar.a(com.smartdigimkt.b0.a.j1, n.m(this.a));
        bVar.a("app_version_code", n.l(this.a) + "");
        bVar.a("orientation", n.p(this.a) + "");
        bVar.a("gaid", "");
        bVar.a("sdk_version", com.smartdigimkt.f1.b.a);
        if (com.smartdigimkt.n1.b.b().c(com.smartdigimkt.u.a.f().a()) != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                if (!TextUtils.isEmpty(jSONObject.toString())) {
                    String strC = com.smartdigimkt.r4.a.c(jSONObject.toString());
                    if (!TextUtils.isEmpty(strC)) {
                        bVar.a("dvi", strC);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
