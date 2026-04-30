package com.mbridge.msdk.mbsignalcommon.windvane;

import android.text.TextUtils;
import android.util.Base64;
import android.webkit.WebView;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.mbridge.msdk.foundation.tools.p0;
import com.safedk.android.internal.partials.MintegralNetworkBridge;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class BaseAbsFeedBackForH5 extends g {
    private static int e = 0;
    private static int f = 1;
    private String d = "AbsFeedBackForH5";

    public class a implements com.mbridge.msdk.foundation.feedback.a {
        final /* synthetic */ WindVaneWebView a;

        @Override // com.mbridge.msdk.foundation.feedback.a
        public void a() {
            String string;
            try {
                JSONObject jSONObject = new JSONObject();
                if (com.mbridge.msdk.foundation.controller.c.m().d() != null) {
                    jSONObject.put("status", 1);
                }
                string = jSONObject.toString();
            } catch (Throwable th) {
                p0.b(BaseAbsFeedBackForH5.this.d, th.getMessage(), th);
                string = "";
            }
            f.a().a((WebView) this.a, com.smartdigimkt.expressad.atsignalcommon.windvane.BaseAbsFeedBackForH5.g, Base64.encodeToString(string.getBytes(), 2));
        }

        @Override // com.mbridge.msdk.foundation.feedback.a
        public void close() {
            String string;
            try {
                JSONObject jSONObject = new JSONObject();
                if (com.mbridge.msdk.foundation.controller.c.m().d() != null) {
                    jSONObject.put("status", 2);
                }
                string = jSONObject.toString();
            } catch (Throwable th) {
                p0.b(BaseAbsFeedBackForH5.this.d, th.getMessage(), th);
                string = "";
            }
            f.a().a((WebView) this.a, com.smartdigimkt.expressad.atsignalcommon.windvane.BaseAbsFeedBackForH5.g, Base64.encodeToString(string.getBytes(), 2));
        }

        public a(WindVaneWebView windVaneWebView) {
            this.a = windVaneWebView;
        }

        @Override // com.mbridge.msdk.foundation.feedback.a
        public void a(String str) {
            String string;
            try {
                JSONObject jSONObject = new JSONObject();
                if (com.mbridge.msdk.foundation.controller.c.m().d() != null) {
                    jSONObject.put("status", 2);
                }
                string = jSONObject.toString();
            } catch (Throwable th) {
                p0.b(BaseAbsFeedBackForH5.this.d, th.getMessage(), th);
                string = "";
            }
            f.a().a((WebView) this.a, com.smartdigimkt.expressad.atsignalcommon.windvane.BaseAbsFeedBackForH5.g, Base64.encodeToString(string.getBytes(), 2));
        }
    }

    public void callbackExcep(Object obj, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", f);
            jSONObject.put("message", str);
            jSONObject.put("data", new JSONObject());
            f.a().b(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e2) {
            p0.a(this.d, e2.getMessage());
        }
    }

    public void callbackSuccess(Object obj) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", e);
            jSONObject.put("message", "");
            jSONObject.put("data", new JSONObject());
            f.a().b(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e2) {
            callbackExcep(obj, e2.getMessage());
            p0.a(this.d, e2.getMessage());
        }
    }

    public void callbackSuccessWithData(Object obj, JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("code", e);
            jSONObject2.put("message", "");
            jSONObject2.put("data", jSONObject);
            f.a().b(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
        } catch (Exception e2) {
            callbackExcep(obj, e2.getMessage());
            p0.a(this.d, e2.getMessage());
        }
    }

    public void feedbackLayoutOperate(Object obj, String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                JSONObject jSONObjectJsonObjectInit = MintegralNetworkBridge.jsonObjectInit(str);
                int iOptInt = jSONObjectJsonObjectInit.optInt("width", -1);
                int iOptInt2 = jSONObjectJsonObjectInit.optInt("height", -1);
                int iOptInt3 = jSONObjectJsonObjectInit.optInt("left", -1);
                int iOptInt4 = jSONObjectJsonObjectInit.optInt(ViewHierarchyConstants.DIMENSION_TOP_KEY, -1);
                double dOptDouble = jSONObjectJsonObjectInit.optDouble("opacity", 1.0d);
                int iOptInt5 = jSONObjectJsonObjectInit.optInt("radius", 20);
                String strOptString = jSONObjectJsonObjectInit.optString("fontColor", "");
                String strOptString2 = jSONObjectJsonObjectInit.optString("bgColor", "");
                com.mbridge.msdk.foundation.feedback.b.b().a(jSONObjectJsonObjectInit.optString("key", ""), iOptInt, iOptInt2, iOptInt5, iOptInt3, iOptInt4, (float) dOptDouble, strOptString, strOptString2, (float) jSONObjectJsonObjectInit.optDouble("fontSize", -1.0d), jSONObjectJsonObjectInit.optJSONArray("padding"));
            }
            callbackSuccess(obj);
        } catch (Throwable th) {
            callbackExcep(obj, th.getMessage());
            th.printStackTrace();
        }
    }

    public void feedbackOperate(Object obj, String str) {
        int i;
        try {
            if (!TextUtils.isEmpty(str)) {
                com.mbridge.msdk.mbsignalcommon.windvane.a aVar = (com.mbridge.msdk.mbsignalcommon.windvane.a) obj;
                JSONObject jSONObjectJsonObjectInit = MintegralNetworkBridge.jsonObjectInit(str);
                int iOptInt = jSONObjectJsonObjectInit.optInt("view_visible", 1);
                String strOptString = jSONObjectJsonObjectInit.optString("key", "");
                com.mbridge.msdk.foundation.feedback.b bVarB = com.mbridge.msdk.foundation.feedback.b.b();
                if (iOptInt == 1) {
                    i = 8;
                } else {
                    i = 0;
                }
                bVarB.a(strOptString, i, aVar.b);
            }
            callbackSuccess(obj);
        } catch (Throwable th) {
            callbackExcep(obj, th.getMessage());
            th.printStackTrace();
        }
    }

    public void feedbackPopupOperate(Object obj, String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                JSONObject jSONObjectJsonObjectInit = MintegralNetworkBridge.jsonObjectInit(str);
                int iOptInt = jSONObjectJsonObjectInit.optInt("view_visible", 1);
                com.mbridge.msdk.foundation.feedback.b.b().a(jSONObjectJsonObjectInit.optString("key", ""), iOptInt, new a(((com.mbridge.msdk.mbsignalcommon.windvane.a) obj).b));
            }
            callbackSuccess(obj);
        } catch (Throwable th) {
            callbackExcep(obj, th.getMessage());
            th.printStackTrace();
        }
    }
}
