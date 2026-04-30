package com.bytedance.sdk.openadsdk.mediation.gq.Rct;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.api.PAGMUserInfoForSegment;
import com.bytedance.sdk.openadsdk.mediation.Is.pFY;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMConst;
import com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK;
import com.bytedance.sdk.openadsdk.mediation.gq.Ofk.kf;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class gb {
    public static jK gb(jK jKVar, String str) {
        if (jKVar == null || TextUtils.isEmpty(str) || jKVar.vA() == null || jKVar.vA().size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<kf> it = jKVar.vA().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            kf next = it.next();
            if (str.equals(next.YM())) {
                next.Db(60000);
                arrayList.add(next.gq());
                break;
            }
        }
        return gb(jKVar, arrayList);
    }

    public static jK pFY(jK jKVar, String str) {
        if (jKVar != null && !TextUtils.isEmpty(str)) {
            String strPFY = pFY.pFY(str);
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, "test tool loaded advertisements ......... single_source:".concat(String.valueOf(strPFY)));
            String[] strArrSplit = strPFY.split("&");
            if (strArrSplit.length == 2 && jKVar.vA() != null && jKVar.vA().size() != 0) {
                String str2 = strArrSplit[0];
                String str3 = strArrSplit[1];
                ArrayList arrayList = new ArrayList();
                for (kf kfVar : jKVar.vA()) {
                    if (str2.equals(kfVar.pn()) && str3.equals(String.valueOf(kfVar.ZMn()))) {
                        kfVar.Db(60000);
                        arrayList.add(kfVar.gq());
                    }
                }
                return gb(jKVar, arrayList);
            }
        }
        return null;
    }

    @Nullable
    private static jK gb(jK jKVar, List<kf> list) {
        if (list.size() == 0) {
            return null;
        }
        kf kfVar = list.get(0);
        if (kfVar != null && kfVar.ixo() && !PAGMConst.ADN_NAME_PANGLE.equals(kfVar.pn())) {
            Iterator<kf> it = jKVar.vA().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                kf next = it.next();
                if (next.ixo() && PAGMConst.ADN_NAME_PANGLE.equals(next.pn())) {
                    next.Db(60000);
                    list.add(next.gq());
                    break;
                }
            }
        }
        jK jKVarCzi = jKVar.Czi();
        if (jKVarCzi.gq()) {
            jKVarCzi.pFY(list);
        } else {
            jKVarCzi.gb(list);
        }
        kf kfVar2 = list.get(0);
        kfVar2.gq(0);
        if (kfVar2.ZMn() == 0) {
            jKVarCzi.pFY(kfVar2.eo());
        }
        if (kfVar2.ZMn() == 2) {
            jKVarCzi.gb(true);
        }
        if (kfVar2.ZMn() == 1 || kfVar2.ZMn() == 3) {
            jKVarCzi.pFY(true);
        }
        jKVarCzi.jK(0);
        return jKVarCzi;
    }

    public static String gb(String str) {
        try {
            if (!TextUtils.isEmpty(str) && str.startsWith("pagm_test_slot_")) {
                return str.substring(15);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }
}
