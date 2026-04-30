package com.bytedance.sdk.openadsdk.utils;

import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.sdk.component.Ofk.ax.cHk;
import com.smartdigimkt.q0.b;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class UF {
    private static volatile com.bytedance.sdk.component.Ofk.ax.cHk Czi;
    private static volatile com.bytedance.sdk.component.Ofk.ax.cHk Is;
    private static volatile com.bytedance.sdk.component.Ofk.ax.cHk LQ;
    private static volatile com.bytedance.sdk.component.Ofk.ax.cHk Ofk;
    private static volatile com.bytedance.sdk.component.Ofk.ax.cHk ax;
    private static volatile com.bytedance.sdk.component.Ofk.ax.cHk cHk;
    private static volatile ThreadPoolExecutor gb;
    private static volatile com.bytedance.sdk.component.Ofk.ax.cHk gq;
    private static volatile com.bytedance.sdk.component.Ofk.ax.cHk id;
    private static volatile com.bytedance.sdk.component.Ofk.ax.cHk jK;
    private static volatile boolean pFY;

    public static ExecutorService ax() {
        return Rct() ? BPf() : com.bytedance.sdk.component.Ofk.cHk.ax();
    }

    public static ScheduledExecutorService gb() {
        return com.bytedance.sdk.component.Ofk.cHk.cHk();
    }

    public static ExecutorService gq() {
        return Rct() ? kf() : com.bytedance.sdk.component.Ofk.cHk.gq();
    }

    public static ExecutorService jK() {
        return Rct() ? id() : com.bytedance.sdk.component.Ofk.cHk.pFY();
    }

    public static ExecutorService pFY() {
        return Rct() ? ZMn() : com.bytedance.sdk.component.Ofk.cHk.LQ();
    }

    static {
        com.bytedance.sdk.component.Ofk.ax.ax.gb(new com.bytedance.sdk.component.Ofk.ax.gb() { // from class: com.bytedance.sdk.openadsdk.utils.UF.1
            @Override // com.bytedance.sdk.component.Ofk.ax.gb
            public void gb(com.bytedance.sdk.component.Ofk.ax.cHk chk, com.bytedance.sdk.component.Ofk.ax.pFY pfy) {
                pfy.pFY();
                new RuntimeException();
            }
        });
        gb = null;
        pFY = false;
    }

    private static com.bytedance.sdk.component.Ofk.ax.cHk BPf() {
        com.bytedance.sdk.component.Ofk.ax.cHk chk;
        com.bytedance.sdk.component.Ofk.ax.cHk chk2 = Is;
        if (!gb(chk2)) {
            return chk2;
        }
        synchronized (UF.class) {
            try {
                if (gb(Is)) {
                    try {
                        Is = gb("imgdisk", Is);
                    } catch (Throwable th) {
                        th.getMessage();
                    }
                }
                chk = Is;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return chk;
    }

    private static ThreadPoolExecutor Db() {
        int iWQM;
        if (gb == null) {
            synchronized (UF.class) {
                try {
                    if (gb == null) {
                        if (com.bytedance.sdk.openadsdk.core.settings.Db.Id()) {
                            iWQM = com.bytedance.sdk.openadsdk.core.settings.Db.Bt().wQM();
                            pFY = true;
                        } else {
                            iWQM = 4;
                        }
                        gb = new ThreadPoolExecutor(iWQM, Integer.MAX_VALUE, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return gb;
    }

    public static com.bytedance.sdk.component.Ofk.ax.cHk Is() {
        com.bytedance.sdk.component.Ofk.ax.cHk chk;
        com.bytedance.sdk.component.Ofk.ax.cHk chk2 = LQ;
        if (!gb(chk2)) {
            return chk2;
        }
        synchronized (UF.class) {
            try {
                if (gb(LQ)) {
                    try {
                        LQ = gb("net", LQ);
                    } catch (Throwable th) {
                        th.getMessage();
                    }
                }
                chk = LQ;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return chk;
    }

    public static com.bytedance.sdk.component.Ofk.ax.cHk LQ() {
        com.bytedance.sdk.component.Ofk.ax.cHk chk;
        com.bytedance.sdk.component.Ofk.ax.cHk chk2 = id;
        if (!gb(chk2)) {
            return chk2;
        }
        synchronized (UF.class) {
            try {
                if (gb(id)) {
                    try {
                        id = gb("express", id);
                    } catch (Throwable th) {
                        th.getMessage();
                    }
                }
                chk = id;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return chk;
    }

    private static com.bytedance.sdk.component.Ofk.ax.cHk YM() {
        com.bytedance.sdk.component.Ofk.ax.cHk chk;
        com.bytedance.sdk.component.Ofk.ax.cHk chk2 = jK;
        if (!gb(chk2)) {
            return chk2;
        }
        synchronized (UF.class) {
            try {
                if (gb(jK)) {
                    try {
                        jK = gb("aidl", jK);
                    } catch (Throwable th) {
                        th.getMessage();
                    }
                }
                chk = jK;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return chk;
    }

    private static com.bytedance.sdk.component.Ofk.ax.cHk ZMn() {
        com.bytedance.sdk.component.Ofk.ax.cHk chk;
        com.bytedance.sdk.component.Ofk.ax.cHk chk2 = Ofk;
        if (!gb(chk2)) {
            return chk2;
        }
        synchronized (UF.class) {
            try {
                if (gb(Ofk)) {
                    try {
                        Ofk = gb("image", Ofk);
                    } catch (Throwable th) {
                        th.getMessage();
                    }
                }
                chk = Ofk;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return chk;
    }

    private static com.bytedance.sdk.component.Ofk.ax.cHk fw() {
        com.bytedance.sdk.component.Ofk.ax.cHk chk;
        com.bytedance.sdk.component.Ofk.ax.cHk chk2 = Czi;
        if (!gb(chk2)) {
            return chk2;
        }
        synchronized (UF.class) {
            try {
                if (gb(Czi)) {
                    try {
                        Czi = gb("io", Czi);
                    } catch (Throwable th) {
                        th.getMessage();
                    }
                }
                chk = Czi;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return chk;
    }

    public static void gb(Runnable runnable) {
        if (runnable == null || MW.gb) {
            return;
        }
        if (cHk()) {
            runnable.run();
        } else {
            com.bytedance.sdk.openadsdk.core.pn.ax().post(runnable);
        }
    }

    public static com.bytedance.sdk.component.Ofk.ax.cHk id() {
        com.bytedance.sdk.component.Ofk.ax.cHk chk;
        com.bytedance.sdk.component.Ofk.ax.cHk chk2 = cHk;
        if (!gb(chk2)) {
            return chk2;
        }
        synchronized (UF.class) {
            try {
                if (gb(cHk)) {
                    try {
                        cHk = gb(b.O, cHk);
                    } catch (Throwable th) {
                        th.getMessage();
                    }
                }
                chk = cHk;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return chk;
    }

    private static com.bytedance.sdk.component.Ofk.ax.cHk kf() {
        com.bytedance.sdk.component.Ofk.ax.cHk chk;
        com.bytedance.sdk.component.Ofk.ax.cHk chk2 = gq;
        if (!gb(chk2)) {
            return chk2;
        }
        synchronized (UF.class) {
            try {
                if (gb(gq)) {
                    try {
                        gq = gb("log", gq);
                    } catch (Throwable th) {
                        th.getMessage();
                    }
                }
                chk = gq;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return chk;
    }

    private static ThreadPoolExecutor pn() {
        com.bytedance.sdk.component.Ofk.ax.cHk chk;
        com.bytedance.sdk.component.Ofk.ax.cHk chk2 = ax;
        if (!gb(chk2)) {
            return chk2;
        }
        synchronized (UF.class) {
            try {
                if (gb(ax)) {
                    try {
                        ax = gb("ad", ax);
                    } catch (Throwable th) {
                        th.getMessage();
                    }
                }
                chk = ax;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return chk;
    }

    public static boolean Czi() {
        String str;
        if (Rct()) {
            str = "pag_log";
        } else {
            str = "csj_log";
        }
        String name = Thread.currentThread().getName();
        if (TextUtils.isEmpty(name)) {
            return false;
        }
        return name.startsWith(str);
    }

    public static ExecutorService Ofk() {
        if (Rct()) {
            return fw();
        }
        return com.bytedance.sdk.component.Ofk.cHk.ax();
    }

    public static boolean Rct() {
        if (com.bytedance.sdk.openadsdk.core.settings.Db.Id()) {
            return com.bytedance.sdk.openadsdk.core.settings.Db.Bt().WM();
        }
        return true;
    }

    public static boolean cHk() {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            return true;
        }
        return false;
    }

    public static void ax(final com.bytedance.sdk.component.Ofk.Ofk ofk) {
        if (ofk == null || MW.gb) {
            return;
        }
        if (Rct()) {
            kf().execute(new com.bytedance.sdk.component.Ofk.ax.pFY(ofk.getName()) { // from class: com.bytedance.sdk.openadsdk.utils.UF.5
                @Override // java.lang.Runnable
                public void run() {
                    ofk.run();
                }
            });
        } else {
            com.bytedance.sdk.component.Ofk.cHk.ax(ofk);
        }
    }

    public static void gq(final com.bytedance.sdk.component.Ofk.Ofk ofk) {
        if (ofk == null || MW.gb) {
            return;
        }
        if (Rct()) {
            pn().execute(new com.bytedance.sdk.component.Ofk.ax.pFY(ofk.getName()) { // from class: com.bytedance.sdk.openadsdk.utils.UF.7
                @Override // java.lang.Runnable
                public void run() {
                    ofk.run();
                }
            });
        } else {
            com.bytedance.sdk.component.Ofk.cHk.jK(ofk);
        }
    }

    public static void jK(final com.bytedance.sdk.component.Ofk.Ofk ofk) {
        if (MW.gb) {
            return;
        }
        if (Rct()) {
            pn().execute(new com.bytedance.sdk.component.Ofk.ax.pFY(ofk.getName(), ofk) { // from class: com.bytedance.sdk.openadsdk.utils.UF.9
                @Override // java.lang.Runnable
                public void run() {
                    ofk.run();
                }
            });
            return;
        }
        ThreadPoolExecutor threadPoolExecutorDb = Db();
        threadPoolExecutorDb.execute(ofk);
        if (pFY || !com.bytedance.sdk.openadsdk.core.settings.Db.Id()) {
            return;
        }
        pFY = true;
        threadPoolExecutorDb.setCorePoolSize(com.bytedance.sdk.openadsdk.core.settings.Db.Bt().wQM());
    }

    public static void pFY(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.pn.ax().removeCallbacks(runnable);
    }

    public static void pFY(final com.bytedance.sdk.component.Ofk.Ofk ofk) {
        if (MW.gb) {
            return;
        }
        if (Rct()) {
            fw().execute(new com.bytedance.sdk.component.Ofk.ax.pFY(ofk.getName()) { // from class: com.bytedance.sdk.openadsdk.utils.UF.3
                @Override // java.lang.Runnable
                public void run() {
                    ofk.run();
                }
            });
        } else {
            com.bytedance.sdk.component.Ofk.cHk.pFY(ofk);
        }
    }

    public static void gb(final com.bytedance.sdk.component.Ofk.Ofk ofk) {
        if (MW.gb) {
            return;
        }
        if (Rct()) {
            id().execute(new com.bytedance.sdk.component.Ofk.ax.pFY(ofk.getName()) { // from class: com.bytedance.sdk.openadsdk.utils.UF.2
                @Override // java.lang.Runnable
                public void run() {
                    ofk.run();
                }
            });
        } else {
            com.bytedance.sdk.component.Ofk.cHk.gb(ofk);
        }
    }

    public static void ax(final com.bytedance.sdk.component.Ofk.Ofk ofk, int i) {
        if (ofk == null || MW.gb) {
            return;
        }
        if (Rct()) {
            YM().execute(new com.bytedance.sdk.component.Ofk.ax.pFY(ofk.getName()) { // from class: com.bytedance.sdk.openadsdk.utils.UF.8
                @Override // java.lang.Runnable
                public void run() {
                    ofk.run();
                }
            });
        } else {
            com.bytedance.sdk.component.Ofk.cHk.ax(ofk, i);
        }
    }

    public static void pFY(final com.bytedance.sdk.component.Ofk.Ofk ofk, int i) {
        if (ofk == null || MW.gb) {
            return;
        }
        if (Rct()) {
            com.bytedance.sdk.component.Ofk.ax.pFY pfy = new com.bytedance.sdk.component.Ofk.ax.pFY(ofk.getName()) { // from class: com.bytedance.sdk.openadsdk.utils.UF.6
                @Override // java.lang.Runnable
                public void run() {
                    ofk.run();
                }
            };
            pfy.gb(i);
            kf().execute(pfy);
            return;
        }
        com.bytedance.sdk.component.Ofk.cHk.pFY(ofk, i);
    }

    public static void gb(final com.bytedance.sdk.component.Ofk.Ofk ofk, int i) {
        if (ofk == null || MW.gb) {
            return;
        }
        if (Rct()) {
            com.bytedance.sdk.component.Ofk.ax.pFY pfy = new com.bytedance.sdk.component.Ofk.ax.pFY(ofk.getName()) { // from class: com.bytedance.sdk.openadsdk.utils.UF.4
                @Override // java.lang.Runnable
                public void run() {
                    ofk.run();
                }
            };
            pfy.gb(i);
            fw().execute(pfy);
            return;
        }
        com.bytedance.sdk.component.Ofk.cHk.gb(ofk, 5, i);
    }

    private static cHk.gb pFY(String str) {
        cHk.gb gbVar;
        if (TextUtils.isEmpty(str)) {
            str = "unknown";
        }
        gbVar = new cHk.gb();
        str.getClass();
        switch (str) {
            case "express":
                return gbVar.gb(str).gb(2).pFY(4).ax(0).gb(10000L).gb(true).jK(-1).gq(10).pFY(false);
            case "ad":
                return gbVar.gb(str).gb(4).pFY(4).ax(0).gb(20000L).gb(true).jK(-1).gq(10).pFY(false);
            case "io":
                return gbVar.gb(str).gb(4).pFY(10).ax(0).gb(20000L).gb(true).jK(-1).gq(10).pFY(false);
            case "log":
                return gbVar.gb(str).gb(4).pFY(6).ax(2).gb(20000L).gb(true).jK(-1).gq(10).pFY(false);
            case "net":
                return gbVar.gb(str).gb(10).pFY(10).ax(0).gb(10000L).gb(true).jK(-1).gq(10).pFY(false);
            case "aidl":
                return gbVar.gb(str).gb(2).pFY(4).ax(0).gb(10000L).gb(true).jK(-1).gq(10).pFY(false);
            case "cache":
                return gbVar.gb(str).gb(0).pFY(0).ax(0).gb(5000L).gb(true).jK(-1).gq(20).pFY(false);
            case "image":
                return gbVar.gb(str).gb(3).pFY(3).ax(0).gb(20000L).gb(true).jK(-1).gq(10).pFY(false);
            case "monitor":
                return gbVar.gb(str).gb(2).pFY(2).ax(0).gb(10000L).gb(true).jK(-1).gq(10).pFY(false);
            case "imgdisk":
                return gbVar.gb(str).gb(1).pFY(2).ax(3).gb(10000L).gb(true).jK(-1).gq(10).pFY(false);
            default:
                return gbVar.gb(str).gb(8).pFY(16).ax(2).gb(20000L).gb(true).jK(-1).gq(10).pFY(false);
        }
    }

    public static void gb(com.bytedance.sdk.component.Ofk.ax.pFY pfy) {
        Is().execute(pfy);
    }

    private static boolean gb(com.bytedance.sdk.component.Ofk.ax.cHk chk) {
        if (chk != null) {
            return !chk.gb() && com.bytedance.sdk.openadsdk.core.settings.Db.Id();
        }
        return true;
    }

    private static com.bytedance.sdk.component.Ofk.ax.cHk gb(String str, com.bytedance.sdk.component.Ofk.ax.cHk chk) {
        cHk.gb gbVarGb = gb(str);
        if (chk == null) {
            return gbVarGb.gb();
        }
        chk.gb(gbVarGb);
        return chk;
    }

    private static cHk.gb gb(String str) {
        cHk.gb gbVarPFY = pFY(str);
        try {
            if (com.bytedance.sdk.openadsdk.core.settings.Db.Id()) {
                gbVarPFY.pFY(true);
                JSONObject jSONObjectJCb = com.bytedance.sdk.openadsdk.core.settings.Db.Bt().JCb();
                JSONObject jSONObjectOptJSONObject = jSONObjectJCb != null ? jSONObjectJCb.optJSONObject(str) : null;
                if (jSONObjectOptJSONObject != null) {
                    gbVarPFY.pFY(true);
                    if (jSONObjectOptJSONObject.has("coreSize")) {
                        gbVarPFY.gb(jSONObjectOptJSONObject.optInt("coreSize"));
                    }
                    if (jSONObjectOptJSONObject.has("maxSize")) {
                        gbVarPFY.pFY(jSONObjectOptJSONObject.optInt("maxSize"));
                    }
                    if (jSONObjectOptJSONObject.has("createSize")) {
                        gbVarPFY.ax(jSONObjectOptJSONObject.optInt("createSize"));
                    }
                    if (jSONObjectOptJSONObject.has("keepAlive")) {
                        gbVarPFY.gb(jSONObjectOptJSONObject.optInt("keepAlive"));
                    }
                    if (jSONObjectOptJSONObject.has("allowCoreTimeOut")) {
                        gbVarPFY.gb(jSONObjectOptJSONObject.optBoolean("allowCoreTimeOut"));
                    }
                    if (jSONObjectOptJSONObject.has("reportLogThreshold")) {
                        jSONObjectOptJSONObject.optInt("reportLogThreshold");
                    }
                    if (jSONObjectOptJSONObject.has("logTaskCount")) {
                        jSONObjectOptJSONObject.optInt("logTaskCount");
                        return gbVarPFY;
                    }
                }
            }
        } catch (Throwable th) {
            th.getMessage();
        }
        return gbVarPFY;
    }
}
