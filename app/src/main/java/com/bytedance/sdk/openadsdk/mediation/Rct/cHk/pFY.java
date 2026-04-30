package com.bytedance.sdk.openadsdk.mediation.Rct.cHk;

import android.app.Application;
import android.os.SystemClock;
import com.bytedance.sdk.openadsdk.api.PAGMUserInfoForSegment;
import com.bytedance.sdk.openadsdk.mediation.Is.ax;
import com.bytedance.sdk.openadsdk.mediation.Is.cHk;
import com.bytedance.sdk.openadsdk.mediation.Is.fw;
import com.bytedance.sdk.openadsdk.mediation.Is.lK;
import com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK;
import com.bytedance.sdk.openadsdk.mediation.gq.gb;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class pFY {
    private static long ax;
    private static long gb;
    private static cHk gq;
    private static long pFY;

    public static void gb() {
        jK.gq(PAGMUserInfoForSegment.TAG, "pagm_init v2.............");
        gb = SystemClock.elapsedRealtime();
        lK.gb();
        fw.gb();
        ax.gb().ax();
        pFY = SystemClock.elapsedRealtime();
        ax();
        com.bytedance.sdk.openadsdk.mediation.Rct.jK.pFY.gb().pFY();
        com.bytedance.sdk.openadsdk.mediation.Rct.jK.pFY.gb().gb(0);
        jK();
        com.bytedance.sdk.openadsdk.mediation.gq.pFY.ax.gb();
        gq();
    }

    private static void ax() {
        com.bytedance.sdk.openadsdk.mediation.Ofk.pFY.pFY.pFY();
        com.bytedance.sdk.openadsdk.mediation.Ofk.pFY.gb();
        com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb();
        com.bytedance.sdk.openadsdk.mediation.Ofk.pFY.pFY.ax();
        com.bytedance.sdk.openadsdk.mediation.jK.gb.gb.gb();
    }

    private static void gq() {
        if (!com.bytedance.sdk.openadsdk.mediation.Rct.LQ.cHk.pFY()) {
            jK.gb(PAGMUserInfoForSegment.TAG, "-------------delayed report sdk_init");
            com.bytedance.sdk.openadsdk.mediation.Rct.LQ.cHk.gb();
        } else {
            jK.gb(PAGMUserInfoForSegment.TAG, "------------ normal report to sdk_init");
            com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb(-1L);
        }
    }

    private static void jK() {
        Application applicationGb = gb.C0339gb.gb();
        if (applicationGb == null) {
            return;
        }
        cHk chk = gq;
        if (chk != null) {
            chk.gb(applicationGb);
        }
        cHk chk2 = new cHk();
        gq = chk2;
        chk2.gb(applicationGb, new cHk.gb() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.cHk.pFY.1
            @Override // com.bytedance.sdk.openadsdk.mediation.Is.cHk.gb
            public void gb() {
                jK.gb(PAGMUserInfoForSegment.TAG, "--==-- AppStateListener on foreground");
                long unused = pFY.ax = SystemClock.elapsedRealtime();
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.Is.cHk.gb
            public void pFY() {
                jK.gb(PAGMUserInfoForSegment.TAG, "--==-- AppStateListener on background");
                com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.pFY(SystemClock.elapsedRealtime() - pFY.ax);
                com.bytedance.sdk.openadsdk.mediation.Ofk.pFY.pFY.ax();
            }
        });
    }

    public static void gb(int i, long j) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j2 = gb;
        long j3 = jElapsedRealtime - j2;
        long j4 = pFY - j2;
        if (!com.bytedance.sdk.openadsdk.mediation.Rct.LQ.cHk.pFY()) {
            jK.gb(PAGMUserInfoForSegment.TAG, "------ == ---- Report sdk_init_end");
            com.bytedance.sdk.openadsdk.mediation.Rct.LQ.cHk.gb(j3, i, j4, j, 0L);
        } else {
            jK.gb(PAGMUserInfoForSegment.TAG, "------------ normal report to sdk_init_end");
            com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb(j3, i, -1L, j4, j, 0L);
        }
    }
}
