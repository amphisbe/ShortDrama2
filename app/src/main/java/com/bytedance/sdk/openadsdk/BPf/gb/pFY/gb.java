package com.bytedance.sdk.openadsdk.BPf.gb.pFY;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.component.Ofk.Ofk;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.settings.Db;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.UF;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class gb {
    private static volatile gb gq;
    private AtomicLong gb = new AtomicLong(0);
    private int pFY = 0;
    private String ax = "";

    public static gb gb() {
        if (gq == null) {
            synchronized (gb.class) {
                try {
                    if (gq == null) {
                        gb gbVar = new gb();
                        gq = gbVar;
                        gbVar.ax();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return gq;
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.BPf.gb.pFY.gb$gb, reason: collision with other inner class name */
    public static class CallableC0233gb implements Callable<String> {
        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
        public String call() throws Exception {
            try {
                AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(ZMn.gb());
                if (!advertisingIdInfo.isLimitAdTrackingEnabled()) {
                    return advertisingIdInfo.getId();
                }
                return "";
            } catch (Throwable unused) {
                return "";
            }
        }
    }

    private gb() {
    }

    public boolean ax() {
        return Db.Bt().lK("gaid");
    }

    public String pFY() {
        if (ax()) {
            return this.ax;
        }
        return "";
    }

    public void gb(String str) {
        this.ax = str;
    }

    public void gb(boolean z) {
        if (this.pFY == 1 || !TextUtils.isEmpty(pFY())) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (z || this.gb.get() <= jElapsedRealtime) {
            this.gb.set(jElapsedRealtime + 300000);
            UF.gb((Ofk) new DeviceUtils.ax());
        }
    }

    public void gb(int i) {
        this.pFY = i;
    }

    public void gb(JSONObject jSONObject) {
        if (!ax() || jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("gaid", this.ax);
        } catch (JSONException unused) {
        }
    }
}
