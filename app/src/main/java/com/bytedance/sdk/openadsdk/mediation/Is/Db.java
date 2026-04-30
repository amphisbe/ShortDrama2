package com.bytedance.sdk.openadsdk.mediation.Is;

import com.bytedance.sdk.openadsdk.api.PAGMUserInfoForSegment;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class Db {
    public static com.bytedance.sdk.openadsdk.mediation.pFY.gq gb(com.bytedance.sdk.openadsdk.mediation.ax.ax axVar, boolean z) {
        if (axVar == null) {
            return null;
        }
        com.bytedance.sdk.openadsdk.mediation.pFY.gq gqVar = new com.bytedance.sdk.openadsdk.mediation.pFY.gq();
        gqVar.gb(axVar.Wm());
        gqVar.gb(axVar.BPf());
        gqVar.pFY(axVar.CJb());
        gqVar.ax(axVar.lw());
        gqVar.jK(axVar.pn());
        if (z) {
            if (gb() || !(axVar.UF() || axVar.Lb() || axVar.Dy())) {
                gqVar.gq(axVar.nU());
            } else {
                gqVar.gq("-3");
            }
        } else if (pFY() || !axVar.UF()) {
            gqVar.gq(axVar.vA());
        } else {
            gqVar.gq("-3");
        }
        gqVar.Czi(axVar.sNp());
        gqVar.pFY(axVar.QLD());
        gqVar.cHk(axVar.Db());
        gqVar.Ofk(axVar.lm());
        gqVar.id(axVar.fOT());
        gqVar.LQ(axVar.yF());
        return gqVar;
    }

    private static boolean pFY() {
        return com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().Xia();
    }

    private static boolean gb() {
        return com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().vA();
    }

    public static String gb(com.bytedance.sdk.openadsdk.mediation.ax.ax axVar) {
        Map<String, Object> mapZMn;
        if (axVar == null || (mapZMn = axVar.ZMn()) == null) {
            return null;
        }
        Object obj = mapZMn.get("waterfall_abtest");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public static boolean gb(List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list, List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list2, List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list3, com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar, boolean z, AtomicBoolean atomicBoolean, String str, int i, List<com.bytedance.sdk.openadsdk.mediation.gq.Ofk.kf> list4, String str2) {
        com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb(list, list2, list3, axVar, str2);
        if (!z && !atomicBoolean.get()) {
            if (list.size() > 0) {
                for (com.bytedance.sdk.openadsdk.mediation.ax.ax axVar2 : list) {
                    if (axVar2 != null) {
                        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.pFY(str, axVar2.lw()) + "isReady-》advertisement type：" + com.bytedance.sdk.openadsdk.mediation.ax.gb.gb(axVar2.Wm()) + ",are you ready？isReady()：" + axVar2.YM(str));
                        if (axVar2.YM(str) && !axVar2.kf()) {
                            return true;
                        }
                    }
                }
            }
            if (list3 != null && list3.size() > 0) {
                for (com.bytedance.sdk.openadsdk.mediation.ax.ax axVar3 : list3) {
                    if (axVar3 != null) {
                        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.pFY(str, axVar3.lw()) + "isReady-》advertisement type：" + com.bytedance.sdk.openadsdk.mediation.ax.gb.gb(axVar3.Wm()) + ",are you ready？isReady()：" + axVar3.YM(str));
                        if (axVar3.YM(str) && !axVar3.kf()) {
                            return true;
                        }
                    }
                }
            }
            if (list2 != null && list2.size() > 0) {
                for (com.bytedance.sdk.openadsdk.mediation.ax.ax axVar4 : list2) {
                    if (axVar4 != null) {
                        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.pFY(str, axVar4.lw()) + "isReady--->biding-->advertisement type：" + com.bytedance.sdk.openadsdk.mediation.ax.gb.gb(axVar4.Wm()) + ",are you ready？isReady()：" + axVar4.YM(str));
                        if (axVar4.YM(str) && !axVar4.kf()) {
                            return true;
                        }
                    }
                }
            }
            if (list4 != null && list4.size() > 0) {
                for (com.bytedance.sdk.openadsdk.mediation.gq.Ofk.kf kfVar : list4) {
                    String strYM = kfVar.YM();
                    if (kfVar.fw() && com.bytedance.sdk.openadsdk.mediation.gq.gq.gb.gb.gb().gq(str, strYM, i) && com.bytedance.sdk.openadsdk.mediation.gq.gq.gb.gb.gb().gb(strYM, axVar, false) == 3) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
