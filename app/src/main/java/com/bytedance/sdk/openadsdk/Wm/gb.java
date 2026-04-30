package com.bytedance.sdk.openadsdk.Wm;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.openadsdk.core.Rct;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.utils.iwK;
import java.net.URLEncoder;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class gb {
    private static int gb(int i) {
        int i2 = 2;
        if (i != 2) {
            i2 = 3;
            if (i != 3) {
                i2 = 4;
                if (i != 4) {
                    i2 = 5;
                    if (i != 5 && i != 15) {
                        return -1;
                    }
                }
            }
        }
        return i2;
    }

    public static List<String> gb(List<String> list, boolean z) {
        String strGb = Rct.gb(ZMn.gb());
        if (list == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (next.contains("{TS}") || next.contains("__TS__")) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                next = next.replace("{TS}", String.valueOf(jCurrentTimeMillis)).replace("__TS__", String.valueOf(jCurrentTimeMillis));
            }
            if ((next.contains("{UID}") || next.contains("__UID__")) && !TextUtils.isEmpty(strGb)) {
                next = next.replace("{UID}", strGb).replace("__UID__", strGb);
            }
            if (z) {
                next = gb(next);
            }
            arrayList.add(next);
        }
        return arrayList;
    }

    private static String gb(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return str.replace("[ss_random]", String.valueOf(new SecureRandom().nextLong())).replace("[ss_timestamp]", String.valueOf(System.currentTimeMillis()));
            } catch (Exception e) {
                CJb.ax("TrackAdUrlUtils", e.getMessage());
            }
        }
        return str;
    }

    public static List<String> gb(List<String> list, boolean z, bwT bwt) {
        String strGb = Rct.gb(ZMn.gb());
        if (list == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (next.contains("{TS}") || next.contains("__TS__")) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                next = next.replace("{TS}", String.valueOf(jCurrentTimeMillis)).replace("__TS__", String.valueOf(jCurrentTimeMillis));
            }
            if ((next.contains("{UID}") || next.contains("__UID__")) && !TextUtils.isEmpty(strGb)) {
                next = next.replace("{UID}", strGb).replace("__UID__", strGb);
            }
            if (next.contains("__CID__") && bwt != null && !TextUtils.isEmpty(bwt.yP())) {
                next = next.replace("__CID__", bwt.yP());
            }
            if (next.contains("__CTYPE__") && bwt != null) {
                next = next.replace("__CTYPE__", String.valueOf(gb(bwt.ZU())));
            }
            if (next.contains("__GAID__")) {
                next = next.replace("__GAID__", com.bytedance.sdk.openadsdk.BPf.gb.pFY.gb.gb().pFY());
            }
            if (next.contains("__OS__")) {
                next = next.replace("__OS__", "0");
            }
            if (next.contains("__UA1__")) {
                next = next.replace("__UA1__", URLEncoder.encode(iwK.gq()));
            }
            if (z) {
                next = gb(next);
            }
            arrayList.add(next);
        }
        return arrayList;
    }
}
