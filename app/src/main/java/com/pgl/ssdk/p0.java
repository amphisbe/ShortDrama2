package com.pgl.ssdk;

import android.content.Context;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class p0 extends m0 {
    private Context n;
    private final int o;

    @Override // com.pgl.ssdk.m0
    public String a() {
        int i = this.o;
        if (i == 222) {
            return "/ssdk/v2/r?os=0&ver=7.5.0.0.overseas-rc.1&mode=1&app_ver=" + b0.h(this.n) + "&region=" + d0.a() + "&did=" + com.pgl.ssdk.ces.b.d() + "&aid=" + com.pgl.ssdk.ces.b.c();
        }
        if (i != 301) {
            return null;
        }
        return "/ssdk/sd/token?os=android&app_id=" + com.pgl.ssdk.ces.b.c() + "&did=" + com.pgl.ssdk.ces.b.d() + "&app_ver=" + b0.h(this.n) + "&platform=android&ver=7.5.0.0.overseas-rc.1&mode=1";
    }

    public p0(Context context, int i) {
        super(context);
        this.n = context;
        this.o = i;
    }

    @Override // com.pgl.ssdk.m0
    public void a(int i, byte[] bArr) {
        try {
            if (i == 200) {
                int i2 = this.o;
                if (i2 == 222) {
                    ((Integer) com.pgl.ssdk.ces.a.meta(Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE, null, bArr)).getClass();
                    return;
                }
                if (i2 == 301) {
                    Object objA = f1.a(bArr);
                    u0.b("write token result = ".concat(String.valueOf(objA)));
                    if ((objA instanceof Integer) && ((Integer) objA).intValue() == 0) {
                        u0.b("write token succ");
                        f1.a = 200;
                        return;
                    } else {
                        if (objA instanceof String) {
                            f1.c = (String) objA;
                            f1.a = 200;
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            n0.b(this.n);
        } catch (Throwable unused) {
        }
    }
}
