package com.smartdigimkt.expressad.atsignalcommon.mraid;

import android.content.Context;
import android.text.TextUtils;
import com.smartdigimkt.expressad.atsignalcommon.windvane.AbsFeedBackForH5;
import com.smartdigimkt.expressad.atsignalcommon.windvane.WindVaneWebView;
import com.smartdigimkt.n.b;
import com.smartdigimkt.s4.a;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class BaseMraidSignalCommunication extends AbsFeedBackForH5 {
    private IMraidSignalCommunication m;

    public void open(Object obj, String str) {
        WindVaneWebView windVaneWebView;
        if (obj instanceof b) {
            windVaneWebView = ((b) obj).a;
            a.a().b(windVaneWebView, "open");
        } else {
            windVaneWebView = null;
        }
        try {
            String strOptString = new JSONObject(str).optString("url");
            if (this.m == null || TextUtils.isEmpty(strOptString)) {
                return;
            }
            if (windVaneWebView == null || System.currentTimeMillis() - windVaneWebView.lastTouchTime <= com.smartdigimkt.r.a.e || !com.smartdigimkt.r.a.a(this.m.getMraidCampaign(), windVaneWebView.getUrl(), com.smartdigimkt.r.a.c)) {
                this.m.open(strOptString);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.smartdigimkt.n.j
    public void initialize(Context context, WindVaneWebView windVaneWebView) {
        super.initialize(context, windVaneWebView);
        try {
            if (context instanceof IMraidSignalCommunication) {
                this.m = (IMraidSignalCommunication) context;
                return;
            }
            if (windVaneWebView.getObject() != null && (windVaneWebView.getObject() instanceof IMraidSignalCommunication)) {
                this.m = (IMraidSignalCommunication) windVaneWebView.getObject();
            }
            if (windVaneWebView.getMraidObject() != null && (windVaneWebView.getMraidObject() instanceof IMraidSignalCommunication)) {
                this.m = (IMraidSignalCommunication) windVaneWebView.getMraidObject();
            }
        } catch (Exception e) {
            if (com.smartdigimkt.b.b.a) {
                e.printStackTrace();
            }
        }
    }
}
