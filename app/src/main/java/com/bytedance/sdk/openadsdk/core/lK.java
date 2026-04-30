package com.bytedance.sdk.openadsdk.core;

import android.text.TextUtils;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class lK {
    public static ConcurrentHashMap<Integer, lK> gb = new ConcurrentHashMap<>();
    private String cHk;
    private int gq;
    private int jK;
    private String pFY = "";
    private String ax = "";

    public String ax() {
        return this.ax;
    }

    public String gb() {
        return this.cHk;
    }

    public String pFY() {
        return this.pFY;
    }

    public static void ax(int i) {
        lK lKVar;
        if (i == 0) {
            return;
        }
        if (gb == null) {
            gb = new ConcurrentHashMap<>();
        }
        if (!gb.containsKey(Integer.valueOf(i)) || (lKVar = gb.get(Integer.valueOf(i))) == null) {
            return;
        }
        lKVar.pFY(1);
    }

    private void cHk() {
        this.pFY = "";
        this.ax = "";
        this.gq = 0;
        this.jK = 0;
    }

    public void gb(int i) {
        this.gq = i;
    }

    public int gq() {
        return this.gq;
    }

    public int jK() {
        return this.jK;
    }

    public void pFY(int i) {
        this.jK = i;
    }

    public static void pFY(com.bytedance.sdk.openadsdk.core.model.bwT bwt) {
        if (bwt == null || TextUtils.isEmpty(bwt.Ii())) {
            return;
        }
        int iItR = bwt.ItR();
        Integer numValueOf = Integer.valueOf(iItR);
        if (iItR == 0) {
            return;
        }
        if (gb == null) {
            gb = new ConcurrentHashMap<>();
        }
        lK lKVar = gb.containsKey(numValueOf) ? gb.get(numValueOf) : null;
        if (lKVar == null) {
            lKVar = new lK();
        }
        String strFx = bwt.fx();
        if (TextUtils.isEmpty(strFx) || !strFx.equals(lKVar.gb())) {
            lKVar.cHk();
            lKVar.gb(bwt);
            gb.put(numValueOf, lKVar);
        }
    }

    public void gb(com.bytedance.sdk.openadsdk.core.model.bwT bwt) {
        if (bwt != null) {
            String strFx = bwt.fx();
            if (!TextUtils.isEmpty(strFx)) {
                this.cHk = strFx;
            }
            String strZC = bwt.zC();
            if (TextUtils.isEmpty(strZC) && bwt.QU()) {
                strZC = bwt.tEL().id();
            }
            if (!TextUtils.isEmpty(strZC)) {
                String[] strArrSplit = strZC.split("/");
                if (strArrSplit.length >= 3) {
                    this.pFY = strArrSplit[2];
                }
            }
            if (bwt.pqc() == null || TextUtils.isEmpty(bwt.pqc().ax())) {
                return;
            }
            this.ax = bwt.pqc().ax();
        }
    }

    public static void ax(com.bytedance.sdk.openadsdk.core.model.bwT bwt) {
        lK lKVar;
        if (bwt == null) {
            return;
        }
        int iItR = bwt.ItR();
        Integer numValueOf = Integer.valueOf(iItR);
        if (iItR == 0) {
            return;
        }
        if (gb == null) {
            gb = new ConcurrentHashMap<>();
        }
        if (!gb.containsKey(numValueOf) || (lKVar = gb.get(numValueOf)) == null) {
            return;
        }
        lKVar.gb(1);
    }
}
