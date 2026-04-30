package com.bytedance.sdk.component.jK.jK;

import com.bytedance.sdk.component.jK.YM;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class Ofk extends gb {
    private String ax;
    private Throwable gb;
    private int pFY;

    @Override // com.bytedance.sdk.component.jK.jK.id
    public void gb(com.bytedance.sdk.component.jK.ax.ax axVar) {
        axVar.gb(new com.bytedance.sdk.component.jK.ax.gb(this.pFY, this.ax, this.gb));
        String strED = axVar.ED();
        Map<String, List<com.bytedance.sdk.component.jK.ax.ax>> mapOfk = axVar.fw().Ofk();
        List<com.bytedance.sdk.component.jK.ax.ax> list = mapOfk.get(strED);
        if (list == null) {
            pFY(axVar);
            return;
        }
        synchronized (list) {
            try {
                Iterator<com.bytedance.sdk.component.jK.ax.ax> it = list.iterator();
                while (it.hasNext()) {
                    pFY(it.next());
                }
                list.clear();
                mapOfk.remove(strED);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Ofk(int i, String str, Throwable th) {
        this.pFY = i;
        this.ax = str;
        this.gb = th;
    }

    private void pFY(com.bytedance.sdk.component.jK.ax.ax axVar) {
        YM ymOfk = axVar.Ofk();
        if (ymOfk != null) {
            ymOfk.gb(this.pFY, this.ax, this.gb);
        }
    }

    @Override // com.bytedance.sdk.component.jK.jK.id
    public String gb() {
        return "failed";
    }
}
