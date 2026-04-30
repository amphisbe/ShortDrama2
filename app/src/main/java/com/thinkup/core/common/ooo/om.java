package com.thinkup.core.common.ooo;

import com.thinkup.core.common.on.o0mm;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class om {
    private static final String o = "om";

    public static void o(com.thinkup.core.oo.n0 n0Var, Map<String, Object> map, o0mm o0mmVar, com.thinkup.core.common.on.omn omnVar) {
        if (omnVar == null) {
            return;
        }
        double dMm = omnVar.mm();
        if (dMm < 0.0d) {
            return;
        }
        int iMn = omnVar.mn();
        boolean zN0 = omnVar.n0();
        List<Integer> listNo = n0Var.no();
        if (listNo == null) {
            return;
        }
        boolean zOom = o0mmVar.oom();
        int i = 2;
        boolean z = false;
        if (iMn == 22) {
            if ((zOom && listNo.contains(3)) || (!zOom && listNo.contains(1))) {
                z = true;
            }
        } else if (!(zOom && listNo.contains(4)) && (zOom || !listNo.contains(2))) {
            i = 5;
        } else {
            i = 5;
            z = true;
        }
        if (!z) {
            listNo.toString();
            return;
        }
        int iMom = (int) ((dMm / n0Var.mom()) * 100.0d);
        int i2 = zN0 ? 3 : 1;
        boolean zOm = omnVar.om();
        o0mmVar.toString();
        listNo.toString();
        map.put("bd_a", Integer.valueOf(i));
        map.put("bd_b", Integer.valueOf(iMom));
        map.put("bd_c", Integer.valueOf(i2));
        map.put("bd_s", Integer.valueOf(zOm ? 1 : 0));
    }
}
