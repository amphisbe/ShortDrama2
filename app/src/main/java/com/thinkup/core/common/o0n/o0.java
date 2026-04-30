package com.thinkup.core.common.o0n;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class o0 implements o {
    private static volatile o0 m = null;
    private static final String o = "TimeOutHandlerImpl";
    private final Handler o0 = com.thinkup.core.common.ooo.m.m.o().o(12);
    private final Handler n = new Handler(Looper.getMainLooper());

    public static o o() {
        if (m == null) {
            synchronized (o0.class) {
                try {
                    if (m == null) {
                        m = new o0();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return m;
    }

    private o0() {
    }

    private Handler o(boolean z) {
        return z ? this.n : this.o0;
    }

    @Override // com.thinkup.core.common.o0n.o
    public final void o(m mVar, long j) {
        o(mVar, j, true);
    }

    @Override // com.thinkup.core.common.o0n.o
    public final void o(m mVar, long j, boolean z) {
        Handler handlerO = o(z);
        if (handlerO == null) {
            return;
        }
        handlerO.postDelayed(mVar, j);
    }

    @Override // com.thinkup.core.common.o0n.o
    public final void o(m mVar) {
        Handler handler = this.n;
        if (handler != null && mVar != null) {
            handler.removeCallbacks(mVar);
        }
        Handler handler2 = this.o0;
        if (handler2 == null || mVar == null) {
            return;
        }
        handler2.removeCallbacks(mVar);
    }
}
