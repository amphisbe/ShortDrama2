package com.bytedance.sdk.openadsdk.Wm.pFY;

import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.model.ixo;
import com.bytedance.sdk.openadsdk.utils.iwK;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class jK {
    private static final Map<Integer, pFY> gb = new ConcurrentHashMap();

    private static boolean ax(bwT bwt) {
        if (bwt == null) {
            return false;
        }
        String strGb = iwK.gb(bwt);
        return ((!"open_ad".equals(strGb) && !"fullscreen_interstitial_ad".equals(strGb) && !"rewarded_video".equals(strGb)) || ixo.pFY(bwt) || bwt.HMo() == 5 || bwt.HMo() == 33 || !bwT.jK(bwt) || bwt.hZZ() == null) ? false : true;
    }

    public static void gb(View view, bwT bwt, gb gbVar) {
        if (view == null || bwt == null || bwt.VRV()) {
            return;
        }
        boolean zAx = ax(bwt);
        if (ixo.pFY(bwt) && gbVar != null) {
            gbVar.gb = -1;
        }
        gb(gb(view, bwt, zAx, gbVar));
    }

    public static void pFY(Integer num) {
        gb.remove(num);
    }

    public static class gb {
        public int gb;
        public int pFY = -1;

        public gb(int i) {
            this.gb = i;
        }
    }

    public static Integer pFY(bwT bwt) {
        return Integer.valueOf((bwt.fx() + bwt.yP()).hashCode());
    }

    private static pFY gb(View view, bwT bwt, boolean z, gb gbVar) {
        if (view == null || bwt == null || bwt.yP() == null) {
            return null;
        }
        Integer numPFY = pFY(bwt);
        Map<Integer, pFY> map = gb;
        if (map.containsKey(numPFY)) {
            pFY pfy = map.get(numPFY);
            if (pfy != null) {
                pfy.gb(view);
            }
            return pfy;
        }
        pFY pfyGb = pFY.gb(z, numPFY, view, bwt, gbVar);
        map.put(numPFY, pfyGb);
        return pfyGb;
    }

    private static void gb(pFY pfy) {
        if (pfy == null) {
            return;
        }
        pfy.gb();
    }

    public static void gb(bwT bwt, int i) {
        if (bwt == null || bwt.yP() == null) {
            return;
        }
        gb(gb.get(pFY(bwt)), i);
    }

    public static void gb(pFY pfy, int i) {
        if (pfy == null) {
            return;
        }
        pfy.gb(i);
    }

    public static void gb(bwT bwt) {
        if (bwt == null || bwt.yP() == null) {
            return;
        }
        Integer numPFY = pFY(bwt);
        Map<Integer, pFY> map = gb;
        pFY pfy = map.get(numPFY);
        if (pfy != null) {
            pfy.LQ();
        }
        pFY(numPFY);
        if (map.size() <= 0) {
            Czi.gb();
        }
    }

    public static pFY gb(Integer num) {
        return gb.get(num);
    }
}
