package com.bytedance.adsdk.ugeno.yoga.pFY;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bytedance.adsdk.ugeno.Czi.Ofk;
import com.bytedance.adsdk.ugeno.gb;
import com.bytedance.adsdk.ugeno.pFY.gb;
import com.bytedance.adsdk.ugeno.yoga.Db;
import com.bytedance.adsdk.ugeno.yoga.LQ;
import com.bytedance.adsdk.ugeno.yoga.cHk;
import com.bytedance.adsdk.ugeno.yoga.gq;
import com.bytedance.adsdk.ugeno.yoga.jK;
import com.bytedance.adsdk.ugeno.yoga.pFY.ax;
import com.bytedance.adsdk.ugeno.yoga.pn;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class gb extends com.bytedance.adsdk.ugeno.pFY.gb<ax> {
    private LQ Bt;
    private jK Irz;
    private cHk eE;
    private com.bytedance.adsdk.ugeno.yoga.gb hZZ;
    private pn xw;
    private com.bytedance.adsdk.ugeno.yoga.gb xz;

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.yoga.pFY.gb$gb, reason: collision with other inner class name */
    public static class C0205gb extends gb.C0203gb {
        private boolean Dy;
        private boolean HzY;
        private boolean Lb;
        public int MW;
        public int OR;
        private boolean QLD;
        public int UF;
        public float Xia;
        private boolean iwK;
        public float ixo;
        private boolean jnv;
        public int lK;
        public int nU;
        public int oD;
        public float pst;
        public float rpe;
        public int vA;

        private void gq() {
            com.bytedance.adsdk.ugeno.pFY.gb gbVar = this.lw;
            if (gbVar instanceof gb) {
                if (((gb) gbVar).HMo() == jK.ROW && this.lw.UF() == -2 && this.gb == -1.0f && !this.lw.QLD()) {
                    this.gb = -2.0f;
                    this.ixo = 1.0f;
                    this.rpe = 1.0f;
                    this.iwK = true;
                    this.pst = -1.0f;
                }
                if (((gb) this.lw).HMo() == jK.COLUMN && this.lw.Xia() == -2 && this.pFY == -1.0f && !this.lw.QLD()) {
                    this.pFY = -2.0f;
                    this.ixo = 1.0f;
                    this.rpe = 1.0f;
                    this.iwK = true;
                    this.pst = -1.0f;
                }
            }
        }

        public boolean ax() {
            float f = this.gb;
            if (f == -1.0f && this.pFY == -1.0f) {
                return false;
            }
            return f == -2.0f || this.pFY == -2.0f;
        }

        @Override // com.bytedance.adsdk.ugeno.pFY.gb.C0203gb
        public void gb(Context context, String str, String str2) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            super.gb(context, str, str2);
            str.getClass();
            switch (str) {
                case "flexBasis":
                    this.iwK = true;
                    float fGb = com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, -1.0f);
                    this.pst = fGb;
                    this.pst = Ofk.gb(context, fGb);
                    break;
                case "bottom":
                    this.Dy = true;
                    this.nU = (int) Ofk.gb(context, com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, 0));
                    break;
                case "top":
                    this.Lb = true;
                    this.MW = (int) Ofk.gb(context, com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, 0));
                    break;
                case "left":
                    this.HzY = true;
                    this.vA = (int) Ofk.gb(context, com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, 0));
                    break;
                case "order":
                    this.lK = com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, 1);
                    break;
                case "ratio":
                    this.QLD = true;
                    this.Xia = com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, 0.0f);
                    break;
                case "right":
                    this.jnv = true;
                    this.UF = (int) Ofk.gb(context, com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, 0));
                    break;
                case "position":
                    this.oD = Db.gb(str2).gb();
                    break;
                case "flexShrink":
                    this.ixo = com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, 1.0f);
                    break;
                case "flexGrow":
                    this.rpe = com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, 0.0f);
                    break;
                case "alignSelf":
                    this.OR = com.bytedance.adsdk.ugeno.yoga.gb.gb(str2).gb();
                    break;
            }
        }

        @Override // com.bytedance.adsdk.ugeno.pFY.gb.C0203gb
        public String toString() {
            return "LayoutParams{mOrder=" + this.lK + ", mFlexGrow=" + this.rpe + ", mFlexShrink=" + this.ixo + ", mAlignSelf=" + this.OR + ", mFlexBasis=" + this.pst + ", mPosition=" + this.oD + ", mTop=" + this.MW + ", mBottom=" + this.nU + ", mLeft=" + this.vA + ", mRight=" + this.UF + AbstractJsonLexerKt.END_OBJ;
        }

        public C0205gb(com.bytedance.adsdk.ugeno.pFY.gb gbVar) {
            super(gbVar);
            this.lK = 1;
            this.rpe = 0.0f;
            this.ixo = 1.0f;
            this.OR = com.bytedance.adsdk.ugeno.yoga.gb.AUTO.gb();
            this.pst = -1.0f;
            this.oD = Db.RELATIVE.gb();
        }

        @Override // com.bytedance.adsdk.ugeno.pFY.gb.C0203gb
        /* JADX INFO: renamed from: pFY, reason: merged with bridge method [inline-methods] */
        public ax.gb gb() {
            float f;
            float f2;
            float f3;
            float f4;
            gq();
            ax.gb gbVar = new ax.gb((int) this.gb, (int) this.pFY);
            if (this.CJb) {
                f = this.cHk;
            } else {
                f = this.jK;
            }
            gbVar.Rct((int) f);
            if (this.eo) {
                f2 = this.Czi;
            } else {
                f2 = this.jK;
            }
            gbVar.pn((int) f2);
            if (this.ED) {
                f3 = this.Ofk;
            } else {
                f3 = this.jK;
            }
            gbVar.Is((int) f3);
            if (this.bwT) {
                f4 = this.id;
            } else {
                f4 = this.jK;
            }
            gbVar.Db((int) f4);
            gbVar.gb(this.lK);
            gbVar.jK(this.OR);
            gbVar.pFY(this.rpe);
            gbVar.ax(this.ixo);
            gbVar.YM(this.ax);
            gbVar.ZMn(this.gq);
            if (this.iwK) {
                gbVar.gq(this.pst);
            }
            gbVar.cHk(this.oD);
            if (this.Lb) {
                gbVar.Czi(this.MW);
            }
            if (this.Dy) {
                gbVar.id(this.nU);
            }
            if (this.HzY) {
                gbVar.Ofk(this.vA);
            }
            if (this.jnv) {
                gbVar.LQ(this.UF);
            }
            if (this.QLD && ax()) {
                float f5 = this.Xia;
                if (f5 > 0.0f) {
                    gbVar.kf(f5);
                    gbVar.ax(0.0f);
                    gbVar.pFY(0.0f);
                }
            }
            return gbVar;
        }
    }

    public jK HMo() {
        return this.Irz;
    }

    @Override // com.bytedance.adsdk.ugeno.pFY.ax
    /* JADX INFO: renamed from: ax, reason: merged with bridge method [inline-methods] */
    public ax gb() {
        ax axVar = new ax(this.pFY);
        axVar.gb(this);
        this.Bt = axVar.getYogaNode();
        return axVar;
    }

    @Override // com.bytedance.adsdk.ugeno.pFY.gb
    /* JADX INFO: renamed from: gq, reason: merged with bridge method [inline-methods] */
    public C0205gb LQ() {
        return new C0205gb(this);
    }

    @Override // com.bytedance.adsdk.ugeno.pFY.ax
    public void ixo() {
        ImageView.ScaleType scaleType;
        if (this.HzY) {
            com.bytedance.adsdk.ugeno.jK.gb().pFY().gb(this.id, this.iwK, new gb.InterfaceC0198gb() { // from class: com.bytedance.adsdk.ugeno.yoga.pFY.gb.1
                @Override // com.bytedance.adsdk.ugeno.gb.InterfaceC0198gb
                public void gb(Bitmap bitmap) {
                    if (bitmap == null) {
                        if (((com.bytedance.adsdk.ugeno.pFY.ax) gb.this).UZV != null) {
                            com.bytedance.adsdk.ugeno.core.cHk unused = ((com.bytedance.adsdk.ugeno.pFY.ax) gb.this).UZV;
                            String unused2 = ((com.bytedance.adsdk.ugeno.pFY.ax) gb.this).iwK;
                            return;
                        }
                        return;
                    }
                    if (((com.bytedance.adsdk.ugeno.pFY.ax) gb.this).UZV != null) {
                        com.bytedance.adsdk.ugeno.core.cHk unused3 = ((com.bytedance.adsdk.ugeno.pFY.ax) gb.this).UZV;
                        String unused4 = ((com.bytedance.adsdk.ugeno.pFY.ax) gb.this).iwK;
                    }
                    final Bitmap bitmapGb = Ofk.gb(((com.bytedance.adsdk.ugeno.pFY.ax) gb.this).pFY, bitmap, (int) ((com.bytedance.adsdk.ugeno.pFY.ax) gb.this).Dy);
                    if (bitmapGb != null) {
                        Ofk.gb(new Runnable() { // from class: com.bytedance.adsdk.ugeno.yoga.pFY.gb.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                gb.this.gb(new BitmapDrawable(bitmapGb));
                            }
                        });
                    }
                }
            });
            return;
        }
        com.bytedance.adsdk.ugeno.id.gq.gb gbVar = new com.bytedance.adsdk.ugeno.id.gq.gb(this.pFY);
        com.bytedance.adsdk.ugeno.jK.gb().pFY().gb(this.id, this.iwK, gbVar, this.jK.getWidth(), this.jK.getHeight(), new gb.InterfaceC0198gb() { // from class: com.bytedance.adsdk.ugeno.yoga.pFY.gb.2
            @Override // com.bytedance.adsdk.ugeno.gb.InterfaceC0198gb
            public void gb(Bitmap bitmap) {
                if (bitmap == null) {
                    if (((com.bytedance.adsdk.ugeno.pFY.ax) gb.this).UZV != null) {
                        com.bytedance.adsdk.ugeno.core.cHk unused = ((com.bytedance.adsdk.ugeno.pFY.ax) gb.this).UZV;
                        String unused2 = ((com.bytedance.adsdk.ugeno.pFY.ax) gb.this).iwK;
                        return;
                    }
                    return;
                }
                if (((com.bytedance.adsdk.ugeno.pFY.ax) gb.this).UZV != null) {
                    com.bytedance.adsdk.ugeno.core.cHk unused3 = ((com.bytedance.adsdk.ugeno.pFY.ax) gb.this).UZV;
                    String unused4 = ((com.bytedance.adsdk.ugeno.pFY.ax) gb.this).iwK;
                }
            }
        });
        if (!this.jnv || (scaleType = this.Lb) == ImageView.ScaleType.FIT_XY) {
            gbVar.setScaleType(ImageView.ScaleType.FIT_XY);
        } else {
            gbVar.setScaleType(scaleType);
        }
        gbVar.setCornerRadius(this.QLD);
        ax.gb gbVar2 = new ax.gb(-1, -1);
        gbVar2.cHk(Db.ABSOLUTE.gb());
        gbVar2.Czi(0.0f);
        gbVar2.Ofk(0.0f);
        T t = this.jK;
        if (t instanceof ax) {
            ((ax) t).addView(gbVar, 0, gbVar2);
            gb(gbVar);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.pFY.gb, com.bytedance.adsdk.ugeno.pFY.ax
    public void pFY() {
        super.pFY();
        this.Bt.gb(this.Irz);
        this.Bt.gb(this.xw);
        this.Bt.gb(this.eE);
        this.Bt.gb(this.xz);
        this.Bt.ax(this.hZZ);
        this.Bt.gb(true);
    }

    @Override // com.bytedance.adsdk.ugeno.pFY.ax
    public void pn() {
        if (this.oD) {
            this.Bt.pFY(gq.ALL, this.lK);
        }
        if (this.MW) {
            this.Bt.pFY(gq.LEFT, this.rpe);
        }
        if (this.nU) {
            this.Bt.pFY(gq.RIGHT, this.ixo);
        }
        if (this.vA) {
            this.Bt.pFY(gq.TOP, this.OR);
        }
        if (this.UF) {
            this.Bt.pFY(gq.BOTTOM, this.pst);
        }
    }

    public gb(Context context) {
        super(context);
        this.Irz = jK.ROW;
        this.xw = pn.NO_WRAP;
        this.eE = cHk.FLEX_START;
        com.bytedance.adsdk.ugeno.yoga.gb gbVar = com.bytedance.adsdk.ugeno.yoga.gb.STRETCH;
        this.xz = gbVar;
        this.hZZ = gbVar;
    }

    @Override // com.bytedance.adsdk.ugeno.pFY.ax
    public void gb(Drawable drawable) {
        ImageView.ScaleType scaleType;
        com.bytedance.adsdk.ugeno.id.gq.gb gbVar = new com.bytedance.adsdk.ugeno.id.gq.gb(this.pFY);
        gbVar.setImageDrawable(drawable);
        if (this.jnv && (scaleType = this.Lb) != ImageView.ScaleType.FIT_XY) {
            gbVar.setScaleType(scaleType);
        } else {
            gbVar.setScaleType(ImageView.ScaleType.FIT_XY);
        }
        gbVar.setCornerRadius(this.QLD);
        ax.gb gbVar2 = new ax.gb(-1, -1);
        gbVar2.cHk(Db.ABSOLUTE.gb());
        gbVar2.Czi(0.0f);
        gbVar2.Ofk(0.0f);
        T t = this.jK;
        if (t instanceof ax) {
            ((ax) t).addView(gbVar, 0, gbVar2);
            gb(gbVar);
        }
    }

    private void gb(final com.bytedance.adsdk.ugeno.id.gq.gb gbVar) {
        this.jK.post(new Runnable() { // from class: com.bytedance.adsdk.ugeno.yoga.pFY.gb.3
            @Override // java.lang.Runnable
            public void run() {
                LQ lqGb;
                if (((com.bytedance.adsdk.ugeno.pFY.ax) gb.this).jK == null || (lqGb = ((ax) ((com.bytedance.adsdk.ugeno.pFY.ax) gb.this).jK).gb(gbVar)) == null) {
                    return;
                }
                lqGb.gq(((com.bytedance.adsdk.ugeno.pFY.ax) gb.this).jK.getWidth());
                lqGb.cHk(((com.bytedance.adsdk.ugeno.pFY.ax) gb.this).jK.getHeight());
                gbVar.setCornerRadius(((com.bytedance.adsdk.ugeno.pFY.ax) gb.this).QLD);
                ((com.bytedance.adsdk.ugeno.pFY.ax) gb.this).jK.requestLayout();
            }
        });
    }

    @Override // com.bytedance.adsdk.ugeno.pFY.gb
    public void gb(com.bytedance.adsdk.ugeno.pFY.ax axVar) {
        super.gb(axVar);
    }

    @Override // com.bytedance.adsdk.ugeno.pFY.gb
    public void gb(com.bytedance.adsdk.ugeno.pFY.ax axVar, ViewGroup.LayoutParams layoutParams) {
        if (axVar == null) {
            return;
        }
        ((com.bytedance.adsdk.ugeno.pFY.gb) this).gb.add(axVar);
        View viewIs = axVar.Is();
        if (viewIs != null) {
            ((ax) this.jK).addView(viewIs, layoutParams);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.pFY.ax
    public void gb(String str, String str2) {
        super.gb(str, str2);
        str.getClass();
        switch (str) {
            case "alignItems":
                this.xz = com.bytedance.adsdk.ugeno.yoga.gb.gb(str2);
                break;
            case "flexDirection":
                this.Irz = jK.gb(str2);
                break;
            case "alignContent":
                this.hZZ = com.bytedance.adsdk.ugeno.yoga.gb.gb(str2);
                break;
            case "flexWrap":
                this.xw = pn.gb(str2);
                break;
            case "justifyContent":
                this.eE = cHk.gb(str2);
                break;
        }
    }
}
