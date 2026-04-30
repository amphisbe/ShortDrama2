package com.smartdigimkt.n;

import android.content.Context;
import com.smartdigimkt.expressad.atsignalcommon.bridge.BannerJSPlugin;
import com.smartdigimkt.expressad.atsignalcommon.mraid.MraidSignalCommunication;
import com.smartdigimkt.expressad.atsignalcommon.webEnvCheck.WebGLCheckSignal;
import com.smartdigimkt.expressad.atsignalcommon.windvane.WindVaneWebView;
import com.smartdigimkt.expressad.splash.js.SplashJs;
import com.smartdigimkt.expressad.video.signal.communication.RewardJs;
import com.smartdigimkt.expressad.video.signal.communication.VideoBridge;
import java.util.HashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class g {
    private static HashMap<String, Class> d = new HashMap<>();
    private Context a;
    private Object b;
    private WindVaneWebView c;

    public void a(Context context) {
        this.a = context;
    }

    public void a(Object obj) {
        this.b = obj;
    }

    public void b(String str) {
        if (d == null) {
            d = new HashMap<>();
        }
        d.remove(str);
    }

    public g(Context context, WindVaneWebView windVaneWebView) {
        this.a = context;
        this.c = windVaneWebView;
        a();
    }

    private Object a(String str, WindVaneWebView windVaneWebView, Context context) {
        Class cls = d.get(str);
        if (cls == null) {
            return null;
        }
        try {
            if (!j.class.isAssignableFrom(cls)) {
                return null;
            }
            j jVar = (j) cls.newInstance();
            jVar.initialize(context, windVaneWebView);
            jVar.initialize(this.b, windVaneWebView);
            return jVar;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void a(Class cls) {
        if (d == null) {
            d = new HashMap<>();
        }
        d.put(cls.getSimpleName(), cls);
    }

    public void a(String str, Class cls) {
        if (d == null) {
            d = new HashMap<>();
        }
        d.put(str, cls);
    }

    public Object a(String str) {
        if (d == null) {
            d = new HashMap<>();
        }
        return a(str, this.c, this.a);
    }

    public void a() {
        try {
            int i = BannerJSPlugin.f29278IL1Iii;
            a(BannerJSPlugin.class);
        } catch (ClassNotFoundException unused) {
        }
        try {
            int i2 = RewardJs.f29293IL1Iii;
            a(RewardJs.class);
        } catch (ClassNotFoundException unused2) {
        }
        try {
            int i3 = VideoBridge.f29294IL1Iii;
            a(VideoBridge.class);
        } catch (ClassNotFoundException unused3) {
        }
        try {
            int i4 = MraidSignalCommunication.f29279IL1Iii;
            a(com.smartdigimkt.h.b.e, MraidSignalCommunication.class);
        } catch (ClassNotFoundException unused4) {
        }
        try {
            int i5 = SplashJs.f29283IL1Iii;
            a(SplashJs.class);
        } catch (ClassNotFoundException unused5) {
        }
        try {
            int i6 = WebGLCheckSignal.f29280IL1Iii;
            a(com.smartdigimkt.h.b.h, WebGLCheckSignal.class);
        } catch (ClassNotFoundException unused6) {
        }
    }
}
