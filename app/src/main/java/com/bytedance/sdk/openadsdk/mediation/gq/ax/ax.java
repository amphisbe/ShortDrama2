package com.bytedance.sdk.openadsdk.mediation.gq.ax;

import com.bytedance.sdk.openadsdk.mediation.Is.rpe;
import com.bytedance.sdk.openadsdk.mediation.gq.Ofk.kf;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class ax {
    public static Map<Integer, List<kf>> gb(List<kf> list) {
        int iED;
        List arrayList;
        if (list == null || list.size() == 0) {
            return null;
        }
        rpe.gb(list);
        HashMap map = new HashMap();
        int i = -1000;
        for (int i2 = 0; i2 < list.size(); i2++) {
            kf kfVar = list.get(i2);
            if (kfVar != null) {
                if (kfVar.ED() != i) {
                    arrayList = new ArrayList();
                    iED = kfVar.ED();
                } else {
                    iED = i;
                    arrayList = (List) map.get(Integer.valueOf(i));
                }
                if (arrayList != null) {
                    arrayList.add(kfVar);
                    map.put(Integer.valueOf(iED), arrayList);
                }
                i = iED;
            }
        }
        return map;
    }

    public static Map<Integer, List<kf>> pFY(List<kf> list) {
        List arrayList;
        int iBwT;
        if (list == null || list.size() == 0) {
            return null;
        }
        rpe.gb(list);
        HashMap map = new HashMap();
        int i = -1000;
        for (int i2 = 0; i2 < list.size(); i2++) {
            kf kfVar = list.get(i2);
            if (kfVar != null) {
                if (kfVar.ZMn() == 100 || kfVar.ZMn() == 0) {
                    arrayList = new ArrayList();
                    iBwT = kfVar.bwT();
                } else if (kfVar.ED() != i) {
                    arrayList = new ArrayList();
                    iBwT = kfVar.ED();
                } else {
                    iBwT = i;
                    arrayList = (List) map.get(Integer.valueOf(i));
                }
                if (arrayList != null) {
                    arrayList.add(kfVar);
                    map.put(Integer.valueOf(iBwT), arrayList);
                }
                i = iBwT;
            }
        }
        return map;
    }
}
