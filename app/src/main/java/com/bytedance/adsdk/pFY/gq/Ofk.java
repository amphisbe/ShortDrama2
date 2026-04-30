package com.bytedance.adsdk.pFY.gq;

import android.content.Context;
import android.util.Pair;
import com.bytedance.adsdk.pFY.Rct;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipInputStream;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class Ofk {
    private final Czi gb;
    private final cHk pFY;

    private Rct<com.bytedance.adsdk.pFY.Czi> ax(Context context, String str, String str2) {
        Closeable closeable = null;
        try {
            try {
                gq gqVarGb = this.pFY.gb(str);
                if (!gqVarGb.gb()) {
                    Rct<com.bytedance.adsdk.pFY.Czi> rct = new Rct<>(new IllegalArgumentException(gqVarGb.gq()));
                    try {
                        gqVarGb.close();
                    } catch (IOException unused) {
                    }
                    return rct;
                }
                Rct<com.bytedance.adsdk.pFY.Czi> rctGb = gb(context, str, gqVarGb.pFY(), gqVarGb.ax(), str2);
                rctGb.gb();
                try {
                    gqVarGb.close();
                } catch (IOException unused2) {
                }
                return rctGb;
            } catch (Exception e) {
                Rct<com.bytedance.adsdk.pFY.Czi> rct2 = new Rct<>(e);
                if (0 != 0) {
                    try {
                        closeable.close();
                    } catch (IOException unused3) {
                    }
                }
                return rct2;
            }
        } finally {
        }
    }

    private com.bytedance.adsdk.pFY.Czi pFY(Context context, String str, String str2) {
        Czi czi;
        Pair<ax, InputStream> pairGb;
        if (str2 == null || (czi = this.gb) == null || (pairGb = czi.gb(str)) == null) {
            return null;
        }
        ax axVar = (ax) pairGb.first;
        InputStream inputStream = (InputStream) pairGb.second;
        Rct<com.bytedance.adsdk.pFY.Czi> rctGb = axVar == ax.ZIP ? com.bytedance.adsdk.pFY.Ofk.gb(context, new ZipInputStream(inputStream), str2) : com.bytedance.adsdk.pFY.Ofk.pFY(inputStream, str2);
        if (rctGb.gb() != null) {
            return rctGb.gb();
        }
        return null;
    }

    public Rct<com.bytedance.adsdk.pFY.Czi> gb(Context context, String str, String str2) {
        com.bytedance.adsdk.pFY.Czi cziPFY = pFY(context, str, str2);
        return cziPFY != null ? new Rct<>(cziPFY) : ax(context, str, str2);
    }

    public Ofk(Czi czi, cHk chk) {
        this.gb = czi;
        this.pFY = chk;
    }

    private Rct<com.bytedance.adsdk.pFY.Czi> gb(Context context, String str, InputStream inputStream, String str2, String str3) throws IOException {
        Rct<com.bytedance.adsdk.pFY.Czi> rctGb;
        ax axVar;
        Czi czi;
        if (str2 == null) {
            str2 = "application/json";
        }
        if (!str2.contains("application/zip") && !str2.contains("application/x-zip") && !str2.contains("application/x-zip-compressed") && !str.split("\\?")[0].endsWith(".lottie")) {
            axVar = ax.JSON;
            rctGb = gb(str, inputStream, str3);
        } else {
            ax axVar2 = ax.ZIP;
            rctGb = gb(context, str, inputStream, str3);
            axVar = axVar2;
        }
        if (str3 != null && rctGb.gb() != null && (czi = this.gb) != null) {
            czi.gb(str, axVar);
        }
        return rctGb;
    }

    private Rct<com.bytedance.adsdk.pFY.Czi> gb(Context context, String str, InputStream inputStream, String str2) throws IOException {
        Czi czi;
        if (str2 != null && (czi = this.gb) != null) {
            return com.bytedance.adsdk.pFY.Ofk.gb(context, new ZipInputStream(new FileInputStream(czi.gb(str, inputStream, ax.ZIP))), str);
        }
        return com.bytedance.adsdk.pFY.Ofk.gb(context, new ZipInputStream(inputStream), (String) null);
    }

    private Rct<com.bytedance.adsdk.pFY.Czi> gb(String str, InputStream inputStream, String str2) throws IOException {
        Czi czi;
        if (str2 != null && (czi = this.gb) != null) {
            return com.bytedance.adsdk.pFY.Ofk.pFY(new FileInputStream(czi.gb(str, inputStream, ax.JSON).getAbsolutePath()), str);
        }
        return com.bytedance.adsdk.pFY.Ofk.pFY(inputStream, (String) null);
    }
}
