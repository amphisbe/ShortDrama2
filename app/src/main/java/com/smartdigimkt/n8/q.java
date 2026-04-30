package com.smartdigimkt.n8;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.util.SparseBooleanArray;
import com.smartdigimkt.n8.o;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class q {
    private static final int b = 1;
    private static final int c = 2;
    private static final int d = 3;
    private static volatile q e;
    private final SparseBooleanArray a = new SparseBooleanArray(3);

    public static q a() {
        if (e == null) {
            synchronized (q.class) {
                try {
                    if (e == null) {
                        e = new q();
                    }
                } finally {
                }
            }
        }
        return e;
    }

    public synchronized boolean b(Context context) {
        if (this.a.indexOfKey(1) >= 0) {
            return this.a.get(1);
        }
        boolean z = false;
        try {
            o oVar = new o(context);
            o.a aVarB = oVar.b("com.huawei.hwid");
            String strA = oVar.a("com.huawei.hwid");
            if (aVarB == o.a.ENABLED) {
                if ("B92825C2BD5D6D6D1E7F39EECD17843B7D9016F611136B75441BC6F4D3F00F05".equalsIgnoreCase(strA)) {
                    z = true;
                }
            }
        } catch (Exception unused) {
        }
        this.a.put(1, z);
        return z;
    }

    public synchronized boolean a(Context context) {
        if (this.a.indexOfKey(2) >= 0) {
            return this.a.get(2);
        }
        boolean z = false;
        try {
            Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
            intent.setPackage("com.google.android.gms");
            List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
            if (listQueryIntentServices != null) {
                if (listQueryIntentServices.size() > 0) {
                    z = true;
                }
            }
        } catch (Exception unused) {
        }
        this.a.put(2, z);
        return z;
    }

    public synchronized boolean b() {
        boolean z;
        if (this.a.indexOfKey(3) >= 0) {
            return this.a.get(3);
        }
        try {
            Class.forName("com.tencent.mm.opensdk.openapi.WXAPIFactory");
            z = true;
        } catch (Exception unused) {
            z = false;
        }
        this.a.put(3, z);
        return z;
    }
}
