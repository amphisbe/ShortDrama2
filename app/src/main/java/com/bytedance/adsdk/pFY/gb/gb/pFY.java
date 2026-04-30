package com.bytedance.adsdk.pFY.gb.gb;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class pFY {
    private final List<eo> gb = new ArrayList();

    public void gb(eo eoVar) {
        this.gb.add(eoVar);
    }

    public void gb(Path path) {
        for (int size = this.gb.size() - 1; size >= 0; size--) {
            com.bytedance.adsdk.pFY.cHk.cHk.gb(path, this.gb.get(size));
        }
    }
}
