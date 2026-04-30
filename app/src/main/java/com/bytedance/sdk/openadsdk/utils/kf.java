package com.bytedance.sdk.openadsdk.utils;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.model.Rct;
import com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class kf implements com.bytedance.sdk.openadsdk.oem.gb {
    private static boolean ax;
    private static final kf gb = new kf();
    private static com.bytedance.sdk.openadsdk.component.reward.gb.gb pFY;

    public static void gb(com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar) {
        com.bytedance.sdk.openadsdk.core.model.rpe rpeVarRN = gbVar.pFY.rN();
        if (rpeVarRN == null || !rpeVarRN.Czi()) {
            return;
        }
        pFY = gbVar;
        IPMiBroadcastReceiver iPMiBroadcastReceiverGb = IPMiBroadcastReceiver.gb(gbVar.HzY);
        if (iPMiBroadcastReceiverGb != null) {
            iPMiBroadcastReceiverGb.gb(gb);
        }
    }

    public static void pFY() {
        ax = true;
    }

    public static void gb() {
        if (pFY == null) {
            return;
        }
        pFY = null;
        IPMiBroadcastReceiver iPMiBroadcastReceiverGb = IPMiBroadcastReceiver.gb(com.bytedance.sdk.openadsdk.core.ZMn.gb());
        if (iPMiBroadcastReceiverGb != null) {
            iPMiBroadcastReceiverGb.gb();
        }
        ax = false;
    }

    @Override // com.bytedance.sdk.openadsdk.oem.gb
    public void gb(String str, final int i) {
        com.bytedance.sdk.openadsdk.core.model.cHk chkPqc;
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = pFY;
        if (gbVar == null || (chkPqc = gbVar.pFY.pqc()) == null) {
            return;
        }
        String strAx = chkPqc.ax();
        if (TextUtils.isEmpty(strAx) || !strAx.equals(str)) {
            return;
        }
        UF.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.utils.kf.1
            @Override // java.lang.Runnable
            public void run() {
                int i2;
                boolean z;
                if (kf.pFY != null && (i2 = i) > 0 && i2 <= 5) {
                    boolean z2 = true;
                    if (i2 == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (kf.ax) {
                        kf.pFY.Dy.cHk();
                        HashMap map = new HashMap();
                        map.put("click_scence", 4);
                        com.bytedance.sdk.openadsdk.gq.ax.gb("click", kf.pFY.pFY, new Rct.gb().gb(), kf.pFY.jK, true, (Map<String, Object>) map, 1);
                    } else {
                        z2 = z;
                    }
                    if (z2) {
                        kf.gb();
                    }
                }
            }
        });
    }
}
