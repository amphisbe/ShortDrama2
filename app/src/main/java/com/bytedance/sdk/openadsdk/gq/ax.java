package com.bytedance.sdk.openadsdk.gq;

import android.app.Application;
import android.text.TextUtils;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.Rct.pFY.ax;
import com.bytedance.sdk.openadsdk.core.lK;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.model.ixo;
import com.bytedance.sdk.openadsdk.gq.gb;
import com.bytedance.sdk.openadsdk.gq.pFY;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.UF;
import com.bytedance.sdk.openadsdk.utils.Xia;
import com.bytedance.sdk.openadsdk.utils.iwK;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.facebook.internal.NativeProtocol;
import com.pgl.ssdk.ces.out.DungeonFlag;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import com.smartdigimkt.f3.b;
import com.smartdigimkt.m6.a;
import com.smartdigimkt.x.g;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class ax {
    public static void ax(bwT bwt, String str, final long j) {
        gb(System.currentTimeMillis(), bwt, str, "load_feeling_duration", new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.gq.ax.6
            @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
            public JSONObject gb() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("duration", j);
                } catch (Throwable th) {
                    CJb.ax("TTAD.AdEvent", th.getMessage());
                }
                jSONObject.toString();
                return jSONObject;
            }
        });
    }

    @DungeonFlag
    private static void gq(final bwT bwt, final String str, final String str2, final JSONObject jSONObject) {
        if (bwt == null || TextUtils.isEmpty(str)) {
            return;
        }
        if (bwt.Xia() && "show".equals(str)) {
            return;
        }
        if ("show".equals(str)) {
            bwt.Czi(true);
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        gb(new com.bytedance.sdk.component.Ofk.Ofk("onShow") { // from class: com.bytedance.sdk.openadsdk.gq.ax.51
            @Override // java.lang.Runnable
            public void run() {
                final String strGb;
                if (com.bytedance.sdk.openadsdk.core.ZMn.gq().sF()) {
                    strGb = com.bytedance.sdk.openadsdk.core.LQ.gb.gb.gb((Application) com.bytedance.sdk.openadsdk.core.ZMn.gb()).gb(str2, DeviceUtils.gb(), bwt.ItR());
                } else {
                    strGb = "none";
                }
                ax.gb(jCurrentTimeMillis, bwt, str2, str, new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.gq.ax.51.1
                    @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
                    public JSONObject gb() {
                        Object obj;
                        try {
                            lK.pFY(bwt);
                            JSONObject jSONObject2 = new JSONObject();
                            try {
                                AnonymousClass51 anonymousClass51 = AnonymousClass51.this;
                                JSONObject jSONObject3 = jSONObject;
                                if (jSONObject3 != null) {
                                    jSONObject3.put("interaction_method", bwt.jtD());
                                    AnonymousClass51 anonymousClass512 = AnonymousClass51.this;
                                    jSONObject.put("real_interaction_method", bwt.HMo());
                                    jSONObject.put(b.Q, com.bytedance.sdk.openadsdk.core.ZMn.gq().Rct(String.valueOf(bwt.ItR())));
                                    jSONObject.put("au_show", strGb);
                                    AnonymousClass51 anonymousClass513 = AnonymousClass51.this;
                                    ax.pFY(bwt, jSONObject);
                                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                                } else {
                                    JSONObject jSONObject4 = new JSONObject();
                                    jSONObject4.put("interaction_method", bwt.jtD());
                                    jSONObject4.put("real_interaction_method", bwt.HMo());
                                    jSONObject4.put(b.Q, com.bytedance.sdk.openadsdk.core.ZMn.gq().Rct(String.valueOf(bwt.ItR())));
                                    jSONObject4.put("au_show", strGb);
                                    AnonymousClass51 anonymousClass514 = AnonymousClass51.this;
                                    ax.pFY(bwt, jSONObject);
                                    jSONObject2.put("ad_extra_data", jSONObject4.toString());
                                }
                                jSONObject2.putOpt("log_extra", bwt.Ii());
                                float fFloatValue = Double.valueOf((System.currentTimeMillis() / 1000) - bwt.GNs()).floatValue();
                                if (fFloatValue <= 0.0f) {
                                    fFloatValue = 0.0f;
                                }
                                jSONObject2.putOpt("show_time", Float.valueOf(fFloatValue));
                                jSONObject2.putOpt("ua_policy", Integer.valueOf(bwt.SJ()));
                                String strLm = bwt.lm();
                                if (!TextUtils.isEmpty(strLm) && !TextUtils.isEmpty(strLm)) {
                                    try {
                                        jSONObject2.put("ttdsp_price", Math.round(Float.parseFloat(strLm) * 100000.0f));
                                    } catch (Throwable th) {
                                        jSONObject2.put("ttdsp_price", 0);
                                        CJb.ax("TTAD.AdEvent", th.getMessage());
                                    }
                                }
                            } catch (Exception unused) {
                                return jSONObject2;
                            }
                            if (bwt.ZBj() == null) {
                                return jSONObject2;
                            }
                            try {
                                Object obj2 = bwt.ZBj().get(TTAdConstant.SDK_BIDDING_TYPE);
                                if (obj2 == null || Integer.parseInt(obj2.toString()) != 2 || (obj = bwt.ZBj().get("price")) == null) {
                                    return jSONObject2;
                                }
                                jSONObject2.put("ttdsp_price", Math.round(Double.parseDouble(obj.toString()) * 100000.0d));
                                return jSONObject2;
                            } catch (Throwable th2) {
                                CJb.gb("TTAD.AdEvent", "client bidding price error: ", th2);
                                return jSONObject2;
                            }
                            return jSONObject2;
                        } catch (Exception unused2) {
                            return null;
                        }
                    }
                });
                if ("show".equals(str)) {
                    if (!bwt.Rb()) {
                        if (bwt.uSv()) {
                            com.bytedance.sdk.openadsdk.core.Rct.pFY.ax.gb(bwt.sS(), new ax.pFY("show_urls", bwt));
                        } else {
                            ax.gb(bwt);
                        }
                    }
                    JSONObject jSONObject2 = jSONObject;
                    if (jSONObject2 != null) {
                        int iOptInt = jSONObject2.optInt("dynamic_show_type");
                        if (bwt.UF() == 1 && (iOptInt == 7 || iOptInt == 10)) {
                            com.bytedance.sdk.component.utils.id.gb().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.gq.ax.51.2
                                @Override // java.lang.Runnable
                                public void run() {
                                    JSONObject jSONObject3 = new JSONObject();
                                    try {
                                        jSONObject3.put("auto_click", true);
                                        AnonymousClass51 anonymousClass51 = AnonymousClass51.this;
                                        ax.pFY(bwt, str2, "click", jSONObject3);
                                    } catch (Exception unused) {
                                        CJb.ax("TTAD.AdEvent", "ugen click exception");
                                    }
                                }
                            }, com.bytedance.sdk.openadsdk.core.settings.Db.Bt().fOT());
                        }
                    }
                    com.bytedance.sdk.openadsdk.core.LQ.ax.gb(bwt, strGb);
                }
            }
        });
    }

    public static void jK(bwT bwt, final com.bytedance.sdk.openadsdk.kf.gb.gb gbVar, final String str) {
        gb(System.currentTimeMillis(), bwt, str, "web_behavior_click", new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.gq.ax.30
            @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
            public JSONObject gb() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("arbi_current_url", gbVar.ax());
                    jSONObject2.put("current_url_index", gbVar.gq());
                    jSONObject2.put("arbi_start_x", gbVar.jK());
                    jSONObject2.put("arbi_start_y", gbVar.cHk());
                    jSONObject2.put("click_duration", gbVar.Czi());
                    jSONObject2.put("is_trigger_jump", gbVar.Ofk());
                    jSONObject2.put("click_type", String.valueOf(gbVar.BPf()));
                    if (gbVar.gb() != -1) {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("hit_type", gbVar.gb());
                        jSONObject3.put("hit_extra", gbVar.pFY());
                        jSONObject2.put("pag_json_data", jSONObject3.toString());
                    }
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                } catch (Throwable th) {
                    CJb.ax("TTAD.AdEvent", "onWebBehaviorClick", th.getMessage());
                }
                return jSONObject;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void pFY(bwT bwt, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        if (!ixo.pFY(bwt) || !bwt.ksd()) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                gb(jSONObject2);
                jSONObject.put("pag_json_data", jSONObject2.toString());
                return;
            } catch (Throwable th) {
                CJb.ax(th.getMessage(), new Object[0]);
                return;
            }
        }
        try {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("is_new_playable", 1);
            gb(jSONObject3);
            jSONObject.put("pag_json_data", jSONObject3.toString());
        } catch (Throwable th2) {
            CJb.ax(th2.getMessage(), new Object[0]);
        }
    }

    public static void ax(bwT bwt, String str, final int i) {
        gb(System.currentTimeMillis(), bwt, str, "check_meta_more", new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.gq.ax.8
            @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
            public JSONObject gb() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject.put(NativeProtocol.BRIDGE_ARG_ERROR_CODE, i);
                    jSONObject.put("check_url", com.bytedance.sdk.openadsdk.core.settings.Db.Bt().ib());
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                    return jSONObject2;
                } catch (Throwable th) {
                    CJb.ax(th.toString(), new Object[0]);
                    return jSONObject2;
                }
            }
        });
    }

    public static void gb() {
        try {
            Class.forName(ax.class.getName());
        } catch (ClassNotFoundException unused) {
        }
    }

    public static void jK(bwT bwt, String str, JSONObject jSONObject) {
        gq(bwt, "activity_recreate", str, jSONObject);
    }

    public static class gb {
        public static void gb(String str, final JSONObject jSONObject, bwT bwt) {
            String strGb = iwK.gb(bwt);
            if (strGb == null) {
                return;
            }
            ax.gb(System.currentTimeMillis(), bwt, strGb + "_landingpage", str, new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.gq.ax.gb.1
                @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
                public JSONObject gb() {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("ad_extra_data", jSONObject.toString());
                    } catch (Throwable unused) {
                    }
                    return jSONObject2;
                }
            });
        }

        public static void gb(final int i, final int i2, bwT bwt) {
            String strGb = iwK.gb(bwt);
            if (strGb == null) {
                return;
            }
            ax.gb(System.currentTimeMillis(), bwt, strGb + "_landingpage", "local_res_hit_rate", new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.gq.ax.gb.2
                @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
                public JSONObject gb() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("all_times", i2);
                        jSONObject2.put("hit_times", i);
                        jSONObject.put("ad_extra_data", jSONObject2.toString());
                    } catch (Throwable unused) {
                    }
                    return jSONObject;
                }
            });
        }

        public static void gb(final long j, final bwT bwt, String str, final ILoader iLoader, final String str2) {
            if (str == null) {
                return;
            }
            ax.gb(System.currentTimeMillis(), bwt, str, "landingpage_init", new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.gq.ax.gb.3
                @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
                public JSONObject gb() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        int iGb = com.bytedance.sdk.openadsdk.Czi.pFY.gb().gb(iLoader, str2);
                        JSONObject jSONObject2 = new JSONObject();
                        JSONObject jSONObject3 = new JSONObject();
                        int i = 0;
                        jSONObject3.put(bwT.pFY, bwt.HSF() ? 1 : 0);
                        jSONObject2.put("pag_json_data", jSONObject3.toString());
                        jSONObject2.put("url", bwt.zC());
                        jSONObject2.put("channel_name", bwt.GUg());
                        if (!TextUtils.isEmpty(bwt.GUg()) && iGb > 0) {
                            i = 1;
                        }
                        jSONObject2.put("interceptor_status", i);
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("resource_count", iGb);
                        jSONObject2.put("resource_info", jSONObject4);
                        jSONObject.put("ad_extra_data", jSONObject2.toString());
                        jSONObject.put("duration", j);
                    } catch (Throwable unused) {
                    }
                    return jSONObject;
                }
            });
        }

        public static void gb(final int i, final int i2, final int i3, final int i4, final bwT bwt, String str, final int i5) {
            if (str == null || TextUtils.isEmpty(bwt.GUg())) {
                return;
            }
            ax.gb(System.currentTimeMillis(), bwt, str, "landing_page_resource_detail", new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.gq.ax.gb.4
                @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
                public JSONObject gb() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("next_url", bwt.zC());
                        jSONObject2.put("channel_name", bwt.GUg());
                        jSONObject2.put("preload_status", i <= 0 ? 0 : 2);
                        jSONObject2.put("first_page", i5);
                        jSONObject2.put("preload_h5_type", bwt.pst());
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("channel_response", i);
                        jSONObject3.put("failResourceCount", i2);
                        jSONObject3.put("successCount", i3);
                        jSONObject3.put("failCount", i4);
                        jSONObject2.put("resource_info", jSONObject3);
                        jSONObject.put("ad_extra_data", jSONObject2.toString());
                    } catch (Throwable unused) {
                    }
                    return jSONObject;
                }
            });
        }
    }

    public static void Czi(bwT bwt, String str, final JSONObject jSONObject) {
        gb(System.currentTimeMillis(), bwt, str, "click_next_ad_button", new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.gq.ax.47
            @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
            public JSONObject gb() {
                JSONObject jSONObject2 = new JSONObject();
                if (jSONObject != null) {
                    try {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("pag_json_data", jSONObject.toString());
                        jSONObject2.put("ad_extra_data", jSONObject3.toString());
                    } catch (Throwable unused) {
                    }
                }
                return jSONObject2;
            }
        });
    }

    public static void Ofk(bwT bwt, String str, final JSONObject jSONObject) {
        gb(System.currentTimeMillis(), bwt, str, "click_playable_button", new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.gq.ax.48
            @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
            public JSONObject gb() {
                JSONObject jSONObject2 = new JSONObject();
                if (jSONObject != null) {
                    try {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("pag_json_data", jSONObject.toString());
                        jSONObject2.put("ad_extra_data", jSONObject3.toString());
                    } catch (Throwable unused) {
                    }
                }
                return jSONObject2;
            }
        });
    }

    public static void ax(final bwT bwt, String str) {
        if (bwt == null || !bwT.ax(bwt) || bwt.ixo() == null) {
            return;
        }
        gb(System.currentTimeMillis(), bwt, str, "endcard_show", new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.gq.ax.25
            @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
            public JSONObject gb() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.putOpt("url", bwt.ixo().ax());
                    jSONObject2.putOpt("id", bwt.ixo().gb());
                    jSONObject2.putOpt("md5", bwt.ixo().pFY());
                    if (bwt.hZZ() != null) {
                        jSONObject2.putOpt("render_type", Integer.valueOf(bwt.hZZ().gq()));
                    }
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                } catch (Exception unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void cHk(bwT bwt, String str, final JSONObject jSONObject) {
        gb(System.currentTimeMillis(), bwt, str, "show_next_ad_hint", new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.gq.ax.46
            @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
            public JSONObject gb() {
                JSONObject jSONObject2 = new JSONObject();
                if (jSONObject != null) {
                    try {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("pag_json_data", jSONObject.toString());
                        jSONObject2.put("ad_extra_data", jSONObject3.toString());
                    } catch (Throwable unused) {
                    }
                }
                return jSONObject2;
            }
        });
    }

    public static void gb(bwT bwt, String str, final int i) {
        gb(System.currentTimeMillis(), bwt, str, "open_url_h5", new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.gq.ax.1
            @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
            public JSONObject gb() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.putOpt("render_type", "h5");
                    jSONObject2.putOpt("render_type_2", 0);
                    jSONObject2.putOpt("preload_status", Integer.valueOf(i));
                    jSONObject.putOpt("ad_extra_data", jSONObject2.toString());
                } catch (Exception unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void gb(final bwT bwt, String str) {
        gb(System.currentTimeMillis(), bwt, str, "endcard_load_start", new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.gq.ax.12
            @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
            public JSONObject gb() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    if (bwT.ax(bwt)) {
                        if (bwt.ixo() != null) {
                            jSONObject2.putOpt("url", bwt.ixo().ax());
                            jSONObject2.putOpt("id", bwt.ixo().gb());
                            jSONObject2.putOpt("md5", bwt.ixo().pFY());
                        }
                        if (bwt.hZZ() != null) {
                            jSONObject2.putOpt("render_type", 7);
                        }
                    } else {
                        jSONObject2.putOpt("url", bwt.hZZ().Rct());
                        jSONObject2.putOpt("style_id", bwt.lK());
                        if (bwt.hZZ() != null) {
                            jSONObject2.putOpt("render_type", 0);
                        }
                    }
                    jSONObject.putOpt("ad_extra_data", jSONObject2.toString());
                    return jSONObject;
                } catch (Exception e) {
                    CJb.ax(e.getMessage(), new Object[0]);
                    return jSONObject;
                }
            }
        });
    }

    public static void ax(bwT bwt, final com.bytedance.sdk.openadsdk.kf.gb.gb gbVar, final String str) {
        gb(System.currentTimeMillis(), bwt, str, "web_behavior_stay", new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.gq.ax.28
            @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
            public JSONObject gb() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("arbi_current_url", gbVar.ax());
                    jSONObject2.put("current_url_index", gbVar.gq());
                    jSONObject2.put("arbi_stay_duration", gbVar.pn());
                    jSONObject2.put("browsing_percentage", gbVar.kf());
                    jSONObject2.put("out_focus_scene", gbVar.YM());
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                } catch (Throwable th) {
                    CJb.ax("TTAD.AdEvent", "onWebBehaviorStay", th.getMessage());
                }
                return jSONObject;
            }
        });
    }

    public static void gb(final bwT bwt, String str, final long j) {
        gb(System.currentTimeMillis(), bwt, str, "endcard_load_finish", new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.gq.ax.22
            @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
            public JSONObject gb() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    if (bwT.ax(bwt)) {
                        if (bwt.ixo() != null) {
                            jSONObject2.putOpt("url", bwt.ixo().ax());
                            jSONObject2.putOpt("id", bwt.ixo().gb());
                            jSONObject2.putOpt("md5", bwt.ixo().pFY());
                        }
                        if (bwt.hZZ() != null) {
                            jSONObject2.putOpt("render_type", 7);
                        }
                    } else {
                        jSONObject2.putOpt("url", bwt.hZZ().Rct());
                        jSONObject2.putOpt("style_id", bwt.lK());
                        if (bwt.hZZ() != null) {
                            jSONObject2.putOpt("render_type", 0);
                        }
                    }
                    jSONObject.putOpt("ad_extra_data", jSONObject2.toString());
                    jSONObject.put("duration", j);
                    return jSONObject;
                } catch (Exception e) {
                    CJb.ax(e.getMessage(), new Object[0]);
                    return jSONObject;
                }
            }
        });
    }

    public static void ax(bwT bwt, final String str, final String str2, final JSONObject jSONObject) {
        if (bwt == null || jSONObject == null) {
            return;
        }
        gb(System.currentTimeMillis(), bwt, str, str2, new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.gq.ax.36
            @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
            public JSONObject gb() {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                } catch (JSONException unused) {
                }
                return jSONObject2;
            }
        });
    }

    public static void gb(final bwT bwt, String str, final long j, final int i, final String str2, final String str3) {
        gb(System.currentTimeMillis(), bwt, str, "endcard_load_fail", new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.gq.ax.33
            @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
            public JSONObject gb() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    if (bwT.ax(bwt)) {
                        if (bwt.ixo() != null) {
                            jSONObject2.putOpt("url", bwt.ixo().ax());
                            jSONObject2.putOpt("id", bwt.ixo().gb());
                            jSONObject2.putOpt("md5", bwt.ixo().pFY());
                        }
                        if (bwt.hZZ() != null) {
                            jSONObject2.putOpt("render_type", 7);
                        }
                    } else {
                        jSONObject2.putOpt("url", bwt.hZZ().Rct());
                        jSONObject2.putOpt("style_id", bwt.lK());
                        if (!TextUtils.isEmpty(str3)) {
                            jSONObject2.putOpt("error_url", str3);
                        }
                        if (bwt.hZZ() != null) {
                            jSONObject2.putOpt("render_type", 0);
                        }
                    }
                    jSONObject2.put(NativeProtocol.BRIDGE_ARG_ERROR_CODE, i);
                    jSONObject2.put("error_msg", str2);
                    jSONObject.putOpt("ad_extra_data", jSONObject2.toString());
                    jSONObject.put("duration", j);
                    return jSONObject;
                } catch (Exception e) {
                    CJb.ax(e.getMessage(), new Object[0]);
                    return jSONObject;
                }
            }
        });
    }

    public static void gq(final bwT bwt, final String str, final int i) {
        gb(System.currentTimeMillis(), bwt, str, "material_status", new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.gq.ax.13
            @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
            public JSONObject gb() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("trigger_type", i);
                    jSONObject3.put("image_mode", bwt.ZU());
                    jSONObject.put("pag_json_data", jSONObject3.toString());
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                    jSONObject.toString();
                } catch (Throwable unused) {
                }
                return jSONObject2;
            }
        });
    }

    public static void ax(bwT bwt, final String str, final JSONObject jSONObject) {
        gb(System.currentTimeMillis(), bwt, str, pFY.cHk, new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.gq.ax.38
            @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
            public JSONObject gb() {
                JSONObject jSONObject2 = new JSONObject();
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put("pag_json_data", jSONObject);
                    jSONObject2.put("ad_extra_data", jSONObject3);
                } catch (JSONException unused) {
                }
                String str2 = pFY.gb;
                return jSONObject2;
            }
        });
    }

    public static void gb(final bwT bwt, String str, final long j, final int i, final int i2) {
        gb(System.currentTimeMillis(), bwt, str, a.r.v, new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.gq.ax.44
            @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
            public JSONObject gb() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.putOpt("render_type", "h5");
                    jSONObject2.putOpt("render_type_2", 0);
                    jSONObject2.putOpt("interaction_method", Integer.valueOf(bwt.jtD()));
                    jSONObject2.put("first_page", i2);
                    jSONObject2.put("preload_h5_type", bwt.pst());
                    int i3 = i;
                    if (i3 >= 0) {
                        jSONObject2.putOpt("preload_status", Integer.valueOf(i3));
                    }
                    jSONObject.putOpt("ad_extra_data", jSONObject2.toString());
                    jSONObject.put("duration", Math.min(j, 600000L));
                } catch (Exception unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void gq(bwT bwt, final com.bytedance.sdk.openadsdk.kf.gb.gb gbVar, final String str) {
        gb(System.currentTimeMillis(), bwt, str, "web_behavior_scroll", new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.gq.ax.29
            @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
            public JSONObject gb() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("arbi_current_url", gbVar.ax());
                    jSONObject2.put("current_url_index", gbVar.gq());
                    jSONObject2.put("trigger_scroll_x", gbVar.id());
                    jSONObject2.put("trigger_scroll_y", gbVar.LQ());
                    jSONObject2.put("arbi_offset_y", gbVar.Is());
                    jSONObject2.put("scroll_type", gbVar.Rct());
                    jSONObject2.put("scroll_duration", gbVar.Db());
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                } catch (Throwable th) {
                    CJb.ax("TTAD.AdEvent", "onWebBehaviorScroll", th.getMessage());
                }
                return jSONObject;
            }
        });
    }

    public static void gb(String str, bwT bwt, String str2, final Map<String, Object> map) {
        gb(System.currentTimeMillis(), bwt, str2, str, new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.gq.ax.49
            @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
            public JSONObject gb() {
                JSONObject jSONObject = new JSONObject();
                try {
                    if (map != null) {
                        JSONObject jSONObject2 = new JSONObject();
                        for (Map.Entry entry : map.entrySet()) {
                            jSONObject2.put((String) entry.getKey(), entry.getValue());
                        }
                        jSONObject.put("ad_extra_data", jSONObject2.toString());
                    }
                } catch (Exception unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void gq(bwT bwt, String str, JSONObject jSONObject) {
        if (bwt == null) {
            return;
        }
        gb(bwt, str, -1L, jSONObject);
    }

    public static void gb(long j, bwT bwt, String str, String str2, final JSONObject jSONObject, Czi czi, com.bytedance.sdk.openadsdk.gq.pFY.gb gbVar) {
        gb(j, bwt, str, str2, new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.gq.ax.50
            @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
            public JSONObject gb() {
                return jSONObject;
            }
        });
    }

    @DungeonFlag
    public static void gb(bwT bwt, String str, JSONObject jSONObject) {
        gq(bwt, "show", str, jSONObject);
    }

    private static void gb(JSONObject jSONObject) {
        try {
            JSONObject jSONObjectGb = Ofk.gb();
            if (jSONObjectGb != null) {
                Iterator<String> itKeys = jSONObjectGb.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject.put(next, jSONObjectGb.get(next));
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static void pFY(bwT bwt, String str, final long j) {
        if (bwt != null && j > 0 && j < 200000) {
            gb(System.currentTimeMillis(), bwt, str, "video_click_duration", new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.gq.ax.3
                @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
                public JSONObject gb() {
                    JSONObject jSONObject = new JSONObject();
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject.put("video_click_duration_time", j);
                        jSONObject2.put("ad_extra_data", jSONObject.toString());
                    } catch (Throwable unused) {
                    }
                    return jSONObject2;
                }
            });
        }
    }

    public static void pFY(bwT bwt, String str, final int i) {
        gb(System.currentTimeMillis(), bwt, str, "check_meta", new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.gq.ax.7
            @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
            public JSONObject gb() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject.put(NativeProtocol.BRIDGE_ARG_ERROR_CODE, i);
                    jSONObject.put("check_url", com.bytedance.sdk.openadsdk.core.settings.Db.Bt().ib());
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                    return jSONObject2;
                } catch (Throwable th) {
                    CJb.ax(th.toString(), new Object[0]);
                    return jSONObject2;
                }
            }
        });
    }

    public static void pFY(final bwT bwt, String str) {
        gb(System.currentTimeMillis(), bwt, str, "picture_click", new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.gq.ax.14
            @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
            public JSONObject gb() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject.put("ad_slot_type", bwt.azh());
                    jSONObject.put("interaction_method", bwt.jtD());
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                    return jSONObject2;
                } catch (Throwable th) {
                    CJb.ax(th.toString(), new Object[0]);
                    return jSONObject2;
                }
            }
        });
    }

    public static void pFY(bwT bwt, String str, String str2, final JSONObject jSONObject) {
        gb(System.currentTimeMillis(), bwt, str, str2, new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.gq.ax.18
            @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
            public JSONObject gb() {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    JSONObject jSONObject3 = jSONObject;
                    if (jSONObject3 != null) {
                        jSONObject2.put("ad_extra_data", jSONObject3.toString());
                    }
                } catch (Exception unused) {
                }
                return jSONObject2;
            }
        });
    }

    public static void pFY(final long j, final bwT bwt, String str, final String str2) {
        gb(System.currentTimeMillis(), bwt, str, "endcard_feeling_duraion", new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.gq.ax.24
            @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
            public JSONObject gb() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject.put("duration", j);
                    if (bwT.ax(bwt)) {
                        if (bwt.ixo() != null) {
                            jSONObject2.putOpt("url", bwt.ixo().ax());
                            jSONObject2.putOpt("id", bwt.ixo().gb());
                            jSONObject2.putOpt("md5", bwt.ixo().pFY());
                        }
                        jSONObject2.putOpt(TypedValues.TransitionType.S_FROM, str2);
                        if (bwt.hZZ() != null) {
                            jSONObject2.putOpt("render_type", 7);
                        }
                    } else {
                        jSONObject2.put("url", bwt.hZZ().Rct());
                        jSONObject2.put("style_id", bwt.lK());
                        if (bwt.hZZ() != null) {
                            jSONObject2.putOpt("render_type", 0);
                        }
                    }
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                    return jSONObject;
                } catch (Exception e) {
                    CJb.ax(e.getMessage(), new Object[0]);
                    return jSONObject;
                }
            }
        });
    }

    public static void gb(bwT bwt) {
        if (TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.Rct.gb(com.bytedance.sdk.openadsdk.core.ZMn.gb()))) {
            return;
        }
        com.bytedance.sdk.openadsdk.gq.gb.gq.gb(com.bytedance.sdk.openadsdk.Wm.gb.gb(bwt.sS(), true), 1, bwt.yP());
    }

    public static void pFY(bwT bwt, final com.bytedance.sdk.openadsdk.kf.gb.gb gbVar, final String str) {
        gb(System.currentTimeMillis(), bwt, str, "web_behavior_load", new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.gq.ax.27
            @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
            public JSONObject gb() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("arbi_current_url", gbVar.ax());
                    jSONObject2.put("current_url_index", gbVar.gq());
                    jSONObject2.put("arbi_load_duration", gbVar.fw());
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                } catch (Throwable th) {
                    CJb.ax("TTAD.AdEvent", "onWebBehaviorLoad", th.getMessage());
                }
                return jSONObject;
            }
        });
    }

    public static void pFY(bwT bwt, String str, String str2, final JSONObject jSONObject, final long j) {
        if (bwt == null || jSONObject == null) {
            return;
        }
        gb(System.currentTimeMillis(), bwt, str, str2, new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.gq.ax.35
            @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
            public JSONObject gb() {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                    jSONObject2.put("duration", j);
                } catch (Throwable unused) {
                }
                return jSONObject2;
            }
        });
    }

    public static void pFY(bwT bwt, final String str, final JSONObject jSONObject) {
        gb(System.currentTimeMillis(), bwt, str, pFY.jK, new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.gq.ax.37
            @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
            public JSONObject gb() {
                JSONObject jSONObject2 = new JSONObject();
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put("pag_json_data", jSONObject);
                    jSONObject2.put("ad_extra_data", jSONObject3);
                } catch (JSONException unused) {
                }
                String str2 = pFY.gb;
                return jSONObject2;
            }
        });
    }

    public static void pFY(bwT bwt, String str, int i, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("type", i);
        } catch (JSONException unused) {
        }
        pFY(bwt, str, "download_app_ad_track", jSONObject);
    }

    @DungeonFlag
    public static void gb(final String str, final bwT bwt, final String str2, final Czi czi) {
        if (bwt == null || czi == null || !czi.gb()) {
            return;
        }
        gb(System.currentTimeMillis(), bwt, str2, "ad_show_time", new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.gq.ax.52
            @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
            public JSONObject gb() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("duration", str);
                    Czi czi2 = czi;
                    if (czi2 != null && czi2.pFY() != null) {
                        JSONObject jSONObjectPFY = czi.pFY();
                        if (str2.equals("open_ad")) {
                            jSONObjectPFY.put("is_icon_only", bwt.lw() ? 1 : 0);
                        }
                        jSONObject.put("ad_extra_data", jSONObjectPFY.toString());
                    }
                } catch (Throwable unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void gb(final bwT bwt, final String str, final Xia xia) {
        if (bwt == null) {
            return;
        }
        final long jGq = xia.gq();
        gb(System.currentTimeMillis(), bwt, str, "stay_duration", new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.gq.ax.2
            @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
            public JSONObject gb() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject.put("click_stay_time", jGq);
                    jSONObject.put(g.K, xia.gb);
                    if (str.equals("open_ad")) {
                        jSONObject.put("is_icon_only", bwt.lw() ? 1 : 0);
                    }
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                } catch (Throwable unused) {
                }
                return jSONObject2;
            }
        });
    }

    public static void gb(bwT bwt, final String str, final int i, final String str2, final long j, final boolean z, final int i2, final long j2) {
        gb(System.currentTimeMillis(), bwt, str, pFY.gq, new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.gq.ax.4
            @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
            public JSONObject gb() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject.put("invisible_scene", i);
                    jSONObject.put("arbi_current_url", str2);
                    jSONObject.put("loading_visible_time", j);
                    jSONObject.put("arbi_trigger_start", z);
                    jSONObject.put("arbi_convert_count", i2);
                    jSONObject.put("loading_start_timestamp", j2);
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                } catch (Throwable th) {
                    CJb.ax(th.toString(), new Object[0]);
                }
                return jSONObject2;
            }
        });
    }

    public static void gb(bwT bwt, String str, final long j, final boolean z) {
        gb(System.currentTimeMillis(), bwt, str, "lp_loading", new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.gq.ax.5
            @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
            public JSONObject gb() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject.put("if_lp_loading_success", z ? 1 : 2);
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                    jSONObject2.put("duration", j);
                    return jSONObject2;
                } catch (Throwable th) {
                    CJb.ax(th.toString(), new Object[0]);
                    return jSONObject2;
                }
            }
        });
    }

    public static void gb(bwT bwt, final String str, final int i, final String str2, final int i2) {
        gb(System.currentTimeMillis(), bwt, str, pFY.gb, new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.gq.ax.9
            @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
            public JSONObject gb() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject.put(TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, i);
                    jSONObject.put("arbi_current_url", str2);
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("new_index", i2);
                    jSONObject.put("pag_json_data", jSONObject3.toString());
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                } catch (Throwable th) {
                    CJb.ax(th.toString(), new Object[0]);
                }
                return jSONObject2;
            }
        });
    }

    public static void gb(bwT bwt, final String str, final int i, final String str2, final float f) {
        gb(System.currentTimeMillis(), bwt, str, pFY.pFY, new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.gq.ax.10
            @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
            public JSONObject gb() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject.put(TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, i);
                    jSONObject.put("arbi_current_url", str2);
                    jSONObject.put("arbi_load_duration", f);
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                } catch (Throwable th) {
                    CJb.ax(th.toString(), new Object[0]);
                }
                return jSONObject2;
            }
        });
    }

    public static void gb(bwT bwt, final String str, final int i, final String str2, final String str3, final int i2) {
        gb(System.currentTimeMillis(), bwt, str, pFY.ax, new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.gq.ax.11
            @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
            public JSONObject gb() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject.put(TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, i);
                    jSONObject.put("arbi_current_url", str2);
                    jSONObject.put(AppLovinWebViewActivity.INTENT_EXTRA_KEY_LOAD_URL, str3);
                    jSONObject.put("url_flag", i2);
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                } catch (Throwable th) {
                    CJb.ax(th.toString(), new Object[0]);
                }
                return jSONObject2;
            }
        });
    }

    @DungeonFlag
    public static void gb(final String str, final bwT bwt, final com.bytedance.sdk.openadsdk.core.model.Rct rct, final String str2, final boolean z, final Map<String, Object> map, final int i) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        gb(new com.bytedance.sdk.component.Ofk.Ofk("onClick") { // from class: com.bytedance.sdk.openadsdk.gq.ax.15
            @Override // java.lang.Runnable
            public void run() {
                bwT bwt2 = bwt;
                if (bwt2 == null) {
                    return;
                }
                ax.gb(jCurrentTimeMillis, bwt2, str2, str, new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.gq.ax.15.1
                    @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
                    public JSONObject gb() {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            com.bytedance.sdk.openadsdk.core.model.Rct rct2 = rct;
                            if (rct2 != null) {
                                JSONObject jSONObjectGb = rct2.gb();
                                jSONObjectGb.put("is_valid", z);
                                int i2 = i;
                                if (i2 > 0 && i2 <= 2) {
                                    jSONObjectGb.put("user_behavior_type", i2);
                                }
                                Map map2 = map;
                                if (map2 != null) {
                                    if (map2.containsKey("duration")) {
                                        jSONObject.put("duration", map.get("duration"));
                                    }
                                    for (Map.Entry entry : map.entrySet()) {
                                        if (!"duration".equals(entry.getKey())) {
                                            jSONObjectGb.put((String) entry.getKey(), entry.getValue());
                                        }
                                    }
                                }
                                jSONObjectGb.put("interaction_method", bwt.jtD());
                                if (str2.equals("open_ad")) {
                                    jSONObjectGb.put("is_icon_only", bwt.lw() ? 1 : 0);
                                }
                                jSONObject.put("ad_extra_data", jSONObjectGb.toString());
                            }
                            jSONObject.putOpt("log_extra", bwt.Ii());
                            float fFloatValue = Double.valueOf((System.currentTimeMillis() / 1000) - bwt.GNs()).floatValue();
                            if (fFloatValue <= 0.0f) {
                                fFloatValue = 0.0f;
                            }
                            jSONObject.putOpt("show_time", Float.valueOf(fFloatValue));
                            jSONObject.putOpt("ua_policy", Integer.valueOf(bwt.SJ()));
                        } catch (Exception unused) {
                        }
                        return jSONObject;
                    }
                });
                if (!TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.Rct.gb(com.bytedance.sdk.openadsdk.core.ZMn.gb())) && "click".equals(str)) {
                    com.bytedance.sdk.openadsdk.gq.gb.gq.gb(com.bytedance.sdk.openadsdk.Wm.gb.gb(bwt.xRg(), true), 2, bwt.yP());
                }
                if ("click".equals(str)) {
                    lK.ax(bwt);
                }
            }
        });
    }

    public static void gb(bwT bwt, String str, String str2, final JSONObject jSONObject) {
        gb(System.currentTimeMillis(), bwt, str, str2, new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.gq.ax.16
            @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
            public JSONObject gb() {
                if (jSONObject == null) {
                    return null;
                }
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                    if (jSONObject.has("duration")) {
                        jSONObject2.put("duration", jSONObject.get("duration"));
                        return jSONObject2;
                    }
                } catch (Exception e) {
                    CJb.ax("TTAD.AdEvent", e.getMessage());
                }
                return jSONObject2;
            }
        });
        if ("click".equals(str2)) {
            lK.ax(bwt);
        }
    }

    public static void gb(bwT bwt, String str, final String str2, final long j, final int i, JSONObject jSONObject, final Czi czi) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        final JSONObject jSONObject2 = jSONObject;
        gb(System.currentTimeMillis(), bwt, str, str2, new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.gq.ax.17
            @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
            public JSONObject gb() {
                Czi czi2;
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put("duration", j);
                    jSONObject3.put("percent", i);
                    if (("feed_break".equals(str2) || "feed_over".equals(str2)) && (czi2 = czi) != null) {
                        czi2.gb(jSONObject2);
                    }
                    jSONObject3.put("ad_extra_data", jSONObject2.toString());
                } catch (Throwable unused) {
                }
                return jSONObject3;
            }
        });
    }

    public static void gb(bwT bwt, String str, String str2, final JSONObject jSONObject, final long j) {
        gb(System.currentTimeMillis(), bwt, str, str2, new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.gq.ax.19
            @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
            public JSONObject gb() {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    JSONObject jSONObject3 = jSONObject;
                    if (jSONObject3 != null) {
                        jSONObject2.put("ad_extra_data", jSONObject3.toString());
                    }
                    jSONObject2.put("duration", j);
                } catch (Exception unused) {
                }
                return jSONObject2;
            }
        });
    }

    public static void gb(final bwT bwt, String str, String str2, final Map<String, Object> map) {
        gb(System.currentTimeMillis(), bwt, str, str2, new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.gq.ax.20
            @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
            public JSONObject gb() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    Map map2 = map;
                    if (map2 != null) {
                        for (Map.Entry entry : map2.entrySet()) {
                            jSONObject2.put((String) entry.getKey(), entry.getValue());
                        }
                        Object obj = map.get("duration");
                        if (obj instanceof Long) {
                            jSONObject.put("duration", obj);
                        }
                    }
                    jSONObject2.put("dp_creative_type", bwt.dk());
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                } catch (Exception unused) {
                }
                return jSONObject;
            }
        });
    }

    @DungeonFlag
    public static void gb(long j, bwT bwt, String str, String str2) {
        gb(j, bwt, str, str2, (com.bytedance.sdk.openadsdk.kf.ax.gb) null);
    }

    @DungeonFlag
    public static void gb(final long j, final bwT bwt, final String str, final String str2, final com.bytedance.sdk.openadsdk.kf.ax.gb gbVar) {
        if (bwt == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || gb(bwt.jnv(), str2)) {
            return;
        }
        gb(new com.bytedance.sdk.component.Ofk.Ofk(str2) { // from class: com.bytedance.sdk.openadsdk.gq.ax.21
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject;
                try {
                    com.bytedance.sdk.openadsdk.kf.ax.gb gbVar2 = gbVar;
                    if (gbVar2 != null) {
                        jSONObject = gbVar2.gb();
                        if (jSONObject == null) {
                            try {
                                jSONObject = new JSONObject();
                            } catch (Exception unused) {
                            }
                        }
                    } else {
                        jSONObject = new JSONObject();
                    }
                    jSONObject.putOpt("log_extra", bwt.Ii());
                    jSONObject.putOpt("ua_policy", Integer.valueOf(bwt.SJ()));
                } catch (Exception unused2) {
                    jSONObject = null;
                }
                new gb.C0284gb(j, bwt).pFY(str).ax(str2).jK(bwt.yP()).Ofk(bwt.Dy()).gb(bwt.Oft()).gb(jSONObject).Czi(bwt.fx()).gb((com.bytedance.sdk.openadsdk.gq.pFY.gb) null);
            }
        });
    }

    public static void gb(bwT bwt, String str, final String str2, final com.bytedance.sdk.openadsdk.kf.ax.gb gbVar) {
        gb(System.currentTimeMillis(), bwt, str, "playable_track", new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.gq.ax.23
            @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
            public JSONObject gb() {
                JSONObject jSONObject;
                JSONObject jSONObject2 = new JSONObject();
                try {
                    com.bytedance.sdk.openadsdk.kf.ax.gb gbVar2 = gbVar;
                    if (gbVar2 == null || (jSONObject = gbVar2.gb()) == null) {
                        jSONObject = new JSONObject();
                    }
                    jSONObject.put("is_new_playable", 1);
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("pag_json_data", jSONObject.toString());
                    jSONObject3.put("playable_event", str2);
                    jSONObject2.put("ad_extra_data", jSONObject3.toString());
                } catch (Exception unused) {
                }
                return jSONObject2;
            }
        });
    }

    public static void gb(bwT bwt, final com.bytedance.sdk.openadsdk.kf.gb.gb gbVar, final String str) {
        gb(System.currentTimeMillis(), bwt, str, "web_behavior_keyword", new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.gq.ax.26
            @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
            public JSONObject gb() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("arbi_current_url", gbVar.ax());
                    jSONObject2.put("keyword", gbVar.ZMn());
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                } catch (Throwable th) {
                    CJb.ax("TTAD.AdEvent", "onWebBehaviorKeyword", th.getMessage());
                }
                return jSONObject;
            }
        });
    }

    public static void gb(final long j, final bwT bwt, String str) {
        if (bwt == null || !bwT.ax(bwt) || bwt.ixo() == null) {
            return;
        }
        gb(System.currentTimeMillis(), bwt, str, "endcard_close", new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.gq.ax.31
            @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
            public JSONObject gb() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.putOpt("url", bwt.ixo().ax());
                    jSONObject2.putOpt("id", bwt.ixo().gb());
                    jSONObject2.putOpt("md5", bwt.ixo().pFY());
                    if (bwt.hZZ() != null) {
                        jSONObject2.putOpt("render_type", Integer.valueOf(bwt.hZZ().gq()));
                    }
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                    jSONObject.put("duration", j);
                    return jSONObject;
                } catch (Exception e) {
                    CJb.ax(e.getMessage(), new Object[0]);
                    return jSONObject;
                }
            }
        });
    }

    public static void gb(bwT bwt, String str, final String str2) {
        gb(System.currentTimeMillis(), bwt, str, "show_error", new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.gq.ax.32
            @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
            public JSONObject gb() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.putOpt("error_msg", str2);
                    jSONObject.putOpt("ad_extra_data", jSONObject2.toString());
                } catch (Exception unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void gb(bwT bwt, String str, String str2, final long j, final JSONObject jSONObject) {
        if (bwt == null || jSONObject == null) {
            return;
        }
        gb(System.currentTimeMillis(), bwt, str, str2, new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.gq.ax.34
            @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
            public JSONObject gb() {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("duration", j);
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                    return jSONObject2;
                } catch (Exception e) {
                    CJb.ax("TTAD.AdEvent", e.getMessage());
                    return jSONObject2;
                }
            }
        });
    }

    public static void gb(String str, long j) {
        com.bytedance.sdk.openadsdk.core.Czi.ax.gb(str, j);
    }

    @DungeonFlag
    public static void gb(final bwT bwt, final String str, final String str2, final String str3, final long j, final long j2, final JSONObject jSONObject, final boolean z) {
        if (bwt == null || gb(bwt.jnv(), str3)) {
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        gb(new com.bytedance.sdk.component.Ofk.Ofk("sendJsAdEvent") { // from class: com.bytedance.sdk.openadsdk.gq.ax.39
            @Override // java.lang.Runnable
            public void run() {
                JSONArray jSONArrayOptJSONArray;
                String strOft = bwt.Oft();
                if (jSONObject != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        String strOptString = jSONObject.optString("ad_extra_data");
                        if (!TextUtils.isEmpty(strOptString)) {
                            jSONObject2 = PangleNetworkBridge.jsonObjectInit(strOptString);
                        }
                        if (!"click".equals(str3)) {
                            jSONObject2.put(DeviceRequestsHelper.DEVICE_INFO_DEVICE, DeviceUtils.Czi(com.bytedance.sdk.openadsdk.core.ZMn.gb()).toString());
                        }
                        if ("click".equals(str3)) {
                            if (z) {
                                jSONObject2.put("click_scence", 1);
                            } else if (ixo.pFY(bwt)) {
                                jSONObject2.put("click_scence", 3);
                            }
                        }
                        if (bwt.ksd()) {
                            try {
                                JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("pag_json_data");
                                if (jSONObjectOptJSONObject == null) {
                                    jSONObjectOptJSONObject = new JSONObject();
                                }
                                jSONObjectOptJSONObject.put("is_new_playable", 1);
                                if (bwt.xLV()) {
                                    jSONObjectOptJSONObject.put("is_pre_render", 1);
                                }
                                jSONObject2.put("pag_json_data", jSONObjectOptJSONObject.toString());
                            } catch (Throwable unused) {
                            }
                        }
                        int i = 0;
                        if (com.bytedance.sdk.openadsdk.Db.gb.ax(bwt)) {
                            JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("pag_json_data");
                            if (jSONObjectOptJSONObject2 == null) {
                                jSONObjectOptJSONObject2 = new JSONObject();
                            }
                            jSONObjectOptJSONObject2.put("is_lp_pre_render", bwt.DND() ? 1 : 0);
                            jSONObject2.put("pag_json_data", jSONObjectOptJSONObject2.toString());
                        }
                        jSONObject.put("ad_extra_data", jSONObject2.toString());
                        jSONObject.put(ViewHierarchyConstants.TAG_KEY, str2);
                        int iOptInt = jSONObject2.optInt("agg_request_type", -1);
                        if (z && iOptInt == 2) {
                            strOft = jSONObject2.optString("app_log_url");
                        }
                        if ("click".equals(str3)) {
                            lK.ax(bwt);
                            float fFloatValue = Double.valueOf((System.currentTimeMillis() / 1000) - bwT.pFY(jSONObject.optString("log_extra"))).floatValue();
                            JSONObject jSONObject3 = jSONObject;
                            if (fFloatValue <= 0.0f) {
                                fFloatValue = 0.0f;
                            }
                            jSONObject3.putOpt("show_time", Float.valueOf(fFloatValue));
                            if (!TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.Rct.gb(com.bytedance.sdk.openadsdk.core.ZMn.gb()))) {
                                if (z && iOptInt == 2) {
                                    JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("click_tracking_url");
                                    if (jSONArrayOptJSONArray2 != null) {
                                        ArrayList arrayList = new ArrayList();
                                        while (i < jSONArrayOptJSONArray2.length()) {
                                            arrayList.add(jSONArrayOptJSONArray2.optString(i));
                                            i++;
                                        }
                                        com.bytedance.sdk.openadsdk.gq.gb.gq.gb(com.bytedance.sdk.openadsdk.Wm.gb.gb(arrayList, true), 2, String.valueOf(j));
                                    }
                                } else {
                                    bwT bwt2 = bwt;
                                    if (bwt2 != null) {
                                        com.bytedance.sdk.openadsdk.gq.gb.gq.gb(com.bytedance.sdk.openadsdk.Wm.gb.gb(bwt2.xRg(), true), 2, bwt.yP());
                                    }
                                }
                            }
                        } else if ("show".equals(str3) && !TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.Rct.gb(com.bytedance.sdk.openadsdk.core.ZMn.gb())) && z && iOptInt == 2 && (jSONArrayOptJSONArray = jSONObject2.optJSONArray("show_tracking_url")) != null) {
                            ArrayList arrayList2 = new ArrayList();
                            while (i < jSONArrayOptJSONArray.length()) {
                                arrayList2.add(jSONArrayOptJSONArray.optString(i));
                                i++;
                            }
                            com.bytedance.sdk.openadsdk.gq.gb.gq.gb(com.bytedance.sdk.openadsdk.Wm.gb.gb(arrayList2, true), 1, String.valueOf(j));
                        }
                    } catch (Exception unused2) {
                    }
                }
                new gb.C0284gb(jCurrentTimeMillis, bwt).gq(str).pFY(str2).ax(str3).jK(String.valueOf(j)).cHk(String.valueOf(j2)).gb(strOft).gb(jSONObject).Ofk(bwt.Dy()).Czi(bwt.fx()).gb((com.bytedance.sdk.openadsdk.gq.pFY.gb) null);
            }
        });
    }

    public static void gb(bwT bwt, String str, final long j, final JSONObject jSONObject) {
        gb(System.currentTimeMillis(), bwt, "open_ad", str, new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.gq.ax.40
            @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
            public JSONObject gb() {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    long j2 = j;
                    if (j2 != -1) {
                        jSONObject2.put("duration", j2);
                    }
                    JSONObject jSONObject3 = jSONObject;
                    if (jSONObject3 != null) {
                        jSONObject2.put("ad_extra_data", jSONObject3.toString());
                        return jSONObject2;
                    }
                    jSONObject2.put("ad_extra_data", new JSONObject().toString());
                    return jSONObject2;
                } catch (Exception e) {
                    CJb.ax("TTAD.AdEvent", e.getMessage());
                    return jSONObject2;
                }
            }
        });
    }

    public static void gb(final com.bytedance.sdk.component.Ofk.Ofk ofk) {
        if (ofk == null) {
            return;
        }
        if (UF.cHk()) {
            com.bytedance.sdk.component.utils.id.gb().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.gq.ax.41
                @Override // java.lang.Runnable
                public void run() {
                    UF.pFY(ofk, 10);
                }
            });
        } else if (!UF.Czi()) {
            UF.pFY(ofk, 10);
        } else {
            ofk.run();
        }
    }

    public static void gb(final com.bytedance.sdk.openadsdk.kf.gb.pFY pfy) {
        if (pfy == null || pfy.pFY() == null) {
            return;
        }
        final bwT bwtPFY = pfy.pFY();
        final int iKq = bwtPFY.Kq();
        if (iKq == 2 || iKq == 8 || (iwK.gq(bwtPFY) && pFY.gb.gq.equals(pfy.gb()))) {
            gb(System.currentTimeMillis(), bwtPFY, pfy.ax(), "open_browser", new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.gq.ax.42
                @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
                public JSONObject gb() {
                    JSONArray jSONArrayOptJSONArray;
                    JSONObject jSONObject = new JSONObject();
                    try {
                        int iGq = pfy.gq();
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("count", iwK.LQ(com.bytedance.sdk.openadsdk.core.ZMn.gb()));
                        jSONObject2.put("interceptor", iGq);
                        jSONObject2.put("success", pfy.jK());
                        jSONObject2.put("link", pfy.gb());
                        jSONObject2.put("interaction_type", iKq);
                        jSONObject2.put("real_interaction_type", pfy.Czi());
                        if (pfy.gq() == 9) {
                            jSONObject2.put("is_act_signals_api_available", pfy.Ofk());
                            jSONObject2.put("is_act_signals_callback", pfy.id());
                        }
                        if (!TextUtils.isEmpty(pfy.cHk())) {
                            jSONObject2.put("exception_msg", pfy.cHk());
                        }
                        if (iGq == 2 || iGq == 5) {
                            String strRRr = bwtPFY.rRr();
                            if (!TextUtils.isEmpty(strRRr) && (jSONArrayOptJSONArray = PangleNetworkBridge.jsonObjectInit(strRRr).optJSONArray("creatives")) != null && jSONArrayOptJSONArray.length() > 0) {
                                jSONObject2.put("meta", jSONArrayOptJSONArray.optJSONObject(bwtPFY.pFY()));
                            }
                        }
                        jSONObject.put("ad_extra_data", jSONObject2.toString());
                        return jSONObject;
                    } catch (Throwable th) {
                        CJb.ax("TTAD.AdEvent", th.getMessage());
                        return jSONObject;
                    }
                }
            });
        }
    }

    public static void gb(JSONObject jSONObject, int i, int i2) {
        try {
            jSONObject.put("skip_show_time", i);
            jSONObject.put("skip_time", i2);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("skip_after_time", i2 - (i * 1000));
            jSONObject.put("pag_json_data", jSONObject2.toString());
        } catch (JSONException unused) {
        }
    }

    public static void gb(bwT bwt, String str, int i, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("type", i);
        } catch (JSONException unused) {
        }
        pFY(bwt, str, "open_ad_land_page_links", jSONObject);
    }

    public static void gb(bwT bwt, String str, final boolean z, final boolean z2, final boolean z3, final boolean z4, final int i, final Map<String, Object> map) {
        gb(System.currentTimeMillis(), bwt, str, "start_show_plb", new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.gq.ax.43
            @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
            public JSONObject gb() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("isSkip", z);
                    jSONObject2.put("force", z2);
                    jSONObject2.put("isFromLandingPage", z3);
                    jSONObject2.put("finishing", z4);
                    jSONObject2.put(TypedValues.TransitionType.S_FROM, i);
                    Map map2 = map;
                    if (map2 != null) {
                        for (Map.Entry entry : map2.entrySet()) {
                            jSONObject2.put((String) entry.getKey(), entry.getValue());
                        }
                    }
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                } catch (Throwable unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void gb(final bwT bwt, final boolean z, String str, final String str2, final long j, final String str3, final String str4, final int i, final String str5) {
        gb(System.currentTimeMillis(), bwt, str, "load_ugen_template", new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.gq.ax.45
            /* JADX WARN: Removed duplicated region for block: B:21:0x0046  */
            /* JADX WARN: Removed duplicated region for block: B:24:0x0050  */
            /* JADX WARN: Removed duplicated region for block: B:33:0x0092 A[Catch: all -> 0x002f, TryCatch #2 {all -> 0x002f, blocks: (B:3:0x000e, B:27:0x0056, B:29:0x005e, B:41:0x00d1, B:43:0x00f2, B:44:0x00fc, B:30:0x0074, B:32:0x007c, B:33:0x0092, B:35:0x0096, B:37:0x009e, B:38:0x00b4, B:40:0x00bc, B:10:0x0025, B:15:0x0032, B:18:0x003c), top: B:56:0x000e }] */
            /* JADX WARN: Removed duplicated region for block: B:43:0x00f2 A[Catch: all -> 0x002f, TryCatch #2 {all -> 0x002f, blocks: (B:3:0x000e, B:27:0x0056, B:29:0x005e, B:41:0x00d1, B:43:0x00f2, B:44:0x00fc, B:30:0x0074, B:32:0x007c, B:33:0x0092, B:35:0x0096, B:37:0x009e, B:38:0x00b4, B:40:0x00bc, B:10:0x0025, B:15:0x0032, B:18:0x003c), top: B:56:0x000e }] */
            @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public org.json.JSONObject gb() {
                /*
                    Method dump skipped, instruction units count: 296
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.gq.ax.AnonymousClass45.gb():org.json.JSONObject");
            }
        });
    }

    private static boolean gb(int i, String str) {
        int iRpe;
        try {
            Set<String> setSJ = com.bytedance.sdk.openadsdk.core.settings.Db.Bt().SJ();
            if ((i == 1 && setSJ != null && setSJ.contains(str)) || (iRpe = com.bytedance.sdk.openadsdk.core.settings.Db.Bt().rpe(str)) == 0) {
                return true;
            }
            if (iRpe != 100) {
                if (((int) ((Math.random() * 100.0d) + 1.0d)) > iRpe) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            CJb.ax("TTAD.AdEvent", th.getMessage());
            return false;
        }
    }

    public static void gb(int i, JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("ad_show_order", i);
            jSONObject.put("pag_json_data", jSONObject2.toString());
        } catch (Throwable unused) {
        }
    }
}
