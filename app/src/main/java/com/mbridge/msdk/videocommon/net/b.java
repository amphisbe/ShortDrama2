package com.mbridge.msdk.videocommon.net;

import android.content.Context;
import android.os.Build;
import com.mbridge.msdk.foundation.same.net.wrapper.e;
import com.mbridge.msdk.foundation.tools.f;
import com.mbridge.msdk.foundation.tools.l0;
import com.mbridge.msdk.foundation.tools.u;
import com.mbridge.msdk.out.MBConfiguration;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class b extends com.mbridge.msdk.foundation.same.net.wrapper.c {
    @Override // com.mbridge.msdk.foundation.same.net.wrapper.c
    public void addExtraParams(String str, e eVar) {
        try {
            super.addExtraParams(str, eVar);
            eVar.a("platform", "1");
            eVar.a(com.smartdigimkt.b0.a.h1, Build.VERSION.RELEASE);
            eVar.a("package_name", l0.t(this.mContext));
            eVar.a(com.smartdigimkt.b0.a.j1, l0.B(this.mContext));
            eVar.a("app_version_code", l0.A(this.mContext) + "");
            eVar.a("orientation", l0.F(this.mContext) + "");
            eVar.a("model", l0.n());
            eVar.a("brand", l0.s());
            int iS = l0.s(this.mContext);
            eVar.a("network_type", iS + "");
            eVar.a("network_str", l0.a(this.mContext, iS) + "");
            eVar.a("language", l0.p(this.mContext));
            eVar.a("timezone", l0.w());
            eVar.a("useragent", l0.i());
            eVar.a("sdk_version", MBConfiguration.SDK_VERSION);
            eVar.a(com.smartdigimkt.b0.a.u1, l0.n(this.mContext) + "x" + l0.m(this.mContext));
            if (com.mbridge.msdk.util.b.a()) {
                eVar.a("gaid", "");
                eVar.a(com.smartdigimkt.b0.a.t1, u.d(this.mContext));
                eVar.a("is_clever", com.mbridge.msdk.foundation.same.a.C);
            } else {
                eVar.a("gaid", f.d());
            }
            eVar.a("gaid2", f.c());
            com.mbridge.msdk.foundation.same.net.wrapper.f.h(eVar);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public b(Context context) {
        super(context);
    }
}
