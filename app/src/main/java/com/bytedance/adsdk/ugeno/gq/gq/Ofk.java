package com.bytedance.adsdk.ugeno.gq.gq;

import android.content.Context;
import com.bytedance.adsdk.ugeno.gq.cHk;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class Ofk extends ax {
    private int Db;
    private int Is;
    private int Rct;

    @Override // com.bytedance.adsdk.ugeno.gq.gq.ax
    public boolean gb(Object... objArr) {
        if (objArr != null && objArr.length > 0) {
            int iGb = com.bytedance.adsdk.ugeno.Czi.ax.gb(String.valueOf(objArr[0]), -1);
            int iGb2 = com.bytedance.adsdk.ugeno.Czi.ax.gb(String.valueOf(objArr[1]), -1);
            int iGb3 = com.bytedance.adsdk.ugeno.Czi.ax.gb(String.valueOf(objArr[2]), -1);
            Map<String, String> map = this.jK;
            if (map == null || map.isEmpty()) {
                HashMap map2 = new HashMap();
                map2.put("fromIndex", Integer.valueOf(iGb));
                map2.put("toIndex", Integer.valueOf(iGb2));
                map2.put("type", Integer.valueOf(iGb3));
                Iterator<cHk.gb> it = this.ax.pFY().iterator();
                while (it.hasNext()) {
                    it.next().pFY(map2);
                }
                this.gb.gb(this.pFY, this.cHk, this.ax.pFY());
            } else {
                this.Is = com.bytedance.adsdk.ugeno.Czi.ax.gb(this.jK.get("fromIndex"), -1);
                this.Rct = com.bytedance.adsdk.ugeno.Czi.ax.gb(this.jK.get("toIndex"), -1);
                int iGb4 = com.bytedance.adsdk.ugeno.Czi.ax.gb(this.jK.get("type"), -1);
                this.Db = iGb4;
                if (iGb == this.Is && iGb2 == this.Rct && iGb3 == iGb4) {
                    this.gb.gb(this.pFY, this.cHk, this.ax.pFY());
                }
            }
        }
        return false;
    }

    public Ofk(Context context) {
        super(context);
        this.Is = -1;
        this.Rct = -1;
        this.Db = -1;
    }
}
