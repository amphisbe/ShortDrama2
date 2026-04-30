package com.bytedance.sdk.component.adexpress.jK;

import android.app.Activity;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.UiThread;
import com.bytedance.sdk.component.adexpress.pFY.Czi;
import com.bytedance.sdk.component.adexpress.pFY.Db;
import com.bytedance.sdk.component.adexpress.pFY.Is;
import com.bytedance.sdk.component.adexpress.pFY.Ofk;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.component.id.cHk;
import com.bytedance.sdk.component.utils.pn;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class gb implements com.bytedance.sdk.component.adexpress.gb, Is, com.bytedance.sdk.component.adexpress.pFY.gq<cHk>, com.bytedance.sdk.component.adexpress.theme.gb {
    private Context Czi;
    private boolean Db;
    private Ofk Is;
    private volatile Czi LQ;
    private String Ofk;
    private Db Rct;
    protected boolean ax;
    protected JSONObject gb;
    protected cHk gq;
    private String id;
    protected boolean pFY;
    private int pn;
    protected int jK = 8;
    protected AtomicBoolean cHk = new AtomicBoolean(false);

    public abstract void Czi();

    public void LQ() {
    }

    @Override // com.bytedance.sdk.component.adexpress.pFY.gq
    public int ax() {
        return 0;
    }

    public abstract void gb(int i);

    public void id() {
    }

    @Override // com.bytedance.sdk.component.adexpress.pFY.gq
    /* JADX INFO: renamed from: pFY, reason: merged with bridge method [inline-methods] */
    public cHk jK() {
        return gb();
    }

    private cHk Db() {
        return this.Rct.bwT() ? jK.gb().gb(this.Czi, this.Ofk) : jK.gb().pFY(this.Czi, this.Ofk);
    }

    private void Rct() {
        if (this.Czi == null && com.bytedance.sdk.component.adexpress.gq.gb() != null) {
            this.Czi = com.bytedance.sdk.component.adexpress.gq.gb();
        }
        if (this.Czi != null) {
            cHk chkDb = Db();
            this.gq = chkDb;
            if (chkDb == null) {
                this.gq = new cHk(new MutableContextWrapper(this.Czi.getApplicationContext()));
            } else {
                this.pFY = true;
            }
        }
    }

    private int pFY(Activity activity) {
        return activity.hashCode();
    }

    private void pn() {
        if (this.Rct.bwT()) {
            jK.gb().pFY(this.gq);
        } else {
            jK.gb().ax(this.gq);
        }
    }

    public Db Is() {
        return this.Rct;
    }

    public void gb(String str) {
        this.id = str;
    }

    public void gq() {
        if (this.cHk.get()) {
            return;
        }
        this.cHk.set(true);
        Czi();
        if (this.gq.getParent() != null) {
            ((ViewGroup) this.gq.getParent()).removeView(this.gq);
        }
        if (this.ax) {
            pn();
        } else {
            jK.gb().jK(this.gq);
        }
    }

    public gb(Context context, Db db, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver) {
        this.pFY = false;
        this.Czi = context;
        this.Rct = db;
        this.Ofk = db.gq();
        themeStatusBroadcastReceiver.gb(this);
        if (com.bytedance.sdk.component.adexpress.gq.pFY()) {
            Rct();
            return;
        }
        cHk chkDb = Db();
        this.gq = chkDb;
        if (chkDb == null) {
            if (com.bytedance.sdk.component.adexpress.gq.gb() != null) {
                this.gq = new cHk(com.bytedance.sdk.component.adexpress.gq.gb());
                return;
            }
            return;
        }
        this.pFY = true;
    }

    public void Ofk() {
        id();
        Activity activityGb = com.bytedance.sdk.component.utils.pFY.gb(this.gq);
        if (activityGb != null) {
            this.pn = pFY(activityGb);
        }
    }

    public void cHk() {
        if (gb() != null) {
            try {
                gb().getWebView().resumeTimers();
            } catch (Exception unused) {
            }
        }
    }

    public cHk gb() {
        return this.gq;
    }

    public void gb(Ofk ofk) {
        this.Is = ofk;
    }

    @Override // com.bytedance.sdk.component.adexpress.pFY.gq
    public void gb(Czi czi) {
        String str;
        this.LQ = czi;
        if (gb() != null && gb().getWebView() != null) {
            if (TextUtils.isEmpty(this.id)) {
                this.LQ.gb(102, "url is empty");
                return;
            }
            if (!this.Rct.bwT()) {
                if (!com.bytedance.sdk.component.adexpress.gb.pFY.pFY.gb(this.gb)) {
                    Czi czi2 = this.LQ;
                    StringBuilder sb = new StringBuilder("data null is ");
                    sb.append(this.gb == null);
                    czi2.gb(103, sb.toString());
                    return;
                }
            } else if (ax() == 9 && !com.bytedance.sdk.component.adexpress.gb.pFY.pFY.pFY(this.gb)) {
                Czi czi3 = this.LQ;
                StringBuilder sb2 = new StringBuilder("data null is ");
                sb2.append(this.gb == null);
                czi3.gb(103, sb2.toString());
                return;
            }
            this.Rct.jK().gb(this.pFY);
            if (this.pFY) {
                try {
                    int iLw = this.Rct.lw();
                    if (this.Rct.bwT() && iLw == 1) {
                        this.Rct.ax();
                        str = "javascript:window.SDK_RESET_RENDER();" + ("window.SDK_INJECT_DATA=" + this.Rct.ax() + ";") + "window.SDK_TRIGGER_RENDER();";
                    } else {
                        str = "javascript:window.SDK_RESET_RENDER();window.SDK_TRIGGER_RENDER();";
                    }
                    this.gq.ZMn();
                    this.Rct.jK();
                    pn.gb(this.gq.getWebView(), str);
                    return;
                } catch (Exception e) {
                    jK.gb().jK(this.gq);
                    this.LQ.gb(102, "load exception is " + e.getMessage());
                    return;
                }
            }
            cHk chkGb = gb();
            chkGb.ZMn();
            this.Rct.jK();
            chkGb.a_(this.id);
            return;
        }
        Czi czi4 = this.LQ;
        StringBuilder sb3 = new StringBuilder("SSWebview null is ");
        sb3.append(gb() == null);
        sb3.append(" or Webview is null");
        czi4.gb(102, sb3.toString());
    }

    public void gb(boolean z) {
        this.Db = z;
    }

    @Override // com.bytedance.sdk.component.adexpress.pFY.Is
    public void gb(final com.bytedance.sdk.component.adexpress.pFY.pn pnVar) {
        if (pnVar == null) {
            if (this.LQ != null) {
                this.LQ.gb(105, "renderResult is null");
                return;
            }
            return;
        }
        boolean zPFY = pnVar.pFY();
        final float fAx = (float) pnVar.ax();
        final float fGq = (float) pnVar.gq();
        if (ax() == 0 && (fAx <= 0.0f || fGq <= 0.0f)) {
            if (this.LQ != null) {
                this.LQ.gb(105, "width is " + fAx + "height is " + fGq);
                return;
            }
            return;
        }
        this.ax = zPFY;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            gb(pnVar, fAx, fGq);
        } else {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.jK.gb.1
                @Override // java.lang.Runnable
                public void run() {
                    gb.this.gb(pnVar, fAx, fGq);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(com.bytedance.sdk.component.adexpress.pFY.pn pnVar, float f, float f2) {
        pnVar.LQ();
        boolean z = this.ax;
        if (z && !this.Db) {
            gb(f, f2);
            gb(this.jK);
            if (this.LQ != null) {
                this.LQ.gb(gb(), pnVar);
                return;
            }
            return;
        }
        if (!z) {
            jK.gb().jK(this.gq);
        }
        gb(pnVar.LQ(), pnVar.id());
    }

    @Override // com.bytedance.sdk.component.adexpress.pFY.Is
    public void gb(View view, int i, com.bytedance.sdk.component.adexpress.ax axVar) {
        Ofk ofk = this.Is;
        if (ofk != null) {
            ofk.gb(view, i, axVar);
        }
    }

    @UiThread
    private void gb(float f, float f2) {
        this.Rct.jK().jK();
        if (ax() == 9) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) gb().getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new FrameLayout.LayoutParams(-1, -1);
            }
            layoutParams.width = -1;
            layoutParams.height = -1;
            gb().setLayoutParams(layoutParams);
            return;
        }
        int iGb = (int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(this.Czi, f);
        int iGb2 = (int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(this.Czi, f2);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) gb().getLayoutParams();
        if (layoutParams2 == null) {
            layoutParams2 = new FrameLayout.LayoutParams(iGb, iGb2);
        }
        layoutParams2.width = iGb;
        layoutParams2.height = iGb2;
        gb().setLayoutParams(layoutParams2);
    }

    private void gb(int i, String str) {
        if (this.LQ != null) {
            this.LQ.gb(i, str);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.gb
    public void gb(Activity activity) {
        if (this.pn == 0 || activity == null || activity.hashCode() != this.pn) {
            return;
        }
        gq();
        LQ();
    }

    public void gb(JSONObject jSONObject) {
        this.gb = jSONObject;
    }
}
