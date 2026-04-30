package com.bytedance.sdk.component.adexpress.gb.pFY;

import com.safedk.android.internal.partials.PangleNetworkBridge;
import com.smartdigimkt.b0.a;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class Ofk {
    private static com.bytedance.sdk.component.adexpress.gb.ax.gb gb;

    public static void gb() {
        FileInputStream fileInputStream = null;
        try {
            try {
                File file = new File(jK.Ofk(), "temp_pkg_info.json");
                long length = file.length();
                Long lValueOf = Long.valueOf(length);
                if (length > 0 && file.exists() && file.isFile()) {
                    byte[] bArr = new byte[lValueOf.intValue()];
                    FileInputStream fileInputStream2 = new FileInputStream(file);
                    try {
                        fileInputStream2.read(bArr);
                        com.bytedance.sdk.component.adexpress.gb.ax.gb gbVarGb = com.bytedance.sdk.component.adexpress.gb.ax.gb.gb(PangleNetworkBridge.jsonObjectInit(new String(bArr, a.R1)));
                        if (gbVarGb != null) {
                            gb = gbVarGb;
                            gb.ax();
                        }
                        fileInputStream = fileInputStream2;
                    } catch (Throwable unused) {
                        fileInputStream = fileInputStream2;
                        if (fileInputStream != null) {
                            fileInputStream.close();
                            return;
                        }
                        return;
                    }
                }
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
            } catch (Throwable unused2) {
            }
        } catch (IOException unused3) {
        }
    }

    public static synchronized com.bytedance.sdk.component.adexpress.gb.ax.gb pFY() {
        return gb;
    }

    public static boolean pFY(com.bytedance.sdk.component.adexpress.gb.ax.gb gbVar) {
        return ax.ax(pFY(), gbVar);
    }

    public static void ax() {
        ax.gb(jK.Ofk(), pFY(), "temp_pkg_info.json");
    }

    public static void gq() {
        ax.pFY(jK.Ofk(), pFY(), "temp_pkg_info.json");
        gb = null;
    }

    public static synchronized void gb(com.bytedance.sdk.component.adexpress.gb.ax.gb gbVar) {
        if (gbVar != null) {
            if (gbVar.Ofk()) {
                gb = gbVar;
            }
        }
    }

    public static boolean gb(String str) {
        return ax.gb(pFY(), str);
    }
}
