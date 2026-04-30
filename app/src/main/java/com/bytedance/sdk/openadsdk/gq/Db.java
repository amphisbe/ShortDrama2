package com.bytedance.sdk.openadsdk.gq;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class Db {
    private static volatile Db gb;
    private final Handler ax;
    private Map<String, Object> cHk;
    private final Executor gq = Executors.newCachedThreadPool();
    private pFY jK = pFY.gb();
    private HandlerThread pFY;

    public static class gb implements Serializable, Runnable {
        public bwT ax;
        public String gq;
        public Map<String, Object> jK;
        public final AtomicInteger gb = new AtomicInteger(0);
        public final AtomicBoolean pFY = new AtomicBoolean(false);
        private final long cHk = SystemClock.elapsedRealtime();

        public static gb gb(bwT bwt, String str, Map<String, Object> map) {
            return new gb(bwt, str, map);
        }

        public gb gb(boolean z) {
            this.pFY.set(z);
            return this;
        }

        public void pFY() {
            this.gb.incrementAndGet();
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.ax == null || TextUtils.isEmpty(this.gq)) {
                return;
            }
            String str = this.pFY.get() ? "dpl_success" : "dpl_failed";
            if (this.jK == null) {
                this.jK = new HashMap();
            }
            bwT bwt = this.ax;
            if (bwt != null && bwt.dk() == 0) {
                Map<String, Object> map = this.jK;
                bwT bwt2 = this.ax;
                map.put("auto_click", Boolean.valueOf((bwt2 == null || bwt2.pn()) ? false : true));
            }
            this.jK.put("lifeCycleInit", Boolean.valueOf(com.bytedance.sdk.openadsdk.core.kf.gb().ax()));
            this.jK.put("duration", Long.valueOf(SystemClock.elapsedRealtime() - this.cHk));
            ax.gb(this.ax, this.gq, str, this.jK);
        }

        public gb(bwT bwt, String str, Map<String, Object> map) {
            this.ax = bwt;
            this.gq = str;
            this.jK = map;
        }

        public int gb() {
            return this.gb.get();
        }
    }

    public static class pFY {
        public int gb = 300;
        public int pFY = 6000;

        public static pFY gb() {
            return new pFY();
        }

        private pFY() {
        }
    }

    private void ax(gb gbVar) {
        if (gbVar == null) {
            return;
        }
        this.gq.execute(gbVar);
    }

    public static Db gb() {
        if (gb == null) {
            synchronized (Db.class) {
                try {
                    if (gb == null) {
                        gb = new Db();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return gb;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pFY(gb gbVar) {
        if (gbVar == null) {
            return;
        }
        boolean zGq = com.bytedance.sdk.openadsdk.core.kf.gb().gq();
        boolean zGb = com.bytedance.sdk.openadsdk.core.kf.gb().gb(true);
        if (!zGq && zGb) {
            gb(gbVar);
            return;
        }
        if (gbVar.jK == null) {
            gbVar.jK = new HashMap();
        }
        gbVar.jK.put("is_background", Boolean.valueOf(zGq));
        gbVar.jK.put("has_focus", Boolean.valueOf(zGb));
        ax(gbVar.gb(true));
    }

    private Db() {
        if (this.pFY == null) {
            this.pFY = com.bytedance.sdk.component.utils.Ofk.gb("OpenAppSuccEvent_HandlerThread", 10);
        }
        this.ax = new Handler(this.pFY.getLooper(), new Handler.Callback() { // from class: com.bytedance.sdk.openadsdk.gq.Db.1
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                if (message.what != 100) {
                    return true;
                }
                Object obj = message.obj;
                gb gbVar = (obj == null || !(obj instanceof gb)) ? null : (gb) obj;
                if (gbVar == null) {
                    return true;
                }
                Db.this.pFY(gbVar);
                return true;
            }
        });
    }

    public Db gb(Map<String, Object> map) {
        this.cHk = map;
        return gb();
    }

    public void gb(bwT bwt, String str) {
        Message messageObtainMessage = this.ax.obtainMessage();
        messageObtainMessage.what = 100;
        messageObtainMessage.obj = gb.gb(bwt, str, this.cHk);
        messageObtainMessage.sendToTarget();
    }

    private void gb(gb gbVar) {
        if (gbVar == null) {
            return;
        }
        gbVar.pFY();
        int iGb = gbVar.gb();
        pFY pfy = this.jK;
        if (iGb * pfy.gb > pfy.pFY) {
            ax(gbVar.gb(false));
            return;
        }
        Message messageObtainMessage = this.ax.obtainMessage();
        messageObtainMessage.what = 100;
        messageObtainMessage.obj = gbVar;
        this.ax.sendMessageDelayed(messageObtainMessage, this.jK.gb);
    }
}
