package com.bytedance.adsdk.ugeno.gq.gq;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.bytedance.adsdk.ugeno.Czi.id;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class LQ extends ax implements id.gb {
    private Handler Db;
    private int Is;
    private int Rct;
    private int pn;

    @Override // com.bytedance.adsdk.ugeno.gq.gq.ax
    public boolean gb(Object... objArr) {
        Map<String, String> map = this.jK;
        if (map != null) {
            int iGb = com.bytedance.adsdk.ugeno.Czi.ax.gb(map.get("loop"), 0);
            this.Is = iGb;
            if (iGb <= 0) {
                this.pn = -1;
            } else {
                this.pn = iGb;
            }
            this.Rct = com.bytedance.adsdk.ugeno.Czi.ax.gb(this.jK.get("duration"), 0);
        }
        this.Db.sendEmptyMessageDelayed(1001, this.Rct);
        return true;
    }

    public LQ(Context context) {
        super(context);
        this.Rct = 0;
        this.Db = new com.bytedance.adsdk.ugeno.Czi.id(Looper.getMainLooper(), this);
        this.pn = 0;
    }

    @Override // com.bytedance.adsdk.ugeno.Czi.id.gb
    public void gb(Message message) {
        int i;
        int i2;
        if (message.what != 1001) {
            return;
        }
        this.gb.gb(this.pFY, this.cHk, this.ax.pFY());
        int i3 = this.pn - 1;
        this.pn = i3;
        if (i3 < 0 && (i2 = this.Rct) != 0) {
            this.Db.sendEmptyMessageDelayed(1001, i2);
        } else if (i3 > 0 && (i = this.Rct) != 0) {
            this.Db.sendEmptyMessageDelayed(1001, i);
        } else {
            this.Db.removeMessages(1001);
        }
    }
}
