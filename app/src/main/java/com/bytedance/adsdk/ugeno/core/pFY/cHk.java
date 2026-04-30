package com.bytedance.adsdk.ugeno.core.pFY;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.bytedance.adsdk.ugeno.Czi.id;
import com.bytedance.adsdk.ugeno.core.Db;
import com.bytedance.adsdk.ugeno.core.kf;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class cHk implements id.gb {
    private Handler Czi = new id(Looper.getMainLooper(), this);
    private kf ax;
    private com.bytedance.adsdk.ugeno.pFY.ax cHk;
    private boolean gb;
    private Context gq;
    private Db jK;
    private int pFY;

    public void gb(kf kfVar) {
        this.ax = kfVar;
    }

    public void gb() {
        Db db = this.jK;
        if (db == null) {
            return;
        }
        JSONObject jSONObjectAx = db.ax();
        try {
            this.pFY = Integer.parseInt(com.bytedance.adsdk.ugeno.ax.pFY.gb(jSONObjectAx.optString("interval", "8000"), this.cHk.Rct()));
            this.gb = jSONObjectAx.optBoolean("repeat");
            this.Czi.sendEmptyMessageDelayed(1001, this.pFY);
        } catch (NumberFormatException unused) {
        }
    }

    public cHk(Context context, Db db, com.bytedance.adsdk.ugeno.pFY.ax axVar) {
        this.gq = context;
        this.jK = db;
        this.cHk = axVar;
    }

    @Override // com.bytedance.adsdk.ugeno.Czi.id.gb
    public void gb(Message message) {
        if (message.what != 1001) {
            return;
        }
        kf kfVar = this.ax;
        if (kfVar != null) {
            Db db = this.jK;
            com.bytedance.adsdk.ugeno.pFY.ax axVar = this.cHk;
            kfVar.gb(db, axVar, axVar);
        }
        if (this.gb) {
            this.Czi.sendEmptyMessageDelayed(1001, this.pFY);
        } else {
            this.Czi.removeMessages(1001);
        }
    }
}
