package com.bytedance.sdk.component.adexpress.dynamic.gb;

import android.content.Context;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.CJb;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Czi;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicRootView;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ED;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Is;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.LQ;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.MW;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.OR;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Rct;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Wm;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.YM;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ZMn;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ax;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bwT;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.cHk;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.eo;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.fw;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.id;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ixo;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jK;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.kf;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.lK;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.lw;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.oD;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.pn;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.pst;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rpe;
import com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk;
import com.bytedance.sdk.component.adexpress.gq;
import com.bytedance.sdk.component.adexpress.pFY.Db;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class pFY {
    public static jK gb(Context context, DynamicRootView dynamicRootView, Ofk ofk) {
        Db renderRequest;
        if (context == null || dynamicRootView == null || ofk == null || ofk.LQ() == null) {
            return null;
        }
        switch (ofk.LQ().gb()) {
            case -1:
                return new pst(context, dynamicRootView, ofk);
            case 0:
                return new lw(context, dynamicRootView, ofk);
            case 1:
                return new Is(context, dynamicRootView, ofk);
            case 2:
                return new Czi(context, dynamicRootView, ofk);
            case 3:
                return new id(context, dynamicRootView, ofk);
            case 4:
                return new com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Db(context, dynamicRootView, ofk);
            case 5:
                return new pn(context, dynamicRootView, ofk);
            case 6:
            case 9:
            case 17:
                return new cHk(context, dynamicRootView, ofk);
            case 7:
                return new MW(context, dynamicRootView, ofk);
            case 8:
                return new fw(context, dynamicRootView, ofk);
            case 10:
                return new YM(context, dynamicRootView, ofk);
            case 11:
                return new Wm(context, dynamicRootView, ofk);
            case 12:
                return new LQ(context, dynamicRootView, ofk);
            case 13:
                return new lK(context, dynamicRootView, ofk);
            case 14:
                return new rpe(context, dynamicRootView, ofk);
            case 15:
                return gq.pFY() ? new ixo(context, dynamicRootView, ofk) : new OR(context, dynamicRootView, ofk);
            case 16:
                return new Is(context, dynamicRootView, ofk);
            case 18:
                return new bwT(context, dynamicRootView, ofk);
            case 19:
                return new ED(context, dynamicRootView, ofk);
            case 20:
                return new CJb(context, dynamicRootView, ofk);
            case 21:
                return new eo(context, dynamicRootView, ofk);
            case 22:
                return new com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Ofk(context, dynamicRootView, ofk);
            case 23:
                return new ZMn(context, dynamicRootView, ofk);
            case 24:
                return new com.bytedance.sdk.component.adexpress.dynamic.dynamicview.gq(context, dynamicRootView, ofk);
            case 25:
                return new Rct(context, dynamicRootView, ofk);
            case 26:
                return "vertical".equals(ofk.LQ().jK().eff()) ? new oD(context, dynamicRootView, ofk) : new ax(context, dynamicRootView, ofk);
            case 27:
                return new OR(context, dynamicRootView, ofk);
            case 28:
                if (!gq.pFY() || (renderRequest = dynamicRootView.getRenderRequest()) == null) {
                    return null;
                }
                return new kf(context, dynamicRootView, ofk, renderRequest.Wm());
            default:
                return null;
        }
    }
}
