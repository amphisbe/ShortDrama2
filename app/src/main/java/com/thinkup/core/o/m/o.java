package com.thinkup.core.o.m;

import android.os.Bundle;
import com.thinkup.core.api.TUBaseAdAdapter;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.on.o0mm;
import com.thinkup.core.o.m.m.AnonymousClass4;
import java.util.Objects;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class o {
    public static int m = 6;
    public static int n = 7;
    public static int o = 5;
    private static volatile o oo;
    private final String o0 = o.class.getSimpleName();

    public static o o() {
        if (oo == null) {
            synchronized (o.class) {
                try {
                    if (oo == null) {
                        oo = new o();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return oo;
    }

    private o() {
    }

    public static void o(TUBaseAdAdapter tUBaseAdAdapter, int i, String str) {
        try {
            Objects.toString(tUBaseAdAdapter);
            if (tUBaseAdAdapter != null) {
                Bundle bundle = new Bundle();
                bundle.putString("format", str);
                o0mm unitGroupInfo = tUBaseAdAdapter.getUnitGroupInfo();
                if (unitGroupInfo != null) {
                    bundle.putInt("networkId", unitGroupInfo.nm());
                }
                com.thinkup.core.common.ooo.m.m.o().m((Runnable) m.o().new AnonymousClass4(i, o0n.m().on(), bundle), 2);
            }
        } catch (Throwable unused) {
        }
    }
}
