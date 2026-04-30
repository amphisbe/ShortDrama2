package com.bytedance.sdk.openadsdk.component.cHk;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class pFY implements Handler.Callback {
    private boolean Czi;
    private long Is;
    private long LQ;
    private boolean Rct;
    private gb ax;
    private final com.bytedance.sdk.openadsdk.component.Ofk.gb pFY;
    private Handler gb = new Handler(Looper.myLooper(), this);
    private int gq = 0;
    private int jK = 5;
    private int cHk = 0;
    private final int Ofk = 1000;
    private int id = 1000;

    public void gb(int i) {
        this.gq = i;
        int i2 = this.jK - i;
        this.pFY.pFY(i2);
        boolean z = true;
        if (i <= 0) {
            gb gbVar = this.ax;
            if (gbVar != null && !this.Czi) {
                gbVar.pFY();
                this.Czi = true;
            }
            i = 0;
        }
        gb gbVar2 = this.ax;
        if (gbVar2 != null) {
            int i3 = this.cHk;
            int i4 = i3 - i2;
            if (i != 0 && i2 < i3) {
                z = false;
            }
            gbVar2.gb(i4, z);
        }
    }

    public void pFY(int i) {
        this.cHk = Math.min(i, this.jK);
    }

    public void ax() {
        if (this.gb != null) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 100;
            messageObtain.arg1 = this.gq;
            this.gb.sendMessage(messageObtain);
        }
    }

    public void gq() {
        Handler handler = this.gb;
        if (handler != null) {
            handler.removeMessages(100);
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(@NonNull Message message) {
        if (message.what == 100 && this.gb != null) {
            int i = message.arg1;
            gb(i);
            if (i > 0) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 100;
                messageObtain.arg1 = i - 1;
                this.gb.sendMessageDelayed(messageObtain, this.id);
            }
        }
        return true;
    }

    public void jK() {
        this.gb.removeCallbacksAndMessages(null);
        this.gb = null;
    }

    public void pFY() {
        Handler handler = this.gb;
        if (handler != null) {
            handler.sendMessage(handler.obtainMessage(100, this.jK, 0));
        }
    }

    public pFY(com.bytedance.sdk.openadsdk.component.Ofk.gb gbVar) {
        this.pFY = gbVar;
    }

    public void gb(float f) {
        int i = (int) f;
        this.jK = i;
        if (i <= 0) {
            this.jK = 5;
        }
    }

    public void gb(gb gbVar) {
        this.ax = gbVar;
    }

    public int gb() {
        return this.cHk;
    }

    public void gb(int i, float f, boolean z) {
        com.bytedance.sdk.openadsdk.component.Ofk.gb gbVar;
        if ((i == 1 || i == 2) && this.Rct != z) {
            this.Rct = z;
            if (i == 1 && (gbVar = this.pFY) != null) {
                gbVar.gb(z);
            }
            if (z) {
                try {
                    this.id = (int) (1000.0f / f);
                    this.Is = System.currentTimeMillis();
                    return;
                } catch (Throwable unused) {
                }
            } else {
                long jCurrentTimeMillis = this.LQ + (System.currentTimeMillis() - this.Is);
                this.LQ = jCurrentTimeMillis;
                com.bytedance.sdk.openadsdk.component.Ofk.gb gbVar2 = this.pFY;
                if (gbVar2 != null) {
                    gbVar2.gb(jCurrentTimeMillis);
                }
            }
            this.id = 1000;
        }
    }
}
