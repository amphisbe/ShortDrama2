package com.smartdigimkt.expressad.atsignalcommon.mraid;

import android.content.Context;
import android.text.TextUtils;
import com.smartdigimkt.expressad.atsignalcommon.windvane.WindVaneWebView;
import com.smartdigimkt.n.b;
import com.smartdigimkt.s4.a;
import com.tapjoy.TJAdUnitConstants;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class MraidSignalCommunication extends BaseMraidSignalCommunication {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final /* synthetic */ int f29279IL1Iii = 0;
    protected static final String o = "MraidSignalCommunication";
    private IMraidSignalCommunication n;

    public void close(Object obj, String str) {
        if (obj instanceof b) {
            a.a().b(((b) obj).a, "close");
        }
        try {
            IMraidSignalCommunication iMraidSignalCommunication = this.n;
            if (iMraidSignalCommunication != null) {
                iMraidSignalCommunication.close();
            }
        } catch (Throwable unused) {
        }
    }

    public void expand(Object obj, String str) {
        if (obj instanceof b) {
            a.a().b(((b) obj).a, "expand");
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("url");
            String strOptString2 = jSONObject.optString("shouldUseCustomClose");
            if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2) || this.n == null) {
                return;
            }
            this.n.expand(strOptString, strOptString2.toLowerCase().equals("true"));
        } catch (Throwable unused) {
        }
    }

    @Override // com.smartdigimkt.expressad.atsignalcommon.mraid.BaseMraidSignalCommunication
    public void open(Object obj, String str) {
        WindVaneWebView windVaneWebView;
        if (obj instanceof b) {
            b bVar = (b) obj;
            windVaneWebView = bVar.a;
            a.a().b(bVar.a, "open");
        } else {
            windVaneWebView = null;
        }
        try {
            String strOptString = new JSONObject(str).optString("url");
            if (this.n == null || TextUtils.isEmpty(strOptString)) {
                return;
            }
            if (windVaneWebView == null || System.currentTimeMillis() - windVaneWebView.lastTouchTime <= com.smartdigimkt.r.a.e || !com.smartdigimkt.r.a.a(this.n.getMraidCampaign(), windVaneWebView.getUrl(), com.smartdigimkt.r.a.c)) {
                this.n.open(strOptString);
            }
        } catch (Throwable unused) {
        }
    }

    public void setOrientationProperties(Object obj, String str) {
        String str2;
        if (obj instanceof b) {
            a.a().b(((b) obj).a, MRAIDPresenter.SET_ORIENTATION_PROPERTIES);
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("allowOrientationChange");
            String strOptString2 = jSONObject.optString("forceOrientation");
            if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2) || this.n == null) {
                return;
            }
            strOptString.toLowerCase().equals("true");
            String lowerCase = strOptString2.toLowerCase();
            int iHashCode = lowerCase.hashCode();
            if (iHashCode == 729267099) {
                str2 = TJAdUnitConstants.String.PORTRAIT;
            } else if (iHashCode != 1430647483) {
                return;
            } else {
                str2 = TJAdUnitConstants.String.LANDSCAPE;
            }
            lowerCase.equals(str2);
        } catch (Throwable unused) {
        }
    }

    public void unload(Object obj, String str) {
        if (obj instanceof b) {
            a.a().b(((b) obj).a, "unload");
        }
        try {
            IMraidSignalCommunication iMraidSignalCommunication = this.n;
            if (iMraidSignalCommunication != null) {
                iMraidSignalCommunication.unload();
            }
        } catch (Throwable unused) {
        }
    }

    public void useCustomClose(Object obj, String str) {
        if (obj instanceof b) {
            a.a().b(((b) obj).a, "useCustomClose");
        }
        try {
            String strOptString = new JSONObject(str).optString("shouldUseCustomClose");
            if (TextUtils.isEmpty(strOptString) || this.n == null) {
                return;
            }
            this.n.useCustomClose(strOptString.toLowerCase().equals("true"));
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.smartdigimkt.expressad.atsignalcommon.mraid.BaseMraidSignalCommunication, com.smartdigimkt.n.j
    public void initialize(Context context, WindVaneWebView windVaneWebView) {
        super.initialize(context, windVaneWebView);
        try {
            if (context instanceof IMraidSignalCommunication) {
                this.n = (IMraidSignalCommunication) context;
                return;
            }
            if (windVaneWebView.getObject() != null && (windVaneWebView.getObject() instanceof IMraidSignalCommunication)) {
                this.n = (IMraidSignalCommunication) windVaneWebView.getObject();
            }
            if (windVaneWebView.getMraidObject() != null && (windVaneWebView.getMraidObject() instanceof IMraidSignalCommunication)) {
                this.n = (IMraidSignalCommunication) windVaneWebView.getMraidObject();
            }
        } catch (Exception e) {
            if (com.smartdigimkt.b.b.a) {
                e.printStackTrace();
            }
        }
    }
}
