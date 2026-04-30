package com.bytedance.sdk.openadsdk.common;

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebView;
import com.bytedance.sdk.component.utils.rpe;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.utils.UF;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class gq implements rpe.gb {
    private int BPf;
    private String CJb;
    private int Db;
    private long LQ;
    private float Ofk;
    private boolean YM;
    private WebView ax;
    private final bwT gb;
    private final com.bytedance.sdk.component.id.cHk gq;
    private int id;
    private ax jK;
    private long kf;
    private final boolean pFY;
    private boolean pn;
    private String cHk = "landingpage";
    private final Handler Czi = new rpe(com.bytedance.sdk.openadsdk.core.pn.pFY().getLooper(), this);
    private final AtomicBoolean Is = new AtomicBoolean(false);
    private Pattern Rct = null;
    private long fw = -1;
    private final List<Integer> ZMn = new ArrayList();

    private int Czi() {
        try {
            return this.ax.copyBackForwardList().getCurrentIndex() + 1;
        } catch (Throwable unused) {
            return 0;
        }
    }

    private void Ofk() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("loading_show_interval", SystemClock.elapsedRealtime() - this.fw);
            jSONObject.put("loading_show_timestamp", this.kf);
            WebView webView = this.ax;
            jSONObject.put("arbi_current_url", webView != null ? webView.getUrl() : "");
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.openadsdk.gq.ax.pFY(this.gb, this.cHk, jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean cHk() {
        return Czi() > 0 && !this.Is.get();
    }

    private void gq() {
        Handler handler = this.Czi;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jK() {
        this.pn = false;
        if (this.Is.getAndSet(true)) {
            return;
        }
        this.LQ = SystemClock.elapsedRealtime();
        this.kf = System.currentTimeMillis();
        Ofk();
        if (this.jK == null) {
            return;
        }
        WebView webView = this.ax;
        if (webView != null) {
            this.CJb = webView.getUrl();
        }
        this.jK.setVisibility(0);
        this.jK.gb(this.gb);
        this.jK.gb();
        this.jK.setAlpha(this.Ofk);
        this.jK.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.common.gq.3
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/common/gq$3;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                CreativeInfoManager.onViewTouched(h.u, view, motionEvent);
                return safedk_gq$3_onTouch_2c16dc32b737ce7154f792827c3584d5(view, motionEvent);
            }

            public boolean safedk_gq$3_onTouch_2c16dc32b737ce7154f792827c3584d5(View p0, MotionEvent p1) {
                return true;
            }
        });
        gq();
        ax();
    }

    private void pFY() {
        com.bytedance.sdk.component.id.cHk chk = this.gq;
        if (chk != null) {
            this.ax = chk.getWebView();
            View arbitrageLoadingView = this.gq.getArbitrageLoadingView();
            if (arbitrageLoadingView instanceof ax) {
                this.jK = (ax) arbitrageLoadingView;
            }
        }
        this.id = com.bytedance.sdk.openadsdk.core.settings.Db.Bt().eff();
        this.Ofk = com.bytedance.sdk.openadsdk.core.settings.Db.Bt().osh();
    }

    public void ax(WebView webView, String str, boolean z) {
        this.ZMn.clear();
        this.YM = z;
        if (z) {
            this.pn = true;
        }
        this.BPf = Czi();
    }

    public gq(bwT bwt, com.bytedance.sdk.component.id.cHk chk, String str, boolean z) {
        this.gb = bwt;
        this.gq = chk;
        this.pFY = z;
        pFY();
    }

    public void gb(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.cHk = str;
    }

    public void gb(WebView webView, String str, boolean z) {
        if (z && cHk()) {
            gb();
        }
    }

    private void ax() {
        Handler handler = this.Czi;
        if (handler != null) {
            handler.sendEmptyMessageDelayed(1, this.id);
        }
    }

    public void gb(WebView webView, String str) {
        bwT bwt = this.gb;
        if (bwt == null || !com.bytedance.sdk.component.id.pFY.gb(bwt.CJb().pFY(), str)) {
            return;
        }
        this.Db++;
        com.bytedance.sdk.component.utils.id.pFY().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.gq.1
            @Override // java.lang.Runnable
            public void run() {
                if (gq.this.cHk()) {
                    gq.this.gb();
                }
            }
        });
    }

    public void pFY(WebView webView, String str, boolean z) {
        if (!z || this.jK == null) {
            return;
        }
        gb(1);
    }

    public void gb(WebView webView, int i) {
        ax axVar = this.jK;
        if (axVar != null) {
            axVar.gb(i);
        }
        if (this.YM) {
            if (gb(i, 30)) {
                gb(30, webView);
            }
            if (gb(i, 50)) {
                gb(50, webView);
            }
            if (gb(i, 70)) {
                gb(70, webView);
            }
        }
        if (this.jK == null || i != 100) {
            return;
        }
        gb(1);
    }

    public void gb() {
        if (UF.cHk()) {
            jK();
        } else {
            com.bytedance.sdk.component.utils.id.pFY().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.gq.2
                @Override // java.lang.Runnable
                public void run() {
                    gq.this.jK();
                }
            });
        }
    }

    private void gb(final int i) {
        WebView webView = this.ax;
        if (webView != null && i == 1) {
            String url = webView.getUrl();
            if (TextUtils.isEmpty(url) || url.equals(this.CJb)) {
                return;
            }
        }
        com.bytedance.sdk.component.utils.id.pFY().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.gq.4
            @Override // java.lang.Runnable
            public void run() {
                if (gq.this.jK != null) {
                    gq.this.Is.set(false);
                    gq.this.jK.gb(gq.this.gb, gq.this.cHk, i, gq.this.CJb, gq.this.LQ, gq.this.pn, gq.this.Db, gq.this.kf);
                    gq.this.Db = 0;
                }
            }
        });
        gq();
    }

    @Override // com.bytedance.sdk.component.utils.rpe.gb
    public void gb(Message message) {
        if (message.what == 1) {
            gb(0);
        }
    }

    public void gb(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            this.fw = SystemClock.elapsedRealtime();
        }
    }

    private boolean gb(int i, int i2) {
        if (i < i2 || this.ZMn.contains(Integer.valueOf(i2)) || this.BPf < 2) {
            return false;
        }
        this.ZMn.add(Integer.valueOf(i2));
        return true;
    }

    private void gb(int i, WebView webView) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("load_progress", i);
            jSONObject.put("progress_timestamp", System.currentTimeMillis());
            jSONObject.put("arbi_current_url", webView.getUrl());
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.openadsdk.gq.ax.ax(this.gb, this.cHk, jSONObject);
    }
}
