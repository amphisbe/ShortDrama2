package com.bytedance.sdk.openadsdk.gq.jK.gb;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.bykv.vk.openvk.gb.gb.gb.ax.ax;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.gq.Czi;
import com.bytedance.sdk.openadsdk.gq.jK.pFY.Db;
import com.bytedance.sdk.openadsdk.gq.jK.pFY.LQ;
import com.bytedance.sdk.openadsdk.gq.jK.pFY.Ofk;
import com.bytedance.sdk.openadsdk.gq.jK.pFY.cHk;
import com.bytedance.sdk.openadsdk.gq.jK.pFY.gq;
import com.bytedance.sdk.openadsdk.gq.jK.pFY.id;
import com.bytedance.sdk.openadsdk.gq.jK.pFY.jK;
import com.bytedance.sdk.openadsdk.gq.jK.pFY.kf;
import com.bytedance.sdk.openadsdk.gq.jK.pFY.pFY;
import com.bytedance.sdk.openadsdk.gq.jK.pFY.pn;
import com.bytedance.sdk.openadsdk.utils.iwK;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import com.smartdigimkt.m6.a;
import java.io.File;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class gb {
    private static final Map<com.bykv.vk.openvk.gb.gb.gb.pFY.gb, kf> gb = Collections.synchronizedMap(new WeakHashMap());

    public static void ax(com.bykv.vk.openvk.gb.gb.gb.pFY.gb gbVar, kf.gb gbVar2) {
        kf kfVar;
        if (gbVar == null || gbVar2 == null || (kfVar = gb.get(gbVar)) == null) {
            return;
        }
        ax axVarGq = kfVar.gq();
        bwT bwtJK = kfVar.jK();
        if (axVarGq == null || bwtJK == null) {
            return;
        }
        long jPFY = gbVar2.pFY();
        long jGq = gbVar2.gq();
        pn pnVar = new pn(gbVar2.Db());
        pnVar.gb(gbVar2.ax());
        pnVar.pFY(jGq);
        JSONObject jSONObjectGb = gb(bwtJK, kfVar.pFY(), kfVar.ax(), axVarGq, gbVar2);
        int i = axVarGq.jK;
        if (i > 0) {
            try {
                jSONObjectGb.put("play_time", i);
            } catch (JSONException e) {
                CJb.gb("TTAD.VideoEventManager", "", e);
            }
        }
        com.bytedance.sdk.openadsdk.gq.jK.pFY.gb gbVar3 = new com.bytedance.sdk.openadsdk.gq.jK.pFY.gb(bwtJK, iwK.gb(bwtJK), jSONObjectGb, pnVar);
        gbVar3.gb(gbVar2.Is());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", jPFY);
            jSONObject.put("percent", gbVar2.Czi());
            gb(gbVar3, a.r.h, jSONObject);
        } catch (JSONException e2) {
            CJb.gb("TTAD.VideoEventManager", "", e2);
        }
    }

    public static void gq(com.bykv.vk.openvk.gb.gb.gb.pFY.gb gbVar, kf.gb gbVar2) {
        kf kfVar;
        if (gbVar == null || gbVar2 == null || (kfVar = gb.get(gbVar)) == null) {
            return;
        }
        ax axVarGq = kfVar.gq();
        bwT bwtJK = kfVar.jK();
        if (axVarGq == null || bwtJK == null) {
            return;
        }
        long jPFY = gbVar2.pFY();
        long jGq = gbVar2.gq();
        pFY pfy = new pFY();
        pfy.gb(gbVar2.ax());
        pfy.pFY(jGq);
        pfy.gb(gbVar2.jK());
        pfy.pFY(gbVar2.cHk());
        com.bytedance.sdk.openadsdk.gq.jK.pFY.gb gbVar3 = new com.bytedance.sdk.openadsdk.gq.jK.pFY.gb(bwtJK, iwK.gb(bwtJK), gb(bwtJK, kfVar.pFY(), kfVar.ax(), axVarGq, gbVar2), pfy);
        gbVar3.gb(gbVar2.Is());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", jPFY);
            jSONObject.put("percent", gbVar2.Czi());
            gb(gbVar3, "endcard_skip", jSONObject);
        } catch (JSONException e) {
            CJb.gb("TTAD.VideoEventManager", "", e);
        }
        gb.remove(gbVar);
    }

    public static JSONObject gb(bwT bwt, String str, int i, ax axVar) {
        return gb(bwt, str, i, axVar, null);
    }

    public static void jK(com.bykv.vk.openvk.gb.gb.gb.pFY.gb gbVar, kf.gb gbVar2) {
        kf kfVar;
        if (gbVar == null || gbVar2 == null || gbVar2.LQ() <= 0 || (kfVar = gb.get(gbVar)) == null) {
            return;
        }
        ax axVarGq = kfVar.gq();
        bwT bwtJK = kfVar.jK();
        if (axVarGq == null || bwtJK == null) {
            return;
        }
        long jGq = gbVar2.gq();
        Db db = new Db();
        db.gb(gbVar2.ax());
        db.pFY(jGq);
        db.gb(gbVar2.LQ());
        JSONObject jSONObjectGb = gb(bwtJK, kfVar.pFY(), kfVar.ax(), axVarGq, gbVar2);
        int i = axVarGq.jK;
        if (i > 0) {
            try {
                jSONObjectGb.put("play_time", i);
            } catch (JSONException e) {
                CJb.gb("TTAD.VideoEventManager", "", e);
            }
        }
        com.bytedance.sdk.openadsdk.gq.jK.pFY.gb gbVar3 = new com.bytedance.sdk.openadsdk.gq.jK.pFY.gb(bwtJK, iwK.gb(bwtJK), jSONObjectGb, db);
        gbVar3.gb(gbVar2.Is());
        gb(gbVar3, "play_buffer");
    }

    public static void pFY(com.bytedance.sdk.openadsdk.gq.jK.pFY.gb<id> gbVar) {
        com.bytedance.sdk.openadsdk.kf.ax.gb("load_video_cancel", gbVar);
    }

    public static JSONObject gb(bwT bwt, String str, int i, ax axVar, kf.gb gbVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("session_id", str);
            }
            if (i > 0) {
                jSONObject.put("play_type", String.valueOf(i));
            }
            if (bwt != null) {
                com.bykv.vk.openvk.gb.gb.gb.ax.pFY pfyHZZ = bwt.hZZ();
                if (pfyHZZ != null) {
                    jSONObject.put("video_resolution", pfyHZZ.id());
                    jSONObject.put("video_size", Long.valueOf(pfyHZZ.jK()));
                    jSONObject.put("video_url", pfyHZZ.Is());
                    jSONObject.put("player_type", axVar.fw());
                    jSONObject.put("video_encode_type", axVar.pn() ? 1 : 0);
                }
                JSONObject jSONObjectJsonObjectInit = axVar.gb() ? PangleNetworkBridge.jsonObjectInit(axVar.ax().toString()) : null;
                if (jSONObjectJsonObjectInit == null) {
                    jSONObjectJsonObjectInit = new JSONObject();
                }
                if (gbVar != null) {
                    jSONObjectJsonObjectInit.put("surface_texture_updated", gbVar.kf() ? 1 : 0);
                }
                jSONObject.put("pag_json_data", jSONObjectJsonObjectInit.toString());
                jSONObject.put("dp_creative_type", bwt.dk());
                return jSONObject;
            }
        } catch (JSONException e) {
            CJb.gb("TTAD.VideoEventManager", "", e);
        }
        return jSONObject;
    }

    public static void pFY(com.bykv.vk.openvk.gb.gb.gb.pFY.gb gbVar, kf.gb gbVar2) {
        kf kfVar;
        if (gbVar == null || gbVar2 == null || (kfVar = gb.get(gbVar)) == null) {
            return;
        }
        ax axVarGq = kfVar.gq();
        bwT bwtJK = kfVar.jK();
        if (axVarGq == null || bwtJK == null) {
            return;
        }
        long jPFY = gbVar2.pFY();
        long jGq = gbVar2.gq();
        if (jGq <= 0 || jPFY <= 0) {
            return;
        }
        jK jKVar = new jK();
        jKVar.gb(gbVar2.ax());
        jKVar.pFY(jGq);
        JSONObject jSONObjectGb = gb(bwtJK, kfVar.pFY(), kfVar.ax(), axVarGq, gbVar2);
        int i = axVarGq.jK;
        if (i > 0) {
            try {
                jSONObjectGb.put("play_time", i);
            } catch (JSONException e) {
                CJb.gb("TTAD.VideoEventManager", "", e);
            }
        }
        com.bytedance.sdk.openadsdk.gq.jK.pFY.gb gbVar3 = new com.bytedance.sdk.openadsdk.gq.jK.pFY.gb(bwtJK, iwK.gb(bwtJK), jSONObjectGb, jKVar);
        gbVar3.gb(gbVar2.Is());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", jPFY);
            jSONObject.put("percent", gbVar2.Czi());
            gb(gbVar3, "feed_continue", jSONObject);
        } catch (JSONException e2) {
            CJb.gb("TTAD.VideoEventManager", "", e2);
        }
    }

    public static void gb(com.bytedance.sdk.openadsdk.gq.jK.pFY.gb<LQ> gbVar) {
        com.bytedance.sdk.openadsdk.kf.ax.gb("load_video_error", gbVar);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:6|(1:8)(2:10|(10:12|14|29|15|(1:17)|20|23|(1:26)|27|28)(1:13))|9|14|29|15|(0)|20|23|(0)|27|28) */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004b, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0057, code lost:
    
        com.bytedance.sdk.component.utils.CJb.gb("TTAD.VideoEventManager", "", r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0045 A[Catch: JSONException -> 0x004b, TryCatch #0 {JSONException -> 0x004b, blocks: (B:15:0x0041, B:17:0x0045, B:20:0x004d), top: B:29:0x0041 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void gb(com.bytedance.sdk.openadsdk.core.model.bwT r8, com.bykv.vk.openvk.gb.gb.gb.pFY.gb r9, com.bykv.vk.openvk.gb.gb.gb.ax.ax r10) {
        /*
            if (r8 == 0) goto L75
            if (r9 == 0) goto L75
            if (r10 != 0) goto L8
            goto L75
        L8:
            java.lang.String r3 = com.bytedance.sdk.openadsdk.utils.lw.gb()
            boolean r0 = r10.lw()
            r7 = 1
            if (r0 == 0) goto L16
            r0 = 3
        L14:
            r4 = r0
            goto L28
        L16:
            int r0 = r8.Wa()
            com.bykv.vk.openvk.gb.gb.gb.gb.pFY r0 = com.bytedance.sdk.openadsdk.CacheDirFactory.getICacheDir(r0)
            boolean r0 = r0.gb(r10)
            if (r0 == 0) goto L26
            r4 = r7
            goto L28
        L26:
            r0 = 2
            goto L14
        L28:
            com.bytedance.sdk.openadsdk.gq.jK.pFY.kf r0 = new com.bytedance.sdk.openadsdk.gq.jK.pFY.kf
            long r1 = android.os.SystemClock.elapsedRealtime()
            r6 = r8
            r5 = r10
            r0.<init>(r1, r3, r4, r5, r6)
            java.util.Map<com.bykv.vk.openvk.gb.gb.gb.pFY.gb, com.bytedance.sdk.openadsdk.gq.jK.pFY.kf> r8 = com.bytedance.sdk.openadsdk.gq.jK.gb.gb.gb
            r8.put(r9, r0)
            org.json.JSONObject r8 = gb(r6, r3, r4, r5)
            java.lang.String r9 = com.bytedance.sdk.openadsdk.utils.iwK.gb(r6)
            r10 = 0
            int r0 = r5.jK     // Catch: org.json.JSONException -> L4b
            if (r0 <= 0) goto L4d
            java.lang.String r1 = "play_time"
            r8.put(r1, r0)     // Catch: org.json.JSONException -> L4b
            goto L4d
        L4b:
            r0 = move-exception
            goto L57
        L4d:
            java.lang.String r0 = "is_mute"
            boolean r1 = r5.Is()     // Catch: org.json.JSONException -> L4b
            r8.put(r0, r1)     // Catch: org.json.JSONException -> L4b
            goto L5e
        L57:
            java.lang.String r1 = "TTAD.VideoEventManager"
            java.lang.String r2 = ""
            com.bytedance.sdk.component.utils.CJb.gb(r1, r2, r0)
        L5e:
            com.bytedance.sdk.openadsdk.gq.jK.pFY.gb r0 = new com.bytedance.sdk.openadsdk.gq.jK.pFY.gb
            r1 = 0
            r0.<init>(r6, r9, r8, r1)
            int r8 = r5.fw()
            r9 = -1
            if (r8 != r9) goto L6c
            goto L6d
        L6c:
            r7 = r10
        L6d:
            r0.gb(r7)
            java.lang.String r8 = "play_start"
            gb(r0, r8)
        L75:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.gq.jK.gb.gb.gb(com.bytedance.sdk.openadsdk.core.model.bwT, com.bykv.vk.openvk.gb.gb.gb.pFY.gb, com.bykv.vk.openvk.gb.gb.gb.ax.ax):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long ax(ax axVar) {
        if (axVar == null) {
            return 0L;
        }
        com.bykv.vk.openvk.gb.gb.gb.ax.pFY pfyWm = axVar.pn() ? axVar.Wm() : axVar.bwT();
        if (pfyWm != null) {
            return Double.valueOf(pfyWm.cHk() * 1000.0d).longValue();
        }
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String gq(ax axVar) {
        return new File(axVar.jK(), axVar.ZMn()).getAbsolutePath();
    }

    public static void pFY(com.bykv.vk.openvk.gb.gb.gb.pFY.gb gbVar, kf.gb gbVar2, Czi czi) {
        if (gbVar == null || gbVar2 == null) {
            return;
        }
        jK(gbVar, gbVar2);
        kf kfVar = gb.get(gbVar);
        if (kfVar == null) {
            return;
        }
        ax axVarGq = kfVar.gq();
        bwT bwtJK = kfVar.jK();
        if (axVarGq == null || bwtJK == null) {
            return;
        }
        long jPFY = gbVar2.pFY();
        long jGq = gbVar2.gq();
        cHk chk = new cHk();
        chk.pFY(gbVar2.ax());
        chk.gb(jGq);
        chk.gb(gbVar2.id());
        JSONObject jSONObjectGb = gb(bwtJK, kfVar.pFY(), kfVar.ax(), axVarGq, gbVar2);
        int i = axVarGq.jK;
        if (i > 0) {
            try {
                jSONObjectGb.put("play_time", i);
            } catch (JSONException e) {
                CJb.gb("TTAD.VideoEventManager", "", e);
            }
        }
        gb(gbVar2, bwtJK, jSONObjectGb);
        com.bytedance.sdk.openadsdk.gq.jK.pFY.gb gbVar3 = new com.bytedance.sdk.openadsdk.gq.jK.pFY.gb(bwtJK, iwK.gb(bwtJK), jSONObjectGb, chk);
        gbVar3.gb(gbVar2.Is());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", jPFY);
            jSONObject.put("percent", gbVar2.Czi());
            gb(gbVar3, "feed_over", jSONObject, czi);
        } catch (JSONException e2) {
            CJb.gb("TTAD.VideoEventManager", "", e2);
        }
        gb.remove(gbVar);
    }

    public static void gb(Context context, com.bykv.vk.openvk.gb.gb.gb.pFY.gb gbVar, kf.gb gbVar2, Czi czi) throws JSONException {
        kf kfVar;
        if (context == null || gbVar == null || gbVar2 == null || (kfVar = gb.get(gbVar)) == null) {
            return;
        }
        ax axVarGq = kfVar.gq();
        bwT bwtJK = kfVar.jK();
        if (axVarGq == null || bwtJK == null) {
            return;
        }
        if (!gbVar2.Is()) {
            gb(bwtJK, axVarGq, gbVar2);
        }
        Ofk ofk = new Ofk();
        ofk.gb(gbVar2.Rct() ? 1 : 0);
        ofk.pFY(CacheDirFactory.getICacheDir(bwtJK.Wa()).pFY(axVarGq));
        ofk.gb(SystemClock.elapsedRealtime() - kfVar.gb());
        JSONObject jSONObjectGb = gb(bwtJK, kfVar.pFY(), kfVar.ax(), axVarGq, gbVar2);
        int i = axVarGq.jK;
        if (i > 0) {
            try {
                jSONObjectGb.put("play_time", i);
            } catch (JSONException e) {
                CJb.gb("TTAD.VideoEventManager", "", e);
            }
        }
        JSONObject jSONObjectJsonObjectInit = null;
        jSONObjectJsonObjectInit = null;
        String strOptString = jSONObjectGb.optString("pag_json_data", null);
        if (!TextUtils.isEmpty(strOptString)) {
            try {
                jSONObjectJsonObjectInit = PangleNetworkBridge.jsonObjectInit(strOptString);
            } catch (JSONException e2) {
                CJb.gb("TTAD.VideoEventManager", "", e2);
            }
        }
        if (jSONObjectJsonObjectInit == null) {
            jSONObjectJsonObjectInit = new JSONObject();
        }
        try {
            jSONObjectJsonObjectInit.put("is_received_video_not_playing_info", gbVar2.pn() ? 1 : 0);
            jSONObjectGb.put("pag_json_data", jSONObjectJsonObjectInit.toString());
        } catch (JSONException e3) {
            CJb.gb("TTAD.VideoEventManager", "", e3);
        }
        com.bytedance.sdk.openadsdk.gq.jK.pFY.gb gbVar3 = new com.bytedance.sdk.openadsdk.gq.jK.pFY.gb(bwtJK, iwK.gb(bwtJK), jSONObjectGb, ofk);
        gbVar3.gb(gbVar2.Is());
        gb(gbVar3, "feed_play", czi);
    }

    public static void gb(com.bykv.vk.openvk.gb.gb.gb.pFY.gb gbVar, kf.gb gbVar2) {
        kf kfVar;
        if (gbVar == null || gbVar2 == null || (kfVar = gb.get(gbVar)) == null) {
            return;
        }
        ax axVarGq = kfVar.gq();
        bwT bwtJK = kfVar.jK();
        if (axVarGq == null || bwtJK == null) {
            return;
        }
        long jPFY = gbVar2.pFY();
        long jGq = gbVar2.gq();
        if (jGq <= 0 || jPFY <= 0) {
            return;
        }
        com.bytedance.sdk.openadsdk.gq.jK.pFY.Czi czi = new com.bytedance.sdk.openadsdk.gq.jK.pFY.Czi();
        czi.gb(gbVar2.ax());
        czi.pFY(jGq);
        JSONObject jSONObjectGb = gb(bwtJK, kfVar.pFY(), kfVar.ax(), axVarGq, gbVar2);
        int i = axVarGq.jK;
        if (i > 0) {
            try {
                jSONObjectGb.put("play_time", i);
            } catch (Throwable th) {
                CJb.gb("TTAD.VideoEventManager", "", th);
            }
        }
        gb(gbVar2, bwtJK, jSONObjectGb);
        com.bytedance.sdk.openadsdk.gq.jK.pFY.gb gbVar3 = new com.bytedance.sdk.openadsdk.gq.jK.pFY.gb(bwtJK, iwK.gb(bwtJK), jSONObjectGb, czi);
        gbVar3.gb(gbVar2.Is());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", jPFY);
            jSONObject.put("percent", gbVar2.Czi());
            gb(gbVar3, "feed_pause", jSONObject);
        } catch (JSONException e) {
            CJb.gb("TTAD.VideoEventManager", "", e);
        }
    }

    private static void gb(kf.gb gbVar, bwT bwt, JSONObject jSONObject) {
        if (bwt != null) {
            try {
                if (bwt.Rs() != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("speed_type", bwt.Rs().pFY());
                    jSONObject2.put("speed", bwt.Rs().gb());
                    jSONObject2.put("speed_duration", gbVar.gb());
                    jSONObject.put("pag_json_data", jSONObject2.toString());
                }
            } catch (Throwable th) {
                CJb.gb("TTAD.VideoEventManager", "", th);
            }
        }
    }

    public static void gb(com.bykv.vk.openvk.gb.gb.gb.pFY.gb gbVar, kf.gb gbVar2, Czi czi) {
        if (gbVar == null || gbVar2 == null) {
            return;
        }
        jK(gbVar, gbVar2);
        kf kfVar = gb.get(gbVar);
        if (kfVar == null) {
            return;
        }
        ax axVarGq = kfVar.gq();
        bwT bwtJK = kfVar.jK();
        if (axVarGq == null || bwtJK == null) {
            return;
        }
        long jPFY = gbVar2.pFY();
        long jGq = gbVar2.gq();
        gq gqVar = new gq();
        gqVar.pFY(gbVar2.ax());
        gqVar.gb(jGq);
        gqVar.gb(gbVar2.Ofk());
        gqVar.pFY(gbVar2.id());
        JSONObject jSONObjectGb = gb(bwtJK, kfVar.pFY(), kfVar.ax(), axVarGq, gbVar2);
        int i = axVarGq.jK;
        if (i > 0) {
            try {
                jSONObjectGb.put("play_time", i);
            } catch (JSONException e) {
                CJb.gb("TTAD.VideoEventManager", "", e);
            }
        }
        gb(gbVar2, bwtJK, jSONObjectGb);
        com.bytedance.sdk.openadsdk.gq.jK.pFY.gb gbVar3 = new com.bytedance.sdk.openadsdk.gq.jK.pFY.gb(bwtJK, iwK.gb(bwtJK), jSONObjectGb, gqVar);
        gbVar3.gb(gbVar2.Is());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", jPFY);
            jSONObject.put("percent", gbVar2.Czi());
            gb(gbVar3, "feed_break", jSONObject, czi);
        } catch (JSONException e2) {
            CJb.gb("TTAD.VideoEventManager", "", e2);
        }
    }

    public static void gb(com.bykv.vk.openvk.gb.gb.gb.pFY.gb gbVar, boolean z, String str) {
        kf kfVar;
        if (gbVar == null || (kfVar = gb.get(gbVar)) == null) {
            return;
        }
        ax axVarGq = kfVar.gq();
        bwT bwtJK = kfVar.jK();
        if (axVarGq == null || bwtJK == null) {
            return;
        }
        JSONObject jSONObjectGb = gb(bwtJK, kfVar.pFY(), kfVar.ax(), axVarGq, null);
        try {
            int i = axVarGq.jK;
            if (i > 0) {
                jSONObjectGb.put("play_time", i);
            }
            jSONObjectGb.put("is_mute", z ? 1 : 0);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(TypedValues.TransitionType.S_FROM, str);
            jSONObjectGb.put("pag_json_data", jSONObject);
        } catch (JSONException e) {
            CJb.gb("TTAD.VideoEventManager", "", e);
        }
        gb(new com.bytedance.sdk.openadsdk.gq.jK.pFY.gb(bwtJK, iwK.gb(bwtJK), jSONObjectGb, null), "mute_state_change");
    }

    private static void gb(com.bytedance.sdk.openadsdk.gq.jK.pFY.gb gbVar, String str) {
        gb(gbVar, str, (JSONObject) null, (Czi) null);
    }

    private static void gb(com.bytedance.sdk.openadsdk.gq.jK.pFY.gb gbVar, String str, JSONObject jSONObject) {
        gb(gbVar, str, jSONObject, (Czi) null);
    }

    private static void gb(com.bytedance.sdk.openadsdk.gq.jK.pFY.gb gbVar, String str, Czi czi) {
        gb(gbVar, str, (JSONObject) null, czi);
    }

    private static void gb(final com.bytedance.sdk.openadsdk.gq.jK.pFY.gb gbVar, String str, final JSONObject jSONObject, final Czi czi) {
        if (gbVar == null) {
            return;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        if (gbVar.jK() && !TextUtils.isEmpty(gbVar.pFY())) {
            String strPFY = gbVar.pFY();
            strPFY.getClass();
            if (strPFY.equals("stream") || strPFY.equals("embeded_ad")) {
                str = "customer_".concat(String.valueOf(str));
            }
        }
        final String str2 = str;
        com.bytedance.sdk.openadsdk.gq.ax.gb(System.currentTimeMillis(), gbVar.gb(), gbVar.pFY(), str2, new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.gq.jK.gb.gb.1
            @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
            public JSONObject gb() {
                Czi czi2;
                try {
                    JSONObject jSONObjectAx = gbVar.ax();
                    if (gbVar.gq() != null) {
                        gbVar.gq().gb(jSONObjectAx);
                    }
                    if (("feed_play".equals(str2) || "feed_over".equals(str2) || "feed_break".equals(str2)) && (czi2 = czi) != null) {
                        czi2.gb(jSONObjectAx);
                    }
                    jSONObject.put("ad_extra_data", jSONObjectAx.toString());
                } catch (Throwable unused) {
                }
                return jSONObject;
            }
        });
    }

    private static void gb(final bwT bwt, final ax axVar, final kf.gb gbVar) {
        com.bytedance.sdk.openadsdk.kf.ax.gb();
        com.bytedance.sdk.openadsdk.kf.ax.gb("pangle_video_play_state", false, new com.bytedance.sdk.openadsdk.kf.pFY() { // from class: com.bytedance.sdk.openadsdk.gq.jK.gb.gb.2
            @Override // com.bytedance.sdk.openadsdk.kf.pFY
            public com.bytedance.sdk.openadsdk.kf.gb.ax getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("service_duration", gb.ax(axVar));
                jSONObject.put("player_duration", gbVar.gq());
                jSONObject.put("cache_path_type", CacheDirFactory.getCacheType());
                jSONObject.put("url", axVar.YM());
                jSONObject.put("path", gb.gq(axVar));
                jSONObject.put("player_type", axVar.fw());
                com.bytedance.sdk.openadsdk.kf.gb.gq gqVarGb = com.bytedance.sdk.openadsdk.kf.gb.gq.pFY().gb("pangle_video_play_state");
                bwT bwt2 = bwt;
                return gqVarGb.gb(bwt2 != null ? bwt2.azh() : 0).pFY(jSONObject.toString());
            }
        });
    }
}
