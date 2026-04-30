package com.bytedance.sdk.openadsdk.ED;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class jK implements gq {
    Handler gb = null;
    private gq pFY;

    private Context Ofk() {
        try {
            Method method = Class.forName("android.app.ActivityThread").getMethod("currentActivityThread", null);
            method.setAccessible(true);
            Object objInvoke = method.invoke(null, null);
            return (Application) objInvoke.getClass().getMethod("getApplication", null).invoke(objInvoke, null);
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.ED.gq
    public ExecutorService gb() {
        gq gqVar = this.pFY;
        return (gqVar == null || gqVar.gb() == null) ? Executors.newCachedThreadPool() : this.pFY.gb();
    }

    @Override // com.bytedance.sdk.openadsdk.ED.gq
    public Map<String, String> Czi() {
        gq gqVar = this.pFY;
        return (gqVar == null || gqVar.Czi() == null) ? new HashMap() : this.pFY.Czi();
    }

    @Override // com.bytedance.sdk.openadsdk.ED.gq
    public String ax() {
        gq gqVar = this.pFY;
        return (gqVar == null || TextUtils.isEmpty(gqVar.ax())) ? AbstractJsonLexerKt.NULL : this.pFY.ax();
    }

    @Override // com.bytedance.sdk.openadsdk.ED.gq
    public JSONObject cHk() {
        gq gqVar = this.pFY;
        if (gqVar != null) {
            return gqVar.cHk();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.ED.gq
    public Handler gq() {
        gq gqVar = this.pFY;
        if (gqVar != null && gqVar.Czi() != null) {
            return this.pFY.gq();
        }
        Handler handler = new Handler(gb("pag_strategy", -1).getLooper());
        this.gb = handler;
        return handler;
    }

    @Override // com.bytedance.sdk.openadsdk.ED.gq
    public String jK() {
        gq gqVar = this.pFY;
        if (gqVar != null) {
            return gqVar.jK();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.ED.gq
    public Context pFY() {
        gq gqVar = this.pFY;
        return (gqVar == null || gqVar.pFY() == null) ? Ofk() : this.pFY.pFY();
    }

    public jK(gq gqVar) {
        this.pFY = gqVar;
    }

    @Override // com.bytedance.sdk.openadsdk.ED.gq
    public JSONObject gb(JSONObject jSONObject) {
        gq gqVar = this.pFY;
        return gqVar != null ? gqVar.gb(jSONObject) : jSONObject;
    }

    @Override // com.bytedance.sdk.openadsdk.ED.gq
    public HandlerThread gb(String str, int i) {
        HandlerThread handlerThreadGb;
        gq gqVar = this.pFY;
        if (gqVar != null && (handlerThreadGb = gqVar.gb(str, i)) != null) {
            return handlerThreadGb;
        }
        HandlerThread handlerThread = new HandlerThread("pag_strategy", -1);
        handlerThread.start();
        return handlerThread;
    }
}
