package com.bytedance.sdk.openadsdk.cHk;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.component.utils.Ofk;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.pn;
import com.bytedance.sdk.openadsdk.kf.ax;
import com.bytedance.sdk.openadsdk.kf.gb.gq;
import com.bytedance.sdk.openadsdk.utils.MW;
import com.smartdigimkt.m6.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class pFY {
    private static volatile pFY gb;
    private final ConcurrentHashMap<String, com.bytedance.sdk.openadsdk.YM.gb> pFY = new ConcurrentHashMap<>();
    private com.bytedance.sdk.openadsdk.YM.gb ax = null;
    private volatile boolean gq = false;
    private volatile HandlerThread jK = null;
    private volatile Handler cHk = null;
    private String Czi = "";
    private int Ofk = 0;
    private volatile long id = 0;
    private final Runnable LQ = new Runnable() { // from class: com.bytedance.sdk.openadsdk.cHk.pFY.6
        @Override // java.lang.Runnable
        public void run() {
            try {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    if (gb.gb().jK()) {
                        Set<String> setKeySet = pFY.this.pFY.keySet();
                        if (setKeySet.size() > pFY.this.Ofk) {
                            pFY.this.Ofk = setKeySet.size();
                        }
                        HashSet hashSet = new HashSet(5);
                        ArrayList arrayList = new ArrayList(setKeySet.size());
                        arrayList.addAll(pFY.this.pFY.values());
                        Collections.sort(arrayList);
                        for (int i = 0; i < arrayList.size() && i < 5; i++) {
                            hashSet.add(((com.bytedance.sdk.openadsdk.YM.gb) arrayList.get(i)).pFY());
                        }
                        try {
                            for (String str : setKeySet) {
                                com.bytedance.sdk.openadsdk.YM.gb gbVar = (com.bytedance.sdk.openadsdk.YM.gb) pFY.this.pFY.get(str);
                                if (gbVar != null) {
                                    JSONObject jSONObjectGb = gbVar.gb(jSONObject2);
                                    if (hashSet.contains(str)) {
                                        jSONObject.put(str, jSONObjectGb);
                                    }
                                }
                            }
                            jSONObject.put("common", jSONObject2);
                        } catch (JSONException e) {
                            CJb.ax(e.getMessage(), new Object[0]);
                        }
                    } else {
                        try {
                            if (pFY.this.ax != null) {
                                jSONObject.put("common", pFY.this.ax.gb(jSONObject2));
                            }
                        } catch (JSONException e2) {
                            CJb.ax(e2.getMessage(), new Object[0]);
                        }
                    }
                } catch (Throwable th) {
                    CJb.ax(th.getMessage(), new Object[0]);
                }
                pFY.this.Czi = jSONObject.toString();
                pFY pfy = pFY.this;
                pfy.gb(pfy.LQ, gb.gb().gq());
            } catch (OutOfMemoryError e3) {
                CJb.ax(e3.getMessage(), new Object[0]);
            }
        }
    };

    private Handler ax() {
        if (this.jK == null || !this.jK.isAlive()) {
            synchronized (pn.class) {
                try {
                    if (this.jK == null || !this.jK.isAlive()) {
                        this.jK = Ofk.gb("csj_feature", -1);
                        this.cHk = new Handler(this.jK.getLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (this.cHk == null) {
            synchronized (pn.class) {
                try {
                    if (this.cHk == null) {
                        this.cHk = new Handler(this.jK.getLooper());
                    }
                } finally {
                }
            }
        }
        return this.cHk;
    }

    private void gq() {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - this.id > 10000) {
            ax.gb("track_feature_result", false, new com.bytedance.sdk.openadsdk.kf.pFY() { // from class: com.bytedance.sdk.openadsdk.cHk.pFY.1
                @Override // com.bytedance.sdk.openadsdk.kf.pFY
                @Nullable
                public com.bytedance.sdk.openadsdk.kf.gb.ax getLogStats() throws Exception {
                    pFY.this.id = jElapsedRealtime;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("msg", String.valueOf(pFY.this.Ofk));
                    return gq.pFY().gb("track_feature_result").pFY(jSONObject.toString());
                }
            });
        }
    }

    private void jK() {
        if (this.gq) {
            return;
        }
        this.gq = true;
        gb(this.LQ, gb.gb().gq());
    }

    public void pFY() {
        try {
            if (gb.gb().ax()) {
                gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.cHk.pFY.7
                    @Override // java.lang.Runnable
                    public void run() {
                        if (gb.gb().jK()) {
                            Iterator it = pFY.this.pFY.keySet().iterator();
                            while (it.hasNext()) {
                                com.bytedance.sdk.openadsdk.YM.gb gbVar = (com.bytedance.sdk.openadsdk.YM.gb) pFY.this.pFY.get((String) it.next());
                                if (gbVar != null) {
                                    gbVar.gb();
                                }
                            }
                            return;
                        }
                        if (pFY.this.ax != null) {
                            pFY.this.ax.gb();
                        }
                    }
                });
            }
        } catch (OutOfMemoryError e) {
            CJb.ax(e.getMessage(), new Object[0]);
        }
    }

    private pFY() {
    }

    private void gb(Runnable runnable) {
        if (MW.gb || runnable == null) {
            return;
        }
        try {
            ax().post(runnable);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(Runnable runnable, long j) {
        if (MW.gb || runnable == null) {
            return;
        }
        try {
            ax().postDelayed(runnable, j);
        } catch (Throwable unused) {
        }
    }

    public static pFY gb() {
        if (gb == null) {
            synchronized (com.bytedance.sdk.openadsdk.core.ax.class) {
                try {
                    if (gb == null) {
                        gb = new pFY();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return gb;
    }

    public void gb(JSONObject jSONObject) {
        if (gb.gb().ax()) {
            try {
                jSONObject.put("feature_data", this.Czi);
                gq();
            } catch (JSONException e) {
                CJb.ax(e.getMessage(), new Object[0]);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(@NonNull String str, @NonNull String str2, String str3) {
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && gb.gb().ax()) {
                jK();
                if (gb.gb().jK()) {
                    com.bytedance.sdk.openadsdk.YM.gb gbVar = this.pFY.get(str2);
                    if (gbVar == null) {
                        gbVar = new com.bytedance.sdk.openadsdk.YM.gb(str2);
                    }
                    gbVar.gb(str, str3);
                    this.pFY.put(str2, gbVar);
                    return;
                }
                if (this.ax == null) {
                    this.ax = new com.bytedance.sdk.openadsdk.YM.gb(str2);
                }
                this.ax.gb(str, str3);
            }
        } catch (OutOfMemoryError e) {
            CJb.ax(e.getMessage(), new Object[0]);
        }
    }

    public void gb(@NonNull final String str, @NonNull final String str2, final String str3, String str4) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || !gb.gb().ax()) {
            return;
        }
        if (!"show".equals(str) && !"click".equals(str) && !"dislike".equals(str)) {
            if (gb.gb().fw()) {
                if (TextUtils.isEmpty(str4)) {
                    return;
                }
                if (!"rewarded_video".equals(str4) && !"fullscreen_interstitial_ad".equals(str4) && !"open_ad".equals(str4)) {
                    return;
                }
            }
            if ("feed_play".equals(str) || "feed_pause".equals(str) || "feed_continue".equals(str) || "feed_over".equals(str) || "feed_break".equals(str) || a.r.h.equals(str)) {
                gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.cHk.pFY.3
                    @Override // java.lang.Runnable
                    public void run() {
                        pFY.this.gb(str, str2, str3);
                    }
                });
                return;
            }
            return;
        }
        gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.cHk.pFY.2
            @Override // java.lang.Runnable
            public void run() {
                pFY.this.gb(str, str2, str3);
            }
        });
    }

    public void gb(@NonNull final String str, final bwT bwt) {
        if (!TextUtils.isEmpty(str) && gb.gb().ax() && bwT.jK(bwt)) {
            if (!gb.gb().fw() || bwt.qX() == 8 || bwt.qX() == 7 || bwt.qX() == 3) {
                if ("videoPercent30".equals(str) || "videoForceBreak".equals(str)) {
                    gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.cHk.pFY.4
                        @Override // java.lang.Runnable
                        public void run() {
                            String strDy = bwt.Dy();
                            String strFx = bwt.fx();
                            if (TextUtils.isEmpty(strDy)) {
                                return;
                            }
                            pFY.this.gb(str, strDy, strFx);
                        }
                    });
                }
            }
        }
    }

    public void gb(@NonNull final String str, final bwT bwt, final String str2) {
        if (TextUtils.isEmpty(str) || !gb.gb().ax()) {
            return;
        }
        if ("landingStart".equals(str) || "landingFinish".equals(str) || "landingContinue".equals(str) || "landingPause".equals(str)) {
            gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.cHk.pFY.5
                @Override // java.lang.Runnable
                public void run() {
                    bwT bwt2 = bwt;
                    if (bwt2 == null || TextUtils.isEmpty(bwt2.Dy())) {
                        return;
                    }
                    pFY.this.gb(str, bwt.Dy(), bwt.fx() + str2);
                }
            });
        }
    }
}
