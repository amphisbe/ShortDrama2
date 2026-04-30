package com.bytedance.adsdk.ugeno.core.pFY;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.Czi.id;
import com.bytedance.adsdk.ugeno.core.Db;
import com.bytedance.adsdk.ugeno.core.LQ;
import com.bytedance.adsdk.ugeno.core.kf;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class pFY implements id.gb {
    private Context ax;
    private Handler cHk = new id(Looper.getMainLooper(), this);
    private int gb;
    private Db gq;
    private com.bytedance.adsdk.ugeno.pFY.ax jK;
    private kf pFY;

    public void gb(kf kfVar) {
        this.pFY = kfVar;
    }

    public void gb() {
        Db db = this.gq;
        if (db == null) {
            return;
        }
        try {
            int i = Integer.parseInt(com.bytedance.adsdk.ugeno.ax.pFY.gb(db.ax().optString("delay"), this.jK.Rct()));
            this.gb = i;
            this.cHk.sendEmptyMessageDelayed(1001, i);
        } catch (NumberFormatException unused) {
        }
    }

    public pFY(Context context, Db db, com.bytedance.adsdk.ugeno.pFY.ax axVar) {
        this.ax = context;
        this.gq = db;
        this.jK = axVar;
    }

    @Override // com.bytedance.adsdk.ugeno.Czi.id.gb
    public void gb(Message message) {
        if (message.what != 1001) {
            return;
        }
        JSONObject jSONObjectAx = this.gq.ax();
        if (TextUtils.equals(jSONObjectAx.optString("type"), "onAnimation")) {
            String strOptString = jSONObjectAx.optString("nodeId");
            com.bytedance.adsdk.ugeno.pFY.ax axVar = this.jK;
            com.bytedance.adsdk.ugeno.pFY.ax axVarGq = axVar.pFY(axVar).gq(strOptString);
            new LQ(axVarGq.Is(), com.bytedance.adsdk.ugeno.core.gb.gb(jSONObjectAx.optJSONObject("animatorSet"), axVarGq)).gb();
        } else {
            kf kfVar = this.pFY;
            if (kfVar != null) {
                Db db = this.gq;
                com.bytedance.adsdk.ugeno.pFY.ax axVar2 = this.jK;
                kfVar.gb(db, axVar2, axVar2);
            }
        }
        this.cHk.removeMessages(1001);
    }
}
