package com.smartdigimkt.g6;

import com.smartdigimkt.m6.a;
import com.smartdigimkt.sdk.basead.webtemplet.WTWebView;
import com.smartdigimkt.sdk.basead.webtemplet.adformat.WTCommonJSBridgePlugin;
import com.smartdigimkt.sdk.basead.webtemplet.adformat.intestitial.WTScreenJSBridgePlugin;
import com.smartdigimkt.sdk.basead.webtemplet.adformat.splash.WTSplashJSBridgePlugin;
import java.util.HashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class f {
    private static HashMap<String, Class> c = new HashMap<>();
    private Object a;
    private WTWebView b;

    public void a(Object obj) {
        this.a = obj;
    }

    private Object a(String str, WTWebView wTWebView) {
        Class cls = c.get(str);
        if (cls == null) {
            return null;
        }
        try {
            if (!d.class.isAssignableFrom(cls)) {
                return null;
            }
            d dVar = (d) cls.newInstance();
            dVar.initialize(wTWebView);
            return dVar;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void b(String str) {
        if (c == null) {
            c = new HashMap<>();
        }
        c.remove(str);
    }

    public f(WTWebView wTWebView) {
        this.b = wTWebView;
        a();
    }

    public void a(String str, Class cls) {
        if (c == null) {
            c = new HashMap<>();
        }
        c.put(str, cls);
    }

    public Object a(String str) {
        if (c == null) {
            c = new HashMap<>();
        }
        return a(str, this.b);
    }

    public void a() {
        try {
            a("common", WTCommonJSBridgePlugin.class);
            a("splash", WTSplashJSBridgePlugin.class);
            a(a.r.r, WTScreenJSBridgePlugin.class);
            a("reward", WTScreenJSBridgePlugin.class);
        } catch (ClassNotFoundException unused) {
        }
    }
}
