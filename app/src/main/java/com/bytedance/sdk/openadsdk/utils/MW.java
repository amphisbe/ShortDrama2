package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import com.bytedance.sdk.openadsdk.AdSlot;
import java.io.File;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.Thread;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class MW implements Thread.UncaughtExceptionHandler {
    public static volatile boolean gb;
    private String ax;
    private final Thread.UncaughtExceptionHandler pFY = Thread.getDefaultUncaughtExceptionHandler();

    public static MW gb() {
        return new MW();
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        gb = true;
        com.bytedance.sdk.component.Ofk.id.sCrashHappened = true;
        com.bytedance.sdk.component.Ofk.ax.gq.ax = true;
        boolean zContains = false;
        com.bytedance.sdk.component.Ofk.cHk.gb(false);
        try {
            StringWriter stringWriter = new StringWriter();
            th.printStackTrace(new PrintWriter(stringWriter));
            String string = stringWriter.toString();
            if (string != null) {
                zContains = string.contains(AdSlot.class.getPackage().getName());
            }
        } catch (Throwable unused) {
        }
        if (zContains) {
            gb(thread, th);
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.pFY;
        if (uncaughtExceptionHandler == null || uncaughtExceptionHandler == this) {
            return;
        }
        uncaughtExceptionHandler.uncaughtException(thread, th);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void gb(java.lang.Thread r12, java.lang.Throwable r13) {
        /*
            Method dump skipped, instruction units count: 246
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.utils.MW.gb(java.lang.Thread, java.lang.Throwable):void");
    }

    private MW() {
        Thread.setDefaultUncaughtExceptionHandler(this);
        pFY();
    }

    private void ax() {
        try {
            com.bytedance.sdk.openadsdk.component.Czi.gb.gb(com.bytedance.sdk.openadsdk.core.ZMn.gb());
        } catch (Throwable unused) {
        }
        try {
            com.bytedance.sdk.openadsdk.component.reward.Db.gb(com.bytedance.sdk.openadsdk.core.ZMn.gb()).gb();
        } catch (Throwable unused2) {
        }
        try {
            com.bytedance.sdk.openadsdk.component.reward.jK.gb(com.bytedance.sdk.openadsdk.core.ZMn.gb()).gb();
        } catch (Throwable unused3) {
        }
        try {
            com.bytedance.sdk.openadsdk.core.settings.Db.Bt().gb();
        } catch (Throwable unused4) {
        }
        try {
            com.bytedance.sdk.component.adexpress.gb.pFY.pFY.pFY();
        } catch (Throwable unused5) {
        }
    }

    private void pFY() {
        Context contextGb = com.bytedance.sdk.openadsdk.core.ZMn.gb();
        if (contextGb != null) {
            try {
                File file = new File(contextGb.getFilesDir(), "TTCache");
                file.mkdirs();
                this.ax = file.getPath();
            } catch (Throwable unused) {
            }
        }
    }
}
