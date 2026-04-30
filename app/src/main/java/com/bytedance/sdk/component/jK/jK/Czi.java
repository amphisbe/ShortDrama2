package com.bytedance.sdk.component.jK.jK;

import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class Czi extends gb {
    @Override // com.bytedance.sdk.component.jK.jK.id
    public void gb(com.bytedance.sdk.component.jK.ax.ax axVar) {
        List<com.bytedance.sdk.component.jK.ax.ax> linkedList;
        String strED = axVar.ED();
        Map<String, List<com.bytedance.sdk.component.jK.ax.ax>> mapOfk = axVar.fw().Ofk();
        synchronized (mapOfk) {
            try {
                linkedList = mapOfk.get(strED);
                if (linkedList == null) {
                    linkedList = new LinkedList<>();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (linkedList) {
            try {
                linkedList.add(axVar);
                mapOfk.put(strED, linkedList);
                if (linkedList.size() <= 1) {
                    axVar.gb(new gq());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.bytedance.sdk.component.jK.jK.id
    public String gb() {
        return "check_duplicate";
    }
}
