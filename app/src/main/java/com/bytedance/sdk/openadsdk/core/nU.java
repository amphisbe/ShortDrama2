package com.bytedance.sdk.openadsdk.core;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import android.util.SparseArray;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.bytedance.sdk.component.utils.rpe;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.core.ED;
import com.bytedance.sdk.openadsdk.core.model.YM;
import com.bytedance.sdk.openadsdk.core.pFY.ax;
import com.bytedance.sdk.openadsdk.gq.gb;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.bytedance.sdk.openadsdk.utils.iwK;
import com.example.mvvm.utils.MainConstant;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.facebook.share.internal.ShareConstants;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.lang.ref.WeakReference;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class nU implements com.bytedance.sdk.component.adexpress.jK.pFY, rpe.gb, com.bytedance.sdk.openadsdk.LQ.pFY {
    private static final Map<String, Boolean> id;
    private JSONObject BPf;
    private com.bytedance.sdk.openadsdk.core.Db.gq.pFY Bn;
    private com.bytedance.sdk.component.adexpress.pFY.Is CJb;
    private gb ChH;
    private String Czi;
    private String Db;
    private JSONObject ED;
    private com.bytedance.sdk.openadsdk.core.widget.gb.gb HzY;
    private String Is;
    private com.bytedance.sdk.openadsdk.LQ.ax LQ;
    private String Lb;
    private HashMap<String, LQ> MW;
    private com.bytedance.sdk.openadsdk.Rct.ax OR;
    private com.bytedance.sdk.openadsdk.core.widget.jK Ofk;
    private boolean QLD;
    private WeakReference<View> Rct;
    private com.bytedance.sdk.openadsdk.gq.gq.jK UF;
    private com.bytedance.sdk.openadsdk.Rct.gb Wm;
    private com.bytedance.sdk.component.gb.ZMn Xia;
    private int YM;
    private com.bytedance.sdk.openadsdk.LQ.gq bwT;
    private ax cP;
    private com.bytedance.sdk.openadsdk.core.id.kf eo;
    private com.bytedance.sdk.openadsdk.core.model.bwT fw;
    protected Map<String, Object> gb;
    private com.bytedance.sdk.openadsdk.Rct.pFY iwK;
    private com.bytedance.sdk.openadsdk.core.pFY.gq ixo;
    private WeakReference<com.bytedance.sdk.component.id.cHk> jK;
    private com.bytedance.sdk.openadsdk.Rct.Czi jnv;
    private String kf;
    private com.bytedance.sdk.openadsdk.Rct.jK lK;
    private com.bytedance.sdk.openadsdk.Rct.cHk lw;
    boolean pFY;
    private int pn;
    private com.bytedance.sdk.openadsdk.Rct.LQ pst;
    private JSONObject rpe;
    private Context td;
    private boolean we;
    private boolean ZMn = true;
    private boolean oD = true;
    private boolean nU = false;
    private boolean vA = false;
    boolean ax = false;
    boolean gq = false;
    private boolean Dy = false;
    private final com.bytedance.sdk.component.utils.rpe cHk = new com.bytedance.sdk.component.utils.rpe(Looper.getMainLooper(), this);

    public static class ax implements Runnable {
        private final com.bytedance.sdk.openadsdk.core.id.kf gb;
        private final JSONObject pFY;

        @Override // java.lang.Runnable
        public void run() {
            nU.pFY(this.gb, this.pFY);
        }

        public ax(com.bytedance.sdk.openadsdk.core.id.kf kfVar, JSONObject jSONObject) {
            this.gb = kfVar;
            this.pFY = jSONObject;
        }
    }

    public interface gb {
        void gb();
    }

    public static class pFY {
        public String ax;
        public String gb;
        public JSONObject gq;
        public int jK;
        public String pFY;
    }

    private Context BPf() {
        WeakReference<com.bytedance.sdk.component.id.cHk> weakReference = this.jK;
        Activity activityGb = (weakReference == null || weakReference.get() == null) ? null : com.bytedance.sdk.component.utils.pFY.gb(this.jK.get());
        return activityGb == null ? this.td : activityGb;
    }

    private void CJb() {
        com.bytedance.sdk.openadsdk.Rct.LQ lq = this.pst;
        if (lq == null) {
            return;
        }
        lq.gb();
    }

    private void Db(JSONObject jSONObject) throws Exception {
        if (TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.model.ixo.Is(this.fw))) {
            return;
        }
        jSONObject.put("playable_style", com.bytedance.sdk.openadsdk.core.model.ixo.Is(this.fw));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ED() {
        com.bytedance.sdk.openadsdk.core.id.kf kfVar = this.eo;
        if (kfVar != null) {
            kfVar.gb();
        }
    }

    private void Rct(JSONObject jSONObject) throws Exception {
        gb(jSONObject, this.fw);
    }

    private WebView YM() {
        com.bytedance.sdk.component.id.cHk chk;
        WeakReference<com.bytedance.sdk.component.id.cHk> weakReference = this.jK;
        if (weakReference == null || (chk = weakReference.get()) == null) {
            return null;
        }
        return chk.getWebView();
    }

    private JSONObject ZMn() {
        try {
            View view = this.Rct.get();
            com.bytedance.sdk.component.id.cHk chk = this.jK.get();
            if (view != null && chk != null) {
                int[] iArrPFY = Lb.pFY(view);
                int[] iArrPFY2 = Lb.pFY((View) chk);
                if (iArrPFY != null && iArrPFY2 != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("x", Lb.ax(ZMn.gb(), iArrPFY[0] - iArrPFY2[0]));
                    jSONObject.put("y", Lb.ax(ZMn.gb(), iArrPFY[1] - iArrPFY2[1]));
                    jSONObject.put("w", Lb.ax(ZMn.gb(), view.getWidth()));
                    jSONObject.put("h", Lb.ax(ZMn.gb(), view.getHeight()));
                    jSONObject.put("isExist", true);
                    return jSONObject;
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    private void bwT() {
        if (this.td == null || TextUtils.isEmpty(ZMn.gq().oD())) {
            return;
        }
        TTWebsiteActivity.gb(this.td, this.fw, this.Lb);
    }

    private void eo() {
        com.bytedance.sdk.openadsdk.Rct.LQ lq = this.pst;
        if (lq == null) {
            return;
        }
        lq.pFY();
    }

    private static List<String> fw() {
        return Arrays.asList("appInfo", "adInfo", "getTemplateInfo", "getTeMaiAds");
    }

    private void kf(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.Rct.ax axVar = this.OR;
        if (axVar == null || jSONObject == null) {
            return;
        }
        axVar.gb(jSONObject.optBoolean("isRenderSuc", false), jSONObject.optInt("code", -1), jSONObject.optString("msg", ""));
    }

    private void pn(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.gq.gq.jK jKVar;
        if (jSONObject == null || (jKVar = this.UF) == null) {
            return;
        }
        jKVar.pFY(jSONObject);
    }

    public void Czi() {
        com.bytedance.sdk.openadsdk.Rct.ax axVar;
        if (this.we && (axVar = this.OR) != null) {
            axVar.gb();
            return;
        }
        Context context = this.td;
        if ((context instanceof Activity) && com.bytedance.sdk.openadsdk.utils.ED.gb((Activity) context)) {
            ((Activity) this.td).finish();
        }
    }

    public void Is() {
        lw();
    }

    public boolean LQ() {
        com.bytedance.sdk.openadsdk.core.model.bwT bwt = this.fw;
        return bwt != null && bwt.xz() == 1;
    }

    public void Ofk() {
        com.bytedance.sdk.openadsdk.core.id.kf kfVar = this.eo;
        if (kfVar != null) {
            kfVar.pFY();
        }
    }

    public boolean cHk() {
        return this.ax;
    }

    @Override // com.bytedance.sdk.component.adexpress.jK.pFY
    @JavascriptInterface
    public String getTemplateInfo() {
        gb("getTemplateInfo", true);
        try {
            JSONObject jSONObject = this.ED;
            if (jSONObject != null) {
                jSONObject.put(MainConstant.FILE_NAME_SETTING, Wm());
                com.bytedance.sdk.openadsdk.core.model.bwT bwt = this.fw;
                if (bwt != null && bwt.czc() != null) {
                    this.ED.put("dynamic_configs", this.fw.czc());
                }
                com.bytedance.sdk.openadsdk.core.model.bwT bwt2 = this.fw;
                if (bwt2 != null) {
                    this.ED.put(ShareConstants.MEDIA_EXTENSION, bwt2.hgp());
                }
            }
            gb("getTemplateInfo", false);
            return this.ED.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    public boolean id() {
        return this.Dy;
    }

    static {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        id = concurrentHashMap;
        Boolean bool = Boolean.TRUE;
        concurrentHashMap.put("log_event", bool);
        concurrentHashMap.put("private", bool);
        concurrentHashMap.put("dispatch_message", bool);
        concurrentHashMap.put("custom_event", bool);
        concurrentHashMap.put("log_event_v3", bool);
    }

    private JSONObject Wm() {
        return pFY(this.fw);
    }

    private void fw(JSONObject jSONObject) {
        int i;
        double dOptDouble;
        double dOptDouble2;
        boolean z;
        int i2;
        double d;
        nU nUVar = this;
        if (nUVar.CJb == null || jSONObject == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.gq.gq.jK jKVar = nUVar.UF;
        if (jKVar != null) {
            jKVar.YM();
        }
        com.bytedance.sdk.component.adexpress.pFY.pn pnVar = new com.bytedance.sdk.component.adexpress.pFY.pn();
        pnVar.gb(1);
        try {
            boolean zOptBoolean = jSONObject.optBoolean("isRenderSuc");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("AdSize");
            if (jSONObjectOptJSONObject != null) {
                dOptDouble = jSONObjectOptJSONObject.optDouble("width");
                dOptDouble2 = jSONObjectOptJSONObject.optDouble("height");
            } else {
                dOptDouble = 0.0d;
                dOptDouble2 = 0.0d;
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("videoInfo");
            if (jSONObjectOptJSONObject2 != null) {
                try {
                    double dOptDouble3 = jSONObjectOptJSONObject2.optDouble("x");
                    double dOptDouble4 = jSONObjectOptJSONObject2.optDouble("y");
                    z = zOptBoolean;
                    i2 = 101;
                    try {
                        double dOptDouble5 = jSONObjectOptJSONObject2.optDouble("width");
                        double dOptDouble6 = jSONObjectOptJSONObject2.optDouble("height");
                        if (nUVar.BPf(jSONObjectOptJSONObject2)) {
                            d = dOptDouble2;
                            pnVar.gb((float) jSONObjectOptJSONObject2.optDouble("borderRadiusTopLeft"));
                            pnVar.pFY((float) jSONObjectOptJSONObject2.optDouble("borderRadiusTopRight"));
                            pnVar.ax((float) jSONObjectOptJSONObject2.optDouble("borderRadiusBottomLeft"));
                            pnVar.gq((float) jSONObjectOptJSONObject2.optDouble("borderRadiusBottomRight"));
                        } else {
                            d = dOptDouble2;
                        }
                        pnVar.ax(dOptDouble3);
                        pnVar.gq(dOptDouble4);
                        pnVar.jK(dOptDouble5);
                        pnVar.cHk(dOptDouble6);
                    } catch (Exception unused) {
                        nUVar = this;
                        i = 101;
                        pnVar.pFY(i);
                        pnVar.gb(Ofk.gb(i));
                        nUVar.CJb.gb(pnVar);
                    }
                } catch (Exception unused2) {
                    i = 101;
                    nUVar = this;
                    pnVar.pFY(i);
                    pnVar.gb(Ofk.gb(i));
                    nUVar.CJb.gb(pnVar);
                }
            } else {
                z = zOptBoolean;
                d = dOptDouble2;
                i2 = 101;
            }
        } catch (Exception unused3) {
        }
        try {
            String strOptString = jSONObject.optString("msg", Ofk.gb(i2));
            i = i2;
            try {
                int iOptInt = jSONObject.optInt("code", i);
                pnVar.gb(z);
                pnVar.gb(dOptDouble);
                pnVar.pFY(d);
                pnVar.gb(strOptString);
                pnVar.pFY(iOptInt);
                nUVar = this;
                nUVar.CJb.gb(pnVar);
            } catch (Exception unused4) {
                nUVar = this;
                pnVar.pFY(i);
                pnVar.gb(Ofk.gb(i));
                nUVar.CJb.gb(pnVar);
            }
        } catch (Exception unused5) {
            nUVar = this;
            i = 101;
            pnVar.pFY(i);
            pnVar.gb(Ofk.gb(i));
            nUVar.CJb.gb(pnVar);
        }
    }

    private void id(String str) {
        int iIndexOf;
        if (str != null && str.startsWith("bytedance://")) {
            try {
                if (str.equals("bytedance://dispatch_message/")) {
                    WebView webViewYM = YM();
                    if (webViewYM != null) {
                        com.bytedance.sdk.component.utils.pn.gb(webViewYM, "javascript:ToutiaoJSBridge._fetchQueue()");
                        return;
                    }
                    return;
                }
                if (str.startsWith("bytedance://private/setresult/") && (iIndexOf = str.indexOf(38, 30)) > 0) {
                    String strSubstring = str.substring(30, iIndexOf);
                    String strSubstring2 = str.substring(iIndexOf + 1);
                    if (!strSubstring.equals("SCENE_FETCHQUEUE") || strSubstring2.length() <= 0) {
                        return;
                    }
                    Czi(strSubstring2);
                }
            } catch (Exception unused) {
            }
        }
    }

    private void lK() {
        if (this.LQ == null) {
            this.LQ = com.bytedance.sdk.openadsdk.LQ.gb.gb(this, this.fw);
        }
    }

    private boolean lw() {
        com.bytedance.sdk.openadsdk.core.model.bwT bwt = this.fw;
        if (bwt == null || bwt.XlP() == null || com.bytedance.sdk.openadsdk.core.model.ixo.pFY(this.fw) || this.nU || this.fw.XlP().optInt("parent_type") != 2) {
            return false;
        }
        int iAzh = this.fw.azh();
        if (iAzh != 8 && iAzh != 7) {
            return false;
        }
        this.nU = true;
        return true;
    }

    public void Is(final JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.gq.ax.gb(new com.bytedance.sdk.component.Ofk.Ofk("sendLogV3") { // from class: com.bytedance.sdk.openadsdk.core.nU.3
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("extJson");
                if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("category") && jSONObjectOptJSONObject.has(ViewHierarchyConstants.TAG_KEY) && jSONObjectOptJSONObject.has("label")) {
                    String strOptString = jSONObjectOptJSONObject.optString("category");
                    String strOptString2 = jSONObjectOptJSONObject.optString(ViewHierarchyConstants.TAG_KEY);
                    String strOptString3 = jSONObjectOptJSONObject.optString("label");
                    long jOptLong = jSONObject.optLong("value");
                    long jOptLong2 = jSONObject.optLong("extValue");
                    try {
                        jSONObjectOptJSONObject.put("ua_policy", nU.this.YM);
                    } catch (Exception unused) {
                    }
                    new gb.C0284gb(System.currentTimeMillis(), nU.this.fw).gq(strOptString).pFY(strOptString2).ax(strOptString3).jK(String.valueOf(jOptLong)).cHk(String.valueOf(jOptLong2)).gb(jSONObjectOptJSONObject).gb((com.bytedance.sdk.openadsdk.gq.pFY.gb) null);
                }
            }
        });
    }

    public void Rct() {
        com.bytedance.sdk.openadsdk.LQ.ax axVar = this.LQ;
        if (axVar != null) {
            axVar.gb();
        }
        ax axVar2 = this.cP;
        if (axVar2 != null) {
            com.bytedance.sdk.openadsdk.utils.UF.pFY(axVar2);
            this.cP = null;
        }
        this.td = null;
        this.Bn = null;
    }

    @Override // com.bytedance.sdk.component.adexpress.jK.pFY
    @JavascriptInterface
    public String adInfo() {
        JSONObject jSONObject = new JSONObject();
        try {
            Rct(jSONObject);
        } catch (Exception unused) {
        }
        return jSONObject.toString();
    }

    @Override // com.bytedance.sdk.component.adexpress.jK.pFY
    @JavascriptInterface
    public String appInfo() {
        JSONObject jSONObject = new JSONObject();
        try {
            pFY(jSONObject);
        } catch (Exception unused) {
        }
        return jSONObject.toString();
    }

    public nU ax(String str) {
        this.Is = str;
        return this;
    }

    public void cHk(String str) {
        this.Lb = str;
    }

    @Override // com.bytedance.sdk.component.adexpress.jK.pFY
    @JavascriptInterface
    public String getCurrentVideoState() {
        JSONObject jSONObject = new JSONObject();
        ZMn(jSONObject);
        return jSONObject.toString();
    }

    public com.bytedance.sdk.openadsdk.core.model.bwT gq() {
        return this.fw;
    }

    @Override // com.bytedance.sdk.component.adexpress.jK.pFY
    @JavascriptInterface
    public void initRenderFinish() {
        com.bytedance.sdk.openadsdk.utils.UF.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.nU.7
            @Override // java.lang.Runnable
            public void run() {
                if (nU.this.HzY != null) {
                    nU.this.HzY.gb();
                }
            }
        });
    }

    public boolean jK() {
        com.bytedance.sdk.openadsdk.core.model.bwT bwt = this.fw;
        return bwt != null && bwt.wQM();
    }

    @Override // com.bytedance.sdk.component.adexpress.jK.pFY
    @JavascriptInterface
    public void skipVideo() {
        com.bytedance.sdk.openadsdk.utils.UF.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.nU.6
            @Override // java.lang.Runnable
            public void run() {
                nU.this.ED();
            }
        });
    }

    @Override // com.bytedance.sdk.component.adexpress.jK.pFY
    @JavascriptInterface
    public void videoFrameChanged(String str) {
        if (this.jnv == null) {
            return;
        }
        try {
            JSONObject jSONObjectJsonObjectInit = PangleNetworkBridge.jsonObjectInit(str);
            com.bytedance.sdk.component.adexpress.pFY.pn pnVar = new com.bytedance.sdk.component.adexpress.pFY.pn();
            JSONObject jSONObjectOptJSONObject = jSONObjectJsonObjectInit.optJSONObject("videoInfo");
            if (jSONObjectOptJSONObject != null) {
                double dOptDouble = jSONObjectOptJSONObject.optDouble("x");
                double dOptDouble2 = jSONObjectOptJSONObject.optDouble("y");
                double dOptDouble3 = jSONObjectOptJSONObject.optDouble("width");
                double dOptDouble4 = jSONObjectOptJSONObject.optDouble("height");
                if (BPf(jSONObjectOptJSONObject)) {
                    pnVar.gb((float) jSONObjectOptJSONObject.optDouble("borderRadiusTopLeft"));
                    pnVar.pFY((float) jSONObjectOptJSONObject.optDouble("borderRadiusTopRight"));
                    pnVar.ax((float) jSONObjectOptJSONObject.optDouble("borderRadiusBottomLeft"));
                    pnVar.gq((float) jSONObjectOptJSONObject.optDouble("borderRadiusBottomRight"));
                }
                pnVar.ax(dOptDouble);
                pnVar.gq(dOptDouble2);
                pnVar.jK(dOptDouble3);
                pnVar.cHk(dOptDouble4);
            }
            com.bytedance.sdk.openadsdk.Rct.Czi czi = this.jnv;
            if (czi != null) {
                czi.gb(pnVar);
            }
        } catch (Throwable unused) {
        }
    }

    public nU(Context context) {
        this.td = context;
    }

    private void CJb(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            Uri uri = Uri.parse(jSONObject.optString("trackData"));
            if ("bytedance".equals(uri.getScheme().toLowerCase())) {
                com.bytedance.sdk.openadsdk.utils.BPf.gb(uri, this);
            }
        } catch (Exception unused) {
        }
    }

    private void ED(JSONObject jSONObject) {
        WebView webViewYM;
        if (jSONObject == null || (webViewYM = YM()) == null) {
            return;
        }
        com.bytedance.sdk.component.utils.pn.gb(webViewYM, "javascript:ToutiaoJSBridge._handleMessageFromToutiao(" + jSONObject + ")");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Ofk(String str) {
        if (!TextUtils.isEmpty(str) && "click_other".equals(str)) {
            return LQ();
        }
        return true;
    }

    private void eo(JSONObject jSONObject) {
        if (jSONObject == null || this.bwT == null) {
            return;
        }
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("temaiProductIds");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                this.bwT.gb(true, jSONArrayOptJSONArray);
            } else {
                this.bwT.gb(false, null);
            }
        } catch (Exception unused) {
            this.bwT.gb(false, null);
        }
    }

    public void Db() {
        gb gbVar = this.ChH;
        if (gbVar != null) {
            gbVar.gb();
        }
    }

    public void LQ(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.core.model.gb gbVarAx;
        if (jSONObject == null) {
            return;
        }
        int iOptInt = jSONObject.optInt(TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX);
        com.bytedance.sdk.openadsdk.core.model.bwT bwt = this.fw;
        if (bwt == null || (gbVarAx = bwt.ax()) == null) {
            return;
        }
        List<com.bytedance.sdk.openadsdk.core.model.bwT> listGq = gbVarAx.gq();
        if (iOptInt < 0 || iOptInt >= listGq.size()) {
            return;
        }
        gb(listGq.get(iOptInt), this.Lb, false);
        com.bytedance.sdk.openadsdk.core.Db.gq.pFY pfy = this.Bn;
        if (pfy != null) {
            pfy.cHk();
        }
    }

    public void ax() {
        com.bytedance.sdk.component.gb.ZMn zMn = this.Xia;
        if (zMn == null) {
            return;
        }
        zMn.gb();
        this.Xia = null;
    }

    public void cHk(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.core.model.bwT bwtGb = com.bytedance.sdk.openadsdk.core.pFY.gb(jSONObject);
        if (bwtGb != null) {
            boolean zJK = com.bytedance.sdk.openadsdk.core.model.CJb.jK(this.fw);
            gb(bwtGb, zJK ? iwK.pFY(this.pn) : this.Lb, !zJK);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.jK.pFY
    @JavascriptInterface
    public String getData(String str) {
        if (TextUtils.isEmpty(str)) {
            return this.ED.toString();
        }
        try {
            JSONObject jSONObjectGb = com.bytedance.sdk.openadsdk.core.id.gb.pFY.gb(this.ED, PangleNetworkBridge.jsonObjectInit(str));
            if (jSONObjectGb == null) {
                return this.ED.toString();
            }
            return jSONObjectGb.toString();
        } catch (Exception unused) {
            return this.ED.toString();
        }
    }

    public nU gq(String str) {
        this.Db = str;
        return this;
    }

    public nU jK(String str) {
        this.kf = str;
        return this;
    }

    public void kf() {
        com.bytedance.sdk.openadsdk.core.Db.gq.pFY pfy = this.Bn;
        if (pfy != null) {
            pfy.vA();
        }
    }

    public com.bytedance.sdk.openadsdk.core.Db.gq.pFY pn() {
        return this.Bn;
    }

    private boolean BPf(JSONObject jSONObject) {
        return jSONObject.has("borderRadiusTopLeft") && jSONObject.has("borderRadiusBottomLeft") && jSONObject.has("borderRadiusTopRight") && jSONObject.has("borderRadiusBottomRight");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YM(JSONObject jSONObject) {
        if (this.eo == null || jSONObject == null) {
            return;
        }
        try {
            this.eo.gb(jSONObject.optInt("stateType", -1));
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject bwT(JSONObject jSONObject) {
        if (this.gb != null) {
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            try {
                JSONObject jSONObject2 = new JSONObject();
                String strOptString = jSONObject.optString("ad_extra_data", null);
                if (strOptString != null) {
                    jSONObject2 = PangleNetworkBridge.jsonObjectInit(strOptString);
                }
                for (Map.Entry<String, Object> entry : this.gb.entrySet()) {
                    jSONObject2.put(entry.getKey(), entry.getValue());
                }
                jSONObject.put("ad_extra_data", jSONObject2.toString());
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.CJb.ax(e.toString(), new Object[0]);
            }
        }
        return jSONObject;
    }

    public void gq(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        int iOptInt = jSONObject.optInt("zoom_type", 1);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("videoInfo");
        com.bytedance.sdk.component.adexpress.pFY.pn pnVar = new com.bytedance.sdk.component.adexpress.pFY.pn();
        if (jSONObjectOptJSONObject != null) {
            double dOptDouble = jSONObjectOptJSONObject.optDouble("x");
            double dOptDouble2 = jSONObjectOptJSONObject.optDouble("y");
            double dOptDouble3 = jSONObjectOptJSONObject.optDouble("width");
            double dOptDouble4 = jSONObjectOptJSONObject.optDouble("height");
            pnVar.ax(dOptDouble);
            pnVar.gq(dOptDouble2);
            pnVar.jK(dOptDouble3);
            pnVar.cHk(dOptDouble4);
        }
        com.bytedance.sdk.openadsdk.core.id.kf kfVar = this.eo;
        if (kfVar != null) {
            kfVar.gb(iOptInt, pnVar);
        }
    }

    public void jK(JSONObject jSONObject) {
        String str;
        double d;
        double d2;
        double dOptDouble;
        double d3;
        double d4;
        double d5;
        double d6;
        double d7;
        double d8;
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null) {
            return;
        }
        com.bytedance.sdk.component.utils.CJb.gb("TTAD.AndroidObject", "trigger Class1 method1");
        try {
            String strOptString = jSONObject.optString("adId");
            int iOptInt = jSONObject.optInt("areaType", 1);
            String strOptString2 = jSONObject.optString("clickAreaType");
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("clickInfo");
            double d9 = 0.0d;
            if (jSONObjectOptJSONObject2 != null) {
                double dOptDouble2 = jSONObjectOptJSONObject2.optDouble("down_x", 0.0d);
                dOptDouble = jSONObjectOptJSONObject2.optDouble("down_y", 0.0d);
                double dOptDouble3 = jSONObjectOptJSONObject2.optDouble("up_x", 0.0d);
                double dOptDouble4 = jSONObjectOptJSONObject2.optDouble("up_y", 0.0d);
                double dOptDouble5 = jSONObjectOptJSONObject2.optDouble("down_time", 0.0d);
                double dOptDouble6 = jSONObjectOptJSONObject2.optDouble("up_time", 0.0d);
                double dOptDouble7 = jSONObjectOptJSONObject2.optDouble("button_x", 0.0d);
                double dOptDouble8 = jSONObjectOptJSONObject2.optDouble("button_y", 0.0d);
                double dOptDouble9 = jSONObjectOptJSONObject2.optDouble("button_width", 0.0d);
                double dOptDouble10 = jSONObjectOptJSONObject2.optDouble("button_height", 0.0d);
                jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("rectInfo");
                d8 = dOptDouble10;
                d9 = dOptDouble2;
                d2 = dOptDouble3;
                d3 = dOptDouble5;
                d4 = dOptDouble6;
                d5 = dOptDouble7;
                d6 = dOptDouble8;
                d7 = dOptDouble9;
                str = strOptString;
                d = dOptDouble4;
            } else {
                str = strOptString;
                d = 0.0d;
                d2 = 0.0d;
                dOptDouble = 0.0d;
                d3 = 0.0d;
                d4 = 0.0d;
                d5 = 0.0d;
                d6 = 0.0d;
                d7 = 0.0d;
                d8 = 0.0d;
                jSONObjectOptJSONObject = null;
            }
            com.bytedance.sdk.openadsdk.core.model.YM ymGb = new YM.gb().gq((float) d9).ax((float) dOptDouble).pFY((float) d2).gb((float) d).pFY((long) d3).gb((long) d4).gq((int) d5).jK((int) d6).cHk((int) d7).Czi((int) d8).gb(strOptString2).gb((SparseArray<ax.gb>) null).gb(true).pFY(iOptInt).gb(jSONObjectOptJSONObject).gb(jSONObject.optInt("clickAreaCategory", -1)).pFY(jSONObjectOptJSONObject2).gb();
            com.bytedance.sdk.component.adexpress.pFY.Is is = this.CJb;
            if (is != null) {
                is.gb(null, iOptInt, ymGb);
            }
            gb(str, iOptInt, ymGb);
        } catch (Exception unused) {
            com.bytedance.sdk.component.adexpress.pFY.Is is2 = this.CJb;
            if (is2 != null) {
                is2.gb(null, -1, null);
            }
        }
    }

    public nU pFY(String str) {
        this.Czi = str;
        return this;
    }

    private void Czi(String str) {
        try {
            JSONArray jSONArray = new JSONArray(new String(Base64.decode(str, 2)));
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                pFY pfy = new pFY();
                try {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null) {
                        pfy.gb = jSONObjectOptJSONObject.optString("__msg_type", null);
                        pfy.pFY = jSONObjectOptJSONObject.optString("__callback_id", null);
                        pfy.ax = jSONObjectOptJSONObject.optString("func");
                        pfy.gq = jSONObjectOptJSONObject.optJSONObject("params");
                        pfy.jK = jSONObjectOptJSONObject.optInt("JSSDK");
                    }
                } catch (Throwable unused) {
                }
                if (!TextUtils.isEmpty(pfy.gb) && !TextUtils.isEmpty(pfy.ax)) {
                    Message messageObtainMessage = this.cHk.obtainMessage(11);
                    messageObtainMessage.obj = pfy;
                    this.cHk.sendMessage(messageObtainMessage);
                }
            }
        } catch (Exception unused2) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.jK.pFY
    @JavascriptInterface
    public void changeVideoState(String str) {
        try {
            final JSONObject jSONObjectJsonObjectInit = PangleNetworkBridge.jsonObjectInit(str);
            com.bytedance.sdk.openadsdk.utils.UF.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.nU.4
                @Override // java.lang.Runnable
                public void run() {
                    nU.this.YM(jSONObjectJsonObjectInit);
                }
            });
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.jK.pFY
    @JavascriptInterface
    public void clickEvent(String str) {
        try {
            final JSONObject jSONObjectJsonObjectInit = PangleNetworkBridge.jsonObjectInit(str);
            com.bytedance.sdk.openadsdk.utils.UF.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.nU.5
                @Override // java.lang.Runnable
                public void run() {
                    nU.this.jK(jSONObjectJsonObjectInit);
                }
            });
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.jK.pFY
    @JavascriptInterface
    public void dynamicTrack(String str) {
        try {
            CJb(PangleNetworkBridge.jsonObjectInit(str));
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.jK.pFY
    @JavascriptInterface
    public void muteVideo(String str) {
        try {
            JSONObject jSONObjectJsonObjectInit = PangleNetworkBridge.jsonObjectInit(str);
            ax axVar = this.cP;
            if (axVar != null) {
                com.bytedance.sdk.openadsdk.utils.UF.pFY(axVar);
            }
            ax axVar2 = new ax(this.eo, jSONObjectJsonObjectInit);
            this.cP = axVar2;
            com.bytedance.sdk.openadsdk.utils.UF.gb(axVar2);
        } catch (Exception unused) {
            com.bytedance.sdk.component.utils.CJb.ax("TTAD.AndroidObject", "");
        }
    }

    public com.bytedance.sdk.component.gb.ZMn pFY() {
        return this.Xia;
    }

    @Override // com.bytedance.sdk.component.adexpress.jK.pFY
    @JavascriptInterface
    public void renderDidFinish(String str) {
        try {
            fw(PangleNetworkBridge.jsonObjectInit(str));
        } catch (Exception unused) {
        }
    }

    public JSONObject Ofk(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        com.bytedance.sdk.openadsdk.core.id.kf kfVar = this.eo;
        if (kfVar != null) {
            try {
                jSONObject2.put("state", kfVar.gb(jSONObject) ? 1 : 0);
            } catch (Throwable unused) {
            }
        }
        return jSONObject2;
    }

    public void ax(JSONObject jSONObject) {
        fw.gb(BPf(), this.td instanceof Activity, jSONObject, this.fw, this.Lb, this.pn, YM(), this.Ofk);
    }

    public nU pFY(com.bytedance.sdk.component.id.cHk chk) {
        this.jK = new WeakReference<>(chk);
        return this;
    }

    public nU pFY(boolean z) {
        this.vA = z;
        return this;
    }

    public nU gb(com.bytedance.sdk.openadsdk.core.widget.gb.gb gbVar) {
        this.HzY = gbVar;
        return this;
    }

    public nU pFY(int i) {
        this.pn = i;
        return this;
    }

    public static void pFY(JSONObject jSONObject) throws Exception {
        JSONArray jSONArray = new JSONArray();
        Iterator<String> it = fw().iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        jSONObject.put("appName", com.bytedance.sdk.openadsdk.common.pFY.gb());
        jSONObject.put("innerAppName", com.bytedance.sdk.openadsdk.common.pFY.jK());
        jSONObject.put("aid", com.bytedance.sdk.openadsdk.common.pFY.pFY());
        jSONObject.put("sdkEdition", com.bytedance.sdk.openadsdk.common.pFY.ax());
        jSONObject.put("appVersion", com.bytedance.sdk.openadsdk.common.pFY.gq());
        jSONObject.put("netType", com.bytedance.sdk.openadsdk.common.pFY.cHk());
        jSONObject.put("supportList", jSONArray);
        jSONObject.put("deviceId", com.bytedance.sdk.openadsdk.common.pFY.gb(ZMn.gb()));
        if (DeviceUtils.pFY(ZMn.gb())) {
            jSONObject.put("device_platform", "Android_Pad");
        } else {
            jSONObject.put("device_platform", "Android");
        }
        jSONObject.put("device_type", Build.VERSION.RELEASE);
    }

    public nU gb(com.bytedance.sdk.openadsdk.core.widget.jK jKVar) {
        this.Ofk = jKVar;
        return this;
    }

    public com.bytedance.sdk.openadsdk.Rct.pFY gb() {
        return this.iwK;
    }

    private boolean ZMn(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.core.id.kf kfVar = this.eo;
        if (kfVar != null && jSONObject != null) {
            double dAx = kfVar.ax();
            double dGq = this.eo.gq();
            int iJK = this.eo.jK();
            com.bytedance.sdk.component.utils.CJb.gb("TTAD.TopLayoutHelper", "current:", Double.valueOf(dAx), "state", Integer.valueOf(iJK), "countdownTime", Double.valueOf(dGq));
            try {
                jSONObject.put("currentTime", dAx / 1000.0d);
                if (dGq > 0.0d) {
                    jSONObject.put("countDownTime", dGq / 1000.0d);
                }
                jSONObject.put("state", iJK);
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public void ax(boolean z) {
        this.ax = z;
    }

    public void gb(com.bytedance.sdk.openadsdk.Rct.pFY pfy) {
        this.iwK = pfy;
    }

    private void ax(String str, JSONObject jSONObject) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("__msg_type", "event");
            jSONObject2.put("__event_id", str);
            if (jSONObject != null) {
                jSONObject2.put("__params", jSONObject);
            }
            ED(jSONObject2);
        } catch (Exception unused) {
        }
    }

    public nU gb(com.bytedance.sdk.component.id.cHk chk) {
        WebView webView;
        if (chk != null && (webView = chk.getWebView()) != null) {
            try {
                com.bytedance.sdk.component.gb.ZMn zMnPFY = com.bytedance.sdk.component.gb.ZMn.gb(webView).gb(new com.bytedance.sdk.openadsdk.Is.gb()).gb("ToutiaoJSBridge").gb(new com.bytedance.sdk.component.gb.Rct() { // from class: com.bytedance.sdk.openadsdk.core.nU.1
                    @Override // com.bytedance.sdk.component.gb.Rct
                    public <T> T gb(String str, Type type) {
                        return null;
                    }

                    @Override // com.bytedance.sdk.component.gb.Rct
                    public <T> String gb(T t) {
                        return null;
                    }
                }).gb(id.pFY().fw()).pFY(true).gb().pFY();
                this.Xia = zMnPFY;
                com.bytedance.sdk.openadsdk.Is.gb.Czi.gb(zMnPFY, this);
                com.bytedance.sdk.openadsdk.Is.gb.gb.gb(this.Xia, this);
                com.bytedance.sdk.openadsdk.Is.gb.pFY.gb(this.Xia, this);
                com.bytedance.sdk.openadsdk.Is.gb.ax.gb(this.Xia, this);
                com.bytedance.sdk.openadsdk.Is.gb.cHk.gb(this.Xia, this);
                com.bytedance.sdk.openadsdk.Is.gb.id.gb(this.Xia, this);
                com.bytedance.sdk.openadsdk.Is.gb.Rct.gb(this.Xia, this);
                com.bytedance.sdk.openadsdk.Is.gb.LQ.gb(this.Xia, chk);
                com.bytedance.sdk.openadsdk.Is.gb.Ofk.gb(this.Xia, this);
                com.bytedance.sdk.openadsdk.Is.gb.jK.gb(this.Xia, this.ED);
                com.bytedance.sdk.openadsdk.Is.gb.gq.gb(this.Xia, this);
                com.bytedance.sdk.openadsdk.Is.gb.kf.gb(this.Xia, chk, this, this.fw);
                com.bytedance.sdk.openadsdk.Is.gb.Is.gb(this.Xia, this, this.fw);
                com.bytedance.sdk.openadsdk.Is.gb.Db.gb(this.Xia, this);
                com.bytedance.sdk.openadsdk.Is.gb.pn.gb(this.Xia, this);
            } catch (Exception unused) {
            }
        }
        return this;
    }

    public JSONObject id(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            com.bytedance.sdk.openadsdk.core.Db.gq.pFY pfy = this.Bn;
            if (pfy != null) {
                List<com.bytedance.sdk.openadsdk.core.model.bwT> listIxo = pfy.ixo();
                for (int i = 0; i < listIxo.size(); i++) {
                    jSONArray.put(ax(listIxo.get(i)));
                }
            }
            jSONObject2.put("creatives", jSONArray);
        } catch (JSONException unused) {
        }
        return jSONObject2;
    }

    public void gq(boolean z) {
        this.QLD = z;
    }

    public void ax(int i) {
        com.bytedance.sdk.openadsdk.core.id.kf kfVar = this.eo;
        if (kfVar != null) {
            kfVar.pFY(i);
        }
    }

    public JSONObject Czi(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        com.bytedance.sdk.openadsdk.core.id.kf kfVar = this.eo;
        if (kfVar != null) {
            try {
                jSONObject2.put("state", kfVar.pFY(jSONObject) ? 1 : 0);
            } catch (Throwable unused) {
            }
        }
        return jSONObject2;
    }

    private JSONObject ax(com.bytedance.sdk.openadsdk.core.model.bwT bwt) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("is_ad_event", "1");
        jSONObject2.put("cid", bwt.Dy());
        jSONObject2.put("req_id", bwt.fx());
        jSONObject2.put(CreativeInfo.c, bwt.yP());
        jSONObject2.put("log_extra", bwt.Ii());
        jSONObject2.put("isRTL", com.bytedance.sdk.openadsdk.core.settings.Db.Bt().VsY());
        jSONObject.put("ad_info", jSONObject2);
        jSONObject.put("endcard_creative", bwt.HzY());
        jSONObject.put("dynamic_creative", bwt.Irz());
        jSONObject.put("title", bwt.Aqy());
        com.bytedance.sdk.openadsdk.core.model.bwT.gb(bwt, jSONObject);
        com.bytedance.sdk.openadsdk.core.model.bwT.pFY(bwt, jSONObject);
        jSONObject.put(ShareConstants.FEED_SOURCE_PARAM, bwt.Bt());
        jSONObject.put("button_text", bwt.Pi());
        com.bytedance.sdk.openadsdk.core.model.Db dbFB = bwt.FB();
        if (dbFB != null) {
            jSONObject.put("deeplink_url", dbFB.gb());
        }
        jSONObject.put("app_name", bwt.rQe());
        jSONObject.put("has_show", bwt.Xia() ? 1 : 0);
        jSONObject.put("has_click", bwt.zDC() ? 1 : 0);
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void pFY(com.bytedance.sdk.openadsdk.core.id.kf kfVar, JSONObject jSONObject) {
        if (kfVar == null || jSONObject == null) {
            return;
        }
        try {
            kfVar.gb(jSONObject.optBoolean("mute", false), !jSONObject.has("mute") ? "jsb_def" : "jsb_web");
        } catch (Exception unused) {
        }
    }

    public static JSONObject pFY(com.bytedance.sdk.openadsdk.core.model.bwT bwt) {
        int iItR;
        boolean zYM;
        JSONObject jSONObject = new JSONObject();
        if (ZMn.gq() != null) {
            if (bwt != null) {
                try {
                    iItR = bwt.ItR();
                } catch (Exception unused) {
                }
            } else {
                iItR = 0;
            }
            int iAzh = bwt != null ? bwt.azh() : 0;
            int iZU = bwt != null ? bwt.zU() : 0;
            int iRuP = bwt != null ? bwt.RuP() : 0;
            boolean zJK = ZMn.gq().jK(String.valueOf(iItR));
            boolean z = ZMn.gq().Rct(String.valueOf(iItR)) == 1;
            if (iAzh != 7 && iAzh != 8) {
                zYM = ZMn.gq().pFY(String.valueOf(iItR));
            } else {
                zYM = ZMn.gq().YM(String.valueOf(iItR));
            }
            jSONObject.put("voice_control", zYM);
            jSONObject.put("rv_skip_time", iZU);
            jSONObject.put("fv_skip_show", zJK);
            jSONObject.put("iv_skip_time", iRuP);
            jSONObject.put("show_dislike", bwt != null && bwt.EIm());
            jSONObject.put("video_adaptation", bwt != null ? bwt.fOT() : 0);
            if (bwt != null && bwt.czc() != null) {
                jSONObject.put("dynamic_configs", bwt.czc());
            }
            if (com.bytedance.sdk.openadsdk.core.model.CJb.ax(bwt)) {
                jSONObject.put("skip_change_to_close", true);
            } else {
                jSONObject.put("skip_change_to_close", z);
            }
            jSONObject.put("bar_render_platform", bwt.iwK() ? 1 : 0);
        }
        return jSONObject;
    }

    public nU gb(com.bytedance.sdk.openadsdk.gq.gq.jK jKVar) {
        this.UF = jKVar;
        return this;
    }

    public nU gb(boolean z) {
        this.pFY = z;
        return this;
    }

    public nU gb(View view) {
        this.Rct = new WeakReference<>(view);
        return this;
    }

    public nU gb(int i) {
        this.YM = i;
        return this;
    }

    public nU gb(com.bytedance.sdk.openadsdk.core.model.bwT bwt) {
        this.fw = bwt;
        if (bwt != null) {
            this.BPf = bwt.XlP();
        }
        return this;
    }

    public nU gb(com.bytedance.sdk.openadsdk.Rct.ax axVar) {
        this.OR = axVar;
        return this;
    }

    public nU gb(com.bytedance.sdk.openadsdk.Rct.LQ lq) {
        this.pst = lq;
        return this;
    }

    public nU gb(Map<String, Object> map) {
        this.gb = map;
        return this;
    }

    public nU gb(com.bytedance.sdk.component.adexpress.pFY.Is is) {
        this.CJb = is;
        return this;
    }

    public void jK(boolean z) {
        this.we = z;
    }

    public nU gb(com.bytedance.sdk.openadsdk.core.id.kf kfVar) {
        this.eo = kfVar;
        return this;
    }

    public nU gb(JSONObject jSONObject) {
        this.ED = jSONObject;
        return this;
    }

    public nU gb(com.bytedance.sdk.openadsdk.Rct.gb gbVar) {
        this.Wm = gbVar;
        return this;
    }

    public nU gb(com.bytedance.sdk.openadsdk.Rct.cHk chk) {
        this.lw = chk;
        return this;
    }

    public nU gb(com.bytedance.sdk.openadsdk.Rct.jK jKVar) {
        this.lK = jKVar;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pFY(String str, JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("__msg_type", "callback");
            jSONObject2.put("__callback_id", str);
            if (jSONObject != null) {
                jSONObject2.put("__params", jSONObject);
            }
            ED(jSONObject2);
        } catch (Exception unused) {
        }
    }

    public nU gb(com.bytedance.sdk.openadsdk.Rct.Czi czi) {
        this.jnv = czi;
        return this;
    }

    public static void gb(JSONObject jSONObject, com.bytedance.sdk.openadsdk.core.model.bwT bwt) throws Exception {
        String strYP = bwt.yP();
        if (!TextUtils.isEmpty(strYP)) {
            jSONObject.put("cid", strYP);
        }
        String strIi = bwt.Ii();
        if (!TextUtils.isEmpty(strIi)) {
            jSONObject.put("log_extra", strIi);
        }
        String strYsS = bwt.YsS();
        if (!TextUtils.isEmpty(strYsS)) {
            jSONObject.put(DownloadModel.DOWNLOAD_URL, strYsS);
        }
        jSONObject.put("dc", TextUtils.isEmpty(ZMn.gq().vA()) ? ZMn.gq().vA() : "TX");
        jSONObject.put("language", Rct.pFY());
        jSONObject.put("isRTL", com.bytedance.sdk.openadsdk.core.settings.Db.Bt().VsY());
    }

    public void pFY(final Uri uri) {
        try {
            String host = uri.getHost();
            if (!"log_event".equals(host) && !"custom_event".equals(host) && !"log_event_v3".equals(host)) {
                if ("private".equals(host) || "dispatch_message".equals(host)) {
                    id(uri.toString());
                    return;
                }
                return;
            }
            com.bytedance.sdk.openadsdk.gq.ax.gb(new com.bytedance.sdk.component.Ofk.Ofk("log_event_handleUri") { // from class: com.bytedance.sdk.openadsdk.core.nU.2
                @Override // java.lang.Runnable
                public void run() {
                    long j;
                    String strGb;
                    String queryParameter = uri.getQueryParameter("category");
                    String queryParameter2 = uri.getQueryParameter(ViewHierarchyConstants.TAG_KEY);
                    nU.this.Lb = queryParameter2;
                    String queryParameter3 = uri.getQueryParameter("label");
                    if (nU.this.Ofk(queryParameter3)) {
                        long j2 = 0;
                        try {
                            j = Long.parseLong(uri.getQueryParameter("value"));
                        } catch (Exception unused) {
                            j = 0;
                        }
                        try {
                            j2 = Long.parseLong(uri.getQueryParameter("ext_value"));
                        } catch (Exception unused2) {
                        }
                        long j3 = j2;
                        JSONObject jSONObject = null;
                        try {
                            String queryParameter4 = uri.getQueryParameter("extra");
                            if (!TextUtils.isEmpty(queryParameter4)) {
                                JSONObject jSONObjectJsonObjectInit = PangleNetworkBridge.jsonObjectInit(queryParameter4);
                                try {
                                    jSONObjectJsonObjectInit.putOpt("ua_policy", Integer.valueOf(nU.this.YM));
                                } catch (Throwable unused3) {
                                }
                                jSONObject = jSONObjectJsonObjectInit;
                            }
                        } catch (Throwable unused4) {
                        }
                        if ("click".equals(queryParameter3)) {
                            jSONObject = nU.this.bwT(jSONObject);
                        }
                        if ("landing_perf_error".equals(queryParameter3) || "landing_perf_stats".equals(queryParameter3)) {
                            try {
                                jSONObject = new JSONObject();
                                for (String str : uri.getQueryParameterNames()) {
                                    try {
                                        if ("extra".equals(str)) {
                                            jSONObject.put("ad_extra_data", PangleNetworkBridge.jsonObjectInit(uri.getQueryParameter(str)).optString("ad_extra_data"));
                                        } else {
                                            jSONObject.put(str, uri.getQueryParameter(str));
                                        }
                                    } catch (Exception unused5) {
                                    }
                                }
                                strGb = nU.this.Czi;
                            } catch (Exception unused6) {
                                return;
                            }
                        } else {
                            strGb = nU.this.gb(queryParameter2, queryParameter3);
                        }
                        com.bytedance.sdk.openadsdk.gq.ax.gb(nU.this.fw, queryParameter, strGb, queryParameter3, j, j3, jSONObject, com.bytedance.sdk.openadsdk.core.model.CJb.jK(nU.this.fw));
                    }
                }
            });
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0344 A[PHI: r2
  0x0344: PHI (r2v18 org.json.JSONObject) = (r2v11 org.json.JSONObject), (r2v19 org.json.JSONObject) binds: [B:226:0x038b, B:208:0x0342] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.json.JSONObject gb(com.bytedance.sdk.openadsdk.core.nU.pFY r21, int r22) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 1276
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.nU.gb(com.bytedance.sdk.openadsdk.core.nU$pFY, int):org.json.JSONObject");
    }

    private void gb(JSONObject jSONObject, boolean z, String str) {
        com.bytedance.sdk.openadsdk.core.widget.jK jKVar;
        if (z) {
            try {
                String strOptString = jSONObject.optString("ad_extra_data");
                if (TextUtils.isEmpty(strOptString) || PangleNetworkBridge.jsonObjectInit(strOptString).optInt("agg_request_type", -1) != 1 || !"click".equals(str) || (jKVar = this.Ofk) == null) {
                    return;
                }
                jKVar.gb();
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.CJb.gb("TTAD.AndroidObject", "callAggClickListener faile", th);
            }
        }
    }

    private boolean gb(JSONObject jSONObject, JSONObject jSONObject2) {
        String strOptString;
        int iOptInt;
        String strOptString2;
        if (jSONObject != null) {
            iOptInt = jSONObject.optInt("landingStyle");
            strOptString = jSONObject.optString("url");
            strOptString2 = jSONObject.optString("fallback_url");
        } else {
            strOptString = null;
            iOptInt = -1;
            strOptString2 = null;
        }
        if (iOptInt == 1) {
            if (!com.bytedance.sdk.component.utils.fw.gb(strOptString)) {
                try {
                    jSONObject2.put("invalid_url", 1);
                } catch (JSONException e) {
                    com.bytedance.sdk.component.utils.CJb.gb("TTAD.AndroidObject", "handleUrl, EX1->: ", e);
                }
                return false;
            }
            return true;
        }
        if (iOptInt == 2) {
            try {
                if (TextUtils.isEmpty(strOptString) && TextUtils.isEmpty(strOptString2)) {
                    jSONObject2.put("empty_url", 1);
                    return false;
                }
                if (!com.bytedance.sdk.component.utils.fw.gb(strOptString2)) {
                    jSONObject2.put("invalid_url", 1);
                    return false;
                }
            } catch (JSONException e2) {
                com.bytedance.sdk.component.utils.CJb.gb("TTAD.AndroidObject", "handleUrl, EX2->: ", e2);
            }
        }
        return true;
    }

    private void gb(String str, boolean z) {
        if (this.UF == null || TextUtils.isEmpty(str)) {
            return;
        }
        if (z) {
            this.UF.gb(str);
        } else {
            this.UF.pFY(str);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.jK.pFY
    public void gb(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObjectJsonObjectInit = PangleNetworkBridge.jsonObjectInit(str);
            int iOptInt = jSONObjectJsonObjectInit.optInt("time");
            String strOptString = jSONObjectJsonObjectInit.optString("flag");
            com.bytedance.sdk.openadsdk.core.id.kf kfVar = this.eo;
            if (kfVar != null) {
                kfVar.gb(iOptInt, strOptString);
            }
        } catch (JSONException unused) {
            com.bytedance.sdk.component.utils.CJb.ax("TTAD.AndroidObject", "requestPauseVideo json exception");
        }
    }

    public void gb(final pFY pfy, final JSONObject jSONObject) {
        if (pfy == null) {
            return;
        }
        try {
            gb(pfy.gq, new com.bytedance.sdk.openadsdk.Rct.gq() { // from class: com.bytedance.sdk.openadsdk.core.nU.8
                @Override // com.bytedance.sdk.openadsdk.Rct.gq
                public void gb(boolean z, com.bytedance.sdk.openadsdk.core.model.gb gbVar) {
                    if (!z) {
                        nU.this.pFY(pfy.pFY, jSONObject);
                        return;
                    }
                    try {
                        jSONObject.put("creatives", nU.gb(gbVar));
                        nU.this.pFY(pfy.pFY, jSONObject);
                    } catch (Exception unused) {
                    }
                }
            });
        } catch (Exception unused) {
        }
    }

    private boolean gb(String str, int i, com.bytedance.sdk.openadsdk.core.model.YM ym) {
        HashMap<String, LQ> map;
        if (TextUtils.isEmpty(str) || (map = this.MW) == null || map.get(str) == null) {
            return false;
        }
        throw null;
    }

    public void gb(JSONObject jSONObject, final com.bytedance.sdk.openadsdk.Rct.gq gqVar) {
        JSONObject jSONObjectOptJSONObject;
        if (gqVar == null) {
            return;
        }
        try {
            final com.bytedance.sdk.openadsdk.Rct.gq gqVar2 = new com.bytedance.sdk.openadsdk.Rct.gq() { // from class: com.bytedance.sdk.openadsdk.core.nU.9
                @Override // com.bytedance.sdk.openadsdk.Rct.gq
                public void gb(final boolean z, final com.bytedance.sdk.openadsdk.core.model.gb gbVar) {
                    com.bytedance.sdk.openadsdk.utils.UF.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.nU.9.1
                        @Override // java.lang.Runnable
                        public void run() {
                            gqVar.gb(z, gbVar);
                        }
                    });
                }
            };
            if (this.fw != null && !TextUtils.isEmpty(this.Db)) {
                int iAzh = this.fw.azh();
                AdSlot adSlotMIe = this.fw.MIe();
                com.bytedance.sdk.openadsdk.core.model.lK lKVar = new com.bytedance.sdk.openadsdk.core.model.lK();
                lKVar.cHk = true;
                if (this.fw.PeT() != null || this.fw.xw() != null) {
                    lKVar.id = 2;
                }
                JSONObject jSONObject2 = this.BPf;
                if (jSONObject2 == null) {
                    jSONObject2 = new JSONObject();
                }
                if (jSONObject != null && jSONObject.has("session_params") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("session_params")) != null) {
                    Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        jSONObject2.put(next, jSONObjectOptJSONObject.opt(next));
                    }
                }
                lKVar.Czi = jSONObject2;
                if (jSONObject != null && jSONObject.has("common_params")) {
                    if (lKVar.Ofk == null) {
                        lKVar.Ofk = new JSONObject();
                    }
                    JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("common_params");
                    if (jSONObjectOptJSONObject2 != null) {
                        Iterator<String> itKeys2 = jSONObjectOptJSONObject2.keys();
                        while (itKeys2.hasNext()) {
                            String next2 = itKeys2.next();
                            lKVar.Ofk.put(next2, jSONObjectOptJSONObject2.opt(next2));
                        }
                    }
                }
                if (com.bytedance.sdk.openadsdk.utils.pFY.gb()) {
                    ZMn.ax().gb(adSlotMIe, lKVar, iAzh, (CJb) new eo() { // from class: com.bytedance.sdk.openadsdk.core.nU.10
                        @Override // com.bytedance.sdk.openadsdk.core.eo, com.bytedance.sdk.openadsdk.core.ED.gb
                        public void gb(int i, String str) {
                            gqVar2.gb(false, null);
                        }

                        @Override // com.bytedance.sdk.openadsdk.core.eo, com.bytedance.sdk.openadsdk.core.ED.gb
                        public void gb(com.bytedance.sdk.openadsdk.core.model.gb gbVar, com.bytedance.sdk.openadsdk.core.model.ax axVar) {
                            nU.this.gb(gbVar, axVar, gqVar2);
                        }
                    });
                    return;
                } else {
                    ZMn.ax().gb(adSlotMIe, lKVar, iAzh, new ED.gb() { // from class: com.bytedance.sdk.openadsdk.core.nU.11
                        @Override // com.bytedance.sdk.openadsdk.core.ED.gb
                        public void gb(int i, String str) {
                            gqVar2.gb(false, null);
                        }

                        @Override // com.bytedance.sdk.openadsdk.core.ED.gb
                        public void gb(com.bytedance.sdk.openadsdk.core.model.gb gbVar, com.bytedance.sdk.openadsdk.core.model.ax axVar) {
                            nU.this.gb(gbVar, axVar, gqVar2);
                        }
                    });
                    return;
                }
            }
            gqVar2.gb(false, null);
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.CJb.gb("TTAD.AndroidObject", "get ads error", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(com.bytedance.sdk.openadsdk.core.model.gb gbVar, com.bytedance.sdk.openadsdk.core.model.ax axVar, com.bytedance.sdk.openadsdk.Rct.gq gqVar) {
        if (gbVar.gq() != null && !gbVar.gq().isEmpty()) {
            com.bytedance.sdk.openadsdk.core.model.bwT bwt = gbVar.gq().get(0);
            if (bwt != null) {
                this.BPf = bwt.XlP();
            }
            gqVar.gb(true, gbVar);
            return;
        }
        gqVar.gb(false, null);
        axVar.gb(-3);
        axVar.ax(7);
        com.bytedance.sdk.openadsdk.core.model.ax.gb(axVar);
    }

    public static JSONArray gb(com.bytedance.sdk.openadsdk.core.model.gb gbVar) {
        com.bytedance.sdk.openadsdk.core.model.bwT bwtCHk;
        if (gbVar == null || !gbVar.jK() || (bwtCHk = gbVar.cHk()) == null || TextUtils.isEmpty(bwtCHk.rRr())) {
            return null;
        }
        try {
            return PangleNetworkBridge.jsonObjectInit(bwtCHk.rRr()).optJSONArray("creatives");
        } catch (Throwable unused) {
            return null;
        }
    }

    public boolean gb(Uri uri) {
        if (uri == null) {
            return false;
        }
        try {
            if (!"bytedance".equals(uri.getScheme())) {
                return false;
            }
            if (id.containsKey(uri.getHost())) {
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String gb(String str, String str2) {
        if (com.bytedance.sdk.openadsdk.core.model.CJb.jK(this.fw)) {
            if ("show".equals(str2)) {
                return iwK.gb(this.pn);
            }
            return "aggregate_page";
        }
        if (com.bytedance.sdk.openadsdk.core.model.ixo.jK(this.fw)) {
            return this.Czi;
        }
        if (this.OR != null) {
            return iwK.gb(this.pn);
        }
        return this.CJb == null ? iwK.pFY(this.pn) : str;
    }

    @Override // com.bytedance.sdk.component.utils.rpe.gb
    public void gb(Message message) {
        if (message != null && message.what == 11) {
            Object obj = message.obj;
            if (obj instanceof pFY) {
                try {
                    gb((pFY) obj, 1);
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.LQ.pFY
    public void gb(String str, JSONObject jSONObject) {
        ax(str, jSONObject);
    }

    private void gb(com.bytedance.sdk.openadsdk.core.model.bwT bwt, String str, boolean z) {
        com.bytedance.sdk.openadsdk.core.pFY.gb gbVar = new com.bytedance.sdk.openadsdk.core.pFY.gb(ZMn.gb(), bwt, str, this.pn);
        gbVar.gb(com.bytedance.sdk.openadsdk.BPf.gb.gb.Czi.gb(ZMn.gb(), str));
        if (!z) {
            gbVar.gb(false);
        }
        gbVar.onClick(null);
    }

    public void gb(JSONObject jSONObject, String str) {
        com.bytedance.sdk.openadsdk.core.id.kf kfVar = this.eo;
        if (kfVar != null) {
            kfVar.gb(str, jSONObject);
            return;
        }
        com.bytedance.sdk.openadsdk.core.Db.gq.pFY pfy = this.Bn;
        if (pfy != null) {
            pfy.gb(str, jSONObject);
        }
    }

    public void gb(com.bytedance.sdk.openadsdk.core.Db.gq.pFY pfy) {
        this.Bn = pfy;
    }

    public void gb(gb gbVar) {
        this.ChH = gbVar;
    }
}
