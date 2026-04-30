package com.bytedance.sdk.openadsdk.core.Is.ax;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.id.kf;
import com.bytedance.sdk.openadsdk.core.model.ZMn;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.nU;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class pFY {
    private bwT ax;
    private ax gb;
    private com.bytedance.sdk.openadsdk.core.Is.ax.gb gq;
    private Context pFY;

    public void gb(kf kfVar) {
        ax axVarGb = gb.gb(this.pFY, this.ax);
        this.gb = axVarGb;
        if (axVarGb != null) {
            axVarGb.gb();
            this.gb.gb(kfVar);
        }
    }

    public static class gb {
        public static ax gb(Context context, bwT bwt) {
            if (ZMn.gb(bwt)) {
                return new gq(context, bwt);
            }
            return null;
        }
    }

    public void ax() {
        ax axVar = this.gb;
        if (axVar != null) {
            axVar.ax();
        }
    }

    public View pFY() {
        ax axVar = this.gb;
        if (axVar != null) {
            return axVar.gq();
        }
        return null;
    }

    public pFY(Context context, bwT bwt) {
        this.pFY = context;
        this.ax = bwt;
    }

    public void gb(com.bytedance.sdk.openadsdk.core.Is.ax.gb gbVar) {
        this.gq = gbVar;
        ax axVar = this.gb;
        if (axVar != null) {
            axVar.gb(gbVar);
        }
    }

    public void gb(int i) {
        nU nUVarJK;
        ax axVar = this.gb;
        if (!(axVar instanceof gq) || (nUVarJK = ((gq) axVar).jK()) == null || nUVarJK.gb() == null) {
            return;
        }
        nUVarJK.gb().gb(i);
    }

    public void gb() {
        ax axVar = this.gb;
        if (axVar != null) {
            axVar.pFY();
        }
    }
}
