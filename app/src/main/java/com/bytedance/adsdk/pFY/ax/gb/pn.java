package com.bytedance.adsdk.pFY.ax.gb;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
abstract class pn<V, O> implements Db<V, O> {
    final List<com.bytedance.adsdk.pFY.Czi.gb<V>> gb;

    @Override // com.bytedance.adsdk.pFY.ax.gb.Db
    public List<com.bytedance.adsdk.pFY.Czi.gb<V>> ax() {
        return this.gb;
    }

    @Override // com.bytedance.adsdk.pFY.ax.gb.Db
    public boolean pFY() {
        return this.gb.isEmpty() || (this.gb.size() == 1 && this.gb.get(0).jK());
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.gb.isEmpty()) {
            sb.append("values=");
            sb.append(Arrays.toString(this.gb.toArray()));
        }
        return sb.toString();
    }

    public pn(List<com.bytedance.adsdk.pFY.Czi.gb<V>> list) {
        this.gb = list;
    }
}
