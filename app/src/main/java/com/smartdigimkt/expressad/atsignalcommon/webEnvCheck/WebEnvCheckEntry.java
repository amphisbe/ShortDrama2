package com.smartdigimkt.expressad.atsignalcommon.webEnvCheck;

import android.content.Context;
import com.smartdigimkt.expressad.atsignalcommon.windvane.WindVaneWebView;
import com.smartdigimkt.p1.a;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class WebEnvCheckEntry {
    public void check(Context context) {
        try {
            new WindVaneWebView(context).loadDataWithBaseURL(null, "<html><script>" + a.b().c() + "</script></html>", "text/html", com.smartdigimkt.b0.a.R1, null);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
