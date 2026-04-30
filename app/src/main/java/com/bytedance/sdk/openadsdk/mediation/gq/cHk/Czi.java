package com.bytedance.sdk.openadsdk.mediation.gq.cHk;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.mediation.Is.ED;
import com.bytedance.sdk.openadsdk.mediation.Is.rpe;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMConst;
import com.bytedance.sdk.openadsdk.mediation.gq.Ofk.kf;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class Czi {
    private static String ax = "KEY_LOAD_SEQ_TIME";
    private static Comparator<com.bytedance.sdk.openadsdk.mediation.ax.ax> gb = null;
    private static String pFY = "KEY_LOAD_SEQ";

    public static Comparator<com.bytedance.sdk.openadsdk.mediation.ax.ax> gb() {
        Comparator<com.bytedance.sdk.openadsdk.mediation.ax.ax> comparator = gb;
        return comparator != null ? comparator : pFY();
    }

    public static Comparator<com.bytedance.sdk.openadsdk.mediation.ax.ax> pFY() {
        Comparator<com.bytedance.sdk.openadsdk.mediation.ax.ax> comparator = new Comparator<com.bytedance.sdk.openadsdk.mediation.ax.ax>() { // from class: com.bytedance.sdk.openadsdk.mediation.gq.cHk.Czi.1
            @Override // java.util.Comparator
            /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
            public int compare(com.bytedance.sdk.openadsdk.mediation.ax.ax axVar, com.bytedance.sdk.openadsdk.mediation.ax.ax axVar2) {
                if (axVar.ixo() > axVar2.ixo()) {
                    return -1;
                }
                if (axVar.ixo() < axVar2.ixo()) {
                    return 1;
                }
                if (axVar.ixo() == axVar2.ixo()) {
                    if (axVar.Wm() == 1 || axVar.we() < axVar2.we()) {
                        return -1;
                    }
                    if (axVar.we() > axVar2.we()) {
                        return 1;
                    }
                    return 0;
                }
                return 0;
            }
        };
        gb = comparator;
        return comparator;
    }

    public static String ax() {
        return UUID.randomUUID().toString();
    }

    public static void gb(List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list, Comparator<com.bytedance.sdk.openadsdk.mediation.ax.ax> comparator) {
        if (comparator == null) {
            rpe.gb(list);
        } else {
            rpe.gb(list, comparator);
        }
    }

    public static int gq() {
        long jPFY = ED.gb((String) null, com.bytedance.sdk.openadsdk.mediation.gq.gb.gb()).pFY(ax, 0L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean zGb = gb(new Date(jPFY), new Date(jCurrentTimeMillis));
        ED.gb((String) null, com.bytedance.sdk.openadsdk.mediation.gq.gb.gb()).gb(ax, jCurrentTimeMillis);
        int i = 0;
        int iPFY = ED.gb((String) null, com.bytedance.sdk.openadsdk.mediation.gq.gb.gb()).pFY(pFY, 0);
        if (zGb) {
            i = iPFY;
        }
        int i2 = i + 1;
        ED.gb((String) null, com.bytedance.sdk.openadsdk.mediation.gq.gb.gb()).gb(pFY, i2);
        return i2;
    }

    public static com.bytedance.sdk.openadsdk.mediation.gb.jK gb(String str, kf kfVar) {
        if (kfVar == null) {
            return null;
        }
        switch (kfVar.Rct()) {
            case 1:
                return new com.bytedance.sdk.openadsdk.mediation.gb.gb.gb();
            case 2:
                return new com.bytedance.sdk.openadsdk.mediation.gb.gb.gq();
            case 3:
            case 4:
                return new com.bytedance.sdk.openadsdk.mediation.gb.gb.Czi();
            case 5:
                return new com.bytedance.sdk.openadsdk.mediation.gb.gb.jK();
            case 6:
            default:
                return null;
            case 7:
                return new com.bytedance.sdk.openadsdk.mediation.gb.gb.cHk();
            case 8:
                return new com.bytedance.sdk.openadsdk.mediation.gb.gb.ax();
            case 9:
                return new com.bytedance.sdk.openadsdk.mediation.gb.gb.pFY();
            case 10:
                if (kfVar.jK() == 1) {
                    return new com.bytedance.sdk.openadsdk.mediation.gb.gb.gq();
                }
                if (kfVar.jK() == 2) {
                    return new com.bytedance.sdk.openadsdk.mediation.gb.gb.ax();
                }
                return null;
        }
    }

    public static Map<String, Object> gb(kf kfVar, com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar, Map<String, Object> map, com.bytedance.sdk.openadsdk.mediation.pFY.gq.jK jKVar, int i, int i2, boolean z, long j) {
        HashMap map2 = new HashMap();
        com.bytedance.sdk.openadsdk.mediation.gq.Ofk.gb gbVarAx = com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().ax(kfVar.pn());
        if (gbVarAx != null) {
            map2.put("tt_ad_network_config_appid", gbVarAx.gb());
            map2.put("tt_ad_network_config_appKey", gbVarAx.pFY());
        } else {
            String strPn = kfVar.pn();
            if (jKVar == null) {
                if (jKVar != null && kfVar.ED() == -4 && !TextUtils.isEmpty(strPn) && strPn.equals(null)) {
                    throw null;
                }
            } else {
                throw null;
            }
        }
        map2.put("tt_ad_origin_type", Integer.valueOf(kfVar.id()));
        map2.put("tt_ad_sub_type", Integer.valueOf(kfVar.jK()));
        if (axVar != null) {
            com.bytedance.sdk.openadsdk.mediation.pFY.jK jKVarDb = axVar.Db();
            if (jKVarDb != null) {
                map2.putAll(jKVarDb.gb());
            }
            int iFw = axVar.fw();
            int iBPf = axVar.BPf();
            if (iFw < 0) {
                iFw = 0;
            }
            if (iBPf < 0) {
                iBPf = 0;
            }
            map2.put("ad_height", Integer.valueOf(iBPf));
            map2.put("ad_width", Integer.valueOf(iFw));
            map2.put("ad_type", Integer.valueOf(axVar.ixo()));
        }
        map2.put("key_mediation_rit_req_type", Integer.valueOf(i));
        map2.put("key_mediation_rit_req_type_src", Integer.valueOf(i2));
        map2.put("key_is_from_developer_req", Boolean.valueOf(z));
        map2.put("key_requestwfb_ms", Long.valueOf(j));
        if (axVar != null) {
            map2.put(PAGMConst.KEY_MEDIATION_LINK_ID, axVar.Xia());
            map2.put(PAGMConst.KEY_MEDIATION_PRIME_RIT, axVar.kf());
            com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK jKVarGb = com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().gb(axVar.kf());
            if (jKVarGb != null) {
                map2.put(PAGMConst.KEY_MEDIATION_WATERFALL_ID, Long.valueOf(jKVarGb.fw()));
                map2.put(PAGMConst.KEY_MEDIATION_WATERFALL_VERSION, jKVarGb.bwT());
            }
        }
        String strGb = gb(axVar, kfVar);
        if (!TextUtils.isEmpty(strGb)) {
            map2.put(PAGMConst.KEY_MEDIATION_REQ_ID, strGb);
        }
        if (map != null && map.size() > 0) {
            map2.putAll(map);
        }
        return map2;
    }

    public static String gb(com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar, kf kfVar) {
        String strXia = axVar != null ? axVar.Xia() : null;
        if (kfVar == null) {
            return strXia;
        }
        return (strXia + "_") + kfVar.YM();
    }

    public static kf gb(com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar, int i, int i2) {
        kf kfVar = new kf();
        kfVar.ax(PAGMConst.ADN_NAME_PANGLE);
        kfVar.jK(axVar.kf());
        kfVar.id(0);
        kfVar.cHk("0");
        kfVar.pFY("1");
        kfVar.LQ(i);
        kfVar.Is(i2);
        kfVar.Ofk(axVar.ixo());
        kfVar.gb("%1$s%2$sAdapter");
        return kfVar;
    }

    private static boolean gb(Date date, Date date2) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(date2);
        return calendar.get(1) == calendar2.get(1) && calendar.get(2) == calendar2.get(2) && calendar.get(5) == calendar2.get(5);
    }
}
