package com.bytedance.sdk.component.jK.jK;

import com.bytedance.sdk.component.jK.YM;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class Db<T> extends gb {
    private boolean ax;
    private T gb;
    private com.bytedance.sdk.component.jK.cHk pFY;

    private Map<String, String> pFY() {
        com.bytedance.sdk.component.jK.cHk chk = this.pFY;
        if (chk != null) {
            return chk.jK();
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.jK.jK.id
    public void gb(com.bytedance.sdk.component.jK.ax.ax axVar) {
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

    public Db(T t, com.bytedance.sdk.component.jK.cHk chk, boolean z) {
        this.gb = t;
        this.pFY = chk;
        this.ax = z;
    }

    private void pFY(com.bytedance.sdk.component.jK.ax.ax axVar) {
        YM ymOfk = axVar.Ofk();
        if (ymOfk != null) {
            ymOfk.gb(new com.bytedance.sdk.component.jK.ax.gq().gb(axVar, this.gb, pFY(), this.ax));
        }
    }

    @Override // com.bytedance.sdk.component.jK.jK.id
    public String gb() {
        return "success";
    }
}
