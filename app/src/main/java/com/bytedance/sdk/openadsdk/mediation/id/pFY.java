package com.bytedance.sdk.openadsdk.mediation.id;

import android.app.Application;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.bytedance.sdk.openadsdk.api.PAGMUserInfoForSegment;
import com.bytedance.sdk.openadsdk.mediation.Is.YM;
import com.bytedance.sdk.openadsdk.mediation.Is.cHk;
import com.bytedance.sdk.openadsdk.mediation.Is.fw;
import com.bytedance.sdk.openadsdk.mediation.Is.lK;
import com.bytedance.sdk.openadsdk.mediation.gq.gb;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class pFY {
    private static long ax;
    private static cHk cHk;
    public static volatile boolean gb;
    private static boolean gq;
    private static long jK;
    private static long pFY;

    public static void jK() {
        gb = true;
    }

    public static boolean pFY() {
        return gq;
    }

    public static long ax() {
        return ax;
    }

    public static void gq() {
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq("PAGMediationSDK_SDK_Init", "msdk_init v1.............");
        gq = true;
        pFY = SystemClock.elapsedRealtime();
        lK.gb();
        fw.gb();
        com.bytedance.sdk.openadsdk.mediation.Is.ax.gb().ax();
        ax = SystemClock.elapsedRealtime();
        LQ();
        Czi();
        com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().pFY(true);
        Is();
        id();
        Ofk();
        Rct();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void pFY(StackTraceElement[] stackTraceElementArr) {
        if (com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().HzY()) {
            Map<String, String> mapJnv = com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().jnv();
            com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb((com.bytedance.sdk.openadsdk.mediation.ax.ax) null, (com.bytedance.sdk.openadsdk.mediation.pFY.ax) null, YM.gb(stackTraceElementArr), 1);
            com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb(YM.gb(mapJnv));
        }
    }

    private static void Czi() {
        com.bytedance.sdk.openadsdk.mediation.Ofk.pFY.pFY.pFY();
        com.bytedance.sdk.openadsdk.mediation.Ofk.pFY.gb();
        com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb();
        com.bytedance.sdk.openadsdk.mediation.Ofk.pFY.pFY.ax();
        com.bytedance.sdk.openadsdk.mediation.jK.gb.gb.gb();
    }

    private static void Is() {
        com.bytedance.sdk.openadsdk.mediation.gq.Is.ax.gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.ax()).gb(0);
    }

    private static void LQ() {
        try {
            com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().gb(true);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, "InitHelper-->initSetting->loadData Exception=" + th.toString());
        }
    }

    private static void Ofk() {
        if (!ax.pFY()) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, "-------------delayed report sdk_init");
            ax.gb();
        } else {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, "------------ normal report to sdk_init");
            com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb(-1L);
        }
    }

    private static void Rct() {
        final StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        if (com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().Lb()) {
            pFY(stackTrace);
        } else {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.id.pFY.2
                @Override // java.lang.Runnable
                public void run() {
                    pFY.pFY(stackTrace);
                }
            }, 2000L);
        }
    }

    public static long gb() {
        return pFY;
    }

    private static void id() {
        Application applicationGb = gb.C0339gb.gb();
        if (applicationGb == null) {
            return;
        }
        cHk chk = cHk;
        if (chk != null) {
            chk.gb(applicationGb);
        }
        cHk chk2 = new cHk();
        cHk = chk2;
        chk2.gb(applicationGb, new cHk.gb() { // from class: com.bytedance.sdk.openadsdk.mediation.id.pFY.1
            @Override // com.bytedance.sdk.openadsdk.mediation.Is.cHk.gb
            public void gb() {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, "--==-- AppStateListener on foreground");
                long unused = pFY.jK = SystemClock.elapsedRealtime();
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.Is.cHk.gb
            public void pFY() {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, "--==-- AppStateListener on background");
                com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.pFY(SystemClock.elapsedRealtime() - pFY.jK);
                com.bytedance.sdk.openadsdk.mediation.Ofk.pFY.pFY.ax();
            }
        });
    }
}
