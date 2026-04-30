package com.smartdigimkt.g5;

import android.content.Context;
import android.text.TextUtils;
import com.smartdigimkt.sdk.basead.mraid.MraidBaseWebView;
import com.tapjoy.TJAdUnitConstants;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class h {
    protected static final String d = "MraidJSBridge";
    public static int e = 1500;
    protected Context a;
    protected MraidBaseWebView b;
    private com.smartdigimkt.s4.b c;

    /* JADX WARN: Multi-variable type inference failed */
    public void a(Context context, MraidBaseWebView mraidBaseWebView) {
        this.a = context;
        this.b = mraidBaseWebView;
        try {
            if (context instanceof com.smartdigimkt.s4.b) {
                this.c = (com.smartdigimkt.s4.b) context;
                return;
            }
            if (mraidBaseWebView.getObject() != null && (mraidBaseWebView.getObject() instanceof com.smartdigimkt.s4.b)) {
                this.c = (com.smartdigimkt.s4.b) mraidBaseWebView.getObject();
            }
            if (mraidBaseWebView.getMraidObject() == null || !(mraidBaseWebView.getMraidObject() instanceof com.smartdigimkt.s4.b)) {
                return;
            }
            this.c = (com.smartdigimkt.s4.b) mraidBaseWebView.getMraidObject();
        } catch (Exception unused) {
        }
    }

    public void c(String str) {
        com.smartdigimkt.s4.a.a().b(this.b, "open");
        try {
            String strOptString = new JSONObject(str).optString("url");
            if (this.c == null || TextUtils.isEmpty(strOptString)) {
                return;
            }
            this.c.open(strOptString);
        } catch (Throwable unused) {
        }
    }

    public void b(String str) {
        com.smartdigimkt.s4.a.a().b(this.b, "expand");
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("url");
            String strOptString2 = jSONObject.optString("shouldUseCustomClose");
            if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2) && this.c != null) {
                this.c.expand(strOptString, strOptString2.toLowerCase().equals("true"));
            }
        } catch (Throwable unused) {
        }
    }

    public void d(String str) {
        String str2;
        com.smartdigimkt.s4.a.a().b(this.b, MRAIDPresenter.SET_ORIENTATION_PROPERTIES);
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("allowOrientationChange");
            String strOptString2 = jSONObject.optString("forceOrientation");
            if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2) && this.c != null) {
                strOptString.toLowerCase().equals("true");
                String lowerCase = strOptString2.toLowerCase();
                int iHashCode = lowerCase.hashCode();
                if (iHashCode != 729267099) {
                    if (iHashCode == 1430647483) {
                        str2 = TJAdUnitConstants.String.LANDSCAPE;
                    } else {
                        return;
                    }
                } else {
                    str2 = TJAdUnitConstants.String.PORTRAIT;
                }
                lowerCase.equals(str2);
            }
        } catch (Throwable unused) {
        }
    }

    public void e(String str) {
        com.smartdigimkt.s4.a.a().b(this.b, "unload");
        try {
            com.smartdigimkt.s4.b bVar = this.c;
            if (bVar != null) {
                bVar.unload();
            }
        } catch (Throwable unused) {
        }
    }

    public void f(String str) {
        com.smartdigimkt.s4.a.a().b(this.b, "useCustomClose");
        try {
            String strOptString = new JSONObject(str).optString("shouldUseCustomClose");
            if (!TextUtils.isEmpty(strOptString) && this.c != null) {
                this.c.useCustomClose(strOptString.toLowerCase().equals("true"));
            }
        } catch (Throwable unused) {
        }
    }

    public void a(String str) {
        com.smartdigimkt.s4.a.a().b(this.b, "close");
        try {
            com.smartdigimkt.s4.b bVar = this.c;
            if (bVar != null) {
                bVar.close();
            }
        } catch (Throwable unused) {
        }
    }
}
