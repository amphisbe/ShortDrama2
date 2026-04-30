package com.bytedance.sdk.openadsdk.mediation.adr.gq;

import android.view.View;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class ax {
    public static void gb() {
        com.bytedance.sdk.openadsdk.mediation.adr.gq.gb.ax.gb();
    }

    public static void pFY(final String str, final com.bytedance.sdk.openadsdk.mediation.adr.ax.ax axVar) {
        if (com.bytedance.sdk.openadsdk.mediation.adr.gb.gq.gb.gb(str)) {
            com.bytedance.sdk.openadsdk.mediation.adr.utils.ax.pFY.submit(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.adr.gq.ax.3
                @Override // java.lang.Runnable
                public void run() {
                    if (com.bytedance.sdk.openadsdk.mediation.adr.gb.gq.gb.gb(str)) {
                        ax.gb(str);
                    }
                }
            });
        }
    }

    public static gb gb(String str) {
        return com.bytedance.sdk.openadsdk.mediation.adr.gq.gb.ax.gb(str);
    }

    public static void gb(final String str, final String str2) {
        if (com.bytedance.sdk.openadsdk.mediation.adr.gb.gq.gb.gb(str)) {
            com.bytedance.sdk.openadsdk.mediation.adr.utils.ax.gb.submit(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.adr.gq.ax.1
                @Override // java.lang.Runnable
                public void run() {
                    gb gbVarGb;
                    if (!com.bytedance.sdk.openadsdk.mediation.adr.gb.gq.gb.gb(str) || (gbVarGb = ax.gb(str)) == null) {
                        return;
                    }
                    gbVarGb.gb(str2);
                }
            });
        }
    }

    public static void pFY(final String str, final com.bytedance.sdk.openadsdk.mediation.adr.ax.ax axVar, final View view) {
        if (com.bytedance.sdk.openadsdk.mediation.adr.gb.gq.gb.gb(str)) {
            com.bytedance.sdk.openadsdk.mediation.adr.utils.ax.pFY.submit(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.adr.gq.ax.5
                @Override // java.lang.Runnable
                public void run() {
                    if (com.bytedance.sdk.openadsdk.mediation.adr.gb.gq.gb.gb(str)) {
                        ax.gb(str);
                    }
                }
            });
        }
    }

    public static void gb(final String str, final com.bytedance.sdk.openadsdk.mediation.adr.ax.ax axVar) {
        if (com.bytedance.sdk.openadsdk.mediation.adr.gb.gq.gb.gb(str)) {
            com.bytedance.sdk.openadsdk.mediation.adr.utils.ax.pFY.submit(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.adr.gq.ax.2
                @Override // java.lang.Runnable
                public void run() {
                    gb gbVarGb;
                    if (!com.bytedance.sdk.openadsdk.mediation.adr.gb.gq.gb.gb(str) || (gbVarGb = ax.gb(str)) == null) {
                        return;
                    }
                    gbVarGb.gb(axVar);
                }
            });
        }
    }

    public static void gb(final String str, final com.bytedance.sdk.openadsdk.mediation.adr.ax.ax axVar, final View view) {
        if (com.bytedance.sdk.openadsdk.mediation.adr.gb.gq.gb.gb(str)) {
            com.bytedance.sdk.openadsdk.mediation.adr.utils.ax.pFY.submit(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.adr.gq.ax.4
                @Override // java.lang.Runnable
                public void run() {
                    gb gbVarGb;
                    if (!com.bytedance.sdk.openadsdk.mediation.adr.gb.gq.gb.gb(str) || (gbVarGb = ax.gb(str)) == null) {
                        return;
                    }
                    gbVarGb.gb(view, axVar);
                }
            });
        }
    }
}
