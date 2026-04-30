package com.bytedance.sdk.component.adexpress.dynamic.gb;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.ax;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicRootView;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.vA;
import com.bytedance.sdk.component.adexpress.dynamic.gq.cHk;
import com.bytedance.sdk.component.adexpress.pFY.Czi;
import com.bytedance.sdk.component.adexpress.pFY.Db;
import com.bytedance.sdk.component.adexpress.pFY.Is;
import com.bytedance.sdk.component.adexpress.pFY.Ofk;
import com.bytedance.sdk.component.adexpress.pFY.gq;
import com.bytedance.sdk.component.adexpress.pFY.pn;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.component.utils.id;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class gb implements Is, gq<DynamicRootView> {
    private ScheduledFuture<?> Czi;
    private AtomicBoolean Ofk = new AtomicBoolean(false);
    private Context ax;
    private Db cHk;
    private DynamicRootView gb;
    private Czi gq;
    private Ofk jK;
    private com.bytedance.sdk.component.adexpress.dynamic.jK.Ofk pFY;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.gb.gb$gb, reason: collision with other inner class name */
    public class RunnableC0215gb implements Runnable {
        private int pFY;

        public RunnableC0215gb(int i) {
            this.pFY = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.pFY == 2) {
                gb.this.gb.callBackRenderFail(gb.this.pFY instanceof com.bytedance.sdk.component.adexpress.dynamic.jK.Czi ? 127 : 117, null);
            }
        }
    }

    private boolean Czi() {
        DynamicRootView dynamicRootView = this.gb;
        return (dynamicRootView == null || dynamicRootView.getChildCount() == 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ofk() {
        try {
            ScheduledFuture<?> scheduledFuture = this.Czi;
            if (scheduledFuture == null || scheduledFuture.isCancelled()) {
                return;
            }
            this.Czi.cancel(false);
            this.Czi = null;
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cHk() {
        this.cHk.jK().pFY(ax());
        JSONObject jSONObjectAx = this.cHk.ax();
        if (com.bytedance.sdk.component.adexpress.gb.pFY.pFY.gb(jSONObjectAx)) {
            this.pFY.gb(new com.bytedance.sdk.component.adexpress.dynamic.cHk.pFY() { // from class: com.bytedance.sdk.component.adexpress.dynamic.gb.gb.2
                @Override // com.bytedance.sdk.component.adexpress.dynamic.cHk.pFY
                public void gb(final com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofk) {
                    gb.this.Ofk();
                    gb.this.cHk.jK().ax(gb.this.ax());
                    gb.this.gb(ofk);
                    gb.this.pFY(ofk);
                    if (Looper.getMainLooper() == Looper.myLooper()) {
                        gb.this.ax(ofk);
                    } else {
                        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.gb.gb.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                gb.this.ax(ofk);
                            }
                        });
                    }
                    if (gb.this.gb == null || ofk == null) {
                        return;
                    }
                    gb.this.gb.setBgColor(ofk.gb());
                    gb.this.gb.setBgMaterialCenterCalcColor(ofk.pFY());
                }
            });
            this.pFY.gb(this.cHk);
            return;
        }
        int i = this.pFY instanceof com.bytedance.sdk.component.adexpress.dynamic.jK.Czi ? 123 : 113;
        DynamicRootView dynamicRootView = this.gb;
        StringBuilder sb = new StringBuilder("data null is ");
        sb.append(jSONObjectAx == null);
        dynamicRootView.callBackRenderFail(i, sb.toString());
    }

    public DynamicRootView gq() {
        return this.gb;
    }

    public gb(Context context, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, boolean z, com.bytedance.sdk.component.adexpress.dynamic.jK.Ofk ofk, Db db, com.bytedance.sdk.component.adexpress.dynamic.cHk.gb gbVar) {
        this.ax = context;
        DynamicRootView dynamicRootView = new DynamicRootView(context, themeStatusBroadcastReceiver, z, db, gbVar);
        this.gb = dynamicRootView;
        this.pFY = ofk;
        this.cHk = db;
        dynamicRootView.setRenderListener(this);
        this.cHk = db;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pFY(com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofk) {
        float fCzi;
        float fCHk;
        List<com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk> listIs;
        if (ofk == null) {
            return;
        }
        List<com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk> listIs2 = ofk.Is();
        if (listIs2 == null || listIs2.size() <= 0) {
            fCzi = 0.0f;
        } else {
            fCzi = 0.0f;
            for (com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofk2 : listIs2) {
                if (ofk2.Czi() > ofk.Czi() - ofk2.id() || (listIs = ofk2.Is()) == null || listIs.size() <= 0) {
                    fCHk = 0.0f;
                } else {
                    fCHk = 0.0f;
                    for (com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofk3 : listIs) {
                        if (ofk3.LQ().pFY().equals("logo-union")) {
                            fCHk = ofk3.LQ().cHk();
                            fCzi = (((-fCHk) + ofk.Czi()) - ofk2.Czi()) + ofk2.LQ().jK().hZZ();
                        }
                    }
                }
                pFY(ofk2);
                if (fCHk <= -15.0f) {
                    ofk2.cHk(ofk2.id() - fCHk);
                    ofk2.gq(ofk2.Czi() + fCHk);
                    for (com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofk4 : ofk2.Is()) {
                        ofk4.gq(ofk4.Czi() - fCHk);
                    }
                }
            }
        }
        com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofkRct = ofk.Rct();
        if (ofkRct == null) {
            return;
        }
        float fCHk2 = ofk.cHk() - ofkRct.cHk();
        float fCzi2 = ofk.Czi() - ofkRct.Czi();
        ofk.ax(fCHk2);
        ofk.gq(fCzi2);
        if (fCzi > 0.0f) {
            ofk.gq(ofk.Czi() - fCzi);
            ofk.cHk(ofk.id() + fCzi);
            for (com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofk5 : ofk.Is()) {
                ofk5.gq(ofk5.Czi() + fCzi);
            }
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.pFY.gq
    public int ax() {
        return this.pFY instanceof com.bytedance.sdk.component.adexpress.dynamic.jK.Czi ? 3 : 2;
    }

    @Override // com.bytedance.sdk.component.adexpress.pFY.gq
    public void gb(Czi czi) {
        this.gq = czi;
        int iCHk = this.cHk.cHk();
        if (iCHk < 0) {
            this.gb.callBackRenderFail(this.pFY instanceof com.bytedance.sdk.component.adexpress.dynamic.jK.Czi ? 127 : 117, "time is ".concat(String.valueOf(iCHk)));
            return;
        }
        this.Czi = com.bytedance.sdk.component.adexpress.gq.gq.gb(new RunnableC0215gb(2), iCHk, TimeUnit.MILLISECONDS);
        if (Looper.getMainLooper() == Looper.myLooper() && this.cHk.id() <= 0) {
            cHk();
        } else {
            id.pFY().postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.gb.gb.1
                @Override // java.lang.Runnable
                public void run() {
                    gb.this.cHk();
                }
            }, this.cHk.id());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ax(com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofk) {
        if (ofk == null) {
            this.gb.callBackRenderFail(this.pFY instanceof com.bytedance.sdk.component.adexpress.dynamic.jK.Czi ? 123 : 113, "layoutUnit is null");
            return;
        }
        this.cHk.jK().gq(ax());
        try {
            this.gb.render(ofk, ax());
        } catch (Exception e) {
            int i = this.pFY instanceof com.bytedance.sdk.component.adexpress.dynamic.jK.Czi ? 128 : 118;
            this.gb.callBackRenderFail(i, "exception is " + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofk) {
        List<com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk> listIs;
        if (ofk == null || (listIs = ofk.Is()) == null || listIs.size() <= 0) {
            return;
        }
        Collections.sort(listIs, new Comparator<com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk>() { // from class: com.bytedance.sdk.component.adexpress.dynamic.gb.gb.3
            @Override // java.util.Comparator
            /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
            public int compare(com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofk2, com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofk3) {
                cHk chkJK = ofk2.LQ().jK();
                cHk chkJK2 = ofk3.LQ().jK();
                if (chkJK != null && chkJK2 != null) {
                    if (chkJK.osh() >= chkJK2.osh()) {
                        return 1;
                    }
                    return -1;
                }
                return 0;
            }
        });
        for (com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofk2 : listIs) {
            if (ofk2 != null) {
                gb(ofk2);
            }
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.pFY.gq
    /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
    public DynamicRootView jK() {
        return gq();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void gb(View view) {
        if (view == 0) {
            return;
        }
        if (view instanceof ViewGroup) {
            int i = 0;
            while (true) {
                ViewGroup viewGroup = (ViewGroup) view;
                if (i >= viewGroup.getChildCount()) {
                    break;
                }
                gb(viewGroup.getChildAt(i));
                i++;
            }
        }
        if (view instanceof vA) {
            ((vA) view).pFY();
        }
    }

    public void gb(Ofk ofk) {
        this.jK = ofk;
    }

    @Override // com.bytedance.sdk.component.adexpress.pFY.Is
    public void gb(pn pnVar) {
        if (this.Ofk.get()) {
            return;
        }
        this.Ofk.set(true);
        if (pnVar.pFY() && Czi()) {
            this.gb.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            this.gq.gb(jK(), pnVar);
            return;
        }
        this.gq.gb(pnVar.LQ(), pnVar.id());
    }

    public void pFY() {
        gb(jK());
    }

    @Override // com.bytedance.sdk.component.adexpress.pFY.Is
    public void gb(View view, int i, ax axVar) {
        Ofk ofk = this.jK;
        if (ofk != null) {
            ofk.gb(view, i, axVar);
        }
    }
}
