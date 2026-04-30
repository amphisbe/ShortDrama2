package com.bytedance.sdk.openadsdk.component.reward;

import com.bytedance.sdk.component.utils.fw;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.utils.UF;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class pFY extends com.bytedance.sdk.component.Ofk.Ofk {
    private final List<? extends com.bytedance.sdk.component.Ofk.Ofk> gb;

    public pFY(String str, List<? extends com.bytedance.sdk.component.Ofk.Ofk> list) {
        super(str);
        this.gb = list;
    }

    @Override // java.lang.Runnable
    public void run() {
        List<? extends com.bytedance.sdk.component.Ofk.Ofk> list;
        if (fw.ax(ZMn.gb()) != 0 && (list = this.gb) != null) {
            Iterator<? extends com.bytedance.sdk.component.Ofk.Ofk> it = list.iterator();
            while (it.hasNext()) {
                UF.gb(it.next(), 1);
                it.remove();
            }
        }
        try {
            com.bytedance.sdk.component.utils.id.gb().removeCallbacks(this);
        } catch (Exception unused) {
        }
    }
}
