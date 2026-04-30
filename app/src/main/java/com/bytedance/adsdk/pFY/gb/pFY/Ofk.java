package com.bytedance.adsdk.pFY.gb.pFY;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class Ofk {
    private final List<com.bytedance.adsdk.pFY.ax.pFY.Ofk> ax;
    private final List<gb<com.bytedance.adsdk.pFY.ax.pFY.pn, Path>> gb;
    private final List<gb<Integer, Integer>> pFY;

    public List<gb<Integer, Integer>> ax() {
        return this.pFY;
    }

    public List<com.bytedance.adsdk.pFY.ax.pFY.Ofk> gb() {
        return this.ax;
    }

    public List<gb<com.bytedance.adsdk.pFY.ax.pFY.pn, Path>> pFY() {
        return this.gb;
    }

    public Ofk(List<com.bytedance.adsdk.pFY.ax.pFY.Ofk> list) {
        this.ax = list;
        this.gb = new ArrayList(list.size());
        this.pFY = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            this.gb.add(list.get(i).pFY().gb());
            this.pFY.add(list.get(i).ax().gb());
        }
    }
}
