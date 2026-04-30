package com.bytedance.sdk.openadsdk.gq;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.model.ixo;
import com.bytedance.sdk.openadsdk.utils.UF;
import com.bytedance.sdk.openadsdk.utils.lw;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.facebook.internal.NativeProtocol;
import com.facebook.share.internal.ShareConstants;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import com.smartdigimkt.b0.a;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class gb implements com.bytedance.sdk.component.cHk.gb.gq.gb.pFY {
    private String BPf;
    private com.bytedance.sdk.openadsdk.gq.pFY.gb CJb;
    private int Czi;
    private JSONObject Db;
    private String ED;
    private int Ofk;
    private final AtomicBoolean Rct;
    private String Wm;
    private String YM;
    private String ZMn;
    private boolean ax;
    private int bwT;
    private final String cHk;
    private String eo;
    private String fw;
    public final String gb;
    private long gq;
    private int id;
    private long jK;
    private String kf;
    protected final JSONObject pFY;
    private String pn;
    private static final Set<String> LQ = new HashSet(Arrays.asList("insight_log"));
    private static final Map<String, String> Is = new HashMap<String, String>() { // from class: com.bytedance.sdk.openadsdk.gq.gb.1
        {
            put("id", "extra_id");
            put(ShareConstants.FEED_SOURCE_PARAM, "extra_source");
            put("url", "extra_url");
            put("toolType", "extra_tool_type");
            put("storeOpenType", "store_open_type");
            put("errorCode", NativeProtocol.BRIDGE_ARG_ERROR_CODE);
            put("md5", "extra_md5");
            put("areaType", "area_type");
            put("rectInfo", "rect_info");
        }
    };

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.gq.gb$gb, reason: collision with other inner class name */
    public static final class C0284gb {
        private boolean BPf;
        private String CJb;
        private String Czi;
        private String Db;
        private String Is;
        private JSONObject LQ;
        private String Ofk;
        private final int Rct;
        private final long YM;
        private int ZMn;
        private String ax;
        private String cHk;
        private int fw;
        public int gb;
        private String gq;
        private String id;
        private String jK;
        private com.bytedance.sdk.openadsdk.gq.pFY.gb kf;
        private String pFY;
        private com.bytedance.sdk.openadsdk.gq.pFY.pFY pn;

        public C0284gb Czi(String str) {
            this.Czi = str;
            return this;
        }

        public C0284gb Ofk(String str) {
            this.CJb = str;
            return this;
        }

        public C0284gb ax(String str) {
            this.gq = str;
            return this;
        }

        public C0284gb cHk(String str) {
            this.id = str;
            return this;
        }

        public C0284gb gq(String str) {
            this.jK = str;
            return this;
        }

        public C0284gb jK(String str) {
            this.Ofk = str;
            return this;
        }

        public C0284gb pFY(String str) {
            this.ax = str;
            return this;
        }

        public C0284gb(long j, bwT bwt) {
            this.ZMn = -1;
            this.fw = -1;
            this.gb = -1;
            if (bwt != null) {
                this.BPf = ixo.pFY(bwt);
                this.ZMn = bwt.jtD();
                this.fw = bwt.HMo();
                this.gb = bwt.ZU();
            }
            this.YM = j;
            this.Rct = com.bytedance.sdk.component.utils.fw.ax(com.bytedance.sdk.openadsdk.core.ZMn.gb());
        }

        public C0284gb gb(String str) {
            this.Db = str;
            return this;
        }

        public C0284gb gb(JSONObject jSONObject) {
            if (jSONObject == null) {
                return this;
            }
            this.LQ = jSONObject;
            return this;
        }

        public void gb(com.bytedance.sdk.openadsdk.gq.pFY.gb gbVar) {
            com.bytedance.sdk.openadsdk.cHk.pFY.gb().gb(this.gq, this.CJb, this.Czi, this.ax);
            this.kf = gbVar;
            final gb gbVar2 = new gb(this);
            try {
                com.bytedance.sdk.openadsdk.gq.pFY.pFY pfy = this.pn;
                if (pfy != null) {
                    pfy.gb(gbVar2.pFY, this.YM);
                } else {
                    new com.bytedance.sdk.openadsdk.gq.pFY.ax().gb(gbVar2.pFY, this.YM);
                }
            } catch (Throwable unused) {
            }
            if (com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
                UF.ax(new com.bytedance.sdk.component.Ofk.Ofk("dispatchEvent") { // from class: com.bytedance.sdk.openadsdk.gq.gb.gb.1
                    @Override // java.lang.Runnable
                    public void run() {
                        com.bytedance.sdk.openadsdk.gq.gb.gq.gb(gbVar2);
                    }
                });
            } else {
                com.bytedance.sdk.openadsdk.gq.gb.gq.gb(gbVar2);
            }
        }
    }

    public gb(String str, JSONObject jSONObject) {
        this.cHk = "adiff";
        this.Rct = new AtomicBoolean(false);
        this.Db = new JSONObject();
        this.gb = str;
        this.pFY = jSONObject;
    }

    private boolean gb(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "0") || TextUtils.isEmpty(str3)) {
            return false;
        }
        str2.getClass();
        switch (str2) {
        }
        return false;
    }

    private boolean pFY(String str) {
        str.getClass();
        switch (str) {
            case "umeng":
            case "event_v1":
            case "event_v3":
            case "app_union":
                return true;
            default:
                return false;
        }
    }

    public JSONObject ax() {
        if (this.Rct.get()) {
            return this.pFY;
        }
        try {
            Czi();
            if (this.pFY.has("ad_extra_data")) {
                Object objOpt = this.pFY.opt("ad_extra_data");
                if (objOpt != null) {
                    try {
                        if (objOpt instanceof JSONObject) {
                            this.pFY.put("ad_extra_data", gb((JSONObject) objOpt).toString());
                        } else if (objOpt instanceof String) {
                            this.pFY.put("ad_extra_data", gb(PangleNetworkBridge.jsonObjectInit((String) objOpt)).toString());
                        }
                    } catch (JSONException e) {
                        CJb.ax("AdEvent", "json error", e.getMessage());
                    }
                }
            } else {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("adiff", this.gb);
                    if (this.ax) {
                        jSONObject.put("interaction_method", this.Czi);
                        jSONObject.put("real_interaction_method", this.Ofk);
                        jSONObject.put("image_mode", this.id);
                    }
                    this.pFY.put("ad_extra_data", jSONObject.toString());
                } catch (JSONException e2) {
                    CJb.ax("AdEvent", "json error", e2.getMessage());
                }
            }
            this.Rct.set(true);
        } catch (Throwable unused) {
        }
        return this.pFY;
    }

    private void Czi() throws JSONException {
        this.pFY.putOpt("app_log_url", this.Wm);
        this.pFY.putOpt(ViewHierarchyConstants.TAG_KEY, this.pn);
        this.pFY.putOpt("label", this.kf);
        this.pFY.putOpt("category", this.YM);
        if (!TextUtils.isEmpty(this.ZMn)) {
            try {
                this.pFY.putOpt("value", Long.valueOf(Long.parseLong(this.ZMn)));
            } catch (NumberFormatException unused) {
                this.pFY.putOpt("value", 0L);
            }
        }
        if (!TextUtils.isEmpty(this.BPf)) {
            try {
                this.pFY.putOpt("ext_value", Long.valueOf(Long.parseLong(this.BPf)));
            } catch (Exception unused2) {
            }
        }
        if (!TextUtils.isEmpty(this.ED)) {
            this.pFY.putOpt("log_extra", this.ED);
        }
        if (!TextUtils.isEmpty(this.eo)) {
            try {
                this.pFY.putOpt("ua_policy", Integer.valueOf(Integer.parseInt(this.eo)));
            } catch (NumberFormatException unused3) {
            }
        }
        gb(this.pFY, this.kf);
        try {
            this.pFY.putOpt(a.W, Integer.valueOf(this.bwT));
        } catch (Exception unused4) {
        }
        Iterator<String> itKeys = this.Db.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            this.pFY.putOpt(next, this.Db.opt(next));
        }
    }

    private void cHk() {
        JSONObject jSONObject = this.Db;
        if (jSONObject != null) {
            String strOptString = jSONObject.optString("value");
            String strOptString2 = this.Db.optString("category");
            String strOptString3 = this.Db.optString("log_extra");
            if (gb(this.ZMn, this.YM, this.ED)) {
                if (!TextUtils.isEmpty(strOptString) && TextUtils.equals(strOptString, "0")) {
                    return;
                }
                if (!TextUtils.isEmpty(strOptString2) && !pFY(strOptString2)) {
                    return;
                }
            } else {
                if ((TextUtils.isEmpty(strOptString) || TextUtils.equals(strOptString, "0")) && (TextUtils.isEmpty(this.ZMn) || TextUtils.equals(this.ZMn, "0"))) {
                    return;
                }
                if ((TextUtils.isEmpty(this.YM) || !pFY(this.YM)) && (TextUtils.isEmpty(strOptString2) || !pFY(strOptString2))) {
                    return;
                }
                if (TextUtils.isEmpty(this.ED) && TextUtils.isEmpty(strOptString3)) {
                    return;
                }
            }
        } else if (!gb(this.ZMn, this.YM, this.ED)) {
            return;
        }
        this.gq = com.bytedance.sdk.openadsdk.gq.gb.gq.gb.incrementAndGet();
    }

    private void pFY(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        for (String str : Is.keySet()) {
            try {
                if (jSONObject.has(str)) {
                    Object objOpt = jSONObject.opt(str);
                    jSONObject.remove(str);
                    jSONObject.put(Is.get(str), objOpt);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public String gq() {
        return this.gb;
    }

    public boolean jK() {
        Set<String> setIs;
        if (this.pFY == null || (setIs = com.bytedance.sdk.openadsdk.core.ZMn.gq().Is()) == null) {
            return false;
        }
        String strOptString = this.pFY.optString("label");
        if (!TextUtils.isEmpty(strOptString)) {
            return setIs.contains(strOptString);
        }
        if (TextUtils.isEmpty(this.kf)) {
            return false;
        }
        return setIs.contains(this.kf);
    }

    private JSONObject gb(JSONObject jSONObject) {
        try {
            if (!jSONObject.has("adiff")) {
                jSONObject.put("adiff", this.gb);
            }
            if (this.ax) {
                if (!jSONObject.has("interaction_method")) {
                    jSONObject.put("interaction_method", this.Czi);
                }
                if (!jSONObject.has("real_interaction_method")) {
                    jSONObject.put("real_interaction_method", this.Ofk);
                }
                if (!jSONObject.has("image_mode")) {
                    jSONObject.put("image_mode", this.id);
                }
            }
            if (com.bytedance.sdk.openadsdk.eo.gb.gb("replace_log_extra_key", false)) {
                pFY(jSONObject);
            }
            jSONObject.put("pangle_client_unique_id", "pangle-" + this.gb + "-" + System.currentTimeMillis());
            return jSONObject;
        } catch (Throwable th) {
            CJb.ax("AdEvent", th.getMessage() == null ? "error " : th.getMessage());
            return jSONObject;
        }
    }

    public gb(C0284gb c0284gb) {
        this.cHk = "adiff";
        this.Rct = new AtomicBoolean(false);
        this.Db = new JSONObject();
        if (!TextUtils.isEmpty(c0284gb.pFY)) {
            this.gb = c0284gb.pFY;
        } else {
            this.gb = lw.gb();
        }
        this.CJb = c0284gb.kf;
        this.ED = c0284gb.cHk;
        this.pn = c0284gb.ax;
        this.kf = c0284gb.gq;
        if (!TextUtils.isEmpty(c0284gb.jK)) {
            this.YM = c0284gb.jK;
        } else {
            this.YM = "app_union";
        }
        this.eo = c0284gb.Is;
        this.ZMn = c0284gb.Ofk;
        this.BPf = c0284gb.id;
        this.fw = c0284gb.Czi;
        this.bwT = c0284gb.Rct;
        this.Wm = c0284gb.Db;
        this.Db = c0284gb.LQ = c0284gb.LQ != null ? c0284gb.LQ : new JSONObject();
        JSONObject jSONObject = new JSONObject();
        this.pFY = jSONObject;
        if (!TextUtils.isEmpty(c0284gb.Db)) {
            try {
                jSONObject.put("app_log_url", c0284gb.Db);
            } catch (JSONException e) {
                CJb.ax("AdEvent", e.getMessage());
            }
        }
        this.Czi = c0284gb.ZMn;
        this.Ofk = c0284gb.fw;
        this.id = c0284gb.gb;
        this.ax = c0284gb.BPf;
        this.jK = System.currentTimeMillis();
        cHk();
    }

    @Override // com.bytedance.sdk.component.cHk.gb.gq.gb.pFY
    public long pFY() {
        return this.gq;
    }

    public JSONObject gb(boolean z) {
        JSONObject jSONObjectAx = ax();
        try {
            if (z) {
                JSONObject jSONObjectJsonObjectInit = PangleNetworkBridge.jsonObjectInit(jSONObjectAx.toString());
                JSONObject jSONObjectOptJSONObject = jSONObjectJsonObjectInit.optJSONObject("params");
                if (jSONObjectOptJSONObject == null) {
                    return jSONObjectJsonObjectInit;
                }
                jSONObjectOptJSONObject.remove("app_log_url");
                return jSONObjectJsonObjectInit;
            }
            JSONObject jSONObjectJsonObjectInit2 = PangleNetworkBridge.jsonObjectInit(jSONObjectAx.toString());
            jSONObjectJsonObjectInit2.remove("app_log_url");
            return jSONObjectJsonObjectInit2;
        } catch (JSONException e) {
            CJb.ax("AdEvent", e.getMessage());
            return jSONObjectAx;
        }
    }

    @Override // com.bytedance.sdk.component.cHk.gb.gq.gb.pFY
    public JSONObject gb(String str) {
        return ax();
    }

    @Override // com.bytedance.sdk.component.cHk.gb.gq.gb.pFY
    public long gb() {
        return this.jK;
    }

    private static void gb(JSONObject jSONObject, String str) {
        try {
            Set<String> set = LQ;
            if (!set.contains(str) && !set.contains(jSONObject.get("label"))) {
                jSONObject.putOpt("is_ad_event", "1");
            }
        } catch (Throwable th) {
            CJb.ax("AdEvent", th);
        }
    }
}
