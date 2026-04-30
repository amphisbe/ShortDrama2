package com.bytedance.sdk.openadsdk.mediation.Rct.Czi;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.Ofk.Ofk;
import com.bytedance.sdk.openadsdk.api.PAGMUserInfoForSegment;
import com.bytedance.sdk.openadsdk.mediation.Ofk.gq;
import com.bytedance.sdk.openadsdk.mediation.Rct.LQ.gb;
import com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Is;
import com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.jK;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMConst;
import com.bytedance.sdk.openadsdk.mediation.gq.Ofk.id;
import com.bytedance.sdk.openadsdk.mediation.jK.ax.gb;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class gb {
    private static HashSet<String> Czi;
    private static int LQ;
    private static int Ofk;
    private static final HashSet<String> ax;
    private static int cHk;
    private static volatile boolean gb;
    private static final AtomicBoolean gq;
    private static int id;
    private static final gb.InterfaceC0346gb<Set<String>> jK;
    private static final AtomicLong pFY = new AtomicLong(0);

    public static void ax(final Is is) {
        gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), "media_will_show", is, (com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY) null, (com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax) null, new pFY() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.14
            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            public void gb(com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVar) {
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            @NonNull
            public com.bytedance.sdk.openadsdk.mediation.Ofk.ax gb() {
                com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVarPFY = com.bytedance.sdk.openadsdk.mediation.Ofk.ax.pFY();
                axVarPFY.gb("media_will_show").gb("waterfall_abtest", is.BPf().Is());
                gb.pFY(is, axVarPFY);
                return axVarPFY;
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            public JSONObject pFY() {
                return new JSONObject();
            }
        });
    }

    public static void gq(Is is) {
        gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), "get_config_error", is, (com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY) null, (com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax) null, new pFY() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.26
            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            public void gb(com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVar) {
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            @NonNull
            public com.bytedance.sdk.openadsdk.mediation.Ofk.ax gb() {
                com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVarPFY = com.bytedance.sdk.openadsdk.mediation.Ofk.ax.pFY();
                axVarPFY.gb("get_config_error").ax(1);
                return axVarPFY;
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            public JSONObject pFY() {
                return new JSONObject();
            }
        });
    }

    static {
        HashSet<String> hashSet = new HashSet<>(Arrays.asList("sdk_init", "m_init", "mediation_request", "mediation_request_end", "total_load_fail", "start_bidding_request", "return_bidding_result", "synchronized_get_ad", "media_request", "media_fill", "media_fill_fail", "get_bidding_adm_to_adn", "bidding_adm_load", "bidding_adm_load_fail", "bidding_win_event", "media_will_show", "media_show", "media_show_fail", "media_show_fail_listen", "media_show_listen", "media_click_listen", "custom_adn_init_fail"));
        ax = hashSet;
        gq = new AtomicBoolean(false);
        jK = new gb.InterfaceC0346gb<Set<String>>() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.1
            @Override // com.bytedance.sdk.openadsdk.mediation.jK.ax.gb.InterfaceC0346gb
            /* JADX INFO: renamed from: pFY, reason: merged with bridge method [inline-methods] */
            public Set<String> gb(String str) {
                HashSet hashSet2 = new HashSet();
                try {
                    JSONArray jSONArray = new JSONArray(str);
                    int length = jSONArray.length();
                    for (int i = 0; i < length; i++) {
                        hashSet2.add(jSONArray.getString(i));
                    }
                } catch (Throwable unused) {
                }
                return hashSet2;
            }
        };
        cHk = 100;
        Czi = hashSet;
        Ofk = 0;
        id = 100;
        LQ = -1;
    }

    public static void ax(final com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar, final Is is, final boolean z) {
        gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), "media_click_listen", is, (com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY) null, axVar, new pFY() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.18
            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            public void gb(com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVar2) {
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            @NonNull
            public com.bytedance.sdk.openadsdk.mediation.Ofk.ax gb() {
                com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVarPFY = com.bytedance.sdk.openadsdk.mediation.Ofk.ax.pFY();
                com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar2 = axVar;
                axVarPFY.gb("media_click_listen").gb("adn_preload", Integer.valueOf((axVar2 == null || !axVar2.YM()) ? 0 : 1)).gb("play_again", 0).gb("is_repeat", Integer.valueOf(z ? 1 : 0));
                gb.pFY(is, axVarPFY);
                com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar3 = axVar;
                if (axVar3 != null) {
                    axVarPFY.gb("sub_adn_name", axVar3.pn());
                }
                return axVarPFY;
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            public JSONObject pFY() {
                return new JSONObject();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void gq(com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVar) {
        axVar.gb("block_pacing", "-1");
        axVar.gb("waterfall_show_rule_id", "-1");
        axVar.gb("block_show_count", "-1");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void pFY(Context context) {
        try {
            if (gq.compareAndSet(false, true)) {
                com.bytedance.sdk.openadsdk.mediation.jK.ax.gb gbVarIs = com.bytedance.sdk.openadsdk.mediation.jK.gb.gb().pFY().Is();
                if (gbVarIs != null) {
                    cHk = gbVarIs.gb("pgm_log_upload_rate", 100);
                    try {
                        HashSet<String> hashSet = ax;
                        HashSet<String> hashSet2 = (HashSet) gbVarIs.gb("pgm_log_main_label", hashSet, jK);
                        Czi = hashSet2;
                        if (hashSet2 == null || hashSet2.isEmpty()) {
                            Czi = hashSet;
                        }
                    } catch (Throwable unused) {
                        Czi = ax;
                    }
                    Ofk = gbVarIs.gb("pgm_log_upload_net_type", 0);
                }
                id = new Random().nextInt(100) + 1;
                LQ = gq.pFY(context);
            }
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ax(com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVar) {
        axVar.gb("block_pacing", "-1");
        axVar.gb("rit_adn_show_rule_id", "-1");
        axVar.gb("block_show_count", "-1");
    }

    public static void gb() {
        gb = true;
    }

    public static void gb(final Is is) {
        gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), "mediation_request", is, (com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY) null, (com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax) null, new pFY() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.12
            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            public void gb(com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVar) {
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            @NonNull
            public com.bytedance.sdk.openadsdk.mediation.Ofk.ax gb() {
                int i = !is.Db() ? 1 : 0;
                com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVarPFY = com.bytedance.sdk.openadsdk.mediation.Ofk.ax.pFY();
                axVarPFY.gb("mediation_request").gb("waterfall_abtest", is.BPf().Is()).gb(PAGMConst.KEY_MEDIATION_REQ_TYPE, Integer.valueOf(i)).gb("ad_count", 1);
                gb.pFY(is, axVarPFY);
                if (is.Is() == 1) {
                    JSONArray jSONArray = new JSONArray();
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("width", is.id());
                        jSONObject.put("height", is.LQ());
                    } catch (JSONException unused) {
                    }
                    jSONArray.put(jSONObject);
                    axVarPFY.gb("publisher_accepted_size", jSONArray.toString());
                }
                return axVarPFY;
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            public JSONObject pFY() {
                JSONObject jSONObject = new JSONObject();
                Is is2 = is;
                if (is2 != null && is2.Rct() == 5) {
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("parallel_num", com.bytedance.sdk.openadsdk.mediation.Rct.gq.pFY.gb().ax());
                        jSONObject2.put("interval", com.bytedance.sdk.openadsdk.mediation.Rct.gq.pFY.gb().gq());
                        jSONObject2.put("primerit_list", com.bytedance.sdk.openadsdk.mediation.Rct.gq.pFY.gb().pFY());
                        jSONObject.put("preload_info", jSONObject2);
                    } catch (JSONException unused) {
                    }
                }
                return jSONObject;
            }
        });
    }

    public static void gb(final Is is, com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar, final long j, final ax axVar2) {
        gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), "mediation_request_end", is, (com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY) null, axVar, new pFY() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.23
            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            public void gb(com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVar3) {
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            @NonNull
            public com.bytedance.sdk.openadsdk.mediation.Ofk.ax gb() {
                com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVarPFY = com.bytedance.sdk.openadsdk.mediation.Ofk.ax.pFY();
                axVarPFY.gb("mediation_request_end").gb(j).gb("waterfall_abtest", is.BPf().Is()).gb("ad_count", 1).gb(PAGMConst.KEY_MEDIATION_REQ_TYPE, Integer.valueOf(1 ^ (is.Db() ? 1 : 0)));
                gb.pFY(is, axVarPFY);
                return axVarPFY;
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            public JSONObject pFY() {
                ax axVar3 = axVar2;
                JSONObject jSONObjectGb = axVar3 != null ? axVar3.gb() : null;
                if (jSONObjectGb == null) {
                    jSONObjectGb = new JSONObject();
                }
                try {
                    jSONObjectGb.put("requested_adn_count", 1);
                    jSONObjectGb.put("requested_level_count", 0);
                } catch (Throwable unused) {
                }
                return jSONObjectGb;
            }
        });
    }

    public static void gb(com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar, final com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar2, final List<com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Is> list, Is is, final ax axVar3) {
        gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), "bidding_win_event", is, (com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY) null, axVar, new pFY() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.31
            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            @NonNull
            public com.bytedance.sdk.openadsdk.mediation.Ofk.ax gb() {
                com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVarPFY = com.bytedance.sdk.openadsdk.mediation.Ofk.ax.pFY();
                axVarPFY.gb("bidding_win_event");
                return axVarPFY;
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            public JSONObject pFY() {
                ax axVar4 = axVar3;
                JSONObject jSONObjectGb = axVar4 != null ? axVar4.gb() : null;
                return jSONObjectGb == null ? new JSONObject() : jSONObjectGb;
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            public void gb(com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVar4) {
                if (axVar2 != null) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("adn_name", axVar2.jK().gb());
                        jSONObject.put("mediation_rit", axVar2.jK().pFY());
                        jSONObject.put("rit_cpm", axVar2.Ofk());
                        jSONObject.put("exchange_rate", axVar2.jK().Ofk());
                        jSONObject.put("req_bidding_type", axVar2.jK().gq());
                        com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Is Is = axVar2.Is();
                        if (Is != null) {
                            jSONObject.put("win_callback", Is.LQ());
                            jSONObject.put("loss_callback", Is.Is());
                        }
                    } catch (JSONException unused) {
                    }
                    axVar4.gb("sec_high_price", jSONObject);
                }
                if (list != null) {
                    JSONArray jSONArray = new JSONArray();
                    for (com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Is is2 : list) {
                        JSONObject jSONObject2 = new JSONObject();
                        try {
                            jSONObject2.put("name", is2.Ofk());
                            jSONObject2.put("slot_id", is2.id());
                            jSONObject2.put("req_bidding_type", is2.jK());
                            jSONObject2.put("win_callback", is2.LQ());
                            jSONObject2.put("loss_callback", is2.Is());
                            jSONObject2.put("ad_extra", is2.gq());
                            jSONObject2.put("price", is2.cHk());
                            jSONObject2.put("adm_request_id", is2.pn());
                            jSONObject2.put("source_link_id", is2.CJb());
                        } catch (JSONException unused2) {
                        }
                        jSONArray.put(jSONObject2);
                    }
                    axVar4.gb("bidding_winners", jSONArray);
                }
            }
        });
    }

    public static void gb(@NonNull final Is is, final com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar, final long j) {
        gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), "total_load_fail", is, (com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY) null, (com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax) null, new pFY() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.32
            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            public void gb(com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVar) {
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            @NonNull
            public com.bytedance.sdk.openadsdk.mediation.Ofk.ax gb() {
                int i = gbVar.gb > 0 ? is.Db() ? 2 : 3 : !is.Db() ? 1 : 0;
                com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVarPFY = com.bytedance.sdk.openadsdk.mediation.Ofk.ax.pFY();
                axVarPFY.gb("total_load_fail").gb(j).gb("waterfall_abtest", is.BPf().Is()).gb(PAGMConst.KEY_MEDIATION_REQ_TYPE, Integer.valueOf(i)).gb("server_bidding_extra", is.YM());
                gb.pFY(is, axVarPFY);
                com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar2 = gbVar;
                int i2 = gbVar2.gb;
                if (i2 == 10003) {
                    axVarPFY.ax(10010).Is("Ad load timeout!");
                    gb.gq(axVarPFY);
                } else if (gbVar2 instanceof com.bytedance.sdk.openadsdk.mediation.pFY.pFY.gq) {
                    com.bytedance.sdk.openadsdk.mediation.pFY.pFY.gq gqVar = (com.bytedance.sdk.openadsdk.mediation.pFY.pFY.gq) gbVar2;
                    axVarPFY.ax(i2).Is(gbVar.pFY);
                    axVarPFY.gb("block_pacing", gqVar.ax());
                    axVarPFY.gb("waterfall_show_rule_id", gqVar.gq());
                } else if (gbVar2 instanceof com.bytedance.sdk.openadsdk.mediation.pFY.pFY.pFY) {
                    com.bytedance.sdk.openadsdk.mediation.pFY.pFY.pFY pfy = (com.bytedance.sdk.openadsdk.mediation.pFY.pFY.pFY) gbVar2;
                    axVarPFY.ax(i2).Is(gbVar.pFY);
                    axVarPFY.gb("block_show_count", pfy.ax());
                    axVarPFY.gb("waterfall_show_rule_id", pfy.gq());
                } else if (gbVar2 instanceof com.bytedance.sdk.openadsdk.mediation.pFY.pFY.gb) {
                    axVarPFY.ax(i2).Is(gbVar.pFY);
                    gb.gq(axVarPFY);
                } else {
                    axVarPFY.ax(10086).Is("Ad load fail all loadsorts! ");
                    gb.gq(axVarPFY);
                }
                axVarPFY.gb("ad_count", 1);
                return axVarPFY;
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            public JSONObject pFY() {
                return new JSONObject();
            }
        });
    }

    public static void gb(final Is is, final com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY pfy, final int i, final int i2) {
        if (i == 0 && is.CJb() == 4) {
            i = 3;
        }
        if (pfy.eo()) {
            pFY(is, pfy);
        } else {
            gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), "media_request", is, pfy, (com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax) null, new pFY() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.33
                @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
                @NonNull
                public com.bytedance.sdk.openadsdk.mediation.Ofk.ax gb() {
                    com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVarPFY = com.bytedance.sdk.openadsdk.mediation.Ofk.ax.pFY();
                    axVarPFY.gb("media_request").gb("ad_count", 1).gb("adn_count", 1).gb(PAGMConst.KEY_MEDIATION_REQ_TYPE, Integer.valueOf(!is.Db() ? 1 : 0)).gb("media_req_type", Integer.valueOf(i));
                    gb.pFY(is, axVarPFY);
                    if (is.Is() == 1) {
                        JSONArray jSONArray = new JSONArray();
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("width", is.id());
                            jSONObject.put("height", is.LQ());
                        } catch (JSONException unused) {
                        }
                        jSONArray.put(jSONObject);
                        axVarPFY.gb("publisher_accepted_size", jSONArray.toString());
                        axVarPFY.gb("adn_accepted_size", jK.gb(is, com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), pfy).toString());
                    }
                    return axVarPFY;
                }

                @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
                public JSONObject pFY() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.putOpt("start_time", 1);
                        jSONObject.putOpt("multi_rit_req_type", Integer.valueOf(i2));
                        com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.ax.gb().gb(pfy.gb(), jSONObject);
                    } catch (Throwable unused) {
                    }
                    return jSONObject;
                }

                @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
                public void gb(com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVar) {
                    if (i == 1) {
                        axVar.gb("mediationrit_req_type", 3);
                    } else if (is.Rct() == 4) {
                        axVar.gb("mediationrit_req_type", 4);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean pFY(String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if (Czi.contains(str)) {
            return false;
        }
        int i = cHk;
        if (i == 0) {
            return true;
        }
        if (i == 100) {
            return false;
        }
        if (id > i) {
            return true;
        }
        return Ofk == 1 && LQ != 1;
    }

    public static void gb(Is is, com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar, long j, int i) {
        gb(is, axVar, j, i, false);
    }

    public static void gb(final Is is, final com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar, final long j, final int i, final boolean z) {
        if (axVar.jK().eo()) {
            gb(axVar, is, axVar.jK(), j, i, z);
        } else {
            gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), "media_fill", is, (com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY) null, axVar, new pFY() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.34
                @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
                @NonNull
                public com.bytedance.sdk.openadsdk.mediation.Ofk.ax gb() {
                    com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar2 = axVar;
                    int i2 = (axVar2 == null || !axVar2.YM()) ? 0 : 1;
                    com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVarPFY = com.bytedance.sdk.openadsdk.mediation.Ofk.ax.pFY();
                    axVarPFY.gb("media_fill").gb(j).gb("adn_count", 1).gb("adn_preload", Integer.valueOf(i2)).gb("ad_count", 1);
                    axVarPFY.gb("fill_type", Integer.valueOf(i));
                    gb.pFY(is, axVarPFY);
                    com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar3 = axVar;
                    if (axVar3 != null) {
                        axVarPFY.gb("sub_adn_name", axVar3.pn());
                    }
                    return axVarPFY;
                }

                @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
                public JSONObject pFY() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.putOpt("end_time", 0);
                        com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar2 = axVar;
                        if (axVar2 != null && axVar2.kf() != null) {
                            jSONObject.putOpt("media_more_info", axVar.kf());
                        }
                        com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.gb gbVarPFY = axVar.pFY();
                        if (gbVarPFY != null) {
                            jSONObject.putOpt("source_link_id", gbVarPFY.gq());
                        }
                        jSONObject.putOpt("is_load_timeout", Integer.valueOf(z ? 1 : 0));
                        com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar3 = axVar;
                        if (axVar3 != null && axVar3.jK() != null) {
                            com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.ax.gb().gb(axVar.jK().gb(), jSONObject);
                        }
                        gb.C0292gb c0292gbEo = axVar.eo();
                        if (c0292gbEo != null) {
                            com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY pfyJK = axVar.jK();
                            if (pfyJK != null) {
                                jSONObject.put("hook_source", pfyJK.gb());
                            }
                            jSONObject.put("hook_price", c0292gbEo.gb());
                            jSONObject.put("hook_unit", c0292gbEo.pFY());
                        }
                    } catch (Throwable unused) {
                    }
                    return jSONObject;
                }

                @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
                public void gb(com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVar2) {
                    if (i == 2) {
                        axVar2.gb("mediationrit_req_type", 3);
                    } else if (is.Rct() == 4) {
                        axVar2.gb("mediationrit_req_type", 4);
                    }
                }
            });
        }
    }

    public static void gb(com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar, Is is, com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY pfy, long j) {
        gb(gbVar, is, pfy, j, false);
    }

    public static void gb(com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar, Is is, com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY pfy, long j, boolean z) {
        gb(gbVar, is, pfy, j, z, "");
    }

    public static void pFY(com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar, final Is is, com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY pfy, final long j) {
        gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), "media_fill_timeout", is, pfy, (com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax) null, new pFY() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.36
            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            public void gb(com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVar) {
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            @NonNull
            public com.bytedance.sdk.openadsdk.mediation.Ofk.ax gb() {
                com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVarPFY = com.bytedance.sdk.openadsdk.mediation.Ofk.ax.pFY();
                axVarPFY.gb("media_fill_timeout").gb(j);
                gb.pFY(is, axVarPFY);
                return axVarPFY;
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            public JSONObject pFY() {
                return new JSONObject();
            }
        });
    }

    public static void gb(final com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar, final Is is, final com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY pfy, final long j, final boolean z, final String str) {
        if (pfy.eo()) {
            pFY(gbVar, is, pfy, j, z);
        } else {
            gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), "media_fill_fail", is, pfy, (com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax) null, new pFY() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.35
                @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
                @NonNull
                public com.bytedance.sdk.openadsdk.mediation.Ofk.ax gb() {
                    com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVarPFY = com.bytedance.sdk.openadsdk.mediation.Ofk.ax.pFY();
                    com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar2 = gbVar;
                    if (gbVar2 instanceof com.bytedance.sdk.openadsdk.mediation.pFY.pFY.gq) {
                        com.bytedance.sdk.openadsdk.mediation.pFY.pFY.gq gqVar = (com.bytedance.sdk.openadsdk.mediation.pFY.pFY.gq) gbVar2;
                        axVarPFY.ax(gbVar2.gb).Is(gbVar.pFY);
                        axVarPFY.gb("block_pacing", gqVar.ax());
                        axVarPFY.gb("adn_rit_show_rule_id", gqVar.gq());
                    } else if (gbVar2 instanceof com.bytedance.sdk.openadsdk.mediation.pFY.pFY.pFY) {
                        com.bytedance.sdk.openadsdk.mediation.pFY.pFY.pFY pfy2 = (com.bytedance.sdk.openadsdk.mediation.pFY.pFY.pFY) gbVar2;
                        axVarPFY.ax(gbVar2.gb).Is(gbVar.pFY);
                        axVarPFY.gb("block_show_count", pfy2.ax());
                        axVarPFY.gb("adn_rit_show_rule_id", pfy2.gq());
                    } else if ((gbVar2 instanceof com.bytedance.sdk.openadsdk.mediation.pFY.pFY.gb) || (gbVar2 instanceof com.bytedance.sdk.openadsdk.mediation.pFY.pFY.ax)) {
                        axVarPFY.YM = gbVar2.gb;
                        axVarPFY.Db = gbVar2.pFY;
                        gb.ax(axVarPFY);
                    } else {
                        com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVarAx = axVarPFY.ax(gbVar2 != null ? gbVar2.ax : -1);
                        com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar3 = gbVar;
                        axVarAx.Is(gbVar3 != null ? gbVar3.gq : "unknown error");
                        gb.ax(axVarPFY);
                    }
                    axVarPFY.gb("media_fill_fail").gb(j).gb("adn_count", 1).gb("adn_preload", 0);
                    gb.pFY(is, axVarPFY);
                    return axVarPFY;
                }

                @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
                public JSONObject pFY() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.putOpt("is_load_timeout", Integer.valueOf(z ? 1 : 0));
                        com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.ax.gb().gb(pfy.gb(), jSONObject);
                    } catch (Throwable unused) {
                    }
                    return jSONObject;
                }

                @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
                public void gb(com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVar) {
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    axVar.id(str);
                }
            });
        }
    }

    public static void pFY(final Is is) {
        gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), "start_bidding_request", is, (com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY) null, (com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax) null, new pFY() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.6
            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            public void gb(com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVar) {
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            @NonNull
            public com.bytedance.sdk.openadsdk.mediation.Ofk.ax gb() {
                com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVarPFY = com.bytedance.sdk.openadsdk.mediation.Ofk.ax.pFY();
                axVarPFY.gb("start_bidding_request").gb(2).gb("waterfall_abtest", is.BPf().Is()).gb("ad_count", 1);
                return axVarPFY;
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            public JSONObject pFY() {
                return new JSONObject();
            }
        });
    }

    public static void pFY(Is is, final com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY pfy) {
        gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), "get_bidding_adm_to_adn", is, pfy, (com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax) null, new pFY() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.10
            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            public void gb(com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVar) {
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            @NonNull
            public com.bytedance.sdk.openadsdk.mediation.Ofk.ax gb() {
                com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVarPFY = com.bytedance.sdk.openadsdk.mediation.Ofk.ax.pFY();
                axVarPFY.gb("get_bidding_adm_to_adn");
                return axVarPFY;
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            public JSONObject pFY() {
                JSONObject jSONObject = new JSONObject();
                com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.ax.gb().gb(pfy.gb(), jSONObject);
                return jSONObject;
            }
        });
    }

    public static void pFY(final com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar, Is is, final com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY pfy, final long j, final boolean z) {
        gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), "bidding_adm_load_fail", is, pfy, (com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax) null, new pFY() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.13
            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            public void gb(com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVar) {
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            @NonNull
            public com.bytedance.sdk.openadsdk.mediation.Ofk.ax gb() {
                com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVarPFY = com.bytedance.sdk.openadsdk.mediation.Ofk.ax.pFY();
                com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVarGb = axVarPFY.gb("bidding_adm_load_fail").gb(j);
                com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar2 = gbVar;
                com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVarAx = axVarGb.ax(gbVar2 != null ? gbVar2.ax : -1);
                com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar3 = gbVar;
                axVarAx.Is(gbVar3 != null ? gbVar3.gq : "unknown error").gb("adn_count", 1).gb("adn_preload", 0);
                com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar4 = gbVar;
                if (gbVar4 instanceof com.bytedance.sdk.openadsdk.mediation.pFY.pFY.gb) {
                    axVarPFY.YM = gbVar4.gb;
                    axVarPFY.Db = gbVar4.pFY;
                }
                return axVarPFY;
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            public JSONObject pFY() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.putOpt("is_load_timeout", Integer.valueOf(z ? 1 : 0));
                    com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.ax.gb().gb(pfy.gb(), jSONObject);
                } catch (Throwable unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void gb(final com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar) {
        final Is isGq = axVar.gq();
        final long jElapsedRealtime = SystemClock.elapsedRealtime() - isGq.ZMn();
        gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), "mediation_fill", isGq, (com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY) null, axVar, new pFY() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.2
            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            public void gb(com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVar2) {
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            @NonNull
            public com.bytedance.sdk.openadsdk.mediation.Ofk.ax gb() {
                com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVarPFY = com.bytedance.sdk.openadsdk.mediation.Ofk.ax.pFY();
                axVarPFY.gb("mediation_fill").gb(jElapsedRealtime).gb("waterfall_abtest", isGq.BPf().Is()).gb("server_bidding_extra", axVar.gq().YM()).gb(PAGMConst.KEY_MEDIATION_REQ_TYPE, Integer.valueOf(!isGq.Db() ? 1 : 0)).gb("ad_count", 1).ax(0).Is("");
                gb.pFY(isGq, axVarPFY);
                return axVarPFY;
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            public JSONObject pFY() {
                return new JSONObject();
            }
        });
    }

    public static void pFY(final com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar, final Is is, final boolean z) {
        gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), "media_show_listen", is, (com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY) null, axVar, new pFY() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.17
            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            public void gb(com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVar2) {
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            @NonNull
            public com.bytedance.sdk.openadsdk.mediation.Ofk.ax gb() {
                com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVarPFY = com.bytedance.sdk.openadsdk.mediation.Ofk.ax.pFY();
                com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar2 = axVar;
                axVarPFY.gb("media_show_listen").gb("adn_preload", Integer.valueOf((axVar2 == null || !axVar2.YM()) ? 0 : 1)).gb("play_again", 0).gb("is_repeat", Integer.valueOf(z ? 1 : 0));
                gb.pFY(is, axVarPFY);
                com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar3 = axVar;
                if (axVar3 != null) {
                    axVarPFY.gb("sub_adn_name", axVar3.pn());
                }
                return axVarPFY;
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            public JSONObject pFY() {
                JSONObject jSONObject = new JSONObject();
                com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar2 = axVar;
                if (axVar2 != null && axVar2.kf() != null) {
                    try {
                        jSONObject.putOpt("media_more_info", axVar.kf());
                    } catch (Throwable unused) {
                    }
                }
                try {
                    com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar3 = axVar;
                    if (axVar3 != null) {
                        Map<String, Object> mediaExtraInfo = axVar3.Czi().getMediaExtraInfo();
                        if (mediaExtraInfo.containsKey("adn_cid")) {
                            jSONObject.putOpt("creative_id", mediaExtraInfo.get("adn_cid"));
                        }
                    }
                } catch (Throwable unused2) {
                }
                return jSONObject;
            }
        });
    }

    public static void pFY(final long j) {
        gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), "sdk_backstage", (Is) null, (com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY) null, (com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax) null, new pFY() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.27
            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            public void gb(com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVar) {
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            @NonNull
            public com.bytedance.sdk.openadsdk.mediation.Ofk.ax gb() {
                com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVarPFY = com.bytedance.sdk.openadsdk.mediation.Ofk.ax.pFY();
                axVarPFY.gb("sdk_backstage").gb(j);
                return axVarPFY;
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            public JSONObject pFY() {
                return new JSONObject();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void pFY(Is is, @NonNull com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVar) {
        if (is != null) {
            axVar.gb(is.BPf().pst());
            axVar.pn(String.valueOf(is.BPf().iwK()));
            axVar.kf(String.valueOf(is.BPf().nU()));
            axVar.YM(is.BPf().vA());
        }
    }

    public static void gb(final com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar, final Is is) {
        gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), "media_show_is_ready", is, (com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY) null, axVar, new pFY() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.3
            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            public void gb(com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVar2) {
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            @NonNull
            public com.bytedance.sdk.openadsdk.mediation.Ofk.ax gb() {
                com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVarPFY = com.bytedance.sdk.openadsdk.mediation.Ofk.ax.pFY();
                axVarPFY.gb("media_show_is_ready").gb("waterfall_abtest", is.BPf().Is());
                JSONArray jSONArray = new JSONArray();
                axVarPFY.ax(axVar != null ? 0 : -1);
                axVarPFY.Is(jSONArray.toString());
                return axVarPFY;
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            public JSONObject pFY() {
                return new JSONObject();
            }
        });
    }

    public static void gb(Is is, com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY pfy) {
        gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), "rit_cache_cannot_use", is, pfy, (com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax) null, new pFY() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.4
            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            @NonNull
            public com.bytedance.sdk.openadsdk.mediation.Ofk.ax gb() {
                com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVarPFY = com.bytedance.sdk.openadsdk.mediation.Ofk.ax.pFY();
                axVarPFY.gb("rit_cache_cannot_use");
                return axVarPFY;
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            public JSONObject pFY() {
                return new JSONObject();
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            public void gb(com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVar) {
                axVar.gb("mediationrit_req_type", 2);
            }
        });
    }

    public static void gb(com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar, final Is is, final long j, final boolean z) {
        if (axVar == null) {
            return;
        }
        gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), "media_trigger_show_method", is, (com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY) null, axVar, new pFY() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.5
            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            public void gb(com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVar2) {
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            public JSONObject pFY() {
                return null;
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            @NonNull
            public com.bytedance.sdk.openadsdk.mediation.Ofk.ax gb() {
                com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVarPFY = com.bytedance.sdk.openadsdk.mediation.Ofk.ax.pFY();
                axVarPFY.gb("media_trigger_show_method").gb("is_real_show", Boolean.TRUE).gb("interval_time", Long.valueOf(j)).gb("is_ready", Boolean.FALSE).gb("has_show", Boolean.valueOf(z));
                gb.pFY(is, axVarPFY);
                return axVarPFY;
            }
        });
    }

    public static void gb(final Is is, final int i, final int i2, final com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Is is2, final com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar, final id idVar) {
        final long jJK = idVar.jK();
        gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), "return_bidding_result", is, (com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY) null, (com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax) null, new pFY() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.7
            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            public void gb(com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVar) {
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            @NonNull
            public com.bytedance.sdk.openadsdk.mediation.Ofk.ax gb() {
                com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVarPFY = com.bytedance.sdk.openadsdk.mediation.Ofk.ax.pFY();
                com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVarCzi = axVarPFY.gb("return_bidding_result").gb(jJK).Czi(i);
                com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar2 = gbVar;
                com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVarAx = axVarCzi.ax(gbVar2 == null ? 0 : gbVar2.gb);
                com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar3 = gbVar;
                axVarAx.Is(gbVar3 == null ? "" : gbVar3.pFY).gb(2).gb("fill_type", Integer.valueOf(i2)).gb("waterfall_abtest", is.BPf().Is()).gb("server_bidding_extra", is.YM()).gb("ad_count", 1);
                com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Is is3 = is2;
                if (is3 != null) {
                    axVarPFY.jK(is3.Ofk());
                    axVarPFY.id(is2.cHk());
                    axVarPFY.Ofk(is2.id());
                }
                return axVarPFY;
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            public JSONObject pFY() {
                JSONObject jSONObject = new JSONObject();
                id idVar2 = idVar;
                if (idVar2 != null) {
                    idVar2.gb(jSONObject);
                }
                return jSONObject;
            }
        });
    }

    public static void gb(Is is, final long j, final com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar, final boolean z, final boolean z2, final long j2) {
        gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), "bidding_response_timeout_result", is, (com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY) null, (com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax) null, new pFY() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.8
            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            public void gb(com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVar) {
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            @NonNull
            public com.bytedance.sdk.openadsdk.mediation.Ofk.ax gb() {
                com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVarPFY = com.bytedance.sdk.openadsdk.mediation.Ofk.ax.pFY();
                com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVarGb = axVarPFY.gb("bidding_response_timeout_result");
                com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar2 = gbVar;
                com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVarAx = axVarGb.ax(gbVar2 == null ? 0 : gbVar2.gb);
                com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar3 = gbVar;
                axVarAx.Is(gbVar3 == null ? "" : gbVar3.pFY).gb(2);
                return axVarPFY;
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            public JSONObject pFY() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("success", z ? 1 : 0);
                    jSONObject.put("is_timeout", z2 ? 1 : 0);
                    jSONObject.put("sb_fetch_timeout", j2);
                    jSONObject.put("ex_duration", j);
                } catch (Throwable unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void gb(Is is, final com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY pfy, final long j, final int i, final com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar) {
        gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), "get_adn_token", is, pfy, (com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax) null, new pFY() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.9
            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            public void gb(com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVar) {
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            @NonNull
            public com.bytedance.sdk.openadsdk.mediation.Ofk.ax gb() {
                PAGMAdapter pAGMAdapterBwT;
                com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVarPFY = com.bytedance.sdk.openadsdk.mediation.Ofk.ax.pFY();
                com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVarCzi = axVarPFY.gb("get_adn_token").gb(j).Czi(i);
                com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar2 = gbVar;
                com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVarAx = axVarCzi.ax(gbVar2 == null ? 0 : gbVar2.gb);
                com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar3 = gbVar;
                String sDKVersionInfo = "";
                axVarAx.Is(gbVar3 == null ? "" : gbVar3.pFY);
                try {
                    com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY pfy2 = pfy;
                    if (pfy2 != null && (pAGMAdapterBwT = pfy2.bwT()) != null) {
                        sDKVersionInfo = pAGMAdapterBwT.getSDKVersionInfo();
                    }
                } catch (Throwable unused) {
                }
                axVarPFY.cHk(sDKVersionInfo);
                return axVarPFY;
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            public JSONObject pFY() {
                return new JSONObject();
            }
        });
    }

    public static void gb(final com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar, Is is, com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY pfy, final long j, final int i, final boolean z) {
        gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), "bidding_adm_load", is, pfy, axVar, new pFY() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.11
            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            public void gb(com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVar2) {
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            @NonNull
            public com.bytedance.sdk.openadsdk.mediation.Ofk.ax gb() {
                com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVarPFY = com.bytedance.sdk.openadsdk.mediation.Ofk.ax.pFY();
                axVarPFY.gb("bidding_adm_load").gb(j);
                axVarPFY.gb("fill_type", Integer.valueOf(i));
                return axVarPFY;
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            public JSONObject pFY() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.putOpt("is_load_timeout", Integer.valueOf(z ? 1 : 0));
                    com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar2 = axVar;
                    if (axVar2 != null && axVar2.jK() != null) {
                        com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.ax.gb().gb(axVar.jK().gb(), jSONObject);
                    }
                } catch (Throwable unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void gb(final List<com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax> list, final Is is, final com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar) {
        final com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar = (list == null || list.size() <= 0) ? null : list.get(0);
        gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), "media_show_fail", is, (com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY) null, axVar, new pFY() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.15
            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            @NonNull
            public com.bytedance.sdk.openadsdk.mediation.Ofk.ax gb() {
                com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVarPFY = com.bytedance.sdk.openadsdk.mediation.Ofk.ax.pFY();
                axVarPFY.gb("media_show_fail");
                com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar2 = gbVar;
                axVarPFY.ax(gbVar2 != null ? gbVar2.gb : 0);
                com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar3 = gbVar;
                axVarPFY.Is(gbVar3 == null ? "" : gbVar3.pFY);
                gb.pFY(is, axVarPFY);
                if (axVar != null) {
                    try {
                        JSONArray jSONArray = new JSONArray();
                        for (com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar2 : list) {
                            if (axVar2 != null) {
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("adn", axVar2.jK().gb());
                                jSONObject.put("type", com.bytedance.sdk.openadsdk.mediation.Rct.LQ.pFY.gb(axVar2.gq().Is()));
                                jSONObject.put("adnSlotId", axVar2.jK().pFY());
                                jSONObject.put("loadSort", axVar2.jK().id());
                                jSONObject.put("showSort", axVar2.jK().LQ());
                                jSONObject.put("isReady", axVar2.CJb() ? 1 : 0);
                                jSONObject.put("hasShown", axVar2.LQ() ? 1 : 0);
                                jSONArray.put(jSONObject);
                            }
                        }
                        axVarPFY.Is(jSONArray.toString());
                    } catch (JSONException unused) {
                    }
                }
                return axVarPFY;
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            public JSONObject pFY() {
                return new JSONObject();
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            public void gb(com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVar2) {
                axVar2.gb("is_video_cache_success", 0);
            }
        });
    }

    public static void gb(final com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar, final Is is, final boolean z) {
        if (com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.pFY()) {
            com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb(PAGMUserInfoForSegment.TAG, is.jK(), " show api ", axVar.jK().pFY(), "cpm: ", Double.valueOf(axVar.Ofk()), " is won :", Boolean.valueOf(axVar.Wm()), " fill timestamp ", Long.valueOf(axVar.fw()));
        }
        if (is != null && is.BPf().QLD()) {
            com.bytedance.sdk.openadsdk.mediation.Rct.gq.gq.gb().gq(axVar.gq());
            com.bytedance.sdk.openadsdk.mediation.Rct.gq.gq.gb().gb(axVar);
        }
        com.bytedance.sdk.openadsdk.mediation.Rct.jK.jK.gb().gq().gb(axVar, is);
        gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), "media_show", is, (com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY) null, axVar, new pFY() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.16
            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            public void gb(com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVar2) {
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            @NonNull
            public com.bytedance.sdk.openadsdk.mediation.Ofk.ax gb() {
                com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVarPFY = com.bytedance.sdk.openadsdk.mediation.Ofk.ax.pFY();
                com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar2 = axVar;
                axVarPFY.gb("media_show").gb("adn_preload", Integer.valueOf((axVar2 == null || !axVar2.YM()) ? 0 : 1)).gb("is_repeat", Integer.valueOf(z ? 1 : 0));
                gb.pFY(is, axVarPFY);
                return axVarPFY;
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            public JSONObject pFY() {
                JSONObject jSONObject = new JSONObject();
                try {
                    Map<String, Object> mediaExtraInfo = axVar.Czi().getMediaExtraInfo();
                    if (mediaExtraInfo.containsKey("adn_cid")) {
                        jSONObject.putOpt("creative_id", mediaExtraInfo.get("adn_cid"));
                    }
                } catch (Throwable unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void gb(final com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar, final Is is, final com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar) {
        gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), "media_show_fail_listen", is, (com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY) null, axVar, new pFY() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.19
            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            public void gb(com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVar2) {
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            @NonNull
            public com.bytedance.sdk.openadsdk.mediation.Ofk.ax gb() {
                com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVarPFY = com.bytedance.sdk.openadsdk.mediation.Ofk.ax.pFY();
                com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVarCzi = axVarPFY.Czi(1);
                com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar2 = gbVar;
                com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVarAx = axVarCzi.ax(gbVar2 != null ? gbVar2.ax : 0);
                com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar3 = gbVar;
                axVarAx.Is(gbVar3 != null ? gbVar3.gq : null).gb("media_show_fail_listen").gb("play_again", 0);
                gb.pFY(is, axVarPFY);
                com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar2 = axVar;
                if (axVar2 != null) {
                    axVarPFY.gb("sub_adn_name", axVar2.pn());
                }
                return axVarPFY;
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            public JSONObject pFY() {
                return new JSONObject();
            }
        });
    }

    public static void gb(final com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar, final Is is, final int i, final com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar) {
        gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), "media_reward_verify", is, (com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY) null, axVar, new pFY() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.20
            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            public void gb(com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVar2) {
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            @NonNull
            public com.bytedance.sdk.openadsdk.mediation.Ofk.ax gb() {
                int i2;
                com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVarPFY = com.bytedance.sdk.openadsdk.mediation.Ofk.ax.pFY();
                com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar2 = axVar;
                axVarPFY.gb("media_reward_verify").gb("adn_preload", Integer.valueOf((axVar2 == null || !axVar2.YM()) ? 0 : 1)).gb("reason", Integer.valueOf(i)).gb("play_again", 0);
                com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar2 = gbVar;
                if (gbVar2 != null && (i2 = gbVar2.gb) != 0 && i2 != 20000) {
                    axVarPFY.ax(i2).Is(gbVar.pFY);
                }
                com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar3 = axVar;
                if (axVar3 != null) {
                    axVarPFY.gb("sub_adn_name", axVar3.pn());
                }
                return axVarPFY;
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            public JSONObject pFY() {
                com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.gq gqVarBPf;
                JSONObject jSONObject = new JSONObject();
                Is is2 = is;
                if (is2 != null && (gqVarBPf = is2.BPf()) != null) {
                    try {
                        jSONObject.put("reward_callback_type", gqVarBPf.Db());
                        jSONObject.put("reward_start_time", gqVarBPf.Rct());
                    } catch (Throwable unused) {
                    }
                }
                return jSONObject;
            }
        });
    }

    public static void gb(final long j) {
        gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), "sdk_init", (Is) null, (com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY) null, (com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax) null, new pFY() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.21
            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            public void gb(com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVar) {
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            public JSONObject pFY() {
                return null;
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            @NonNull
            public com.bytedance.sdk.openadsdk.mediation.Ofk.ax gb() {
                String str;
                com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVarPFY = com.bytedance.sdk.openadsdk.mediation.Ofk.ax.pFY();
                axVarPFY.gb("sdk_init").ax(j);
                try {
                    Class.forName("com.unity3d.player.UnityPlayer");
                    str = "unity_pure";
                } catch (Throwable unused) {
                    str = null;
                }
                if (str != null) {
                    axVarPFY.gb("develop_type", str);
                }
                return axVarPFY;
            }
        });
    }

    public static void gb(final long j, final int i, final long j2, final long j3, final long j4, final long j5) {
        final int iGb = com.bytedance.sdk.openadsdk.mediation.id.gb.gb();
        gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), "sdk_init_end", (Is) null, (com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY) null, (com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax) null, new pFY() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.22
            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            public void gb(com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVar) {
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            @NonNull
            public com.bytedance.sdk.openadsdk.mediation.Ofk.ax gb() {
                com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVarPFY = com.bytedance.sdk.openadsdk.mediation.Ofk.ax.pFY();
                axVarPFY.gb("sdk_init_end");
                axVarPFY.gb(j);
                axVarPFY.ax(j2);
                axVarPFY.gb("adn_count", Integer.valueOf(iGb));
                return axVarPFY;
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            public JSONObject pFY() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("is_from_local_config", i);
                    jSONObject.put("adapter_version_list", com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.ax.gb().ax());
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("msdk_init_duration", j3);
                        jSONObject2.put("config_load_duration", j4);
                        jSONObject2.put("adn_init_duration", j5);
                    } catch (JSONException unused) {
                    }
                    jSONObject.put("init_time", jSONObject2);
                } catch (Throwable unused2) {
                }
                return jSONObject;
            }
        });
    }

    public static void gb(final boolean z) {
        gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), "get_config_start", (Is) null, (com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY) null, (com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax) null, new pFY() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.24
            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            public void gb(com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVar) {
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            public JSONObject pFY() {
                return null;
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            @NonNull
            public com.bytedance.sdk.openadsdk.mediation.Ofk.ax gb() {
                com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVarPFY = com.bytedance.sdk.openadsdk.mediation.Ofk.ax.pFY();
                axVarPFY.gb("get_config_start").gb("reason", Integer.valueOf(z ? com.bytedance.sdk.openadsdk.mediation.Rct.jK.jK.gb().gq().ZMn().jK("is_config_from_assert") ? 2 : 1 : 0));
                return axVarPFY;
            }
        });
    }

    public static void gb(final int i, final int i2, final long j, final boolean z, final boolean z2, final JSONObject jSONObject, final long j2, final int i3, final boolean z3) {
        gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), "get_config_final", (Is) null, (com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY) null, (com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax) null, new pFY() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.25
            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            public void gb(com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVar) {
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            @NonNull
            public com.bytedance.sdk.openadsdk.mediation.Ofk.ax gb() {
                com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVarPFY = com.bytedance.sdk.openadsdk.mediation.Ofk.ax.pFY();
                axVarPFY.Czi(i3).gb(j).gb("get_config_final").Ofk(i2).gb("reason", Integer.valueOf(z2 ? z ? z3 ? 2 : 1 : 0 : z ? z3 ? 5 : 4 : 3));
                if (com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().cP()) {
                    axVarPFY.gb("reason", Integer.valueOf(!z2 ? 1 : 0));
                }
                return axVarPFY;
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            public JSONObject pFY() {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("old_result", i);
                    com.bytedance.sdk.openadsdk.mediation.gq.Is.pFY.gb().pFY(jSONObject, jSONObject2);
                    jSONObject2.put("config_size", j2);
                } catch (Throwable unused) {
                }
                return jSONObject2;
            }
        });
    }

    public static void gb(final String str, final com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar) {
        gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), "custom_adn_init_fail", (Is) null, (com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY) null, (com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax) null, new pFY() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.28
            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            public void gb(com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVar) {
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            @NonNull
            public com.bytedance.sdk.openadsdk.mediation.Ofk.ax gb() {
                com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVarPFY = com.bytedance.sdk.openadsdk.mediation.Ofk.ax.pFY();
                com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar2 = gbVar;
                com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVarAx = axVarPFY.ax(gbVar2 != null ? gbVar2.gb : 0);
                com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar3 = gbVar;
                axVarAx.Is(gbVar3 != null ? gbVar3.pFY : null).jK(TextUtils.isEmpty(str) ? "" : str).gb("custom_adn_init_fail");
                return axVarPFY;
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            public JSONObject pFY() {
                return new JSONObject();
            }
        });
    }

    public static void gb(final long j, Is is, final boolean z, final int i) {
        gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), "synchronized_get_ad", is, (com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY) null, (com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax) null, new pFY() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.29
            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            public void gb(com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVar) {
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            @NonNull
            public com.bytedance.sdk.openadsdk.mediation.Ofk.ax gb() {
                com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVarPFY = com.bytedance.sdk.openadsdk.mediation.Ofk.ax.pFY();
                axVarPFY.gb("synchronized_get_ad");
                axVarPFY.gb(SystemClock.elapsedRealtime() - j);
                return axVarPFY;
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
            public JSONObject pFY() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("success", !z);
                    jSONObject.put("timeout", i);
                } catch (Throwable unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void gb(final Context context, final String str, final Is is, final com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY pfy, final com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar, final pFY pfy2) {
        if (gb) {
            if (gq.get() && pFY(str)) {
                return;
            }
            final long andIncrement = pFY.getAndIncrement();
            com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.Czi(new Ofk("pagm_log_save") { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.30
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar2;
                    try {
                        gb.pFY(context);
                        if (gb.pFY(str)) {
                            return;
                        }
                        com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY pfyJK = pfy;
                        if (pfyJK == null && (axVar2 = axVar) != null) {
                            pfyJK = axVar2.jK();
                        }
                        Context contextGb = context;
                        if (contextGb == null) {
                            contextGb = com.bytedance.sdk.openadsdk.mediation.gq.gb.gb();
                        }
                        JSONObject jSONObjectPFY = pfy2.pFY();
                        com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVarGb = pfy2.gb().gb(is, pfyJK, axVar, jSONObjectPFY);
                        pfy2.gb(axVarGb);
                        if (jSONObjectPFY == null) {
                            try {
                                jSONObjectPFY = new JSONObject();
                            } catch (JSONException unused) {
                            }
                        }
                        jSONObjectPFY.put("is_new_mediation", true);
                        jSONObjectPFY.putOpt("eventIndex", Long.valueOf(andIncrement));
                        jSONObjectPFY.putOpt("if_use_new_loglib", Boolean.TRUE);
                        axVarGb.gb("event_id", UUID.randomUUID().toString()).gb(jSONObjectPFY).pFY(contextGb);
                    } catch (OutOfMemoryError unused2) {
                    }
                }
            });
        }
    }
}
