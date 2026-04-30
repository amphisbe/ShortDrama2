package com.bytedance.sdk.component.jK.gq.pFY;

import com.bytedance.sdk.component.jK.BPf;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class jK implements cHk {
    @Override // com.bytedance.sdk.component.jK.gq.pFY.cHk
    public boolean gb(com.bytedance.sdk.component.jK.gq.ax.ax axVar, BPf bPf, com.bytedance.sdk.component.jK.gq.ax.gb gbVar) {
        List<com.bytedance.sdk.component.jK.gq.ax.ax> copyOnWriteArrayList;
        String strCJb = axVar.CJb();
        Map<String, List<com.bytedance.sdk.component.jK.gq.ax.ax>> mapId = axVar.ZMn().id();
        axVar.Rct();
        axVar.gb();
        synchronized (mapId) {
            try {
                copyOnWriteArrayList = mapId.get(strCJb);
                if (copyOnWriteArrayList == null) {
                    copyOnWriteArrayList = new CopyOnWriteArrayList<>();
                    mapId.put(strCJb, copyOnWriteArrayList);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (copyOnWriteArrayList) {
            copyOnWriteArrayList.add(axVar);
            if (copyOnWriteArrayList.size() <= 1) {
                return true;
            }
            axVar.Rct();
            axVar.gb();
            return false;
        }
    }

    @Override // com.bytedance.sdk.component.jK.gq.pFY.cHk
    public String gb() {
        return "check_duplicate";
    }
}
