package com.bytedance.sdk.component.Ofk;

import com.bytedance.sdk.component.Ofk.gb;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class cHk extends jK {
    private static volatile ThreadPoolExecutor Czi;
    private static volatile ScheduledExecutorService Is;
    private static volatile ThreadPoolExecutor LQ;
    private static volatile ThreadPoolExecutor Ofk;
    private static volatile ThreadPoolExecutor cHk;
    private static volatile ThreadPoolExecutor id;
    private static volatile ThreadPoolExecutor jK;
    public static ax pFY;
    public static final int gb = Runtime.getRuntime().availableProcessors();
    public static int ax = 120;
    public static boolean gq = true;

    public static ExecutorService ax() {
        return gb(10);
    }

    public static void gb(Ofk ofk) {
        if (jK == null) {
            pFY();
        }
        if (ofk == null || jK == null) {
            return;
        }
        jK.execute(ofk);
    }

    public static ExecutorService gq() {
        if (Ofk == null) {
            synchronized (cHk.class) {
                try {
                    if (Ofk == null) {
                        gb gbVarGb = new gb.C0208gb().gb("log").pFY(10).gb(4).gb(20L).gb(TimeUnit.SECONDS).gb(new PriorityBlockingQueue()).gb(Ofk()).gb(jK.gb().createThreadFactory(10, "log")).gb();
                        Ofk = gbVarGb;
                        gbVarGb.allowCoreThreadTimeOut(true);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Ofk;
    }

    public static ExecutorService jK() {
        if (LQ == null) {
            synchronized (cHk.class) {
                try {
                    if (LQ == null) {
                        gb gbVarGb = new gb.C0208gb().gb("aidl").pFY(10).gb(2).gb(30L).gb(TimeUnit.SECONDS).gb(new PriorityBlockingQueue()).gb(Ofk()).gb(jK.gb().createThreadFactory(10, "aidl")).gb();
                        LQ = gbVarGb;
                        gbVarGb.allowCoreThreadTimeOut(true);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return LQ;
    }

    public static ExecutorService pFY() {
        if (jK == null) {
            synchronized (cHk.class) {
                try {
                    if (jK == null) {
                        jK = new gb.C0208gb().gb("init").gb(0).pFY(10).gb(5L).gb(TimeUnit.SECONDS).gb(new SynchronousQueue()).gb(Ofk()).gb(jK.gb().createThreadFactory(10, "init")).gb();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return jK;
    }

    public static boolean Czi() {
        return gq;
    }

    public static ExecutorService LQ() {
        if (id == null) {
            synchronized (cHk.class) {
                try {
                    if (id == null) {
                        gb gbVarGb = new gb.C0208gb().gb("computation").gb(3).pFY(10).gb(20L).gb(TimeUnit.SECONDS).gb(new PriorityBlockingQueue()).gb(Ofk()).gb(jK.gb().createThreadFactory(10, "computation")).gb();
                        id = gbVarGb;
                        gbVarGb.allowCoreThreadTimeOut(true);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return id;
    }

    public static RejectedExecutionHandler Ofk() {
        return new RejectedExecutionHandler() { // from class: com.bytedance.sdk.component.Ofk.cHk.1
            @Override // java.util.concurrent.RejectedExecutionHandler
            public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            }
        };
    }

    public static void ax(Ofk ofk) {
        if (Ofk == null) {
            gq();
        }
        if (ofk == null || Ofk == null) {
            return;
        }
        Ofk.execute(ofk);
    }

    public static ScheduledExecutorService cHk() {
        if (Is == null) {
            synchronized (cHk.class) {
                try {
                    if (Is == null) {
                        Is = Executors.newSingleThreadScheduledExecutor(jK.gb().createThreadFactory(5, "scheduled"));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Is;
    }

    public static ax id() {
        return pFY;
    }

    public static ExecutorService gb(int i) {
        if (cHk == null) {
            synchronized (cHk.class) {
                try {
                    if (cHk == null) {
                        gb gbVarGb = new gb.C0208gb().gb("io").gb(2).pFY(i).gb(20L).gb(TimeUnit.SECONDS).gb(new LinkedBlockingQueue()).gb(Ofk()).gb(jK.gb().createThreadFactory(i, "io")).gb();
                        cHk = gbVarGb;
                        gbVarGb.allowCoreThreadTimeOut(true);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return cHk;
    }

    public static void ax(Ofk ofk, int i) {
        if (ofk != null) {
            ofk.setPriority(i);
        }
        gq(ofk);
    }

    public static void ax(int i) {
        ax = i;
    }

    public static void pFY(Ofk ofk) {
        if (cHk == null) {
            ax();
        }
        if (cHk != null) {
            cHk.execute(ofk);
        }
    }

    public static void gq(Ofk ofk) {
        if (LQ == null) {
            jK();
        }
        if (ofk == null || LQ == null) {
            return;
        }
        LQ.execute(ofk);
    }

    public static void jK(Ofk ofk) {
        if (Czi == null) {
            pFY(5);
        }
        if (ofk == null || Czi == null) {
            return;
        }
        Czi.execute(ofk);
    }

    public static void pFY(Ofk ofk, int i) {
        if (ofk != null) {
            ofk.setPriority(i);
        }
        ax(ofk);
    }

    public static void gb(Ofk ofk, int i) {
        pFY(ofk);
    }

    public static void gb(Ofk ofk, int i, int i2) {
        if (cHk == null) {
            gb(i2);
        }
        if (ofk == null || cHk == null) {
            return;
        }
        ofk.setPriority(i);
        cHk.execute(ofk);
    }

    public static ExecutorService pFY(int i) {
        if (Czi == null) {
            synchronized (cHk.class) {
                try {
                    if (Czi == null) {
                        gb gbVarGb = new gb.C0208gb().gb("ad").gb(2).pFY(i).gb(20L).gb(TimeUnit.SECONDS).gb(new LinkedBlockingQueue()).gb(Ofk()).gb(jK.gb().createThreadFactory(i, "ad")).gb();
                        Czi = gbVarGb;
                        gbVarGb.allowCoreThreadTimeOut(true);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Czi;
    }

    public static void gb(boolean z) {
        gq = z;
    }

    public static void gb(ax axVar) {
        pFY = axVar;
    }
}
