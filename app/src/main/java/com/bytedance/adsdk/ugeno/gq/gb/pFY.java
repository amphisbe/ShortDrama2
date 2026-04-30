package com.bytedance.adsdk.ugeno.gq.gb;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class pFY implements ax {
    private List<gq> gb = new CopyOnWriteArrayList();

    @Override // com.bytedance.adsdk.ugeno.gq.gb.ax
    public void gb(gq gqVar) {
        this.gb.add(gqVar);
    }

    @Override // com.bytedance.adsdk.ugeno.gq.gb.ax
    public void gb(String str) {
        if (this.gb.isEmpty()) {
            return;
        }
        Iterator<gq> it = this.gb.iterator();
        while (it.hasNext()) {
            it.next().gb(str);
        }
    }
}
