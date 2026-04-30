package com.bytedance.sdk.openadsdk.core.widget.gb;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewTreeObserver;
import android.webkit.WebBackForwardList;
import android.webkit.WebView;
import androidx.annotation.MainThread;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.component.utils.rpe;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.pn;
import com.bytedance.sdk.openadsdk.kf.gb.gb;
import com.bytedance.sdk.openadsdk.utils.Lb;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class cHk implements rpe.gb {
    long BPf;
    boolean Czi;
    float Db;
    float Is;
    int LQ;
    boolean Ofk;
    float Rct;
    long YM;
    boolean ZMn;
    boolean fw;
    Context gb;
    WebView gq;
    String id;
    float kf;
    private boolean oD;
    bwT pFY;
    float pn;
    private long pst;
    private final boolean rpe;
    private final Handler lK = new rpe(pn.pFY().getLooper(), this);
    String ax = "landingpage";
    int cHk = 0;
    private final String ixo = ".*\\/serp\\?sc=.*&clkt=\\d+$";
    private final String OR = ".*\\/\\?caf_results=.*&clkt=\\d+$";
    gb Wm = new gb() { // from class: com.bytedance.sdk.openadsdk.core.widget.gb.cHk.1
        @Override // com.bytedance.sdk.openadsdk.core.widget.gb.cHk.gb
        public void gb() {
            cHk chk = cHk.this;
            chk.Ofk = true;
            chk.cHk();
            cHk chk2 = cHk.this;
            chk2.gb(2, chk2.id, chk2.LQ);
        }
    };
    GestureDetector lw = new GestureDetector(ZMn.gb(), new GestureDetector.SimpleOnGestureListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.gb.cHk.2
        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            cHk.this.ZMn = true;
            return false;
        }
    });
    int jK = ZMn.gq().KiD();
    Map<Integer, Long> CJb = new HashMap();
    Map<Integer, Float> eo = new HashMap();
    Map<Integer, Long> ED = new HashMap();
    List<Integer> bwT = new ArrayList();

    public interface gb {
        void gb();
    }

    private void gq(String str) {
        if (Czi()) {
            return;
        }
        com.bytedance.sdk.openadsdk.gq.ax.gb(this.pFY, new gb.C0290gb().gb(this.id).pFY(Uri.decode(str)).gb(), this.ax);
    }

    private boolean Czi() {
        int i = this.cHk + 1;
        this.cHk = i;
        if (i > this.jK) {
            return true;
        }
        return ("landingpage".equals(this.ax) || "landingpage_endcard".equals(this.ax) || "landingpage_split_screen".equals(this.ax) || "landingpage_direct".equals(this.ax) || "landingpage_split_ceiling".equals(this.ax)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ofk() {
        WebBackForwardList webBackForwardListCopyBackForwardList = this.gq.copyBackForwardList();
        if (webBackForwardListCopyBackForwardList != null) {
            int currentIndex = webBackForwardListCopyBackForwardList.getCurrentIndex();
            this.LQ = currentIndex + 1;
            if (this.rpe) {
                this.LQ = currentIndex + 2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @MainThread
    public void cHk() {
        if (this.eo.get(Integer.valueOf(this.LQ)) != null) {
            return;
        }
        float height = this.gq.getHeight() / Lb.pFY(this.gb, this.gq.getContentHeight());
        if (height < 0.0f || height > 1.0f) {
            height = 0.0f;
        }
        this.eo.put(Integer.valueOf(this.LQ), Float.valueOf(height));
    }

    private boolean jK() {
        try {
            int i = this.LQ;
            if (i != 2 && i != 3) {
                return false;
            }
            if (Pattern.matches(".*\\/serp\\?sc=.*&clkt=\\d+$", this.id)) {
                return true;
            }
            return Pattern.matches(".*\\/\\?caf_results=.*&clkt=\\d+$", this.id);
        } catch (Throwable th) {
            CJb.ax("WebArbitrageBehavior", th.toString());
            return false;
        }
    }

    public void ax(String str) {
        if (this.Czi) {
            this.fw = true;
        }
        if (this.LQ == 1 && !TextUtils.isEmpty(str) && str.contains("query=")) {
            int iIndexOf = str.indexOf("query=") + 6;
            int iIndexOf2 = str.indexOf("&", iIndexOf);
            if (iIndexOf < 0 || iIndexOf2 >= str.length() || iIndexOf2 <= iIndexOf) {
                return;
            }
            gq(str.substring(iIndexOf, iIndexOf2));
        }
    }

    public void pFY(String str) {
        this.id = str;
        Ofk();
        this.CJb.put(Integer.valueOf(this.LQ), Long.valueOf(SystemClock.elapsedRealtime()));
        this.ED.put(Integer.valueOf(this.LQ), Long.valueOf(SystemClock.elapsedRealtime()));
        this.oD = jK();
    }

    public cHk(WebView webView, bwT bwt, Context context, boolean z) {
        this.pFY = bwt;
        this.gq = webView;
        this.gb = context;
        this.rpe = z;
    }

    public void gb(String str) {
        this.ax = str;
    }

    public void gb() {
        pFY(this.LQ);
    }

    public void gb(int i) {
        float height = (i + this.gq.getHeight()) / Lb.pFY(this.gb, this.gq.getContentHeight());
        Float f = this.eo.get(Integer.valueOf(this.LQ));
        if (height > (f == null ? 0.0f : f.floatValue())) {
            this.eo.put(Integer.valueOf(this.LQ), Float.valueOf(height));
        }
    }

    public void pFY() {
        this.gq.getViewTreeObserver().addOnWindowFocusChangeListener(new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.gb.cHk.3
            @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
            public void onWindowFocusChanged(boolean z) {
                if (!z) {
                    cHk chk = cHk.this;
                    if (!chk.Ofk) {
                        chk.cHk();
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        if (jElapsedRealtime - cHk.this.pst >= 50) {
                            cHk chk2 = cHk.this;
                            chk2.gb(3, chk2.id, chk2.LQ);
                            cHk.this.pst = jElapsedRealtime;
                            return;
                        }
                        return;
                    }
                    chk.Ofk = false;
                }
                if (z) {
                    cHk.this.Ofk();
                    cHk chk3 = cHk.this;
                    chk3.CJb.put(Integer.valueOf(chk3.LQ), Long.valueOf(SystemClock.elapsedRealtime()));
                }
            }
        });
    }

    private void gq() {
        if (Czi()) {
            return;
        }
        com.bytedance.sdk.openadsdk.kf.gb.gb gbVarGb = new gb.C0290gb().gb(this.id).gb(this.LQ).gq(this.Is).jK(this.Rct).cHk(this.kf).Czi(this.BPf).gb();
        Message messageObtain = Message.obtain();
        messageObtain.what = 100;
        messageObtain.obj = gbVarGb;
        this.lK.sendMessageDelayed(messageObtain, 20L);
    }

    private void pFY(int i) {
        if (Czi() || this.bwT.contains(Integer.valueOf(i))) {
            return;
        }
        this.bwT.add(Integer.valueOf(i));
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        com.bytedance.sdk.openadsdk.gq.ax.pFY(this.pFY, new gb.C0290gb().gb(this.id).gb(this.LQ).LQ(jElapsedRealtime - (this.ED.get(Integer.valueOf(i)) != null ? r6.longValue() : jElapsedRealtime)).gb(), this.ax);
    }

    public gb ax() {
        return this.Wm;
    }

    private void ax(int i) {
        if (Czi()) {
            return;
        }
        cHk();
        this.Czi = true;
        com.bytedance.sdk.openadsdk.kf.gb.gb gbVarGb = new gb.C0290gb().gb(this.id).gb(this.LQ).gb(this.Is).pFY(this.Rct).ax(this.BPf).ax(i).gb();
        try {
            if (this.oD) {
                WebView.HitTestResult hitTestResult = this.gq.getHitTestResult();
                gbVarGb.gb(hitTestResult.getExtra());
                gbVarGb.gb(hitTestResult.getType());
            }
        } catch (Throwable unused) {
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 200;
        messageObtain.obj = gbVarGb;
        this.lK.sendMessageDelayed(messageObtain, 100L);
    }

    public void gb(MotionEvent motionEvent) {
        this.lw.onTouchEvent(motionEvent);
        int action = motionEvent.getAction();
        if (action == 0) {
            this.Is = motionEvent.getX();
            this.Rct = motionEvent.getY();
            this.YM = SystemClock.elapsedRealtime();
        } else if (action != 1) {
            if (action != 3) {
                return;
            }
            ax(2);
        } else {
            this.BPf = SystemClock.elapsedRealtime() - this.YM;
            if (pFY(motionEvent)) {
                gq();
            } else {
                ax(1);
            }
        }
    }

    private boolean pFY(MotionEvent motionEvent) {
        this.Db = motionEvent.getX();
        float y = motionEvent.getY();
        this.pn = y;
        float f = this.Rct;
        if (y - f == 0.0f) {
            return false;
        }
        this.kf = y - f;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(int i, String str, int i2) {
        if (Czi()) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Long l = this.CJb.get(Integer.valueOf(i2));
        long jLongValue = l != null ? l.longValue() : jElapsedRealtime;
        Float f = this.eo.get(Integer.valueOf(i2));
        com.bytedance.sdk.openadsdk.gq.ax.ax(this.pFY, new gb.C0290gb().gb(str).gb(i2).Ofk(jElapsedRealtime - jLongValue).id(f == null ? 0.0f : f.floatValue()).pFY(i).gb(), this.ax);
    }

    @Override // com.bytedance.sdk.component.utils.rpe.gb
    public void gb(Message message) {
        int i = message.what;
        com.bytedance.sdk.openadsdk.kf.gb.gb gbVar = (com.bytedance.sdk.openadsdk.kf.gb.gb) message.obj;
        if (i == 100) {
            gbVar.gq(this.ZMn ? 2 : 1);
            com.bytedance.sdk.openadsdk.gq.ax.gq(this.pFY, gbVar, this.ax);
            this.ZMn = false;
        } else if (i == 200) {
            if (this.fw) {
                gb(1, gbVar.ax(), gbVar.gq());
            }
            gbVar.ax(this.fw ? 1 : 0);
            com.bytedance.sdk.openadsdk.gq.ax.jK(this.pFY, gbVar, this.ax);
            this.Czi = false;
            this.fw = false;
        }
    }
}
