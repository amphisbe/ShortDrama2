package com.bytedance.sdk.openadsdk.core;

import android.content.Intent;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class ixo {
    private static ixo gb;
    private com.bytedance.sdk.openadsdk.gb.gq.pFY cHk;
    private com.bytedance.sdk.openadsdk.gb.jK.gb gq;
    private com.bytedance.sdk.openadsdk.gb.ax.pFY jK;
    private int pFY = 0;
    private Map<Integer, com.bytedance.sdk.openadsdk.core.model.gb> ax = new ConcurrentHashMap();
    private final Map<String, gb> Czi = new HashMap();

    public interface gb {
        void gb();
    }

    public static ixo gb() {
        if (gb == null) {
            gb = new ixo();
        }
        return gb;
    }

    public com.bytedance.sdk.openadsdk.gb.ax.pFY ax() {
        return this.jK;
    }

    public com.bytedance.sdk.openadsdk.gb.gq.pFY gq() {
        return this.cHk;
    }

    public void jK() {
        this.gq = null;
        this.jK = null;
        this.cHk = null;
    }

    public com.bytedance.sdk.openadsdk.gb.jK.gb pFY() {
        return this.gq;
    }

    private static String gq(com.bytedance.sdk.openadsdk.core.model.bwT bwt) {
        if (bwt == null) {
            return null;
        }
        String strFx = bwt.fx();
        return TextUtils.isEmpty(strFx) ? String.valueOf(bwt.hashCode()) : strFx;
    }

    public void ax(int i) {
        this.ax.remove(Integer.valueOf(i));
    }

    public com.bytedance.sdk.openadsdk.core.model.gb pFY(int i) {
        return this.ax.remove(Integer.valueOf(i));
    }

    private ixo() {
    }

    public void ax(com.bytedance.sdk.openadsdk.core.model.bwT bwt) {
        String strGq = gq(bwt);
        if (TextUtils.isEmpty(strGq)) {
            return;
        }
        this.Czi.remove(strGq);
    }

    public void pFY(com.bytedance.sdk.openadsdk.core.model.bwT bwt) {
        gb gbVar;
        if (bwt == null) {
            return;
        }
        String strGq = gq(bwt);
        if (TextUtils.isEmpty(strGq) || (gbVar = this.Czi.get(strGq)) == null) {
            return;
        }
        gbVar.gb();
    }

    public com.bytedance.sdk.openadsdk.core.model.bwT gb(int i) {
        com.bytedance.sdk.openadsdk.core.model.gb gbVarRemove = this.ax.remove(Integer.valueOf(i));
        if (gbVarRemove != null) {
            return gbVarRemove.kf();
        }
        return null;
    }

    public int gb(com.bytedance.sdk.openadsdk.core.model.bwT bwt) {
        com.bytedance.sdk.openadsdk.core.model.gb gbVar = new com.bytedance.sdk.openadsdk.core.model.gb();
        gbVar.pFY(bwt);
        return gb(gbVar);
    }

    public void gb(com.bytedance.sdk.openadsdk.gb.ax.pFY pfy) {
        this.jK = pfy;
    }

    public void gb(com.bytedance.sdk.openadsdk.gb.jK.gb gbVar) {
        this.gq = gbVar;
    }

    public void gb(com.bytedance.sdk.openadsdk.gb.gq.pFY pfy) {
        this.cHk = pfy;
    }

    public int gb(com.bytedance.sdk.openadsdk.core.model.gb gbVar) {
        int i = this.pFY + 1;
        this.pFY = i;
        this.ax.put(Integer.valueOf(i), gbVar);
        return this.pFY;
    }

    public static int gb(Intent intent) {
        if (intent != null) {
            return intent.getIntExtra("meta_index", -1);
        }
        return -1;
    }

    public void gb(com.bytedance.sdk.openadsdk.core.model.bwT bwt, gb gbVar) {
        if (bwt == null || gbVar == null) {
            return;
        }
        String strGq = gq(bwt);
        if (TextUtils.isEmpty(strGq)) {
            return;
        }
        this.Czi.put(strGq, gbVar);
    }
}
