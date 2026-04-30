package com.bytedance.sdk.openadsdk;

import android.text.TextUtils;
import com.bykv.vk.openvk.gb.gb.gb.gb.pFY;
import com.bykv.vk.openvk.gb.gb.pFY.gb.gb.gb;
import com.bytedance.sdk.component.utils.Czi;
import com.bytedance.sdk.openadsdk.core.ZMn;
import java.io.File;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class CacheDirFactory {
    public static volatile pFY MEDIA_CACHE_DIR = null;
    public static String ROOT_DIR = null;
    public static final int SPLASH_USE_INTERNAL_STORAGE = 1;
    private static String gb;

    public static int getCacheType() {
        return 1;
    }

    private static pFY gb() {
        if (MEDIA_CACHE_DIR == null) {
            synchronized (CacheDirFactory.class) {
                try {
                    if (MEDIA_CACHE_DIR == null) {
                        gb gbVar = new gb();
                        MEDIA_CACHE_DIR = gbVar;
                        gbVar.gb(getRootDir());
                        MEDIA_CACHE_DIR.gq();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return MEDIA_CACHE_DIR;
    }

    public static String getDiskCacheDirPath(String str) {
        return getRootDir() + File.separator + str;
    }

    public static String getImageCacheDir(String str) {
        if (gb == null) {
            gb = getDiskCacheDirPath(str);
        }
        return gb;
    }

    public static String getRootDir() {
        if (!TextUtils.isEmpty(ROOT_DIR)) {
            return ROOT_DIR;
        }
        File fileGb = Czi.gb(ZMn.gb(), com.bytedance.sdk.openadsdk.multipro.pFY.ax(), "tt_ad");
        if (fileGb.isFile()) {
            fileGb.delete();
        }
        if (!fileGb.exists()) {
            fileGb.mkdirs();
        }
        String absolutePath = fileGb.getAbsolutePath();
        ROOT_DIR = absolutePath;
        return absolutePath;
    }

    public static pFY getICacheDir(int i) {
        return gb();
    }
}
