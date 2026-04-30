package com.bytedance.sdk.openadsdk.mediation.pFY.gq;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.api.PAGMUserInfoForSegment;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class ax {
    private Map<String, String> Ofk;
    public final String gb = PAGMUserInfoForSegment.TAG;
    private String pFY = "";
    private String ax = "";
    private String gq = "";
    private int jK = 0;
    private String cHk = "";
    private String Czi = "";

    public String ax() {
        return this.ax;
    }

    public boolean equals(Object obj) {
        boolean z;
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            ax axVar = (ax) obj;
            boolean z2 = jK() == axVar.jK() && TextUtils.equals(Czi(), axVar.Czi()) && TextUtils.equals(pFY(), axVar.pFY()) && TextUtils.equals(ax(), axVar.ax()) && TextUtils.equals(gq(), axVar.gq()) && TextUtils.equals(cHk(), axVar.cHk());
            Map<String, String> mapGb = axVar.gb();
            Map<String, String> map = this.Ofk;
            if (map != null && mapGb != null) {
                if (map.size() == mapGb.size()) {
                    for (String str : this.Ofk.keySet()) {
                        if (TextUtils.isEmpty(str) || TextUtils.equals(this.Ofk.get(str), mapGb.get(str))) {
                        }
                    }
                    z = true;
                }
                z = false;
                break;
            }
            if (map != null || mapGb != null) {
                z = false;
                break;
            }
            z = true;
            if (z2 && z) {
                return true;
            }
        }
        return false;
    }

    public void gb(Map<String, String> map) {
        this.Ofk = map;
    }

    public String gq() {
        return this.gq;
    }

    public int jK() {
        return this.jK;
    }

    public String pFY() {
        return this.pFY;
    }

    public String Czi() {
        return this.Czi;
    }

    public void ax(String str) {
        this.gq = str;
    }

    public String cHk() {
        return this.cHk;
    }

    public Map<String, String> gb() {
        return this.Ofk;
    }

    public void gq(String str) {
        this.cHk = str;
    }

    public void jK(String str) {
        this.Czi = str;
    }

    public void pFY(String str) {
        this.ax = str;
    }

    public void gb(String str) {
        this.pFY = str;
    }

    public void gb(int i) {
        this.jK = i;
    }
}
