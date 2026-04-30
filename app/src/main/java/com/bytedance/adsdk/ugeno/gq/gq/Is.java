package com.bytedance.adsdk.ugeno.gq.gq;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.MotionEvent;
import com.bytedance.adsdk.ugeno.Czi.id;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class Is extends ax implements id.gb {
    private Handler Db;
    private int Is;
    private boolean Rct;

    @Override // com.bytedance.adsdk.ugeno.gq.gq.ax
    public boolean gb(Object... objArr) {
        if (objArr == null || objArr.length <= 0) {
            return false;
        }
        MotionEvent motionEvent = (MotionEvent) objArr[0];
        this.Is = com.bytedance.adsdk.ugeno.Czi.ax.gb(this.jK.get("delay"), 500);
        return gb(this.pFY, motionEvent);
    }

    public Is(Context context) {
        super(context);
        this.Is = 500;
        this.Db = new com.bytedance.adsdk.ugeno.Czi.id(Looper.getMainLooper(), this);
    }

    private boolean gb(com.bytedance.adsdk.ugeno.pFY.ax axVar, MotionEvent motionEvent) {
        com.bytedance.adsdk.ugeno.gq.Is is;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.Db.sendEmptyMessageDelayed(1102, this.Is);
        } else {
            if (action == 1) {
                if (this.Rct && (is = this.gb) != null) {
                    is.gb(this.pFY, this.cHk, this.ax.pFY());
                    this.Rct = false;
                    Handler handler = this.Db;
                    if (handler != null) {
                        handler.removeMessages(1102);
                    }
                    return true;
                }
                Handler handler2 = this.Db;
                if (handler2 != null) {
                    handler2.removeMessages(1102);
                }
                this.Rct = false;
                return false;
            }
            if (action == 3) {
                Handler handler3 = this.Db;
                if (handler3 != null) {
                    handler3.removeMessages(1102);
                }
                this.Rct = false;
            }
        }
        return true;
    }

    @Override // com.bytedance.adsdk.ugeno.Czi.id.gb
    public void gb(Message message) {
        if (message.what != 1102) {
            return;
        }
        this.Rct = true;
        Handler handler = this.Db;
        if (handler != null) {
            handler.removeMessages(1102);
        }
    }
}
