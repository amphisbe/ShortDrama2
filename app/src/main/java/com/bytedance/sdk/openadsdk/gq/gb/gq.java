package com.bytedance.sdk.openadsdk.gq.gb;

import android.content.Context;
import com.bytedance.sdk.component.cHk.gb.gb;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.openadsdk.core.ZMn;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class gq {
    public static AtomicInteger gb = new AtomicInteger(0);
    public static final AtomicBoolean pFY = new AtomicBoolean(false);

    public static void gb(Context context, boolean z) {
        if (pFY.compareAndSet(false, true)) {
            com.bytedance.sdk.component.cHk.gb.pFY.gb(new gb.C0219gb().gb(new LQ()).pFY(com.bytedance.sdk.component.cHk.gb.gq.pFY.gb.ax()).ax(com.bytedance.sdk.component.cHk.gb.gq.pFY.gb.jK()).gb(com.bytedance.sdk.component.cHk.gb.gq.pFY.gb.gq()).gb(z).gb(new Is()).gb(Ofk.gb).pFY(ZMn.gq().Rct()).gb(ZMn.gq().Db()).gb(ZMn.gq().Cp()).gb(), context);
            pFY();
        }
    }

    public static void ax() {
        try {
            com.bytedance.sdk.component.cHk.gb.pFY.gq();
            com.bytedance.sdk.component.cHk.gb.pFY.jK();
        } catch (Throwable th) {
            CJb.ax("AdLogSwitchUtils", th.getMessage());
        }
    }

    public static void pFY() {
        com.bytedance.sdk.component.cHk.gb.pFY.ax();
    }

    public static void gb(com.bytedance.sdk.openadsdk.gq.gb gbVar) {
        com.bytedance.sdk.component.cHk.gb.gq.gb.gb gbVar2 = new com.bytedance.sdk.component.cHk.gb.gq.gb.gb(gbVar.gq(), gbVar);
        gbVar2.pFY(gbVar.jK() ? (byte) 1 : (byte) 2);
        gbVar2.gb((byte) 0);
        if (com.bytedance.sdk.component.cHk.gb.pFY.pFY()) {
            gb(ZMn.gb(), com.bytedance.sdk.openadsdk.multipro.pFY.ax());
        }
        com.bytedance.sdk.component.cHk.gb.pFY.gb(gbVar2);
    }

    public static com.bytedance.sdk.openadsdk.kf.ax.pFY gb() {
        return Rct.gb;
    }

    public static void gb(final List<String> list, final int i, final String str) {
        if (list == null || list.isEmpty()) {
            return;
        }
        com.bytedance.sdk.openadsdk.gq.ax.gb(new com.bytedance.sdk.component.Ofk.Ofk("track") { // from class: com.bytedance.sdk.openadsdk.gq.gb.gq.1
            @Override // java.lang.Runnable
            public void run() {
                if (com.bytedance.sdk.component.cHk.gb.pFY.pFY()) {
                    gq.gb(ZMn.gb(), com.bytedance.sdk.openadsdk.multipro.pFY.ax());
                }
                com.bytedance.sdk.component.cHk.gb.pFY.gb(com.bytedance.sdk.openadsdk.core.Rct.gb(ZMn.gb()), list, true, i, str);
            }
        });
    }

    public static void gb(String str) {
        gb(str, false);
    }

    public static void gb(String str, boolean z) {
        if (com.bytedance.sdk.component.cHk.gb.pFY.pFY()) {
            gb(ZMn.gb(), com.bytedance.sdk.openadsdk.multipro.pFY.ax());
        }
        com.bytedance.sdk.component.cHk.gb.pFY.gb(str, z);
    }
}
