package com.bytedance.sdk.openadsdk.mediation.Ofk;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMConst;
import com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Is;
import com.bytedance.sdk.openadsdk.mediation.gq.Ofk.id;
import com.bytedance.sdk.openadsdk.mediation.gq.Ofk.kf;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class cHk {
    private static int ax;
    private static int gb;
    private static int pFY;

    public static void gb(com.bytedance.sdk.openadsdk.mediation.ax.ax axVar, com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar2, int i, String str, int i2, int i3, String str2) {
        com.bytedance.sdk.openadsdk.mediation.gq.Is.gq gqVarAx;
        com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK jKVarGb;
        ax axVarPFY = ax.pFY();
        axVarPFY.gb("media_reward_verify").gb("adn_preload", Integer.valueOf((axVar == null || !axVar.LQ()) ? 0 : 1)).gb("reason", Integer.valueOf(i2)).gb("play_again", Integer.valueOf(i));
        if (i3 != 0 && i3 != 20000) {
            axVarPFY.ax(i3).Is(str2);
        }
        HashMap map = new HashMap();
        if (axVar2 != null && (gqVarAx = com.bytedance.sdk.openadsdk.mediation.gq.gb.ax()) != null && (jKVarGb = gqVarAx.gb(axVar2.kf())) != null) {
            map.put("reward_callback_type", Integer.valueOf(jKVarGb.nU()));
            map.put("reward_start_time", Integer.valueOf(jKVarGb.MW()));
        }
        if (str != null) {
            axVarPFY.gb("sub_adn_name", str);
        }
        gb(axVarPFY, axVar2, (kf) null, axVar, map);
        pFY.gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), axVarPFY, map);
    }

    public static void pFY(com.bytedance.sdk.openadsdk.mediation.ax.ax axVar, com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar2, int i, String str, boolean z) {
        pFY(axVar, axVar2, i, str, null, z);
    }

    public static void pFY(com.bytedance.sdk.openadsdk.mediation.ax.ax axVar, com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar2, int i, String str, String str2, boolean z) {
        ax axVarPFY = ax.pFY();
        axVarPFY.gb("media_click_listen").gb("adn_preload", Integer.valueOf((axVar == null || !axVar.LQ()) ? 0 : 1)).gb("play_again", Integer.valueOf(i)).gb("is_repeat", Integer.valueOf(z ? 1 : 0));
        gb(axVar2, axVarPFY);
        if (str != null) {
            axVarPFY.gb("sub_adn_name", str);
        }
        if (!TextUtils.isEmpty(str2)) {
            axVarPFY.gb("callstack_message", str2);
        }
        HashMap map = new HashMap();
        gb(axVarPFY, axVar2, (kf) null, axVar, map);
        pFY.gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), axVarPFY, map);
    }

    private static void pFY(ax axVar) {
        axVar.gb("block_pacing", "-1");
        axVar.gb("waterfall_show_rule_id", "-1");
        axVar.gb("block_show_count", "-1");
    }

    public static void gb(com.bytedance.sdk.openadsdk.mediation.ax.ax axVar, com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar2, int i, String str, boolean z) {
        gb(axVar, axVar2, i, str, (String) null, z);
    }

    public static void gb(com.bytedance.sdk.openadsdk.mediation.ax.ax axVar, com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar2, int i, String str, String str2, boolean z) {
        ax axVarPFY = ax.pFY();
        axVarPFY.gb("media_show_listen").gb("adn_preload", Integer.valueOf((axVar == null || !axVar.LQ()) ? 0 : 1)).gb("play_again", Integer.valueOf(i)).gb("is_repeat", Integer.valueOf(z ? 1 : 0));
        gb(axVar2, axVarPFY);
        if (axVar != null) {
            axVarPFY.gb("sub_adn_name", axVar.OR());
        }
        if (!TextUtils.isEmpty(str2)) {
            axVarPFY.gb("callstack_message", str2);
        }
        HashMap map = new HashMap();
        if (axVar != null && axVar.pst() != null) {
            map.put("media_more_info", axVar.pst());
        }
        if (axVar2 != null && axVar2.lw() != null) {
            Map<String, String> mapLw = axVar2.lw();
            JSONObject jSONObject = new JSONObject();
            if (mapLw != null) {
                try {
                    for (Map.Entry<String, String> entry : mapLw.entrySet()) {
                        jSONObject.put(entry.getKey(), entry.getValue());
                    }
                } catch (JSONException unused) {
                }
            }
            map.put("custom_info", jSONObject);
        }
        gb(axVarPFY, axVar2, (kf) null, axVar, map);
        pFY.gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), axVarPFY, map);
    }

    public static void pFY(kf kfVar, com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar, int i, int i2) {
        ax axVarPFY = ax.pFY();
        axVarPFY.gb("adapter_request_fail").gb(0L).cHk((String) null).ax(-99999).Is("adapter create fail !").gb("mediationrit_req_type", Integer.valueOf(i)).gb("mediationrit_req_type_src", Integer.valueOf(i2));
        HashMap map = new HashMap();
        gb(axVarPFY, axVar, kfVar, (com.bytedance.sdk.openadsdk.mediation.ax.ax) null, map);
        pFY.gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), axVarPFY, map);
    }

    public static void pFY(long j) {
        ax axVarPFY = ax.pFY();
        axVarPFY.gb("sdk_backstage").gb(j);
        HashMap map = new HashMap();
        com.bytedance.sdk.openadsdk.mediation.LQ.pFY.gb.cHk().ax(map);
        pFY.gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), axVarPFY, map);
    }

    public static void pFY(com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar, String str) {
        ax axVarPFY = ax.pFY();
        axVarPFY.gb("media_will_show").gb("waterfall_abtest", str);
        gb(axVar, axVarPFY);
        HashMap map = new HashMap();
        gb(axVarPFY, axVar, (kf) null, (com.bytedance.sdk.openadsdk.mediation.ax.ax) null, map);
        pFY.gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), axVarPFY, map);
    }

    public static void gb(com.bytedance.sdk.openadsdk.mediation.ax.ax axVar, com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar2, boolean z) {
        com.bytedance.sdk.openadsdk.mediation.LQ.pFY.gb.cHk().gb(axVar, axVar2);
        ax axVarPFY = ax.pFY();
        axVarPFY.gb("media_show").gb("adn_preload", Integer.valueOf((axVar == null || !axVar.LQ()) ? 0 : 1)).gb("is_repeat", Integer.valueOf(z ? 1 : 0));
        gb(axVar2, axVarPFY);
        HashMap map = new HashMap();
        gb(axVarPFY, axVar2, (kf) null, axVar, map);
        pFY.gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), axVarPFY, map);
    }

    public static void gb(List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list, List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list2, List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list3, com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar, String str) {
        boolean zYM;
        ArrayList<com.bytedance.sdk.openadsdk.mediation.ax.ax> arrayList = new ArrayList();
        if (list != null && list.size() > 0) {
            arrayList.addAll(list);
        }
        if (list2 != null && list2.size() > 0) {
            arrayList.addAll(list2);
        }
        if (list3 != null && list3.size() > 0) {
            arrayList.addAll(list3);
        }
        int i = 0;
        com.bytedance.sdk.openadsdk.mediation.ax.ax axVar2 = arrayList.size() > 0 ? (com.bytedance.sdk.openadsdk.mediation.ax.ax) arrayList.get(0) : null;
        ax axVarPFY = ax.pFY();
        axVarPFY.gb("media_show_is_ready").gb("waterfall_abtest", str);
        try {
            JSONArray jSONArray = new JSONArray();
            loop0: while (true) {
                zYM = false;
                for (com.bytedance.sdk.openadsdk.mediation.ax.ax axVar3 : arrayList) {
                    if (axVar3 != null) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("adn", axVar3.BPf());
                        jSONObject.put("type", com.bytedance.sdk.openadsdk.mediation.ax.gb.gb(axVar3.cP(), axVar3.Is()));
                        jSONObject.put("adnSlotId", axVar3.lw());
                        jSONObject.put("loadSort", axVar3.td());
                        jSONObject.put("showSort", axVar3.we());
                        if (axVar != null) {
                            jSONObject.put("isReady", axVar3.YM(axVar.kf()) ? 1 : 0);
                        }
                        jSONObject.put("hasShown", axVar3.kf() ? 1 : 0);
                        if (axVar3.Ah()) {
                            jSONObject.put("is_video_cache_success", axVar3.sF() ? 1 : 0);
                        }
                        jSONObject.put("mediationrit_req_type", axVar3.cHk(axVar != null ? axVar.Xia() : null));
                        jSONObject.put("mediationrit_req_type_src", axVar3.Czi(axVar != null ? axVar.Xia() : null));
                        jSONArray.put(jSONObject);
                        if (!zYM && axVar != null) {
                            if (axVar.ixo() == 5) {
                                zYM = axVar3.YM(axVar.kf());
                            } else if (!axVar3.YM(axVar.kf()) || axVar3.kf()) {
                                break;
                            } else {
                                zYM = true;
                            }
                        }
                    }
                }
            }
            if (!zYM) {
                i = -1;
            }
            axVarPFY.ax(i);
            axVarPFY.Is(jSONArray.toString());
        } catch (JSONException unused) {
        }
        HashMap map = new HashMap();
        gb(axVarPFY, axVar, (kf) null, axVar2, map);
        pFY.gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), axVarPFY, map);
    }

    public static void gb(List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list, com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar) {
        com.bytedance.sdk.openadsdk.mediation.ax.ax axVar2 = (list == null || list.size() <= 0) ? null : list.get(0);
        ax axVarPFY = ax.pFY();
        axVarPFY.gb("media_show_fail");
        axVarPFY.ax(40052);
        gb(axVar, axVarPFY);
        if (axVar2 != null) {
            try {
                JSONArray jSONArray = new JSONArray();
                for (com.bytedance.sdk.openadsdk.mediation.ax.ax axVar3 : list) {
                    if (axVar3 != null) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("adn", axVar3.BPf());
                        jSONObject.put("type", com.bytedance.sdk.openadsdk.mediation.ax.gb.gb(axVar3.cP(), axVar3.Is()));
                        jSONObject.put("adnSlotId", axVar3.lw());
                        jSONObject.put("loadSort", axVar3.td());
                        jSONObject.put("showSort", axVar3.we());
                        if (axVar != null) {
                            jSONObject.put("isReady", axVar3.YM(axVar.kf()) ? 1 : 0);
                        }
                        jSONObject.put("hasShown", axVar3.kf() ? 1 : 0);
                        jSONArray.put(jSONObject);
                    }
                }
                axVarPFY.Is(jSONArray.toString());
            } catch (JSONException unused) {
            }
        }
        HashMap map = new HashMap();
        gb(axVarPFY, axVar, (kf) null, axVar2, map);
        axVarPFY.gb("is_video_cache_success", 0);
        pFY.gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), axVarPFY, map);
    }

    public static void gb(com.bytedance.sdk.openadsdk.mediation.ax.ax axVar, com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar2, long j, boolean z, boolean z2, boolean z3) {
        if (axVar == null) {
            return;
        }
        ax axVarPFY = ax.pFY();
        axVarPFY.gb("media_trigger_show_method").gb("is_real_show", Boolean.valueOf(z)).gb("interval_time", Long.valueOf(j)).gb("is_ready", Boolean.valueOf(z2)).gb("has_show", Boolean.valueOf(z3));
        gb(axVar2, axVarPFY);
        gb(axVarPFY, axVar2, (kf) null, axVar, (Map<String, Object>) null);
        pFY.gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), axVarPFY, null);
    }

    public static void gb(kf kfVar, com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar, String str, boolean z, int i, int i2, int i3, int i4, com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar, long j) {
        ax axVarPFY = ax.pFY();
        if ((gbVar instanceof com.bytedance.sdk.openadsdk.mediation.pFY.pFY.gq) || (gbVar instanceof com.bytedance.sdk.openadsdk.mediation.pFY.pFY.pFY) || (gbVar instanceof com.bytedance.sdk.openadsdk.mediation.pFY.pFY.gb) || (gbVar instanceof com.bytedance.sdk.openadsdk.mediation.pFY.pFY.ax)) {
            axVarPFY.ax(gbVar.gb).Is(gbVar.pFY);
        }
        axVarPFY.gb("media_request").cHk(str).gb("ad_count", Integer.valueOf(axVar != null ? axVar.eo() : 0)).gb("adn_count", Integer.valueOf(i2)).gb("mediationrit_req_type", Integer.valueOf(i3)).gb("mediationrit_req_type_src", Integer.valueOf(i4)).gb(PAGMConst.KEY_MEDIATION_REQ_TYPE, Integer.valueOf(!z ? 1 : 0)).gb("media_req_type", Integer.valueOf(i));
        gb(axVar, axVarPFY);
        HashMap map = new HashMap();
        if (axVar.ixo() == 1) {
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("width", axVar.fw());
                jSONObject.put("height", axVar.BPf());
            } catch (JSONException unused) {
            }
            jSONArray.put(jSONObject);
            axVarPFY.gb("publisher_accepted_size", jSONArray.toString());
            axVarPFY.gb("adn_accepted_size", com.bytedance.sdk.openadsdk.mediation.gb.gb.gb().gb(axVar, com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), kfVar).toString());
        }
        if (j != -1) {
            map.put("start_time", Long.valueOf(SystemClock.elapsedRealtime() - j));
        }
        gb(axVarPFY, axVar, kfVar, (com.bytedance.sdk.openadsdk.mediation.ax.ax) null, map);
        pFY.gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), axVarPFY, map);
    }

    public static void gb(kf kfVar, com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar, com.bytedance.sdk.openadsdk.mediation.ax.ax axVar2, int i, String str) {
        ax axVarPFY = ax.pFY();
        ax axVarGb = axVarPFY.gb("bidding_info_invalid").ax(i).Is(str).gb("ad_count", Integer.valueOf(axVar != null ? axVar.eo() : 0));
        com.bytedance.sdk.openadsdk.mediation.gq.Is.ax.gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.ax());
        axVarGb.gb("grouping_params", com.bytedance.sdk.openadsdk.mediation.gq.Is.ax.ax()).gb("log_source", 2);
        HashMap map = new HashMap();
        gb(axVarPFY, axVar, kfVar, axVar2, map);
        pFY.gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), axVarPFY, map);
    }

    public static void gb(com.bytedance.sdk.openadsdk.mediation.ax.ax axVar, int i, String str, long j, com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar2, int i2, int i3, int i4, String str2, long j2, String str3) {
        int i5 = (axVar == null || !axVar.LQ()) ? 0 : 1;
        ax axVarPFY = ax.pFY();
        axVarPFY.gb("media_fill").gb(j).ax(i).Is(str).gb("adn_count", Integer.valueOf(i2)).gb("adn_preload", Integer.valueOf(i5)).gb("ad_count", Integer.valueOf(i3));
        axVarPFY.gb("fill_type", Integer.valueOf(i4));
        gb(axVar2, axVarPFY);
        if (axVar != null) {
            axVarPFY.gb("sub_adn_name", axVar.OR());
        }
        HashMap map = new HashMap();
        if (j2 != -1) {
            map.put("end_time", Long.valueOf(j2));
        }
        if (axVar != null && axVar.pst() != null) {
            map.put("media_more_info", axVar.pst());
        }
        map.put("source_link_id", str3);
        if (com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().Bn() && axVar != null && 5 == axVar.cP()) {
            axVarPFY.gb("ex_info", Czi.gb().gb(axVar));
        }
        gb(axVarPFY, axVar2, (kf) null, axVar, map);
        pFY.gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), axVarPFY, map);
    }

    public static void gb(com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar, com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar, kf kfVar, int i, int i2, int i3, String str, long j, String str2, String str3, String str4) {
        ax axVarPFY = ax.pFY();
        if (gbVar instanceof com.bytedance.sdk.openadsdk.mediation.pFY.pFY.gq) {
            com.bytedance.sdk.openadsdk.mediation.pFY.pFY.gq gqVar = (com.bytedance.sdk.openadsdk.mediation.pFY.pFY.gq) gbVar;
            axVarPFY.ax(gbVar.gb).Is(gbVar.pFY);
            axVarPFY.gb("block_pacing", gqVar.ax());
            axVarPFY.gb("adn_rit_show_rule_id", gqVar.gq());
        } else if (gbVar instanceof com.bytedance.sdk.openadsdk.mediation.pFY.pFY.pFY) {
            com.bytedance.sdk.openadsdk.mediation.pFY.pFY.pFY pfy = (com.bytedance.sdk.openadsdk.mediation.pFY.pFY.pFY) gbVar;
            axVarPFY.ax(gbVar.gb).Is(gbVar.pFY);
            axVarPFY.gb("block_show_count", pfy.ax());
            axVarPFY.gb("adn_rit_show_rule_id", pfy.gq());
        } else if (!(gbVar instanceof com.bytedance.sdk.openadsdk.mediation.pFY.pFY.gb) && !(gbVar instanceof com.bytedance.sdk.openadsdk.mediation.pFY.pFY.ax)) {
            axVarPFY.ax(gbVar != null ? gbVar.ax : -1).Is(gbVar != null ? gbVar.gq : "unknown error");
            gb(axVarPFY);
        } else {
            axVarPFY.YM = gbVar.gb;
            axVarPFY.Db = gbVar.pFY;
            gb(axVarPFY);
        }
        axVarPFY.gb("media_fill_fail").gb(j).cHk(str).gb("adn_count", Integer.valueOf(i)).gb("adn_preload", 0).gb("mediationrit_req_type", Integer.valueOf(i2)).gb("mediationrit_req_type_src", Integer.valueOf(i3));
        gb(axVar, axVarPFY);
        HashMap map = new HashMap();
        gb(axVarPFY, axVar, kfVar, (com.bytedance.sdk.openadsdk.mediation.ax.ax) null, map);
        if (!TextUtils.isEmpty(str2)) {
            axVarPFY.id(str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            axVarPFY.gb("level_tag", str3);
        }
        if (str4 != null) {
            axVarPFY.gb("sub_adn_name", str4);
        }
        pFY.gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), axVarPFY, map);
    }

    private static void gb(ax axVar) {
        axVar.gb("block_pacing", "-1");
        axVar.gb("rit_adn_show_rule_id", "-1");
        axVar.gb("block_show_count", "-1");
    }

    public static void gb(com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar, com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar, kf kfVar, int i, int i2, int i3, String str, long j) {
        ax axVarPFY = ax.pFY();
        axVarPFY.gb("bidding_adm_load_fail").gb(j).cHk(str).ax(gbVar != null ? gbVar.ax : -1).Is(gbVar != null ? gbVar.gq : "unknown error").gb("adn_count", Integer.valueOf(i)).gb("adn_preload", 0).gb("mediationrit_req_type", Integer.valueOf(i2)).gb("mediationrit_req_type_src", Integer.valueOf(i3));
        if (gbVar instanceof com.bytedance.sdk.openadsdk.mediation.pFY.pFY.gb) {
            axVarPFY.YM = gbVar.gb;
            axVarPFY.Db = gbVar.pFY;
        }
        HashMap map = new HashMap();
        gb(axVarPFY, axVar, kfVar, (com.bytedance.sdk.openadsdk.mediation.ax.ax) null, map);
        pFY.gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), axVarPFY, map);
    }

    public static void gb(@Nullable com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar, com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar, String str, String str2, long j, boolean z) {
        int i = gbVar.gb > 0 ? z ? 2 : 3 : !z ? 1 : 0;
        ax axVarPFY = ax.pFY();
        axVarPFY.gb("total_load_fail").gb(j).gb("waterfall_abtest", str).gb(PAGMConst.KEY_MEDIATION_REQ_TYPE, Integer.valueOf(i)).gb("server_bidding_extra", str2);
        gb(axVar, axVarPFY);
        int i2 = gbVar.gb;
        if (i2 == 10003) {
            axVarPFY.ax(10010).Is("Ad load timeout!");
            pFY(axVarPFY);
        } else if (gbVar instanceof com.bytedance.sdk.openadsdk.mediation.pFY.pFY.gq) {
            com.bytedance.sdk.openadsdk.mediation.pFY.pFY.gq gqVar = (com.bytedance.sdk.openadsdk.mediation.pFY.pFY.gq) gbVar;
            axVarPFY.ax(i2).Is(gbVar.pFY);
            axVarPFY.gb("block_pacing", gqVar.ax());
            axVarPFY.gb("waterfall_show_rule_id", gqVar.gq());
        } else if (gbVar instanceof com.bytedance.sdk.openadsdk.mediation.pFY.pFY.pFY) {
            com.bytedance.sdk.openadsdk.mediation.pFY.pFY.pFY pfy = (com.bytedance.sdk.openadsdk.mediation.pFY.pFY.pFY) gbVar;
            axVarPFY.ax(i2).Is(gbVar.pFY);
            axVarPFY.gb("block_show_count", pfy.ax());
            axVarPFY.gb("waterfall_show_rule_id", pfy.gq());
        } else if (gbVar instanceof com.bytedance.sdk.openadsdk.mediation.pFY.pFY.gb) {
            axVarPFY.ax(i2).Is(gbVar.pFY);
            pFY(axVarPFY);
        } else {
            axVarPFY.ax(10086).Is("Ad load fail all loadsorts! ");
            pFY(axVarPFY);
        }
        HashMap map = new HashMap();
        axVarPFY.gb("ad_count", Integer.valueOf(axVar != null ? axVar.eo() : 0));
        gb(axVarPFY, axVar, (kf) null, (com.bytedance.sdk.openadsdk.mediation.ax.ax) null, map);
        pFY.gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), axVarPFY, map);
    }

    public static void gb(kf kfVar, com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar, int i, int i2) {
        ax axVarPFY = ax.pFY();
        axVarPFY.gb("adapter_request").gb("mediationrit_req_type", Integer.valueOf(i)).gb("mediationrit_req_type_src", Integer.valueOf(i2));
        HashMap map = new HashMap();
        gb(axVarPFY, axVar, kfVar, (com.bytedance.sdk.openadsdk.mediation.ax.ax) null, map);
        pFY.gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), axVarPFY, map);
    }

    public static void gb(com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar, String str, boolean z, String str2, int i) {
        String strGb;
        if (i > 0) {
            strGb = com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(i);
        } else {
            strGb = "";
            i = 0;
        }
        int i2 = i != 0 ? z ? 2 : 3 : !z ? 1 : 0;
        ax axVarPFY = ax.pFY();
        axVarPFY.gb("mediation_request").gb("waterfall_abtest", str).gb("server_bidding_extra", str2).gb(PAGMConst.KEY_MEDIATION_REQ_TYPE, Integer.valueOf(i2)).gb("ad_count", Integer.valueOf(axVar != null ? axVar.eo() : 0)).ax(i).Is(strGb);
        gb(axVar, axVarPFY);
        HashMap map = new HashMap();
        if (axVar.ixo() == 1) {
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("width", axVar.fw());
                jSONObject.put("height", axVar.BPf());
            } catch (JSONException unused) {
            }
            jSONArray.put(jSONObject);
            axVarPFY.gb("publisher_accepted_size", jSONArray.toString());
        }
        if (axVar.iwK() == 5) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("parallel_num", com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.pFY.gb().ax());
                jSONObject2.put("interval", com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.pFY.gb().gq());
                jSONObject2.put("primerit_list", com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.pFY.gb().pFY());
                map.put("preload_info", jSONObject2);
            } catch (JSONException unused2) {
            }
        }
        if (axVar.ixo() == 3) {
            com.bytedance.sdk.openadsdk.mediation.LQ.pFY.gb.cHk().gb(map);
        }
        gb(axVarPFY, axVar, (kf) null, (com.bytedance.sdk.openadsdk.mediation.ax.ax) null, map);
        pFY.gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), axVarPFY, map);
    }

    private static void gb(com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar, @NonNull ax axVar2) {
        if (axVar != null) {
            axVar2.gb(axVar.Dy());
            axVar2.pn(String.valueOf(axVar.HzY()));
            axVar2.kf(String.valueOf(axVar.jnv()));
            axVar2.YM(axVar.QLD());
        }
    }

    public static void gb(com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar, com.bytedance.sdk.openadsdk.mediation.ax.ax axVar2, long j, int i, int i2, int i3, String str, int i4, boolean z) {
        ax axVarPFY = ax.pFY();
        axVarPFY.gb("mediation_request_end").gb(j).gb("waterfall_abtest", str).gb("ad_count", Integer.valueOf(i4)).gb(PAGMConst.KEY_MEDIATION_REQ_TYPE, Integer.valueOf(!z ? 1 : 0)).ax(i3);
        gb(axVar, axVarPFY);
        HashMap map = new HashMap();
        gb(axVarPFY, axVar, (kf) null, axVar2, map);
        map.put("requested_adn_count", Integer.valueOf(i));
        map.put("requested_level_count", Integer.valueOf(i2));
        pFY.gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), axVarPFY, map);
    }

    public static void gb(com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar, com.bytedance.sdk.openadsdk.mediation.ax.ax axVar2, long j, String str) {
        ax axVarPFY = ax.pFY();
        axVarPFY.gb("mediation_video_cached").gb(j).gb("waterfall_abtest", str);
        HashMap map = new HashMap();
        gb(axVarPFY, axVar, (kf) null, axVar2, map);
        pFY.gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), axVarPFY, map);
    }

    public static void gb(com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar, com.bytedance.sdk.openadsdk.mediation.ax.ax axVar2, kf kfVar) {
        ax axVarPFY = ax.pFY();
        axVarPFY.gb("media_cache_success");
        HashMap map = new HashMap();
        gb(axVarPFY, axVar, kfVar, axVar2, map);
        pFY.gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), axVarPFY, map);
    }

    public static void gb(com.bytedance.sdk.openadsdk.mediation.ax.ax axVar, com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar2, com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK jKVar, long j, String str, boolean z, int i) {
        ax axVarPFY = ax.pFY();
        axVarPFY.gb("mediation_fill").gb(j).gb("waterfall_abtest", jKVar != null ? jKVar.UF() : null).gb("server_bidding_extra", str).gb(PAGMConst.KEY_MEDIATION_REQ_TYPE, Integer.valueOf(!z ? 1 : 0)).gb("ad_count", Integer.valueOf(i)).ax(0).Is("");
        gb(axVar2, axVarPFY);
        HashMap map = new HashMap();
        if (axVar2 != null && axVar2.ixo() == 3) {
            com.bytedance.sdk.openadsdk.mediation.LQ.pFY.gb.cHk().pFY(map);
        }
        gb(axVarPFY, axVar2, (kf) null, axVar, map);
        pFY.gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), axVarPFY, map);
    }

    public static void gb(com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar, int i) {
        ax axVarPFY = ax.pFY();
        axVarPFY.gb("get_config_error").ax(i);
        HashMap map = new HashMap();
        gb(axVarPFY, axVar, (kf) null, (com.bytedance.sdk.openadsdk.mediation.ax.ax) null, map);
        pFY.gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), axVarPFY, map);
    }

    public static void gb(boolean z) {
        ax axVarPFY = ax.pFY();
        axVarPFY.gb("get_config_start").gb("reason", Integer.valueOf(z ? com.bytedance.sdk.openadsdk.mediation.LQ.pFY.gb.cHk().pst().jK("is_config_from_assert") ? 2 : 1 : 0));
        pFY.gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), axVarPFY, null);
    }

    public static void gb(long j) {
        String str;
        ax axVarPFY = ax.pFY();
        axVarPFY.gb("sdk_init").ax(j);
        try {
            Class.forName("com.unity3d.player.UnityPlayer");
            str = "unity_pure";
            try {
                Class.forName("com.bytedance.ad.sdk.mediation.AdManager");
                str = "unity";
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            str = null;
        }
        if (str != null) {
            axVarPFY.gb("develop_type", str);
        }
        pFY.gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), axVarPFY, null);
    }

    public static void gb(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ax axVarPFY = ax.pFY();
        axVarPFY.gb("callstack_dynamic");
        axVarPFY.gb("callstack_message", str);
        axVarPFY.gb("callstack_report_time", 1);
        pFY.gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), axVarPFY, null);
    }

    public static void gb(com.bytedance.sdk.openadsdk.mediation.ax.ax axVar, com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar2, String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ax axVarPFY = ax.pFY();
        axVarPFY.gb("callstack_static").gb("callstack_message", str).gb("callstack_report_time", Integer.valueOf(i));
        HashMap map = new HashMap();
        gb(axVarPFY, axVar2, (kf) null, axVar, map);
        pFY.gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), axVarPFY, map);
    }

    public static void gb(long j, int i, int i2, long j2, long j3, long j4, long j5) {
        ax axVarPFY = ax.pFY();
        axVarPFY.gb("sdk_init_end");
        axVarPFY.gb(j);
        axVarPFY.ax(j2);
        axVarPFY.gb("adn_count", Integer.valueOf(i));
        HashMap map = new HashMap();
        map.put("is_from_local_config", Integer.valueOf(i2));
        map.put("adapter_version_list", com.bytedance.sdk.openadsdk.mediation.gb.gb.gb().ax());
        JSONArray jSONArray = new JSONArray();
        Map<String, com.bytedance.sdk.openadsdk.mediation.gq.Ofk.gb> mapNU = com.bytedance.sdk.openadsdk.mediation.LQ.gq.gb.oD().nU();
        if (mapNU != null) {
            for (String str : mapNU.keySet()) {
                com.bytedance.sdk.openadsdk.mediation.gq.Ofk.gb gbVar = mapNU.get(str);
                if (gbVar != null && gbVar.jK()) {
                    jSONArray.put(str);
                }
            }
        }
        map.put("no_initialize_list", jSONArray);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("msdk_init_duration", j3);
            jSONObject.put("config_load_duration", j4);
            jSONObject.put("adn_init_duration", j5);
        } catch (JSONException unused) {
        }
        map.put("init_time", jSONObject);
        pFY.gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), axVarPFY, map);
    }

    public static void gb(int i, int i2, long j, boolean z, boolean z2, JSONObject jSONObject, long j2, int i3, boolean z3) {
        ax axVarPFY = ax.pFY();
        axVarPFY.Czi(i3).gb(j).gb("get_config_final").Ofk(i2).gb("reason", Integer.valueOf(z2 ? z ? z3 ? 2 : 1 : 0 : z ? z3 ? 5 : 4 : 3)).gb("reason", Integer.valueOf(!z2 ? 1 : 0));
        HashMap map = new HashMap();
        map.put("old_result", Integer.valueOf(i));
        com.bytedance.sdk.openadsdk.mediation.gq.Is.pFY.gb().gb(jSONObject, map);
        map.put("config_size", Long.valueOf(j2));
        pFY.gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), axVarPFY, map);
    }

    public static void gb(com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar, kf kfVar, long j, int i, int i2, String str, String str2) {
        ax axVarPFY = ax.pFY();
        axVarPFY.gb("get_adn_token").gb(j).Czi(i).ax(i2).Is(str).cHk(str2);
        HashMap map = new HashMap();
        gb(axVarPFY, axVar, kfVar, (com.bytedance.sdk.openadsdk.mediation.ax.ax) null, map);
        pFY.gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), axVarPFY, map);
    }

    public static void gb(com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar, String str) {
        ax axVarPFY = ax.pFY();
        axVarPFY.gb("start_bidding_request").gb(2).gb("waterfall_abtest", str).gb("ad_count", Integer.valueOf(axVar != null ? axVar.eo() : 0));
        HashMap map = new HashMap();
        gb(axVarPFY, axVar, (kf) null, (com.bytedance.sdk.openadsdk.mediation.ax.ax) null, map);
        pFY.gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), axVarPFY, map);
    }

    public static void gb(com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar, long j, com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar, boolean z, boolean z2, long j2) {
        ax axVarPFY = ax.pFY();
        axVarPFY.gb("bidding_response_timeout_result").ax(gbVar == null ? 0 : gbVar.gb).Is(gbVar == null ? "" : gbVar.pFY).gb(2);
        HashMap map = new HashMap();
        map.put("success", Integer.valueOf(z ? 1 : 0));
        map.put("is_timeout", Integer.valueOf(z2 ? 1 : 0));
        map.put("sb_fetch_timeout", Long.valueOf(j2));
        map.put("ex_duration", Long.valueOf(j));
        gb(axVarPFY, axVar, (kf) null, (com.bytedance.sdk.openadsdk.mediation.ax.ax) null, map);
        pFY.gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), axVarPFY, map);
    }

    public static void gb(com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar, int i, long j, String str, String str2, int i2, com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar, int i3, List<Is> list, id idVar) {
        ax axVarPFY = ax.pFY();
        axVarPFY.gb("return_bidding_result").gb(j).Czi(i).ax(gbVar == null ? 0 : gbVar.gb).Is(gbVar == null ? "" : gbVar.pFY).gb(2).gb("fill_type", Integer.valueOf(i2)).gb("waterfall_abtest", str).gb("server_bidding_extra", str2).gb("ad_count", Integer.valueOf(i3));
        if (list != null && !list.isEmpty()) {
            Is is = list.get(0);
            axVarPFY.jK(is.Ofk());
            axVarPFY.id(is.cHk());
            axVarPFY.Ofk(is.id());
        }
        HashMap map = new HashMap();
        gb(axVarPFY, axVar, (kf) null, (com.bytedance.sdk.openadsdk.mediation.ax.ax) null, map);
        if (idVar != null) {
            idVar.gb(map);
        }
        pFY.gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), axVarPFY, map);
    }

    public static void gb(com.bytedance.sdk.openadsdk.mediation.ax.ax axVar, com.bytedance.sdk.openadsdk.mediation.ax.ax axVar2, List<Is> list, com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar3) {
        ax axVarPFY = ax.pFY();
        axVarPFY.gb("bidding_win_event");
        HashMap map = new HashMap();
        gb(axVarPFY, axVar3, (kf) null, axVar, map);
        if (axVar2 != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("adn_name", axVar2.BPf());
                jSONObject.put("mediation_rit", axVar2.lw());
                jSONObject.put("rit_cpm", axVar2.ixo());
                jSONObject.put("exchange_rate", axVar2.fw());
                jSONObject.put("req_bidding_type", axVar2.QLD());
                jSONObject.put("win_callback", axVar2.cHk());
                jSONObject.put("loss_callback", axVar2.Czi());
            } catch (JSONException unused) {
            }
            axVarPFY.gb("sec_high_price", jSONObject);
        }
        if (list != null) {
            JSONArray jSONArray = new JSONArray();
            for (Is is : list) {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("name", is.Ofk());
                    jSONObject2.put("slot_id", is.id());
                    jSONObject2.put("req_bidding_type", is.jK());
                    jSONObject2.put("win_callback", is.LQ());
                    jSONObject2.put("loss_callback", is.Is());
                    jSONObject2.put("ad_extra", is.gq());
                    jSONObject2.put("price", is.cHk());
                } catch (JSONException unused2) {
                }
                jSONArray.put(jSONObject2);
            }
            axVarPFY.gb("bidding_winners", jSONArray);
        }
        pFY.gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), axVarPFY, map);
    }

    public static void gb(kf kfVar, com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar, String str) {
        ax axVarPFY = ax.pFY();
        axVarPFY.gb("get_bidding_adm_to_adn").cHk(str);
        HashMap map = new HashMap();
        gb(axVarPFY, axVar, kfVar, (com.bytedance.sdk.openadsdk.mediation.ax.ax) null, map);
        pFY.gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), axVarPFY, map);
    }

    public static void gb(com.bytedance.sdk.openadsdk.mediation.ax.ax axVar, com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar2, kf kfVar, long j) {
        ax axVarPFY = ax.pFY();
        axVarPFY.gb("bidding_adm_load").gb(j);
        HashMap map = new HashMap();
        if (com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().Bn() && axVar != null && 5 == axVar.cP()) {
            axVarPFY.gb("ex_info", Czi.gb().gb(axVar));
        }
        gb(axVarPFY, axVar2, kfVar, axVar, map);
        pFY.gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), axVarPFY, map);
    }

    public static void gb(com.bytedance.sdk.openadsdk.mediation.ax.ax axVar, com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar2, kf kfVar) {
        ax axVarPFY = ax.pFY();
        axVarPFY.gb("bidding_adm_cache");
        HashMap map = new HashMap();
        gb(axVarPFY, axVar2, kfVar, axVar, map);
        pFY.gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), axVarPFY, map);
    }

    public static void gb(com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar, String str, String str2) {
        ax axVarPFY = ax.pFY();
        axVarPFY.gb("cache_cannot_use").gb("cache_invalid_info", str).gb("waterfall_abtest", str2);
        HashMap map = new HashMap();
        gb(axVarPFY, axVar, (kf) null, (com.bytedance.sdk.openadsdk.mediation.ax.ax) null, map);
        pFY.gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), axVarPFY, map);
    }

    public static void gb(com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar, com.bytedance.sdk.openadsdk.mediation.ax.ax axVar2, String str) {
        ax axVarPFY = ax.pFY();
        axVarPFY.gb("rit_cache_cannot_use").gb("cache_invalid_info", str);
        HashMap map = new HashMap();
        gb(axVarPFY, axVar, (kf) null, axVar2, map);
        axVarPFY.gb("mediationrit_req_type", 2);
        pFY.gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), axVarPFY, map);
    }

    public static void gb(com.bytedance.sdk.openadsdk.mediation.ax.ax axVar, com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar2, com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar, int i, int i2, String str) {
        gb(axVar, axVar2, gbVar, i, i2, str, (String) null);
    }

    public static void gb(com.bytedance.sdk.openadsdk.mediation.ax.ax axVar, com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar2, com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar, int i, int i2, String str, String str2) {
        ax axVarPFY = ax.pFY();
        axVarPFY.Czi(i).ax(gbVar != null ? gbVar.ax : 0).Is(gbVar != null ? gbVar.gq : null).gb("media_show_fail_listen").gb("play_again", Integer.valueOf(i2));
        gb(axVar2, axVarPFY);
        if (str != null) {
            axVarPFY.gb("sub_adn_name", str);
        }
        if (!TextUtils.isEmpty(str2)) {
            axVarPFY.gb("callstack_message", str2);
        }
        HashMap map = new HashMap();
        gb(axVarPFY, axVar2, (kf) null, axVar, map);
        pFY.gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), axVarPFY, map);
    }

    public static void gb(com.bytedance.sdk.openadsdk.mediation.ax.ax axVar, com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar2, int i, int i2, int i3, String str) {
        ax axVarPFY = ax.pFY();
        axVarPFY.Czi(i2).gb("media_show_after").gb("play_again", Integer.valueOf(i3)).gb("reason", Integer.valueOf(i));
        if (!TextUtils.isEmpty(str)) {
            axVarPFY.gb("callstack_message", str);
        }
        HashMap map = new HashMap();
        gb(axVarPFY, axVar2, (kf) null, axVar, map);
        pFY.gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), axVarPFY, map);
    }

    public static void gb(String str, com.bytedance.sdk.openadsdk.mediation.ax.ax axVar, com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar2, kf kfVar, com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar) {
        ax axVarPFY = ax.pFY();
        ax axVarIs = axVarPFY.ax(gbVar != null ? gbVar.gb : 0).Is(gbVar != null ? gbVar.pFY : null);
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        axVarIs.jK(str).gb("custom_adn_init_fail");
        HashMap map = new HashMap();
        gb(axVarPFY, axVar2, kfVar, axVar, map);
        pFY.gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), axVarPFY, map);
    }

    public static void gb(long j, com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar, boolean z, int i) {
        ax axVarPFY = ax.pFY();
        axVarPFY.gb("synchronized_get_ad");
        axVarPFY.gb(SystemClock.elapsedRealtime() - j);
        HashMap map = new HashMap();
        map.put("success", Boolean.valueOf(!z));
        map.put("timeout", Integer.valueOf(i));
        gb(axVarPFY, axVar, (kf) null, (com.bytedance.sdk.openadsdk.mediation.ax.ax) null, map);
        pFY.gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), axVarPFY, map);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void gb(com.bytedance.sdk.openadsdk.mediation.Ofk.ax r10, com.bytedance.sdk.openadsdk.mediation.pFY.ax r11, com.bytedance.sdk.openadsdk.mediation.gq.Ofk.kf r12, com.bytedance.sdk.openadsdk.mediation.ax.ax r13, java.util.Map<java.lang.String, java.lang.Object> r14) {
        /*
            Method dump skipped, instruction units count: 906
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb(com.bytedance.sdk.openadsdk.mediation.Ofk.ax, com.bytedance.sdk.openadsdk.mediation.pFY.ax, com.bytedance.sdk.openadsdk.mediation.gq.Ofk.kf, com.bytedance.sdk.openadsdk.mediation.ax.ax, java.util.Map):void");
    }
}
