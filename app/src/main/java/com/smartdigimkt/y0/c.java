package com.smartdigimkt.y0;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.safedk.android.analytics.events.CrashEvent;
import com.safedk.android.utils.Logger;
import com.smartdigimkt.c0.f;
import com.smartdigimkt.c3.i;
import com.smartdigimkt.expressad.atsignalcommon.bridge.CommonBannerJSBridgeImp;
import com.smartdigimkt.expressad.atsignalcommon.bridge.CommonJSBridgeImpUtils;
import com.smartdigimkt.n.h;
import com.smartdigimkt.p6.o;
import com.smartdigimkt.v0.n;
import com.smartdigimkt.v0.u;
import com.smartdigimkt.v0.v;
import com.smartdigimkt.x.d;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.osgi.framework.AdminPermission;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class c extends CommonBannerJSBridgeImp {
    private static final String k0 = "BannerJSBridgeImpl";
    private WeakReference<Context> Y;
    private List<d> Z;
    private String e0;
    private String f0;
    private int g0;
    private com.smartdigimkt.a1.a h0;
    private b i0;
    private boolean j0 = false;

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    public void a(com.smartdigimkt.a1.a aVar) {
        if (aVar != null) {
            this.h0 = aVar;
        }
    }

    public static void a(Object obj, JSONObject jSONObject) {
        int i;
        int i2;
        boolean z;
        String str;
        File file;
        JSONObject jSONObject2 = new JSONObject();
        int i3 = 1;
        if (jSONObject == null) {
            try {
                jSONObject2.put("code", 1);
                jSONObject2.put("message", "params is null");
                h.a().b(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
                return;
            } catch (JSONException e) {
                e.getMessage();
                return;
            }
        }
        try {
            jSONObject2.put("code", 0);
            jSONObject2.put("message", "");
            JSONArray jSONArray = jSONObject.getJSONArray(AdminPermission.RESOURCE);
            if (jSONArray == null || jSONArray.length() <= 0) {
                try {
                    jSONObject2.put("code", 1);
                    jSONObject2.put("message", "resource is null");
                    h.a().b(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
                    return;
                } catch (JSONException e2) {
                    e2.getMessage();
                    return;
                }
            }
            JSONArray jSONArray2 = new JSONArray();
            int length = jSONArray.length();
            int i4 = 0;
            while (i4 < length) {
                JSONObject jSONObject3 = jSONArray.getJSONObject(i4);
                String strOptString = jSONObject3.optString("ref", "");
                int i5 = jSONObject3.getInt("type");
                JSONObject jSONObject4 = new JSONObject();
                if (i5 != i3 || TextUtils.isEmpty(strOptString)) {
                    i = length;
                    i2 = i4;
                    z = false;
                    if (i5 == 2 && !TextUtils.isEmpty(strOptString)) {
                        JSONObject jSONObject5 = new JSONObject();
                        jSONObject5.put("type", 2);
                        jSONObject5.put("path", i.a().f(strOptString) == null ? "" : i.a().c(strOptString));
                        jSONObject4.put(strOptString, jSONObject5);
                        jSONArray2.put(jSONObject4);
                    } else if (i5 == 3 && !TextUtils.isEmpty(strOptString)) {
                        try {
                            file = new File(strOptString);
                        } catch (Throwable th) {
                            if (com.smartdigimkt.b.b.a) {
                                th.printStackTrace();
                            }
                        }
                        if (file.exists() && file.isFile() && file.canRead()) {
                            str = "file:////" + strOptString;
                        } else {
                            str = "";
                        }
                        JSONObject jSONObject6 = new JSONObject();
                        jSONObject6.put("type", 3);
                        jSONObject6.put("path", str);
                        jSONObject4.put(strOptString, jSONObject6);
                        jSONArray2.put(jSONObject4);
                    } else if (i5 == 4 && !TextUtils.isEmpty(strOptString)) {
                        JSONObject jSONObject7 = new JSONObject();
                        jSONObject7.put("type", 4);
                        jSONObject7.put("path", u.a(strOptString) == null ? "" : u.a(strOptString));
                        jSONObject4.put(strOptString, jSONObject7);
                        jSONArray2.put(jSONObject4);
                    }
                } else {
                    JSONObject jSONObject8 = new JSONObject();
                    o oVarB = com.smartdigimkt.c3.a.a().b(strOptString);
                    if (oVarB != null) {
                        jSONObject8.put("type", 1);
                        i = length;
                        i2 = i4;
                        jSONObject8.put("videoDataLength", oVarB.d());
                        String strE = oVarB.e();
                        if (TextUtils.isEmpty(strE)) {
                            jSONObject8.put("path", "");
                            jSONObject8.put("path4Web", "");
                        } else {
                            jSONObject8.put("path", strE);
                            jSONObject8.put("path4Web", strE);
                        }
                        if (oVarB.c() == 100) {
                            jSONObject8.put("downloaded", 1);
                            z = false;
                        } else {
                            z = false;
                            jSONObject8.put("downloaded", 0);
                        }
                        jSONObject4.put(strOptString, jSONObject8);
                        jSONArray2.put(jSONObject4);
                    } else {
                        i = length;
                        i2 = i4;
                        z = false;
                    }
                }
                i4 = i2 + 1;
                length = i;
                i3 = 1;
            }
            jSONObject2.put(AdminPermission.RESOURCE, jSONArray2);
            h.a().b(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
            return;
        } catch (Throwable th2) {
            jSONObject2.put("code", 1);
            jSONObject2.put("message", th2.getLocalizedMessage());
            h.a().b(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
        }
        try {
            jSONObject2.put("code", 1);
            jSONObject2.put("message", th2.getLocalizedMessage());
            h.a().b(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
        } catch (JSONException e3) {
            e3.getMessage();
        }
    }

    @Override // com.smartdigimkt.expressad.atsignalcommon.bridge.CommonBannerJSBridgeImp, com.smartdigimkt.expressad.atsignalcommon.bridge.IBannerJSBridge
    public void click(Object obj, String str) {
        try {
            List<d> list = this.Z;
            if (list == null) {
                return;
            }
            d dVar = list.size() > 0 ? this.Z.get(0) : null;
            if (TextUtils.isEmpty(str)) {
                return;
            }
            try {
                JSONObject jSONObjectB = d.b(dVar);
                JSONObject jSONObject = new JSONObject(str).getJSONObject("pt");
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObjectB.put(next, jSONObject.getString(next));
                }
                d dVarB = d.b(jSONObjectB);
                String strOptString = jSONObjectB.optString("unitId");
                if (!TextUtils.isEmpty(strOptString)) {
                    dVarB.G(strOptString);
                }
                dVar = dVarB;
            } catch (JSONException e) {
                e.printStackTrace();
            }
            com.smartdigimkt.a1.a aVar = this.h0;
            if (aVar != null) {
                aVar.a(dVar);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.smartdigimkt.s4.b
    public void close() {
        try {
            com.smartdigimkt.a1.a aVar = this.h0;
            if (aVar != null) {
                aVar.close();
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.smartdigimkt.s4.b
    public void expand(String str, boolean z) {
        Context context;
        try {
            String strD0 = "";
            if (getMraidCampaign() != null) {
                if (TextUtils.isEmpty(getMraidCampaign().c0())) {
                    strD0 = getMraidCampaign().d0();
                } else {
                    strD0 = "file:////" + getMraidCampaign().c0();
                }
            }
            Bundle bundle = new Bundle();
            if (TextUtils.isEmpty(str)) {
                str = strD0;
            }
            bundle.putString("url", str);
            bundle.putBoolean("shouldUseCustomClose", z);
            WeakReference<Context> weakReference = this.Y;
            if (weakReference != null && (context = weakReference.get()) != null) {
                b bVar = this.i0;
                if (bVar != null && bVar.isShowing()) {
                    return;
                }
                b bVar2 = new b(context, bundle, this.h0);
                this.i0 = bVar2;
                bVar2.a(this.f0, this.Z);
                this.i0.show();
            }
            com.smartdigimkt.a1.a aVar = this.h0;
            if (aVar != null) {
                aVar.a(true);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.smartdigimkt.expressad.atsignalcommon.mraid.IMraidJSBridge
    public d getMraidCampaign() {
        List<d> list = this.Z;
        if (list == null || list.size() <= 0) {
            return null;
        }
        return this.Z.get(0);
    }

    @Override // com.smartdigimkt.expressad.atsignalcommon.bridge.CommonBannerJSBridgeImp, com.smartdigimkt.expressad.atsignalcommon.bridge.IBannerJSBridge
    public void init(Object obj, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            com.smartdigimkt.v0.c cVar = new com.smartdigimkt.v0.c(com.smartdigimkt.m6.b.p().k());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("dev_close_state", this.g0);
            jSONObject.put("sdkSetting", jSONObject2);
            jSONObject.put(DeviceRequestsHelper.DEVICE_INFO_DEVICE, cVar.a());
            jSONObject.put("campaignList", d.a(this.Z));
            com.smartdigimkt.n1.c cVarE = com.smartdigimkt.n1.b.b().e(com.smartdigimkt.u.a.f().a(), this.f0);
            if (cVarE == null) {
                cVarE = com.smartdigimkt.n1.c.a(this.f0);
            }
            if (!TextUtils.isEmpty(this.e0)) {
                cVarE.g(this.e0);
            }
            jSONObject.put("unitSetting", cVarE.N());
            jSONObject.put("appSetting", new JSONObject());
            jSONObject.put("sdk_info", com.smartdigimkt.h.a.a);
            jSONObject.toString();
            h.a().b(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Throwable unused) {
        }
    }

    @Override // com.smartdigimkt.s4.b
    public void open(String str) {
        try {
            if (this.Z.size() > 1) {
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(com.smartdigimkt.m6.b.p().k(), new Intent("android.intent.action.VIEW", Uri.parse(str)));
                str = null;
            }
            com.smartdigimkt.a1.a aVar = this.h0;
            if (aVar != null) {
                aVar.a(true, str);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.smartdigimkt.expressad.atsignalcommon.bridge.CommonBannerJSBridgeImp, com.smartdigimkt.expressad.atsignalcommon.bridge.IBannerJSBridge
    public void readyStatus(Object obj, String str) {
        if (obj != null) {
            try {
                int iOptInt = new JSONObject(str).optInt("isReady", 1);
                h.a().b(obj, CommonJSBridgeImpUtils.codeToJsonString(0));
                com.smartdigimkt.a1.a aVar = this.h0;
                if (aVar != null) {
                    aVar.readyStatus(iOptInt);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public void release() {
        if (this.h0 != null) {
            this.h0 = null;
        }
        if (this.i0 != null) {
            this.i0 = null;
        }
    }

    @Override // com.smartdigimkt.expressad.atsignalcommon.bridge.CommonBannerJSBridgeImp, com.smartdigimkt.expressad.atsignalcommon.bridge.IBannerJSBridge
    public void reportUrls(Object obj, String str) {
        super.reportUrls(obj, str);
        if (TextUtils.isEmpty(str)) {
            CommonJSBridgeImpUtils.callbackExcep(obj, "params is null");
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                int iOptInt = jSONObject.optInt("type");
                String strA = v.a(jSONObject.optString("url"), "&tun=", n.q() + "");
                int iOptInt2 = jSONObject.optInt(CrashEvent.e);
                if (iOptInt2 == 0) {
                    com.smartdigimkt.o.a.a(com.smartdigimkt.m6.b.p().k(), (d) null, "", strA, false, iOptInt != 0);
                } else {
                    com.smartdigimkt.o.a.a(com.smartdigimkt.m6.b.p().k(), null, "", strA, false, iOptInt != 0, iOptInt2);
                }
            }
            h.a().b(obj, CommonJSBridgeImpUtils.codeToJsonString(0));
        } catch (Throwable unused) {
        }
    }

    public void setCampaignList(List<d> list) {
        this.Z = list;
    }

    public void setDevCloseBtnStatus(int i) {
        this.g0 = i;
    }

    @Override // com.smartdigimkt.s4.b
    public void useCustomClose(boolean z) {
        int i = z ? 2 : 1;
        try {
            com.smartdigimkt.a1.a aVar = this.h0;
            if (aVar != null) {
                aVar.toggleCloseBtn(i);
            }
        } catch (Throwable unused) {
        }
    }

    public c(Context context, String str, String str2) {
        this.e0 = str;
        this.f0 = str2;
        this.Y = new WeakReference<>(context);
    }

    @Override // com.smartdigimkt.expressad.atsignalcommon.bridge.CommonBannerJSBridgeImp, com.smartdigimkt.expressad.atsignalcommon.bridge.IBannerJSBridge
    public void getFileInfo(Object obj, String str) {
        if (TextUtils.isEmpty(str)) {
            CommonJSBridgeImpUtils.callbackExcep(obj, "params is empty");
            return;
        }
        try {
            a(obj, new JSONObject(str));
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.smartdigimkt.expressad.atsignalcommon.bridge.CommonBannerJSBridgeImp, com.smartdigimkt.expressad.atsignalcommon.bridge.IBannerJSBridge
    public void sendImpressions(Object obj, String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                JSONArray jSONArray = new JSONArray(str);
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < jSONArray.length(); i++) {
                    String string = jSONArray.getString(i);
                    for (d dVar : this.Z) {
                        if (dVar.j().equals(string)) {
                            f.a(this.f0, dVar, "banner");
                            arrayList.add(string);
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.smartdigimkt.expressad.atsignalcommon.bridge.CommonBannerJSBridgeImp, com.smartdigimkt.expressad.atsignalcommon.bridge.IBannerJSBridge
    public void toggleCloseBtn(Object obj, String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                int iOptInt = new JSONObject(str).optInt("state");
                com.smartdigimkt.a1.a aVar = this.h0;
                if (aVar != null) {
                    aVar.toggleCloseBtn(iOptInt);
                }
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.smartdigimkt.expressad.atsignalcommon.bridge.CommonBannerJSBridgeImp, com.smartdigimkt.expressad.atsignalcommon.bridge.IBannerJSBridge
    public void triggerCloseBtn(Object obj, String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                String strOptString = new JSONObject(str).optString("state");
                com.smartdigimkt.a1.a aVar = this.h0;
                if (aVar != null) {
                    aVar.triggerCloseBtn(strOptString);
                }
                h.a().b(obj, CommonJSBridgeImpUtils.codeToJsonString(0));
            }
        } catch (Throwable unused) {
            h.a().b(obj, CommonJSBridgeImpUtils.codeToJsonString(-1));
        }
    }

    @Override // com.smartdigimkt.s4.b
    public void unload() {
        close();
    }
}
