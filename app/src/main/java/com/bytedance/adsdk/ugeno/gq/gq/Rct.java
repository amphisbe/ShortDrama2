package com.bytedance.adsdk.ugeno.gq.gq;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.MotionEvent;
import com.bytedance.adsdk.ugeno.Czi.id;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class Rct extends ax implements id.gb {
    private int Is;
    private Handler Rct;

    @Override // com.bytedance.adsdk.ugeno.gq.gq.ax
    public boolean gb(Object... objArr) {
        if (objArr == null || objArr.length <= 0) {
            return false;
        }
        MotionEvent motionEvent = (MotionEvent) objArr[0];
        this.Is = com.bytedance.adsdk.ugeno.Czi.ax.gb(this.jK.get("delay"), 500);
        return gb(this.pFY, motionEvent);
    }

    public Rct(Context context) {
        super(context);
        this.Is = 500;
        this.Rct = new com.bytedance.adsdk.ugeno.Czi.id(Looper.getMainLooper(), this);
    }

    private boolean gb(com.bytedance.adsdk.ugeno.pFY.ax axVar, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.Rct.sendEmptyMessageDelayed(1101, this.Is);
            return false;
        }
        if (action != 1 && action != 3) {
            return false;
        }
        this.Rct.removeMessages(1101);
        return false;
    }

    @Override // com.bytedance.adsdk.ugeno.Czi.id.gb
    public void gb(Message message) {
        if (message.what != 1101) {
            return;
        }
        com.bytedance.adsdk.ugeno.gq.Is is = this.gb;
        if (is != null) {
            is.gb(this.pFY, this.cHk, this.ax.pFY());
        }
        Handler handler = this.Rct;
        if (handler != null) {
            handler.removeMessages(1101);
        }
    }
}
