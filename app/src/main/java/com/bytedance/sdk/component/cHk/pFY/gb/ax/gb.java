package com.bytedance.sdk.component.cHk.pFY.gb.ax;

import android.text.TextUtils;
import com.bytedance.sdk.component.cHk.pFY.gb.Ofk;
import com.bytedance.sdk.component.cHk.pFY.gb.jK;
import com.bytedance.sdk.component.cHk.pFY.gb.pFY.gq;
import com.google.android.gms.ads.AdError;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import com.smartdigimkt.m6.a;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class gb {
    private static final LinkedList<String> gb = new LinkedList<>();
    private static final LinkedList<String> pFY = new LinkedList<>();
    private static final LinkedList<String> ax = new LinkedList<>();
    private static final LinkedList<String> gq = new LinkedList<>();
    private static final Map<String, Integer> jK = new HashMap();
    private static HashMap<String, Integer> cHk = null;
    private static String Czi = "upload_init";
    private static int Ofk = 0;
    private static int id = 0;

    private static String Is(com.bytedance.sdk.component.cHk.pFY.gb.gq.gb gbVar) {
        if (gbVar == null || gbVar.Czi() == null || !pFY()) {
            return null;
        }
        JSONObject jSONObjectCzi = gbVar.Czi();
        try {
            return PangleNetworkBridge.jsonObjectInit(gbVar.gq() == 1 ? jSONObjectCzi.optString("event_extra") : jSONObjectCzi.optString("ad_extra_data")).optString("sdk_session_id");
        } catch (JSONException e) {
            ax.gq(e.getMessage());
            return null;
        }
    }

    private static synchronized String ax(String str) {
        StringBuilder sb;
        try {
            LinkedList<String> linkedList = ax;
            if (linkedList.size() >= 10) {
                linkedList.removeFirst();
                linkedList.add(str);
            } else {
                linkedList.add(str);
            }
            sb = new StringBuilder();
            Iterator<String> it = linkedList.iterator();
            while (it.hasNext()) {
                sb.append(it.next());
                sb.append(",");
            }
        } catch (Throwable th) {
            throw th;
        }
        return sb.toString();
    }

    private static synchronized String cHk() {
        StringBuilder sb;
        try {
            sb = new StringBuilder();
            Iterator<String> it = gq.iterator();
            while (it.hasNext()) {
                sb.append(it.next());
                sb.append(",");
            }
        } catch (Throwable th) {
            throw th;
        }
        return sb.toString();
    }

    public static void gb() {
        if (cHk != null) {
            return;
        }
        String[] strArr = {"first_view", "open_splash", "ad_landing_webview_init", "show_failed_topview", "adstyle_template_show", "splash_init_monitor_first", "download_video_succeed", "shake_skip", "receive", "video_over_auto", "render_time", "splash_ad", "preload_start", "mute", "covered", "download_image_failed", "splash_init_monitor_all", "preload_success_time", "download_video_start_sdk", "download_video_count", "not_showing_reason", "download_image_succeed", "load_video_success", "launch_covered", "download_video_prepare", "download_video_start", "boarding", "ad_wap_stat", "splash_pick", "preload_fail", "should_show", "adstyle_template_fill", "unmute", "preload_success", a.r.l, "stop_showing_monitor", "download_video_no_download", "track_url", "download_creative_duration", "adstyle_template_render", "download_video_count_splash_sdk", "landing_preload_finish", "adstyle_template_load", "load_ad_duration", "client_false_show", "client_false", "download_video_failed", "data_invalid", "topview_boarding", "topview_start_download", "topview_show_confirmed", "splash_start_download", "topview_show_rejected", "splash_no_download", "redownload_video_count", "topview_other_show", "topview_no_download", "ad_selected", "invalid_model", "topview_deliver", "ad_no_selected", "topview_ad_download_retry_label", "request", "response", "parse_finished", "front_performance", "ad_resp", "ad_resp_nodata", "preload_finish", "transit_show", "splash_switch", "block_splash_F2", "render_picture_time", "network_type", "play_start_error", "load_video_error", "render_picture_timeout", "py_loading_success", "download_status", "first_screen_load_finish", "landing_preload_failed", "data_received", "preload_result", "show_result", "reponse", "valid_time", "brand_satefy_context", "topview_ad_link_fail_label", "end_feed_request", "start_feed_request", "set_feed_data", "delayinstall_conflict_with_back_dialog", "clean_fetch_apk_head_failed", "cleanspace_download_after_quite_clean", "fps_too_low", "open_policy", "landing_perf_stats", "preload_topview", "show_effect_start", "dislike_monitor", "hour_show", "hour_skip", "triggered", "click_sound_switch", "enter_loft", "download_resume", "install_view_result", "contiguous_ad_event", "contiguous_ad_remove_event", "report_monitor", "open_landing_blank", "dynamic_ad", "report_load_failed", "ad_download_failed", "download_video_start_first_sdk", "splash_receive", "video_play", "clean_fetch_apk_head_switch_close", "label_external_permission", "pause_reserve_wifi_switch_status", "landing_download_dialog_show", "download_connect", "download_uncompleted", "pause_reserve_wifi_dialog_show", "download_io", "pause_reserve_wifi_confirm", "skvc_load_time", "segment_io", "click_no", "pause_reserve_wifi_cancel_on_wifi", "udp_stop", "mma_url", "error_save_sp", "download_notification_try_show", "ttd_pref_monitor", "item_above_the_fold_stay_time", "ttdownloader_unity", "bdad_query_log", "bdad_load_finish", "bdad_load", "bdad_load_fail", AdError.UNDEFINED_DOMAIN, "valid_stock", "show_filter", "splash_pk_result", "endcard_page_info", "page_on_create", "statistics_feed_docker", "show_search_card_word", "ad_new_video_render_start_label", "ad_new_video_play_start_label", "ad_new_video_ad_patch_data_set_null_label", "ad_new_video_ad_patch_play_label", "ad_new_video_ad_patch_render_label", "debug_touch_start", "try_second_request", "egg_unzip_success", "tap_2", "anti_0_result", "anti_2_result", "egg_unzip_no_start", "preload_no_start", "bind_impression_212202", "guide_auth_dialog_cancel", "show_im_entry", "sub_reco_impression_v2", "sync_request_log_mask", "no_send_sync_request", "load_timeout", "send_sync_request", "sync_request_not_show", "show_subv_tt_video_food", "track", "custom_event", "rd_landing_page_stat", "update_local_data", "showlimit", "upload_result", "debug_othershow", "debug_otherclick", "ad_show_time", "push_launch", "union_send_duplicate", "mnpl_js_finish_load", "mnpl_resource_finish_load", "mnpl_material_render_timeout", "mnpl_render_timing", "mnpl_vedio_interactive_timegap", "click_non_rectify_area", "start_impression", "end_impression", "picture_render_time", "splash_stop_show", "skip_post", "skan_show_start", "skan_show_end", "load_video_start", "rifle_ad_monitor", "download_video_redownload", "splash_video_quality", "splash_video_end", "splash_video_pause", "splash_video_failed", "adtrace_start_clear", "adtrace_clear_past_data", "adtrace_end_clear", "adtrace_write_success", "adtrace_write_failed", "adtrace_read_result", "adtrace_read_success", "adtrace_read_failed", "pick_model", "cache_model", "adtrace_reparse_file", "deeplink_failed_all", "ad_live_degenerate", "ad_live_miss", "live_play_fail", "sko_show_success", "sko_show_fail", "commerce_apps_open", "commerce_apps_jump", "pic_card_show", "live_ad_card_render_finish", "adtrace_select", "received_card_status", "live_ad_page_load_success", "mp_download_result", "download_video_cancel", "jump_count", "adtrace_try_show", "show_cart_entrance", "live_ad_page_load_fail", "click_interacted", "pop_up", "pop_up_cancel", "stream_loadtime", "mnpl_guide_comp_render", "thirdquartile", "customer_feed_pause", "customer_play_start", "customer_feed_break", "click_area_log", "customer_feed_continue", "customer_feed_play", "mnpl_resource_start_preload", "mnpl_resource_finish_preload", "customer_feed_over", "get_preload_ad", "web_inspect_status", "web_report_status", "preload_begin", "preload_end", "open_begin", "open_end", "pangle_live_sdk_monitor", "success", "rifle_load_state", "rifle_uri_load_state", "component_init", "component_release", "ad_lynx_download_sendAdLog", "dynamic2_render", "lynx_card_show", "pop_up_download", "live_shelf_commodity_show", "unity_fe_click", "enter_ads_explain", "adx_ads_switch", "personal_ads_switch", "qc_product_picture_cancel", "qc_product_picture_save", "qc_product_picture_press", "qc_product_detail_show", "qc_price_instruction_click", "qc_edit_sku_num_click", "service_description_page_duration", "enter_business_qualification_page ", "service_description_page_show", "order_words_fe", "qc_payment_mode_show", "qc_click_ali_pay", "qc_district_addr_click", "qc_auto_information_add", "qc_dial_consult_cancel_btn_click", "qc_dial_consult_show", "qc_maomadeng_click", "qc_maomadeng_show", "slide_product_big_picture", "qc_service_description_close", "appstore_manager_request", "preload_video_result", "preload_video_start", "adtrace_bind", "topview_ad_link_match_event", "skip_leisure_interact_render", "click_start_download", "ad_lynx_landing_page_exception", "lynx_page_res_download_monitor_event", "live_fail", "live_over", "render_live_picture_success", "render_live_picture_fail", "live_play_success", "live_play_close", "item_play_pver", "ad_gap_info", "item_play_over", "has_period_first_chance", "enter_live_auto", "mnpl_material_video_scene_show", "ad_rerank", "in_web_click", "post_request_failed", "destroy", "bidding_load", "bidding_receive", "in_web_scroll", "tobsdk_livesdk_live_show", "xigua_ad_rerank", "applink_unity", "top_ad_show", "top_button_show", "skip_button_show", "skip_click", "shake_show", "skip_result", "show_personal_compliance_button_click", "personal_compliance_click", "ad_click_result", "ad_preload_video", "popup_show", "topview_feed_down", "qr_scan", "qr_show", "topview_popup_show", "topview_feed_over", "topview_feed_show", "feed_down", "engine_ad_send", "permission_click", "policy_click", "download_start_click", "mini_playable_style_report", "load_detect", "aweme_show_info", "click_convert_anchor_detail_page", "click_anchor_gift_button", "show_anchor_gift_page", "click_anchor_gift_card", "show_anchor_gift_card", "anchor_convert_button", "show_anchor_page", "search_result_click", "sdk_session_launch", "not_use_app_link_sdk", "click_ios_check", "auto_open", "bind_click_area", "page_load", "show_finish", "next_fresh", "play_ready", "splash_pk_time", "unshow", "feed_show_failed", "othershow_cancel", "lu_cache", "realtime_splash_result", "channel_override_result", "internal_jump_live_status", "mnpl_video_play_backward", "splash_enter_foreground", "splash_enter_background", "button_light", "long_press", "webview_material_missing_key_error", "live_life_project_click_card", "mnpl_click_event", "show_anchor_convert_button", "bdar_log_info", "bdar_ad_request", "bdar_lynx_template_load_time", "bdar_lynx_fallback", "bdar_fetch_template_data", "bdar_lynx_render_time", "bdar_video_play_effective", "bdar_video_first_frame", "bdar_lynx_jsb_error", "invalidate_back_url_monitor_event", "lynx_page_plugin_exception_event", "live_custom_interaction", "pinch", "if_splash_card", "splash_card_show", "card_show_fail", "splash_card_click", "splash_card_close", "wind_icon_click", "excluded", "show_error", "toutiao_ad_receive", "show_ad", "toutiao_ad_excluded", "close_card", "lynx_status", "qpon_join", "apk_download_user", "comment_key_word_show", "v3_show_ad", "show_wish_button", "enterSection", "single_comment_show", "enter_product_detail", "xigua_ad_request", "qpon_apply", "splash_total_duration", "splash_render_duration", "download_template_duration", "homepage_hot", "homepage_follow", "homepage_fresh", "video_play_success", "general_search", "video_render_cost", "single_ad_render_cost", "unexpected_accurate_pause", "mnpl_interact_skip", "web_report_request_url", "web_report_init_status", "first_request", "video_ended", "mnpl_script_error", "open_wechat_failed_shake", "open_wechat_shacke", "open_wechat_success_shake", "options_popup", "close_pers_ads_type", "check_closed_type", "ad_guide_panel", "learn_ads", "learn_adx_ads", "learn_pers_ads", "resume_closed_type", "twist", "open_wechat_shake"};
        cHk = new HashMap<>(446);
        for (int i = 0; i < 446; i++) {
            cHk.put(strArr[i], 1);
        }
    }

    private static synchronized void gq(String str) {
        LinkedList<String> linkedList = gq;
        if (linkedList.size() < 10) {
            linkedList.add(str);
        } else {
            linkedList.removeFirst();
            linkedList.add(str);
        }
    }

    public static String jK(com.bytedance.sdk.component.cHk.pFY.gb.gq.gb gbVar) {
        if (gbVar == null || gbVar.Czi() == null || ax()) {
            return null;
        }
        String strOptString = gbVar.Czi().optString("log_extra");
        if (!TextUtils.isEmpty(strOptString)) {
            try {
                return PangleNetworkBridge.jsonObjectInit(strOptString).optString("req_id");
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    private static synchronized String pFY(String str) {
        StringBuilder sb;
        try {
            LinkedList<String> linkedList = pFY;
            if (linkedList.size() >= 10) {
                linkedList.removeFirst();
                linkedList.add(str);
            } else {
                linkedList.add(str);
            }
            sb = new StringBuilder();
            Iterator<String> it = linkedList.iterator();
            while (it.hasNext()) {
                sb.append(it.next());
                sb.append(",");
            }
        } catch (Throwable th) {
            throw th;
        }
        return sb.toString();
    }

    public static void Czi(com.bytedance.sdk.component.cHk.pFY.gb.gq.gb gbVar) {
        try {
            if (Ofk.Czi().YM().Czi()) {
                gq.gq.gb(System.currentTimeMillis() - gbVar.Ofk());
                gbVar.pFY(System.currentTimeMillis());
                if (gbVar.gq() == 0 && Ofk.Czi().YM() != null && Ofk.Czi().YM().gb()) {
                    String strGb = gb(gbVar);
                    if (gb(strGb)) {
                        return;
                    }
                    JSONObject jSONObjectCzi = gbVar.Czi();
                    String strOptString = gbVar.Czi().optString("ad_extra_data");
                    if (TextUtils.isEmpty(strOptString)) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("save_success_labels", pFY(strGb + "_" + id(gbVar)));
                        jSONObjectCzi.put("ad_extra_data", jSONObject.toString());
                        return;
                    }
                    JSONObject jSONObjectJsonObjectInit = PangleNetworkBridge.jsonObjectInit(strOptString);
                    if (TextUtils.isEmpty(jSONObjectJsonObjectInit.optString("save_success_labels"))) {
                        jSONObjectJsonObjectInit.put("save_success_labels", pFY(strGb + "_" + id(gbVar)));
                    }
                    jSONObjectCzi.put("ad_extra_data", jSONObjectJsonObjectInit.toString());
                }
            }
        } catch (Exception unused) {
        }
    }

    public static long Ofk(com.bytedance.sdk.component.cHk.pFY.gb.gq.gb gbVar) {
        if (gbVar == null || gbVar.Czi() == null || !pFY()) {
            return 0L;
        }
        try {
            return PangleNetworkBridge.jsonObjectInit(gbVar.Czi().optString("ad_extra_data")).optLong("sdk_event_index");
        } catch (Exception e) {
            ax.gq(e.getMessage());
            return 0L;
        }
    }

    public static long id(com.bytedance.sdk.component.cHk.pFY.gb.gq.gb gbVar) {
        if (gbVar == null || gbVar.Czi() == null || !pFY()) {
            return 0L;
        }
        try {
            return PangleNetworkBridge.jsonObjectInit(gbVar.Czi().optString("ad_extra_data")).optLong("sdk_event_valid_index");
        } catch (Exception e) {
            ax.gq(e.getMessage());
            return 0L;
        }
    }

    public static void LQ(com.bytedance.sdk.component.cHk.pFY.gb.gq.gb gbVar) {
        try {
            if (pFY()) {
                jK jKVarYM = Ofk.Czi().YM();
                if (!TextUtils.isEmpty(gbVar.ax())) {
                    pFY.gb(gq.gq.VsY(), 1);
                }
                if (jKVarYM != null && jKVarYM.pFY()) {
                    if (gbVar.gq() == 1) {
                        ax.ax("_delete", "stats,[type:" + pFY(gbVar) + ",index:" + ax(gbVar) + ",localId:" + gbVar.ax() + ",sessionId:" + Is(gbVar) + "]");
                        return;
                    }
                    if (gbVar.gq() == 0) {
                        if (gbVar.pFY() == 3) {
                            if (gbVar.Czi() != null) {
                                String strOptString = gbVar.Czi().optString("event");
                                StringBuilder sb = new StringBuilder();
                                sb.append("v3,[label:");
                                sb.append(strOptString);
                                long jOfk = Ofk(gbVar);
                                if (jOfk != 0) {
                                    sb.append(", index:");
                                    sb.append(jOfk);
                                }
                                long jId = id(gbVar);
                                if (jId != 0) {
                                    sb.append(", validIndex:");
                                    sb.append(jId);
                                }
                                sb.append(", localId:");
                                sb.append(gbVar.ax());
                                sb.append(", sessionId:");
                                sb.append(Is(gbVar));
                                sb.append("]");
                                ax.ax("_delete", sb.toString());
                                return;
                            }
                            ax.ax("_delete", "v3_error");
                            return;
                        }
                        StringBuilder sb2 = new StringBuilder();
                        long jId2 = id(gbVar);
                        if (jId2 != 0) {
                            sb2.append("v1_core [label:");
                            sb2.append(gb(gbVar));
                        } else {
                            sb2.append("v1_debug [label:");
                            sb2.append(gb(gbVar));
                        }
                        long jOfk2 = Ofk(gbVar);
                        if (jOfk2 != 0) {
                            sb2.append(", index:");
                            sb2.append(jOfk2);
                        }
                        if (jId2 != 0) {
                            sb2.append(", validIndex:");
                            sb2.append(jId2);
                        }
                        sb2.append(", localId:");
                        sb2.append(gbVar.ax());
                        sb2.append(", sessionId:");
                        sb2.append(Is(gbVar));
                        sb2.append("]");
                        ax.ax("_delete", sb2.toString());
                    }
                }
            }
        } catch (Exception e) {
            ax.gq(e.getMessage());
        }
    }

    public static void cHk(com.bytedance.sdk.component.cHk.pFY.gb.gq.gb gbVar) {
        try {
            if (gbVar.gq() == 0 && Ofk.Czi().YM() != null && Ofk.Czi().YM().gb()) {
                JSONObject jSONObjectCzi = gbVar.Czi();
                String strGb = gb(gbVar);
                if (gb(strGb)) {
                    return;
                }
                jK(gbVar);
                String strOptString = jSONObjectCzi.optString("ad_extra_data");
                if (!TextUtils.isEmpty(strOptString)) {
                    JSONObject jSONObjectJsonObjectInit = PangleNetworkBridge.jsonObjectInit(strOptString);
                    if (TextUtils.isEmpty(jSONObjectJsonObjectInit.optString("will_send_labels"))) {
                        jSONObjectJsonObjectInit.put("will_send_labels", ax(strGb + "_" + id(gbVar)));
                        jSONObjectJsonObjectInit.put("send_success_valid_labels", cHk());
                    }
                    jSONObjectCzi.put("ad_extra_data", jSONObjectJsonObjectInit.toString());
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("will_send_labels", ax(strGb + "_" + id(gbVar)));
                jSONObject.put("send_success_valid_labels", cHk());
                jSONObjectCzi.put("ad_extra_data", jSONObject.toString());
            }
        } catch (Exception e) {
            ax.gq(e.getMessage());
        }
    }

    public static String gb(com.bytedance.sdk.component.cHk.pFY.gb.gq.gb gbVar) {
        if (gbVar == null || gbVar.Czi() == null || ax()) {
            return null;
        }
        if (gbVar.pFY() == 3) {
            return gbVar.Czi().optString("event");
        }
        return gbVar.Czi().optString("label");
    }

    public static synchronized int gq(com.bytedance.sdk.component.cHk.pFY.gb.gq.gb gbVar) {
        if (gbVar != null) {
            if (gbVar.Czi() != null) {
                if (!pFY()) {
                    return 0;
                }
                try {
                    return PangleNetworkBridge.jsonObjectInit(gbVar.Czi().optString("ad_extra_data")).optInt("sdk_event_self_count");
                } catch (Exception unused) {
                    return 0;
                }
            }
        }
        return 0;
    }

    public static boolean jK() {
        return pFY() || gq();
    }

    public static int ax(com.bytedance.sdk.component.cHk.pFY.gb.gq.gb gbVar) {
        if (gbVar == null || gbVar.Czi() == null || !pFY()) {
            return -1;
        }
        try {
            return PangleNetworkBridge.jsonObjectInit(gbVar.Czi().optString("event_extra")).optInt("stats_index");
        } catch (JSONException unused) {
            return -1;
        }
    }

    public static String pFY(com.bytedance.sdk.component.cHk.pFY.gb.gq.gb gbVar) {
        if (gbVar == null || gbVar.Czi() == null || ax()) {
            return null;
        }
        return gbVar.Czi().optString("type");
    }

    public static boolean gb(String str) {
        HashMap<String, Integer> map = cHk;
        if (map == null || str == null) {
            return false;
        }
        return map.containsKey(str);
    }

    public static boolean pFY() {
        jK jKVarYM = Ofk.Czi().YM();
        return jKVarYM != null && jKVarYM.cHk() == 0;
    }

    public static void gb(List<com.bytedance.sdk.component.cHk.pFY.gb.gq.gb> list, int i) {
        try {
            if (Ofk.Czi().YM().Czi()) {
                for (com.bytedance.sdk.component.cHk.pFY.gb.gq.gb gbVar : list) {
                    if (gbVar != null && gbVar.id() != 0) {
                        long jCurrentTimeMillis = System.currentTimeMillis() - gbVar.id();
                        com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.gb gbVar2 = gq.gq;
                        gbVar2.td().incrementAndGet();
                        gbVar2.HMo().getAndAdd(jCurrentTimeMillis);
                        gbVar.ax(System.currentTimeMillis());
                    }
                    if (gbVar != null) {
                        cHk(gbVar);
                    }
                }
                gq.gq.ChH().getAndAdd(list.size());
            }
        } catch (Exception unused) {
        }
    }

    public static boolean ax() {
        jK jKVarYM = Ofk.Czi().YM();
        return jKVarYM != null && jKVarYM.cHk() == 2;
    }

    public static boolean gq() {
        jK jKVarYM = Ofk.Czi().YM();
        return jKVarYM != null && jKVarYM.cHk() == 1;
    }

    public static void gb(JSONObject jSONObject, com.bytedance.sdk.component.cHk.pFY.gb.gq.gb.gb gbVar) {
        jK jKVarYM = Ofk.Czi().YM();
        if (jKVarYM != null && jKVarYM.pFY() && jK()) {
            ax.gb("log_show_query :" + jSONObject.optString("label") + " " + ((int) gbVar.jK()));
        }
    }

    public static void gb(List<com.bytedance.sdk.component.cHk.pFY.gb.gq.gb> list, int i, String str) {
        jK jKVarYM = Ofk.Czi().YM();
        if (jKVarYM == null || !jKVarYM.pFY() || list == null || ax()) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        boolean z = false;
        for (com.bytedance.sdk.component.cHk.pFY.gb.gq.gb gbVar : list) {
            if (gbVar.gq() == 0) {
                JSONObject jSONObjectCzi = gbVar.Czi();
                String strGb = gb(gbVar);
                if (gbVar.pFY() == 3) {
                    if (jSONObjectCzi != null) {
                        strGb = jSONObjectCzi.optString("event");
                    }
                    sb.append(" [v3:");
                    sb.append(strGb);
                    sb.append("] ");
                } else {
                    long jOfk = Ofk(gbVar);
                    long jId = id(gbVar);
                    int iGq = gq(gbVar);
                    sb.append(" [");
                    sb.append(jOfk);
                    sb.append("_");
                    sb.append(strGb);
                    if (jId != 0) {
                        sb.append("_");
                        sb.append(jId);
                    }
                    if (iGq == 0) {
                        sb.append("] ");
                    } else {
                        sb.append("_");
                        sb.append(iGq);
                        sb.append("] ");
                    }
                }
                z = true;
            } else if (gbVar.gq() == 1) {
                String strPFY = pFY(gbVar);
                int iAx = ax(gbVar);
                sb.append(" [");
                sb.append(iAx);
                sb.append("_");
                sb.append(strPFY);
                sb.append("] ");
            }
        }
        if (z) {
            ax.ax("_upload", "ads:" + ((Object) sb) + gb(i) + "," + str + ",total:" + list.size());
            return;
        }
        ax.ax("_upload", "stats:" + ((Object) sb) + gb(i) + "," + str + ",total:" + list.size());
    }

    public static String gb(int i) {
        switch (i) {
            case 1:
                return "flush once";
            case 2:
                return "flush memory db";
            case 3:
                return "flush memory";
            case 4:
                return "new event";
            case 5:
                return "server busy";
            case 6:
                return "empty message";
            case 7:
                return "net error";
            default:
                return "default";
        }
    }

    private static void gb(com.bytedance.sdk.component.cHk.pFY.gb.gq.gb gbVar, String str, jK jKVar) {
        String strGb = gb(gbVar);
        if (gb(strGb)) {
            return;
        }
        String strJK = jK(gbVar);
        if (gbVar.gq() == 0 && jKVar.gb()) {
            gq(strGb + "_" + id(gbVar) + "_" + strJK + "_" + str);
        }
    }

    public static void gb(boolean z, int i, com.bytedance.sdk.component.cHk.pFY.gb.gq.gb gbVar) {
        jK jKVarYM = Ofk.Czi().YM();
        if (ax() || jKVarYM == null || !jKVarYM.pFY()) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("needUpload:");
        sb.append(z);
        sb.append(",message:");
        sb.append(gb(i));
        String strPFY = pFY(gbVar);
        if (!TextUtils.isEmpty(strPFY)) {
            sb.append(",type:");
            sb.append(strPFY);
        }
        String strGb = gb(gbVar);
        if (!TextUtils.isEmpty(strGb)) {
            sb.append(",label:");
            sb.append(strGb);
        }
        ax.ax("_save", sb.toString());
    }

    public static void gb(int i, List<com.bytedance.sdk.component.cHk.pFY.gb.gq.gb> list, long j) {
        if (Ofk.Czi().YM().Czi()) {
            long jCurrentTimeMillis = System.currentTimeMillis() - j;
            ax.gb("uploadCost:".concat(String.valueOf(jCurrentTimeMillis)));
            if (i == 200) {
                com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.gb gbVar = gq.gq;
                gbVar.wQM().getAndAdd(jCurrentTimeMillis);
                gbVar.TXb().incrementAndGet();
                gbVar.Ah().getAndAdd(list.size());
                gbVar.Dy().getAndAdd(list.size());
                return;
            }
            ax.gq("-------AdThread code is " + i + " error  ------------");
            if (i == -1) {
                gq.gq.sF().getAndAdd(list.size());
            } else {
                gq.gq.we().getAndAdd(list.size());
            }
            com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.gb gbVar2 = gq.gq;
            gbVar2.Kj().getAndAdd(jCurrentTimeMillis);
            gbVar2.FR().incrementAndGet();
        }
    }

    public static void gb(List<com.bytedance.sdk.component.cHk.pFY.gb.gq.gb> list, String str) {
        try {
            jK jKVarYM = Ofk.Czi().YM();
            if (jKVarYM == null || !jKVarYM.Czi() || list == null) {
                return;
            }
            for (com.bytedance.sdk.component.cHk.pFY.gb.gq.gb gbVar : list) {
                if (gbVar != null) {
                    gb(gbVar, str, jKVarYM);
                }
            }
        } catch (Exception e) {
            ax.gq(e.getMessage());
        }
    }
}
