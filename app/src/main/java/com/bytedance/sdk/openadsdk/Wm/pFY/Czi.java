package com.bytedance.sdk.openadsdk.Wm.pFY;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.bytedance.sdk.component.utils.CJb;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class Czi {
    private static gb gb;
    private static HandlerThread pFY;

    public static class gb extends Handler {
        public void gb(pFY pfy) {
            if (pfy == null) {
                return;
            }
            int iIntValue = pfy.Is().intValue();
            if (hasMessages(iIntValue)) {
                return;
            }
            Message messageObtain = Message.obtain();
            messageObtain.what = iIntValue;
            messageObtain.obj = pfy;
            sendMessageDelayed(messageObtain, pfy.cHk());
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            pFY pfy = (pFY) message.obj;
            if (pfy == null) {
                return;
            }
            int iPFY = pfy.pFY();
            if (iPFY == 1) {
                pfy.Czi();
            } else {
                if (iPFY != 2) {
                    jK.pFY(pfy.Is());
                    return;
                }
                pfy.Ofk();
            }
            if (pfy.id()) {
                jK.pFY(pfy.Is());
            } else if (pfy.Rct()) {
                gb(pfy);
            }
        }

        public gb(Looper looper) {
            super(looper);
        }
    }

    public static void gb() {
    }

    public static void pFY(pFY pfy) {
        if (pfy == null || gb == null) {
            return;
        }
        try {
            int iIntValue = pfy.Is().intValue();
            if (gb.hasMessages(iIntValue)) {
                gb.removeMessages(iIntValue);
            }
        } catch (Exception unused) {
        }
    }

    public static void gb(pFY pfy) {
        if (pfy == null) {
            return;
        }
        pFY();
        gb gbVar = gb;
        if (gbVar != null) {
            gbVar.gb(pfy);
        }
    }

    public static void pFY() {
        if (gb != null) {
            return;
        }
        try {
            HandlerThread handlerThread = pFY;
            if (handlerThread != null && handlerThread.isAlive()) {
                return;
            }
            synchronized (Czi.class) {
                try {
                    HandlerThread handlerThread2 = pFY;
                    if (handlerThread2 == null || !handlerThread2.isAlive()) {
                        pFY = com.bytedance.sdk.component.utils.Ofk.gb("csj_MRC");
                        gb = new gb(pFY.getLooper());
                    }
                } finally {
                }
            }
        } catch (Throwable th) {
            CJb.ax("MRC", th.getMessage());
        }
    }
}
