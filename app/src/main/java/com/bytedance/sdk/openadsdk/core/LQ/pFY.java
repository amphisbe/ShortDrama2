package com.bytedance.sdk.openadsdk.core.LQ;

import android.text.TextUtils;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class pFY {
    private static com.bytedance.sdk.openadsdk.core.LQ.gb gb;
    private String pFY;

    public static class gb {
        private static final pFY gb = new pFY();
    }

    public void gb(String str) {
        com.bytedance.sdk.openadsdk.core.LQ.gb gbVar;
        if (TextUtils.isEmpty(str) || (gbVar = gb) == null) {
            return;
        }
        gbVar.gb(str);
    }

    public void pFY(String str) {
        com.bytedance.sdk.openadsdk.core.LQ.gb gbVar;
        if (TextUtils.isEmpty(str) || (gbVar = gb) == null) {
            return;
        }
        gbVar.pFY(str);
    }

    private pFY() {
        this.pFY = null;
        gb = new com.bytedance.sdk.openadsdk.core.LQ.gb();
    }

    public int Czi() {
        com.bytedance.sdk.openadsdk.core.LQ.gb gbVar = gb;
        if (gbVar != null) {
            return gbVar.Czi();
        }
        return 1;
    }

    public boolean ax() {
        com.bytedance.sdk.openadsdk.core.LQ.gb gbVar = gb;
        if (gbVar == null) {
            return false;
        }
        return gbVar.pFY();
    }

    public long cHk() {
        com.bytedance.sdk.openadsdk.core.LQ.gb gbVar = gb;
        if (gbVar != null) {
            return gbVar.cHk();
        }
        return 0L;
    }

    public String gq() {
        String strGq;
        com.bytedance.sdk.openadsdk.core.LQ.gb gbVar = gb;
        return (gbVar == null || (strGq = gbVar.gq()) == null) ? "" : strGq;
    }

    public String jK() {
        com.bytedance.sdk.openadsdk.core.LQ.gb gbVar = gb;
        return gbVar != null ? gbVar.jK() : "";
    }

    public static pFY pFY() {
        return gb.gb;
    }

    public void gb(Map<String, Object> map) {
        com.bytedance.sdk.openadsdk.core.LQ.gb gbVar = gb;
        if (gbVar != null) {
            gbVar.gb(map);
        }
    }

    public void gb() {
        com.bytedance.sdk.openadsdk.core.LQ.gb gbVar = gb;
        if (gbVar != null) {
            gbVar.ax();
        }
    }

    public void gb(@NonNull String str, Map<String, Object> map) {
        com.bytedance.sdk.openadsdk.core.LQ.gb gbVar = gb;
        if (gbVar != null) {
            gbVar.gb(str, map);
        }
    }

    public Map<String, String> gb(String str, byte[] bArr) {
        com.bytedance.sdk.openadsdk.core.LQ.gb gbVar = gb;
        if (gbVar != null) {
            return gbVar.gb(str, bArr);
        }
        return new HashMap();
    }

    public void gb(MotionEvent motionEvent) {
        com.bytedance.sdk.openadsdk.core.LQ.gb gbVar = gb;
        if (gbVar != null) {
            gbVar.gb(motionEvent);
        }
    }
}
