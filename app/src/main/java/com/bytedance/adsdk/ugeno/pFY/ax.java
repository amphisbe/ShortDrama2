package com.bytedance.adsdk.ugeno.pFY;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import androidx.activity.Ll1;
import com.bytedance.adsdk.ugeno.Czi.gb;
import com.bytedance.adsdk.ugeno.core.Czi;
import com.bytedance.adsdk.ugeno.core.Db;
import com.bytedance.adsdk.ugeno.core.IAnimation;
import com.bytedance.adsdk.ugeno.core.Is;
import com.bytedance.adsdk.ugeno.core.LQ;
import com.bytedance.adsdk.ugeno.core.Ofk;
import com.bytedance.adsdk.ugeno.core.YM;
import com.bytedance.adsdk.ugeno.core.fw;
import com.bytedance.adsdk.ugeno.core.kf;
import com.bytedance.adsdk.ugeno.core.pFY.cHk;
import com.bytedance.adsdk.ugeno.core.pFY.gq;
import com.bytedance.adsdk.ugeno.core.pFY.jK;
import com.bytedance.adsdk.ugeno.core.pn;
import com.bytedance.adsdk.ugeno.gb;
import com.bytedance.adsdk.ugeno.gq;
import com.bytedance.adsdk.ugeno.gq.id;
import com.bytedance.adsdk.ugeno.pFY.gb;
import com.safedk.android.analytics.events.CrashEvent;
import com.smartdigimkt.m6.a;
import com.tapjoy.TJAdUnitConstants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.io.encoding.Base64;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class ax<T extends View> implements View.OnTouchListener, kf.gb, kf.pFY, gq {

    @Deprecated
    private cHk AHb;
    protected int Ah;
    private fw Aqy;
    protected float BPf;
    private boolean BbD;
    protected float Bn;
    private boolean Bt;
    protected float CJb;
    protected float ChH;
    protected boolean Cp;
    protected gb<ViewGroup> Czi;
    protected float Db;
    protected float Dy;
    protected boolean ED;

    @Deprecated
    private com.bytedance.adsdk.ugeno.core.pFY.ax EHN;
    private JSONObject Ebt;
    private boolean FB;
    protected com.bytedance.adsdk.ugeno.gb.gb FR;
    private float GUg;
    private boolean GwD;
    protected boolean HMo;
    private String HSF;
    protected boolean HzY;
    private GradientDrawable Id;

    /* JADX INFO: renamed from: Ii, reason: collision with root package name */
    private com.bytedance.adsdk.ugeno.gq.gb.gb f24970Ii;
    private boolean Irz;
    protected String Is;
    private boolean Iye;
    protected float JCb;
    private boolean Joy;
    protected YM KY;
    protected float KiD;
    protected float Kj;
    private boolean Kq;
    protected boolean LQ;
    protected ImageView.ScaleType Lb;
    protected float MIe;
    protected boolean MW;
    protected float OR;
    protected Czi.gb Ofk;
    private boolean Oft;
    protected gb.C0193gb PeT;
    private boolean Pi;
    protected float QLD;
    private LQ Qyb;
    protected String Rct;
    protected boolean SJ;

    @Deprecated
    private com.bytedance.adsdk.ugeno.core.pFY.pFY SMs;
    protected ViewGroup.LayoutParams TXb;
    protected boolean UF;
    protected com.bytedance.adsdk.ugeno.core.cHk UZV;
    protected float VsY;
    protected float WM;
    protected boolean Wm;
    protected int Xia;
    protected Ofk Xr;
    protected float YM;
    protected float ZMn;
    private boolean ZU;
    protected JSONObject ax;
    protected Map<Integer, Db> bWe;
    protected boolean bwT;
    private com.bytedance.adsdk.ugeno.core.gb bzC;
    protected gb<ViewGroup> cHk;
    protected boolean cP;
    private boolean eE;
    protected float eff;
    protected float eo;
    protected float fOT;
    protected float fw;
    protected float gX;
    private boolean gb;
    protected JSONObject gq;
    private boolean hZZ;
    protected kf ib;
    protected Is id;
    protected String iwK;
    protected float ixo;
    protected T jK;
    protected boolean jnv;
    protected boolean jtD;
    protected float kf;
    protected float lK;

    @Deprecated
    private gq.gb lbW;
    private long lka;
    protected float lm;
    protected boolean lw;
    protected boolean nU;
    protected boolean oD;
    protected float osh;
    protected Context pFY;
    protected float pn;
    private boolean pqc;
    protected float pst;
    private boolean rQe;
    protected float rpe;
    protected float sF;
    protected String sNp;
    private String sS;
    protected int tR;
    protected float td;
    protected boolean vA;
    protected com.bytedance.adsdk.ugeno.gb.cHk wQM;
    protected float we;
    protected boolean xQf;
    private boolean xRg;
    private boolean xw;
    private boolean xz;
    protected float yF;
    private boolean yP;
    protected id yw;

    @Deprecated
    private jK zC;

    public ax(Context context) {
        this(context, null);
    }

    private void LQ() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.Is);
        this.jK.setContentDescription(sb);
    }

    @Deprecated
    private void gq() {
        com.bytedance.adsdk.ugeno.core.pFY.gq gqVarGq;
        this.jK.setVisibility(this.Ah);
        float f = this.eff;
        if (f != 0.0f) {
            this.jK.setRotation(f);
        }
        Czi.gb gbVar = this.Ofk;
        if (gbVar != null && TextUtils.isEmpty(gbVar.pFY())) {
            this.jK.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.adsdk.ugeno.pFY.ax.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ax axVar = ax.this;
                    if (axVar.Xr != null) {
                        boolean unused = axVar.Oft;
                    }
                }
            });
        } else if (pFY(1) && !this.xRg) {
            this.jK.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.adsdk.ugeno.pFY.ax.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ax axVar = ax.this;
                    if (axVar.ib == null || !axVar.Oft) {
                        return;
                    }
                    ax axVar2 = ax.this;
                    kf kfVar = axVar2.ib;
                    Db db = axVar2.bWe.get(1);
                    ax axVar3 = ax.this;
                    kfVar.gb(db, axVar3, axVar3);
                }
            });
        }
        if (this.ib != null && pFY(4)) {
            if (pFY(1)) {
                nU();
                this.GwD = true;
                this.zC = new jK(this.pFY, this.bWe.get(4), this.bWe.get(1), this.GwD, xQf());
            } else {
                nU();
                this.zC = new jK(this.pFY, this.bWe.get(4), this.GwD, xQf());
            }
        }
        if (this.ib != null && pFY(1) && this.xRg) {
            nU();
            this.EHN = new com.bytedance.adsdk.ugeno.core.pFY.ax(this.pFY, this.bWe.get(1));
        }
        id();
        if (this.ib != null && pFY(3) && (gqVarGq = com.bytedance.adsdk.ugeno.jK.gb().gq()) != null) {
            this.lbW = gqVarGq.gb(this.pFY, this);
            new Object() { // from class: com.bytedance.adsdk.ugeno.pFY.ax.3
            };
        }
        if (this.ib != null && pFY(9)) {
            cHk chk = new cHk(this.pFY, this.bWe.get(9), this);
            this.AHb = chk;
            chk.gb(this.ib);
        }
        if (pFY(10)) {
            com.bytedance.adsdk.ugeno.core.pFY.pFY pfy = new com.bytedance.adsdk.ugeno.core.pFY.pFY(this.pFY, this.bWe.get(10), this);
            this.SMs = pfy;
            pfy.gb(this.ib);
        }
    }

    private void id() {
        Db db;
        if (this.ib == null || !pFY(18) || (db = this.bWe.get(18)) == null) {
            return;
        }
        JSONObject jSONObjectAx = db.ax();
        if (jSONObjectAx != null) {
            try {
                jSONObjectAx.put("rotateZ", com.bytedance.adsdk.ugeno.ax.pFY.gb(jSONObjectAx.optString("rotateZ"), this.gq));
            } catch (JSONException unused) {
            }
        }
        this.ib.gb(db, this, this);
    }

    public void Czi() {
        com.bytedance.adsdk.ugeno.core.gb gbVar = this.bzC;
        if (gbVar != null) {
            LQ lq = new LQ(this.jK, gbVar);
            this.Qyb = lq;
            lq.gb();
        }
        com.bytedance.adsdk.ugeno.gb.gb gbVar2 = this.FR;
        if (gbVar2 != null) {
            gbVar2.gb();
        }
        com.bytedance.adsdk.ugeno.gb.cHk chk = this.wQM;
        if (chk != null) {
            chk.pFY();
        }
        id idVar = this.yw;
        if (idVar != null) {
            idVar.jK();
        }
        if (this.SMs != null && pFY(10)) {
            this.SMs.gb();
        }
        if (this.AHb != null && pFY(9)) {
            this.AHb.gb();
        }
        jK jKVar = this.zC;
        if (jKVar != null) {
            jKVar.gb();
        }
        this.lka = System.currentTimeMillis();
    }

    public void HzY() {
    }

    public T Is() {
        return this.jK;
    }

    public void Ofk() {
        LQ lq = this.Qyb;
        if (lq != null) {
            lq.pFY();
        }
        com.bytedance.adsdk.ugeno.gb.gb gbVar = this.FR;
        if (gbVar != null) {
            gbVar.ax();
        }
        com.bytedance.adsdk.ugeno.gb.cHk chk = this.wQM;
        if (chk != null) {
            chk.ax();
        }
    }

    public JSONObject Rct() {
        return this.gq;
    }

    public ax<T> cHk(String str) {
        return ax(str);
    }

    public T gb() {
        return null;
    }

    public ax<T> jK(String str) {
        return pFY(str);
    }

    public void jnv() {
    }

    public void pFY(JSONObject jSONObject) {
        this.gq = jSONObject;
        Db();
    }

    public ax(Context context, gb<ViewGroup> gbVar) {
        this.Db = -2.0f;
        this.pn = -2.0f;
        this.sNp = "solid";
        this.Ah = 0;
        this.Cp = true;
        this.Kj = 0.0f;
        this.KiD = 0.0f;
        this.WM = 0.0f;
        this.lm = 1.0f;
        this.fOT = 1.0f;
        this.yF = 1.0f;
        this.gX = 0.0f;
        this.JCb = 0.0f;
        this.MIe = 0.0f;
        this.eff = 0.0f;
        this.osh = 1.0f;
        this.Kq = true;
        this.Oft = true;
        this.pqc = false;
        this.FB = false;
        this.ZU = false;
        this.GUg = 12.0f;
        this.pFY = context;
        this.cHk = gbVar;
        this.bWe = new HashMap();
        this.Id = new GradientDrawable();
        this.jK = (T) gb();
    }

    private void HMo() {
        if (TextUtils.equals("dashed", this.sNp)) {
            GradientDrawable gradientDrawable = this.Id;
            float f = this.VsY;
            gradientDrawable.setStroke((int) f, this.tR, 3.0f * f, f);
        } else {
            if (!TextUtils.equals("dotted", this.sNp)) {
                this.Id.setStroke((int) this.VsY, this.tR);
                return;
            }
            GradientDrawable gradientDrawable2 = this.Id;
            float f2 = this.VsY;
            gradientDrawable2.setStroke((int) f2, this.tR, f2 / 2.0f, f2);
        }
    }

    private ImageView.ScaleType Is(String str) {
        str.getClass();
        switch (str) {
            case "center":
                this.Lb = ImageView.ScaleType.CENTER;
                break;
            case "fit":
                this.Lb = ImageView.ScaleType.FIT_CENTER;
                break;
            case "crop":
                this.Lb = ImageView.ScaleType.CENTER_CROP;
                break;
            default:
                this.Lb = ImageView.ScaleType.FIT_XY;
                break;
        }
        return this.Lb;
    }

    private boolean Rct(String str) {
        return TextUtils.isEmpty(str) || !TextUtils.equals(str, "hidden");
    }

    private void ax() {
        if (this.gb) {
            this.jK.setTranslationX(this.KiD);
        }
        if (this.Irz) {
            this.jK.setTranslationY(this.WM);
        }
        if (this.xw) {
            this.jK.setScaleX(this.fOT);
        }
        if (this.eE) {
            this.jK.setScaleY(this.yF);
        }
        if (this.xz) {
            this.jK.setRotation(this.gX);
        }
        if (this.hZZ) {
            this.jK.setRotationX(this.JCb);
        }
        if (this.Bt) {
            this.jK.setRotationY(-this.MIe);
        }
        if (this.rQe) {
            this.jK.setAlpha(this.osh);
        }
        float f = this.eff;
        if (f != 0.0f) {
            this.jK.setRotation(f);
        }
        if (this.xz || this.hZZ || this.Bt) {
            this.jK.setCameraDistance(10000.0f);
        }
    }

    private void jtD() {
        float f = this.cP ? this.we : this.QLD;
        float f2 = this.xQf ? this.Bn : this.QLD;
        float f3 = this.HMo ? this.td : this.QLD;
        float f4 = this.jtD ? this.ChH : this.QLD;
        this.Id.setCornerRadii(new float[]{f, f, f2, f2, f4, f4, f3, f3});
    }

    public float BPf() {
        return this.JCb;
    }

    public float Bn() {
        T t = this.jK;
        if (t instanceof com.bytedance.adsdk.ugeno.gb.Czi) {
            return ((com.bytedance.adsdk.ugeno.gb.Czi) t).getStretch();
        }
        return 0.0f;
    }

    public float CJb() {
        return this.MIe;
    }

    public float ChH() {
        T t = this.jK;
        if (t instanceof com.bytedance.adsdk.ugeno.gb.Czi) {
            return ((com.bytedance.adsdk.ugeno.gb.Czi) t).getRubIn();
        }
        return 0.0f;
    }

    public void Db() {
        this.ZU = this.gq.optBoolean("gesture_through_enable", false);
    }

    public com.bytedance.adsdk.ugeno.gq.gb.gb Dy() {
        return this.f24970Ii;
    }

    public float ED() {
        return this.osh;
    }

    public int Lb() {
        return this.Xia;
    }

    public gb MW() {
        return this.cHk;
    }

    public ViewGroup.LayoutParams OR() {
        return this.TXb;
    }

    public boolean QLD() {
        return this.sF > 0.0f;
    }

    public int UF() {
        return (int) this.Db;
    }

    public kf Wm() {
        return this.ib;
    }

    public int Xia() {
        return (int) this.pn;
    }

    public float YM() {
        return this.WM;
    }

    public float ZMn() {
        return this.fOT;
    }

    public float bwT() {
        return this.QLD;
    }

    @Override // com.bytedance.adsdk.ugeno.gq
    public void cHk() {
        if (this.Aqy == null || this.Pi) {
            return;
        }
        this.Pi = true;
    }

    public boolean cP() {
        return this.BbD;
    }

    public float eo() {
        return this.eff;
    }

    public float fw() {
        return this.yF;
    }

    public void gb(JSONObject jSONObject) {
        this.gq = jSONObject;
        Db();
        JSONObject jSONObject2 = this.ax;
        if (jSONObject2 == null) {
            return;
        }
        Iterator<String> itKeys = jSONObject2.keys();
        gb.C0203gb c0203gbLQ = Ll1.IL1Iii(this.cHk) ? this.cHk.LQ() : null;
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strGb = com.bytedance.adsdk.ugeno.ax.pFY.gb(this.ax.optString(next), jSONObject);
            gb(next, strGb);
            if (c0203gbLQ != null) {
                c0203gbLQ.gb(this.pFY, next, strGb);
            }
        }
        if (c0203gbLQ != null) {
            gb(c0203gbLQ.gb());
        }
        if (this.Ebt == null || this.gq == null) {
            return;
        }
        try {
            if (!oD()) {
                this.gq.put("i18n", this.Ebt);
                return;
            }
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("i18n", this.Ebt);
            this.gq.put("xNode", jSONObject3);
        } catch (JSONException unused) {
        }
    }

    public boolean iwK() {
        return this.Cp;
    }

    @Override // com.bytedance.adsdk.ugeno.gq
    public void jK() {
        if (this.Aqy == null || this.Iye) {
            return;
        }
        this.Iye = true;
    }

    public float kf() {
        return this.KiD;
    }

    public JSONObject lK() {
        return this.ax;
    }

    public long lw() {
        return this.lka;
    }

    public String nU() {
        return this.Is;
    }

    public boolean oD() {
        return this.LQ;
    }

    public void pn() {
        this.jK.setPadding((int) (this.MW ? this.rpe : this.lK), (int) (this.vA ? this.OR : this.lK), (int) (this.nU ? this.ixo : this.lK), (int) (this.UF ? this.pst : this.lK));
    }

    public Czi.gb pst() {
        return this.Ofk;
    }

    public void rpe() {
        BitmapDrawable bitmapDrawable;
        Bitmap bitmapGb;
        if (TextUtils.isEmpty(this.iwK)) {
            if (this.SJ) {
                gb(this.PeT);
                return;
            } else {
                this.Id.setColor(this.Xia);
                gq(this.Xia);
                return;
            }
        }
        if (!this.iwK.startsWith("local://")) {
            ixo();
            return;
        }
        String strReplace = this.iwK.replace("local://", "");
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inPreferredConfig = this.HzY ? Bitmap.Config.ARGB_4444 : Bitmap.Config.RGB_565;
            options.inPurgeable = true;
            options.inInputShareable = true;
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(this.pFY.getResources().openRawResource(com.bytedance.adsdk.ugeno.Czi.gq.pFY(this.pFY, strReplace)), null, options);
            if (this.HzY && (bitmapGb = com.bytedance.adsdk.ugeno.Czi.Ofk.gb(this.pFY, bitmapDecodeStream, (int) this.Dy)) != null) {
                bitmapDrawable = new BitmapDrawable(this.pFY.getResources(), bitmapGb);
                gb(bitmapDrawable);
            } else {
                BitmapDrawable bitmapDrawable2 = new BitmapDrawable(this.pFY.getResources(), bitmapDecodeStream);
                bitmapDrawable = bitmapDrawable2;
                gb(bitmapDrawable);
            }
        } catch (Throwable unused) {
        }
    }

    public float td() {
        T t = this.jK;
        if (t instanceof com.bytedance.adsdk.ugeno.gb.Czi) {
            return ((com.bytedance.adsdk.ugeno.gb.Czi) t).getShine();
        }
        return 0.0f;
    }

    public String vA() {
        return this.Rct;
    }

    public float we() {
        T t = this.jK;
        if (t instanceof com.bytedance.adsdk.ugeno.gb.Czi) {
            return ((com.bytedance.adsdk.ugeno.gb.Czi) t).getRipple();
        }
        return 0.0f;
    }

    public boolean xQf() {
        return this.ZU;
    }

    public void ixo() {
        com.bytedance.adsdk.ugeno.jK.gb().pFY().gb(this.id, this.iwK, new gb.InterfaceC0198gb() { // from class: com.bytedance.adsdk.ugeno.pFY.ax.4
            @Override // com.bytedance.adsdk.ugeno.gb.InterfaceC0198gb
            public void gb(final Bitmap bitmap) {
                if (bitmap == null) {
                    return;
                }
                ax axVar = ax.this;
                if (!axVar.HzY) {
                    com.bytedance.adsdk.ugeno.Czi.Ofk.gb(new Runnable() { // from class: com.bytedance.adsdk.ugeno.pFY.ax.4.2
                        @Override // java.lang.Runnable
                        public void run() {
                            ax.this.gb(new BitmapDrawable(bitmap));
                        }
                    });
                    return;
                }
                final Bitmap bitmapGb = com.bytedance.adsdk.ugeno.Czi.Ofk.gb(axVar.pFY, bitmap, (int) axVar.Dy);
                if (bitmapGb != null) {
                    com.bytedance.adsdk.ugeno.Czi.Ofk.gb(new Runnable() { // from class: com.bytedance.adsdk.ugeno.pFY.ax.4.1
                        @Override // java.lang.Runnable
                        public void run() {
                            ax.this.gb(new BitmapDrawable(bitmapGb));
                        }
                    });
                }
            }
        });
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        jK jKVar;
        kf kfVar;
        com.bytedance.adsdk.ugeno.core.pFY.ax axVar;
        motionEvent.toString();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1 || action == 3) {
                jnv();
            }
        } else {
            HzY();
        }
        YM ym = this.KY;
        if (ym != null) {
            ym.gb(this, motionEvent);
        }
        if (pFY(17) && motionEvent.getAction() == 0) {
            this.ib.gb(this.bWe.get(17), this, this);
        }
        if (pFY(1) && this.xRg && (kfVar = this.ib) != null && (axVar = this.EHN) != null) {
            return axVar.gb(kfVar, this, motionEvent);
        }
        kf kfVar2 = this.ib;
        if (kfVar2 != null && (jKVar = this.zC) != null) {
            return jKVar.gb(kfVar2, this, motionEvent, xQf());
        }
        id idVar = this.yw;
        if (idVar != null) {
            return idVar.gb(motionEvent);
        }
        return false;
    }

    public void pFY() {
        rpe();
        pn();
        ax(this.Ah);
        ax();
        gq();
        id idVar = this.yw;
        if (idVar != null) {
            idVar.gb();
            this.yw.pFY();
            this.yw.ax();
        }
        this.jK.setOnTouchListener(this);
        LQ();
        ViewGroup viewGroup = (ViewGroup) this.jK.getParent();
        if (viewGroup != null) {
            viewGroup.setClipChildren(!this.Kq);
        }
        com.bytedance.adsdk.ugeno.gb.gb gbVar = this.FR;
        if (gbVar != null) {
            gbVar.gq();
        }
        com.bytedance.adsdk.ugeno.gb.cHk chk = this.wQM;
        if (chk != null) {
            chk.gb();
        }
        id idVar2 = this.yw;
        if (idVar2 != null) {
            idVar2.gq();
        }
        if (this.ib == null || !pFY(22)) {
            return;
        }
        this.ib.gb(this.bWe.get(22), this, this);
    }

    public com.bytedance.adsdk.ugeno.gb.gb LQ(String str) {
        com.bytedance.adsdk.ugeno.gb.gb gbVar = this.FR;
        if (gbVar != null && TextUtils.equals(str, gbVar.jK())) {
            return this.FR;
        }
        com.bytedance.adsdk.ugeno.gb.cHk chk = this.wQM;
        if (chk != null) {
            return chk.gb(str);
        }
        return null;
    }

    public void cHk(int i) {
        if (oD()) {
            T t = this.jK;
            if (t instanceof pFY) {
                ((pFY) t).pFY(i);
                return;
            }
            ViewParent viewParent = (ViewGroup) t.getParent();
            if (viewParent instanceof pFY) {
                ((pFY) viewParent).pFY(this.jK, i);
                return;
            }
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.jK.getLayoutParams();
        layoutParams.height = i;
        this.jK.setLayoutParams(layoutParams);
    }

    public void jK(int i) {
        if (oD()) {
            T t = this.jK;
            if (t instanceof pFY) {
                ((pFY) t).gb(i);
                return;
            }
            ViewParent viewParent = (ViewGroup) t.getParent();
            if (viewParent instanceof pFY) {
                ((pFY) viewParent).gb(this.jK, i);
                return;
            }
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.jK.getLayoutParams();
        layoutParams.width = i;
        this.jK.setLayoutParams(layoutParams);
    }

    public void Ofk(String str) {
        this.Rct = str;
    }

    public List<com.bytedance.adsdk.ugeno.gq.gq.ax> id(String str) {
        id idVar;
        if (TextUtils.isEmpty(str) || (idVar = this.yw) == null) {
            return null;
        }
        return idVar.gb(str);
    }

    public void Czi(String str) {
        this.Is = str;
    }

    public void gb(fw fwVar) {
        this.Aqy = fwVar;
    }

    public void gb(YM ym) {
        this.KY = ym;
    }

    public void ax(int i) {
        ViewParent viewParent = (ViewGroup) this.jK.getParent();
        if (viewParent instanceof pFY) {
            ((pFY) viewParent).ax(this.jK, i);
        } else {
            this.jK.setVisibility(i);
        }
    }

    public void gb(kf kfVar) {
        this.ib = kfVar;
    }

    public void gb(gb.C0193gb c0193gb) {
        if (c0193gb == null) {
            return;
        }
        this.Id.setShape(0);
        this.Id.setOrientation(c0193gb.gb);
        if (Build.VERSION.SDK_INT >= 29) {
            this.Id.setColors(c0193gb.pFY, c0193gb.ax);
        } else {
            this.Id.setColors(c0193gb.pFY);
        }
        jtD();
        HMo();
        this.jK.setBackground(this.Id);
    }

    public boolean pFY(int i) {
        Map<Integer, Db> map = this.bWe;
        return map != null && map.containsKey(Integer.valueOf(i));
    }

    public void ax(JSONObject jSONObject) {
        this.ax = jSONObject;
    }

    public ax<T> pFY(String str) {
        if (TextUtils.isEmpty(this.Rct) || !TextUtils.equals(this.Rct, str)) {
            return null;
        }
        return this;
    }

    public ax<T> ax(String str) {
        if (LQ(str) != null) {
            return this;
        }
        return null;
    }

    public void pFY(String str, String str2) {
        if (TextUtils.isEmpty(str2) || this.bWe == null) {
            return;
        }
        try {
            int iGb = pn.gb(str).gb();
            Db db = new Db();
            db.gb(iGb);
            db.gb(this);
            JSONObject jSONObject = new JSONObject(str2);
            if (iGb == 3) {
                try {
                    this.GUg = Float.parseFloat(com.bytedance.adsdk.ugeno.ax.pFY.gb(jSONObject.optString("shakeAmplitude"), this.gq));
                } catch (NumberFormatException unused) {
                    this.GUg = 12.0f;
                }
            }
            if (!(this.ib instanceof com.bytedance.adsdk.ugeno.core.gb.pFY)) {
                gb(iGb, jSONObject, db);
                return;
            }
            throw null;
        } catch (JSONException unused2) {
        }
    }

    public void gq(int i) {
        this.Id.setShape(0);
        this.Id.setColor(i);
        jtD();
        HMo();
        this.jK.setBackground(this.Id);
    }

    public void gb(Drawable drawable) {
        this.jK.setBackground(drawable);
    }

    public void gb(ViewGroup.LayoutParams layoutParams) {
        T t = this.jK;
        if (t != null) {
            t.setLayoutParams(layoutParams);
        }
        this.TXb = layoutParams;
    }

    public void gb(boolean z, boolean z2) {
        if (this.jK != null) {
            gb(this.TXb);
            if (z) {
                jK((int) this.Db);
            }
            if (z2) {
                cHk((int) this.pn);
            }
        }
    }

    public ax<T> gq(String str) {
        return gb(str);
    }

    public void gb(Czi.gb gbVar) {
        this.Ofk = gbVar;
    }

    @Override // com.bytedance.adsdk.ugeno.gq
    public void pFY(Canvas canvas) {
        if (this instanceof gb) {
            com.bytedance.adsdk.ugeno.gb.gb gbVar = this.FR;
            if (gbVar != null) {
                gbVar.pFY(canvas);
            }
            com.bytedance.adsdk.ugeno.gb.cHk chk = this.wQM;
            if (chk != null) {
                chk.pFY(canvas);
            }
        }
    }

    public ax<T> gb(String str) {
        if (TextUtils.isEmpty(this.Is) || !TextUtils.equals(this.Is, str)) {
            return null;
        }
        return this;
    }

    public void gb(boolean z) {
        this.LQ = z;
    }

    public void gb(gb gbVar) {
        this.cHk = gbVar;
    }

    public void gb(Is is) {
        this.id = is;
    }

    public void gb(Ofk ofk) {
        this.Xr = ofk;
    }

    @Override // com.bytedance.adsdk.ugeno.gq
    public void pFY(int i, int i2, int i3, int i4) {
        LQ lq = this.Qyb;
        if (lq != null) {
            lq.gb(i, i2);
        }
        com.bytedance.adsdk.ugeno.gb.gb gbVar = this.FR;
        if (gbVar != null) {
            gbVar.gb(i, i2);
        }
        com.bytedance.adsdk.ugeno.gb.cHk chk = this.wQM;
        if (chk != null) {
            chk.gb(i, i2);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void gb(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        str.getClass();
        byte b = -1;
        switch (str.hashCode()) {
            case -1964681502:
                if (str.equals(TJAdUnitConstants.String.CLICKABLE)) {
                    b = 0;
                }
                break;
            case -1901681170:
                if (str.equals("onRenderSuccess")) {
                    b = 1;
                }
                break;
            case -1721943862:
                if (str.equals("translateX")) {
                    b = 2;
                }
                break;
            case -1721943861:
                if (str.equals("translateY")) {
                    b = 3;
                }
                break;
            case -1501175880:
                if (str.equals("paddingLeft")) {
                    b = 4;
                }
                break;
            case -1375815020:
                if (str.equals("minWidth")) {
                    b = 5;
                }
                break;
            case -1351184668:
                if (str.equals("onDelay")) {
                    b = 6;
                }
                break;
            case -1337252761:
                if (str.equals("onShake")) {
                    b = 7;
                }
                break;
            case -1337126126:
                if (str.equals("onSlide")) {
                    b = 8;
                }
                break;
            case -1336288090:
                if (str.equals("onTimer")) {
                    b = 9;
                }
                break;
            case -1335874424:
                if (str.equals("onTwist")) {
                    b = 10;
                }
                break;
            case -1332194002:
                if (str.equals(TJAdUnitConstants.String.BACKGROUND)) {
                    b = 11;
                }
                break;
            case -1291329255:
                if (str.equals(CrashEvent.f)) {
                    b = 12;
                }
                break;
            case -1267206133:
                if (str.equals("opacity")) {
                    b = 13;
                }
                break;
            case -1228066334:
                if (str.equals("borderTopLeftRadius")) {
                    b = 14;
                }
                break;
            case -1221029593:
                if (str.equals("height")) {
                    b = 15;
                }
                break;
            case -1081309778:
                if (str.equals("margin")) {
                    b = 16;
                }
                break;
            case -1044792121:
                if (str.equals("marginTop")) {
                    b = 17;
                }
                break;
            case -1013407967:
                if (str.equals("onDown")) {
                    b = 18;
                }
                break;
            case -933876756:
                if (str.equals("backgroundDrawable")) {
                    b = 19;
                }
                break;
            case -925180581:
                if (str.equals("rotate")) {
                    b = 20;
                }
                break;
            case -908189618:
                if (str.equals("scaleX")) {
                    b = 21;
                }
                break;
            case -908189617:
                if (str.equals("scaleY")) {
                    b = 22;
                }
                break;
            case -806339567:
                if (str.equals("padding")) {
                    b = 23;
                }
                break;
            case -681357156:
                if (str.equals("triggerFunc")) {
                    b = 24;
                }
                break;
            case -289173127:
                if (str.equals("marginBottom")) {
                    b = 25;
                }
                break;
            case -133587431:
                if (str.equals("minHeight")) {
                    b = 26;
                }
                break;
            case 3355:
                if (str.equals("id")) {
                    b = 27;
                }
                break;
            case 3176990:
                if (str.equals("i18n")) {
                    b = 28;
                }
                break;
            case 3373707:
                if (str.equals("name")) {
                    b = 29;
                }
                break;
            case 87811796:
                if (str.equals("backgroundImageBlur")) {
                    b = 30;
                }
                break;
            case 90130308:
                if (str.equals("paddingTop")) {
                    b = 31;
                }
                break;
            case 94750088:
                if (str.equals("click")) {
                    b = 32;
                }
                break;
            case 105871684:
                if (str.equals("onTap")) {
                    b = 33;
                }
                break;
            case 108285963:
                if (str.equals("ratio")) {
                    b = 34;
                }
                break;
            case 109250890:
                if (str.equals("scale")) {
                    b = 35;
                }
                break;
            case 113126854:
                if (str.equals("width")) {
                    b = 36;
                }
                break;
            case 202355100:
                if (str.equals("paddingBottom")) {
                    b = 37;
                }
                break;
            case 314070383:
                if (str.equals("animations")) {
                    b = 38;
                }
                break;
            case 320386138:
                if (str.equals("onLoadMore")) {
                    b = 39;
                }
                break;
            case 333432965:
                if (str.equals("borderTopRightRadius")) {
                    b = 40;
                }
                break;
            case 529642498:
                if (str.equals("overflow")) {
                    b = 41;
                }
                break;
            case 581268560:
                if (str.equals("borderBottomLeftRadius")) {
                    b = 42;
                }
                break;
            case 588239831:
                if (str.equals("borderBottomRightRadius")) {
                    b = 43;
                }
                break;
            case 713848971:
                if (str.equals("paddingRight")) {
                    b = 44;
                }
                break;
            case 722830999:
                if (str.equals("borderColor")) {
                    b = 45;
                }
                break;
            case 737768677:
                if (str.equals("borderStyle")) {
                    b = 46;
                }
                break;
            case 741115130:
                if (str.equals("borderWidth")) {
                    b = 47;
                }
                break;
            case 843948038:
                if (str.equals("onExposure")) {
                    b = 48;
                }
                break;
            case 975087886:
                if (str.equals("marginRight")) {
                    b = 49;
                }
                break;
            case 1052832078:
                if (str.equals("translate")) {
                    b = 50;
                }
                break;
            case 1087723621:
                if (str.equals("onAnimation")) {
                    b = 51;
                }
                break;
            case 1118509956:
                if (str.equals(TJAdUnitConstants.String.SPLIT_VIEW_ANIMATION)) {
                    b = 52;
                }
                break;
            case 1151851515:
                if (str.equals("animatorSet")) {
                    b = 53;
                }
                break;
            case 1158381436:
                if (str.equals("onPullToRefresh")) {
                    b = 54;
                }
                break;
            case 1287124693:
                if (str.equals("backgroundColor")) {
                    b = 55;
                }
                break;
            case 1292595405:
                if (str.equals("backgroundImage")) {
                    b = 56;
                }
                break;
            case 1301532860:
                if (str.equals("backgroundScale")) {
                    b = 57;
                }
                break;
            case 1349188574:
                if (str.equals("borderRadius")) {
                    b = 58;
                }
                break;
            case 1384173149:
                if (str.equals("rotateX")) {
                    b = 59;
                }
                break;
            case 1384173150:
                if (str.equals("rotateY")) {
                    b = 60;
                }
                break;
            case 1384173151:
                if (str.equals("rotateZ")) {
                    b = Base64.padSymbol;
                }
                break;
            case 1490730380:
                if (str.equals("onScroll")) {
                    b = 62;
                }
                break;
            case 1671308008:
                if (str.equals("disable")) {
                    b = 63;
                }
                break;
            case 1685004456:
                if (str.equals("onLongTap")) {
                    b = 64;
                }
                break;
            case 1941332754:
                if (str.equals("visibility")) {
                    b = 65;
                }
                break;
            case 1970934485:
                if (str.equals("marginLeft")) {
                    b = 66;
                }
                break;
            case 1997542747:
                if (str.equals("availability")) {
                    b = 67;
                }
                break;
        }
        switch (b) {
            case 0:
                this.Oft = com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, true);
                break;
            case 1:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 18:
            case 33:
            case 39:
            case 48:
            case 51:
            case 54:
            case 62:
            case 64:
                pFY(str, str2);
                break;
            case 2:
                this.gb = true;
                this.KiD = com.bytedance.adsdk.ugeno.Czi.Ofk.gb(this.pFY, com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, 0.0f));
                break;
            case 3:
                this.Irz = true;
                this.WM = com.bytedance.adsdk.ugeno.Czi.Ofk.gb(this.pFY, com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, 0.0f));
                break;
            case 4:
                this.rpe = com.bytedance.adsdk.ugeno.Czi.Ofk.gb(this.pFY, str2);
                this.MW = true;
                break;
            case 5:
                this.CJb = com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, 0.0f);
                break;
            case 11:
            case 55:
                if (com.bytedance.adsdk.ugeno.Czi.gb.ax(str2)) {
                    this.SJ = true;
                    this.PeT = com.bytedance.adsdk.ugeno.Czi.gb.pFY(str2);
                } else {
                    this.Xia = com.bytedance.adsdk.ugeno.Czi.gb.gb(str2, 0);
                    this.SJ = false;
                }
                break;
            case 12:
                this.yw = id.gb(this, str2);
                break;
            case 13:
                this.rQe = true;
                this.osh = com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, 1.0f);
                break;
            case 14:
                this.we = com.bytedance.adsdk.ugeno.Czi.Ofk.gb(this.pFY, str2);
                this.cP = true;
                break;
            case 15:
                if (TextUtils.equals(str2, "match_parent")) {
                    this.pn = -1.0f;
                } else if (TextUtils.equals(str2, "wrap_content")) {
                    this.pn = -2.0f;
                } else {
                    this.pn = com.bytedance.adsdk.ugeno.Czi.Ofk.gb(this.pFY, str2);
                }
                this.FB = true;
                break;
            case 16:
                this.kf = com.bytedance.adsdk.ugeno.Czi.Ofk.gb(this.pFY, str2);
                break;
            case 17:
                this.fw = com.bytedance.adsdk.ugeno.Czi.Ofk.gb(this.pFY, str2);
                this.Wm = true;
                break;
            case 19:
            case 56:
                this.iwK = str2;
                break;
            case 20:
                this.xz = true;
                this.gX = com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, 0.0f);
                break;
            case 21:
                this.xw = true;
                this.fOT = com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, 0.0f);
                break;
            case 22:
                this.eE = true;
                this.yF = com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, 0.0f);
                break;
            case 23:
                this.lK = com.bytedance.adsdk.ugeno.Czi.Ofk.gb(this.pFY, str2);
                this.oD = true;
                break;
            case 24:
                this.sS = str2;
                break;
            case 25:
                this.BPf = com.bytedance.adsdk.ugeno.Czi.Ofk.gb(this.pFY, str2);
                this.lw = true;
                break;
            case 26:
                this.eo = com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, 0.0f);
                break;
            case 27:
                this.Is = str2;
                break;
            case 28:
                this.Ebt = com.bytedance.adsdk.ugeno.Czi.pFY.gb(str2, (JSONObject) null);
                break;
            case 29:
                this.Rct = str2;
                break;
            case 30:
                float fGb = com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, 0.0f);
                this.Dy = fGb;
                if (fGb > 0.0f) {
                    this.HzY = true;
                }
                break;
            case 31:
                this.OR = com.bytedance.adsdk.ugeno.Czi.Ofk.gb(this.pFY, str2);
                this.vA = true;
                break;
            case 32:
                this.HSF = str2;
                break;
            case 34:
                this.sF = com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, 0.0f);
                break;
            case 35:
                this.xw = true;
                this.eE = true;
                float[] fArrAx = com.bytedance.adsdk.ugeno.gb.gq.ax(str2);
                this.fOT = fArrAx[0];
                this.yF = fArrAx[1];
                break;
            case 36:
                if (TextUtils.equals(str2, "match_parent")) {
                    this.Db = -1.0f;
                } else if (TextUtils.equals(str2, "wrap_content")) {
                    this.Db = -2.0f;
                } else {
                    this.Db = com.bytedance.adsdk.ugeno.Czi.Ofk.gb(this.pFY, str2);
                }
                this.pqc = true;
                break;
            case 37:
                this.pst = com.bytedance.adsdk.ugeno.Czi.Ofk.gb(this.pFY, str2);
                this.UF = true;
                break;
            case 38:
                List<com.bytedance.adsdk.ugeno.gb.ax> listGb = com.bytedance.adsdk.ugeno.gb.gq.gb(str2, this.gq);
                if (listGb != null && !listGb.isEmpty()) {
                    this.wQM = new com.bytedance.adsdk.ugeno.gb.cHk(this.pFY, this, listGb);
                    break;
                }
                break;
            case 40:
                this.Bn = com.bytedance.adsdk.ugeno.Czi.Ofk.gb(this.pFY, str2);
                this.xQf = true;
                break;
            case 41:
                this.Kq = Rct(str2);
                break;
            case 42:
                this.td = com.bytedance.adsdk.ugeno.Czi.Ofk.gb(this.pFY, str2);
                this.HMo = true;
                break;
            case 43:
                this.ChH = com.bytedance.adsdk.ugeno.Czi.Ofk.gb(this.pFY, str2);
                this.jtD = true;
                break;
            case 44:
                this.ixo = com.bytedance.adsdk.ugeno.Czi.Ofk.gb(this.pFY, str2);
                this.nU = true;
                break;
            case 45:
                this.tR = com.bytedance.adsdk.ugeno.Czi.gb.gb(str2);
                break;
            case 46:
                this.sNp = str2;
                break;
            case 47:
                this.VsY = com.bytedance.adsdk.ugeno.Czi.Ofk.gb(this.pFY, str2);
                break;
            case 49:
                this.ZMn = com.bytedance.adsdk.ugeno.Czi.Ofk.gb(this.pFY, str2);
                this.bwT = true;
                break;
            case 50:
                this.gb = true;
                this.Irz = true;
                float[] fArrAx2 = com.bytedance.adsdk.ugeno.gb.gq.ax(str2);
                this.KiD = com.bytedance.adsdk.ugeno.Czi.Ofk.gb(this.pFY, fArrAx2[0]);
                this.WM = com.bytedance.adsdk.ugeno.Czi.Ofk.gb(this.pFY, fArrAx2[1]);
                break;
            case 52:
                try {
                    this.FR = new com.bytedance.adsdk.ugeno.gb.gb(this.pFY, this, com.bytedance.adsdk.ugeno.gb.gq.gb(new JSONObject(str2), this.gq));
                } catch (JSONException unused) {
                    return;
                }
                break;
            case 53:
                this.bzC = com.bytedance.adsdk.ugeno.core.gb.gb(str2, this);
                break;
            case 57:
                this.jnv = true;
                this.Lb = Is(str2);
                break;
            case 58:
                this.QLD = com.bytedance.adsdk.ugeno.Czi.Ofk.gb(this.pFY, str2);
                break;
            case 59:
                this.hZZ = true;
                this.JCb = com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, 0.0f);
                break;
            case 60:
                this.Bt = true;
                this.MIe = com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, 0.0f);
                break;
            case 61:
                this.eff = com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, 0.0f);
                break;
            case 63:
                this.BbD = com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, false);
                break;
            case 65:
                if (TextUtils.equals(TJAdUnitConstants.String.VISIBLE, str2)) {
                    this.Ah = 0;
                } else if (TextUtils.equals("invisible", str2)) {
                    this.Ah = 4;
                } else if (TextUtils.equals("gone", str2) || TextUtils.equals("hidden", str2)) {
                    this.Ah = 8;
                }
                this.jK.setVisibility(this.Ah);
                break;
            case 66:
                this.YM = com.bytedance.adsdk.ugeno.Czi.Ofk.gb(this.pFY, str2);
                this.ED = true;
                break;
            case 67:
                this.Cp = !TextUtils.equals(str2, "unavailable");
                break;
        }
    }

    public ax pFY(ax axVar) {
        return (axVar.MW() == null && (axVar instanceof gb)) ? axVar : pFY(axVar.MW());
    }

    @Deprecated
    public void gb(int i, JSONObject jSONObject, Db db) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("success");
        if (jSONObjectOptJSONObject != null) {
            Db db2 = new Db();
            db2.gb(jSONObjectOptJSONObject);
            db2.gb(this);
            db.gb(db2);
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(a.r.o);
        if (jSONObjectOptJSONObject2 != null) {
            Db db3 = new Db();
            db3.gb(jSONObjectOptJSONObject2);
            db3.gb(this);
            db.pFY(db3);
        }
        db.gb(jSONObject);
        this.bWe.put(Integer.valueOf(i), db);
    }

    @Override // com.bytedance.adsdk.ugeno.gq
    public int[] gb(int i, int i2) {
        if (this.sF > 0.0f) {
            if (this.pqc) {
                int size = View.MeasureSpec.getSize(i);
                float f = this.sF;
                if (f != 0.0f) {
                    i2 = View.MeasureSpec.makeMeasureSpec((int) (size / f), 1073741824);
                }
            } else if (this.FB) {
                int size2 = View.MeasureSpec.getSize(i2);
                float f2 = this.sF;
                if (f2 != 0.0f) {
                    i = View.MeasureSpec.makeMeasureSpec((int) (size2 * f2), 1073741824);
                }
            }
        }
        if (this.Aqy != null && !this.Joy) {
            this.Joy = true;
        }
        return new int[]{i, i2};
    }

    @Override // com.bytedance.adsdk.ugeno.gq
    public void gb(int i, int i2, int i3, int i4) {
        if (this.Aqy == null || this.yP) {
            return;
        }
        this.yP = true;
    }

    @Override // com.bytedance.adsdk.ugeno.gq
    public void gb(Canvas canvas, IAnimation iAnimation) {
        LQ lq = this.Qyb;
        if (lq != null) {
            lq.gb(canvas, iAnimation);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.gq
    public void gb(Canvas canvas) {
        if (this instanceof gb) {
            return;
        }
        com.bytedance.adsdk.ugeno.gb.gb gbVar = this.FR;
        if (gbVar != null) {
            gbVar.gb(canvas);
        }
        com.bytedance.adsdk.ugeno.gb.cHk chk = this.wQM;
        if (chk != null) {
            chk.gb(canvas);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.core.kf.pFY
    public void gb(Db db) {
        gb<ViewGroup> gbVar;
        ax<T> axVarGq;
        if (db == null || db.ax() == null || !TextUtils.equals(db.ax().optString("type"), "onDismiss")) {
            return;
        }
        String strOptString = db.ax().optString("nodeId");
        ax(8);
        this.Czi = (gb) pFY(this);
        if (TextUtils.isEmpty(strOptString) || (gbVar = this.Czi) == null || (axVarGq = gbVar.gq(strOptString)) == null) {
            return;
        }
        axVarGq.ax(8);
    }

    public void gb(com.bytedance.adsdk.ugeno.gq.gb.gb gbVar) {
        this.f24970Ii = gbVar;
    }

    public void gb(String str, Object... objArr) {
        List<com.bytedance.adsdk.ugeno.gq.gq.ax> listId = id(str);
        if (listId == null || listId.isEmpty()) {
            return;
        }
        for (com.bytedance.adsdk.ugeno.gq.gq.ax axVar : listId) {
            axVar.gb(this.yw);
            axVar.gb(objArr);
        }
    }

    public void gb(com.bytedance.adsdk.ugeno.core.jK jKVar) {
        id idVar = this.yw;
        if (idVar != null) {
            idVar.gb(jKVar);
        }
    }

    public void gb(com.bytedance.adsdk.ugeno.core.cHk chk) {
        this.UZV = chk;
    }
}
