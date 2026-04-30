package com.bytedance.sdk.openadsdk.mediation.Is;

import android.text.TextUtils;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.FutureTask;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class ax {
    private static volatile ax ax;
    private volatile String gb = "";
    private volatile ExecutorService pFY = com.bytedance.sdk.openadsdk.mediation.gb.ax.gq.gb("gaid", 2, new RejectedExecutionHandler() { // from class: com.bytedance.sdk.openadsdk.mediation.Is.ax.1
        @Override // java.util.concurrent.RejectedExecutionHandler
        public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
        }
    });

    public synchronized void ax() {
        try {
            this.gb = ED.gb("pagm_device_info", com.bytedance.sdk.openadsdk.mediation.gq.gb.gb()).pFY("gaid", "");
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb("gaid", "--==-- initGAIdByAsyc-mGAId = " + this.gb);
            if (TextUtils.isEmpty(this.gb) && this.pFY != null) {
                this.pFY.execute(new FutureTask(new gb()));
            }
        } catch (Throwable unused) {
        }
    }

    public String pFY() {
        try {
            this.gb = ED.gb("pagm_device_info", com.bytedance.sdk.openadsdk.mediation.gq.gb.gb()).pFY("gaid", "");
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb("gaid", "--==-- getGAIdTimeOut-mGAId = " + this.gb);
            if (TextUtils.isEmpty(this.gb)) {
                synchronized (this) {
                    try {
                        if (this.pFY != null) {
                            FutureTask futureTask = new FutureTask(new gb());
                            this.pFY.execute(futureTask);
                            this.gb = (String) futureTask.get(500000L, TimeUnit.MICROSECONDS);
                            if (!TextUtils.isEmpty(this.gb)) {
                                this.pFY.shutdown();
                                this.pFY = null;
                            }
                        }
                    } finally {
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return this.gb;
    }

    public class gb implements Callable<String> {
        private gb() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
        public String call() throws Exception {
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb());
                if (advertisingIdInfo != null) {
                    String id = advertisingIdInfo.getId();
                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb("gaid-", "getAdvertisingId: ".concat(String.valueOf(id)));
                    ax.pFY(id);
                }
            } catch (Throwable unused) {
            }
            try {
                AdvertisingIdClient.Info advertisingIdInfo2 = AdvertisingIdClient.getAdvertisingIdInfo(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb());
                if (advertisingIdInfo2 != null) {
                    ax.this.gb = advertisingIdInfo2.getId();
                    advertisingIdInfo2.isLimitAdTrackingEnabled();
                }
            } catch (Throwable unused2) {
            }
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb("AdvertisingIdHelper", "mGAId:" + ax.this.gb + " , get gaid consume time :" + (System.currentTimeMillis() - jCurrentTimeMillis));
            return ax.this.gb;
        }
    }

    private ax() {
    }

    public static ax gb() {
        if (ax == null) {
            synchronized (ax.class) {
                try {
                    if (ax == null) {
                        ax = new ax();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ax;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void pFY(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ED.gb("pagm_device_info", com.bytedance.sdk.openadsdk.mediation.gq.gb.gb()).gb("gaid", str);
    }
}
