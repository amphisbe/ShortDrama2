package com.bytedance.sdk.component.Ofk.gb;

import android.os.HandlerThread;
import com.bytedance.sdk.component.utils.rpe;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class pFY extends rpe implements ax {
    private final HandlerThread pFY;

    @Override // com.bytedance.sdk.component.Ofk.gb.ax
    public void gb() {
        removeCallbacksAndMessages(null);
        WeakReference<rpe.gb> weakReference = this.gb;
        if (weakReference != null) {
            weakReference.clear();
            this.gb = null;
        }
    }

    public void pFY() {
        HandlerThread handlerThread = this.pFY;
        if (handlerThread != null) {
            handlerThread.quit();
        }
    }

    public pFY(HandlerThread handlerThread, rpe.gb gbVar) {
        super(handlerThread.getLooper(), gbVar);
        this.pFY = handlerThread;
    }

    public void gb(rpe.gb gbVar) {
        this.gb = new WeakReference<>(gbVar);
    }
}
