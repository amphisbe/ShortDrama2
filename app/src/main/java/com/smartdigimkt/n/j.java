package com.smartdigimkt.n;

import android.content.Context;
import com.smartdigimkt.expressad.atsignalcommon.windvane.WindVaneWebView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class j {
    protected Context c;
    protected Object d;
    protected WindVaneWebView e;

    public void initialize(Context context, WindVaneWebView windVaneWebView) {
        this.c = context;
        this.e = windVaneWebView;
    }

    public void initialize(Object obj, WindVaneWebView windVaneWebView) {
        this.d = obj;
        this.e = windVaneWebView;
    }
}
