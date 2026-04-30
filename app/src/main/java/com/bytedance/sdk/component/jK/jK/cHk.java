package com.bytedance.sdk.component.jK.jK;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class cHk extends gb {
    @Override // com.bytedance.sdk.component.jK.jK.id
    public void gb(com.bytedance.sdk.component.jK.ax.ax axVar) {
        String strId = axVar.id();
        byte[] bArrGb = (axVar.CJb() || axVar.BPf().id()) ? gb(axVar, strId) : pFY(axVar, strId);
        if (bArrGb == null) {
            axVar.gb(new Is());
        } else {
            axVar.gb(new pFY(bArrGb, null));
            axVar.fw().pFY(axVar.BPf()).gb(strId, bArrGb);
        }
    }

    private byte[] pFY(com.bytedance.sdk.component.jK.ax.ax axVar, String str) {
        com.bytedance.sdk.component.jK.ax axVarAx = axVar.fw().ax(axVar.BPf());
        if (axVarAx == null) {
            return null;
        }
        return axVarAx.gb(str);
    }

    private byte[] gb(com.bytedance.sdk.component.jK.ax.ax axVar, String str) {
        axVar.fw().ax(axVar.BPf());
        Collection<com.bytedance.sdk.component.jK.ax> collectionAx = axVar.fw().ax();
        if (collectionAx == null) {
            return null;
        }
        Iterator<com.bytedance.sdk.component.jK.ax> it = collectionAx.iterator();
        while (it.hasNext()) {
            byte[] bArrGb = it.next().gb(str);
            if (bArrGb != null) {
                return bArrGb;
            }
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.jK.jK.id
    public String gb() {
        return "disk_cache";
    }
}
