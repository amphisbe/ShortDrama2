package com.bytedance.sdk.openadsdk.core.id;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.model.oD;
import com.bytedance.sdk.openadsdk.utils.UF;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.json.JSONArray;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class pn {
    /* JADX INFO: Access modifiers changed from: private */
    public static void ax(JSONArray jSONArray, String str) {
        if (jSONArray == null || jSONArray.length() <= 0) {
            return;
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            String strOptString = jSONArray.optString(i);
            if (!TextUtils.isEmpty(strOptString)) {
                String strGb = com.bytedance.sdk.openadsdk.core.Is.ax.gb(strOptString, str);
                File fileGb = gb(strGb);
                if (fileGb != null && fileGb.exists() && fileGb.length() > 0) {
                    return;
                } else {
                    ax(strGb);
                }
            }
        }
    }

    public static void gb(final com.bytedance.sdk.openadsdk.core.model.bwT bwt) {
        UF.pFY(new com.bytedance.sdk.component.Ofk.Ofk("preloadStaticRes") { // from class: com.bytedance.sdk.openadsdk.core.id.pn.1
            @Override // java.lang.Runnable
            public void run() {
                oD oDVarXw;
                oD.gb gbVarCHk;
                com.bytedance.sdk.openadsdk.core.model.bwT bwt2 = bwt;
                if (bwt2 == null || (oDVarXw = bwt2.xw()) == null || (gbVarCHk = oDVarXw.cHk()) == null) {
                    return;
                }
                String strKj = com.bytedance.sdk.openadsdk.core.settings.Db.Bt().Kj();
                pn.gb(bwt, gbVarCHk.gb(), strKj);
                pn.ax(gbVarCHk.pFY(), strKj);
                pn.gq(gbVarCHk.ax(), strKj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void gq(JSONArray jSONArray, String str) {
        if (jSONArray == null || jSONArray.length() <= 0) {
            return;
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            String strOptString = jSONArray.optString(i);
            if (!TextUtils.isEmpty(strOptString)) {
                String strGb = com.bytedance.sdk.openadsdk.core.Is.ax.gb(strOptString, str);
                File fileGb = gb(strGb);
                if (fileGb != null && fileGb.exists() && fileGb.length() > 0) {
                    return;
                } else {
                    ax(strGb);
                }
            }
        }
    }

    public static boolean pFY(com.bytedance.sdk.openadsdk.core.model.bwT bwt) {
        oD oDVarXw;
        return (bwt == null || (oDVarXw = bwt.xw()) == null || oDVarXw.cHk() == null) ? false : true;
    }

    public static void gb(com.bytedance.sdk.openadsdk.core.model.bwT bwt, JSONArray jSONArray, String str) {
        if (jSONArray == null || jSONArray.length() <= 0) {
            return;
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            String strOptString = jSONArray.optString(i);
            if (!TextUtils.isEmpty(strOptString)) {
                String strGb = com.bytedance.sdk.openadsdk.core.Is.ax.gb(strOptString, str);
                String strGb2 = com.bytedance.sdk.component.utils.jK.gb(strGb);
                InputStream inputStreamGb = com.bytedance.sdk.openadsdk.id.gq.gb(strGb, strGb2);
                if (inputStreamGb != null) {
                    try {
                        inputStreamGb.close();
                    } catch (IOException unused) {
                    }
                } else {
                    com.bytedance.sdk.openadsdk.id.gq.gb(strGb).ax(1).gb(strGb2).gb(new com.bytedance.sdk.openadsdk.id.pFY(bwt, strGb, new com.bytedance.sdk.component.jK.YM() { // from class: com.bytedance.sdk.openadsdk.core.id.pn.2
                        @Override // com.bytedance.sdk.component.jK.YM
                        public void gb(int i2, String str2, @Nullable Throwable th) {
                        }

                        @Override // com.bytedance.sdk.component.jK.YM
                        public void gb(com.bytedance.sdk.component.jK.Is is) {
                            is.gb();
                        }
                    }), 4);
                }
            }
        }
    }

    public static InputStream pFY(String str) {
        File fileGb = gb(str);
        if (fileGb == null || !fileGb.exists() || fileGb.length() <= 0) {
            return null;
        }
        try {
            return new FileInputStream(fileGb);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.CJb.ax("ExpressStaticResPreload", th.getMessage());
            return null;
        }
    }

    private static void ax(String str) {
        File fileGb = gb(str);
        if (fileGb == null) {
            return;
        }
        File file = new File(fileGb + ".tmp");
        com.bytedance.sdk.component.Czi.pFY.gb gbVarGq = com.bytedance.sdk.openadsdk.fw.pFY.pFY().ax().gq();
        gbVarGq.gb(8);
        gbVarGq.gb("preloadStaticRes");
        gbVarGq.pFY(str);
        gbVarGq.gb(fileGb.getParent(), fileGb.getName());
        com.bytedance.sdk.component.Czi.pFY pfyGb = gbVarGq.gb();
        if (pfyGb != null && pfyGb.cHk() && pfyGb.jK() != null && pfyGb.jK().exists()) {
            com.bytedance.sdk.component.utils.CJb.gb("ExpressStaticResPreload", "downloadFile: success url=".concat(String.valueOf(str)));
            return;
        }
        if (fileGb.exists()) {
            try {
                fileGb.delete();
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.CJb.ax("ExpressStaticResPreload", th.getMessage());
            }
        }
        if (file.exists()) {
            try {
                file.delete();
            } catch (Throwable th2) {
                com.bytedance.sdk.component.utils.CJb.ax("ExpressStaticResPreload", th2.getMessage());
            }
        }
    }

    public static File gb(String str) {
        String str2;
        String strGb = com.bytedance.sdk.component.utils.jK.gb(str);
        if (strGb == null) {
            return null;
        }
        String name = new File(CacheDirFactory.getRootDir()).getName();
        if (com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
            str2 = name + "/express_static_res/";
        } else {
            str2 = name + "/express_static_res/";
        }
        return com.bytedance.sdk.component.utils.Czi.gb(com.bytedance.sdk.openadsdk.core.ZMn.gb(), com.bytedance.sdk.openadsdk.multipro.pFY.ax(), str2, strGb);
    }
}
