package com.bytedance.sdk.openadsdk;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import com.bytedance.sdk.openadsdk.ZMn.pFY;
import com.bytedance.sdk.openadsdk.ZMn.pFY.gb;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class BusMonitorDependWrapper implements pFY {
    private pFY gb;
    private Handler pFY;

    public static Context getReflectContext() {
        try {
            Method method = Class.forName("android.app.ActivityThread").getMethod("currentActivityThread", null);
            method.setAccessible(true);
            Object objInvoke = method.invoke(null, null);
            return (Application) objInvoke.getClass().getMethod("getApplication", null).invoke(objInvoke, null);
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.ZMn.pFY
    public Context getContext() {
        pFY pfy = this.gb;
        return (pfy == null || pfy.getContext() == null) ? getReflectContext() : this.gb.getContext();
    }

    @Override // com.bytedance.sdk.openadsdk.ZMn.pFY
    public Handler getHandler() {
        pFY pfy = this.gb;
        if (pfy != null && pfy.getHandler() != null) {
            return this.gb.getHandler();
        }
        if (this.pFY == null) {
            this.pFY = new Handler(getSafeHandlerThread("pag_monitor", 0).getLooper());
        }
        return this.pFY;
    }

    @Override // com.bytedance.sdk.openadsdk.ZMn.pFY
    public int getOnceLogCount() {
        pFY pfy = this.gb;
        if (pfy != null) {
            return pfy.getOnceLogCount();
        }
        return 20;
    }

    @Override // com.bytedance.sdk.openadsdk.ZMn.pFY
    public int getOnceLogInterval() {
        pFY pfy = this.gb;
        if (pfy != null) {
            return pfy.getOnceLogInterval();
        }
        return 1000;
    }

    @Override // com.bytedance.sdk.openadsdk.ZMn.pFY
    public HandlerThread getSafeHandlerThread(String str, int i) {
        HandlerThread safeHandlerThread;
        pFY pfy = this.gb;
        if (pfy != null && (safeHandlerThread = pfy.getSafeHandlerThread(str, i)) != null) {
            return safeHandlerThread;
        }
        HandlerThread handlerThread = new HandlerThread("pag_monitor");
        handlerThread.start();
        return handlerThread;
    }

    @Override // com.bytedance.sdk.openadsdk.ZMn.pFY
    public int getUploadIntervalTime() {
        int uploadIntervalTime;
        pFY pfy = this.gb;
        if (pfy == null || (uploadIntervalTime = pfy.getUploadIntervalTime()) < 1800000) {
            return 1800000;
        }
        return uploadIntervalTime;
    }

    @Override // com.bytedance.sdk.openadsdk.ZMn.pFY
    public boolean isMonitorOpen() {
        pFY pfy = this.gb;
        if (pfy != null) {
            return pfy.isMonitorOpen();
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.ZMn.pFY
    public void onMonitorUpload(List<gb> list) {
        pFY pfy = this.gb;
        if (pfy != null) {
            pfy.onMonitorUpload(list);
        }
    }

    public BusMonitorDependWrapper(pFY pfy) {
        this.gb = pfy;
    }
}
