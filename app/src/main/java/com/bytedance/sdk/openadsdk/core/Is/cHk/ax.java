package com.bytedance.sdk.openadsdk.core.Is.cHk;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.bytedance.adsdk.ugeno.core.Rct;
import com.bytedance.adsdk.ugeno.core.YM;
import com.bytedance.adsdk.ugeno.core.kf;
import com.bytedance.adsdk.ugeno.gq.cHk;
import com.bytedance.sdk.component.adexpress.pFY.Ofk;
import com.bytedance.sdk.component.adexpress.pFY.pn;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.id.CJb;
import com.bytedance.sdk.openadsdk.core.model.YM;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.model.ixo;
import com.bytedance.sdk.openadsdk.core.pFY.ax;
import com.bytedance.sdk.openadsdk.core.settings.Db;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.bytedance.sdk.openadsdk.utils.UF;
import com.smartdigimkt.o1.b;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class ax implements YM, kf, com.bytedance.sdk.component.adexpress.dynamic.gq, com.bytedance.sdk.component.adexpress.pFY.gq<View> {
    private static float MW = 0.0f;
    private static float OR = 0.0f;
    protected static int eo = 24;
    private static long ixo;
    private static float oD;
    private static float pst;
    protected long BPf;
    protected FrameLayout Czi;
    protected com.bytedance.adsdk.ugeno.pFY.ax Db;
    protected WeakReference<View> ED;
    protected pn LQ;
    protected Ofk Ofk;
    protected com.bytedance.adsdk.ugeno.pFY.ax Rct;
    protected float YM;
    protected float ZMn;
    protected com.bytedance.adsdk.ugeno.pFY.ax<View> ax;
    protected String bwT;
    protected gb cHk;
    protected long fw;
    protected Rct gb;
    protected JSONObject gq;
    protected com.bytedance.sdk.openadsdk.core.id.kf id;
    protected bwT jK;
    protected float kf;
    private com.bytedance.sdk.component.adexpress.pFY.Czi lK;
    protected JSONObject lw;
    private gq nU;
    protected Context pFY;
    protected float pn;
    private final boolean rpe;
    private CJb vA;
    protected boolean CJb = true;
    public SparseArray<ax.gb> Wm = new SparseArray<>();
    private String UF = "";
    private final com.bytedance.sdk.component.Ofk.Ofk Xia = new com.bytedance.sdk.component.Ofk.Ofk("ugen_render_template") { // from class: com.bytedance.sdk.openadsdk.core.Is.cHk.ax.1
        @Override // java.lang.Runnable
        public void run() {
            ax axVar = ax.this;
            axVar.gq = axVar.gb();
            if (ax.this.vA != null) {
                ax axVar2 = ax.this;
                axVar2.UF = axVar2.vA.getUgenTemplateErrorReason();
            } else {
                ax.this.UF = "expressView is null";
            }
            com.bytedance.sdk.openadsdk.core.pn.ax().post(ax.this.iwK);
        }
    };
    private final Runnable iwK = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Is.cHk.ax.2
        @Override // java.lang.Runnable
        public void run() {
            if (ax.this.lK != null) {
                ax axVar = ax.this;
                axVar.pFY(axVar.lK);
            }
        }
    };
    private boolean Lb = false;
    protected AtomicBoolean Is = new AtomicBoolean(false);

    public com.bytedance.adsdk.ugeno.pFY.ax Czi() {
        return null;
    }

    public void gb(long j, long j2) {
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.gq
    public void onvideoComplate() {
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.gq
    public void setTimeUpdate(int i) {
    }

    private void LQ() {
        com.bytedance.adsdk.ugeno.pFY.ax<T> axVarGq;
        if (this.ax == null) {
            return;
        }
        if (this.jK.rc() && (axVarGq = this.ax.gq("tvskip")) != 0) {
            axVarGq.ax(8);
        }
        com.bytedance.adsdk.ugeno.pFY.ax<T> axVarGq2 = this.ax.gq("skip");
        if (axVarGq2 != 0 && (axVarGq2 instanceof com.bytedance.adsdk.ugeno.id.gq.ax)) {
            if (!Db.Bt().Db(String.valueOf(this.jK.ItR())) || this.jK.HMo() == 5 || this.jK.HMo() == 6 || this.jK.qX() == 3) {
                ((com.bytedance.adsdk.ugeno.id.gq.ax) axVarGq2).Rct("local://tt_close_btn");
                axVarGq2.pFY();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pFY(com.bytedance.sdk.component.adexpress.pFY.Czi czi) {
        this.cHk.MW().gb();
        if (this.gq == null) {
            czi.gb(Sdk.SDKError.Reason.OMSDK_JS_WRITE_FAILED_VALUE, "ugen template is null real reason is " + this.UF);
            return;
        }
        if (this.lw == null) {
            czi.gb(Sdk.SDKError.Reason.OMSDK_JS_WRITE_FAILED_VALUE, "ugen data is null");
            return;
        }
        int iGq = gq();
        if (this.gb.gb()) {
            List<String> listPFY = this.gb.pFY();
            if (listPFY == null) {
                czi.gb(138, "unknow widget");
                return;
            }
            czi.gb(138, "unknow widget;" + listPFY.toString());
            return;
        }
        if (iGq != 0) {
            czi.gb(iGq, "ugen render fail");
            return;
        }
        if (this.ax == null) {
            czi.gb(138, "ugen render error");
            return;
        }
        pFY pfy = new pFY();
        this.LQ = pfy;
        pfy.gb(true);
        this.LQ.gb(ax());
        setSoundMute(this.rpe);
        LQ();
        com.bytedance.adsdk.ugeno.pFY.ax axVarOfk = Ofk();
        this.Rct = axVarOfk;
        if (axVarOfk != null && (axVarOfk instanceof com.bytedance.sdk.openadsdk.core.Is.pFY.gq.pFY)) {
            ((pFY) this.LQ).gb((FrameLayout) ((com.bytedance.sdk.openadsdk.core.Is.pFY.gq.pFY) axVarOfk).gq());
        }
        com.bytedance.adsdk.ugeno.pFY.ax axVarId = id();
        gq gqVar = this.nU;
        if (gqVar != null) {
            gqVar.gb();
        }
        if (axVarId != null && axVarId.Is() != null) {
            this.ED = new WeakReference<>(axVarId.Is());
        }
        com.bytedance.adsdk.ugeno.pFY.ax axVarCHk = cHk();
        this.Db = axVarCHk;
        if (axVarCHk != null && (axVarCHk instanceof com.bytedance.adsdk.ugeno.id.pFY.pFY)) {
            ((pFY) this.LQ).pFY((FrameLayout) axVarCHk.Is());
        }
        if (ixo.ax(this.jK)) {
            com.bytedance.adsdk.ugeno.pFY.ax axVarCzi = Czi();
            if (axVarCzi instanceof com.bytedance.sdk.openadsdk.core.Is.pFY.pFY.pFY) {
                ((pFY) this.LQ).ax(((com.bytedance.sdk.openadsdk.core.Is.pFY.pFY.pFY) axVarCzi).gq());
            }
        }
        int iUF = this.ax.UF();
        int iXia = this.ax.Xia();
        this.Czi.removeAllViews();
        this.Czi.addView(this.ax.Is(), new FrameLayout.LayoutParams(iUF, iXia));
        float fOR = this.cHk.OR();
        float fPst = this.cHk.pst();
        float fPFY = Lb.pFY(this.pFY, fOR);
        float fPFY2 = Lb.pFY(this.pFY, fPst);
        if (ax() != 7) {
            this.Czi.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        } else if (fPst <= 0.0f) {
            this.Czi.setLayoutParams(new FrameLayout.LayoutParams((int) fPFY, -2));
        } else {
            this.Czi.setLayoutParams(new FrameLayout.LayoutParams((int) fPFY, (int) fPFY2));
        }
        if (fPst <= 0.0f || fOR <= 0.0f) {
            this.Czi.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            int iAx = Lb.ax(this.pFY, this.Czi.getMeasuredWidth());
            int iAx2 = Lb.ax(this.pFY, this.Czi.getMeasuredHeight());
            this.LQ.gb(iAx);
            this.LQ.pFY(iAx2);
        } else {
            this.LQ.gb(fOR);
            this.LQ.pFY(fPst);
        }
        if (this.Is.get()) {
            czi.gb(Sdk.SDKError.Reason.TPAT_RETRY_FAILED_VALUE, "ugen render timeout");
        } else {
            this.gb.gb(this.ax, "renderDidFinish", new Object[0]);
            czi.gb(this.Czi, this.LQ);
        }
    }

    public com.bytedance.adsdk.ugeno.pFY.ax Ofk() {
        com.bytedance.adsdk.ugeno.pFY.ax<View> axVar = this.ax;
        if (axVar == null) {
            return null;
        }
        return axVar.gq("video");
    }

    @Override // com.bytedance.sdk.component.adexpress.pFY.gq
    public int ax() {
        return this.jK.KiD();
    }

    public com.bytedance.adsdk.ugeno.pFY.ax cHk() {
        com.bytedance.adsdk.ugeno.pFY.ax<View> axVar = this.ax;
        if (axVar == null) {
            return null;
        }
        return axVar.jK("PlayableComponent");
    }

    @Override // com.bytedance.adsdk.ugeno.core.kf
    public void gb(com.bytedance.adsdk.ugeno.pFY.ax axVar, String str, cHk.gb gbVar) {
    }

    public int gq() {
        this.gb.gb((kf) this);
        this.gb.gb((YM) this);
        com.bytedance.adsdk.ugeno.pFY.ax<View> axVarGb = this.gb.gb(this.gq);
        this.ax = axVarGb;
        gq gqVar = this.nU;
        if (gqVar != null && axVarGb != null) {
            gqVar.gb(axVarGb);
        }
        this.cHk.MW().pFY();
        this.cHk.MW().ax();
        this.gb.pFY(this.lw);
        return 0;
    }

    public com.bytedance.adsdk.ugeno.pFY.ax id() {
        com.bytedance.adsdk.ugeno.pFY.ax<View> axVar = this.ax;
        if (axVar == null) {
            return null;
        }
        return axVar.gq("feedback");
    }

    @Override // com.bytedance.sdk.component.adexpress.pFY.gq
    public View jK() {
        return this.Czi;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.gq
    public void setSoundMute(boolean z) {
        com.bytedance.adsdk.ugeno.pFY.ax<T> axVarGq;
        com.bytedance.adsdk.ugeno.pFY.ax<View> axVar = this.ax;
        if (axVar == null || (axVarGq = axVar.gq("mute")) == 0) {
            return;
        }
        if (z) {
            ((com.bytedance.adsdk.ugeno.id.gq.ax) axVarGq).Rct("local://tt_reward_full_mute");
        } else {
            ((com.bytedance.adsdk.ugeno.id.gq.ax) axVarGq).Rct("local://tt_reward_full_unmute");
        }
        axVarGq.pFY();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.gq
    public void setTime(CharSequence charSequence, int i, int i2, boolean z) {
        if (this.ax == null) {
            return;
        }
        boolean z2 = i == 1;
        gb(charSequence, z2, i2, z);
        pFY(charSequence, z2, i2, z);
    }

    static {
        if (ZMn.gb() != null) {
            eo = ZMn.pFY();
        }
    }

    public ax(Context context, bwT bwt, boolean z, gb gbVar, ViewGroup viewGroup) {
        this.pFY = context;
        this.rpe = z;
        this.gb = new Rct(context);
        this.jK = bwt;
        this.cHk = gbVar;
        this.Czi = new FrameLayout(context);
        if (viewGroup instanceof CJb) {
            this.vA = (CJb) viewGroup;
        }
        this.bwT = gbVar.gq();
        JSONObject jSONObjectPFY = pFY();
        this.lw = jSONObjectPFY;
        this.nU = new gq(this.pFY, this.jK, this.bwT, jSONObjectPFY);
    }

    @Override // com.bytedance.sdk.component.adexpress.pFY.gq
    public void gb(com.bytedance.sdk.component.adexpress.pFY.Czi czi) {
        this.lK = czi;
        UF.pFY(this.Xia);
    }

    public JSONObject gb() {
        return this.cHk.ax();
    }

    public void gb(boolean z) {
        this.Is.set(z);
    }

    public void gb(Ofk ofk) {
        this.Ofk = ofk;
    }

    public void gb(com.bytedance.sdk.openadsdk.core.id.kf kfVar) {
        this.id = kfVar;
    }

    public void gb(com.bytedance.sdk.openadsdk.core.widget.jK jKVar) {
        gq gqVar = this.nU;
        if (gqVar != null) {
            gqVar.gb(jKVar);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.core.kf
    public void gb(com.bytedance.adsdk.ugeno.core.Db db, kf.pFY pfy, kf.gb gbVar) {
        if (db == null) {
            return;
        }
        if (db.pFY() == 1 || db.pFY() == 4) {
            gb(db);
        }
        if (db.pFY() == 10) {
            gb(db.ax());
        }
        if (pfy == null || db.gq() == null) {
            return;
        }
        pfy.gb(db.gq());
    }

    private void gb(JSONObject jSONObject) {
        com.bytedance.adsdk.ugeno.pFY.ax<T> axVarGq;
        if (this.ax == null || jSONObject == null) {
            return;
        }
        String strOptString = jSONObject.optString("type");
        String strOptString2 = jSONObject.optString("nodeId");
        if (TextUtils.isEmpty(strOptString2) || (axVarGq = this.ax.gq(strOptString2)) == 0) {
            return;
        }
        if (TextUtils.equals(strOptString, "onShow")) {
            axVarGq.ax(0);
        } else if (TextUtils.equals(strOptString, "onDismiss")) {
            axVarGq.ax(8);
        }
    }

    private void gb(com.bytedance.adsdk.ugeno.core.Db db) {
        JSONObject jSONObjectGq;
        boolean zGb;
        int i;
        String str;
        gq gqVar;
        gq gqVar2;
        gq gqVar3;
        int i2 = 5;
        boolean z = true;
        if (this.Ofk == null) {
            return;
        }
        String strOptString = db.ax().optString("type");
        if ("swiperLeft".equals(strOptString) && (gqVar3 = this.nU) != null) {
            gqVar3.pFY();
            return;
        }
        if ("swiperRight".equals(strOptString) && (gqVar2 = this.nU) != null) {
            gqVar2.ax();
            return;
        }
        if (!"swiperClick".equals(strOptString) || (gqVar = this.nU) == null) {
            jSONObjectGq = null;
            zGb = false;
            i = 0;
        } else {
            zGb = gqVar.gb(db);
            jSONObjectGq = this.nU.gq();
            i = 2;
        }
        strOptString.getClass();
        switch (strOptString) {
            case "privacy":
                i2 = 7;
                break;
            case "feedback":
                i2 = 3;
                break;
            case "mute":
                break;
            case "skip":
                i2 = 6;
                break;
            case "video":
                i2 = 4;
                break;
            case "creative":
                i2 = 2;
                break;
            default:
                i2 = i;
                break;
        }
        com.bytedance.adsdk.ugeno.pFY.ax axVarGb = db.gb();
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        WeakReference<View> weakReference = this.ED;
        if (weakReference != null) {
            int[] iArrGb = Lb.gb(weakReference.get());
            if (iArrGb != null) {
                iArr = iArrGb;
            }
            int[] iArrAx = Lb.ax(this.ED.get());
            if (iArrAx != null) {
                iArr2 = iArrAx;
            }
        }
        YM.gb gbVarGb = new YM.gb().gq(this.pn).ax(this.kf).pFY(this.YM).gb(this.ZMn).pFY(this.fw).gb(this.BPf).gq(iArr[0]).jK(iArr[1]).cHk(iArr2[0]).Czi(iArr2[1]).gb(this.Wm);
        if (db.pFY() == 1 && !this.CJb) {
            z = false;
        }
        YM.gb gbVarGb2 = gbVarGb.gb(z);
        if (axVarGb == null) {
            str = "";
        } else {
            str = axVarGb.vA() + "_" + axVarGb.nU();
        }
        this.Ofk.gb(db.gb().Is(), i2, gbVarGb2.gb(str).pFY(zGb).pFY(jSONObjectGq).gb());
    }

    public JSONObject pFY() {
        return this.cHk.oD();
    }

    private void pFY(CharSequence charSequence, boolean z, int i, boolean z2) {
        com.bytedance.adsdk.ugeno.pFY.ax<T> axVarGq;
        View viewIs;
        com.bytedance.adsdk.ugeno.pFY.ax<View> axVar = this.ax;
        if (axVar == null || (axVarGq = axVar.gq("skip")) == 0 || (viewIs = axVarGq.Is()) == null) {
            return;
        }
        int i2 = 0;
        if (!z && !z2) {
            i2 = 8;
        }
        viewIs.setVisibility(i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00af  */
    @Override // com.bytedance.adsdk.ugeno.core.YM
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void gb(com.bytedance.adsdk.ugeno.pFY.ax r12, android.view.MotionEvent r13) {
        /*
            Method dump skipped, instruction units count: 244
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.Is.cHk.ax.gb(com.bytedance.adsdk.ugeno.pFY.ax, android.view.MotionEvent):void");
    }

    private void gb(CharSequence charSequence, boolean z, int i, boolean z2) {
        com.bytedance.adsdk.ugeno.pFY.ax<T> axVarGq;
        int i2;
        com.bytedance.adsdk.ugeno.pFY.ax<View> axVar = this.ax;
        if (axVar == null || (axVarGq = axVar.gq(b.l3)) == 0) {
            return;
        }
        View viewIs = axVarGq.Is();
        if (viewIs instanceof TextView) {
            try {
                i2 = Integer.parseInt((String) charSequence);
            } catch (Exception unused) {
                com.bytedance.sdk.component.utils.CJb.ax("UGenRender", "parse duration exception", charSequence);
                i2 = 0;
            }
            if (!z2 && i2 > 0 && !this.Lb) {
                viewIs.setVisibility(0);
                if (!z && this.cHk.gb() && com.bytedance.sdk.component.adexpress.gq.cHk.pFY(this.cHk.gq())) {
                    ((TextView) viewIs).setText(String.format(com.bytedance.sdk.component.utils.bwT.gb(com.bytedance.sdk.component.adexpress.gq.gb(), "tt_reward_full_skip"), Integer.valueOf(i)));
                    return;
                }
                if (!"open_ad".equals(this.cHk.gq()) && this.cHk.gb()) {
                    this.Lb = true;
                    viewIs.setVisibility(8);
                    return;
                } else {
                    ((TextView) viewIs).setText(((Object) charSequence) + CmcdData.STREAMING_FORMAT_SS);
                    return;
                }
            }
            viewIs.setVisibility(8);
        }
    }
}
