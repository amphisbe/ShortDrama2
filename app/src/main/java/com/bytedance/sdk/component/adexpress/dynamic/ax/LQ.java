package com.bytedance.sdk.component.adexpress.dynamic.ax;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class LQ {
    public static Czi gb(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jK jKVar, com.bytedance.sdk.component.adexpress.dynamic.gq.Czi czi, com.bytedance.sdk.component.adexpress.dynamic.gq.LQ lq, com.bytedance.sdk.component.adexpress.pFY.Db db) {
        String strHzY;
        String strWm;
        if (context == null || jKVar == null || czi == null) {
            return null;
        }
        strHzY = czi.HzY();
        strWm = db.Wm();
        strHzY.getClass();
        switch (strHzY) {
            case "0":
                return new jK(context, jKVar, czi);
            case "1":
                return new ax(context, jKVar, czi);
            case "2":
                return new pFY(context, jKVar, czi);
            case "5":
                return czi.QLD() == 1 ? new ZMn(context, jKVar, czi, czi.Ah()) : new YM(context, jKVar, czi);
            case "6":
            case "11":
                return new pn(context, jKVar, czi);
            case "7":
            case "14":
                return new Rct(context, jKVar, czi);
            case "8":
                return new Db(context, jKVar, czi);
            case "9":
            case "16":
                return new kf(context, jKVar, czi, strHzY, lq.gb(), lq.pFY(), lq.gq(), lq.Czi());
            case "10":
                return new gq(context, jKVar, czi);
            case "12":
                return new YM(context, jKVar, czi);
            case "13":
                return new ZMn(context, jKVar, czi);
            case "17":
            case "18":
                return new BPf(context, jKVar, czi, strHzY, lq);
            case "20":
                String str = null;
                if (com.bytedance.sdk.component.adexpress.gq.pFY()) {
                    return new Is(context, jKVar, czi, strWm + "static/lotties/glass-swipe/glass-swipe.json", "20");
                }
                if (!TextUtils.isEmpty(strWm)) {
                    str = strWm + "brush_mask.json";
                }
                return new Is(context, jKVar, czi, str, "20");
            case "22":
                if (!com.bytedance.sdk.component.adexpress.gq.pFY()) {
                    return new fw(context, jKVar, czi);
                }
                return new Is(context, jKVar, czi, strWm + "static/lotties/202327swiper-up-star/index.json", "22");
            case "23":
                if (!com.bytedance.sdk.component.adexpress.gq.pFY()) {
                    return null;
                }
                return new Is(context, jKVar, czi, strWm + "static/lotties/202327swiper-up-star/click.json", "23");
            case "24":
                String str2 = null;
                if (com.bytedance.sdk.component.adexpress.gq.pFY()) {
                    return new gb(context, jKVar, czi);
                }
                if (!TextUtils.isEmpty(strWm)) {
                    str2 = strWm + "swiper_up_star.json";
                }
                return new Is(context, jKVar, czi, str2, "24");
            case "25":
                if (com.bytedance.sdk.component.adexpress.gq.pFY()) {
                    return new Is(context, jKVar, czi, strWm + "static/lotties/gesture-slide.json", "25");
                }
                break;
            case "29":
                return new cHk(context, jKVar, czi, lq.gb(), lq.pFY(), lq.gq(), lq.Czi());
        }
        return null;
    }
}
