package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.rtsp.RtspHeaders;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import com.bytedance.sdk.component.embedapplog.PangleEncryptManager;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.ED;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMConst;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.bytedance.sdk.openadsdk.utils.iwK;
import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.google.android.gms.cast.MediaTrack;
import com.pgl.ssdk.ces.out.DungeonFlag;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import com.smartdigimkt.b0.a;
import com.smartdigimkt.x.g;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.zip.GZIPOutputStream;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class bwT implements ED<com.bytedance.sdk.openadsdk.gq.gb> {
    private final Context gb;

    public static class gb {
        final String Czi;
        final ArrayList<Integer> LQ;

        @Nullable
        public final com.bytedance.sdk.openadsdk.core.model.gb Ofk;
        final long ax;
        final int cHk;
        final int gb;
        final int gq;
        final String id;
        final String jK;
        final long pFY;

        public static gb gb(JSONObject jSONObject, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.lK lKVar) {
            String strOptString = jSONObject.optString("did");
            int iOptInt = jSONObject.optInt("processing_time_ms");
            long jOptLong = jSONObject.optLong("s_receive_ts");
            long jOptLong2 = jSONObject.optLong("s_send_ts");
            int iOptInt2 = jSONObject.optInt("status_code");
            String strOptString2 = jSONObject.optString("desc");
            String strOptString3 = jSONObject.optString("request_id");
            int iOptInt3 = jSONObject.optInt("reason");
            Pair<com.bytedance.sdk.openadsdk.core.model.gb, ArrayList<Integer>> pairGb = com.bytedance.sdk.openadsdk.core.pFY.gb(jSONObject, adSlot, lKVar);
            return pairGb == null ? new gb(strOptString, iOptInt, iOptInt2, strOptString2, iOptInt3, strOptString3, null, jOptLong, jOptLong2, null) : new gb(strOptString, iOptInt, iOptInt2, strOptString2, iOptInt3, strOptString3, (com.bytedance.sdk.openadsdk.core.model.gb) pairGb.first, jOptLong, jOptLong2, (ArrayList) pairGb.second);
        }

        private gb(String str, int i, int i2, String str2, int i3, String str3, @Nullable com.bytedance.sdk.openadsdk.core.model.gb gbVar, long j, long j2, ArrayList<Integer> arrayList) {
            this.gb = i;
            this.gq = i2;
            this.jK = str2;
            this.Czi = str3;
            this.Ofk = gbVar;
            this.id = str;
            this.cHk = i3;
            this.pFY = j;
            this.ax = j2;
            this.LQ = arrayList;
        }
    }

    public static class pFY {
        public final com.bytedance.sdk.openadsdk.core.model.MW ax;
        public final int gb;
        public final boolean pFY;

        public static pFY gb(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            int iOptInt = jSONObject.optInt("code");
            boolean zOptBoolean = jSONObject.optBoolean("verify");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            com.bytedance.sdk.openadsdk.core.model.MW mw = new com.bytedance.sdk.openadsdk.core.model.MW();
            if (jSONObjectOptJSONObject != null) {
                try {
                    mw.gb(jSONObjectOptJSONObject.optInt("reason"));
                    mw.pFY(jSONObjectOptJSONObject.optInt("corp_type"));
                    mw.ax(jSONObjectOptJSONObject.optInt("reward_amount"));
                    mw.gb(jSONObjectOptJSONObject.optString("reward_name"));
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.CJb.ax("NetApiImpl", th.getMessage());
                }
            }
            return new pFY(iOptInt, zOptBoolean, mw);
        }

        private pFY(int i, boolean z, com.bytedance.sdk.openadsdk.core.model.MW mw) {
            this.gb = i;
            this.pFY = z;
            this.ax = mw;
        }
    }

    private boolean ax(JSONObject jSONObject) {
        return jSONObject != null && jSONObject.length() > 0;
    }

    private boolean gq(String str) {
        if (com.bytedance.sdk.openadsdk.core.Czi.pFY.gb()) {
            return true;
        }
        if (!com.bytedance.sdk.openadsdk.core.Czi.pFY.gb(str)) {
            return false;
        }
        String strPFY = com.bytedance.sdk.openadsdk.core.Czi.pFY.pFY();
        if (!TextUtils.isEmpty(strPFY)) {
            com.bytedance.sdk.openadsdk.gq.ax.gb(strPFY, System.currentTimeMillis());
        }
        return true;
    }

    private boolean jK(JSONObject jSONObject) {
        if (jSONObject == null) {
            return false;
        }
        try {
            return jSONObject.optString("message").equalsIgnoreCase("success");
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pFY(final AdSlot adSlot, final com.bytedance.sdk.openadsdk.core.model.lK lKVar, final int i, final ED.gb gbVar) {
        com.bytedance.sdk.openadsdk.core.model.gb gbVar2;
        if (!ZMn.gq().Irz()) {
            gbVar.gb(40060, Ofk.gb(40060));
            return;
        }
        boolean zAx = com.bytedance.sdk.openadsdk.eo.gb.ax();
        if (!zAx) {
            pn.cHk();
        }
        final com.bytedance.sdk.openadsdk.core.model.ax axVar = new com.bytedance.sdk.openadsdk.core.model.ax();
        axVar.gb(adSlot);
        if (!com.bytedance.sdk.openadsdk.core.settings.id.gb()) {
            if (gbVar != null) {
                gbVar.gb(1000, "Ad request is temporarily paused, Please contact your AM");
                axVar.gb(1000);
                com.bytedance.sdk.openadsdk.core.model.ax.gb(axVar);
                return;
            }
            return;
        }
        if (!ZMn.gq().iwK()) {
            if (gbVar != null) {
                gbVar.gb(-16, Ofk.gb(-16));
                axVar.gb(1001);
                com.bytedance.sdk.openadsdk.core.model.ax.gb(axVar);
                return;
            }
            return;
        }
        if (gbVar == null) {
            return;
        }
        if (!TextUtils.isEmpty(adSlot.getBidAdm()) && !lKVar.cHk) {
            axVar.pFY(2);
            axVar.gb(adSlot.getBidAdm());
            if (com.bytedance.sdk.component.utils.kf.gq()) {
                com.bykv.vk.openvk.gb.gb.gb.Czi.pFY.gb(adSlot.getBidAdm());
            }
            if (ZMn.gq().QLD() && oD.gb().gq() == 1) {
                iwK.gb("Pangle_Debug_Mode", adSlot.getBidAdm(), this.gb);
            }
            try {
                JSONObject jSONObjectGb = gb(PangleNetworkBridge.jsonObjectInit(adSlot.getBidAdm()));
                if (jSONObjectGb == null) {
                    axVar.ax(12);
                    gb(gbVar, axVar);
                    return;
                }
                gb gbVarGb = gb.gb(jSONObjectGb, adSlot, lKVar);
                axVar.gb(gbVarGb.LQ);
                Rct.gb(gbVarGb.id);
                int i2 = gbVarGb.gq;
                if (i2 != 20000) {
                    gbVar.gb(i2, gbVarGb.jK);
                    axVar.gb(gbVarGb.gq);
                    axVar.ax(9);
                    com.bytedance.sdk.openadsdk.core.model.ax.gb(axVar);
                    return;
                }
                com.bytedance.sdk.openadsdk.core.model.gb gbVar3 = gbVarGb.Ofk;
                if (gbVar3 == null) {
                    axVar.ax(13);
                    gb(gbVar, axVar);
                    return;
                }
                if (gbVar3.gq() != null && !gbVarGb.Ofk.gq().isEmpty()) {
                    com.bytedance.sdk.openadsdk.kf.ax.gb(gbVarGb.Ofk.gq().get(0));
                }
                gb(gbVarGb.Ofk);
                if (gb(gbVarGb.Ofk, gbVar)) {
                    return;
                }
                com.bytedance.sdk.openadsdk.core.Rct.ax.gq.gb(gbVarGb.Ofk);
                gbVar.gb(gbVarGb.Ofk, axVar);
                Map<String, com.bytedance.sdk.openadsdk.core.model.bwT> mapGb = com.bytedance.sdk.openadsdk.core.model.gb.gb(gbVarGb.Ofk);
                if (mapGb != null) {
                    com.bytedance.sdk.openadsdk.Czi.pFY.gb().gb(mapGb);
                }
                pFY(gbVarGb.Ofk);
                com.bytedance.sdk.openadsdk.core.gq.gb.gb().gb(gbVarGb.Ofk);
                return;
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.CJb.gb("NetApiImpl", "get ad error: ", th);
                axVar.ax(14);
                axVar.pFY(th.getMessage());
                gb(gbVar, axVar);
                return;
            }
        }
        if (gq(adSlot.getCodeId())) {
            gbVar.gb(-8, Ofk.gb(-8));
            return;
        }
        if (lKVar != null && !TextUtils.isEmpty(lKVar.Rct)) {
            try {
                JSONObject jSONObjectGb2 = gb(PangleNetworkBridge.jsonObjectInit(lKVar.Rct));
                if (jSONObjectGb2 != null) {
                    gb gbVarGb2 = gb.gb(jSONObjectGb2, adSlot, lKVar);
                    CJb cJb = lKVar.Db;
                    if (cJb != null && (gbVar2 = gbVarGb2.Ofk) != null && cJb.gb(gbVar2)) {
                        com.bytedance.sdk.openadsdk.core.Rct.ax.gq.gb(gbVar2);
                        gbVar.gb(gbVar2, axVar);
                        return;
                    }
                }
            } catch (Throwable unused) {
            }
        }
        JSONObject jSONObjectGb3 = gb(adSlot, lKVar, i);
        if (jSONObjectGb3 == null) {
            gbVar.gb(-9, Ofk.gb(-9));
            axVar.gb(-9);
            com.bytedance.sdk.openadsdk.core.model.ax.gb(axVar);
            return;
        }
        if (ZMn.gq().QLD() && oD.gb().gq() == 1) {
            iwK.gb("Pangle_Debug_Mode", jSONObjectGb3.toString(), this.gb);
        }
        String strGb = iwK.gb("/api/ad/union/sdk/get_ads/", true, false);
        final com.bytedance.sdk.component.Czi.pFY.gq gqVarPFY = com.bytedance.sdk.openadsdk.fw.pFY.pFY().ax().pFY();
        try {
            gqVarPFY.pFY(com.bytedance.sdk.openadsdk.Ofk.gq.gb(gqVarPFY, strGb));
        } catch (Exception unused2) {
        }
        gqVarPFY.gb(jSONObjectGb3.toString(), ZMn.gq().kf());
        Map<String, String> mapGb2 = com.bytedance.sdk.openadsdk.core.LQ.ax.gb(strGb, jSONObjectGb3.toString());
        if (mapGb2 != null && mapGb2.size() > 0) {
            for (String str : mapGb2.keySet()) {
                try {
                    gqVarPFY.pFY(str, mapGb2.get(str));
                } catch (Exception e) {
                    com.bytedance.sdk.component.utils.CJb.ax("NetApiImpl", e.getMessage());
                }
            }
        }
        try {
            gqVarPFY.pFY("User-Agent", iwK.gq());
            gb(gqVarPFY, jSONObjectGb3);
        } catch (Exception unused3) {
        }
        final com.bytedance.sdk.openadsdk.utils.Xia xiaPFY = com.bytedance.sdk.openadsdk.utils.Xia.pFY();
        final Map<String, Object> requestExtraMap = adSlot.getRequestExtraMap();
        boolean z = id.pFY().fw() && requestExtraMap != null;
        if (z) {
            requestExtraMap.put("pgad_start", xiaPFY);
        }
        gqVarPFY.gb(10);
        gqVarPFY.gb("get_ad");
        com.bytedance.sdk.openadsdk.ZMn.ax.gb(new com.bytedance.sdk.openadsdk.ZMn.gq() { // from class: com.bytedance.sdk.openadsdk.core.bwT.8
            @Override // com.bytedance.sdk.openadsdk.ZMn.gq
            public com.bytedance.sdk.openadsdk.ZMn.pFY.gb generatorModel() {
                com.bytedance.sdk.openadsdk.ZMn.pFY.gb gbVar4 = new com.bytedance.sdk.openadsdk.ZMn.pFY.gb();
                gbVar4.pFY("get_ad");
                gbVar4.ax(adSlot.getCodeId());
                gbVar4.gq(iwK.ax(adSlot.getDurationSlotType()));
                return gbVar4;
            }
        });
        if (com.bytedance.sdk.component.utils.kf.gq()) {
            Thread.currentThread().getName();
        }
        if (zAx) {
            Map<String, Object> map = requestExtraMap;
            try {
                com.bytedance.sdk.component.Czi.pFY pfyGb = gqVarPFY.gb();
                com.bytedance.sdk.component.Czi.pFY pfy = pfyGb == null ? new com.bytedance.sdk.component.Czi.pFY(false, 5001, "response is null, content type is not support!!", null, "REQUEST_BODY_NULL", 1L, 1L) : pfyGb;
                if (pfy.cHk()) {
                    boolean z2 = z;
                    try {
                        gb(gqVarPFY, pfy, z2, map, xiaPFY, adSlot, axVar, gbVar, lKVar, i);
                    } catch (Throwable th2) {
                        th = th2;
                        z = z2;
                        map = map;
                        axVar = axVar;
                        gb(gqVarPFY, new IOException(th.getMessage()), new com.bytedance.sdk.component.Czi.pFY(false, 5002, "execute method throw exception", null, "REQUEST_BODY_EXCEPTION", 1L, 1L), adSlot, z, map, gbVar, axVar);
                    }
                } else {
                    gb(gqVarPFY, new IOException(pfy.pFY()), pfy, adSlot, z, map, gbVar, axVar);
                    com.bytedance.sdk.openadsdk.utils.eo.gb(gqVarPFY.gq());
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } else {
            final boolean z3 = z;
            gqVarPFY.gb(new com.bytedance.sdk.component.Czi.gb.pFY() { // from class: com.bytedance.sdk.openadsdk.core.bwT.9
                @Override // com.bytedance.sdk.component.Czi.gb.gb
                public void gb(com.bytedance.sdk.component.Czi.pFY.ax axVar2, com.bytedance.sdk.component.Czi.pFY pfy2) {
                    bwT.this.gb(axVar2, pfy2, z3, (Map<String, Object>) requestExtraMap, xiaPFY, adSlot, axVar, gbVar, lKVar, i);
                }

                @Override // com.bytedance.sdk.component.Czi.gb.pFY
                public void gb(com.bytedance.sdk.component.Czi.pFY.ax axVar2, IOException iOException, com.bytedance.sdk.component.Czi.pFY pfy2) {
                    bwT.this.gb(gqVarPFY, iOException, pfy2, adSlot, z3, (Map<String, Object>) requestExtraMap, gbVar, axVar);
                    if (axVar2 != null) {
                        com.bytedance.sdk.openadsdk.utils.eo.gb(axVar2.gq());
                    }
                }
            });
        }
        com.bytedance.sdk.openadsdk.BPf.gb.pFY.gb.gb().gb(false);
    }

    @DungeonFlag
    private JSONObject ax() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("appid", id.pFY().gq());
            jSONObject.put("name", id.pFY().id());
            cHk(jSONObject);
            Context contextGb = ZMn.gb();
            String packageResourcePath = "";
            if (contextGb != null) {
                try {
                    packageResourcePath = contextGb.getPackageResourcePath();
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.CJb.ax("NetApiImpl", "failed to get the application installation package path. error: " + th.getMessage());
                }
            }
            jSONObject.put("package_install_path", packageResourcePath);
            int i = 0;
            jSONObject.put("is_paid_app", false);
            jSONObject.put("apk_sign", com.bytedance.sdk.openadsdk.common.pFY.Czi());
            jSONObject.put("app_running_time", (System.currentTimeMillis() - pn.gb()) / 1000);
            jSONObject.put("fmwname", DeviceUtils.LQ());
            jSONObject.put("is_init", pn.jK() ? 1 : 0);
            if (contextGb != null) {
                int rotation = ((WindowManager) contextGb.getSystemService("window")).getDefaultDisplay().getRotation();
                if (rotation == 0) {
                    i = 1;
                } else if (rotation == 1) {
                    i = 3;
                } else if (rotation == 2) {
                    i = 2;
                } else if (rotation == 3) {
                    i = 4;
                }
                jSONObject.put("orientation_support", new JSONArray().put(i));
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    @DungeonFlag
    private void cHk(JSONObject jSONObject) {
        try {
            jSONObject.put("package_name", iwK.cHk());
            jSONObject.put("version_code", iwK.Czi());
            jSONObject.put("version", iwK.Ofk());
        } catch (Exception unused) {
        }
    }

    private byte[] jK(String str) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        GZIPOutputStream gZIPOutputStream = null;
        if (str == null || str.length() == 0) {
            return null;
        }
        byte[] byteArray = new byte[0];
        try {
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    try {
                        GZIPOutputStream gZIPOutputStream2 = new GZIPOutputStream(byteArrayOutputStream);
                        try {
                            gZIPOutputStream2.write(str.getBytes(a.R1));
                            try {
                                gZIPOutputStream2.close();
                            } catch (IOException e) {
                                com.bytedance.sdk.component.utils.CJb.ax("NetApiImpl", e.toString());
                            }
                            byteArray = byteArrayOutputStream.toByteArray();
                            byteArrayOutputStream.close();
                        } catch (IOException e2) {
                            e = e2;
                            gZIPOutputStream = gZIPOutputStream2;
                            com.bytedance.sdk.component.utils.CJb.ax("NetApiImpl", e.toString());
                            if (gZIPOutputStream != null) {
                                try {
                                    gZIPOutputStream.close();
                                } catch (IOException e3) {
                                    com.bytedance.sdk.component.utils.CJb.ax("NetApiImpl", e3.toString());
                                }
                            }
                            if (byteArrayOutputStream != null) {
                                byteArray = byteArrayOutputStream.toByteArray();
                                byteArrayOutputStream.close();
                            }
                            return byteArray;
                        } catch (Throwable th) {
                            th = th;
                            gZIPOutputStream = gZIPOutputStream2;
                            if (gZIPOutputStream != null) {
                                try {
                                    gZIPOutputStream.close();
                                } catch (IOException e4) {
                                    com.bytedance.sdk.component.utils.CJb.ax("NetApiImpl", e4.toString());
                                }
                            }
                            if (byteArrayOutputStream == null) {
                                throw th;
                            }
                            byteArrayOutputStream.toByteArray();
                            try {
                                byteArrayOutputStream.close();
                                throw th;
                            } catch (IOException e5) {
                                com.bytedance.sdk.component.utils.CJb.ax("NetApiImpl", e5.toString());
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (IOException e6) {
                    e = e6;
                }
            } catch (IOException e7) {
                e = e7;
                byteArrayOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                byteArrayOutputStream = null;
            }
        } catch (IOException e8) {
            com.bytedance.sdk.component.utils.CJb.ax("NetApiImpl", e8.toString());
        }
        return byteArray;
    }

    public bwT(Context context) {
        this.gb = context;
    }

    @DungeonFlag
    private JSONObject gb(AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.lK lKVar, int i) {
        int i2;
        int i3;
        int i4;
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            String strJK = (lKVar == null || TextUtils.isEmpty(lKVar.gb)) ? iwK.jK() : lKVar.gb;
            if (i == 7) {
                if (lKVar != null && (i4 = lKVar.pFY) > 0) {
                    jSONObject2.put("req_type", i4);
                }
            } else if (i == 8) {
                if (lKVar != null && (i3 = lKVar.ax) > 0) {
                    jSONObject2.put("req_type", i3);
                }
            } else if (i == 3 && lKVar != null && (i2 = lKVar.gq) > 0) {
                jSONObject2.put("req_type", i2);
            }
            try {
                String strId = ZMn.gq().id();
                String strFw = ZMn.gq().fw();
                if (strId != null && strFw != null) {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("version", strId);
                    jSONObject3.put("param", strFw);
                    jSONObject2.put("abtest", jSONObject3);
                }
            } catch (Throwable unused) {
            }
            jSONObject2.put("request_id", strJK);
            iwK.gb(jSONObject2);
            jSONObject2.put("ad_sdk_version", BuildConfig.VERSION_NAME);
            jSONObject2.put("js_render_ver", com.bytedance.sdk.openadsdk.core.id.Rct.pFY());
            jSONObject2.put("js_render_v3_ver", com.bytedance.sdk.openadsdk.core.id.Rct.ax());
            jSONObject2.put("source_type", "app");
            jSONObject2.put("app", ax());
            jSONObject2.put(DeviceRequestsHelper.DEVICE_INFO_DEVICE, DeviceUtils.gb(this.gb, true));
            jSONObject2.put("user", gb(adSlot));
            jSONObject2.put("ua", iwK.gq());
            jSONObject2.put("channel", MediaTrack.ROLE_MAIN);
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(gb(adSlot, i, lKVar));
            jSONObject2.put("adslots", jSONArray);
            gb(jSONObject2, lKVar);
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            jSONObject2.put("ts", jCurrentTimeMillis);
            String strConcat = "";
            if (adSlot.getCodeId() != null && strJK != null) {
                strConcat = String.valueOf(jCurrentTimeMillis).concat(adSlot.getCodeId()).concat(strJK);
            }
            jSONObject2.put("req_sign", com.bytedance.sdk.component.utils.jK.gb(strConcat));
            if (com.bytedance.sdk.openadsdk.core.LQ.ax.jK() != 0) {
                jSONObject2.put("pglx", String.valueOf(com.bytedance.sdk.openadsdk.core.LQ.ax.jK()));
            }
            jSONObject2.put("adx_id", id.pFY().lw());
            Map<String, Object> requestExtraMap = adSlot.getRequestExtraMap();
            if (requestExtraMap != null) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("link_id", requestExtraMap.get(PAGMConst.KEY_MEDIATION_LINK_ID));
                jSONObject4.put("req_id", requestExtraMap.get(PAGMConst.KEY_MEDIATION_REQ_ID));
                jSONObject4.put("prime_rit", requestExtraMap.get(PAGMConst.KEY_MEDIATION_PRIME_RIT));
                jSONObject4.put("waterfall_id", requestExtraMap.get(PAGMConst.KEY_MEDIATION_WATERFALL_ID));
                jSONObject4.put("waterfall_version", requestExtraMap.get(PAGMConst.KEY_MEDIATION_WATERFALL_VERSION));
                String str = (String) requestExtraMap.get(PAGMConst.KEY_MEDIATION_BIDDING_PARAMS);
                if (!TextUtils.isEmpty(str)) {
                    JSONObject jSONObjectJsonObjectInit = PangleNetworkBridge.jsonObjectInit(str);
                    Iterator<String> itKeys = jSONObjectJsonObjectInit.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        jSONObject4.put(next, jSONObjectJsonObjectInit.get(next));
                    }
                }
                jSONObject2.put("mediation", jSONObject4);
            }
            com.bytedance.sdk.openadsdk.cHk.pFY.gb().gb(jSONObject2);
            jSONObject = gb(PangleEncryptConstant.CryptDataScene.GET_ADS, jSONObject2);
            if (jSONObject != null) {
                jSONObject.put("ad_sdk_version", BuildConfig.VERSION_NAME);
                jSONObject.put("oversea_version_type", 1);
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.CJb.ax("body data exception", th);
        }
        return jSONObject;
    }

    @NonNull
    private Map<String, String> gq(JSONObject jSONObject) {
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json; charset=utf-8");
        if (ax(jSONObject)) {
            map.put(RtspHeaders.CONTENT_ENCODING, "union_sdk_encode");
        }
        return map;
    }

    public static JSONArray ax(String str) {
        try {
            Set<com.bytedance.sdk.openadsdk.core.Is.gb.gb> setGb = com.bytedance.sdk.openadsdk.core.Is.gb.pFY.gb().gb(str);
            if (setGb != null && setGb.size() != 0) {
                JSONArray jSONArray = new JSONArray();
                for (com.bytedance.sdk.openadsdk.core.Is.gb.gb gbVar : setGb) {
                    if (gbVar != null && !TextUtils.isEmpty(gbVar.jK())) {
                        JSONObject jSONObject = new JSONObject();
                        String[] strArrSplit = gbVar.gb().split("_");
                        if (strArrSplit.length == 2) {
                            jSONObject.put("id", strArrSplit[1]);
                            jSONObject.put("md5", gbVar.pFY());
                            jSONArray.put(jSONObject);
                        }
                    }
                }
                return jSONArray;
            }
            return null;
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.CJb.gb("NetApiImpl", "getUgenParentTplIds: ", e);
            return null;
        }
    }

    private void gb(JSONObject jSONObject, com.bytedance.sdk.openadsdk.core.model.lK lKVar) {
        JSONArray jSONArray;
        if (lKVar == null || (jSONArray = lKVar.jK) == null) {
            return;
        }
        try {
            jSONObject.put("source_temai_product_ids", jSONArray);
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.ED
    public void gb(AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.lK lKVar, int i, CJb cJb) {
        if (!lKVar.cHk && TextUtils.isEmpty(adSlot.getBidAdm())) {
            if (!gb(lKVar) && cJb != null) {
                String strGb = cJb.gb();
                if (!TextUtils.isEmpty(strGb)) {
                    lKVar.Rct = strGb;
                    lKVar.Db = cJb;
                }
            }
            gb(adSlot, lKVar, i, (ED.gb) cJb);
            return;
        }
        gb(adSlot, lKVar, i, (ED.gb) cJb);
    }

    private boolean gb(com.bytedance.sdk.openadsdk.core.model.lK lKVar) {
        if (lKVar != null) {
            return lKVar.pFY == 2 || lKVar.ax == 2 || lKVar.gq == 2;
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ED
    public void gb(final AdSlot adSlot, final com.bytedance.sdk.openadsdk.core.model.lK lKVar, final int i, ED.gb gbVar) {
        if (lKVar != null && (lKVar.pFY == 2 || lKVar.ax == 2 || lKVar.gq == 2)) {
            adSlot.setPreload(true);
        }
        final com.bytedance.sdk.openadsdk.core.gb.gb gbVar2 = new com.bytedance.sdk.openadsdk.core.gb.gb(gbVar, adSlot, (adSlot.isPreload() || lKVar == null || lKVar.cHk) ? false : true);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            pn.pFY().post(new com.bytedance.sdk.component.Ofk.Ofk("getAd") { // from class: com.bytedance.sdk.openadsdk.core.bwT.1
                @Override // java.lang.Runnable
                public void run() {
                    bwT.this.pFY(adSlot, lKVar, i, gbVar2);
                }
            });
        } else {
            pFY(adSlot, lKVar, i, gbVar2);
        }
        if (com.bytedance.sdk.openadsdk.eo.gb.ax()) {
            pn.Czi();
        }
    }

    private void gb(com.bytedance.sdk.openadsdk.core.model.gb gbVar) {
        com.bytedance.sdk.openadsdk.core.model.bwT bwtCHk;
        if (gbVar == null || (bwtCHk = gbVar.cHk()) == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.settings.Db.OR(bwtCHk.Ebt());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(com.bytedance.sdk.component.Czi.pFY.gq gqVar, IOException iOException, com.bytedance.sdk.component.Czi.pFY pfy, final AdSlot adSlot, boolean z, Map<String, Object> map, ED.gb gbVar, com.bytedance.sdk.openadsdk.core.model.ax axVar) {
        String message;
        int iGb;
        com.bytedance.sdk.openadsdk.ZMn.ax.ax(new com.bytedance.sdk.openadsdk.ZMn.gq() { // from class: com.bytedance.sdk.openadsdk.core.bwT.10
            @Override // com.bytedance.sdk.openadsdk.ZMn.gq
            public com.bytedance.sdk.openadsdk.ZMn.pFY.gb generatorModel() {
                com.bytedance.sdk.openadsdk.ZMn.pFY.gb gbVar2 = new com.bytedance.sdk.openadsdk.ZMn.pFY.gb();
                gbVar2.pFY("get_ad");
                gbVar2.ax(adSlot.getCodeId());
                gbVar2.gq(iwK.ax(adSlot.getDurationSlotType()));
                gbVar2.gb(BuildConfig.VERSION_NAME);
                return gbVar2;
            }
        });
        if (pfy != null) {
            message = pfy.pFY();
        } else if (iOException != null) {
            message = iOException.getMessage();
        } else {
            message = "";
        }
        com.bytedance.sdk.openadsdk.utils.Xia xiaPFY = com.bytedance.sdk.openadsdk.utils.Xia.pFY();
        if (z) {
            map.put("pgad_end", Long.valueOf(xiaPFY.gb));
        }
        if (ZMn.gq().QLD() && oD.gb().gq() == 1) {
            iwK.gb("Pangle_Debug_Mode", iOException != null ? iOException.getMessage() : null, this.gb);
        }
        if (pfy != null) {
            iGb = pfy.gb();
        } else {
            iGb = (iOException == null || !(iOException instanceof SocketTimeoutException)) ? 601 : TypedValues.MotionType.TYPE_QUANTIZE_MOTION_PHASE;
        }
        if (gbVar != null) {
            gbVar.gb(iGb, message);
        }
        axVar.gb(iGb);
        axVar.ax(10);
        axVar.pFY(message);
        com.bytedance.sdk.openadsdk.core.model.ax.gb(axVar);
        com.bytedance.sdk.openadsdk.gq.gb.cHk.ax.incrementAndGet();
        com.bytedance.sdk.openadsdk.gq.gb.cHk.gb.incrementAndGet();
        com.bytedance.sdk.openadsdk.gq.gb.cHk.Czi.incrementAndGet();
        com.bytedance.sdk.openadsdk.gq.gb.cHk.jK();
        com.bytedance.sdk.openadsdk.gq.gb.cHk.gb(iGb, message);
        com.bytedance.sdk.openadsdk.gq.gb.cHk.ax();
        com.bytedance.sdk.openadsdk.kf.gb.jK.gb("get_ad", gqVar.gq(), iGb, message);
    }

    private void pFY(com.bytedance.sdk.openadsdk.core.model.gb gbVar) {
        List<com.bytedance.sdk.openadsdk.core.model.bwT> listGq = gbVar.gq();
        if (listGq == null || listGq.size() == 0) {
            return;
        }
        for (int i = 0; i < listGq.size(); i++) {
            com.bytedance.sdk.openadsdk.core.model.bwT bwt = listGq.get(i);
            if (bwt != null && bwt.td() == null) {
                gb("", 0, 0, bwt.SMs(), bwt);
                gb("", 0, 0, bwt.EHN(), bwt);
                List<com.bytedance.sdk.openadsdk.core.model.fw> listLbW = bwt.lbW();
                if (listLbW != null && listLbW.size() > 0) {
                    for (int i2 = 0; i2 < listLbW.size(); i2++) {
                        gb(bwt, listLbW.get(i2));
                    }
                }
                if (bwt.hZZ() != null) {
                    gb(bwt.hZZ().LQ(), bwt.hZZ().ax(), bwt.hZZ().pFY(), (com.bytedance.sdk.openadsdk.core.model.fw) null, bwt);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01c4 A[Catch: all -> 0x0061, TryCatch #1 {all -> 0x0061, blocks: (B:9:0x0031, B:11:0x004b, B:13:0x0055, B:16:0x0064, B:18:0x006a, B:20:0x007b, B:22:0x008f, B:24:0x009c, B:26:0x00a3, B:28:0x00b4, B:27:0x00ad, B:30:0x00c5, B:32:0x00c9, B:34:0x00da, B:37:0x00e2, B:39:0x00ed, B:41:0x00f1, B:42:0x00f6, B:58:0x013d, B:60:0x0145, B:62:0x014b, B:64:0x0158, B:66:0x0169, B:65:0x0161, B:73:0x01ab, B:75:0x01c4, B:76:0x01cb, B:78:0x01d3, B:81:0x01e1, B:82:0x0200, B:83:0x0205), top: B:92:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01e1 A[Catch: all -> 0x0061, TryCatch #1 {all -> 0x0061, blocks: (B:9:0x0031, B:11:0x004b, B:13:0x0055, B:16:0x0064, B:18:0x006a, B:20:0x007b, B:22:0x008f, B:24:0x009c, B:26:0x00a3, B:28:0x00b4, B:27:0x00ad, B:30:0x00c5, B:32:0x00c9, B:34:0x00da, B:37:0x00e2, B:39:0x00ed, B:41:0x00f1, B:42:0x00f6, B:58:0x013d, B:60:0x0145, B:62:0x014b, B:64:0x0158, B:66:0x0169, B:65:0x0161, B:73:0x01ab, B:75:0x01c4, B:76:0x01cb, B:78:0x01d3, B:81:0x01e1, B:82:0x0200, B:83:0x0205), top: B:92:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x010a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void gb(com.bytedance.sdk.component.Czi.pFY.ax r20, com.bytedance.sdk.component.Czi.pFY r21, boolean r22, java.util.Map<java.lang.String, java.lang.Object> r23, com.bytedance.sdk.openadsdk.utils.Xia r24, final com.bytedance.sdk.openadsdk.AdSlot r25, com.bytedance.sdk.openadsdk.core.model.ax r26, com.bytedance.sdk.openadsdk.core.ED.gb r27, com.bytedance.sdk.openadsdk.core.model.lK r28, int r29) {
        /*
            Method dump skipped, instruction units count: 637
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.bwT.gb(com.bytedance.sdk.component.Czi.pFY.ax, com.bytedance.sdk.component.Czi.pFY, boolean, java.util.Map, com.bytedance.sdk.openadsdk.utils.Xia, com.bytedance.sdk.openadsdk.AdSlot, com.bytedance.sdk.openadsdk.core.model.ax, com.bytedance.sdk.openadsdk.core.ED$gb, com.bytedance.sdk.openadsdk.core.model.lK, int):void");
    }

    @DungeonFlag
    private JSONObject pFY(@NonNull String str, List<FilterWord> list, JSONObject jSONObject, String str2, String str3) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("timestamp", System.currentTimeMillis());
            jSONObject3.put("ad_sdk_version", BuildConfig.VERSION_NAME);
            JSONObject jSONObjectJsonObjectInit = PangleNetworkBridge.jsonObjectInit(str);
            jSONObjectJsonObjectInit.put("gaid", com.bytedance.sdk.openadsdk.BPf.gb.pFY.gb.gb().pFY());
            jSONObject3.put("extra", jSONObjectJsonObjectInit.toString());
            jSONObject3.put("filter_words", gb(list));
            jSONObject3.put("dislike_source", str3);
            if (com.bytedance.sdk.openadsdk.core.settings.Db.Bt().jnv() && jSONObject != null && !TextUtils.isEmpty(str2)) {
                jSONObject3.put("creative_info", com.bytedance.sdk.component.utils.gb.gb(jSONObject).toString());
                jSONObject3.put("feedback_type", 1);
                jSONObject3.put("user_description", str2);
            }
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(jSONObject3);
            jSONObject2.put("actions", jSONArray);
        } catch (Exception unused) {
        }
        return jSONObject2;
    }

    @NonNull
    private Map<String, String> pFY() {
        HashMap map = new HashMap();
        map.put("Content-Type", "application/octet-stream;tt-data=a");
        return map;
    }

    private static String pFY(AdSlot adSlot) {
        String strPn = id.pFY().pn();
        if (adSlot == null) {
            if (TextUtils.isEmpty(strPn)) {
                return "";
            }
        } else {
            String userData = adSlot.getUserData();
            if (TextUtils.isEmpty(strPn)) {
                return userData;
            }
            if (!TextUtils.isEmpty(userData)) {
                HashSet hashSet = new HashSet();
                try {
                    JSONArray jSONArray = new JSONArray(userData);
                    int length = jSONArray.length();
                    for (int i = 0; i < length; i++) {
                        JSONObject jSONObject = jSONArray.getJSONObject(i);
                        if (jSONObject != null) {
                            hashSet.add(jSONObject.optString("name", null));
                        }
                    }
                    try {
                        JSONArray jSONArray2 = new JSONArray(strPn);
                        int length2 = jSONArray2.length();
                        for (int i2 = 0; i2 < length2; i2++) {
                            JSONObject jSONObject2 = jSONArray2.getJSONObject(i2);
                            if (jSONObject2 != null && !hashSet.contains(jSONObject2.optString("name", null))) {
                                jSONArray.put(jSONObject2);
                            }
                        }
                        return jSONArray.toString();
                    } catch (Throwable unused) {
                        return userData;
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        return strPn;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public static String pFY(int i, String str) {
        Object obj;
        if (i == 3) {
            return com.bytedance.sdk.component.utils.gb.ax(str);
        }
        if (i == 4) {
            Pair<Integer, String> pairDecryptType4 = PangleEncryptManager.decryptType4(str);
            if (pairDecryptType4 != null && (obj = pairDecryptType4.second) != null) {
                String str2 = (String) obj;
                lw.gb(true);
                return str2;
            }
            lw.gb(false);
            lw.gb(2, PangleEncryptConstant.CryptDataScene.GET_ADS, pairDecryptType4 != null ? ((Integer) pairDecryptType4.first).intValue() : 0);
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ED
    public com.bytedance.sdk.openadsdk.gq.jK pFY(JSONObject jSONObject) {
        int i;
        boolean z;
        boolean z2;
        String strPFY = "error unknown";
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!com.bytedance.sdk.openadsdk.core.settings.id.gb() || !ZMn.gq().Irz() || jSONObject == null || jSONObject.length() <= 0) {
            return null;
        }
        com.bytedance.sdk.component.Czi.pFY.gq gqVarPFY = com.bytedance.sdk.openadsdk.fw.pFY.pFY().ax().pFY();
        boolean z3 = false;
        int iGb = 0;
        try {
            JSONObject jSONObjectGb = gb(PangleEncryptConstant.CryptDataScene.STATS_LOG, jSONObject);
            gqVarPFY.gb(jSONObjectGb.toString(), ZMn.gq().kf());
            gqVarPFY.pFY(iwK.gq("/api/ad/union/sdk/stats/batch/"));
            gb(gqVarPFY, jSONObjectGb);
            gqVarPFY.pFY("User-Agent", iwK.gq());
            if (com.bytedance.sdk.openadsdk.core.settings.Db.Bt().FR()) {
                gqVarPFY.pFY("_disable_retry", "1");
            }
            com.bytedance.sdk.component.Czi.pFY pfyGb = gqVarPFY.gb();
            try {
            } catch (Throwable unused) {
                i = 0;
                z = false;
            }
            if (pfyGb == null) {
                return new com.bytedance.sdk.openadsdk.gq.jK(false, 0, "error unknown", false);
            }
            if (!pfyGb.cHk() || TextUtils.isEmpty(pfyGb.gq())) {
                z2 = false;
                z = false;
            } else {
                JSONObject jSONObjectJsonObjectInit = PangleNetworkBridge.jsonObjectInit(pfyGb.gq());
                int iOptInt = jSONObjectJsonObjectInit.optInt("code", -1);
                strPFY = jSONObjectJsonObjectInit.optString("data", "");
                z = true;
                z2 = iOptInt == 20000;
                if (iOptInt != 60005) {
                    z = false;
                }
            }
            try {
                iGb = pfyGb.gb();
                if (!pfyGb.cHk()) {
                    strPFY = pfyGb.pFY();
                    com.bytedance.sdk.openadsdk.utils.eo.gb(gqVarPFY.gq());
                }
            } catch (Throwable unused2) {
                i = iGb;
                z3 = z2;
                z2 = z3;
                iGb = i;
            }
            com.bytedance.sdk.openadsdk.gq.gb.gb.gb(com.bytedance.sdk.openadsdk.gq.gb.gb.pFY, z2, iGb, System.currentTimeMillis() - jCurrentTimeMillis);
            return new com.bytedance.sdk.openadsdk.gq.jK(z2, iGb, strPFY, z);
        } catch (Throwable unused3) {
            com.bytedance.sdk.openadsdk.gq.gb.gb.gb(com.bytedance.sdk.openadsdk.gq.gb.gb.pFY, false, 0, System.currentTimeMillis() - jCurrentTimeMillis);
            return new com.bytedance.sdk.openadsdk.gq.jK(false, 0, "error unknown", false);
        }
    }

    public static JSONArray pFY(String str) {
        try {
            Set<String> setPFY = com.bytedance.sdk.component.adexpress.gb.pFY.pFY.pFY(str);
            if (setPFY != null && setPFY.size() != 0) {
                JSONArray jSONArray = new JSONArray();
                Iterator<String> it = setPFY.iterator();
                while (it.hasNext()) {
                    com.bytedance.sdk.component.adexpress.gb.ax.pFY pfyGb = com.bytedance.sdk.component.adexpress.gb.pFY.pFY.gb(it.next());
                    if (pfyGb != null) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("id", pfyGb.pFY());
                        jSONObject.put("md5", pfyGb.ax());
                        jSONArray.put(jSONObject);
                    }
                }
                return jSONArray;
            }
            return null;
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.CJb.gb("NetApiImpl", "getParentTplIds: ", e);
            return null;
        }
    }

    private boolean gb(com.bytedance.sdk.openadsdk.core.model.gb gbVar, ED.gb gbVar2) {
        if (gbVar == null) {
            gbVar2.gb(40053, Ofk.gb(40053));
            return true;
        }
        List<com.bytedance.sdk.openadsdk.core.model.bwT> listGq = gbVar.gq();
        if (listGq.isEmpty()) {
            return false;
        }
        for (final com.bytedance.sdk.openadsdk.core.model.bwT bwt : listGq) {
            if (TextUtils.isEmpty(bwt.wIL().pFY()) || TextUtils.isEmpty(bwt.wIL().ax())) {
                gbVar2.gb(40053, Ofk.gb(40053));
                com.bytedance.sdk.openadsdk.gq.ax.gb(System.currentTimeMillis(), bwt, iwK.gb(bwt), "material_error", new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.core.bwT.13
                    @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
                    public JSONObject gb() {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            JSONObject jSONObject2 = new JSONObject();
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("ad_label", bwt.wIL().cHk());
                            jSONObject2.put("pag_json_data", jSONObject3.toString());
                            jSONObject.putOpt("ad_extra_data", jSONObject2.toString());
                            return jSONObject;
                        } catch (Exception e) {
                            e.getMessage();
                            return jSONObject;
                        }
                    }
                });
                return true;
            }
        }
        return false;
    }

    private void gb(String str, int i, int i2, com.bytedance.sdk.openadsdk.core.model.fw fwVar, com.bytedance.sdk.openadsdk.core.model.bwT bwt) {
        if (!TextUtils.isEmpty(str)) {
            com.bytedance.sdk.openadsdk.id.gq.gb(str).gb(i).pFY(i2).jK(Lb.jK(ZMn.gb())).gq(Lb.ax(ZMn.gb())).ax(1).gb(new com.bytedance.sdk.openadsdk.id.pFY(bwt, str, null), 4);
        } else {
            if (fwVar == null) {
                return;
            }
            com.bytedance.sdk.openadsdk.id.gq.gb(fwVar).ax(1).gb(new com.bytedance.sdk.openadsdk.id.pFY(bwt, fwVar.gb(), null), 4);
        }
    }

    private void gb(com.bytedance.sdk.openadsdk.core.model.bwT bwt, com.bytedance.sdk.openadsdk.core.model.fw fwVar) {
        if (fwVar == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.id.gq.gb(fwVar).ax(1).gb(new com.bytedance.sdk.openadsdk.id.pFY(bwt, fwVar.gb(), new com.bytedance.sdk.component.jK.YM() { // from class: com.bytedance.sdk.openadsdk.core.bwT.14
            @Override // com.bytedance.sdk.component.jK.YM
            public void gb(int i, String str, @Nullable Throwable th) {
            }

            @Override // com.bytedance.sdk.component.jK.YM
            public void gb(com.bytedance.sdk.component.jK.Is is) {
            }
        }), 4);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void gb(com.bytedance.sdk.component.pFY.gb.LQ r13, com.bytedance.sdk.openadsdk.core.model.lK r14, com.bytedance.sdk.openadsdk.utils.Xia r15, com.bytedance.sdk.openadsdk.utils.Xia r16, int r17, com.bytedance.sdk.openadsdk.utils.Xia r18, com.bytedance.sdk.openadsdk.core.model.bwT r19, java.lang.String r20) {
        /*
            r12 = this;
            com.bytedance.sdk.openadsdk.core.settings.cHk r0 = com.bytedance.sdk.openadsdk.core.ZMn.gq()
            boolean r0 = r0.td()
            if (r0 != 0) goto Lb
            goto L44
        Lb:
            org.json.JSONObject r8 = new org.json.JSONObject
            r8.<init>()
            r2 = 0
            if (r14 == 0) goto L24
            com.bytedance.sdk.openadsdk.utils.Xia r0 = r14.LQ     // Catch: java.lang.Exception -> L44
            long r4 = r0.gb     // Catch: java.lang.Exception -> L44
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 <= 0) goto L24
            r5 = r18
            long r2 = r5.gb(r0)     // Catch: java.lang.Exception -> L44
        L22:
            r10 = r2
            goto L27
        L24:
            r5 = r18
            goto L22
        L27:
            r9 = 0
            r0 = r13
            r1 = r14
            r2 = r15
            r3 = r16
            r4 = r17
            r6 = r19
            r7 = r20
            gb(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Exception -> L44
            java.lang.String r0 = "load_ad_time"
            r13 = r19
            r14 = r20
            r15 = r0
            r18 = r8
            r16 = r10
            com.bytedance.sdk.openadsdk.gq.ax.gb(r13, r14, r15, r16, r18)     // Catch: java.lang.Exception -> L44
        L44:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.bwT.gb(com.bytedance.sdk.component.pFY.gb.LQ, com.bytedance.sdk.openadsdk.core.model.lK, com.bytedance.sdk.openadsdk.utils.Xia, com.bytedance.sdk.openadsdk.utils.Xia, int, com.bytedance.sdk.openadsdk.utils.Xia, com.bytedance.sdk.openadsdk.core.model.bwT, java.lang.String):void");
    }

    private static void gb(com.bytedance.sdk.component.pFY.gb.LQ lq, com.bytedance.sdk.openadsdk.core.model.lK lKVar, com.bytedance.sdk.openadsdk.utils.Xia xia, com.bytedance.sdk.openadsdk.utils.Xia xia2, int i, com.bytedance.sdk.openadsdk.utils.Xia xia3, com.bytedance.sdk.openadsdk.core.model.bwT bwt, String str, JSONObject jSONObject, boolean z) throws JSONException {
        if (lKVar != null) {
            com.bytedance.sdk.openadsdk.utils.Xia xia4 = lKVar.LQ;
            if (xia4.gb > 0) {
                jSONObject.put("client_start_time", xia.gb(xia4));
            }
        }
        jSONObject.put("network_time", xia2.gb(xia));
        jSONObject.put("sever_time", i);
        jSONObject.put("client_end_time", xia3.gb(xia2));
        if (str.equals("open_ad")) {
            jSONObject.put("is_icon_only", bwt.lw() ? 1 : 0);
        }
        if (bwt != null) {
            jSONObject.put("render_control_type", bwt.sF());
        }
        jSONObject.put("webview_cache_size", com.bytedance.sdk.component.adexpress.jK.jK.gb().ax());
        jSONObject.put("sync_barrier_open", z ? 1 : 0);
        long j = lq.pFY;
        if (j > 0) {
            jSONObject.put("enqueue_2_run_ts", lq.ax - j);
            jSONObject.put("run_2_connect_end_ts", lq.jK - lq.pFY);
            jSONObject.put("connect_end_2_response_end_ts", lq.cHk - lq.jK);
            jSONObject.put("response_end_2_callback_end_ts", SystemClock.elapsedRealtime() - lq.cHk);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.ED
    @WorkerThread
    @DungeonFlag
    public com.bytedance.sdk.openadsdk.gq.jK gb(JSONObject jSONObject, String str, boolean z) {
        Object obj;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            byte[] bArrEncryptV3 = null;
            if (!com.bytedance.sdk.openadsdk.core.settings.id.gb()) {
                return null;
            }
            com.bytedance.sdk.component.Czi.pFY.gq gqVarPFY = com.bytedance.sdk.openadsdk.fw.pFY.pFY().ax().pFY();
            gqVarPFY.pFY(str);
            if (com.bytedance.sdk.openadsdk.core.settings.Db.Bt().TXb()) {
                gqVarPFY.pFY("_disable_retry", "1");
            }
            boolean z2 = true;
            if (z) {
                com.bytedance.sdk.openadsdk.core.settings.cHk chkBt = com.bytedance.sdk.openadsdk.core.settings.Db.Bt();
                PangleEncryptConstant.CryptDataScene cryptDataScene = PangleEncryptConstant.CryptDataScene.APP_LOG;
                boolean zGb = chkBt.gb(cryptDataScene);
                byte[] bArrJK = jK(jSONObject.toString());
                if (zGb) {
                    Pair<Integer, byte[]> pairEncryptType4WithoutBase64 = PangleEncryptManager.encryptType4WithoutBase64(bArrJK);
                    if (pairEncryptType4WithoutBase64 != null && (obj = pairEncryptType4WithoutBase64.second) != null && ((byte[]) obj).length > 0) {
                        bArrEncryptV3 = (byte[]) obj;
                        lw.pFY(true);
                    } else {
                        int iIntValue = pairEncryptType4WithoutBase64 != null ? ((Integer) pairEncryptType4WithoutBase64.first).intValue() : 0;
                        lw.pFY(false);
                        lw.gb(1, cryptDataScene, iIntValue);
                    }
                }
                if (bArrEncryptV3 != null) {
                    gqVarPFY.pFY(RtspHeaders.CONTENT_ENCODING, "union_sdk_encode");
                    gqVarPFY.pFY("x-pgli18n", "4");
                    gqVarPFY.gb("application/octet-stream;tt-data=a", bArrEncryptV3);
                } else {
                    bArrEncryptV3 = PangleEncryptManager.encryptV3(bArrJK);
                    if (bArrEncryptV3 != null) {
                        gb(pFY(), gqVarPFY);
                        gqVarPFY.gb("application/octet-stream;tt-data=a", bArrEncryptV3);
                    }
                }
            }
            if (bArrEncryptV3 == null) {
                try {
                    JSONObject jSONObjectGb = com.bytedance.sdk.component.utils.gb.gb(jSONObject);
                    if (!ax(jSONObjectGb)) {
                        jSONObjectGb = jSONObject;
                    }
                    gb(gq(jSONObjectGb), gqVarPFY);
                    gqVarPFY.gb(jSONObjectGb.toString(), ZMn.gq().kf());
                } catch (OutOfMemoryError e) {
                    com.bytedance.sdk.component.utils.CJb.ax("NetApiImpl", e.toString());
                    return new com.bytedance.sdk.openadsdk.gq.jK(false, -2, "encrypt_error", false);
                }
            }
            com.bytedance.sdk.component.Czi.pFY pfyGb = gqVarPFY.gb();
            boolean zJK = (pfyGb == null || !pfyGb.cHk() || TextUtils.isEmpty(pfyGb.gq())) ? false : jK(PangleNetworkBridge.jsonObjectInit(pfyGb.gq()));
            String strPFY = "error unknown";
            int iGb = pfyGb != null ? pfyGb.gb() : 0;
            if (!zJK && iGb == 200) {
                strPFY = "server say not success";
            } else {
                if (pfyGb != null && pfyGb.pFY() != null) {
                    strPFY = pfyGb.pFY();
                }
                z2 = false;
            }
            if (pfyGb == null) {
                com.bytedance.sdk.openadsdk.kf.gb.jK.gb("applog", str, -1, "response is null");
            } else if (!pfyGb.cHk()) {
                com.bytedance.sdk.openadsdk.kf.gb.jK.gb("applog", str, iGb, pfyGb.pFY());
            }
            gb(jSONObject, z);
            com.bytedance.sdk.openadsdk.gq.gb.gb.gb(com.bytedance.sdk.openadsdk.gq.gb.gb.gb, zJK, iGb, System.currentTimeMillis() - jCurrentTimeMillis);
            return new com.bytedance.sdk.openadsdk.gq.jK(zJK, iGb, strPFY, z2);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.CJb.gb("NetApiImpl", "uploadEvent error", th);
            return new com.bytedance.sdk.openadsdk.gq.jK(false, 509, "service_busy", false);
        }
    }

    private void gb(Map<String, String> map, com.bytedance.sdk.component.Czi.pFY.gq gqVar) {
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                try {
                    gqVar.pFY(entry.getKey(), entry.getValue());
                } catch (Exception e) {
                    com.bytedance.sdk.component.utils.CJb.ax("NetApiImpl", "ADD header exceptopn", e.getMessage());
                }
            }
        }
        try {
            gqVar.pFY("User-Agent", iwK.gq());
        } catch (Exception e2) {
            com.bytedance.sdk.component.utils.CJb.ax("NetApiImpl", "ADD header exceptopn", e2.getMessage());
        }
    }

    private void gb(JSONObject jSONObject, boolean z) throws Throwable {
        Object obj;
        if (id.pFY().BPf()) {
            try {
                jSONObject.getJSONObject(g.B).put("aid", "4562");
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.CJb.ax("NetApiImpl", "reportETEvent error", e.getMessage());
            }
            com.bytedance.sdk.component.Czi.pFY.gq gqVarPFY = com.bytedance.sdk.openadsdk.fw.pFY.pFY().ax().pFY();
            gqVarPFY.pFY(iwK.eo());
            byte[] bArrEncryptV3 = null;
            if (z) {
                com.bytedance.sdk.openadsdk.core.settings.cHk chkBt = com.bytedance.sdk.openadsdk.core.settings.Db.Bt();
                PangleEncryptConstant.CryptDataScene cryptDataScene = PangleEncryptConstant.CryptDataScene.APP_LOG;
                boolean zGb = chkBt.gb(cryptDataScene);
                byte[] bArrJK = jK(jSONObject.toString());
                if (zGb) {
                    Pair<Integer, byte[]> pairEncryptType4WithoutBase64 = PangleEncryptManager.encryptType4WithoutBase64(bArrJK);
                    if (pairEncryptType4WithoutBase64 != null && (obj = pairEncryptType4WithoutBase64.second) != null && ((byte[]) obj).length > 0) {
                        bArrEncryptV3 = (byte[]) obj;
                        lw.pFY(true);
                    } else {
                        int iIntValue = pairEncryptType4WithoutBase64 != null ? ((Integer) pairEncryptType4WithoutBase64.first).intValue() : 0;
                        lw.pFY(false);
                        lw.gb(1, cryptDataScene, iIntValue);
                    }
                }
                if (bArrEncryptV3 != null) {
                    gqVarPFY.pFY(RtspHeaders.CONTENT_ENCODING, "union_sdk_encode");
                    gqVarPFY.pFY("x-pgli18n", "4");
                    gqVarPFY.gb("application/octet-stream;tt-data=a", bArrEncryptV3);
                } else {
                    bArrEncryptV3 = PangleEncryptManager.encryptV3(bArrJK);
                    if (bArrEncryptV3 != null) {
                        gb(pFY(), gqVarPFY);
                        gqVarPFY.gb("application/octet-stream;tt-data=a", bArrEncryptV3);
                    }
                }
            }
            if (bArrEncryptV3 == null) {
                JSONObject jSONObjectGb = com.bytedance.sdk.component.utils.gb.gb(jSONObject);
                if (ax(jSONObjectGb)) {
                    jSONObject = jSONObjectGb;
                }
                gb(gq(jSONObject), gqVarPFY);
                gqVarPFY.gb(jSONObject.toString(), ZMn.gq().kf());
            }
            gqVarPFY.gb(7);
            gqVarPFY.gb("et_applog");
            gqVarPFY.gb(new com.bytedance.sdk.component.Czi.gb.gb() { // from class: com.bytedance.sdk.openadsdk.core.bwT.15
                @Override // com.bytedance.sdk.component.Czi.gb.gb
                public void gb(com.bytedance.sdk.component.Czi.pFY.ax axVar, com.bytedance.sdk.component.Czi.pFY pfy) {
                    if (pfy == null || !pfy.cHk()) {
                        return;
                    }
                    pfy.gq();
                }

                @Override // com.bytedance.sdk.component.Czi.gb.gb
                public void gb(com.bytedance.sdk.component.Czi.pFY.ax axVar, IOException iOException) {
                    iOException.getMessage();
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.ED
    public void gb(@NonNull String str, List<FilterWord> list, JSONObject jSONObject, String str2, String str3) {
        JSONObject jSONObjectPFY;
        if (com.bytedance.sdk.openadsdk.core.settings.id.gb() && (jSONObjectPFY = pFY(str, list, jSONObject, str2, str3)) != null) {
            com.bytedance.sdk.component.Czi.pFY.gq gqVarPFY = com.bytedance.sdk.openadsdk.fw.pFY.pFY().ax().pFY();
            final String strGq = iwK.gq("/api/ad/union/dislike_event/");
            JSONObject jSONObjectGb = gb(PangleEncryptConstant.CryptDataScene.DISLIKE, jSONObjectPFY);
            String string = jSONObjectGb != null ? jSONObjectGb.toString() : null;
            gb(gqVarPFY, jSONObjectGb);
            gqVarPFY.pFY(strGq);
            gqVarPFY.gq(string);
            gqVarPFY.gb(7);
            gqVarPFY.gb("dislike");
            com.bytedance.sdk.openadsdk.ZMn.ax.gb(new com.bytedance.sdk.openadsdk.ZMn.gq() { // from class: com.bytedance.sdk.openadsdk.core.bwT.2
                @Override // com.bytedance.sdk.openadsdk.ZMn.gq
                public com.bytedance.sdk.openadsdk.ZMn.pFY.gb generatorModel() {
                    com.bytedance.sdk.openadsdk.ZMn.pFY.gb gbVar = new com.bytedance.sdk.openadsdk.ZMn.pFY.gb();
                    gbVar.pFY("dislike");
                    return gbVar;
                }
            });
            gqVarPFY.gb(new com.bytedance.sdk.component.Czi.gb.gb() { // from class: com.bytedance.sdk.openadsdk.core.bwT.3
                @Override // com.bytedance.sdk.component.Czi.gb.gb
                public void gb(com.bytedance.sdk.component.Czi.pFY.ax axVar, com.bytedance.sdk.component.Czi.pFY pfy) {
                    if (pfy == null) {
                        com.bytedance.sdk.openadsdk.kf.gb.jK.gb("dislike", strGq, -1, "response is null");
                        com.bytedance.sdk.openadsdk.ZMn.ax.ax(new com.bytedance.sdk.openadsdk.ZMn.gq() { // from class: com.bytedance.sdk.openadsdk.core.bwT.3.3
                            @Override // com.bytedance.sdk.openadsdk.ZMn.gq
                            public com.bytedance.sdk.openadsdk.ZMn.pFY.gb generatorModel() {
                                com.bytedance.sdk.openadsdk.ZMn.pFY.gb gbVar = new com.bytedance.sdk.openadsdk.ZMn.pFY.gb();
                                gbVar.pFY("dislike");
                                return gbVar;
                            }
                        });
                    } else if (pfy.cHk()) {
                        com.bytedance.sdk.openadsdk.ZMn.ax.pFY(new com.bytedance.sdk.openadsdk.ZMn.gq() { // from class: com.bytedance.sdk.openadsdk.core.bwT.3.1
                            @Override // com.bytedance.sdk.openadsdk.ZMn.gq
                            public com.bytedance.sdk.openadsdk.ZMn.pFY.gb generatorModel() {
                                com.bytedance.sdk.openadsdk.ZMn.pFY.gb gbVar = new com.bytedance.sdk.openadsdk.ZMn.pFY.gb();
                                gbVar.pFY("dislike");
                                return gbVar;
                            }
                        });
                    } else {
                        com.bytedance.sdk.openadsdk.ZMn.ax.ax(new com.bytedance.sdk.openadsdk.ZMn.gq() { // from class: com.bytedance.sdk.openadsdk.core.bwT.3.2
                            @Override // com.bytedance.sdk.openadsdk.ZMn.gq
                            public com.bytedance.sdk.openadsdk.ZMn.pFY.gb generatorModel() {
                                com.bytedance.sdk.openadsdk.ZMn.pFY.gb gbVar = new com.bytedance.sdk.openadsdk.ZMn.pFY.gb();
                                gbVar.pFY("dislike");
                                return gbVar;
                            }
                        });
                        com.bytedance.sdk.openadsdk.kf.gb.jK.gb("dislike", strGq, pfy.gb(), pfy.pFY());
                    }
                }

                @Override // com.bytedance.sdk.component.Czi.gb.gb
                public void gb(com.bytedance.sdk.component.Czi.pFY.ax axVar, IOException iOException) {
                    com.bytedance.sdk.openadsdk.kf.gb.jK.gb("dislike", strGq, -1, iOException != null ? iOException.getMessage() : AbstractJsonLexerKt.NULL);
                    if (axVar != null) {
                        com.bytedance.sdk.openadsdk.utils.eo.gb(axVar.gq());
                    }
                    com.bytedance.sdk.openadsdk.ZMn.ax.ax(new com.bytedance.sdk.openadsdk.ZMn.gq() { // from class: com.bytedance.sdk.openadsdk.core.bwT.3.4
                        @Override // com.bytedance.sdk.openadsdk.ZMn.gq
                        public com.bytedance.sdk.openadsdk.ZMn.pFY.gb generatorModel() {
                            com.bytedance.sdk.openadsdk.ZMn.pFY.gb gbVar = new com.bytedance.sdk.openadsdk.ZMn.pFY.gb();
                            gbVar.pFY("dislike");
                            return gbVar;
                        }
                    });
                }
            });
            try {
                String strOptString = PangleNetworkBridge.jsonObjectInit(str).optString("cid", "");
                if (TextUtils.isEmpty(strOptString)) {
                    return;
                }
                com.bytedance.sdk.openadsdk.cHk.pFY.gb().gb("dislike", strOptString, (String) null, (String) null);
            } catch (JSONException e) {
                com.bytedance.sdk.component.utils.CJb.ax(e.getMessage(), new Object[0]);
            }
        }
    }

    private static JSONObject gb(PangleEncryptConstant.CryptDataScene cryptDataScene, JSONObject jSONObject) {
        if (com.bytedance.sdk.openadsdk.core.settings.Db.Bt().gb(cryptDataScene)) {
            JSONObject jSONObjectEncryptType4 = PangleEncryptManager.encryptType4(jSONObject, new Wm(cryptDataScene));
            lw.gb(jSONObjectEncryptType4);
            return jSONObjectEncryptType4;
        }
        return com.bytedance.sdk.component.utils.gb.gb(jSONObject);
    }

    private JSONArray gb(List<FilterWord> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<FilterWord> it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().getId());
        }
        return jSONArray;
    }

    private void gb(ED.gb gbVar, com.bytedance.sdk.openadsdk.core.model.ax axVar) {
        gbVar.gb(-1, Ofk.gb(-1));
        axVar.gb(-1);
        com.bytedance.sdk.openadsdk.core.model.ax.gb(axVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(ED.pFY pfy) {
        pfy.gb(-1, Ofk.gb(-1));
    }

    public static JSONObject gb(AdSlot adSlot) {
        lK lKVar;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("personalized_ad", ZMn.gq().Lb());
            jSONObject.put("lmt", DeviceUtils.ax());
            jSONObject.put("gdpr", id.pFY().Is());
            jSONObject.put("pa_consent", id.pFY().Rct());
            jSONObject.put("is_gdpr_user", ZMn.gq().UF());
            if (adSlot != null && lK.gb.containsKey(Integer.valueOf(adSlot.getCodeId())) && (lKVar = lK.gb.get(Integer.valueOf(adSlot.getCodeId()))) != null) {
                jSONObject.put("lastadomain", lKVar.pFY());
                jSONObject.put("lastbundle", lKVar.ax());
                jSONObject.put("lastclick", lKVar.gq());
                jSONObject.put("lastskip", lKVar.jK());
            }
            gb(jSONObject, "data", pFY(adSlot));
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private static void gb(JSONObject jSONObject, String str, String str2) throws JSONException {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        jSONObject.put(str, str2);
    }

    private JSONObject gb(AdSlot adSlot, int i, com.bytedance.sdk.openadsdk.core.model.lK lKVar) {
        Object obj;
        Object obj2;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", adSlot.getCodeId());
            jSONObject.put("adtype", i);
            if (!TextUtils.isEmpty(adSlot.getAdId()) || !TextUtils.isEmpty(adSlot.getCreativeId()) || !TextUtils.isEmpty(adSlot.getExt())) {
                JSONObject jSONObject2 = new JSONObject();
                if (!TextUtils.isEmpty(adSlot.getAdId())) {
                    jSONObject2.put(CreativeInfo.c, adSlot.getAdId());
                }
                if (!TextUtils.isEmpty(adSlot.getCreativeId())) {
                    jSONObject2.put("creative_id", adSlot.getCreativeId());
                }
                if (adSlot.getExt() != null) {
                    jSONObject2.put("ext", adSlot.getExt());
                }
                jSONObject.put("preview_ads", jSONObject2);
            }
            if (lKVar != null) {
                jSONObject.put("render_method", lKVar.id);
                int i2 = lKVar.id;
                if (i2 == 1) {
                    gb(jSONObject, "accepted_size", adSlot.getImgAcceptedWidth(), adSlot.getImgAcceptedHeight());
                } else if (i2 == 2) {
                    gb(jSONObject, "accepted_size", adSlot.getExpressViewAcceptedWidth(), adSlot.getExpressViewAcceptedHeight());
                }
            } else {
                jSONObject.put("render_method", 1);
                gb(jSONObject, "accepted_size", adSlot.getImgAcceptedWidth(), adSlot.getImgAcceptedHeight());
            }
            jSONObject.put("ptpl_ids", pFY(adSlot.getCodeId()));
            jSONObject.put("ugen_ptpl_ids", ax(adSlot.getCodeId()));
            jSONObject.put("ptpl_ids_v3", ax(adSlot.getCodeId() + "_v3"));
            jSONObject.put("pos", AdSlot.getPosition(i));
            jSONObject.put("is_support_dpl", adSlot.isSupportDeepLink());
            if (i == 1 || i == 5) {
                jSONObject.put("is_origin_ad", true);
            }
            if (lKVar != null && (obj2 = lKVar.Czi) != null) {
                jSONObject.put("session_params", obj2);
            }
            if (lKVar != null && (obj = lKVar.Ofk) != null) {
                jSONObject.put("common_params", obj);
            }
            int adCount = adSlot.getAdCount();
            if (adCount <= 0) {
                adCount = 1;
            }
            if (adCount > 3) {
                adCount = 3;
            }
            if (i == 7 || i == 8) {
                adCount = 1;
            }
            if (lKVar != null && lKVar.jK != null) {
                adCount = adSlot.getAdCount();
            }
            jSONObject.put("ad_count", adCount);
            if (i == 1) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("is_rotate_banner", adSlot.getIsRotateBanner());
                jSONObject3.put("rotate_time", adSlot.getRotateTime());
                jSONObject3.put("rotate_order", adSlot.getRotateOrder());
                jSONObject3.put("type", adSlot.getBannerType());
                jSONObject.put("banner", jSONObject3);
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private void gb(JSONObject jSONObject, String str, int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            jSONObject2.put("width", i);
            jSONObject2.put("height", i2);
            jSONArray.put(jSONObject2);
            jSONObject.put(str, jSONArray);
        } catch (Exception unused) {
        }
    }

    private void gb(JSONObject jSONObject, String str, float f, float f2) {
        if (f < 0.0f || f2 < 0.0f) {
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            jSONObject2.put("width", (int) f);
            jSONObject2.put("height", (int) f2);
            jSONArray.put(jSONObject2);
            jSONObject.put(str, jSONArray);
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.ED
    public void gb(JSONObject jSONObject, final ED.pFY pfy) {
        if (!com.bytedance.sdk.openadsdk.core.settings.id.gb()) {
            if (pfy != null) {
                pfy.gb(1000, "Ad request is temporarily paused, Please contact your AM");
            }
        } else {
            if (jSONObject == null || pfy == null) {
                return;
            }
            JSONObject jSONObjectGb = gb(PangleEncryptConstant.CryptDataScene.REWARD_VERIFY, jSONObject);
            com.bytedance.sdk.component.Czi.pFY.gq gqVarPFY = com.bytedance.sdk.openadsdk.fw.pFY.pFY().ax().pFY();
            try {
                gqVarPFY.pFY(com.bytedance.sdk.openadsdk.Ofk.gq.gb(gqVarPFY, iwK.gq("/api/ad/union/sdk/reward_video/reward/")));
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.CJb.ax("NetApiImpl", e.getMessage());
            }
            gb(gqVarPFY, jSONObjectGb);
            gqVarPFY.gq(jSONObjectGb != null ? jSONObjectGb.toString() : "");
            gqVarPFY.gb(10);
            gqVarPFY.gb("reward");
            com.bytedance.sdk.openadsdk.ZMn.ax.gb(new com.bytedance.sdk.openadsdk.ZMn.gq() { // from class: com.bytedance.sdk.openadsdk.core.bwT.4
                @Override // com.bytedance.sdk.openadsdk.ZMn.gq
                public com.bytedance.sdk.openadsdk.ZMn.pFY.gb generatorModel() {
                    com.bytedance.sdk.openadsdk.ZMn.pFY.gb gbVar = new com.bytedance.sdk.openadsdk.ZMn.pFY.gb();
                    gbVar.pFY("reward");
                    return gbVar;
                }
            });
            gqVarPFY.gb(new com.bytedance.sdk.component.Czi.gb.gb() { // from class: com.bytedance.sdk.openadsdk.core.bwT.5
                @Override // com.bytedance.sdk.component.Czi.gb.gb
                public void gb(com.bytedance.sdk.component.Czi.pFY.ax axVar, com.bytedance.sdk.component.Czi.pFY pfy2) throws JSONException {
                    pFY pfyGb;
                    int i;
                    if (pfy2 == null) {
                        com.bytedance.sdk.openadsdk.ZMn.ax.ax(new com.bytedance.sdk.openadsdk.ZMn.gq() { // from class: com.bytedance.sdk.openadsdk.core.bwT.5.3
                            @Override // com.bytedance.sdk.openadsdk.ZMn.gq
                            public com.bytedance.sdk.openadsdk.ZMn.pFY.gb generatorModel() {
                                com.bytedance.sdk.openadsdk.ZMn.pFY.gb gbVar = new com.bytedance.sdk.openadsdk.ZMn.pFY.gb();
                                gbVar.pFY("reward");
                                return gbVar;
                            }
                        });
                        com.bytedance.sdk.openadsdk.kf.gb.jK.gb("reward", axVar.gq(), -1, "response is null");
                        bwT.this.gb(pfy);
                        return;
                    }
                    if (!pfy2.cHk() || TextUtils.isEmpty(pfy2.gq())) {
                        String strGb = Ofk.gb(-2);
                        int iGb = pfy2.gb();
                        if (!pfy2.cHk() && !TextUtils.isEmpty(pfy2.pFY())) {
                            strGb = pfy2.pFY();
                        }
                        pfy.gb(iGb, strGb);
                        com.bytedance.sdk.openadsdk.ZMn.ax.ax(new com.bytedance.sdk.openadsdk.ZMn.gq() { // from class: com.bytedance.sdk.openadsdk.core.bwT.5.2
                            @Override // com.bytedance.sdk.openadsdk.ZMn.gq
                            public com.bytedance.sdk.openadsdk.ZMn.pFY.gb generatorModel() {
                                com.bytedance.sdk.openadsdk.ZMn.pFY.gb gbVar = new com.bytedance.sdk.openadsdk.ZMn.pFY.gb();
                                gbVar.pFY("reward");
                                return gbVar;
                            }
                        });
                        if (pfy2.cHk()) {
                            return;
                        }
                        com.bytedance.sdk.openadsdk.kf.gb.jK.gb("reward", axVar.gq(), iGb, strGb);
                        return;
                    }
                    try {
                        JSONObject jSONObjectJsonObjectInit = PangleNetworkBridge.jsonObjectInit(pfy2.gq());
                        String strPFY = bwT.pFY(jSONObjectJsonObjectInit.optInt("cypher", -1), jSONObjectJsonObjectInit.optString("message"));
                        if (!TextUtils.isEmpty(strPFY)) {
                            try {
                                jSONObjectJsonObjectInit = PangleNetworkBridge.jsonObjectInit(strPFY);
                            } catch (Throwable unused) {
                            }
                        }
                        pfyGb = pFY.gb(jSONObjectJsonObjectInit);
                        i = pfyGb.gb;
                    } catch (JSONException e2) {
                        com.bytedance.sdk.component.utils.CJb.ax("NetApiImpl", e2.getMessage());
                        bwT.this.gb(pfy);
                    }
                    if (i != 20000) {
                        pfy.gb(i, Ofk.gb(i));
                    } else if (pfyGb.ax == null) {
                        bwT.this.gb(pfy);
                    } else {
                        pfy.gb(pfyGb);
                        com.bytedance.sdk.openadsdk.ZMn.ax.pFY(new com.bytedance.sdk.openadsdk.ZMn.gq() { // from class: com.bytedance.sdk.openadsdk.core.bwT.5.1
                            @Override // com.bytedance.sdk.openadsdk.ZMn.gq
                            public com.bytedance.sdk.openadsdk.ZMn.pFY.gb generatorModel() {
                                com.bytedance.sdk.openadsdk.ZMn.pFY.gb gbVar = new com.bytedance.sdk.openadsdk.ZMn.pFY.gb();
                                gbVar.pFY("reward");
                                return gbVar;
                            }
                        });
                    }
                }

                @Override // com.bytedance.sdk.component.Czi.gb.gb
                public void gb(com.bytedance.sdk.component.Czi.pFY.ax axVar, IOException iOException) {
                    String message;
                    if (iOException != null) {
                        message = iOException.getMessage();
                    } else {
                        message = "";
                    }
                    pfy.gb(-2, message);
                    if (axVar != null) {
                        String strGq = axVar.gq();
                        com.bytedance.sdk.openadsdk.utils.eo.gb(strGq);
                        com.bytedance.sdk.openadsdk.kf.gb.jK.gb("reward", strGq, -1, message);
                    }
                    com.bytedance.sdk.openadsdk.ZMn.ax.ax(new com.bytedance.sdk.openadsdk.ZMn.gq() { // from class: com.bytedance.sdk.openadsdk.core.bwT.5.4
                        @Override // com.bytedance.sdk.openadsdk.ZMn.gq
                        public com.bytedance.sdk.openadsdk.ZMn.pFY.gb generatorModel() {
                            com.bytedance.sdk.openadsdk.ZMn.pFY.gb gbVar = new com.bytedance.sdk.openadsdk.ZMn.pFY.gb();
                            gbVar.pFY("reward");
                            return gbVar;
                        }
                    });
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.ED
    public JSONObject gb(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return jSONObject;
        }
        try {
            int iOptInt = jSONObject.optInt("cypher", -1);
            String strOptString = jSONObject.optString("message");
            String strOptString2 = jSONObject.optString("auction_price", "");
            String strPFY = pFY(iOptInt, strOptString);
            if (TextUtils.isEmpty(strPFY)) {
                return jSONObject;
            }
            JSONObject jSONObjectJsonObjectInit = PangleNetworkBridge.jsonObjectInit(strPFY);
            try {
                jSONObjectJsonObjectInit.put("auction_price", strOptString2);
                return jSONObjectJsonObjectInit;
            } catch (Throwable unused) {
                return jSONObjectJsonObjectInit;
            }
        } catch (Throwable unused2) {
            return jSONObject;
        }
    }

    private void gb(com.bytedance.sdk.component.Czi.pFY.gq gqVar, JSONObject jSONObject) {
        try {
            if (ax(jSONObject) && jSONObject.optInt("cypher") == 4) {
                gqVar.pFY("x-pgli18n", "4");
                gqVar.pFY("Content-Type", "application/json; charset=utf-8");
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.ED
    public com.bytedance.sdk.component.adexpress.gb.ax.gb gb() {
        com.bytedance.sdk.component.adexpress.gb.ax.gb gbVarGb = null;
        if (!com.bytedance.sdk.openadsdk.core.settings.id.gb()) {
            return null;
        }
        long jCurrentTimeMillis = (System.currentTimeMillis() / 1000) - com.bytedance.sdk.openadsdk.multipro.gq.gq.gb("tpl_fetch_model", "date", 0L);
        String strNU = ZMn.gq().nU();
        String strPFY = com.bytedance.sdk.openadsdk.multipro.gq.gq.pFY("tpl_fetch_model", g.x, "");
        if (jCurrentTimeMillis <= ZMn.gq().lw() && jCurrentTimeMillis >= 0 && TextUtils.equals(strNU, strPFY)) {
            String strPFY2 = com.bytedance.sdk.openadsdk.multipro.gq.gq.pFY("tpl_fetch_model", "model", "");
            try {
                if (!TextUtils.isEmpty(strPFY2)) {
                    return com.bytedance.sdk.component.adexpress.gb.ax.gb.jK(strPFY2);
                }
            } catch (Exception unused) {
            }
        }
        try {
            com.bytedance.sdk.component.Czi.pFY.pFY pfyAx = com.bytedance.sdk.openadsdk.fw.pFY.pFY().ax().ax();
            String strGb = com.bytedance.sdk.openadsdk.Ofk.gq.gb(pfyAx, strNU);
            pfyAx.pFY(strGb);
            com.bytedance.sdk.component.Czi.pFY pfyGb = pfyAx.gb();
            if (pfyGb == null || !pfyGb.cHk()) {
                return null;
            }
            JSONObject jSONObjectJsonObjectInit = PangleNetworkBridge.jsonObjectInit(pfyGb.gq());
            jSONObjectJsonObjectInit.put("template_fetch_url", strGb);
            gbVarGb = com.bytedance.sdk.component.adexpress.gb.ax.gb.gb(jSONObjectJsonObjectInit);
            com.bytedance.sdk.openadsdk.multipro.gq.gq.gb("tpl_fetch_model", "date", Long.valueOf(System.currentTimeMillis() / 1000));
            com.bytedance.sdk.openadsdk.multipro.gq.gq.gb("tpl_fetch_model", "model", jSONObjectJsonObjectInit.toString());
            com.bytedance.sdk.openadsdk.multipro.gq.gq.gb("tpl_fetch_model", g.x, strNU);
            return gbVarGb;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.CJb.ax("NetApiImpl", th.getMessage());
            return gbVarGb;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.ED
    public void gb(String str) {
        com.bytedance.sdk.component.Czi.pFY.pFY pfyAx = com.bytedance.sdk.openadsdk.fw.pFY.pFY().ax().ax();
        pfyAx.pFY(str);
        pfyAx.gb("upload_bidding");
        pfyAx.gb(7);
        pfyAx.gb(new com.bytedance.sdk.component.Czi.gb.gb() { // from class: com.bytedance.sdk.openadsdk.core.bwT.6
            @Override // com.bytedance.sdk.component.Czi.gb.gb
            public void gb(com.bytedance.sdk.component.Czi.pFY.ax axVar, IOException iOException) {
            }

            @Override // com.bytedance.sdk.component.Czi.gb.gb
            public void gb(com.bytedance.sdk.component.Czi.pFY.ax axVar, com.bytedance.sdk.component.Czi.pFY pfy) {
                pfy.gq();
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.ED
    public void gb(JSONObject jSONObject, String str) {
        com.bytedance.sdk.component.Czi.pFY.gq gqVarPFY = com.bytedance.sdk.openadsdk.fw.pFY.pFY().ax().pFY();
        gqVarPFY.pFY(str);
        Pair<String, String> pairGenerateRequestHeader = ApmHelper.generateRequestHeader();
        gqVarPFY.pFY("cypher", (String) pairGenerateRequestHeader.first);
        gqVarPFY.pFY("transfer-param", (String) pairGenerateRequestHeader.second);
        gqVarPFY.pFY("x-pangle-target-idc", ZMn.gq().eE());
        gqVarPFY.gb(jSONObject);
        gqVarPFY.gb(5);
        gqVarPFY.gb("apm_pv");
        gqVarPFY.gb(new com.bytedance.sdk.component.Czi.gb.gb() { // from class: com.bytedance.sdk.openadsdk.core.bwT.7
            @Override // com.bytedance.sdk.component.Czi.gb.gb
            public void gb(com.bytedance.sdk.component.Czi.pFY.ax axVar, IOException iOException) {
            }

            @Override // com.bytedance.sdk.component.Czi.gb.gb
            public void gb(com.bytedance.sdk.component.Czi.pFY.ax axVar, com.bytedance.sdk.component.Czi.pFY pfy) {
                pfy.gq();
            }
        });
    }
}
