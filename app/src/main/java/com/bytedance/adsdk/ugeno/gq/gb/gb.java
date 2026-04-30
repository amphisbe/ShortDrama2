package com.bytedance.adsdk.ugeno.gq.gb;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class gb {
    private volatile Map<String, ax> gb = new HashMap();

    public ax gb(String str) {
        if (this.gb.containsKey(str) && this.gb.get(str) != null) {
            return this.gb.get(str);
        }
        pFY pfy = new pFY();
        this.gb.put(str, pfy);
        return pfy;
    }

    public void gb(String str, ax axVar) {
        if (!this.gb.containsKey(str) || this.gb.get(str) == null) {
            this.gb.put(str, axVar);
        }
    }
}
