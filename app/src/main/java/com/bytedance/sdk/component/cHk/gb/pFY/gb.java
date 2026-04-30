package com.bytedance.sdk.component.cHk.gb.pFY;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.cHk.gb.Ofk;
import com.bytedance.sdk.component.cHk.gb.gb.jK;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class gb {
    public static long gb(int i, Context context) {
        return pFY(i, context);
    }

    private static long pFY(int i, Context context) {
        if (context == null) {
            return i;
        }
        Runtime runtime = Runtime.getRuntime();
        long jFreeMemory = runtime.freeMemory() / 1048576;
        long jMaxMemory = (runtime.maxMemory() / 1048576) - (runtime.totalMemory() / 1048576);
        if (jMaxMemory <= 0) {
            if (jFreeMemory <= 2) {
                return 1L;
            }
            return jFreeMemory <= 10 ? Math.min(i, 10) : Math.min((jFreeMemory / 2) * 10, i);
        }
        long j = ((jFreeMemory + jMaxMemory) - 10) / 2;
        if (j <= 2) {
            return 1L;
        }
        return j <= 10 ? Math.min(i, 10) : Math.min(j * 10, i);
    }

    public static boolean gb() {
        jK jKVarGq = Ofk.Czi().gq();
        return (jKVarGq == null || TextUtils.isEmpty(jKVarGq.gb())) ? false : true;
    }

    public static boolean ax() {
        jK jKVarGq = Ofk.Czi().gq();
        if (jKVarGq != null && !TextUtils.isEmpty(jKVarGq.gq())) {
            return true;
        }
        return false;
    }

    public static boolean cHk() {
        jK jKVarGq = Ofk.Czi().gq();
        if (jKVarGq != null && !TextUtils.isEmpty(jKVarGq.cHk())) {
            return true;
        }
        return false;
    }

    public static boolean gq() {
        jK jKVarGq = Ofk.Czi().gq();
        if (jKVarGq != null && !TextUtils.isEmpty(jKVarGq.jK())) {
            return true;
        }
        return false;
    }

    public static boolean jK() {
        jK jKVarGq = Ofk.Czi().gq();
        if (jKVarGq != null && !TextUtils.isEmpty(jKVarGq.ax())) {
            return true;
        }
        return false;
    }

    public static boolean pFY() {
        jK jKVarGq = Ofk.Czi().gq();
        return (jKVarGq == null || TextUtils.isEmpty(jKVarGq.pFY())) ? false : true;
    }
}
