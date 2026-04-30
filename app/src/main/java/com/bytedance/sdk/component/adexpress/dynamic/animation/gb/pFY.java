package com.bytedance.sdk.component.adexpress.dynamic.animation.gb;

import android.view.View;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.vA;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class pFY implements vA {
    List<gq> gb = new ArrayList();

    public void gb() {
        Iterator<gq> it = this.gb.iterator();
        while (it.hasNext()) {
            try {
                it.next().ax();
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.vA
    public void pFY() {
        Iterator<gq> it = this.gb.iterator();
        while (it.hasNext()) {
            try {
                it.next().pFY();
            } catch (Exception unused) {
            }
        }
    }

    public pFY(View view, List<com.bytedance.sdk.component.adexpress.dynamic.gq.gb> list) {
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.gq.gb> it = list.iterator();
        while (it.hasNext()) {
            gq gqVarGb = ax.gb().gb(view, it.next());
            if (gqVarGb != null) {
                this.gb.add(gqVarGb);
            }
        }
    }
}
