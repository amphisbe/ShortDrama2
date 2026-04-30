package com.bytedance.sdk.openadsdk.mediation.Rct.id;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.sdk.component.Ofk.Ofk;
import com.bytedance.sdk.component.Ofk.ax.cHk;
import com.bytedance.sdk.component.Ofk.ax.gq;
import com.bytedance.sdk.component.Ofk.ax.pFY;
import com.bytedance.sdk.openadsdk.api.PAGMUserInfoForSegment;
import com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class gb {
    private static volatile cHk Czi;
    private static volatile cHk Is;
    private static volatile cHk LQ;
    private static volatile cHk Ofk;
    private static volatile ExecutorService Rct;
    private static Handler ax;
    private static volatile cHk cHk;
    private static HandlerThread gb;
    private static volatile cHk gq;
    private static volatile cHk id;
    private static volatile cHk jK;
    private static HandlerThread pFY;

    private static boolean Czi() {
        return Looper.getMainLooper() == Looper.myLooper();
    }

    private static void ax() {
        try {
            HandlerThread handlerThread = new HandlerThread("csj_mediation", -19);
            gb = handlerThread;
            handlerThread.start();
            ax = new Handler(gb.getLooper());
        } catch (Throwable unused) {
        }
    }

    private static boolean cHk() {
        HandlerThread handlerThread = pFY;
        return handlerThread != null && handlerThread.isAlive();
    }

    public static Handler gb() {
        if (!gq()) {
            ax();
        }
        return ax;
    }

    private static boolean gq() {
        HandlerThread handlerThread = gb;
        return (handlerThread == null || !handlerThread.isAlive() || ax == null) ? false : true;
    }

    private static void jK() {
        try {
            HandlerThread handlerThread = new HandlerThread("csj_mediation", -19);
            pFY = handlerThread;
            handlerThread.start();
        } catch (Throwable unused) {
        }
    }

    public static Handler pFY() {
        if (!cHk()) {
            jK();
        }
        return new Handler(pFY.getLooper());
    }

    public static void Czi(final Ofk ofk) {
        kf().execute(new pFY(ofk.getName()) { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.7
            @Override // java.lang.Runnable
            public void run() {
                ofk.run();
            }
        });
    }

    private static ThreadPoolExecutor Db() {
        cHk chk;
        cHk chk2 = id;
        if (!gb(chk2)) {
            return chk2;
        }
        synchronized (gb.class) {
            try {
                if (gb(id)) {
                    try {
                        id = gb("common").gb();
                    } catch (Throwable th) {
                        jK.gq(PAGMUserInfoForSegment.TAG, th.getMessage());
                    }
                }
                chk = id;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return chk;
    }

    private static ThreadPoolExecutor Is() {
        cHk chk;
        cHk chk2 = Czi;
        if (!gb(chk2)) {
            return chk2;
        }
        synchronized (gb.class) {
            try {
                if (gb(Czi)) {
                    try {
                        Czi = gb("wf").gb();
                    } catch (Throwable th) {
                        jK.gq(PAGMUserInfoForSegment.TAG, th.getMessage());
                    }
                }
                chk = Czi;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return chk;
    }

    private static ThreadPoolExecutor LQ() {
        cHk chk;
        cHk chk2 = cHk;
        if (!gb(chk2)) {
            return chk2;
        }
        synchronized (gb.class) {
            try {
                if (gb(cHk)) {
                    try {
                        cHk = gb("cb").gb();
                    } catch (Throwable th) {
                        jK.gq(PAGMUserInfoForSegment.TAG, th.getMessage());
                    }
                }
                chk = cHk;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return chk;
    }

    private static ThreadPoolExecutor Ofk() {
        cHk chk;
        cHk chk2 = gq;
        if (!gb(chk2)) {
            return chk2;
        }
        synchronized (gb.class) {
            try {
                if (gb(gq)) {
                    try {
                        gq = gb("io").gb();
                    } catch (Throwable th) {
                        jK.gq(PAGMUserInfoForSegment.TAG, th.getMessage());
                    }
                }
                chk = gq;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return chk;
    }

    private static ThreadPoolExecutor Rct() {
        cHk chk;
        cHk chk2 = Ofk;
        if (!gb(chk2)) {
            return chk2;
        }
        synchronized (gb.class) {
            try {
                if (gb(Ofk)) {
                    try {
                        Ofk = gb("callback").gb();
                    } catch (Throwable th) {
                        jK.gq(PAGMUserInfoForSegment.TAG, th.getMessage());
                    }
                }
                chk = Ofk;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return chk;
    }

    public static void cHk(final Ofk ofk) {
        pn().execute(new pFY(ofk.getName()) { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.6
            @Override // java.lang.Runnable
            public void run() {
                ofk.run();
            }
        });
    }

    public static void gq(final Ofk ofk) {
        Rct().execute(new pFY(ofk.getName()) { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.4
            @Override // java.lang.Runnable
            public void run() {
                ofk.run();
            }
        });
    }

    private static ThreadPoolExecutor id() {
        cHk chk;
        cHk chk2 = jK;
        if (!gb(chk2)) {
            return chk2;
        }
        synchronized (gb.class) {
            try {
                if (gb(jK)) {
                    try {
                        jK = gb("sb").gb();
                    } catch (Throwable th) {
                        jK.gq(PAGMUserInfoForSegment.TAG, th.getMessage());
                    }
                }
                chk = jK;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return chk;
    }

    private static ThreadPoolExecutor kf() {
        cHk chk;
        cHk chk2 = Is;
        if (!gb(chk2)) {
            return chk2;
        }
        synchronized (gb.class) {
            try {
                if (gb(Is)) {
                    try {
                        Is = gb("logsave").gb();
                    } catch (Throwable th) {
                        jK.gq(PAGMUserInfoForSegment.TAG, th.getMessage());
                    }
                }
                chk = Is;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return chk;
    }

    private static ThreadPoolExecutor pn() {
        cHk chk;
        cHk chk2 = LQ;
        if (!gb(chk2)) {
            return chk2;
        }
        synchronized (gb.class) {
            try {
                if (gb(LQ)) {
                    try {
                        LQ = gb("logupload").gb();
                    } catch (Throwable th) {
                        jK.gq(PAGMUserInfoForSegment.TAG, th.getMessage());
                    }
                }
                chk = LQ;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return chk;
    }

    static {
        ax();
        jK();
    }

    public static void jK(final Ofk ofk) {
        Db().execute(new pFY(ofk.getName()) { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.5
            @Override // java.lang.Runnable
            public void run() {
                ofk.run();
            }
        });
    }

    public static void ax(final Ofk ofk) {
        Is().execute(new pFY(ofk.getName()) { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.3
            @Override // java.lang.Runnable
            public void run() {
                ofk.run();
            }
        });
    }

    public static void gb(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (Czi()) {
            runnable.run();
        } else {
            new Handler(Looper.getMainLooper()).post(runnable);
        }
    }

    public static void pFY(final Ofk ofk) {
        LQ().execute(new pFY(ofk.getName()) { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.2
            @Override // java.lang.Runnable
            public void run() {
                ofk.run();
            }
        });
    }

    private static cHk.gb pFY(String str) {
        cHk.gb gbVar;
        if (TextUtils.isEmpty(str)) {
            str = "unknown";
        }
        gbVar = new cHk.gb();
        str.getClass();
        switch (str) {
            case "logupload":
                return gbVar.gb(str).gb(8).pFY(8).ax(0).gb(30000L).gb(true).jK(-1).gq(0).pFY(false);
            case "common":
                return gbVar.gb(str).gb(8).pFY(8).ax(0).gb(30000L).gb(true).jK(-1).gq(0).pFY(false);
            case "callback":
                return gbVar.gb(str).gb(4).pFY(4).ax(0).gb(30000L).gb(true).jK(-1).gq(0).pFY(false);
            case "cb":
                return gbVar.gb(str).gb(2).pFY(4).ax(0).gb(30000L).gb(true).jK(-1).gq(0).pFY(false);
            case "io":
                return gbVar.gb(str).gb(4).pFY(10).ax(0).gb(20000L).gb(true).jK(-1).gq(0).pFY(false);
            case "sb":
                return gbVar.gb(str).gb(4).pFY(4).ax(0).gb(30000L).gb(true).jK(-1).gq(0).pFY(false);
            case "wf":
                return gbVar.gb(str).gb(8).pFY(8).ax(0).gb(30000L).gb(true).jK(-1).gq(0).pFY(false);
            case "logsave":
                return gbVar.gb(str).gb(8).pFY(8).ax(0).gb(30000L).gb(true).jK(-1).gq(0).pFY(false);
            default:
                return gbVar.gb(str).gb(8).pFY(16).ax(2).gb(20000L).gb(true).jK(-1).gq(0).pFY(false);
        }
    }

    public static void gb(pFY pfy) {
        Ofk().execute(pfy);
    }

    public static void gb(final Ofk ofk) {
        id().execute(new pFY(ofk.getName()) { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.1
            @Override // java.lang.Runnable
            public void run() {
                ofk.run();
            }
        });
    }

    private static cHk.gb gb(String str) {
        cHk.gb gbVarPFY = pFY(str);
        try {
            if (com.bytedance.sdk.openadsdk.mediation.Rct.jK.pFY.gb().ax()) {
                gbVarPFY.pFY(true);
                JSONObject jSONObjectYM = com.bytedance.sdk.openadsdk.mediation.Rct.jK.jK.gb().gq().YM();
                JSONObject jSONObjectOptJSONObject = jSONObjectYM != null ? jSONObjectYM.optJSONObject(str) : null;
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
            jK.pFY(PAGMUserInfoForSegment.TAG, th.getMessage());
        }
        return gbVarPFY;
    }

    private static boolean gb(cHk chk) {
        if (chk != null) {
            return !chk.gb() && com.bytedance.sdk.openadsdk.mediation.Rct.jK.pFY.gb().ax();
        }
        return true;
    }

    public static void pFY(Runnable runnable) {
        if (Rct == null) {
            synchronized (gb.class) {
                try {
                    if (Rct == null) {
                        Rct = Executors.newSingleThreadExecutor(new gq("initm"));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        Rct.execute(runnable);
    }
}
