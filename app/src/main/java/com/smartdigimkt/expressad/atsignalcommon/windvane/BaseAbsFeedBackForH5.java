package com.smartdigimkt.expressad.atsignalcommon.windvane;

import android.text.TextUtils;
import android.util.Base64;
import android.webkit.WebView;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.smartdigimkt.m6.b;
import com.smartdigimkt.n.h;
import com.smartdigimkt.n.j;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class BaseAbsFeedBackForH5 extends j {
    public static final String g = "onFeedbackAlertStatusNotify";
    public static final String h = "status";
    public static final int i = 1;
    public static final int j = 2;
    private static int k = 0;
    private static int l = 1;
    private String f = "AbsFeedBackForH5";

    public class a implements com.smartdigimkt.z.a {
        final /* synthetic */ WindVaneWebView a;

        @Override // com.smartdigimkt.z.a
        public void a() {
            String string;
            try {
                JSONObject jSONObject = new JSONObject();
                if (b.p().k() != null) {
                    jSONObject.put("status", 1);
                }
                string = jSONObject.toString();
            } catch (Throwable th) {
                String unused = BaseAbsFeedBackForH5.this.f;
                th.getMessage();
                string = "";
            }
            h.a().a((WebView) this.a, BaseAbsFeedBackForH5.g, Base64.encodeToString(string.getBytes(), 2));
        }

        @Override // com.smartdigimkt.z.a
        public void close() {
            String string;
            try {
                JSONObject jSONObject = new JSONObject();
                if (b.p().k() != null) {
                    jSONObject.put("status", 2);
                }
                string = jSONObject.toString();
            } catch (Throwable th) {
                String unused = BaseAbsFeedBackForH5.this.f;
                th.getMessage();
                string = "";
            }
            h.a().a((WebView) this.a, BaseAbsFeedBackForH5.g, Base64.encodeToString(string.getBytes(), 2));
        }

        public a(WindVaneWebView windVaneWebView) {
            this.a = windVaneWebView;
        }

        @Override // com.smartdigimkt.z.a
        public void a(String str) {
            String string;
            try {
                JSONObject jSONObject = new JSONObject();
                if (b.p().k() != null) {
                    jSONObject.put("status", 2);
                }
                string = jSONObject.toString();
            } catch (Throwable th) {
                String unused = BaseAbsFeedBackForH5.this.f;
                th.getMessage();
                string = "";
            }
            h.a().a((WebView) this.a, BaseAbsFeedBackForH5.g, Base64.encodeToString(string.getBytes(), 2));
        }
    }

    public void callbackExcep(Object obj, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", l);
            jSONObject.put("message", str);
            jSONObject.put("data", new JSONObject());
            h.a().b(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public void callbackSuccess(Object obj) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", k);
            jSONObject.put("message", "");
            jSONObject.put("data", new JSONObject());
            h.a().b(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e) {
            callbackExcep(obj, e.getMessage());
            e.getMessage();
        }
    }

    public void callbackSuccessWithData(Object obj, JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("code", k);
            jSONObject2.put("message", "");
            jSONObject2.put("data", jSONObject);
            h.a().b(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
        } catch (Exception e) {
            callbackExcep(obj, e.getMessage());
            e.getMessage();
        }
    }

    public void feedbackLayoutOperate(Object obj, String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject(str);
                int iOptInt = jSONObject.optInt("width", -1);
                int iOptInt2 = jSONObject.optInt("height", -1);
                int iOptInt3 = jSONObject.optInt("radius", 20);
                int iOptInt4 = jSONObject.optInt("left", -1);
                int iOptInt5 = jSONObject.optInt(ViewHierarchyConstants.DIMENSION_TOP_KEY, -1);
                double dOptDouble = jSONObject.optDouble("opacity", 1.0d);
                com.smartdigimkt.z.b.b().a(jSONObject.optString("key", ""), iOptInt, iOptInt2, iOptInt3, iOptInt4, iOptInt5, (float) dOptDouble, jSONObject.optString("fontColor", ""), jSONObject.optString("bgColor", ""), ((com.smartdigimkt.n.b) obj).a);
            }
            callbackSuccess(obj);
        } catch (Throwable th) {
            callbackExcep(obj, th.getMessage());
            th.printStackTrace();
        }
    }

    public void startShake(Object obj, String str) {
        Object obj2;
        try {
            if (TextUtils.isEmpty(str)) {
                obj2 = obj;
            } else {
                JSONObject jSONObject = new JSONObject(str);
                int iOptInt = jSONObject.optInt("deviceMotionUpdateInterval", 1);
                obj2 = obj;
                try {
                    com.smartdigimkt.m.a.a().a(obj2, ((com.smartdigimkt.n.b) obj).a, jSONObject.optString("oldCache", ""), jSONObject.optString(com.smartdigimkt.q0.b.O, ""), iOptInt);
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    callbackExcep(obj2, th2.getMessage());
                    th2.printStackTrace();
                    return;
                }
            }
            callbackSuccess(obj2);
        } catch (Throwable th3) {
            th = th3;
            obj2 = obj;
        }
    }

    public void feedbackOperate(Object obj, String str) {
        int i2;
        try {
            if (!TextUtils.isEmpty(str)) {
                com.smartdigimkt.n.b bVar = (com.smartdigimkt.n.b) obj;
                JSONObject jSONObject = new JSONObject(str);
                int iOptInt = jSONObject.optInt("view_visible", 1);
                String strOptString = jSONObject.optString("key", "");
                com.smartdigimkt.z.b bVarB = com.smartdigimkt.z.b.b();
                if (iOptInt == 1) {
                    i2 = 8;
                } else {
                    i2 = 0;
                }
                bVarB.a(strOptString, i2, bVar.a);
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
                JSONObject jSONObject = new JSONObject(str);
                int iOptInt = jSONObject.optInt("view_visible", 1);
                com.smartdigimkt.z.b.b().a(jSONObject.optString("key", ""), iOptInt, new a(((com.smartdigimkt.n.b) obj).a));
            }
            callbackSuccess(obj);
        } catch (Throwable th) {
            callbackExcep(obj, th.getMessage());
            th.printStackTrace();
        }
    }

    public void getCacheKey(Object obj, String str) {
        try {
            com.smartdigimkt.m.a.a().a(obj);
        } catch (Throwable th) {
            callbackExcep(obj, th.getMessage());
            th.printStackTrace();
        }
    }

    public void stopShake(Object obj, String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                com.smartdigimkt.m.a.a().a(obj, ((com.smartdigimkt.n.b) obj).a, new JSONObject(str).optString(com.smartdigimkt.q0.b.O, ""));
            }
            callbackSuccess(obj);
        } catch (Throwable th) {
            callbackExcep(obj, th.getMessage());
            th.printStackTrace();
        }
    }
}
