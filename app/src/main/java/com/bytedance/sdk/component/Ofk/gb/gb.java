package com.bytedance.sdk.component.Ofk.gb;

import android.os.Handler;
import com.bytedance.sdk.component.utils.Ofk;
import com.bytedance.sdk.component.utils.rpe;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class gb {
    private final gq<pFY> gb;
    private Handler pFY;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.Ofk.gb.gb$gb, reason: collision with other inner class name */
    public static class C0209gb {
        private static final gb gb = new gb();
    }

    public Handler pFY() {
        if (this.pFY == null) {
            synchronized (gb.class) {
                try {
                    if (this.pFY == null) {
                        this.pFY = gb("csj_io_handler");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.pFY;
    }

    private gb() {
        this.gb = gq.gb(2);
    }

    public static gb gb() {
        return C0209gb.gb;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(final Handler handler, final Handler handler2) {
        if (handler.getLooper().getQueue().isIdle()) {
            handler.removeCallbacksAndMessages(null);
            handler.getLooper().quit();
        } else {
            handler2.postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.Ofk.gb.gb.1
                @Override // java.lang.Runnable
                public void run() {
                    gb.this.gb(handler, handler2);
                }
            }, 1000L);
        }
    }

    private pFY pFY(rpe.gb gbVar, String str) {
        return new pFY(Ofk.gb(str), gbVar);
    }

    public rpe gb(rpe.gb gbVar, final String str) {
        pFY pfy = (pFY) this.gb.gb();
        if (pfy != null) {
            pfy.gb(gbVar);
            pfy.post(new Runnable() { // from class: com.bytedance.sdk.component.Ofk.gb.gb.2
                @Override // java.lang.Runnable
                public void run() {
                    Thread.currentThread().setName(str);
                }
            });
            return pfy;
        }
        return pFY(gbVar, str);
    }

    public rpe gb(String str) {
        return gb((rpe.gb) null, str);
    }

    public boolean gb(rpe rpeVar) {
        if (!(rpeVar instanceof pFY)) {
            return false;
        }
        pFY pfy = (pFY) rpeVar;
        if (this.gb.gb(pfy)) {
            return true;
        }
        pfy.pFY();
        return true;
    }
}
