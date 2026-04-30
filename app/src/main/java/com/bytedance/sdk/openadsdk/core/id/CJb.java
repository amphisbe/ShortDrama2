package com.bytedance.sdk.openadsdk.core.id;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.pFY.Db;
import com.bytedance.sdk.component.adexpress.pFY.LQ;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.Wm.pFY.jK;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.UF;
import com.bytedance.sdk.openadsdk.core.ax.Czi;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.model.ixo;
import com.bytedance.sdk.openadsdk.core.nU;
import com.bytedance.sdk.openadsdk.core.pFY.ax;
import com.bytedance.sdk.openadsdk.core.pFY.gb;
import com.bytedance.sdk.openadsdk.core.vA;
import com.bytedance.sdk.openadsdk.utils.iwK;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;
import com.smartdigimkt.b0.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class CJb extends com.bytedance.sdk.openadsdk.core.jK.ax implements com.bytedance.sdk.component.adexpress.dynamic.gq, com.bytedance.sdk.component.adexpress.pFY.Ofk, com.bytedance.sdk.component.adexpress.pFY.kf, kf, gb.InterfaceC0274gb {
    private int Ah;
    protected String BPf;
    private Wm Bn;
    protected HashSet<String> CJb;
    private LQ.gb ChH;
    private float Cp;
    private id Czi;
    public FrameLayout Db;
    private ax Dy;
    public boolean ED;
    private float FR;
    private com.bytedance.sdk.component.adexpress.pFY.cHk HMo;
    private final ViewTreeObserver.OnScrollChangedListener HzY;
    protected AdSlot Is;
    private com.bytedance.sdk.openadsdk.core.ax.id KiD;
    private long Kj;
    protected String LQ;
    private final AtomicBoolean Lb;
    private String MW;
    private float OR;
    private String Ofk;
    private final Runnable QLD;
    protected com.bytedance.sdk.openadsdk.core.model.bwT Rct;
    private float TXb;
    private Czi.gb UF;
    private com.bytedance.sdk.openadsdk.core.Is.cHk.ax VsY;
    boolean Wm;
    private boolean Xia;
    protected com.bytedance.sdk.component.adexpress.pFY.ax YM;
    boolean ZMn;
    private com.bytedance.sdk.openadsdk.ax.ax ax;
    int bwT;
    private Ofk cHk;
    private List<com.bytedance.sdk.component.adexpress.pFY.LQ> cP;
    protected ViewGroup eo;
    protected int fw;
    private boolean gb;
    private TTDislikeDialogAbstract gq;
    protected final Context id;
    private ED iwK;
    public com.bytedance.sdk.component.adexpress.pFY.gq<? extends View> ixo;
    private PAGExpressAdWrapperListener jK;
    private final Runnable jnv;
    private com.bytedance.sdk.openadsdk.core.Is.pFY.Czi jtD;
    protected boolean kf;
    long lK;
    public com.bytedance.sdk.openadsdk.gq.Czi lw;
    private com.bytedance.sdk.openadsdk.core.Is.ax.pFY nU;
    private com.bytedance.sdk.openadsdk.gq.gq.jK oD;
    private int pFY;
    protected boolean pn;
    private float pst;
    protected com.bytedance.sdk.component.adexpress.pFY.pFY rpe;
    private final SparseArray<ax.gb> sF;
    private com.bytedance.sdk.component.adexpress.pFY.Db sNp;
    private com.bytedance.sdk.component.adexpress.pFY.id tR;
    private ThemeStatusBroadcastReceiver td;
    private String vA;
    private float wQM;
    private final Runnable we;
    private com.bytedance.sdk.component.adexpress.pFY.YM xQf;

    public CJb(Context context, com.bytedance.sdk.openadsdk.core.model.bwT bwt, AdSlot adSlot, String str) {
        super(context);
        this.gb = true;
        this.pFY = 0;
        this.LQ = "embeded_ad";
        this.Ofk = null;
        this.kf = false;
        this.ZMn = true;
        this.fw = -1;
        this.MW = "";
        this.ED = false;
        this.Xia = true;
        this.bwT = -1;
        this.lw = new com.bytedance.sdk.openadsdk.gq.Czi();
        this.lK = 0L;
        this.Lb = new AtomicBoolean(false);
        this.HzY = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.bytedance.sdk.openadsdk.core.id.CJb.1
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public void onScrollChanged() {
                CJb cJb = CJb.this;
                if (cJb.ZMn && cJb.id()) {
                    CJb.this.lK();
                    CJb cJb2 = CJb.this;
                    cJb2.removeCallbacks(cJb2.jnv);
                    CJb cJb3 = CJb.this;
                    cJb3.postDelayed(cJb3.jnv, 500L);
                }
            }
        };
        this.jnv = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.id.CJb.2
            @Override // java.lang.Runnable
            public void run() {
                if (!vA.gb(CJb.this, 0, 5, false)) {
                    CJb.this.cHk(8);
                } else {
                    CJb cJb = CJb.this;
                    cJb.cHk(cJb.getVisibility());
                }
            }
        };
        this.QLD = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.id.CJb.3
            @Override // java.lang.Runnable
            public void run() {
                CJb.this.cHk(0);
            }
        };
        this.we = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.id.CJb.4
            @Override // java.lang.Runnable
            public void run() {
                CJb.this.cHk(8);
            }
        };
        this.Ah = 8;
        this.sF = new SparseArray<>();
        this.Cp = -1.0f;
        this.TXb = -1.0f;
        this.FR = -1.0f;
        this.wQM = -1.0f;
        this.Kj = 0L;
        this.LQ = str;
        this.id = context;
        this.Rct = bwt;
        this.Is = adSlot;
        this.ED = false;
        Czi();
    }

    public void Czi() {
        this.CJb = new HashSet<>();
        this.td = new ThemeStatusBroadcastReceiver();
        AdSlot adSlot = this.Is;
        if (adSlot != null) {
            this.OR = adSlot.getExpressViewAcceptedWidth();
            this.pst = this.Is.getExpressViewAcceptedHeight();
            Db();
            this.Ofk = this.Is.getCodeId();
            if (TextUtils.equals(this.LQ, "fullscreen_interstitial_ad")) {
                this.bwT = this.Rct.RuP();
            } else if (TextUtils.equals(this.LQ, "rewarded_video")) {
                this.bwT = this.Rct.zU();
            } else if (TextUtils.equals(this.LQ, "open_ad")) {
                com.bytedance.sdk.openadsdk.core.model.bwT bwt = this.Rct;
                if (bwt == null || bwt.gb() < 0) {
                    this.bwT = com.bytedance.sdk.openadsdk.core.ZMn.gq().eo(this.Ofk);
                } else {
                    this.bwT = this.Rct.gb();
                }
                if (this.bwT < 0) {
                    this.bwT = 5;
                }
            }
        }
        setBackgroundColor(0);
        if (this.Rct.TTY()) {
            this.Dy = new ax(this.id, this, this.Rct, this.LQ);
            return;
        }
        pn();
        this.cP = new ArrayList();
        kf();
        com.bytedance.sdk.component.adexpress.pFY.YM ym = this.xQf;
        if (ym != null) {
            this.Bn = (Wm) ym.pFY();
        }
        nU jsObject = getJsObject();
        if (jsObject != null) {
            jsObject.cHk(this.LQ);
        }
    }

    public void Is() {
    }

    public boolean Ofk() {
        return true;
    }

    public long ax() {
        return 0L;
    }

    public void cHk() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.jK.ax, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/id/CJb;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z");
        DetectTouchUtils.viewOnTouch(h.u, this, motionEvent);
        return safedk_CJb_dispatchTouchEvent_b72ab7c2dcda3a6994252c874ca09d01(motionEvent);
    }

    public void gb() {
    }

    public long gq() {
        return 0L;
    }

    public boolean id() {
        return true;
    }

    public int jK() {
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.core.jK.ax, android.widget.FrameLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            CreativeInfoManager.viewOnMeasure(h.u, this, widthMeasureSpec, heightMeasureSpec);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.gq
    public void onvideoComplate() {
    }

    public void pFY() {
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.gq
    public void setTimeUpdate(int i) {
    }

    private void Db() {
        bwT.gb gbVarPeT = this.Rct.PeT();
        if (!TextUtils.equals(this.LQ, "embeded_ad") || gbVarPeT == null) {
            return;
        }
        String strLQ = gbVarPeT.LQ();
        if (TextUtils.isEmpty(strLQ)) {
            return;
        }
        try {
            JSONObject jSONObjectJsonObjectInit = PangleNetworkBridge.jsonObjectInit(strLQ);
            int iOptInt = jSONObjectJsonObjectInit.optInt("width");
            int iOptInt2 = jSONObjectJsonObjectInit.optInt("height");
            if (iOptInt == 0 || iOptInt2 == 0) {
                return;
            }
            this.pst = iOptInt2;
            this.OR = iOptInt;
        } catch (Exception unused) {
        }
    }

    private void OR() {
        List<com.bytedance.sdk.component.adexpress.pFY.LQ> list = this.cP;
        if (list == null) {
            return;
        }
        Iterator<com.bytedance.sdk.component.adexpress.pFY.LQ> it = list.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    private void YM() {
        this.pFY = this.Rct.KiD();
        try {
            ZMn();
            lw();
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.CJb.gb("NativeExpressView", "NativeExpressView dynamicRender fail", e);
        }
        boolean z = this.Rct.WM() == 1;
        this.gb = z;
        if (z) {
            com.bytedance.sdk.component.adexpress.pFY.cHk chk = new com.bytedance.sdk.component.adexpress.pFY.cHk(this.id, this.sNp, new eo(this, this.td, this.sNp));
            this.HMo = chk;
            this.cP.add(chk);
        }
        Objects.toString(this.cP);
        this.ChH = new com.bytedance.sdk.component.adexpress.pFY.Rct(this.cP, this.tR);
    }

    private void ixo() {
        List<com.bytedance.sdk.component.adexpress.pFY.LQ> list = this.cP;
        if (list == null) {
            return;
        }
        Iterator<com.bytedance.sdk.component.adexpress.pFY.LQ> it = list.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    private void kf() {
        if (this.Rct.azh() == 1 && this.Rct.QU()) {
            com.bytedance.sdk.component.adexpress.pFY.cHk chk = new com.bytedance.sdk.component.adexpress.pFY.cHk(this.id, this.sNp, new eo(this, this.td, this.sNp));
            this.HMo = chk;
            this.cP.add(chk);
            this.ChH = new com.bytedance.sdk.component.adexpress.pFY.Rct(this.cP, this.tR);
            return;
        }
        if (pst()) {
            YM();
            return;
        }
        try {
            ZMn();
            Wm wm = new Wm(this.id, this.sNp, this.td, this.oD, this.Rct);
            this.Bn = wm;
            com.bytedance.sdk.component.adexpress.pFY.YM ym = new com.bytedance.sdk.component.adexpress.pFY.YM(this.id, this.sNp, wm, this);
            this.xQf = ym;
            this.cP.add(ym);
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.CJb.gb("NativeExpressView", "NativeExpressView dynamicRender fail", e);
        }
        com.bytedance.sdk.component.adexpress.pFY.cHk chk2 = new com.bytedance.sdk.component.adexpress.pFY.cHk(this.id, this.sNp, new eo(this, this.td, this.sNp));
        this.HMo = chk2;
        this.cP.add(chk2);
        this.ChH = new com.bytedance.sdk.component.adexpress.pFY.Rct(this.cP, this.tR);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lK() {
        if (this.Lb.get()) {
            this.lw.gb(System.currentTimeMillis(), vA.gb(this));
        }
    }

    private void lw() {
        com.bytedance.sdk.openadsdk.core.model.bwT bwt = this.Rct;
        if (bwt == null || bwt.azh() != 1 || this.Rct.sF() == 2) {
            com.bytedance.sdk.openadsdk.core.cHk.gb.gb gbVar = new com.bytedance.sdk.openadsdk.core.cHk.gb.gb();
            int i = this.pFY;
            if (i != 0) {
                if (i == 3) {
                    com.bytedance.sdk.component.adexpress.dynamic.jK.Czi czi = new com.bytedance.sdk.component.adexpress.dynamic.jK.Czi();
                    Context applicationContext = this.id.getApplicationContext();
                    com.bytedance.sdk.component.adexpress.pFY.Db db = this.sNp;
                    ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver = this.td;
                    boolean z = this.ED;
                    com.bytedance.sdk.component.adexpress.pFY.pFY pfy = new com.bytedance.sdk.component.adexpress.pFY.pFY(applicationContext, db, themeStatusBroadcastReceiver, z, czi, this, gbVar, new cHk(this.id, themeStatusBroadcastReceiver, z, czi, db, gbVar));
                    this.rpe = pfy;
                    this.cP.add(pfy);
                    return;
                }
                if (i == 7) {
                    com.bytedance.sdk.openadsdk.core.Is.cHk.ax axVar = new com.bytedance.sdk.openadsdk.core.Is.cHk.ax(this.id, this.Rct, this.ED, (com.bytedance.sdk.openadsdk.core.Is.cHk.gb) this.sNp, this);
                    this.VsY = axVar;
                    com.bytedance.sdk.openadsdk.core.Is.pFY.Czi czi2 = new com.bytedance.sdk.openadsdk.core.Is.pFY.Czi(this.id, axVar, this, this.sNp);
                    this.jtD = czi2;
                    czi2.gb(this);
                    this.cP.add(this.jtD);
                    return;
                }
                if (i != 9) {
                    if (i != 10) {
                        return;
                    }
                    com.bytedance.sdk.openadsdk.core.Is.cHk.cHk chk = new com.bytedance.sdk.openadsdk.core.Is.cHk.cHk(this.id, this.Rct, this.ED, (com.bytedance.sdk.openadsdk.core.Is.cHk.gb) this.sNp, this);
                    this.VsY = chk;
                    com.bytedance.sdk.openadsdk.core.Is.pFY.Czi czi3 = new com.bytedance.sdk.openadsdk.core.Is.pFY.Czi(this.id, chk, this, this.sNp);
                    this.jtD = czi3;
                    czi3.gb(this);
                    this.cP.add(this.jtD);
                    return;
                }
            }
            Wm wm = new Wm(this.id, this.sNp, this.td, this.oD, this.Rct);
            this.Bn = wm;
            com.bytedance.sdk.component.adexpress.pFY.YM ym = new com.bytedance.sdk.component.adexpress.pFY.YM(this.id, this.sNp, wm, this);
            this.xQf = ym;
            this.cP.add(ym);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void pn() {
        /*
            Method dump skipped, instruction units count: 449
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.id.CJb.pn():void");
    }

    private boolean pst() {
        return TextUtils.equals(this.LQ, "fullscreen_interstitial_ad") || TextUtils.equals(this.LQ, "rewarded_video") || TextUtils.equals("open_ad", this.LQ) || Wm.pFY(this.LQ) || TextUtils.equals(this.LQ, "embeded_ad");
    }

    private boolean rpe() {
        return com.bytedance.sdk.openadsdk.core.model.bwT.jK(this.Rct);
    }

    public void BPf() {
        if (this.Rct == null) {
            return;
        }
        this.lK = SystemClock.elapsedRealtime();
        if (this.Rct.TTY()) {
            ax axVar = this.Dy;
            if (axVar == null) {
                a_(106);
                return;
            } else {
                axVar.gb((com.bytedance.sdk.component.adexpress.pFY.kf) this);
                this.Dy.gb();
                return;
            }
        }
        this.oD.gb();
        LQ.gb gbVar = this.ChH;
        if (gbVar != null) {
            gbVar.gb(this);
        }
        try {
            this.ChH.gb();
        } catch (Throwable unused) {
        }
    }

    public void CJb() {
        try {
            FrameLayout frameLayout = this.Db;
            if (frameLayout == null || frameLayout.getParent() == null) {
                return;
            }
            removeView(this.Db);
        } catch (Throwable unused) {
        }
    }

    public void ED() {
        com.bytedance.sdk.openadsdk.core.model.gq gqVarBuU;
        com.bytedance.sdk.openadsdk.core.Rct.gq gqVarGb;
        com.bytedance.sdk.openadsdk.core.model.bwT bwt = this.Rct;
        if (bwt == null || (gqVarBuU = bwt.BuU()) == null || (gqVarGb = gqVarBuU.gb()) == null) {
            return;
        }
        gqVarGb.jK(getVideoProgress());
    }

    public void LQ() {
        Wm wm = this.Bn;
        if (wm == null || wm.jK() == null) {
            return;
        }
        this.Bn.cHk();
    }

    public void Rct() {
        try {
            ax axVar = this.Dy;
            if (axVar != null) {
                axVar.pFY();
            }
            ED();
            removeAllViews();
            if (getParent() != null) {
                ((ViewGroup) getParent()).removeView(this);
            }
            List<com.bytedance.sdk.component.adexpress.pFY.LQ> list = this.cP;
            if (list != null) {
                Iterator<com.bytedance.sdk.component.adexpress.pFY.LQ> it = list.iterator();
                while (it.hasNext()) {
                    it.next().gb();
                }
            }
            com.bytedance.sdk.openadsdk.Wm.pFY.jK.gb(this.Rct);
            com.bytedance.sdk.openadsdk.Wm.gb.ax.pFY(this.Rct);
            this.ax = null;
            this.gq = null;
            this.Is = null;
            this.Rct = null;
            this.jK = null;
            this.cHk = null;
            this.YM = null;
            this.Czi = null;
            com.bytedance.sdk.openadsdk.core.Is.ax.pFY pfy = this.nU;
            if (pfy != null) {
                pfy.ax();
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.CJb.gb("NativeExpressView", "detach error", th);
        }
    }

    public void Wm() {
        com.bytedance.sdk.openadsdk.core.Is.ax.pFY pfy = new com.bytedance.sdk.openadsdk.core.Is.ax.pFY(this.id, this.Rct);
        this.nU = pfy;
        pfy.gb(this);
        this.nU.gb(new com.bytedance.sdk.openadsdk.core.Is.ax.gb() { // from class: com.bytedance.sdk.openadsdk.core.id.CJb.7
        });
    }

    @Override // com.bytedance.sdk.component.adexpress.pFY.kf
    public void a_(int i) {
        com.bytedance.sdk.component.adexpress.pFY.id idVar = this.tR;
        if (idVar != null) {
            if (!this.gb) {
                idVar.Ofk();
            }
            this.tR.id();
            ((Db) this.tR).Is();
        }
        PAGExpressAdWrapperListener pAGExpressAdWrapperListener = this.jK;
        if (pAGExpressAdWrapperListener != null) {
            pAGExpressAdWrapperListener.onRenderFail(this, com.bytedance.sdk.openadsdk.core.Ofk.gb(i), i);
        }
        ED ed = this.iwK;
        if (ed != null) {
            ed.gb(this.Rct, this.LQ);
        }
    }

    public void ax(JSONObject jSONObject) {
    }

    public boolean bwT() {
        return this.Lb.get();
    }

    public void cHk(int i) {
        com.bytedance.sdk.component.adexpress.pFY.gq<? extends View> gqVar = this.ixo;
        if (gqVar == null || !(gqVar instanceof Wm)) {
            return;
        }
        ((Wm) gqVar).gb(i);
        this.Ah = i;
    }

    public boolean eo() {
        com.bytedance.sdk.component.adexpress.pFY.gq<? extends View> gqVar = this.ixo;
        return gqVar != null && (gqVar instanceof eo);
    }

    public void fw() {
        com.bytedance.sdk.openadsdk.core.model.gq gqVarBuU;
        com.bytedance.sdk.openadsdk.core.Rct.gq gqVarGb;
        com.bytedance.sdk.component.adexpress.pFY.gq<? extends View> gqVar = this.ixo;
        if (gqVar instanceof Wm) {
            if (gqVar == null) {
                return;
            }
            ((Wm) gqVar).Ofk();
            com.bytedance.sdk.openadsdk.core.model.bwT bwt = this.Rct;
            com.bytedance.sdk.component.utils.id.pFY().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.id.CJb.6
                @Override // java.lang.Runnable
                public void run() {
                    CJb.this.jK(1);
                }
            }, ((long) (bwt != null ? bwt.eo().gq() : 5)) * 1000);
        } else if (gqVar instanceof com.bytedance.sdk.openadsdk.core.Is.cHk.cHk) {
            ((com.bytedance.sdk.openadsdk.core.Is.cHk.cHk) gqVar).Is();
        }
        com.bytedance.sdk.openadsdk.core.model.bwT bwt2 = this.Rct;
        if (bwt2 != null && (gqVarBuU = bwt2.BuU()) != null && (gqVarGb = gqVarBuU.gb()) != null) {
            gqVarGb.gb(0L);
        }
        if ((this.ixo instanceof com.bytedance.sdk.openadsdk.core.Is.cHk.cHk) && com.bytedance.sdk.openadsdk.core.model.ZMn.gb(this.Rct)) {
            gb(this.ixo);
        }
    }

    public void gb(int i) {
    }

    public com.bytedance.sdk.openadsdk.gq.Czi getAdShowTime() {
        return this.lw;
    }

    public ax getBrandBannerController() {
        return this.Dy;
    }

    public Ofk getClickCreativeListener() {
        return this.cHk;
    }

    public id getClickListener() {
        return this.Czi;
    }

    public String getClosedListenerKey() {
        return this.vA;
    }

    public int getDynamicShowType() {
        com.bytedance.sdk.component.adexpress.pFY.gq<? extends View> gqVar = this.ixo;
        if (gqVar != null) {
            return gqVar.ax();
        }
        return 0;
    }

    public int getExpectExpressHeight() {
        return Float.valueOf(this.pst).intValue();
    }

    public int getExpectExpressWidth() {
        return Float.valueOf(this.OR).intValue();
    }

    public nU getJsObject() {
        Wm wm = this.Bn;
        if (wm != null) {
            return wm.YM();
        }
        return null;
    }

    public int getRenderEngineCacheType() {
        LQ lqKf;
        com.bytedance.sdk.component.adexpress.pFY.gq<? extends View> gqVar = this.ixo;
        if (!(gqVar instanceof Wm) || (lqKf = ((Wm) gqVar).kf()) == null) {
            return 0;
        }
        return lqKf.gb();
    }

    public String getUgenTemplateErrorReason() {
        return this.MW;
    }

    @Override // com.bytedance.sdk.openadsdk.core.pFY.gb.InterfaceC0274gb
    public long getVideoProgress() {
        com.bytedance.sdk.openadsdk.core.ax.id idVar = this.KiD;
        if (idVar != null) {
            return idVar.getVideoProgress();
        }
        return 0L;
    }

    public com.bytedance.sdk.component.id.cHk getWebView() {
        Wm wm = this.Bn;
        if (wm == null) {
            return null;
        }
        return wm.gb();
    }

    public void pFY(int i) {
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean safedk_CJb_dispatchTouchEvent_b72ab7c2dcda3a6994252c874ca09d01(android.view.MotionEvent r13) {
        /*
            Method dump skipped, instruction units count: 211
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.id.CJb.safedk_CJb_dispatchTouchEvent_b72ab7c2dcda3a6994252c874ca09d01(android.view.MotionEvent):boolean");
    }

    public void setBackupListener(com.bytedance.sdk.component.adexpress.pFY.ax axVar) {
        this.YM = axVar;
        com.bytedance.sdk.component.adexpress.pFY.cHk chk = this.HMo;
        if (chk != null) {
            chk.gb(axVar);
        }
    }

    public void setBannerClickClosedListener(Czi.gb gbVar) {
        this.UF = gbVar;
    }

    public void setClickCreativeListener(Ofk ofk) {
        this.cHk = ofk;
        if (ofk != null) {
            ofk.gb((gb.InterfaceC0274gb) this);
        }
    }

    public void setClickListener(id idVar) {
        this.Czi = idVar;
    }

    public void setClosedListenerKey(String str) {
        this.vA = str;
        ax axVar = this.Dy;
        if (axVar != null) {
            axVar.gb(str);
        }
    }

    public void setDislike(com.bytedance.sdk.openadsdk.ax.ax axVar) {
        gb gbVar;
        com.bytedance.sdk.component.adexpress.pFY.gq<? extends View> gqVar = this.ixo;
        if (gqVar != null && (gqVar instanceof eo) && (gbVar = (gb) gqVar.jK()) != null) {
            gbVar.setDislikeInner(axVar);
        }
        ax axVar2 = this.Dy;
        if (axVar2 != null) {
            axVar2.gb(axVar);
        }
        this.ax = axVar;
    }

    public void setExpressInteractionListener(PAGExpressAdWrapperListener pAGExpressAdWrapperListener) {
        this.jK = pAGExpressAdWrapperListener;
        ax axVar = this.Dy;
        if (axVar != null) {
            axVar.gb(pAGExpressAdWrapperListener);
        }
    }

    public void setJsbLandingPageOpenListener(com.bytedance.sdk.openadsdk.core.widget.jK jKVar) {
        if (this.Bn != null && getJsObject() != null) {
            getJsObject().gb(jKVar);
        }
        com.bytedance.sdk.openadsdk.core.Is.cHk.ax axVar = this.VsY;
        if (axVar != null) {
            axVar.gb(jKVar);
        }
    }

    public void setOuterDislike(TTDislikeDialogAbstract tTDislikeDialogAbstract) {
        gb gbVar;
        com.bytedance.sdk.component.adexpress.pFY.gq<? extends View> gqVar = this.ixo;
        if (gqVar != null && (gqVar instanceof eo) && (gbVar = (gb) gqVar.jK()) != null) {
            gbVar.setDislikeOuter(tTDislikeDialogAbstract);
        }
        ax axVar = this.Dy;
        if (axVar != null) {
            axVar.gb(tTDislikeDialogAbstract);
        }
        this.gq = tTDislikeDialogAbstract;
    }

    public void setSoundMute(boolean z) {
        this.ED = z;
        com.bytedance.sdk.component.adexpress.pFY.pFY pfy = this.rpe;
        if (pfy != null && pfy.pFY() != null) {
            this.rpe.pFY().setSoundMute(z);
        }
        com.bytedance.sdk.component.adexpress.pFY.gq<? extends View> gqVar = this.ixo;
        if (gqVar instanceof com.bytedance.sdk.openadsdk.core.Is.cHk.ax) {
            ((com.bytedance.sdk.openadsdk.core.Is.cHk.ax) gqVar).setSoundMute(z);
        }
    }

    public void setVastVideoHelper(com.bytedance.sdk.openadsdk.core.ax.id idVar) {
        this.KiD = idVar;
    }

    public void setVideoBusiness(com.bytedance.sdk.openadsdk.core.Db.gq.pFY pfy) {
        Wm wm = this.Bn;
        if (wm != null) {
            wm.gb(pfy);
        }
    }

    public void setVideoFrameChangeListener(com.bytedance.sdk.openadsdk.Rct.Czi czi) {
        if (this.Bn == null || getJsObject() == null) {
            return;
        }
        getJsObject().gb(czi);
    }

    private void ZMn() {
        if (!com.bytedance.sdk.openadsdk.core.pn.jK()) {
            Rct.gb();
        }
    }

    public void gb(int i, com.bytedance.sdk.component.adexpress.pFY.pn pnVar) {
    }

    public int getRenderTimeout() {
        return com.bytedance.sdk.openadsdk.core.ZMn.gq().Wm();
    }

    public void jK(int i) {
        if (com.bytedance.sdk.openadsdk.core.model.CJb.ax(this.Rct)) {
            com.bytedance.sdk.component.adexpress.pFY.gq<? extends View> gqVar = this.ixo;
            if (gqVar instanceof Wm) {
                ((Wm) gqVar).pFY(i);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        lK();
        ixo();
        getViewTreeObserver().addOnScrollChangedListener(this.HzY);
        com.bytedance.sdk.openadsdk.core.id.pFY().gb(this.vA, this.UF);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnScrollChangedListener(this.HzY);
        com.bytedance.sdk.openadsdk.core.id.pFY().cHk(this.vA);
        OR();
        gb(8, true, true);
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        lK();
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        int visibility;
        super.onWindowFocusChanged(z);
        if (Build.VERSION.SDK_INT < 28) {
            if (z) {
                visibility = getVisibility();
            } else {
                visibility = 8;
            }
            onWindowVisibilityChanged(visibility);
        }
        lK();
        com.bytedance.sdk.openadsdk.Wm.gb.ax.gb(this.Rct, z);
        if (z) {
            com.bytedance.sdk.openadsdk.Wm.pFY.jK.gb(this.Rct, 4);
        } else {
            com.bytedance.sdk.openadsdk.Wm.pFY.jK.gb(this.Rct, 8);
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        gb(i, true, false);
    }

    public boolean pFY(com.bytedance.sdk.component.adexpress.pFY.pn pnVar) {
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.gq
    public void setTime(CharSequence charSequence, int i, int i2, boolean z) {
        try {
            int i3 = Integer.parseInt(String.valueOf(charSequence));
            pFY(i3, i);
            com.bytedance.sdk.openadsdk.core.Is.ax.pFY pfy = this.nU;
            if (pfy != null) {
                pfy.gb(i3);
            }
        } catch (NumberFormatException unused) {
        }
    }

    public jK.gb ax(int i) {
        return new jK.gb(i);
    }

    public void gb(int i, String str) {
    }

    public boolean pFY(JSONObject jSONObject) {
        return false;
    }

    public void gb(Db.gb gbVar) {
    }

    public void gb(String str, JSONObject jSONObject) {
    }

    public void pFY(int i, int i2) {
        int iMin;
        if (TextUtils.equals(this.LQ, "banner_ad")) {
            return;
        }
        int i3 = this.bwT;
        int i4 = ((i2 < i3 || i3 < 0 || !(this.Wm || TextUtils.equals(this.LQ, "open_ad"))) && !((i == 0 && TextUtils.equals(this.LQ, "open_ad")) || jK() == 5)) ? 0 : 1;
        if (i2 <= this.bwT) {
            com.bytedance.sdk.openadsdk.core.model.bwT bwt = this.Rct;
            if (bwt != null && bwt.hZZ() != null) {
                iMin = (int) (Math.min(this.bwT, this.Rct.hZZ().cHk() * ((double) this.Rct.hZZ().ED())) - ((double) i2));
            } else {
                iMin = this.bwT - i2;
            }
        } else {
            iMin = 0;
        }
        com.bytedance.sdk.component.adexpress.pFY.pFY pfy = this.rpe;
        if (pfy != null && pfy.pFY() != null) {
            this.rpe.pFY().setTime(String.valueOf(i), i4, iMin, false);
        }
        com.bytedance.sdk.component.adexpress.pFY.gq<? extends View> gqVar = this.ixo;
        if (gqVar instanceof com.bytedance.sdk.openadsdk.core.Is.cHk.ax) {
            ((com.bytedance.sdk.openadsdk.core.Is.cHk.ax) gqVar).setTime(String.valueOf(i), i4, iMin, false);
        }
    }

    public void gb(boolean z, String str) {
    }

    public boolean gb(JSONObject jSONObject) {
        return false;
    }

    public void gb(int i, boolean z, boolean z2) {
        this.ZMn = z;
        removeCallbacks(this.we);
        removeCallbacks(this.QLD);
        if (i == 0) {
            if (z2) {
                this.QLD.run();
                return;
            } else {
                postDelayed(this.QLD, 50L);
                return;
            }
        }
        if (z2) {
            this.we.run();
        } else {
            postDelayed(this.we, 50L);
        }
    }

    public void pFY(int i, String str) {
        nU nUVarYM;
        com.bytedance.sdk.component.adexpress.pFY.gq<? extends View> gqVar = this.ixo;
        if (gqVar == null || !(gqVar instanceof Wm) || (nUVarYM = ((Wm) gqVar).YM()) == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("time", i);
            jSONObject.put("flag", str);
            nUVarYM.gb("onVideoPaused", jSONObject);
        } catch (JSONException unused) {
        }
    }

    public void gb(View view, int i, com.bytedance.sdk.component.adexpress.ax axVar) {
        View view2;
        JSONObject jSONObject;
        com.bytedance.sdk.component.utils.CJb.gb("ClickCreativeListener", "trigger Class2 method1", Integer.valueOf(i));
        if (i == -1 || axVar == null) {
            return;
        }
        HashMap map = new HashMap();
        if (ixo.ax(this.Rct)) {
            map.put("click_scence", 3);
        } else {
            map.put("click_scence", 1);
        }
        com.bytedance.sdk.openadsdk.core.model.YM ym = (com.bytedance.sdk.openadsdk.core.model.YM) axVar;
        if (com.bytedance.sdk.openadsdk.core.model.CJb.ax(this.Rct)) {
            try {
                JSONObject jSONObject2 = ym.ZMn;
                if (jSONObject2 != null) {
                    int iOptInt = jSONObject2.optInt("click_type", 0);
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("click_type", iOptInt);
                    map.put("pag_json_data", jSONObject3.toString());
                }
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.CJb.ax(th.toString(), new Object[0]);
            }
        }
        Ofk ofk = this.cHk;
        if (ofk != null) {
            ofk.gq(getDynamicShowType());
            this.cHk.gb(map);
        }
        id idVar = this.Czi;
        if (idVar != null) {
            idVar.gq(getDynamicShowType());
            this.Czi.gb(map);
        }
        float f = ym.gb;
        float f2 = ym.pFY;
        float f3 = ym.ax;
        float f4 = ym.gq;
        boolean z = ym.kf;
        SparseArray<ax.gb> sparseArray = ym.pn;
        if (sparseArray == null || sparseArray.size() == 0) {
            sparseArray = this.sF;
        }
        SparseArray<ax.gb> sparseArray2 = sparseArray;
        String str = ym.Is;
        if (view == null) {
            view2 = this;
        } else {
            jSONObjectGb = view != this ? gb(view) : null;
            view2 = view;
        }
        ym.Rct = i;
        if (jSONObjectGb != null && ym.Db == null) {
            ym.Db = jSONObjectGb;
        }
        if (i != 13) {
            switch (i) {
                case 1:
                    FrameLayout frameLayout = this.Db;
                    if (frameLayout != null) {
                        frameLayout.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0));
                    }
                    com.bytedance.sdk.openadsdk.core.model.bwT bwt = this.Rct;
                    if (bwt == null || bwt.VsY() != 1 || z) {
                        id idVar2 = this.Czi;
                        if (idVar2 != null) {
                            idVar2.gb(ym);
                            this.Czi.gb(str);
                            this.Czi.gb(view2, f, f2, f3, f4, sparseArray2, z);
                        }
                        PAGExpressAdWrapperListener pAGExpressAdWrapperListener = this.jK;
                        if (pAGExpressAdWrapperListener != null && !ym.fw) {
                            pAGExpressAdWrapperListener.onAdClicked();
                            break;
                        }
                    }
                    break;
                case 2:
                    if (ym.YM > 0) {
                        UF.gb(true);
                    }
                    Ofk ofk2 = this.cHk;
                    if (ofk2 != null) {
                        ofk2.gb(ym);
                        this.cHk.gb(str);
                        if (com.bytedance.sdk.openadsdk.core.model.CJb.ax(this.Rct) && (jSONObject = ym.ZMn) != null) {
                            this.cHk.gq(jSONObject.optBoolean("is_ceiling_page", false));
                        }
                        this.cHk.gb(view2, f, f2, f3, f4, sparseArray2, z);
                    }
                    PAGExpressAdWrapperListener pAGExpressAdWrapperListener2 = this.jK;
                    if (pAGExpressAdWrapperListener2 != null && !ym.fw) {
                        pAGExpressAdWrapperListener2.onAdClicked();
                    }
                    UF.gb(false);
                    com.bytedance.sdk.openadsdk.Wm.pFY.jK.gb(this.Rct, 9);
                    break;
                case 3:
                    TTDislikeDialogAbstract tTDislikeDialogAbstract = this.gq;
                    if (tTDislikeDialogAbstract != null) {
                        tTDislikeDialogAbstract.show();
                    } else {
                        com.bytedance.sdk.openadsdk.ax.ax axVar2 = this.ax;
                        if (axVar2 != null) {
                            axVar2.gb();
                        } else {
                            TTDelegateActivity.gb(this.Rct, this.vA);
                        }
                    }
                    break;
                case 4:
                    FrameLayout frameLayout2 = this.Db;
                    if (frameLayout2 != null) {
                        frameLayout2.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0));
                    }
                    com.bytedance.sdk.openadsdk.core.model.bwT bwt2 = this.Rct;
                    if (bwt2 == null || bwt2.VsY() != 1 || z) {
                        iwK.ax(this.Rct);
                        if ("embeded_ad".equals(this.LQ) && rpe() && !this.pn && iwK.ax(this.Rct)) {
                            Ofk ofk3 = this.cHk;
                            if (ofk3 != null) {
                                ofk3.gb(ym);
                                this.cHk.gb(str);
                                this.cHk.gb(view2, f, f2, f3, f4, sparseArray2, z);
                            }
                        } else {
                            id idVar3 = this.Czi;
                            if (idVar3 != null) {
                                idVar3.gb(ym);
                                this.Czi.gb(str);
                                this.Czi.gb(view2, f, f2, f3, f4, sparseArray2, z);
                            }
                        }
                        PAGExpressAdWrapperListener pAGExpressAdWrapperListener3 = this.jK;
                        if (pAGExpressAdWrapperListener3 != null && !ym.fw) {
                            pAGExpressAdWrapperListener3.onAdClicked();
                            break;
                        }
                    }
                    break;
                case 5:
                    gb(!this.ED, "dynamicClick");
                    break;
                case 6:
                    gb();
                    break;
                case 7:
                    TTWebsiteActivity.gb(this.id, this.Rct, this.LQ);
                    break;
            }
            return;
        }
        int i2 = ym.BPf;
        if (i2 >= 0) {
            JSONObject jSONObject4 = new JSONObject();
            try {
                jSONObject4.put("switch", i2);
                gb(jSONObject4);
            } catch (Throwable unused) {
            }
        }
    }

    public void Czi(int i) {
        com.bytedance.sdk.component.adexpress.pFY.gq<? extends View> gqVar = this.ixo;
        if ((gqVar instanceof com.bytedance.sdk.openadsdk.core.Is.cHk.cHk) && i == 4) {
            ((com.bytedance.sdk.openadsdk.core.Is.cHk.cHk) gqVar).LQ();
        }
    }

    public CJb(Context context, com.bytedance.sdk.openadsdk.core.model.bwT bwt, AdSlot adSlot, String str, boolean z, boolean z2) {
        super(context);
        this.gb = true;
        this.pFY = 0;
        this.LQ = "embeded_ad";
        this.Ofk = null;
        this.kf = false;
        this.ZMn = true;
        this.fw = -1;
        this.MW = "";
        this.ED = false;
        this.Xia = true;
        this.bwT = -1;
        this.lw = new com.bytedance.sdk.openadsdk.gq.Czi();
        this.lK = 0L;
        this.Lb = new AtomicBoolean(false);
        this.HzY = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.bytedance.sdk.openadsdk.core.id.CJb.1
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public void onScrollChanged() {
                CJb cJb = CJb.this;
                if (cJb.ZMn && cJb.id()) {
                    CJb.this.lK();
                    CJb cJb2 = CJb.this;
                    cJb2.removeCallbacks(cJb2.jnv);
                    CJb cJb3 = CJb.this;
                    cJb3.postDelayed(cJb3.jnv, 500L);
                }
            }
        };
        this.jnv = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.id.CJb.2
            @Override // java.lang.Runnable
            public void run() {
                if (!vA.gb(CJb.this, 0, 5, false)) {
                    CJb.this.cHk(8);
                } else {
                    CJb cJb = CJb.this;
                    cJb.cHk(cJb.getVisibility());
                }
            }
        };
        this.QLD = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.id.CJb.3
            @Override // java.lang.Runnable
            public void run() {
                CJb.this.cHk(0);
            }
        };
        this.we = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.id.CJb.4
            @Override // java.lang.Runnable
            public void run() {
                CJb.this.cHk(8);
            }
        };
        this.Ah = 8;
        this.sF = new SparseArray<>();
        this.Cp = -1.0f;
        this.TXb = -1.0f;
        this.FR = -1.0f;
        this.wQM = -1.0f;
        this.Kj = 0L;
        this.LQ = str;
        this.id = context;
        this.Rct = bwt;
        this.Is = adSlot;
        this.ED = z;
        this.Xia = z2;
        Czi();
    }

    public static JSONObject gb(View view) {
        try {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("width", view.getWidth());
            jSONObject.put("height", view.getHeight());
            jSONObject.put("left", iArr[0]);
            jSONObject.put(ViewHierarchyConstants.DIMENSION_TOP_KEY, iArr[1]);
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    public void gb(com.bytedance.sdk.component.adexpress.pFY.gq<? extends View> gqVar, com.bytedance.sdk.component.adexpress.pFY.pn pnVar) {
        com.bytedance.sdk.openadsdk.core.model.bwT bwt;
        this.Lb.set(true);
        this.ixo = gqVar;
        gqVar.ax();
        if (this.Ah != getWindowVisibility() && Ofk()) {
            cHk(getWindowVisibility());
        }
        if (gqVar.ax() == 3 && (bwt = this.Rct) != null && bwt.HMo() == 1) {
            this.Rct.Ofk(0);
        }
        if (gqVar.ax() != 1) {
            View viewJK = gqVar.jK();
            if (viewJK.getParent() != null) {
                ((ViewGroup) viewJK.getParent()).removeView(viewJK);
            }
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < getChildCount(); i++) {
                arrayList.add(getChildAt(i));
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (arrayList.get(i2) instanceof com.bytedance.sdk.component.id.cHk) {
                    removeView((View) arrayList.get(i2));
                }
            }
            if (com.bytedance.sdk.openadsdk.core.model.CJb.ax(this.Rct)) {
                addView(gqVar.jK(), new FrameLayout.LayoutParams(-1, -1));
            } else {
                addView(gqVar.jK());
            }
        }
        com.bytedance.sdk.openadsdk.core.model.bwT bwt2 = this.Rct;
        if (bwt2 != null) {
            com.bytedance.sdk.openadsdk.kf.ax.gb(bwt2.Czi(), this.lK, this.LQ, gqVar.ax());
        }
        com.bytedance.sdk.component.adexpress.pFY.id idVar = this.tR;
        if (idVar != null) {
            ((Db) idVar).Is();
        }
        PAGExpressAdWrapperListener pAGExpressAdWrapperListener = this.jK;
        if (pAGExpressAdWrapperListener != null) {
            pAGExpressAdWrapperListener.onRenderSuccess(this, (float) pnVar.ax(), (float) pnVar.gq());
        }
        if ((this.ixo instanceof com.bytedance.sdk.openadsdk.core.Is.cHk.cHk) && com.bytedance.sdk.openadsdk.core.model.ZMn.gb(this.Rct)) {
            Wm();
        }
        if (pFY(pnVar)) {
            com.bytedance.sdk.openadsdk.Wm.pFY.jK.gb(this, this.Rct, ax(getDynamicShowType()));
        }
        ED ed = this.iwK;
        if (ed != null) {
            ed.gb(this.Rct, this.LQ);
        }
    }

    public JSONObject gb(JSONObject jSONObject, com.bytedance.sdk.openadsdk.core.model.bwT bwt) {
        if (!(this.ixo instanceof Wm)) {
            return null;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            int renderEngineCacheType = getRenderEngineCacheType();
            if (bwt != null) {
                if (bwt.PeT() != null && bwt.PeT().Rct()) {
                    jSONObject.put("engine_version", bwt.PeT().Is());
                } else if (bwt.xw() != null) {
                    jSONObject.put("engine_version", a.k);
                } else {
                    jSONObject.put("engine_version", "v1");
                }
            }
            jSONObject.put("engine_type", renderEngineCacheType);
            return jSONObject;
        } catch (Exception e) {
            e.getMessage();
            return jSONObject;
        }
    }

    public void gb(com.bytedance.sdk.component.adexpress.pFY.gq gqVar) {
        if (this.nU == null) {
            return;
        }
        try {
            if (gqVar instanceof com.bytedance.sdk.openadsdk.core.Is.cHk.cHk) {
                ViewGroup viewGroup = (ViewGroup) ((com.bytedance.sdk.openadsdk.core.Is.cHk.cHk) gqVar).cHk().Is();
                this.eo = viewGroup;
                if (viewGroup != null) {
                    this.nU.gb();
                    View viewPFY = this.nU.pFY();
                    if (viewPFY != null) {
                        ViewGroup viewGroup2 = (ViewGroup) viewPFY.getParent();
                        if (viewGroup2 != null) {
                            viewGroup2.removeView(viewPFY);
                        }
                        this.eo.addView(viewPFY, new ViewGroup.LayoutParams(-1, -1));
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }
}
