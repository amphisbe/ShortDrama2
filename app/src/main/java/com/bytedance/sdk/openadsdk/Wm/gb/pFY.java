package com.bytedance.sdk.openadsdk.Wm.gb;

import android.os.Handler;
import android.os.SystemClock;
import com.bytedance.sdk.component.Ofk.Ofk;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.utils.UF;
import com.bytedance.sdk.openadsdk.utils.iwK;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class pFY {
    private final bwT pFY;
    private int gb = ax.pFY;
    private final AtomicBoolean ax = new AtomicBoolean(false);
    private final AtomicBoolean gq = new AtomicBoolean(true);
    private final AtomicInteger jK = new AtomicInteger(0);
    private long cHk = 0;
    private long Czi = 0;
    private final Runnable Ofk = new Runnable() { // from class: com.bytedance.sdk.openadsdk.Wm.gb.pFY.3
        @Override // java.lang.Runnable
        public void run() {
            pFY.this.gq();
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public void cHk() {
        if (this.jK.get() != 1 || this.cHk == 0) {
            return;
        }
        Handler handlerGb = gb.gb();
        if (handlerGb != null) {
            handlerGb.removeCallbacks(this.Ofk);
        }
        this.Czi += SystemClock.elapsedRealtime() - this.cHk;
        this.cHk = 0L;
        this.jK.set(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gq() {
        if (this.ax.compareAndSet(false, true)) {
            pFY();
            final long jElapsedRealtime = this.Czi + (SystemClock.elapsedRealtime() - this.cHk);
            this.Czi = jElapsedRealtime;
            UF.ax(new Ofk("ev_tracker") { // from class: com.bytedance.sdk.openadsdk.Wm.gb.pFY.1
                @Override // java.lang.Runnable
                public void run() {
                    String strGb = iwK.gb(pFY.this.pFY);
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("ev_wait_time_server", pFY.this.pFY.ALz() * 1000);
                        jSONObject.put("ev_wait_time_client", jElapsedRealtime);
                    } catch (JSONException e) {
                        CJb.ax("EvTracker", e.getMessage());
                    }
                    com.bytedance.sdk.openadsdk.gq.ax.pFY(pFY.this.pFY, strGb, pFY.this.pFY.ke(), jSONObject);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jK() {
        if (this.jK.get() == 2) {
            this.cHk = SystemClock.elapsedRealtime();
            Handler handlerGb = gb.gb();
            if (handlerGb != null) {
                handlerGb.postDelayed(this.Ofk, ((long) this.gb) - this.Czi);
            }
            this.jK.set(1);
        }
    }

    public boolean ax() {
        return this.jK.get() == 3;
    }

    public void gb() {
        if (this.jK.get() != 0) {
            return;
        }
        this.gb = this.pFY.ALz() * 1000;
        this.jK.set(1);
        this.cHk = SystemClock.elapsedRealtime();
        Handler handlerGb = gb.gb();
        if (handlerGb != null) {
            handlerGb.postDelayed(this.Ofk, this.gb);
        }
    }

    public void pFY() {
        this.jK.set(3);
        Handler handlerGb = gb.gb();
        if (handlerGb != null) {
            handlerGb.removeCallbacks(this.Ofk);
        }
    }

    public pFY(bwT bwt) {
        this.pFY = bwt;
    }

    public void gb(final int i) {
        Handler handlerGb;
        if (this.jK.get() == 3 || (handlerGb = gb.gb()) == null) {
            return;
        }
        handlerGb.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.Wm.gb.pFY.2
            @Override // java.lang.Runnable
            public void run() {
                if (i == 4 && pFY.this.gq.get()) {
                    pFY.this.jK();
                    return;
                }
                int i2 = i;
                if (i2 == 8) {
                    pFY.this.cHk();
                } else if (i2 == 5) {
                    pFY.this.gq();
                }
            }
        });
    }

    public void gb(boolean z) {
        this.gq.set(z);
    }
}
