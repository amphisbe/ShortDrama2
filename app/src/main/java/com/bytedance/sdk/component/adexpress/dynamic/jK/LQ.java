package com.bytedance.sdk.component.adexpress.dynamic.jK;

import com.bytedance.sdk.component.adexpress.dynamic.jK.pFY;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class LQ {
    public static float gb(float f) {
        return (float) Math.ceil((f * 16.0f) / 16.0f);
    }

    public static List<pFY.gb> gb(float f, List<pFY.gb> list) {
        ArrayList<pFY.gb> arrayList = new ArrayList();
        Iterator<pFY.gb> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((pFY.gb) it.next().clone());
        }
        boolean z = true;
        int i = 0;
        int i2 = 0;
        for (pFY.gb gbVar : arrayList) {
            if (gbVar.pFY) {
                i = (int) (i + gbVar.gb);
            } else {
                i2 = (int) (i2 + gbVar.gb);
                z = false;
            }
        }
        if (!z || f <= i) {
            float f2 = i;
            float f3 = f < f2 ? f / f2 : 1.0f;
            float f4 = f > f2 ? (f - f2) / i2 : 0.0f;
            if (f4 > 1.0f) {
                ArrayList arrayList2 = new ArrayList();
                boolean z2 = false;
                for (pFY.gb gbVar2 : arrayList) {
                    if (!gbVar2.pFY) {
                        float f5 = gbVar2.ax;
                        if (f5 != 0.0f && gbVar2.gb * f4 > f5) {
                            gbVar2.gb = f5;
                            gbVar2.pFY = true;
                            z2 = true;
                        }
                    }
                    arrayList2.add(gbVar2);
                }
                if (z2) {
                    return gb(f, arrayList2);
                }
            }
            int i3 = 0;
            for (pFY.gb gbVar3 : arrayList) {
                if (gbVar3.pFY) {
                    gbVar3.gb = gb(gbVar3.gb * f3);
                } else {
                    gbVar3.gb = gb(gbVar3.gb * f4);
                }
                i3 = (int) (i3 + gbVar3.gb);
            }
            float f6 = i3;
            if (f6 < f) {
                float f7 = f - f6;
                for (int size = 0; size < arrayList.size() && f7 > 0.0f; size = (size + 1) % arrayList.size()) {
                    pFY.gb gbVar4 = (pFY.gb) arrayList.get(size);
                    if ((f < f2 && gbVar4.pFY) || (f > f2 && !gbVar4.pFY)) {
                        gbVar4.gb += 0.0625f;
                        f7 -= 0.0625f;
                    }
                }
            }
        }
        return arrayList;
    }
}
