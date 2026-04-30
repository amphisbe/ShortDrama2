package com.bytedance.sdk.component.adexpress.dynamic.pFY;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.dynamic.gq.Czi;
import com.smartdigimkt.x.t;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class gb {
    public static int gb(Czi czi) {
        if (czi == null) {
            return 0;
        }
        String strXia = czi.Xia();
        String strWm = czi.Wm();
        if (TextUtils.isEmpty(strWm) || TextUtils.isEmpty(strXia) || !strWm.equals(t.o1)) {
            return 0;
        }
        if (strXia.equals("shake")) {
            return 2;
        }
        if (strXia.equals("twist")) {
            return 3;
        }
        return strXia.equals("slide") ? 1 : 0;
    }
}
