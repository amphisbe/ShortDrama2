package com.bytedance.sdk.openadsdk.core.settings;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.lK;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.oD;
import com.bytedance.sdk.openadsdk.multipro.aidl.BinderPoolService;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.OR;
import com.bytedance.sdk.openadsdk.utils.eo;
import com.bytedance.sdk.openadsdk.utils.iwK;
import com.example.mvvm.utils.MainConstant;
import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.google.android.gms.cast.MediaTrack;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import com.smartdigimkt.b0.a;
import com.smartdigimkt.q0.b;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class Is extends com.bytedance.sdk.component.Ofk.Ofk {
    private final Set<jK> ax;
    private final gb gb;
    private final LQ pFY;

    public interface gb {
        void gb(boolean z);
    }

    public Is(gb gbVar, LQ lq, jK... jKVarArr) {
        super("SetF");
        HashSet hashSet = new HashSet();
        this.ax = hashSet;
        this.gb = gbVar;
        this.pFY = lq;
        hashSet.addAll(Arrays.asList(jKVarArr));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(String str, Map<String, String> map) {
        int i = 1;
        try {
            if (!TextUtils.isEmpty(str) && map != null) {
                HashMap map2 = new HashMap();
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (key != null) {
                        map2.put(key.toLowerCase(Locale.US), entry.getValue());
                    }
                }
                String str2 = (String) map2.get("active-control");
                if (str2 != null) {
                    int i2 = Integer.parseInt(str2);
                    String str3 = (String) map2.get("ts");
                    if (str3 != null) {
                        long j = Long.parseLong(str3);
                        String str4 = (String) map2.get("pst");
                        String strGb = com.bykv.vk.openvk.gb.gb.gb.Czi.pFY.gb(str + i2 + j);
                        if (strGb != null) {
                            if (strGb.equalsIgnoreCase(str4)) {
                                i = i2;
                            }
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
        id.gb(i);
    }

    private JSONObject pFY(JSONObject jSONObject) {
        return com.bytedance.sdk.component.utils.gb.gb(jSONObject);
    }

    @Override // java.lang.Runnable
    public void run() {
        int iGb = lK.gb(ZMn.gb(), 0L);
        if (iGb == 0) {
            this.gb.gb(false);
            return;
        }
        JSONObject jSONObjectGb = gb(iGb);
        com.bytedance.sdk.component.Czi.pFY.gq gqVarPFY = com.bytedance.sdk.openadsdk.fw.pFY.pFY().ax().pFY();
        try {
            gqVarPFY.pFY(com.bytedance.sdk.openadsdk.Ofk.gq.gb(gqVarPFY, iwK.gb("/api/ad/union/sdk/settings/", false, true)));
            gqVarPFY.pFY("User-Agent", iwK.gq());
        } catch (Exception unused) {
        }
        String string = pFY(jSONObjectGb).toString();
        if (ZMn.gq().QLD() && oD.gb().gq() == 1) {
            iwK.gb("Pangle_Debug_Mode", string, ZMn.gb());
        }
        gqVarPFY.gb(string, ZMn.gq().kf());
        gqVarPFY.gb(6);
        gqVarPFY.gb(MainConstant.FILE_NAME_SETTING);
        com.bytedance.sdk.openadsdk.ZMn.ax.gb(new com.bytedance.sdk.openadsdk.ZMn.gq() { // from class: com.bytedance.sdk.openadsdk.core.settings.Is.1
            @Override // com.bytedance.sdk.openadsdk.ZMn.gq
            public com.bytedance.sdk.openadsdk.ZMn.pFY.gb generatorModel() {
                com.bytedance.sdk.openadsdk.ZMn.pFY.gb gbVar = new com.bytedance.sdk.openadsdk.ZMn.pFY.gb();
                gbVar.pFY("settings_fetch");
                return gbVar;
            }
        });
        gqVarPFY.gb(new com.bytedance.sdk.component.Czi.gb.gb() { // from class: com.bytedance.sdk.openadsdk.core.settings.Is.2
            @Override // com.bytedance.sdk.component.Czi.gb.gb
            public void gb(com.bytedance.sdk.component.Czi.pFY.ax axVar, com.bytedance.sdk.component.Czi.pFY pfy) throws JSONException {
                JSONObject jSONObjectJsonObjectInit;
                int iOptInt;
                int iGb2 = pfy.gb();
                String strGq = pfy.gq();
                if (ZMn.gq().QLD() && oD.gb().gq() == 1) {
                    iwK.gb("Pangle_Debug_Mode", strGq, ZMn.gb());
                }
                if (!pfy.cHk() || TextUtils.isEmpty(strGq)) {
                    com.bytedance.sdk.openadsdk.ZMn.ax.ax(new com.bytedance.sdk.openadsdk.ZMn.gq() { // from class: com.bytedance.sdk.openadsdk.core.settings.Is.2.2
                        @Override // com.bytedance.sdk.openadsdk.ZMn.gq
                        public com.bytedance.sdk.openadsdk.ZMn.pFY.gb generatorModel() {
                            com.bytedance.sdk.openadsdk.ZMn.pFY.gb gbVar = new com.bytedance.sdk.openadsdk.ZMn.pFY.gb();
                            gbVar.pFY("settings_fetch");
                            return gbVar;
                        }
                    });
                    if (axVar != null) {
                        eo.gb(axVar.gq());
                    }
                } else {
                    String strAx = null;
                    try {
                        jSONObjectJsonObjectInit = PangleNetworkBridge.jsonObjectInit(strGq);
                    } catch (JSONException unused2) {
                        jSONObjectJsonObjectInit = null;
                    }
                    if (jSONObjectJsonObjectInit != null && (iOptInt = jSONObjectJsonObjectInit.optInt("cypher", -1)) != -1) {
                        if (iOptInt == 3) {
                            strAx = com.bytedance.sdk.component.utils.gb.ax(jSONObjectJsonObjectInit.optString("message"));
                            if (!TextUtils.isEmpty(strAx)) {
                                try {
                                    jSONObjectJsonObjectInit = PangleNetworkBridge.jsonObjectInit(strAx);
                                } catch (Throwable unused3) {
                                }
                            }
                        }
                        try {
                            Is.this.gb(strAx, pfy.ax());
                        } catch (Throwable unused4) {
                        }
                        try {
                            Is.this.gb(jSONObjectJsonObjectInit);
                            ZMn.gq().gb(System.currentTimeMillis());
                            com.bytedance.sdk.openadsdk.ZMn.ax.pFY(new com.bytedance.sdk.openadsdk.ZMn.gq() { // from class: com.bytedance.sdk.openadsdk.core.settings.Is.2.1
                                @Override // com.bytedance.sdk.openadsdk.ZMn.gq
                                public com.bytedance.sdk.openadsdk.ZMn.pFY.gb generatorModel() {
                                    com.bytedance.sdk.openadsdk.ZMn.pFY.gb gbVar = new com.bytedance.sdk.openadsdk.ZMn.pFY.gb();
                                    gbVar.pFY("settings_fetch");
                                    return gbVar;
                                }
                            });
                            eo.pFY();
                        } catch (Throwable unused5) {
                        }
                        Is.this.gb.gb(true);
                        return;
                    }
                }
                if (!pfy.cHk()) {
                    com.bytedance.sdk.openadsdk.kf.gb.jK.gb("settings_fetch", axVar.gq(), iGb2, pfy.pFY());
                }
                Is.this.gb.gb(false);
            }

            @Override // com.bytedance.sdk.component.Czi.gb.gb
            public void gb(com.bytedance.sdk.component.Czi.pFY.ax axVar, IOException iOException) {
                Is.this.gb.gb(false);
                com.bytedance.sdk.openadsdk.ZMn.ax.ax(new com.bytedance.sdk.openadsdk.ZMn.gq() { // from class: com.bytedance.sdk.openadsdk.core.settings.Is.2.3
                    @Override // com.bytedance.sdk.openadsdk.ZMn.gq
                    public com.bytedance.sdk.openadsdk.ZMn.pFY.gb generatorModel() {
                        com.bytedance.sdk.openadsdk.ZMn.pFY.gb gbVar = new com.bytedance.sdk.openadsdk.ZMn.pFY.gb();
                        gbVar.pFY("settings_fetch");
                        return gbVar;
                    }
                });
                if (axVar != null) {
                    eo.gb(axVar.gq());
                    com.bytedance.sdk.openadsdk.kf.gb.jK.gb("settings_fetch", axVar.gq(), -1, iOException != null ? iOException.getMessage() : null);
                }
            }
        });
        com.bytedance.sdk.openadsdk.core.Is.pFY(com.bytedance.sdk.openadsdk.core.Rct.gb(ZMn.gb()));
        DeviceUtils.Rct();
    }

    public static JSONObject gb(int i) {
        JSONObject jSONObject = new JSONObject();
        try {
            cHk chkGq = ZMn.gq();
            jSONObject.put("model", Build.MODEL);
            jSONObject.put("device_city", iwK.bwT());
            com.bytedance.sdk.openadsdk.BPf.gb.pFY.gb.gb().gb(jSONObject);
            jSONObject.put("gdpr", com.bytedance.sdk.openadsdk.core.id.pFY().Is());
            jSONObject.put("pa_consent", com.bytedance.sdk.openadsdk.core.id.pFY().Rct());
            if (chkGq.lK("mcc")) {
                jSONObject.put("mcc", OR.pFY());
            }
            Context contextGb = ZMn.gb();
            jSONObject.put("conn_type", iwK.Czi(i));
            jSONObject.put("os", 1);
            jSONObject.put("oversea_version_type", 1);
            jSONObject.put(a.h1, Build.VERSION.RELEASE);
            jSONObject.put("aos_api_level", Build.VERSION.SDK_INT);
            jSONObject.put("sdk_version", BuildConfig.VERSION_NAME);
            jSONObject.put("language", com.bytedance.sdk.openadsdk.core.Rct.pFY());
            jSONObject.put("time_zone", iwK.lK());
            jSONObject.put("package_name", iwK.cHk());
            jSONObject.put(b.b0, iwK.gb() ? 1 : 2);
            jSONObject.put("app_version", iwK.Ofk());
            jSONObject.put("vendor", Build.MANUFACTURER);
            jSONObject.put("uuid", com.bytedance.sdk.openadsdk.core.Rct.ax(contextGb));
            String strGq = com.bytedance.sdk.openadsdk.core.id.pFY().gq();
            if (strGq != null) {
                jSONObject.put("app_id", strGq);
            }
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            jSONObject.put("ts", jCurrentTimeMillis);
            String strConcat = "";
            if (strGq != null) {
                strConcat = strGq.concat(String.valueOf(jCurrentTimeMillis)).concat(BuildConfig.VERSION_NAME);
            }
            jSONObject.put("req_sign", com.bytedance.sdk.component.utils.jK.gb(strConcat));
            jSONObject.put("tcstring", Db.ax(contextGb));
            jSONObject.put("tcf_gdpr", Db.pFY(contextGb));
            jSONObject.put("lmt", DeviceUtils.ax());
            jSONObject.put("locale_language", DeviceUtils.gq());
            jSONObject.put("channel", MediaTrack.ROLE_MAIN);
            JSONObject jSONObjectJK = chkGq.jK();
            if (jSONObjectJK != null) {
                jSONObject.put("digest", jSONObjectJK);
            }
            jSONObject.put("data_time", chkGq.cHk());
            jSONObject.put("app_set_id_scope", gq.pFY());
            jSONObject.put("app_set_id", gq.ax());
            jSONObject.put("installed_source", gq.gq());
            if (chkGq.lK("gaid")) {
                jSONObject.put("did", com.bytedance.sdk.openadsdk.core.Rct.gb(ZMn.gb()));
            }
            jSONObject.put("gaid", com.bytedance.sdk.openadsdk.BPf.gb.pFY.gb.gb().pFY());
            String strCzi = com.bytedance.sdk.openadsdk.core.id.pFY().Czi();
            if (!TextUtils.isEmpty(strCzi)) {
                jSONObject.put("mediation", strCzi);
            }
            jSONObject.put(DeviceRequestsHelper.DEVICE_INFO_DEVICE, DeviceUtils.gb(contextGb, true));
            jSONObject.put("adx_id", com.bytedance.sdk.openadsdk.core.id.pFY().lw());
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public boolean gb(@NonNull JSONObject jSONObject) {
        this.pFY.gb(jSONObject);
        for (jK jKVar : this.ax) {
            if (jKVar != null) {
                jKVar.gb(jSONObject);
            }
        }
        return this.pFY.ax;
    }

    public static boolean gb() {
        return BinderPoolService.gb;
    }
}
