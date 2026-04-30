package com.smartdigimkt.expressad.video.signal.communication;

import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import androidx.activity.Ll1;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.inmobi.unification.sdk.InitializationStatus;
import com.smartdigimkt.b0.a;
import com.smartdigimkt.expressad.atsignalcommon.bridge.CommonJSBridgeImpUtils;
import com.smartdigimkt.expressad.atsignalcommon.windvane.AbsFeedBackForH5;
import com.smartdigimkt.expressad.atsignalcommon.windvane.WindVaneWebView;
import com.smartdigimkt.expressad.video.signal.factory.IJSFactory;
import com.smartdigimkt.f3.c;
import com.smartdigimkt.m6.b;
import com.smartdigimkt.n.h;
import com.smartdigimkt.v0.v;
import com.smartdigimkt.x.g;
import com.smartdigimkt.z2.j;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class BaseVideoBridge extends AbsFeedBackForH5 implements IVideoBridge {
    protected static final String n = "JS-Video-Brigde";
    private static final int o = 1;
    private static final int p = 2;
    private static final String q = "showTransparent";
    private static final String r = "mute";
    private static final String s = "closeType";
    private static final String t = "orientationType";
    private static final String u = "type";
    private static final String v = "h5cbp";
    private static final String w = "webfront";
    private static final String x = "showAlertRole";
    protected IJSFactory m;

    private String a(int i) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", i);
            String string = jSONObject.toString();
            return !TextUtils.isEmpty(string) ? Base64.encodeToString(string.getBytes(), 2) : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void getAllCache(Object obj, String str) {
        JSONObject jSONObject;
        String str2;
        SharedPreferences sharedPreferences;
        try {
            sharedPreferences = b.p().k().getSharedPreferences(a.t, 0);
            jSONObject = new JSONObject();
        } catch (Throwable th) {
            th = th;
            jSONObject = null;
        }
        try {
            for (Map.Entry<String, ?> entry : sharedPreferences.getAll().entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
            str2 = "getAllCache Success";
        } catch (Throwable th2) {
            th = th2;
            th.toString();
            str2 = "getAllCache Error, reason is : " + th.getMessage();
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("code", 0);
            jSONObject2.put("message", str2);
            if (jSONObject != null) {
                jSONObject2.put("data", jSONObject);
            } else {
                jSONObject2.put("data", JsonUtils.EMPTY_JSON);
            }
            if (obj != null) {
                h.a().b(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
            }
        } catch (Throwable th3) {
            th3.toString();
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void getEncryptPrice(Object obj, String str) {
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void removeCacheItem(Object obj, String str) {
        String str2;
        int i = 0;
        try {
            SharedPreferences sharedPreferences = b.p().k().getSharedPreferences(a.t, 0);
            if (TextUtils.isEmpty(str)) {
                str2 = "";
            } else {
                String string = new JSONObject(str).getString("key");
                if (!TextUtils.isEmpty(string)) {
                    sharedPreferences.edit().remove(string).apply();
                }
                str2 = "Delete Success";
                i = 1;
            }
        } catch (Throwable th) {
            th.toString();
            str2 = "Delete Error, reason is : " + th.getMessage();
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", i ^ 1);
            jSONObject.put("message", str2);
            if (obj == null || i == 0) {
                h.a().a(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
            } else {
                h.a().b(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void reportData(Object obj, String str) {
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void setCacheItem(Object obj, String str) {
        String str2;
        int i = 0;
        try {
            SharedPreferences sharedPreferences = b.p().k().getSharedPreferences(a.t, 0);
            if (TextUtils.isEmpty(str)) {
                str2 = "";
            } else {
                JSONObject jSONObject = new JSONObject(str);
                String string = jSONObject.getString("key");
                String string2 = jSONObject.getString("value");
                if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2)) {
                    sharedPreferences.edit().putString(string, string2).apply();
                }
                str2 = "Save Success";
                i = 1;
            }
        } catch (Throwable th) {
            th.toString();
            str2 = "Save Error, reason is : " + th.getMessage();
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("code", i ^ 1);
            jSONObject2.put("message", str2);
            if (obj == null || i == 0) {
                h.a().a(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
            } else {
                h.a().b(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void cai(Object obj, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            try {
                String strOptString = new JSONObject(str).optString("packageName");
                if (TextUtils.isEmpty(strOptString)) {
                    CommonJSBridgeImpUtils.callbackExcep(obj, "packageName is empty");
                }
                int i = v.a(b.p().k(), strOptString) ? 1 : 2;
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("code", CommonJSBridgeImpUtils.b);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("result", i);
                    jSONObject.put("data", jSONObject2);
                    h.a().b(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                } catch (Exception e) {
                    CommonJSBridgeImpUtils.callbackExcep(obj, e.getMessage());
                    e.getMessage();
                }
            } catch (Throwable th) {
                CommonJSBridgeImpUtils.callbackExcep(obj, "exception: " + th.getLocalizedMessage());
            }
        } catch (JSONException e2) {
            CommonJSBridgeImpUtils.callbackExcep(obj, "exception: " + e2.getLocalizedMessage());
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void closeVideoOperte(Object obj, String str) {
        try {
            if (this.m == null || TextUtils.isEmpty(str)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(str);
            this.m.getJSVideoModule().closeVideoOperate(jSONObject.optInt("close"), jSONObject.optInt("view_visible"));
            h.a().b(obj, a(0));
        } catch (Throwable unused) {
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void getAppSetting(Object obj, String str) {
        JSONObject jSONObject;
        try {
            String strOptString = new JSONObject(str).optString("appid", "");
            JSONObject jSONObject2 = new JSONObject();
            if (TextUtils.isEmpty(strOptString)) {
                jSONObject2.put("code", 1);
                jSONObject2.put("message", "Get App Setting error, because must give a appId.");
            } else {
                String strD = com.smartdigimkt.n1.b.b().d(strOptString);
                if (TextUtils.isEmpty(strD)) {
                    jSONObject = new JSONObject(com.smartdigimkt.n1.b.b().a().x1());
                } else {
                    jSONObject = new JSONObject(strD);
                    jSONObject.put("isDefault", 0);
                }
                if (obj != null) {
                    jSONObject2.put("code", 0);
                    jSONObject2.put("message", InitializationStatus.SUCCESS);
                    jSONObject2.put("data", jSONObject);
                } else {
                    jSONObject2.put("code", 1);
                    jSONObject2.put("message", "Get App Setting error, plz try again later.");
                }
            }
            h.a().b(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void getCurrentProgress(Object obj, String str) {
        try {
            IJSFactory iJSFactory = this.m;
            if (iJSFactory != null) {
                String currentProgress = iJSFactory.getJSVideoModule().getCurrentProgress();
                if (!TextUtils.isEmpty(currentProgress)) {
                    currentProgress = Base64.encodeToString(currentProgress.getBytes(), 2);
                }
                h.a().b(obj, currentProgress);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void getCutout(Object obj, String str) {
        try {
            String strG = this.m.getJSCommon().g();
            if (obj != null && !TextUtils.isEmpty(strG)) {
                h.a().b(obj, Base64.encodeToString(strG.getBytes(), 2));
                return;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", 1);
            jSONObject.put("message", "No notch data, plz try again later.");
            h.a().a(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void getRewardUnitSetting(Object obj, String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("appid", "");
            String strOptString2 = jSONObject.optString("unitid", "");
            JSONObject jSONObject2 = new JSONObject();
            if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2)) {
                jSONObject2.put("code", 1);
                jSONObject2.put("message", "Get reward unit Setting error, because must give appId and unitId.");
            } else {
                JSONObject jSONObjectB0 = c.b().b(strOptString, strOptString2).b0();
                if (obj == null || jSONObjectB0 == null) {
                    jSONObject2.put("code", 1);
                    jSONObject2.put("message", "Get Reward Unit Setting error, plz try again later.");
                } else {
                    jSONObject2.put("code", 0);
                    jSONObject2.put("message", InitializationStatus.SUCCESS);
                    jSONObject2.put("data", jSONObjectB0);
                }
            }
            h.a().b(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void getUnitSetting(Object obj, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", 1);
            jSONObject.put("message", "Get Unit Setting error, RV/IV can not support this method.");
            h.a().b(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void gial(Object obj, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", CommonJSBridgeImpUtils.b);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("packageNameList", "[]");
            jSONObject.put("data", jSONObject2);
            h.a().b(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e) {
            CommonJSBridgeImpUtils.callbackExcep(obj, e.getMessage());
            e.getMessage();
        } catch (Throwable th) {
            CommonJSBridgeImpUtils.callbackExcep(obj, th.getMessage());
            th.getMessage();
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void handlerH5Exception(Object obj, String str) {
        try {
            if (this.m == null || TextUtils.isEmpty(str)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(str);
            this.m.getJSCommon().handlerH5Exception(jSONObject.optInt("code", -999), jSONObject.optString("message", "h5 error"));
        } catch (Throwable unused) {
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void init(Object obj, String str) {
        try {
            IJSFactory iJSFactory = this.m;
            int i = 1;
            if (iJSFactory != null) {
                String strD = iJSFactory.getJSCommon().d();
                if (!TextUtils.isEmpty(strD)) {
                    strD = Base64.encodeToString(strD.getBytes(), 2);
                }
                h.a().b(obj, strD);
                this.m.getJSCommon().b(true);
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                JSONObject jSONObject = new JSONObject(str);
                int iOptInt = jSONObject.optInt(q);
                int iOptInt2 = jSONObject.optInt("mute");
                int iOptInt3 = jSONObject.optInt(s);
                int iOptInt4 = jSONObject.optInt(t);
                int iOptInt5 = jSONObject.optInt(v);
                int iOptInt6 = jSONObject.optInt(w);
                int iOptInt7 = jSONObject.optInt(x);
                this.m.getJSCommon().a(iOptInt == 1);
                this.m.getJSCommon().e(iOptInt2);
                this.m.getJSCommon().b(iOptInt3);
                this.m.getJSCommon().c(iOptInt4);
                this.m.getJSCommon().setH5Cbp(iOptInt5);
                this.m.getJSCommon().setWebViewFront(iOptInt6);
                com.smartdigimkt.x2.c jSCommon = this.m.getJSCommon();
                if (iOptInt7 != 0) {
                    i = iOptInt7;
                }
                jSCommon.d(i);
                return;
            }
            if (obj != null) {
                com.smartdigimkt.n.b bVar = (com.smartdigimkt.n.b) obj;
                if (bVar.a.getObject() instanceof j) {
                    j jVar = (j) bVar.a.getObject();
                    String strD2 = jVar.d();
                    if (!TextUtils.isEmpty(str)) {
                        JSONObject jSONObject2 = new JSONObject(str);
                        int iOptInt8 = jSONObject2.optInt(q);
                        int iOptInt9 = jSONObject2.optInt("mute");
                        int iOptInt10 = jSONObject2.optInt(s);
                        int iOptInt11 = jSONObject2.optInt(t);
                        int iOptInt12 = jSONObject2.optInt(v);
                        int iOptInt13 = jSONObject2.optInt(w);
                        int iOptInt14 = jSONObject2.optInt(x);
                        jVar.a(iOptInt8 == 1);
                        jVar.e(iOptInt9);
                        jVar.b(iOptInt10);
                        jVar.c(iOptInt11);
                        jVar.setH5Cbp(iOptInt12);
                        jVar.setWebViewFront(iOptInt13);
                        if (iOptInt14 != 0) {
                            i = iOptInt14;
                        }
                        jVar.d(i);
                    }
                    h.a().b(obj, Base64.encodeToString(strD2.getBytes(), 2));
                }
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void isSystemResume(Object obj, String str) {
        try {
            if (this.m != null) {
                h.a().b(obj, a(this.m.getActivityProxy().a()));
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void loadads(Object obj, String str) {
        String strOptString;
        int i;
        int iOptInt;
        try {
            if (TextUtils.isEmpty(str)) {
                strOptString = "";
                i = 1;
                iOptInt = 1;
            } else {
                JSONObject jSONObject = new JSONObject(str);
                strOptString = jSONObject.optString("unitId");
                int iOptInt2 = jSONObject.optInt("type", 1);
                if (iOptInt2 > 2) {
                    iOptInt2 = 1;
                }
                iOptInt = jSONObject.optInt("adtype", 1);
                i = iOptInt2;
            }
            String str2 = strOptString;
            if (TextUtils.isEmpty(str2)) {
                h.a().b(obj, a(1));
                return;
            }
            if (obj != null) {
                WindVaneWebView windVaneWebView = ((com.smartdigimkt.n.b) obj).a;
                if (Ll1.IL1Iii(windVaneWebView) && windVaneWebView.getWebViewListener() != null) {
                    ((com.smartdigimkt.k.a) windVaneWebView.getWebViewListener()).a(windVaneWebView, "", str2, i, iOptInt);
                }
            }
            h.a().b(obj, a(0));
        } catch (Throwable unused) {
            h.a().b(obj, a(1));
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void notifyCloseBtn(Object obj, String str) {
        try {
            if (this.m == null || TextUtils.isEmpty(str)) {
                return;
            }
            this.m.getJSVideoModule().notifyCloseBtn(new JSONObject(str).optInt("state"));
        } catch (Throwable unused) {
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void progressBarOperate(Object obj, String str) {
        try {
            if (this.m == null || TextUtils.isEmpty(str)) {
                return;
            }
            this.m.getJSVideoModule().progressBarOperate(new JSONObject(str).optInt("view_visible"));
            h.a().b(obj, a(0));
        } catch (Throwable unused) {
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void progressOperate(Object obj, String str) {
        try {
            if (this.m == null || TextUtils.isEmpty(str)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(str);
            this.m.getJSVideoModule().progressOperate(jSONObject.optInt("progress"), jSONObject.optInt("view_visible"));
            h.a().b(obj, a(0));
        } catch (Throwable unused) {
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void reactDeveloper(Object obj, String str) {
        try {
            if (this.m == null || TextUtils.isEmpty(str)) {
                h.a().a(obj, a(1));
            } else {
                this.m.getJSBTModule().reactDeveloper(obj, str);
            }
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void readyStatus(Object obj, String str) {
        if (obj != null) {
            try {
                com.smartdigimkt.n.b bVar = (com.smartdigimkt.n.b) obj;
                int iOptInt = new JSONObject(str).optInt("isReady", 1);
                if (bVar.a.getObject() instanceof j) {
                    ((j) bVar.a.getObject()).h(iOptInt);
                }
                WindVaneWebView windVaneWebView = bVar.a;
                if (windVaneWebView == null || windVaneWebView.getWebViewListener() == null) {
                    return;
                }
                windVaneWebView.getWebViewListener().readyState(windVaneWebView, iOptInt);
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void setScaleFitXY(Object obj, String str) {
        try {
            if (this.m == null || TextUtils.isEmpty(str)) {
                return;
            }
            this.m.getJSVideoModule().setScaleFitXY(new JSONObject(str).optInt("fitxy"));
        } catch (Throwable unused) {
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void showAlertView(Object obj, String str) {
        try {
            if (this.m == null || TextUtils.isEmpty(str)) {
                return;
            }
            this.m.getJSVideoModule().showIVRewardAlertView(str);
            h.a().a(obj, "showAlertView", "");
        } catch (Throwable unused) {
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void showVideoClickView(Object obj, String str) {
        try {
            if (this.m == null || TextUtils.isEmpty(str)) {
                return;
            }
            this.m.getJSContainerModule().showVideoClickView(new JSONObject(str).optInt("type"));
        } catch (Throwable unused) {
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void showVideoLocation(Object obj, String str) {
        try {
            if (this.m == null || TextUtils.isEmpty(str)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(str);
            this.m.getJSVideoModule().showVideoLocation(jSONObject.optInt("margin_top", 0), jSONObject.optInt("margin_left", 0), jSONObject.optInt("view_width", 0), jSONObject.optInt("view_height", 0), jSONObject.optInt("radius", 0), jSONObject.optInt("border_top", 0), jSONObject.optInt("border_left", 0), jSONObject.optInt("border_width", 0), jSONObject.optInt("border_height", 0));
            this.m.getJSCommon().h();
        } catch (Throwable unused) {
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void soundOperate(Object obj, String str) {
        try {
            if (this.m == null || TextUtils.isEmpty(str)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt("mute");
            int iOptInt2 = jSONObject.optInt("view_visible");
            String strOptString = jSONObject.optString("pt", "");
            if (TextUtils.isEmpty(strOptString)) {
                this.m.getJSVideoModule().soundOperate(iOptInt, iOptInt2);
            } else {
                this.m.getJSVideoModule().soundOperate(iOptInt, iOptInt2, strOptString);
            }
            h.a().b(obj, a(0));
        } catch (Throwable unused) {
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void statistics(Object obj, String str) {
        try {
            if (this.m == null || TextUtils.isEmpty(str)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(str);
            this.m.getJSCommon().a(jSONObject.optInt("type"), jSONObject.optString("data"));
        } catch (Throwable unused) {
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void toggleCloseBtn(Object obj, String str) {
        try {
            if (this.m == null || TextUtils.isEmpty(str)) {
                return;
            }
            int iOptInt = new JSONObject(str).optInt("state");
            int i = 2;
            if (iOptInt != 1) {
                i = iOptInt == 2 ? 1 : 0;
            }
            this.m.getJSVideoModule().closeVideoOperate(0, i);
        } catch (Throwable unused) {
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void triggerCloseBtn(Object obj, String str) {
        try {
            if (this.m == null || TextUtils.isEmpty(str) || !new JSONObject(str).optString("state").equals("click")) {
                return;
            }
            this.m.getJSVideoModule().closeVideoOperate(1, -1);
            h.a().b(obj, a(0));
        } catch (Throwable unused) {
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void videoOperate(Object obj, String str) {
        try {
            if (this.m == null || TextUtils.isEmpty(str)) {
                return;
            }
            this.m.getJSVideoModule().videoOperate(new JSONObject(str).optInt("pause_or_resume"));
            h.a().b(obj, a(0));
        } catch (Throwable unused) {
        }
    }

    private String b(int i) {
        switch (i) {
            case 1:
                return "sdk_info";
            case 2:
                return "unit_id";
            case 3:
                return "appSetting";
            case 4:
                return "unitSetting";
            case 5:
                return DeviceRequestsHelper.DEVICE_INFO_DEVICE;
            case 6:
                return "sdkSetting";
            default:
                return "";
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void appendSubView(Object obj, String str) {
        a(obj, str);
        try {
            com.smartdigimkt.z1.c.c().a(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void appendViewTo(Object obj, String str) {
        a(obj, str);
        try {
            com.smartdigimkt.z1.c.c().b(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void bringViewToFront(Object obj, String str) {
        a(obj, str);
        try {
            com.smartdigimkt.z1.c.c().c(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void broadcast(Object obj, String str) {
        a(obj, str);
        try {
            com.smartdigimkt.z1.c.c().d(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void clearAllCache(Object obj, String str) {
        try {
            b.p().k().getSharedPreferences(a.t, 0).edit().clear().apply();
            if (obj != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("code", 0);
                jSONObject.put("message", InitializationStatus.SUCCESS);
                h.a().b(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
            }
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void click(Object obj, String str) {
        String strOptString;
        int iOptInt;
        j jVar;
        try {
            if (!TextUtils.isEmpty(str)) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    iOptInt = jSONObject.optInt("type");
                    strOptString = jSONObject.optString("pt");
                } catch (JSONException e) {
                    strOptString = "";
                    e.printStackTrace();
                    iOptInt = 1;
                }
                IJSFactory iJSFactory = this.m;
                if (iJSFactory != null) {
                    iJSFactory.getJSCommon().click(iOptInt, strOptString);
                    return;
                }
                if (obj != null) {
                    com.smartdigimkt.n.b bVar = (com.smartdigimkt.n.b) obj;
                    if ((bVar.a.getObject() instanceof j) && (jVar = (j) bVar.a.getObject()) != null) {
                        jVar.click(iOptInt, strOptString);
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void closeAd(Object obj, String str) {
        a(obj, str);
        try {
            com.smartdigimkt.z1.c.c().e(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void closeWeb(Object obj, String str) {
        try {
            if (!TextUtils.isEmpty(str) && this.m != null && !TextUtils.isEmpty(str)) {
                int iOptInt = new JSONObject(str).optInt("status");
                this.m.getJSContainerModule().hideAlertWebview();
                this.m.getJSVideoModule().hideAlertView(iOptInt);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void createNativeEC(Object obj, String str) {
        a(obj, str);
        try {
            com.smartdigimkt.z1.c.c().f(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void createPlayerView(Object obj, String str) {
        a(obj, str);
        try {
            com.smartdigimkt.z1.c.c().g(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void createSubPlayTemplateView(Object obj, String str) {
        a(obj, str);
        try {
            com.smartdigimkt.z1.c.c().h(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void createView(Object obj, String str) {
        a(obj, str);
        try {
            com.smartdigimkt.z1.c.c().i(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void createWebview(Object obj, String str) {
        a(obj, str);
        try {
            com.smartdigimkt.z1.c.c().j(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void destroyComponent(Object obj, String str) {
        a(obj, str);
        try {
            com.smartdigimkt.z1.c.c().k(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void getComponentOptions(Object obj, String str) {
        a(obj, str);
        try {
            com.smartdigimkt.z1.c.c().l(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void getFileInfo(Object obj, String str) {
        a(obj, str);
        try {
            com.smartdigimkt.z1.c.c().m(obj, new JSONObject(str));
        } catch (Throwable unused) {
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void getRewardSetting(Object obj, String str) {
        try {
            JSONObject jSONObjectJ = c.b().c().j();
            JSONObject jSONObject = new JSONObject();
            if (obj != null && jSONObjectJ != null) {
                jSONObject.put("code", 0);
                jSONObject.put("message", InitializationStatus.SUCCESS);
                jSONObject.put("data", jSONObjectJ);
            } else {
                jSONObject.put("code", 1);
                jSONObject.put("message", "Get Reward Setting error, plz try again later.");
            }
            h.a().b(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void getSDKInfo(Object obj, String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                JSONArray jSONArray = new JSONObject(str).getJSONArray("type");
                JSONObject jSONObject = new JSONObject();
                int i = 0;
                if (this.m != null) {
                    while (i < jSONArray.length()) {
                        int i2 = jSONArray.getInt(i);
                        jSONObject.put(b(i2), this.m.getJSCommon().f(i2));
                        i++;
                    }
                } else if (obj != null) {
                    while (i < jSONArray.length()) {
                        int i3 = jSONArray.getInt(i);
                        com.smartdigimkt.n.b bVar = (com.smartdigimkt.n.b) obj;
                        if (bVar.a.getObject() instanceof j) {
                            jSONObject.put(b(i3), ((j) bVar.a.getObject()).f(i3));
                        }
                        i++;
                    }
                }
                h.a().b(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                return;
            }
            h.a().a(obj, "params is null");
        } catch (Throwable unused) {
            h.a().a(obj, g.A);
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void handleNativeObject(Object obj, String str) {
        a(obj, str);
        try {
            com.smartdigimkt.z1.b.a().a(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void hideView(Object obj, String str) {
        a(obj, str);
        try {
            com.smartdigimkt.z1.c.c().n(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void increaseOfferFrequence(Object obj, String str) {
        a(obj, str);
        try {
            com.smartdigimkt.z1.c.c().o(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.smartdigimkt.n.j
    public void initialize(Object obj, WindVaneWebView windVaneWebView) {
        super.initialize(obj, windVaneWebView);
        if (obj instanceof IJSFactory) {
            this.m = (IJSFactory) obj;
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void insertViewAbove(Object obj, String str) {
        a(obj, str);
        try {
            com.smartdigimkt.z1.c.c().a(obj, new JSONObject(str), true);
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void insertViewBelow(Object obj, String str) {
        a(obj, str);
        try {
            com.smartdigimkt.z1.c.c().b(obj, new JSONObject(str), true);
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void ivRewardAdsWithoutVideo(Object obj, String str) {
        try {
            if (!TextUtils.isEmpty(str) && this.m != null && !TextUtils.isEmpty(str)) {
                this.m.getJSContainerModule().ivRewardAdsWithoutVideo(str);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void loadingResourceStatus(Object obj, String str) {
        a(obj, str);
        if (obj != null) {
            try {
                int iOptInt = new JSONObject(str).optInt("isReady", 1);
                WindVaneWebView windVaneWebView = ((com.smartdigimkt.n.b) obj).a;
                if (windVaneWebView != null && windVaneWebView.getWebViewListener() != null) {
                    windVaneWebView.getWebViewListener().loadingResourceStatus(windVaneWebView, iOptInt);
                }
            } catch (Throwable th) {
                th.toString();
            }
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void onlyAppendSubView(Object obj, String str) {
        a(obj, str);
        try {
            com.smartdigimkt.z1.c.c().p(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void onlyAppendViewTo(Object obj, String str) {
        a(obj, str);
        try {
            com.smartdigimkt.z1.c.c().q(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void onlyInsertViewAbove(Object obj, String str) {
        a(obj, str);
        try {
            com.smartdigimkt.z1.c.c().r(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void onlyInsertViewBelow(Object obj, String str) {
        a(obj, str);
        try {
            com.smartdigimkt.z1.c.c().s(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void openURL(Object obj, String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                String strOptString = jSONObject.optString("url");
                int iOptInt = jSONObject.optInt("type");
                if (iOptInt == 1) {
                    com.smartdigimkt.o8.c.a(strOptString);
                } else if (iOptInt == 2) {
                    com.smartdigimkt.o8.c.a(this.c, strOptString);
                }
            } catch (JSONException e) {
                e.getMessage();
            } catch (Throwable th) {
                th.getMessage();
            }
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void playVideoFinishOperate(Object obj, String str) {
        try {
            if (!TextUtils.isEmpty(str) && this.m != null && !TextUtils.isEmpty(str)) {
                this.m.getJSCommon().a(new JSONObject(str).optInt("type"));
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void playerGetMuteState(Object obj, String str) {
        a(obj, str);
        try {
            com.smartdigimkt.z1.c.c().t(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void playerMute(Object obj, String str) {
        a(obj, str);
        try {
            com.smartdigimkt.z1.c.c().u(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void playerPause(Object obj, String str) {
        a(obj, str);
        try {
            com.smartdigimkt.z1.c.c().v(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void playerPlay(Object obj, String str) {
        a(obj, str);
        try {
            com.smartdigimkt.z1.c.c().w(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void playerResume(Object obj, String str) {
        a(obj, str);
        try {
            com.smartdigimkt.z1.c.c().x(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void playerSetRenderType(Object obj, String str) {
        a(obj, str);
        try {
            com.smartdigimkt.z1.c.c().y(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void playerSetSource(Object obj, String str) {
        a(obj, str);
        try {
            com.smartdigimkt.z1.c.c().z(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void playerStop(Object obj, String str) {
        a(obj, str);
        try {
            com.smartdigimkt.z1.c.c().A(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void playerUnmute(Object obj, String str) {
        a(obj, str);
        try {
            com.smartdigimkt.z1.c.c().B(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void playerUpdateFrame(Object obj, String str) {
        a(obj, str);
        try {
            com.smartdigimkt.z1.c.c().C(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void preloadSubPlayTemplateView(Object obj, String str) {
        a(obj, str);
        try {
            if (this.m != null) {
                com.smartdigimkt.z1.c.c().D(obj, new JSONObject(str));
                return;
            }
            WindVaneWebView windVaneWebView = ((com.smartdigimkt.n.b) obj).a;
            if (Ll1.IL1Iii(windVaneWebView) && windVaneWebView.getWebViewListener() != null) {
                ((com.smartdigimkt.k.a) windVaneWebView.getWebViewListener()).preloadSubPlayTemplateView(obj, str);
            }
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void removeFromSuperView(Object obj, String str) {
        a(obj, str);
        try {
            com.smartdigimkt.z1.c.c().E(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void reportUrls(Object obj, String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                IJSFactory iJSFactory = this.m;
                if (iJSFactory != null && iJSFactory.getJSBTModule() != null) {
                    this.m.getJSBTModule().reportUrls(obj, str);
                    return;
                } else {
                    com.smartdigimkt.z1.c.c().c(obj, str);
                    return;
                }
            }
            h.a().a(obj, a(1));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void setSubPlayTemplateInfo(Object obj, String str) {
        a(obj, str);
        try {
            com.smartdigimkt.z1.c.c().F(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void setViewAlpha(Object obj, String str) {
        a(obj, str);
        try {
            com.smartdigimkt.z1.c.c().G(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void setViewBgColor(Object obj, String str) {
        a(obj, str);
        try {
            com.smartdigimkt.z1.c.c().H(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void setViewRect(Object obj, String str) {
        a(obj, str);
        try {
            com.smartdigimkt.z1.c.c().I(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void setViewScale(Object obj, String str) {
        a(obj, str);
        try {
            com.smartdigimkt.z1.c.c().J(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void showView(Object obj, String str) {
        a(obj, str);
        try {
            com.smartdigimkt.z1.c.c().K(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void webviewFireEvent(Object obj, String str) {
        a(obj, str);
        try {
            com.smartdigimkt.z1.c.c().L(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void webviewGoBack(Object obj, String str) {
        a(obj, str);
        try {
            com.smartdigimkt.z1.c.c().M(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void webviewGoForward(Object obj, String str) {
        a(obj, str);
        try {
            com.smartdigimkt.z1.c.c().N(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void webviewLoad(Object obj, String str) {
        a(obj, str);
        try {
            com.smartdigimkt.z1.c.c().O(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    @Override // com.smartdigimkt.expressad.video.signal.communication.IVideoBridge
    public void webviewReload(Object obj, String str) {
        a(obj, str);
        try {
            com.smartdigimkt.z1.c.c().P(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.toString();
        }
    }

    private void a(Object obj, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("code", 1);
                jSONObject.put("message", "params is null");
                h.a().b(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }
}
