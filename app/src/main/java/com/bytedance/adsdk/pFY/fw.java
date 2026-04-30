package com.bytedance.adsdk.pFY;

import android.util.Pair;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class fw {
    private boolean gb = false;
    private final Set<Object> pFY = new gb();
    private final Map<String, com.bytedance.adsdk.pFY.cHk.gq> ax = new HashMap();
    private final Comparator<Pair<String, Float>> gq = new Comparator<Pair<String, Float>>() { // from class: com.bytedance.adsdk.pFY.fw.1
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
        public int compare(Pair<String, Float> pair, Pair<String, Float> pair2) {
            float fFloatValue = ((Float) pair.second).floatValue();
            float fFloatValue2 = ((Float) pair2.second).floatValue();
            if (fFloatValue2 > fFloatValue) {
                return 1;
            }
            return fFloatValue > fFloatValue2 ? -1 : 0;
        }
    };

    public void gb(boolean z) {
        this.gb = z;
    }

    public void gb(String str, float f) {
        if (this.gb) {
            com.bytedance.adsdk.pFY.cHk.gq gqVar = this.ax.get(str);
            if (gqVar == null) {
                gqVar = new com.bytedance.adsdk.pFY.cHk.gq();
                this.ax.put(str, gqVar);
            }
            gqVar.gb(f);
            if (str.equals("__container")) {
                Iterator<Object> it = this.pFY.iterator();
                while (it.hasNext()) {
                    it.next();
                }
            }
        }
    }
}
