package com.bytedance.adsdk.ugeno.gq.gq;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.gq.cHk;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract class ax {
    protected String Czi;
    protected Context LQ;
    protected String Ofk;
    protected com.bytedance.adsdk.ugeno.gq.cHk ax;
    protected String cHk;
    protected com.bytedance.adsdk.ugeno.gq.Is gb;
    protected cHk.gb gq;
    protected String id;
    protected Map<String, String> jK;
    protected com.bytedance.adsdk.ugeno.pFY.ax pFY;

    public static class gb {
        public static ax gb(Context context, com.bytedance.adsdk.ugeno.pFY.ax axVar, JSONObject jSONObject, JSONObject jSONObject2) {
            com.bytedance.adsdk.ugeno.gq.cHk chkGb;
            cHk.gb gbVarGb;
            if (axVar == null || jSONObject == null || (chkGb = com.bytedance.adsdk.ugeno.gq.cHk.gb(jSONObject, jSONObject2)) == null || (gbVarGb = chkGb.gb()) == null) {
                return null;
            }
            String strGb = gbVarGb.gb();
            if (TextUtils.equals(strGb, "custom")) {
                gq gqVar = new gq(context);
                gqVar.gb(axVar);
                gqVar.gb(chkGb);
                gqVar.ax();
                return gqVar;
            }
            com.bytedance.adsdk.ugeno.gq.Czi cziGb = (TextUtils.isEmpty(strGb) || TextUtils.equals(strGb, "global")) ? com.bytedance.adsdk.ugeno.gq.LQ.gb(gbVarGb.pFY()) : com.bytedance.adsdk.ugeno.gq.LQ.gb(gbVarGb.jK());
            if (cziGb == null) {
                return null;
            }
            ax axVarGb = cziGb.gb(context);
            axVarGb.gb(axVar);
            axVarGb.gb(chkGb);
            axVarGb.ax();
            return axVarGb;
        }
    }

    public void gb(com.bytedance.adsdk.ugeno.pFY.ax axVar) {
        this.pFY = axVar;
    }

    public abstract boolean gb(Object... objArr);

    public void ax() {
        this.gq = this.ax.gb();
        com.bytedance.adsdk.ugeno.gq.cHk chk = this.ax;
        if (chk == null) {
            return;
        }
        cHk.gb gbVarGb = chk.gb();
        this.gq = gbVarGb;
        if (gbVarGb == null) {
            return;
        }
        this.jK = gbVarGb.ax();
        this.cHk = this.gq.pFY();
        this.Czi = this.gq.gb();
        this.Ofk = this.gq.gq();
        this.id = this.gq.jK();
    }

    public void gb(com.bytedance.adsdk.ugeno.gq.cHk chk) {
        this.ax = chk;
    }

    public String gq() {
        return this.cHk;
    }

    public String jK() {
        return this.Ofk;
    }

    public ax(Context context) {
        this.LQ = context;
    }

    public void gb(com.bytedance.adsdk.ugeno.gq.Is is) {
        this.gb = is;
    }
}
