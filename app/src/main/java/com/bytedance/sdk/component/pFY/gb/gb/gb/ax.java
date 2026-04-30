package com.bytedance.sdk.component.pFY.gb.gb.gb;

import com.bytedance.sdk.component.pFY.gb.Ofk;
import com.bytedance.sdk.component.pFY.gb.Rct;
import com.bytedance.sdk.component.pFY.gb.pn;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class ax implements Ofk.gb {
    int ax = 0;
    List<com.bytedance.sdk.component.pFY.gb.Ofk> gb;
    Rct pFY;

    @Override // com.bytedance.sdk.component.pFY.gb.Ofk.gb
    public Rct gb() {
        return this.pFY;
    }

    @Override // com.bytedance.sdk.component.pFY.gb.Ofk.gb
    public pn gb(Rct rct) throws IOException {
        this.pFY = rct;
        int i = this.ax + 1;
        this.ax = i;
        if (i >= this.gb.size()) {
            return null;
        }
        return this.gb.get(this.ax).gb(this);
    }

    public ax(List<com.bytedance.sdk.component.pFY.gb.Ofk> list, Rct rct) {
        this.gb = list;
        this.pFY = rct;
    }
}
