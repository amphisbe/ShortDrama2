package com.bytedance.sdk.openadsdk.mediation.Is;

import android.content.Context;
import java.io.File;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.Thread;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class lK implements Thread.UncaughtExceptionHandler {
    private Thread.UncaughtExceptionHandler gb = Thread.getDefaultUncaughtExceptionHandler();
    private String pFY;

    public static lK gb() {
        return new lK();
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        boolean zContains = false;
        try {
            StringWriter stringWriter = new StringWriter();
            th.printStackTrace(new PrintWriter(stringWriter));
            String string = stringWriter.toString();
            if (string != null) {
                zContains = string.contains("com.bytedance.sdk.openadsdk.mediation");
            }
        } catch (Throwable unused) {
        }
        if (zContains) {
            gb(thread, th);
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.gb;
        if (uncaughtExceptionHandler == null || uncaughtExceptionHandler == this) {
            return;
        }
        uncaughtExceptionHandler.uncaughtException(thread, th);
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x0109 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x011a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void gb(java.lang.Thread r14, java.lang.Throwable r15) {
        /*
            Method dump skipped, instruction units count: 301
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.mediation.Is.lK.gb(java.lang.Thread, java.lang.Throwable):void");
    }

    private lK() {
        Thread.setDefaultUncaughtExceptionHandler(this);
        pFY();
    }

    private void ax() {
        try {
            com.bytedance.sdk.openadsdk.mediation.gq.Is.gq.Db().ax();
            com.bytedance.sdk.openadsdk.mediation.gq.Is.gq.ax().ax();
            com.bytedance.sdk.openadsdk.mediation.gq.Is.gq.LQ().ax();
            com.bytedance.sdk.openadsdk.mediation.gq.Is.gq.Is().ax();
            com.bytedance.sdk.openadsdk.mediation.gq.Is.gq.Rct().ax();
            com.bytedance.sdk.openadsdk.mediation.gq.Is.gq.pn().ax();
        } catch (Throwable unused) {
        }
    }

    private void pFY() {
        Context contextGb = com.bytedance.sdk.openadsdk.mediation.gq.gb.gb();
        if (contextGb != null) {
            try {
                File file = new File(contextGb.getFilesDir(), "TTCache");
                file.mkdirs();
                this.pFY = file.getPath();
            } catch (Throwable unused) {
            }
        }
    }
}
